/**
 *    Copyright 2011 Peter Murray-Rust
 *
 *    Licensed under the Apache License, Version 2.0 (the "License");
 *    you may not use this file except in compliance with the License.
 *    You may obtain a copy of the License at
 *
 *        http://www.apache.org/licenses/LICENSE-2.0
 *
 *    Unless required by applicable law or agreed to in writing, software
 *    distributed under the License is distributed on an "AS IS" BASIS,
 *    WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *    See the License for the specific language governing permissions and
 *    limitations under the License.
 */

package org.xmlcml.euclid.test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.xmlcml.euclid.EuclidConstants.EPS;
import static org.xmlcml.euclid.EuclidConstants.S_EMPTY;

import java.util.Iterator;

import org.hamcrest.CoreMatchers;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.xmlcml.euclid.ArrayBase.Trim;
import org.xmlcml.euclid.EuclidConstants;
import org.xmlcml.euclid.EuclidRuntimeException;
import org.xmlcml.euclid.IntArray;
import org.xmlcml.euclid.IntSet;
import org.xmlcml.euclid.RealArray;
import org.xmlcml.euclid.RealArray.Filter;
import org.xmlcml.euclid.RealArray.Monotonicity;
import org.xmlcml.euclid.RealRange;

/**
 * test RealArray.
 * 
 * @author pmr
 * 
 */
public class RealArrayTest {

	private final static Logger LOG = LoggerFactory.getLogger(RealArrayTest.class);
	RealArray a0;
	RealArray a1;

	/**
	 * main
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
	}

	/**
	 * setup.
	 * 
	 * @throws Exception
	 */
	@BeforeEach
	public void setUp() throws Exception {
		a0 = new RealArray();
		a1 = new RealArray(new double[] { 1.0, 2.0, 4.0, 6.0 });
	}

	/**
	 * equality test. true if both args not null and equal within epsilon
	 * 
	 * @param msg
	 *            message
	 * @param test
	 * @param expected
	 * @param epsilon
	 */
	public static void assertEquals(String msg, RealArray test,
			RealArray expected, double epsilon) {
		Assertions.assertNotNull(test, "test should not be null (" + msg + EuclidConstants.S_RBRAK);
		Assertions.assertNotNull(expected,
				"expected should not be null (" + msg + EuclidConstants.S_RBRAK);
		DoubleTestBase.assertEquals(msg, test.getArray(), expected.getArray(),
				epsilon);
	}

	@Test
	public void testShiftArrayRight() {
		RealArray array = new RealArray(new double[]{2., 15., 100., 40., 3.});
		RealArray array0 = new RealArray(array);
		array0.shiftArrayRight(1);
		DoubleTestBase.assertEquals("shifted", new double[]{2., 2., 15., 100., 40.}, array0.getArray(), 0.1);
		array0 = new RealArray(array);
		array0.shiftArrayRight(2);
		DoubleTestBase.assertEquals("shifted", new double[]{2., 2., 2., 15., 100.}, array0.getArray(), 0.1);
		array0 = new RealArray(array);
		array0.shiftArrayRight(5);
		DoubleTestBase.assertEquals("shifted", new double[]{2., 2., 2., 2., 2.}, array0.getArray(), 0.1);
	}

	@Test
	public void testShiftArrayLeft() {
		RealArray array = new RealArray(new double[]{2., 15., 100., 40., 3.});
		RealArray array0 = new RealArray(array);
		array0.shiftArrayRight(-1);
		DoubleTestBase.assertEquals("shifted", new double[]{15., 100., 40., 3., 3.}, array0.getArray(), 0.1);
		array0 = new RealArray(array);
		array0.shiftArrayRight(-2);
		DoubleTestBase.assertEquals("shifted", new double[]{100., 40., 3., 3., 3.,}, array0.getArray(), 0.1);
		array0 = new RealArray(array);
		array0.shiftArrayRight(-5);
		DoubleTestBase.assertEquals("shifted", new double[]{3., 3., 3., 3., 3.}, array0.getArray(), 0.1);
	}

	@Test
	public void testScaleAndInterpolateLarge() {
		RealArray arrayRef = new RealArray(new double[]{2., 15., 100., 40., 3.});
		RealArray array = new RealArray(arrayRef);
		LOG.trace("{}", array);
		RealArray array0 = array.scaleAndInterpolate(8);
		LOG.trace("{}", array0);
		DoubleTestBase.assertEquals("5->8", new double[]{2.0,7.2,15.0,83.0,88.0,40.0,17.8,3.0}, array0.getArray(), 0.1);
		array = new RealArray(arrayRef);
		array0 = array.scaleAndInterpolate(4);
		LOG.trace("{}", array0);
		DoubleTestBase.assertEquals("5->3", new double[]{2.0, 3.75, 61.25, 83.0}, array0.getArray(), 0.1);
	}
	
	@Test
	public void testScaleAndInterpolateSmall() {
		RealArray arrayRef = new RealArray(new double[]{2., 15., 100., 40., 3.});
		RealArray array = new RealArray(arrayRef);
		RealArray array0 = array.scaleAndInterpolate(4);
		DoubleTestBase.assertEquals("5->4", new double[]{2.0,3.75,61.25,83.0}, array0.getArray(), 0.1);
	}

	@Test
	public void testShiftOriginToRight() {
		RealArray array = new RealArray(new double[]{2., 15., 100., 40., 3.});
		RealArray array0 = new RealArray(array);
		RealArray newArray = array0.shiftOriginToRight(0.1);
		DoubleTestBase.assertEquals("shifted", new double[]{3.3, 23.5, 94., 36.3, 3.}, newArray.getArray(), 0.1);
		array0 = new RealArray(array);
		newArray = array0.shiftOriginToRight(0.2);
		DoubleTestBase.assertEquals("shifted", new double[]{4.6, 32.0, 88., 32.6, 3.}, newArray.getArray(), 0.1);
		array0 = new RealArray(array);
		newArray = array0.shiftOriginToRight(0.5);
		DoubleTestBase.assertEquals("shifted", new double[]{8.5, 57.5, 70., 21.5, 3.}, newArray.getArray(), 0.1);
		array0 = new RealArray(array);
		newArray = array0.shiftOriginToRight(0.9);
		DoubleTestBase.assertEquals("shifted", new double[]{13.7, 91.5, 46., 6.7, 3.}, newArray.getArray(), 0.1);
		array0 = new RealArray(array);
		newArray = array0.shiftOriginToRight(0.9999999);
		DoubleTestBase.assertEquals("shifted", new double[]{15., 100., 40., 3., 3.}, newArray.getArray(), 0.1);
		array0 = new RealArray(array);
		newArray = array0.shiftOriginToRight(1.0);
		DoubleTestBase.assertEquals("shifted", new double[]{15., 100., 40., 3., 3.}, newArray.getArray(), 0.1);
		array0 = new RealArray(array);
		newArray = array0.shiftOriginToRight(1.1);
		DoubleTestBase.assertEquals("shifted", new double[]{23.5, 94., 36.3, 3., 3.}, newArray.getArray(), 0.1);
		array0 = new RealArray(array);
		newArray = array0.shiftOriginToRight(2.1);
		DoubleTestBase.assertEquals("shifted", new double[]{94., 36.3, 3., 3., 3.}, newArray.getArray(), 0.1);
	}

	@Test
	/** not yet working for large negative
	 *
	 */
	// FIXME
//	@Ignore
	public void testShiftOriginToLeft() {
		RealArray array = new RealArray(new double[]{2., 15., 100., 40., 3.});
		RealArray array0 = new RealArray(array);
		RealArray newArray = array0.shiftOriginToRight(-0.1);
		DoubleTestBase.assertEquals("shifted", new double[]{2.0, 13.7, 91.5, 46.0, 6.7}, newArray.getArray(), 0.1);
		array0 = new RealArray(array);
		newArray = array0.shiftOriginToRight(-0.2);
		DoubleTestBase.assertEquals("shifted", new double[]{2.0,12.4,83.0,52.0,10.4}, newArray.getArray(), 0.1);
		array0 = new RealArray(array);
		newArray = array0.shiftOriginToRight(-0.5);
		DoubleTestBase.assertEquals("shifted", new double[]{2.0,8.5,57.5,70.0,21.5}, newArray.getArray(), 0.1);
		array0 = new RealArray(array);
		newArray = array0.shiftOriginToRight(-0.9);
		DoubleTestBase.assertEquals("shifted", new double[]{2.0,3.3,23.5,94.0,36.3}, newArray.getArray(), 0.1);
		array0 = new RealArray(array);
		newArray = array0.shiftOriginToRight(-0.9999999);
		DoubleTestBase.assertEquals("shifted", new double[]{2.0,2.0,15.0,100.0,40.0}, newArray.getArray(), 0.1);
		array0 = new RealArray(array);
		newArray = array0.shiftOriginToRight(-1.0);
		DoubleTestBase.assertEquals("shifted", new double[]{2.0,2.0,15.0,100.0,40.0}, newArray.getArray(), 0.1);
		// FIXME these aren't working yet
		array0 = new RealArray(array);
		newArray = array0.shiftOriginToRight(-1.1);
//		DoubleTestBase.assertEquals("shifted", new double[]{2.0, 2.0, 13.7, 91.5, 46.0, }, newArray.getArray(), 0.1);
		array0 = new RealArray(array);
		newArray = array0.shiftOriginToRight(-2.1);
//		DoubleTestBase.assertEquals("shifted", new double[]{2.0, 2.0, 2.0, 13.7, 91.5}, newArray.getArray(), 0.1);
		
	}

	/**
	 * equality test. true if both args not null and equal within epsilon
	 * 
	 * @param msg
	 *            message
	 * @param test
	 *            array must be of length 3
	 * @param expected
	 * @param epsilon
	 */
	public static void assertEquals(String msg, double[] test,
			RealArray expected, double epsilon) {
		Assertions.assertNotNull(test, "test should not be null (" + msg + EuclidConstants.S_RBRAK);
		Assertions.assertNotNull(expected,
				"expected should not be null (" + msg + EuclidConstants.S_RBRAK);
		Assertions.assertEquals(test.length, expected
				.getArray().length, "must be of equal length ");
		DoubleTestBase.assertEquals(msg, test, expected.getArray(), epsilon);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.RealArray()'
	 */
	@Test
	public void testRealArray() {
		Assertions.assertEquals(0, a0.size(), "empty");
		Assertions.assertEquals("()", a0.toString(), "empty");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.RealArray(int)'
	 */
	@Test
	public void testRealArrayInt() {
		RealArray r = new RealArray(4);
		Assertions.assertEquals(4, r.size(), "r");
		RealArrayTest.assertEquals("r", new double[] { 0.0, 0.0, 0.0, 0.0 }, r,
				EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.RealArray(int, double,
	 * double)'
	 */
	@Test
	public void testRealArrayIntDoubleDouble() {
		RealArray r = new RealArray(4, 1.0, 2.0);
		Assertions.assertEquals(4, r.size(), "r");
		RealArrayTest.assertEquals("r", new double[] { 1.0, 3.0, 5.0, 7.0 }, r,
				EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.RealArray(int, double)'
	 */
	@Test
	public void testRealArrayIntDouble() {
		RealArray r = new RealArray(4, 2.0);
		Assertions.assertEquals(4, r.size(), "r");
		RealArrayTest.assertEquals("r", new double[] { 2.0, 2.0, 2.0, 2.0 }, r,
				EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.RealArray(int, double[])'
	 */
	@Test
	public void testRealArrayIntDoubleArray() {
		double[] d = { 1.0, 2.0, 3.0, 4.0 };
		RealArray r = new RealArray(3, d);
		Assertions.assertEquals(3, r.size(), "r");
		RealArrayTest.assertEquals("r", new double[] { 1.0, 2.0, 3.0 }, r, EPS);
		try {
			r = new RealArray(5, d);
			Assertions.fail("should always throw " + "Array size too small");
		} catch (EuclidRuntimeException e) {
			Assertions.assertEquals("Array size too small", e
					.getMessage(), "double[]");
		}
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.RealArray(double[])'
	 */
	@Test
	public void testRealArrayDoubleArray() {
		double[] d = { 1.0, 2.0, 3.0, 4.0 };
		RealArray r = new RealArray(d);
		Assertions.assertEquals(4, r.size(), "r");
		RealArrayTest.assertEquals("r", new double[] { 1.0, 2.0, 3.0, 4.0 }, r,
				EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.RealArray(IntArray)'
	 */
	@Test
	public void testRealArrayIntArray() {
		IntArray i = new IntArray(new int[] { 1, 2, 3, 4 });
		RealArray r = new RealArray(i);
		Assertions.assertEquals(4, r.size(), "r");
		RealArrayTest.assertEquals("r", new double[] { 1.0, 2.0, 3.0, 4.0 }, r,
				EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.RealArray(RealArray, int,
	 * int)'
	 */
	@Test
	public void testRealArrayRealArrayIntInt() {
		RealArray r = new RealArray(a1, 1, 2);
		Assertions.assertEquals(2, r.size(), "r");
		RealArrayTest.assertEquals("r", new double[] { 2.0, 4.0 }, r, EPS);
		try {
			r = new RealArray(a1, 0, 5);
		} catch (EuclidRuntimeException e) {
			Assertions.assertEquals("index out of range 0/5", e
					.getMessage(), "real array");
		}
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.RealArray(RealArray,
	 * IntArray)'
	 */
	@Test
	public void testRealArrayRealArrayIntArray() {
		RealArray r = new RealArray(a1, new IntArray(new int[] { 3, 1, 2 }));
		Assertions.assertEquals(3, r.size(), "r");
		RealArrayTest.assertEquals("r", new double[] { 6.0, 2.0, 4.0 }, r, EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.RealArray(RealArray)'
	 */
	@Test
	public void testRealArrayRealArray() {
		RealArray r = new RealArray(a1);
		Assertions.assertEquals(4, r.size(), "r");
		RealArrayTest.assertEquals("r", new double[] { 1.0, 2.0, 4.0, 6.0 }, r,
				EPS);
	}

	@Test
	public void testRealArrayCopyConstructorCopiesData() {
		RealArray original = new RealArray(new double[] { 1.0, 2.0, 4.0, 6.0 });
		RealArray copy = new RealArray(original);
		copy.setElementAt(0, 99.0);
		Assertions.assertEquals(1.0, original.get(0), EPS, "original unchanged");
		original.setElementAt(1, 88.0);
		Assertions.assertEquals(2.0, copy.get(1), EPS, "copy unchanged");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.RealArray(int, String,
	 * double)'
	 */
	@Test
	public void testRealArrayIntStringDouble() {
		RealArray r = new RealArray(3, "TRIANGLE", 2.0);
		Assertions.assertEquals(5, r.size(), "r");
		RealArrayTest.assertEquals("r", new double[] { 2. / 3., 4. / 3., 2.,
				4. / 3., 2. / 3. }, r, EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.RealArray(String[])'
	 */
	@Test
	public void testRealArrayStringArray() {
		RealArray r = new RealArray(new String[] { "1.0", "2.0", "4.0", "6.0" });
		RealArrayTest.assertEquals("string array", a1, r, EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.RealArray(String)'
	 */
	@Test
	public void testRealArrayString() {
		RealArray r = new RealArray("1.0 2.0 4.0 6.0");
		RealArrayTest.assertEquals("string array", a1, r, EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.getFilter(int, String)'
	 */
	@Test
	public void testGetFilter() {
		RealArray filter = RealArray.getFilter(3, Filter.GAUSSIAN);
		double[] f = new double[] { 0.00000780609891336, 0.00416059856172973,
				0.17996534087165197, 0.6317325089354098, 0.17996534087165197,
				0.00416059856172973, 0.00000780609891336 };
		RealArrayTest.assertEquals("filter", f, filter, 1.0E-16);
		filter = RealArray.getFilter(2, Filter.GAUSSIAN_FIRST_DERIVATIVE);
		f = new double[] { -8.307977825463781E-5, -0.19931487665039388, -0.0,
				0.19931487665039388, 8.307977825463781E-5 };
		RealArrayTest.assertEquals("filter", f, filter, 1.0E-16);
		filter = RealArray.getFilter(3, Filter.GAUSSIAN_SECOND_DERIVATIVE);
		f = new double[] { 5.338724215243003E-4, 0.119149066997191,
				0.8611247708322933, -2.0, 0.8611247708322933,
				0.119149066997191, 5.338724215243003E-4 };
		RealArrayTest.assertEquals("filter", f, filter, 1.0E-16);
	}

	/**
	 * test getSymmetricalArray()
	 */
	@Test
	public void testGetSymmetricalArray() {
		RealArray realArray = RealArray.getSymmetricalArray(10., 11, 1.0);
		Assertions.assertEquals(9.0, realArray.getArray()[0], EPS, "range min");
		Assertions.assertEquals(9.2, realArray.getArray()[1], EPS, "range min+1");
		Assertions.assertEquals(11.0, realArray.getArray()[10], EPS, "range max");
		Assertions.assertEquals(10.0, realArray.getArray()[5], EPS, "range mid");
	}
	
	@Test
	public void testGetMonotonicity() {
		RealArray realArray = new RealArray(new double[]{
				1., 2., 3., 4., 4., 5.
		});
		Monotonicity m = realArray.getMonotonicity();
		Assertions.assertEquals(Monotonicity.INCREASING, m, "monotonicity");
		
		realArray = new RealArray(new double[]{
				1., 2.,
		});
		m = realArray.getMonotonicity();
		Assertions.assertEquals(Monotonicity.INCREASING, m, "monotonicity");
		
		realArray = new RealArray(new double[]{
				1., 1.,
		});
		m = realArray.getMonotonicity();
		Assertions.assertNull(m, "monotonicity");
		
		realArray = new RealArray(new double[]{
				1.,
		});
		m = realArray.getMonotonicity();
		Assertions.assertNull(m, "monotonicity");
		
		realArray = new RealArray(new double[]{
				5., 4., 3., 2., 2., 1.
		});
		m = realArray.getMonotonicity();
		Assertions.assertEquals(Monotonicity.DECREASING, m, "monotonicity");
		
		realArray = new RealArray(new double[]{
				5., 4., 1., 2., 2., 1.
		});
		m = realArray.getMonotonicity();
		Assertions.assertNull(m, "monotonicity");
	}

	/**
	 * test getNormalDistribution()
	 */
	@Test
	public void testGetNormalDistribution() {
		double mean = 10.;
		double halfrange = 5.0;
		int nsteps = 101;
		double sigma = 1.0;
		RealArray realArray = RealArray.getSymmetricalArray(mean, nsteps,
				halfrange);
		RealArray normalDist = realArray.getNormalDistribution(sigma);
		Assertions.assertEquals(1.486e-06, normalDist.getArray()[0], 1E-06,
				"range min");
		Assertions.assertEquals(0.398942, normalDist.getArray()[50], 1E-06,
				"range mid");
		Assertions.assertEquals(1.486e-06, normalDist.getArray()[100], 1E-06,
				"range max");
		RealArray cumulativeSum = normalDist.cumulativeSum();
		Assertions.assertEquals(1.5e-06, cumulativeSum.getArray()[0], 1E-06,
				"range min");
		Assertions.assertEquals(5.199469, cumulativeSum.getArray()[50],
				1E-06, "range mid");
		Assertions.assertEquals(9.999996, cumulativeSum.getArray()[100],
				1E-06, "range max");

		for (int i = 0; i < 100; i++) {
			/* double d = mean - halfrange + halfrange */Math.random();
			// Util.sysout(d);
		}
	}

	/**
	 * test lineSearch.
	 */
	@Test
	public void testLineSearch() {
		RealArray x = new RealArray(11, 0., 1.0);
		RealArray cumulative = new RealArray(new double[] { 0., 4., 5., 20.,
				23., 26., 33., 40., 41., 44., 50. });
		double d = -1.;
		double probe = 22.;
		d = x.lineSearch(probe, cumulative);
		Assertions.assertEquals(11. / 3., d, EPS, "search ");
		probe = 2.;
		d = x.lineSearch(probe, cumulative);
		Assertions.assertEquals(0.5, d, EPS, "search ");
		probe = 1.;
		d = x.lineSearch(probe, cumulative);
		Assertions.assertEquals(0.25, d, EPS, "search ");
		probe = 4.5;
		d = x.lineSearch(probe, cumulative);
		Assertions.assertEquals(1.5, d, EPS, "search ");
		probe = 50;
		d = x.lineSearch(probe, cumulative);
		Assertions.assertEquals(10., d, EPS, "search ");
		probe = 0;
		d = x.lineSearch(probe, cumulative);
		Assertions.assertEquals(0., d, EPS, "search ");
	}

	/**
	 * test getRandomVariate.
	 * 
	 */
	@Test
	@SuppressWarnings("unused")
	public void testGetRandomVariate() {

		RealArray x = new RealArray(11, 20., 1.); // gives 20, 21 ...30
		RealArray freq = new RealArray(new double[] { 5., 10., 10., 1., 0., 2.,
				10., 15., 10., 3., 1. });
		RealArray cumulativeSum = new RealArray();
		for (int i = 0; i < 50; i++) {
			double random = x.getRandomVariate(freq, cumulativeSum);
			// Util.sysout(cumulativeSum);
			// Util.sysout(random);
		}
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.elementAt(int)'
	 */
	@Test
	public void testElementAt() {
		Assertions.assertEquals(4.0, a1.elementAt(2), EPS,"element at");
		try {
			Assertions.assertEquals(4.0, a1.elementAt(5), EPS,"element at");
			Assertions.fail("should always throw " + "ArrayIndexOutOfBoundsException");
		} catch (ArrayIndexOutOfBoundsException e) {
			assertThat("ArrayIndexOutOfBoundsException", e.getMessage(),
				CoreMatchers.anyOf(	CoreMatchers.equalTo("5"),
					CoreMatchers.equalTo("Index 5 out of bounds for length 4")));
		}
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.size()'
	 */
	@Test
	public void testSize() {
		Assertions.assertEquals(0, a0.size(), "size");
		Assertions.assertEquals(4, a1.size(), "size");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray'
	 */
	@Test
	public void testGetArray() {
		RealArrayTest.assertEquals("array", new double[] {}, a0, EPS);
		RealArrayTest.assertEquals("array", new double[] { 1., 2., 4., 6. },
				a1, EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.clearArray()'
	 */
	@Test
	public void testClearArray() {
		a1.clearArray();
		RealArrayTest.assertEquals("clear", new double[] { 0., 0., 0., 0. },
				a1, EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.getReverseArray()'
	 */
	@Test
	public void testGetReverseArray() {
		double[] d = a1.getReverseArray();
		DoubleTestBase.assertEquals("clear", new double[] { 6., 4., 2., 1. },
				d, EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.isEqualTo(RealArray)'
	 */
	@Test
	public void testIsEqualTo() {
		RealArray a = new RealArray("1 2 4 6");
		Assertions.assertTrue(a1.isEqualTo(a), "isEqualTo");
		a = new RealArray("1 2 4 6.1");
		Assertions.assertFalse(a1.isEqualTo(a), "isEqualTo");
		a = new RealArray("1 2 4");
		Assertions.assertFalse(a1.isEqualTo(a), "isEqualTo");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.equals(RealArray, double)'
	 */
	@Test
	public void testEqualsRealArrayDouble() {
		RealArray a = new RealArray("1 2 4 6");
		Assertions.assertTrue(a1.equals(a, EPS), "isEqualTo");
		a = new RealArray("1 2 4 6.1");
		Assertions.assertFalse(a1.equals(a, EPS), "isEqualTo");
		a = new RealArray("1.00002 1.99999 4.0000007 6.0001");
		Assertions.assertTrue(a1.equals(a, .001), "isEqualTo");
		a = new RealArray("1 2 4");
		Assertions.assertFalse(a1.equals(a, EPS), "isEqualTo");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.plus(RealArray)'
	 */
	@Test
	public void testPlus() {
		RealArray a2 = a1.plus(new RealArray("10 20 30 40"));
		RealArrayTest.assertEquals("plus", new double[] { 11.0, 22.0, 34.0,
				46.0 }, a2, EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.plusEquals(RealArray)'
	 */
	@Test
	public void testPlusEquals() {
		a1.plusEquals(new RealArray("10 20 30 40"));
		RealArrayTest.assertEquals("plus", new double[] { 11.0, 22.0, 34.0,
				46.0 }, a1, EPS);
	}

	/**
	 * calculate differences via filter
	 */
	@Test
	public void testCalculateDiferences() {
		RealArray a2 = a1.calculateDifferences();
		RealArrayTest.assertEquals("subtract", new double[] { 1.0, 2.0, 2.0 }, a2, EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.subtract(RealArray)'
	 */
	@Test
	public void testSubtract() {
		RealArray a2 = a1.subtract(new RealArray("10 20 30 40"));
		RealArrayTest.assertEquals("subtract", new double[] { -9.0, -18.0,
				-26.0, -34.0 }, a2, EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.subtractEquals(RealArray)'
	 */
	@Test
	public void testSubtractEquals() {
		a1.subtractEquals(new RealArray("10 20 30 40"));
		RealArrayTest.assertEquals("subtract", new double[] { -9.0, -18.0,
				-26.0, -34.0 }, a1, EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.negative()'
	 */
	@Test
	public void testNegative() {
		a1.negative();
		RealArrayTest.assertEquals("negative", new double[] { -1, -2, -4, -6 },
				a1, EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.addScalar(double)'
	 */
	@Test
	public void testAddScalar() {
		RealArray a = a1.addScalar(3.3);
		RealArrayTest.assertEquals("addScalar", new double[] { 4.3, 5.3, 7.3,
				9.3 }, a, EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.multiplyBy(double)'
	 */
	@Test
	public void testMultiplyBy() {
		RealArray a = a1.multiplyBy(1.1);
		RealArrayTest.assertEquals("multiplyBy", new double[] { 1.1, 2.2, 4.4,
				6.6 }, a, EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.setElementAt(int, double)'
	 */
	@Test
	public void testSetElementAt() {
		a1.setElementAt(2, 10.);
		RealArrayTest.assertEquals("setElement",
				new double[] { 1., 2., 10., 6. }, a1, EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.getSubArray(int, int)'
	 */
	@Test
	public void testGetSubArray() {
		RealArray a = a1.getSubArray(2, 3);
		RealArrayTest.assertEquals("subArray", new double[] { 4., 6. }, a, EPS);
		a = a1.getSubArray(2, 2);
		RealArrayTest.assertEquals("subArray", new double[] { 4. }, a, EPS);
		a = a1.getSubArray(0, 3);
		RealArrayTest.assertEquals("subArray", new double[] { 1., 2., 4., 6. },
				a, EPS);
		try {
			a = a1.getSubArray(0, 5);
			Assertions.fail("should always throw " + "ArrayIndexOutOfBoundsException");
		} catch (ArrayIndexOutOfBoundsException e) {
			assertThat("subArray ArrayIndexOutOfBoundsException", S_EMPTY + e,
					CoreMatchers.startsWith("java.lang.ArrayIndexOutOfBoundsException"));
		}
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.setElements(int, double[])'
	 */
	@Test
	public void testSetElements() {
		a1.setElements(1, new double[] { 10., 20. });
		RealArrayTest.assertEquals("setElement", new double[] { 1., 10., 20.,
				6. }, a1, EPS);
		try {
			a1.setElements(1, new double[] { 10., 20., 30., 40. });
			Assertions.fail("should always throw " + "ArrayIndexOutOfBoundsException");
		} catch (ArrayIndexOutOfBoundsException e) {
			Assertions.assertEquals("java.lang.ArrayIndexOutOfBoundsException: was 1 in 0-4",
					"" + e,
					"subArray ArrayIndexOutOfBoundsException");
		}
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.isClear()'
	 */
	@Test
	public void testIsClear() {
		Assertions.assertFalse(a1.isClear(), "isClear");
		a1.clearArray();
		Assertions.assertTrue(a1.isClear(), "isClear");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.setAllElements(double)'
	 */
	@Test
	public void testSetAllElements() {
		a1.setAllElements(10.);
		RealArrayTest.assertEquals("setElement", new double[] { 10., 10., 10.,
				10. }, a1, EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.sumAllElements()'
	 */
	@Test
	public void testSumAllElements() {
		Assertions.assertEquals(13., a1.sumAllElements(), EPS, "sum");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.absSumAllElements()'
	 */
	@Test
	public void testAbsSumAllElements() {
		RealArray a = new RealArray("-1 3 -11 14");
		Assertions.assertEquals(5., a.sumAllElements(), EPS, "sum");
		Assertions.assertEquals(29., a.absSumAllElements(), EPS, "absSum");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.innerProduct()'
	 */
	@Test
	public void testInnerProduct() {
		Assertions.assertEquals(57., a1.innerProduct(), EPS, "inner");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.dotProduct(RealArray)'
	 */
	@Test
	public void testDotProduct() {
		RealArray a = new RealArray("1 2 3 4");
		double d = a1.dotProduct(a);
		Assertions.assertEquals(41., d, EPS, "dot");
		a = new RealArray("1 2 3");
		try {
			a1.dotProduct(a);
			Assertions.fail("should always throw " + "ArrayIndexOutOfBoundsException");
		} catch (EuclidRuntimeException e) {
			Assertions.assertEquals("org.xmlcml.euclid.EuclidRuntimeException",
					"" + e, "dot");
		}
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.euclideanLength()'
	 */
	@Test
	public void testEuclideanLength() {
		double d = 0.0;
		d = a1.euclideanLength();
		Assertions.assertEquals(Math.sqrt(57.), d, EPS, "dot");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.rms()'
	 */
	@Test
	public void testRms() {
		double d = a1.rms();
		Assertions.assertEquals(3.7749172176, d, 1.0E-06, "rms");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.unitVector()'
	 */
	@Test
	public void testUnitVector() {
		RealArray v = a1.unitVector();
		RealArrayTest.assertEquals("unit vector", new double[] {
				0.13245323570650439, 0.26490647141300877, 0.5298129428260175,
				0.7947194142390264 }, v, 1.0E-10);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.cumulativeSum()'
	 */
	@Test
	public void testCumulativeSum() {
		RealArray a = a1.cumulativeSum();
		RealArrayTest.assertEquals("cumulative",
				new double[] { 1., 3., 7., 13. }, a, EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.applyFilter(RealArray)'
	 */
	@Test
	public void testApplyFilter() {
		RealArray gaussian = RealArray.getFilter(3, Filter.GAUSSIAN);
		RealArray raw = new RealArray(new double[] { 1., 2., 1., 2., 1., 5.,
				7., 9., 3., 2., 3., 1., 1. });
		RealArray filtered = raw.applyFilter(gaussian);
		double[] d = { 1.2205914829606295, 1.6385548625623205,
				1.3599647160591364, 1.6525823383375386, 1.9248605506188587,
				4.644183080224947, 6.958315953393569, 7.51440140346297,
				3.916469098605179, 2.384925497509336, 2.4518253377494292,
				1.3656309904274337, 1.010208785051181 };
		RealArrayTest.assertEquals("filtered", d, filtered, EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.trim(int, double)'
	 */
	@Test
	public void testTrim() {
		RealArray a = new RealArray("1.1 2.1 3 4 1.2 3.2 5 1 3");
		RealArray b = a.trim(Trim.ABOVE, 2.0);
		double[] d = { 1.1, 2.0, 2.0, 2.0, 1.2, 2.0, 2.0, 1.0, 2.0 };
		RealArrayTest.assertEquals("trim", d, b, EPS);
		b = a.trim(Trim.BELOW, 2.0);
		double[] dd = { 2.0, 2.1, 3.0, 4.0, 2.0, 3.2, 5.0, 2.0, 3.0 };
		RealArrayTest.assertEquals("trim", dd, b, EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.indexOfLargestElement()'
	 */
	@Test
	public void testIndexOfLargestElement() {
		Assertions.assertEquals(3, a1.indexOfLargestElement(), "largest");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.indexOfSmallestElement()'
	 */
	@Test
	public void testIndexOfSmallestElement() {
		Assertions.assertEquals(0, a1.indexOfSmallestElement(), "smallest");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.largestElement()'
	 */
	@Test
	public void testLargestElement() {
		Assertions.assertEquals(6., a1.largestElement(), EPS,"largest");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.getMax()'
	 */
	@Test
	public void testGetMax() {
		Assertions.assertEquals(6., a1.getMax(), EPS, "max");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.smallestElement()'
	 */
	@Test
	public void testSmallestElement() {
		Assertions.assertEquals(1., a1.smallestElement(), EPS,"smallest");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.getMin()'
	 */
	@Test
	public void testGetMin() {
		Assertions.assertEquals(1., a1.getMin(), EPS, "max");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.getRange()'
	 */
	@Test
	public void testGetRange() {
		RealRange range = a1.getRange();
		Assertions.assertEquals(1., range.getMin(), EPS, "range");
		Assertions.assertEquals(6., range.getMax(), EPS, "range");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.deleteElement(int)'
	 */
	@Test
	public void testDeleteElement() {
		a1.deleteElement(2);
		RealArrayTest.assertEquals("delete", new double[] { 1., 2., 6. }, a1,
				EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.deleteElements(int, int)'
	 */
	@Test
	public void testDeleteElementsIntInt() {
		RealArray a = new RealArray(a1);
		a.deleteElements(1, 2);
		RealArrayTest.assertEquals("delete", new double[] { 1., 6. }, a, EPS);
		a = new RealArray(a1);
		a.deleteElements(0, 3);
		RealArrayTest.assertEquals("delete", new double[] {}, a, EPS);
		a = new RealArray(a1);
		a.deleteElements(2, 2);
		RealArrayTest.assertEquals("delete", new double[] { 1., 2., 6. }, a,
				EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.insertElementAt(int,
	 * double)'
	 */
	@Test
	public void testInsertElementAt() {
		RealArray a = new RealArray(a1);
		a.insertElementAt(1, 30.);
		RealArrayTest.assertEquals("insert",
				new double[] { 1., 30., 2., 4., 6. }, a, EPS);
		a.insertElementAt(0, 20.);
		RealArrayTest.assertEquals("insert", new double[] { 20., 1., 30., 2.,
				4., 6. }, a, EPS);
		a.insertElementAt(6, 10.);
		RealArrayTest.assertEquals("insert", new double[] { 20., 1., 30., 2.,
				4., 6., 10. }, a, EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.insertArray(int, RealArray)'
	 */
	@Test
	public void testInsertArray() {
		a1.insertArray(1, new RealArray("44 55"));
		RealArrayTest.assertEquals("insert", new double[] { 1., 44., 55., 2.,
				4., 6. }, a1, EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.addElement(double)'
	 */
	@Test
	public void testAddElement() {
		a1.addElement(30.);
		RealArrayTest.assertEquals("insert",
				new double[] { 1., 2., 4., 6., 30. }, a1, EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.addArray(RealArray)'
	 */
	@Test
	public void testAddArray() {
		a1.addArray(new RealArray("5 16 7"));
		RealArrayTest.assertEquals("insert", new double[] { 1., 2., 4., 6., 5.,
				16., 7. }, a1, EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.getReorderedArray(IntSet)'
	 */
	@Test
	public void testGetReorderedArray() {
		IntSet intSet = new IntSet(new int[] { 3, 1, 0, 2 });
		RealArray a = null;
		a = a1.getReorderedArray(intSet);
		RealArrayTest.assertEquals("insert", new double[] { 6., 2., 1., 4. },
				a, EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.inRange(RealRange)'
	 */
	@Test
	public void testInRange() {
		RealRange range = new RealRange(1.3, 5.);
		IntSet intSet = a1.inRange(range);
		IntArray intArray = intSet.getIntArray();
		IntArrayTest.assertEquals("inrange", new int[] { 1, 2 }, intArray);
		intSet = a1.inRange(new RealRange(-3., 7.));
		IntArrayTest.assertEquals("inrange", new int[] { 0, 1, 2, 3 }, intSet
				.getIntArray());
		intSet = a1.inRange(new RealRange(4.5, 4.6));
		IntArrayTest
				.assertEquals("inrange", new int[] {}, intSet.getIntArray());
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.outOfRange(RealRange)'
	 */
	@Test
	public void testOutOfRange() {
		RealRange range = new RealRange(1.3, 5.);
		IntSet intSet = a1.outOfRange(range);
		IntArray intArray = intSet.getIntArray();
		IntArrayTest.assertEquals("inrange", new int[] { 0, 3 }, intArray);
		intSet = a1.outOfRange(new RealRange(-3., 7.));
		IntArrayTest
				.assertEquals("inrange", new int[] {}, intSet.getIntArray());
		intSet = a1.outOfRange(new RealRange(4.5, 4.6));
		IntArrayTest.assertEquals("inrange", new int[] { 0, 1, 2, 3 }, intSet
				.getIntArray());
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.getStringValues()'
	 */
	@Test
	public void testGetStringValues() {
		String[] ss = a1.getStringValues();
		StringTestBase.assertEquals("string values", new String[] { "1.0",
				"2.0", "4.0", "6.0" }, ss);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.sortAscending()'
	 */
	@Test
	public void testSortAscending() {
		RealArray ra = new RealArray("1 6 3 9 2 0");
		ra.sortAscending();
		RealArrayTest.assertEquals("sortAscending", new double[] { 0., 1., 2.,
				3., 6., 9. }, ra, EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.sortDescending()'
	 */
	@Test
	public void testSortDescending() {
		RealArray ra = new RealArray("1 6 3 9 2 0");
		ra.sortDescending();
		RealArrayTest.assertEquals("sortDescending", new double[] { 9., 6., 3.,
				2., 1., 0 }, ra, EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.reverse()'
	 */
	@Test
	public void testReverse() {
		RealArray ra = new RealArray("1 6 3 9 2 0");
		ra.reverse();
		RealArrayTest.assertEquals("reverse", new double[] { 0., 2., 9., 3.,
				6., 1. }, ra, EPS);
	}
	
	@Test
	public void testCreateReorderedArray() {
		RealArray ra = new RealArray(new double[]{3.0, 1.0, 5.0, 4.0, 7.0, 0.0});
		IntSet intSet = ra.indexSortAscending();
		Assertions.assertEquals("(5,1,0,3,2,4)", intSet.toString(), "sort");
		RealArray ra0 = ra.createReorderedArray(intSet);		
		Assertions.assertEquals("(0.0,1.0,3.0,4.0,5.0,7.0)", ra0.toString(), "sort");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.indexSortAscending()'
	 */
	@Test
	public void testIndexSortAscending() {
		RealArray ra = new RealArray("1 6 3 9 2 0");
		IntSet intSet = ra.indexSortAscending();
		IntArrayTest.assertEquals("sortAscending",
				new int[] { 5, 0, 4, 2, 1, 3 }, intSet.getIntArray());
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealArray.indexSortDescending()'
	 */
	@Test
	public void testIndexSortDescending() {
		RealArray ra = new RealArray("1 6 3 9 2 0");
		IntSet intSet = ra.indexSortDescending();
		IntArrayTest.assertEquals("sortDescending", new int[] { 3, 1, 2, 4, 0,
				5 }, intSet.getIntArray());
	}

	@Test
	public void testCreateScaledArray() {
		RealArray ra = new RealArray(new double[]{1., 2., 3.});
		RealArray ra1 = ra.createScaledArrayToRange(3., 7.);
		RealArrayTest.assertEquals("scale",
				new double[] {3., 5., 7.}, ra1, 0.001);
	}
	
	@Test
	public void testCreateScaledArray1() {
		RealArray ra = new RealArray(new double[]{1., 2., 3.});
		RealArray ra1 = ra.createScaledArrayToRange(-3., -7.);
		RealArrayTest.assertEquals("scale",
				new double[] {-3., -5., -7.}, ra1, 0.001);
	}
	
	@Test
	public void testCreateScaledArray0() {
		RealArray ra = new RealArray(new double[]{1., 2., 3.});
		RealArray ra1 = ra.createScaledArrayToRange(3., 3.);
		RealArrayTest.assertEquals("scale",
				new double[] {3., 3., 3.}, ra1, 0.001);
	}
	
	@Test
	public void testCreateScaledArray00() {
		RealArray ra = new RealArray(new double[]{1., 1., 1.});
		RealArray ra1 = ra.createScaledArrayToRange(3., 4.);
		Assertions.assertNull(ra1);
	}

	@Test
	public void testCreateScaledArray2() {
		RealArray ra = new RealArray(new double[]{1., 2., 3.});
		RealArray ra1 = ra.createScaledArrayToRange(0.5, 2.5, 100., 200.);
		RealArrayTest.assertEquals("scale",
				new double[] {125., 175., 225.}, ra1, 0.001);
	}
	
	@Test
	public void testCreateRealArrayIntArray() {
		IntArray intArray = new IntArray(new int[]{1, 2, 3});
		RealArray realArray = RealArray.createRealArray(intArray);
		RealArrayTest.assertEquals("integers",
				new double[] {1., 2., 3.}, realArray, 0.001);
	}
	@Test
	public void testCreateRealArrayIntArray1() {
		int[] ints = new int[]{1, 2, 3};
		RealArray realArray = RealArray.createRealArray(ints);
		RealArrayTest.assertEquals("integers",
				new double[] {1., 2., 3.}, realArray, 0.001);
	}
	

	@Test
	public void testIterator() {
		RealArray realArray = new RealArray(new double[]{0,1,2});
		Iterator<Double> realIterator = realArray.iterator();
		Assertions.assertTrue(realIterator.hasNext(), "start");
		Assertions.assertTrue(realIterator.hasNext(), "start");
		Assertions.assertTrue(realIterator.hasNext(), "start");
		Assertions.assertTrue(realIterator.hasNext(), "start");
		Assertions.assertEquals(0, (double) realIterator.next(), 0.001, "start");
		Assertions.assertEquals(1, (double) realIterator.next(), 0.001, "start");
		Assertions.assertTrue(realIterator.hasNext(), "after 1");
		Assertions.assertEquals(2, (double) realIterator.next(), 0.001, "after 1");
		Assertions.assertFalse(realIterator.hasNext(), "end");
		Assertions.assertNull(realIterator.next(), "after 2");
	}
	

	@Test
	public void testIterators() {
		RealArray realArray = new RealArray(new double[]{0,1,2});
		Iterator<Double> realIterator00 = realArray.iterator();
		Iterator<Double> realIterator01 = realArray.iterator();
		Assertions.assertTrue(realIterator00.hasNext(), "start");
		Assertions.assertEquals(0., (double) realIterator00.next(), 0.001, "start");
		Assertions.assertEquals(1., (double) realIterator00.next(), 0.001, "start");
		Assertions.assertEquals(0., (double) realIterator01.next(), 0.001, "start");
		Assertions.assertEquals(2., (double) realIterator00.next(), 0.001, "end0");
		Assertions.assertFalse(realIterator00.hasNext(), "end0");
		Assertions.assertTrue(realIterator01.hasNext(), "middle1");
		Assertions.assertNull(realIterator00.next(), "endo");
		Assertions.assertEquals(1., (double) realIterator01.next(), 0.001, "start");
	}

	@Test
	public void testSumProductOfAllElements() {
		RealArray ra = new RealArray(new double[]{1., 3., 4.});
		RealArray rb = new RealArray(new double[]{2., 5., 3.});
		Assertions.assertEquals(29., ra.sumProductOfAllElements(rb), 0.001, "sum");
	}
}
