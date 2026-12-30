
// TYPE Fixed

package atxj.CBDSVer1_0;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertArrayEquals;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import atxj.categories.CBDSVer1_0.CBDS_45_MeteorologicalHazardReport;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.Uap;
import atxj.common.UapBasedParent;
import atxj.utils.utils;

public class tstCBDS_45_MeteorologicalHazardReport implements UapBasedParent {

    protected Uap m_uap = new Uap(32);

    protected byte[] m_string;
    protected byte[] m_zeroed_string;

    // You can remove any or all of the following functions if their bodies would
    // be empty.

    public tstCBDS_45_MeteorologicalHazardReport() {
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
        final CBDS_45_MeteorologicalHazardReport item = new CBDS_45_MeteorologicalHazardReport();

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
        final CBDS_45_MeteorologicalHazardReport item = new CBDS_45_MeteorologicalHazardReport();
        this.setFRN(5);
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);

        // Test for STATUS_TURBULENCE
// test for minimum value
        item.setSTATUS_TURBULENCE(0);
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setSTATUS_TURBULENCE(1);
        assertEquals( item.getSTATUS_TURBULENCE(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for STATUS_TURBULENCE

// Test for TURBULENCE
// test for minimum value
        item.setTURBULENCE(0);
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setTURBULENCE(3);
        assertEquals( item.getTURBULENCE(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for TURBULENCE

// Test for STATUS_WIND_SHEAR
// test for minimum value
        item.setSTATUS_WIND_SHEAR(0);
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setSTATUS_WIND_SHEAR(1);
        assertEquals( item.getSTATUS_WIND_SHEAR(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for STATUS_WIND_SHEAR

// Test for WIND_SHEAR
// test for minimum value
        item.setWIND_SHEAR(0);
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setWIND_SHEAR(3);
        assertEquals( item.getWIND_SHEAR(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for WIND_SHEAR

// Test for STATUS_MICROBURST
// test for minimum value
        item.setSTATUS_MICROBURST(0);
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setSTATUS_MICROBURST(1);
        assertEquals( item.getSTATUS_MICROBURST(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for STATUS_MICROBURST

// Test for MICROBURST
// test for minimum value
        item.setMICROBURST(0);
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setMICROBURST(3);
        assertEquals( item.getMICROBURST(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for MICROBURST

// Test for STATUS_ICING
// test for minimum value
        item.setSTATUS_ICING(0);
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setSTATUS_ICING(1);
        assertEquals( item.getSTATUS_ICING(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for STATUS_ICING

// Test for ICING
// test for minimum value
        item.setICING(0);
        assertEquals( item.getICING(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setICING(3);
        assertEquals( item.getICING(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for ICING

// Test for STATUS_WAKE_VORTEX
// test for minimum value
        item.setSTATUS_WAKE_VORTEX(0);
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setSTATUS_WAKE_VORTEX(1);
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for STATUS_WAKE_VORTEX

// Test for WAKE_VORTEX
// test for minimum value
        item.setWAKE_VORTEX(0);
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setWAKE_VORTEX(3);
        assertEquals( item.getWAKE_VORTEX(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for WAKE_VORTEX

// Test for STATUS_STATIC_AIR_TEMPERATURE
// test for minimum value
        item.setSTATUS_STATIC_AIR_TEMPERATURE(0);
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setSTATUS_STATIC_AIR_TEMPERATURE(1);
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for STATUS_STATIC_AIR_TEMPERATURE

// Test for STATIC_AIR_TEMPERATURE
// test for minimum value
        item.setSTATIC_AIR_TEMPERATURE(-512);
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), -512 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setSTATIC_AIR_TEMPERATURE(511);
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 511 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );

// test for zero value
        item.setSTATIC_AIR_TEMPERATURE(0);
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for STATIC_AIR_TEMPERATURE

// Test for STATUS_AVERAGE_STATIC_PRESSURE
// test for minimum value
        item.setSTATUS_AVERAGE_STATIC_PRESSURE(0);
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setSTATUS_AVERAGE_STATIC_PRESSURE(1);
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for STATUS_AVERAGE_STATIC_PRESSURE

// Test for AVERAGE_STATIC_PRESSURE
// test for minimum value
        item.setAVERAGE_STATIC_PRESSURE(0);
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setAVERAGE_STATIC_PRESSURE(2047);
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 2047 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for AVERAGE_STATIC_PRESSURE

// Test for STATUS_RADIO_HEIGHT
// test for minimum value
        item.setSTATUS_RADIO_HEIGHT(0);
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setSTATUS_RADIO_HEIGHT(1);
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for STATUS_RADIO_HEIGHT

// Test for RADIO_HEIGHT
// test for minimum value
        item.setRADIO_HEIGHT(0);
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setRADIO_HEIGHT(4095);
        assertEquals( item.getRADIO_HEIGHT(), 4095 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for RADIO_HEIGHT

// Test for RESERVED
// test for minimum value
        item.setRESERVED(0);
        assertEquals( item.getRESERVED(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setRESERVED(31);
        assertEquals( item.getRESERVED(), 31 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for RESERVED

// Test for BDS
// test for minimum value
        item.setBDS(0);
        assertEquals( item.getBDS(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );
// test for maximum value
        item.setBDS(255);
        assertEquals( item.getBDS(), 255 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
        assertEquals( item.getWIND_SHEAR(), 0 );
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
        assertEquals( item.getMICROBURST(), 0 );
        assertEquals( item.getSTATUS_ICING(), 0 );
        assertEquals( item.getICING(), 0 );
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
        assertEquals( item.getWAKE_VORTEX(), 0 );
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
        assertEquals( item.getRADIO_HEIGHT(), 0 );
        assertEquals( item.getRESERVED(), 0 );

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
        final CBDS_45_MeteorologicalHazardReport item = new CBDS_45_MeteorologicalHazardReport();
        // Link the item to the UAP
        item.setUAPFRN(this, 5);
        // Verify that the item is empty
        assertEquals(item.isEmpty(), true);
        // Verify that uap is empty
        assertTrue(m_uap.to_string().isEmpty());

        // Test for STATUS_TURBULENCE
// test for maximum value
        item.setSTATUS_TURBULENCE(1);
        assertEquals( item.getSTATUS_TURBULENCE(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for STATUS_TURBULENCE

// Test for TURBULENCE
// test for maximum value
        item.setTURBULENCE(3);
        assertEquals( item.getTURBULENCE(), 3 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TURBULENCE

// Test for STATUS_WIND_SHEAR
// test for maximum value
        item.setSTATUS_WIND_SHEAR(1);
        assertEquals( item.getSTATUS_WIND_SHEAR(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for STATUS_WIND_SHEAR

// Test for WIND_SHEAR
// test for maximum value
        item.setWIND_SHEAR(3);
        assertEquals( item.getWIND_SHEAR(), 3 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for WIND_SHEAR

// Test for STATUS_MICROBURST
// test for maximum value
        item.setSTATUS_MICROBURST(1);
        assertEquals( item.getSTATUS_MICROBURST(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for STATUS_MICROBURST

// Test for MICROBURST
// test for maximum value
        item.setMICROBURST(3);
        assertEquals( item.getMICROBURST(), 3 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for MICROBURST

// Test for STATUS_ICING
// test for maximum value
        item.setSTATUS_ICING(1);
        assertEquals( item.getSTATUS_ICING(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for STATUS_ICING

// Test for ICING
// test for maximum value
        item.setICING(3);
        assertEquals( item.getICING(), 3 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for ICING

// Test for STATUS_WAKE_VORTEX
// test for maximum value
        item.setSTATUS_WAKE_VORTEX(1);
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for STATUS_WAKE_VORTEX

// Test for WAKE_VORTEX
// test for maximum value
        item.setWAKE_VORTEX(3);
        assertEquals( item.getWAKE_VORTEX(), 3 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for WAKE_VORTEX

// Test for STATUS_STATIC_AIR_TEMPERATURE
// test for maximum value
        item.setSTATUS_STATIC_AIR_TEMPERATURE(1);
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for STATUS_STATIC_AIR_TEMPERATURE

// Test for STATIC_AIR_TEMPERATURE
// test for maximum value
        item.setSTATIC_AIR_TEMPERATURE(511);
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 511 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for STATIC_AIR_TEMPERATURE

// Test for STATUS_AVERAGE_STATIC_PRESSURE
// test for maximum value
        item.setSTATUS_AVERAGE_STATIC_PRESSURE(1);
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for STATUS_AVERAGE_STATIC_PRESSURE

// Test for AVERAGE_STATIC_PRESSURE
// test for maximum value
        item.setAVERAGE_STATIC_PRESSURE(2047);
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 2047 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for AVERAGE_STATIC_PRESSURE

// Test for STATUS_RADIO_HEIGHT
// test for maximum value
        item.setSTATUS_RADIO_HEIGHT(1);
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for STATUS_RADIO_HEIGHT

// Test for RADIO_HEIGHT
// test for maximum value
        item.setRADIO_HEIGHT(4095);
        assertEquals( item.getRADIO_HEIGHT(), 4095 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for RADIO_HEIGHT

// Test for RESERVED
// test for maximum value
        item.setRESERVED(31);
        assertEquals( item.getRESERVED(), 31 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for RESERVED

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
        final CBDS_45_MeteorologicalHazardReport item = new CBDS_45_MeteorologicalHazardReport();
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);
        assertEquals(m_uap.isEmpty(), true);

        AtxjArrayOutputStream serial = new AtxjArrayOutputStream(1000);

// serialize returns an empty string for an empty item
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "" );

// Test for STATUS_TURBULENCE
// test for maximum value
        item.setSTATUS_TURBULENCE(1);
        assertEquals( item.getSTATUS_TURBULENCE(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "80 00 00 00 00 00 00 00" );
        item.clear();
// End test for STATUS_TURBULENCE

// Test for TURBULENCE
// test for maximum value
        item.setTURBULENCE(3);
        assertEquals( item.getTURBULENCE(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "60 00 00 00 00 00 00 00" );
        item.clear();
// End test for TURBULENCE

// Test for STATUS_WIND_SHEAR
// test for maximum value
        item.setSTATUS_WIND_SHEAR(1);
        assertEquals( item.getSTATUS_WIND_SHEAR(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "10 00 00 00 00 00 00 00" );
        item.clear();
// End test for STATUS_WIND_SHEAR

// Test for WIND_SHEAR
// test for maximum value
        item.setWIND_SHEAR(3);
        assertEquals( item.getWIND_SHEAR(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "0c 00 00 00 00 00 00 00" );
        item.clear();
// End test for WIND_SHEAR

// Test for STATUS_MICROBURST
// test for maximum value
        item.setSTATUS_MICROBURST(1);
        assertEquals( item.getSTATUS_MICROBURST(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "02 00 00 00 00 00 00 00" );
        item.clear();
// End test for STATUS_MICROBURST

// Test for MICROBURST
// test for maximum value
        item.setMICROBURST(3);
        assertEquals( item.getMICROBURST(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 80 00 00 00 00 00 00" );
        item.clear();
// End test for MICROBURST

// Test for STATUS_ICING
// test for maximum value
        item.setSTATUS_ICING(1);
        assertEquals( item.getSTATUS_ICING(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 40 00 00 00 00 00 00" );
        item.clear();
// End test for STATUS_ICING

// Test for ICING
// test for maximum value
        item.setICING(3);
        assertEquals( item.getICING(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 30 00 00 00 00 00 00" );
        item.clear();
// End test for ICING

// Test for STATUS_WAKE_VORTEX
// test for maximum value
        item.setSTATUS_WAKE_VORTEX(1);
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 08 00 00 00 00 00 00" );
        item.clear();
// End test for STATUS_WAKE_VORTEX

// Test for WAKE_VORTEX
// test for maximum value
        item.setWAKE_VORTEX(3);
        assertEquals( item.getWAKE_VORTEX(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 06 00 00 00 00 00 00" );
        item.clear();
// End test for WAKE_VORTEX

// Test for STATUS_STATIC_AIR_TEMPERATURE
// test for maximum value
        item.setSTATUS_STATIC_AIR_TEMPERATURE(1);
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 01 00 00 00 00 00 00" );
        item.clear();
// End test for STATUS_STATIC_AIR_TEMPERATURE

// Test for STATIC_AIR_TEMPERATURE
// test for maximum value
        item.setSTATIC_AIR_TEMPERATURE(511);
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 511 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 7f c0 00 00 00 00" );
        item.clear();
// End test for STATIC_AIR_TEMPERATURE

// Test for STATUS_AVERAGE_STATIC_PRESSURE
// test for maximum value
        item.setSTATUS_AVERAGE_STATIC_PRESSURE(1);
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 20 00 00 00 00" );
        item.clear();
// End test for STATUS_AVERAGE_STATIC_PRESSURE

// Test for AVERAGE_STATIC_PRESSURE
// test for maximum value
        item.setAVERAGE_STATIC_PRESSURE(2047);
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 2047 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 1f fc 00 00 00" );
        item.clear();
// End test for AVERAGE_STATIC_PRESSURE

// Test for STATUS_RADIO_HEIGHT
// test for maximum value
        item.setSTATUS_RADIO_HEIGHT(1);
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 02 00 00 00" );
        item.clear();
// End test for STATUS_RADIO_HEIGHT

// Test for RADIO_HEIGHT
// test for maximum value
        item.setRADIO_HEIGHT(4095);
        assertEquals( item.getRADIO_HEIGHT(), 4095 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 01 ff e0 00" );
        item.clear();
// End test for RADIO_HEIGHT

// Test for RESERVED
// test for maximum value
        item.setRESERVED(31);
        assertEquals( item.getRESERVED(), 31 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 00 00 1f 00" );
        item.clear();
// End test for RESERVED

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
        final CBDS_45_MeteorologicalHazardReport item = new CBDS_45_MeteorologicalHazardReport();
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
// verify the content of STATUS_TURBULENCE
        assertEquals( item.getSTATUS_TURBULENCE(), 0 );
// verify the content of TURBULENCE
        assertEquals( item.getTURBULENCE(), 0 );
// verify the content of STATUS_WIND_SHEAR
        assertEquals( item.getSTATUS_WIND_SHEAR(), 0 );
// verify the content of WIND_SHEAR
        assertEquals( item.getWIND_SHEAR(), 0 );
// verify the content of STATUS_MICROBURST
        assertEquals( item.getSTATUS_MICROBURST(), 0 );
// verify the content of MICROBURST
        assertEquals( item.getMICROBURST(), 0 );
// verify the content of STATUS_ICING
        assertEquals( item.getSTATUS_ICING(), 0 );
// verify the content of ICING
        assertEquals( item.getICING(), 0 );
// verify the content of STATUS_WAKE_VORTEX
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 0 );
// verify the content of WAKE_VORTEX
        assertEquals( item.getWAKE_VORTEX(), 0 );
// verify the content of STATUS_STATIC_AIR_TEMPERATURE
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 0 );
// verify the content of STATIC_AIR_TEMPERATURE
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 0 );
// verify the content of STATUS_AVERAGE_STATIC_PRESSURE
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 0 );
// verify the content of AVERAGE_STATIC_PRESSURE
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 0 );
// verify the content of STATUS_RADIO_HEIGHT
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 0 );
// verify the content of RADIO_HEIGHT
        assertEquals( item.getRADIO_HEIGHT(), 0 );
// verify the content of RESERVED
        assertEquals( item.getRESERVED(), 0 );
// verify the content of BDS
        assertEquals( item.getBDS(), 0 );
// verify that UAP has been set
        assertEquals( m_uap.isEmpty(), false );

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream0 ), -1 );
// clean up
        item.clear();

        byte[] src1 = utils.hexString2ByteArray( "ff ff 7f ff ff ff ff ff" );
        AtxjArrayInputStream atxjStream1 = new AtxjArrayInputStream( src1 );
        int start_position1 = src1.length;
        this.setFRN( 5 );
// unserialize the item
        item.unserialize( atxjStream1 );
// verify that all the input string has been read
        assertEquals( start_position1, atxjStream1.count() );
// verify the content of STATUS_TURBULENCE
        assertEquals( item.getSTATUS_TURBULENCE(), 1);
// verify the content of TURBULENCE
        assertEquals( item.getTURBULENCE(), 3);
// verify the content of STATUS_WIND_SHEAR
        assertEquals( item.getSTATUS_WIND_SHEAR(), 1);
// verify the content of WIND_SHEAR
        assertEquals( item.getWIND_SHEAR(), 3);
// verify the content of STATUS_MICROBURST
        assertEquals( item.getSTATUS_MICROBURST(), 1);
// verify the content of MICROBURST
        assertEquals( item.getMICROBURST(), 3);
// verify the content of STATUS_ICING
        assertEquals( item.getSTATUS_ICING(), 1);
// verify the content of ICING
        assertEquals( item.getICING(), 3);
// verify the content of STATUS_WAKE_VORTEX
        assertEquals( item.getSTATUS_WAKE_VORTEX(), 1);
// verify the content of WAKE_VORTEX
        assertEquals( item.getWAKE_VORTEX(), 3);
// verify the content of STATUS_STATIC_AIR_TEMPERATURE
        assertEquals( item.getSTATUS_STATIC_AIR_TEMPERATURE(), 1);
// verify the content of STATIC_AIR_TEMPERATURE
        assertEquals( item.getSTATIC_AIR_TEMPERATURE(), 511);
// verify the content of STATUS_AVERAGE_STATIC_PRESSURE
        assertEquals( item.getSTATUS_AVERAGE_STATIC_PRESSURE(), 1);
// verify the content of AVERAGE_STATIC_PRESSURE
        assertEquals( item.getAVERAGE_STATIC_PRESSURE(), 2047);
// verify the content of STATUS_RADIO_HEIGHT
        assertEquals( item.getSTATUS_RADIO_HEIGHT(), 1);
// verify the content of RADIO_HEIGHT
        assertEquals( item.getRADIO_HEIGHT(), 4095);
// verify the content of RESERVED
        assertEquals( item.getRESERVED(), 31);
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

        final CBDS_45_MeteorologicalHazardReport item_src = new CBDS_45_MeteorologicalHazardReport();
        this.setFRN(17);
        // link the uap to the item
        item_src.setUAPFRN(this, 17);

        // set the item
        item_src.setSTATUS_TURBULENCE(1 );
        item_src.setTURBULENCE(3 );
        item_src.setSTATUS_WIND_SHEAR(1 );
        item_src.setWIND_SHEAR(3 );
        item_src.setSTATUS_MICROBURST(1 );
        item_src.setMICROBURST(3 );
        item_src.setSTATUS_ICING(1 );
        item_src.setICING(3 );
        item_src.setSTATUS_WAKE_VORTEX(1 );
        item_src.setWAKE_VORTEX(3 );
        item_src.setSTATUS_STATIC_AIR_TEMPERATURE(1 );
        item_src.setSTATIC_AIR_TEMPERATURE(510 );
        item_src.setSTATUS_AVERAGE_STATIC_PRESSURE(1 );
        item_src.setAVERAGE_STATIC_PRESSURE(2045 );
        item_src.setSTATUS_RADIO_HEIGHT(1 );
        item_src.setRADIO_HEIGHT(4092 );
        item_src.setRESERVED(31 );
        item_src.setBDS(251 );

        assertEquals(item_src.isEmpty(), false);

        // verify that the UAP is changed: bit 17 high (17 starting from 0)
        String str = m_uap.to_string();
        assertEquals(str, "00000001 00000001 01000000");

        // destination item
        final CBDS_45_MeteorologicalHazardReport item_dst = new CBDS_45_MeteorologicalHazardReport();
        assertEquals(item_dst.isEmpty(), true);

        // assignment
        item_dst.set(item_src);

        // verify the correctness of the assignment
        // verify the content of STATUS_TURBULENCE
        assertEquals( item_dst.getSTATUS_TURBULENCE(), 1);
// verify the content of TURBULENCE
        assertEquals( item_dst.getTURBULENCE(), 3);
// verify the content of STATUS_WIND_SHEAR
        assertEquals( item_dst.getSTATUS_WIND_SHEAR(), 1);
// verify the content of WIND_SHEAR
        assertEquals( item_dst.getWIND_SHEAR(), 3);
// verify the content of STATUS_MICROBURST
        assertEquals( item_dst.getSTATUS_MICROBURST(), 1);
// verify the content of MICROBURST
        assertEquals( item_dst.getMICROBURST(), 3);
// verify the content of STATUS_ICING
        assertEquals( item_dst.getSTATUS_ICING(), 1);
// verify the content of ICING
        assertEquals( item_dst.getICING(), 3);
// verify the content of STATUS_WAKE_VORTEX
        assertEquals( item_dst.getSTATUS_WAKE_VORTEX(), 1);
// verify the content of WAKE_VORTEX
        assertEquals( item_dst.getWAKE_VORTEX(), 3);
// verify the content of STATUS_STATIC_AIR_TEMPERATURE
        assertEquals( item_dst.getSTATUS_STATIC_AIR_TEMPERATURE(), 1);
// verify the content of STATIC_AIR_TEMPERATURE
        assertEquals( item_dst.getSTATIC_AIR_TEMPERATURE(), 510);
// verify the content of STATUS_AVERAGE_STATIC_PRESSURE
        assertEquals( item_dst.getSTATUS_AVERAGE_STATIC_PRESSURE(), 1);
// verify the content of AVERAGE_STATIC_PRESSURE
        assertEquals( item_dst.getAVERAGE_STATIC_PRESSURE(), 2045);
// verify the content of STATUS_RADIO_HEIGHT
        assertEquals( item_dst.getSTATUS_RADIO_HEIGHT(), 1);
// verify the content of RADIO_HEIGHT
        assertEquals( item_dst.getRADIO_HEIGHT(), 4092);
// verify the content of RESERVED
        assertEquals( item_dst.getRESERVED(), 31);
// verify the content of BDS
        assertEquals( item_dst.getBDS(), 251);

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

        final CBDS_45_MeteorologicalHazardReport item_src = new CBDS_45_MeteorologicalHazardReport();
        this.setFRN(10);
        // link the uap to the item
        item_src.setUAPFRN(this, 10);
        // set the item
        item_src.setSTATUS_TURBULENCE(1 );
        item_src.setTURBULENCE(3 );
        item_src.setSTATUS_WIND_SHEAR(1 );
        item_src.setWIND_SHEAR(3 );
        item_src.setSTATUS_MICROBURST(1 );
        item_src.setMICROBURST(3 );
        item_src.setSTATUS_ICING(1 );
        item_src.setICING(3 );
        item_src.setSTATUS_WAKE_VORTEX(1 );
        item_src.setWAKE_VORTEX(3 );
        item_src.setSTATUS_STATIC_AIR_TEMPERATURE(1 );
        item_src.setSTATIC_AIR_TEMPERATURE(500 );
        item_src.setSTATUS_AVERAGE_STATIC_PRESSURE(1 );
        item_src.setAVERAGE_STATIC_PRESSURE(2035 );
        item_src.setSTATUS_RADIO_HEIGHT(1 );
        item_src.setRADIO_HEIGHT(4082 );
        item_src.setRESERVED(31 );
        item_src.setBDS(241 );

        assertEquals(item_src.isEmpty(), false);
        // verify that the UAP has been changed: bit 10 high (10 startingfrom 0)
        assertEquals(m_uap.to_string(), "00000001 00100000");

        // Copy
        CBDS_45_MeteorologicalHazardReport item_dst = new CBDS_45_MeteorologicalHazardReport(item_src);

        // verify the content of STATUS_TURBULENCE
        assertEquals( item_dst.getSTATUS_TURBULENCE(), 1);
// verify the content of TURBULENCE
        assertEquals( item_dst.getTURBULENCE(), 3);
// verify the content of STATUS_WIND_SHEAR
        assertEquals( item_dst.getSTATUS_WIND_SHEAR(), 1);
// verify the content of WIND_SHEAR
        assertEquals( item_dst.getWIND_SHEAR(), 3);
// verify the content of STATUS_MICROBURST
        assertEquals( item_dst.getSTATUS_MICROBURST(), 1);
// verify the content of MICROBURST
        assertEquals( item_dst.getMICROBURST(), 3);
// verify the content of STATUS_ICING
        assertEquals( item_dst.getSTATUS_ICING(), 1);
// verify the content of ICING
        assertEquals( item_dst.getICING(), 3);
// verify the content of STATUS_WAKE_VORTEX
        assertEquals( item_dst.getSTATUS_WAKE_VORTEX(), 1);
// verify the content of WAKE_VORTEX
        assertEquals( item_dst.getWAKE_VORTEX(), 3);
// verify the content of STATUS_STATIC_AIR_TEMPERATURE
        assertEquals( item_dst.getSTATUS_STATIC_AIR_TEMPERATURE(), 1);
// verify the content of STATIC_AIR_TEMPERATURE
        assertEquals( item_dst.getSTATIC_AIR_TEMPERATURE(), 500);
// verify the content of STATUS_AVERAGE_STATIC_PRESSURE
        assertEquals( item_dst.getSTATUS_AVERAGE_STATIC_PRESSURE(), 1);
// verify the content of AVERAGE_STATIC_PRESSURE
        assertEquals( item_dst.getAVERAGE_STATIC_PRESSURE(), 2035);
// verify the content of STATUS_RADIO_HEIGHT
        assertEquals( item_dst.getSTATUS_RADIO_HEIGHT(), 1);
// verify the content of RADIO_HEIGHT
        assertEquals( item_dst.getRADIO_HEIGHT(), 4082);
// verify the content of RESERVED
        assertEquals( item_dst.getRESERVED(), 31);
// verify the content of BDS
        assertEquals( item_dst.getBDS(), 241);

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
        assertFalse(CBDS_45_MeteorologicalHazardReport.mandatory());

    }
}