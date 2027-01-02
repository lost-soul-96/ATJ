
// TYPE: Repetitive

package atxj.C021Ver2_1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import atxj.categories.C021Ver2_1.Ci021_110SubfieldTID;
import atxj.categories.C021Ver2_1.Ci021_110SubfieldTIDRepetition;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.Uap;
import atxj.common.RepetitiveDataItem;
import atxj.utils.utils;
import org.apache.commons.lang3.ArrayUtils;

public class tstCi021_110SubfieldTID extends RepetitiveDataItem<Ci021_110SubfieldTID, Ci021_110SubfieldTIDRepetition> {

    protected Uap m_uap = new Uap(32);

    protected byte[] m_string;
    protected byte[] m_zeroed_string;
    protected Ci021_110SubfieldTIDRepetition m_payload;

    protected String m_serialized_payload_string;

    protected byte[] m_serialized_payload_bytes;

    protected int m_serialized_payload_length;

    // You can remove any or all of the following functions if their bodies would
    // be empty.

    public tstCi021_110SubfieldTID() {
        m_string = new byte[255];
        Arrays.fill(m_string, (byte) 255);

        m_zeroed_string = new byte[255];

        Arrays.fill(m_zeroed_string, (byte) 0);

        m_payload = new Ci021_110SubfieldTIDRepetition();

        m_payload.setTCA(1);
        m_payload.setNC(1);
        m_payload.setTcpN(63);
        m_payload.setAlt(32767);
        m_payload.setLat(8388607);
        m_payload.setLon(8388607);
        m_payload.setPType(15);
        m_payload.setTD(3);
        m_payload.setTRA(1);
        m_payload.setTOA(1);
        m_payload.setTOV(16777215);
        m_payload.setTTR(65535);

        // set the payload string representation
        m_serialized_payload_string = "ff 7f ff 7f ff ff 7f ff ff ff ff ff ff ff ff";

        // payload binary representation
        m_serialized_payload_bytes = utils.hexString2ByteArray(m_serialized_payload_string);

        // length of the payload's binary representation
        m_serialized_payload_length = m_serialized_payload_bytes.length;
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
        final Ci021_110SubfieldTID item = new Ci021_110SubfieldTID();

        this.setFRN(5);
        item.setUAPFRN(this, 5);

        // check the item: empty
        assertEquals(item.isEmpty(), true);

        AtxjArrayOutputStream str = new AtxjArrayOutputStream(100);
        int len = item.serialize(str);

        // check that the returned length is 0
        assertEquals(len, 0);

        // check that the item is still empty
        assertEquals(item.isEmpty(), true);

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("set/get methods - bound item")
    public void setGetTestBound() {
        // TEST 1
        // verify that after filling one field of the item the others remain set to 0
        final Ci021_110SubfieldTID item = new Ci021_110SubfieldTID();
        this.setFRN(5);
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);

        // TEST 1
        for (int inx = 0; inx < 257; inx++)
            item.add(m_payload);

        assertEquals(item.getRepetitions(), 255);

        for (int inx = 0; inx < item.getRepetitions(); inx++)
            assertNotEquals(null, item.get(inx));

        assertEquals(null, item.get(item.getRepetitions() + 1));

        // get an Ci021_110SubfieldTIDRepetition beyond the end of the data item
        Ci021_110SubfieldTIDRepetition nodata = item.get(item.getRepetitions());
        assertEquals(null, nodata);
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("set/get methods - unbound item")
    public void setGetTestUnbound() {
        // TEST 1
        // verify that after filling one field of the item the others remain set to 0
        final Ci021_110SubfieldTID item = new Ci021_110SubfieldTID();
        assertEquals(item.isEmpty(), true);

        // TEST 1
        for (int inx = 0; inx < 257; inx++)
            item.add(m_payload);

        assertEquals(item.getRepetitions(), 255);

        for (int inx = 0; inx < item.getRepetitions(); inx++)
            assertNotEquals(null, item.get(inx));

        assertEquals(null, item.get(item.getRepetitions() + 1));

        // get an Ci021_110SubfieldTIDRepetition beyond the end of the data item
        Ci021_110SubfieldTIDRepetition nodata = item.get(item.getRepetitions());
        assertEquals(null, nodata);
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("uap methods")
    public void uapTest() {
        // TEST 2
        // 1. verify that as setting a single field of the item the UAP is filled in
        // 2. each time the item is cleaned up, the UAP becomes empty
        final Ci021_110SubfieldTID item = new Ci021_110SubfieldTID();
        // Link the item to the UAP
        item.setUAPFRN(this, 5);
        // Verify that the item is empty
        assertEquals(item.isEmpty(), true);
        // Verify that uap is empty
        assertTrue(m_uap.to_string().isEmpty());

        // TEST 2

        // Add an item
        item.add(m_payload);
        assertFalse(m_uap.to_string().isEmpty());

        // Remove the item
        item.clear();
        assertTrue(m_uap.to_string().isEmpty());
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("serialize methods")
    public void serializeTest() {
        // TEST 3
        final Ci021_110SubfieldTID item = new Ci021_110SubfieldTID();
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);
        assertEquals(m_uap.isEmpty(), true);

        AtxjArrayOutputStream serial = new AtxjArrayOutputStream(5000);

        // TEST 3

        // serialize returns an empty string for an empty item
        item.serialize(serial);
        assertEquals(utils.byteArray2HexString(serial.toByteArray()), "");

        //////////////
        item.add(m_payload);

        assertTrue(item.serialize(serial) > 0);

        // Add the number of items into the expected serialized byte array
        byte[] serial_expected = ArrayUtils.addAll(new byte[] { 1 }, m_serialized_payload_bytes);

        assertEquals(serial.count(), serial_expected.length);
        serial.reset();
        item.clear();

        //////////////
        // Add more than 255 payloads
        for (int inx = 0; inx < 257; inx++)
            item.add(m_payload);

        // Serialize
        item.serialize(serial);

        // No more than 255 item have been added
        assertEquals(serial.count(), (255 * m_serialized_payload_length) + 1);
        serial.reset();
        item.clear();

        //////////////
        // serialize overflow
        serial = new AtxjArrayOutputStream(serial_expected.length);

        item.add(m_payload);
        // first serialization: enough room
        assertTrue(item.serialize(serial) == serial_expected.length);
        // the serial now is full and a new serialization fails
        assertTrue(item.serialize(serial) == -1);
        item.clear();

        //////////////
        // serialize overflow
        serial = new AtxjArrayOutputStream(serial_expected.length);
        item.add(m_payload);
        do {
            // remove 1 byte from the avalaibility
            serial.write(1);
            // not enough room
            assertTrue(item.serialize(serial) == -1);
        } while (serial.available() > 0);
        item.clear();

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("unserialize methods - bound items")
    public void unserializeTestBound() {
        // TEST 4
        // Verify that the item can be correctly deserialized
        final Ci021_110SubfieldTID item = new Ci021_110SubfieldTID();
        item.setUAPFRN(this, 5);

        // TEST 4
        // Add the number of items into the expected serialized byte array
        byte[] src0 = ArrayUtils.addAll(new byte[] { 1 }, m_serialized_payload_bytes);

        AtxjArrayInputStream atxjStream0 = new AtxjArrayInputStream(src0);
        int start_position0 = src0.length;
        this.setFRN(5);
        // unserialize the item
        item.unserialize(atxjStream0);
        // verify that all the input string has been read
        assertEquals(start_position0, atxjStream0.count());

        // verify the content of the item
        assertEquals( item.get( 0 ).getTCA(), m_payload.getTCA() );
        assertEquals( item.get( 0 ).getNC(), m_payload.getNC() );
        assertEquals( item.get( 0 ).getTcpN(), m_payload.getTcpN() );
        assertEquals( item.get( 0 ).getAlt(), m_payload.getAlt() );
        assertEquals( item.get( 0 ).getLat(), m_payload.getLat() );
        assertEquals( item.get( 0 ).getLon(), m_payload.getLon() );
        assertEquals( item.get( 0 ).getPType(), m_payload.getPType() );
        assertEquals( item.get( 0 ).getTD(), m_payload.getTD() );
        assertEquals( item.get( 0 ).getTRA(), m_payload.getTRA() );
        assertEquals( item.get( 0 ).getTOA(), m_payload.getTOA() );
        assertEquals( item.get( 0 ).getTOV(), m_payload.getTOV() );
        assertEquals( item.get( 0 ).getTTR(), m_payload.getTTR() );

        // clean up
        item.clear();

        // possible unserialize erros
        for (int inx = 1; inx < m_serialized_payload_length; ++inx) {

            byte[] src1 = Arrays.copyOfRange(src0, 0, src0.length - inx);
            AtxjArrayInputStream atxjStream1 = new AtxjArrayInputStream(src1);
            this.setFRN(5);

            assertEquals(item.unserialize(atxjStream1), -1);
        }

        // Malformed input stream
        // No enough data into the stream
        byte[] src2 = new byte[] { (byte) 0xff };
        AtxjArrayInputStream atxjStream2 = new AtxjArrayInputStream(src2);
        this.setFRN(5);
        assertEquals(item.unserialize(atxjStream2), -1);
        assertEquals(item.isEmpty(), true);

        // empty the stream
        // No enough data into the stream
        atxjStream2.read();
        this.setFRN(5);
        assertEquals(item.unserialize(atxjStream2), -1);
        assertEquals(item.isEmpty(), true);

        // 0 repetitions
        src2 = new byte[] { (byte) 0 };
        atxjStream2 = new AtxjArrayInputStream(src2);
        this.setFRN(5);
        assertEquals(item.unserialize(atxjStream2), 1);
        assertEquals(item.isEmpty(), true);
    }

///////////////////////////////////////////////////////////
    @Test
    @DisplayName("unserialize methods - unbound items")
    public void unserializeTestUnbound() {
        // TEST 4
        // Verify that the item can be correctly deserialized
        final Ci021_110SubfieldTID item = new Ci021_110SubfieldTID();

        // TEST 4
        // Add the number of items into the expected serialized byte array
        byte[] src0 = ArrayUtils.addAll(new byte[] { 1 }, m_serialized_payload_bytes);

        AtxjArrayInputStream atxjStream0 = new AtxjArrayInputStream(src0);
        int start_position0 = src0.length;
        this.setFRN(5);
        // unserialize the item
        item.unserialize(atxjStream0);
        // verify that all the input string has been read
        assertEquals(start_position0, atxjStream0.count());

        // verify the content of the item

        // clean up
        item.clear();

        // possible unserialize erros
        for (int inx = 1; inx < m_serialized_payload_length; ++inx) {

            byte[] src1 = Arrays.copyOfRange(src0, 0, src0.length - inx);
            AtxjArrayInputStream atxjStream1 = new AtxjArrayInputStream(src1);
            this.setFRN(5);

            assertEquals(item.unserialize(atxjStream1), -1);
        }

        // Malformed input stream
        // No enough data into the stream
        byte[] src2 = new byte[] { (byte) 0xff };
        AtxjArrayInputStream atxjStream2 = new AtxjArrayInputStream(src2);
        this.setFRN(5);
        assertEquals(item.unserialize(atxjStream2), -1);
        assertEquals(item.isEmpty(), true);

        // empty the stream
        // No enough data into the stream
        atxjStream2.read();
        this.setFRN(5);
        assertEquals(item.unserialize(atxjStream2), -1);
        assertEquals(item.isEmpty(), true);

        // 0 repetitions
        src2 = new byte[] { (byte) 0 };
        atxjStream2 = new AtxjArrayInputStream(src2);
        this.setFRN(5);
        assertEquals(item.unserialize(atxjStream2), 1);
        assertEquals(item.isEmpty(), true);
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

        final Ci021_110SubfieldTID item_src = new Ci021_110SubfieldTID();
        this.setFRN(17);
        // link the uap to the item
        item_src.setUAPFRN(this, 17);

        // set the item
        item_src.add(m_payload);
        assertEquals(item_src.isEmpty(), false);

        // verify that the UAP is changed: bit 17 high (17 starting from 0)
        String str = m_uap.to_string();
        assertEquals(str, "00000001 00000001 01000000");

        // destination item
        final Ci021_110SubfieldTID item_dst = new Ci021_110SubfieldTID();
        assertEquals(item_dst.isEmpty(), true);

        // assignment
        item_dst.set(item_src);

        // verify the correctness of the assignment
        assertEquals(item_dst.get(0).getTCA(), item_src.get(0).getTCA());
        assertEquals(item_dst.get(0).getNC(), item_src.get(0).getNC());
        assertEquals(item_dst.get(0).getTcpN(), item_src.get(0).getTcpN());
        assertEquals(item_dst.get(0).getAlt(), item_src.get(0).getAlt());
        assertEquals(item_dst.get(0).getLat(), item_src.get(0).getLat());
        assertEquals(item_dst.get(0).getLon(), item_src.get(0).getLon());
        assertEquals(item_dst.get(0).getPType(), item_src.get(0).getPType());
        assertEquals(item_dst.get(0).getTD(), item_src.get(0).getTD());
        assertEquals(item_dst.get(0).getTRA(), item_src.get(0).getTRA());
        assertEquals(item_dst.get(0).getTOA(), item_src.get(0).getTOA());
        assertEquals(item_dst.get(0).getTOV(), item_src.get(0).getTOV());
        assertEquals(item_dst.get(0).getTTR(), item_src.get(0).getTTR());

        ///////////////////////////////////////
        // Verify that clearing the item_dst, the UAP does not change
        item_dst.clear();
        // verify that the UAP is not changed: bit 17 high (17 startingfrom 0)
        assertEquals(m_uap.to_string(), "00000001 00000001 01000000");

        ///////////////////////////////////////
        item_dst.set(item_src);
        // clear the item_src
        item_src.clear();
        // verify that the UAP has been reset
        assertEquals(m_uap.to_string(), "");
        // assign back the item_src
        item_src.set(item_dst);
        // verify that the UAP is changed: bit 17 high (17 starting from 0)
        assertEquals(m_uap.to_string(), "00000001 00000001 01000000");

        ///////////////////////////////////////
        // Assign to src an empty item
        item_dst.clear();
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

        final Ci021_110SubfieldTID item_src = new Ci021_110SubfieldTID();
        this.setFRN(10);
        // link the uap to the item
        item_src.setUAPFRN(this, 10);
        // set the item
        item_src.add(m_payload);

        assertEquals(item_src.isEmpty(), false);
        // verify that the UAP has been changed: bit 10 high (10 startingfrom 0)
        assertEquals(m_uap.to_string(), "00000001 00100000");

        // Copy
        Ci021_110SubfieldTID item_dst = new Ci021_110SubfieldTID(item_src);

        // verify the correctness of the assignment
        assertEquals(item_dst.get(0).getTCA(), item_src.get(0).getTCA());
        assertEquals(item_dst.get(0).getNC(), item_src.get(0).getNC());
        assertEquals(item_dst.get(0).getTcpN(), item_src.get(0).getTcpN());
        assertEquals(item_dst.get(0).getAlt(), item_src.get(0).getAlt());
        assertEquals(item_dst.get(0).getLat(), item_src.get(0).getLat());
        assertEquals(item_dst.get(0).getLon(), item_src.get(0).getLon());
        assertEquals(item_dst.get(0).getPType(), item_src.get(0).getPType());
        assertEquals(item_dst.get(0).getTD(), item_src.get(0).getTD());
        assertEquals(item_dst.get(0).getTRA(), item_src.get(0).getTRA());
        assertEquals(item_dst.get(0).getTOA(), item_src.get(0).getTOA());
        assertEquals(item_dst.get(0).getTOV(), item_src.get(0).getTOV());
        assertEquals(item_dst.get(0).getTTR(), item_src.get(0).getTTR());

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
        assertFalse(Ci021_110SubfieldTID.mandatory());

    }
}