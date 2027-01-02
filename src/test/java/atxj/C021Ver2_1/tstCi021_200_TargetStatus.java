
// TYPE: Fixed

package atxj.C021Ver2_1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import atxj.categories.C021Ver2_1.Ci021_200_TargetStatus;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.Uap;
import atxj.common.FixedDataItem;
import atxj.utils.utils;

public class tstCi021_200_TargetStatus extends FixedDataItem<Ci021_200_TargetStatus> {

    protected Uap m_uap = new Uap(32);

    protected byte[] m_string;
    protected byte[] m_zeroed_string;

    // You can remove any or all of the following functions if their bodies would
    // be empty.

    public tstCi021_200_TargetStatus() {
        super(Ci021_200_TargetStatus.SIZE);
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
        final Ci021_200_TargetStatus item = new Ci021_200_TargetStatus();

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
        final Ci021_200_TargetStatus item = new Ci021_200_TargetStatus();
        this.setFRN(5);
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);

        // Test for ICF
// test for minimum value
        item.setICF(0);
        assertEquals( item.getICF(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getLNAV(), 0 );
        assertEquals( item.getSpare1(), 0 );
        assertEquals( item.getPS(), 0 );
        assertEquals( item.getSS(), 0 );
// test for maximum value
        item.setICF(1);
        assertEquals( item.getICF(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getLNAV(), 0 );
        assertEquals( item.getSpare1(), 0 );
        assertEquals( item.getPS(), 0 );
        assertEquals( item.getSS(), 0 );

        item.clear();
// End test for ICF

// Test for LNAV
// test for minimum value
        item.setLNAV(0);
        assertEquals( item.getLNAV(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getICF(), 0 );
        assertEquals( item.getSpare1(), 0 );
        assertEquals( item.getPS(), 0 );
        assertEquals( item.getSS(), 0 );
// test for maximum value
        item.setLNAV(1);
        assertEquals( item.getLNAV(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getICF(), 0 );
        assertEquals( item.getSpare1(), 0 );
        assertEquals( item.getPS(), 0 );
        assertEquals( item.getSS(), 0 );

        item.clear();
// End test for LNAV

// Test for Spare1
// test for minimum value
        item.setSpare1(0);
        assertEquals( item.getSpare1(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getICF(), 0 );
        assertEquals( item.getLNAV(), 0 );
        assertEquals( item.getPS(), 0 );
        assertEquals( item.getSS(), 0 );
// test for maximum value
        item.setSpare1(1);
        assertEquals( item.getSpare1(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getICF(), 0 );
        assertEquals( item.getLNAV(), 0 );
        assertEquals( item.getPS(), 0 );
        assertEquals( item.getSS(), 0 );

        item.clear();
// End test for Spare1

// Test for PS
// test for minimum value
        item.setPS(0);
        assertEquals( item.getPS(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getICF(), 0 );
        assertEquals( item.getLNAV(), 0 );
        assertEquals( item.getSpare1(), 0 );
        assertEquals( item.getSS(), 0 );
// test for maximum value
        item.setPS(7);
        assertEquals( item.getPS(), 7 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getICF(), 0 );
        assertEquals( item.getLNAV(), 0 );
        assertEquals( item.getSpare1(), 0 );
        assertEquals( item.getSS(), 0 );

        item.clear();
// End test for PS

// Test for SS
// test for minimum value
        item.setSS(0);
        assertEquals( item.getSS(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getICF(), 0 );
        assertEquals( item.getLNAV(), 0 );
        assertEquals( item.getSpare1(), 0 );
        assertEquals( item.getPS(), 0 );
// test for maximum value
        item.setSS(3);
        assertEquals( item.getSS(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getICF(), 0 );
        assertEquals( item.getLNAV(), 0 );
        assertEquals( item.getSpare1(), 0 );
        assertEquals( item.getPS(), 0 );

        item.clear();
// End test for SS

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("uap methods")
    public void uapTest() {
        // TEST 2
        // 1. verify that as setting a single field of the item the UAP is filled in
        // 2. each time the item is cleaned up, the UAP becomes empty
        final Ci021_200_TargetStatus item = new Ci021_200_TargetStatus();
        // Link the item to the UAP
        item.setUAPFRN(this, 5);
        // Verify that the item is empty
        assertEquals(item.isEmpty(), true);
        // Verify that uap is empty
        assertTrue(m_uap.to_string().isEmpty());

        // Test for ICF
// test for maximum value
        item.setICF(1);
        assertEquals( item.getICF(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for ICF

// Test for LNAV
// test for maximum value
        item.setLNAV(1);
        assertEquals( item.getLNAV(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for LNAV

// Test for Spare1
// test for maximum value
        item.setSpare1(1);
        assertEquals( item.getSpare1(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for Spare1

// Test for PS
// test for maximum value
        item.setPS(7);
        assertEquals( item.getPS(), 7 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for PS

// Test for SS
// test for maximum value
        item.setSS(3);
        assertEquals( item.getSS(), 3 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for SS

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("serialize methods")
    public void serializeTest() {
        // TEST 3
        final Ci021_200_TargetStatus item = new Ci021_200_TargetStatus();
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);
        assertEquals(m_uap.isEmpty(), true);

        AtxjArrayOutputStream serial = new AtxjArrayOutputStream(1000);

// serialize returns an empty string for an empty item
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "" );

// Test for ICF
// test for maximum value
        item.setICF(1);
        assertEquals( item.getICF(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "80" );
        item.clear();
// End test for ICF

// Test for LNAV
// test for maximum value
        item.setLNAV(1);
        assertEquals( item.getLNAV(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "40" );
        item.clear();
// End test for LNAV

// Test for Spare1
// test for maximum value
        item.setSpare1(1);
        assertEquals( item.getSpare1(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "20" );
        item.clear();
// End test for Spare1

// Test for PS
// test for maximum value
        item.setPS(7);
        assertEquals( item.getPS(), 7 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "1c" );
        item.clear();
// End test for PS

// Test for SS
// test for maximum value
        item.setSS(3);
        assertEquals( item.getSS(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "03" );
        item.clear();
// End test for SS

        // test for serialize overflow
        serial.reset();
        // test for maximum value
        item.setSS(3);
        assertEquals( item.getSS(), 3 );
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
        final Ci021_200_TargetStatus item = new Ci021_200_TargetStatus();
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
// verify the content of ICF
        assertEquals( item.getICF(), 0 );
// verify the content of LNAV
        assertEquals( item.getLNAV(), 0 );
// verify the content of Spare1
        assertEquals( item.getSpare1(), 0 );
// verify the content of PS
        assertEquals( item.getPS(), 0 );
// verify the content of SS
        assertEquals( item.getSS(), 0 );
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
// verify the content of ICF
        assertEquals( item.getICF(), 1);
// verify the content of LNAV
        assertEquals( item.getLNAV(), 1);
// verify the content of Spare1
        assertEquals( item.getSpare1(), 1);
// verify the content of PS
        assertEquals( item.getPS(), 7);
// verify the content of SS
        assertEquals( item.getSS(), 3);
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

        final Ci021_200_TargetStatus item_src = new Ci021_200_TargetStatus();
        this.setFRN(17);
        // link the uap to the item
        item_src.setUAPFRN(this, 17);

        // set the item
        item_src.setICF(1 );
        item_src.setLNAV(1 );
        item_src.setSpare1(1 );
        item_src.setPS(7 );
        item_src.setSS(3 );

        assertEquals(item_src.isEmpty(), false);

        // verify that the UAP is changed: bit 17 high (17 starting from 0)
        String str = m_uap.to_string();
        assertEquals(str, "00000001 00000001 01000000");

        // destination item
        final Ci021_200_TargetStatus item_dst = new Ci021_200_TargetStatus();
        assertEquals(item_dst.isEmpty(), true);

        // assignment
        item_dst.set(item_src);

        // verify the correctness of the assignment
        // verify the content of ICF
        assertEquals( item_dst.getICF(), 1);
// verify the content of LNAV
        assertEquals( item_dst.getLNAV(), 1);
// verify the content of Spare1
        assertEquals( item_dst.getSpare1(), 1);
// verify the content of PS
        assertEquals( item_dst.getPS(), 7);
// verify the content of SS
        assertEquals( item_dst.getSS(), 3);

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

        final Ci021_200_TargetStatus item_src = new Ci021_200_TargetStatus();
        this.setFRN(10);
        // link the uap to the item
        item_src.setUAPFRN(this, 10);
        // set the item
        item_src.setICF(1 );
        item_src.setLNAV(1 );
        item_src.setSpare1(1 );
        item_src.setPS(7 );
        item_src.setSS(3 );

        assertEquals(item_src.isEmpty(), false);
        // verify that the UAP has been changed: bit 10 high (10 startingfrom 0)
        assertEquals(m_uap.to_string(), "00000001 00100000");

        // Copy
        Ci021_200_TargetStatus item_dst = new Ci021_200_TargetStatus(item_src);

        // verify the content of ICF
        assertEquals( item_dst.getICF(), 1);
// verify the content of LNAV
        assertEquals( item_dst.getLNAV(), 1);
// verify the content of Spare1
        assertEquals( item_dst.getSpare1(), 1);
// verify the content of PS
        assertEquals( item_dst.getPS(), 7);
// verify the content of SS
        assertEquals( item_dst.getSS(), 3);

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
        assertFalse(Ci021_200_TargetStatus.mandatory());
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("unserialize methods II")
    public void unserializeTestII() {
        // TEST 8
        // Verify that the item can be correctly deserialized
        final Ci021_200_TargetStatus item = new Ci021_200_TargetStatus();

        // TEST 8
        byte[] src0 = utils.hexString2ByteArray( "00" );
        AtxjArrayInputStream atxjStream0 = new AtxjArrayInputStream( src0 );
        int start_position0 = src0.length;
// unserialize the item
        item.unserialize( atxjStream0 );
// verify that all the input string has been read
        assertEquals( start_position0, atxjStream0.count() );
// verify the content of ICF
        assertEquals( item.getICF(), 0 );
// verify the content of LNAV
        assertEquals( item.getLNAV(), 0 );
// verify the content of Spare1
        assertEquals( item.getSpare1(), 0 );
// verify the content of PS
        assertEquals( item.getPS(), 0 );
// verify the content of SS
        assertEquals( item.getSS(), 0 );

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
// verify the content of ICF
        assertEquals( item.getICF(), 1);
// verify the content of LNAV
        assertEquals( item.getLNAV(), 1);
// verify the content of Spare1
        assertEquals( item.getSpare1(), 1);
// verify the content of PS
        assertEquals( item.getPS(), 7);
// verify the content of SS
        assertEquals( item.getSS(), 3);

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream1 ), -1 );
// clean up
        item.clear();

    }
}