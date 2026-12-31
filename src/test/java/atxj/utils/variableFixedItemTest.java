package atxj.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.Uap;
import atxj.common.UapBasedParent;
import java.util.Arrays;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class variableFixedItemTest implements UapBasedParent {

    protected Uap m_uap = new Uap(32);

    protected byte[] m_string;
    protected byte[] m_zeroed_string;

    // You can remove any or all of the following functions if their bodies would
    // be empty.

    public variableFixedItemTest() {
        m_string = new byte[255];
        Arrays.fill(m_string, (byte) 255);

        m_zeroed_string = new byte[255];

        Arrays.fill(m_string, (byte) 0);
    }

    // Class members declared here can be used by all tests in the test suite
    // for Foo.
    public void setFRN(int frn) {
        m_uap.setPosition(frn);
    }

    public void resetFRN(int frn) {
        m_uap.resetPosition(frn);
    }

    public boolean isUAPSet(int frn) {
        return (m_uap.getPosition(frn) != 0);
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("wrong construction")
    public void wrongConstructionTest() {

        boolean assertionCougth = false;
        try {
            // Wrong size in constructor
            final variableFixedItem item = new variableFixedItem(0);
        } catch (AssertionError e) {
            // handle exception
            assertionCougth = true;
        }

        assertTrue(assertionCougth);
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("copy constructor")
    public void copyConstructorTest() {

        final variableFixedItem item1 = new variableFixedItem(2);

        byte[] src0 = utils.hexString2ByteArray("00 01");
        AtxjArrayInputStream unserial0 = new AtxjArrayInputStream(src0);
        // unserialize the item
        item1.unserialize(unserial0);

        final variableFixedItem item2 = new variableFixedItem(item1);

        assertTrue(Arrays.equals(src0, item2.get()));
        assertTrue(Arrays.equals(item1.get(), item2.get()));
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("assignment")
    public void assignementTest() {

        final variableFixedItem item1 = new variableFixedItem(2);

        byte[] src0 = utils.hexString2ByteArray("00 01");
        AtxjArrayInputStream unserial0 = new AtxjArrayInputStream(src0);
        // unserialize the item
        item1.unserialize(unserial0);

        final variableFixedItem item2 = new variableFixedItem(2);

        item2.set(item1);

        assertTrue(Arrays.equals(src0, item2.get()));
        assertTrue(Arrays.equals(item1.get(), item2.get()));
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("assignment")
    public void wrongAssignementTest() {

        final variableFixedItem item1 = new variableFixedItem(2);

        byte[] src0 = utils.hexString2ByteArray("00 01");
        AtxjArrayInputStream unserial0 = new AtxjArrayInputStream(src0);
        // unserialize the item
        item1.unserialize(unserial0);

        final variableFixedItem item2 = new variableFixedItem(1);

        boolean assertionCougth = false;
        try {
            // Wrong size in assignment
            item2.set(item1);
        } catch (AssertionError e) {
            // handle exception
            assertionCougth = true;
        }

        assertTrue(assertionCougth);
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("serialize method")
    public void serializeTest() {

        final variableFixedItem item = new variableFixedItem(2);

        AtxjArrayOutputStream str = new AtxjArrayOutputStream(100);
        int len = item.serialize(str);

        byte[] tmp = str.toByteArray();

        assertEquals(len, 2);

        assertEquals(tmp[0], 0);
        assertEquals(tmp[1], 0);

        assertFalse(item.isFXSet());
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("serialize failure")
    public void serializeFailureTest() {

        // verify that after filling one field of the item the others remain set to 0
        final variableFixedItem item = new variableFixedItem(100);

        AtxjArrayOutputStream str = new AtxjArrayOutputStream(10);
        int len = item.serialize(str);
        assertEquals(len, -1);
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("unserialize methods")
    public void unserializeTest() {
        // Verify that the item can be correctly deserialized
        final variableFixedItem item = new variableFixedItem(2);

        //
        byte[] src0 = utils.hexString2ByteArray("00 01");
        AtxjArrayInputStream unserial0 = new AtxjArrayInputStream(src0);

        // unserialize the item
        item.unserialize(unserial0);
        assertTrue(item.isFXSet());
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("unserialize failure")
    public void unserializeFailureTest() {
        // Verify that the item can be correctly deserialized
        final variableFixedItem item = new variableFixedItem(3);

        //
        byte[] src0 = utils.hexString2ByteArray("00 01");
        AtxjArrayInputStream unserial0 = new AtxjArrayInputStream(src0);

        // unserialize the item
        int len = item.unserialize(unserial0);
        assertEquals(len, -1);
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("clear")
    public void clearTest() {
        // Verify that the item can be correctly deserialized
        final variableFixedItem item = new variableFixedItem(2);

        //
        byte[] src0 = utils.hexString2ByteArray("01 01");
        AtxjArrayInputStream unserial0 = new AtxjArrayInputStream(src0);

        // unserialize the item
        int len = item.unserialize(unserial0);
        assertEquals(len, 2);

        assertTrue(item.isFXSet());

        item.clear();
        assertFalse(item.isFXSet());
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("setFX")
    public void setFXTest() {
        // Verify that the item can be correctly deserialized
        final variableFixedItem item = new variableFixedItem(4);

        //
        byte[] src0 = utils.hexString2ByteArray("01 01 01 00");
        AtxjArrayInputStream unserial0 = new AtxjArrayInputStream(src0);

        // unserialize the item
        int len = item.unserialize(unserial0);
        assertEquals(len, 4);

        assertFalse(item.isFXSet());

        item.setFX();
        assertTrue(item.isFXSet());
    }

    // ///////////////////////////////////////////////////////////
    // @Test
    // @DisplayName("assignment methods")
    // public void assignmentTest() {
    // // TEST 5
    // // Verify that an assigned item does not inherit the capability
    // // of setting the UAP of the source item

    // // check that the UAP is empty
    // assertTrue(m_uap.empty());

    // final Ci001_010_DataSourceIdentifier item_src = new
    // Ci001_010_DataSourceIdentifier();
    // // link the uap to the item
    // item_src.setUAPFRN(this, 17);

    // // set the item
    // item_src.setSAC((short) 254);
    // item_src.setSIC((short) 253);

    // assertEquals(item_src.empty(), false);

    // // verify that the UAP is changed: bit 17 high (17 starting from 0)
    // String str = m_uap.to_string();
    // assertEquals(str, "00000001 00000001 01000000");

    // // destination item
    // final Ci001_010_DataSourceIdentifier item_dst = new
    // Ci001_010_DataSourceIdentifier();
    // assertEquals(item_dst.empty(), true);

    // // assignment
    // item_dst.set(item_src);

    // // verify the correctness of the assignment
    // // verify the content of SAC
    // assertEquals(item_dst.getSAC(), 254);
    // // verify the content of SIC
    // assertEquals(item_dst.getSIC(), 253);

    // assertEquals(item_dst.empty(), false);

    // // Verify that clearing the item_dst, the UAP does not change
    // item_dst.clear();

    // // verify that the UAP is not changed: bit 17 high (17 startingfrom 0)
    // assertEquals(m_uap.to_string(), "00000001 00000001 01000000");

    // ///////////////////////////////////////
    // // Assign to src an empty item
    // item_src.set(item_dst);
    // // verify that the uao has been cleared
    // assertEquals(m_uap.to_string(), "");

    // // // clear the item and verify that the UAP becomes empty
    // // item_src.clear();
    // // // verify that the UAP is not changed: bit 17 high
    // // assertEquals(m_uap.to_string(), "");
    // // assertTrue(m_uap.empty());

    // }

    // ///////////////////////////////////////////////////////////
    // @Test
    // @DisplayName("copy methods")
    // public void copyTest() {

    // // TEST 6
    // // Verify that a copy of an item linked to a UAP modify the UAP

    // // check that the UAP is empty
    // assertTrue(m_uap.empty());

    // final Ci001_010_DataSourceIdentifier item_src = new
    // Ci001_010_DataSourceIdentifier();
    // // link the uap to the item
    // item_src.setUAPFRN(this, 10);
    // // set the item
    // item_src.setSAC((short) 244);
    // item_src.setSIC((short) 243);

    // assertEquals(item_src.empty(), false);
    // // verify that the UAP has been changed: bit 10 high (10 startingfrom 0)
    // assertEquals(m_uap.to_string(), "00000001 00100000");

    // // Copy
    // Ci001_010_DataSourceIdentifier item_dst = new
    // Ci001_010_DataSourceIdentifier(item_src);

    // // verify the content of SAC
    // assertEquals(item_dst.getSAC(), 244);
    // // verify the content of SIC
    // assertEquals(item_dst.getSIC(), 243);

    // // verify that clearing the item_dst the UAP remains unchanged
    // item_dst.clear();
    // assertEquals(item_dst.empty(), true);

    // // UAP not changed
    // assertEquals(m_uap.to_string(), "00000001 00100000");

    // // clear the item src and verify that the UAP becomes empty
    // assertEquals(item_src.empty(), false);
    // item_src.clear();
    // // verify that the UAP now is empty
    // assertTrue(m_uap.to_string().isEmpty());
    // assertTrue(m_uap.empty());
    // }

}
