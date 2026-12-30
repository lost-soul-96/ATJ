
// TYPE Fixed

package atxj.CBDSVer1_0;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertArrayEquals;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import atxj.categories.CBDSVer1_0.CBDS_40_SelectedVerticalIntention;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.Uap;
import atxj.common.UapBasedParent;
import atxj.utils.utils;

public class tstCBDS_40_SelectedVerticalIntention implements UapBasedParent {

    protected Uap m_uap = new Uap(32);

    protected byte[] m_string;
    protected byte[] m_zeroed_string;

    // You can remove any or all of the following functions if their bodies would
    // be empty.

    public tstCBDS_40_SelectedVerticalIntention() {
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
    @DisplayName("empty method")
    public void emptyTest() {
        // check that the empty item can not be serialized
        final CBDS_40_SelectedVerticalIntention item = new CBDS_40_SelectedVerticalIntention();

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

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("set/get methods")
    public void setGetTest() {
        // TEST 1
        // verify that after filling one field of the item the others remain set to 0
        final CBDS_40_SelectedVerticalIntention item = new CBDS_40_SelectedVerticalIntention();
        this.setFRN(5);
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);

        // Test for MCP_ALT_STATUS
// test for minimum value
        item.setMCP_ALT_STATUS(0);
        assertEquals( item.getMCP_ALT_STATUS(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMCP_ALT(), 0 );
        assertEquals( item.getFMS_ALT_STATUS(), 0 );
        assertEquals( item.getFMS_ALT(), 0 );
        assertEquals( item.getBP_STATUS(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getMODE_STATUS(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getALT_HOLD(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTARGET_ALT_STATUS(), 0 );
        assertEquals( item.getTARGET_ALT_SOURCE(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setMCP_ALT_STATUS(1);
        assertEquals( item.getMCP_ALT_STATUS(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMCP_ALT(), 0 );
        assertEquals( item.getFMS_ALT_STATUS(), 0 );
        assertEquals( item.getFMS_ALT(), 0 );
        assertEquals( item.getBP_STATUS(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getMODE_STATUS(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getALT_HOLD(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTARGET_ALT_STATUS(), 0 );
        assertEquals( item.getTARGET_ALT_SOURCE(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for MCP_ALT_STATUS

// Test for MCP_ALT
// test for minimum value
        item.setMCP_ALT(0);
        assertEquals( item.getMCP_ALT(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMCP_ALT_STATUS(), 0 );
        assertEquals( item.getFMS_ALT_STATUS(), 0 );
        assertEquals( item.getFMS_ALT(), 0 );
        assertEquals( item.getBP_STATUS(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getMODE_STATUS(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getALT_HOLD(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTARGET_ALT_STATUS(), 0 );
        assertEquals( item.getTARGET_ALT_SOURCE(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setMCP_ALT(4095);
        assertEquals( item.getMCP_ALT(), 4095 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMCP_ALT_STATUS(), 0 );
        assertEquals( item.getFMS_ALT_STATUS(), 0 );
        assertEquals( item.getFMS_ALT(), 0 );
        assertEquals( item.getBP_STATUS(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getMODE_STATUS(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getALT_HOLD(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTARGET_ALT_STATUS(), 0 );
        assertEquals( item.getTARGET_ALT_SOURCE(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for MCP_ALT

// Test for FMS_ALT_STATUS
// test for minimum value
        item.setFMS_ALT_STATUS(0);
        assertEquals( item.getFMS_ALT_STATUS(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMCP_ALT_STATUS(), 0 );
        assertEquals( item.getMCP_ALT(), 0 );
        assertEquals( item.getFMS_ALT(), 0 );
        assertEquals( item.getBP_STATUS(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getMODE_STATUS(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getALT_HOLD(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTARGET_ALT_STATUS(), 0 );
        assertEquals( item.getTARGET_ALT_SOURCE(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setFMS_ALT_STATUS(1);
        assertEquals( item.getFMS_ALT_STATUS(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMCP_ALT_STATUS(), 0 );
        assertEquals( item.getMCP_ALT(), 0 );
        assertEquals( item.getFMS_ALT(), 0 );
        assertEquals( item.getBP_STATUS(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getMODE_STATUS(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getALT_HOLD(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTARGET_ALT_STATUS(), 0 );
        assertEquals( item.getTARGET_ALT_SOURCE(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for FMS_ALT_STATUS

// Test for FMS_ALT
// test for minimum value
        item.setFMS_ALT(0);
        assertEquals( item.getFMS_ALT(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMCP_ALT_STATUS(), 0 );
        assertEquals( item.getMCP_ALT(), 0 );
        assertEquals( item.getFMS_ALT_STATUS(), 0 );
        assertEquals( item.getBP_STATUS(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getMODE_STATUS(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getALT_HOLD(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTARGET_ALT_STATUS(), 0 );
        assertEquals( item.getTARGET_ALT_SOURCE(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setFMS_ALT(4095);
        assertEquals( item.getFMS_ALT(), 4095 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMCP_ALT_STATUS(), 0 );
        assertEquals( item.getMCP_ALT(), 0 );
        assertEquals( item.getFMS_ALT_STATUS(), 0 );
        assertEquals( item.getBP_STATUS(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getMODE_STATUS(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getALT_HOLD(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTARGET_ALT_STATUS(), 0 );
        assertEquals( item.getTARGET_ALT_SOURCE(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for FMS_ALT

// Test for BP_STATUS
// test for minimum value
        item.setBP_STATUS(0);
        assertEquals( item.getBP_STATUS(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMCP_ALT_STATUS(), 0 );
        assertEquals( item.getMCP_ALT(), 0 );
        assertEquals( item.getFMS_ALT_STATUS(), 0 );
        assertEquals( item.getFMS_ALT(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getMODE_STATUS(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getALT_HOLD(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTARGET_ALT_STATUS(), 0 );
        assertEquals( item.getTARGET_ALT_SOURCE(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setBP_STATUS(1);
        assertEquals( item.getBP_STATUS(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMCP_ALT_STATUS(), 0 );
        assertEquals( item.getMCP_ALT(), 0 );
        assertEquals( item.getFMS_ALT_STATUS(), 0 );
        assertEquals( item.getFMS_ALT(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getMODE_STATUS(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getALT_HOLD(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTARGET_ALT_STATUS(), 0 );
        assertEquals( item.getTARGET_ALT_SOURCE(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for BP_STATUS

// Test for BP
// test for minimum value
        item.setBP(0);
        assertEquals( item.getBP(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMCP_ALT_STATUS(), 0 );
        assertEquals( item.getMCP_ALT(), 0 );
        assertEquals( item.getFMS_ALT_STATUS(), 0 );
        assertEquals( item.getFMS_ALT(), 0 );
        assertEquals( item.getBP_STATUS(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getMODE_STATUS(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getALT_HOLD(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTARGET_ALT_STATUS(), 0 );
        assertEquals( item.getTARGET_ALT_SOURCE(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setBP(4095);
        assertEquals( item.getBP(), 4095 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMCP_ALT_STATUS(), 0 );
        assertEquals( item.getMCP_ALT(), 0 );
        assertEquals( item.getFMS_ALT_STATUS(), 0 );
        assertEquals( item.getFMS_ALT(), 0 );
        assertEquals( item.getBP_STATUS(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getMODE_STATUS(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getALT_HOLD(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTARGET_ALT_STATUS(), 0 );
        assertEquals( item.getTARGET_ALT_SOURCE(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for BP

// Test for res1
// test for minimum value
        item.setres1(0);
        assertEquals( item.getres1(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMCP_ALT_STATUS(), 0 );
        assertEquals( item.getMCP_ALT(), 0 );
        assertEquals( item.getFMS_ALT_STATUS(), 0 );
        assertEquals( item.getFMS_ALT(), 0 );
        assertEquals( item.getBP_STATUS(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getMODE_STATUS(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getALT_HOLD(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTARGET_ALT_STATUS(), 0 );
        assertEquals( item.getTARGET_ALT_SOURCE(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setres1(255);
        assertEquals( item.getres1(), 255 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMCP_ALT_STATUS(), 0 );
        assertEquals( item.getMCP_ALT(), 0 );
        assertEquals( item.getFMS_ALT_STATUS(), 0 );
        assertEquals( item.getFMS_ALT(), 0 );
        assertEquals( item.getBP_STATUS(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getMODE_STATUS(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getALT_HOLD(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTARGET_ALT_STATUS(), 0 );
        assertEquals( item.getTARGET_ALT_SOURCE(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for res1

// Test for MODE_STATUS
// test for minimum value
        item.setMODE_STATUS(0);
        assertEquals( item.getMODE_STATUS(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMCP_ALT_STATUS(), 0 );
        assertEquals( item.getMCP_ALT(), 0 );
        assertEquals( item.getFMS_ALT_STATUS(), 0 );
        assertEquals( item.getFMS_ALT(), 0 );
        assertEquals( item.getBP_STATUS(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getALT_HOLD(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTARGET_ALT_STATUS(), 0 );
        assertEquals( item.getTARGET_ALT_SOURCE(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setMODE_STATUS(1);
        assertEquals( item.getMODE_STATUS(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMCP_ALT_STATUS(), 0 );
        assertEquals( item.getMCP_ALT(), 0 );
        assertEquals( item.getFMS_ALT_STATUS(), 0 );
        assertEquals( item.getFMS_ALT(), 0 );
        assertEquals( item.getBP_STATUS(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getALT_HOLD(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTARGET_ALT_STATUS(), 0 );
        assertEquals( item.getTARGET_ALT_SOURCE(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for MODE_STATUS

// Test for VNAV
// test for minimum value
        item.setVNAV(0);
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMCP_ALT_STATUS(), 0 );
        assertEquals( item.getMCP_ALT(), 0 );
        assertEquals( item.getFMS_ALT_STATUS(), 0 );
        assertEquals( item.getFMS_ALT(), 0 );
        assertEquals( item.getBP_STATUS(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getMODE_STATUS(), 0 );
        assertEquals( item.getALT_HOLD(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTARGET_ALT_STATUS(), 0 );
        assertEquals( item.getTARGET_ALT_SOURCE(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setVNAV(1);
        assertEquals( item.getVNAV(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMCP_ALT_STATUS(), 0 );
        assertEquals( item.getMCP_ALT(), 0 );
        assertEquals( item.getFMS_ALT_STATUS(), 0 );
        assertEquals( item.getFMS_ALT(), 0 );
        assertEquals( item.getBP_STATUS(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getMODE_STATUS(), 0 );
        assertEquals( item.getALT_HOLD(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTARGET_ALT_STATUS(), 0 );
        assertEquals( item.getTARGET_ALT_SOURCE(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for VNAV

// Test for ALT_HOLD
// test for minimum value
        item.setALT_HOLD(0);
        assertEquals( item.getALT_HOLD(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMCP_ALT_STATUS(), 0 );
        assertEquals( item.getMCP_ALT(), 0 );
        assertEquals( item.getFMS_ALT_STATUS(), 0 );
        assertEquals( item.getFMS_ALT(), 0 );
        assertEquals( item.getBP_STATUS(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getMODE_STATUS(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTARGET_ALT_STATUS(), 0 );
        assertEquals( item.getTARGET_ALT_SOURCE(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setALT_HOLD(1);
        assertEquals( item.getALT_HOLD(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMCP_ALT_STATUS(), 0 );
        assertEquals( item.getMCP_ALT(), 0 );
        assertEquals( item.getFMS_ALT_STATUS(), 0 );
        assertEquals( item.getFMS_ALT(), 0 );
        assertEquals( item.getBP_STATUS(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getMODE_STATUS(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTARGET_ALT_STATUS(), 0 );
        assertEquals( item.getTARGET_ALT_SOURCE(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for ALT_HOLD

// Test for APP
// test for minimum value
        item.setAPP(0);
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMCP_ALT_STATUS(), 0 );
        assertEquals( item.getMCP_ALT(), 0 );
        assertEquals( item.getFMS_ALT_STATUS(), 0 );
        assertEquals( item.getFMS_ALT(), 0 );
        assertEquals( item.getBP_STATUS(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getMODE_STATUS(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getALT_HOLD(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTARGET_ALT_STATUS(), 0 );
        assertEquals( item.getTARGET_ALT_SOURCE(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setAPP(1);
        assertEquals( item.getAPP(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMCP_ALT_STATUS(), 0 );
        assertEquals( item.getMCP_ALT(), 0 );
        assertEquals( item.getFMS_ALT_STATUS(), 0 );
        assertEquals( item.getFMS_ALT(), 0 );
        assertEquals( item.getBP_STATUS(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getMODE_STATUS(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getALT_HOLD(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTARGET_ALT_STATUS(), 0 );
        assertEquals( item.getTARGET_ALT_SOURCE(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for APP

// Test for res2
// test for minimum value
        item.setres2(0);
        assertEquals( item.getres2(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMCP_ALT_STATUS(), 0 );
        assertEquals( item.getMCP_ALT(), 0 );
        assertEquals( item.getFMS_ALT_STATUS(), 0 );
        assertEquals( item.getFMS_ALT(), 0 );
        assertEquals( item.getBP_STATUS(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getMODE_STATUS(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getALT_HOLD(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getTARGET_ALT_STATUS(), 0 );
        assertEquals( item.getTARGET_ALT_SOURCE(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setres2(3);
        assertEquals( item.getres2(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMCP_ALT_STATUS(), 0 );
        assertEquals( item.getMCP_ALT(), 0 );
        assertEquals( item.getFMS_ALT_STATUS(), 0 );
        assertEquals( item.getFMS_ALT(), 0 );
        assertEquals( item.getBP_STATUS(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getMODE_STATUS(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getALT_HOLD(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getTARGET_ALT_STATUS(), 0 );
        assertEquals( item.getTARGET_ALT_SOURCE(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for res2

// Test for TARGET_ALT_STATUS
// test for minimum value
        item.setTARGET_ALT_STATUS(0);
        assertEquals( item.getTARGET_ALT_STATUS(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMCP_ALT_STATUS(), 0 );
        assertEquals( item.getMCP_ALT(), 0 );
        assertEquals( item.getFMS_ALT_STATUS(), 0 );
        assertEquals( item.getFMS_ALT(), 0 );
        assertEquals( item.getBP_STATUS(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getMODE_STATUS(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getALT_HOLD(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTARGET_ALT_SOURCE(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setTARGET_ALT_STATUS(1);
        assertEquals( item.getTARGET_ALT_STATUS(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMCP_ALT_STATUS(), 0 );
        assertEquals( item.getMCP_ALT(), 0 );
        assertEquals( item.getFMS_ALT_STATUS(), 0 );
        assertEquals( item.getFMS_ALT(), 0 );
        assertEquals( item.getBP_STATUS(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getMODE_STATUS(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getALT_HOLD(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTARGET_ALT_SOURCE(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for TARGET_ALT_STATUS

// Test for TARGET_ALT_SOURCE
// test for minimum value
        item.setTARGET_ALT_SOURCE(0);
        assertEquals( item.getTARGET_ALT_SOURCE(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMCP_ALT_STATUS(), 0 );
        assertEquals( item.getMCP_ALT(), 0 );
        assertEquals( item.getFMS_ALT_STATUS(), 0 );
        assertEquals( item.getFMS_ALT(), 0 );
        assertEquals( item.getBP_STATUS(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getMODE_STATUS(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getALT_HOLD(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTARGET_ALT_STATUS(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setTARGET_ALT_SOURCE(3);
        assertEquals( item.getTARGET_ALT_SOURCE(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMCP_ALT_STATUS(), 0 );
        assertEquals( item.getMCP_ALT(), 0 );
        assertEquals( item.getFMS_ALT_STATUS(), 0 );
        assertEquals( item.getFMS_ALT(), 0 );
        assertEquals( item.getBP_STATUS(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getMODE_STATUS(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getALT_HOLD(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTARGET_ALT_STATUS(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for TARGET_ALT_SOURCE

// Test for BDS
// test for minimum value
        item.setBDS(0);
        assertEquals( item.getBDS(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMCP_ALT_STATUS(), 0 );
        assertEquals( item.getMCP_ALT(), 0 );
        assertEquals( item.getFMS_ALT_STATUS(), 0 );
        assertEquals( item.getFMS_ALT(), 0 );
        assertEquals( item.getBP_STATUS(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getMODE_STATUS(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getALT_HOLD(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTARGET_ALT_STATUS(), 0 );
        assertEquals( item.getTARGET_ALT_SOURCE(), 0 );
// test for maximum value
        item.setBDS(255);
        assertEquals( item.getBDS(), 255 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMCP_ALT_STATUS(), 0 );
        assertEquals( item.getMCP_ALT(), 0 );
        assertEquals( item.getFMS_ALT_STATUS(), 0 );
        assertEquals( item.getFMS_ALT(), 0 );
        assertEquals( item.getBP_STATUS(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getMODE_STATUS(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getALT_HOLD(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTARGET_ALT_STATUS(), 0 );
        assertEquals( item.getTARGET_ALT_SOURCE(), 0 );

        item.clear();
// End test for BDS

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("uap methods")
    public void uapTest() {
        // TEST 2
        // 1. verify that as setting a single field of the item the UAP is filled in
        // 2. each time the item is cleaned up, the UAP becomes empty
        final CBDS_40_SelectedVerticalIntention item = new CBDS_40_SelectedVerticalIntention();
        // Link the item to the UAP
        item.setUAPFRN(this, 5);
        // Verify that the item is empty
        assertEquals(item.isEmpty(), true);
        // Verify that uap is empty
        assertTrue(m_uap.to_string().isEmpty());

        // Test for MCP_ALT_STATUS
// test for maximum value
        item.setMCP_ALT_STATUS(1);
        assertEquals( item.getMCP_ALT_STATUS(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for MCP_ALT_STATUS

// Test for MCP_ALT
// test for maximum value
        item.setMCP_ALT(4095);
        assertEquals( item.getMCP_ALT(), 4095 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for MCP_ALT

// Test for FMS_ALT_STATUS
// test for maximum value
        item.setFMS_ALT_STATUS(1);
        assertEquals( item.getFMS_ALT_STATUS(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for FMS_ALT_STATUS

// Test for FMS_ALT
// test for maximum value
        item.setFMS_ALT(4095);
        assertEquals( item.getFMS_ALT(), 4095 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for FMS_ALT

// Test for BP_STATUS
// test for maximum value
        item.setBP_STATUS(1);
        assertEquals( item.getBP_STATUS(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for BP_STATUS

// Test for BP
// test for maximum value
        item.setBP(4095);
        assertEquals( item.getBP(), 4095 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for BP

// Test for res1
// test for maximum value
        item.setres1(255);
        assertEquals( item.getres1(), 255 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for res1

// Test for MODE_STATUS
// test for maximum value
        item.setMODE_STATUS(1);
        assertEquals( item.getMODE_STATUS(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for MODE_STATUS

// Test for VNAV
// test for maximum value
        item.setVNAV(1);
        assertEquals( item.getVNAV(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for VNAV

// Test for ALT_HOLD
// test for maximum value
        item.setALT_HOLD(1);
        assertEquals( item.getALT_HOLD(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for ALT_HOLD

// Test for APP
// test for maximum value
        item.setAPP(1);
        assertEquals( item.getAPP(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for APP

// Test for res2
// test for maximum value
        item.setres2(3);
        assertEquals( item.getres2(), 3 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for res2

// Test for TARGET_ALT_STATUS
// test for maximum value
        item.setTARGET_ALT_STATUS(1);
        assertEquals( item.getTARGET_ALT_STATUS(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TARGET_ALT_STATUS

// Test for TARGET_ALT_SOURCE
// test for maximum value
        item.setTARGET_ALT_SOURCE(3);
        assertEquals( item.getTARGET_ALT_SOURCE(), 3 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TARGET_ALT_SOURCE

// Test for BDS
// test for maximum value
        item.setBDS(255);
        assertEquals( item.getBDS(), 255 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for BDS

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("serialize methods")
    public void serializeTest() {
        // TEST 3
        final CBDS_40_SelectedVerticalIntention item = new CBDS_40_SelectedVerticalIntention();
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);
        assertEquals(m_uap.isEmpty(), true);

        AtxjArrayOutputStream serial = new AtxjArrayOutputStream(1000);

// serialize returns an empty string for an empty item
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "" );

// Test for MCP_ALT_STATUS
// test for maximum value
        item.setMCP_ALT_STATUS(1);
        assertEquals( item.getMCP_ALT_STATUS(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "80 00 00 00 00 00 00 00" );
        item.clear();
// End test for MCP_ALT_STATUS

// Test for MCP_ALT
// test for maximum value
        item.setMCP_ALT(4095);
        assertEquals( item.getMCP_ALT(), 4095 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "7f f8 00 00 00 00 00 00" );
        item.clear();
// End test for MCP_ALT

// Test for FMS_ALT_STATUS
// test for maximum value
        item.setFMS_ALT_STATUS(1);
        assertEquals( item.getFMS_ALT_STATUS(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 04 00 00 00 00 00 00" );
        item.clear();
// End test for FMS_ALT_STATUS

// Test for FMS_ALT
// test for maximum value
        item.setFMS_ALT(4095);
        assertEquals( item.getFMS_ALT(), 4095 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 03 ff c0 00 00 00 00" );
        item.clear();
// End test for FMS_ALT

// Test for BP_STATUS
// test for maximum value
        item.setBP_STATUS(1);
        assertEquals( item.getBP_STATUS(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 20 00 00 00 00" );
        item.clear();
// End test for BP_STATUS

// Test for BP
// test for maximum value
        item.setBP(4095);
        assertEquals( item.getBP(), 4095 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 1f fe 00 00 00" );
        item.clear();
// End test for BP

// Test for res1
// test for maximum value
        item.setres1(255);
        assertEquals( item.getres1(), 255 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 01 fe 00 00" );
        item.clear();
// End test for res1

// Test for MODE_STATUS
// test for maximum value
        item.setMODE_STATUS(1);
        assertEquals( item.getMODE_STATUS(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 00 01 00 00" );
        item.clear();
// End test for MODE_STATUS

// Test for VNAV
// test for maximum value
        item.setVNAV(1);
        assertEquals( item.getVNAV(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 00 00 80 00" );
        item.clear();
// End test for VNAV

// Test for ALT_HOLD
// test for maximum value
        item.setALT_HOLD(1);
        assertEquals( item.getALT_HOLD(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 00 00 40 00" );
        item.clear();
// End test for ALT_HOLD

// Test for APP
// test for maximum value
        item.setAPP(1);
        assertEquals( item.getAPP(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 00 00 20 00" );
        item.clear();
// End test for APP

// Test for res2
// test for maximum value
        item.setres2(3);
        assertEquals( item.getres2(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 00 00 18 00" );
        item.clear();
// End test for res2

// Test for TARGET_ALT_STATUS
// test for maximum value
        item.setTARGET_ALT_STATUS(1);
        assertEquals( item.getTARGET_ALT_STATUS(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 00 00 04 00" );
        item.clear();
// End test for TARGET_ALT_STATUS

// Test for TARGET_ALT_SOURCE
// test for maximum value
        item.setTARGET_ALT_SOURCE(3);
        assertEquals( item.getTARGET_ALT_SOURCE(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 00 00 03 00" );
        item.clear();
// End test for TARGET_ALT_SOURCE

// Test for BDS
// test for maximum value
        item.setBDS(255);
        assertEquals( item.getBDS(), 255 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 00 00 00 ff" );
        item.clear();
// End test for BDS

        // test for serialize overflow
        serial.reset();
        // test for maximum value
        item.setBDS(255);
        assertEquals( item.getBDS(), 255 );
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
        final CBDS_40_SelectedVerticalIntention item = new CBDS_40_SelectedVerticalIntention();
        item.setUAPFRN(this, 5);

        // TEST 4
        byte[] src0 = utils.hexString2ByteArray( "00 00 00 00 00 00 00 00" );
        AtxjArrayInputStream atxjStream0 = new AtxjArrayInputStream( src0 );
        int start_position0 = src0.length;
        this.setFRN( 5 );
// unserialize the item
        item.unserialize( atxjStream0 );
// verify that all the input string has been read
        assertEquals( start_position0, atxjStream0.count() );
// verify the content of MCP_ALT_STATUS
        assertEquals( item.getMCP_ALT_STATUS(), 0 );
// verify the content of MCP_ALT
        assertEquals( item.getMCP_ALT(), 0 );
// verify the content of FMS_ALT_STATUS
        assertEquals( item.getFMS_ALT_STATUS(), 0 );
// verify the content of FMS_ALT
        assertEquals( item.getFMS_ALT(), 0 );
// verify the content of BP_STATUS
        assertEquals( item.getBP_STATUS(), 0 );
// verify the content of BP
        assertEquals( item.getBP(), 0 );
// verify the content of res1
        assertEquals( item.getres1(), 0 );
// verify the content of MODE_STATUS
        assertEquals( item.getMODE_STATUS(), 0 );
// verify the content of VNAV
        assertEquals( item.getVNAV(), 0 );
// verify the content of ALT_HOLD
        assertEquals( item.getALT_HOLD(), 0 );
// verify the content of APP
        assertEquals( item.getAPP(), 0 );
// verify the content of res2
        assertEquals( item.getres2(), 0 );
// verify the content of TARGET_ALT_STATUS
        assertEquals( item.getTARGET_ALT_STATUS(), 0 );
// verify the content of TARGET_ALT_SOURCE
        assertEquals( item.getTARGET_ALT_SOURCE(), 0 );
// verify the content of BDS
        assertEquals( item.getBDS(), 0 );
// verify that UAP has been set
        assertEquals( m_uap.isEmpty(), false );

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream0 ), -1 );
// clean up
        item.clear();

        byte[] src1 = utils.hexString2ByteArray( "ff ff ff ff ff ff ff ff" );
        AtxjArrayInputStream atxjStream1 = new AtxjArrayInputStream( src1 );
        int start_position1 = src1.length;
        this.setFRN( 5 );
// unserialize the item
        item.unserialize( atxjStream1 );
// verify that all the input string has been read
        assertEquals( start_position1, atxjStream1.count() );
// verify the content of MCP_ALT_STATUS
        assertEquals( item.getMCP_ALT_STATUS(), 1);
// verify the content of MCP_ALT
        assertEquals( item.getMCP_ALT(), 4095);
// verify the content of FMS_ALT_STATUS
        assertEquals( item.getFMS_ALT_STATUS(), 1);
// verify the content of FMS_ALT
        assertEquals( item.getFMS_ALT(), 4095);
// verify the content of BP_STATUS
        assertEquals( item.getBP_STATUS(), 1);
// verify the content of BP
        assertEquals( item.getBP(), 4095);
// verify the content of res1
        assertEquals( item.getres1(), 255);
// verify the content of MODE_STATUS
        assertEquals( item.getMODE_STATUS(), 1);
// verify the content of VNAV
        assertEquals( item.getVNAV(), 1);
// verify the content of ALT_HOLD
        assertEquals( item.getALT_HOLD(), 1);
// verify the content of APP
        assertEquals( item.getAPP(), 1);
// verify the content of res2
        assertEquals( item.getres2(), 3);
// verify the content of TARGET_ALT_STATUS
        assertEquals( item.getTARGET_ALT_STATUS(), 1);
// verify the content of TARGET_ALT_SOURCE
        assertEquals( item.getTARGET_ALT_SOURCE(), 3);
// verify the content of BDS
        assertEquals( item.getBDS(), 255);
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
        assertTrue(m_uap.isEmpty());

        final CBDS_40_SelectedVerticalIntention item_src = new CBDS_40_SelectedVerticalIntention();
        this.setFRN(17);
        // link the uap to the item
        item_src.setUAPFRN(this, 17);

        // set the item
        item_src.setMCP_ALT_STATUS(1 );
        item_src.setMCP_ALT(4094 );
        item_src.setFMS_ALT_STATUS(1 );
        item_src.setFMS_ALT(4093 );
        item_src.setBP_STATUS(1 );
        item_src.setBP(4092 );
        item_src.setres1(251 );
        item_src.setMODE_STATUS(1 );
        item_src.setVNAV(1 );
        item_src.setALT_HOLD(1 );
        item_src.setAPP(1 );
        item_src.setres2(3 );
        item_src.setTARGET_ALT_STATUS(1 );
        item_src.setTARGET_ALT_SOURCE(3 );
        item_src.setBDS(250 );

        assertEquals(item_src.isEmpty(), false);

        // verify that the UAP is changed: bit 17 high (17 starting from 0)
        String str = m_uap.to_string();
        assertEquals(str, "00000001 00000001 01000000");

        // destination item
        final CBDS_40_SelectedVerticalIntention item_dst = new CBDS_40_SelectedVerticalIntention();
        assertEquals(item_dst.isEmpty(), true);

        // assignment
        item_dst.set(item_src);

        // verify the correctness of the assignment
        // verify the content of MCP_ALT_STATUS
        assertEquals( item_dst.getMCP_ALT_STATUS(), 1);
// verify the content of MCP_ALT
        assertEquals( item_dst.getMCP_ALT(), 4094);
// verify the content of FMS_ALT_STATUS
        assertEquals( item_dst.getFMS_ALT_STATUS(), 1);
// verify the content of FMS_ALT
        assertEquals( item_dst.getFMS_ALT(), 4093);
// verify the content of BP_STATUS
        assertEquals( item_dst.getBP_STATUS(), 1);
// verify the content of BP
        assertEquals( item_dst.getBP(), 4092);
// verify the content of res1
        assertEquals( item_dst.getres1(), 251);
// verify the content of MODE_STATUS
        assertEquals( item_dst.getMODE_STATUS(), 1);
// verify the content of VNAV
        assertEquals( item_dst.getVNAV(), 1);
// verify the content of ALT_HOLD
        assertEquals( item_dst.getALT_HOLD(), 1);
// verify the content of APP
        assertEquals( item_dst.getAPP(), 1);
// verify the content of res2
        assertEquals( item_dst.getres2(), 3);
// verify the content of TARGET_ALT_STATUS
        assertEquals( item_dst.getTARGET_ALT_STATUS(), 1);
// verify the content of TARGET_ALT_SOURCE
        assertEquals( item_dst.getTARGET_ALT_SOURCE(), 3);
// verify the content of BDS
        assertEquals( item_dst.getBDS(), 250);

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

        final CBDS_40_SelectedVerticalIntention item_src = new CBDS_40_SelectedVerticalIntention();
        this.setFRN(10);
        // link the uap to the item
        item_src.setUAPFRN(this, 10);
        // set the item
        item_src.setMCP_ALT_STATUS(1 );
        item_src.setMCP_ALT(4084 );
        item_src.setFMS_ALT_STATUS(1 );
        item_src.setFMS_ALT(4083 );
        item_src.setBP_STATUS(1 );
        item_src.setBP(4082 );
        item_src.setres1(241 );
        item_src.setMODE_STATUS(1 );
        item_src.setVNAV(1 );
        item_src.setALT_HOLD(1 );
        item_src.setAPP(1 );
        item_src.setres2(3 );
        item_src.setTARGET_ALT_STATUS(1 );
        item_src.setTARGET_ALT_SOURCE(3 );
        item_src.setBDS(240 );

        assertEquals(item_src.isEmpty(), false);
        // verify that the UAP has been changed: bit 10 high (10 startingfrom 0)
        assertEquals(m_uap.to_string(), "00000001 00100000");

        // Copy
        CBDS_40_SelectedVerticalIntention item_dst = new CBDS_40_SelectedVerticalIntention(item_src);

        // verify the content of MCP_ALT_STATUS
        assertEquals( item_dst.getMCP_ALT_STATUS(), 1);
// verify the content of MCP_ALT
        assertEquals( item_dst.getMCP_ALT(), 4084);
// verify the content of FMS_ALT_STATUS
        assertEquals( item_dst.getFMS_ALT_STATUS(), 1);
// verify the content of FMS_ALT
        assertEquals( item_dst.getFMS_ALT(), 4083);
// verify the content of BP_STATUS
        assertEquals( item_dst.getBP_STATUS(), 1);
// verify the content of BP
        assertEquals( item_dst.getBP(), 4082);
// verify the content of res1
        assertEquals( item_dst.getres1(), 241);
// verify the content of MODE_STATUS
        assertEquals( item_dst.getMODE_STATUS(), 1);
// verify the content of VNAV
        assertEquals( item_dst.getVNAV(), 1);
// verify the content of ALT_HOLD
        assertEquals( item_dst.getALT_HOLD(), 1);
// verify the content of APP
        assertEquals( item_dst.getAPP(), 1);
// verify the content of res2
        assertEquals( item_dst.getres2(), 3);
// verify the content of TARGET_ALT_STATUS
        assertEquals( item_dst.getTARGET_ALT_STATUS(), 1);
// verify the content of TARGET_ALT_SOURCE
        assertEquals( item_dst.getTARGET_ALT_SOURCE(), 3);
// verify the content of BDS
        assertEquals( item_dst.getBDS(), 240);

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
        assertFalse(CBDS_40_SelectedVerticalIntention.mandatory());

    }
}