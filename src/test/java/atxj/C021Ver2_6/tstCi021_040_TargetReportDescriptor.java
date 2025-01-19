// TYPE Variable

package atxj.C021Ver2_6;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import atxj.categories.C021Ver2_6.Ci021_040_TargetReportDescriptor;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.Uap;
import atxj.common.UapBasedParent;
import atxj.utils.utils;

public class tstCi021_040_TargetReportDescriptor extends UapBasedParent {

        protected Uap m_uap = new Uap(32);

        protected byte[] m_string;
        protected byte[] m_zeroed_string;

        // You can remove any or all of the following functions if their bodies would
        // be empty.

        public tstCi021_040_TargetReportDescriptor() {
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
        @DisplayName("empty objects")
        public void emptyTest() {
                // check that the empty item can not be serialized
                final Ci021_040_TargetReportDescriptor item = new Ci021_040_TargetReportDescriptor();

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

                // copy construction of an empty item
                final Ci021_040_TargetReportDescriptor dst = new Ci021_040_TargetReportDescriptor(item);
                assertEquals(dst.isEmpty(), true);

        }

        ///////////////////////////////////////////////////////////
        @Test
        @DisplayName("set/get methods")
        public void setGetTest() {
                // TEST 1
                // verify that after filling one field of the item the others remain set to 0
                final Ci021_040_TargetReportDescriptor item = new Ci021_040_TargetReportDescriptor();
                // Link the item to the UAP
                item.setUAPFRN(this, 5);
                assertEquals(item.isEmpty(), true);
                // Verify that the item is empty
                assertEquals(item.isEmpty(), true);
                // Verify that uap is empty
                assertTrue(m_uap.to_string().isEmpty());

                // cotrollo degli Fx
                // TEST 1
                // Test for ATP
                // test for maximum value
                item.setATP(7);
                assertEquals(item.getATP(), 7);
                assertEquals(item.isEmpty(), false);
                // check that other fields are empty
                assertEquals(item.getARC(), 0);
                assertEquals(item.getRC(), 0);
                assertEquals(item.getRAB(), 0);
                assertEquals(item.getDCR(), 0);
                assertEquals(item.getGBS(), 0);
                assertEquals(item.getSIM(), 0);
                assertEquals(item.getTST(), 0);
                assertEquals(item.getSAA(), 0);
                assertEquals(item.getCL(), 0);
                assertEquals(item.getSpare1(), 0);
                assertEquals(item.getLLC(), 0);
                assertEquals(item.getIPC(), 0);
                assertEquals(item.getNOGO(), 0);
                assertEquals(item.getCPR(), 0);
                assertEquals(item.getLDPJ(), 0);
                assertEquals(item.getRCF(), 0);
                assertEquals(item.getTBC_EP(), 0);
                assertEquals(item.getTBC_VALUE(), 0);
                // check the value of FX bits
                assertEquals(item.isFX1Set(), 0);
                assertEquals(item.isFX2Set(), 0);
                assertEquals(item.isFX3Set(), 0);
                assertEquals(item.isFX4Set(), 0);

                item.clear();
                // End test for ATP

                // Test for ARC
                // test for maximum value
                item.setARC(3);
                assertEquals(item.getARC(), 3);
                assertEquals(item.isEmpty(), false);
                // check that other fields are empty
                assertEquals(item.getATP(), 0);
                assertEquals(item.getRC(), 0);
                assertEquals(item.getRAB(), 0);
                assertEquals(item.getDCR(), 0);
                assertEquals(item.getGBS(), 0);
                assertEquals(item.getSIM(), 0);
                assertEquals(item.getTST(), 0);
                assertEquals(item.getSAA(), 0);
                assertEquals(item.getCL(), 0);
                assertEquals(item.getSpare1(), 0);
                assertEquals(item.getLLC(), 0);
                assertEquals(item.getIPC(), 0);
                assertEquals(item.getNOGO(), 0);
                assertEquals(item.getCPR(), 0);
                assertEquals(item.getLDPJ(), 0);
                assertEquals(item.getRCF(), 0);
                assertEquals(item.getTBC_EP(), 0);
                assertEquals(item.getTBC_VALUE(), 0);
                // check the value of FX bits
                assertEquals(item.isFX1Set(), 0);
                assertEquals(item.isFX2Set(), 0);
                assertEquals(item.isFX3Set(), 0);
                assertEquals(item.isFX4Set(), 0);

                item.clear();
                // End test for ARC

                // Test for RC
                // test for maximum value
                item.setRC(1);
                assertEquals(item.getRC(), 1);
                assertEquals(item.isEmpty(), false);
                // check that other fields are empty
                assertEquals(item.getATP(), 0);
                assertEquals(item.getARC(), 0);
                assertEquals(item.getRAB(), 0);
                assertEquals(item.getDCR(), 0);
                assertEquals(item.getGBS(), 0);
                assertEquals(item.getSIM(), 0);
                assertEquals(item.getTST(), 0);
                assertEquals(item.getSAA(), 0);
                assertEquals(item.getCL(), 0);
                assertEquals(item.getSpare1(), 0);
                assertEquals(item.getLLC(), 0);
                assertEquals(item.getIPC(), 0);
                assertEquals(item.getNOGO(), 0);
                assertEquals(item.getCPR(), 0);
                assertEquals(item.getLDPJ(), 0);
                assertEquals(item.getRCF(), 0);
                assertEquals(item.getTBC_EP(), 0);
                assertEquals(item.getTBC_VALUE(), 0);
                // check the value of FX bits
                assertEquals(item.isFX1Set(), 0);
                assertEquals(item.isFX2Set(), 0);
                assertEquals(item.isFX3Set(), 0);
                assertEquals(item.isFX4Set(), 0);

                item.clear();
                // End test for RC

                // Test for RAB
                // test for maximum value
                item.setRAB(1);
                assertEquals(item.getRAB(), 1);
                assertEquals(item.isEmpty(), false);
                // check that other fields are empty
                assertEquals(item.getATP(), 0);
                assertEquals(item.getARC(), 0);
                assertEquals(item.getRC(), 0);
                assertEquals(item.getDCR(), 0);
                assertEquals(item.getGBS(), 0);
                assertEquals(item.getSIM(), 0);
                assertEquals(item.getTST(), 0);
                assertEquals(item.getSAA(), 0);
                assertEquals(item.getCL(), 0);
                assertEquals(item.getSpare1(), 0);
                assertEquals(item.getLLC(), 0);
                assertEquals(item.getIPC(), 0);
                assertEquals(item.getNOGO(), 0);
                assertEquals(item.getCPR(), 0);
                assertEquals(item.getLDPJ(), 0);
                assertEquals(item.getRCF(), 0);
                assertEquals(item.getTBC_EP(), 0);
                assertEquals(item.getTBC_VALUE(), 0);
                // check the value of FX bits
                assertEquals(item.isFX1Set(), 0);
                assertEquals(item.isFX2Set(), 0);
                assertEquals(item.isFX3Set(), 0);
                assertEquals(item.isFX4Set(), 0);

                item.clear();
                // End test for RAB

                // Test for DCR
                // test for maximum value
                item.setDCR(1);
                assertEquals(item.getDCR(), 1);
                assertEquals(item.isEmpty(), false);
                // check that other fields are empty
                assertEquals(item.getATP(), 0);
                assertEquals(item.getARC(), 0);
                assertEquals(item.getRC(), 0);
                assertEquals(item.getRAB(), 0);
                assertEquals(item.getGBS(), 0);
                assertEquals(item.getSIM(), 0);
                assertEquals(item.getTST(), 0);
                assertEquals(item.getSAA(), 0);
                assertEquals(item.getCL(), 0);
                assertEquals(item.getSpare1(), 0);
                assertEquals(item.getLLC(), 0);
                assertEquals(item.getIPC(), 0);
                assertEquals(item.getNOGO(), 0);
                assertEquals(item.getCPR(), 0);
                assertEquals(item.getLDPJ(), 0);
                assertEquals(item.getRCF(), 0);
                assertEquals(item.getTBC_EP(), 0);
                assertEquals(item.getTBC_VALUE(), 0);
                // check the value of FX bits
                assertEquals(item.isFX1Set(), 1);
                assertEquals(item.isFX2Set(), 0);
                assertEquals(item.isFX3Set(), 0);
                assertEquals(item.isFX4Set(), 0);

                item.clear();
                // End test for DCR

                // Test for GBS
                // test for maximum value
                item.setGBS(1);
                assertEquals(item.getGBS(), 1);
                assertEquals(item.isEmpty(), false);
                // check that other fields are empty
                assertEquals(item.getATP(), 0);
                assertEquals(item.getARC(), 0);
                assertEquals(item.getRC(), 0);
                assertEquals(item.getRAB(), 0);
                assertEquals(item.getDCR(), 0);
                assertEquals(item.getSIM(), 0);
                assertEquals(item.getTST(), 0);
                assertEquals(item.getSAA(), 0);
                assertEquals(item.getCL(), 0);
                assertEquals(item.getSpare1(), 0);
                assertEquals(item.getLLC(), 0);
                assertEquals(item.getIPC(), 0);
                assertEquals(item.getNOGO(), 0);
                assertEquals(item.getCPR(), 0);
                assertEquals(item.getLDPJ(), 0);
                assertEquals(item.getRCF(), 0);
                assertEquals(item.getTBC_EP(), 0);
                assertEquals(item.getTBC_VALUE(), 0);
                // check the value of FX bits
                assertEquals(item.isFX1Set(), 1);
                assertEquals(item.isFX2Set(), 0);
                assertEquals(item.isFX3Set(), 0);
                assertEquals(item.isFX4Set(), 0);

                item.clear();
                // End test for GBS

                // Test for SIM
                // test for maximum value
                item.setSIM(1);
                assertEquals(item.getSIM(), 1);
                assertEquals(item.isEmpty(), false);
                // check that other fields are empty
                assertEquals(item.getATP(), 0);
                assertEquals(item.getARC(), 0);
                assertEquals(item.getRC(), 0);
                assertEquals(item.getRAB(), 0);
                assertEquals(item.getDCR(), 0);
                assertEquals(item.getGBS(), 0);
                assertEquals(item.getTST(), 0);
                assertEquals(item.getSAA(), 0);
                assertEquals(item.getCL(), 0);
                assertEquals(item.getSpare1(), 0);
                assertEquals(item.getLLC(), 0);
                assertEquals(item.getIPC(), 0);
                assertEquals(item.getNOGO(), 0);
                assertEquals(item.getCPR(), 0);
                assertEquals(item.getLDPJ(), 0);
                assertEquals(item.getRCF(), 0);
                assertEquals(item.getTBC_EP(), 0);
                assertEquals(item.getTBC_VALUE(), 0);
                // check the value of FX bits
                assertEquals(item.isFX1Set(), 1);
                assertEquals(item.isFX2Set(), 0);
                assertEquals(item.isFX3Set(), 0);
                assertEquals(item.isFX4Set(), 0);

                item.clear();
                // End test for SIM

                // Test for TST
                // test for maximum value
                item.setTST(1);
                assertEquals(item.getTST(), 1);
                assertEquals(item.isEmpty(), false);
                // check that other fields are empty
                assertEquals(item.getATP(), 0);
                assertEquals(item.getARC(), 0);
                assertEquals(item.getRC(), 0);
                assertEquals(item.getRAB(), 0);
                assertEquals(item.getDCR(), 0);
                assertEquals(item.getGBS(), 0);
                assertEquals(item.getSIM(), 0);
                assertEquals(item.getSAA(), 0);
                assertEquals(item.getCL(), 0);
                assertEquals(item.getSpare1(), 0);
                assertEquals(item.getLLC(), 0);
                assertEquals(item.getIPC(), 0);
                assertEquals(item.getNOGO(), 0);
                assertEquals(item.getCPR(), 0);
                assertEquals(item.getLDPJ(), 0);
                assertEquals(item.getRCF(), 0);
                assertEquals(item.getTBC_EP(), 0);
                assertEquals(item.getTBC_VALUE(), 0);
                // check the value of FX bits
                assertEquals(item.isFX1Set(), 1);
                assertEquals(item.isFX2Set(), 0);
                assertEquals(item.isFX3Set(), 0);
                assertEquals(item.isFX4Set(), 0);

                item.clear();
                // End test for TST

                // Test for SAA
                // test for maximum value
                item.setSAA(1);
                assertEquals(item.getSAA(), 1);
                assertEquals(item.isEmpty(), false);
                // check that other fields are empty
                assertEquals(item.getATP(), 0);
                assertEquals(item.getARC(), 0);
                assertEquals(item.getRC(), 0);
                assertEquals(item.getRAB(), 0);
                assertEquals(item.getDCR(), 0);
                assertEquals(item.getGBS(), 0);
                assertEquals(item.getSIM(), 0);
                assertEquals(item.getTST(), 0);
                assertEquals(item.getCL(), 0);
                assertEquals(item.getSpare1(), 0);
                assertEquals(item.getLLC(), 0);
                assertEquals(item.getIPC(), 0);
                assertEquals(item.getNOGO(), 0);
                assertEquals(item.getCPR(), 0);
                assertEquals(item.getLDPJ(), 0);
                assertEquals(item.getRCF(), 0);
                assertEquals(item.getTBC_EP(), 0);
                assertEquals(item.getTBC_VALUE(), 0);
                // check the value of FX bits
                assertEquals(item.isFX1Set(), 1);
                assertEquals(item.isFX2Set(), 0);
                assertEquals(item.isFX3Set(), 0);
                assertEquals(item.isFX4Set(), 0);

                item.clear();
                // End test for SAA

                // Test for CL
                // test for maximum value
                item.setCL(3);
                assertEquals(item.getCL(), 3);
                assertEquals(item.isEmpty(), false);
                // check that other fields are empty
                assertEquals(item.getATP(), 0);
                assertEquals(item.getARC(), 0);
                assertEquals(item.getRC(), 0);
                assertEquals(item.getRAB(), 0);
                assertEquals(item.getDCR(), 0);
                assertEquals(item.getGBS(), 0);
                assertEquals(item.getSIM(), 0);
                assertEquals(item.getTST(), 0);
                assertEquals(item.getSAA(), 0);
                assertEquals(item.getSpare1(), 0);
                assertEquals(item.getLLC(), 0);
                assertEquals(item.getIPC(), 0);
                assertEquals(item.getNOGO(), 0);
                assertEquals(item.getCPR(), 0);
                assertEquals(item.getLDPJ(), 0);
                assertEquals(item.getRCF(), 0);
                assertEquals(item.getTBC_EP(), 0);
                assertEquals(item.getTBC_VALUE(), 0);
                // check the value of FX bits
                assertEquals(item.isFX1Set(), 1);
                assertEquals(item.isFX2Set(), 0);
                assertEquals(item.isFX3Set(), 0);
                assertEquals(item.isFX4Set(), 0);

                item.clear();
                // End test for CL

                // Test for Spare1
                // test for maximum value
                item.setSpare1(1);
                assertEquals(item.getSpare1(), 1);
                assertEquals(item.isEmpty(), false);
                // check that other fields are empty
                assertEquals(item.getATP(), 0);
                assertEquals(item.getARC(), 0);
                assertEquals(item.getRC(), 0);
                assertEquals(item.getRAB(), 0);
                assertEquals(item.getDCR(), 0);
                assertEquals(item.getGBS(), 0);
                assertEquals(item.getSIM(), 0);
                assertEquals(item.getTST(), 0);
                assertEquals(item.getSAA(), 0);
                assertEquals(item.getCL(), 0);
                assertEquals(item.getLLC(), 0);
                assertEquals(item.getIPC(), 0);
                assertEquals(item.getNOGO(), 0);
                assertEquals(item.getCPR(), 0);
                assertEquals(item.getLDPJ(), 0);
                assertEquals(item.getRCF(), 0);
                assertEquals(item.getTBC_EP(), 0);
                assertEquals(item.getTBC_VALUE(), 0);
                // check the value of FX bits
                assertEquals(item.isFX1Set(), 1);
                assertEquals(item.isFX2Set(), 1);
                assertEquals(item.isFX3Set(), 0);
                assertEquals(item.isFX4Set(), 0);

                item.clear();
                // End test for Spare1

                // Test for LLC
                // test for maximum value
                item.setLLC(1);
                assertEquals(item.getLLC(), 1);
                assertEquals(item.isEmpty(), false);
                // check that other fields are empty
                assertEquals(item.getATP(), 0);
                assertEquals(item.getARC(), 0);
                assertEquals(item.getRC(), 0);
                assertEquals(item.getRAB(), 0);
                assertEquals(item.getDCR(), 0);
                assertEquals(item.getGBS(), 0);
                assertEquals(item.getSIM(), 0);
                assertEquals(item.getTST(), 0);
                assertEquals(item.getSAA(), 0);
                assertEquals(item.getCL(), 0);
                assertEquals(item.getSpare1(), 0);
                assertEquals(item.getIPC(), 0);
                assertEquals(item.getNOGO(), 0);
                assertEquals(item.getCPR(), 0);
                assertEquals(item.getLDPJ(), 0);
                assertEquals(item.getRCF(), 0);
                assertEquals(item.getTBC_EP(), 0);
                assertEquals(item.getTBC_VALUE(), 0);
                // check the value of FX bits
                assertEquals(item.isFX1Set(), 1);
                assertEquals(item.isFX2Set(), 1);
                assertEquals(item.isFX3Set(), 0);
                assertEquals(item.isFX4Set(), 0);

                item.clear();
                // End test for LLC

                // Test for IPC
                // test for maximum value
                item.setIPC(1);
                assertEquals(item.getIPC(), 1);
                assertEquals(item.isEmpty(), false);
                // check that other fields are empty
                assertEquals(item.getATP(), 0);
                assertEquals(item.getARC(), 0);
                assertEquals(item.getRC(), 0);
                assertEquals(item.getRAB(), 0);
                assertEquals(item.getDCR(), 0);
                assertEquals(item.getGBS(), 0);
                assertEquals(item.getSIM(), 0);
                assertEquals(item.getTST(), 0);
                assertEquals(item.getSAA(), 0);
                assertEquals(item.getCL(), 0);
                assertEquals(item.getSpare1(), 0);
                assertEquals(item.getLLC(), 0);
                assertEquals(item.getNOGO(), 0);
                assertEquals(item.getCPR(), 0);
                assertEquals(item.getLDPJ(), 0);
                assertEquals(item.getRCF(), 0);
                assertEquals(item.getTBC_EP(), 0);
                assertEquals(item.getTBC_VALUE(), 0);
                // check the value of FX bits
                assertEquals(item.isFX1Set(), 1);
                assertEquals(item.isFX2Set(), 1);
                assertEquals(item.isFX3Set(), 0);
                assertEquals(item.isFX4Set(), 0);

                item.clear();
                // End test for IPC

                // Test for NOGO
                // test for maximum value
                item.setNOGO(1);
                assertEquals(item.getNOGO(), 1);
                assertEquals(item.isEmpty(), false);
                // check that other fields are empty
                assertEquals(item.getATP(), 0);
                assertEquals(item.getARC(), 0);
                assertEquals(item.getRC(), 0);
                assertEquals(item.getRAB(), 0);
                assertEquals(item.getDCR(), 0);
                assertEquals(item.getGBS(), 0);
                assertEquals(item.getSIM(), 0);
                assertEquals(item.getTST(), 0);
                assertEquals(item.getSAA(), 0);
                assertEquals(item.getCL(), 0);
                assertEquals(item.getSpare1(), 0);
                assertEquals(item.getLLC(), 0);
                assertEquals(item.getIPC(), 0);
                assertEquals(item.getCPR(), 0);
                assertEquals(item.getLDPJ(), 0);
                assertEquals(item.getRCF(), 0);
                assertEquals(item.getTBC_EP(), 0);
                assertEquals(item.getTBC_VALUE(), 0);
                // check the value of FX bits
                assertEquals(item.isFX1Set(), 1);
                assertEquals(item.isFX2Set(), 1);
                assertEquals(item.isFX3Set(), 0);
                assertEquals(item.isFX4Set(), 0);

                item.clear();
                // End test for NOGO

                // Test for CPR
                // test for maximum value
                item.setCPR(1);
                assertEquals(item.getCPR(), 1);
                assertEquals(item.isEmpty(), false);
                // check that other fields are empty
                assertEquals(item.getATP(), 0);
                assertEquals(item.getARC(), 0);
                assertEquals(item.getRC(), 0);
                assertEquals(item.getRAB(), 0);
                assertEquals(item.getDCR(), 0);
                assertEquals(item.getGBS(), 0);
                assertEquals(item.getSIM(), 0);
                assertEquals(item.getTST(), 0);
                assertEquals(item.getSAA(), 0);
                assertEquals(item.getCL(), 0);
                assertEquals(item.getSpare1(), 0);
                assertEquals(item.getLLC(), 0);
                assertEquals(item.getIPC(), 0);
                assertEquals(item.getNOGO(), 0);
                assertEquals(item.getLDPJ(), 0);
                assertEquals(item.getRCF(), 0);
                assertEquals(item.getTBC_EP(), 0);
                assertEquals(item.getTBC_VALUE(), 0);
                // check the value of FX bits
                assertEquals(item.isFX1Set(), 1);
                assertEquals(item.isFX2Set(), 1);
                assertEquals(item.isFX3Set(), 0);
                assertEquals(item.isFX4Set(), 0);

                item.clear();
                // End test for CPR

                // Test for LDPJ
                // test for maximum value
                item.setLDPJ(1);
                assertEquals(item.getLDPJ(), 1);
                assertEquals(item.isEmpty(), false);
                // check that other fields are empty
                assertEquals(item.getATP(), 0);
                assertEquals(item.getARC(), 0);
                assertEquals(item.getRC(), 0);
                assertEquals(item.getRAB(), 0);
                assertEquals(item.getDCR(), 0);
                assertEquals(item.getGBS(), 0);
                assertEquals(item.getSIM(), 0);
                assertEquals(item.getTST(), 0);
                assertEquals(item.getSAA(), 0);
                assertEquals(item.getCL(), 0);
                assertEquals(item.getSpare1(), 0);
                assertEquals(item.getLLC(), 0);
                assertEquals(item.getIPC(), 0);
                assertEquals(item.getNOGO(), 0);
                assertEquals(item.getCPR(), 0);
                assertEquals(item.getRCF(), 0);
                assertEquals(item.getTBC_EP(), 0);
                assertEquals(item.getTBC_VALUE(), 0);
                // check the value of FX bits
                assertEquals(item.isFX1Set(), 1);
                assertEquals(item.isFX2Set(), 1);
                assertEquals(item.isFX3Set(), 0);
                assertEquals(item.isFX4Set(), 0);

                item.clear();
                // End test for LDPJ

                // Test for RCF
                // test for maximum value
                item.setRCF(1);
                assertEquals(item.getRCF(), 1);
                assertEquals(item.isEmpty(), false);
                // check that other fields are empty
                assertEquals(item.getATP(), 0);
                assertEquals(item.getARC(), 0);
                assertEquals(item.getRC(), 0);
                assertEquals(item.getRAB(), 0);
                assertEquals(item.getDCR(), 0);
                assertEquals(item.getGBS(), 0);
                assertEquals(item.getSIM(), 0);
                assertEquals(item.getTST(), 0);
                assertEquals(item.getSAA(), 0);
                assertEquals(item.getCL(), 0);
                assertEquals(item.getSpare1(), 0);
                assertEquals(item.getLLC(), 0);
                assertEquals(item.getIPC(), 0);
                assertEquals(item.getNOGO(), 0);
                assertEquals(item.getCPR(), 0);
                assertEquals(item.getLDPJ(), 0);
                assertEquals(item.getTBC_EP(), 0);
                assertEquals(item.getTBC_VALUE(), 0);
                // check the value of FX bits
                assertEquals(item.isFX1Set(), 1);
                assertEquals(item.isFX2Set(), 1);
                assertEquals(item.isFX3Set(), 0);
                assertEquals(item.isFX4Set(), 0);

                item.clear();
                // End test for RCF

                // Test for TBC_EP
                // test for maximum value
                item.setTBC_EP(1);
                assertEquals(item.getTBC_EP(), 1);
                assertEquals(item.isEmpty(), false);
                // check that other fields are empty
                assertEquals(item.getATP(), 0);
                assertEquals(item.getARC(), 0);
                assertEquals(item.getRC(), 0);
                assertEquals(item.getRAB(), 0);
                assertEquals(item.getDCR(), 0);
                assertEquals(item.getGBS(), 0);
                assertEquals(item.getSIM(), 0);
                assertEquals(item.getTST(), 0);
                assertEquals(item.getSAA(), 0);
                assertEquals(item.getCL(), 0);
                assertEquals(item.getSpare1(), 0);
                assertEquals(item.getLLC(), 0);
                assertEquals(item.getIPC(), 0);
                assertEquals(item.getNOGO(), 0);
                assertEquals(item.getCPR(), 0);
                assertEquals(item.getLDPJ(), 0);
                assertEquals(item.getRCF(), 0);
                assertEquals(item.getTBC_VALUE(), 0);
                // check the value of FX bits
                assertEquals(item.isFX1Set(), 1);
                assertEquals(item.isFX2Set(), 1);
                assertEquals(item.isFX3Set(), 1);
                assertEquals(item.isFX4Set(), 0);

                item.clear();
                // End test for TBC_EP

                // Test for TBC_VALUE
                // test for maximum value
                item.setTBC_VALUE(63);
                assertEquals(item.getTBC_VALUE(), 63);
                assertEquals(item.isEmpty(), false);
                // check that other fields are empty
                assertEquals(item.getATP(), 0);
                assertEquals(item.getARC(), 0);
                assertEquals(item.getRC(), 0);
                assertEquals(item.getRAB(), 0);
                assertEquals(item.getDCR(), 0);
                assertEquals(item.getGBS(), 0);
                assertEquals(item.getSIM(), 0);
                assertEquals(item.getTST(), 0);
                assertEquals(item.getSAA(), 0);
                assertEquals(item.getCL(), 0);
                assertEquals(item.getSpare1(), 0);
                assertEquals(item.getLLC(), 0);
                assertEquals(item.getIPC(), 0);
                assertEquals(item.getNOGO(), 0);
                assertEquals(item.getCPR(), 0);
                assertEquals(item.getLDPJ(), 0);
                assertEquals(item.getRCF(), 0);
                assertEquals(item.getTBC_EP(), 0);
                // check the value of FX bits
                assertEquals(item.isFX1Set(), 1);
                assertEquals(item.isFX2Set(), 1);
                assertEquals(item.isFX3Set(), 1);
                assertEquals(item.isFX4Set(), 0);

                item.clear();
                // End test for TBC_VALUE

        }

        ///////////////////////////////////////////////////////////
        @Test
        @DisplayName("uap methods")
        public void uapTest() {
                // TEST 2
                // 1. verify that as setting a single field of the item the UAP is filled in
                // 2. each time the item is cleaned up, the UAP becomes empty
                final Ci021_040_TargetReportDescriptor item = new Ci021_040_TargetReportDescriptor();
                // Link the item to the UAP
                item.setUAPFRN(this, 5);
                // Verify that the item is empty
                assertEquals(item.isEmpty(), true);
                // Verify that uap is empty
                assertTrue(m_uap.to_string().isEmpty());

                // TEST 2
                // Test for ATP
                // test for maximum value
                item.setATP(7);
                assertEquals(item.getATP(), 7);
                assertEquals(item.isEmpty(), false);
                // check that uap is not empty
                assertTrue(!m_uap.to_string().isEmpty());
                item.clear();
                // check that uap is empty
                assertTrue(m_uap.to_string().isEmpty());
                // End test for ATP

                // Test for ARC
                // test for maximum value
                item.setARC(3);
                assertEquals(item.getARC(), 3);
                assertEquals(item.isEmpty(), false);
                // check that uap is not empty
                assertTrue(!m_uap.to_string().isEmpty());
                item.clear();
                // check that uap is empty
                assertTrue(m_uap.to_string().isEmpty());
                // End test for ARC

                // Test for RC
                // test for maximum value
                item.setRC(1);
                assertEquals(item.getRC(), 1);
                assertEquals(item.isEmpty(), false);
                // check that uap is not empty
                assertTrue(!m_uap.to_string().isEmpty());
                item.clear();
                // check that uap is empty
                assertTrue(m_uap.to_string().isEmpty());
                // End test for RC

                // Test for RAB
                // test for maximum value
                item.setRAB(1);
                assertEquals(item.getRAB(), 1);
                assertEquals(item.isEmpty(), false);
                // check that uap is not empty
                assertTrue(!m_uap.to_string().isEmpty());
                item.clear();
                // check that uap is empty
                assertTrue(m_uap.to_string().isEmpty());
                // End test for RAB

                // Test for DCR
                // test for maximum value
                item.setDCR(1);
                assertEquals(item.getDCR(), 1);
                assertEquals(item.isEmpty(), false);
                // check that uap is not empty
                assertTrue(!m_uap.to_string().isEmpty());
                item.clear();
                // check that uap is empty
                assertTrue(m_uap.to_string().isEmpty());
                // End test for DCR

                // Test for GBS
                // test for maximum value
                item.setGBS(1);
                assertEquals(item.getGBS(), 1);
                assertEquals(item.isEmpty(), false);
                // check that uap is not empty
                assertTrue(!m_uap.to_string().isEmpty());
                item.clear();
                // check that uap is empty
                assertTrue(m_uap.to_string().isEmpty());
                // End test for GBS

                // Test for SIM
                // test for maximum value
                item.setSIM(1);
                assertEquals(item.getSIM(), 1);
                assertEquals(item.isEmpty(), false);
                // check that uap is not empty
                assertTrue(!m_uap.to_string().isEmpty());
                item.clear();
                // check that uap is empty
                assertTrue(m_uap.to_string().isEmpty());
                // End test for SIM

                // Test for TST
                // test for maximum value
                item.setTST(1);
                assertEquals(item.getTST(), 1);
                assertEquals(item.isEmpty(), false);
                // check that uap is not empty
                assertTrue(!m_uap.to_string().isEmpty());
                item.clear();
                // check that uap is empty
                assertTrue(m_uap.to_string().isEmpty());
                // End test for TST

                // Test for SAA
                // test for maximum value
                item.setSAA(1);
                assertEquals(item.getSAA(), 1);
                assertEquals(item.isEmpty(), false);
                // check that uap is not empty
                assertTrue(!m_uap.to_string().isEmpty());
                item.clear();
                // check that uap is empty
                assertTrue(m_uap.to_string().isEmpty());
                // End test for SAA

                // Test for CL
                // test for maximum value
                item.setCL(3);
                assertEquals(item.getCL(), 3);
                assertEquals(item.isEmpty(), false);
                // check that uap is not empty
                assertTrue(!m_uap.to_string().isEmpty());
                item.clear();
                // check that uap is empty
                assertTrue(m_uap.to_string().isEmpty());
                // End test for CL

                // Test for Spare1
                // test for maximum value
                item.setSpare1(1);
                assertEquals(item.getSpare1(), 1);
                assertEquals(item.isEmpty(), false);
                // check that uap is not empty
                assertTrue(!m_uap.to_string().isEmpty());
                item.clear();
                // check that uap is empty
                assertTrue(m_uap.to_string().isEmpty());
                // End test for Spare1

                // Test for LLC
                // test for maximum value
                item.setLLC(1);
                assertEquals(item.getLLC(), 1);
                assertEquals(item.isEmpty(), false);
                // check that uap is not empty
                assertTrue(!m_uap.to_string().isEmpty());
                item.clear();
                // check that uap is empty
                assertTrue(m_uap.to_string().isEmpty());
                // End test for LLC

                // Test for IPC
                // test for maximum value
                item.setIPC(1);
                assertEquals(item.getIPC(), 1);
                assertEquals(item.isEmpty(), false);
                // check that uap is not empty
                assertTrue(!m_uap.to_string().isEmpty());
                item.clear();
                // check that uap is empty
                assertTrue(m_uap.to_string().isEmpty());
                // End test for IPC

                // Test for NOGO
                // test for maximum value
                item.setNOGO(1);
                assertEquals(item.getNOGO(), 1);
                assertEquals(item.isEmpty(), false);
                // check that uap is not empty
                assertTrue(!m_uap.to_string().isEmpty());
                item.clear();
                // check that uap is empty
                assertTrue(m_uap.to_string().isEmpty());
                // End test for NOGO

                // Test for CPR
                // test for maximum value
                item.setCPR(1);
                assertEquals(item.getCPR(), 1);
                assertEquals(item.isEmpty(), false);
                // check that uap is not empty
                assertTrue(!m_uap.to_string().isEmpty());
                item.clear();
                // check that uap is empty
                assertTrue(m_uap.to_string().isEmpty());
                // End test for CPR

                // Test for LDPJ
                // test for maximum value
                item.setLDPJ(1);
                assertEquals(item.getLDPJ(), 1);
                assertEquals(item.isEmpty(), false);
                // check that uap is not empty
                assertTrue(!m_uap.to_string().isEmpty());
                item.clear();
                // check that uap is empty
                assertTrue(m_uap.to_string().isEmpty());
                // End test for LDPJ

                // Test for RCF
                // test for maximum value
                item.setRCF(1);
                assertEquals(item.getRCF(), 1);
                assertEquals(item.isEmpty(), false);
                // check that uap is not empty
                assertTrue(!m_uap.to_string().isEmpty());
                item.clear();
                // check that uap is empty
                assertTrue(m_uap.to_string().isEmpty());
                // End test for RCF

                // Test for TBC_EP
                // test for maximum value
                item.setTBC_EP(1);
                assertEquals(item.getTBC_EP(), 1);
                assertEquals(item.isEmpty(), false);
                // check that uap is not empty
                assertTrue(!m_uap.to_string().isEmpty());
                item.clear();
                // check that uap is empty
                assertTrue(m_uap.to_string().isEmpty());
                // End test for TBC_EP

                // Test for TBC_VALUE
                // test for maximum value
                item.setTBC_VALUE(63);
                assertEquals(item.getTBC_VALUE(), 63);
                assertEquals(item.isEmpty(), false);
                // check that uap is not empty
                assertTrue(!m_uap.to_string().isEmpty());
                item.clear();
                // check that uap is empty
                assertTrue(m_uap.to_string().isEmpty());
                // End test for TBC_VALUE

        }

        ///////////////////////////////////////////////////////////
        @Test
        @DisplayName("serialize methods")
        public void serializeTest() {
                // TEST 3
                final Ci021_040_TargetReportDescriptor item = new Ci021_040_TargetReportDescriptor();
                item.setUAPFRN(this, 5);
                assertEquals(item.isEmpty(), true);
                assertEquals(m_uap.isEmpty(), true);

                // TEST 3
                AtxjArrayOutputStream serial = new AtxjArrayOutputStream(1000);

                // serialize returns an empty string for an empty item
                item.serialize(serial);
                assertEquals(utils.byteArray2HexString(serial.toByteArray()), "");

                // Test for ATP
                // test for maximum value
                item.setATP(7);
                assertEquals(item.getATP(), 7);
                assertEquals(item.isEmpty(), false);
                serial.reset();
                item.serialize(serial);
                assertEquals(utils.byteArray2HexString(serial.toByteArray()), "e0");
                item.clear();
                // End test for ATP

                // Test for ARC
                // test for maximum value
                item.setARC(3);
                assertEquals(item.getARC(), 3);
                assertEquals(item.isEmpty(), false);
                serial.reset();
                item.serialize(serial);
                assertEquals(utils.byteArray2HexString(serial.toByteArray()), "18");
                item.clear();
                // End test for ARC

                // Test for RC
                // test for maximum value
                item.setRC(1);
                assertEquals(item.getRC(), 1);
                assertEquals(item.isEmpty(), false);
                serial.reset();
                item.serialize(serial);
                assertEquals(utils.byteArray2HexString(serial.toByteArray()), "04");
                item.clear();
                // End test for RC

                // Test for RAB
                // test for maximum value
                item.setRAB(1);
                assertEquals(item.getRAB(), 1);
                assertEquals(item.isEmpty(), false);
                serial.reset();
                item.serialize(serial);
                assertEquals(utils.byteArray2HexString(serial.toByteArray()), "02");
                item.clear();
                // End test for RAB

                // Test for DCR
                // test for maximum value
                item.setDCR(1);
                assertEquals(item.getDCR(), 1);
                assertEquals(item.isEmpty(), false);
                serial.reset();
                item.serialize(serial);
                assertEquals(utils.byteArray2HexString(serial.toByteArray()), "01 80");
                item.clear();
                // End test for DCR

                // Test for GBS
                // test for maximum value
                item.setGBS(1);
                assertEquals(item.getGBS(), 1);
                assertEquals(item.isEmpty(), false);
                serial.reset();
                item.serialize(serial);
                assertEquals(utils.byteArray2HexString(serial.toByteArray()), "01 40");
                item.clear();
                // End test for GBS

                // Test for SIM
                // test for maximum value
                item.setSIM(1);
                assertEquals(item.getSIM(), 1);
                assertEquals(item.isEmpty(), false);
                serial.reset();
                item.serialize(serial);
                assertEquals(utils.byteArray2HexString(serial.toByteArray()), "01 20");
                item.clear();
                // End test for SIM

                // Test for TST
                // test for maximum value
                item.setTST(1);
                assertEquals(item.getTST(), 1);
                assertEquals(item.isEmpty(), false);
                serial.reset();
                item.serialize(serial);
                assertEquals(utils.byteArray2HexString(serial.toByteArray()), "01 10");
                item.clear();
                // End test for TST

                // Test for SAA
                // test for maximum value
                item.setSAA(1);
                assertEquals(item.getSAA(), 1);
                assertEquals(item.isEmpty(), false);
                serial.reset();
                item.serialize(serial);
                assertEquals(utils.byteArray2HexString(serial.toByteArray()), "01 08");
                item.clear();
                // End test for SAA

                // Test for CL
                // test for maximum value
                item.setCL(3);
                assertEquals(item.getCL(), 3);
                assertEquals(item.isEmpty(), false);
                serial.reset();
                item.serialize(serial);
                assertEquals(utils.byteArray2HexString(serial.toByteArray()), "01 06");
                item.clear();
                // End test for CL

                // Test for Spare1
                // test for maximum value
                item.setSpare1(1);
                assertEquals(item.getSpare1(), 1);
                assertEquals(item.isEmpty(), false);
                serial.reset();
                item.serialize(serial);
                assertEquals(utils.byteArray2HexString(serial.toByteArray()), "01 01 80");
                item.clear();
                // End test for Spare1

                // Test for LLC
                // test for maximum value
                item.setLLC(1);
                assertEquals(item.getLLC(), 1);
                assertEquals(item.isEmpty(), false);
                serial.reset();
                item.serialize(serial);
                assertEquals(utils.byteArray2HexString(serial.toByteArray()), "01 01 40");
                item.clear();
                // End test for LLC

                // Test for IPC
                // test for maximum value
                item.setIPC(1);
                assertEquals(item.getIPC(), 1);
                assertEquals(item.isEmpty(), false);
                serial.reset();
                item.serialize(serial);
                assertEquals(utils.byteArray2HexString(serial.toByteArray()), "01 01 20");
                item.clear();
                // End test for IPC

                // Test for NOGO
                // test for maximum value
                item.setNOGO(1);
                assertEquals(item.getNOGO(), 1);
                assertEquals(item.isEmpty(), false);
                serial.reset();
                item.serialize(serial);
                assertEquals(utils.byteArray2HexString(serial.toByteArray()), "01 01 10");
                item.clear();
                // End test for NOGO

                // Test for CPR
                // test for maximum value
                item.setCPR(1);
                assertEquals(item.getCPR(), 1);
                assertEquals(item.isEmpty(), false);
                serial.reset();
                item.serialize(serial);
                assertEquals(utils.byteArray2HexString(serial.toByteArray()), "01 01 08");
                item.clear();
                // End test for CPR

                // Test for LDPJ
                // test for maximum value
                item.setLDPJ(1);
                assertEquals(item.getLDPJ(), 1);
                assertEquals(item.isEmpty(), false);
                serial.reset();
                item.serialize(serial);
                assertEquals(utils.byteArray2HexString(serial.toByteArray()), "01 01 04");
                item.clear();
                // End test for LDPJ

                // Test for RCF
                // test for maximum value
                item.setRCF(1);
                assertEquals(item.getRCF(), 1);
                assertEquals(item.isEmpty(), false);
                serial.reset();
                item.serialize(serial);
                assertEquals(utils.byteArray2HexString(serial.toByteArray()), "01 01 02");
                item.clear();
                // End test for RCF

                // Test for TBC_EP
                // test for maximum value
                item.setTBC_EP(1);
                assertEquals(item.getTBC_EP(), 1);
                assertEquals(item.isEmpty(), false);
                serial.reset();
                item.serialize(serial);
                assertEquals(utils.byteArray2HexString(serial.toByteArray()), "01 01 01 80");
                item.clear();
                // End test for TBC_EP

                // Test for TBC_VALUE
                // test for maximum value
                item.setTBC_VALUE(63);
                assertEquals(item.getTBC_VALUE(), 63);
                assertEquals(item.isEmpty(), false);
                serial.reset();
                item.serialize(serial);
                assertEquals(utils.byteArray2HexString(serial.toByteArray()), "01 01 01 7e");
                item.clear();
                // End test for TBC_VALUE

                // test for serialize overflow
                serial.reset();
                // test for maximum value
                item.setATP(7);
                assertEquals(item.getATP(), 7);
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
                final Ci021_040_TargetReportDescriptor item = new Ci021_040_TargetReportDescriptor();
                item.setUAPFRN(this, 5);

                byte[] src0 = utils.hexString2ByteArray("01 01 01 00");
                AtxjArrayInputStream atxjStream0 = new AtxjArrayInputStream(src0);
                int start_position0 = src0.length;
                // unserialize the item
                item.unserialize(atxjStream0);
                // verify that all the input string has been read
                assertEquals(start_position0, atxjStream0.count());
                // verify the content of ATP
                assertEquals(item.getATP(), 0);
                // verify the content of ARC
                assertEquals(item.getARC(), 0);
                // verify the content of RC
                assertEquals(item.getRC(), 0);
                // verify the content of RAB
                assertEquals(item.getRAB(), 0);
                // verify the content of DCR
                assertEquals(item.getDCR(), 0);
                // verify the content of GBS
                assertEquals(item.getGBS(), 0);
                // verify the content of SIM
                assertEquals(item.getSIM(), 0);
                // verify the content of TST
                assertEquals(item.getTST(), 0);
                // verify the content of SAA
                assertEquals(item.getSAA(), 0);
                // verify the content of CL
                assertEquals(item.getCL(), 0);
                // verify the content of Spare1
                assertEquals(item.getSpare1(), 0);
                // verify the content of LLC
                assertEquals(item.getLLC(), 0);
                // verify the content of IPC
                assertEquals(item.getIPC(), 0);
                // verify the content of NOGO
                assertEquals(item.getNOGO(), 0);
                // verify the content of CPR
                assertEquals(item.getCPR(), 0);
                // verify the content of LDPJ
                assertEquals(item.getLDPJ(), 0);
                // verify the content of RCF
                assertEquals(item.getRCF(), 0);
                // verify the content of TBC_EP
                assertEquals(item.getTBC_EP(), 0);
                // verify the content of TBC_VALUE
                assertEquals(item.getTBC_VALUE(), 0);
                // verify that UAP has been set
                assertEquals(m_uap.isEmpty(), false);

                // read it again => overflow: all data have been already read
                assertEquals(item.unserialize(atxjStream0), -1);
                // clean up
                item.clear();

                byte[] src1 = utils.hexString2ByteArray("ff ff ff fe");
                AtxjArrayInputStream atxjStream1 = new AtxjArrayInputStream(src1);
                int start_position1 = src1.length;
                // unserialize the item
                item.unserialize(atxjStream1);
                // verify that all the input string has been read
                assertEquals(start_position1, atxjStream1.count());
                // verify the content of ATP
                assertEquals(item.getATP(), 7);
                // verify the content of ARC
                assertEquals(item.getARC(), 3);
                // verify the content of RC
                assertEquals(item.getRC(), 1);
                // verify the content of RAB
                assertEquals(item.getRAB(), 1);
                // verify the content of DCR
                assertEquals(item.getDCR(), 1);
                // verify the content of GBS
                assertEquals(item.getGBS(), 1);
                // verify the content of SIM
                assertEquals(item.getSIM(), 1);
                // verify the content of TST
                assertEquals(item.getTST(), 1);
                // verify the content of SAA
                assertEquals(item.getSAA(), 1);
                // verify the content of CL
                assertEquals(item.getCL(), 3);
                // verify the content of Spare1
                assertEquals(item.getSpare1(), 1);
                // verify the content of LLC
                assertEquals(item.getLLC(), 1);
                // verify the content of IPC
                assertEquals(item.getIPC(), 1);
                // verify the content of NOGO
                assertEquals(item.getNOGO(), 1);
                // verify the content of CPR
                assertEquals(item.getCPR(), 1);
                // verify the content of LDPJ
                assertEquals(item.getLDPJ(), 1);
                // verify the content of RCF
                assertEquals(item.getRCF(), 1);
                // verify the content of TBC_EP
                assertEquals(item.getTBC_EP(), 1);
                // verify the content of TBC_VALUE
                assertEquals(item.getTBC_VALUE(), 63);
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
                assertTrue(m_uap.to_string().isEmpty());

                final Ci021_040_TargetReportDescriptor item_src = new Ci021_040_TargetReportDescriptor();
                // link the uap to the item
                item_src.setUAPFRN(this, 17);

                // set the item
                item_src.setATP(7);
                item_src.setARC(3);
                item_src.setRC(1);
                item_src.setRAB(1);
                item_src.setDCR(1);
                item_src.setGBS(1);
                item_src.setSIM(1);
                item_src.setTST(1);
                item_src.setSAA(1);
                item_src.setCL(3);
                item_src.setSpare1(1);
                item_src.setLLC(1);
                item_src.setIPC(1);
                item_src.setNOGO(1);
                item_src.setCPR(1);
                item_src.setLDPJ(1);
                item_src.setRCF(1);
                item_src.setTBC_EP(1);
                item_src.setTBC_VALUE(62);

                assertEquals(item_src.isEmpty(), false);

                // verify that the UAP is changed: bit 17 high (17 starting from 0)
                String str = m_uap.to_string();
                assertEquals(str, "00000001 00000001 01000000");

                // destination item
                final Ci021_040_TargetReportDescriptor item_dst = new Ci021_040_TargetReportDescriptor();
                assertEquals(item_dst.isEmpty(), true);

                // assignment
                item_dst.set(item_src);

                // verify the correctness of the assignment
                // verify the content of ATP
                assertEquals(item_dst.getATP(), 7);
                // verify the content of ARC
                assertEquals(item_dst.getARC(), 3);
                // verify the content of RC
                assertEquals(item_dst.getRC(), 1);
                // verify the content of RAB
                assertEquals(item_dst.getRAB(), 1);
                // verify the content of DCR
                assertEquals(item_dst.getDCR(), 1);
                // verify the content of GBS
                assertEquals(item_dst.getGBS(), 1);
                // verify the content of SIM
                assertEquals(item_dst.getSIM(), 1);
                // verify the content of TST
                assertEquals(item_dst.getTST(), 1);
                // verify the content of SAA
                assertEquals(item_dst.getSAA(), 1);
                // verify the content of CL
                assertEquals(item_dst.getCL(), 3);
                // verify the content of Spare1
                assertEquals(item_dst.getSpare1(), 1);
                // verify the content of LLC
                assertEquals(item_dst.getLLC(), 1);
                // verify the content of IPC
                assertEquals(item_dst.getIPC(), 1);
                // verify the content of NOGO
                assertEquals(item_dst.getNOGO(), 1);
                // verify the content of CPR
                assertEquals(item_dst.getCPR(), 1);
                // verify the content of LDPJ
                assertEquals(item_dst.getLDPJ(), 1);
                // verify the content of RCF
                assertEquals(item_dst.getRCF(), 1);
                // verify the content of TBC_EP
                assertEquals(item_dst.getTBC_EP(), 1);
                // verify the content of TBC_VALUE
                assertEquals(item_dst.getTBC_VALUE(), 62);

                assertEquals(item_dst.isEmpty(), false);

                // Verify that clearing the item_dst, the UAP does not change
                item_dst.clear();

                // verify that the UAP is not changed: bit 17 high (17 startingfrom 0)
                assertEquals(m_uap.to_string(), "00000001 00000001 01000000");

                // clear the item and verify that the UAP becomes empty
                item_src.clear();
                // verify that the UAP is not changed: bit 17 high
                assertEquals(m_uap.to_string(), "");
                assertTrue(m_uap.to_string().isEmpty());

                // Assign to src an empty item
                item_src.set(item_dst);
                // verify that the uap has been cleared
                assertEquals(m_uap.to_string(), "");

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

                final Ci021_040_TargetReportDescriptor item_src = new Ci021_040_TargetReportDescriptor();
                // link the uap to the item
                item_src.setUAPFRN(this, 10);
                // set the item
                item_src.setATP(7);
                item_src.setARC(3);
                item_src.setRC(1);
                item_src.setRAB(1);
                item_src.setDCR(1);
                item_src.setGBS(1);
                item_src.setSIM(1);
                item_src.setTST(1);
                item_src.setSAA(1);
                item_src.setCL(3);
                item_src.setSpare1(1);
                item_src.setLLC(1);
                item_src.setIPC(1);
                item_src.setNOGO(1);
                item_src.setCPR(1);
                item_src.setLDPJ(1);
                item_src.setRCF(1);
                item_src.setTBC_EP(1);
                item_src.setTBC_VALUE(52);

                assertEquals(item_src.isEmpty(), false);
                // verify that the UAP has been changed: bit 10 high (10 startingfrom 0)
                assertEquals(m_uap.to_string(), "00000001 00100000");

                // Copy
                Ci021_040_TargetReportDescriptor item_dst = new Ci021_040_TargetReportDescriptor(item_src);

                // verify the content of ATP
                assertEquals(item_dst.getATP(), 7);
                // verify the content of ARC
                assertEquals(item_dst.getARC(), 3);
                // verify the content of RC
                assertEquals(item_dst.getRC(), 1);
                // verify the content of RAB
                assertEquals(item_dst.getRAB(), 1);
                // verify the content of DCR
                assertEquals(item_dst.getDCR(), 1);
                // verify the content of GBS
                assertEquals(item_dst.getGBS(), 1);
                // verify the content of SIM
                assertEquals(item_dst.getSIM(), 1);
                // verify the content of TST
                assertEquals(item_dst.getTST(), 1);
                // verify the content of SAA
                assertEquals(item_dst.getSAA(), 1);
                // verify the content of CL
                assertEquals(item_dst.getCL(), 3);
                // verify the content of Spare1
                assertEquals(item_dst.getSpare1(), 1);
                // verify the content of LLC
                assertEquals(item_dst.getLLC(), 1);
                // verify the content of IPC
                assertEquals(item_dst.getIPC(), 1);
                // verify the content of NOGO
                assertEquals(item_dst.getNOGO(), 1);
                // verify the content of CPR
                assertEquals(item_dst.getCPR(), 1);
                // verify the content of LDPJ
                assertEquals(item_dst.getLDPJ(), 1);
                // verify the content of RCF
                assertEquals(item_dst.getRCF(), 1);
                // verify the content of TBC_EP
                assertEquals(item_dst.getTBC_EP(), 1);
                // verify the content of TBC_VALUE
                assertEquals(item_dst.getTBC_VALUE(), 52);

                // verify that clearing the item_dst the UAP remains unchanged
                item_dst.clear();
                assertEquals(item_dst.isEmpty(), true);
                // UAP not changed
                assertEquals(m_uap.to_string(), "00000001 00100000");

                // clear the item src and verify that the UAP becomes empty
                assertEquals(item_src.isEmpty(), false);
                item_src.clear();

                // verify that the UAP now is empty
                assertEquals(m_uap.to_string(), "");
                assertTrue(m_uap.to_string().isEmpty());
        }

        ///////////////////////////////////////////////////////////
        @Test
        @DisplayName("mandatory methods")
        public void mandatoryTest() {
                // TEST 7
                assertTrue(Ci021_040_TargetReportDescriptor.mandatory());

        }
}
