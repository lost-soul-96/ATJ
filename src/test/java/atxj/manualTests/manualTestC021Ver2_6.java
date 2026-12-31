
// TYPE Fixed

package atxj.manualTests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import atxj.categories.C021Ver2_6.C021Ver2_6;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.Uap;
import atxj.common.UapBasedParent;
import atxj.utils.utils;

public class manualTestC021Ver2_6 {

        protected byte[] m_cat021_data_block = {
                        (byte) 0x15, (byte) 0x00, (byte) 0x63, (byte) 0xf3, (byte) 0x1f, (byte) 0xfb, (byte) 0x6b,
                        (byte) 0xd3,
                        (byte) 0xa7, (byte) 0x04, (byte) 0x62, (byte) 0x6c, (byte) 0x01, (byte) 0x04, (byte) 0x0f,
                        (byte) 0x35,
                        (byte) 0x00, (byte) 0x13, (byte) 0x48, (byte) 0x94, (byte) 0x44, (byte) 0x03, (byte) 0x80,
                        (byte) 0x15,
                        (byte) 0xf0, (byte) 0x3d, (byte) 0x6a, (byte) 0x4b, (byte) 0x4b, (byte) 0xfc, (byte) 0x66,
                        (byte) 0x33,
                        (byte) 0x0e, (byte) 0x89, (byte) 0xff, (byte) 0x4b, (byte) 0xfc, (byte) 0x4a, (byte) 0x25,
                        (byte) 0x0a,
                        (byte) 0x36, (byte) 0xff, (byte) 0x03, (byte) 0x20, (byte) 0x51, (byte) 0xf7, (byte) 0x15,
                        (byte) 0xb0,
                        (byte) 0x12, (byte) 0x0f, (byte) 0xe9, (byte) 0x00, (byte) 0xd4, (byte) 0x40, (byte) 0x7f,
                        (byte) 0x33,
                        (byte) 0x04, (byte) 0x4a, (byte) 0x0d, (byte) 0x0e, (byte) 0x4b, (byte) 0xfc, (byte) 0x72,
                        (byte) 0x14,
                        (byte) 0x94, (byte) 0xf8, (byte) 0xde, (byte) 0x08, (byte) 0x20, (byte) 0x01, (byte) 0xc0,
                        (byte) 0x78,
                        (byte) 0x00, (byte) 0x1a, (byte) 0x00, (byte) 0x16, (byte) 0xf3, (byte) 0xc3, (byte) 0x59,
                        (byte) 0x00,
                        (byte) 0x16, (byte) 0x00, (byte) 0x05, (byte) 0x16, (byte) 0x03, (byte) 0x00, (byte) 0x01,
                        (byte) 0x03,
                        (byte) 0x03, (byte) 0x05, (byte) 0x03, (byte) 0x08, (byte) 0xe4, (byte) 0x08, (byte) 0x10,
                        (byte) 0x04,
                        (byte) 0x18, (byte) 0xc0, (byte) 0x00

        };

        // You can remove any or all of the following functions if their bodies would
        // be empty.

        public manualTestC021Ver2_6() {

        }

        public byte[] removeCatAndLength(byte[] data_block) {
                return Arrays.copyOfRange(data_block, 3, data_block.length);
        }

        // Class members declared here can be used by all tests in the test suite
        // for Foo.

        @Test
        @DisplayName("Version")
        public void version() {
                // check that the empty item can not be serialized
                final C021Ver2_6 item = new C021Ver2_6();

                assertEquals(item.getCategory(), 21);
                assertEquals(item.getVersion(), 2);
                assertEquals(item.getRelease(), 6);

                assertEquals(item.getCategoryAndVersion(), "Cat 021 Ver 2.6");
        }

        ///////////////////////////////////////////////////////////
        @Test
        @DisplayName("empty method")
        public void emptyTest() {
                // check that the empty item can not be serialized
                final C021Ver2_6 item = new C021Ver2_6();

                // check the item: empty
                assertEquals(item.isEmpty(), true);

                AtxjArrayOutputStream str = new AtxjArrayOutputStream(200);
                int len = 0;
                len = item.serialize(str);

                // check that the returned length is 0
                assertEquals(len, 0);

                // check that the item is still empty
                assertEquals(item.isEmpty(), true);

        }

        @Test
        @DisplayName("empty methodII")
        public void emptyTestII() {
                // check that the empty item can not be serialized
                final C021Ver2_6 item = new C021Ver2_6();

                assertFalse(item.is010Set());
                assertFalse(item.is040Set());
                assertFalse(item.is161Set());
                assertFalse(item.is015Set());
                assertFalse(item.is071Set());
                assertFalse(item.is130Set());
                assertFalse(item.is131Set());
                assertFalse(item.isFX1Set());

                assertFalse(item.is072Set());
                assertFalse(item.is150Set());
                assertFalse(item.is151Set());
                assertFalse(item.is080Set());
                assertFalse(item.is073Set());
                assertFalse(item.is074Set());
                assertFalse(item.is075Set());
                assertFalse(item.isFX2Set());

                assertFalse(item.is076Set());
                assertFalse(item.is140Set());
                assertFalse(item.is090Set());
                assertFalse(item.is210Set());
                assertFalse(item.is070Set());
                assertFalse(item.is230Set());
                assertFalse(item.is145Set());
                assertFalse(item.isFX3Set());

                assertFalse(item.is152Set());
                assertFalse(item.is200Set());
                assertFalse(item.is155Set());
                assertFalse(item.is157Set());
                assertFalse(item.is160Set());
                assertFalse(item.is165Set());
                assertFalse(item.is077Set());
                assertFalse(item.isFX4Set());

                assertFalse(item.is170Set());
                assertFalse(item.is020Set());
                assertFalse(item.is220Set());
                assertFalse(item.is146Set());
                assertFalse(item.is148Set());
                assertFalse(item.is110Set());
                assertFalse(item.is016Set());
                assertFalse(item.isFX5Set());

                assertFalse(item.is008Set());
                assertFalse(item.is271Set());
                assertFalse(item.is132Set());
                assertFalse(item.is250Set());
                assertFalse(item.is260Set());
                assertFalse(item.is400Set());
                assertFalse(item.is295Set());
                assertFalse(item.isFX6Set());

                assertFalse(item.isRESet());
                assertFalse(item.isSPSet());
                assertFalse(item.isFX7Set());

        }

        ///////////////////////////////////////////////////////////
        @Test
        @DisplayName("copy constructor method")
        public void constructorTest() {
                final C021Ver2_6 item = new C021Ver2_6();
                byte[] input_data = removeCatAndLength(m_cat021_data_block);
                AtxjArrayInputStream input_stream = new AtxjArrayInputStream(input_data);
                int expectedLength = input_data.length;
                assertEquals(expectedLength, item.unserialize(input_stream));

                final C021Ver2_6 item_dst = new C021Ver2_6(item);

                // Write the item to the output stream
                AtxjArrayOutputStream output_stream = new AtxjArrayOutputStream(expectedLength);
                assertEquals(expectedLength, item_dst.serialize(output_stream));

                // Check that the output stream is equal to the original input stream
                assertArrayEquals(input_data, output_stream.toByteArray());

                item.clear();
                item_dst.clear();
                // End test for SA
        }

        ///////////////////////////////////////////////////////////
        @Test
        @DisplayName("uap methods")
        public void uapTest() {
                final C021Ver2_6 item = new C021Ver2_6();

        }

        ///////////////////////////////////////////////////////////
        @Test
        @DisplayName("serialize methods")
        public void serializeTest() {
                final C021Ver2_6 item = new C021Ver2_6();
                byte[] input_data = removeCatAndLength(m_cat021_data_block);

                AtxjArrayInputStream input_stream = new AtxjArrayInputStream(input_data);
                int expectedLength = input_data.length;

                // Read the item from the input stream
                assertEquals(expectedLength, item.unserialize(input_stream));

                // Write the item to the output stream
                AtxjArrayOutputStream output_stream = new AtxjArrayOutputStream(expectedLength);
                assertEquals(expectedLength, item.serialize(output_stream));

                // Check that the output stream is equal to the original input stream
                assertArrayEquals(input_data, output_stream.toByteArray());

                // serialize errors: destination stream too short
                for (int removedBytes = 1; removedBytes < expectedLength; removedBytes++) {
                        AtxjArrayOutputStream shorten_output_stream = new AtxjArrayOutputStream(
                                        input_data.length - removedBytes);
                        // always returns error (-1)
                        assertEquals(-1, item.serialize(shorten_output_stream));
                }

                // unserialize errors: input stream too short
                for (int removedBytes = 1; removedBytes < expectedLength; removedBytes++) {
                        byte[] shorten_input_data = Arrays.copyOfRange(input_data, 0, input_data.length - removedBytes);
                        AtxjArrayInputStream shorten_input_stream = new AtxjArrayInputStream(shorten_input_data);
                        // always returns error (-1)
                        assertEquals(-1, item.unserialize(shorten_input_stream));
                }

        }

        ///////////////////////////////////////////////////////////
        @Test
        @DisplayName("unserialize methods")
        public void unserializeTest() {
                final C021Ver2_6 item = new C021Ver2_6();
                byte[] input_data = removeCatAndLength(m_cat021_data_block);
                AtxjArrayInputStream input_stream = new AtxjArrayInputStream(input_data);
                int expectedLength = input_data.length;
                assertEquals(expectedLength, item.unserialize(input_stream));

                // i010
                assertEquals(98, item.i010.getSAC());
                assertEquals(108, item.i010.getSIC());

                // i040
                assertEquals(item.i040.isEmpty(), false);
                assertEquals(item.i040.getATP(), 0);
                assertEquals(item.i040.getARC(), 0);
                assertEquals(item.i040.getRC(), 0);
                assertEquals(item.i040.getRAB(), 0);

                assertEquals(item.i040.getDCR(), 0);
                assertEquals(item.i040.getGBS(), 0);
                assertEquals(item.i040.getSIM(), 0);
                assertEquals(item.i040.getTST(), 0);
                assertEquals(item.i040.getSAA(), 0);
                assertEquals(item.i040.getCL(), 2);

                assertEquals(item.i040.getSpare1(), 0);
                assertEquals(item.i040.getLLC(), 0);
                assertEquals(item.i040.getIPC(), 0);
                assertEquals(item.i040.getNOGO(), 0);
                assertEquals(item.i040.getCPR(), 0);
                assertEquals(item.i040.getLDPJ(), 0);
                assertEquals(item.i040.getRCF(), 0);

                assertEquals(item.i040.getTbcEp(), 0);
                assertEquals(item.i040.getTbcValue(), 0);

                // check the value of FX bits
                assertEquals(item.i040.isFX1Set(), true);
                assertEquals(item.i040.isFX2Set(), false);
                assertEquals(item.i040.isFX3Set(), false);

                // i161
                assertEquals(item.i161.getTrackN(), 0x0f35);

                // i015
                assertEquals(item.i015.getSI(), 0);

                // i131
                assertEquals(item.i131.getLat(), 0x13489444);
                assertEquals(item.i131.getLon(), 0x038015f0);

                // i080
                assertEquals(item.i080.getTAddr(), 0x3d6a4b);

                // i073
                assertEquals(item.i073.getTimeReceptionPosition(), 0x4bfc66);

                // i074
                assertEquals(item.i074.getFSI(), 0);
                assertEquals(item.i074.getTimeReceptionPositionHighprecision(), 0x330e89ff);

                // i075
                assertEquals(item.i075.getTimeReceptionVelocity(), 0x4bfc4a);

                // i076
                assertEquals(item.i076.getFSI(), 0);
                assertEquals(item.i076.getTimeReceptionVelocityHighprecision(), 0x250a36ff);

                // i140
                assertEquals(item.i140.getGeometricHeight(), 0x0320);

                // i090
                assertEquals(item.i090.getNucrOrNacv(), 2);
                assertEquals(item.i090.getNucpOrNic(), 8);
                assertEquals(item.i090.isFX1Set(), true);
                assertEquals(item.i090.getNICbaro(), 1);
                assertEquals(item.i090.getSIL(), 3);
                assertEquals(item.i090.getNACp(), 0xb);
                assertEquals(item.i090.isFX2Set(), true);
                assertEquals(item.i090.getSpare1(), 0);
                assertEquals(item.i090.getSILS(), 0);
                assertEquals(item.i090.getSDA(), 2);

                assertEquals(item.i090.getGVA(), 0x2);
                assertEquals(item.i090.isFX3Set(), true);
                assertEquals(item.i090.getPIC(), 0xb);
                assertEquals(item.i090.getSpare2(), 0x0);
                assertEquals(item.i090.isFX4Set(), false);

                // i210
                assertEquals(item.i210.getSpare1(), 0);
                assertEquals(item.i210.getVNS(), 0);
                assertEquals(item.i210.getVN(), 2);
                assertEquals(item.i210.getLTT(), 2);

                // i070
                assertEquals(item.i070.getSpare1(), 0);
                assertEquals(item.i070.getMode3A(), 07751);

                // i145
                assertEquals(item.i145.getFL(), 0xd4);

                // i200
                assertEquals(item.i200.getICF(), 0);
                assertEquals(item.i200.getLNAV(), 1);
                assertEquals(item.i200.getME(), 0);
                assertEquals(item.i200.getPS(), 0);
                assertEquals(item.i200.getSS(), 0);

                // i155
                assertEquals(item.i155.getRE(), 0);
                assertEquals(item.i155.getBVR(), 0xffffff33);

                // i160
                assertEquals(item.i160.getRE(), 0);
                assertEquals(item.i160.getGS(), 0x44a);
                assertEquals(item.i160.getTA(), 0xd0e);

                // i077
                assertEquals(item.i077.getTimeReportTransmission(), 0x4bfc72);

                // i170
                assertArrayEquals(item.i170.getTI(), utils.hexString2ByteArray("14 94 f8 de 08 20"));

                // i020
                assertEquals(item.i020.getECAT(), 1);

                // i146
                assertEquals(item.i146.getSAS(), 1);
                assertEquals(item.i146.getSource(), 2);
                assertEquals(item.i146.getAlt(), 0x0078);

                // i016
                assertEquals(item.i016.getRP(), 0);

                // i008
                assertEquals(item.i008.getRA(), 0);
                assertEquals(item.i008.getTC(), 0);
                assertEquals(item.i008.getTS(), 1);
                assertEquals(item.i008.getARV(), 1);
                assertEquals(item.i008.getCdtiA(), 0);
                assertEquals(item.i008.getNotTcas(), 1);
                assertEquals(item.i008.getSA(), 0);

                // i132
                assertEquals(item.i132.getMAM(), 0);

                // i400
                assertEquals(item.i400.getRID(), 0x16);

                // i295
                assertEquals(item.i295.AOS.getAOS(), 0x16);
                assertEquals(item.i295.TRD.getTRD(), 0);
                assertEquals(item.i295.M3A.getM3A(), 5);
                assertEquals(item.i295.QI.getQI(), 0x16);
                assertEquals(item.i295.GH.getGH(), 3);

                assertEquals(item.i295.FL.getFL(), 0);
                assertEquals(item.i295.SAL.getSAL(), 1);
                assertEquals(item.i295.BVR.getBVR(), 3);

                assertEquals(item.i295.GV.getGV(), 3);
                assertEquals(item.i295.TID.getTID(), 5);
                assertEquals(item.i295.TS.getTS(), 3);

                // RE
                assertEquals(item.RE.BPS.getSpare1(), 0);
                assertEquals(item.RE.BPS.getBPS(), 0x810);

                assertEquals(item.RE.SelH.getSpare2(), 0);
                assertEquals(item.RE.SelH.getHRD(), 0);
                assertEquals(item.RE.SelH.getStat(), 1);
                assertEquals(item.RE.SelH.getSelH(), 0x18);

                assertEquals(item.RE.NAV.getAP(), 0x1);
                assertEquals(item.RE.NAV.getVN(), 0x1);
                assertEquals(item.RE.NAV.getAH(), 0x0);
                assertEquals(item.RE.NAV.getAM(), 0x0);
                assertEquals(item.RE.NAV.getSpare3(), 0x0);

                assertEquals(item.RE.STA.getES(), 0x0);
                assertEquals(item.RE.STA.getUAT(), 0x0);
                assertEquals(item.RE.STA.getRceEp(), 0x0);
                assertEquals(item.RE.STA.getRceValue(), 0x0);
                assertEquals(item.RE.STA.getRrlEp(), 0x0);
                assertEquals(item.RE.STA.getRrlValue(), 0x0);
                assertEquals(item.RE.STA.isFX1Set(), false);

                // clean up
                item.clear();

        }

        ///////////////////////////////////////////////////////////
        @Test
        @DisplayName("assignment methods")
        public void assignmentTest() {
                final C021Ver2_6 item = new C021Ver2_6();
                byte[] input_data = removeCatAndLength(m_cat021_data_block);
                AtxjArrayInputStream input_stream = new AtxjArrayInputStream(input_data);
                int expectedLength = input_data.length;
                assertEquals(expectedLength, item.unserialize(input_stream));

                // new item
                final C021Ver2_6 item_dst = new C021Ver2_6();

                // copy item into item_dst
                item_dst.set(item);

                // Write the item to the output stream
                AtxjArrayOutputStream output_stream = new AtxjArrayOutputStream(expectedLength);
                assertEquals(expectedLength, item_dst.serialize(output_stream));

                // Check that the output stream is equal to the original input stream
                assertArrayEquals(input_data, output_stream.toByteArray());

                item.clear();
                item_dst.clear();
        }

        ///////////////////////////////////////////////////////////
        @Test
        @DisplayName("self assignment method")
        public void selfCopyTest() {
                final C021Ver2_6 item = new C021Ver2_6();
                byte[] input_data = removeCatAndLength(m_cat021_data_block);
                AtxjArrayInputStream input_stream = new AtxjArrayInputStream(input_data);
                int expectedLength = input_data.length;
                assertEquals(expectedLength, item.unserialize(input_stream));

                // self assignment
                item.set(item);

                // Write the item to the output stream
                AtxjArrayOutputStream output_stream = new AtxjArrayOutputStream(expectedLength);
                assertEquals(expectedLength, item.serialize(output_stream));

                // Check that the output stream is equal to the original input stream
                assertArrayEquals(input_data, output_stream.toByteArray());

                item.clear();
        }
}