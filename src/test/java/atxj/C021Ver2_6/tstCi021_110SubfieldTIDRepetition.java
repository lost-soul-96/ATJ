
// TYPE: Fixed

package atxj.C021Ver2_6;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import atxj.categories.C021Ver2_6.Ci021_110SubfieldTIDRepetition;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.Uap;
import atxj.common.FixedDataItem;
import atxj.utils.utils;

public class tstCi021_110SubfieldTIDRepetition extends FixedDataItem<Ci021_110SubfieldTIDRepetition> {

    protected Uap m_uap = new Uap(32);

    protected byte[] m_string;
    protected byte[] m_zeroed_string;

    // You can remove any or all of the following functions if their bodies would
    // be empty.

    public tstCi021_110SubfieldTIDRepetition() {
        super(Ci021_110SubfieldTIDRepetition.SIZE);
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
        final Ci021_110SubfieldTIDRepetition item = new Ci021_110SubfieldTIDRepetition();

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
        final Ci021_110SubfieldTIDRepetition item = new Ci021_110SubfieldTIDRepetition();
        this.setFRN(5);
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);

        // Test for TCA
// test for minimum value
        item.setTCA(0);
        assertEquals( item.getTCA(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getNC(), 0 );
        assertEquals( item.getTcpN(), 0 );
        assertEquals( item.getAlt(), 0 );
        assertEquals( item.getLat(), 0 );
        assertEquals( item.getLon(), 0 );
        assertEquals( item.getPType(), 0 );
        assertEquals( item.getTD(), 0 );
        assertEquals( item.getTRA(), 0 );
        assertEquals( item.getTOA(), 0 );
        assertEquals( item.getTOV(), 0 );
        assertEquals( item.getTTR(), 0 );
// test for maximum value
        item.setTCA(1);
        assertEquals( item.getTCA(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getNC(), 0 );
        assertEquals( item.getTcpN(), 0 );
        assertEquals( item.getAlt(), 0 );
        assertEquals( item.getLat(), 0 );
        assertEquals( item.getLon(), 0 );
        assertEquals( item.getPType(), 0 );
        assertEquals( item.getTD(), 0 );
        assertEquals( item.getTRA(), 0 );
        assertEquals( item.getTOA(), 0 );
        assertEquals( item.getTOV(), 0 );
        assertEquals( item.getTTR(), 0 );

        item.clear();
// End test for TCA

// Test for NC
// test for minimum value
        item.setNC(0);
        assertEquals( item.getNC(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTCA(), 0 );
        assertEquals( item.getTcpN(), 0 );
        assertEquals( item.getAlt(), 0 );
        assertEquals( item.getLat(), 0 );
        assertEquals( item.getLon(), 0 );
        assertEquals( item.getPType(), 0 );
        assertEquals( item.getTD(), 0 );
        assertEquals( item.getTRA(), 0 );
        assertEquals( item.getTOA(), 0 );
        assertEquals( item.getTOV(), 0 );
        assertEquals( item.getTTR(), 0 );
// test for maximum value
        item.setNC(1);
        assertEquals( item.getNC(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTCA(), 0 );
        assertEquals( item.getTcpN(), 0 );
        assertEquals( item.getAlt(), 0 );
        assertEquals( item.getLat(), 0 );
        assertEquals( item.getLon(), 0 );
        assertEquals( item.getPType(), 0 );
        assertEquals( item.getTD(), 0 );
        assertEquals( item.getTRA(), 0 );
        assertEquals( item.getTOA(), 0 );
        assertEquals( item.getTOV(), 0 );
        assertEquals( item.getTTR(), 0 );

        item.clear();
// End test for NC

// Test for TcpN
// test for minimum value
        item.setTcpN(0);
        assertEquals( item.getTcpN(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTCA(), 0 );
        assertEquals( item.getNC(), 0 );
        assertEquals( item.getAlt(), 0 );
        assertEquals( item.getLat(), 0 );
        assertEquals( item.getLon(), 0 );
        assertEquals( item.getPType(), 0 );
        assertEquals( item.getTD(), 0 );
        assertEquals( item.getTRA(), 0 );
        assertEquals( item.getTOA(), 0 );
        assertEquals( item.getTOV(), 0 );
        assertEquals( item.getTTR(), 0 );
// test for maximum value
        item.setTcpN(63);
        assertEquals( item.getTcpN(), 63 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTCA(), 0 );
        assertEquals( item.getNC(), 0 );
        assertEquals( item.getAlt(), 0 );
        assertEquals( item.getLat(), 0 );
        assertEquals( item.getLon(), 0 );
        assertEquals( item.getPType(), 0 );
        assertEquals( item.getTD(), 0 );
        assertEquals( item.getTRA(), 0 );
        assertEquals( item.getTOA(), 0 );
        assertEquals( item.getTOV(), 0 );
        assertEquals( item.getTTR(), 0 );

        item.clear();
// End test for TcpN

// Test for Alt
// test for minimum value
        item.setAlt(-32768);
        assertEquals( item.getAlt(), -32768 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTCA(), 0 );
        assertEquals( item.getNC(), 0 );
        assertEquals( item.getTcpN(), 0 );
        assertEquals( item.getLat(), 0 );
        assertEquals( item.getLon(), 0 );
        assertEquals( item.getPType(), 0 );
        assertEquals( item.getTD(), 0 );
        assertEquals( item.getTRA(), 0 );
        assertEquals( item.getTOA(), 0 );
        assertEquals( item.getTOV(), 0 );
        assertEquals( item.getTTR(), 0 );
// test for maximum value
        item.setAlt(32767);
        assertEquals( item.getAlt(), 32767 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTCA(), 0 );
        assertEquals( item.getNC(), 0 );
        assertEquals( item.getTcpN(), 0 );
        assertEquals( item.getLat(), 0 );
        assertEquals( item.getLon(), 0 );
        assertEquals( item.getPType(), 0 );
        assertEquals( item.getTD(), 0 );
        assertEquals( item.getTRA(), 0 );
        assertEquals( item.getTOA(), 0 );
        assertEquals( item.getTOV(), 0 );
        assertEquals( item.getTTR(), 0 );

// test for zero value
        item.setAlt(0);
        assertEquals( item.getAlt(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTCA(), 0 );
        assertEquals( item.getNC(), 0 );
        assertEquals( item.getTcpN(), 0 );
        assertEquals( item.getLat(), 0 );
        assertEquals( item.getLon(), 0 );
        assertEquals( item.getPType(), 0 );
        assertEquals( item.getTD(), 0 );
        assertEquals( item.getTRA(), 0 );
        assertEquals( item.getTOA(), 0 );
        assertEquals( item.getTOV(), 0 );
        assertEquals( item.getTTR(), 0 );

        item.clear();
// End test for Alt

// Test for Lat
// test for minimum value
        item.setLat(-8388608);
        assertEquals( item.getLat(), -8388608 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTCA(), 0 );
        assertEquals( item.getNC(), 0 );
        assertEquals( item.getTcpN(), 0 );
        assertEquals( item.getAlt(), 0 );
        assertEquals( item.getLon(), 0 );
        assertEquals( item.getPType(), 0 );
        assertEquals( item.getTD(), 0 );
        assertEquals( item.getTRA(), 0 );
        assertEquals( item.getTOA(), 0 );
        assertEquals( item.getTOV(), 0 );
        assertEquals( item.getTTR(), 0 );
// test for maximum value
        item.setLat(8388607);
        assertEquals( item.getLat(), 8388607 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTCA(), 0 );
        assertEquals( item.getNC(), 0 );
        assertEquals( item.getTcpN(), 0 );
        assertEquals( item.getAlt(), 0 );
        assertEquals( item.getLon(), 0 );
        assertEquals( item.getPType(), 0 );
        assertEquals( item.getTD(), 0 );
        assertEquals( item.getTRA(), 0 );
        assertEquals( item.getTOA(), 0 );
        assertEquals( item.getTOV(), 0 );
        assertEquals( item.getTTR(), 0 );

// test for zero value
        item.setLat(0);
        assertEquals( item.getLat(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTCA(), 0 );
        assertEquals( item.getNC(), 0 );
        assertEquals( item.getTcpN(), 0 );
        assertEquals( item.getAlt(), 0 );
        assertEquals( item.getLon(), 0 );
        assertEquals( item.getPType(), 0 );
        assertEquals( item.getTD(), 0 );
        assertEquals( item.getTRA(), 0 );
        assertEquals( item.getTOA(), 0 );
        assertEquals( item.getTOV(), 0 );
        assertEquals( item.getTTR(), 0 );

        item.clear();
// End test for Lat

// Test for Lon
// test for minimum value
        item.setLon(-8388608);
        assertEquals( item.getLon(), -8388608 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTCA(), 0 );
        assertEquals( item.getNC(), 0 );
        assertEquals( item.getTcpN(), 0 );
        assertEquals( item.getAlt(), 0 );
        assertEquals( item.getLat(), 0 );
        assertEquals( item.getPType(), 0 );
        assertEquals( item.getTD(), 0 );
        assertEquals( item.getTRA(), 0 );
        assertEquals( item.getTOA(), 0 );
        assertEquals( item.getTOV(), 0 );
        assertEquals( item.getTTR(), 0 );
// test for maximum value
        item.setLon(8388607);
        assertEquals( item.getLon(), 8388607 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTCA(), 0 );
        assertEquals( item.getNC(), 0 );
        assertEquals( item.getTcpN(), 0 );
        assertEquals( item.getAlt(), 0 );
        assertEquals( item.getLat(), 0 );
        assertEquals( item.getPType(), 0 );
        assertEquals( item.getTD(), 0 );
        assertEquals( item.getTRA(), 0 );
        assertEquals( item.getTOA(), 0 );
        assertEquals( item.getTOV(), 0 );
        assertEquals( item.getTTR(), 0 );

// test for zero value
        item.setLon(0);
        assertEquals( item.getLon(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTCA(), 0 );
        assertEquals( item.getNC(), 0 );
        assertEquals( item.getTcpN(), 0 );
        assertEquals( item.getAlt(), 0 );
        assertEquals( item.getLat(), 0 );
        assertEquals( item.getPType(), 0 );
        assertEquals( item.getTD(), 0 );
        assertEquals( item.getTRA(), 0 );
        assertEquals( item.getTOA(), 0 );
        assertEquals( item.getTOV(), 0 );
        assertEquals( item.getTTR(), 0 );

        item.clear();
// End test for Lon

// Test for PType
// test for minimum value
        item.setPType(0);
        assertEquals( item.getPType(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTCA(), 0 );
        assertEquals( item.getNC(), 0 );
        assertEquals( item.getTcpN(), 0 );
        assertEquals( item.getAlt(), 0 );
        assertEquals( item.getLat(), 0 );
        assertEquals( item.getLon(), 0 );
        assertEquals( item.getTD(), 0 );
        assertEquals( item.getTRA(), 0 );
        assertEquals( item.getTOA(), 0 );
        assertEquals( item.getTOV(), 0 );
        assertEquals( item.getTTR(), 0 );
// test for maximum value
        item.setPType(15);
        assertEquals( item.getPType(), 15 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTCA(), 0 );
        assertEquals( item.getNC(), 0 );
        assertEquals( item.getTcpN(), 0 );
        assertEquals( item.getAlt(), 0 );
        assertEquals( item.getLat(), 0 );
        assertEquals( item.getLon(), 0 );
        assertEquals( item.getTD(), 0 );
        assertEquals( item.getTRA(), 0 );
        assertEquals( item.getTOA(), 0 );
        assertEquals( item.getTOV(), 0 );
        assertEquals( item.getTTR(), 0 );

        item.clear();
// End test for PType

// Test for TD
// test for minimum value
        item.setTD(0);
        assertEquals( item.getTD(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTCA(), 0 );
        assertEquals( item.getNC(), 0 );
        assertEquals( item.getTcpN(), 0 );
        assertEquals( item.getAlt(), 0 );
        assertEquals( item.getLat(), 0 );
        assertEquals( item.getLon(), 0 );
        assertEquals( item.getPType(), 0 );
        assertEquals( item.getTRA(), 0 );
        assertEquals( item.getTOA(), 0 );
        assertEquals( item.getTOV(), 0 );
        assertEquals( item.getTTR(), 0 );
// test for maximum value
        item.setTD(3);
        assertEquals( item.getTD(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTCA(), 0 );
        assertEquals( item.getNC(), 0 );
        assertEquals( item.getTcpN(), 0 );
        assertEquals( item.getAlt(), 0 );
        assertEquals( item.getLat(), 0 );
        assertEquals( item.getLon(), 0 );
        assertEquals( item.getPType(), 0 );
        assertEquals( item.getTRA(), 0 );
        assertEquals( item.getTOA(), 0 );
        assertEquals( item.getTOV(), 0 );
        assertEquals( item.getTTR(), 0 );

        item.clear();
// End test for TD

// Test for TRA
// test for minimum value
        item.setTRA(0);
        assertEquals( item.getTRA(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTCA(), 0 );
        assertEquals( item.getNC(), 0 );
        assertEquals( item.getTcpN(), 0 );
        assertEquals( item.getAlt(), 0 );
        assertEquals( item.getLat(), 0 );
        assertEquals( item.getLon(), 0 );
        assertEquals( item.getPType(), 0 );
        assertEquals( item.getTD(), 0 );
        assertEquals( item.getTOA(), 0 );
        assertEquals( item.getTOV(), 0 );
        assertEquals( item.getTTR(), 0 );
// test for maximum value
        item.setTRA(1);
        assertEquals( item.getTRA(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTCA(), 0 );
        assertEquals( item.getNC(), 0 );
        assertEquals( item.getTcpN(), 0 );
        assertEquals( item.getAlt(), 0 );
        assertEquals( item.getLat(), 0 );
        assertEquals( item.getLon(), 0 );
        assertEquals( item.getPType(), 0 );
        assertEquals( item.getTD(), 0 );
        assertEquals( item.getTOA(), 0 );
        assertEquals( item.getTOV(), 0 );
        assertEquals( item.getTTR(), 0 );

        item.clear();
// End test for TRA

// Test for TOA
// test for minimum value
        item.setTOA(0);
        assertEquals( item.getTOA(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTCA(), 0 );
        assertEquals( item.getNC(), 0 );
        assertEquals( item.getTcpN(), 0 );
        assertEquals( item.getAlt(), 0 );
        assertEquals( item.getLat(), 0 );
        assertEquals( item.getLon(), 0 );
        assertEquals( item.getPType(), 0 );
        assertEquals( item.getTD(), 0 );
        assertEquals( item.getTRA(), 0 );
        assertEquals( item.getTOV(), 0 );
        assertEquals( item.getTTR(), 0 );
// test for maximum value
        item.setTOA(1);
        assertEquals( item.getTOA(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTCA(), 0 );
        assertEquals( item.getNC(), 0 );
        assertEquals( item.getTcpN(), 0 );
        assertEquals( item.getAlt(), 0 );
        assertEquals( item.getLat(), 0 );
        assertEquals( item.getLon(), 0 );
        assertEquals( item.getPType(), 0 );
        assertEquals( item.getTD(), 0 );
        assertEquals( item.getTRA(), 0 );
        assertEquals( item.getTOV(), 0 );
        assertEquals( item.getTTR(), 0 );

        item.clear();
// End test for TOA

// Test for TOV
// test for minimum value
        item.setTOV(0);
        assertEquals( item.getTOV(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTCA(), 0 );
        assertEquals( item.getNC(), 0 );
        assertEquals( item.getTcpN(), 0 );
        assertEquals( item.getAlt(), 0 );
        assertEquals( item.getLat(), 0 );
        assertEquals( item.getLon(), 0 );
        assertEquals( item.getPType(), 0 );
        assertEquals( item.getTD(), 0 );
        assertEquals( item.getTRA(), 0 );
        assertEquals( item.getTOA(), 0 );
        assertEquals( item.getTTR(), 0 );
// test for maximum value
        item.setTOV(16777215);
        assertEquals( item.getTOV(), 16777215 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTCA(), 0 );
        assertEquals( item.getNC(), 0 );
        assertEquals( item.getTcpN(), 0 );
        assertEquals( item.getAlt(), 0 );
        assertEquals( item.getLat(), 0 );
        assertEquals( item.getLon(), 0 );
        assertEquals( item.getPType(), 0 );
        assertEquals( item.getTD(), 0 );
        assertEquals( item.getTRA(), 0 );
        assertEquals( item.getTOA(), 0 );
        assertEquals( item.getTTR(), 0 );

        item.clear();
// End test for TOV

// Test for TTR
// test for minimum value
        item.setTTR(0);
        assertEquals( item.getTTR(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTCA(), 0 );
        assertEquals( item.getNC(), 0 );
        assertEquals( item.getTcpN(), 0 );
        assertEquals( item.getAlt(), 0 );
        assertEquals( item.getLat(), 0 );
        assertEquals( item.getLon(), 0 );
        assertEquals( item.getPType(), 0 );
        assertEquals( item.getTD(), 0 );
        assertEquals( item.getTRA(), 0 );
        assertEquals( item.getTOA(), 0 );
        assertEquals( item.getTOV(), 0 );
// test for maximum value
        item.setTTR(65535);
        assertEquals( item.getTTR(), 65535 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTCA(), 0 );
        assertEquals( item.getNC(), 0 );
        assertEquals( item.getTcpN(), 0 );
        assertEquals( item.getAlt(), 0 );
        assertEquals( item.getLat(), 0 );
        assertEquals( item.getLon(), 0 );
        assertEquals( item.getPType(), 0 );
        assertEquals( item.getTD(), 0 );
        assertEquals( item.getTRA(), 0 );
        assertEquals( item.getTOA(), 0 );
        assertEquals( item.getTOV(), 0 );

        item.clear();
// End test for TTR

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("uap methods")
    public void uapTest() {
        // TEST 2
        // 1. verify that as setting a single field of the item the UAP is filled in
        // 2. each time the item is cleaned up, the UAP becomes empty
        final Ci021_110SubfieldTIDRepetition item = new Ci021_110SubfieldTIDRepetition();
        // Link the item to the UAP
        item.setUAPFRN(this, 5);
        // Verify that the item is empty
        assertEquals(item.isEmpty(), true);
        // Verify that uap is empty
        assertTrue(m_uap.to_string().isEmpty());

        // Test for TCA
// test for maximum value
        item.setTCA(1);
        assertEquals( item.getTCA(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TCA

// Test for NC
// test for maximum value
        item.setNC(1);
        assertEquals( item.getNC(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for NC

// Test for TcpN
// test for maximum value
        item.setTcpN(63);
        assertEquals( item.getTcpN(), 63 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TcpN

// Test for Alt
// test for maximum value
        item.setAlt(32767);
        assertEquals( item.getAlt(), 32767 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for Alt

// Test for Lat
// test for maximum value
        item.setLat(8388607);
        assertEquals( item.getLat(), 8388607 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for Lat

// Test for Lon
// test for maximum value
        item.setLon(8388607);
        assertEquals( item.getLon(), 8388607 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for Lon

// Test for PType
// test for maximum value
        item.setPType(15);
        assertEquals( item.getPType(), 15 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for PType

// Test for TD
// test for maximum value
        item.setTD(3);
        assertEquals( item.getTD(), 3 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TD

// Test for TRA
// test for maximum value
        item.setTRA(1);
        assertEquals( item.getTRA(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TRA

// Test for TOA
// test for maximum value
        item.setTOA(1);
        assertEquals( item.getTOA(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TOA

// Test for TOV
// test for maximum value
        item.setTOV(16777215);
        assertEquals( item.getTOV(), 16777215 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TOV

// Test for TTR
// test for maximum value
        item.setTTR(65535);
        assertEquals( item.getTTR(), 65535 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TTR

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("serialize methods")
    public void serializeTest() {
        // TEST 3
        final Ci021_110SubfieldTIDRepetition item = new Ci021_110SubfieldTIDRepetition();
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);
        assertEquals(m_uap.isEmpty(), true);

        AtxjArrayOutputStream serial = new AtxjArrayOutputStream(1000);

// serialize returns an empty string for an empty item
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "" );

// Test for TCA
// test for maximum value
        item.setTCA(1);
        assertEquals( item.getTCA(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "80 00 00 00 00 00 00 00 00 00 00 00 00 00 00" );
        item.clear();
// End test for TCA

// Test for NC
// test for maximum value
        item.setNC(1);
        assertEquals( item.getNC(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "40 00 00 00 00 00 00 00 00 00 00 00 00 00 00" );
        item.clear();
// End test for NC

// Test for TcpN
// test for maximum value
        item.setTcpN(63);
        assertEquals( item.getTcpN(), 63 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "3f 00 00 00 00 00 00 00 00 00 00 00 00 00 00" );
        item.clear();
// End test for TcpN

// Test for Alt
// test for maximum value
        item.setAlt(32767);
        assertEquals( item.getAlt(), 32767 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 7f ff 00 00 00 00 00 00 00 00 00 00 00 00" );
        item.clear();
// End test for Alt

// Test for Lat
// test for maximum value
        item.setLat(8388607);
        assertEquals( item.getLat(), 8388607 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 7f ff ff 00 00 00 00 00 00 00 00 00" );
        item.clear();
// End test for Lat

// Test for Lon
// test for maximum value
        item.setLon(8388607);
        assertEquals( item.getLon(), 8388607 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 00 00 7f ff ff 00 00 00 00 00 00" );
        item.clear();
// End test for Lon

// Test for PType
// test for maximum value
        item.setPType(15);
        assertEquals( item.getPType(), 15 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 00 00 00 00 00 f0 00 00 00 00 00" );
        item.clear();
// End test for PType

// Test for TD
// test for maximum value
        item.setTD(3);
        assertEquals( item.getTD(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 00 00 00 00 00 0c 00 00 00 00 00" );
        item.clear();
// End test for TD

// Test for TRA
// test for maximum value
        item.setTRA(1);
        assertEquals( item.getTRA(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 00 00 00 00 00 02 00 00 00 00 00" );
        item.clear();
// End test for TRA

// Test for TOA
// test for maximum value
        item.setTOA(1);
        assertEquals( item.getTOA(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 00 00 00 00 00 01 00 00 00 00 00" );
        item.clear();
// End test for TOA

// Test for TOV
// test for maximum value
        item.setTOV(16777215);
        assertEquals( item.getTOV(), 16777215 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 00 00 00 00 00 00 ff ff ff 00 00" );
        item.clear();
// End test for TOV

// Test for TTR
// test for maximum value
        item.setTTR(65535);
        assertEquals( item.getTTR(), 65535 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 00 00 00 00 00 00 00 00 00 ff ff" );
        item.clear();
// End test for TTR

        // test for serialize overflow
        serial.reset();
        // test for maximum value
        item.setTTR(65535);
        assertEquals( item.getTTR(), 65535 );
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
        final Ci021_110SubfieldTIDRepetition item = new Ci021_110SubfieldTIDRepetition();
        item.setUAPFRN(this, 5);

        // TEST 4
        byte[] src0 = utils.hexString2ByteArray( "00 00 00 00 00 00 00 00 00 00 00 00 00 00 00" );
        AtxjArrayInputStream atxjStream0 = new AtxjArrayInputStream( src0 );
        int start_position0 = src0.length;
        this.setFRN( 5 );
// unserialize the item
        item.unserialize( atxjStream0 );
// verify that all the input string has been read
        assertEquals( start_position0, atxjStream0.count() );
// verify the content of TCA
        assertEquals( item.getTCA(), 0 );
// verify the content of NC
        assertEquals( item.getNC(), 0 );
// verify the content of TcpN
        assertEquals( item.getTcpN(), 0 );
// verify the content of Alt
        assertEquals( item.getAlt(), 0 );
// verify the content of Lat
        assertEquals( item.getLat(), 0 );
// verify the content of Lon
        assertEquals( item.getLon(), 0 );
// verify the content of PType
        assertEquals( item.getPType(), 0 );
// verify the content of TD
        assertEquals( item.getTD(), 0 );
// verify the content of TRA
        assertEquals( item.getTRA(), 0 );
// verify the content of TOA
        assertEquals( item.getTOA(), 0 );
// verify the content of TOV
        assertEquals( item.getTOV(), 0 );
// verify the content of TTR
        assertEquals( item.getTTR(), 0 );
// verify that UAP has been set
        assertEquals( m_uap.isEmpty(), false );

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream0 ), -1 );
// clean up
        item.clear();

        byte[] src1 = utils.hexString2ByteArray( "ff 7f ff 7f ff ff 7f ff ff ff ff ff ff ff ff" );
        AtxjArrayInputStream atxjStream1 = new AtxjArrayInputStream( src1 );
        int start_position1 = src1.length;
        this.setFRN( 5 );
// unserialize the item
        item.unserialize( atxjStream1 );
// verify that all the input string has been read
        assertEquals( start_position1, atxjStream1.count() );
// verify the content of TCA
        assertEquals( item.getTCA(), 1);
// verify the content of NC
        assertEquals( item.getNC(), 1);
// verify the content of TcpN
        assertEquals( item.getTcpN(), 63);
// verify the content of Alt
        assertEquals( item.getAlt(), 32767);
// verify the content of Lat
        assertEquals( item.getLat(), 8388607);
// verify the content of Lon
        assertEquals( item.getLon(), 8388607);
// verify the content of PType
        assertEquals( item.getPType(), 15);
// verify the content of TD
        assertEquals( item.getTD(), 3);
// verify the content of TRA
        assertEquals( item.getTRA(), 1);
// verify the content of TOA
        assertEquals( item.getTOA(), 1);
// verify the content of TOV
        assertEquals( item.getTOV(), 16777215);
// verify the content of TTR
        assertEquals( item.getTTR(), 65535);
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

        final Ci021_110SubfieldTIDRepetition item_src = new Ci021_110SubfieldTIDRepetition();
        this.setFRN(17);
        // link the uap to the item
        item_src.setUAPFRN(this, 17);

        // set the item
        item_src.setTCA(1 );
        item_src.setNC(1 );
        item_src.setTcpN(62 );
        item_src.setAlt(32765 );
        item_src.setLat(8388604 );
        item_src.setLon(8388603 );
        item_src.setPType(15 );
        item_src.setTD(3 );
        item_src.setTRA(1 );
        item_src.setTOA(1 );
        item_src.setTOV(16777210 );
        item_src.setTTR(65529 );

        assertEquals(item_src.isEmpty(), false);

        // verify that the UAP is changed: bit 17 high (17 starting from 0)
        String str = m_uap.to_string();
        assertEquals(str, "00000001 00000001 01000000");

        // destination item
        final Ci021_110SubfieldTIDRepetition item_dst = new Ci021_110SubfieldTIDRepetition();
        assertEquals(item_dst.isEmpty(), true);

        // assignment
        item_dst.set(item_src);

        // verify the correctness of the assignment
        // verify the content of TCA
        assertEquals( item_dst.getTCA(), 1);
// verify the content of NC
        assertEquals( item_dst.getNC(), 1);
// verify the content of TcpN
        assertEquals( item_dst.getTcpN(), 62);
// verify the content of Alt
        assertEquals( item_dst.getAlt(), 32765);
// verify the content of Lat
        assertEquals( item_dst.getLat(), 8388604);
// verify the content of Lon
        assertEquals( item_dst.getLon(), 8388603);
// verify the content of PType
        assertEquals( item_dst.getPType(), 15);
// verify the content of TD
        assertEquals( item_dst.getTD(), 3);
// verify the content of TRA
        assertEquals( item_dst.getTRA(), 1);
// verify the content of TOA
        assertEquals( item_dst.getTOA(), 1);
// verify the content of TOV
        assertEquals( item_dst.getTOV(), 16777210);
// verify the content of TTR
        assertEquals( item_dst.getTTR(), 65529);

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

        final Ci021_110SubfieldTIDRepetition item_src = new Ci021_110SubfieldTIDRepetition();
        this.setFRN(10);
        // link the uap to the item
        item_src.setUAPFRN(this, 10);
        // set the item
        item_src.setTCA(1 );
        item_src.setNC(1 );
        item_src.setTcpN(52 );
        item_src.setAlt(32755 );
        item_src.setLat(8388594 );
        item_src.setLon(8388593 );
        item_src.setPType(15 );
        item_src.setTD(3 );
        item_src.setTRA(1 );
        item_src.setTOA(1 );
        item_src.setTOV(16777200 );
        item_src.setTTR(65519 );

        assertEquals(item_src.isEmpty(), false);
        // verify that the UAP has been changed: bit 10 high (10 startingfrom 0)
        assertEquals(m_uap.to_string(), "00000001 00100000");

        // Copy
        Ci021_110SubfieldTIDRepetition item_dst = new Ci021_110SubfieldTIDRepetition(item_src);

        // verify the content of TCA
        assertEquals( item_dst.getTCA(), 1);
// verify the content of NC
        assertEquals( item_dst.getNC(), 1);
// verify the content of TcpN
        assertEquals( item_dst.getTcpN(), 52);
// verify the content of Alt
        assertEquals( item_dst.getAlt(), 32755);
// verify the content of Lat
        assertEquals( item_dst.getLat(), 8388594);
// verify the content of Lon
        assertEquals( item_dst.getLon(), 8388593);
// verify the content of PType
        assertEquals( item_dst.getPType(), 15);
// verify the content of TD
        assertEquals( item_dst.getTD(), 3);
// verify the content of TRA
        assertEquals( item_dst.getTRA(), 1);
// verify the content of TOA
        assertEquals( item_dst.getTOA(), 1);
// verify the content of TOV
        assertEquals( item_dst.getTOV(), 16777200);
// verify the content of TTR
        assertEquals( item_dst.getTTR(), 65519);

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
        assertFalse(Ci021_110SubfieldTIDRepetition.mandatory());
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("unserialize methods II")
    public void unserializeTestII() {
        // TEST 8
        // Verify that the item can be correctly deserialized
        final Ci021_110SubfieldTIDRepetition item = new Ci021_110SubfieldTIDRepetition();

        // TEST 8
        byte[] src0 = utils.hexString2ByteArray( "00 00 00 00 00 00 00 00 00 00 00 00 00 00 00" );
        AtxjArrayInputStream atxjStream0 = new AtxjArrayInputStream( src0 );
        int start_position0 = src0.length;
// unserialize the item
        item.unserialize( atxjStream0 );
// verify that all the input string has been read
        assertEquals( start_position0, atxjStream0.count() );
// verify the content of TCA
        assertEquals( item.getTCA(), 0 );
// verify the content of NC
        assertEquals( item.getNC(), 0 );
// verify the content of TcpN
        assertEquals( item.getTcpN(), 0 );
// verify the content of Alt
        assertEquals( item.getAlt(), 0 );
// verify the content of Lat
        assertEquals( item.getLat(), 0 );
// verify the content of Lon
        assertEquals( item.getLon(), 0 );
// verify the content of PType
        assertEquals( item.getPType(), 0 );
// verify the content of TD
        assertEquals( item.getTD(), 0 );
// verify the content of TRA
        assertEquals( item.getTRA(), 0 );
// verify the content of TOA
        assertEquals( item.getTOA(), 0 );
// verify the content of TOV
        assertEquals( item.getTOV(), 0 );
// verify the content of TTR
        assertEquals( item.getTTR(), 0 );

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream0 ), -1 );
// clean up
        item.clear();

        byte[] src1 = utils.hexString2ByteArray( "ff 7f ff 7f ff ff 7f ff ff ff ff ff ff ff ff" );
        AtxjArrayInputStream atxjStream1 = new AtxjArrayInputStream( src1 );
        int start_position1 = src1.length;
// unserialize the item
        item.unserialize( atxjStream1 );
// verify that all the input string has been read
        assertEquals( start_position1, atxjStream1.count() );
// verify the content of TCA
        assertEquals( item.getTCA(), 1);
// verify the content of NC
        assertEquals( item.getNC(), 1);
// verify the content of TcpN
        assertEquals( item.getTcpN(), 63);
// verify the content of Alt
        assertEquals( item.getAlt(), 32767);
// verify the content of Lat
        assertEquals( item.getLat(), 8388607);
// verify the content of Lon
        assertEquals( item.getLon(), 8388607);
// verify the content of PType
        assertEquals( item.getPType(), 15);
// verify the content of TD
        assertEquals( item.getTD(), 3);
// verify the content of TRA
        assertEquals( item.getTRA(), 1);
// verify the content of TOA
        assertEquals( item.getTOA(), 1);
// verify the content of TOV
        assertEquals( item.getTOV(), 16777215);
// verify the content of TTR
        assertEquals( item.getTTR(), 65535);

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream1 ), -1 );
// clean up
        item.clear();

    }
}