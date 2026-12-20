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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.xmlcml.euclid.ParsedSymop;
import org.xmlcml.euclid.Transform3;

public class ParsedSymopTest {

	private final static Logger LOG = LoggerFactory.getLogger(ParsedSymopTest.class);

	@Test
	public void parseXYZ() {
		ParsedSymop symop = ParsedSymop.createSymop("x");
		assertEquals("x", symop.getXyz(), "xyz");
		symop = ParsedSymop.createSymop("X");
		assertEquals("x", symop.getXyz(), "xyz");
		symop = ParsedSymop.createSymop("y");
		assertEquals("y", symop.getXyz(), "xyz");
		symop = ParsedSymop.createSymop("+z");
		assertEquals("z", symop.getXyz(), "xyz");
		symop = ParsedSymop.createSymop("-z");
		assertEquals("-z", symop.getXyz(), "xyz");
		assertEquals("", symop.getXyz1(), "xyz");
		assertNull(symop.getNumber(), "xyz");
		try {
			symop = ParsedSymop.createSymop("a");
			fail();
		} catch (Exception e) {
			
		}
	}
	
	@Test
	public void parseXYZXYZ() {
		ParsedSymop symop = ParsedSymop.createSymop("+x-y");
		assertEquals("x", symop.getXyz(), "xyz");
		assertEquals("-y", symop.getXyz1(), "xyz");
		symop = ParsedSymop.createSymop("-x-y");
		assertEquals("-x", symop.getXyz(), "xyz");
		assertEquals("-y", symop.getXyz1(), "xyz");
		symop = ParsedSymop.createSymop("-x+y");
		assertEquals("-x", symop.getXyz(), "xyz");
		assertEquals("y", symop.getXyz1(), "xyz");
		try {
			symop = ParsedSymop.createSymop("xy");
		} catch (Exception e) {
			LOG.debug("'xy' is not picked up as error, sorry");
		}
	}
	
	@Test
	public void parseNUMB_XYZ() {
		ParsedSymop symop = ParsedSymop.createSymop("0.5+x");
		assertEquals("x", symop.getXyz(), "xyz");
		assertEquals("", symop.getXyz1(), "xyz");
		assertEquals(0.5, symop.getNumber(), 0.001, "xyz");
		symop = ParsedSymop.createSymop(".25-y");
		assertEquals("-y", symop.getXyz(), "xyz");
		assertEquals("", symop.getXyz1(), "xyz");
		assertEquals(0.25, symop.getNumber(), 0.001, "xyz");
		symop = ParsedSymop.createSymop("-0.75+z");
		assertEquals("z", symop.getXyz(), "xyz");
		assertEquals("", symop.getXyz1(), "xyz");
		assertEquals(-0.75, symop.getNumber(), 0.001, "xyz");
	}
	
	
	@Test
	public void parseNUMB_XYZXYZ() {
		ParsedSymop symop = ParsedSymop.createSymop("0.5+x+y");
		assertEquals("x", symop.getXyz(), "xyz");
		assertEquals("y", symop.getXyz1(), "xyz");
		assertEquals(0.5, symop.getNumber(), 0.001, "xyz");
		symop = ParsedSymop.createSymop(".25-y-x");
		assertEquals("-y", symop.getXyz(), "xyz");
		assertEquals("-x", symop.getXyz1(), "xyz");
		assertEquals(0.25, symop.getNumber(), 0.001, "xyz");
		symop = ParsedSymop.createSymop("-0.75+z-x");
		assertEquals("z", symop.getXyz(), "xyz");
		assertEquals("-x", symop.getXyz1(), "xyz");
		assertEquals(-0.75, symop.getNumber(), 0.001, "xyz");
	}
	
	@Test
	public void parseFRACT_XYZ() {
		ParsedSymop symop = ParsedSymop.createSymop("1/2+x");
		assertEquals("x", symop.getXyz(), "xyz");
		assertEquals("", symop.getXyz1(), "xyz");
		assertEquals(0.5, symop.getNumber(), 0.001, "xyz");
		symop = ParsedSymop.createSymop("1/4-y");
		assertEquals("-y", symop.getXyz(), "xyz");
		assertEquals("", symop.getXyz1(), "xyz");
		assertEquals(0.25, symop.getNumber(), 0.001, "xyz");
		symop = ParsedSymop.createSymop("-3/4+z");
		assertEquals("z", symop.getXyz(), "xyz");
		assertEquals("", symop.getXyz1(), "xyz");
		assertEquals(-0.75, symop.getNumber(), 0.001, "xyz");
	}
	
	@Test
	public void parseFRACT_XYZXYZ() {
		ParsedSymop symop = ParsedSymop.createSymop("1/2+x+y");
		assertEquals("x", symop.getXyz(), "xyz");
		assertEquals("y", symop.getXyz1(), "xyz");
		assertEquals(0.5, symop.getNumber(), 0.001, "xyz");
		symop = ParsedSymop.createSymop("1/4-y-x");
		assertEquals("-y", symop.getXyz(), "xyz");
		assertEquals("-x", symop.getXyz1(), "xyz");
		assertEquals(0.25, symop.getNumber(), 0.001, "xyz");
		symop = ParsedSymop.createSymop("-3/4+z-x");
		assertEquals("z", symop.getXyz(), "xyz");
		assertEquals("-x", symop.getXyz1(), "xyz");
		assertEquals(-0.75, symop.getNumber(), 0.001, "xyz");
	}
	
	
	
	@Test
	public void parseXYZ_NUMB() {
		ParsedSymop symop = ParsedSymop.createSymop("x+0.5");
		assertEquals("x", symop.getXyz(), "xyz");
		assertEquals("", symop.getXyz1(), "xyz");
		assertEquals(0.5, symop.getNumber(), 0.001, "xyz");
		symop = ParsedSymop.createSymop("-y+.25");
		assertEquals("-y", symop.getXyz(), "xyz");
		assertEquals("", symop.getXyz1(), "xyz");
		assertEquals(0.25, symop.getNumber(), 0.001, "xyz");
		symop = ParsedSymop.createSymop("z-0.75");
		assertEquals("z", symop.getXyz(), "xyz");
		assertEquals("", symop.getXyz1(), "xyz");
		assertEquals(-0.75, symop.getNumber(), 0.001, "xyz");
	}
	
	
	@Test
	public void parseXYZXYZ_NUMB() {
		ParsedSymop symop = ParsedSymop.createSymop("x+y+0.5");
		assertEquals("x", symop.getXyz(), "xyz");
		assertEquals("y", symop.getXyz1(), "xyz");
		assertEquals(0.5, symop.getNumber(), 0.001, "xyz");
		symop = ParsedSymop.createSymop("-y-x+.25");
		assertEquals("-y", symop.getXyz(), "xyz");
		assertEquals("-x", symop.getXyz1(), "xyz");
		assertEquals(0.25, symop.getNumber(), 0.001, "xyz");
		symop = ParsedSymop.createSymop("z-x-0.75");
		assertEquals("z", symop.getXyz(), "xyz");
		assertEquals("-x", symop.getXyz1(), "xyz");
		assertEquals(-0.75, symop.getNumber(), 0.001, "xyz");
	}
	
	@Test
	public void parseXYZ_FRACT() {
		ParsedSymop symop = ParsedSymop.createSymop("x+1/2");
		assertEquals("x", symop.getXyz(), "xyz");
		assertEquals("", symop.getXyz1(), "xyz");
		assertEquals(0.5, symop.getNumber(), 0.001, "xyz");
		symop = ParsedSymop.createSymop("-y+1/4");
		assertEquals("-y", symop.getXyz(), "xyz");
		assertEquals("", symop.getXyz1(), "xyz");
		assertEquals(0.25, symop.getNumber(), 0.001, "xyz");
		symop = ParsedSymop.createSymop("z-3/4");
		assertEquals("z", symop.getXyz(), "xyz");
		assertEquals("", symop.getXyz1(), "xyz");
		assertEquals(-0.75, symop.getNumber(), 0.001, "xyz");
	}
	
	@Test
	public void parseXYZXYZ_FRACT() {
		ParsedSymop symop = ParsedSymop.createSymop("x+y+1/2");
		assertEquals("x", symop.getXyz(), "xyz");
		assertEquals("y", symop.getXyz1(), "xyz");
		assertEquals(0.5, symop.getNumber(), 0.001, "xyz");
		symop = ParsedSymop.createSymop("-y-x+1/4");
		assertEquals("-y", symop.getXyz(), "xyz");
		assertEquals("-x", symop.getXyz1(), "xyz");
		assertEquals(0.25, symop.getNumber(), 0.001, "xyz");
		symop = ParsedSymop.createSymop("z-x-3/4");
		assertEquals("z", symop.getXyz(), "xyz");
		assertEquals("-x", symop.getXyz1(), "xyz");
		assertEquals(-0.75, symop.getNumber(), 0.001, "xyz");
	}
	
	@Test
	public void createTransformTest() {
		Transform3 transform = ParsedSymop.createTransform(new String[]{"x+y+1/2", "-y-x+1/4", "z-x-3/4"});
		assertEquals("{4,4}\n"+
"(1.0,1.0,0.0,0.5)\n"+
"(-1.0,-1.0,0.0,0.25)\n"+
"(-1.0,0.0,1.0,-0.75)\n"+
"(0.0,0.0,0.0,1.0)", transform.toString(), "matrix");
	}
	
	
}
