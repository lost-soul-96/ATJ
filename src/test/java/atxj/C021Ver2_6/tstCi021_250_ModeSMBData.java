
// TYPE Repetitive

package atxj.C021Ver2_6;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import atxj.categories.C021Ver2_6.Ci021_250_ModeSMBData;
import atxj.categories.C021Ver2_6.Ci021_250_ModeSMBDataRepetition;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.Uap;
import atxj.common.UapBasedParent;
import atxj.utils.utils;

public class tstCi021_250_ModeSMBData extends UapBasedParent {

    protected Uap m_uap = new Uap(32);

    protected byte[] m_string;
    protected byte[] m_zeroed_string;

    // You can remove any or all of the following functions if their bodies would
    // be empty.

    public tstCi021_250_ModeSMBData() {
        m_string = new byte[255];
        Arrays.fill(m_string, (byte) 255);

        m_zeroed_string = new byte[255];

        Arrays.fill(m_zeroed_string, (byte) 0);
    }

    // Class members declared here can be used by all tests in the test suite
    // for Foo.
    public void setFRN(int frn) {
        m_uap.setPosition(frn);
    }

    public void resetFRN(int frn) {
        m_uap.resetPosition(frn);
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("empty method")
    public void emptyTest() {
        // check that the empty item can not be serialized
        final Ci021_250_ModeSMBData item = new Ci021_250_ModeSMBData();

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
    @DisplayName("set/get methods")
    public void setGetTest() {
        // TEST 1
        // verify that after filling one field of the item the others remain set to 0
        final Ci021_250_ModeSMBData item = new Ci021_250_ModeSMBData();
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);

        Ci021_250_ModeSMBDataRepetition payload = new Ci021_250_ModeSMBDataRepetition();

        // TEST 1
        // Set the payload
        // test for maximum value
        payload.setMB(72057594037927935L);
        assertEquals(payload.getMB(), 72057594037927935L);
        assertEquals(payload.isEmpty(), false);

        // Set the payload
        // test for maximum value
        payload.setBDS(255);
        assertEquals(payload.getBDS(), 255);
        assertEquals(payload.isEmpty(), false);

        for (int inx = 0; inx < 257; inx++)
            item.add(payload);

        assertEquals(item.getRepetitions(), 255);

        for (int inx = 0; inx < item.getRepetitions(); inx++)
            assertNotEquals(null, item.get(inx));

        assertEquals(null, item.get(item.getRepetitions() + 1));

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("uap methods")
    public void uapTest() {
        // TEST 2
        // 1. verify that as setting a single field of the item the UAP is filled in
        // 2. each time the item is cleaned up, the UAP becomes empty
        final Ci021_250_ModeSMBData item = new Ci021_250_ModeSMBData();
        // Link the item to the UAP
        item.setUAPFRN(this, 5);
        // Verify that the item is empty
        assertEquals(item.isEmpty(), true);
        // Verify that uap is empty
        assertTrue(m_uap.to_string().isEmpty());

        // TEST 2
        Ci021_250_ModeSMBDataRepetition payload = new Ci021_250_ModeSMBDataRepetition();
        payload.setBDS(1);
        payload.setMB(11L);

        item.add(payload);
        assertFalse(m_uap.to_string().isEmpty());

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("serialize methods")
    public void serializeTest() {
        // TEST 3
        final Ci021_250_ModeSMBData item = new Ci021_250_ModeSMBData();
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);
        assertEquals(m_uap.isEmpty(), true);

        // TEST3

        AtxjArrayOutputStream serial = new AtxjArrayOutputStream(5000);

        // serialize returns an empty string for an empty item
        item.serialize(serial);
        assertEquals(utils.byteArray2HexString(serial.toByteArray()), "");

        //////////////
        Ci021_250_ModeSMBDataRepetition payload = new Ci021_250_ModeSMBDataRepetition();
        payload.setBDS(1);
        payload.setMB(11L);

        item.add(payload);

        int length = item.serialize(serial);
        assertTrue(length > 0);
        length--;
        //////////////

        serial.reset();

        for (int inx = 0; inx < 257; inx++)
            item.add(payload);

        item.serialize(serial);

        assertEquals(serial.count(), (255 * length) + 1);

        // serialize overflow
        serial = new AtxjArrayOutputStream(length + 1);
        item.clear();
        item.add(payload);
        assertTrue(item.serialize(serial) > 0);
        assertTrue(item.serialize(serial) == -1);

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("unserialize methods")
    public void unserializeTest() {
        // TEST 4
        // Verify that the item can be correctly deserialized
        final Ci021_250_ModeSMBData item = new Ci021_250_ModeSMBData();
        item.setUAPFRN(this, 5);

        // TEST4
        Ci021_250_ModeSMBDataRepetition payload = new Ci021_250_ModeSMBDataRepetition();
        payload.setBDS(1);
        payload.setMB(11L);

        item.add(payload);

        AtxjArrayOutputStream serial = new AtxjArrayOutputStream(2000);
        item.serialize(serial);
        item.clear();

        AtxjArrayInputStream input = new AtxjArrayInputStream(serial.toByteArray());

        final Ci021_250_ModeSMBData dst = new Ci021_250_ModeSMBData();
        assertEquals(serial.toByteArray().length, dst.unserialize(input));
        assertEquals(-1, dst.unserialize(input));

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

        final Ci021_250_ModeSMBData item_src = new Ci021_250_ModeSMBData();
        // link the uap to the item
        item_src.setUAPFRN(this, 17);

        Ci021_250_ModeSMBDataRepetition payload = new Ci021_250_ModeSMBDataRepetition();
        payload.setBDS(1);
        payload.setMB(11L);

        item_src.add(payload);

        final Ci021_250_ModeSMBData item_dst = new Ci021_250_ModeSMBData();

        item_dst.set(item_src);

        // self assignemnt
        item_dst.set(item_dst);

        item_src.set(item_dst);

        item_src.set(new Ci021_250_ModeSMBData());

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("copy methods")
    public void copyTest() {

        // TEST 6
        // Verify that a copy of an item linked to a UAP modify the UAP

        // check that the UAP is empty
        assertTrue(m_uap.isEmpty());

        final Ci021_250_ModeSMBData item_src = new Ci021_250_ModeSMBData();
        // link the uap to the item
        item_src.setUAPFRN(this, 10);

        Ci021_250_ModeSMBDataRepetition payload = new Ci021_250_ModeSMBDataRepetition();
        payload.setBDS(1);
        payload.setMB(11L);

        item_src.add(payload);

        final Ci021_250_ModeSMBData item_dst = new Ci021_250_ModeSMBData(item_src);

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("mandatory methods")
    public void mandatoryTest() {
        // TEST 7
        assertTrue(Ci021_250_ModeSMBData.mandatory());

    }
}