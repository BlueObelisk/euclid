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
import static org.xmlcml.euclid.EC.S_RBRAK;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.xmlcml.euclid.Angle;
import org.xmlcml.euclid.Real2;
import org.xmlcml.euclid.RealMatrix;
import org.xmlcml.euclid.Transform2;

/**
 * tests real2
 * 
 * @author pmr
 * 
 */
public class Real2Test {

	Real2 r0;

	Real2 r11;

	Real2 r12;

	List<Real2> real2List;

	/**
	 * setup.
	 * 
	 * @throws Exception
	 */
	@BeforeEach
	public void setUp() throws Exception {
		r0 = new Real2();
		r11 = new Real2(1.0, 1.0);
		r12 = new Real2(1.0, 2.0);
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
	
	public static void assertEquals(String msg, Real2 test, Real2 expected,
			double epsilon) {
		Assertions.assertNotNull(test, "test should not be null (" + msg + S_RBRAK);
		Assertions.assertNotNull(expected,
				"expected should not be null (" + msg + S_RBRAK);
		DoubleTestBase.assertEquals(msg, test.getXY(), expected.getXY(),
				epsilon);
	}

	/**
	 * equality test. true if both args not null and equal within epsilon
	 * 
	 * @param msg
	 *            message
	 * @param test
	 *            array must be of length 2
	 * @param expected
	 * @param epsilon
	 */
	public static void assertEquals(String msg, double[] test, Real2 expected,
			double epsilon) {
		Assertions.assertNotNull(test, "test should not be null (" + msg + S_RBRAK);
		Assertions.assertEquals(2, test.length, "must be of length 2");
		Assertions.assertNotNull(expected,
				"ref should not be null (" + msg + S_RBRAK);
		DoubleTestBase.assertEquals(msg, test, expected.getXY(), epsilon);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2.Real2()'
	 */
	@Test
	public void testReal2() {
		Assertions.assertEquals("(0.0,0.0)", r0.toString(), "double2");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2.Real2(double, double)'
	 */
	@Test
	public void testReal2RealReal() {
		Assertions.assertEquals("(1.0,2.0)", r12.toString(), "double2");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2.Real2(Real2)'
	 */
	@Test
	public void testReal2Real2() {
		Real2 ii = new Real2(r12);
		Assertions.assertEquals("(1.0,2.0)", ii.toString(), "double2");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2.swap()'
	 */
	@Test
	public void testSwap() {
		r12.swap();
		Assertions.assertEquals("(2.0,1.0)", r12.toString(), "double2");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2.sortAscending()'
	 */
	@Test
	public void testSortAscending() {
		r12.sortAscending();
		Assertions.assertEquals("(1.0,2.0)", r12.toString(), "double2");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2.sortDescending()'
	 */
	@Test
	public void testSortDescending() {
		r12.sortDescending();
		Assertions.assertEquals("(2.0,1.0)", r12.toString(), "double2");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2.clear()'
	 */
	@Test
	public void testClear() {
		r12.clear();
		Assertions.assertEquals("(0.0,0.0)", r12.toString(), "double2");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2.setX(double)'
	 */
	@Test
	public void testSetX() {
		r12.setX(3);
		Assertions.assertEquals("(3.0,2.0)", r12.toString(), "double2");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2.setY(double)'
	 */
	@Test
	public void testSetY() {
		r12.setY(3);
		Assertions.assertEquals("(1.0,3.0)", r12.toString(), "double2");
	}

//	/**
//	 * Test method for 'org.xmlcml.euclid.Real2.isEqualTo(Real2)'
//	 */
//	@Test
//	public void testIsEqualTo() {
//		Assert.assertTrue("equals", r12.isEqualTo(r12));
//		Assert.assertFalse("equals", r11.isEqualTo(r12));
//	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2.plus(Real2)'
	 */
	@Test
	public void testPlus() {
		Real2 ii = r12.plus(r11);
		Assertions.assertEquals("(2.0,3.0)", ii.toString(), "plus");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2.subtract(Real2)'
	 */
	@Test
	public void testSubtract() {
		Real2 ii = r12.subtract(r11);
		Assertions.assertEquals("(0.0,1.0)", ii.toString(), "subtract");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2.negative()'
	 */
	@Test
	public void testNegative() {
		r12.negative();
		Assertions.assertEquals("(-1.0,-2.0)", r12.toString(), "negative");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2.multiplyBy(double)'
	 */
	@Test
	public void testMultiplyBy() {
		Real2 ii = r12.multiplyBy(3);
		Assertions.assertEquals("(3.0,6.0)", ii.toString(), "multiply");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2.getX()'
	 */
	@Test
	public void testGetX() {
		Assertions.assertEquals(1.0, r12.getX(), EPS, "getX");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2.getY()'
	 */
	@Test
	public void testGetY() {
		Assertions.assertEquals(2.0, r12.getY(), EPS, "getY");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2.elementAt(double)'
	 */
	@Test
	public void testElementAt() {
		Assertions.assertEquals(1.0, r12.elementAt(0), EPS, "elementAt");
		Assertions.assertEquals(2.0, r12.elementAt(1), EPS, "elementAt");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2.getMidPodouble(Real2)'
	 */
	@Test
	public void testGetMidPoint() {
		Real2 m = r12.getMidPoint(new Real2(3.0, 4.0));
		Assertions.assertEquals("(2.0,3.0)", m.toString(), "mid point");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2.dotProduct(Real2)'
	 */
	@Test
	public void testDotProduct() {
		double i = r12.dotProduct(new Real2(3.0, 4.0));
		Assertions.assertEquals(11, i, EPS, "dot");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2.toString()'
	 */
	@Test
	public void testToString() {
		Assertions.assertEquals("(1.0,2.0)", r12.toString(), "toString");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2.getLength()'
	 */
	@Test
	public void testGetLength() {
		Assertions.assertEquals(Math.sqrt(5.), r12.getLength(), EPS, "length");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2.getDistance(Real2)'
	 */
	@Test
	public void testGetDistance() {
		Assertions.assertEquals(Math.sqrt(1.), r12.getDistance(r11), EPS,
				"distance");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2.getSquaredDistance(Real2)'
	 */
	@Test
	public void testGetSquaredDistance() {
		Assertions.assertEquals(Math.sqrt(1.), r12
				.getSquaredDistance(r11), EPS, "squared distance");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2.getUnitVector()'
	 */
	@Test
	public void testGetUnitVector() {
		Real2 unit = r12.getUnitVector();
		Assertions.assertEquals(Math.sqrt(1. / 5.), unit.getX(), EPS, "vector");
		Assertions.assertEquals(Math.sqrt(4. / 5.), unit.getY(), EPS, "vector");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2.getAngle(Real2, Real2, Real2)'
	 */
	@Test
	public void testGetAngleReal2Real2Real2() {
		Real2 p1 = new Real2(1. + Math.cos(Math.PI / 3), 2. - Math
				.sin(Math.PI / 3));
		Real2 p2 = new Real2(1., 2.);
		Real2 p3 = new Real2(1. + Math.cos(Math.PI / 3), 2. + Math
				.sin(Math.PI / 3));
		Angle a = Real2.getAngle(p1, p2, p3);
		Assertions.assertEquals(2. * Math.PI / 3, a.getAngle(), EPS, "angle");
		
		p1 = new Real2(0., 1.);
		p3 = new Real2(1., 0.);
		p2 = new Real2(0., 0.);
		a = Real2.getAngle(p1, p2, p3);
		Assertions.assertEquals(- Math.PI / 2., a.getAngle(), EPS, "angle");
		
		p1 = new Real2(0., 1.);
		p3 = new Real2(1., 1.);
		p2 = new Real2(0., 0.);
		a = Real2.getAngle(p1, p2, p3);
		Assertions.assertEquals(- Math.PI / 4., a.getAngle(), EPS, "angle");
		
		p1 = new Real2(0., 1.);
		p3 = new Real2(Math.sqrt(3.)/2., 0.5);
		p2 = new Real2(0., 0.);
		a = Real2.getAngle(p1, p2, p3);
		Assertions.assertEquals(- Math.PI / 3., a.getAngle(), EPS, "angle");
		
		p1 = new Real2(0., 1.);
		p3 = new Real2(0.5, Math.sqrt(3.)/2.);
		p2 = new Real2(0., 0.);
		a = Real2.getAngle(p1, p2, p3);
		Assertions.assertEquals(- Math.PI / 6., a.getAngle(), EPS, "angle");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2.transformBy(Transform2)'
	 */
	@Test
	public void testTransformBy() {
		Transform2 t2 = new Transform2(new Angle(Math.PI / 2));
		r12.transformBy(t2);
		Assertions.assertEquals(2.0, r12.getX(), EPS, "transform");
		Assertions.assertEquals(-1.0, r12.getY(), EPS, "transform");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2.getTransformed(Transform2)'
	 */
	@Test
	public void testGetTransformed() {
		Transform2 t2 = new Transform2(new Angle(Math.PI / 2));
		Real2 r2 = r12.getTransformed(t2);
		Assertions.assertEquals(2.0, r2.getX(), EPS, "transform");
		Assertions.assertEquals(-1.0, r2.getY(), EPS, "transform");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2.addPolygonOnLine(Real2, Real2,
	 * int, int, Real2)'
	 */
	// not worth developing
	// @Test
	// public void testAddPolygonOnLine() {
	// //T O D O
	//
	// }
	/**
	 * Test method for 'org.xmlcml.euclid.Real2.getAngle()'
	 */
	@Test
	public void testGetAngle() {
		double d = r12.getAngle();
		Assertions.assertEquals(Math.atan2(2., 1.), d, EPS, "angle");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2.makePoint(double, double)'
	 */
	@Test
	public void testMakePoint() {
		Real2 real = r12.makePoint(10., Math.PI / 3);
		Assertions.assertEquals(1. + 10 * Math.cos(Math.PI / 3), real
				.getX(), EPS, "make point");
		Assertions.assertEquals(2. + 10 * Math.sin(Math.PI / 3), real
				.getY(), EPS, "make point");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2.getCentroid(List<Real2>)'
	 */
	@Test
	public void testGetCentroid() {
		real2List = new ArrayList<Real2>();
		real2List.add(new Real2(1.0, 2.0));
		real2List.add(new Real2(-2.0, 1.0));
		real2List.add(new Real2(4.0, 3.0));
		Real2 c = Real2.getCentroid(real2List);
		Assertions.assertEquals(1., c.getX(), EPS, "centroid");
		Assertions.assertEquals(2., c.getY(), EPS, "centroid");
	}

	/**
	 * Test method for
	 * 'org.xmlcml.euclid.Real2.getSerialOfNearestPoint(List<Real2>, Real2)'
	 */
	@Test
	public void testGetSerialOfNearestPoint() {
		real2List = new ArrayList<Real2>();
		real2List.add(new Real2(1.0, 2.0));
		real2List.add(new Real2(-2.0, 1.0));
		real2List.add(new Real2(4.0, 3.0));
		Real2 p = new Real2(-1.6, 0.8);
		int i = Real2.getSerialOfNearestPoint(real2List, p);
		Assertions.assertEquals(1, i, "nearest");
		// equidistant from 0 and 2, will choose the first
		p = new Real2(2.5, 2.5);
		i = Real2.getSerialOfNearestPoint(real2List, p);
		Assertions.assertEquals(0, i, "nearest");
		// now choose the nearest
		p = new Real2(2.5, 2.50001);
		i = Real2.getSerialOfNearestPoint(real2List, p);
		Assertions.assertEquals(2, i, "nearest");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Real2.getDistanceMatrix(List<Real2>,
	 * List<Real2>)'
	 */
	@Test
	public void testGetDistanceMatrix() {
		real2List = new ArrayList<Real2>();
		real2List.add(new Real2(1.0, 2.0));
		real2List.add(new Real2(-2.0, 1.0));
		real2List.add(new Real2(4.0, 4.0));
		RealMatrix m = Real2.getDistanceMatrix(real2List, real2List);
		double[] d = new double[9];
		d[0] = 0.0;
		d[1] = Math.sqrt(10.);
		d[2] = Math.sqrt(13.);
		d[3] = Math.sqrt(10.);
		d[4] = 0.0;
		d[5] = Math.sqrt(45.);
		d[6] = Math.sqrt(13.);
		d[7] = Math.sqrt(45.);
		d[8] = 0.0;
		RealMatrixTest.assertEquals("distance matrix", 3, 3, d, m, EPS);
	}
	
	@Test
	public void testFromString() {
		Real2 real2 = new Real2(1.2, 2.3);
		String s = real2.toString();
		Real2 newReal2 = Real2.createFromString(s);
		Assertions.assertNotNull(newReal2);
		Real2Test.assertEquals("string", real2, newReal2, 0.001);
	}

}
