/* Copyright 2011 Peter Murray-Rust
 *           2026 Egon Willighagen <egonw@users.sf.net>
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.xmlcml.euclid.test;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.xmlcml.euclid.Real2;
import org.xmlcml.euclid.RealArray;
import org.xmlcml.euclid.RealRange;
import org.xmlcml.euclid.Univariate;

public class UnivariateTest {

	private static final double EPS = 1.0e-6;

	/** mean 5, sum of squared deviations 32, sample variance 32/7 */
	private static Univariate createUnivariate() {
		return new Univariate(new RealArray(new double[] { 2, 4, 4, 4, 5, 5, 7, 9 }));
	}

	@Test
	public void testDefaultConstructor() {
		Univariate univariate = new Univariate();
		Assertions.assertEquals(0, univariate.getCount());
		Assertions.assertEquals(10, univariate.getBinCount());
		Assertions.assertTrue(Double.isNaN(univariate.getMean()));
	}

	@Test
	public void testSummaryStatistics() {
		Univariate univariate = createUnivariate();
		Assertions.assertEquals(8, univariate.getCount());
		Assertions.assertEquals(2.0, univariate.getMin(), EPS);
		Assertions.assertEquals(9.0, univariate.getMax(), EPS);
		Assertions.assertEquals(5.0, univariate.getMean(), EPS);
		Assertions.assertEquals(32.0 / 7.0, univariate.getVariance(), EPS);
		Assertions.assertEquals(Math.sqrt(32.0 / 7.0), univariate.getStandardDeviation(), EPS);
		Assertions.assertEquals(Math.sqrt(32.0 / 7.0 / 8.0), univariate.getStandardError(), EPS);
	}

	@Test
	public void testVarianceNeedsTwoPoints() {
		assertThrows(RuntimeException.class, () ->
			new Univariate(new RealArray(new double[]{1.0})).getVariance());
	}

	@Test
	public void testSortedArray() {
		Univariate univariate = new Univariate(new RealArray(new double[] { 3, 1, 2 }));
		Assertions.assertArrayEquals(new double[] { 1, 2, 3 }, univariate.getSortedArray(), EPS);
	}

	@Test
	public void testConstructorCopiesArray() {
		RealArray data = new RealArray(new double[] { 3, 1, 2 });
		Univariate univariate = new Univariate(data);
		// sorting and histograming inside Univariate must not touch the caller's array
		univariate.getSortedArray();
		univariate.getMedian();
		univariate.getHistogramCounts();
		Assertions.assertArrayEquals(new double[] { 3, 1, 2 }, data.getArray(), EPS);
		// the copy must be independent of the caller's array
		univariate.getArray()[0] = 99.0;
		Assertions.assertEquals(3.0, data.getArray()[0], EPS);
	}

	@Test
	public void testDeviateValues() {
		RealArray deviates = createUnivariate().getDeviateValues();
		Assertions.assertArrayEquals(new double[] { -3, -1, -1, -1, 0, 0, 2, 4 }, deviates.getArray(), EPS);
	}

	@Test
	public void testNormalizedValues() {
		Univariate normalized = new Univariate(createUnivariate().getNormalizedValues());
		Assertions.assertEquals(0.0, normalized.getMean(), EPS);
		Assertions.assertEquals(1.0, normalized.getStandardDeviation(), EPS);
		double stdev = Math.sqrt(32.0 / 7.0);
		Assertions.assertEquals(-3.0 / stdev, normalized.getArray()[0], EPS);
		Assertions.assertEquals(4.0 / stdev, normalized.getArray()[7], EPS);
	}

	@Test
	public void testMedian() {
		// even count: average of the two middle values
		Assertions.assertEquals(4.5, createUnivariate().getMedian(), EPS);
		// odd count: the middle value
		Univariate odd = new Univariate(new RealArray(new double[] { 5, 1, 4, 2, 3 }));
		Assertions.assertEquals(3.0, odd.getMedian(), EPS);
	}

	@Test
	public void testQuantileOutOfRange() {
		assertThrows(RuntimeException.class, () ->
			createUnivariate().getQuantile(1.5));
	}

	@Test
	public void testHistogram() {
		Univariate univariate = createUnivariate();
		univariate.setBinCount(2);
		Assertions.assertEquals(2, univariate.getBinCount());
		// range 7 split into bins [2, 5.5) and [5.5, 9]
		Assertions.assertArrayEquals(new int[] { 6, 2 }, univariate.getHistogramCounts());
		Assertions.assertEquals(3.5, univariate.getBinWidth(), EPS);
		Assertions.assertArrayEquals(new double[] { 2.0, 5.5 }, univariate.getXValues().getArray(), EPS);
		Assertions.assertArrayEquals(new double[] { 3.75, 7.25 }, univariate.getMedianXValues().getArray(), EPS);
		RealRange range = univariate.getRange();
		Assertions.assertEquals(2.0, range.getMin(), EPS);
		Assertions.assertEquals(9.0, range.getMax(), EPS);
	}

	@Test
	public void testHistogramCountsAddUp() {
		int[] counts = createUnivariate().getHistogramCounts();
		Assertions.assertEquals(10, counts.length);
		int total = 0;
		for (int count : counts) {
			total += count;
		}
		Assertions.assertEquals(8, total);
	}

	@Test
	public void testBinsSortedByFrequency() {
		Univariate univariate = createUnivariate();
		univariate.setBinCount(3);
		// bins [2, 4.33), [4.33, 6.67), [6.67, 9]: counts 4, 2, 2
		List<Real2> bins = univariate.getBinsSortedByFrequency();
		Assertions.assertEquals(3, bins.size());
		Assertions.assertEquals(2.0 + 7.0 / 6.0, bins.get(0).getX(), EPS);
		Assertions.assertEquals(4.0, bins.get(0).getY(), EPS);
		Assertions.assertEquals(2.0, bins.get(1).getY(), EPS);
		Assertions.assertEquals(2.0, bins.get(2).getY(), EPS);
	}

	@Test
	public void testBinsSortedByFrequencySkipsEmptyBins() {
		Univariate univariate = new Univariate(new RealArray(new double[] { 0, 0, 0, 10 }));
		univariate.setBinCount(5);
		List<Real2> bins = univariate.getBinsSortedByFrequency();
		Assertions.assertEquals(2, bins.size());
		Assertions.assertEquals(3.0, bins.get(0).getY(), EPS);
		Assertions.assertEquals(1.0, bins.get(1).getY(), EPS);
	}

	@Test
	public void testUnivariatesForBins() {
		Univariate univariate = createUnivariate();
		univariate.setBinCount(2);
		List<Univariate> univariates = univariate.getUnivariatesForBins();
		Assertions.assertEquals(2, univariates.size());
		Assertions.assertEquals(6, univariates.get(0).getCount());
		Assertions.assertEquals(4.0, univariates.get(0).getMean(), EPS);
		Assertions.assertEquals(2, univariates.get(1).getCount());
		Assertions.assertEquals(8.0, univariates.get(1).getMean(), EPS);
	}

	@Test
	public void testQnorm() {
		Assertions.assertEquals(0.0, Univariate.qnorm(0.5, false), EPS);
		Assertions.assertEquals(1.959964, Univariate.qnorm(0.975, false), 1.0e-4);
		Assertions.assertEquals(-1.959964, Univariate.qnorm(0.025, false), 1.0e-4);
		// mean 10, variance 4
		Assertions.assertEquals(10.0 + 2.0 * 1.959964, Univariate.qnorm(0.975, false, 10.0, 4.0), 1.0e-3);
	}

	@Test
	public void testQnormOutOfRange() {
		assertThrows(IllegalArgumentException.class, () ->
			Univariate.qnorm(1.5));
	}

	@Test
	public void testPnorm() {
		Assertions.assertEquals(0.5, Univariate.pnorm(0.0, false), EPS);
		Assertions.assertEquals(0.975002, Univariate.pnorm(1.96, false), 1.0e-5);
		Assertions.assertEquals(0.024998, Univariate.pnorm(1.96, true), 1.0e-5);
		Assertions.assertEquals(0.024998, Univariate.pnorm(-1.96, false), 1.0e-5);
		// mean 10, variance 4: x = 13.92 is 1.96 sigma above the mean
		Assertions.assertEquals(0.975002, Univariate.pnorm(13.92, false, 10.0, 4.0), 1.0e-5);
	}

	@Test
	public void testStudentT() {
		Assertions.assertEquals(2.228139, Univariate.qt(0.975, 10, true), 1.0e-4);
		Assertions.assertEquals(-2.228139, Univariate.qt(0.025, 10, true), 1.0e-4);
		Assertions.assertEquals(12.706205, Univariate.qt(0.975, 1, true), 1.0e-3);
		Assertions.assertEquals(0.5, Univariate.pt(0.0, 5), EPS);
		Assertions.assertEquals(0.975, Univariate.pt(2.228139, 10), 1.0e-5);
		Assertions.assertEquals(0.975, Univariate.pt(2.570582, 5), 1.0e-5);
	}

	@Test
	public void testQtInvalidArgument() {
		assertThrows(IllegalArgumentException.class, () ->
			Univariate.qt(0.0, 10, true));
	}

	@Test
	public void testChiSquared() {
		Univariate univariate = new Univariate();
		Assertions.assertEquals(0.95, univariate.pchisq(3.841459, 1), 1.0e-4);
		Assertions.assertEquals(0.95, univariate.pchisq(18.307038, 10), 1.0e-4);
	}

	@Test
	public void testGammaAndFactorial() {
		Assertions.assertEquals(Math.sqrt(Math.PI), Univariate.fgamma(0.5), EPS);
		Assertions.assertEquals(24.0, Univariate.fgamma(5.0), EPS);
		Assertions.assertEquals(120.0, Univariate.fact(5), EPS);
		Assertions.assertEquals(Math.log(120.0), Univariate.lnfact(5), EPS);
		Assertions.assertEquals(10.0, Univariate.nCr(5, 2), EPS);
		// B(2, 3) = 1! 2! / 4! = 1/12
		Assertions.assertEquals(1.0 / 12.0, Univariate.fbeta(2.0, 3.0), EPS);
	}

	@Test
	public void testNormalParams() {
		Univariate normal = Univariate.getNormalParams(100);
		Assertions.assertEquals(100, normal.getCount());
	}
}
