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
import org.xmlcml.euclid.Angle;
import org.xmlcml.euclid.Complex;
import org.xmlcml.euclid.Polar;
import org.xmlcml.euclid.Real2;

/**
 * test Complex.
 * 
 * @author pmr
 * 
 */
public class ComplexTest {

	private static final double EPS = 1E-14;

	Complex c0;

	Complex c1;

	Complex c2;

	/**
	 * setup.
	 * 
	 * @throws Exception
	 */
	@BeforeEach
	public void setUp() throws Exception {
		c0 = new Complex();
		c1 = new Complex(1, 0);
		c2 = new Complex(1, 2);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Complex.negative()'
	 */
	@Test
	public void testNegative() {
		c2.negative();
		Assertions.assertEquals(-1., c2.getReal(), EPS,"negative");
		Assertions.assertEquals(-2., c2.getImaginary(), EPS,"negative");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Complex.toString()'
	 */
	@Test
	public void testToString() {
		String s = c2.toString();
		Assertions.assertEquals("1.0,2.0", s, "to string");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Complex.Complex()'
	 */
	@Test
	public void testComplex() {
		String s = c0.toString();
		Assertions.assertEquals("0.0,0.0", s, "to string");
		Assertions.assertEquals(0., c0.getReal(), EPS,"empty ");
		Assertions.assertEquals(0., c0.getImaginary(), EPS,"empty");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Complex.Complex(double)'
	 */
	@Test
	public void testComplexDouble() {
		Complex c = new Complex(3.);
		Assertions.assertEquals("3.0,0.0", c.toString(), "to string");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Complex.Complex(double, double)'
	 */
	@Test
	public void testComplexDoubleDouble() {
		Complex c = new Complex(3., 2.);
		Assertions.assertEquals("3.0,2.0", c.toString(), "to string");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Complex.Complex(Real2)'
	 */
	@Test
	public void testComplexReal2() {
		Complex c = new Complex(new Real2(3., 2.));
		Assertions.assertEquals("3.0,2.0", c.toString(), "real 2");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Complex.Complex(double, Angle)'
	 */
	@Test
	public void testComplexDoubleAngle() {
		Angle a = new Angle(60., Angle.Units.DEGREES);
		Complex c = new Complex(1., a);
		Assertions.assertEquals(1. / 2., c.getReal(), 1.0E-08, "length angle");
		Assertions.assertEquals(Math.sqrt(3.) / 2., c
				.getImaginary(), 1.0E-08, "length angle");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Complex.Complex(Polar)'
	 */
	@Test
	public void testComplexPolar() {
		Polar p = new Polar(1., 2.);
		Complex c = new Complex(p);
		Assertions.assertEquals(1., c.getReal(), 1.0E-08, "polar");
		Assertions.assertEquals(2., c.getImaginary(), 1.0E-08, "polar");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Complex.Complex(Complex)'
	 */
	@Test
	public void testComplexComplex() {
		Complex c = new Complex(c2);
		Assertions.assertEquals(1., c.getReal(), 1.0E-08, "complex");
		Assertions.assertEquals(2., c.getImaginary(), 1.0E-08, "complex");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Complex.getReal()'
	 */
	@Test
	public void testGetReal() {
		Assertions.assertEquals(1., c2.getReal(), 1.0E-08, "real");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Complex.getImaginary()'
	 */
	@Test
	public void testGetImaginary() {
		Assertions.assertEquals(2., c2.getImaginary(), 1.0E-08, "imaginary");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Complex.multiply(Complex)'
	 */
	@Test
	public void testMultiply() {
		Complex c = c2.multiply(c2);
		Assertions.assertEquals(-3., c.getReal(), 1.0E-08, "multiply");
		Assertions.assertEquals(4., c.getImaginary(), 1.0E-08, "multiply");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Complex.divideBy(Complex)'
	 */
	@Test
	public void testDivideBy() {
		Complex c = c1.divideBy(c2);
		Assertions.assertEquals(0.2, c.getReal(), 1.0E-08, "divide");
		Assertions.assertEquals(-0.4, c.getImaginary(), 1.0E-08, "divide");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Complex.getR()'
	 */
	@Test
	public void testGetR() {
		double r = c2.getR();
		Assertions.assertEquals(Math.sqrt(5.), r, 1.0E-08, "R");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Complex.getTheta()'
	 */
	@Test
	public void testGetTheta() {
		Angle a = c2.getTheta();
		Assertions.assertEquals(Math.atan2(2., 1.), a.getAngle(), 1.0E-08, "theta");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Complex.getPolar()'
	 */
	@Test
	public void testGetPolar() {
		Polar p = c2.getPolar();
		Angle a = p.getTheta();
		Assertions.assertEquals(Math.sqrt(5.), p.getR(), 1.0E-08, "R");
		Assertions.assertEquals(Math.atan2(2., 1.), a.getAngle(), 1.0E-08, "theta");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Complex.sqrt(Complex)'
	 */
	@Test
	public void testSqrt() {
		Complex c = Complex.sqrt(c2);
		Assertions.assertEquals(1.2720196, c.getReal(), 0.000001, "sqrt x");
		Assertions.assertEquals(0.786151, c.getImaginary(), 0.000001, "sqrt y");
	}

}
