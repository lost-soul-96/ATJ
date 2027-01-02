
// TYPE: Fixed

package atxj.C021VerCommon;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import atxj.categories.C021VerCommon.Ci021_RE_1_5SubfieldNAV;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.Uap;
import atxj.common.FixedDataItem;
import atxj.utils.utils;

public class tstCi021_RE_1_5SubfieldNAV extends FixedDataItem<Ci021_RE_1_5SubfieldNAV> {

    protected Uap m_uap = new Uap(32);

    protected byte[] m_string;
    protected byte[] m_zeroed_string;

    // You can remove any or all of the following functions if their bodies would
    // be empty.

    public tstCi021_RE_1_5SubfieldNAV() {
        super(Ci021_RE_1_5SubfieldNAV.SIZE);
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
    @DisplayName("empty method")
    public void emptyTest() {
        // check that the empty item can not be serialized
        final Ci021_RE_1_5SubfieldNAV item = new Ci021_RE_1_5SubfieldNAV();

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

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("set/get methods")
    public void setGetTest() {
        // TEST 1
        // verify that after filling one field of the item the others remain set to 0
        final Ci021_RE_1_5SubfieldNAV item = new Ci021_RE_1_5SubfieldNAV();
        this.setFRN(5);
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);

        // Test for AP
// test for minimum value
        item.setAP(0);
        assertEquals( item.getAP(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getVN(), 0 );
        assertEquals( item.getAH(), 0 );
        assertEquals( item.getAM(), 0 );
        assertEquals( item.getSpare3(), 0 );
// test for maximum value
        item.setAP(1);
        assertEquals( item.getAP(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getVN(), 0 );
        assertEquals( item.getAH(), 0 );
        assertEquals( item.getAM(), 0 );
        assertEquals( item.getSpare3(), 0 );

        item.clear();
// End test for AP

// Test for VN
// test for minimum value
        item.setVN(0);
        assertEquals( item.getVN(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getAP(), 0 );
        assertEquals( item.getAH(), 0 );
        assertEquals( item.getAM(), 0 );
        assertEquals( item.getSpare3(), 0 );
// test for maximum value
        item.setVN(1);
        assertEquals( item.getVN(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getAP(), 0 );
        assertEquals( item.getAH(), 0 );
        assertEquals( item.getAM(), 0 );
        assertEquals( item.getSpare3(), 0 );

        item.clear();
// End test for VN

// Test for AH
// test for minimum value
        item.setAH(0);
        assertEquals( item.getAH(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getAP(), 0 );
        assertEquals( item.getVN(), 0 );
        assertEquals( item.getAM(), 0 );
        assertEquals( item.getSpare3(), 0 );
// test for maximum value
        item.setAH(1);
        assertEquals( item.getAH(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getAP(), 0 );
        assertEquals( item.getVN(), 0 );
        assertEquals( item.getAM(), 0 );
        assertEquals( item.getSpare3(), 0 );

        item.clear();
// End test for AH

// Test for AM
// test for minimum value
        item.setAM(0);
        assertEquals( item.getAM(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getAP(), 0 );
        assertEquals( item.getVN(), 0 );
        assertEquals( item.getAH(), 0 );
        assertEquals( item.getSpare3(), 0 );
// test for maximum value
        item.setAM(1);
        assertEquals( item.getAM(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getAP(), 0 );
        assertEquals( item.getVN(), 0 );
        assertEquals( item.getAH(), 0 );
        assertEquals( item.getSpare3(), 0 );

        item.clear();
// End test for AM

// Test for Spare3
// test for minimum value
        item.setSpare3(0);
        assertEquals( item.getSpare3(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getAP(), 0 );
        assertEquals( item.getVN(), 0 );
        assertEquals( item.getAH(), 0 );
        assertEquals( item.getAM(), 0 );
// test for maximum value
        item.setSpare3(15);
        assertEquals( item.getSpare3(), 15 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getAP(), 0 );
        assertEquals( item.getVN(), 0 );
        assertEquals( item.getAH(), 0 );
        assertEquals( item.getAM(), 0 );

        item.clear();
// End test for Spare3

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("uap methods")
    public void uapTest() {
        // TEST 2
        // 1. verify that as setting a single field of the item the UAP is filled in
        // 2. each time the item is cleaned up, the UAP becomes empty
        final Ci021_RE_1_5SubfieldNAV item = new Ci021_RE_1_5SubfieldNAV();
        // Link the item to the UAP
        item.setUAPFRN(this, 5);
        // Verify that the item is empty
        assertEquals(item.isEmpty(), true);
        // Verify that uap is empty
        assertTrue(m_uap.to_string().isEmpty());

        // Test for AP
// test for maximum value
        item.setAP(1);
        assertEquals( item.getAP(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for AP

// Test for VN
// test for maximum value
        item.setVN(1);
        assertEquals( item.getVN(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for VN

// Test for AH
// test for maximum value
        item.setAH(1);
        assertEquals( item.getAH(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for AH

// Test for AM
// test for maximum value
        item.setAM(1);
        assertEquals( item.getAM(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for AM

// Test for Spare3
// test for maximum value
        item.setSpare3(15);
        assertEquals( item.getSpare3(), 15 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for Spare3

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("serialize methods")
    public void serializeTest() {
        // TEST 3
        final Ci021_RE_1_5SubfieldNAV item = new Ci021_RE_1_5SubfieldNAV();
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);
        assertEquals(m_uap.isEmpty(), true);

        AtxjArrayOutputStream serial = new AtxjArrayOutputStream(1000);

// serialize returns an empty string for an empty item
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "" );

// Test for AP
// test for maximum value
        item.setAP(1);
        assertEquals( item.getAP(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "80" );
        item.clear();
// End test for AP

// Test for VN
// test for maximum value
        item.setVN(1);
        assertEquals( item.getVN(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "40" );
        item.clear();
// End test for VN

// Test for AH
// test for maximum value
        item.setAH(1);
        assertEquals( item.getAH(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "20" );
        item.clear();
// End test for AH

// Test for AM
// test for maximum value
        item.setAM(1);
        assertEquals( item.getAM(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "10" );
        item.clear();
// End test for AM

// Test for Spare3
// test for maximum value
        item.setSpare3(15);
        assertEquals( item.getSpare3(), 15 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "0f" );
        item.clear();
// End test for Spare3

        // test for serialize overflow
        serial.reset();
        // test for maximum value
        item.setSpare3(15);
        assertEquals( item.getSpare3(), 15 );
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
        final Ci021_RE_1_5SubfieldNAV item = new Ci021_RE_1_5SubfieldNAV();
        item.setUAPFRN(this, 5);

        // TEST 4
        byte[] src0 = utils.hexString2ByteArray( "00" );
        AtxjArrayInputStream atxjStream0 = new AtxjArrayInputStream( src0 );
        int start_position0 = src0.length;
        this.setFRN( 5 );
// unserialize the item
        item.unserialize( atxjStream0 );
// verify that all the input string has been read
        assertEquals( start_position0, atxjStream0.count() );
// verify the content of AP
        assertEquals( item.getAP(), 0 );
// verify the content of VN
        assertEquals( item.getVN(), 0 );
// verify the content of AH
        assertEquals( item.getAH(), 0 );
// verify the content of AM
        assertEquals( item.getAM(), 0 );
// verify the content of Spare3
        assertEquals( item.getSpare3(), 0 );
// verify that UAP has been set
        assertEquals( m_uap.isEmpty(), false );

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream0 ), -1 );
// clean up
        item.clear();

        byte[] src1 = utils.hexString2ByteArray( "ff" );
        AtxjArrayInputStream atxjStream1 = new AtxjArrayInputStream( src1 );
        int start_position1 = src1.length;
        this.setFRN( 5 );
// unserialize the item
        item.unserialize( atxjStream1 );
// verify that all the input string has been read
        assertEquals( start_position1, atxjStream1.count() );
// verify the content of AP
        assertEquals( item.getAP(), 1);
// verify the content of VN
        assertEquals( item.getVN(), 1);
// verify the content of AH
        assertEquals( item.getAH(), 1);
// verify the content of AM
        assertEquals( item.getAM(), 1);
// verify the content of Spare3
        assertEquals( item.getSpare3(), 15);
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
        assertTrue(m_uap.isEmpty());

        final Ci021_RE_1_5SubfieldNAV item_src = new Ci021_RE_1_5SubfieldNAV();
        this.setFRN(17);
        // link the uap to the item
        item_src.setUAPFRN(this, 17);

        // set the item
        item_src.setAP(1 );
        item_src.setVN(1 );
        item_src.setAH(1 );
        item_src.setAM(1 );
        item_src.setSpare3(15 );

        assertEquals(item_src.isEmpty(), false);

        // verify that the UAP is changed: bit 17 high (17 starting from 0)
        String str = m_uap.to_string();
        assertEquals(str, "00000001 00000001 01000000");

        // destination item
        final Ci021_RE_1_5SubfieldNAV item_dst = new Ci021_RE_1_5SubfieldNAV();
        assertEquals(item_dst.isEmpty(), true);

        // assignment
        item_dst.set(item_src);

        // verify the correctness of the assignment
        // verify the content of AP
        assertEquals( item_dst.getAP(), 1);
// verify the content of VN
        assertEquals( item_dst.getVN(), 1);
// verify the content of AH
        assertEquals( item_dst.getAH(), 1);
// verify the content of AM
        assertEquals( item_dst.getAM(), 1);
// verify the content of Spare3
        assertEquals( item_dst.getSpare3(), 15);

        // Verify that clearing the item_dst, the UAP does not change
        item_dst.clear();

        // verify that the UAP is not changed: bit 17 high (17 startingfrom 0)
        assertEquals(m_uap.to_string(), "00000001 00000001 01000000");

        ///////////////////////////////////////
        // Assign to src an empty item
        item_src.set(item_dst);
        // verify that the uap has been cleared
        assertEquals(m_uap.to_string(), "");

        // clear the item and verify that the UAP becomes empty
        item_src.clear();
        // verify that the UAP is not changed: bit 17 high
        assertEquals(m_uap.to_string(), "");
        assertTrue(m_uap.isEmpty());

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

        final Ci021_RE_1_5SubfieldNAV item_src = new Ci021_RE_1_5SubfieldNAV();
        this.setFRN(10);
        // link the uap to the item
        item_src.setUAPFRN(this, 10);
        // set the item
        item_src.setAP(1 );
        item_src.setVN(1 );
        item_src.setAH(1 );
        item_src.setAM(1 );
        item_src.setSpare3(15 );

        assertEquals(item_src.isEmpty(), false);
        // verify that the UAP has been changed: bit 10 high (10 startingfrom 0)
        assertEquals(m_uap.to_string(), "00000001 00100000");

        // Copy
        Ci021_RE_1_5SubfieldNAV item_dst = new Ci021_RE_1_5SubfieldNAV(item_src);

        // verify the content of AP
        assertEquals( item_dst.getAP(), 1);
// verify the content of VN
        assertEquals( item_dst.getVN(), 1);
// verify the content of AH
        assertEquals( item_dst.getAH(), 1);
// verify the content of AM
        assertEquals( item_dst.getAM(), 1);
// verify the content of Spare3
        assertEquals( item_dst.getSpare3(), 15);

        // verify that clearing the item_dst the UAP remains unchanged
        item_dst.clear();
        assertEquals(item_dst.isEmpty(), true);

        // UAP not changed
        assertEquals(m_uap.to_string(), "00000001 00100000");

        // clear the item src and verify that the UAP becomes empty
        assertEquals(item_src.isEmpty(), false);
        item_src.clear();

        // verify that the UAP now is empty
        assertTrue(m_uap.to_string().isEmpty());
        assertTrue(m_uap.isEmpty());
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("mandatory methods")
    public void mandatoryTest() {
        // TEST 7
        assertFalse(Ci021_RE_1_5SubfieldNAV.mandatory());
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("unserialize methods II")
    public void unserializeTestII() {
        // TEST 8
        // Verify that the item can be correctly deserialized
        final Ci021_RE_1_5SubfieldNAV item = new Ci021_RE_1_5SubfieldNAV();

        // TEST 8
        byte[] src0 = utils.hexString2ByteArray( "00" );
        AtxjArrayInputStream atxjStream0 = new AtxjArrayInputStream( src0 );
        int start_position0 = src0.length;
// unserialize the item
        item.unserialize( atxjStream0 );
// verify that all the input string has been read
        assertEquals( start_position0, atxjStream0.count() );
// verify the content of AP
        assertEquals( item.getAP(), 0 );
// verify the content of VN
        assertEquals( item.getVN(), 0 );
// verify the content of AH
        assertEquals( item.getAH(), 0 );
// verify the content of AM
        assertEquals( item.getAM(), 0 );
// verify the content of Spare3
        assertEquals( item.getSpare3(), 0 );

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream0 ), -1 );
// clean up
        item.clear();

        byte[] src1 = utils.hexString2ByteArray( "ff" );
        AtxjArrayInputStream atxjStream1 = new AtxjArrayInputStream( src1 );
        int start_position1 = src1.length;
// unserialize the item
        item.unserialize( atxjStream1 );
// verify that all the input string has been read
        assertEquals( start_position1, atxjStream1.count() );
// verify the content of AP
        assertEquals( item.getAP(), 1);
// verify the content of VN
        assertEquals( item.getVN(), 1);
// verify the content of AH
        assertEquals( item.getAH(), 1);
// verify the content of AM
        assertEquals( item.getAM(), 1);
// verify the content of Spare3
        assertEquals( item.getSpare3(), 15);

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream1 ), -1 );
// clean up
        item.clear();

    }
}