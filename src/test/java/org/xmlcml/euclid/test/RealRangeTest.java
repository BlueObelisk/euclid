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

import static org.xmlcml.euclid.EC.EPS;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.xmlcml.euclid.IntRange;
import org.xmlcml.euclid.RealRange;

/**
 * tests RealRange.
 * 
 * @author pmr
 * 
 */
public class RealRangeTest {
	@SuppressWarnings("unused")
	private static Logger LOG = LoggerFactory.getLogger(RealRangeTest.class);
	
	RealRange r0;
	RealRange r1;
	RealRange r2;

	/**
	 * tests equality of ranges.
	 * 
	 * @param msg
	 *            message
	 * @param ref
	 * @param r
	 * @param epsilon
	 */
	public static void assertEquals(String msg, RealRange ref, RealRange r,
			double epsilon) {
		Assertions.assertEquals(r.getMin(), ref.getMin(), epsilon, msg + " min");
		Assertions.assertEquals(r.getMax(), ref.getMax(), epsilon, msg + " max");
	}

	/**
	 * setup.
	 * 
	 * @throws Exception
	 */
	@BeforeEach
	public void setUp() throws Exception {
		r0 = new RealRange();
		r1 = new RealRange(1.0, 1.0);
		r2 = new RealRange(1.0, 3.0);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealRange.RealRange()'
	 */
	@Test
	public void testRealRange() {
		Assertions.assertEquals("NULL", r0.toString(), "empty");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealRange.RealRange(double, double)'
	 */
	@Test
	public void testRealRangeRealReal() {
		Assertions.assertEquals("(1.0,1.0)", r1.toString(), "i1");
		Assertions.assertEquals("(1.0,3.0)", r2.toString(), "i2");

	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealRange.RealRange(RealRange)'
	 */
	@Test
	public void testRealRangeRealRange() {
		RealRange ii = new RealRange(r2);
		Assertions.assertEquals("(1.0,3.0)", ii.toString(), "ii");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealRange.isValid()'
	 */
	@Test
	public void testIsValid() {
		Assertions.assertTrue(r2.isValid(), "valid");
		Assertions.assertFalse(r0.isValid(), "invalid");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealRange.isEqualTo(RealRange)'
	 */
	@Test
	public void testIsEqualTo() {
		Assertions.assertTrue(r2.isEqualTo(r2, 0.001), "equal");
		Assertions.assertFalse(r2.isEqualTo(r0, 0.001), "equal");
		Assertions.assertFalse(r0.isEqualTo(r0, 0.001), "equal");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealRange.plus(RealRange)'
	 */
	@Test
	public void testPlus() {
		RealRange ix = new RealRange(1.0, 4.0);
		RealRange iy = new RealRange(2.0, 3.0);
		RealRange ii = ix.plus(iy);
		Assertions.assertEquals("(1.0,4.0)", ii.toString(), "ii");
		iy = new RealRange(0, 2);
		ii = ix.plus(iy);
		Assertions.assertEquals("(0.0,4.0)", ii.toString(), "ii");
		iy = new RealRange(2.0, 6.0);
		ii = ix.plus(iy);
		Assertions.assertEquals("(1.0,6.0)", ii.toString(), "ii");
		iy = new RealRange();
		ii = ix.plus(iy);
		Assertions.assertEquals("(1.0,4.0)", ii.toString(), "ii");
		//
		RealRange r1 = new RealRange(-1,2);
		RealRange r2 = new RealRange(-3,-4); // invalid
		RealRange r = r1.plus(r2);
		Assertions.assertTrue(r.isEqualTo(new RealRange(-1, 2), 0.0001), "r1+r2");
		
		r1 = new RealRange(-1,2);
		r2 = new RealRange(-4,-3); // invalid
		r = r1.plus(r2);
		Assertions.assertTrue(r.isEqualTo(new RealRange(-4, 2), 0.0001), "r1+r2");
		
		r1 = new RealRange(-1,2);
		r2 = new RealRange(-4,3); // invalid
		r = r1.plus(r2);
		Assertions.assertTrue(r.isEqualTo(new RealRange(-4, 3), 0.0001), "r1+r2");
	}

	/**
	 * Test method for
	 * 'org.xmlcml.euclid.RealRange.doubleersectionWith(RealRange)'
	 */
	@Test
	public void testIntsectionWith() {
		RealRange ix = new RealRange(1.0, 4.0);
		RealRange iy = new RealRange(2.0, 3.0);
		RealRange ii = ix.intersectionWith(iy);
		Assertions.assertEquals("(2.0,3.0)", ii.toString(), "ii");
		iy = new RealRange(0.0, 2.0);
		ii = ix.intersectionWith(iy);
		Assertions.assertEquals("(1.0,2.0)", ii.toString(), "ii");
		iy = new RealRange(2.0, 6.0);
		ii = ix.intersectionWith(iy);
		Assertions.assertEquals("(2.0,4.0)", ii.toString(), "ii");
		iy = new RealRange();
		ii = ix.intersectionWith(iy);
		Assertions.assertNull(ii, "ii");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealRange.getMin()'
	 */
	@Test
	public void testGetMin() {
		Assertions.assertEquals(1.0, r2.getMin(), EPS, "min");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealRange.getMax()'
	 */
	@Test
	public void testGetMax() {
		Assertions.assertEquals(3.0, r2.getMax(), EPS, "max");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealRange.getRange()'
	 */
	@Test
	public void testGetRange() {
		Assertions.assertEquals(2.0, r2.getRange(), EPS, "range");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealRange.includes(RealRange)'
	 */
	@Test
	public void testIncludesRealRange() {
		Assertions.assertTrue(r2.includes(new RealRange(2.0, 3.0)), "includes");
		Assertions.assertFalse(r2.includes(new RealRange(0.0, 3.0)), "includes");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealRange.includes(double)'
	 */
	@Test
	public void testIncludesReal() {
		Assertions.assertTrue(r2.includes(1.0), "includes");
		Assertions.assertFalse(r2.includes(0.0), "includes");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealRange.contains(double)'
	 */
	@Test
	public void testContains() {
		Assertions.assertTrue(r2.contains(1.0), "contains");
		Assertions.assertFalse(r2.contains(0.0), "contains");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealRange.add(double)'
	 */
	@Test
	public void testAdd() {
		r2.add(2);
		Assertions.assertEquals("(1.0,3.0)", r2.toString(), "ii");
		r2.add(0);
		Assertions.assertEquals("(0.0,3.0)", r2.toString(), "ii");
		r2.add(9);
		Assertions.assertEquals("(0.0,9.0)", r2.toString(), "ii");
	}

	/**
	 * test getting a random variate. tests limits only
	 */
	@Test
	public void testGetRandomVariate() {
		RealRange range = new RealRange(10, 20);
		double sum = 0.0;
		for (int i = 0; i < 100; i++) {
			double d = range.getRandomVariate();
			Assertions.assertTrue(d >= 10. && d <= 20., "limit: ");
			sum += d;
		}
		// LOG.debug(sum);
		// crude check
		Assertions.assertTrue(sum > 1400 && sum < 1600, "distribution");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.RealRange.RealRange(IntRange)'
	 */
	@Test
	public void testRealRangeIntRange() {
		RealRange r = new RealRange(new IntRange(1, 2));
		Assertions.assertEquals("(1.0,2.0)", r.toString(), "int");
	}

}
