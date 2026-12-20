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

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.xmlcml.euclid.IntRange;

/**
 * test IntRange
 * 
 * @author pmr
 * 
 */
public class IntRangeTest {

	IntRange i0;
	IntRange i1;
	IntRange i2;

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
		i0 = new IntRange();
		i1 = new IntRange(1, 1);
		i2 = new IntRange(1, 3);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.IntRange.IntRange()'
	 */
	@Test
	public void testIntRange() {
		Assertions.assertEquals("NULL", i0.toString(), "empty");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.IntRange.IntRange(int, int)'
	 */
	@Test
	public void testIntRangeIntInt() {
		Assertions.assertEquals("(1,1)", i1.toString(), "i1");
		Assertions.assertEquals("(1,3)", i2.toString(), "i2");

	}

	/**
	 * Test method for 'org.xmlcml.euclid.IntRange.IntRange(IntRange)'
	 */
	@Test
	public void testIntRangeIntRange() {
		IntRange ii = new IntRange(i2);
		Assertions.assertEquals("(1,3)", ii.toString(), "ii");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.IntRange.isValid()'
	 */
	@Test
	public void testIsValid() {
		Assertions.assertTrue(i2.isValid(), "valid");
		Assertions.assertFalse(i0.isValid(), "invalid");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.IntRange.isEqualTo(IntRange)'
	 */
	@Test
	public void testIsEqualTo() {
		Assertions.assertTrue(i2.isEqualTo(i2), "equal");
		Assertions.assertFalse(i2.isEqualTo(i0), "equal");
		Assertions.assertFalse(i0.isEqualTo(i0), "equal");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.IntRange.plus(IntRange)'
	 */
	@Test
	public void testPlus() {
		IntRange ix = new IntRange(1, 4);
		IntRange iy = new IntRange(2, 3);
		IntRange ii = ix.plus(iy);
		Assertions.assertEquals("(1,4)", ii.toString(), "ii");
		iy = new IntRange(0, 2);
		ii = ix.plus(iy);
		Assertions.assertEquals("(0,4)", ii.toString(), "ii");
		iy = new IntRange(2, 6);
		ii = ix.plus(iy);
		Assertions.assertEquals("(1,6)", ii.toString(), "ii");
		iy = new IntRange();
		ii = ix.plus(iy);
		Assertions.assertEquals("(1,4)", ii.toString(), "ii");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.IntRange.intersectionWith(IntRange)'
	 */
	@Test
	public void testIntersectionWith() {
		IntRange ix = new IntRange(1, 4);
		IntRange iy = new IntRange(2, 3);
		IntRange ii = ix.intersectionWith(iy);
		Assertions.assertEquals("(2,3)", ii.toString(), "ii");
		iy = new IntRange(0, 2);
		ii = ix.intersectionWith(iy);
		Assertions.assertEquals("(1,2)", ii.toString(), "ii");
		iy = new IntRange(2, 6);
		ii = ix.intersectionWith(iy);
		Assertions.assertEquals("(2,4)", ii.toString(), "ii");
		iy = new IntRange();
		ii = ix.intersectionWith(iy);
		Assertions.assertEquals("NULL", ii.toString(), "ii");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.IntRange.getMin()'
	 */
	@Test
	public void testGetMin() {
		Assertions.assertEquals(1, i2.getMin(), "min");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.IntRange.getMax()'
	 */
	@Test
	public void testGetMax() {
		Assertions.assertEquals(3, i2.getMax(), "max");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.IntRange.getRange()'
	 */
	@Test
	public void testGetRange() {
		Assertions.assertEquals(2, i2.getRange(), "range");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.IntRange.includes(IntRange)'
	 */
	@Test
	public void testIncludesIntRange() {
		Assertions.assertTrue(i2.includes(new IntRange(2, 3)), "includes");
		Assertions.assertFalse(i2.includes(new IntRange(0, 3)), "includes");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.IntRange.includes(int)'
	 */
	@Test
	public void testIncludesInt() {
		Assertions.assertTrue(i2.includes(1), "includes");
		Assertions.assertFalse(i2.includes(0), "includes");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.IntRange.contains(int)'
	 */
	@Test
	public void testContains() {
		Assertions.assertTrue(i2.contains(1), "contains");
		Assertions.assertFalse(i2.contains(0), "contains");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.IntRange.add(int)'
	 */
	@Test
	public void testAdd() {
		i2.add(2);
		Assertions.assertEquals("(1,3)", i2.toString(), "ii");
		i2.add(0);
		Assertions.assertEquals("(0,3)", i2.toString(), "ii");
		i2.add(9);
		Assertions.assertEquals("(0,9)", i2.toString(), "ii");
	}
	
	/** midpoint
	 * 
	 */
	@Test
	public void testMidPoint() {
		Assertions.assertEquals(0, i0.getMidPoint(), "mid");
		Assertions.assertEquals(1, i1.getMidPoint(), "mid");
		Assertions.assertEquals(2, i2.getMidPoint(), "mid");
	}

	@Test
	public void testCanJoin() {
		IntRange range = new IntRange(1,5);
		Assertions.assertTrue(range.canJoin(new IntRange(5,8), 0));
		Assertions.assertTrue(range.canJoin(new IntRange(5,8), 1));
		// gap
		Assertions.assertFalse(range.canJoin(new IntRange(6,8), 0));
		// allowed tolerance
		Assertions.assertTrue(range.canJoin(new IntRange(6,8), 1));
		// overlap too large
		Assertions.assertFalse(range.canJoin(new IntRange(3,8), 1));
		// included
		Assertions.assertFalse(range.canJoin(new IntRange(3,5), 1));
		Assertions.assertFalse(range.canJoin(new IntRange(1,5), 1));
	}
	
	/** join ranges
	 * 
	 * 
[(269,364) x 6, (478,554) x 6, (420,478) x 6, (364,420) x 6, (151,269) x 6]
	 */
	@Test
	public void testJoinRanges1() {
		List<IntRange> rangeList = Arrays.asList(
				new IntRange[] {
						new IntRange(269,364),
						new IntRange(478,554),
						new IntRange(420,478),
						new IntRange(364,420),
						new IntRange(151,269),
				});
		String rangeListString = "[(269,364), (478,554), (420,478), (364,420), (151,269)]";
		Assertions.assertEquals(rangeListString,  rangeList.toString());
		List<IntRange> totalList = IntRange.joinRanges(rangeList, 0);
		Assertions.assertEquals(1,  totalList.size());
		Assertions.assertEquals("(151,554)",  totalList.get(0).toString());
		Assertions.assertEquals(rangeListString,  rangeList.toString());
		
	}
	
	/** join ranges
	 * 
	 * 
// this has a gap (241-242)
[(253,265) x 6, (276,288) x 6, (242,253) x 6, (265,276) x 6, (222,241) x 6]
	 */
	@Test
	public void testJoinRanges2() {
		List<IntRange> intRangeList = Arrays.asList(
				new IntRange[] {
						new IntRange(253,265),
						new IntRange(276,288),
						new IntRange(242,253),
						new IntRange(265,276),
						new IntRange(222,241),
				});
		List<IntRange> totalList = IntRange.joinRanges(intRangeList, 0);
		Assertions.assertEquals(2,  totalList.size());
		Assertions.assertEquals("(222,241)",  totalList.get(0).toString());
		Assertions.assertEquals("(242,288)",  totalList.get(1).toString());
		// allow a tolerance
		totalList = IntRange.joinRanges(intRangeList, 1);
		Assertions.assertEquals(1,  totalList.size());
		Assertions.assertEquals("(222,288)",  totalList.get(0).toString());
		
	}
}
