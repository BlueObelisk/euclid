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

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.xmlcml.euclid.Real2;
import org.xmlcml.euclid.Real2Range;
import org.xmlcml.euclid.RealRange;

/**
 * test Real2Range.
 * 
 * @author pmr
 * 
 */
public class Real2RangeTest {

	Real2Range i2r0;

	Real2Range i2r1;

	Real2Range i2r2;

	/**
	 * setup.
	 * 
	 * @throws Exception
	 */
	@BeforeEach
	public void setUp() throws Exception {
		i2r0 = new Real2Range();
		i2r1 = new Real2Range(new RealRange(1.0, 2.0), new RealRange(1.0, 2.0));
		i2r2 = new Real2Range(new RealRange(1.0, 2.0), new RealRange(3.0, 4.0));
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2Range.Real2Range()'
	 */
	@Test
	public void testReal2Range() {
		Assertions.assertEquals("(NULL,NULL)", i2r0.toString(), "empty");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2Range.Real2Range(RealRange,
	 * RealRange)'
	 */
	@Test
	public void testReal2RangeRealRangeRealRange() {
		Assertions.assertEquals("((1.0,2.0),(3.0,4.0))", i2r2
				.toString(), "real range");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2Range.Real2Range(Real2Range)'
	 */
	@Test
	public void testReal2RangeReal2Range() {
		Real2Range ii = new Real2Range(i2r2);
		Assertions.assertEquals("((1.0,2.0),(3.0,4.0))", ii.toString(), "empty");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2Range.isValid()'
	 */
	@Test
	public void testIsValid() {
		Assertions.assertTrue(i2r2.isValid(), "valid");
		Assertions.assertFalse(i2r0.isValid(), "invalid");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2Range.isEqualTo(Real2Range)'
	 */
	@Test
	public void testIsEqualTo() {
		Assertions.assertTrue(i2r2.isEqualTo(i2r2, 0.001), "isEqual");
		Assertions.assertFalse(i2r2.isEqualTo(i2r1, 0.001), "isEqual");
		Assertions.assertFalse(i2r0.isEqualTo(i2r0, 0.001), "isEqual");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2Range.plus(Real2Range)'
	 */
	@Test
	public void testPlus() {
		Real2Range ix = new Real2Range(new RealRange(1.0, 4.0), new RealRange(
				11.0, 14.0));
		Real2Range iy = new Real2Range(new RealRange(2.0, 5.0), new RealRange(
				12.0, 15.0));
		Real2Range ii = ix.plus(iy);
		Assertions.assertEquals("((1.0,5.0),(11.0,15.0))", ii.toString(), "plus");
		iy = new Real2Range(new RealRange(2.0, 3.0), new RealRange(12.0, 13.0));
		ii = ix.plus(iy);
		Assertions.assertEquals("((1.0,4.0),(11.0,14.0))", ii.toString(), "plus");
		iy = new Real2Range(new RealRange(0.0, 8.0), new RealRange(10.0, 18.0));
		ii = ix.plus(iy);
		Assertions.assertEquals("((0.0,8.0),(10.0,18.0))", ii.toString(), "plus");
	}

	/**
	 * Test method for
	 * 'org.xmlcml.euclid.Real2Range.doubleersectionWith(Real2Range)'
	 */
	@Test
	public void testIntersectionWith() {
		Real2Range ix = new Real2Range(new RealRange(1.0, 4.0), new RealRange(
				11.0, 14.0));
		Real2Range iy = new Real2Range(new RealRange(2.0, 5.0), new RealRange(
				12.0, 15.0));
		Real2Range ii = ix.intersectionWith(iy);
		Assertions.assertEquals("((2.0,4.0),(12.0,14.0))", ii.toString(), "plus");
		iy = new Real2Range(new RealRange(2.0, 3.0), new RealRange(12.0, 13.0));
		ii = ix.intersectionWith(iy);
		Assertions.assertEquals("((2.0,3.0),(12.0,13.0))", ii.toString(), "plus");
		iy = new Real2Range(new RealRange(0.0, 8.0), new RealRange(10.0, 18.0));
		ii = ix.intersectionWith(iy);
		Assertions.assertEquals("((1.0,4.0),(11.0,14.0))", ii.toString(), "plus");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2Range.getXRange()'
	 */
	@Test
	public void testGetXRange() {
		Assertions.assertNull(i2r0.getXRange(), "getXRange");
		Assertions.assertEquals("(1.0,2.0)", i2r2.getXRange()
				.toString(), "getXRange");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2Range.getYRange()'
	 */
	@Test
	public void testGetYRange() {
		Assertions.assertNull(i2r0.getYRange(), "getXRange");
		Assertions.assertEquals("(3.0,4.0)", i2r2.getYRange()
				.toString(), "getXRange");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2Range.includes(Real2)'
	 */
	@Test
	public void testIncludesReal2() {
		Real2Range ix = new Real2Range(new RealRange(1.0, 4.0), new RealRange(
				11.0, 14.0));
		Assertions.assertTrue(ix.includes(new Real2(2.0, 12.0)), "include");
		Assertions.assertTrue(ix.includes(new Real2(1.0, 11.0)), "include");
		Assertions.assertTrue(ix.includes(new Real2(4.0, 14.0)), "include");
		Assertions.assertFalse(ix.includes(new Real2(1.0, 15.0)), "include");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2Range.includes(Real2Range)'
	 */
	@Test
	public void testIncludesReal2Range() {
		Real2Range ix = new Real2Range(new RealRange(1.0, 4.0), new RealRange(
				11.0, 14.0));
		Assertions.assertTrue(ix.includes(new Real2Range(new RealRange(
				2.0, 3.0), new RealRange(12.0, 13.0))), "include");
		Assertions.assertTrue(ix.includes(new Real2Range(new RealRange(
				1.0, 4.0), new RealRange(11.0, 14.0))), "include");
		Assertions.assertFalse(ix.includes(new Real2Range(new RealRange(
				0.0, 4.0), new RealRange(10.0, 14.0))), "include");
		Assertions.assertFalse(ix.includes(new Real2Range(new RealRange(
				2.0, 5.0), new RealRange(12.0, 15.0))), "include");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2Range.add(Real2)'
	 */
	@Test
	public void testAdd() {
		Real2Range ii = new Real2Range(new RealRange(1.0, 4.0), new RealRange(
				11.0, 14.0));
		Assertions.assertEquals("((1.0,4.0),(11.0,14.0))", ii.toString(), "plus");
		Real2 i2 = new Real2(2.0, 12.0);
		ii.add(i2);
		Assertions.assertEquals("((1.0,4.0),(11.0,14.0))", ii.toString(), "plus");
		i2 = new Real2(0.0, 15.0);
		ii.add(i2);
		Assertions.assertEquals("((0.0,4.0),(11.0,15.0))", ii.toString(), "plus");
		i2 = new Real2(8.0, 7.0);
		ii.add(i2);
		Assertions.assertEquals("((0.0,8.0),(7.0,15.0))", ii.toString(), "plus");
	}

	@Test
	public void testIsHorizontal() {
		Real2Range r2r = new Real2Range(new RealRange(0., 200.), new RealRange(0., 0.5));
		Assertions.assertTrue(r2r.isHorizontal(), "horizontal");
		Assertions.assertFalse(r2r.isVertical(), "vertical");
	}

	@Test
	public void testIsHorizontal1() {
		Real2Range r2r = new Real2Range(new RealRange(0., 200.), new RealRange(0., 200.));
		Assertions.assertFalse(r2r.isHorizontal(), "horizontal");
		Assertions.assertFalse(r2r.isVertical(), "vertical");
	}

	@Test
	public void testHorizontalVerticalRatio() {
		Real2Range r2r = new Real2Range(new RealRange(0., 100.), new RealRange(0., 1.));
		Assertions.assertTrue(r2r.isHorizontal(), "horizontal");
		Assertions.assertEquals(100., r2r.getHorizontalVerticalRatio(), 0.001, "aspect ratio");
	}
	
	@Test
	public void testIsContainedIn() {
		List<Real2Range> r2rList = new ArrayList<Real2Range>();
		Real2Range box = new Real2Range(new RealRange(50, 60),new RealRange(70, 80));
		r2rList.add(new Real2Range(new RealRange(0, 30),new RealRange(0, 100)));
		Assertions.assertFalse(box.isContainedInAnyRange(r2rList));
		r2rList.add(new Real2Range(new RealRange(0, 100),new RealRange(0, 30)));
		Assertions.assertFalse(box.isContainedInAnyRange(r2rList));
		r2rList.add(new Real2Range(new RealRange(40, 80),new RealRange(40, 80)));
		Assertions.assertTrue(box.isContainedInAnyRange(r2rList));
	}
	
	@Test
	public void testArea() {
		Real2Range r2r = new Real2Range(new RealRange(1.0, 4.0), new RealRange(
				11.0, 24.0));
		Assertions.assertEquals(39.0, (double) r2r.calculateArea(), 0.01, "area");
	}
	
	@Test
	@Disabled //null in constructor fails
	public void testAreaNull() {
		Real2Range r2r = new Real2Range(null, new RealRange(
				11.0, 24.0));
		Assertions.assertNull(r2r.calculateArea(), "area");
	}
}
