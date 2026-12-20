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
import org.xmlcml.euclid.Angle.Units;

/**
 * test Angle.
 * 
 * @author pmr
 * 
 */
public class AngleTest {

	Angle zero;

	Angle pi4;

	Angle pi2;

	Angle pi;

	/**
	 * setup.
	 * 
	 * @throws Exception
	 */
	@BeforeEach
	public void setUp() throws Exception {
		zero = new Angle(0.);
		pi4 = new Angle(Math.PI / 4.);
		pi2 = new Angle(Math.PI / 2.);
		pi = new Angle(Math.PI);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Angle.Angle(double)'
	 */
	@Test
	public void testAngleDouble() {
		Assertions.assertEquals(45., pi4.getDegrees(), EPS, "pi/4");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Angle.Angle(double, AngleType)'
	 */
	@Test
	public void testAngleDoubleAngleType() {
		Angle a1 = new Angle(1., Angle.Units.DEGREES);
		Assertions.assertEquals(Math.PI / 180., a1.getRadian(), EPS, "degrees ");
		a1 = new Angle(1., Angle.Units.RADIANS);
		Assertions.assertEquals(1., a1.getRadian(), EPS, "degrees ");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Angle.Angle(double, double)'
	 */
	@Test
	public void testAngleDoubleDouble() {
		Angle a1 = new Angle(1., 0.);
		Assertions.assertEquals(Math.PI / 2., a1.getRadian(), EPS, "degrees ");
		a1 = new Angle(1., 1.);
		Assertions.assertEquals(Math.PI / 4., a1.getRadian(), EPS, "degrees ");
		a1 = new Angle(0., 1.);
		Assertions.assertEquals(0., a1.getRadian(), EPS, "degrees ");
		a1 = new Angle(0., -1.);
		Assertions.assertEquals(Math.PI, a1.getRadian(), EPS, "degrees ");
		a1 = new Angle(-1., -1.);
		Assertions.assertEquals(-3 * Math.PI / 4, a1.getRadian(), EPS, "degrees ");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Angle.Angle(Angle)'
	 */
	@Test
	public void testAngleAngle() {
		Angle a1 = new Angle(pi2);
		Assertions.assertEquals(Math.PI / 2., a1.getRadian(), EPS, "degrees ");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Angle.plus(Angle)'
	 */
	@Test
	public void testPlus() {
		Angle a1 = pi2.plus(pi4);
		Assertions.assertEquals(3 * Math.PI / 4., a1.getRadian(), EPS, "degrees ");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Angle.subtract(Angle)'
	 */
	@Test
	public void testSubtract() {
		Angle a1 = pi.subtract(pi4);
		Assertions.assertEquals(3 * Math.PI / 4., a1.getRadian(), EPS, "degrees ");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Angle.multiplyBy(double)'
	 */
	@Test
	public void testMultiplyBy() {
		Angle a1 = pi4.multiplyBy(3.);
		Assertions.assertEquals(3 * Math.PI / 4., a1.getRadian(), EPS, "degrees ");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Angle.cos()'
	 */
	@Test
	public void testCos() {
		double c = pi4.cos();
		Assertions.assertEquals(Math.sqrt(1. / 2.), c, EPS, "cos ");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Angle.sin()'
	 */
	@Test
	public void testSin() {
		double s = pi4.sin();
		Assertions.assertEquals(Math.sqrt(1. / 2.), s, 1.0E-08, "sin ");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Angle.tan()'
	 */
	@Test
	public void testTan() {
		double t = pi4.tan();
		Assertions.assertEquals(1., t, 1.0E-08, "tan ");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Angle.normalise(double)'
	 */
	@Test
	public void testNormalise() {
		double a = Angle.normalise(3 * Math.PI);
		Assertions.assertEquals(Math.PI, a, EPS, "degrees ");

	}

	/**
	 * Test method for 'org.xmlcml.euclid.Angle.isEqualTo(double)'
	 */
	@Test
	public void testIsEqualToDouble() {
		Assertions.assertTrue(pi.isEqualTo(Math.PI), "is equal");
		Assertions.assertFalse(pi.isEqualTo(Math.PI / 2), "is equal");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Angle.greaterThan(double)'
	 */
	@Test
	public void testGreaterThanDouble() {
		Assertions.assertTrue(pi.greaterThan(Math.PI / 2), "GreaterThan");
		Assertions.assertFalse(pi2.greaterThan(Math.PI), "GreaterThan");
		Assertions.assertFalse(pi.greaterThan(Math.PI), "GreaterThan");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Angle.greaterThanOrEquals(double)'
	 */
	@Test
	public void testGreaterThanOrEqualsDouble() {
		Assertions.assertTrue(pi
				.greaterThanOrEquals(Math.PI / 2), "GreaterThanOrEquals");
		Assertions.assertFalse(pi2
				.greaterThanOrEquals(Math.PI), "GreaterThanOrEquals");
		Assertions.assertTrue(pi
				.greaterThanOrEquals(Math.PI), "GreaterThanOrEquals");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Angle.lessThan(double)'
	 */
	@Test
	public void testLessThanDouble() {
		Assertions.assertFalse(pi.lessThan(Math.PI / 2), "LessThan");
		Assertions.assertTrue(pi2.lessThan(Math.PI), "LessThan");
		Assertions.assertFalse(pi.lessThan(Math.PI), "LessThan");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Angle.lessThanOrEquals(double)'
	 */
	@Test
	public void testLessThanOrEqualsDouble() {
		Assertions
				.assertFalse(pi
						.lessThanOrEquals(Math.PI / 2), "LessThanOrEquals");
		Assertions.assertTrue(pi2.lessThanOrEquals(Math.PI), "LessThanOrEquals");
		Assertions.assertTrue(pi.lessThanOrEquals(Math.PI), "LessThanOrEquals");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Angle.isEqualTo(Angle)'
	 */
	@Test
	public void testIsEqualToAngle() {
		Assertions.assertTrue(pi.isEqualTo(pi), "is equal");
		Assertions.assertFalse(pi.isEqualTo(pi2), "is equal");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Angle.greaterThan(Angle)'
	 */
	@Test
	public void testGreaterThanAngle() {
		Assertions.assertTrue(pi.greaterThan(pi2), "GreaterThan");
		Assertions.assertFalse(pi2.greaterThan(pi), "GreaterThan");
		Assertions.assertFalse(pi.greaterThan(pi), "GreaterThan");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Angle.greaterThanOrEquals(Angle)'
	 */
	@Test
	public void testGreaterThanOrEqualsAngle() {
		Assertions.assertTrue(pi.greaterThanOrEquals(pi2), "GreaterThanOrEquals");
		Assertions.assertFalse(pi2.greaterThanOrEquals(pi), "GreaterThanOrEquals");
		Assertions.assertTrue(pi.greaterThanOrEquals(pi), "GreaterThanOrEquals");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Angle.lessThan(Angle)'
	 */
	@Test
	public void testLessThanAngle() {
		Assertions.assertFalse(pi.lessThan(pi2), "LessThan");
		Assertions.assertTrue(pi2.lessThan(pi), "LessThan");
		Assertions.assertFalse(pi.lessThan(pi), "LessThan");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Angle.lessThanOrEquals(Angle)'
	 */
	@Test
	public void testLessThanOrEqualsAngle() {
		Assertions.assertFalse(pi.lessThanOrEquals(pi2), "LessThanOrEquals");
		Assertions.assertTrue(pi2.lessThanOrEquals(pi), "LessThanOrEquals");
		Assertions.assertTrue(pi.lessThanOrEquals(pi), "LessThanOrEquals");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Angle.getAngle()'
	 */
	@Test
	public void testGetAngle() {
		double a = pi2.getAngle();
		Assertions.assertEquals(Math.PI / 2, a, EPS, "get angle");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Angle.getRadian()'
	 */
	@Test
	public void testGetRadian() {
		double a = pi2.getRadian();
		Assertions.assertEquals(Math.PI / 2, a, EPS, "get radian");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Angle.getDegrees()'
	 */
	@Test
	public void testGetDegrees() {
		double a = pi2.getDegrees();
		Assertions.assertEquals(90., a, EPS, "get degrees");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Angle.putDegrees(double)'
	 */
	@Test
	public void testPutDegrees() {
		pi2.putDegrees(60.);
		Assertions.assertEquals(60., pi2.getDegrees(), 1.0E-08, "put degrees");
		Assertions.assertEquals(Math.PI / 3., pi2.getRadian(), EPS, "put degrees");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Angle.setRange(AngleRange)'
	 */
	@Test
	public void testSetRange() {
		pi2.putDegrees(-60.);
		pi2.setRange(Angle.Range.UNSIGNED);
		Assertions.assertEquals(300., pi2.getDegrees(), 1.0E-08, "put degrees");
		Assertions.assertEquals(5. * Math.PI / 3., pi2.getRadian(), EPS,
				"put degrees");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Angle.Angle(double, Units)'
	 */
	@Test
	public void testAngleDoubleUnits() {
		Angle a = new Angle(90, Units.DEGREES);
		Assertions.assertEquals(90, a.getDegrees(), EPS, "degrees");
		Assertions.assertEquals(90 * Math.PI / 180., a.getRadian(), EPS, "radians");
		a = new Angle(1, Units.RADIANS);
		Assertions.assertEquals(180. / Math.PI, a.getDegrees(), EPS, "degrees");
		Assertions.assertEquals(1., a.getRadian(), EPS, "radians");
		a = new Angle(10, Units.RADIANS);
		Assertions.assertEquals(10. * 180. / Math.PI, a.getDegrees(), EPS,
				"degrees");
		Assertions.assertEquals(10., a.getRadian(), EPS, "radians");
	}
	
	@Test
	public void testRightAngle() {
		Angle EPS = new Angle(0.01);
		Angle ang = new Angle(Math.PI / 2.);
		Assertions.assertEquals(1, (int) new Angle(Math.PI / 2.).getRightAngle(EPS), "rt1");
		Assertions.assertEquals(-1, (int) new Angle(-Math.PI / 2.).getRightAngle(EPS), "rt1");
		Assertions.assertEquals(0, (int) new Angle(0.).getRightAngle(EPS), "rt0");
		Assertions.assertEquals(0, (int) new Angle(Math.PI).getRightAngle(EPS), "rtPI");
		Assertions.assertEquals(1, (int) new Angle(Math.PI / 2.).getRightAngle(EPS), "rt1");
		Assertions.assertEquals(1, (int) new Angle(Math.PI * 1.001 / 2.).getRightAngle(EPS), "rt1");
		Assertions.assertEquals(0, (int) new Angle(Math.PI * 1.1 / 2.).getRightAngle(EPS), "rt1");
		Assertions.assertEquals(-1, (int) new Angle(-Math.PI * 1.001 / 2.).getRightAngle(EPS), "rt1");
		Assertions.assertEquals(0, (int) new Angle(-Math.PI * 1.1 / 2.).getRightAngle(EPS), "rt1");
	}

}
