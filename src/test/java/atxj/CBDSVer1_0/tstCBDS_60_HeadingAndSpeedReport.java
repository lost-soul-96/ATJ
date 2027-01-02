
// TYPE: Fixed

package atxj.CBDSVer1_0;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import atxj.categories.CBDSVer1_0.CBDS_60_HeadingAndSpeedReport;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.Uap;
import atxj.common.FixedDataItem;
import atxj.utils.utils;

public class tstCBDS_60_HeadingAndSpeedReport extends FixedDataItem<CBDS_60_HeadingAndSpeedReport> {

    protected Uap m_uap = new Uap(32);

    protected byte[] m_string;
    protected byte[] m_zeroed_string;

    // You can remove any or all of the following functions if their bodies would
    // be empty.

    public tstCBDS_60_HeadingAndSpeedReport() {
        super(CBDS_60_HeadingAndSpeedReport.SIZE);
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
        final CBDS_60_HeadingAndSpeedReport item = new CBDS_60_HeadingAndSpeedReport();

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
        final CBDS_60_HeadingAndSpeedReport item = new CBDS_60_HeadingAndSpeedReport();
        this.setFRN(5);
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);

        // Test for HdgStatus
// test for minimum value
        item.setHdgStatus(0);
        assertEquals( item.getHdgStatus(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getHDG(), 0 );
        assertEquals( item.getIasStat(), 0 );
        assertEquals( item.getIAS(), 0 );
        assertEquals( item.getMachStatus(), 0 );
        assertEquals( item.getMACH(), 0 );
        assertEquals( item.getBarStatus(), 0 );
        assertEquals( item.getBAR(), 0 );
        assertEquals( item.getIvvStatus(), 0 );
        assertEquals( item.getIVV(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setHdgStatus(1);
        assertEquals( item.getHdgStatus(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getHDG(), 0 );
        assertEquals( item.getIasStat(), 0 );
        assertEquals( item.getIAS(), 0 );
        assertEquals( item.getMachStatus(), 0 );
        assertEquals( item.getMACH(), 0 );
        assertEquals( item.getBarStatus(), 0 );
        assertEquals( item.getBAR(), 0 );
        assertEquals( item.getIvvStatus(), 0 );
        assertEquals( item.getIVV(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for HdgStatus

// Test for HDG
// test for minimum value
        item.setHDG(-1024);
        assertEquals( item.getHDG(), -1024 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getHdgStatus(), 0 );
        assertEquals( item.getIasStat(), 0 );
        assertEquals( item.getIAS(), 0 );
        assertEquals( item.getMachStatus(), 0 );
        assertEquals( item.getMACH(), 0 );
        assertEquals( item.getBarStatus(), 0 );
        assertEquals( item.getBAR(), 0 );
        assertEquals( item.getIvvStatus(), 0 );
        assertEquals( item.getIVV(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setHDG(1023);
        assertEquals( item.getHDG(), 1023 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getHdgStatus(), 0 );
        assertEquals( item.getIasStat(), 0 );
        assertEquals( item.getIAS(), 0 );
        assertEquals( item.getMachStatus(), 0 );
        assertEquals( item.getMACH(), 0 );
        assertEquals( item.getBarStatus(), 0 );
        assertEquals( item.getBAR(), 0 );
        assertEquals( item.getIvvStatus(), 0 );
        assertEquals( item.getIVV(), 0 );
        assertEquals( item.getBDS(), 0 );

// test for zero value
        item.setHDG(0);
        assertEquals( item.getHDG(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getHdgStatus(), 0 );
        assertEquals( item.getIasStat(), 0 );
        assertEquals( item.getIAS(), 0 );
        assertEquals( item.getMachStatus(), 0 );
        assertEquals( item.getMACH(), 0 );
        assertEquals( item.getBarStatus(), 0 );
        assertEquals( item.getBAR(), 0 );
        assertEquals( item.getIvvStatus(), 0 );
        assertEquals( item.getIVV(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for HDG

// Test for IasStat
// test for minimum value
        item.setIasStat(0);
        assertEquals( item.getIasStat(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getHdgStatus(), 0 );
        assertEquals( item.getHDG(), 0 );
        assertEquals( item.getIAS(), 0 );
        assertEquals( item.getMachStatus(), 0 );
        assertEquals( item.getMACH(), 0 );
        assertEquals( item.getBarStatus(), 0 );
        assertEquals( item.getBAR(), 0 );
        assertEquals( item.getIvvStatus(), 0 );
        assertEquals( item.getIVV(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setIasStat(1);
        assertEquals( item.getIasStat(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getHdgStatus(), 0 );
        assertEquals( item.getHDG(), 0 );
        assertEquals( item.getIAS(), 0 );
        assertEquals( item.getMachStatus(), 0 );
        assertEquals( item.getMACH(), 0 );
        assertEquals( item.getBarStatus(), 0 );
        assertEquals( item.getBAR(), 0 );
        assertEquals( item.getIvvStatus(), 0 );
        assertEquals( item.getIVV(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for IasStat

// Test for IAS
// test for minimum value
        item.setIAS(0);
        assertEquals( item.getIAS(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getHdgStatus(), 0 );
        assertEquals( item.getHDG(), 0 );
        assertEquals( item.getIasStat(), 0 );
        assertEquals( item.getMachStatus(), 0 );
        assertEquals( item.getMACH(), 0 );
        assertEquals( item.getBarStatus(), 0 );
        assertEquals( item.getBAR(), 0 );
        assertEquals( item.getIvvStatus(), 0 );
        assertEquals( item.getIVV(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setIAS(1023);
        assertEquals( item.getIAS(), 1023 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getHdgStatus(), 0 );
        assertEquals( item.getHDG(), 0 );
        assertEquals( item.getIasStat(), 0 );
        assertEquals( item.getMachStatus(), 0 );
        assertEquals( item.getMACH(), 0 );
        assertEquals( item.getBarStatus(), 0 );
        assertEquals( item.getBAR(), 0 );
        assertEquals( item.getIvvStatus(), 0 );
        assertEquals( item.getIVV(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for IAS

// Test for MachStatus
// test for minimum value
        item.setMachStatus(0);
        assertEquals( item.getMachStatus(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getHdgStatus(), 0 );
        assertEquals( item.getHDG(), 0 );
        assertEquals( item.getIasStat(), 0 );
        assertEquals( item.getIAS(), 0 );
        assertEquals( item.getMACH(), 0 );
        assertEquals( item.getBarStatus(), 0 );
        assertEquals( item.getBAR(), 0 );
        assertEquals( item.getIvvStatus(), 0 );
        assertEquals( item.getIVV(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setMachStatus(1);
        assertEquals( item.getMachStatus(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getHdgStatus(), 0 );
        assertEquals( item.getHDG(), 0 );
        assertEquals( item.getIasStat(), 0 );
        assertEquals( item.getIAS(), 0 );
        assertEquals( item.getMACH(), 0 );
        assertEquals( item.getBarStatus(), 0 );
        assertEquals( item.getBAR(), 0 );
        assertEquals( item.getIvvStatus(), 0 );
        assertEquals( item.getIVV(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for MachStatus

// Test for MACH
// test for minimum value
        item.setMACH(0);
        assertEquals( item.getMACH(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getHdgStatus(), 0 );
        assertEquals( item.getHDG(), 0 );
        assertEquals( item.getIasStat(), 0 );
        assertEquals( item.getIAS(), 0 );
        assertEquals( item.getMachStatus(), 0 );
        assertEquals( item.getBarStatus(), 0 );
        assertEquals( item.getBAR(), 0 );
        assertEquals( item.getIvvStatus(), 0 );
        assertEquals( item.getIVV(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setMACH(1023);
        assertEquals( item.getMACH(), 1023 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getHdgStatus(), 0 );
        assertEquals( item.getHDG(), 0 );
        assertEquals( item.getIasStat(), 0 );
        assertEquals( item.getIAS(), 0 );
        assertEquals( item.getMachStatus(), 0 );
        assertEquals( item.getBarStatus(), 0 );
        assertEquals( item.getBAR(), 0 );
        assertEquals( item.getIvvStatus(), 0 );
        assertEquals( item.getIVV(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for MACH

// Test for BarStatus
// test for minimum value
        item.setBarStatus(0);
        assertEquals( item.getBarStatus(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getHdgStatus(), 0 );
        assertEquals( item.getHDG(), 0 );
        assertEquals( item.getIasStat(), 0 );
        assertEquals( item.getIAS(), 0 );
        assertEquals( item.getMachStatus(), 0 );
        assertEquals( item.getMACH(), 0 );
        assertEquals( item.getBAR(), 0 );
        assertEquals( item.getIvvStatus(), 0 );
        assertEquals( item.getIVV(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setBarStatus(1);
        assertEquals( item.getBarStatus(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getHdgStatus(), 0 );
        assertEquals( item.getHDG(), 0 );
        assertEquals( item.getIasStat(), 0 );
        assertEquals( item.getIAS(), 0 );
        assertEquals( item.getMachStatus(), 0 );
        assertEquals( item.getMACH(), 0 );
        assertEquals( item.getBAR(), 0 );
        assertEquals( item.getIvvStatus(), 0 );
        assertEquals( item.getIVV(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for BarStatus

// Test for BAR
// test for minimum value
        item.setBAR(-512);
        assertEquals( item.getBAR(), -512 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getHdgStatus(), 0 );
        assertEquals( item.getHDG(), 0 );
        assertEquals( item.getIasStat(), 0 );
        assertEquals( item.getIAS(), 0 );
        assertEquals( item.getMachStatus(), 0 );
        assertEquals( item.getMACH(), 0 );
        assertEquals( item.getBarStatus(), 0 );
        assertEquals( item.getIvvStatus(), 0 );
        assertEquals( item.getIVV(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setBAR(511);
        assertEquals( item.getBAR(), 511 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getHdgStatus(), 0 );
        assertEquals( item.getHDG(), 0 );
        assertEquals( item.getIasStat(), 0 );
        assertEquals( item.getIAS(), 0 );
        assertEquals( item.getMachStatus(), 0 );
        assertEquals( item.getMACH(), 0 );
        assertEquals( item.getBarStatus(), 0 );
        assertEquals( item.getIvvStatus(), 0 );
        assertEquals( item.getIVV(), 0 );
        assertEquals( item.getBDS(), 0 );

// test for zero value
        item.setBAR(0);
        assertEquals( item.getBAR(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getHdgStatus(), 0 );
        assertEquals( item.getHDG(), 0 );
        assertEquals( item.getIasStat(), 0 );
        assertEquals( item.getIAS(), 0 );
        assertEquals( item.getMachStatus(), 0 );
        assertEquals( item.getMACH(), 0 );
        assertEquals( item.getBarStatus(), 0 );
        assertEquals( item.getIvvStatus(), 0 );
        assertEquals( item.getIVV(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for BAR

// Test for IvvStatus
// test for minimum value
        item.setIvvStatus(0);
        assertEquals( item.getIvvStatus(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getHdgStatus(), 0 );
        assertEquals( item.getHDG(), 0 );
        assertEquals( item.getIasStat(), 0 );
        assertEquals( item.getIAS(), 0 );
        assertEquals( item.getMachStatus(), 0 );
        assertEquals( item.getMACH(), 0 );
        assertEquals( item.getBarStatus(), 0 );
        assertEquals( item.getBAR(), 0 );
        assertEquals( item.getIVV(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setIvvStatus(1);
        assertEquals( item.getIvvStatus(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getHdgStatus(), 0 );
        assertEquals( item.getHDG(), 0 );
        assertEquals( item.getIasStat(), 0 );
        assertEquals( item.getIAS(), 0 );
        assertEquals( item.getMachStatus(), 0 );
        assertEquals( item.getMACH(), 0 );
        assertEquals( item.getBarStatus(), 0 );
        assertEquals( item.getBAR(), 0 );
        assertEquals( item.getIVV(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for IvvStatus

// Test for IVV
// test for minimum value
        item.setIVV(-512);
        assertEquals( item.getIVV(), -512 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getHdgStatus(), 0 );
        assertEquals( item.getHDG(), 0 );
        assertEquals( item.getIasStat(), 0 );
        assertEquals( item.getIAS(), 0 );
        assertEquals( item.getMachStatus(), 0 );
        assertEquals( item.getMACH(), 0 );
        assertEquals( item.getBarStatus(), 0 );
        assertEquals( item.getBAR(), 0 );
        assertEquals( item.getIvvStatus(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setIVV(511);
        assertEquals( item.getIVV(), 511 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getHdgStatus(), 0 );
        assertEquals( item.getHDG(), 0 );
        assertEquals( item.getIasStat(), 0 );
        assertEquals( item.getIAS(), 0 );
        assertEquals( item.getMachStatus(), 0 );
        assertEquals( item.getMACH(), 0 );
        assertEquals( item.getBarStatus(), 0 );
        assertEquals( item.getBAR(), 0 );
        assertEquals( item.getIvvStatus(), 0 );
        assertEquals( item.getBDS(), 0 );

// test for zero value
        item.setIVV(0);
        assertEquals( item.getIVV(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getHdgStatus(), 0 );
        assertEquals( item.getHDG(), 0 );
        assertEquals( item.getIasStat(), 0 );
        assertEquals( item.getIAS(), 0 );
        assertEquals( item.getMachStatus(), 0 );
        assertEquals( item.getMACH(), 0 );
        assertEquals( item.getBarStatus(), 0 );
        assertEquals( item.getBAR(), 0 );
        assertEquals( item.getIvvStatus(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for IVV

// Test for BDS
// test for minimum value
        item.setBDS(0);
        assertEquals( item.getBDS(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getHdgStatus(), 0 );
        assertEquals( item.getHDG(), 0 );
        assertEquals( item.getIasStat(), 0 );
        assertEquals( item.getIAS(), 0 );
        assertEquals( item.getMachStatus(), 0 );
        assertEquals( item.getMACH(), 0 );
        assertEquals( item.getBarStatus(), 0 );
        assertEquals( item.getBAR(), 0 );
        assertEquals( item.getIvvStatus(), 0 );
        assertEquals( item.getIVV(), 0 );
// test for maximum value
        item.setBDS(255);
        assertEquals( item.getBDS(), 255 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getHdgStatus(), 0 );
        assertEquals( item.getHDG(), 0 );
        assertEquals( item.getIasStat(), 0 );
        assertEquals( item.getIAS(), 0 );
        assertEquals( item.getMachStatus(), 0 );
        assertEquals( item.getMACH(), 0 );
        assertEquals( item.getBarStatus(), 0 );
        assertEquals( item.getBAR(), 0 );
        assertEquals( item.getIvvStatus(), 0 );
        assertEquals( item.getIVV(), 0 );

        item.clear();
// End test for BDS

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("uap methods")
    public void uapTest() {
        // TEST 2
        // 1. verify that as setting a single field of the item the UAP is filled in
        // 2. each time the item is cleaned up, the UAP becomes empty
        final CBDS_60_HeadingAndSpeedReport item = new CBDS_60_HeadingAndSpeedReport();
        // Link the item to the UAP
        item.setUAPFRN(this, 5);
        // Verify that the item is empty
        assertEquals(item.isEmpty(), true);
        // Verify that uap is empty
        assertTrue(m_uap.to_string().isEmpty());

        // Test for HdgStatus
// test for maximum value
        item.setHdgStatus(1);
        assertEquals( item.getHdgStatus(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for HdgStatus

// Test for HDG
// test for maximum value
        item.setHDG(1023);
        assertEquals( item.getHDG(), 1023 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for HDG

// Test for IasStat
// test for maximum value
        item.setIasStat(1);
        assertEquals( item.getIasStat(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for IasStat

// Test for IAS
// test for maximum value
        item.setIAS(1023);
        assertEquals( item.getIAS(), 1023 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for IAS

// Test for MachStatus
// test for maximum value
        item.setMachStatus(1);
        assertEquals( item.getMachStatus(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for MachStatus

// Test for MACH
// test for maximum value
        item.setMACH(1023);
        assertEquals( item.getMACH(), 1023 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for MACH

// Test for BarStatus
// test for maximum value
        item.setBarStatus(1);
        assertEquals( item.getBarStatus(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for BarStatus

// Test for BAR
// test for maximum value
        item.setBAR(511);
        assertEquals( item.getBAR(), 511 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for BAR

// Test for IvvStatus
// test for maximum value
        item.setIvvStatus(1);
        assertEquals( item.getIvvStatus(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for IvvStatus

// Test for IVV
// test for maximum value
        item.setIVV(511);
        assertEquals( item.getIVV(), 511 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for IVV

// Test for BDS
// test for maximum value
        item.setBDS(255);
        assertEquals( item.getBDS(), 255 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for BDS

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("serialize methods")
    public void serializeTest() {
        // TEST 3
        final CBDS_60_HeadingAndSpeedReport item = new CBDS_60_HeadingAndSpeedReport();
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);
        assertEquals(m_uap.isEmpty(), true);

        AtxjArrayOutputStream serial = new AtxjArrayOutputStream(1000);

// serialize returns an empty string for an empty item
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "" );

// Test for HdgStatus
// test for maximum value
        item.setHdgStatus(1);
        assertEquals( item.getHdgStatus(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "80 00 00 00 00 00 00 00" );
        item.clear();
// End test for HdgStatus

// Test for HDG
// test for maximum value
        item.setHDG(1023);
        assertEquals( item.getHDG(), 1023 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "3f f0 00 00 00 00 00 00" );
        item.clear();
// End test for HDG

// Test for IasStat
// test for maximum value
        item.setIasStat(1);
        assertEquals( item.getIasStat(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 08 00 00 00 00 00 00" );
        item.clear();
// End test for IasStat

// Test for IAS
// test for maximum value
        item.setIAS(1023);
        assertEquals( item.getIAS(), 1023 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 07 fe 00 00 00 00 00" );
        item.clear();
// End test for IAS

// Test for MachStatus
// test for maximum value
        item.setMachStatus(1);
        assertEquals( item.getMachStatus(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 01 00 00 00 00 00" );
        item.clear();
// End test for MachStatus

// Test for MACH
// test for maximum value
        item.setMACH(1023);
        assertEquals( item.getMACH(), 1023 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 ff c0 00 00 00" );
        item.clear();
// End test for MACH

// Test for BarStatus
// test for maximum value
        item.setBarStatus(1);
        assertEquals( item.getBarStatus(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 20 00 00 00" );
        item.clear();
// End test for BarStatus

// Test for BAR
// test for maximum value
        item.setBAR(511);
        assertEquals( item.getBAR(), 511 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 0f f8 00 00" );
        item.clear();
// End test for BAR

// Test for IvvStatus
// test for maximum value
        item.setIvvStatus(1);
        assertEquals( item.getIvvStatus(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 00 04 00 00" );
        item.clear();
// End test for IvvStatus

// Test for IVV
// test for maximum value
        item.setIVV(511);
        assertEquals( item.getIVV(), 511 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 00 01 ff 00" );
        item.clear();
// End test for IVV

// Test for BDS
// test for maximum value
        item.setBDS(255);
        assertEquals( item.getBDS(), 255 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 00 00 00 ff" );
        item.clear();
// End test for BDS

        // test for serialize overflow
        serial.reset();
        // test for maximum value
        item.setBDS(255);
        assertEquals( item.getBDS(), 255 );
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
        final CBDS_60_HeadingAndSpeedReport item = new CBDS_60_HeadingAndSpeedReport();
        item.setUAPFRN(this, 5);

        // TEST 4
        byte[] src0 = utils.hexString2ByteArray( "00 00 00 00 00 00 00 00" );
        AtxjArrayInputStream atxjStream0 = new AtxjArrayInputStream( src0 );
        int start_position0 = src0.length;
        this.setFRN( 5 );
// unserialize the item
        item.unserialize( atxjStream0 );
// verify that all the input string has been read
        assertEquals( start_position0, atxjStream0.count() );
// verify the content of HdgStatus
        assertEquals( item.getHdgStatus(), 0 );
// verify the content of HDG
        assertEquals( item.getHDG(), 0 );
// verify the content of IasStat
        assertEquals( item.getIasStat(), 0 );
// verify the content of IAS
        assertEquals( item.getIAS(), 0 );
// verify the content of MachStatus
        assertEquals( item.getMachStatus(), 0 );
// verify the content of MACH
        assertEquals( item.getMACH(), 0 );
// verify the content of BarStatus
        assertEquals( item.getBarStatus(), 0 );
// verify the content of BAR
        assertEquals( item.getBAR(), 0 );
// verify the content of IvvStatus
        assertEquals( item.getIvvStatus(), 0 );
// verify the content of IVV
        assertEquals( item.getIVV(), 0 );
// verify the content of BDS
        assertEquals( item.getBDS(), 0 );
// verify that UAP has been set
        assertEquals( m_uap.isEmpty(), false );

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream0 ), -1 );
// clean up
        item.clear();

        byte[] src1 = utils.hexString2ByteArray( "bf ff ff ff ef fd ff ff" );
        AtxjArrayInputStream atxjStream1 = new AtxjArrayInputStream( src1 );
        int start_position1 = src1.length;
        this.setFRN( 5 );
// unserialize the item
        item.unserialize( atxjStream1 );
// verify that all the input string has been read
        assertEquals( start_position1, atxjStream1.count() );
// verify the content of HdgStatus
        assertEquals( item.getHdgStatus(), 1);
// verify the content of HDG
        assertEquals( item.getHDG(), 1023);
// verify the content of IasStat
        assertEquals( item.getIasStat(), 1);
// verify the content of IAS
        assertEquals( item.getIAS(), 1023);
// verify the content of MachStatus
        assertEquals( item.getMachStatus(), 1);
// verify the content of MACH
        assertEquals( item.getMACH(), 1023);
// verify the content of BarStatus
        assertEquals( item.getBarStatus(), 1);
// verify the content of BAR
        assertEquals( item.getBAR(), 511);
// verify the content of IvvStatus
        assertEquals( item.getIvvStatus(), 1);
// verify the content of IVV
        assertEquals( item.getIVV(), 511);
// verify the content of BDS
        assertEquals( item.getBDS(), 255);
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

        final CBDS_60_HeadingAndSpeedReport item_src = new CBDS_60_HeadingAndSpeedReport();
        this.setFRN(17);
        // link the uap to the item
        item_src.setUAPFRN(this, 17);

        // set the item
        item_src.setHdgStatus(1 );
        item_src.setHDG(1022 );
        item_src.setIasStat(1 );
        item_src.setIAS(1021 );
        item_src.setMachStatus(1 );
        item_src.setMACH(1020 );
        item_src.setBarStatus(1 );
        item_src.setBAR(507 );
        item_src.setIvvStatus(1 );
        item_src.setIVV(506 );
        item_src.setBDS(249 );

        assertEquals(item_src.isEmpty(), false);

        // verify that the UAP is changed: bit 17 high (17 starting from 0)
        String str = m_uap.to_string();
        assertEquals(str, "00000001 00000001 01000000");

        // destination item
        final CBDS_60_HeadingAndSpeedReport item_dst = new CBDS_60_HeadingAndSpeedReport();
        assertEquals(item_dst.isEmpty(), true);

        // assignment
        item_dst.set(item_src);

        // verify the correctness of the assignment
        // verify the content of HdgStatus
        assertEquals( item_dst.getHdgStatus(), 1);
// verify the content of HDG
        assertEquals( item_dst.getHDG(), 1022);
// verify the content of IasStat
        assertEquals( item_dst.getIasStat(), 1);
// verify the content of IAS
        assertEquals( item_dst.getIAS(), 1021);
// verify the content of MachStatus
        assertEquals( item_dst.getMachStatus(), 1);
// verify the content of MACH
        assertEquals( item_dst.getMACH(), 1020);
// verify the content of BarStatus
        assertEquals( item_dst.getBarStatus(), 1);
// verify the content of BAR
        assertEquals( item_dst.getBAR(), 507);
// verify the content of IvvStatus
        assertEquals( item_dst.getIvvStatus(), 1);
// verify the content of IVV
        assertEquals( item_dst.getIVV(), 506);
// verify the content of BDS
        assertEquals( item_dst.getBDS(), 249);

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

        final CBDS_60_HeadingAndSpeedReport item_src = new CBDS_60_HeadingAndSpeedReport();
        this.setFRN(10);
        // link the uap to the item
        item_src.setUAPFRN(this, 10);
        // set the item
        item_src.setHdgStatus(1 );
        item_src.setHDG(1012 );
        item_src.setIasStat(1 );
        item_src.setIAS(1011 );
        item_src.setMachStatus(1 );
        item_src.setMACH(1010 );
        item_src.setBarStatus(1 );
        item_src.setBAR(497 );
        item_src.setIvvStatus(1 );
        item_src.setIVV(496 );
        item_src.setBDS(239 );

        assertEquals(item_src.isEmpty(), false);
        // verify that the UAP has been changed: bit 10 high (10 startingfrom 0)
        assertEquals(m_uap.to_string(), "00000001 00100000");

        // Copy
        CBDS_60_HeadingAndSpeedReport item_dst = new CBDS_60_HeadingAndSpeedReport(item_src);

        // verify the content of HdgStatus
        assertEquals( item_dst.getHdgStatus(), 1);
// verify the content of HDG
        assertEquals( item_dst.getHDG(), 1012);
// verify the content of IasStat
        assertEquals( item_dst.getIasStat(), 1);
// verify the content of IAS
        assertEquals( item_dst.getIAS(), 1011);
// verify the content of MachStatus
        assertEquals( item_dst.getMachStatus(), 1);
// verify the content of MACH
        assertEquals( item_dst.getMACH(), 1010);
// verify the content of BarStatus
        assertEquals( item_dst.getBarStatus(), 1);
// verify the content of BAR
        assertEquals( item_dst.getBAR(), 497);
// verify the content of IvvStatus
        assertEquals( item_dst.getIvvStatus(), 1);
// verify the content of IVV
        assertEquals( item_dst.getIVV(), 496);
// verify the content of BDS
        assertEquals( item_dst.getBDS(), 239);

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
        assertFalse(CBDS_60_HeadingAndSpeedReport.mandatory());
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("unserialize methods II")
    public void unserializeTestII() {
        // TEST 8
        // Verify that the item can be correctly deserialized
        final CBDS_60_HeadingAndSpeedReport item = new CBDS_60_HeadingAndSpeedReport();

        // TEST 8
        byte[] src0 = utils.hexString2ByteArray( "00 00 00 00 00 00 00 00" );
        AtxjArrayInputStream atxjStream0 = new AtxjArrayInputStream( src0 );
        int start_position0 = src0.length;
// unserialize the item
        item.unserialize( atxjStream0 );
// verify that all the input string has been read
        assertEquals( start_position0, atxjStream0.count() );
// verify the content of HdgStatus
        assertEquals( item.getHdgStatus(), 0 );
// verify the content of HDG
        assertEquals( item.getHDG(), 0 );
// verify the content of IasStat
        assertEquals( item.getIasStat(), 0 );
// verify the content of IAS
        assertEquals( item.getIAS(), 0 );
// verify the content of MachStatus
        assertEquals( item.getMachStatus(), 0 );
// verify the content of MACH
        assertEquals( item.getMACH(), 0 );
// verify the content of BarStatus
        assertEquals( item.getBarStatus(), 0 );
// verify the content of BAR
        assertEquals( item.getBAR(), 0 );
// verify the content of IvvStatus
        assertEquals( item.getIvvStatus(), 0 );
// verify the content of IVV
        assertEquals( item.getIVV(), 0 );
// verify the content of BDS
        assertEquals( item.getBDS(), 0 );

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream0 ), -1 );
// clean up
        item.clear();

        byte[] src1 = utils.hexString2ByteArray( "bf ff ff ff ef fd ff ff" );
        AtxjArrayInputStream atxjStream1 = new AtxjArrayInputStream( src1 );
        int start_position1 = src1.length;
// unserialize the item
        item.unserialize( atxjStream1 );
// verify that all the input string has been read
        assertEquals( start_position1, atxjStream1.count() );
// verify the content of HdgStatus
        assertEquals( item.getHdgStatus(), 1);
// verify the content of HDG
        assertEquals( item.getHDG(), 1023);
// verify the content of IasStat
        assertEquals( item.getIasStat(), 1);
// verify the content of IAS
        assertEquals( item.getIAS(), 1023);
// verify the content of MachStatus
        assertEquals( item.getMachStatus(), 1);
// verify the content of MACH
        assertEquals( item.getMACH(), 1023);
// verify the content of BarStatus
        assertEquals( item.getBarStatus(), 1);
// verify the content of BAR
        assertEquals( item.getBAR(), 511);
// verify the content of IvvStatus
        assertEquals( item.getIvvStatus(), 1);
// verify the content of IVV
        assertEquals( item.getIVV(), 511);
// verify the content of BDS
        assertEquals( item.getBDS(), 255);

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream1 ), -1 );
// clean up
        item.clear();

    }
}