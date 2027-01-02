
// TYPE: Fixed

package atxj.CBDSVer1_0;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import atxj.categories.CBDSVer1_0.CBDS_50_TrackAndTurnReport;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.Uap;
import atxj.common.FixedDataItem;
import atxj.utils.utils;

public class tstCBDS_50_TrackAndTurnReport extends FixedDataItem<CBDS_50_TrackAndTurnReport> {

    protected Uap m_uap = new Uap(32);

    protected byte[] m_string;
    protected byte[] m_zeroed_string;

    // You can remove any or all of the following functions if their bodies would
    // be empty.

    public tstCBDS_50_TrackAndTurnReport() {
        super(CBDS_50_TrackAndTurnReport.SIZE);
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
        final CBDS_50_TrackAndTurnReport item = new CBDS_50_TrackAndTurnReport();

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
        final CBDS_50_TrackAndTurnReport item = new CBDS_50_TrackAndTurnReport();
        this.setFRN(5);
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);

        // Test for RaStatus
// test for minimum value
        item.setRaStatus(0);
        assertEquals( item.getRaStatus(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTtaStatus(), 0 );
        assertEquals( item.getTTA(), 0 );
        assertEquals( item.getGsStatus(), 0 );
        assertEquals( item.getGS(), 0 );
        assertEquals( item.getTarStatus(), 0 );
        assertEquals( item.getTAR(), 0 );
        assertEquals( item.getTasStatus(), 0 );
        assertEquals( item.getTAS(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setRaStatus(1);
        assertEquals( item.getRaStatus(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTtaStatus(), 0 );
        assertEquals( item.getTTA(), 0 );
        assertEquals( item.getGsStatus(), 0 );
        assertEquals( item.getGS(), 0 );
        assertEquals( item.getTarStatus(), 0 );
        assertEquals( item.getTAR(), 0 );
        assertEquals( item.getTasStatus(), 0 );
        assertEquals( item.getTAS(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for RaStatus

// Test for RA
// test for minimum value
        item.setRA(-512);
        assertEquals( item.getRA(), -512 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRaStatus(), 0 );
        assertEquals( item.getTtaStatus(), 0 );
        assertEquals( item.getTTA(), 0 );
        assertEquals( item.getGsStatus(), 0 );
        assertEquals( item.getGS(), 0 );
        assertEquals( item.getTarStatus(), 0 );
        assertEquals( item.getTAR(), 0 );
        assertEquals( item.getTasStatus(), 0 );
        assertEquals( item.getTAS(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setRA(511);
        assertEquals( item.getRA(), 511 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRaStatus(), 0 );
        assertEquals( item.getTtaStatus(), 0 );
        assertEquals( item.getTTA(), 0 );
        assertEquals( item.getGsStatus(), 0 );
        assertEquals( item.getGS(), 0 );
        assertEquals( item.getTarStatus(), 0 );
        assertEquals( item.getTAR(), 0 );
        assertEquals( item.getTasStatus(), 0 );
        assertEquals( item.getTAS(), 0 );
        assertEquals( item.getBDS(), 0 );

// test for zero value
        item.setRA(0);
        assertEquals( item.getRA(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRaStatus(), 0 );
        assertEquals( item.getTtaStatus(), 0 );
        assertEquals( item.getTTA(), 0 );
        assertEquals( item.getGsStatus(), 0 );
        assertEquals( item.getGS(), 0 );
        assertEquals( item.getTarStatus(), 0 );
        assertEquals( item.getTAR(), 0 );
        assertEquals( item.getTasStatus(), 0 );
        assertEquals( item.getTAS(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for RA

// Test for TtaStatus
// test for minimum value
        item.setTtaStatus(0);
        assertEquals( item.getTtaStatus(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRaStatus(), 0 );
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTTA(), 0 );
        assertEquals( item.getGsStatus(), 0 );
        assertEquals( item.getGS(), 0 );
        assertEquals( item.getTarStatus(), 0 );
        assertEquals( item.getTAR(), 0 );
        assertEquals( item.getTasStatus(), 0 );
        assertEquals( item.getTAS(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setTtaStatus(1);
        assertEquals( item.getTtaStatus(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRaStatus(), 0 );
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTTA(), 0 );
        assertEquals( item.getGsStatus(), 0 );
        assertEquals( item.getGS(), 0 );
        assertEquals( item.getTarStatus(), 0 );
        assertEquals( item.getTAR(), 0 );
        assertEquals( item.getTasStatus(), 0 );
        assertEquals( item.getTAS(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for TtaStatus

// Test for TTA
// test for minimum value
        item.setTTA(-1024);
        assertEquals( item.getTTA(), -1024 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRaStatus(), 0 );
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTtaStatus(), 0 );
        assertEquals( item.getGsStatus(), 0 );
        assertEquals( item.getGS(), 0 );
        assertEquals( item.getTarStatus(), 0 );
        assertEquals( item.getTAR(), 0 );
        assertEquals( item.getTasStatus(), 0 );
        assertEquals( item.getTAS(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setTTA(1023);
        assertEquals( item.getTTA(), 1023 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRaStatus(), 0 );
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTtaStatus(), 0 );
        assertEquals( item.getGsStatus(), 0 );
        assertEquals( item.getGS(), 0 );
        assertEquals( item.getTarStatus(), 0 );
        assertEquals( item.getTAR(), 0 );
        assertEquals( item.getTasStatus(), 0 );
        assertEquals( item.getTAS(), 0 );
        assertEquals( item.getBDS(), 0 );

// test for zero value
        item.setTTA(0);
        assertEquals( item.getTTA(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRaStatus(), 0 );
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTtaStatus(), 0 );
        assertEquals( item.getGsStatus(), 0 );
        assertEquals( item.getGS(), 0 );
        assertEquals( item.getTarStatus(), 0 );
        assertEquals( item.getTAR(), 0 );
        assertEquals( item.getTasStatus(), 0 );
        assertEquals( item.getTAS(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for TTA

// Test for GsStatus
// test for minimum value
        item.setGsStatus(0);
        assertEquals( item.getGsStatus(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRaStatus(), 0 );
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTtaStatus(), 0 );
        assertEquals( item.getTTA(), 0 );
        assertEquals( item.getGS(), 0 );
        assertEquals( item.getTarStatus(), 0 );
        assertEquals( item.getTAR(), 0 );
        assertEquals( item.getTasStatus(), 0 );
        assertEquals( item.getTAS(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setGsStatus(1);
        assertEquals( item.getGsStatus(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRaStatus(), 0 );
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTtaStatus(), 0 );
        assertEquals( item.getTTA(), 0 );
        assertEquals( item.getGS(), 0 );
        assertEquals( item.getTarStatus(), 0 );
        assertEquals( item.getTAR(), 0 );
        assertEquals( item.getTasStatus(), 0 );
        assertEquals( item.getTAS(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for GsStatus

// Test for GS
// test for minimum value
        item.setGS(0);
        assertEquals( item.getGS(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRaStatus(), 0 );
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTtaStatus(), 0 );
        assertEquals( item.getTTA(), 0 );
        assertEquals( item.getGsStatus(), 0 );
        assertEquals( item.getTarStatus(), 0 );
        assertEquals( item.getTAR(), 0 );
        assertEquals( item.getTasStatus(), 0 );
        assertEquals( item.getTAS(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setGS(1023);
        assertEquals( item.getGS(), 1023 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRaStatus(), 0 );
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTtaStatus(), 0 );
        assertEquals( item.getTTA(), 0 );
        assertEquals( item.getGsStatus(), 0 );
        assertEquals( item.getTarStatus(), 0 );
        assertEquals( item.getTAR(), 0 );
        assertEquals( item.getTasStatus(), 0 );
        assertEquals( item.getTAS(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for GS

// Test for TarStatus
// test for minimum value
        item.setTarStatus(0);
        assertEquals( item.getTarStatus(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRaStatus(), 0 );
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTtaStatus(), 0 );
        assertEquals( item.getTTA(), 0 );
        assertEquals( item.getGsStatus(), 0 );
        assertEquals( item.getGS(), 0 );
        assertEquals( item.getTAR(), 0 );
        assertEquals( item.getTasStatus(), 0 );
        assertEquals( item.getTAS(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setTarStatus(1);
        assertEquals( item.getTarStatus(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRaStatus(), 0 );
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTtaStatus(), 0 );
        assertEquals( item.getTTA(), 0 );
        assertEquals( item.getGsStatus(), 0 );
        assertEquals( item.getGS(), 0 );
        assertEquals( item.getTAR(), 0 );
        assertEquals( item.getTasStatus(), 0 );
        assertEquals( item.getTAS(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for TarStatus

// Test for TAR
// test for minimum value
        item.setTAR(-512);
        assertEquals( item.getTAR(), -512 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRaStatus(), 0 );
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTtaStatus(), 0 );
        assertEquals( item.getTTA(), 0 );
        assertEquals( item.getGsStatus(), 0 );
        assertEquals( item.getGS(), 0 );
        assertEquals( item.getTarStatus(), 0 );
        assertEquals( item.getTasStatus(), 0 );
        assertEquals( item.getTAS(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setTAR(511);
        assertEquals( item.getTAR(), 511 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRaStatus(), 0 );
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTtaStatus(), 0 );
        assertEquals( item.getTTA(), 0 );
        assertEquals( item.getGsStatus(), 0 );
        assertEquals( item.getGS(), 0 );
        assertEquals( item.getTarStatus(), 0 );
        assertEquals( item.getTasStatus(), 0 );
        assertEquals( item.getTAS(), 0 );
        assertEquals( item.getBDS(), 0 );

// test for zero value
        item.setTAR(0);
        assertEquals( item.getTAR(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRaStatus(), 0 );
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTtaStatus(), 0 );
        assertEquals( item.getTTA(), 0 );
        assertEquals( item.getGsStatus(), 0 );
        assertEquals( item.getGS(), 0 );
        assertEquals( item.getTarStatus(), 0 );
        assertEquals( item.getTasStatus(), 0 );
        assertEquals( item.getTAS(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for TAR

// Test for TasStatus
// test for minimum value
        item.setTasStatus(0);
        assertEquals( item.getTasStatus(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRaStatus(), 0 );
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTtaStatus(), 0 );
        assertEquals( item.getTTA(), 0 );
        assertEquals( item.getGsStatus(), 0 );
        assertEquals( item.getGS(), 0 );
        assertEquals( item.getTarStatus(), 0 );
        assertEquals( item.getTAR(), 0 );
        assertEquals( item.getTAS(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setTasStatus(1);
        assertEquals( item.getTasStatus(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRaStatus(), 0 );
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTtaStatus(), 0 );
        assertEquals( item.getTTA(), 0 );
        assertEquals( item.getGsStatus(), 0 );
        assertEquals( item.getGS(), 0 );
        assertEquals( item.getTarStatus(), 0 );
        assertEquals( item.getTAR(), 0 );
        assertEquals( item.getTAS(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for TasStatus

// Test for TAS
// test for minimum value
        item.setTAS(-512);
        assertEquals( item.getTAS(), -512 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRaStatus(), 0 );
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTtaStatus(), 0 );
        assertEquals( item.getTTA(), 0 );
        assertEquals( item.getGsStatus(), 0 );
        assertEquals( item.getGS(), 0 );
        assertEquals( item.getTarStatus(), 0 );
        assertEquals( item.getTAR(), 0 );
        assertEquals( item.getTasStatus(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setTAS(511);
        assertEquals( item.getTAS(), 511 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRaStatus(), 0 );
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTtaStatus(), 0 );
        assertEquals( item.getTTA(), 0 );
        assertEquals( item.getGsStatus(), 0 );
        assertEquals( item.getGS(), 0 );
        assertEquals( item.getTarStatus(), 0 );
        assertEquals( item.getTAR(), 0 );
        assertEquals( item.getTasStatus(), 0 );
        assertEquals( item.getBDS(), 0 );

// test for zero value
        item.setTAS(0);
        assertEquals( item.getTAS(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRaStatus(), 0 );
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTtaStatus(), 0 );
        assertEquals( item.getTTA(), 0 );
        assertEquals( item.getGsStatus(), 0 );
        assertEquals( item.getGS(), 0 );
        assertEquals( item.getTarStatus(), 0 );
        assertEquals( item.getTAR(), 0 );
        assertEquals( item.getTasStatus(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for TAS

// Test for BDS
// test for minimum value
        item.setBDS(0);
        assertEquals( item.getBDS(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRaStatus(), 0 );
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTtaStatus(), 0 );
        assertEquals( item.getTTA(), 0 );
        assertEquals( item.getGsStatus(), 0 );
        assertEquals( item.getGS(), 0 );
        assertEquals( item.getTarStatus(), 0 );
        assertEquals( item.getTAR(), 0 );
        assertEquals( item.getTasStatus(), 0 );
        assertEquals( item.getTAS(), 0 );
// test for maximum value
        item.setBDS(255);
        assertEquals( item.getBDS(), 255 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getRaStatus(), 0 );
        assertEquals( item.getRA(), 0 );
        assertEquals( item.getTtaStatus(), 0 );
        assertEquals( item.getTTA(), 0 );
        assertEquals( item.getGsStatus(), 0 );
        assertEquals( item.getGS(), 0 );
        assertEquals( item.getTarStatus(), 0 );
        assertEquals( item.getTAR(), 0 );
        assertEquals( item.getTasStatus(), 0 );
        assertEquals( item.getTAS(), 0 );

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
        final CBDS_50_TrackAndTurnReport item = new CBDS_50_TrackAndTurnReport();
        // Link the item to the UAP
        item.setUAPFRN(this, 5);
        // Verify that the item is empty
        assertEquals(item.isEmpty(), true);
        // Verify that uap is empty
        assertTrue(m_uap.to_string().isEmpty());

        // Test for RaStatus
// test for maximum value
        item.setRaStatus(1);
        assertEquals( item.getRaStatus(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for RaStatus

// Test for RA
// test for maximum value
        item.setRA(511);
        assertEquals( item.getRA(), 511 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for RA

// Test for TtaStatus
// test for maximum value
        item.setTtaStatus(1);
        assertEquals( item.getTtaStatus(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TtaStatus

// Test for TTA
// test for maximum value
        item.setTTA(1023);
        assertEquals( item.getTTA(), 1023 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TTA

// Test for GsStatus
// test for maximum value
        item.setGsStatus(1);
        assertEquals( item.getGsStatus(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for GsStatus

// Test for GS
// test for maximum value
        item.setGS(1023);
        assertEquals( item.getGS(), 1023 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for GS

// Test for TarStatus
// test for maximum value
        item.setTarStatus(1);
        assertEquals( item.getTarStatus(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TarStatus

// Test for TAR
// test for maximum value
        item.setTAR(511);
        assertEquals( item.getTAR(), 511 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TAR

// Test for TasStatus
// test for maximum value
        item.setTasStatus(1);
        assertEquals( item.getTasStatus(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TasStatus

// Test for TAS
// test for maximum value
        item.setTAS(511);
        assertEquals( item.getTAS(), 511 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TAS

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
        final CBDS_50_TrackAndTurnReport item = new CBDS_50_TrackAndTurnReport();
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);
        assertEquals(m_uap.isEmpty(), true);

        AtxjArrayOutputStream serial = new AtxjArrayOutputStream(1000);

// serialize returns an empty string for an empty item
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "" );

// Test for RaStatus
// test for maximum value
        item.setRaStatus(1);
        assertEquals( item.getRaStatus(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "80 00 00 00 00 00 00 00" );
        item.clear();
// End test for RaStatus

// Test for RA
// test for maximum value
        item.setRA(511);
        assertEquals( item.getRA(), 511 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "3f e0 00 00 00 00 00 00" );
        item.clear();
// End test for RA

// Test for TtaStatus
// test for maximum value
        item.setTtaStatus(1);
        assertEquals( item.getTtaStatus(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 10 00 00 00 00 00 00" );
        item.clear();
// End test for TtaStatus

// Test for TTA
// test for maximum value
        item.setTTA(1023);
        assertEquals( item.getTTA(), 1023 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 07 fe 00 00 00 00 00" );
        item.clear();
// End test for TTA

// Test for GsStatus
// test for maximum value
        item.setGsStatus(1);
        assertEquals( item.getGsStatus(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 01 00 00 00 00 00" );
        item.clear();
// End test for GsStatus

// Test for GS
// test for maximum value
        item.setGS(1023);
        assertEquals( item.getGS(), 1023 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 ff c0 00 00 00" );
        item.clear();
// End test for GS

// Test for TarStatus
// test for maximum value
        item.setTarStatus(1);
        assertEquals( item.getTarStatus(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 20 00 00 00" );
        item.clear();
// End test for TarStatus

// Test for TAR
// test for maximum value
        item.setTAR(511);
        assertEquals( item.getTAR(), 511 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 0f f8 00 00" );
        item.clear();
// End test for TAR

// Test for TasStatus
// test for maximum value
        item.setTasStatus(1);
        assertEquals( item.getTasStatus(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 00 04 00 00" );
        item.clear();
// End test for TasStatus

// Test for TAS
// test for maximum value
        item.setTAS(511);
        assertEquals( item.getTAS(), 511 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 00 01 ff 00" );
        item.clear();
// End test for TAS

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
        final CBDS_50_TrackAndTurnReport item = new CBDS_50_TrackAndTurnReport();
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
// verify the content of RaStatus
        assertEquals( item.getRaStatus(), 0 );
// verify the content of RA
        assertEquals( item.getRA(), 0 );
// verify the content of TtaStatus
        assertEquals( item.getTtaStatus(), 0 );
// verify the content of TTA
        assertEquals( item.getTTA(), 0 );
// verify the content of GsStatus
        assertEquals( item.getGsStatus(), 0 );
// verify the content of GS
        assertEquals( item.getGS(), 0 );
// verify the content of TarStatus
        assertEquals( item.getTarStatus(), 0 );
// verify the content of TAR
        assertEquals( item.getTAR(), 0 );
// verify the content of TasStatus
        assertEquals( item.getTasStatus(), 0 );
// verify the content of TAS
        assertEquals( item.getTAS(), 0 );
// verify the content of BDS
        assertEquals( item.getBDS(), 0 );
// verify that UAP has been set
        assertEquals( m_uap.isEmpty(), false );

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream0 ), -1 );
// clean up
        item.clear();

        byte[] src1 = utils.hexString2ByteArray( "bf f7 ff ff ef fd ff ff" );
        AtxjArrayInputStream atxjStream1 = new AtxjArrayInputStream( src1 );
        int start_position1 = src1.length;
        this.setFRN( 5 );
// unserialize the item
        item.unserialize( atxjStream1 );
// verify that all the input string has been read
        assertEquals( start_position1, atxjStream1.count() );
// verify the content of RaStatus
        assertEquals( item.getRaStatus(), 1);
// verify the content of RA
        assertEquals( item.getRA(), 511);
// verify the content of TtaStatus
        assertEquals( item.getTtaStatus(), 1);
// verify the content of TTA
        assertEquals( item.getTTA(), 1023);
// verify the content of GsStatus
        assertEquals( item.getGsStatus(), 1);
// verify the content of GS
        assertEquals( item.getGS(), 1023);
// verify the content of TarStatus
        assertEquals( item.getTarStatus(), 1);
// verify the content of TAR
        assertEquals( item.getTAR(), 511);
// verify the content of TasStatus
        assertEquals( item.getTasStatus(), 1);
// verify the content of TAS
        assertEquals( item.getTAS(), 511);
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

        final CBDS_50_TrackAndTurnReport item_src = new CBDS_50_TrackAndTurnReport();
        this.setFRN(17);
        // link the uap to the item
        item_src.setUAPFRN(this, 17);

        // set the item
        item_src.setRaStatus(1 );
        item_src.setRA(510 );
        item_src.setTtaStatus(1 );
        item_src.setTTA(1021 );
        item_src.setGsStatus(1 );
        item_src.setGS(1020 );
        item_src.setTarStatus(1 );
        item_src.setTAR(507 );
        item_src.setTasStatus(1 );
        item_src.setTAS(506 );
        item_src.setBDS(249 );

        assertEquals(item_src.isEmpty(), false);

        // verify that the UAP is changed: bit 17 high (17 starting from 0)
        String str = m_uap.to_string();
        assertEquals(str, "00000001 00000001 01000000");

        // destination item
        final CBDS_50_TrackAndTurnReport item_dst = new CBDS_50_TrackAndTurnReport();
        assertEquals(item_dst.isEmpty(), true);

        // assignment
        item_dst.set(item_src);

        // verify the correctness of the assignment
        // verify the content of RaStatus
        assertEquals( item_dst.getRaStatus(), 1);
// verify the content of RA
        assertEquals( item_dst.getRA(), 510);
// verify the content of TtaStatus
        assertEquals( item_dst.getTtaStatus(), 1);
// verify the content of TTA
        assertEquals( item_dst.getTTA(), 1021);
// verify the content of GsStatus
        assertEquals( item_dst.getGsStatus(), 1);
// verify the content of GS
        assertEquals( item_dst.getGS(), 1020);
// verify the content of TarStatus
        assertEquals( item_dst.getTarStatus(), 1);
// verify the content of TAR
        assertEquals( item_dst.getTAR(), 507);
// verify the content of TasStatus
        assertEquals( item_dst.getTasStatus(), 1);
// verify the content of TAS
        assertEquals( item_dst.getTAS(), 506);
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

        final CBDS_50_TrackAndTurnReport item_src = new CBDS_50_TrackAndTurnReport();
        this.setFRN(10);
        // link the uap to the item
        item_src.setUAPFRN(this, 10);
        // set the item
        item_src.setRaStatus(1 );
        item_src.setRA(500 );
        item_src.setTtaStatus(1 );
        item_src.setTTA(1011 );
        item_src.setGsStatus(1 );
        item_src.setGS(1010 );
        item_src.setTarStatus(1 );
        item_src.setTAR(497 );
        item_src.setTasStatus(1 );
        item_src.setTAS(496 );
        item_src.setBDS(239 );

        assertEquals(item_src.isEmpty(), false);
        // verify that the UAP has been changed: bit 10 high (10 startingfrom 0)
        assertEquals(m_uap.to_string(), "00000001 00100000");

        // Copy
        CBDS_50_TrackAndTurnReport item_dst = new CBDS_50_TrackAndTurnReport(item_src);

        // verify the content of RaStatus
        assertEquals( item_dst.getRaStatus(), 1);
// verify the content of RA
        assertEquals( item_dst.getRA(), 500);
// verify the content of TtaStatus
        assertEquals( item_dst.getTtaStatus(), 1);
// verify the content of TTA
        assertEquals( item_dst.getTTA(), 1011);
// verify the content of GsStatus
        assertEquals( item_dst.getGsStatus(), 1);
// verify the content of GS
        assertEquals( item_dst.getGS(), 1010);
// verify the content of TarStatus
        assertEquals( item_dst.getTarStatus(), 1);
// verify the content of TAR
        assertEquals( item_dst.getTAR(), 497);
// verify the content of TasStatus
        assertEquals( item_dst.getTasStatus(), 1);
// verify the content of TAS
        assertEquals( item_dst.getTAS(), 496);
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
        assertFalse(CBDS_50_TrackAndTurnReport.mandatory());
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("unserialize methods II")
    public void unserializeTestII() {
        // TEST 8
        // Verify that the item can be correctly deserialized
        final CBDS_50_TrackAndTurnReport item = new CBDS_50_TrackAndTurnReport();

        // TEST 8
        byte[] src0 = utils.hexString2ByteArray( "00 00 00 00 00 00 00 00" );
        AtxjArrayInputStream atxjStream0 = new AtxjArrayInputStream( src0 );
        int start_position0 = src0.length;
// unserialize the item
        item.unserialize( atxjStream0 );
// verify that all the input string has been read
        assertEquals( start_position0, atxjStream0.count() );
// verify the content of RaStatus
        assertEquals( item.getRaStatus(), 0 );
// verify the content of RA
        assertEquals( item.getRA(), 0 );
// verify the content of TtaStatus
        assertEquals( item.getTtaStatus(), 0 );
// verify the content of TTA
        assertEquals( item.getTTA(), 0 );
// verify the content of GsStatus
        assertEquals( item.getGsStatus(), 0 );
// verify the content of GS
        assertEquals( item.getGS(), 0 );
// verify the content of TarStatus
        assertEquals( item.getTarStatus(), 0 );
// verify the content of TAR
        assertEquals( item.getTAR(), 0 );
// verify the content of TasStatus
        assertEquals( item.getTasStatus(), 0 );
// verify the content of TAS
        assertEquals( item.getTAS(), 0 );
// verify the content of BDS
        assertEquals( item.getBDS(), 0 );

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream0 ), -1 );
// clean up
        item.clear();

        byte[] src1 = utils.hexString2ByteArray( "bf f7 ff ff ef fd ff ff" );
        AtxjArrayInputStream atxjStream1 = new AtxjArrayInputStream( src1 );
        int start_position1 = src1.length;
// unserialize the item
        item.unserialize( atxjStream1 );
// verify that all the input string has been read
        assertEquals( start_position1, atxjStream1.count() );
// verify the content of RaStatus
        assertEquals( item.getRaStatus(), 1);
// verify the content of RA
        assertEquals( item.getRA(), 511);
// verify the content of TtaStatus
        assertEquals( item.getTtaStatus(), 1);
// verify the content of TTA
        assertEquals( item.getTTA(), 1023);
// verify the content of GsStatus
        assertEquals( item.getGsStatus(), 1);
// verify the content of GS
        assertEquals( item.getGS(), 1023);
// verify the content of TarStatus
        assertEquals( item.getTarStatus(), 1);
// verify the content of TAR
        assertEquals( item.getTAR(), 511);
// verify the content of TasStatus
        assertEquals( item.getTasStatus(), 1);
// verify the content of TAS
        assertEquals( item.getTAS(), 511);
// verify the content of BDS
        assertEquals( item.getBDS(), 255);

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream1 ), -1 );
// clean up
        item.clear();

    }
}