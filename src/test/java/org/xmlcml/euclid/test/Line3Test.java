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
import org.xmlcml.euclid.Angle;
import org.xmlcml.euclid.EC;
import org.xmlcml.euclid.Line3;
import org.xmlcml.euclid.Point3;
import org.xmlcml.euclid.Vector3;

/**
 * test Line3
 * 
 * @author pmr
 * 
 */
public class Line3Test extends GeomTest {

	/**
	 * set up.
	 * 
	 */
	/**
	 * setup.
	 * 
	 * @throws Exception
	 */
	@BeforeEach
	public void setUp() throws Exception {
		super.setUp();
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
	public static void assertEquals(String msg, Line3 test, Line3 expected,
			double epsilon) {
		Assertions.assertNotNull(test, "test should not be null (" + msg + EC.S_RBRAK);
		Assertions.assertNotNull(expected,
				"ref should not be null (" + msg + EC.S_RBRAK);
		Point3Test.assertEquals(msg, test.getPoint(), expected.getPoint(),
				epsilon);
		Vector3Test.assertEquals(msg, test.getVector(), expected.getVector(),
				epsilon);
	}

	/**
	 * equality test. true if both args not null and equal within epsilon
	 * 
	 * @param msg
	 *            message
	 * @param testPoint
	 * @param testVector
	 * @param expected
	 * @param epsilon
	 */
	public static void assertEquals(String msg, Point3 testPoint,
			Vector3 testVector, Line3 expected, double epsilon) {
		Assertions.assertNotNull(testPoint,
				"testPoint should not be null (" + msg + EC.S_RBRAK);
		Assertions.assertNotNull(testVector,
				"testVector should not be null (" + msg + EC.S_RBRAK);
		Assertions.assertNotNull(expected,
				"expected should not be null (" + msg + EC.S_RBRAK);
		Point3Test.assertEquals(msg, testPoint, expected.getPoint(), epsilon);
		Vector3Test
				.assertEquals(msg, testVector, expected.getVector(), epsilon);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Line3.Line3()'
	 */
	@Test
	public void testLine3() {
		Assertions.assertNotNull(l0, "line");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Line3.Line3(Point3, Vector3)'
	 */
	@Test
	public void testLine3Point3Vector3() {
		Assertions.assertNotNull(l123456, "line");
		Point3 p = l123456.getPoint();
		Vector3 v = l123456.getVector();
		Point3Test.assertEquals("line", new double[] { 4., 5., 6. }, p, EPS);
		Vector3Test.assertEquals("line", new double[] { 1. / s14, 2. / s14,
				3. / s14 }, v, EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Line3.Line3(Point3, Point3)'
	 */
	@Test
	public void testLine3Point3Point3() {
		Line3 l = new Line3(p100, p001);
		Assertions.assertNotNull(l, "line");
		Point3 p = l.getPoint();
		Vector3 v = l.getVector();
		Point3Test.assertEquals("line", new double[] { 1., 0., 0. }, p, EPS);
		Vector3Test.assertEquals("line",
				new double[] { -1. / s2, 0., 1. / s2 }, v, EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Line3.Line3(Line3)'
	 */
	@Test
	public void testLine3Line3() {
		Line3 l = new Line3(l123456);
		Assertions.assertNotNull(l, "line");
		Point3 p = l.getPoint();
		Vector3 v = l.getVector();
		Point3Test.assertEquals("line", new double[] { 4., 5., 6. }, p, EPS);
		Vector3Test.assertEquals("line", new double[] { 1. / s14, 2. / s14,
				3. / s14 }, v, EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Line3.isEqualTo(Line3)'
	 */
	@Test
	public void testIsEqualTo() {
		Line3 l = new Line3(l123456);
		Assertions.assertTrue(l.isEqualTo(l123456), "isEqualTo");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Line3.negative()'
	 */
	@Test
	public void testNegative() {
		Line3 l = new Line3(l123456);
		l = l.negative();
		Vector3Test.assertEquals("negative", new double[] { -1. / s14,
				-2. / s14, -3. / s14 }, l.getVector(), EPS);
		Point3Test.assertEquals("negative", new double[] { 4., 5., 6. }, l
				.getPoint(), EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Line3.transform(Transform3)'
	 */
	@Test
	public void testTransform() {
		Line3 l = l123456.transform(tr1);
		Vector3Test.assertEquals("transform", new double[] { 1. / s14,
				-2. / s14, 3. / s14 }, l.getVector(), EPS);
		Point3Test.assertEquals("transform", new double[] { 4., -5., 6. }, l
				.getPoint(), EPS);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Line3.isParallelTo(Line3)'
	 */
	@Test
	public void testIsParallelTo() {
		Line3 l = new Line3(l123456);
		Assertions.assertTrue(l.isParallelTo(l123456), "isParallel");
		l = l.negative();
		Assertions.assertFalse(l.isParallelTo(l123456), "isParallel");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Line3.isAntiparallelTo(Line3)'
	 */
	@Test
	public void testIsAntiparallelTo() {
		Line3 l = new Line3(l123456);
		Assertions.assertFalse(l.isAntiparallelTo(l123456), "isAntiParallel");
		l = l.negative();
		Assertions.assertTrue(l.isAntiparallelTo(l123456), "isAntiParallel");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Line3.containsPoint(Point3)'
	 */
	@Test
	public void testContainsPoint() {
		Assertions.assertTrue(l123456.containsPoint(new Point3(4., 5.,
				6.)), "contains");
		Assertions.assertTrue(l123456.containsPoint(new Point3(3., 3.,
				3.)), "contains");
		Assertions.assertTrue(l123456.containsPoint(new Point3(2., 1.,
				0.)), "contains");
		Assertions.assertFalse(l123456.containsPoint(new Point3(3., 5.,
				6.)), "contains");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Line3.getClosestPointTo(Point3)'
	 */
	@Test
	public void testGetClosestPointTo() {
		Point3 p = l123456.getClosestPointTo(p100);
		Assertions.assertTrue(l123456.containsPoint(p), "contains");
		Assertions.assertFalse(l123456.containsPoint(p100), "contains");

	}

	/**
	 * Test method for 'org.xmlcml.euclid.Line3.getDistanceFromPoint(Point3)'
	 */
	@Test
	public void testGetDistanceFromPoint() {
		double d = l123456.getDistanceFromPoint(p100);
		Assertions.assertEquals(1.1649647450214353, d, EPS, "distance from");
		Point3 p = l123456.getClosestPointTo(p100);
		double dd = p.getDistanceFromPoint(p100);
		Assertions.assertEquals(1.1649647450214353, dd, EPS, "distance from");
		Vector3 v = p.subtract(p100);
		Angle a = v.getAngleMadeWith(l123456.getVector());
		Assertions.assertNotNull(a, "angle ");
		Assertions.assertEquals(Math.PI / 2., a.getRadian(), EPS, "check angle");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Line3.getIntersectionWith(Plane3)'
	 */
	@Test
	public void testGetIntersectionWith() {
		Point3 p = l123456.getIntersectionWith(pl1111);
		Point3Test.assertEquals("intersection", new double[] {
				1.788675134594813, 0.5773502691896262, -0.6339745962155607 },
				p, EPS);
		Assertions.assertTrue(l123456.containsPoint(p), "contains");
		Assertions.assertTrue(pl1111.containsPoint(p), "contains");
	}

}
