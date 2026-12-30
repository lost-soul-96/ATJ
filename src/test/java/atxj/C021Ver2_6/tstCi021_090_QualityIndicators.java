// TYPE Variable

package atxj.C021Ver2_6;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import atxj.categories.C021Ver2_6.Ci021_090_QualityIndicators;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.Uap;
import atxj.common.UapBasedParent;
import atxj.utils.utils;

public class tstCi021_090_QualityIndicators implements UapBasedParent {

    protected Uap m_uap = new Uap(32);

    protected byte[] m_string;
    protected byte[] m_zeroed_string;

    // You can remove any or all of the following functions if their bodies would
    // be empty.

    public tstCi021_090_QualityIndicators() {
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
        final Ci021_090_QualityIndicators item = new Ci021_090_QualityIndicators();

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
        final Ci021_090_QualityIndicators dst = new Ci021_090_QualityIndicators(item);
        assertEquals(dst.isEmpty(), true);

    }

///////////////////////////////////////////////////////////
    @Test
    @DisplayName("set/get methods")
    public void setGetTest() {
        // TEST 1
        // verify that after filling one field of the item the others remain set to 0
        final Ci021_090_QualityIndicators item = new Ci021_090_QualityIndicators();
        // Link the item to the UAP
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);
        // Verify that the item is empty
        assertEquals(item.isEmpty(), true);
        // Verify that uap is empty
        assertTrue(m_uap.to_string().isEmpty());

        // cotrollo degli Fx
        // TEST 1
// Test for NUCr_or_NACv
// test for maximum value
        item.setNUCr_or_NACv(7);
        assertEquals( item.getNUCr_or_NACv(), 7 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getNUCp_or_NIC(), 0 );
        assertEquals( item.getNICbaro(), 0 );
        assertEquals( item.getSIL(), 0 );
        assertEquals( item.getNACp(), 0 );
        assertEquals( item.getSpare1(), 0 );
        assertEquals( item.getSILS(), 0 );
        assertEquals( item.getSDA(), 0 );
        assertEquals( item.getGVA(), 0 );
        assertEquals( item.getPIC(), 0 );
        assertEquals( item.getSpare2(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), false);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);

        item.clear();
// End test for NUCr_or_NACv

// Test for NUCp_or_NIC
// test for maximum value
        item.setNUCp_or_NIC(15);
        assertEquals( item.getNUCp_or_NIC(), 15 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getNUCr_or_NACv(), 0 );
        assertEquals( item.getNICbaro(), 0 );
        assertEquals( item.getSIL(), 0 );
        assertEquals( item.getNACp(), 0 );
        assertEquals( item.getSpare1(), 0 );
        assertEquals( item.getSILS(), 0 );
        assertEquals( item.getSDA(), 0 );
        assertEquals( item.getGVA(), 0 );
        assertEquals( item.getPIC(), 0 );
        assertEquals( item.getSpare2(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), false);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);

        item.clear();
// End test for NUCp_or_NIC

// Test for NICbaro
// test for maximum value
        item.setNICbaro(1);
        assertEquals( item.getNICbaro(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getNUCr_or_NACv(), 0 );
        assertEquals( item.getNUCp_or_NIC(), 0 );
        assertEquals( item.getSIL(), 0 );
        assertEquals( item.getNACp(), 0 );
        assertEquals( item.getSpare1(), 0 );
        assertEquals( item.getSILS(), 0 );
        assertEquals( item.getSDA(), 0 );
        assertEquals( item.getGVA(), 0 );
        assertEquals( item.getPIC(), 0 );
        assertEquals( item.getSpare2(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);

        item.clear();
// End test for NICbaro

// Test for SIL
// test for maximum value
        item.setSIL(3);
        assertEquals( item.getSIL(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getNUCr_or_NACv(), 0 );
        assertEquals( item.getNUCp_or_NIC(), 0 );
        assertEquals( item.getNICbaro(), 0 );
        assertEquals( item.getNACp(), 0 );
        assertEquals( item.getSpare1(), 0 );
        assertEquals( item.getSILS(), 0 );
        assertEquals( item.getSDA(), 0 );
        assertEquals( item.getGVA(), 0 );
        assertEquals( item.getPIC(), 0 );
        assertEquals( item.getSpare2(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);

        item.clear();
// End test for SIL

// Test for NACp
// test for maximum value
        item.setNACp(15);
        assertEquals( item.getNACp(), 15 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getNUCr_or_NACv(), 0 );
        assertEquals( item.getNUCp_or_NIC(), 0 );
        assertEquals( item.getNICbaro(), 0 );
        assertEquals( item.getSIL(), 0 );
        assertEquals( item.getSpare1(), 0 );
        assertEquals( item.getSILS(), 0 );
        assertEquals( item.getSDA(), 0 );
        assertEquals( item.getGVA(), 0 );
        assertEquals( item.getPIC(), 0 );
        assertEquals( item.getSpare2(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);

        item.clear();
// End test for NACp

// Test for Spare1
// test for maximum value
        item.setSpare1(3);
        assertEquals( item.getSpare1(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getNUCr_or_NACv(), 0 );
        assertEquals( item.getNUCp_or_NIC(), 0 );
        assertEquals( item.getNICbaro(), 0 );
        assertEquals( item.getSIL(), 0 );
        assertEquals( item.getNACp(), 0 );
        assertEquals( item.getSILS(), 0 );
        assertEquals( item.getSDA(), 0 );
        assertEquals( item.getGVA(), 0 );
        assertEquals( item.getPIC(), 0 );
        assertEquals( item.getSpare2(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);

        item.clear();
// End test for Spare1

// Test for SILS
// test for maximum value
        item.setSILS(1);
        assertEquals( item.getSILS(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getNUCr_or_NACv(), 0 );
        assertEquals( item.getNUCp_or_NIC(), 0 );
        assertEquals( item.getNICbaro(), 0 );
        assertEquals( item.getSIL(), 0 );
        assertEquals( item.getNACp(), 0 );
        assertEquals( item.getSpare1(), 0 );
        assertEquals( item.getSDA(), 0 );
        assertEquals( item.getGVA(), 0 );
        assertEquals( item.getPIC(), 0 );
        assertEquals( item.getSpare2(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);

        item.clear();
// End test for SILS

// Test for SDA
// test for maximum value
        item.setSDA(3);
        assertEquals( item.getSDA(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getNUCr_or_NACv(), 0 );
        assertEquals( item.getNUCp_or_NIC(), 0 );
        assertEquals( item.getNICbaro(), 0 );
        assertEquals( item.getSIL(), 0 );
        assertEquals( item.getNACp(), 0 );
        assertEquals( item.getSpare1(), 0 );
        assertEquals( item.getSILS(), 0 );
        assertEquals( item.getGVA(), 0 );
        assertEquals( item.getPIC(), 0 );
        assertEquals( item.getSpare2(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);

        item.clear();
// End test for SDA

// Test for GVA
// test for maximum value
        item.setGVA(3);
        assertEquals( item.getGVA(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getNUCr_or_NACv(), 0 );
        assertEquals( item.getNUCp_or_NIC(), 0 );
        assertEquals( item.getNICbaro(), 0 );
        assertEquals( item.getSIL(), 0 );
        assertEquals( item.getNACp(), 0 );
        assertEquals( item.getSpare1(), 0 );
        assertEquals( item.getSILS(), 0 );
        assertEquals( item.getSDA(), 0 );
        assertEquals( item.getPIC(), 0 );
        assertEquals( item.getSpare2(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);

        item.clear();
// End test for GVA

// Test for PIC
// test for maximum value
        item.setPIC(15);
        assertEquals( item.getPIC(), 15 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getNUCr_or_NACv(), 0 );
        assertEquals( item.getNUCp_or_NIC(), 0 );
        assertEquals( item.getNICbaro(), 0 );
        assertEquals( item.getSIL(), 0 );
        assertEquals( item.getNACp(), 0 );
        assertEquals( item.getSpare1(), 0 );
        assertEquals( item.getSILS(), 0 );
        assertEquals( item.getSDA(), 0 );
        assertEquals( item.getGVA(), 0 );
        assertEquals( item.getSpare2(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), true);
        assertEquals( item.isFX4Set(), false);

        item.clear();
// End test for PIC

// Test for Spare2
// test for maximum value
        item.setSpare2(7);
        assertEquals( item.getSpare2(), 7 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getNUCr_or_NACv(), 0 );
        assertEquals( item.getNUCp_or_NIC(), 0 );
        assertEquals( item.getNICbaro(), 0 );
        assertEquals( item.getSIL(), 0 );
        assertEquals( item.getNACp(), 0 );
        assertEquals( item.getSpare1(), 0 );
        assertEquals( item.getSILS(), 0 );
        assertEquals( item.getSDA(), 0 );
        assertEquals( item.getGVA(), 0 );
        assertEquals( item.getPIC(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), true);
        assertEquals( item.isFX4Set(), false);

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
        final Ci021_090_QualityIndicators item = new Ci021_090_QualityIndicators();
        // Link the item to the UAP
        item.setUAPFRN( this, 5 );
        // Verify that the item is empty
        assertEquals( item.isEmpty(), true );
        // Verify that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );

        // TEST 2
// Test for NUCr_or_NACv
// test for maximum value
        item.setNUCr_or_NACv(7);
        assertEquals( item.getNUCr_or_NACv(), 7 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for NUCr_or_NACv

// Test for NUCp_or_NIC
// test for maximum value
        item.setNUCp_or_NIC(15);
        assertEquals( item.getNUCp_or_NIC(), 15 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for NUCp_or_NIC

// Test for NICbaro
// test for maximum value
        item.setNICbaro(1);
        assertEquals( item.getNICbaro(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for NICbaro

// Test for SIL
// test for maximum value
        item.setSIL(3);
        assertEquals( item.getSIL(), 3 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for SIL

// Test for NACp
// test for maximum value
        item.setNACp(15);
        assertEquals( item.getNACp(), 15 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for NACp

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

// Test for SILS
// test for maximum value
        item.setSILS(1);
        assertEquals( item.getSILS(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for SILS

// Test for SDA
// test for maximum value
        item.setSDA(3);
        assertEquals( item.getSDA(), 3 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for SDA

// Test for GVA
// test for maximum value
        item.setGVA(3);
        assertEquals( item.getGVA(), 3 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for GVA

// Test for PIC
// test for maximum value
        item.setPIC(15);
        assertEquals( item.getPIC(), 15 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for PIC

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
        final Ci021_090_QualityIndicators item = new Ci021_090_QualityIndicators();
        item.setUAPFRN( this, 5 );
        assertEquals( item.isEmpty(), true );
        assertEquals( m_uap.isEmpty(), true );

        // TEST 3
        AtxjArrayOutputStream serial = new AtxjArrayOutputStream(1000);

// serialize returns an empty string for an empty item
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "" );

// Test for NUCr_or_NACv
// test for maximum value
        item.setNUCr_or_NACv(7);
        assertEquals( item.getNUCr_or_NACv(), 7 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "e0" );
        item.clear();
// End test for NUCr_or_NACv

// Test for NUCp_or_NIC
// test for maximum value
        item.setNUCp_or_NIC(15);
        assertEquals( item.getNUCp_or_NIC(), 15 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "1e" );
        item.clear();
// End test for NUCp_or_NIC

// Test for NICbaro
// test for maximum value
        item.setNICbaro(1);
        assertEquals( item.getNICbaro(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 80" );
        item.clear();
// End test for NICbaro

// Test for SIL
// test for maximum value
        item.setSIL(3);
        assertEquals( item.getSIL(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 60" );
        item.clear();
// End test for SIL

// Test for NACp
// test for maximum value
        item.setNACp(15);
        assertEquals( item.getNACp(), 15 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 1e" );
        item.clear();
// End test for NACp

// Test for Spare1
// test for maximum value
        item.setSpare1(3);
        assertEquals( item.getSpare1(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 c0" );
        item.clear();
// End test for Spare1

// Test for SILS
// test for maximum value
        item.setSILS(1);
        assertEquals( item.getSILS(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 20" );
        item.clear();
// End test for SILS

// Test for SDA
// test for maximum value
        item.setSDA(3);
        assertEquals( item.getSDA(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 18" );
        item.clear();
// End test for SDA

// Test for GVA
// test for maximum value
        item.setGVA(3);
        assertEquals( item.getGVA(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 06" );
        item.clear();
// End test for GVA

// Test for PIC
// test for maximum value
        item.setPIC(15);
        assertEquals( item.getPIC(), 15 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 01 f0" );
        item.clear();
// End test for PIC

// Test for Spare2
// test for maximum value
        item.setSpare2(7);
        assertEquals( item.getSpare2(), 7 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 01 0e" );
        item.clear();
// End test for Spare2

        // test for serialize overflow
        serial.reset();
        // test for maximum value
        item.setNUCr_or_NACv(7);
        assertEquals( item.getNUCr_or_NACv(), 7 );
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
        final Ci021_090_QualityIndicators item = new Ci021_090_QualityIndicators();
        item.setUAPFRN( this, 5 );

        byte[] src0 = utils.hexString2ByteArray( "01 01 01 00" );
        AtxjArrayInputStream atxjStream0 = new AtxjArrayInputStream( src0 );
        int start_position0 = src0.length;
        this.setFRN(5);
// unserialize the item
        item.unserialize( atxjStream0 );
// verify that all the input string has been read
        assertEquals( start_position0, atxjStream0.count() );
// verify the content of NUCr_or_NACv
        assertEquals( item.getNUCr_or_NACv(), 0 );
// verify the content of NUCp_or_NIC
        assertEquals( item.getNUCp_or_NIC(), 0 );
// verify the content of NICbaro
        assertEquals( item.getNICbaro(), 0 );
// verify the content of SIL
        assertEquals( item.getSIL(), 0 );
// verify the content of NACp
        assertEquals( item.getNACp(), 0 );
// verify the content of Spare1
        assertEquals( item.getSpare1(), 0 );
// verify the content of SILS
        assertEquals( item.getSILS(), 0 );
// verify the content of SDA
        assertEquals( item.getSDA(), 0 );
// verify the content of GVA
        assertEquals( item.getGVA(), 0 );
// verify the content of PIC
        assertEquals( item.getPIC(), 0 );
// verify the content of Spare2
        assertEquals( item.getSpare2(), 0 );
// verify that UAP has been set
        assertEquals( m_uap.isEmpty(), false );

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream0 ), -1 );
// clean up
        item.clear();

        byte[] src1 = utils.hexString2ByteArray( "ff ff ff fe" );
        AtxjArrayInputStream atxjStream1 = new AtxjArrayInputStream( src1 );
        int start_position1 = src1.length;
        this.setFRN(5);
// unserialize the item
        item.unserialize( atxjStream1 );
// verify that all the input string has been read
        assertEquals( start_position1, atxjStream1.count() );
// verify the content of NUCr_or_NACv
        assertEquals( item.getNUCr_or_NACv(), 7);
// verify the content of NUCp_or_NIC
        assertEquals( item.getNUCp_or_NIC(), 15);
// verify the content of NICbaro
        assertEquals( item.getNICbaro(), 1);
// verify the content of SIL
        assertEquals( item.getSIL(), 3);
// verify the content of NACp
        assertEquals( item.getNACp(), 15);
// verify the content of Spare1
        assertEquals( item.getSpare1(), 3);
// verify the content of SILS
        assertEquals( item.getSILS(), 1);
// verify the content of SDA
        assertEquals( item.getSDA(), 3);
// verify the content of GVA
        assertEquals( item.getGVA(), 3);
// verify the content of PIC
        assertEquals( item.getPIC(), 15);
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

        final Ci021_090_QualityIndicators item_src = new Ci021_090_QualityIndicators();
        this.setFRN(17);
        // link the uap to the item
        item_src.setUAPFRN( this, 17 );

        // set the item
        item_src.setNUCr_or_NACv(7 );
        item_src.setNUCp_or_NIC(15 );
        item_src.setNICbaro(1 );
        item_src.setSIL(3 );
        item_src.setNACp(15 );
        item_src.setSpare1(3 );
        item_src.setSILS(1 );
        item_src.setSDA(3 );
        item_src.setGVA(3 );
        item_src.setPIC(15 );
        item_src.setSpare2(7 );

        assertEquals( item_src.isEmpty(), false );

        // verify that the UAP is changed: bit 17 high (17 starting from 0)
        String str = m_uap.to_string();
        assertEquals(str, "00000001 00000001 01000000");

        // destination item
        final Ci021_090_QualityIndicators item_dst = new Ci021_090_QualityIndicators();
        assertEquals( item_dst.isEmpty(), true );

        // assignment
        item_dst.set(item_src);

        // verify the correctness of the assignment
        // verify the content of NUCr_or_NACv
        assertEquals( item_dst.getNUCr_or_NACv(), 7);
// verify the content of NUCp_or_NIC
        assertEquals( item_dst.getNUCp_or_NIC(), 15);
// verify the content of NICbaro
        assertEquals( item_dst.getNICbaro(), 1);
// verify the content of SIL
        assertEquals( item_dst.getSIL(), 3);
// verify the content of NACp
        assertEquals( item_dst.getNACp(), 15);
// verify the content of Spare1
        assertEquals( item_dst.getSpare1(), 3);
// verify the content of SILS
        assertEquals( item_dst.getSILS(), 1);
// verify the content of SDA
        assertEquals( item_dst.getSDA(), 3);
// verify the content of GVA
        assertEquals( item_dst.getGVA(), 3);
// verify the content of PIC
        assertEquals( item_dst.getPIC(), 15);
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

        final Ci021_090_QualityIndicators item_src = new Ci021_090_QualityIndicators();
        this.setFRN(10);
        // link the uap to the item
        item_src.setUAPFRN( this, 10 );
        // set the item
        item_src.setNUCr_or_NACv(7 );
        item_src.setNUCp_or_NIC(15 );
        item_src.setNICbaro(1 );
        item_src.setSIL(3 );
        item_src.setNACp(15 );
        item_src.setSpare1(3 );
        item_src.setSILS(1 );
        item_src.setSDA(3 );
        item_src.setGVA(3 );
        item_src.setPIC(15 );
        item_src.setSpare2(7 );

        assertEquals( item_src.isEmpty(), false );
        // verify that the UAP has been changed: bit 10 high (10 startingfrom 0)
        assertEquals( m_uap.to_string(), "00000001 00100000" );

        // Copy
        Ci021_090_QualityIndicators item_dst = new Ci021_090_QualityIndicators(item_src);

        // verify the content of NUCr_or_NACv
        assertEquals( item_dst.getNUCr_or_NACv(), 7);
// verify the content of NUCp_or_NIC
        assertEquals( item_dst.getNUCp_or_NIC(), 15);
// verify the content of NICbaro
        assertEquals( item_dst.getNICbaro(), 1);
// verify the content of SIL
        assertEquals( item_dst.getSIL(), 3);
// verify the content of NACp
        assertEquals( item_dst.getNACp(), 15);
// verify the content of Spare1
        assertEquals( item_dst.getSpare1(), 3);
// verify the content of SILS
        assertEquals( item_dst.getSILS(), 1);
// verify the content of SDA
        assertEquals( item_dst.getSDA(), 3);
// verify the content of GVA
        assertEquals( item_dst.getGVA(), 3);
// verify the content of PIC
        assertEquals( item_dst.getPIC(), 15);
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
        assertTrue(Ci021_090_QualityIndicators.mandatory());

    }
}
