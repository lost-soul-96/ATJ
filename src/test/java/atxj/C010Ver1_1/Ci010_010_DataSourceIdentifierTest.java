package atxj.C010Ver1_1;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import atxj.categories.C010Ver1_1.Ci001_010_DataSourceIdentifier;
import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.Uap;
import atxj.common.UapBasedParent;
import atxj.utils.utils;

public class Ci010_010_DataSourceIdentifierTest extends UapBasedParent {

    protected Uap m_uap = new Uap(32);

    protected byte[] m_string;
    protected byte[] m_zeroed_string;

    // You can remove any or all of the following functions if their bodies would
    // be empty.

    public Ci010_010_DataSourceIdentifierTest() {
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
        final Ci001_010_DataSourceIdentifier item = new Ci001_010_DataSourceIdentifier();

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
        final Ci001_010_DataSourceIdentifier item = new Ci001_010_DataSourceIdentifier();
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);

        // Test for SAC
        // test for minimum value
        item.setSAC((short) 0);
        assertEquals(item.getSAC(), 0);
        assertEquals(item.isEmpty(), false);
        // check that other fields are empty
        assertEquals(item.getSIC(), 0);
        // test for maximum value
        item.setSAC((short) 255);
        assertEquals(item.getSAC(), 255);
        assertEquals(item.isEmpty(), false);
        // check that other fields are empty
        assertEquals(item.getSIC(), 0);
        item.clear();
        // End test for SAC

        // Test for SIC
        // test for minimum value
        item.setSIC((short) 0);
        assertEquals(item.getSIC(), 0);
        assertEquals(item.isEmpty(), false);
        // check that other fields are empty
        assertEquals(item.getSAC(), 0);
        // test for maximum value
        item.setSIC((short) 255);
        assertEquals(item.getSIC(), 255);
        assertEquals(item.isEmpty(), false);
        // check that other fields are empty
        assertEquals(item.getSAC(), 0);
        item.clear();

        // End test for SIC
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("uap methods")
    public void uapTest() {
        // TEST 2
        // 1. verify that as setting a single field of the item the UAP is filled in
        // 2. each time the item is cleaned up, the UAP becomes empty
        final Ci001_010_DataSourceIdentifier item = new Ci001_010_DataSourceIdentifier();
        // Link the item to the UAP
        item.setUAPFRN(this, 5);
        // Verify that the item is empty
        assertEquals(item.isEmpty(), true);
        // Verify that uap is empty
        assertTrue(m_uap.to_string().isEmpty());

        // Test for SAC
        // test for maximum value
        item.setSAC((short) 255);
        assertEquals(item.getSAC(), 255);
        assertEquals(item.isEmpty(), false);
        // check that uap is not empty
        assertTrue(!m_uap.to_string().isEmpty());
        item.clear();
        // check that uap is empty
        assertTrue(m_uap.to_string().isEmpty());
        // End test for SAC

        // Test for SIC
        // test for maximum value
        item.setSIC((short) 255);
        assertEquals(item.getSIC(), 255);
        assertEquals(item.isEmpty(), false);
        // check that uap is not empty
        assertTrue(!m_uap.to_string().isEmpty());
        item.clear();
        // check that uap is empty
        assertEquals(item.isEmpty(), true);
        assertTrue(m_uap.to_string().isEmpty());
        // End test for SIC
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("serialize methods")
    public void serializeTest() {
        // TEST 3
        final Ci001_010_DataSourceIdentifier item = new Ci001_010_DataSourceIdentifier();
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);
        assertEquals(m_uap.isEmpty(), true);

        //////////////////////////////////////////////////////
        AtxjArrayOutputStream serial = new AtxjArrayOutputStream(100);

        // serialize returns an empty string for an empty item
        item.serialize(serial);
        assertEquals(serial.size(), 0);

        // Test for SAC
        // test for maximum value
        item.setSAC((short) 255);
        assertEquals(item.getSAC(), 255);
        assertEquals(item.isEmpty(), false);
        serial.reset();
        item.serialize(serial);
        assertEquals(utils.byteArray2HexString(serial.toByteArray()), "ff 00");
        item.clear();
        // End test for SAC

        // Test for SIC
        // test for maximum value
        item.setSIC((short) 255);
        assertEquals(item.getSIC(), 255);
        assertEquals(item.isEmpty(), false);
        serial.reset();

        item.serialize(serial);
        assertEquals(utils.byteArray2HexString(serial.toByteArray()), "00 ff");
        item.clear();
        // End test for SIC

        //////////////////////////////////////////////////////
        // serialize overflow
        serial = new AtxjArrayOutputStream(1);
        item.setSAC((short) 255);
        assertEquals(item.serialize(serial), -1);
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("unserialize methods")
    public void unserializeTest() {
        // TEST 4
        // Verify that the item can be correctly deserialized
        final Ci001_010_DataSourceIdentifier item = new Ci001_010_DataSourceIdentifier();
        item.setUAPFRN(this, 5);

        // TEST 4
        byte[] src0 = utils.hexString2ByteArray("00 00");
        AtxjArrayInputStream unserial0 = new AtxjArrayInputStream(src0);

        // unserialize the item
        item.unserialize(unserial0);
        // verify that all the input string has been read
        assertEquals(unserial0.available(), 0);
        // verify the content of SAC
        assertEquals(item.getSAC(), 0);
        // verify the content of SIC
        assertEquals(item.getSIC(), 0);
        // verify that UAP has been set
        assertEquals(m_uap.isEmpty(), false);
        // clean up
        item.clear();

        //////////////////////////////////////////////////////
        byte[] src1 = utils.hexString2ByteArray("ff ff");
        AtxjArrayInputStream unserial1 = new AtxjArrayInputStream(src1);
        // unserialize the item
        item.unserialize(unserial1);
        // verify that all the input string has been read
        assertEquals(unserial0.available(), 0);
        // verify the content of SAC
        assertEquals(item.getSAC(), 255);
        // verify the content of SIC
        assertEquals(item.getSIC(), 255);
        // verify that UAP has been set
        assertEquals(m_uap.isEmpty(), false);
        // clean up
        item.clear();

        //////////////////////////////////////////////////////
        // deserialize overflow
        byte[] src2 = utils.hexString2ByteArray("ff");
        AtxjArrayInputStream unserial2 = new AtxjArrayInputStream(src2);
        // unserialize the item
        assertEquals(item.unserialize(unserial2), -1);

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

        final Ci001_010_DataSourceIdentifier item_src = new Ci001_010_DataSourceIdentifier();
        // link the uap to the item
        item_src.setUAPFRN(this, 17);

        // set the item
        item_src.setSAC((short) 254);
        item_src.setSIC((short) 253);

        assertEquals(item_src.isEmpty(), false);

        // verify that the UAP is changed: bit 17 high (17 starting from 0)
        String str = m_uap.to_string();
        assertEquals(str, "00000001 00000001 01000000");

        // destination item
        final Ci001_010_DataSourceIdentifier item_dst = new Ci001_010_DataSourceIdentifier();
        assertEquals(item_dst.isEmpty(), true);

        // assignment
        item_dst.set(item_src);

        // verify the correctness of the assignment
        // verify the content of SAC
        assertEquals(item_dst.getSAC(), 254);
        // verify the content of SIC
        assertEquals(item_dst.getSIC(), 253);

        assertEquals(item_dst.isEmpty(), false);

        // Verify that clearing the item_dst, the UAP does not change
        item_dst.clear();

        // verify that the UAP is not changed: bit 17 high (17 startingfrom 0)
        assertEquals(m_uap.to_string(), "00000001 00000001 01000000");

        ///////////////////////////////////////
        // Assign to src an empty item
        item_src.set(item_dst);
        // verify that the uao has been cleared
        assertEquals(m_uap.to_string(), "");

        // // clear the item and verify that the UAP becomes empty
        // item_src.clear();
        // // verify that the UAP is not changed: bit 17 high
        // assertEquals(m_uap.to_string(), "");
        // assertTrue(m_uap.empty());

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("copy methods")
    public void copyTest() {

        // TEST 6
        // Verify that a copy of an item linked to a UAP modify the UAP

        // check that the UAP is empty
        assertTrue(m_uap.isEmpty());

        final Ci001_010_DataSourceIdentifier item_src = new Ci001_010_DataSourceIdentifier();
        // link the uap to the item
        item_src.setUAPFRN(this, 10);
        // set the item
        item_src.setSAC((short) 244);
        item_src.setSIC((short) 243);

        assertEquals(item_src.isEmpty(), false);
        // verify that the UAP has been changed: bit 10 high (10 startingfrom 0)
        assertEquals(m_uap.to_string(), "00000001 00100000");

        // Copy
        Ci001_010_DataSourceIdentifier item_dst = new Ci001_010_DataSourceIdentifier(item_src);

        // verify the content of SAC
        assertEquals(item_dst.getSAC(), 244);
        // verify the content of SIC
        assertEquals(item_dst.getSIC(), 243);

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

        assertTrue(Ci001_010_DataSourceIdentifier.mandatory());

    }

}
