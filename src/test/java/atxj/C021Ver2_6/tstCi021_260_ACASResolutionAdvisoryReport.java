
// TYPE: Fixed

package atxj.C021Ver2_6;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import atxj.categories.C021Ver2_6.Ci021_260_ACASResolutionAdvisoryReport;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.Uap;
import atxj.common.FixedDataItem;
import atxj.utils.utils;

public class tstCi021_260_ACASResolutionAdvisoryReport extends FixedDataItem<Ci021_260_ACASResolutionAdvisoryReport> {

    protected Uap m_uap = new Uap(32);

    protected byte[] m_string;
    protected byte[] m_zeroed_string;

    // You can remove any or all of the following functions if their bodies would
    // be empty.

    public tstCi021_260_ACASResolutionAdvisoryReport() {
        super(Ci021_260_ACASResolutionAdvisoryReport.SIZE);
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
        final Ci021_260_ACASResolutionAdvisoryReport item = new Ci021_260_ACASResolutionAdvisoryReport();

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
        final Ci021_260_ACASResolutionAdvisoryReport item = new Ci021_260_ACASResolutionAdvisoryReport();
        this.setFRN(5);
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);

        // Test for TYP
// test for minimum value
        item.setTYP(0);
        assertEquals( item.getTYP(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTYP(), 0 );
        assertEquals( item.getARA(), 0 );
        assertEquals( item.getRAC(), 0 );
        assertEquals( item.getRAT(), 0 );
        assertEquals( item.getMTE(), 0 );
        assertEquals( item.getTTI(), 0 );
        assertEquals( item.getTID(), 0 );
// test for maximum value
        item.setTYP(31);
        assertEquals( item.getTYP(), 31 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTYP(), 0 );
        assertEquals( item.getARA(), 0 );
        assertEquals( item.getRAC(), 0 );
        assertEquals( item.getRAT(), 0 );
        assertEquals( item.getMTE(), 0 );
        assertEquals( item.getTTI(), 0 );
        assertEquals( item.getTID(), 0 );

        item.clear();
// End test for TYP

// Test for STYP
// test for minimum value
        item.setSTYP(0);
        assertEquals( item.getSTYP(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTYP(), 0 );
        assertEquals( item.getARA(), 0 );
        assertEquals( item.getRAC(), 0 );
        assertEquals( item.getRAT(), 0 );
        assertEquals( item.getMTE(), 0 );
        assertEquals( item.getTTI(), 0 );
        assertEquals( item.getTID(), 0 );
// test for maximum value
        item.setSTYP(7);
        assertEquals( item.getSTYP(), 7 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTYP(), 0 );
        assertEquals( item.getARA(), 0 );
        assertEquals( item.getRAC(), 0 );
        assertEquals( item.getRAT(), 0 );
        assertEquals( item.getMTE(), 0 );
        assertEquals( item.getTTI(), 0 );
        assertEquals( item.getTID(), 0 );

        item.clear();
// End test for STYP

// Test for ARA
// test for minimum value
        item.setARA(0);
        assertEquals( item.getARA(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTYP(), 0 );
        assertEquals( item.getSTYP(), 0 );
        assertEquals( item.getRAC(), 0 );
        assertEquals( item.getRAT(), 0 );
        assertEquals( item.getMTE(), 0 );
        assertEquals( item.getTTI(), 0 );
        assertEquals( item.getTID(), 0 );
// test for maximum value
        item.setARA(16383);
        assertEquals( item.getARA(), 16383 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTYP(), 0 );
        assertEquals( item.getSTYP(), 0 );
        assertEquals( item.getRAC(), 0 );
        assertEquals( item.getRAT(), 0 );
        assertEquals( item.getMTE(), 0 );
        assertEquals( item.getTTI(), 0 );
        assertEquals( item.getTID(), 0 );

        item.clear();
// End test for ARA

// Test for RAC
// test for minimum value
        item.setRAC(0);
        assertEquals( item.getRAC(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTYP(), 0 );
        assertEquals( item.getSTYP(), 0 );
        assertEquals( item.getARA(), 0 );
        assertEquals( item.getRAT(), 0 );
        assertEquals( item.getMTE(), 0 );
        assertEquals( item.getTTI(), 0 );
        assertEquals( item.getTID(), 0 );
// test for maximum value
        item.setRAC(15);
        assertEquals( item.getRAC(), 15 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTYP(), 0 );
        assertEquals( item.getSTYP(), 0 );
        assertEquals( item.getARA(), 0 );
        assertEquals( item.getRAT(), 0 );
        assertEquals( item.getMTE(), 0 );
        assertEquals( item.getTTI(), 0 );
        assertEquals( item.getTID(), 0 );

        item.clear();
// End test for RAC

// Test for RAT
// test for minimum value
        item.setRAT(0);
        assertEquals( item.getRAT(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTYP(), 0 );
        assertEquals( item.getSTYP(), 0 );
        assertEquals( item.getARA(), 0 );
        assertEquals( item.getRAC(), 0 );
        assertEquals( item.getMTE(), 0 );
        assertEquals( item.getTTI(), 0 );
        assertEquals( item.getTID(), 0 );
// test for maximum value
        item.setRAT(1);
        assertEquals( item.getRAT(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTYP(), 0 );
        assertEquals( item.getSTYP(), 0 );
        assertEquals( item.getARA(), 0 );
        assertEquals( item.getRAC(), 0 );
        assertEquals( item.getMTE(), 0 );
        assertEquals( item.getTTI(), 0 );
        assertEquals( item.getTID(), 0 );

        item.clear();
// End test for RAT

// Test for MTE
// test for minimum value
        item.setMTE(0);
        assertEquals( item.getMTE(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTYP(), 0 );
        assertEquals( item.getSTYP(), 0 );
        assertEquals( item.getARA(), 0 );
        assertEquals( item.getRAC(), 0 );
        assertEquals( item.getRAT(), 0 );
        assertEquals( item.getTTI(), 0 );
        assertEquals( item.getTID(), 0 );
// test for maximum value
        item.setMTE(1);
        assertEquals( item.getMTE(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTYP(), 0 );
        assertEquals( item.getSTYP(), 0 );
        assertEquals( item.getARA(), 0 );
        assertEquals( item.getRAC(), 0 );
        assertEquals( item.getRAT(), 0 );
        assertEquals( item.getTTI(), 0 );
        assertEquals( item.getTID(), 0 );

        item.clear();
// End test for MTE

// Test for TTI
// test for minimum value
        item.setTTI(0);
        assertEquals( item.getTTI(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTYP(), 0 );
        assertEquals( item.getSTYP(), 0 );
        assertEquals( item.getARA(), 0 );
        assertEquals( item.getRAC(), 0 );
        assertEquals( item.getRAT(), 0 );
        assertEquals( item.getMTE(), 0 );
        assertEquals( item.getTID(), 0 );
// test for maximum value
        item.setTTI(3);
        assertEquals( item.getTTI(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTYP(), 0 );
        assertEquals( item.getSTYP(), 0 );
        assertEquals( item.getARA(), 0 );
        assertEquals( item.getRAC(), 0 );
        assertEquals( item.getRAT(), 0 );
        assertEquals( item.getMTE(), 0 );
        assertEquals( item.getTID(), 0 );

        item.clear();
// End test for TTI

// Test for TID
// test for minimum value
        item.setTID(0);
        assertEquals( item.getTID(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTYP(), 0 );
        assertEquals( item.getSTYP(), 0 );
        assertEquals( item.getARA(), 0 );
        assertEquals( item.getRAC(), 0 );
        assertEquals( item.getRAT(), 0 );
        assertEquals( item.getMTE(), 0 );
        assertEquals( item.getTTI(), 0 );
// test for maximum value
        item.setTID(67108863);
        assertEquals( item.getTID(), 67108863 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTYP(), 0 );
        assertEquals( item.getSTYP(), 0 );
        assertEquals( item.getARA(), 0 );
        assertEquals( item.getRAC(), 0 );
        assertEquals( item.getRAT(), 0 );
        assertEquals( item.getMTE(), 0 );
        assertEquals( item.getTTI(), 0 );

        item.clear();
// End test for TID

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("uap methods")
    public void uapTest() {
        // TEST 2
        // 1. verify that as setting a single field of the item the UAP is filled in
        // 2. each time the item is cleaned up, the UAP becomes empty
        final Ci021_260_ACASResolutionAdvisoryReport item = new Ci021_260_ACASResolutionAdvisoryReport();
        // Link the item to the UAP
        item.setUAPFRN(this, 5);
        // Verify that the item is empty
        assertEquals(item.isEmpty(), true);
        // Verify that uap is empty
        assertTrue(m_uap.to_string().isEmpty());

        // Test for TYP
// test for maximum value
        item.setTYP(31);
        assertEquals( item.getTYP(), 31 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TYP

// Test for STYP
// test for maximum value
        item.setSTYP(7);
        assertEquals( item.getSTYP(), 7 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for STYP

// Test for ARA
// test for maximum value
        item.setARA(16383);
        assertEquals( item.getARA(), 16383 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for ARA

// Test for RAC
// test for maximum value
        item.setRAC(15);
        assertEquals( item.getRAC(), 15 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for RAC

// Test for RAT
// test for maximum value
        item.setRAT(1);
        assertEquals( item.getRAT(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for RAT

// Test for MTE
// test for maximum value
        item.setMTE(1);
        assertEquals( item.getMTE(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for MTE

// Test for TTI
// test for maximum value
        item.setTTI(3);
        assertEquals( item.getTTI(), 3 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TTI

// Test for TID
// test for maximum value
        item.setTID(67108863);
        assertEquals( item.getTID(), 67108863 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TID

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("serialize methods")
    public void serializeTest() {
        // TEST 3
        final Ci021_260_ACASResolutionAdvisoryReport item = new Ci021_260_ACASResolutionAdvisoryReport();
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);
        assertEquals(m_uap.isEmpty(), true);

        AtxjArrayOutputStream serial = new AtxjArrayOutputStream(1000);

// serialize returns an empty string for an empty item
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "" );

// Test for TYP
// test for maximum value
        item.setTYP(31);
        assertEquals( item.getTYP(), 31 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "f8 00 00 00 00 00 00" );
        item.clear();
// End test for TYP

// Test for STYP
// test for maximum value
        item.setSTYP(7);
        assertEquals( item.getSTYP(), 7 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "07 00 00 00 00 00 00" );
        item.clear();
// End test for STYP

// Test for ARA
// test for maximum value
        item.setARA(16383);
        assertEquals( item.getARA(), 16383 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 ff fc 00 00 00 00" );
        item.clear();
// End test for ARA

// Test for RAC
// test for maximum value
        item.setRAC(15);
        assertEquals( item.getRAC(), 15 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 03 c0 00 00 00" );
        item.clear();
// End test for RAC

// Test for RAT
// test for maximum value
        item.setRAT(1);
        assertEquals( item.getRAT(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 20 00 00 00" );
        item.clear();
// End test for RAT

// Test for MTE
// test for maximum value
        item.setMTE(1);
        assertEquals( item.getMTE(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 10 00 00 00" );
        item.clear();
// End test for MTE

// Test for TTI
// test for maximum value
        item.setTTI(3);
        assertEquals( item.getTTI(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 0c 00 00 00" );
        item.clear();
// End test for TTI

// Test for TID
// test for maximum value
        item.setTID(67108863);
        assertEquals( item.getTID(), 67108863 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 03 ff ff ff" );
        item.clear();
// End test for TID

        // test for serialize overflow
        serial.reset();
        // test for maximum value
        item.setTID(67108863);
        assertEquals( item.getTID(), 67108863 );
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
        final Ci021_260_ACASResolutionAdvisoryReport item = new Ci021_260_ACASResolutionAdvisoryReport();
        item.setUAPFRN(this, 5);

        // TEST 4
        byte[] src0 = utils.hexString2ByteArray( "00 00 00 00 00 00 00" );
        AtxjArrayInputStream atxjStream0 = new AtxjArrayInputStream( src0 );
        int start_position0 = src0.length;
        this.setFRN( 5 );
// unserialize the item
        item.unserialize( atxjStream0 );
// verify that all the input string has been read
        assertEquals( start_position0, atxjStream0.count() );
// verify the content of TYP
        assertEquals( item.getTYP(), 0 );
// verify the content of STYP
        assertEquals( item.getSTYP(), 0 );
// verify the content of ARA
        assertEquals( item.getARA(), 0 );
// verify the content of RAC
        assertEquals( item.getRAC(), 0 );
// verify the content of RAT
        assertEquals( item.getRAT(), 0 );
// verify the content of MTE
        assertEquals( item.getMTE(), 0 );
// verify the content of TTI
        assertEquals( item.getTTI(), 0 );
// verify the content of TID
        assertEquals( item.getTID(), 0 );
// verify that UAP has been set
        assertEquals( m_uap.isEmpty(), false );

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream0 ), -1 );
// clean up
        item.clear();

        byte[] src1 = utils.hexString2ByteArray( "ff ff ff ff ff ff ff" );
        AtxjArrayInputStream atxjStream1 = new AtxjArrayInputStream( src1 );
        int start_position1 = src1.length;
        this.setFRN( 5 );
// unserialize the item
        item.unserialize( atxjStream1 );
// verify that all the input string has been read
        assertEquals( start_position1, atxjStream1.count() );
// verify the content of TYP
        assertEquals( item.getTYP(), 31);
// verify the content of STYP
        assertEquals( item.getSTYP(), 7);
// verify the content of ARA
        assertEquals( item.getARA(), 16383);
// verify the content of RAC
        assertEquals( item.getRAC(), 15);
// verify the content of RAT
        assertEquals( item.getRAT(), 1);
// verify the content of MTE
        assertEquals( item.getMTE(), 1);
// verify the content of TTI
        assertEquals( item.getTTI(), 3);
// verify the content of TID
        assertEquals( item.getTID(), 67108863);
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

        final Ci021_260_ACASResolutionAdvisoryReport item_src = new Ci021_260_ACASResolutionAdvisoryReport();
        this.setFRN(17);
        // link the uap to the item
        item_src.setUAPFRN(this, 17);

        // set the item
        item_src.setTYP(31 );
        item_src.setSTYP(7 );
        item_src.setARA(16382 );
        item_src.setRAC(15 );
        item_src.setRAT(1 );
        item_src.setMTE(1 );
        item_src.setTTI(3 );
        item_src.setTID(67108861 );

        assertEquals(item_src.isEmpty(), false);

        // verify that the UAP is changed: bit 17 high (17 starting from 0)
        String str = m_uap.to_string();
        assertEquals(str, "00000001 00000001 01000000");

        // destination item
        final Ci021_260_ACASResolutionAdvisoryReport item_dst = new Ci021_260_ACASResolutionAdvisoryReport();
        assertEquals(item_dst.isEmpty(), true);

        // assignment
        item_dst.set(item_src);

        // verify the correctness of the assignment
        // verify the content of TYP
        assertEquals( item_dst.getTYP(), 31);
// verify the content of STYP
        assertEquals( item_dst.getSTYP(), 7);
// verify the content of ARA
        assertEquals( item_dst.getARA(), 16382);
// verify the content of RAC
        assertEquals( item_dst.getRAC(), 15);
// verify the content of RAT
        assertEquals( item_dst.getRAT(), 1);
// verify the content of MTE
        assertEquals( item_dst.getMTE(), 1);
// verify the content of TTI
        assertEquals( item_dst.getTTI(), 3);
// verify the content of TID
        assertEquals( item_dst.getTID(), 67108861);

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

        final Ci021_260_ACASResolutionAdvisoryReport item_src = new Ci021_260_ACASResolutionAdvisoryReport();
        this.setFRN(10);
        // link the uap to the item
        item_src.setUAPFRN(this, 10);
        // set the item
        item_src.setTYP(31 );
        item_src.setSTYP(7 );
        item_src.setARA(16372 );
        item_src.setRAC(15 );
        item_src.setRAT(1 );
        item_src.setMTE(1 );
        item_src.setTTI(3 );
        item_src.setTID(67108851 );

        assertEquals(item_src.isEmpty(), false);
        // verify that the UAP has been changed: bit 10 high (10 startingfrom 0)
        assertEquals(m_uap.to_string(), "00000001 00100000");

        // Copy
        Ci021_260_ACASResolutionAdvisoryReport item_dst = new Ci021_260_ACASResolutionAdvisoryReport(item_src);

        // verify the content of TYP
        assertEquals( item_dst.getTYP(), 31);
// verify the content of STYP
        assertEquals( item_dst.getSTYP(), 7);
// verify the content of ARA
        assertEquals( item_dst.getARA(), 16372);
// verify the content of RAC
        assertEquals( item_dst.getRAC(), 15);
// verify the content of RAT
        assertEquals( item_dst.getRAT(), 1);
// verify the content of MTE
        assertEquals( item_dst.getMTE(), 1);
// verify the content of TTI
        assertEquals( item_dst.getTTI(), 3);
// verify the content of TID
        assertEquals( item_dst.getTID(), 67108851);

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
        assertTrue(Ci021_260_ACASResolutionAdvisoryReport.mandatory());
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("unserialize methods II")
    public void unserializeTestII() {
        // TEST 8
        // Verify that the item can be correctly deserialized
        final Ci021_260_ACASResolutionAdvisoryReport item = new Ci021_260_ACASResolutionAdvisoryReport();

        // TEST 8
        byte[] src0 = utils.hexString2ByteArray( "00 00 00 00 00 00 00" );
        AtxjArrayInputStream atxjStream0 = new AtxjArrayInputStream( src0 );
        int start_position0 = src0.length;
// unserialize the item
        item.unserialize( atxjStream0 );
// verify that all the input string has been read
        assertEquals( start_position0, atxjStream0.count() );
// verify the content of TYP
        assertEquals( item.getTYP(), 0 );
// verify the content of STYP
        assertEquals( item.getSTYP(), 0 );
// verify the content of ARA
        assertEquals( item.getARA(), 0 );
// verify the content of RAC
        assertEquals( item.getRAC(), 0 );
// verify the content of RAT
        assertEquals( item.getRAT(), 0 );
// verify the content of MTE
        assertEquals( item.getMTE(), 0 );
// verify the content of TTI
        assertEquals( item.getTTI(), 0 );
// verify the content of TID
        assertEquals( item.getTID(), 0 );

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream0 ), -1 );
// clean up
        item.clear();

        byte[] src1 = utils.hexString2ByteArray( "ff ff ff ff ff ff ff" );
        AtxjArrayInputStream atxjStream1 = new AtxjArrayInputStream( src1 );
        int start_position1 = src1.length;
// unserialize the item
        item.unserialize( atxjStream1 );
// verify that all the input string has been read
        assertEquals( start_position1, atxjStream1.count() );
// verify the content of TYP
        assertEquals( item.getTYP(), 31);
// verify the content of STYP
        assertEquals( item.getSTYP(), 7);
// verify the content of ARA
        assertEquals( item.getARA(), 16383);
// verify the content of RAC
        assertEquals( item.getRAC(), 15);
// verify the content of RAT
        assertEquals( item.getRAT(), 1);
// verify the content of MTE
        assertEquals( item.getMTE(), 1);
// verify the content of TTI
        assertEquals( item.getTTI(), 3);
// verify the content of TID
        assertEquals( item.getTID(), 67108863);

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream1 ), -1 );
// clean up
        item.clear();

    }
}