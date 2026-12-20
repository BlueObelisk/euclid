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

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.xmlcml.euclid.Int2;
import org.xmlcml.euclid.Int2Range;
import org.xmlcml.euclid.IntRange;

/**
 * test Int2Range
 * 
 * @author pmr
 * 
 */
public class Int2RangeTest {

	Int2Range i2r0;

	Int2Range i2r1;

	Int2Range i2r2;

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
		i2r0 = new Int2Range();
		i2r1 = new Int2Range(new IntRange(1, 2), new IntRange(1, 2));
		i2r2 = new Int2Range(new IntRange(1, 2), new IntRange(3, 4));
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Int2Range.Int2Range()'
	 */
	@Test
	public void testInt2Range() {
		Assertions.assertEquals("(NULL,NULL)", i2r0.toString(), "empty");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Int2Range.Int2Range(IntRange,
	 * IntRange)'
	 */
	@Test
	public void testInt2RangeIntRangeIntRange() {
		Assertions.assertEquals("((1,2),(3,4))", i2r2.toString(), "empty");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Int2Range.Int2Range(Int2Range)'
	 */
	@Test
	public void testInt2RangeInt2Range() {
		Int2Range ii = new Int2Range(i2r2);
		Assertions.assertEquals("((1,2),(3,4))", ii.toString(), "empty");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Int2Range.isValid()'
	 */
	@Test
	public void testIsValid() {
		Assertions.assertTrue(i2r2.isValid(), "valid");
		Assertions.assertFalse(i2r0.isValid(), "invalid");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Int2Range.isEqualTo(Int2Range)'
	 */
	@Test
	public void testIsEqualTo() {
		Assertions.assertTrue(i2r2.isEqualTo(i2r2), "isEqual");
		Assertions.assertFalse(i2r2.isEqualTo(i2r1), "isEqual");
		Assertions.assertFalse(i2r0.isEqualTo(i2r0), "isEqual");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Int2Range.plus(Int2Range)'
	 */
	@Test
	public void testPlus() {
		Int2Range ix = new Int2Range(new IntRange(1, 4), new IntRange(11, 14));
		Int2Range iy = new Int2Range(new IntRange(2, 5), new IntRange(12, 15));
		Int2Range ii = ix.plus(iy);
		Assertions.assertEquals("((1,5),(11,15))", ii.toString(), "plus");
		iy = new Int2Range(new IntRange(2, 3), new IntRange(12, 13));
		ii = ix.plus(iy);
		Assertions.assertEquals("((1,4),(11,14))", ii.toString(), "plus");
		iy = new Int2Range(new IntRange(0, 8), new IntRange(10, 18));
		ii = ix.plus(iy);
		Assertions.assertEquals("((0,8),(10,18))", ii.toString(), "plus");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Int2Range.intersectionWith(Int2Range)'
	 */
	@Test
	public void testIntersectionWith() {
		Int2Range ix = new Int2Range(new IntRange(1, 4), new IntRange(11, 14));
		Int2Range iy = new Int2Range(new IntRange(2, 5), new IntRange(12, 15));
		Int2Range ii = ix.intersectionWith(iy);
		Assertions.assertEquals("((2,4),(12,14))", ii.toString(), "plus");
		iy = new Int2Range(new IntRange(2, 3), new IntRange(12, 13));
		ii = ix.intersectionWith(iy);
		Assertions.assertEquals("((2,3),(12,13))", ii.toString(), "plus");
		iy = new Int2Range(new IntRange(0, 8), new IntRange(10, 18));
		ii = ix.intersectionWith(iy);
		Assertions.assertEquals("((1,4),(11,14))", ii.toString(), "plus");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Int2Range.getXRange()'
	 */
	@Test
	public void testGetXRange() {
		Assertions.assertEquals("NULL", i2r0.getXRange().toString(), "getXRange");
		Assertions.assertEquals("(1,2)", i2r2.getXRange().toString(), "getXRange");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Int2Range.getYRange()'
	 */
	@Test
	public void testGetYRange() {
		Assertions.assertEquals("NULL", i2r0.getYRange().toString(), "getXRange");
		Assertions.assertEquals("(3,4)", i2r2.getYRange().toString(), "getXRange");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Int2Range.includes(Int2)'
	 */
	@Test
	public void testIncludesInt2() {
		Int2Range ix = new Int2Range(new IntRange(1, 4), new IntRange(11, 14));
		Assertions.assertTrue(ix.includes(new Int2(2, 12)), "include");
		Assertions.assertTrue(ix.includes(new Int2(1, 11)), "include");
		Assertions.assertTrue(ix.includes(new Int2(4, 14)), "include");
		Assertions.assertFalse(ix.includes(new Int2(1, 15)), "include");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Int2Range.includes(Int2Range)'
	 */
	@Test
	public void testIncludesInt2Range() {
		Int2Range ix = new Int2Range(new IntRange(1, 4), new IntRange(11, 14));
		Assertions.assertTrue(ix.includes(new Int2Range(new IntRange(2,
				3), new IntRange(12, 13))), "include");
		Assertions.assertTrue(ix.includes(new Int2Range(new IntRange(1,
				4), new IntRange(11, 14))), "include");
		Assertions.assertFalse(ix.includes(new Int2Range(new IntRange(0,
				4), new IntRange(10, 14))), "include");
		Assertions.assertFalse(ix.includes(new Int2Range(new IntRange(2,
				5), new IntRange(12, 15))), "include");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Int2Range.add(Int2)'
	 */
	@Test
	public void testAdd() {
		Int2Range ii = new Int2Range(new IntRange(1, 4), new IntRange(11, 14));
		Assertions.assertEquals("((1,4),(11,14))", ii.toString(), "plus");
		Int2 i2 = new Int2(2, 12);
		ii.add(i2);
		Assertions.assertEquals("((1,4),(11,14))", ii.toString(), "plus");
		i2 = new Int2(0, 15);
		ii.add(i2);
		Assertions.assertEquals("((0,4),(11,15))", ii.toString(), "plus");
		i2 = new Int2(8, 7);
		ii.add(i2);
		Assertions.assertEquals("((0,8),(7,15))", ii.toString(), "plus");
	}

}
