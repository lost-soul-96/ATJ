// TYPE Variable

package atxj.C021VerCommon;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import atxj.categories.C021VerCommon.Ci021_RE_1_5SubfieldSTA;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.Uap;
import atxj.common.UapBasedParent;
import atxj.utils.utils;

public class tstCi021_RE_1_5SubfieldSTA implements UapBasedParent {

    protected Uap m_uap = new Uap(32);

    protected byte[] m_string;
    protected byte[] m_zeroed_string;

    // You can remove any or all of the following functions if their bodies would
    // be empty.

    public tstCi021_RE_1_5SubfieldSTA() {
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
    @DisplayName("empty objects")
    public void emptyTest() {
        // check that the empty item can not be serialized
        final Ci021_RE_1_5SubfieldSTA item = new Ci021_RE_1_5SubfieldSTA();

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

        // copy construction of an empty item
        final Ci021_RE_1_5SubfieldSTA dst = new Ci021_RE_1_5SubfieldSTA(item);
        assertEquals(dst.isEmpty(), true);

    }

///////////////////////////////////////////////////////////
    @Test
    @DisplayName("set/get methods")
    public void setGetTest() {
        // TEST 1
        // verify that after filling one field of the item the others remain set to 0
        final Ci021_RE_1_5SubfieldSTA item = new Ci021_RE_1_5SubfieldSTA();
        // Link the item to the UAP
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);
        // Verify that the item is empty
        assertEquals(item.isEmpty(), true);
        // Verify that uap is empty
        assertTrue(m_uap.to_string().isEmpty());

        // cotrollo degli Fx
        // TEST 1
// Test for ES
// test for maximum value
        item.setES(1);
        assertEquals( item.getES(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRCE_EP(), 0 );
        assertEquals( item.getRCE_VALUE(), 0 );
        assertEquals( item.getRRL_EP(), 0 );
        assertEquals( item.getRRL_VALUE(), 0 );
        assertEquals( item.getPS3_EP(), 0 );
        assertEquals( item.getPS3_VALUE(), 0 );
        assertEquals( item.getTPW_EP(), 0 );
        assertEquals( item.getTWP_VALUE(), 0 );
        assertEquals( item.getTSI_EP(), 0 );
        assertEquals( item.getTSI_VALUE(), 0 );
        assertEquals( item.getMUO_EP(), 0 );
        assertEquals( item.getMUO_VALUE(), 0 );
        assertEquals( item.getRWC_EP(), 0 );
        assertEquals( item.getRWC_VALUE(), 0 );
        assertEquals( item.getDAA_EP(), 0 );
        assertEquals( item.getDAA_VALUE(), 0 );
        assertEquals( item.getDF17CA_EP(), 0 );
        assertEquals( item.getDF17CA_VALUE(), 0 );
        assertEquals( item.getSVH_EP(), 0 );
        assertEquals( item.getSVH_VALUE(), 0 );
        assertEquals( item.getCATC_EP(), 0 );
        assertEquals( item.getCATC_VALUE(), 0 );
        assertEquals( item.getTAO_EP(), 0 );
        assertEquals( item.getTAO_VALUE(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), false);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for ES

// Test for UAT
// test for maximum value
        item.setUAT(1);
        assertEquals( item.getUAT(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getRCE_EP(), 0 );
        assertEquals( item.getRCE_VALUE(), 0 );
        assertEquals( item.getRRL_EP(), 0 );
        assertEquals( item.getRRL_VALUE(), 0 );
        assertEquals( item.getPS3_EP(), 0 );
        assertEquals( item.getPS3_VALUE(), 0 );
        assertEquals( item.getTPW_EP(), 0 );
        assertEquals( item.getTWP_VALUE(), 0 );
        assertEquals( item.getTSI_EP(), 0 );
        assertEquals( item.getTSI_VALUE(), 0 );
        assertEquals( item.getMUO_EP(), 0 );
        assertEquals( item.getMUO_VALUE(), 0 );
        assertEquals( item.getRWC_EP(), 0 );
        assertEquals( item.getRWC_VALUE(), 0 );
        assertEquals( item.getDAA_EP(), 0 );
        assertEquals( item.getDAA_VALUE(), 0 );
        assertEquals( item.getDF17CA_EP(), 0 );
        assertEquals( item.getDF17CA_VALUE(), 0 );
        assertEquals( item.getSVH_EP(), 0 );
        assertEquals( item.getSVH_VALUE(), 0 );
        assertEquals( item.getCATC_EP(), 0 );
        assertEquals( item.getCATC_VALUE(), 0 );
        assertEquals( item.getTAO_EP(), 0 );
        assertEquals( item.getTAO_VALUE(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), false);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for UAT

// Test for RCE_EP
// test for maximum value
        item.setRCE_EP(1);
        assertEquals( item.getRCE_EP(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRCE_VALUE(), 0 );
        assertEquals( item.getRRL_EP(), 0 );
        assertEquals( item.getRRL_VALUE(), 0 );
        assertEquals( item.getPS3_EP(), 0 );
        assertEquals( item.getPS3_VALUE(), 0 );
        assertEquals( item.getTPW_EP(), 0 );
        assertEquals( item.getTWP_VALUE(), 0 );
        assertEquals( item.getTSI_EP(), 0 );
        assertEquals( item.getTSI_VALUE(), 0 );
        assertEquals( item.getMUO_EP(), 0 );
        assertEquals( item.getMUO_VALUE(), 0 );
        assertEquals( item.getRWC_EP(), 0 );
        assertEquals( item.getRWC_VALUE(), 0 );
        assertEquals( item.getDAA_EP(), 0 );
        assertEquals( item.getDAA_VALUE(), 0 );
        assertEquals( item.getDF17CA_EP(), 0 );
        assertEquals( item.getDF17CA_VALUE(), 0 );
        assertEquals( item.getSVH_EP(), 0 );
        assertEquals( item.getSVH_VALUE(), 0 );
        assertEquals( item.getCATC_EP(), 0 );
        assertEquals( item.getCATC_VALUE(), 0 );
        assertEquals( item.getTAO_EP(), 0 );
        assertEquals( item.getTAO_VALUE(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), false);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for RCE_EP

// Test for RCE_VALUE
// test for maximum value
        item.setRCE_VALUE(3);
        assertEquals( item.getRCE_VALUE(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRCE_EP(), 0 );
        assertEquals( item.getRRL_EP(), 0 );
        assertEquals( item.getRRL_VALUE(), 0 );
        assertEquals( item.getPS3_EP(), 0 );
        assertEquals( item.getPS3_VALUE(), 0 );
        assertEquals( item.getTPW_EP(), 0 );
        assertEquals( item.getTWP_VALUE(), 0 );
        assertEquals( item.getTSI_EP(), 0 );
        assertEquals( item.getTSI_VALUE(), 0 );
        assertEquals( item.getMUO_EP(), 0 );
        assertEquals( item.getMUO_VALUE(), 0 );
        assertEquals( item.getRWC_EP(), 0 );
        assertEquals( item.getRWC_VALUE(), 0 );
        assertEquals( item.getDAA_EP(), 0 );
        assertEquals( item.getDAA_VALUE(), 0 );
        assertEquals( item.getDF17CA_EP(), 0 );
        assertEquals( item.getDF17CA_VALUE(), 0 );
        assertEquals( item.getSVH_EP(), 0 );
        assertEquals( item.getSVH_VALUE(), 0 );
        assertEquals( item.getCATC_EP(), 0 );
        assertEquals( item.getCATC_VALUE(), 0 );
        assertEquals( item.getTAO_EP(), 0 );
        assertEquals( item.getTAO_VALUE(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), false);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for RCE_VALUE

// Test for RRL_EP
// test for maximum value
        item.setRRL_EP(1);
        assertEquals( item.getRRL_EP(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRCE_EP(), 0 );
        assertEquals( item.getRCE_VALUE(), 0 );
        assertEquals( item.getRRL_VALUE(), 0 );
        assertEquals( item.getPS3_EP(), 0 );
        assertEquals( item.getPS3_VALUE(), 0 );
        assertEquals( item.getTPW_EP(), 0 );
        assertEquals( item.getTWP_VALUE(), 0 );
        assertEquals( item.getTSI_EP(), 0 );
        assertEquals( item.getTSI_VALUE(), 0 );
        assertEquals( item.getMUO_EP(), 0 );
        assertEquals( item.getMUO_VALUE(), 0 );
        assertEquals( item.getRWC_EP(), 0 );
        assertEquals( item.getRWC_VALUE(), 0 );
        assertEquals( item.getDAA_EP(), 0 );
        assertEquals( item.getDAA_VALUE(), 0 );
        assertEquals( item.getDF17CA_EP(), 0 );
        assertEquals( item.getDF17CA_VALUE(), 0 );
        assertEquals( item.getSVH_EP(), 0 );
        assertEquals( item.getSVH_VALUE(), 0 );
        assertEquals( item.getCATC_EP(), 0 );
        assertEquals( item.getCATC_VALUE(), 0 );
        assertEquals( item.getTAO_EP(), 0 );
        assertEquals( item.getTAO_VALUE(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), false);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for RRL_EP

// Test for RRL_VALUE
// test for maximum value
        item.setRRL_VALUE(1);
        assertEquals( item.getRRL_VALUE(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRCE_EP(), 0 );
        assertEquals( item.getRCE_VALUE(), 0 );
        assertEquals( item.getRRL_EP(), 0 );
        assertEquals( item.getPS3_EP(), 0 );
        assertEquals( item.getPS3_VALUE(), 0 );
        assertEquals( item.getTPW_EP(), 0 );
        assertEquals( item.getTWP_VALUE(), 0 );
        assertEquals( item.getTSI_EP(), 0 );
        assertEquals( item.getTSI_VALUE(), 0 );
        assertEquals( item.getMUO_EP(), 0 );
        assertEquals( item.getMUO_VALUE(), 0 );
        assertEquals( item.getRWC_EP(), 0 );
        assertEquals( item.getRWC_VALUE(), 0 );
        assertEquals( item.getDAA_EP(), 0 );
        assertEquals( item.getDAA_VALUE(), 0 );
        assertEquals( item.getDF17CA_EP(), 0 );
        assertEquals( item.getDF17CA_VALUE(), 0 );
        assertEquals( item.getSVH_EP(), 0 );
        assertEquals( item.getSVH_VALUE(), 0 );
        assertEquals( item.getCATC_EP(), 0 );
        assertEquals( item.getCATC_VALUE(), 0 );
        assertEquals( item.getTAO_EP(), 0 );
        assertEquals( item.getTAO_VALUE(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), false);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for RRL_VALUE

// Test for PS3_EP
// test for maximum value
        item.setPS3_EP(1);
        assertEquals( item.getPS3_EP(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRCE_EP(), 0 );
        assertEquals( item.getRCE_VALUE(), 0 );
        assertEquals( item.getRRL_EP(), 0 );
        assertEquals( item.getRRL_VALUE(), 0 );
        assertEquals( item.getPS3_VALUE(), 0 );
        assertEquals( item.getTPW_EP(), 0 );
        assertEquals( item.getTWP_VALUE(), 0 );
        assertEquals( item.getTSI_EP(), 0 );
        assertEquals( item.getTSI_VALUE(), 0 );
        assertEquals( item.getMUO_EP(), 0 );
        assertEquals( item.getMUO_VALUE(), 0 );
        assertEquals( item.getRWC_EP(), 0 );
        assertEquals( item.getRWC_VALUE(), 0 );
        assertEquals( item.getDAA_EP(), 0 );
        assertEquals( item.getDAA_VALUE(), 0 );
        assertEquals( item.getDF17CA_EP(), 0 );
        assertEquals( item.getDF17CA_VALUE(), 0 );
        assertEquals( item.getSVH_EP(), 0 );
        assertEquals( item.getSVH_VALUE(), 0 );
        assertEquals( item.getCATC_EP(), 0 );
        assertEquals( item.getCATC_VALUE(), 0 );
        assertEquals( item.getTAO_EP(), 0 );
        assertEquals( item.getTAO_VALUE(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for PS3_EP

// Test for PS3_VALUE
// test for maximum value
        item.setPS3_VALUE(7);
        assertEquals( item.getPS3_VALUE(), 7 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRCE_EP(), 0 );
        assertEquals( item.getRCE_VALUE(), 0 );
        assertEquals( item.getRRL_EP(), 0 );
        assertEquals( item.getRRL_VALUE(), 0 );
        assertEquals( item.getPS3_EP(), 0 );
        assertEquals( item.getTPW_EP(), 0 );
        assertEquals( item.getTWP_VALUE(), 0 );
        assertEquals( item.getTSI_EP(), 0 );
        assertEquals( item.getTSI_VALUE(), 0 );
        assertEquals( item.getMUO_EP(), 0 );
        assertEquals( item.getMUO_VALUE(), 0 );
        assertEquals( item.getRWC_EP(), 0 );
        assertEquals( item.getRWC_VALUE(), 0 );
        assertEquals( item.getDAA_EP(), 0 );
        assertEquals( item.getDAA_VALUE(), 0 );
        assertEquals( item.getDF17CA_EP(), 0 );
        assertEquals( item.getDF17CA_VALUE(), 0 );
        assertEquals( item.getSVH_EP(), 0 );
        assertEquals( item.getSVH_VALUE(), 0 );
        assertEquals( item.getCATC_EP(), 0 );
        assertEquals( item.getCATC_VALUE(), 0 );
        assertEquals( item.getTAO_EP(), 0 );
        assertEquals( item.getTAO_VALUE(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for PS3_VALUE

// Test for TPW_EP
// test for maximum value
        item.setTPW_EP(1);
        assertEquals( item.getTPW_EP(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRCE_EP(), 0 );
        assertEquals( item.getRCE_VALUE(), 0 );
        assertEquals( item.getRRL_EP(), 0 );
        assertEquals( item.getRRL_VALUE(), 0 );
        assertEquals( item.getPS3_EP(), 0 );
        assertEquals( item.getPS3_VALUE(), 0 );
        assertEquals( item.getTWP_VALUE(), 0 );
        assertEquals( item.getTSI_EP(), 0 );
        assertEquals( item.getTSI_VALUE(), 0 );
        assertEquals( item.getMUO_EP(), 0 );
        assertEquals( item.getMUO_VALUE(), 0 );
        assertEquals( item.getRWC_EP(), 0 );
        assertEquals( item.getRWC_VALUE(), 0 );
        assertEquals( item.getDAA_EP(), 0 );
        assertEquals( item.getDAA_VALUE(), 0 );
        assertEquals( item.getDF17CA_EP(), 0 );
        assertEquals( item.getDF17CA_VALUE(), 0 );
        assertEquals( item.getSVH_EP(), 0 );
        assertEquals( item.getSVH_VALUE(), 0 );
        assertEquals( item.getCATC_EP(), 0 );
        assertEquals( item.getCATC_VALUE(), 0 );
        assertEquals( item.getTAO_EP(), 0 );
        assertEquals( item.getTAO_VALUE(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for TPW_EP

// Test for TWP_VALUE
// test for maximum value
        item.setTWP_VALUE(3);
        assertEquals( item.getTWP_VALUE(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRCE_EP(), 0 );
        assertEquals( item.getRCE_VALUE(), 0 );
        assertEquals( item.getRRL_EP(), 0 );
        assertEquals( item.getRRL_VALUE(), 0 );
        assertEquals( item.getPS3_EP(), 0 );
        assertEquals( item.getPS3_VALUE(), 0 );
        assertEquals( item.getTPW_EP(), 0 );
        assertEquals( item.getTSI_EP(), 0 );
        assertEquals( item.getTSI_VALUE(), 0 );
        assertEquals( item.getMUO_EP(), 0 );
        assertEquals( item.getMUO_VALUE(), 0 );
        assertEquals( item.getRWC_EP(), 0 );
        assertEquals( item.getRWC_VALUE(), 0 );
        assertEquals( item.getDAA_EP(), 0 );
        assertEquals( item.getDAA_VALUE(), 0 );
        assertEquals( item.getDF17CA_EP(), 0 );
        assertEquals( item.getDF17CA_VALUE(), 0 );
        assertEquals( item.getSVH_EP(), 0 );
        assertEquals( item.getSVH_VALUE(), 0 );
        assertEquals( item.getCATC_EP(), 0 );
        assertEquals( item.getCATC_VALUE(), 0 );
        assertEquals( item.getTAO_EP(), 0 );
        assertEquals( item.getTAO_VALUE(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for TWP_VALUE

// Test for TSI_EP
// test for maximum value
        item.setTSI_EP(1);
        assertEquals( item.getTSI_EP(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRCE_EP(), 0 );
        assertEquals( item.getRCE_VALUE(), 0 );
        assertEquals( item.getRRL_EP(), 0 );
        assertEquals( item.getRRL_VALUE(), 0 );
        assertEquals( item.getPS3_EP(), 0 );
        assertEquals( item.getPS3_VALUE(), 0 );
        assertEquals( item.getTPW_EP(), 0 );
        assertEquals( item.getTWP_VALUE(), 0 );
        assertEquals( item.getTSI_VALUE(), 0 );
        assertEquals( item.getMUO_EP(), 0 );
        assertEquals( item.getMUO_VALUE(), 0 );
        assertEquals( item.getRWC_EP(), 0 );
        assertEquals( item.getRWC_VALUE(), 0 );
        assertEquals( item.getDAA_EP(), 0 );
        assertEquals( item.getDAA_VALUE(), 0 );
        assertEquals( item.getDF17CA_EP(), 0 );
        assertEquals( item.getDF17CA_VALUE(), 0 );
        assertEquals( item.getSVH_EP(), 0 );
        assertEquals( item.getSVH_VALUE(), 0 );
        assertEquals( item.getCATC_EP(), 0 );
        assertEquals( item.getCATC_VALUE(), 0 );
        assertEquals( item.getTAO_EP(), 0 );
        assertEquals( item.getTAO_VALUE(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for TSI_EP

// Test for TSI_VALUE
// test for maximum value
        item.setTSI_VALUE(3);
        assertEquals( item.getTSI_VALUE(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRCE_EP(), 0 );
        assertEquals( item.getRCE_VALUE(), 0 );
        assertEquals( item.getRRL_EP(), 0 );
        assertEquals( item.getRRL_VALUE(), 0 );
        assertEquals( item.getPS3_EP(), 0 );
        assertEquals( item.getPS3_VALUE(), 0 );
        assertEquals( item.getTPW_EP(), 0 );
        assertEquals( item.getTWP_VALUE(), 0 );
        assertEquals( item.getTSI_EP(), 0 );
        assertEquals( item.getMUO_EP(), 0 );
        assertEquals( item.getMUO_VALUE(), 0 );
        assertEquals( item.getRWC_EP(), 0 );
        assertEquals( item.getRWC_VALUE(), 0 );
        assertEquals( item.getDAA_EP(), 0 );
        assertEquals( item.getDAA_VALUE(), 0 );
        assertEquals( item.getDF17CA_EP(), 0 );
        assertEquals( item.getDF17CA_VALUE(), 0 );
        assertEquals( item.getSVH_EP(), 0 );
        assertEquals( item.getSVH_VALUE(), 0 );
        assertEquals( item.getCATC_EP(), 0 );
        assertEquals( item.getCATC_VALUE(), 0 );
        assertEquals( item.getTAO_EP(), 0 );
        assertEquals( item.getTAO_VALUE(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for TSI_VALUE

// Test for MUO_EP
// test for maximum value
        item.setMUO_EP(1);
        assertEquals( item.getMUO_EP(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRCE_EP(), 0 );
        assertEquals( item.getRCE_VALUE(), 0 );
        assertEquals( item.getRRL_EP(), 0 );
        assertEquals( item.getRRL_VALUE(), 0 );
        assertEquals( item.getPS3_EP(), 0 );
        assertEquals( item.getPS3_VALUE(), 0 );
        assertEquals( item.getTPW_EP(), 0 );
        assertEquals( item.getTWP_VALUE(), 0 );
        assertEquals( item.getTSI_EP(), 0 );
        assertEquals( item.getTSI_VALUE(), 0 );
        assertEquals( item.getMUO_VALUE(), 0 );
        assertEquals( item.getRWC_EP(), 0 );
        assertEquals( item.getRWC_VALUE(), 0 );
        assertEquals( item.getDAA_EP(), 0 );
        assertEquals( item.getDAA_VALUE(), 0 );
        assertEquals( item.getDF17CA_EP(), 0 );
        assertEquals( item.getDF17CA_VALUE(), 0 );
        assertEquals( item.getSVH_EP(), 0 );
        assertEquals( item.getSVH_VALUE(), 0 );
        assertEquals( item.getCATC_EP(), 0 );
        assertEquals( item.getCATC_VALUE(), 0 );
        assertEquals( item.getTAO_EP(), 0 );
        assertEquals( item.getTAO_VALUE(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for MUO_EP

// Test for MUO_VALUE
// test for maximum value
        item.setMUO_VALUE(1);
        assertEquals( item.getMUO_VALUE(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRCE_EP(), 0 );
        assertEquals( item.getRCE_VALUE(), 0 );
        assertEquals( item.getRRL_EP(), 0 );
        assertEquals( item.getRRL_VALUE(), 0 );
        assertEquals( item.getPS3_EP(), 0 );
        assertEquals( item.getPS3_VALUE(), 0 );
        assertEquals( item.getTPW_EP(), 0 );
        assertEquals( item.getTWP_VALUE(), 0 );
        assertEquals( item.getTSI_EP(), 0 );
        assertEquals( item.getTSI_VALUE(), 0 );
        assertEquals( item.getMUO_EP(), 0 );
        assertEquals( item.getRWC_EP(), 0 );
        assertEquals( item.getRWC_VALUE(), 0 );
        assertEquals( item.getDAA_EP(), 0 );
        assertEquals( item.getDAA_VALUE(), 0 );
        assertEquals( item.getDF17CA_EP(), 0 );
        assertEquals( item.getDF17CA_VALUE(), 0 );
        assertEquals( item.getSVH_EP(), 0 );
        assertEquals( item.getSVH_VALUE(), 0 );
        assertEquals( item.getCATC_EP(), 0 );
        assertEquals( item.getCATC_VALUE(), 0 );
        assertEquals( item.getTAO_EP(), 0 );
        assertEquals( item.getTAO_VALUE(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for MUO_VALUE

// Test for RWC_EP
// test for maximum value
        item.setRWC_EP(1);
        assertEquals( item.getRWC_EP(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRCE_EP(), 0 );
        assertEquals( item.getRCE_VALUE(), 0 );
        assertEquals( item.getRRL_EP(), 0 );
        assertEquals( item.getRRL_VALUE(), 0 );
        assertEquals( item.getPS3_EP(), 0 );
        assertEquals( item.getPS3_VALUE(), 0 );
        assertEquals( item.getTPW_EP(), 0 );
        assertEquals( item.getTWP_VALUE(), 0 );
        assertEquals( item.getTSI_EP(), 0 );
        assertEquals( item.getTSI_VALUE(), 0 );
        assertEquals( item.getMUO_EP(), 0 );
        assertEquals( item.getMUO_VALUE(), 0 );
        assertEquals( item.getRWC_VALUE(), 0 );
        assertEquals( item.getDAA_EP(), 0 );
        assertEquals( item.getDAA_VALUE(), 0 );
        assertEquals( item.getDF17CA_EP(), 0 );
        assertEquals( item.getDF17CA_VALUE(), 0 );
        assertEquals( item.getSVH_EP(), 0 );
        assertEquals( item.getSVH_VALUE(), 0 );
        assertEquals( item.getCATC_EP(), 0 );
        assertEquals( item.getCATC_VALUE(), 0 );
        assertEquals( item.getTAO_EP(), 0 );
        assertEquals( item.getTAO_VALUE(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for RWC_EP

// Test for RWC_VALUE
// test for maximum value
        item.setRWC_VALUE(1);
        assertEquals( item.getRWC_VALUE(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRCE_EP(), 0 );
        assertEquals( item.getRCE_VALUE(), 0 );
        assertEquals( item.getRRL_EP(), 0 );
        assertEquals( item.getRRL_VALUE(), 0 );
        assertEquals( item.getPS3_EP(), 0 );
        assertEquals( item.getPS3_VALUE(), 0 );
        assertEquals( item.getTPW_EP(), 0 );
        assertEquals( item.getTWP_VALUE(), 0 );
        assertEquals( item.getTSI_EP(), 0 );
        assertEquals( item.getTSI_VALUE(), 0 );
        assertEquals( item.getMUO_EP(), 0 );
        assertEquals( item.getMUO_VALUE(), 0 );
        assertEquals( item.getRWC_EP(), 0 );
        assertEquals( item.getDAA_EP(), 0 );
        assertEquals( item.getDAA_VALUE(), 0 );
        assertEquals( item.getDF17CA_EP(), 0 );
        assertEquals( item.getDF17CA_VALUE(), 0 );
        assertEquals( item.getSVH_EP(), 0 );
        assertEquals( item.getSVH_VALUE(), 0 );
        assertEquals( item.getCATC_EP(), 0 );
        assertEquals( item.getCATC_VALUE(), 0 );
        assertEquals( item.getTAO_EP(), 0 );
        assertEquals( item.getTAO_VALUE(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for RWC_VALUE

// Test for DAA_EP
// test for maximum value
        item.setDAA_EP(1);
        assertEquals( item.getDAA_EP(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRCE_EP(), 0 );
        assertEquals( item.getRCE_VALUE(), 0 );
        assertEquals( item.getRRL_EP(), 0 );
        assertEquals( item.getRRL_VALUE(), 0 );
        assertEquals( item.getPS3_EP(), 0 );
        assertEquals( item.getPS3_VALUE(), 0 );
        assertEquals( item.getTPW_EP(), 0 );
        assertEquals( item.getTWP_VALUE(), 0 );
        assertEquals( item.getTSI_EP(), 0 );
        assertEquals( item.getTSI_VALUE(), 0 );
        assertEquals( item.getMUO_EP(), 0 );
        assertEquals( item.getMUO_VALUE(), 0 );
        assertEquals( item.getRWC_EP(), 0 );
        assertEquals( item.getRWC_VALUE(), 0 );
        assertEquals( item.getDAA_VALUE(), 0 );
        assertEquals( item.getDF17CA_EP(), 0 );
        assertEquals( item.getDF17CA_VALUE(), 0 );
        assertEquals( item.getSVH_EP(), 0 );
        assertEquals( item.getSVH_VALUE(), 0 );
        assertEquals( item.getCATC_EP(), 0 );
        assertEquals( item.getCATC_VALUE(), 0 );
        assertEquals( item.getTAO_EP(), 0 );
        assertEquals( item.getTAO_VALUE(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), true);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for DAA_EP

// Test for DAA_VALUE
// test for maximum value
        item.setDAA_VALUE(3);
        assertEquals( item.getDAA_VALUE(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRCE_EP(), 0 );
        assertEquals( item.getRCE_VALUE(), 0 );
        assertEquals( item.getRRL_EP(), 0 );
        assertEquals( item.getRRL_VALUE(), 0 );
        assertEquals( item.getPS3_EP(), 0 );
        assertEquals( item.getPS3_VALUE(), 0 );
        assertEquals( item.getTPW_EP(), 0 );
        assertEquals( item.getTWP_VALUE(), 0 );
        assertEquals( item.getTSI_EP(), 0 );
        assertEquals( item.getTSI_VALUE(), 0 );
        assertEquals( item.getMUO_EP(), 0 );
        assertEquals( item.getMUO_VALUE(), 0 );
        assertEquals( item.getRWC_EP(), 0 );
        assertEquals( item.getRWC_VALUE(), 0 );
        assertEquals( item.getDAA_EP(), 0 );
        assertEquals( item.getDF17CA_EP(), 0 );
        assertEquals( item.getDF17CA_VALUE(), 0 );
        assertEquals( item.getSVH_EP(), 0 );
        assertEquals( item.getSVH_VALUE(), 0 );
        assertEquals( item.getCATC_EP(), 0 );
        assertEquals( item.getCATC_VALUE(), 0 );
        assertEquals( item.getTAO_EP(), 0 );
        assertEquals( item.getTAO_VALUE(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), true);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for DAA_VALUE

// Test for DF17CA_EP
// test for maximum value
        item.setDF17CA_EP(1);
        assertEquals( item.getDF17CA_EP(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRCE_EP(), 0 );
        assertEquals( item.getRCE_VALUE(), 0 );
        assertEquals( item.getRRL_EP(), 0 );
        assertEquals( item.getRRL_VALUE(), 0 );
        assertEquals( item.getPS3_EP(), 0 );
        assertEquals( item.getPS3_VALUE(), 0 );
        assertEquals( item.getTPW_EP(), 0 );
        assertEquals( item.getTWP_VALUE(), 0 );
        assertEquals( item.getTSI_EP(), 0 );
        assertEquals( item.getTSI_VALUE(), 0 );
        assertEquals( item.getMUO_EP(), 0 );
        assertEquals( item.getMUO_VALUE(), 0 );
        assertEquals( item.getRWC_EP(), 0 );
        assertEquals( item.getRWC_VALUE(), 0 );
        assertEquals( item.getDAA_EP(), 0 );
        assertEquals( item.getDAA_VALUE(), 0 );
        assertEquals( item.getDF17CA_VALUE(), 0 );
        assertEquals( item.getSVH_EP(), 0 );
        assertEquals( item.getSVH_VALUE(), 0 );
        assertEquals( item.getCATC_EP(), 0 );
        assertEquals( item.getCATC_VALUE(), 0 );
        assertEquals( item.getTAO_EP(), 0 );
        assertEquals( item.getTAO_VALUE(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), true);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for DF17CA_EP

// Test for DF17CA_VALUE
// test for maximum value
        item.setDF17CA_VALUE(7);
        assertEquals( item.getDF17CA_VALUE(), 7 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRCE_EP(), 0 );
        assertEquals( item.getRCE_VALUE(), 0 );
        assertEquals( item.getRRL_EP(), 0 );
        assertEquals( item.getRRL_VALUE(), 0 );
        assertEquals( item.getPS3_EP(), 0 );
        assertEquals( item.getPS3_VALUE(), 0 );
        assertEquals( item.getTPW_EP(), 0 );
        assertEquals( item.getTWP_VALUE(), 0 );
        assertEquals( item.getTSI_EP(), 0 );
        assertEquals( item.getTSI_VALUE(), 0 );
        assertEquals( item.getMUO_EP(), 0 );
        assertEquals( item.getMUO_VALUE(), 0 );
        assertEquals( item.getRWC_EP(), 0 );
        assertEquals( item.getRWC_VALUE(), 0 );
        assertEquals( item.getDAA_EP(), 0 );
        assertEquals( item.getDAA_VALUE(), 0 );
        assertEquals( item.getDF17CA_EP(), 0 );
        assertEquals( item.getSVH_EP(), 0 );
        assertEquals( item.getSVH_VALUE(), 0 );
        assertEquals( item.getCATC_EP(), 0 );
        assertEquals( item.getCATC_VALUE(), 0 );
        assertEquals( item.getTAO_EP(), 0 );
        assertEquals( item.getTAO_VALUE(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), true);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for DF17CA_VALUE

// Test for SVH_EP
// test for maximum value
        item.setSVH_EP(1);
        assertEquals( item.getSVH_EP(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRCE_EP(), 0 );
        assertEquals( item.getRCE_VALUE(), 0 );
        assertEquals( item.getRRL_EP(), 0 );
        assertEquals( item.getRRL_VALUE(), 0 );
        assertEquals( item.getPS3_EP(), 0 );
        assertEquals( item.getPS3_VALUE(), 0 );
        assertEquals( item.getTPW_EP(), 0 );
        assertEquals( item.getTWP_VALUE(), 0 );
        assertEquals( item.getTSI_EP(), 0 );
        assertEquals( item.getTSI_VALUE(), 0 );
        assertEquals( item.getMUO_EP(), 0 );
        assertEquals( item.getMUO_VALUE(), 0 );
        assertEquals( item.getRWC_EP(), 0 );
        assertEquals( item.getRWC_VALUE(), 0 );
        assertEquals( item.getDAA_EP(), 0 );
        assertEquals( item.getDAA_VALUE(), 0 );
        assertEquals( item.getDF17CA_EP(), 0 );
        assertEquals( item.getDF17CA_VALUE(), 0 );
        assertEquals( item.getSVH_VALUE(), 0 );
        assertEquals( item.getCATC_EP(), 0 );
        assertEquals( item.getCATC_VALUE(), 0 );
        assertEquals( item.getTAO_EP(), 0 );
        assertEquals( item.getTAO_VALUE(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), true);
        assertEquals( item.isFX4Set(), true);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for SVH_EP

// Test for SVH_VALUE
// test for maximum value
        item.setSVH_VALUE(3);
        assertEquals( item.getSVH_VALUE(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRCE_EP(), 0 );
        assertEquals( item.getRCE_VALUE(), 0 );
        assertEquals( item.getRRL_EP(), 0 );
        assertEquals( item.getRRL_VALUE(), 0 );
        assertEquals( item.getPS3_EP(), 0 );
        assertEquals( item.getPS3_VALUE(), 0 );
        assertEquals( item.getTPW_EP(), 0 );
        assertEquals( item.getTWP_VALUE(), 0 );
        assertEquals( item.getTSI_EP(), 0 );
        assertEquals( item.getTSI_VALUE(), 0 );
        assertEquals( item.getMUO_EP(), 0 );
        assertEquals( item.getMUO_VALUE(), 0 );
        assertEquals( item.getRWC_EP(), 0 );
        assertEquals( item.getRWC_VALUE(), 0 );
        assertEquals( item.getDAA_EP(), 0 );
        assertEquals( item.getDAA_VALUE(), 0 );
        assertEquals( item.getDF17CA_EP(), 0 );
        assertEquals( item.getDF17CA_VALUE(), 0 );
        assertEquals( item.getSVH_EP(), 0 );
        assertEquals( item.getCATC_EP(), 0 );
        assertEquals( item.getCATC_VALUE(), 0 );
        assertEquals( item.getTAO_EP(), 0 );
        assertEquals( item.getTAO_VALUE(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), true);
        assertEquals( item.isFX4Set(), true);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for SVH_VALUE

// Test for CATC_EP
// test for maximum value
        item.setCATC_EP(1);
        assertEquals( item.getCATC_EP(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRCE_EP(), 0 );
        assertEquals( item.getRCE_VALUE(), 0 );
        assertEquals( item.getRRL_EP(), 0 );
        assertEquals( item.getRRL_VALUE(), 0 );
        assertEquals( item.getPS3_EP(), 0 );
        assertEquals( item.getPS3_VALUE(), 0 );
        assertEquals( item.getTPW_EP(), 0 );
        assertEquals( item.getTWP_VALUE(), 0 );
        assertEquals( item.getTSI_EP(), 0 );
        assertEquals( item.getTSI_VALUE(), 0 );
        assertEquals( item.getMUO_EP(), 0 );
        assertEquals( item.getMUO_VALUE(), 0 );
        assertEquals( item.getRWC_EP(), 0 );
        assertEquals( item.getRWC_VALUE(), 0 );
        assertEquals( item.getDAA_EP(), 0 );
        assertEquals( item.getDAA_VALUE(), 0 );
        assertEquals( item.getDF17CA_EP(), 0 );
        assertEquals( item.getDF17CA_VALUE(), 0 );
        assertEquals( item.getSVH_EP(), 0 );
        assertEquals( item.getSVH_VALUE(), 0 );
        assertEquals( item.getCATC_VALUE(), 0 );
        assertEquals( item.getTAO_EP(), 0 );
        assertEquals( item.getTAO_VALUE(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), true);
        assertEquals( item.isFX4Set(), true);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for CATC_EP

// Test for CATC_VALUE
// test for maximum value
        item.setCATC_VALUE(7);
        assertEquals( item.getCATC_VALUE(), 7 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRCE_EP(), 0 );
        assertEquals( item.getRCE_VALUE(), 0 );
        assertEquals( item.getRRL_EP(), 0 );
        assertEquals( item.getRRL_VALUE(), 0 );
        assertEquals( item.getPS3_EP(), 0 );
        assertEquals( item.getPS3_VALUE(), 0 );
        assertEquals( item.getTPW_EP(), 0 );
        assertEquals( item.getTWP_VALUE(), 0 );
        assertEquals( item.getTSI_EP(), 0 );
        assertEquals( item.getTSI_VALUE(), 0 );
        assertEquals( item.getMUO_EP(), 0 );
        assertEquals( item.getMUO_VALUE(), 0 );
        assertEquals( item.getRWC_EP(), 0 );
        assertEquals( item.getRWC_VALUE(), 0 );
        assertEquals( item.getDAA_EP(), 0 );
        assertEquals( item.getDAA_VALUE(), 0 );
        assertEquals( item.getDF17CA_EP(), 0 );
        assertEquals( item.getDF17CA_VALUE(), 0 );
        assertEquals( item.getSVH_EP(), 0 );
        assertEquals( item.getSVH_VALUE(), 0 );
        assertEquals( item.getCATC_EP(), 0 );
        assertEquals( item.getTAO_EP(), 0 );
        assertEquals( item.getTAO_VALUE(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), true);
        assertEquals( item.isFX4Set(), true);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for CATC_VALUE

// Test for TAO_EP
// test for maximum value
        item.setTAO_EP(1);
        assertEquals( item.getTAO_EP(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRCE_EP(), 0 );
        assertEquals( item.getRCE_VALUE(), 0 );
        assertEquals( item.getRRL_EP(), 0 );
        assertEquals( item.getRRL_VALUE(), 0 );
        assertEquals( item.getPS3_EP(), 0 );
        assertEquals( item.getPS3_VALUE(), 0 );
        assertEquals( item.getTPW_EP(), 0 );
        assertEquals( item.getTWP_VALUE(), 0 );
        assertEquals( item.getTSI_EP(), 0 );
        assertEquals( item.getTSI_VALUE(), 0 );
        assertEquals( item.getMUO_EP(), 0 );
        assertEquals( item.getMUO_VALUE(), 0 );
        assertEquals( item.getRWC_EP(), 0 );
        assertEquals( item.getRWC_VALUE(), 0 );
        assertEquals( item.getDAA_EP(), 0 );
        assertEquals( item.getDAA_VALUE(), 0 );
        assertEquals( item.getDF17CA_EP(), 0 );
        assertEquals( item.getDF17CA_VALUE(), 0 );
        assertEquals( item.getSVH_EP(), 0 );
        assertEquals( item.getSVH_VALUE(), 0 );
        assertEquals( item.getCATC_EP(), 0 );
        assertEquals( item.getCATC_VALUE(), 0 );
        assertEquals( item.getTAO_VALUE(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), true);
        assertEquals( item.isFX4Set(), true);
        assertEquals( item.isFX5Set(), true);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for TAO_EP

// Test for TAO_VALUE
// test for maximum value
        item.setTAO_VALUE(31);
        assertEquals( item.getTAO_VALUE(), 31 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRCE_EP(), 0 );
        assertEquals( item.getRCE_VALUE(), 0 );
        assertEquals( item.getRRL_EP(), 0 );
        assertEquals( item.getRRL_VALUE(), 0 );
        assertEquals( item.getPS3_EP(), 0 );
        assertEquals( item.getPS3_VALUE(), 0 );
        assertEquals( item.getTPW_EP(), 0 );
        assertEquals( item.getTWP_VALUE(), 0 );
        assertEquals( item.getTSI_EP(), 0 );
        assertEquals( item.getTSI_VALUE(), 0 );
        assertEquals( item.getMUO_EP(), 0 );
        assertEquals( item.getMUO_VALUE(), 0 );
        assertEquals( item.getRWC_EP(), 0 );
        assertEquals( item.getRWC_VALUE(), 0 );
        assertEquals( item.getDAA_EP(), 0 );
        assertEquals( item.getDAA_VALUE(), 0 );
        assertEquals( item.getDF17CA_EP(), 0 );
        assertEquals( item.getDF17CA_VALUE(), 0 );
        assertEquals( item.getSVH_EP(), 0 );
        assertEquals( item.getSVH_VALUE(), 0 );
        assertEquals( item.getCATC_EP(), 0 );
        assertEquals( item.getCATC_VALUE(), 0 );
        assertEquals( item.getTAO_EP(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), true);
        assertEquals( item.isFX4Set(), true);
        assertEquals( item.isFX5Set(), true);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for TAO_VALUE

// Test for Spare1
// test for maximum value
        item.setSpare1(1);
        assertEquals( item.getSpare1(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRCE_EP(), 0 );
        assertEquals( item.getRCE_VALUE(), 0 );
        assertEquals( item.getRRL_EP(), 0 );
        assertEquals( item.getRRL_VALUE(), 0 );
        assertEquals( item.getPS3_EP(), 0 );
        assertEquals( item.getPS3_VALUE(), 0 );
        assertEquals( item.getTPW_EP(), 0 );
        assertEquals( item.getTWP_VALUE(), 0 );
        assertEquals( item.getTSI_EP(), 0 );
        assertEquals( item.getTSI_VALUE(), 0 );
        assertEquals( item.getMUO_EP(), 0 );
        assertEquals( item.getMUO_VALUE(), 0 );
        assertEquals( item.getRWC_EP(), 0 );
        assertEquals( item.getRWC_VALUE(), 0 );
        assertEquals( item.getDAA_EP(), 0 );
        assertEquals( item.getDAA_VALUE(), 0 );
        assertEquals( item.getDF17CA_EP(), 0 );
        assertEquals( item.getDF17CA_VALUE(), 0 );
        assertEquals( item.getSVH_EP(), 0 );
        assertEquals( item.getSVH_VALUE(), 0 );
        assertEquals( item.getCATC_EP(), 0 );
        assertEquals( item.getCATC_VALUE(), 0 );
        assertEquals( item.getTAO_EP(), 0 );
        assertEquals( item.getTAO_VALUE(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), true);
        assertEquals( item.isFX4Set(), true);
        assertEquals( item.isFX5Set(), true);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for Spare1

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("uap methods")
    public void uapTest() {
        // TEST 2
        // 1. verify that as setting a single field of the item the UAP is filled in
        // 2. each time the item is cleaned up, the UAP becomes empty
        final Ci021_RE_1_5SubfieldSTA item = new Ci021_RE_1_5SubfieldSTA();
        // Link the item to the UAP
        item.setUAPFRN( this, 5 );
        // Verify that the item is empty
        assertEquals( item.isEmpty(), true );
        // Verify that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );

        // TEST 2
// Test for ES
// test for maximum value
        item.setES(1);
        assertEquals( item.getES(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for ES

// Test for UAT
// test for maximum value
        item.setUAT(1);
        assertEquals( item.getUAT(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for UAT

// Test for RCE_EP
// test for maximum value
        item.setRCE_EP(1);
        assertEquals( item.getRCE_EP(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for RCE_EP

// Test for RCE_VALUE
// test for maximum value
        item.setRCE_VALUE(3);
        assertEquals( item.getRCE_VALUE(), 3 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for RCE_VALUE

// Test for RRL_EP
// test for maximum value
        item.setRRL_EP(1);
        assertEquals( item.getRRL_EP(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for RRL_EP

// Test for RRL_VALUE
// test for maximum value
        item.setRRL_VALUE(1);
        assertEquals( item.getRRL_VALUE(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for RRL_VALUE

// Test for PS3_EP
// test for maximum value
        item.setPS3_EP(1);
        assertEquals( item.getPS3_EP(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for PS3_EP

// Test for PS3_VALUE
// test for maximum value
        item.setPS3_VALUE(7);
        assertEquals( item.getPS3_VALUE(), 7 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for PS3_VALUE

// Test for TPW_EP
// test for maximum value
        item.setTPW_EP(1);
        assertEquals( item.getTPW_EP(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TPW_EP

// Test for TWP_VALUE
// test for maximum value
        item.setTWP_VALUE(3);
        assertEquals( item.getTWP_VALUE(), 3 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TWP_VALUE

// Test for TSI_EP
// test for maximum value
        item.setTSI_EP(1);
        assertEquals( item.getTSI_EP(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TSI_EP

// Test for TSI_VALUE
// test for maximum value
        item.setTSI_VALUE(3);
        assertEquals( item.getTSI_VALUE(), 3 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TSI_VALUE

// Test for MUO_EP
// test for maximum value
        item.setMUO_EP(1);
        assertEquals( item.getMUO_EP(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for MUO_EP

// Test for MUO_VALUE
// test for maximum value
        item.setMUO_VALUE(1);
        assertEquals( item.getMUO_VALUE(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for MUO_VALUE

// Test for RWC_EP
// test for maximum value
        item.setRWC_EP(1);
        assertEquals( item.getRWC_EP(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for RWC_EP

// Test for RWC_VALUE
// test for maximum value
        item.setRWC_VALUE(1);
        assertEquals( item.getRWC_VALUE(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for RWC_VALUE

// Test for DAA_EP
// test for maximum value
        item.setDAA_EP(1);
        assertEquals( item.getDAA_EP(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for DAA_EP

// Test for DAA_VALUE
// test for maximum value
        item.setDAA_VALUE(3);
        assertEquals( item.getDAA_VALUE(), 3 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for DAA_VALUE

// Test for DF17CA_EP
// test for maximum value
        item.setDF17CA_EP(1);
        assertEquals( item.getDF17CA_EP(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for DF17CA_EP

// Test for DF17CA_VALUE
// test for maximum value
        item.setDF17CA_VALUE(7);
        assertEquals( item.getDF17CA_VALUE(), 7 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for DF17CA_VALUE

// Test for SVH_EP
// test for maximum value
        item.setSVH_EP(1);
        assertEquals( item.getSVH_EP(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for SVH_EP

// Test for SVH_VALUE
// test for maximum value
        item.setSVH_VALUE(3);
        assertEquals( item.getSVH_VALUE(), 3 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for SVH_VALUE

// Test for CATC_EP
// test for maximum value
        item.setCATC_EP(1);
        assertEquals( item.getCATC_EP(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for CATC_EP

// Test for CATC_VALUE
// test for maximum value
        item.setCATC_VALUE(7);
        assertEquals( item.getCATC_VALUE(), 7 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for CATC_VALUE

// Test for TAO_EP
// test for maximum value
        item.setTAO_EP(1);
        assertEquals( item.getTAO_EP(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TAO_EP

// Test for TAO_VALUE
// test for maximum value
        item.setTAO_VALUE(31);
        assertEquals( item.getTAO_VALUE(), 31 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TAO_VALUE

// Test for Spare1
// test for maximum value
        item.setSpare1(1);
        assertEquals( item.getSpare1(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for Spare1

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("serialize methods")
    public void serializeTest() {
        // TEST 3
        final Ci021_RE_1_5SubfieldSTA item = new Ci021_RE_1_5SubfieldSTA();
        item.setUAPFRN( this, 5 );
        assertEquals( item.isEmpty(), true );
        assertEquals( m_uap.isEmpty(), true );

        // TEST 3
        AtxjArrayOutputStream serial = new AtxjArrayOutputStream(1000);

// serialize returns an empty string for an empty item
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "" );

// Test for ES
// test for maximum value
        item.setES(1);
        assertEquals( item.getES(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "80" );
        item.clear();
// End test for ES

// Test for UAT
// test for maximum value
        item.setUAT(1);
        assertEquals( item.getUAT(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "40" );
        item.clear();
// End test for UAT

// Test for RCE_EP
// test for maximum value
        item.setRCE_EP(1);
        assertEquals( item.getRCE_EP(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "20" );
        item.clear();
// End test for RCE_EP

// Test for RCE_VALUE
// test for maximum value
        item.setRCE_VALUE(3);
        assertEquals( item.getRCE_VALUE(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "18" );
        item.clear();
// End test for RCE_VALUE

// Test for RRL_EP
// test for maximum value
        item.setRRL_EP(1);
        assertEquals( item.getRRL_EP(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "04" );
        item.clear();
// End test for RRL_EP

// Test for RRL_VALUE
// test for maximum value
        item.setRRL_VALUE(1);
        assertEquals( item.getRRL_VALUE(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "02" );
        item.clear();
// End test for RRL_VALUE

// Test for PS3_EP
// test for maximum value
        item.setPS3_EP(1);
        assertEquals( item.getPS3_EP(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 80" );
        item.clear();
// End test for PS3_EP

// Test for PS3_VALUE
// test for maximum value
        item.setPS3_VALUE(7);
        assertEquals( item.getPS3_VALUE(), 7 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 70" );
        item.clear();
// End test for PS3_VALUE

// Test for TPW_EP
// test for maximum value
        item.setTPW_EP(1);
        assertEquals( item.getTPW_EP(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 08" );
        item.clear();
// End test for TPW_EP

// Test for TWP_VALUE
// test for maximum value
        item.setTWP_VALUE(3);
        assertEquals( item.getTWP_VALUE(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 06" );
        item.clear();
// End test for TWP_VALUE

// Test for TSI_EP
// test for maximum value
        item.setTSI_EP(1);
        assertEquals( item.getTSI_EP(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 80" );
        item.clear();
// End test for TSI_EP

// Test for TSI_VALUE
// test for maximum value
        item.setTSI_VALUE(3);
        assertEquals( item.getTSI_VALUE(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 60" );
        item.clear();
// End test for TSI_VALUE

// Test for MUO_EP
// test for maximum value
        item.setMUO_EP(1);
        assertEquals( item.getMUO_EP(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 10" );
        item.clear();
// End test for MUO_EP

// Test for MUO_VALUE
// test for maximum value
        item.setMUO_VALUE(1);
        assertEquals( item.getMUO_VALUE(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 08" );
        item.clear();
// End test for MUO_VALUE

// Test for RWC_EP
// test for maximum value
        item.setRWC_EP(1);
        assertEquals( item.getRWC_EP(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 04" );
        item.clear();
// End test for RWC_EP

// Test for RWC_VALUE
// test for maximum value
        item.setRWC_VALUE(1);
        assertEquals( item.getRWC_VALUE(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 02" );
        item.clear();
// End test for RWC_VALUE

// Test for DAA_EP
// test for maximum value
        item.setDAA_EP(1);
        assertEquals( item.getDAA_EP(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 01 80" );
        item.clear();
// End test for DAA_EP

// Test for DAA_VALUE
// test for maximum value
        item.setDAA_VALUE(3);
        assertEquals( item.getDAA_VALUE(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 01 60" );
        item.clear();
// End test for DAA_VALUE

// Test for DF17CA_EP
// test for maximum value
        item.setDF17CA_EP(1);
        assertEquals( item.getDF17CA_EP(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 01 10" );
        item.clear();
// End test for DF17CA_EP

// Test for DF17CA_VALUE
// test for maximum value
        item.setDF17CA_VALUE(7);
        assertEquals( item.getDF17CA_VALUE(), 7 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 01 0e" );
        item.clear();
// End test for DF17CA_VALUE

// Test for SVH_EP
// test for maximum value
        item.setSVH_EP(1);
        assertEquals( item.getSVH_EP(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 01 01 80" );
        item.clear();
// End test for SVH_EP

// Test for SVH_VALUE
// test for maximum value
        item.setSVH_VALUE(3);
        assertEquals( item.getSVH_VALUE(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 01 01 60" );
        item.clear();
// End test for SVH_VALUE

// Test for CATC_EP
// test for maximum value
        item.setCATC_EP(1);
        assertEquals( item.getCATC_EP(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 01 01 10" );
        item.clear();
// End test for CATC_EP

// Test for CATC_VALUE
// test for maximum value
        item.setCATC_VALUE(7);
        assertEquals( item.getCATC_VALUE(), 7 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 01 01 0e" );
        item.clear();
// End test for CATC_VALUE

// Test for TAO_EP
// test for maximum value
        item.setTAO_EP(1);
        assertEquals( item.getTAO_EP(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 01 01 01 80" );
        item.clear();
// End test for TAO_EP

// Test for TAO_VALUE
// test for maximum value
        item.setTAO_VALUE(31);
        assertEquals( item.getTAO_VALUE(), 31 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 01 01 01 7c" );
        item.clear();
// End test for TAO_VALUE

// Test for Spare1
// test for maximum value
        item.setSpare1(1);
        assertEquals( item.getSpare1(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 01 01 01 02" );
        item.clear();
// End test for Spare1

        // test for serialize overflow
        serial.reset();
        // test for maximum value
        item.setES(1);
        assertEquals( item.getES(), 1 );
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
        final Ci021_RE_1_5SubfieldSTA item = new Ci021_RE_1_5SubfieldSTA();
        item.setUAPFRN( this, 5 );

        byte[] src0 = utils.hexString2ByteArray( "01 01 01 01 01 00" );
        AtxjArrayInputStream atxjStream0 = new AtxjArrayInputStream( src0 );
        int start_position0 = src0.length;
        this.setFRN(5);
// unserialize the item
        item.unserialize( atxjStream0 );
// verify that all the input string has been read
        assertEquals( start_position0, atxjStream0.count() );
// verify the content of ES
        assertEquals( item.getES(), 0 );
// verify the content of UAT
        assertEquals( item.getUAT(), 0 );
// verify the content of RCE_EP
        assertEquals( item.getRCE_EP(), 0 );
// verify the content of RCE_VALUE
        assertEquals( item.getRCE_VALUE(), 0 );
// verify the content of RRL_EP
        assertEquals( item.getRRL_EP(), 0 );
// verify the content of RRL_VALUE
        assertEquals( item.getRRL_VALUE(), 0 );
// verify the content of PS3_EP
        assertEquals( item.getPS3_EP(), 0 );
// verify the content of PS3_VALUE
        assertEquals( item.getPS3_VALUE(), 0 );
// verify the content of TPW_EP
        assertEquals( item.getTPW_EP(), 0 );
// verify the content of TWP_VALUE
        assertEquals( item.getTWP_VALUE(), 0 );
// verify the content of TSI_EP
        assertEquals( item.getTSI_EP(), 0 );
// verify the content of TSI_VALUE
        assertEquals( item.getTSI_VALUE(), 0 );
// verify the content of MUO_EP
        assertEquals( item.getMUO_EP(), 0 );
// verify the content of MUO_VALUE
        assertEquals( item.getMUO_VALUE(), 0 );
// verify the content of RWC_EP
        assertEquals( item.getRWC_EP(), 0 );
// verify the content of RWC_VALUE
        assertEquals( item.getRWC_VALUE(), 0 );
// verify the content of DAA_EP
        assertEquals( item.getDAA_EP(), 0 );
// verify the content of DAA_VALUE
        assertEquals( item.getDAA_VALUE(), 0 );
// verify the content of DF17CA_EP
        assertEquals( item.getDF17CA_EP(), 0 );
// verify the content of DF17CA_VALUE
        assertEquals( item.getDF17CA_VALUE(), 0 );
// verify the content of SVH_EP
        assertEquals( item.getSVH_EP(), 0 );
// verify the content of SVH_VALUE
        assertEquals( item.getSVH_VALUE(), 0 );
// verify the content of CATC_EP
        assertEquals( item.getCATC_EP(), 0 );
// verify the content of CATC_VALUE
        assertEquals( item.getCATC_VALUE(), 0 );
// verify the content of TAO_EP
        assertEquals( item.getTAO_EP(), 0 );
// verify the content of TAO_VALUE
        assertEquals( item.getTAO_VALUE(), 0 );
// verify the content of Spare1
        assertEquals( item.getSpare1(), 0 );
// verify that UAP has been set
        assertEquals( m_uap.isEmpty(), false );

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream0 ), -1 );
// clean up
        item.clear();

        byte[] src1 = utils.hexString2ByteArray( "ff ff ff ff ff fe" );
        AtxjArrayInputStream atxjStream1 = new AtxjArrayInputStream( src1 );
        int start_position1 = src1.length;
        this.setFRN(5);
// unserialize the item
        item.unserialize( atxjStream1 );
// verify that all the input string has been read
        assertEquals( start_position1, atxjStream1.count() );
// verify the content of ES
        assertEquals( item.getES(), 1);
// verify the content of UAT
        assertEquals( item.getUAT(), 1);
// verify the content of RCE_EP
        assertEquals( item.getRCE_EP(), 1);
// verify the content of RCE_VALUE
        assertEquals( item.getRCE_VALUE(), 3);
// verify the content of RRL_EP
        assertEquals( item.getRRL_EP(), 1);
// verify the content of RRL_VALUE
        assertEquals( item.getRRL_VALUE(), 1);
// verify the content of PS3_EP
        assertEquals( item.getPS3_EP(), 1);
// verify the content of PS3_VALUE
        assertEquals( item.getPS3_VALUE(), 7);
// verify the content of TPW_EP
        assertEquals( item.getTPW_EP(), 1);
// verify the content of TWP_VALUE
        assertEquals( item.getTWP_VALUE(), 3);
// verify the content of TSI_EP
        assertEquals( item.getTSI_EP(), 1);
// verify the content of TSI_VALUE
        assertEquals( item.getTSI_VALUE(), 3);
// verify the content of MUO_EP
        assertEquals( item.getMUO_EP(), 1);
// verify the content of MUO_VALUE
        assertEquals( item.getMUO_VALUE(), 1);
// verify the content of RWC_EP
        assertEquals( item.getRWC_EP(), 1);
// verify the content of RWC_VALUE
        assertEquals( item.getRWC_VALUE(), 1);
// verify the content of DAA_EP
        assertEquals( item.getDAA_EP(), 1);
// verify the content of DAA_VALUE
        assertEquals( item.getDAA_VALUE(), 3);
// verify the content of DF17CA_EP
        assertEquals( item.getDF17CA_EP(), 1);
// verify the content of DF17CA_VALUE
        assertEquals( item.getDF17CA_VALUE(), 7);
// verify the content of SVH_EP
        assertEquals( item.getSVH_EP(), 1);
// verify the content of SVH_VALUE
        assertEquals( item.getSVH_VALUE(), 3);
// verify the content of CATC_EP
        assertEquals( item.getCATC_EP(), 1);
// verify the content of CATC_VALUE
        assertEquals( item.getCATC_VALUE(), 7);
// verify the content of TAO_EP
        assertEquals( item.getTAO_EP(), 1);
// verify the content of TAO_VALUE
        assertEquals( item.getTAO_VALUE(), 31);
// verify the content of Spare1
        assertEquals( item.getSpare1(), 1);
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
        assertTrue( m_uap.to_string().isEmpty() );

        final Ci021_RE_1_5SubfieldSTA item_src = new Ci021_RE_1_5SubfieldSTA();
        this.setFRN(17);
        // link the uap to the item
        item_src.setUAPFRN( this, 17 );

        // set the item
        item_src.setES(1 );
        item_src.setUAT(1 );
        item_src.setRCE_EP(1 );
        item_src.setRCE_VALUE(3 );
        item_src.setRRL_EP(1 );
        item_src.setRRL_VALUE(1 );
        item_src.setPS3_EP(1 );
        item_src.setPS3_VALUE(7 );
        item_src.setTPW_EP(1 );
        item_src.setTWP_VALUE(3 );
        item_src.setTSI_EP(1 );
        item_src.setTSI_VALUE(3 );
        item_src.setMUO_EP(1 );
        item_src.setMUO_VALUE(1 );
        item_src.setRWC_EP(1 );
        item_src.setRWC_VALUE(1 );
        item_src.setDAA_EP(1 );
        item_src.setDAA_VALUE(3 );
        item_src.setDF17CA_EP(1 );
        item_src.setDF17CA_VALUE(7 );
        item_src.setSVH_EP(1 );
        item_src.setSVH_VALUE(3 );
        item_src.setCATC_EP(1 );
        item_src.setCATC_VALUE(7 );
        item_src.setTAO_EP(1 );
        item_src.setTAO_VALUE(31 );
        item_src.setSpare1(1 );

        assertEquals( item_src.isEmpty(), false );

        // verify that the UAP is changed: bit 17 high (17 starting from 0)
        String str = m_uap.to_string();
        assertEquals(str, "00000001 00000001 01000000");

        // destination item
        final Ci021_RE_1_5SubfieldSTA item_dst = new Ci021_RE_1_5SubfieldSTA();
        assertEquals( item_dst.isEmpty(), true );

        // assignment
        item_dst.set(item_src);

        // verify the correctness of the assignment
        // verify the content of ES
        assertEquals( item_dst.getES(), 1);
// verify the content of UAT
        assertEquals( item_dst.getUAT(), 1);
// verify the content of RCE_EP
        assertEquals( item_dst.getRCE_EP(), 1);
// verify the content of RCE_VALUE
        assertEquals( item_dst.getRCE_VALUE(), 3);
// verify the content of RRL_EP
        assertEquals( item_dst.getRRL_EP(), 1);
// verify the content of RRL_VALUE
        assertEquals( item_dst.getRRL_VALUE(), 1);
// verify the content of PS3_EP
        assertEquals( item_dst.getPS3_EP(), 1);
// verify the content of PS3_VALUE
        assertEquals( item_dst.getPS3_VALUE(), 7);
// verify the content of TPW_EP
        assertEquals( item_dst.getTPW_EP(), 1);
// verify the content of TWP_VALUE
        assertEquals( item_dst.getTWP_VALUE(), 3);
// verify the content of TSI_EP
        assertEquals( item_dst.getTSI_EP(), 1);
// verify the content of TSI_VALUE
        assertEquals( item_dst.getTSI_VALUE(), 3);
// verify the content of MUO_EP
        assertEquals( item_dst.getMUO_EP(), 1);
// verify the content of MUO_VALUE
        assertEquals( item_dst.getMUO_VALUE(), 1);
// verify the content of RWC_EP
        assertEquals( item_dst.getRWC_EP(), 1);
// verify the content of RWC_VALUE
        assertEquals( item_dst.getRWC_VALUE(), 1);
// verify the content of DAA_EP
        assertEquals( item_dst.getDAA_EP(), 1);
// verify the content of DAA_VALUE
        assertEquals( item_dst.getDAA_VALUE(), 3);
// verify the content of DF17CA_EP
        assertEquals( item_dst.getDF17CA_EP(), 1);
// verify the content of DF17CA_VALUE
        assertEquals( item_dst.getDF17CA_VALUE(), 7);
// verify the content of SVH_EP
        assertEquals( item_dst.getSVH_EP(), 1);
// verify the content of SVH_VALUE
        assertEquals( item_dst.getSVH_VALUE(), 3);
// verify the content of CATC_EP
        assertEquals( item_dst.getCATC_EP(), 1);
// verify the content of CATC_VALUE
        assertEquals( item_dst.getCATC_VALUE(), 7);
// verify the content of TAO_EP
        assertEquals( item_dst.getTAO_EP(), 1);
// verify the content of TAO_VALUE
        assertEquals( item_dst.getTAO_VALUE(), 31);
// verify the content of Spare1
        assertEquals( item_dst.getSpare1(), 1);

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

        final Ci021_RE_1_5SubfieldSTA item_src = new Ci021_RE_1_5SubfieldSTA();
        this.setFRN(10);
        // link the uap to the item
        item_src.setUAPFRN( this, 10 );
        // set the item
        item_src.setES(1 );
        item_src.setUAT(1 );
        item_src.setRCE_EP(1 );
        item_src.setRCE_VALUE(3 );
        item_src.setRRL_EP(1 );
        item_src.setRRL_VALUE(1 );
        item_src.setPS3_EP(1 );
        item_src.setPS3_VALUE(7 );
        item_src.setTPW_EP(1 );
        item_src.setTWP_VALUE(3 );
        item_src.setTSI_EP(1 );
        item_src.setTSI_VALUE(3 );
        item_src.setMUO_EP(1 );
        item_src.setMUO_VALUE(1 );
        item_src.setRWC_EP(1 );
        item_src.setRWC_VALUE(1 );
        item_src.setDAA_EP(1 );
        item_src.setDAA_VALUE(3 );
        item_src.setDF17CA_EP(1 );
        item_src.setDF17CA_VALUE(7 );
        item_src.setSVH_EP(1 );
        item_src.setSVH_VALUE(3 );
        item_src.setCATC_EP(1 );
        item_src.setCATC_VALUE(7 );
        item_src.setTAO_EP(1 );
        item_src.setTAO_VALUE(31 );
        item_src.setSpare1(1 );

        assertEquals( item_src.isEmpty(), false );
        // verify that the UAP has been changed: bit 10 high (10 startingfrom 0)
        assertEquals( m_uap.to_string(), "00000001 00100000" );

        // Copy
        Ci021_RE_1_5SubfieldSTA item_dst = new Ci021_RE_1_5SubfieldSTA(item_src);

        // verify the content of ES
        assertEquals( item_dst.getES(), 1);
// verify the content of UAT
        assertEquals( item_dst.getUAT(), 1);
// verify the content of RCE_EP
        assertEquals( item_dst.getRCE_EP(), 1);
// verify the content of RCE_VALUE
        assertEquals( item_dst.getRCE_VALUE(), 3);
// verify the content of RRL_EP
        assertEquals( item_dst.getRRL_EP(), 1);
// verify the content of RRL_VALUE
        assertEquals( item_dst.getRRL_VALUE(), 1);
// verify the content of PS3_EP
        assertEquals( item_dst.getPS3_EP(), 1);
// verify the content of PS3_VALUE
        assertEquals( item_dst.getPS3_VALUE(), 7);
// verify the content of TPW_EP
        assertEquals( item_dst.getTPW_EP(), 1);
// verify the content of TWP_VALUE
        assertEquals( item_dst.getTWP_VALUE(), 3);
// verify the content of TSI_EP
        assertEquals( item_dst.getTSI_EP(), 1);
// verify the content of TSI_VALUE
        assertEquals( item_dst.getTSI_VALUE(), 3);
// verify the content of MUO_EP
        assertEquals( item_dst.getMUO_EP(), 1);
// verify the content of MUO_VALUE
        assertEquals( item_dst.getMUO_VALUE(), 1);
// verify the content of RWC_EP
        assertEquals( item_dst.getRWC_EP(), 1);
// verify the content of RWC_VALUE
        assertEquals( item_dst.getRWC_VALUE(), 1);
// verify the content of DAA_EP
        assertEquals( item_dst.getDAA_EP(), 1);
// verify the content of DAA_VALUE
        assertEquals( item_dst.getDAA_VALUE(), 3);
// verify the content of DF17CA_EP
        assertEquals( item_dst.getDF17CA_EP(), 1);
// verify the content of DF17CA_VALUE
        assertEquals( item_dst.getDF17CA_VALUE(), 7);
// verify the content of SVH_EP
        assertEquals( item_dst.getSVH_EP(), 1);
// verify the content of SVH_VALUE
        assertEquals( item_dst.getSVH_VALUE(), 3);
// verify the content of CATC_EP
        assertEquals( item_dst.getCATC_EP(), 1);
// verify the content of CATC_VALUE
        assertEquals( item_dst.getCATC_VALUE(), 7);
// verify the content of TAO_EP
        assertEquals( item_dst.getTAO_EP(), 1);
// verify the content of TAO_VALUE
        assertEquals( item_dst.getTAO_VALUE(), 31);
// verify the content of Spare1
        assertEquals( item_dst.getSpare1(), 1);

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
        assertFalse(Ci021_RE_1_5SubfieldSTA.mandatory());

    }
}
