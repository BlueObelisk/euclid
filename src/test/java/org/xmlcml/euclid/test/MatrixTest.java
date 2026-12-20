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

import static org.junit.jupiter.api.Assertions.fail;
import static org.xmlcml.euclid.EC.EPS;
import static org.xmlcml.euclid.EC.S_EMPTY;
import static org.xmlcml.euclid.EC.S_RBRAK;
import static org.xmlcml.euclid.test.EuclidTestBase.getAssertFormat;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.xmlcml.euclid.Int;
import org.xmlcml.euclid.IntMatrix;
import org.xmlcml.euclid.Real;
import org.xmlcml.euclid.RealMatrix;

/**
 * test Matrix stuff.
 * 
 * @author pmr
 * 
 */
public class MatrixTest {

	private final static Logger LOG = LoggerFactory.getLogger(MatrixTest.class);

	/**
	 * setup.
	 * 
	 * @throws Exception
	 */
	@BeforeEach
	public void setUp() throws Exception {
	}

	/**
	 * Asserts equality of RealMatrix.
	 * 
	 * checks for non-null, then equality of length, then individual elements
	 * 
	 * @param message
	 * @param a
	 *            expected array
	 * @param b
	 *            actual array
	 * @param eps
	 *            tolerance for agreement
	 */
	public static void assertEquals(String message, RealMatrix a, RealMatrix b,
			double eps) {
		if (a == null || b == null) {
			fail(getAssertFormat(message, "double[]", "null"));
		}
		int aRows = a.getRows();
		int bRows = b.getRows();
		int aCols = a.getCols();
		int bCols = b.getCols();
		if (aRows != bRows) {
			fail(getAssertFormat(message + "; unequal rows in matrices",
					S_EMPTY + aRows, S_EMPTY + bRows));
		}
		if (aCols != bCols) {
			fail(getAssertFormat(message + "; unequal cols in matrices",
					S_EMPTY + aCols, S_EMPTY + bCols));
		}
		double[][] aMat = a.getMatrix();
		double[][] bMat = b.getMatrix();
		for (int i = 0; i < aRows; i++) {
			for (int j = 0; j < aCols; j++) {
				if (!Real.isEqual(aMat[i][j], bMat[i][j], eps)) {
					fail(getAssertFormat(message + "; unequal element ("
							+ i + ", " + j + S_RBRAK, S_EMPTY + aMat[i][j],
							S_EMPTY + bMat[i][j]));
				}
			}
		}
	}

	/**
	 * Asserts equality of RealMatrix.
	 * 
	 * checks for non-null, then equality of length, then individual elements
	 * 
	 * @param message
	 * @param a
	 *            expected array
	 * @param b
	 *            actual array
	 */
	public static void assertEquals(String message, IntMatrix a, IntMatrix b) {
		if (a == null || b == null) {
			fail(getAssertFormat(message, "IntMatrix", "null"));
		}
		int aRows = a.getRows();
		int bRows = b.getRows();
		int aCols = a.getCols();
		int bCols = b.getCols();
		if (aRows != bRows) {
			fail(getAssertFormat(message + "; unequal rows in matrices",
					S_EMPTY + aRows, S_EMPTY + bRows));
		}
		if (aCols != bCols) {
			fail(getAssertFormat(message + "; unequal cols in matrices",
					S_EMPTY + aCols, S_EMPTY + bCols));
		}
		String s = Int.testEquals(a.getMatrix(), b.getMatrix());
		if (s != null) {
			fail(message + "; " + s);
		}
	}

	/** test */
	@Test
	public void testRealMatrix() {
		RealMatrix a = new RealMatrix(2, 3, new double[] { 11.0, 12.0, 13.0,
				21.0, 22.0, 23.0 });
		RealMatrix b = new RealMatrix(2, 3, new double[] { 11.0, 12.0, 13.0,
				21.0, 28.0, 23.0 });
		MatrixTest.assertEquals("MatrixTest", a, a, EPS);
		Assertions.assertNotNull(b);
	}

	/** test */
	@Test
	public void testIntMatrix() {
		IntMatrix a = new IntMatrix(2, 3, new int[] { 11, 12, 13, 21, 22, 23 });
		IntMatrix b = new IntMatrix(2, 3, new int[] { 11, 12, 13, 21, 28, 23 });
		Assertions.assertNotNull(b);
		Assertions.assertEquals(a, a, "MatrixTest");
	}

}
