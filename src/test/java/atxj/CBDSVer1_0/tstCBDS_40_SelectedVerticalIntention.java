
// TYPE: Fixed

package atxj.CBDSVer1_0;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import atxj.categories.CBDSVer1_0.CBDS_40_SelectedVerticalIntention;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.Uap;
import atxj.common.FixedDataItem;
import atxj.utils.utils;

public class tstCBDS_40_SelectedVerticalIntention extends FixedDataItem<CBDS_40_SelectedVerticalIntention> {

    protected Uap m_uap = new Uap(32);

    protected byte[] m_string;
    protected byte[] m_zeroed_string;

    // You can remove any or all of the following functions if their bodies would
    // be empty.

    public tstCBDS_40_SelectedVerticalIntention() {
        super(CBDS_40_SelectedVerticalIntention.SIZE);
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

        // Test for McpAltStatus
// test for minimum value
        item.setMcpAltStatus(0);
        assertEquals( item.getMcpAltStatus(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMcpAlt(), 0 );
        assertEquals( item.getFmsAltStatus(), 0 );
        assertEquals( item.getFmsAlt(), 0 );
        assertEquals( item.getBpStatus(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getModeStatus(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getAltHold(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTargetAltStatus(), 0 );
        assertEquals( item.getTargetAltSource(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setMcpAltStatus(1);
        assertEquals( item.getMcpAltStatus(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMcpAlt(), 0 );
        assertEquals( item.getFmsAltStatus(), 0 );
        assertEquals( item.getFmsAlt(), 0 );
        assertEquals( item.getBpStatus(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getModeStatus(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getAltHold(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTargetAltStatus(), 0 );
        assertEquals( item.getTargetAltSource(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for McpAltStatus

// Test for McpAlt
// test for minimum value
        item.setMcpAlt(0);
        assertEquals( item.getMcpAlt(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMcpAltStatus(), 0 );
        assertEquals( item.getFmsAltStatus(), 0 );
        assertEquals( item.getFmsAlt(), 0 );
        assertEquals( item.getBpStatus(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getModeStatus(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getAltHold(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTargetAltStatus(), 0 );
        assertEquals( item.getTargetAltSource(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setMcpAlt(4095);
        assertEquals( item.getMcpAlt(), 4095 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMcpAltStatus(), 0 );
        assertEquals( item.getFmsAltStatus(), 0 );
        assertEquals( item.getFmsAlt(), 0 );
        assertEquals( item.getBpStatus(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getModeStatus(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getAltHold(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTargetAltStatus(), 0 );
        assertEquals( item.getTargetAltSource(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for McpAlt

// Test for FmsAltStatus
// test for minimum value
        item.setFmsAltStatus(0);
        assertEquals( item.getFmsAltStatus(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMcpAltStatus(), 0 );
        assertEquals( item.getMcpAlt(), 0 );
        assertEquals( item.getFmsAlt(), 0 );
        assertEquals( item.getBpStatus(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getModeStatus(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getAltHold(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTargetAltStatus(), 0 );
        assertEquals( item.getTargetAltSource(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setFmsAltStatus(1);
        assertEquals( item.getFmsAltStatus(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMcpAltStatus(), 0 );
        assertEquals( item.getMcpAlt(), 0 );
        assertEquals( item.getFmsAlt(), 0 );
        assertEquals( item.getBpStatus(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getModeStatus(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getAltHold(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTargetAltStatus(), 0 );
        assertEquals( item.getTargetAltSource(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for FmsAltStatus

// Test for FmsAlt
// test for minimum value
        item.setFmsAlt(0);
        assertEquals( item.getFmsAlt(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMcpAltStatus(), 0 );
        assertEquals( item.getMcpAlt(), 0 );
        assertEquals( item.getFmsAltStatus(), 0 );
        assertEquals( item.getBpStatus(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getModeStatus(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getAltHold(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTargetAltStatus(), 0 );
        assertEquals( item.getTargetAltSource(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setFmsAlt(4095);
        assertEquals( item.getFmsAlt(), 4095 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMcpAltStatus(), 0 );
        assertEquals( item.getMcpAlt(), 0 );
        assertEquals( item.getFmsAltStatus(), 0 );
        assertEquals( item.getBpStatus(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getModeStatus(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getAltHold(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTargetAltStatus(), 0 );
        assertEquals( item.getTargetAltSource(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for FmsAlt

// Test for BpStatus
// test for minimum value
        item.setBpStatus(0);
        assertEquals( item.getBpStatus(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMcpAltStatus(), 0 );
        assertEquals( item.getMcpAlt(), 0 );
        assertEquals( item.getFmsAltStatus(), 0 );
        assertEquals( item.getFmsAlt(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getModeStatus(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getAltHold(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTargetAltStatus(), 0 );
        assertEquals( item.getTargetAltSource(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setBpStatus(1);
        assertEquals( item.getBpStatus(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMcpAltStatus(), 0 );
        assertEquals( item.getMcpAlt(), 0 );
        assertEquals( item.getFmsAltStatus(), 0 );
        assertEquals( item.getFmsAlt(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getModeStatus(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getAltHold(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTargetAltStatus(), 0 );
        assertEquals( item.getTargetAltSource(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for BpStatus

// Test for BP
// test for minimum value
        item.setBP(0);
        assertEquals( item.getBP(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMcpAltStatus(), 0 );
        assertEquals( item.getMcpAlt(), 0 );
        assertEquals( item.getFmsAltStatus(), 0 );
        assertEquals( item.getFmsAlt(), 0 );
        assertEquals( item.getBpStatus(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getModeStatus(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getAltHold(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTargetAltStatus(), 0 );
        assertEquals( item.getTargetAltSource(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setBP(4095);
        assertEquals( item.getBP(), 4095 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMcpAltStatus(), 0 );
        assertEquals( item.getMcpAlt(), 0 );
        assertEquals( item.getFmsAltStatus(), 0 );
        assertEquals( item.getFmsAlt(), 0 );
        assertEquals( item.getBpStatus(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getModeStatus(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getAltHold(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTargetAltStatus(), 0 );
        assertEquals( item.getTargetAltSource(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for BP

// Test for res1
// test for minimum value
        item.setres1(0);
        assertEquals( item.getres1(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMcpAltStatus(), 0 );
        assertEquals( item.getMcpAlt(), 0 );
        assertEquals( item.getFmsAltStatus(), 0 );
        assertEquals( item.getFmsAlt(), 0 );
        assertEquals( item.getBpStatus(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getModeStatus(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getAltHold(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTargetAltStatus(), 0 );
        assertEquals( item.getTargetAltSource(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setres1(255);
        assertEquals( item.getres1(), 255 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMcpAltStatus(), 0 );
        assertEquals( item.getMcpAlt(), 0 );
        assertEquals( item.getFmsAltStatus(), 0 );
        assertEquals( item.getFmsAlt(), 0 );
        assertEquals( item.getBpStatus(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getModeStatus(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getAltHold(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTargetAltStatus(), 0 );
        assertEquals( item.getTargetAltSource(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for res1

// Test for ModeStatus
// test for minimum value
        item.setModeStatus(0);
        assertEquals( item.getModeStatus(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMcpAltStatus(), 0 );
        assertEquals( item.getMcpAlt(), 0 );
        assertEquals( item.getFmsAltStatus(), 0 );
        assertEquals( item.getFmsAlt(), 0 );
        assertEquals( item.getBpStatus(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getAltHold(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTargetAltStatus(), 0 );
        assertEquals( item.getTargetAltSource(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setModeStatus(1);
        assertEquals( item.getModeStatus(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMcpAltStatus(), 0 );
        assertEquals( item.getMcpAlt(), 0 );
        assertEquals( item.getFmsAltStatus(), 0 );
        assertEquals( item.getFmsAlt(), 0 );
        assertEquals( item.getBpStatus(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getAltHold(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTargetAltStatus(), 0 );
        assertEquals( item.getTargetAltSource(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for ModeStatus

// Test for VNAV
// test for minimum value
        item.setVNAV(0);
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMcpAltStatus(), 0 );
        assertEquals( item.getMcpAlt(), 0 );
        assertEquals( item.getFmsAltStatus(), 0 );
        assertEquals( item.getFmsAlt(), 0 );
        assertEquals( item.getBpStatus(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getModeStatus(), 0 );
        assertEquals( item.getAltHold(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTargetAltStatus(), 0 );
        assertEquals( item.getTargetAltSource(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setVNAV(1);
        assertEquals( item.getVNAV(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMcpAltStatus(), 0 );
        assertEquals( item.getMcpAlt(), 0 );
        assertEquals( item.getFmsAltStatus(), 0 );
        assertEquals( item.getFmsAlt(), 0 );
        assertEquals( item.getBpStatus(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getModeStatus(), 0 );
        assertEquals( item.getAltHold(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTargetAltStatus(), 0 );
        assertEquals( item.getTargetAltSource(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for VNAV

// Test for AltHold
// test for minimum value
        item.setAltHold(0);
        assertEquals( item.getAltHold(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMcpAltStatus(), 0 );
        assertEquals( item.getMcpAlt(), 0 );
        assertEquals( item.getFmsAltStatus(), 0 );
        assertEquals( item.getFmsAlt(), 0 );
        assertEquals( item.getBpStatus(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getModeStatus(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTargetAltStatus(), 0 );
        assertEquals( item.getTargetAltSource(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setAltHold(1);
        assertEquals( item.getAltHold(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMcpAltStatus(), 0 );
        assertEquals( item.getMcpAlt(), 0 );
        assertEquals( item.getFmsAltStatus(), 0 );
        assertEquals( item.getFmsAlt(), 0 );
        assertEquals( item.getBpStatus(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getModeStatus(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTargetAltStatus(), 0 );
        assertEquals( item.getTargetAltSource(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for AltHold

// Test for APP
// test for minimum value
        item.setAPP(0);
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMcpAltStatus(), 0 );
        assertEquals( item.getMcpAlt(), 0 );
        assertEquals( item.getFmsAltStatus(), 0 );
        assertEquals( item.getFmsAlt(), 0 );
        assertEquals( item.getBpStatus(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getModeStatus(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getAltHold(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTargetAltStatus(), 0 );
        assertEquals( item.getTargetAltSource(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setAPP(1);
        assertEquals( item.getAPP(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMcpAltStatus(), 0 );
        assertEquals( item.getMcpAlt(), 0 );
        assertEquals( item.getFmsAltStatus(), 0 );
        assertEquals( item.getFmsAlt(), 0 );
        assertEquals( item.getBpStatus(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getModeStatus(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getAltHold(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTargetAltStatus(), 0 );
        assertEquals( item.getTargetAltSource(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for APP

// Test for res2
// test for minimum value
        item.setres2(0);
        assertEquals( item.getres2(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMcpAltStatus(), 0 );
        assertEquals( item.getMcpAlt(), 0 );
        assertEquals( item.getFmsAltStatus(), 0 );
        assertEquals( item.getFmsAlt(), 0 );
        assertEquals( item.getBpStatus(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getModeStatus(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getAltHold(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getTargetAltStatus(), 0 );
        assertEquals( item.getTargetAltSource(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setres2(3);
        assertEquals( item.getres2(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMcpAltStatus(), 0 );
        assertEquals( item.getMcpAlt(), 0 );
        assertEquals( item.getFmsAltStatus(), 0 );
        assertEquals( item.getFmsAlt(), 0 );
        assertEquals( item.getBpStatus(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getModeStatus(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getAltHold(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getTargetAltStatus(), 0 );
        assertEquals( item.getTargetAltSource(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for res2

// Test for TargetAltStatus
// test for minimum value
        item.setTargetAltStatus(0);
        assertEquals( item.getTargetAltStatus(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMcpAltStatus(), 0 );
        assertEquals( item.getMcpAlt(), 0 );
        assertEquals( item.getFmsAltStatus(), 0 );
        assertEquals( item.getFmsAlt(), 0 );
        assertEquals( item.getBpStatus(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getModeStatus(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getAltHold(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTargetAltSource(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setTargetAltStatus(1);
        assertEquals( item.getTargetAltStatus(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMcpAltStatus(), 0 );
        assertEquals( item.getMcpAlt(), 0 );
        assertEquals( item.getFmsAltStatus(), 0 );
        assertEquals( item.getFmsAlt(), 0 );
        assertEquals( item.getBpStatus(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getModeStatus(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getAltHold(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTargetAltSource(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for TargetAltStatus

// Test for TargetAltSource
// test for minimum value
        item.setTargetAltSource(0);
        assertEquals( item.getTargetAltSource(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMcpAltStatus(), 0 );
        assertEquals( item.getMcpAlt(), 0 );
        assertEquals( item.getFmsAltStatus(), 0 );
        assertEquals( item.getFmsAlt(), 0 );
        assertEquals( item.getBpStatus(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getModeStatus(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getAltHold(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTargetAltStatus(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setTargetAltSource(3);
        assertEquals( item.getTargetAltSource(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMcpAltStatus(), 0 );
        assertEquals( item.getMcpAlt(), 0 );
        assertEquals( item.getFmsAltStatus(), 0 );
        assertEquals( item.getFmsAlt(), 0 );
        assertEquals( item.getBpStatus(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getModeStatus(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getAltHold(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTargetAltStatus(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for TargetAltSource

// Test for BDS
// test for minimum value
        item.setBDS(0);
        assertEquals( item.getBDS(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMcpAltStatus(), 0 );
        assertEquals( item.getMcpAlt(), 0 );
        assertEquals( item.getFmsAltStatus(), 0 );
        assertEquals( item.getFmsAlt(), 0 );
        assertEquals( item.getBpStatus(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getModeStatus(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getAltHold(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTargetAltStatus(), 0 );
        assertEquals( item.getTargetAltSource(), 0 );
// test for maximum value
        item.setBDS(255);
        assertEquals( item.getBDS(), 255 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getMcpAltStatus(), 0 );
        assertEquals( item.getMcpAlt(), 0 );
        assertEquals( item.getFmsAltStatus(), 0 );
        assertEquals( item.getFmsAlt(), 0 );
        assertEquals( item.getBpStatus(), 0 );
        assertEquals( item.getBP(), 0 );
        assertEquals( item.getres1(), 0 );
        assertEquals( item.getModeStatus(), 0 );
        assertEquals( item.getVNAV(), 0 );
        assertEquals( item.getAltHold(), 0 );
        assertEquals( item.getAPP(), 0 );
        assertEquals( item.getres2(), 0 );
        assertEquals( item.getTargetAltStatus(), 0 );
        assertEquals( item.getTargetAltSource(), 0 );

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

        // Test for McpAltStatus
// test for maximum value
        item.setMcpAltStatus(1);
        assertEquals( item.getMcpAltStatus(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for McpAltStatus

// Test for McpAlt
// test for maximum value
        item.setMcpAlt(4095);
        assertEquals( item.getMcpAlt(), 4095 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for McpAlt

// Test for FmsAltStatus
// test for maximum value
        item.setFmsAltStatus(1);
        assertEquals( item.getFmsAltStatus(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for FmsAltStatus

// Test for FmsAlt
// test for maximum value
        item.setFmsAlt(4095);
        assertEquals( item.getFmsAlt(), 4095 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for FmsAlt

// Test for BpStatus
// test for maximum value
        item.setBpStatus(1);
        assertEquals( item.getBpStatus(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for BpStatus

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

// Test for ModeStatus
// test for maximum value
        item.setModeStatus(1);
        assertEquals( item.getModeStatus(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for ModeStatus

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

// Test for AltHold
// test for maximum value
        item.setAltHold(1);
        assertEquals( item.getAltHold(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for AltHold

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

// Test for TargetAltStatus
// test for maximum value
        item.setTargetAltStatus(1);
        assertEquals( item.getTargetAltStatus(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TargetAltStatus

// Test for TargetAltSource
// test for maximum value
        item.setTargetAltSource(3);
        assertEquals( item.getTargetAltSource(), 3 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TargetAltSource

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

// Test for McpAltStatus
// test for maximum value
        item.setMcpAltStatus(1);
        assertEquals( item.getMcpAltStatus(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "80 00 00 00 00 00 00 00" );
        item.clear();
// End test for McpAltStatus

// Test for McpAlt
// test for maximum value
        item.setMcpAlt(4095);
        assertEquals( item.getMcpAlt(), 4095 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "7f f8 00 00 00 00 00 00" );
        item.clear();
// End test for McpAlt

// Test for FmsAltStatus
// test for maximum value
        item.setFmsAltStatus(1);
        assertEquals( item.getFmsAltStatus(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 04 00 00 00 00 00 00" );
        item.clear();
// End test for FmsAltStatus

// Test for FmsAlt
// test for maximum value
        item.setFmsAlt(4095);
        assertEquals( item.getFmsAlt(), 4095 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 03 ff c0 00 00 00 00" );
        item.clear();
// End test for FmsAlt

// Test for BpStatus
// test for maximum value
        item.setBpStatus(1);
        assertEquals( item.getBpStatus(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 20 00 00 00 00" );
        item.clear();
// End test for BpStatus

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

// Test for ModeStatus
// test for maximum value
        item.setModeStatus(1);
        assertEquals( item.getModeStatus(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 00 01 00 00" );
        item.clear();
// End test for ModeStatus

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

// Test for AltHold
// test for maximum value
        item.setAltHold(1);
        assertEquals( item.getAltHold(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 00 00 40 00" );
        item.clear();
// End test for AltHold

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

// Test for TargetAltStatus
// test for maximum value
        item.setTargetAltStatus(1);
        assertEquals( item.getTargetAltStatus(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 00 00 04 00" );
        item.clear();
// End test for TargetAltStatus

// Test for TargetAltSource
// test for maximum value
        item.setTargetAltSource(3);
        assertEquals( item.getTargetAltSource(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 00 00 03 00" );
        item.clear();
// End test for TargetAltSource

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
// verify the content of McpAltStatus
        assertEquals( item.getMcpAltStatus(), 0 );
// verify the content of McpAlt
        assertEquals( item.getMcpAlt(), 0 );
// verify the content of FmsAltStatus
        assertEquals( item.getFmsAltStatus(), 0 );
// verify the content of FmsAlt
        assertEquals( item.getFmsAlt(), 0 );
// verify the content of BpStatus
        assertEquals( item.getBpStatus(), 0 );
// verify the content of BP
        assertEquals( item.getBP(), 0 );
// verify the content of res1
        assertEquals( item.getres1(), 0 );
// verify the content of ModeStatus
        assertEquals( item.getModeStatus(), 0 );
// verify the content of VNAV
        assertEquals( item.getVNAV(), 0 );
// verify the content of AltHold
        assertEquals( item.getAltHold(), 0 );
// verify the content of APP
        assertEquals( item.getAPP(), 0 );
// verify the content of res2
        assertEquals( item.getres2(), 0 );
// verify the content of TargetAltStatus
        assertEquals( item.getTargetAltStatus(), 0 );
// verify the content of TargetAltSource
        assertEquals( item.getTargetAltSource(), 0 );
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
// verify the content of McpAltStatus
        assertEquals( item.getMcpAltStatus(), 1);
// verify the content of McpAlt
        assertEquals( item.getMcpAlt(), 4095);
// verify the content of FmsAltStatus
        assertEquals( item.getFmsAltStatus(), 1);
// verify the content of FmsAlt
        assertEquals( item.getFmsAlt(), 4095);
// verify the content of BpStatus
        assertEquals( item.getBpStatus(), 1);
// verify the content of BP
        assertEquals( item.getBP(), 4095);
// verify the content of res1
        assertEquals( item.getres1(), 255);
// verify the content of ModeStatus
        assertEquals( item.getModeStatus(), 1);
// verify the content of VNAV
        assertEquals( item.getVNAV(), 1);
// verify the content of AltHold
        assertEquals( item.getAltHold(), 1);
// verify the content of APP
        assertEquals( item.getAPP(), 1);
// verify the content of res2
        assertEquals( item.getres2(), 3);
// verify the content of TargetAltStatus
        assertEquals( item.getTargetAltStatus(), 1);
// verify the content of TargetAltSource
        assertEquals( item.getTargetAltSource(), 3);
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
        item_src.setMcpAltStatus(1 );
        item_src.setMcpAlt(4094 );
        item_src.setFmsAltStatus(1 );
        item_src.setFmsAlt(4093 );
        item_src.setBpStatus(1 );
        item_src.setBP(4092 );
        item_src.setres1(251 );
        item_src.setModeStatus(1 );
        item_src.setVNAV(1 );
        item_src.setAltHold(1 );
        item_src.setAPP(1 );
        item_src.setres2(3 );
        item_src.setTargetAltStatus(1 );
        item_src.setTargetAltSource(3 );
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
        // verify the content of McpAltStatus
        assertEquals( item_dst.getMcpAltStatus(), 1);
// verify the content of McpAlt
        assertEquals( item_dst.getMcpAlt(), 4094);
// verify the content of FmsAltStatus
        assertEquals( item_dst.getFmsAltStatus(), 1);
// verify the content of FmsAlt
        assertEquals( item_dst.getFmsAlt(), 4093);
// verify the content of BpStatus
        assertEquals( item_dst.getBpStatus(), 1);
// verify the content of BP
        assertEquals( item_dst.getBP(), 4092);
// verify the content of res1
        assertEquals( item_dst.getres1(), 251);
// verify the content of ModeStatus
        assertEquals( item_dst.getModeStatus(), 1);
// verify the content of VNAV
        assertEquals( item_dst.getVNAV(), 1);
// verify the content of AltHold
        assertEquals( item_dst.getAltHold(), 1);
// verify the content of APP
        assertEquals( item_dst.getAPP(), 1);
// verify the content of res2
        assertEquals( item_dst.getres2(), 3);
// verify the content of TargetAltStatus
        assertEquals( item_dst.getTargetAltStatus(), 1);
// verify the content of TargetAltSource
        assertEquals( item_dst.getTargetAltSource(), 3);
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
        item_src.setMcpAltStatus(1 );
        item_src.setMcpAlt(4084 );
        item_src.setFmsAltStatus(1 );
        item_src.setFmsAlt(4083 );
        item_src.setBpStatus(1 );
        item_src.setBP(4082 );
        item_src.setres1(241 );
        item_src.setModeStatus(1 );
        item_src.setVNAV(1 );
        item_src.setAltHold(1 );
        item_src.setAPP(1 );
        item_src.setres2(3 );
        item_src.setTargetAltStatus(1 );
        item_src.setTargetAltSource(3 );
        item_src.setBDS(240 );

        assertEquals(item_src.isEmpty(), false);
        // verify that the UAP has been changed: bit 10 high (10 startingfrom 0)
        assertEquals(m_uap.to_string(), "00000001 00100000");

        // Copy
        CBDS_40_SelectedVerticalIntention item_dst = new CBDS_40_SelectedVerticalIntention(item_src);

        // verify the content of McpAltStatus
        assertEquals( item_dst.getMcpAltStatus(), 1);
// verify the content of McpAlt
        assertEquals( item_dst.getMcpAlt(), 4084);
// verify the content of FmsAltStatus
        assertEquals( item_dst.getFmsAltStatus(), 1);
// verify the content of FmsAlt
        assertEquals( item_dst.getFmsAlt(), 4083);
// verify the content of BpStatus
        assertEquals( item_dst.getBpStatus(), 1);
// verify the content of BP
        assertEquals( item_dst.getBP(), 4082);
// verify the content of res1
        assertEquals( item_dst.getres1(), 241);
// verify the content of ModeStatus
        assertEquals( item_dst.getModeStatus(), 1);
// verify the content of VNAV
        assertEquals( item_dst.getVNAV(), 1);
// verify the content of AltHold
        assertEquals( item_dst.getAltHold(), 1);
// verify the content of APP
        assertEquals( item_dst.getAPP(), 1);
// verify the content of res2
        assertEquals( item_dst.getres2(), 3);
// verify the content of TargetAltStatus
        assertEquals( item_dst.getTargetAltStatus(), 1);
// verify the content of TargetAltSource
        assertEquals( item_dst.getTargetAltSource(), 3);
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

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("unserialize methods II")
    public void unserializeTestII() {
        // TEST 8
        // Verify that the item can be correctly deserialized
        final CBDS_40_SelectedVerticalIntention item = new CBDS_40_SelectedVerticalIntention();

        // TEST 8
        byte[] src0 = utils.hexString2ByteArray( "00 00 00 00 00 00 00 00" );
        AtxjArrayInputStream atxjStream0 = new AtxjArrayInputStream( src0 );
        int start_position0 = src0.length;
// unserialize the item
        item.unserialize( atxjStream0 );
// verify that all the input string has been read
        assertEquals( start_position0, atxjStream0.count() );
// verify the content of McpAltStatus
        assertEquals( item.getMcpAltStatus(), 0 );
// verify the content of McpAlt
        assertEquals( item.getMcpAlt(), 0 );
// verify the content of FmsAltStatus
        assertEquals( item.getFmsAltStatus(), 0 );
// verify the content of FmsAlt
        assertEquals( item.getFmsAlt(), 0 );
// verify the content of BpStatus
        assertEquals( item.getBpStatus(), 0 );
// verify the content of BP
        assertEquals( item.getBP(), 0 );
// verify the content of res1
        assertEquals( item.getres1(), 0 );
// verify the content of ModeStatus
        assertEquals( item.getModeStatus(), 0 );
// verify the content of VNAV
        assertEquals( item.getVNAV(), 0 );
// verify the content of AltHold
        assertEquals( item.getAltHold(), 0 );
// verify the content of APP
        assertEquals( item.getAPP(), 0 );
// verify the content of res2
        assertEquals( item.getres2(), 0 );
// verify the content of TargetAltStatus
        assertEquals( item.getTargetAltStatus(), 0 );
// verify the content of TargetAltSource
        assertEquals( item.getTargetAltSource(), 0 );
// verify the content of BDS
        assertEquals( item.getBDS(), 0 );

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream0 ), -1 );
// clean up
        item.clear();

        byte[] src1 = utils.hexString2ByteArray( "ff ff ff ff ff ff ff ff" );
        AtxjArrayInputStream atxjStream1 = new AtxjArrayInputStream( src1 );
        int start_position1 = src1.length;
// unserialize the item
        item.unserialize( atxjStream1 );
// verify that all the input string has been read
        assertEquals( start_position1, atxjStream1.count() );
// verify the content of McpAltStatus
        assertEquals( item.getMcpAltStatus(), 1);
// verify the content of McpAlt
        assertEquals( item.getMcpAlt(), 4095);
// verify the content of FmsAltStatus
        assertEquals( item.getFmsAltStatus(), 1);
// verify the content of FmsAlt
        assertEquals( item.getFmsAlt(), 4095);
// verify the content of BpStatus
        assertEquals( item.getBpStatus(), 1);
// verify the content of BP
        assertEquals( item.getBP(), 4095);
// verify the content of res1
        assertEquals( item.getres1(), 255);
// verify the content of ModeStatus
        assertEquals( item.getModeStatus(), 1);
// verify the content of VNAV
        assertEquals( item.getVNAV(), 1);
// verify the content of AltHold
        assertEquals( item.getAltHold(), 1);
// verify the content of APP
        assertEquals( item.getAPP(), 1);
// verify the content of res2
        assertEquals( item.getres2(), 3);
// verify the content of TargetAltStatus
        assertEquals( item.getTargetAltStatus(), 1);
// verify the content of TargetAltSource
        assertEquals( item.getTargetAltSource(), 3);
// verify the content of BDS
        assertEquals( item.getBDS(), 255);

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream1 ), -1 );
// clean up
        item.clear();

    }
}