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

/**
 * 
 */
package org.xmlcml.euclid.test;

import static org.xmlcml.euclid.EuclidConstants.EPS;
import static org.xmlcml.euclid.EuclidConstants.F_S;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.xmlcml.euclid.EuclidConstants;
import org.xmlcml.euclid.EuclidRuntimeException;
import org.xmlcml.euclid.Int;
import org.xmlcml.euclid.Util;

/**
 * @author pm286
 * 
 */
public class UtilTest {

	/**
	 * Test method for 'org.xmlcml.cml.base.CMLUtil.addElement(String[],
	 * String)'
	 */
	@Test
	public final void testAddElementToStringArray() {
		String[] array = new String[] { "a", "b" };
		String[] array1 = Util.addElementToStringArray(array, "c");
		Assertions.assertEquals(3, array1.length, "array");
		StringTestBase.assertEquals("array", new String[] { "a", "b", "c" },
				array1);
	}

	/**
	 * Test method for 'org.xmlcml.cml.base.CMLUtil.removeElement(String[],
	 * String)'
	 */
	@Test
	public final void testRemoveElement() {
		String[] array = new String[] { "a", "b", "c" };
		String[] array1 = Util.removeElementFromStringArray(array, "b");
		Assertions.assertEquals(2, array1.length, "array");
		StringTestBase.assertEquals("array", new String[] { "a", "c" }, array1);
	}

	/**
	 * Test method for 'org.xmlcml.cml.base.CMLUtil.createFile(File, String)'
	 */
	@Test
	public final void testCreateFile() {
		File dir = null;
		try {
			dir = Util.getResourceFile(EuclidTestUtils.BASE_RESOURCE);
		} catch (Exception e1) {
			throw new EuclidRuntimeException("should never throw " + e1);
		}
		File junk = new File(dir, "junk");
		if (junk.exists()) {
			junk.delete();
		}
		Assertions.assertTrue(!junk.exists(), "create");
		try {
			Util.createFile(dir, "junk");
		} catch (Exception e) {
			e.printStackTrace();
			throw new EuclidRuntimeException("should never throw " + e);
		}
		Assertions.assertTrue(junk.exists(), "should exist: " + junk.toString());
	}

	@Test
	public void testGetRelativeFilename() {
		String S = File.separator;
		File file1 = new File("a"+S+"b"+S+"c"+S+"d");
		File file2 = new File("a"+S+"b"+S+"e");
		String relative = Util.getRelativeFilename(file1, file2, "/");
		// this failed on other machines
//		Assert.assertEquals("relative", "../../e", relative);
		try {
			File file3 = new File(file1, relative);
			Assertions.assertEquals(file2.getCanonicalPath(), file3.getCanonicalPath(), "canonical");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	/**
	 * Test method for org.xmlcml.euclid.Util.BUG(java.lang.String,
	 * java.lang.Exception)}.
	 */
	@Test
	public final void testBUGStringException() {
		try {
			Util.BUG("foo", new Exception("bar"));
			Assertions.fail("should throw exception");
		} catch (RuntimeException e) {
			Assertions.assertEquals("BUG: (foo)should never throw: java.lang.Exception: bar",
					e
							.getMessage(), "bug");
		} catch (Exception e) {
			throw new EuclidRuntimeException("should never throw " + e);
		}
	}

	/**
	 * Test method for {org.xmlcml.euclid.Util.BUG(java.lang.Exception)}.
	 */
	@Test
	public final void testBUGException() {
		try {
			Util.BUG(new Exception("bar"));
			Assertions.fail("should throw exception");
		} catch (RuntimeException e) {
			Assertions.assertEquals("BUG: should never throw: java.lang.Exception: bar",
					e
							.getMessage(), "bug");
		} catch (Exception e) {
			throw new EuclidRuntimeException("should never throw " + e);
		}
	}

	/**
	 * @deprecated Test method for {@link org.xmlcml.euclid.Util#throwNYI()}.
	 */
	@Test
	public final void testNYI() {
		try {
			Util.throwNYI();
			Assertions.fail("should throw exception");
		} catch (RuntimeException e) {
			Assertions.assertEquals("not yet implemented", e.getMessage(), "NYI");
		} catch (Exception e) {
			throw new EuclidRuntimeException("should never throw " + e);
		}
	}

	/**
	 * Test method for {org.xmlcml.euclid.Util.BUG(java.lang.String)}.
	 */
	@Test
	public final void testBUGString() {
		try {
			Util.BUG("foo");
			Assertions.fail("should throw exception");
		} catch (RuntimeException e) {
			Assertions.assertEquals("BUG: (foo)should never throw: java.lang.RuntimeException",
					e.getMessage(),
					"bug");
		} catch (Exception e) {
			throw new EuclidRuntimeException("should never throw " + e);
		}
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#getInputStreamFromResource(java.lang.String)}
	 * .
	 */
	@Test
	public final void testGetInputStreamFromResource() {
		String filename = EuclidTestUtils.BASE_RESOURCE +EuclidConstants.U_S + "cml0.xml";
		InputStream is = null;
		try {
			is = Util.getInputStreamFromResource(filename);
		} catch (Exception e) {
			throw new EuclidRuntimeException("should never throw " + e);
		}
		try {
			int read=is.read();
			Assertions.assertTrue(read!=-1);
		} catch (Exception e) {
			throw new EuclidRuntimeException("should never throw " + e);
		}
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#getResource(java.lang.String)}.
	 */
	@Test
	public final void testGetResource() {
		String filename = EuclidTestUtils.BASE_RESOURCE +EuclidConstants.U_S + "cml0.xml";
		URL url = Util.getResource(filename);
		Assertions.assertNotNull(url, "url");
		Assertions.assertTrue(url.toString().endsWith(
				"/org/xmlcml/euclid/cml0.xml"), "target");
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#getResourceFile(java.lang.String[])}.
	 */
	@Test
	public final void testGetResourceFile() {
		String filename = EuclidTestUtils.BASE_RESOURCE +EuclidConstants.U_S + "cml0.xml";
		File file = null;
		try {
			file = Util.getResourceFile(filename);
		} catch (Exception e) {
			Assertions.fail("should never throw " + e);
		}
		Assertions.assertNotNull(file, "url");
		Assertions.assertTrue(file.toString().endsWith(
				"" + F_S + "org" + F_S + "xmlcml" + F_S + "euclid" + F_S+ "cml0.xml"), "target");
		Assertions.assertTrue(file.exists(), "file");
	}

	/**
	 * Test method for {at link
	 * org.xmlcml.cml.base.CMLUtil#buildPath(java.lang.String...)}.
	 */
	@Test
	public final void testBuildPath() {
		String s = Util.buildPath("foo", "bar", "plugh");
		Assertions.assertEquals("foo" + F_S + "bar" + F_S + "plugh", s, "build");
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#deleteFile(java.io.File, boolean)}.
	 */
	@Test
	public final void testDeleteFile() {
		File dir = Util.getTEMP_DIRECTORY();
		try {
			Util.createFile(dir, "grot");
		} catch (IOException e) {
			Assertions.fail("IOException " + e);
		}
		File file = new File(dir, "grot");
		Assertions.assertTrue(file.exists(), "exists");
		boolean deleteDirectory = false;
		Util.deleteFile(file, deleteDirectory);
		Assertions.assertFalse(file.exists(), "exists");
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#copyFile(java.io.File, java.io.File)}.
	 */
	@Test
	public final void testCopyFile() {
		try {
			File dir = Util.getTEMP_DIRECTORY();
			File file = new File(dir, "grot.txt");
			FileWriter fw = new FileWriter(file);
			fw.write("this is a line\n");
			fw.write("and another\n");
			fw.close();
			File outFile = new File(dir, "grotOut.txt");
			Util.copyFile(file, outFile);
			Assertions.assertTrue(outFile.exists(), "exists");
		} catch (IOException e) {
			Assertions.fail("IOException " + e);
		}
	}

	/**
	 * Test method for {@link org.xmlcml.euclid.Util#dump(java.net.URL)}.
	 */
	@Test
	public final void testDump() {
		try {
			File dir = Util.getTEMP_DIRECTORY();
			File file = new File(dir, "grot.txt");
			FileWriter fw = new FileWriter(file);
			fw.write("this is a line\n");
			fw.write("and another\n");
			fw.close();
			URL url = file.toURI().toURL();
			String s = Util.dump(url);
			String exp = "\n"
					+ " 116 104 105 115  32 105 115  32  97  32   this is a \n"
					+ " 108 105 110 101  10  97 110 100  32  97   line and a\n"
					+ " 110 111 116 104 101 114  10   nother ";
			Assertions.assertEquals(exp, s, "dump");
		} catch (Exception e) {
			Assertions.fail("IOException " + e);
		}
	}

	/**
	 * Test method for {@link org.xmlcml.euclid.Util#spaces(int)}.
	 */
	@Test
	public final void testSpaces() {
		Assertions.assertEquals("     ", Util.spaces(5), "spaces");
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#getSuffix(java.lang.String)}.
	 */
	@Test
	public final void testGetSuffix() {
		Assertions.assertEquals("txt", Util.getSuffix("foo.bar.txt"), "suffix");
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#truncateAndAddEllipsis(java.lang.String, int)}
	 * .
	 */
	@Test
	public final void testTruncateAndAddEllipsis() {
		Assertions.assertEquals("qwert ... ", Util
				.truncateAndAddEllipsis("qwertyuiop", 5), "suffix");
	}

	/**
	 * Test method for {@link org.xmlcml.euclid.Util#deQuote(java.lang.String)}.
	 */
	@Test
	public final void testDeQuote() {
		Assertions.assertEquals("This is a string", Util
				.deQuote("'This is a string'"), "deQuote");
		Assertions.assertEquals("This is a string", Util
				.deQuote("\"This is a string\""), "deQuote");
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#rightTrim(java.lang.String)}.
	 */
	@Test
	public final void testRightTrim() {
		Assertions.assertEquals(" This is a string", Util
				.rightTrim(" This is a string "), "deQuote");
	}

	/**
	 * Test method for {@link org.xmlcml.euclid.Util#leftTrim(java.lang.String)}
	 * .
	 */
	@Test
	public final void testLeftTrim() {
		Assertions.assertEquals("This is a string ", Util
				.leftTrim(" This is a string "), "deQuote");
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#indexOfBalancedBracket(char, java.lang.String)}
	 * .
	 */
	@Test
	public final void testIndexOfBalancedBracket() {
		String s = "(foo(bar)junk)grot";
		Assertions
				.assertEquals(13, Util.indexOfBalancedBracket('(',
						s), "balanced");
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#getCommaSeparatedStrings(java.lang.String)}
	 * .
	 */
	@Test
	public final void testGetCommaSeparatedStrings() {
		List<String> ss = Util
				.getCommaSeparatedStrings("aa, bb, \"cc dd\", ee ");
		Assertions.assertEquals(4, ss.size(), "list");
		Assertions.assertEquals("aa", ss.get(0), "s0");
		Assertions.assertEquals(" bb", ss.get(1), "s1");
		Assertions.assertEquals(" \"cc dd\"", ss.get(2), "s2");
		Assertions.assertEquals(" ee", ss.get(3), "s3");
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#createCommaSeparatedStrings(java.util.List)}
	 * .
	 */
	@Test
	public final void testCreateCommaSeparatedStrings() {
		List<String> ss = new ArrayList<String>();
		ss.add("aa");
		ss.add("bb");
		ss.add("cc \"B\" dd");
		ss.add("ee");
		String s = Util.createCommaSeparatedStrings(ss);
		Assertions.assertEquals("aa,bb,\"cc \"\"B\"\" dd\",ee", s, "comma");
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#quoteConcatenate(java.lang.String[])}.
	 */
	@Test
	public final void testQuoteConcatenate() {
		String[] ss = new String[4];
		ss[0] = "aa";
		ss[1] = "bb";
		ss[2] = "cc \"B\" dd";
		ss[3] = "ee";
		String s = Util.quoteConcatenate(ss);
		Assertions.assertEquals("aa bb \"cc \"B\" dd\" ee", s, "quote");
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#indexOf(java.lang.String, java.lang.String[], boolean)}
	 * .
	 */
	@Test
	public final void testIndexOf() {
		String[] ss = new String[4];
		ss[0] = "aa";
		ss[1] = "bb";
		ss[2] = "cc \"B\" dd";
		ss[3] = "ee";
		boolean ignoreCase = false;
		Assertions.assertEquals(1, Util.indexOf("bb", ss, ignoreCase), "index");
		Assertions.assertEquals(-1, Util.indexOf("BB", ss, ignoreCase), "index");
		ignoreCase = true;
		Assertions.assertEquals(1, Util.indexOf("BB", ss, ignoreCase), "index");
		Assertions.assertEquals(-1, Util.indexOf("XX", ss, ignoreCase), "index");
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#removeHTML(java.lang.String)}.
	 */
	@Test
	public final void testRemoveHTML() {
		String s = "<p>This <i>is</i> a para</p>";
		String ss = Util.removeHTML(s);
		Assertions.assertEquals("This is a para", ss, "html");
	}

	/**
	 * Test method for {@link org.xmlcml.euclid.Util#warning(java.lang.String)}.
	 */
	@Test
	public final void testWarning() {
		// no useful method
	}

	/**
	 * Test method for {@link org.xmlcml.euclid.Util#message(java.lang.String)}.
	 */
	@Test
	public final void testMessage() {
		// no useful method
	}

	/**
	 * Test method for {@link org.xmlcml.euclid.Util#error(java.lang.String)}.
	 */
	@Test
	public final void testError() {
		// no useful method
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#BUG(java.lang.String, java.lang.Throwable)}
	 * .
	 */
	@Test
	public final void testBUGStringThrowable() {
		// no useful method
	}

	/**
	 * Test method for {@link org.xmlcml.euclid.Util#BUG(java.lang.Throwable)}.
	 */
	@Test
	public final void testBUGThrowable() {
		// no useful method
	}

	/**
	 * Test method for {@link org.xmlcml.euclid.Util#getPWDName()}.
	 */
	@Test
	public final void testGetPWDName() {
		// no useful method
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#substituteString(java.lang.String, java.lang.String, java.lang.String, int)}
	 * .
	 */
	@Test
	public final void testSubstituteString() {
		String s = "AAA";
		String oldSubstring = "A";
		String newSubstring = "aa";
		String ss = Util.substituteString(s, oldSubstring, newSubstring, 2);
		Assertions.assertEquals("aaaaA", ss, "substitute");
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#substituteStrings(java.lang.String, java.lang.String[], java.lang.String[])}
	 * .
	 */
	@Test
	public final void testSubstituteStrings() {
		String s = "AAABBBCCCAAADDDSS";
		String[] oldSubstring = new String[] { "AA", "CC", "D" };
		String[] newSubstring = new String[] { "aa", "cc", "d" };
		String ss = Util.substituteStrings(s, oldSubstring, newSubstring);
		Assertions.assertEquals("aaABBBccCaaAdddSS", ss, "substitute");
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#substituteDOSbyAscii(java.lang.String)}.
	 */
	@Test
	public final void testSubstituteDOSbyAscii() {
		String ss = Util.substituteDOSbyAscii("" + (char) 161);
		Assertions.assertEquals(237, (int) ss.charAt(0), "char");
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#substituteEquals(java.lang.String)}.
	 */
	@Test
	public final void testSubstituteEquals() {
		String ss = Util.substituteEquals("=20");
		Assertions.assertEquals(EuclidConstants.S_SPACE, ss, "equals");
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#getIntFromHex(java.lang.String)}.
	 */
	@Test
	public final void testGetIntFromHex() {
		Assertions.assertEquals(2707, Util.getIntFromHex("A93"), "hex");
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#capitalise(java.lang.String)}.
	 */
	@Test
	public final void testCapitalise() {
		Assertions.assertEquals("This is fred", Util
				.capitalise("this is fred"), "capital");
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#toCamelCase(java.lang.String)}.
	 */
	@Test
	public final void testToCamelCase() {
		Assertions.assertEquals("thisIsFred", Util
				.toCamelCase("this is fred"), "capital");
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#readByteArray(java.lang.String)}.
	 */
	@Test
	public final void testReadByteArrayString() {
		// String filename;
		// byte[] bb = Util.readByteArray(filename);
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#readByteArray(java.io.DataInputStream)}.
	 */
	@Test
	public final void testReadByteArrayDataInputStream() {
		// not yet tested
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#stripISOControls(java.lang.String)}.
	 */
	@Test
	public final void testStripISOControls() {
		// not yet tested
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#normaliseWhitespace(java.lang.String)}.
	 */
	@Test
	public final void testNormaliseWhitespace() {
		Assertions.assertEquals("this is fred", Util
				.normaliseWhitespace("this   is      fred"), "capital");
	}

	/**
	 * Test method for {@link org.xmlcml.euclid.Util#stripNewlines(byte[])}.
	 */
	@Test
	public final void testStripNewlines() {
		Assertions.assertEquals("this is fred", Util
				.normaliseWhitespace("this\nis\nfred"), "capital");
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#getFileOutputStream(java.lang.String)}.
	 */
	@Test
	public final void testGetFileOutputStream() {
		// not yet implemented
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#outputFloat(int, int, double)}.
	 */
	@Test
	public final void testOutputFloat() {
		// fail("Not yet implemented"); // TODO
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#outputNumber(int, int, double)}.
	 */
	@Test
	public final void testOutputNumber() {
		// fail("Not yet implemented"); // TODO
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#invert(java.util.Hashtable)}.
	 */
	@Test
	public final void testInvert() {
		// fail("Not yet implemented"); // TODO
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#concatenate(double[], java.lang.String)}.
	 */
	@Test
	public final void testConcatenateDoubleArrayString() {
		double[] ss = new double[] { 1.2, 3.4, 5.6 };
		String s = Util.concatenate(ss, EuclidConstants.S_SPACE);
		Assertions.assertEquals("1.2 3.4 5.6", s, "Concat");
		s = Util.concatenate(ss, EuclidConstants.S_COMMA);
		Assertions.assertEquals("1.2,3.4,5.6", s, "Concat");
	}

	@Test
	public void testConcatenateInfinityAndBeyond() {
		double[] ss = new double[] { Double.POSITIVE_INFINITY,
				Double.NEGATIVE_INFINITY, Double.NaN };
		Assertions.assertEquals("INF -INF NaN",
				Util.concatenate(ss, EuclidConstants.S_SPACE), "Concat infinities according to XSD");
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#concatenate(double[][], java.lang.String)}.
	 */
	@Test
	public final void testConcatenateDoubleArrayArrayString() {
		double[][] ss = new double[][] { new double[] { 1.2, 3.4, 5.6 },
				new double[] { 1.1, 2.2, 3.3, 4.4 } };
		String s = Util.concatenate(ss, EuclidConstants.S_SPACE);
		Assertions.assertEquals("1.2 3.4 5.6 1.1 2.2 3.3 4.4", s, "Concat");
		s = Util.concatenate(ss, EuclidConstants.S_COMMA);
		Assertions.assertEquals("1.2,3.4,5.6,1.1,2.2,3.3,4.4", s, "Concat");
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#splitToIntArray(java.lang.String, java.lang.String)}
	 * .
	 */
	@Test
	public final void testSplitToIntArray() {
		int[] ii = Util.splitToIntArray("1 2 3 4", EuclidConstants.S_SPACE);
		String s = Int.testEquals((new int[] { 1, 2, 3, 4 }), ii);
		if (s != null) {
			Assertions.fail("int split" + "; " + s);
		}
		ii = Util.splitToIntArray("1,2,3,4", EuclidConstants.S_COMMA);
		s = Int.testEquals((new int[] { 1, 2, 3, 4 }), ii);
		if (s != null) {
			Assertions.fail("int split" + "; " + s);
		}
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#splitToDoubleArray(java.lang.String, java.lang.String)}
	 * .
	 */
	@Test
	public final void testSplitToDoubleArray() {
		double[] dd = Util.splitToDoubleArray("1.1 2.2 3.3 4.4", EuclidConstants.S_SPACE);
		DoubleTestBase.assertEquals("double split", new double[] { 1.1, 2.2,
				3.3, 4.4 }, dd, EPS);
		dd = Util.splitToDoubleArray("1.1,2.2,3.3,4.4", EuclidConstants.S_COMMA);
		DoubleTestBase.assertEquals("double split", new double[] { 1.1, 2.2,
				3.3, 4.4 }, dd, EPS);
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#concatenate(int[], java.lang.String)}.
	 */
	@Test
	public final void testConcatenateIntArrayString() {
		int[] ii = new int[] { 1, 2, 3, 4 };
		String s = Util.concatenate(ii, EuclidConstants.S_SPACE);
		Assertions.assertEquals("1 2 3 4", s, "int split");
		ii = new int[] { 1, 2, 3, 4 };
		s = Util.concatenate(ii, EuclidConstants.S_COMMA);
		Assertions.assertEquals("1,2,3,4", s, "int split");
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#concatenate(java.lang.String[], java.lang.String)}
	 * .
	 */
	@Test
	public final void testConcatenateStringArrayString() {
		String[] ii = new String[] { "a", "b", "c", "d" };
		String s = Util.concatenate(ii, EuclidConstants.S_SPACE);
		Assertions.assertEquals("a b c d", s, "int split");
		ii = new String[] { "a", "b", "c", "d" };
		s = Util.concatenate(ii, EuclidConstants.S_COMMA);
		Assertions.assertEquals("a,b,c,d", s, "int split");
	}

	/**
	 * Test method for
	 * {@link org.xmlcml.euclid.Util#containsString(java.lang.String[], java.lang.String)}
	 * .
	 */
	@Test
	public final void testContainsString() {
		Assertions.assertTrue(Util.containsString(new String[] { "aa",
				"bb", "cc" }, "bb"), "contains");
		Assertions.assertFalse(Util.containsString(new String[] { "aa",
				"bb", "cc" }, "xx"), "contains");
	}

	/**
	 * Test method for {@link org.xmlcml.euclid.Util#getPrime(int)}.
	 */
	@Test
	public final void testGetPrime() {
		int i = Util.getPrime(0);
		Assertions.assertEquals(2, i, "0");
		i = Util.getPrime(1);
		Assertions.assertEquals(3, i, "1");
		i = Util.getPrime(4);
		Assertions.assertEquals(11, i, "4");
		i = Util.getPrime(10);
		Assertions.assertEquals(31, i, "10");
		i = Util.getPrime(100);
		Assertions.assertEquals(547, i, "100");
		i = Util.getPrime(1000);
		Assertions.assertEquals(7927, i, "1000");
		i = Util.getPrime(100);
		Assertions.assertEquals(547, i, "100");
	}

	@Test
	public final void testSortByEmbeddedInteger() {
		String[] ss = { "a123", "b213", "aa1", "ac9", "ax22", };
		List<String> ssList = new ArrayList<String>();
		for (String s : ss) {
			ssList.add(s);
		}
		Util.sortByEmbeddedInteger(ssList);
		Assertions.assertEquals("aa1", ssList.get(0), "0");
		Assertions.assertEquals("ac9", ssList.get(1), "1");
		Assertions.assertEquals("ax22", ssList.get(2), "2");
		Assertions.assertEquals("a123", ssList.get(3), "3");
		Assertions.assertEquals("b213", ssList.get(4), "4");
	}

	@Test
	@Disabled ("switch off if server is down")
	public void testHTTP() throws IOException {
		// will fail if server is down
		String s = "Isopropyl 3-(hydroxymethyl)pyridine-2-carboxylate";
		String u = "http://opsin.ch.cam.ac.uk/opsin/";
		s = URLEncoder.encode(s, "UTF-8");
		String mediaType = "chemical/x-cml";
		List<String> lines = Util.getRESTQueryAsLines(s, u, mediaType);
		Assertions.assertEquals(88, lines.size(), "lines");
	}


}
