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
import org.xmlcml.euclid.Point3;
import org.xmlcml.euclid.Real3Range;
import org.xmlcml.euclid.RealRange;
import org.xmlcml.euclid.Transform3;
import org.xmlcml.euclid.Axis.Axis3;

/**
 * test Real3Range.
 * 
 * @author pmr
 * 
 */
public class Real3RangeTest {

	Real3Range r0 = null;

	Real3Range r1 = null;

	/**
	 * setup.
	 * 
	 * @throws Exception
	 */
	@BeforeEach
	public void setUp() throws Exception {
		r0 = new Real3Range();
		r1 = new Real3Range(new RealRange(1., 2.), new RealRange(3., 4.),
				new RealRange(5., 6.));
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real3Range.Real3Range()'
	 */
	@Test
	public void testReal3Range() {
		Assertions.assertEquals("(NULL,NULL,NULL)", r0.toString(), "real3");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real3Range.Real3Range(RealRange,
	 * RealRange, RealRange)'
	 */
	@Test
	public void testReal3RangeRealRangeRealRangeRealRange() {
		Assertions.assertEquals("((1.0,2.0),(3.0,4.0),(5.0,6.0))", r1
				.toString(), "real3");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real3Range.Real3Range(Real3Range)'
	 */
	@Test
	public void testReal3RangeReal3Range() {
		Real3Range rr = new Real3Range(r1);
		Assertions.assertEquals("((1.0,2.0),(3.0,4.0),(5.0,6.0))", rr
				.toString(), "real3");
	}

	/**
	 * test ranges for equality.
	 * 
	 * @param msg
	 * @param r3ref
	 * @param r3
	 * @param epsilon
	 */
	public static void assertEquals(String msg, Real3Range r3ref,
			Real3Range r3, double epsilon) {
		RealRangeTest.assertEquals("xRange", r3.getXRange(), r3ref.getXRange(),
				epsilon);
		RealRangeTest.assertEquals("yRange", r3.getYRange(), r3ref.getYRange(),
				epsilon);
		RealRangeTest.assertEquals("zRange", r3.getZRange(), r3ref.getZRange(),
				epsilon);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real3Range.isEqualTo(Real3Range)'
	 */
	@Test
	public void testIsEqualTo() {
		Real3Range rr = new Real3Range(r1);
		Assertions.assertTrue(rr.isEqualTo(r1, 0.001), "real3");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real3Range.plus(Real3Range)'
	 */
	@Test
	public void testPlus() {
		Real3Range r = new Real3Range(new RealRange(1., 3.), new RealRange(2.,
				7.), new RealRange(2., 3.));
		Real3Range rr = r.plus(r1);
		Assertions.assertEquals("((1.0,3.0),(2.0,7.0),(2.0,6.0))", rr
				.toString(), "real3");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real3Range.getXRange()'
	 */
	@Test
	public void testGetXYZRange() {
		RealRange x = r1.getXRange();
		Assertions.assertEquals("(1.0,2.0)", x.toString(), "realx");
		RealRange y = r1.getYRange();
		Assertions.assertEquals("(3.0,4.0)", y.toString(), "realy");
		RealRange z = r1.getZRange();
		Assertions.assertEquals("(5.0,6.0)", z.toString(), "realz");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real3Range.add(Axis3, double)'
	 */
	@Test
	public void testAddAxis3Double() {
		r1.add(Axis3.X, 10.);
		Assertions.assertEquals("((1.0,10.0),(3.0,4.0),(5.0,6.0))", r1
				.toString(), "add");
		r1.add(Axis3.X, -1.);
		Assertions.assertEquals("((-1.0,10.0),(3.0,4.0),(5.0,6.0))", r1
				.toString(), "add");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real3Range.includes(Point3)'
	 */
	@Test
	public void testIncludes() {
		Assertions.assertTrue(r1.includes(new Point3(1.1, 3.3, 5.5)), "includes");
		Assertions.assertFalse(r1.includes(new Point3(0.9, 3.3, 5.5)), "includes");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real3Range.add(Point3)'
	 */
	@Test
	public void testAddPoint3() {
		r1.add(new Point3(1.1, 1.2, 10.8));
		Assertions.assertEquals("((1.0,2.0),(1.2,4.0),(5.0,10.8))", r1
				.toString(), "add");
	}

	/**
	 * test get point with max x, y, z.
	 */
	@Test
	public void testGetMaxPoint3() {
		Point3 maxp = r1.getMaxPoint3();
		Point3Test.assertEquals("max point", new Point3(2., 4., 6.), maxp, EPS);
	}

	/**
	 * test get point with min x, y, z.
	 */
	@Test
	public void testGetMinPoint3() {
		Point3 minp = r1.getMinPoint3();
		Point3Test.assertEquals("min point", new Point3(1., 3., 5.), minp, EPS);
	}

	/**
	 * test transforms range.
	 */
	@Test
	public void testTransformEquals() {
		Transform3 tr = new Transform3("y, -z, -x");
		r1.transformEquals(tr);
		Assertions.assertEquals(3., r1.getXRange()
				.getMin(), EPS, "transformed x range min");
		Assertions.assertEquals(4., r1.getXRange()
				.getMax(), EPS, "transformed x range max");
		Assertions.assertEquals(-6., r1.getYRange()
				.getMin(), EPS, "transformed y range min");
		Assertions.assertEquals(-5., r1.getYRange()
				.getMax(), EPS, "transformed y range max");
		Assertions.assertEquals(-2., r1.getZRange()
				.getMin(), EPS, "transformed z range min");
		Assertions.assertEquals(-1., r1.getZRange()
				.getMax(), EPS, "transformed z range max");
	}

}
