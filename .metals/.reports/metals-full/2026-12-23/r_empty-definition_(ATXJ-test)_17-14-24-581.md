error id: file:///C:/Users/srosat/documents2/java/ATXJ/src/test/java/atxj/C010Ver1_1/tstCi010_245_TargetIdentification.java:atxj/categories/C010Ver1_1/Ci010_245_TargetIdentification#
file:///C:/Users/srosat/documents2/java/ATXJ/src/test/java/atxj/C010Ver1_1/tstCi010_245_TargetIdentification.java
empty definition using pc, found symbol in pc: atxj/categories/C010Ver1_1/Ci010_245_TargetIdentification#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 2756
uri: file:///C:/Users/srosat/documents2/java/ATXJ/src/test/java/atxj/C010Ver1_1/tstCi010_245_TargetIdentification.java
text:
```scala

// TYPE Fixed

package atxj.C010Ver1_1;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.Assert.assertFalse;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import atxj.categories.C010Ver1_1.Ci010_245_TargetIdentification;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.Uap;
import atxj.common.UapBasedParent;
import atxj.utils.utils;

public class tstCi010_245_TargetIdentification implements UapBasedParent {

        protected Uap m_uap = new Uap(32);

        protected byte[] m_string;
        protected byte[] m_zeroed_string;

        // You can remove any or all of the following functions if their bodies would
        // be empty.

        public tstCi010_245_TargetIdentification() {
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

        public boolean isUAPSet(int frn) {
                return (m_uap.getPosition(frn) != 0);
        }

        ///////////////////////////////////////////////////////////
        @Test
        @DisplayName("empty method")
        public void emptyTest() {
                // check that the empty item can not be serialized
                final Ci010_245_TargetIdentification item = new Ci010_245_TargetIdentification();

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
                final Ci010_245_Tar@@getIdentification item = new Ci010_245_TargetIdentification();
                item.setUAPFRN(this, 5);
                assertEquals(item.isEmpty(), true);

                // Test for STI
                // test for minimum value
                item.setSTI(0);
                assertEquals(item.getSTI(), 0);
                assertEquals(item.isEmpty(), false);
                // check that other fields are empty
                assertEquals(item.getSpare1(), 0);
                assertArrayEquals(item.getTId(), Arrays.copyOfRange(m_zeroed_string, 0, 7));
                // test for maximum value
                item.setSTI(3);
                assertEquals(item.getSTI(), 3);
                assertEquals(item.isEmpty(), false);
                // check that other fields are empty
                assertEquals(item.getSpare1(), 0);
                assertArrayEquals(item.getTId(), Arrays.copyOfRange(m_zeroed_string, 0, 7));

                item.clear();
                // End test for STI

                // Test for Spare1
                // test for minimum value
                item.setSpare1(0);
                assertEquals(item.getSpare1(), 0);
                assertEquals(item.isEmpty(), false);
                // check that other fields are empty
                assertEquals(item.getSTI(), 0);
                assertEquals(item.getTId(), 0);
                // test for maximum value
                item.setSpare1(63);
                assertEquals(item.getSpare1(), 63);
                assertEquals(item.isEmpty(), false);
                // check that other fields are empty
                assertEquals(item.getSTI(), 0);
                assertEquals(item.getTId(), 0);

                item.clear();
                // End test for Spare1

                // Test for TId
                item.setTId(Arrays.copyOfRange(m_string, 0, 6));
                assertArrayEquals(item.getTId(), Arrays.copyOfRange(m_string, 0, 6));
                assertEquals(item.isEmpty(), false);
                // check that other fields are empty
                assertEquals(item.getSTI(), 0);
                assertEquals(item.getSpare1(), 0);

                item.clear();
                // End test for TId

        }

        ///////////////////////////////////////////////////////////
        @Test
        @DisplayName("uap methods")
        public void uapTest() {
                // TEST 2
                // 1. verify that as setting a single field of the item the UAP is filled in
                // 2. each time the item is cleaned up, the UAP becomes empty
                final Ci010_245_TargetIdentification item = new Ci010_245_TargetIdentification();
                // Link the item to the UAP
                item.setUAPFRN(this, 5);
                // Verify that the item is empty
                assertEquals(item.isEmpty(), true);
                // Verify that uap is empty
                assertTrue(m_uap.to_string().isEmpty());

                // Test for STI
                // test for maximum value
                item.setSTI(3);
                assertEquals(item.getSTI(), 3);
                assertEquals(item.isEmpty(), false);
                // check that uap is not empty
                assertTrue(!m_uap.to_string().isEmpty());
                item.clear();
                // check that uap is empty
                assertTrue(m_uap.to_string().isEmpty());
                // End test for STI

                // Test for Spare1
                // test for maximum value
                item.setSpare1(63);
                assertEquals(item.getSpare1(), 63);
                assertEquals(item.isEmpty(), false);
                // check that uap is not empty
                assertTrue(!m_uap.to_string().isEmpty());
                item.clear();
                // check that uap is empty
                assertTrue(m_uap.to_string().isEmpty());
                // End test for Spare1

                // Test for TId
                item.setTId(Arrays.copyOfRange(m_string, 0, 6));
                assertTrue(Arrays.equals(item.getTId(), Arrays.copyOfRange(m_string, 0, 6)));
                assertEquals(item.isEmpty(), false);
                // check that uap is not empty
                assertTrue(!m_uap.to_string().isEmpty());
                item.clear();
                // check that uap is empty
                assertTrue(m_uap.to_string().isEmpty());
                // End test for TId

        }

        ///////////////////////////////////////////////////////////
        @Test
        @DisplayName("serialize methods")
        public void serializeTest() {
                // TEST 3
                final Ci010_245_TargetIdentification item = new Ci010_245_TargetIdentification();
                item.setUAPFRN(this, 5);
                assertEquals(item.isEmpty(), true);
                assertEquals(m_uap.isEmpty(), true);

                AtxjArrayOutputStream serial = new AtxjArrayOutputStream(1000);

                // serialize returns an empty string for an empty item
                item.serialize(serial);
                assertEquals(utils.byteArray2HexString(serial.toByteArray()), "");

                // Test for STI
                // test for maximum value
                item.setSTI(3);
                assertEquals(item.getSTI(), 3);
                assertEquals(item.isEmpty(), false);
                serial.reset();
                item.serialize(serial);
                assertEquals(utils.byteArray2HexString(serial.toByteArray()), "c0 00 00 00 00 00 00");
                item.clear();
                // End test for STI

                // Test for Spare1
                // test for maximum value
                item.setSpare1(63);
                assertEquals(item.getSpare1(), 63);
                assertEquals(item.isEmpty(), false);
                serial.reset();
                item.serialize(serial);
                assertEquals(utils.byteArray2HexString(serial.toByteArray()), "3f 00 00 00 00 00 00");
                item.clear();
                // End test for Spare1

                // Test for TId
                item.setTId(Arrays.copyOfRange(m_string, 0, 6));
                assertTrue(Arrays.equals(item.getTId(), Arrays.copyOfRange(m_string, 0, 6)));
                assertEquals(item.isEmpty(), false);
                serial.reset();
                item.serialize(serial);
                assertEquals(utils.byteArray2HexString(serial.toByteArray()), "00 ff ff ff ff ff ff");
                item.clear();
                // End test for TId

                // test for serialize overflow
                serial.reset();
                item.setTId(Arrays.copyOfRange(m_string, 0, 6));
                assertTrue(Arrays.equals(item.getTId(), Arrays.copyOfRange(m_string, 0, 6)));
                assertEquals(item.isEmpty(), false);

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
                final Ci010_245_TargetIdentification item = new Ci010_245_TargetIdentification();
                item.setUAPFRN(this, 5);

                // TEST 4
                byte[] src0 = utils.hexString2ByteArray("00 00 00 00 00 00 00");
                AtxjArrayInputStream atxjStream0 = new AtxjArrayInputStream(src0);
                int start_position0 = src0.length;
                // unserialize the item
                item.unserialize(atxjStream0);
                // verify that all the input string has been read
                assertEquals(start_position0, atxjStream0.count());
                // verify the content of STI
                assertEquals(item.getSTI(), 0);
                // verify the content of Spare1
                assertEquals(item.getSpare1(), 0);
                // verify the content of TId
                assertEquals(utils.byteArray2HexString(item.getTId()), "00 00 00 00 00 00");
                // verify that UAP has been set
                assertEquals(m_uap.isEmpty(), false);

                // read it again => overflow: all data have been already read
                assertEquals(item.unserialize(atxjStream0), -1);
                // clean up
                item.clear();

                byte[] src1 = utils.hexString2ByteArray("ff ff ff ff ff ff ff");
                AtxjArrayInputStream atxjStream1 = new AtxjArrayInputStream(src1);
                int start_position1 = src1.length;
                // unserialize the item
                item.unserialize(atxjStream1);
                // verify that all the input string has been read
                assertEquals(start_position1, atxjStream1.count());
                // verify the content of STI
                assertEquals(item.getSTI(), 3);
                // verify the content of Spare1
                assertEquals(item.getSpare1(), 63);
                // verify the content of TId
                assertEquals(utils.byteArray2HexString(item.getTId()), "ff ff ff ff ff ff");
                // verify that UAP has been set
                assertEquals(m_uap.isEmpty(), false);

                // read it again => overflow: all data have been already read
                assertEquals(item.unserialize(atxjStream1), -1);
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

                final Ci010_245_TargetIdentification item_src = new Ci010_245_TargetIdentification();
                // link the uap to the item
                item_src.setUAPFRN(this, 17);

                // set the item
                item_src.setSTI(3);
                item_src.setSpare1(62);
                item_src.setTId(utils.getByteArray(6, 0xff));

                assertEquals(item_src.isEmpty(), false);

                // verify that the UAP is changed: bit 17 high (17 starting from 0)
                String str = m_uap.to_string();
                assertEquals(str, "00000001 00000001 01000000");

                // destination item
                final Ci010_245_TargetIdentification item_dst = new Ci010_245_TargetIdentification();
                assertEquals(item_dst.isEmpty(), true);

                // assignment
                item_dst.set(item_src);

                // verify the correctness of the assignment
                // verify the content of STI
                assertEquals(item_dst.getSTI(), 3);
                // verify the content of Spare1
                assertEquals(item_dst.getSpare1(), 62);
                // verify the content of TId
                assertEquals(utils.byteArray2HexString(item_dst.getTId()), "ff ff ff ff ff ff");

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

                final Ci010_245_TargetIdentification item_src = new Ci010_245_TargetIdentification();
                // link the uap to the item
                item_src.setUAPFRN(this, 10);
                // set the item
                item_src.setSTI(3);
                item_src.setSpare1(52);
                item_src.setTId(utils.getByteArray(6, 0xff));

                assertEquals(item_src.isEmpty(), false);
                // verify that the UAP has been changed: bit 10 high (10 startingfrom 0)
                assertEquals(m_uap.to_string(), "00000001 00100000");

                // Copy
                Ci010_245_TargetIdentification item_dst = new Ci010_245_TargetIdentification(item_src);

                // verify the content of STI
                assertEquals(item_dst.getSTI(), 3);
                // verify the content of Spare1
                assertEquals(item_dst.getSpare1(), 52);
                // verify the content of TId
                assertEquals(utils.byteArray2HexString(item_dst.getTId()), "ff ff ff ff ff ff");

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
                assertFalse(Ci010_245_TargetIdentification.mandatory());

        }
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: atxj/categories/C010Ver1_1/Ci010_245_TargetIdentification#