
// TYPE: Fixed

package atxj.C010Ver1_1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import atxj.categories.C010Ver1_1.Ci010_550_SystemStatus;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.Uap;
import atxj.common.FixedDataItem;
import atxj.utils.utils;

public class tstCi010_550_SystemStatus extends FixedDataItem<Ci010_550_SystemStatus> {

    protected Uap m_uap = new Uap(32);

    protected byte[] m_string;
    protected byte[] m_zeroed_string;

    // You can remove any or all of the following functions if their bodies would
    // be empty.

    public tstCi010_550_SystemStatus() {
        super(Ci010_550_SystemStatus.SIZE);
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
        final Ci010_550_SystemStatus item = new Ci010_550_SystemStatus();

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
        final Ci010_550_SystemStatus item = new Ci010_550_SystemStatus();
        this.setFRN(5);
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);

        // Test for NOGO
// test for minimum value
        item.setNOGO(0);
        assertEquals( item.getNOGO(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getOVL(), 0 );
        assertEquals( item.getTSV(), 0 );
        assertEquals( item.getDIV(), 0 );
        assertEquals( item.getTTF(), 0 );
        assertEquals( item.getSpare1(), 0 );
// test for maximum value
        item.setNOGO(3);
        assertEquals( item.getNOGO(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getOVL(), 0 );
        assertEquals( item.getTSV(), 0 );
        assertEquals( item.getDIV(), 0 );
        assertEquals( item.getTTF(), 0 );
        assertEquals( item.getSpare1(), 0 );

        item.clear();
// End test for NOGO

// Test for OVL
// test for minimum value
        item.setOVL(0);
        assertEquals( item.getOVL(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getNOGO(), 0 );
        assertEquals( item.getTSV(), 0 );
        assertEquals( item.getDIV(), 0 );
        assertEquals( item.getTTF(), 0 );
        assertEquals( item.getSpare1(), 0 );
// test for maximum value
        item.setOVL(1);
        assertEquals( item.getOVL(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getNOGO(), 0 );
        assertEquals( item.getTSV(), 0 );
        assertEquals( item.getDIV(), 0 );
        assertEquals( item.getTTF(), 0 );
        assertEquals( item.getSpare1(), 0 );

        item.clear();
// End test for OVL

// Test for TSV
// test for minimum value
        item.setTSV(0);
        assertEquals( item.getTSV(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getNOGO(), 0 );
        assertEquals( item.getOVL(), 0 );
        assertEquals( item.getDIV(), 0 );
        assertEquals( item.getTTF(), 0 );
        assertEquals( item.getSpare1(), 0 );
// test for maximum value
        item.setTSV(1);
        assertEquals( item.getTSV(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getNOGO(), 0 );
        assertEquals( item.getOVL(), 0 );
        assertEquals( item.getDIV(), 0 );
        assertEquals( item.getTTF(), 0 );
        assertEquals( item.getSpare1(), 0 );

        item.clear();
// End test for TSV

// Test for DIV
// test for minimum value
        item.setDIV(0);
        assertEquals( item.getDIV(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getNOGO(), 0 );
        assertEquals( item.getOVL(), 0 );
        assertEquals( item.getTSV(), 0 );
        assertEquals( item.getTTF(), 0 );
        assertEquals( item.getSpare1(), 0 );
// test for maximum value
        item.setDIV(1);
        assertEquals( item.getDIV(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getNOGO(), 0 );
        assertEquals( item.getOVL(), 0 );
        assertEquals( item.getTSV(), 0 );
        assertEquals( item.getTTF(), 0 );
        assertEquals( item.getSpare1(), 0 );

        item.clear();
// End test for DIV

// Test for TTF
// test for minimum value
        item.setTTF(0);
        assertEquals( item.getTTF(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getNOGO(), 0 );
        assertEquals( item.getOVL(), 0 );
        assertEquals( item.getTSV(), 0 );
        assertEquals( item.getDIV(), 0 );
        assertEquals( item.getSpare1(), 0 );
// test for maximum value
        item.setTTF(1);
        assertEquals( item.getTTF(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getNOGO(), 0 );
        assertEquals( item.getOVL(), 0 );
        assertEquals( item.getTSV(), 0 );
        assertEquals( item.getDIV(), 0 );
        assertEquals( item.getSpare1(), 0 );

        item.clear();
// End test for TTF

// Test for Spare1
// test for minimum value
        item.setSpare1(0);
        assertEquals( item.getSpare1(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getNOGO(), 0 );
        assertEquals( item.getOVL(), 0 );
        assertEquals( item.getTSV(), 0 );
        assertEquals( item.getDIV(), 0 );
        assertEquals( item.getTTF(), 0 );
// test for maximum value
        item.setSpare1(3);
        assertEquals( item.getSpare1(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getNOGO(), 0 );
        assertEquals( item.getOVL(), 0 );
        assertEquals( item.getTSV(), 0 );
        assertEquals( item.getDIV(), 0 );
        assertEquals( item.getTTF(), 0 );

        item.clear();
// End test for Spare1

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("uap methods")
    public void uapTest() {
        // TEST 2
        // 1. verify that as setting a single field of the item the UAP is filled in
        // 2. each time the item is cleaned up, the UAP becomes empty
        final Ci010_550_SystemStatus item = new Ci010_550_SystemStatus();
        // Link the item to the UAP
        item.setUAPFRN(this, 5);
        // Verify that the item is empty
        assertEquals(item.isEmpty(), true);
        // Verify that uap is empty
        assertTrue(m_uap.to_string().isEmpty());

        // Test for NOGO
// test for maximum value
        item.setNOGO(3);
        assertEquals( item.getNOGO(), 3 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for NOGO

// Test for OVL
// test for maximum value
        item.setOVL(1);
        assertEquals( item.getOVL(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for OVL

// Test for TSV
// test for maximum value
        item.setTSV(1);
        assertEquals( item.getTSV(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TSV

// Test for DIV
// test for maximum value
        item.setDIV(1);
        assertEquals( item.getDIV(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for DIV

// Test for TTF
// test for maximum value
        item.setTTF(1);
        assertEquals( item.getTTF(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TTF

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

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("serialize methods")
    public void serializeTest() {
        // TEST 3
        final Ci010_550_SystemStatus item = new Ci010_550_SystemStatus();
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);
        assertEquals(m_uap.isEmpty(), true);

        AtxjArrayOutputStream serial = new AtxjArrayOutputStream(1000);

// serialize returns an empty string for an empty item
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "" );

// Test for NOGO
// test for maximum value
        item.setNOGO(3);
        assertEquals( item.getNOGO(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "c0" );
        item.clear();
// End test for NOGO

// Test for OVL
// test for maximum value
        item.setOVL(1);
        assertEquals( item.getOVL(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "20" );
        item.clear();
// End test for OVL

// Test for TSV
// test for maximum value
        item.setTSV(1);
        assertEquals( item.getTSV(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "10" );
        item.clear();
// End test for TSV

// Test for DIV
// test for maximum value
        item.setDIV(1);
        assertEquals( item.getDIV(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "08" );
        item.clear();
// End test for DIV

// Test for TTF
// test for maximum value
        item.setTTF(1);
        assertEquals( item.getTTF(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "04" );
        item.clear();
// End test for TTF

// Test for Spare1
// test for maximum value
        item.setSpare1(3);
        assertEquals( item.getSpare1(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "03" );
        item.clear();
// End test for Spare1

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
        final Ci010_550_SystemStatus item = new Ci010_550_SystemStatus();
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
// verify the content of NOGO
        assertEquals( item.getNOGO(), 0 );
// verify the content of OVL
        assertEquals( item.getOVL(), 0 );
// verify the content of TSV
        assertEquals( item.getTSV(), 0 );
// verify the content of DIV
        assertEquals( item.getDIV(), 0 );
// verify the content of TTF
        assertEquals( item.getTTF(), 0 );
// verify the content of Spare1
        assertEquals( item.getSpare1(), 0 );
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
// verify the content of NOGO
        assertEquals( item.getNOGO(), 3);
// verify the content of OVL
        assertEquals( item.getOVL(), 1);
// verify the content of TSV
        assertEquals( item.getTSV(), 1);
// verify the content of DIV
        assertEquals( item.getDIV(), 1);
// verify the content of TTF
        assertEquals( item.getTTF(), 1);
// verify the content of Spare1
        assertEquals( item.getSpare1(), 3);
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

        final Ci010_550_SystemStatus item_src = new Ci010_550_SystemStatus();
        this.setFRN(17);
        // link the uap to the item
        item_src.setUAPFRN(this, 17);

        // set the item
        item_src.setNOGO(3 );
        item_src.setOVL(1 );
        item_src.setTSV(1 );
        item_src.setDIV(1 );
        item_src.setTTF(1 );
        item_src.setSpare1(3 );

        assertEquals(item_src.isEmpty(), false);

        // verify that the UAP is changed: bit 17 high (17 starting from 0)
        String str = m_uap.to_string();
        assertEquals(str, "00000001 00000001 01000000");

        // destination item
        final Ci010_550_SystemStatus item_dst = new Ci010_550_SystemStatus();
        assertEquals(item_dst.isEmpty(), true);

        // assignment
        item_dst.set(item_src);

        // verify the correctness of the assignment
        // verify the content of NOGO
        assertEquals( item_dst.getNOGO(), 3);
// verify the content of OVL
        assertEquals( item_dst.getOVL(), 1);
// verify the content of TSV
        assertEquals( item_dst.getTSV(), 1);
// verify the content of DIV
        assertEquals( item_dst.getDIV(), 1);
// verify the content of TTF
        assertEquals( item_dst.getTTF(), 1);
// verify the content of Spare1
        assertEquals( item_dst.getSpare1(), 3);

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

        final Ci010_550_SystemStatus item_src = new Ci010_550_SystemStatus();
        this.setFRN(10);
        // link the uap to the item
        item_src.setUAPFRN(this, 10);
        // set the item
        item_src.setNOGO(3 );
        item_src.setOVL(1 );
        item_src.setTSV(1 );
        item_src.setDIV(1 );
        item_src.setTTF(1 );
        item_src.setSpare1(3 );

        assertEquals(item_src.isEmpty(), false);
        // verify that the UAP has been changed: bit 10 high (10 startingfrom 0)
        assertEquals(m_uap.to_string(), "00000001 00100000");

        // Copy
        Ci010_550_SystemStatus item_dst = new Ci010_550_SystemStatus(item_src);

        // verify the content of NOGO
        assertEquals( item_dst.getNOGO(), 3);
// verify the content of OVL
        assertEquals( item_dst.getOVL(), 1);
// verify the content of TSV
        assertEquals( item_dst.getTSV(), 1);
// verify the content of DIV
        assertEquals( item_dst.getDIV(), 1);
// verify the content of TTF
        assertEquals( item_dst.getTTF(), 1);
// verify the content of Spare1
        assertEquals( item_dst.getSpare1(), 3);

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
        assertFalse(Ci010_550_SystemStatus.mandatory());
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("unserialize methods II")
    public void unserializeTestII() {
        // TEST 8
        // Verify that the item can be correctly deserialized
        final Ci010_550_SystemStatus item = new Ci010_550_SystemStatus();

        // TEST 8
        byte[] src0 = utils.hexString2ByteArray( "00" );
        AtxjArrayInputStream atxjStream0 = new AtxjArrayInputStream( src0 );
        int start_position0 = src0.length;
// unserialize the item
        item.unserialize( atxjStream0 );
// verify that all the input string has been read
        assertEquals( start_position0, atxjStream0.count() );
// verify the content of NOGO
        assertEquals( item.getNOGO(), 0 );
// verify the content of OVL
        assertEquals( item.getOVL(), 0 );
// verify the content of TSV
        assertEquals( item.getTSV(), 0 );
// verify the content of DIV
        assertEquals( item.getDIV(), 0 );
// verify the content of TTF
        assertEquals( item.getTTF(), 0 );
// verify the content of Spare1
        assertEquals( item.getSpare1(), 0 );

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
// verify the content of NOGO
        assertEquals( item.getNOGO(), 3);
// verify the content of OVL
        assertEquals( item.getOVL(), 1);
// verify the content of TSV
        assertEquals( item.getTSV(), 1);
// verify the content of DIV
        assertEquals( item.getDIV(), 1);
// verify the content of TTF
        assertEquals( item.getTTF(), 1);
// verify the content of Spare1
        assertEquals( item.getSpare1(), 3);

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream1 ), -1 );
// clean up
        item.clear();

    }
}