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
import org.xmlcml.euclid.Complex;
import org.xmlcml.euclid.Polar;
import org.xmlcml.euclid.Real2;

/**
 * test Polar.
 * 
 * @author pmr
 * 
 */
public class PolarTest {

	Polar p0;

	Polar p1;

	Polar p2;

	/**
	 * setup.
	 * 
	 * @throws Exception
	 */
	@BeforeEach
	public void setUp() throws Exception {
		p0 = new Polar();
		p1 = new Polar(1, 2);
		p2 = new Polar(10, new Angle(Math.PI / 3));
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Polar.Polar()'
	 */
	@Test
	public void testPolar() {
		Assertions.assertEquals(0.0, p0.getTheta().getRadian(), EPS, "polar");
		Assertions.assertEquals(0.0, p0.getR(), EPS, "polar");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Polar.Polar(double, double)'
	 */
	@Test
	public void testPolarDoubleDouble() {
		Assertions.assertEquals(Math.atan(2. / 1.), p1.getTheta()
				.getRadian(), EPS, "polar");
		Assertions.assertEquals(Math.sqrt(5.), p1.getR(), EPS, "polar");
		Assertions.assertEquals(1., p1.getX(), EPS, "polar");
		Assertions.assertEquals(2., p1.getY(), EPS, "polar");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Polar.Polar(double, Angle)'
	 */
	@Test
	public void testPolarDoubleAngle() {
		Assertions.assertEquals(Math.PI / 3., p2.getTheta().getRadian(), EPS,
				"polar");
		Assertions.assertEquals(10., p2.getR(), EPS, "polar");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Polar.Polar(Complex)'
	 */
	@Test
	public void testPolarComplex() {
		Polar c = new Polar(new Complex(1., 2.));
		Assertions.assertEquals(Math.atan(2. / 1.), c.getTheta()
				.getRadian(), EPS, "polar");
		Assertions.assertEquals(Math.sqrt(5.), c.getR(), EPS, "polar");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Polar.Polar(Polar)'
	 */
	@Test
	public void testPolarPolar() {
		Polar p = new Polar(p1);
		Assertions.assertEquals(Math.atan(2. / 1.), p.getTheta()
				.getRadian(), EPS, "polar");
		Assertions.assertEquals(Math.sqrt(5.), p.getR(), EPS, "polar");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Polar.getR()'
	 */
	@Test
	public void testGetR() {
		Assertions.assertEquals(Math.sqrt(5.), p1.getR(), EPS, "polar");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Polar.getTheta()'
	 */
	@Test
	public void testGetTheta() {
		Assertions.assertEquals(Math.atan(2. / 1.), p1.getTheta()
				.getRadian(), EPS, "polar");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Polar.plus(Polar)'
	 */
	@Test
	public void testPlus() {
		Polar pa = new Polar(10., 20.);
		Assertions.assertEquals(10., pa.getX(), EPS, "polar");
		Assertions.assertEquals(20., pa.getY(), EPS, "polar");
		Polar pb = new Polar(30., 40.);
		Assertions.assertEquals(30., pb.getX(), EPS, "polar");
		Assertions.assertEquals(40., pb.getY(), EPS, "polar");
		Polar pc = pa.plus(pb);
		Assertions.assertEquals(40., pc.getX(), EPS, "polar");
		Assertions.assertEquals(60., pc.getY(), 2.0 * EPS, "polar");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Polar.subtract(Polar)'
	 */
	@Test
	public void testSubtractPolar() {
		Polar pa = new Polar(10., 20.);
		Polar pb = new Polar(30., 50.);
		Polar pc = pa.subtract(pb);
		Assertions.assertEquals(-20., pc.getX(), EPS, "polar");
		Assertions.assertEquals(-30., pc.getY(), EPS, "polar");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Polar.subtract()'
	 */
	@Test
	public void testSubtract() {
		Polar pa = new Polar(10., 20.);
		pa.subtract();
		Assertions.assertEquals(-10., pa.getX(), EPS, "polar");
		Assertions.assertEquals(-20., pa.getY(), EPS, "polar");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Polar.multiplyBy(Polar)'
	 */
	@Test
	public void testMultiplyByPolar() {
		Polar pa = new Polar(10., new Angle(Math.PI / 4.));
		Polar pb = new Polar(20., new Angle(Math.PI / 3.));
		Polar pc = pa.multiplyBy(pb);
		Assertions.assertEquals(200., pc.getR(), 1.0E-08, "polar");
		Assertions.assertEquals(Math.PI / 4. + Math.PI / 3., pc.getTheta()
				.getRadian(), 1.0E-08, "polar");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Polar.multiplyBy(double)'
	 */
	@Test
	public void testMultiplyByDouble() {
		Polar pa = new Polar(10., 20.);
		Polar pb = pa.multiplyBy(3.);
		Assertions.assertEquals(30., pb.getX(), 1.0E-08, "polar");
		Assertions.assertEquals(60., pb.getY(), 1.0E-08, "polar");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Polar.divideBy(Polar)'
	 */
	@Test
	public void testDivideBy() {
		Polar pa = new Polar(10., new Angle(Math.PI / 4.));
		Polar pb = new Polar(20., new Angle(Math.PI / 3.));
		Polar pc = pa.divideBy(pb);
		Assertions.assertEquals(0.5, pc.getR(), 1.0E-08, "polar");
		Assertions.assertEquals(Math.PI / 4. - Math.PI / 3., pc.getTheta()
				.getRadian(), 1.0E-08, "polar");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Polar.isEqualTo(Polar)'
	 */
	@Test
	public void testIsEqualTo() {
		Assertions.assertTrue(p1.isEqualTo(p1), "isEqualTo");
		Assertions.assertFalse(p1.isEqualTo(p2), "isEqualTo");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Polar.getX()'
	 */
	@Test
	public void testGetX() {
		Polar pb = new Polar(20., new Angle(Math.PI / 3.));
		Assertions.assertEquals(20 * Math.cos(Math.PI / 3.), pb.getX(), 1.0E-08,
				"polar");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Polar.getY()'
	 */
	@Test
	public void testGetY() {
		Polar pb = new Polar(20., new Angle(Math.PI / 3.));
		Assertions.assertEquals(20 * Math.sin(Math.PI / 3.), pb.getY(), 1.0E-08,
				"polar");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Polar.getXY()'
	 */
	@Test
	public void testGetXY() {
		Polar pb = new Polar(20., new Angle(Math.PI / 3.));
		Real2 r = pb.getXY();
		Assertions.assertEquals(20 * Math.cos(Math.PI / 3.), r.getX(), 1.0E-08,
				"polar");
		Assertions.assertEquals(20 * Math.sin(Math.PI / 3.), r.getY(), 1.0E-08,
				"polar");
	}

}
