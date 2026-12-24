error id: file:///C:/Users/srosat/documents2/java/ATXJ/src/test/java/atxj/C021Ver2_6/tstCi021_110_TrajectoryIntent.java:atxj/categories/C021Ver2_6/Ci021_110_TrajectoryIntent#isTISSet#
file:///C:/Users/srosat/documents2/java/ATXJ/src/test/java/atxj/C021Ver2_6/tstCi021_110_TrajectoryIntent.java
empty definition using pc, found symbol in pc: atxj/categories/C021Ver2_6/Ci021_110_TrajectoryIntent#isTISSet#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 9663
uri: file:///C:/Users/srosat/documents2/java/ATXJ/src/test/java/atxj/C021Ver2_6/tstCi021_110_TrajectoryIntent.java
text:
```scala

package atxj.C021Ver2_6;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import atxj.categories.C021Ver2_6.Ci021_110_TrajectoryIntent;
import atxj.categories.C021Ver2_6.Ci021_110SubfieldTIDRepetition;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.Uap;
import atxj.common.UapBasedParent;
import atxj.utils.utils;

// compound

public class tstCi021_110_TrajectoryIntent implements UapBasedParent {

    protected Uap m_uap = new Uap(72);

    protected byte[] m_string;
    protected byte[] m_zeroed_string;

    int m_sp = 0;

    AtxjArrayOutputStream m_serial = new AtxjArrayOutputStream(1000);

    tstCi021_110_TrajectoryIntent() {
        m_string = new byte[255];
        Arrays.fill(m_string, (byte) 255);

        m_zeroed_string = new byte[255];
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
        final Ci021_110_TrajectoryIntent item = new Ci021_110_TrajectoryIntent();

        item.setUAPFRN( this, 5 );
        // check the UAP: empty
        assertEquals( m_uap.isEmpty(), true );
        // check the item: empty
        assertEquals( item.isEmpty(), true );

        // check the item: empty
        assertEquals(item.isEmpty(), true);

        AtxjArrayOutputStream str = new AtxjArrayOutputStream(100);
        int len = item.serialize( str );

        // check that the returned length is 0
        assertEquals( len, 0 );

        // check that the item is still empty
        assertEquals(item.isEmpty(), true);

        // check the UAP: empty
        assertEquals( m_uap.isEmpty(), true );

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("set/get methods")
    public void setGetTest() {
        // TEST 1
        // verify that after filling one field of the item the others remain set to 0
        final Ci021_110_TrajectoryIntent item = new Ci021_110_TrajectoryIntent();
        assertEquals( item.isEmpty(), true );
        item.setUAP();
        item.setUAPFRN( this, 5 );
        item.setUAP();

        // TEST 1
// test for the TIS field
        item.TIS.setNAV(1);
        item.TIS.setNVB(1);
        assertEquals(item.isEmpty(), false);
// check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals( utils.byteArray2HexString( m_serial.toByteArray() ), "80 c0" );
        assertEquals(item.TID.isEmpty(), true);

        assertEquals( item.isFX1Set(),false);

// clean up the field item
        item.TIS.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// End test for the TIS field

// test for the TID field
        Ci021_110SubfieldTIDRepetition tmp = new Ci021_110SubfieldTIDRepetition();
        tmp.setTCA(1);
        tmp.setNC(1);
        tmp.setTcpN(63);
        tmp.setAlt(32767);
        tmp.setLat(8388607);
        tmp.setLon(8388607);
        tmp.setPType(15);
        tmp.setTD(3);
        tmp.setTRA(1);
        tmp.setTOA(1);
        tmp.setTOV(16777215);
        tmp.setTTR(65535);
        item.TID.add(tmp);
        item.TID.add(tmp);
        assertEquals(item.isEmpty(), false);
// check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals( utils.byteArray2HexString( m_serial.toByteArray() ),
                      "40 02 ff 7f ff 7f ff ff 7f ff ff ff ff ff ff ff ff ff 7f ff 7f ff ff 7f ff ff ff ff ff ff ff ff" );
        assertEquals(item.TIS.isEmpty(), true);

        assertEquals( item.isFX1Set(),false);

// clean up the field item
        item.TID.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// End test for the TID field

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("uap methods")
    public void uapTest() {
        // TEST 2
        // 1. verify that as setting a single field of the item the UAP is filled in
        // 2. each time the item is cleaned up, the UAP becomes empty
        final Ci021_110_TrajectoryIntent item = new Ci021_110_TrajectoryIntent();
        // Link the item to the UAP
        item.setUAPFRN( this, 5 );
        // Verify that the item is empty
        assertEquals( item.isEmpty(), true );
        // Verify that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );

        // TEST 2
// load the TIS field
        item.TIS.setNAV(1);
        item.TIS.setNVB(1);
// verify that now the UAP is not empty
        assertEquals( m_uap.to_string(), "00000100" );
// clean up the field item
        item.TIS.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// verify that the UAP is empty
        assertTrue( m_uap.to_string().isEmpty() == true );
// End test for the TIS field

// load the TID field
        Ci021_110SubfieldTIDRepetition tmp = new Ci021_110SubfieldTIDRepetition();
        tmp.setTCA(1);
        tmp.setNC(1);
        tmp.setTcpN(63);
        tmp.setAlt(32767);
        tmp.setLat(8388607);
        tmp.setLon(8388607);
        tmp.setPType(15);
        tmp.setTD(3);
        tmp.setTRA(1);
        tmp.setTOA(1);
        tmp.setTOV(16777215);
        tmp.setTTR(65535);
        item.TID.add(tmp);
        item.TID.add(tmp);
// verify that now the UAP is not empty
        assertEquals( m_uap.to_string(), "00000100" );
// clean up the field item
        item.TID.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// verify that the UAP is empty
        assertTrue( m_uap.to_string().isEmpty() == true );
// End test for the TID field

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("serialize methods")
    public void serializeTest() {
        // TEST 3
        final Ci021_110_TrajectoryIntent item_src = new Ci021_110_TrajectoryIntent();

        final Ci021_110_TrajectoryIntent item_dst = new Ci021_110_TrajectoryIntent();
        item_src.setUAPFRN( this, 5 );
        assertEquals( item_src.isEmpty(), true );
        assertEquals( m_uap.isEmpty(), true );

        AtxjArrayInputStream atxjStream;

        // TEST 3
// upload the TIS field
        item_src.TIS.setNAV(1);
        item_src.TIS.setNVB(1);
// upload the TID field
        Ci021_110SubfieldTIDRepetition tmp = new Ci021_110SubfieldTIDRepetition();
        tmp.setTCA(1);
        tmp.setNC(1);
        tmp.setTcpN(63);
        tmp.setAlt(32767);
        tmp.setLat(8388607);
        tmp.setLon(8388607);
        tmp.setPType(15);
        tmp.setTD(3);
        tmp.setTRA(1);
        tmp.setTOA(1);
        tmp.setTOV(16777215);
        tmp.setTTR(65535);
        item_src.TID.add(tmp);
        item_src.TID.add(tmp);
// serialize item_src
        m_serial.reset();
        item_src.serialize(m_serial);

// unserialize item_dst
        atxjStream = new AtxjArrayInputStream(m_serial.toByteArray());
        item_dst.unserialize( atxjStream );

        assertEquals(item_src.TIS.getNAV(), item_dst.TIS.getNAV() );
        assertEquals(item_src.TIS.getNVB(), item_dst.TIS.getNVB() );
        assertEquals(item_src.TIS.getSpare1(), item_dst.TIS.getSpare1() );
        assertEquals(item_src.TIS.isFX1Set(), item_dst.TIS.isFX1Set() );
        assertEquals( item_src.TID.getRepetitions(), item_dst.TID.getRepetitions());
        for (int index = 0; index < item_src.TID.getRepetitions(); index++) {
                assertEquals(item_src.TID.get(index).getTCA(), item_dst.TID.get(index).getTCA());
                assertEquals(item_src.TID.get(index).getNC(), item_dst.TID.get(index).getNC());
                assertEquals(item_src.TID.get(index).getTcpN(), item_dst.TID.get(index).getTcpN());
                assertEquals(item_src.TID.get(index).getAlt(), item_dst.TID.get(index).getAlt());
                assertEquals(item_src.TID.get(index).getLat(), item_dst.TID.get(index).getLat());
                assertEquals(item_src.TID.get(index).getLon(), item_dst.TID.get(index).getLon());
                assertEquals(item_src.TID.get(index).getPType(), item_dst.TID.get(index).getPType());
                assertEquals(item_src.TID.get(index).getTD(), item_dst.TID.get(index).getTD());
                assertEquals(item_src.TID.get(index).getTRA(), item_dst.TID.get(index).getTRA());
                assertEquals(item_src.TID.get(index).getTOA(), item_dst.TID.get(index).getTOA());
                assertEquals(item_src.TID.get(index).getTOV(), item_dst.TID.get(index).getTOV());
                assertEquals(item_src.TID.get(index).getTTR(), item_dst.TID.get(index).getTTR());
        }
        
        ssertEquals(item_src.TIS.isUAPSet(), item_dst.isTISSet());

        assertEquals(item_src.isTISS@@et(), item_dst.isTISSet() );
        assertEquals(item_src.isTIDSet(), item_dst.isTIDSet() );
        assertEquals(item_src.isFX1Set(), item_dst.isFX1Set() );

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("unserialize methods")
    public void unserializeTest() {
        // TEST 5
        // Verify that an assigned item does not inherit the capability
        // of setting the UAP of the source item

        // check that the UAP is empty
        assertTrue( m_uap.to_string().isEmpty() );

        final Ci021_110_TrajectoryIntent item_src = new Ci021_110_TrajectoryIntent();
        // link the uap to the item
        item_src.setUAPFRN( this, 17 );

        // set the item
        // upload the TIS field
        item_src.TIS.setNAV(1);
        item_src.TIS.setNVB(1);
// upload the TID field
        Ci021_110SubfieldTIDRepetition tmp = new Ci021_110SubfieldTIDRepetition();
        tmp.setTCA(1);
        tmp.setNC(1);
        tmp.setTcpN(63);
        tmp.setAlt(32767);
        tmp.setLat(8388607);
        tmp.setLon(8388607);
        tmp.setPType(15);
        tmp.setTD(3);
        tmp.setTRA(1);
        tmp.setTOA(1);
        tmp.setTOV(16777215);
        tmp.setTTR(65535);
        item_src.TID.add(tmp);
        item_src.TID.add(tmp);

        assertEquals( item_src.isEmpty(), false );

        // verify that the UAP is changed: bit 17 high (17 starting from 0)
        assertEquals(m_uap.to_string(), "00000001 00000001 01000000");

        // destination item
        final Ci021_110_TrajectoryIntent item_dst = new Ci021_110_TrajectoryIntent();
        assertEquals( item_dst.isEmpty(), true );

        item_dst.set( item_src);

        // verify the correctness of the assignment
        assertEquals(item_src.TIS.getNAV(), item_dst.TIS.getNAV() );
        assertEquals(item_src.TIS.getNVB(), item_dst.TIS.getNVB() );
        assertEquals(item_src.TIS.getSpare1(), item_dst.TIS.getSpare1() );
        assertEquals(item_src.TIS.isFX1Set(), item_dst.TIS.isFX1Set() );
        assertEquals( item_src.TID.getRepetitions(), item_dst.TID.getRepetitions());
        for( int index =0; index <item_src.TID.getRepetitions(); index++) {
            assertEquals(item_src.TID.get(index).getTCA(), item_dst.TID.get(index).getTCA() );
            assertEquals(item_src.TID.get(index).getNC(), item_dst.TID.get(index).getNC() );
            assertEquals(item_src.TID.get(index).getTcpN(), item_dst.TID.get(index).getTcpN() );
            assertEquals(item_src.TID.get(index).getAlt(), item_dst.TID.get(index).getAlt() );
            assertEquals(item_src.TID.get(index).getLat(), item_dst.TID.get(index).getLat() );
            assertEquals(item_src.TID.get(index).getLon(), item_dst.TID.get(index).getLon() );
            assertEquals(item_src.TID.get(index).getPType(), item_dst.TID.get(index).getPType() );
            assertEquals(item_src.TID.get(index).getTD(), item_dst.TID.get(index).getTD() );
            assertEquals(item_src.TID.get(index).getTRA(), item_dst.TID.get(index).getTRA() );
            assertEquals(item_src.TID.get(index).getTOA(), item_dst.TID.get(index).getTOA() );
            assertEquals(item_src.TID.get(index).getTOV(), item_dst.TID.get(index).getTOV() );
            assertEquals(item_src.TID.get(index).getTTR(), item_dst.TID.get(index).getTTR() );
        }
        assertEquals(item_src.isTISSet(), item_dst.isTISSet() );
        assertEquals(item_src.isTIDSet(), item_dst.isTIDSet() );
        assertEquals(item_src.isFX1Set(), item_dst.isFX1Set() );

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
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("assignment methods")
    public void assignmentTest() {
        // TEST 6
        // Verify that a copy of an item linked to a UAP modify the UAP

        // check that the UAP is empty
        assertTrue( m_uap.to_string().isEmpty() );

        final Ci021_110_TrajectoryIntent item_src = new Ci021_110_TrajectoryIntent();
        // link the uap to the item
        item_src.setUAPFRN( this, 10 );

        // set the item
        // TEST 6
// upload the TIS field
        item_src.TIS.setNAV(1);
        item_src.TIS.setNVB(1);
// upload the TID field
        Ci021_110SubfieldTIDRepetition tmp = new Ci021_110SubfieldTIDRepetition();
        tmp.setTCA(1);
        tmp.setNC(1);
        tmp.setTcpN(63);
        tmp.setAlt(32767);
        tmp.setLat(8388607);
        tmp.setLon(8388607);
        tmp.setPType(15);
        tmp.setTD(3);
        tmp.setTRA(1);
        tmp.setTOA(1);
        tmp.setTOV(16777215);
        tmp.setTTR(65535);
        item_src.TID.add(tmp);
        item_src.TID.add(tmp);

        assertEquals( item_src.isEmpty(), false );
        // verify that the UAP has been changed: bit 10 high (10 startingfrom 0)
        assertEquals( m_uap.to_string(), "00000001 00100000" );

        // Copy
        final Ci021_110_TrajectoryIntent item_dst = new Ci021_110_TrajectoryIntent(item_src);

        assertEquals(item_src.TIS.getNAV(), item_dst.TIS.getNAV() );
        assertEquals(item_src.TIS.getNVB(), item_dst.TIS.getNVB() );
        assertEquals(item_src.TIS.getSpare1(), item_dst.TIS.getSpare1() );
        assertEquals(item_src.TIS.isFX1Set(), item_dst.TIS.isFX1Set() );
        assertEquals( item_src.TID.getRepetitions(), item_dst.TID.getRepetitions());
        for( int index =0; index <item_src.TID.getRepetitions(); index++) {
            assertEquals(item_src.TID.get(index).getTCA(), item_dst.TID.get(index).getTCA() );
            assertEquals(item_src.TID.get(index).getNC(), item_dst.TID.get(index).getNC() );
            assertEquals(item_src.TID.get(index).getTcpN(), item_dst.TID.get(index).getTcpN() );
            assertEquals(item_src.TID.get(index).getAlt(), item_dst.TID.get(index).getAlt() );
            assertEquals(item_src.TID.get(index).getLat(), item_dst.TID.get(index).getLat() );
            assertEquals(item_src.TID.get(index).getLon(), item_dst.TID.get(index).getLon() );
            assertEquals(item_src.TID.get(index).getPType(), item_dst.TID.get(index).getPType() );
            assertEquals(item_src.TID.get(index).getTD(), item_dst.TID.get(index).getTD() );
            assertEquals(item_src.TID.get(index).getTRA(), item_dst.TID.get(index).getTRA() );
            assertEquals(item_src.TID.get(index).getTOA(), item_dst.TID.get(index).getTOA() );
            assertEquals(item_src.TID.get(index).getTOV(), item_dst.TID.get(index).getTOV() );
            assertEquals(item_src.TID.get(index).getTTR(), item_dst.TID.get(index).getTTR() );
        }
        assertEquals(item_src.isTISSet(), item_dst.isTISSet() );
        assertEquals(item_src.isTIDSet(), item_dst.isTIDSet() );
        assertEquals(item_src.isFX1Set(), item_dst.isFX1Set() );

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
        assertFalse(Ci021_110_TrajectoryIntent.mandatory());
    }
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: atxj/categories/C021Ver2_6/Ci021_110_TrajectoryIntent#isTISSet#