// TYPE: Variable

package atxj.C010Ver1_1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import atxj.categories.C010Ver1_1.Ci010_020_TargetReportDescriptor;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.Uap;
import atxj.common.VariableDataItem;
import atxj.utils.utils;

public class tstCi010_020_TargetReportDescriptor extends VariableDataItem<Ci010_020_TargetReportDescriptor> {

    protected Uap m_uap = new Uap(32);

    protected byte[] m_string;
    protected byte[] m_zeroed_string;

    // You can remove any or all of the following functions if their bodies would
    // be empty.

    public tstCi010_020_TargetReportDescriptor() {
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
        final Ci010_020_TargetReportDescriptor item = new Ci010_020_TargetReportDescriptor();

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
        final Ci010_020_TargetReportDescriptor dst = new Ci010_020_TargetReportDescriptor(item);
        assertEquals(dst.isEmpty(), true);

    }

///////////////////////////////////////////////////////////
    @Test
    @DisplayName("set/get methods")
    public void setGetTest() {
        // TEST 1
        // verify that after filling one field of the item the others remain set to 0
        final Ci010_020_TargetReportDescriptor item = new Ci010_020_TargetReportDescriptor();
        // Link the item to the UAP
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);
        // Verify that the item is empty
        assertEquals(item.isEmpty(), true);
        // Verify that uap is empty
        assertTrue(m_uap.to_string().isEmpty());

        // cotrollo degli Fx
        // TEST 1
// Test for TYP
// test for maximum value
        item.setTYP(7);
        assertEquals( item.getTYP(), 7 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getDCR(), 0 );
        assertEquals( item.getCHN(), 0 );
        assertEquals( item.getGBS(), 0 );
        assertEquals( item.getCRT(), 0 );
        assertEquals( item.getSIM(), 0 );
        assertEquals( item.getTST(), 0 );
        assertEquals( item.getRAB(), 0 );
        assertEquals( item.getLOP(), 0 );
        assertEquals( item.getTOT(), 0 );
        assertEquals( item.getSPI(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), false);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);

        item.clear();
// End test for TYP

// Test for DCR
// test for maximum value
        item.setDCR(1);
        assertEquals( item.getDCR(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTYP(), 0 );
        assertEquals( item.getCHN(), 0 );
        assertEquals( item.getGBS(), 0 );
        assertEquals( item.getCRT(), 0 );
        assertEquals( item.getSIM(), 0 );
        assertEquals( item.getTST(), 0 );
        assertEquals( item.getRAB(), 0 );
        assertEquals( item.getLOP(), 0 );
        assertEquals( item.getTOT(), 0 );
        assertEquals( item.getSPI(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), false);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);

        item.clear();
// End test for DCR

// Test for CHN
// test for maximum value
        item.setCHN(1);
        assertEquals( item.getCHN(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTYP(), 0 );
        assertEquals( item.getDCR(), 0 );
        assertEquals( item.getGBS(), 0 );
        assertEquals( item.getCRT(), 0 );
        assertEquals( item.getSIM(), 0 );
        assertEquals( item.getTST(), 0 );
        assertEquals( item.getRAB(), 0 );
        assertEquals( item.getLOP(), 0 );
        assertEquals( item.getTOT(), 0 );
        assertEquals( item.getSPI(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), false);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);

        item.clear();
// End test for CHN

// Test for GBS
// test for maximum value
        item.setGBS(1);
        assertEquals( item.getGBS(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTYP(), 0 );
        assertEquals( item.getDCR(), 0 );
        assertEquals( item.getCHN(), 0 );
        assertEquals( item.getCRT(), 0 );
        assertEquals( item.getSIM(), 0 );
        assertEquals( item.getTST(), 0 );
        assertEquals( item.getRAB(), 0 );
        assertEquals( item.getLOP(), 0 );
        assertEquals( item.getTOT(), 0 );
        assertEquals( item.getSPI(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), false);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);

        item.clear();
// End test for GBS

// Test for CRT
// test for maximum value
        item.setCRT(1);
        assertEquals( item.getCRT(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTYP(), 0 );
        assertEquals( item.getDCR(), 0 );
        assertEquals( item.getCHN(), 0 );
        assertEquals( item.getGBS(), 0 );
        assertEquals( item.getSIM(), 0 );
        assertEquals( item.getTST(), 0 );
        assertEquals( item.getRAB(), 0 );
        assertEquals( item.getLOP(), 0 );
        assertEquals( item.getTOT(), 0 );
        assertEquals( item.getSPI(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), false);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);

        item.clear();
// End test for CRT

// Test for SIM
// test for maximum value
        item.setSIM(1);
        assertEquals( item.getSIM(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTYP(), 0 );
        assertEquals( item.getDCR(), 0 );
        assertEquals( item.getCHN(), 0 );
        assertEquals( item.getGBS(), 0 );
        assertEquals( item.getCRT(), 0 );
        assertEquals( item.getTST(), 0 );
        assertEquals( item.getRAB(), 0 );
        assertEquals( item.getLOP(), 0 );
        assertEquals( item.getTOT(), 0 );
        assertEquals( item.getSPI(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);

        item.clear();
// End test for SIM

// Test for TST
// test for maximum value
        item.setTST(1);
        assertEquals( item.getTST(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTYP(), 0 );
        assertEquals( item.getDCR(), 0 );
        assertEquals( item.getCHN(), 0 );
        assertEquals( item.getGBS(), 0 );
        assertEquals( item.getCRT(), 0 );
        assertEquals( item.getSIM(), 0 );
        assertEquals( item.getRAB(), 0 );
        assertEquals( item.getLOP(), 0 );
        assertEquals( item.getTOT(), 0 );
        assertEquals( item.getSPI(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);

        item.clear();
// End test for TST

// Test for RAB
// test for maximum value
        item.setRAB(1);
        assertEquals( item.getRAB(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTYP(), 0 );
        assertEquals( item.getDCR(), 0 );
        assertEquals( item.getCHN(), 0 );
        assertEquals( item.getGBS(), 0 );
        assertEquals( item.getCRT(), 0 );
        assertEquals( item.getSIM(), 0 );
        assertEquals( item.getTST(), 0 );
        assertEquals( item.getLOP(), 0 );
        assertEquals( item.getTOT(), 0 );
        assertEquals( item.getSPI(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);

        item.clear();
// End test for RAB

// Test for LOP
// test for maximum value
        item.setLOP(3);
        assertEquals( item.getLOP(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTYP(), 0 );
        assertEquals( item.getDCR(), 0 );
        assertEquals( item.getCHN(), 0 );
        assertEquals( item.getGBS(), 0 );
        assertEquals( item.getCRT(), 0 );
        assertEquals( item.getSIM(), 0 );
        assertEquals( item.getTST(), 0 );
        assertEquals( item.getRAB(), 0 );
        assertEquals( item.getTOT(), 0 );
        assertEquals( item.getSPI(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);

        item.clear();
// End test for LOP

// Test for TOT
// test for maximum value
        item.setTOT(3);
        assertEquals( item.getTOT(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTYP(), 0 );
        assertEquals( item.getDCR(), 0 );
        assertEquals( item.getCHN(), 0 );
        assertEquals( item.getGBS(), 0 );
        assertEquals( item.getCRT(), 0 );
        assertEquals( item.getSIM(), 0 );
        assertEquals( item.getTST(), 0 );
        assertEquals( item.getRAB(), 0 );
        assertEquals( item.getLOP(), 0 );
        assertEquals( item.getSPI(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);

        item.clear();
// End test for TOT

// Test for SPI
// test for maximum value
        item.setSPI(1);
        assertEquals( item.getSPI(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTYP(), 0 );
        assertEquals( item.getDCR(), 0 );
        assertEquals( item.getCHN(), 0 );
        assertEquals( item.getGBS(), 0 );
        assertEquals( item.getCRT(), 0 );
        assertEquals( item.getSIM(), 0 );
        assertEquals( item.getTST(), 0 );
        assertEquals( item.getRAB(), 0 );
        assertEquals( item.getLOP(), 0 );
        assertEquals( item.getTOT(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), false);

        item.clear();
// End test for SPI

// Test for Spare1
// test for maximum value
        item.setSpare1(63);
        assertEquals( item.getSpare1(), 63 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTYP(), 0 );
        assertEquals( item.getDCR(), 0 );
        assertEquals( item.getCHN(), 0 );
        assertEquals( item.getGBS(), 0 );
        assertEquals( item.getCRT(), 0 );
        assertEquals( item.getSIM(), 0 );
        assertEquals( item.getTST(), 0 );
        assertEquals( item.getRAB(), 0 );
        assertEquals( item.getLOP(), 0 );
        assertEquals( item.getTOT(), 0 );
        assertEquals( item.getSPI(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), false);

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
        final Ci010_020_TargetReportDescriptor item = new Ci010_020_TargetReportDescriptor();
        // Link the item to the UAP
        item.setUAPFRN( this, 5 );
        // Verify that the item is empty
        assertEquals( item.isEmpty(), true );
        // Verify that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );

        // TEST 2
// Test for TYP
// test for maximum value
        item.setTYP(7);
        assertEquals( item.getTYP(), 7 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TYP

// Test for DCR
// test for maximum value
        item.setDCR(1);
        assertEquals( item.getDCR(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for DCR

// Test for CHN
// test for maximum value
        item.setCHN(1);
        assertEquals( item.getCHN(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for CHN

// Test for GBS
// test for maximum value
        item.setGBS(1);
        assertEquals( item.getGBS(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for GBS

// Test for CRT
// test for maximum value
        item.setCRT(1);
        assertEquals( item.getCRT(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for CRT

// Test for SIM
// test for maximum value
        item.setSIM(1);
        assertEquals( item.getSIM(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for SIM

// Test for TST
// test for maximum value
        item.setTST(1);
        assertEquals( item.getTST(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TST

// Test for RAB
// test for maximum value
        item.setRAB(1);
        assertEquals( item.getRAB(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for RAB

// Test for LOP
// test for maximum value
        item.setLOP(3);
        assertEquals( item.getLOP(), 3 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for LOP

// Test for TOT
// test for maximum value
        item.setTOT(3);
        assertEquals( item.getTOT(), 3 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TOT

// Test for SPI
// test for maximum value
        item.setSPI(1);
        assertEquals( item.getSPI(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for SPI

// Test for Spare1
// test for maximum value
        item.setSpare1(63);
        assertEquals( item.getSpare1(), 63 );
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
        final Ci010_020_TargetReportDescriptor item = new Ci010_020_TargetReportDescriptor();
        item.setUAPFRN( this, 5 );
        assertEquals( item.isEmpty(), true );
        assertEquals( m_uap.isEmpty(), true );

        // TEST 3
        AtxjArrayOutputStream serial = new AtxjArrayOutputStream(1000);

// serialize returns an empty string for an empty item
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "" );

// Test for TYP
// test for maximum value
        item.setTYP(7);
        assertEquals( item.getTYP(), 7 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "e0" );
        item.clear();
// End test for TYP

// Test for DCR
// test for maximum value
        item.setDCR(1);
        assertEquals( item.getDCR(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "10" );
        item.clear();
// End test for DCR

// Test for CHN
// test for maximum value
        item.setCHN(1);
        assertEquals( item.getCHN(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "08" );
        item.clear();
// End test for CHN

// Test for GBS
// test for maximum value
        item.setGBS(1);
        assertEquals( item.getGBS(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "04" );
        item.clear();
// End test for GBS

// Test for CRT
// test for maximum value
        item.setCRT(1);
        assertEquals( item.getCRT(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "02" );
        item.clear();
// End test for CRT

// Test for SIM
// test for maximum value
        item.setSIM(1);
        assertEquals( item.getSIM(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 80" );
        item.clear();
// End test for SIM

// Test for TST
// test for maximum value
        item.setTST(1);
        assertEquals( item.getTST(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 40" );
        item.clear();
// End test for TST

// Test for RAB
// test for maximum value
        item.setRAB(1);
        assertEquals( item.getRAB(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 20" );
        item.clear();
// End test for RAB

// Test for LOP
// test for maximum value
        item.setLOP(3);
        assertEquals( item.getLOP(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 18" );
        item.clear();
// End test for LOP

// Test for TOT
// test for maximum value
        item.setTOT(3);
        assertEquals( item.getTOT(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 06" );
        item.clear();
// End test for TOT

// Test for SPI
// test for maximum value
        item.setSPI(1);
        assertEquals( item.getSPI(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 80" );
        item.clear();
// End test for SPI

// Test for Spare1
// test for maximum value
        item.setSpare1(63);
        assertEquals( item.getSpare1(), 63 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 7e" );
        item.clear();
// End test for Spare1

        // test for serialize overflow
        serial.reset();
        // test for maximum value
        item.setTYP(7);
        assertEquals( item.getTYP(), 7 );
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
        final Ci010_020_TargetReportDescriptor item = new Ci010_020_TargetReportDescriptor();
        item.setUAPFRN( this, 5 );

        byte[] src0 = utils.hexString2ByteArray( "01 01 00" );
        AtxjArrayInputStream atxjStream0 = new AtxjArrayInputStream( src0 );
        int start_position0 = src0.length;
        this.setFRN(5);
// unserialize the item
        item.unserialize( atxjStream0 );
// verify that all the input string has been read
        assertEquals( start_position0, atxjStream0.count() );
// verify the content of TYP
        assertEquals( item.getTYP(), 0 );
// verify the content of DCR
        assertEquals( item.getDCR(), 0 );
// verify the content of CHN
        assertEquals( item.getCHN(), 0 );
// verify the content of GBS
        assertEquals( item.getGBS(), 0 );
// verify the content of CRT
        assertEquals( item.getCRT(), 0 );
// verify the content of SIM
        assertEquals( item.getSIM(), 0 );
// verify the content of TST
        assertEquals( item.getTST(), 0 );
// verify the content of RAB
        assertEquals( item.getRAB(), 0 );
// verify the content of LOP
        assertEquals( item.getLOP(), 0 );
// verify the content of TOT
        assertEquals( item.getTOT(), 0 );
// verify the content of SPI
        assertEquals( item.getSPI(), 0 );
// verify the content of Spare1
        assertEquals( item.getSpare1(), 0 );
// verify that UAP has been set
        assertEquals( m_uap.isEmpty(), false );

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream0 ), -1 );
// clean up
        item.clear();

        byte[] src1 = utils.hexString2ByteArray( "ff ff fe" );
        AtxjArrayInputStream atxjStream1 = new AtxjArrayInputStream( src1 );
        int start_position1 = src1.length;
        this.setFRN(5);
// unserialize the item
        item.unserialize( atxjStream1 );
// verify that all the input string has been read
        assertEquals( start_position1, atxjStream1.count() );
// verify the content of TYP
        assertEquals( item.getTYP(), 7);
// verify the content of DCR
        assertEquals( item.getDCR(), 1);
// verify the content of CHN
        assertEquals( item.getCHN(), 1);
// verify the content of GBS
        assertEquals( item.getGBS(), 1);
// verify the content of CRT
        assertEquals( item.getCRT(), 1);
// verify the content of SIM
        assertEquals( item.getSIM(), 1);
// verify the content of TST
        assertEquals( item.getTST(), 1);
// verify the content of RAB
        assertEquals( item.getRAB(), 1);
// verify the content of LOP
        assertEquals( item.getLOP(), 3);
// verify the content of TOT
        assertEquals( item.getTOT(), 3);
// verify the content of SPI
        assertEquals( item.getSPI(), 1);
// verify the content of Spare1
        assertEquals( item.getSpare1(), 63);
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

        final Ci010_020_TargetReportDescriptor item_src = new Ci010_020_TargetReportDescriptor();
        this.setFRN(17);
        // link the uap to the item
        item_src.setUAPFRN( this, 17 );

        // set the item
        item_src.setTYP(7 );
        item_src.setDCR(1 );
        item_src.setCHN(1 );
        item_src.setGBS(1 );
        item_src.setCRT(1 );
        item_src.setSIM(1 );
        item_src.setTST(1 );
        item_src.setRAB(1 );
        item_src.setLOP(3 );
        item_src.setTOT(3 );
        item_src.setSPI(1 );
        item_src.setSpare1(62 );

        assertEquals( item_src.isEmpty(), false );

        // verify that the UAP is changed: bit 17 high (17 starting from 0)
        String str = m_uap.to_string();
        assertEquals(str, "00000001 00000001 01000000");

        // destination item
        final Ci010_020_TargetReportDescriptor item_dst = new Ci010_020_TargetReportDescriptor();
        assertEquals( item_dst.isEmpty(), true );

        // assignment
        item_dst.set(item_src);

        // verify the correctness of the assignment
        // verify the content of TYP
        assertEquals( item_dst.getTYP(), 7);
// verify the content of DCR
        assertEquals( item_dst.getDCR(), 1);
// verify the content of CHN
        assertEquals( item_dst.getCHN(), 1);
// verify the content of GBS
        assertEquals( item_dst.getGBS(), 1);
// verify the content of CRT
        assertEquals( item_dst.getCRT(), 1);
// verify the content of SIM
        assertEquals( item_dst.getSIM(), 1);
// verify the content of TST
        assertEquals( item_dst.getTST(), 1);
// verify the content of RAB
        assertEquals( item_dst.getRAB(), 1);
// verify the content of LOP
        assertEquals( item_dst.getLOP(), 3);
// verify the content of TOT
        assertEquals( item_dst.getTOT(), 3);
// verify the content of SPI
        assertEquals( item_dst.getSPI(), 1);
// verify the content of Spare1
        assertEquals( item_dst.getSpare1(), 62);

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

        final Ci010_020_TargetReportDescriptor item_src = new Ci010_020_TargetReportDescriptor();
        this.setFRN(10);
        // link the uap to the item
        item_src.setUAPFRN( this, 10 );
        // set the item
        item_src.setTYP(7 );
        item_src.setDCR(1 );
        item_src.setCHN(1 );
        item_src.setGBS(1 );
        item_src.setCRT(1 );
        item_src.setSIM(1 );
        item_src.setTST(1 );
        item_src.setRAB(1 );
        item_src.setLOP(3 );
        item_src.setTOT(3 );
        item_src.setSPI(1 );
        item_src.setSpare1(52 );

        assertEquals( item_src.isEmpty(), false );
        // verify that the UAP has been changed: bit 10 high (10 startingfrom 0)
        assertEquals( m_uap.to_string(), "00000001 00100000" );

        // Copy
        Ci010_020_TargetReportDescriptor item_dst = new Ci010_020_TargetReportDescriptor(item_src);

        // verify the content of TYP
        assertEquals( item_dst.getTYP(), 7);
// verify the content of DCR
        assertEquals( item_dst.getDCR(), 1);
// verify the content of CHN
        assertEquals( item_dst.getCHN(), 1);
// verify the content of GBS
        assertEquals( item_dst.getGBS(), 1);
// verify the content of CRT
        assertEquals( item_dst.getCRT(), 1);
// verify the content of SIM
        assertEquals( item_dst.getSIM(), 1);
// verify the content of TST
        assertEquals( item_dst.getTST(), 1);
// verify the content of RAB
        assertEquals( item_dst.getRAB(), 1);
// verify the content of LOP
        assertEquals( item_dst.getLOP(), 3);
// verify the content of TOT
        assertEquals( item_dst.getTOT(), 3);
// verify the content of SPI
        assertEquals( item_dst.getSPI(), 1);
// verify the content of Spare1
        assertEquals( item_dst.getSpare1(), 52);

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
        assertTrue(Ci010_020_TargetReportDescriptor.mandatory());

    }
}
