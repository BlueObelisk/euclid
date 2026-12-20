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
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.xmlcml.euclid.RealRange;
import org.xmlcml.euclid.RealRangeList;

/** tests RealRangeList.
 * 
 * @author pm286
 *
 */
public class RealRangeListTest {

	private final static Logger LOG = LoggerFactory.getLogger(RealRangeListTest.class);
	
	@Test
	public void testAddInitialRange() {
		RealRangeList realRangeList = new RealRangeList();
		Assertions.assertEquals(0, realRangeList.size(), "initial size");
		RealRange range = new RealRange(3., 5.);
		int result = realRangeList.addRange(range);
		Assertions.assertEquals(0, result, "initial");
		Assertions.assertEquals(1, realRangeList.size(), "new size");
	}
		
	@Test
	public void testAddHighest() {
		RealRangeList realRangeList = new RealRangeList();
		RealRange range = new RealRange(3., 5.);
		int result = realRangeList.addRange(range);
		Assertions.assertTrue(range.isEqualTo(realRangeList.get(0), 0.01), "range");
		range = new RealRange(7., 10.);
		result = realRangeList.addRange(range);
		Assertions.assertEquals(1, result, "highest");
		Assertions.assertEquals(2, realRangeList.size(), "new size");
		Assertions.assertTrue(range.isEqualTo(realRangeList.get(1), 0.01), "range");
	}

	@Test
	public void testAddLowest() {
		RealRangeList realRangeList = new RealRangeList();
		RealRange range = new RealRange(13., 15.);
		int result = realRangeList.addRange(range);
		Assertions.assertTrue(range.isEqualTo(realRangeList.get(0), 0.01), "range");
		range = new RealRange(7., 10.);
		result = realRangeList.addRange(range);
		Assertions.assertEquals(0, result, "lowest");
		Assertions.assertEquals(2, realRangeList.size(), "new size");
		Assertions.assertTrue(range.isEqualTo(realRangeList.get(0), 0.01), "range0");
		Assertions.assertTrue(new RealRange(13., 15.).isEqualTo(realRangeList.get(1), 0.01), "range1");
	}

	@Test
	public void testToString() {
		RealRangeList realRangeList = new RealRangeList();
		realRangeList.addRange(new RealRange(13., 15.));
		realRangeList.addRange(new RealRange(7., 10.));
		Assertions.assertEquals("[(7.0,10.0), (13.0,15.0)]", realRangeList.toString(), "string");
	}

	@Test
	public void testAddMiddleNoOverlap() {
		RealRangeList realRangeList = new RealRangeList();
		realRangeList.addRange(new RealRange(3., 5.));
		realRangeList.addRange(new RealRange(8., 10.));
		realRangeList.addRange(new RealRange(13., 15.));
		realRangeList.addRange(new RealRange(18., 20.));
		Assertions.assertEquals("[(3.0,5.0), (8.0,10.0), (13.0,15.0), (18.0,20.0)]", realRangeList.toString(), "string");
		int result = realRangeList.addRange(new RealRange(6., 7.));
		Assertions.assertEquals(1, result, "insert");
		Assertions.assertEquals("[(3.0,5.0), (6.0,7.0), (8.0,10.0), (13.0,15.0), (18.0,20.0)]", realRangeList.toString(), "string");
		result = realRangeList.addRange(new RealRange(11., 12.));
		Assertions.assertEquals(3, result, "insert");
		Assertions.assertEquals("[(3.0,5.0), (6.0,7.0), (8.0,10.0), (11.0,12.0), (13.0,15.0), (18.0,20.0)]", realRangeList.toString(), "string");
	}

	@Test
	public void testAddRandomOrderNoOverlap() {
		RealRangeList realRangeList = new RealRangeList();
		realRangeList.addRange(new RealRange(13., 15.));
		realRangeList.addRange(new RealRange(3., 5.));
		realRangeList.addRange(new RealRange(18., 20.));
		realRangeList.addRange(new RealRange(8., 10.));
		Assertions.assertEquals("[(3.0,5.0), (8.0,10.0), (13.0,15.0), (18.0,20.0)]", realRangeList.toString(), "string");
	}


	@Test
	public void testAddOverlapAbove() {
		RealRangeList realRangeList = new RealRangeList();
		realRangeList.addRange(new RealRange(3., 5.));
		RealRange range = new RealRange(4., 6.);
		realRangeList.addRange(range);
		Assertions.assertEquals("[(3.0,6.0)]", realRangeList.toString(), "string");
	}

	@Test
	public void testAddOverlapBelow() {
		RealRangeList realRangeList = new RealRangeList();
		realRangeList.addRange(new RealRange(4., 6.));
		RealRange range = new RealRange(3., 5.);
		realRangeList.addRange(range);
		Assertions.assertEquals("[(3.0,6.0)]", realRangeList.toString(), "string");
	}

	@Test
	public void testAddOverlapMiddle() {
		RealRangeList realRangeList = new RealRangeList();
		realRangeList.addRange(new RealRange(1., 2.));
		realRangeList.addRange(new RealRange(4., 6.));
		RealRange range = new RealRange(3., 5.);
		realRangeList.addRange(range);
		Assertions.assertEquals("[(1.0,2.0), (3.0,6.0)]", realRangeList.toString(), "string");
	}

	@Test
	public void testAddOverlapMiddleDown() {
		RealRangeList realRangeList = new RealRangeList();
		realRangeList.addRange(new RealRange(0., 2.));
		realRangeList.addRange(new RealRange(4., 6.));
		RealRange range = new RealRange(1., 3.);
		realRangeList.addRange(range);
		Assertions.assertEquals("[(0.0,3.0), (4.0,6.0)]", realRangeList.toString(), "string");
	}

	@Test
	public void testAddMultipleOverlap() {
		RealRangeList realRangeList = new RealRangeList();
		realRangeList.addRange(new RealRange(0., 2.));
		realRangeList.addRange(new RealRange(4., 5.));
		realRangeList.addRange(new RealRange(6., 7.));
		realRangeList.addRange(new RealRange(8., 9.));
		//
		RealRange range = new RealRange(3.0, 6.5);
		realRangeList.addRange(range);
		// [(0.0,2.0), (3.0,7.0), (6.0,7.0), (8.0,9.0)]
		Assertions.assertEquals("[(0.0,2.0), (3.0,7.0), (8.0,9.0)]", realRangeList.toString(), "string");
	}

	@Test
	public void testAddMultipleOverlap1() {
		RealRangeList realRangeList = new RealRangeList();
		realRangeList.addRange(new RealRange(0., 2.));
		realRangeList.addRange(new RealRange(4., 5.));
		realRangeList.addRange(new RealRange(6., 7.));
		realRangeList.addRange(new RealRange(8., 9.));
		realRangeList.addRange(new RealRange(10., 11.));
		//
		RealRange range = new RealRange(3.0, 8.5);
		realRangeList.addRange(range);
		//[(0.0,2.0), (3.0,9.0), (6.0,7.0), (8.0,9.0), (10.0,11.0)]
		Assertions.assertEquals("[(0.0,2.0), (3.0,9.0), (10.0,11.0)]", realRangeList.toString(), "string");
	}

	@Test
	public void testAddLowerEnd() {
		RealRangeList realRangeList = new RealRangeList();
		realRangeList.addRange(new RealRange(68.0,101.0));
		RealRange range = new RealRange(68.0,78.0);
		realRangeList.addRange(range);
		Assertions.assertEquals("[(68.0,101.0)]", realRangeList.toString(), "string");
	}

}
