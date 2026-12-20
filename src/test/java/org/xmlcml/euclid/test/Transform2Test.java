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
import org.xmlcml.euclid.EuclidRuntimeException;
import org.xmlcml.euclid.Real2;
import org.xmlcml.euclid.RealSquareMatrix;
import org.xmlcml.euclid.Transform2;
import org.xmlcml.euclid.Vector2;
import org.xmlcml.euclid.Transform2.Type;

/**
 * test Transform2.
 * 
 * @author pmr
 * 
 */
public class Transform2Test {

	Transform2 t0;
	Transform2 t1;
	Transform2 t2;

	/**
	 * setup.
	 * 
	 * @throws Exception
	 */
	@BeforeEach
	public void setUp() throws Exception {
		t0 = new Transform2();
		t1 = new Transform2(
				new double[] { 0., 1., 0., -1., 0., 0., 0., 0., 1. });
		t2 = new Transform2(new double[] { 1., 0., 0.7, 0., -1., 0.5, 0., 0.,
				1. });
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
	public static void assertEquals(String msg, Transform2 test,
			Transform2 expected, double epsilon) {
		Assertions.assertNotNull(test, "test should not be null (" + msg + EC.S_RBRAK);
		Assertions.assertNotNull(expected,
				"expected should not be null (" + msg + EC.S_RBRAK);
		DoubleTestBase.assertEquals(msg, test.getMatrixAsArray(), expected
				.getMatrixAsArray(), epsilon);
	}

	/**
	 * equality test. true if both args not null and equal within epsilon
	 * 
	 * @param msg
	 *            message
	 * @param test
	 *            16 values
	 * @param expected
	 * @param epsilon
	 */
	public static void assertEquals(String msg, double[] test,
			Transform2 expected, double epsilon) {
		Assertions.assertNotNull(test, "test should not be null (" + msg + EC.S_RBRAK);
		Assertions.assertEquals(9,
				test.length, "test should have 16 elements (" + msg + EC.S_RBRAK);
		Assertions.assertNotNull(expected,
				"ref should not be null (" + msg + EC.S_RBRAK);
		DoubleTestBase.assertEquals(msg, test, expected.getMatrixAsArray(),
				epsilon);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Transform2.Transform2()'
	 */
	@Test
	public void testTransform2() {
		Assertions.assertNotNull(t0, "transform2");
		Transform2Test.assertEquals("transform2", new double[] { 1., 0., 0.,
				0., 1., 0., 0., 0., 1. }, t0, EPS);
		Assertions.assertTrue(t0.getTransformationType() == Type.ANY, "transform2");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Transform2.Transform2(Vector2)'
	 */
	@Test
	public void testTransform2Vector2() {
		Vector2 v = new Vector2(1., 2.);
		Transform2 t = new Transform2(v);
		Real2 vv = t.getTranslation();
		Assertions.assertEquals(1., vv.getX(), EPS, "vector");
		Assertions.assertEquals(2., vv.getY(), EPS, "vector");
		Assertions.assertEquals(Type.ROT_TRANS.s, t
				.getTransformationType().s, "transform2");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Transform2.Transform2(Angle)'
	 */
	@Test
	public void testTransform2Angle() {
		Transform2 ta = new Transform2(new Angle(Math.PI / 3.));
		Angle aa = ta.getAngleOfRotation();
		Assertions.assertEquals(Math.PI / 3., aa.getRadian(), EPS,
				"transform angle");
		ta = new Transform2(new Angle(1.));
		aa = ta.getAngleOfRotation();
		Assertions.assertEquals(1., aa.getRadian(), EPS, "transform angle");
		Assertions.assertEquals(Type.ROT_ORIG.s, ta
				.getTransformationType().s, "transform2");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Transform2.Transform2(Transform2,
	 * Real2)'
	 */
	@Test
	public void testTransform2Transform2Real2() {
		Transform2 ta = new Transform2(new Angle(Math.PI / 3.));
		Transform2 tb = new Transform2(ta, new Real2(3., 4.));
		// haven't checked this is right
		Real2 tr = tb.getTranslation();
		Assertions.assertEquals(-1.9641016151377553, tr.getX(), EPS, "vector");
		Assertions.assertEquals(4.598076211353316, tr.getY(), EPS, "vector");
		Angle aa = ta.getAngleOfRotation();
		Assertions.assertEquals(Math.PI / 3., aa.getRadian(), EPS,
				"transform angle");
		Assertions.assertEquals(Type.ROT_TRANS.s, tb
				.getTransformationType().s, "transform2");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Transform2.Transform2(Vector2,
	 * Vector2)'
	 */
	@Test
	public void testTransform2Vector2Vector2() {
		Transform2 ta = new Transform2(new Vector2(1., 2.), new Vector2(3., 4.));
		Transform2Test.assertEquals("transform2",
				new double[] { 0.9838699100999074, 0.17888543819998318, 0.0,
						-0.17888543819998318, 0.9838699100999074, 0.0, 0.0,
						0.0, 1.0, }, ta, EPS);
		Assertions.assertEquals(Type.ROT_ORIG.s, ta
				.getTransformationType().s, "transform2");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Transform2.Transform2(Real2, Real2)'
	 */
	@Test
	public void testTransform2Real2Real2() {
		Transform2 ta = null;
		ta = new Transform2(new Real2(1., 2.), new Real2(3., 4.));
		Transform2Test.assertEquals("transform2", new double[] { 1.0, 2.0, 0.0,
				3.0, 4.0, 0.0, 0.0, 0.0, 1.0, }, ta, EPS);
		Assertions.assertEquals(Type.ROT_ORIG.s, ta
				.getTransformationType().s, "transform2");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Transform2.Transform2(double[])'
	 */
	@Test
	public void testTransform2DoubleArray() {
		Transform2 ta = new Transform2(new double[] { 1., 0., 1., 0., -1., 2.,
				0., 0., 1. });
		Transform2Test.assertEquals("transform2", new double[] { 1., 0., 1.,
				0., -1., 2., 0., 0., 1. }, ta, EPS);
		Assertions.assertEquals(Type.ROT_ORIG.s, ta
				.getTransformationType().s, "transform2");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Transform2.Transform2(Transform2)'
	 */
	@Test
	public void testTransform2Transform2() {
		Transform2 t = new Transform2(t1);
		Assertions.assertTrue(t.isEqualTo(t1), "transform");
	}

	/**
	 * Test method for
	 * 'org.xmlcml.euclid.Transform2.Transform2(RealSquareMatrix)'
	 */
	@Test
	public void testTransform2RealSquareMatrix() {
		RealSquareMatrix rsm = new RealSquareMatrix(3, new double[] { 1., 0.,
				2., 0., 1., 3., 0., 0., 1. });
		Transform2 t = new Transform2(rsm);
		DoubleTestBase.assertEquals("rsm", new double[] { 1., 0., 2., 0., 1.,
				3., 0., 0., 1. }, t.getMatrixAsArray(), EPS);
		Assertions.assertEquals(Type.NULL.s, t
				.getTransformationType().s, "transform2");
	}

	/**
	 * Test method for
	 * 'org.xmlcml.euclid.Transform2.Transform2(RealSquareMatrix, Vector2)'
	 */
	@Test
	public void testTransform2RealSquareMatrixVector2() {
		RealSquareMatrix rsm = new RealSquareMatrix(2, new double[] { 1., 0.,
				0., 1., });
		Transform2 t = new Transform2(rsm, new Vector2(2., 3.));
		Transform2Test.assertEquals("rsm", new double[] { 1., 0., 2., 0., 1.,
				3., 0., 0., 1. }, t, EPS);
		Assertions.assertEquals(Type.NULL.s, t
				.getTransformationType().s, "transform2");
		rsm = new RealSquareMatrix(3, new double[] { 1., 0., 2., 0., 1., 3.,
				0., 0., 1. });
		try {
			t = new Transform2(rsm, new Vector2(2., 3.));
			Assertions.fail("should always throw " + "must have 2*2 rotation matrix");
		} catch (EuclidRuntimeException e) {
			Assertions.assertEquals("must have 2*2 rotation matrix",
					e.getMessage(), "matrix vector");
		}
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Transform2.isEqualTo(Transform2)'
	 */
	@Test
	public void testIsEqualToTransform2() {
		Transform2 t = new Transform2(t1);
		Assertions.assertTrue(t.isEqualTo(t1), "isEqualsTo");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Transform2.concatenate(Transform2)'
	 */
	@Test
	public void testConcatenate() {
		Transform2 t = t1.concatenate(t2);
		Transform2Test.assertEquals("concatenate", new double[] { 0.0, -1.0,
				0.5, -1.0, 0.0, -0.7, 0.0, 0.0, 1.0, }, t, EPS);
		Assertions.assertEquals(Type.ROT_ORIG.s, t
				.getTransformationType().s, "concatenate");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Transform2.setTransformationType(int)'
	 */
	@Test
	public void testSetTransformationType() {
		Transform2 t = t1.concatenate(t2);
		t.setTransformationType(Type.ROT_TRANS);
		Assertions.assertEquals(Type.ROT_TRANS.s, t
				.getTransformationType().s, "setType");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Transform2.checkMatrix()'
	 */
	@Test
	public void testCheckMatrix() {
		// not sure this works
		Transform2 t = new Transform2(new double[] { 0., 1., 0., -1., 0., 0.,
				0., 0., 1. });
		Assertions
				.assertEquals(Type.NULL.s, t.getTransformationType().s,
						"getType");
		t = new Transform2(new double[] { 1., 0., 0., 0., 1., 0., 0., 0., 1. });
		Assertions
				.assertEquals(Type.NULL.s, t.getTransformationType().s,
						"getType");
		t = new Transform2(new double[] { 1., 0., 2., 0., 1., 3., 0., 0., 1. });
		Assertions
				.assertEquals(Type.NULL.s, t.getTransformationType().s,
						"getType");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Transform2.getAngleOfRotation()'
	 */
	@Test
	public void testGetAngleOfRotation() {
		Transform2 t = new Transform2(new double[] { 0., 1., 0., -1., 0., 0.,
				0., 0., 1. });
		Angle a = t.getAngleOfRotation();
		Assertions.assertEquals(Math.PI / 2., a.getRadian(), EPS, "getAngle");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Transform2.flipAboutVector(Real2)'
	 */
	@Test
	public void testFlipAboutVector() {
		Transform2 t = Transform2.flipAboutVector(new Vector2(1., 1.));
		DoubleTestBase.assertEquals("flip", new double[] { 0.0, 1., 0.0, 1.,
				0.0, 0.0, 0.0, 0.0, 1.0, }, t.getMatrixAsArray(), 0.0000000001);
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Transform2.getTranslation()'
	 */
	@Test
	public void testGetTranslation() {
		Real2 v = t2.getTranslation();
		Assertions.assertEquals(0.7, v.getX(), EPS, "translation");
		Assertions.assertEquals(0.5, v.getY(), EPS, "translation");
	}

	/**
	 * Test method for 'org.xmlcml.euclid.Transform2.getCentreOfRotation()'
	 */
	/**
	 * -- not yet written
	 * 
	 * @Test public void testGetCentreOfRotation() { Transform2 t = null; try {
	 *       t = new Transform2(new double[]{ 0., 1., 2., -1., 0., 3., 0., 0.,
	 *       1. }); } catch (EuclidException e) { neverFail(e); } Real2 r =
	 *       t.getCentreOfRotation(); Angle a = t.getAngleOfRotation();
	 *       Assert.assertEquals("getAngle", Math.PI/2., a.getRadian(), EPS); }
	 *       --
	 */

	/**
	 * Test method for 'org.xmlcml.euclid.Transform2.getRotationMatrix()'
	 */
	@Test
	public void testGetRotationMatrix() {
		Transform2 t = new Transform2(new double[] { 0., 1., 2., -1., 0., 3.,
				0., 0., 1. });
		RealSquareMatrix rsm = t.getRotationMatrix();
		DoubleTestBase.assertEquals("getRotationMatrix", new double[] { 0.0,
				1.0, -1.0, 0.0, }, rsm.getMatrixAsArray(), EPS);
	}

	/**
	 * rotation may be confused with skew
	 */
	@Test
	public void testGetAngleOfRotation1() {
		Transform2 t = new Transform2(new double[] { 0., 1., 0., -1., 0.3, 0.,
				0., 0., 1. });
		Angle a = t.getAngleOfRotation();
		Assertions.assertEquals(Math.PI / 2., a.getRadian(), EPS, "getAngle");
	}
	
	/**
	 * rotation may be confused with skew
	 */
	@Test
	public void testGetAngleOfRotation2() {
		Transform2 t = new Transform2(new double[] { 1., 0.3, 0., 0., 1, 0.,
				0., 0., 1. });
		Angle a = t.getAngleOfRotation();
		Assertions.assertEquals(0., a.getRadian(), EPS, "getAngle");
	}
	/**
	 * rotation may be confused with skew
	 */
	@Test
	public void testGetAngleOfRotation3() {
		Transform2 t = new Transform2(new double[] { 10., 3., 0., 0., 10., 0.,
				0., 0., 1. });
		Angle a = t.getAngleOfRotation();
		Assertions.assertEquals(0., a.getRadian(), EPS, "getAngle");
	}
	
}
