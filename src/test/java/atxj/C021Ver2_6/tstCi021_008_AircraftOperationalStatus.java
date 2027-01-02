
// TYPE: Fixed

package atxj.C021Ver2_6;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import atxj.categories.C021Ver2_6.Ci021_008_AircraftOperationalStatus;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.Uap;
import atxj.common.FixedDataItem;
import atxj.utils.utils;

public class tstCi021_008_AircraftOperationalStatus extends FixedDataItem<Ci021_008_AircraftOperationalStatus> {

    protected Uap m_uap = new Uap(32);

    protected byte[] m_string;
    protected byte[] m_zeroed_string;

    // You can remove any or all of the following functions if their bodies would
    // be empty.

    public tstCi021_008_AircraftOperationalStatus() {
        super(Ci021_008_AircraftOperationalStatus.SIZE);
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
        final Ci021_008_AircraftOperationalStatus item = new Ci021_008_AircraftOperationalStatus();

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
        final Ci021_008_AircraftOperationalStatus item = new Ci021_008_AircraftOperationalStatus();
        this.setFRN(5);
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);

        // Test for RA
// test for minimum value
        item.setRA(0);
        assertEquals( item.getRA(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTC(), 0 );
        assertEquals( item.getTS(), 0 );
        assertEquals( item.getARV(), 0 );
        assertEquals( item.getCdtiA(), 0 );
        assertEquals( item.getNotTcas(), 0 );
        assertEquals( item.getSA(), 0 );
// test for maximum value
        item.setRA(1);
        assertEquals( item.getRA(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTC(), 0 );
        assertEquals( item.getTS(), 0 );
        assertEquals( item.getARV(), 0 );
        assertEquals( item.getCdtiA(), 0 );
        assertEquals( item.getNotTcas(), 0 );
        assertEquals( item.getSA(), 0 );

        item.clear();
// End test for RA

// Test for TC
// test for minimum value
        item.setTC(0);
        assertEquals( item.getTC(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTS(), 0 );
        assertEquals( item.getARV(), 0 );
        assertEquals( item.getCdtiA(), 0 );
        assertEquals( item.getNotTcas(), 0 );
        assertEquals( item.getSA(), 0 );
// test for maximum value
        item.setTC(3);
        assertEquals( item.getTC(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTS(), 0 );
        assertEquals( item.getARV(), 0 );
        assertEquals( item.getCdtiA(), 0 );
        assertEquals( item.getNotTcas(), 0 );
        assertEquals( item.getSA(), 0 );

        item.clear();
// End test for TC

// Test for TS
// test for minimum value
        item.setTS(0);
        assertEquals( item.getTS(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTC(), 0 );
        assertEquals( item.getARV(), 0 );
        assertEquals( item.getCdtiA(), 0 );
        assertEquals( item.getNotTcas(), 0 );
        assertEquals( item.getSA(), 0 );
// test for maximum value
        item.setTS(1);
        assertEquals( item.getTS(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTC(), 0 );
        assertEquals( item.getARV(), 0 );
        assertEquals( item.getCdtiA(), 0 );
        assertEquals( item.getNotTcas(), 0 );
        assertEquals( item.getSA(), 0 );

        item.clear();
// End test for TS

// Test for ARV
// test for minimum value
        item.setARV(0);
        assertEquals( item.getARV(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTC(), 0 );
        assertEquals( item.getTS(), 0 );
        assertEquals( item.getCdtiA(), 0 );
        assertEquals( item.getNotTcas(), 0 );
        assertEquals( item.getSA(), 0 );
// test for maximum value
        item.setARV(1);
        assertEquals( item.getARV(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTC(), 0 );
        assertEquals( item.getTS(), 0 );
        assertEquals( item.getCdtiA(), 0 );
        assertEquals( item.getNotTcas(), 0 );
        assertEquals( item.getSA(), 0 );

        item.clear();
// End test for ARV

// Test for CdtiA
// test for minimum value
        item.setCdtiA(0);
        assertEquals( item.getCdtiA(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTC(), 0 );
        assertEquals( item.getTS(), 0 );
        assertEquals( item.getARV(), 0 );
        assertEquals( item.getNotTcas(), 0 );
        assertEquals( item.getSA(), 0 );
// test for maximum value
        item.setCdtiA(1);
        assertEquals( item.getCdtiA(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTC(), 0 );
        assertEquals( item.getTS(), 0 );
        assertEquals( item.getARV(), 0 );
        assertEquals( item.getNotTcas(), 0 );
        assertEquals( item.getSA(), 0 );

        item.clear();
// End test for CdtiA

// Test for NotTcas
// test for minimum value
        item.setNotTcas(0);
        assertEquals( item.getNotTcas(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTC(), 0 );
        assertEquals( item.getTS(), 0 );
        assertEquals( item.getARV(), 0 );
        assertEquals( item.getCdtiA(), 0 );
        assertEquals( item.getSA(), 0 );
// test for maximum value
        item.setNotTcas(1);
        assertEquals( item.getNotTcas(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTC(), 0 );
        assertEquals( item.getTS(), 0 );
        assertEquals( item.getARV(), 0 );
        assertEquals( item.getCdtiA(), 0 );
        assertEquals( item.getSA(), 0 );

        item.clear();
// End test for NotTcas

// Test for SA
// test for minimum value
        item.setSA(0);
        assertEquals( item.getSA(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTC(), 0 );
        assertEquals( item.getTS(), 0 );
        assertEquals( item.getARV(), 0 );
        assertEquals( item.getCdtiA(), 0 );
        assertEquals( item.getNotTcas(), 0 );
// test for maximum value
        item.setSA(1);
        assertEquals( item.getSA(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTC(), 0 );
        assertEquals( item.getTS(), 0 );
        assertEquals( item.getARV(), 0 );
        assertEquals( item.getCdtiA(), 0 );
        assertEquals( item.getNotTcas(), 0 );

        item.clear();
// End test for SA

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("uap methods")
    public void uapTest() {
        // TEST 2
        // 1. verify that as setting a single field of the item the UAP is filled in
        // 2. each time the item is cleaned up, the UAP becomes empty
        final Ci021_008_AircraftOperationalStatus item = new Ci021_008_AircraftOperationalStatus();
        // Link the item to the UAP
        item.setUAPFRN(this, 5);
        // Verify that the item is empty
        assertEquals(item.isEmpty(), true);
        // Verify that uap is empty
        assertTrue(m_uap.to_string().isEmpty());

        // Test for RA
// test for maximum value
        item.setRA(1);
        assertEquals( item.getRA(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for RA

// Test for TC
// test for maximum value
        item.setTC(3);
        assertEquals( item.getTC(), 3 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TC

// Test for TS
// test for maximum value
        item.setTS(1);
        assertEquals( item.getTS(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TS

// Test for ARV
// test for maximum value
        item.setARV(1);
        assertEquals( item.getARV(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for ARV

// Test for CdtiA
// test for maximum value
        item.setCdtiA(1);
        assertEquals( item.getCdtiA(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for CdtiA

// Test for NotTcas
// test for maximum value
        item.setNotTcas(1);
        assertEquals( item.getNotTcas(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for NotTcas

// Test for SA
// test for maximum value
        item.setSA(1);
        assertEquals( item.getSA(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for SA

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("serialize methods")
    public void serializeTest() {
        // TEST 3
        final Ci021_008_AircraftOperationalStatus item = new Ci021_008_AircraftOperationalStatus();
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);
        assertEquals(m_uap.isEmpty(), true);

        AtxjArrayOutputStream serial = new AtxjArrayOutputStream(1000);

// serialize returns an empty string for an empty item
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "" );

// Test for RA
// test for maximum value
        item.setRA(1);
        assertEquals( item.getRA(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "80" );
        item.clear();
// End test for RA

// Test for TC
// test for maximum value
        item.setTC(3);
        assertEquals( item.getTC(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "60" );
        item.clear();
// End test for TC

// Test for TS
// test for maximum value
        item.setTS(1);
        assertEquals( item.getTS(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "10" );
        item.clear();
// End test for TS

// Test for ARV
// test for maximum value
        item.setARV(1);
        assertEquals( item.getARV(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "08" );
        item.clear();
// End test for ARV

// Test for CdtiA
// test for maximum value
        item.setCdtiA(1);
        assertEquals( item.getCdtiA(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "04" );
        item.clear();
// End test for CdtiA

// Test for NotTcas
// test for maximum value
        item.setNotTcas(1);
        assertEquals( item.getNotTcas(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "02" );
        item.clear();
// End test for NotTcas

// Test for SA
// test for maximum value
        item.setSA(1);
        assertEquals( item.getSA(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01" );
        item.clear();
// End test for SA

        // test for serialize overflow
        serial.reset();
        // test for maximum value
        item.setSA(1);
        assertEquals( item.getSA(), 1 );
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
        final Ci021_008_AircraftOperationalStatus item = new Ci021_008_AircraftOperationalStatus();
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
// verify the content of RA
        assertEquals( item.getRA(), 0 );
// verify the content of TC
        assertEquals( item.getTC(), 0 );
// verify the content of TS
        assertEquals( item.getTS(), 0 );
// verify the content of ARV
        assertEquals( item.getARV(), 0 );
// verify the content of CdtiA
        assertEquals( item.getCdtiA(), 0 );
// verify the content of NotTcas
        assertEquals( item.getNotTcas(), 0 );
// verify the content of SA
        assertEquals( item.getSA(), 0 );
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
// verify the content of RA
        assertEquals( item.getRA(), 1);
// verify the content of TC
        assertEquals( item.getTC(), 3);
// verify the content of TS
        assertEquals( item.getTS(), 1);
// verify the content of ARV
        assertEquals( item.getARV(), 1);
// verify the content of CdtiA
        assertEquals( item.getCdtiA(), 1);
// verify the content of NotTcas
        assertEquals( item.getNotTcas(), 1);
// verify the content of SA
        assertEquals( item.getSA(), 1);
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

        final Ci021_008_AircraftOperationalStatus item_src = new Ci021_008_AircraftOperationalStatus();
        this.setFRN(17);
        // link the uap to the item
        item_src.setUAPFRN(this, 17);

        // set the item
        item_src.setRA(1 );
        item_src.setTC(3 );
        item_src.setTS(1 );
        item_src.setARV(1 );
        item_src.setCdtiA(1 );
        item_src.setNotTcas(1 );
        item_src.setSA(1 );

        assertEquals(item_src.isEmpty(), false);

        // verify that the UAP is changed: bit 17 high (17 starting from 0)
        String str = m_uap.to_string();
        assertEquals(str, "00000001 00000001 01000000");

        // destination item
        final Ci021_008_AircraftOperationalStatus item_dst = new Ci021_008_AircraftOperationalStatus();
        assertEquals(item_dst.isEmpty(), true);

        // assignment
        item_dst.set(item_src);

        // verify the correctness of the assignment
        // verify the content of RA
        assertEquals( item_dst.getRA(), 1);
// verify the content of TC
        assertEquals( item_dst.getTC(), 3);
// verify the content of TS
        assertEquals( item_dst.getTS(), 1);
// verify the content of ARV
        assertEquals( item_dst.getARV(), 1);
// verify the content of CdtiA
        assertEquals( item_dst.getCdtiA(), 1);
// verify the content of NotTcas
        assertEquals( item_dst.getNotTcas(), 1);
// verify the content of SA
        assertEquals( item_dst.getSA(), 1);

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

        final Ci021_008_AircraftOperationalStatus item_src = new Ci021_008_AircraftOperationalStatus();
        this.setFRN(10);
        // link the uap to the item
        item_src.setUAPFRN(this, 10);
        // set the item
        item_src.setRA(1 );
        item_src.setTC(3 );
        item_src.setTS(1 );
        item_src.setARV(1 );
        item_src.setCdtiA(1 );
        item_src.setNotTcas(1 );
        item_src.setSA(1 );

        assertEquals(item_src.isEmpty(), false);
        // verify that the UAP has been changed: bit 10 high (10 startingfrom 0)
        assertEquals(m_uap.to_string(), "00000001 00100000");

        // Copy
        Ci021_008_AircraftOperationalStatus item_dst = new Ci021_008_AircraftOperationalStatus(item_src);

        // verify the content of RA
        assertEquals( item_dst.getRA(), 1);
// verify the content of TC
        assertEquals( item_dst.getTC(), 3);
// verify the content of TS
        assertEquals( item_dst.getTS(), 1);
// verify the content of ARV
        assertEquals( item_dst.getARV(), 1);
// verify the content of CdtiA
        assertEquals( item_dst.getCdtiA(), 1);
// verify the content of NotTcas
        assertEquals( item_dst.getNotTcas(), 1);
// verify the content of SA
        assertEquals( item_dst.getSA(), 1);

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
        assertFalse(Ci021_008_AircraftOperationalStatus.mandatory());
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("unserialize methods II")
    public void unserializeTestII() {
        // TEST 8
        // Verify that the item can be correctly deserialized
        final Ci021_008_AircraftOperationalStatus item = new Ci021_008_AircraftOperationalStatus();

        // TEST 8
        byte[] src0 = utils.hexString2ByteArray( "00" );
        AtxjArrayInputStream atxjStream0 = new AtxjArrayInputStream( src0 );
        int start_position0 = src0.length;
// unserialize the item
        item.unserialize( atxjStream0 );
// verify that all the input string has been read
        assertEquals( start_position0, atxjStream0.count() );
// verify the content of RA
        assertEquals( item.getRA(), 0 );
// verify the content of TC
        assertEquals( item.getTC(), 0 );
// verify the content of TS
        assertEquals( item.getTS(), 0 );
// verify the content of ARV
        assertEquals( item.getARV(), 0 );
// verify the content of CdtiA
        assertEquals( item.getCdtiA(), 0 );
// verify the content of NotTcas
        assertEquals( item.getNotTcas(), 0 );
// verify the content of SA
        assertEquals( item.getSA(), 0 );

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
// verify the content of RA
        assertEquals( item.getRA(), 1);
// verify the content of TC
        assertEquals( item.getTC(), 3);
// verify the content of TS
        assertEquals( item.getTS(), 1);
// verify the content of ARV
        assertEquals( item.getARV(), 1);
// verify the content of CdtiA
        assertEquals( item.getCdtiA(), 1);
// verify the content of NotTcas
        assertEquals( item.getNotTcas(), 1);
// verify the content of SA
        assertEquals( item.getSA(), 1);

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream1 ), -1 );
// clean up
        item.clear();

    }
}