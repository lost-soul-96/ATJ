// TYPE: Compound

package atxj.C021Ver2_1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import atxj.categories.C021Ver2_1.Ci021_220_MetInformation;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.Uap;
import atxj.common.CompoundDataItem;
import atxj.utils.utils;

public class tstCi021_220_MetInformation extends CompoundDataItem<Ci021_220_MetInformation> {

    protected Uap m_uap = new Uap(72);

    protected byte[] m_string;
    protected byte[] m_zeroed_string;

    int m_sp = 0;

    AtxjArrayOutputStream m_serial = new AtxjArrayOutputStream(1000);

    tstCi021_220_MetInformation() {
        super(Ci021_220_MetInformation.EXPLICIT);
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
        final Ci021_220_MetInformation item = new Ci021_220_MetInformation();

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
        final Ci021_220_MetInformation item = new Ci021_220_MetInformation();
        assertEquals( item.isEmpty(), true );
        item.setUAP();
        this.setFRN(5);
        item.setUAPFRN( this, 5 );
        item.setUAP();

        // TEST 1
// test for the WS field
        item.WS.setWindS(65535);
        assertEquals(item.isEmpty(), false);
// check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals( utils.byteArray2HexString( m_serial.toByteArray() ), "80 ff ff" );
        assertEquals(item.WD.isEmpty(), true);
        assertEquals(item.TMP.isEmpty(), true);
        assertEquals(item.TRB.isEmpty(), true);

        assertEquals( item.isFX1Set(),false);

// clean up the field item
        item.WS.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// End test for the WS field

// test for the WD field
        item.WD.setWindD(65535);
        assertEquals(item.isEmpty(), false);
// check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals( utils.byteArray2HexString( m_serial.toByteArray() ), "40 ff ff" );
        assertEquals(item.WS.isEmpty(), true);
        assertEquals(item.TMP.isEmpty(), true);
        assertEquals(item.TRB.isEmpty(), true);

        assertEquals( item.isFX1Set(),false);

// clean up the field item
        item.WD.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// End test for the WD field

// test for the TMP field
        item.TMP.setTemp(32767);
        assertEquals(item.isEmpty(), false);
// check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals( utils.byteArray2HexString( m_serial.toByteArray() ), "20 7f ff" );
        assertEquals(item.WS.isEmpty(), true);
        assertEquals(item.WD.isEmpty(), true);
        assertEquals(item.TRB.isEmpty(), true);

        assertEquals( item.isFX1Set(),false);

// clean up the field item
        item.TMP.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// End test for the TMP field

// test for the TRB field
        item.TRB.setTurb(255);
        assertEquals(item.isEmpty(), false);
// check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals( utils.byteArray2HexString( m_serial.toByteArray() ), "10 ff" );
        assertEquals(item.WS.isEmpty(), true);
        assertEquals(item.WD.isEmpty(), true);
        assertEquals(item.TMP.isEmpty(), true);

        assertEquals( item.isFX1Set(),false);

// clean up the field item
        item.TRB.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// End test for the TRB field

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("uap methods")
    public void uapTest() {
        // TEST 2
        // 1. verify that as setting a single field of the item the UAP is filled in
        // 2. each time the item is cleaned up, the UAP becomes empty
        final Ci021_220_MetInformation item = new Ci021_220_MetInformation();

        // Link the item to the UAP
        item.setUAPFRN( this, 5 );
        // Verify that the item is empty
        assertEquals( item.isEmpty(), true );
        // Verify that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );

        // TEST 2
// load the WS field
        item.WS.setWindS(65535);
// verify that now the UAP is not empty
        assertEquals( m_uap.to_string(), "00000100" );
// clean up the field item
        item.WS.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// verify that the UAP is empty
        assertTrue( m_uap.to_string().isEmpty() == true );
// End test for the WS field

// load the WD field
        item.WD.setWindD(65535);
// verify that now the UAP is not empty
        assertEquals( m_uap.to_string(), "00000100" );
// clean up the field item
        item.WD.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// verify that the UAP is empty
        assertTrue( m_uap.to_string().isEmpty() == true );
// End test for the WD field

// load the TMP field
        item.TMP.setTemp(32767);
// verify that now the UAP is not empty
        assertEquals( m_uap.to_string(), "00000100" );
// clean up the field item
        item.TMP.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// verify that the UAP is empty
        assertTrue( m_uap.to_string().isEmpty() == true );
// End test for the TMP field

// load the TRB field
        item.TRB.setTurb(255);
// verify that now the UAP is not empty
        assertEquals( m_uap.to_string(), "00000100" );
// clean up the field item
        item.TRB.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// verify that the UAP is empty
        assertTrue( m_uap.to_string().isEmpty() == true );
// End test for the TRB field

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("serialize methods")
    public void serializeTest() {
        // TEST 3
        final Ci021_220_MetInformation item_src = new Ci021_220_MetInformation();

        final Ci021_220_MetInformation item_dst = new Ci021_220_MetInformation();
        item_src.setUAPFRN( this, 5 );
        assertEquals( item_src.isEmpty(), true );
        assertEquals( m_uap.isEmpty(), true );

        AtxjArrayInputStream atxjStream;

        // TEST 3
// upload the WS field
        item_src.WS.setWindS(65535);
// upload the WD field
        item_src.WD.setWindD(65535);
// upload the TMP field
        item_src.TMP.setTemp(32767);
// upload the TRB field
        item_src.TRB.setTurb(255);
// serialize item_src
        m_serial.reset();
        item_src.serialize(m_serial);

// unserialize item_dst
        atxjStream = new AtxjArrayInputStream(m_serial.toByteArray());
        item_dst.unserialize( atxjStream );

        assertEquals(item_src.WS.getWindS(), item_dst.WS.getWindS() );
        assertEquals(item_src.WD.getWindD(), item_dst.WD.getWindD() );
        assertEquals(item_src.TMP.getTemp(), item_dst.TMP.getTemp() );
        assertEquals(item_src.TRB.getTurb(), item_dst.TRB.getTurb() );
        assertEquals(item_src.isWSSet(), item_dst.isWSSet() );
        assertEquals(item_src.isWDSet(), item_dst.isWDSet() );
        assertEquals(item_src.isTMPSet(), item_dst.isTMPSet() );
        assertEquals(item_src.isTRBSet(), item_dst.isTRBSet() );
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

        final Ci021_220_MetInformation item_src = new Ci021_220_MetInformation();
        this.setFRN(17);
        // link the uap to the item
        item_src.setUAPFRN( this, 17 );

        // set the item
        // upload the WS field
        item_src.WS.setWindS(65535);
// upload the WD field
        item_src.WD.setWindD(65535);
// upload the TMP field
        item_src.TMP.setTemp(32767);
// upload the TRB field
        item_src.TRB.setTurb(255);

        assertEquals( item_src.isEmpty(), false );

        // verify that the UAP is changed: bit 17 high (17 starting from 0)
        assertEquals(m_uap.to_string(), "00000001 00000001 01000000");

        // destination item
        final Ci021_220_MetInformation item_dst = new Ci021_220_MetInformation();
        assertEquals( item_dst.isEmpty(), true );

        item_dst.set( item_src);

        // verify the correctness of the assignment
        assertEquals(item_src.WS.getWindS(), item_dst.WS.getWindS() );
        assertEquals(item_src.WD.getWindD(), item_dst.WD.getWindD() );
        assertEquals(item_src.TMP.getTemp(), item_dst.TMP.getTemp() );
        assertEquals(item_src.TRB.getTurb(), item_dst.TRB.getTurb() );
        assertEquals(item_src.isWSSet(), item_dst.isWSSet() );
        assertEquals(item_src.isWDSet(), item_dst.isWDSet() );
        assertEquals(item_src.isTMPSet(), item_dst.isTMPSet() );
        assertEquals(item_src.isTRBSet(), item_dst.isTRBSet() );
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

        final Ci021_220_MetInformation item_src = new Ci021_220_MetInformation();
        this.setFRN(10);
        // link the uap to the item
        item_src.setUAPFRN( this, 10 );

        // set the item
        // TEST 6
// upload the WS field
        item_src.WS.setWindS(65535);
// upload the WD field
        item_src.WD.setWindD(65535);
// upload the TMP field
        item_src.TMP.setTemp(32767);
// upload the TRB field
        item_src.TRB.setTurb(255);

        assertEquals( item_src.isEmpty(), false );
        // verify that the UAP has been changed: bit 10 high (10 startingfrom 0)
        assertEquals( m_uap.to_string(), "00000001 00100000" );

        // Copy
        final Ci021_220_MetInformation item_dst = new Ci021_220_MetInformation(item_src);

        assertEquals(item_src.WS.getWindS(), item_dst.WS.getWindS() );
        assertEquals(item_src.WD.getWindD(), item_dst.WD.getWindD() );
        assertEquals(item_src.TMP.getTemp(), item_dst.TMP.getTemp() );
        assertEquals(item_src.TRB.getTurb(), item_dst.TRB.getTurb() );
        assertEquals(item_src.isWSSet(), item_dst.isWSSet() );
        assertEquals(item_src.isWDSet(), item_dst.isWDSet() );
        assertEquals(item_src.isTMPSet(), item_dst.isTMPSet() );
        assertEquals(item_src.isTRBSet(), item_dst.isTRBSet() );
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
        assertFalse(Ci021_220_MetInformation.mandatory());
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("self assignment")
    public void selfAssignment() {

        final Ci021_220_MetInformation item_src = new Ci021_220_MetInformation();

        item_src.set(item_src);
    }
}