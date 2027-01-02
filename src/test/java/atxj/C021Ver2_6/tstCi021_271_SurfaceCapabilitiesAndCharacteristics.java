// TYPE: Variable

package atxj.C021Ver2_6;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import atxj.categories.C021Ver2_6.Ci021_271_SurfaceCapabilitiesAndCharacteristics;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.Uap;
import atxj.common.VariableDataItem;
import atxj.utils.utils;

public class tstCi021_271_SurfaceCapabilitiesAndCharacteristics extends VariableDataItem<Ci021_271_SurfaceCapabilitiesAndCharacteristics> {

    protected Uap m_uap = new Uap(32);

    protected byte[] m_string;
    protected byte[] m_zeroed_string;

    // You can remove any or all of the following functions if their bodies would
    // be empty.

    public tstCi021_271_SurfaceCapabilitiesAndCharacteristics() {
        m_string = new byte[255];
        Arrays.fill(m_string, (byte) 255);

        m_zeroed_string = new byte[255];

        Arrays.fill(m_zeroed_string, (byte) 0);
    }

    // Class members declared here can be used by all tests in the test suite
    // for Foo.
    @Override
    public void setFRN(int frn) {
        m_uap.setPosition(frn);
    }

    @Override
    public void resetFRN(int frn) {
        m_uap.resetPosition(frn);
    }

    @Override
    public boolean isUAPSet(int frn) {
        return (m_uap.getPosition(frn) != 0);
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("empty objects")
    public void emptyTest() {
        // check that the empty item can not be serialized
        final Ci021_271_SurfaceCapabilitiesAndCharacteristics item = new Ci021_271_SurfaceCapabilitiesAndCharacteristics();

        this.setFRN(5);
        item.setUAPFRN(this, 5);

        // check the item: empty
        assertEquals(item.isEmpty(), true);

        AtxjArrayOutputStream str = new AtxjArrayOutputStream(100);
        int len = 0;
        len = item.serialize(str);

        // check that the returned length is 0
        assertEquals(len, 0);

        // check that the item is still empty
        assertEquals(item.isEmpty(), true);

        // copy construction of an empty item
        final Ci021_271_SurfaceCapabilitiesAndCharacteristics dst = new Ci021_271_SurfaceCapabilitiesAndCharacteristics(item);
        assertEquals(dst.isEmpty(), true);

    }

///////////////////////////////////////////////////////////
    @Test
    @DisplayName("set/get methods")
    public void setGetTest() {
        // TEST 1
        // verify that after filling one field of the item the others remain set to 0
        final Ci021_271_SurfaceCapabilitiesAndCharacteristics item = new Ci021_271_SurfaceCapabilitiesAndCharacteristics();
        // Link the item to the UAP
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);
        // Verify that the item is empty
        assertEquals(item.isEmpty(), true);
        // Verify that uap is empty
        assertTrue(m_uap.to_string().isEmpty());

        // cotrollo degli Fx
        // TEST 1
// Test for Spare1
// test for maximum value
        item.setSpare1(3);
        assertEquals( item.getSpare1(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getPOA(), 0 );
        assertEquals( item.getCdtiS(), 0 );
        assertEquals( item.getB2Low(), 0 );
        assertEquals( item.getRAS(), 0 );
        assertEquals( item.getIDENT(), 0 );
        assertEquals( item.getLW(), 0 );
        assertEquals( item.getSpare2(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), false);
        assertEquals( item.isFX2Set(), false);

        item.clear();
// End test for Spare1

// Test for POA
// test for maximum value
        item.setPOA(1);
        assertEquals( item.getPOA(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSpare1(), 0 );
        assertEquals( item.getCdtiS(), 0 );
        assertEquals( item.getB2Low(), 0 );
        assertEquals( item.getRAS(), 0 );
        assertEquals( item.getIDENT(), 0 );
        assertEquals( item.getLW(), 0 );
        assertEquals( item.getSpare2(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), false);
        assertEquals( item.isFX2Set(), false);

        item.clear();
// End test for POA

// Test for CdtiS
// test for maximum value
        item.setCdtiS(1);
        assertEquals( item.getCdtiS(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSpare1(), 0 );
        assertEquals( item.getPOA(), 0 );
        assertEquals( item.getB2Low(), 0 );
        assertEquals( item.getRAS(), 0 );
        assertEquals( item.getIDENT(), 0 );
        assertEquals( item.getLW(), 0 );
        assertEquals( item.getSpare2(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), false);
        assertEquals( item.isFX2Set(), false);

        item.clear();
// End test for CdtiS

// Test for B2Low
// test for maximum value
        item.setB2Low(1);
        assertEquals( item.getB2Low(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSpare1(), 0 );
        assertEquals( item.getPOA(), 0 );
        assertEquals( item.getCdtiS(), 0 );
        assertEquals( item.getRAS(), 0 );
        assertEquals( item.getIDENT(), 0 );
        assertEquals( item.getLW(), 0 );
        assertEquals( item.getSpare2(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), false);
        assertEquals( item.isFX2Set(), false);

        item.clear();
// End test for B2Low

// Test for RAS
// test for maximum value
        item.setRAS(1);
        assertEquals( item.getRAS(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSpare1(), 0 );
        assertEquals( item.getPOA(), 0 );
        assertEquals( item.getCdtiS(), 0 );
        assertEquals( item.getB2Low(), 0 );
        assertEquals( item.getIDENT(), 0 );
        assertEquals( item.getLW(), 0 );
        assertEquals( item.getSpare2(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), false);
        assertEquals( item.isFX2Set(), false);

        item.clear();
// End test for RAS

// Test for IDENT
// test for maximum value
        item.setIDENT(1);
        assertEquals( item.getIDENT(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSpare1(), 0 );
        assertEquals( item.getPOA(), 0 );
        assertEquals( item.getCdtiS(), 0 );
        assertEquals( item.getB2Low(), 0 );
        assertEquals( item.getRAS(), 0 );
        assertEquals( item.getLW(), 0 );
        assertEquals( item.getSpare2(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), false);
        assertEquals( item.isFX2Set(), false);

        item.clear();
// End test for IDENT

// Test for LW
// test for maximum value
        item.setLW(15);
        assertEquals( item.getLW(), 15 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSpare1(), 0 );
        assertEquals( item.getPOA(), 0 );
        assertEquals( item.getCdtiS(), 0 );
        assertEquals( item.getB2Low(), 0 );
        assertEquals( item.getRAS(), 0 );
        assertEquals( item.getIDENT(), 0 );
        assertEquals( item.getSpare2(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), false);

        item.clear();
// End test for LW

// Test for Spare2
// test for maximum value
        item.setSpare2(7);
        assertEquals( item.getSpare2(), 7 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSpare1(), 0 );
        assertEquals( item.getPOA(), 0 );
        assertEquals( item.getCdtiS(), 0 );
        assertEquals( item.getB2Low(), 0 );
        assertEquals( item.getRAS(), 0 );
        assertEquals( item.getIDENT(), 0 );
        assertEquals( item.getLW(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), false);

        item.clear();
// End test for Spare2

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("uap methods")
    public void uapTest() {
        // TEST 2
        // 1. verify that as setting a single field of the item the UAP is filled in
        // 2. each time the item is cleaned up, the UAP becomes empty
        final Ci021_271_SurfaceCapabilitiesAndCharacteristics item = new Ci021_271_SurfaceCapabilitiesAndCharacteristics();
        // Link the item to the UAP
        item.setUAPFRN( this, 5 );
        // Verify that the item is empty
        assertEquals( item.isEmpty(), true );
        // Verify that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );

        // TEST 2
// Test for Spare1
// test for maximum value
        item.setSpare1(3);
        assertEquals( item.getSpare1(), 3 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for Spare1

// Test for POA
// test for maximum value
        item.setPOA(1);
        assertEquals( item.getPOA(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for POA

// Test for CdtiS
// test for maximum value
        item.setCdtiS(1);
        assertEquals( item.getCdtiS(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for CdtiS

// Test for B2Low
// test for maximum value
        item.setB2Low(1);
        assertEquals( item.getB2Low(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for B2Low

// Test for RAS
// test for maximum value
        item.setRAS(1);
        assertEquals( item.getRAS(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for RAS

// Test for IDENT
// test for maximum value
        item.setIDENT(1);
        assertEquals( item.getIDENT(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for IDENT

// Test for LW
// test for maximum value
        item.setLW(15);
        assertEquals( item.getLW(), 15 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for LW

// Test for Spare2
// test for maximum value
        item.setSpare2(7);
        assertEquals( item.getSpare2(), 7 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for Spare2

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("serialize methods")
    public void serializeTest() {
        // TEST 3
        final Ci021_271_SurfaceCapabilitiesAndCharacteristics item = new Ci021_271_SurfaceCapabilitiesAndCharacteristics();
        item.setUAPFRN( this, 5 );
        assertEquals( item.isEmpty(), true );
        assertEquals( m_uap.isEmpty(), true );

        // TEST 3
        AtxjArrayOutputStream serial = new AtxjArrayOutputStream(1000);

// serialize returns an empty string for an empty item
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "" );

// Test for Spare1
// test for maximum value
        item.setSpare1(3);
        assertEquals( item.getSpare1(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "c0" );
        item.clear();
// End test for Spare1

// Test for POA
// test for maximum value
        item.setPOA(1);
        assertEquals( item.getPOA(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "20" );
        item.clear();
// End test for POA

// Test for CdtiS
// test for maximum value
        item.setCdtiS(1);
        assertEquals( item.getCdtiS(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "10" );
        item.clear();
// End test for CdtiS

// Test for B2Low
// test for maximum value
        item.setB2Low(1);
        assertEquals( item.getB2Low(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "08" );
        item.clear();
// End test for B2Low

// Test for RAS
// test for maximum value
        item.setRAS(1);
        assertEquals( item.getRAS(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "04" );
        item.clear();
// End test for RAS

// Test for IDENT
// test for maximum value
        item.setIDENT(1);
        assertEquals( item.getIDENT(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "02" );
        item.clear();
// End test for IDENT

// Test for LW
// test for maximum value
        item.setLW(15);
        assertEquals( item.getLW(), 15 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 f0" );
        item.clear();
// End test for LW

// Test for Spare2
// test for maximum value
        item.setSpare2(7);
        assertEquals( item.getSpare2(), 7 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 0e" );
        item.clear();
// End test for Spare2

        // test for serialize overflow
        serial.reset();
        // test for maximum value
        item.setSpare1(3);
        assertEquals( item.getSpare1(), 3 );
        assertEquals( item.isEmpty(), false );

        item.serialize(serial);
        int availableOctets = serial.available();
        int individualLength = serial.count();
        // insert data until there is enough room
        while (availableOctets >= individualLength) {
            assertTrue(item.serialize(serial) > 0);
            availableOctets = serial.available();
        }
        // oveflow
        assertEquals(item.serialize(serial), -1);
        // end test for serialize overflow
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("unserialize methods")
    public void unserializeTest() {
        // TEST 4
        // Verify that the item can be correctly deserialized
        final Ci021_271_SurfaceCapabilitiesAndCharacteristics item = new Ci021_271_SurfaceCapabilitiesAndCharacteristics();
        item.setUAPFRN( this, 5 );

        byte[] src0 = utils.hexString2ByteArray( "01 00" );
        AtxjArrayInputStream atxjStream0 = new AtxjArrayInputStream( src0 );
        int start_position0 = src0.length;
        this.setFRN(5);
// unserialize the item
        item.unserialize( atxjStream0 );
// verify that all the input string has been read
        assertEquals( start_position0, atxjStream0.count() );
// verify the content of Spare1
        assertEquals( item.getSpare1(), 0 );
// verify the content of POA
        assertEquals( item.getPOA(), 0 );
// verify the content of CdtiS
        assertEquals( item.getCdtiS(), 0 );
// verify the content of B2Low
        assertEquals( item.getB2Low(), 0 );
// verify the content of RAS
        assertEquals( item.getRAS(), 0 );
// verify the content of IDENT
        assertEquals( item.getIDENT(), 0 );
// verify the content of LW
        assertEquals( item.getLW(), 0 );
// verify the content of Spare2
        assertEquals( item.getSpare2(), 0 );
// verify that UAP has been set
        assertEquals( m_uap.isEmpty(), false );

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream0 ), -1 );
// clean up
        item.clear();

        byte[] src1 = utils.hexString2ByteArray( "ff fe" );
        AtxjArrayInputStream atxjStream1 = new AtxjArrayInputStream( src1 );
        int start_position1 = src1.length;
        this.setFRN(5);
// unserialize the item
        item.unserialize( atxjStream1 );
// verify that all the input string has been read
        assertEquals( start_position1, atxjStream1.count() );
// verify the content of Spare1
        assertEquals( item.getSpare1(), 3);
// verify the content of POA
        assertEquals( item.getPOA(), 1);
// verify the content of CdtiS
        assertEquals( item.getCdtiS(), 1);
// verify the content of B2Low
        assertEquals( item.getB2Low(), 1);
// verify the content of RAS
        assertEquals( item.getRAS(), 1);
// verify the content of IDENT
        assertEquals( item.getIDENT(), 1);
// verify the content of LW
        assertEquals( item.getLW(), 15);
// verify the content of Spare2
        assertEquals( item.getSpare2(), 7);
// verify that UAP has been set
        assertEquals( m_uap.isEmpty(), false );

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream1 ), -1 );
// clean up
        item.clear();

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("assignment methods")
    public void assignmentTest() {
        // TEST 5
        // Verify that an assigned item does not inherit the capability
        // of setting the UAP of the source item

        // check that the UAP is empty
        assertTrue( m_uap.to_string().isEmpty() );

        final Ci021_271_SurfaceCapabilitiesAndCharacteristics item_src = new Ci021_271_SurfaceCapabilitiesAndCharacteristics();
        this.setFRN(17);
        // link the uap to the item
        item_src.setUAPFRN( this, 17 );

        // set the item
        item_src.setSpare1(3 );
        item_src.setPOA(1 );
        item_src.setCdtiS(1 );
        item_src.setB2Low(1 );
        item_src.setRAS(1 );
        item_src.setIDENT(1 );
        item_src.setLW(15 );
        item_src.setSpare2(7 );

        assertEquals( item_src.isEmpty(), false );

        // verify that the UAP is changed: bit 17 high (17 starting from 0)
        String str = m_uap.to_string();
        assertEquals(str, "00000001 00000001 01000000");

        // destination item
        final Ci021_271_SurfaceCapabilitiesAndCharacteristics item_dst = new Ci021_271_SurfaceCapabilitiesAndCharacteristics();
        assertEquals( item_dst.isEmpty(), true );

        // assignment
        item_dst.set(item_src);

        // verify the correctness of the assignment
        // verify the content of Spare1
        assertEquals( item_dst.getSpare1(), 3);
// verify the content of POA
        assertEquals( item_dst.getPOA(), 1);
// verify the content of CdtiS
        assertEquals( item_dst.getCdtiS(), 1);
// verify the content of B2Low
        assertEquals( item_dst.getB2Low(), 1);
// verify the content of RAS
        assertEquals( item_dst.getRAS(), 1);
// verify the content of IDENT
        assertEquals( item_dst.getIDENT(), 1);
// verify the content of LW
        assertEquals( item_dst.getLW(), 15);
// verify the content of Spare2
        assertEquals( item_dst.getSpare2(), 7);

        assertEquals( item_dst.isEmpty(), false );

        // Verify that clearing the item_dst, the UAP does not change
        item_dst.clear();

        // verify that the UAP is not changed: bit 17 high (17 startingfrom 0)
        assertEquals( m_uap.to_string(), "00000001 00000001 01000000" );

        // clear the item and verify that the UAP becomes empty
        item_src.clear();
        // verify that the UAP is not changed: bit 17 high
        assertEquals( m_uap.to_string(), "" );
        assertTrue( m_uap.to_string().isEmpty() );

        // Assign to src an empty item
        item_src.set(item_dst);
        // verify that the uap has been cleared
        assertEquals(m_uap.to_string(), "");

        // self assignement
        item_dst.set(item_dst);
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("copy methods")
    public void copyTest() {

        // TEST 6
        // Verify that a copy of an item linked to a UAP modify the UAP

        // check that the UAP is empty
        assertTrue(m_uap.isEmpty());

        final Ci021_271_SurfaceCapabilitiesAndCharacteristics item_src = new Ci021_271_SurfaceCapabilitiesAndCharacteristics();
        this.setFRN(10);
        // link the uap to the item
        item_src.setUAPFRN( this, 10 );
        // set the item
        item_src.setSpare1(3 );
        item_src.setPOA(1 );
        item_src.setCdtiS(1 );
        item_src.setB2Low(1 );
        item_src.setRAS(1 );
        item_src.setIDENT(1 );
        item_src.setLW(15 );
        item_src.setSpare2(7 );

        assertEquals( item_src.isEmpty(), false );
        // verify that the UAP has been changed: bit 10 high (10 startingfrom 0)
        assertEquals( m_uap.to_string(), "00000001 00100000" );

        // Copy
        Ci021_271_SurfaceCapabilitiesAndCharacteristics item_dst = new Ci021_271_SurfaceCapabilitiesAndCharacteristics(item_src);

        // verify the content of Spare1
        assertEquals( item_dst.getSpare1(), 3);
// verify the content of POA
        assertEquals( item_dst.getPOA(), 1);
// verify the content of CdtiS
        assertEquals( item_dst.getCdtiS(), 1);
// verify the content of B2Low
        assertEquals( item_dst.getB2Low(), 1);
// verify the content of RAS
        assertEquals( item_dst.getRAS(), 1);
// verify the content of IDENT
        assertEquals( item_dst.getIDENT(), 1);
// verify the content of LW
        assertEquals( item_dst.getLW(), 15);
// verify the content of Spare2
        assertEquals( item_dst.getSpare2(), 7);

        // verify that clearing the item_dst the UAP remains unchanged
        item_dst.clear();
        assertEquals( item_dst.isEmpty(), true );
        // UAP not changed
        assertEquals( m_uap.to_string(), "00000001 00100000" );

        // clear the item src and verify that the UAP becomes empty
        assertEquals( item_src.isEmpty(), false );
        item_src.clear();

        // verify that the UAP now is empty
        assertEquals( m_uap.to_string(), "" );
        assertTrue( m_uap.to_string().isEmpty() );
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("mandatory methods")
    public void mandatoryTest() {
        // TEST 7
        assertFalse(Ci021_271_SurfaceCapabilitiesAndCharacteristics.mandatory());

    }
}
