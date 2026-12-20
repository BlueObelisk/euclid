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
import org.xmlcml.euclid.Angle.Units;
import org.xmlcml.euclid.Line2;
import org.xmlcml.euclid.Real;
import org.xmlcml.euclid.Real2;
import org.xmlcml.euclid.Vector2;

/**
 * test for Line2
 * 
 * @author pm286
 * 
 */
public class Line2Test {

	static double sqrt2 = Math.sqrt(2);
	static double sqrt5 = Math.sqrt(5);
	Real2 p00 = new Real2(0, 0);
	Real2 p02 = new Real2(0, 2);
	Real2 p20 = new Real2(2, 0);
	Real2 p12 = new Real2(1, 2);
	Real2 p21 = new Real2(2, 1);
	Real2 p11 = new Real2(1, 1);
	Real2 p0100 = new Real2(0, 100);
	Real2 p1100 = new Real2(1, 100);
	Vector2 v12 = new Vector2(1, 2);
	Line2 l0002;
	Line2 l0200;
	Line2 l0020;
	Line2 l1221;
	Line2 l1112;
	Line2 l000100;
	Line2 l001100;
	Line2 l110000;

	/**
	 * @throws Exception
	 * */
	@BeforeEach
	public void setUp() throws Exception {
		l0002 = new Line2(p00, p02);
		l0200 = new Line2(p02, p00);
		l0020 = new Line2(p00, p20);
		l1221 = new Line2(p12, p21);
		l1112 = new Line2(p11, v12);
		l000100 = new Line2(p00, p0100);
		l001100 = new Line2(p00, p1100);
		l110000 = new Line2(p1100, p00);
	}
	
	@Test
	public void testParallelAndAntiparallel() {
		Assertions.assertTrue(l0002.isParallelTo(l0002, new Angle(1, Units.DEGREES)), "Line and itself");
		Assertions.assertFalse(l0002.isAntiParallelTo(l0002, new Angle(1, Units.DEGREES)), "Line and itself");
		Assertions.assertTrue(l0002.isAntiParallelTo(l0200, new Angle(1, Units.DEGREES)), "Line and reversed version");
		Assertions.assertFalse(l0002.isParallelTo(l0200, new Angle(1, Units.DEGREES)), "Line and reversed version");
		Assertions.assertTrue(l0002.isParallelTo(l000100, new Angle(1, Units.DEGREES)), "2 parallel lines");
		Assertions.assertFalse(l0002.isAntiParallelTo(l000100, new Angle(1, Units.DEGREES)), "2 parallel lines");
		Assertions.assertTrue(l000100.isParallelTo(l001100, new Angle(1, Units.DEGREES)), "2 almost parallel lines");
		Assertions.assertFalse(l000100.isAntiParallelTo(l001100, new Angle(1, Units.DEGREES)), "2 almost parallel lines");
		Assertions.assertTrue(l0200.isAntiParallelTo(l000100, new Angle(1, Units.DEGREES)), "2 antiparallel lines");
		Assertions.assertFalse(l0200.isParallelTo(l000100, new Angle(1, Units.DEGREES)), "2 antiparallel lines");
		Assertions.assertTrue(l000100.isAntiParallelTo(l110000, new Angle(1, Units.DEGREES)), "2 almost antiparallel lines");
		Assertions.assertFalse(l000100.isParallelTo(l110000, new Angle(1, Units.DEGREES)), "2 almost antiparallel lines");
		Assertions.assertFalse(l0002.isParallelTo(l0020, new Angle(1, Units.DEGREES)), "2 right-angle lines");
		Assertions.assertFalse(l0002.isAntiParallelTo(l0020, new Angle(1, Units.DEGREES)), "2 right-angle lines");
		
		Assertions.assertTrue(l0200.isAntiParallelTo(l0002, new Angle(1, Units.DEGREES)), "Line and reversed version");
		Assertions.assertFalse(l0200.isParallelTo(l0002, new Angle(1, Units.DEGREES)), "Line and reversed version");
		Assertions.assertTrue(l000100.isParallelTo(l0002, new Angle(1, Units.DEGREES)), "2 parallel lines");
		Assertions.assertFalse(l000100.isAntiParallelTo(l0002, new Angle(1, Units.DEGREES)), "2 parallel lines");
		Assertions.assertTrue(l001100.isParallelTo(l000100, new Angle(1, Units.DEGREES)), "2 almost parallel lines");
		Assertions.assertFalse(l001100.isAntiParallelTo(l000100, new Angle(1, Units.DEGREES)), "2 almost parallel lines");
		Assertions.assertTrue(l000100.isAntiParallelTo(l0200, new Angle(1, Units.DEGREES)), "2 antiparallel lines");
		Assertions.assertFalse(l000100.isParallelTo(l0200, new Angle(1, Units.DEGREES)), "2 antiparallel lines");
		Assertions.assertTrue(l110000.isAntiParallelTo(l000100, new Angle(1, Units.DEGREES)), "2 almost antiparallel lines");
		Assertions.assertFalse(l110000.isParallelTo(l000100, new Angle(1, Units.DEGREES)), "2 almost antiparallel lines");
		Assertions.assertFalse(l0020.isParallelTo(l0002, new Angle(1, Units.DEGREES)), "2 right-angle lines");
		Assertions.assertFalse(l0020.isAntiParallelTo(l0002, new Angle(1, Units.DEGREES)), "2 right-angle lines");
	}

	/** dewisott */
	@Test
	public final void testLine2Real2Real2() {
		Assertions.assertNotNull(l0002, "l0002");
		Vector2 v = l0002.getVector();
		Real2Test.assertEquals("vector", new Vector2(0., 2.), v, Real.EPS);
		Real2 p = l0002.getFrom();
		Real2Test.assertEquals("from", new Real2(0., 0.), p, Real.EPS);
		p = l0002.getTo();
		Real2Test.assertEquals("to", new Real2(0., 2.), p, Real.EPS);

		Assertions.assertNotNull(l1221, "l1221");
		v = l1221.getVector();
		Real2Test.assertEquals("vector", new Vector2(1., -1.), v, Real.EPS);
		p = l1221.getFrom();
		Real2Test.assertEquals("from", new Real2(1., 2.), p, Real.EPS);
		p = l1221.getTo();
		Real2Test.assertEquals("to", new Real2(2., 1.), p, Real.EPS);
	}

	/** dewisott */
	@Test
	public final void testLine2Real2Vector2() {
		Assertions.assertNotNull(l1112, "l1112");
		Vector2 v = l1112.getVector();
		Real2Test.assertEquals("vector", new Vector2(1., 2.), v, Real.EPS);
		Real2 p = l1112.getFrom();
		Real2Test.assertEquals("from", new Real2(1., 1.), p, Real.EPS);
		p = l1112.getTo();
		Real2Test.assertEquals("to", new Real2(2., 3.), p, Real.EPS);
	}

	/** dewisott */
	@Test
	public final void testGetSlope() {
		double slope = l0002.getSlope();
		Assertions.assertEquals(Double.POSITIVE_INFINITY, slope, Real.EPS, "slope");
		slope = l0200.getSlope();
		Assertions.assertEquals(Double.NEGATIVE_INFINITY, slope, Real.EPS, "slope");
		slope = l0020.getSlope();
		Assertions.assertEquals(0.0, slope, Real.EPS, "slope");
		slope = l1221.getSlope();
		Assertions.assertEquals(-1.0, slope, Real.EPS, "slope");
		slope = l1112.getSlope();
		Assertions.assertEquals(2.0, slope, Real.EPS, "slope");
	}

	/** dewisott */
	@Test
	public final void testGetYIntercept() {
		double yint = l1221.getYIntercept();
		Assertions.assertEquals(3.0, yint, Real.EPS, "yint");
		yint = l1112.getYIntercept();
		Assertions.assertEquals(-1.0, yint, Real.EPS, "yint");
		Line2 ll = new Line2(new Real2(1., 1.), new Vector2(0., 1.));
		yint = ll.getYIntercept();
		Assertions.assertEquals(Double.NaN, yint, Real.EPS, "yint");
		ll = new Line2(new Real2(1., 1.), new Vector2(1., 0.));
		yint = ll.getYIntercept();
		Assertions.assertEquals(1.0, yint, Real.EPS, "yint");
	}

	/** dewisott */
	@Test
	public final void testGetXIntercept() {
		double xint = l1221.getXIntercept();
		Assertions.assertEquals(3.0, xint, Real.EPS, "xint");
		xint = l1112.getXIntercept();
		Assertions.assertEquals(0.5, xint, Real.EPS, "xint");
		Line2 ll = new Line2(new Real2(1., 1.), new Vector2(0., 1.));
		xint = ll.getXIntercept();
		Assertions.assertEquals(1.0, xint, Real.EPS, "xint");
		ll = new Line2(new Real2(1., 1.), new Vector2(1., 0.));
		xint = ll.getXIntercept();
		Assertions.assertEquals(Double.NaN, xint, Real.EPS, "xint");
	}

	/** dewisott */
	@Test
	public final void testGetIntersection() {
		Real2 p = l0002.getIntersection(l0020);
		Real2Test.assertEquals("intersect", new Real2(0., 0.), p, Real.EPS);
		p = l0002.getIntersection(l1112);
		Real2Test.assertEquals("intersect", new Real2(0.0, -1.0), p, Real.EPS);
		p = l1221.getIntersection(l1112);
		Real2Test.assertEquals("intersect", new Real2(4. / 3., 5. / 3.), p,
				Real.EPS);
	}

	/** dewisott */
	@Test
	public final void testGetUnitVector() {
		Vector2 v = l1112.getUnitVector();
		Real2Test.assertEquals("unitv", new Real2(1. / sqrt5, 2. / sqrt5), v,
				Real.EPS);
	}

	/** dewisott */
	@Test
	public final void testGetDistanceFromPoint() {
		double d = l1112.getDistanceFromPoint(new Real2(0., 0.));
		Assertions.assertEquals(1. / sqrt5, d, Real.EPS, "distance");
	}

	/** dewisott */
	@Test
	public final void testGetNearestPointOnLine() {
		Real2 p = l1112.getNearestPointOnLine(new Real2(0., 0.));
		Real2Test.assertEquals("point", new Real2(0.4, -0.2), p, 0.0000001);
	}

	/** dewisott */
	@Test
	public final void testGetLambda() {
		Real2 p = new Real2(0.4, -0.2);
		double lambda = l1112.getLambda(p);
		Assertions.assertEquals(-0.6, lambda, Real.EPS, "lambda");

		p = new Real2(0.0, -1.0);
		lambda = l1112.getLambda(p);
		Assertions.assertEquals(-1.0, lambda, Real.EPS, "lambda");

		lambda = l1112.getLambda(l1112.getTo());
		Assertions.assertEquals(1.0, lambda, Real.EPS, "lambda");
	}

	/** dewisott */
	@Test
	public final void testGetLength() {
		Assertions.assertEquals(sqrt2, l1221.getLength(), Real.EPS, "length");
	}

	/** dewisott */
	@Test
	public final void testGetMidPoint() {
		Real2Test.assertEquals("mid point", new Real2(1.5, 2), l1112
				.getMidPoint(), Real.EPS);
	}
		
	@Test
	public void testCreatePointOnLine() {
		Line2 line = new Line2(new Real2(0.,0.), new Vector2(1., 0.));
		Real2 newPoint = line.createPointOnLine(3.0);
		Real2Test.assertEquals("extend", new Real2(3.0, 0.), newPoint, 0.01);
	}

	@Test
	public void testCreatePointOnLine1() {
		Line2 line = new Line2(new Real2(1., 2.), new Real2(4., -2.));
		Real2 newPoint = line.createPointOnLine(10.0);
		Real2Test.assertEquals("extend", new Real2(7., -6.), newPoint, 0.01);
	}
	
	@Test
	public void testGetSerial() {
		double eps = 0.01;
		Line2 line = new Line2(new Real2(1., 1.), new Real2(2., 2.));
		Assertions.assertEquals(0, line.getSerial(new Real2(1.001, 1.001), eps), "from");
		Assertions.assertEquals(1, line.getSerial(new Real2(2.001, 2.001), eps), "to");
		Assertions.assertEquals(-1, line.getSerial(new Real2(3.001, 3.001), eps), "none");
	}

	@Test
	public void testGetSerial1() {
		double eps = 0.01;
		Line2 line = new Line2(new Real2(1., 1.), new Vector2(1., 1.));
		Real2Test.assertEquals("check to", new Real2(2.001, 2.002), line.getXY(1), eps);
		Assertions.assertEquals(0, line.getSerial(new Real2(1.001, 1.001), eps), "from");
		Assertions.assertEquals(1, line.getSerial(new Real2(2.001, 2.001), eps), "to");
		Assertions.assertEquals(-1, line.getSerial(new Real2(3.001, 3.001), eps), "to");
	}

	@Test
	public void testCreatePointOnLineIndex() {
		Line2 line = new Line2(new Real2(0.0, 0.0), new Real2(3., 4.));
		double dist = 10;
		Real2 point0 = line.createPointOnLine(dist, 0);
		Real2Test.assertEquals("point0 ", new Real2(6., 8.), point0, 0.01);
		Real2 point1 = line.createPointOnLine(dist, 1);
		Real2Test.assertEquals("point1 ", new Real2(-3., -4.), point1, 0.01);
	}
	
	@Test
	public void testParallelLinesAndDistances() {
		Angle epsAngle = new Angle(0.015, Angle.Units.RADIANS);
		// these lines are not quite parallel - quite a large deviation
		Line2 line0 = new Line2(new Real2(172.14,512.58), new Real2(172.14,504.3)); //v((0.0,-8.28))
		Line2 line1 = new Line2(new Real2(172.5,504.06), new Real2 (172.62,512.58)); //v((0.12,8.52))	
		Double d0 = line0.getUnsignedDistanceFromPoint(new Real2(0., 0.));
		Assertions.assertEquals(172.14,  d0, 0.01);
		Double d1 = line1.getUnsignedDistanceFromPoint(new Real2(0., 0.));
		Assertions.assertEquals(165.38,  d1, 0.01);
		Assertions.assertTrue(line0.isAntiParallelTo(line1, epsAngle));
		Assertions.assertFalse(line0.isParallelTo(line1, epsAngle));
		Assertions.assertTrue(line0.isParallelOrAntiParallelTo(line1, epsAngle));
		Double dist01 = line0.calculateUnsignedDistanceBetweenLines(line1, epsAngle);
		Double dist10 = line1.calculateUnsignedDistanceBetweenLines(line0, epsAngle);
		// note how distances are not equal - the lines diverge slightly
		Assertions.assertEquals(0.48, dist01, 0.001);
		Assertions.assertEquals(0.36, dist10, 0.001);
		// smaller tolerance means lines are not parallel
		Assertions.assertFalse(line0.isAntiParallelTo(line1, epsAngle.multiplyBy(0.1)));
		Assertions.assertFalse(line0.isParallelTo(line1, epsAngle.multiplyBy(0.1)));
		Assertions.assertFalse(line0.isParallelOrAntiParallelTo(line1, epsAngle.multiplyBy(0.1)));

	}
	
	@Test
	public void testIsPerpendicularTo() {
		Angle angleEps = new Angle(0.01, Units.RADIANS);
		Line2 line10 = new Line2(new Real2(0., 0.), new Real2(1.0, 0.0));
		Line2 line01 = new Line2(new Real2(0., 0.), new Real2(0.0, 0.1));
		Assertions.assertTrue(line01.isPerpendicularTo(line10, angleEps), "perp");
		Line2 line10d = new Line2(new Real2(0., 0.), new Real2(1.0, 0.001));
		Line2 line01d = new Line2(new Real2(0., 0.), new Real2(0.001, 1.0));
		Assertions.assertTrue(line01d.isPerpendicularTo(line10d, angleEps), "perp");
		// lower the tolerance
		Assertions.assertFalse(line01d.isPerpendicularTo(line10d, angleEps.multiplyBy(0.01)), "perp");
	}

	@Test
	public void testIsVerticalHorizontal() {
		Angle angleEps = new Angle(0.01, Units.RADIANS);
		Line2 line10 = new Line2(new Real2(0., 0.), new Real2(1.0, 0.0));
		Line2 line01 = new Line2(new Real2(0., 0.), new Real2(0.0, 0.1));
		Assertions.assertTrue(line10.isHorizontal(angleEps), "hor");
		Assertions.assertTrue(line01.isVertical(angleEps), "vert");
		Assertions.assertFalse(line01.isHorizontal(angleEps), "hor");
		Assertions.assertFalse(line10.isVertical(angleEps), "vert");
		Line2 line10d = new Line2(new Real2(0., 0.), new Real2(1.0, 0.001));
		Line2 line01d = new Line2(new Real2(0., 0.), new Real2(0.001, 1.0));
		Assertions.assertTrue(line10d.isHorizontal(angleEps), "hor");
		Assertions.assertTrue(line01d.isVertical(angleEps), "vert");
		// lower the tolerance
		Assertions.assertFalse(line10d.isHorizontal(angleEps.multiplyBy(0.01)), "hor");
		Assertions.assertFalse(line01d.isVertical(angleEps.multiplyBy(0.01)), "vert");
	}
}
