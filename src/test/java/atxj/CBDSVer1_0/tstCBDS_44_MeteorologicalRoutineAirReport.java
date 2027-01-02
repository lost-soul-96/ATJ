
// TYPE: Fixed

package atxj.CBDSVer1_0;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import atxj.categories.CBDSVer1_0.CBDS_44_MeteorologicalRoutineAirReport;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.Uap;
import atxj.common.FixedDataItem;
import atxj.utils.utils;

public class tstCBDS_44_MeteorologicalRoutineAirReport extends FixedDataItem<CBDS_44_MeteorologicalRoutineAirReport> {

    protected Uap m_uap = new Uap(32);

    protected byte[] m_string;
    protected byte[] m_zeroed_string;

    // You can remove any or all of the following functions if their bodies would
    // be empty.

    public tstCBDS_44_MeteorologicalRoutineAirReport() {
        super(CBDS_44_MeteorologicalRoutineAirReport.SIZE);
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
        final CBDS_44_MeteorologicalRoutineAirReport item = new CBDS_44_MeteorologicalRoutineAirReport();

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
        final CBDS_44_MeteorologicalRoutineAirReport item = new CBDS_44_MeteorologicalRoutineAirReport();
        this.setFRN(5);
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);

        // Test for FomSource
// test for minimum value
        item.setFomSource(0);
        assertEquals( item.getFomSource(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getStatusWind(), 0 );
        assertEquals( item.getWindSpeed(), 0 );
        assertEquals( item.getWindDirection(), 0 );
        assertEquals( item.getStatusStaticAirTemperature(), 0 );
        assertEquals( item.getStaticAirTemperature(), 0 );
        assertEquals( item.getStatusAverageStaticPressure(), 0 );
        assertEquals( item.getAverageStaticPressure(), 0 );
        assertEquals( item.getStatusTurbulence(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getStatusHumidity(), 0 );
        assertEquals( item.getHUMIDITY(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setFomSource(15);
        assertEquals( item.getFomSource(), 15 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getStatusWind(), 0 );
        assertEquals( item.getWindSpeed(), 0 );
        assertEquals( item.getWindDirection(), 0 );
        assertEquals( item.getStatusStaticAirTemperature(), 0 );
        assertEquals( item.getStaticAirTemperature(), 0 );
        assertEquals( item.getStatusAverageStaticPressure(), 0 );
        assertEquals( item.getAverageStaticPressure(), 0 );
        assertEquals( item.getStatusTurbulence(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getStatusHumidity(), 0 );
        assertEquals( item.getHUMIDITY(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for FomSource

// Test for StatusWind
// test for minimum value
        item.setStatusWind(0);
        assertEquals( item.getStatusWind(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getFomSource(), 0 );
        assertEquals( item.getWindSpeed(), 0 );
        assertEquals( item.getWindDirection(), 0 );
        assertEquals( item.getStatusStaticAirTemperature(), 0 );
        assertEquals( item.getStaticAirTemperature(), 0 );
        assertEquals( item.getStatusAverageStaticPressure(), 0 );
        assertEquals( item.getAverageStaticPressure(), 0 );
        assertEquals( item.getStatusTurbulence(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getStatusHumidity(), 0 );
        assertEquals( item.getHUMIDITY(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setStatusWind(1);
        assertEquals( item.getStatusWind(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getFomSource(), 0 );
        assertEquals( item.getWindSpeed(), 0 );
        assertEquals( item.getWindDirection(), 0 );
        assertEquals( item.getStatusStaticAirTemperature(), 0 );
        assertEquals( item.getStaticAirTemperature(), 0 );
        assertEquals( item.getStatusAverageStaticPressure(), 0 );
        assertEquals( item.getAverageStaticPressure(), 0 );
        assertEquals( item.getStatusTurbulence(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getStatusHumidity(), 0 );
        assertEquals( item.getHUMIDITY(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for StatusWind

// Test for WindSpeed
// test for minimum value
        item.setWindSpeed(0);
        assertEquals( item.getWindSpeed(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getFomSource(), 0 );
        assertEquals( item.getStatusWind(), 0 );
        assertEquals( item.getWindDirection(), 0 );
        assertEquals( item.getStatusStaticAirTemperature(), 0 );
        assertEquals( item.getStaticAirTemperature(), 0 );
        assertEquals( item.getStatusAverageStaticPressure(), 0 );
        assertEquals( item.getAverageStaticPressure(), 0 );
        assertEquals( item.getStatusTurbulence(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getStatusHumidity(), 0 );
        assertEquals( item.getHUMIDITY(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setWindSpeed(511);
        assertEquals( item.getWindSpeed(), 511 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getFomSource(), 0 );
        assertEquals( item.getStatusWind(), 0 );
        assertEquals( item.getWindDirection(), 0 );
        assertEquals( item.getStatusStaticAirTemperature(), 0 );
        assertEquals( item.getStaticAirTemperature(), 0 );
        assertEquals( item.getStatusAverageStaticPressure(), 0 );
        assertEquals( item.getAverageStaticPressure(), 0 );
        assertEquals( item.getStatusTurbulence(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getStatusHumidity(), 0 );
        assertEquals( item.getHUMIDITY(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for WindSpeed

// Test for WindDirection
// test for minimum value
        item.setWindDirection(0);
        assertEquals( item.getWindDirection(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getFomSource(), 0 );
        assertEquals( item.getStatusWind(), 0 );
        assertEquals( item.getWindSpeed(), 0 );
        assertEquals( item.getStatusStaticAirTemperature(), 0 );
        assertEquals( item.getStaticAirTemperature(), 0 );
        assertEquals( item.getStatusAverageStaticPressure(), 0 );
        assertEquals( item.getAverageStaticPressure(), 0 );
        assertEquals( item.getStatusTurbulence(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getStatusHumidity(), 0 );
        assertEquals( item.getHUMIDITY(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setWindDirection(511);
        assertEquals( item.getWindDirection(), 511 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getFomSource(), 0 );
        assertEquals( item.getStatusWind(), 0 );
        assertEquals( item.getWindSpeed(), 0 );
        assertEquals( item.getStatusStaticAirTemperature(), 0 );
        assertEquals( item.getStaticAirTemperature(), 0 );
        assertEquals( item.getStatusAverageStaticPressure(), 0 );
        assertEquals( item.getAverageStaticPressure(), 0 );
        assertEquals( item.getStatusTurbulence(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getStatusHumidity(), 0 );
        assertEquals( item.getHUMIDITY(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for WindDirection

// Test for StatusStaticAirTemperature
// test for minimum value
        item.setStatusStaticAirTemperature(0);
        assertEquals( item.getStatusStaticAirTemperature(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getFomSource(), 0 );
        assertEquals( item.getStatusWind(), 0 );
        assertEquals( item.getWindSpeed(), 0 );
        assertEquals( item.getWindDirection(), 0 );
        assertEquals( item.getStaticAirTemperature(), 0 );
        assertEquals( item.getStatusAverageStaticPressure(), 0 );
        assertEquals( item.getAverageStaticPressure(), 0 );
        assertEquals( item.getStatusTurbulence(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getStatusHumidity(), 0 );
        assertEquals( item.getHUMIDITY(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setStatusStaticAirTemperature(1);
        assertEquals( item.getStatusStaticAirTemperature(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getFomSource(), 0 );
        assertEquals( item.getStatusWind(), 0 );
        assertEquals( item.getWindSpeed(), 0 );
        assertEquals( item.getWindDirection(), 0 );
        assertEquals( item.getStaticAirTemperature(), 0 );
        assertEquals( item.getStatusAverageStaticPressure(), 0 );
        assertEquals( item.getAverageStaticPressure(), 0 );
        assertEquals( item.getStatusTurbulence(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getStatusHumidity(), 0 );
        assertEquals( item.getHUMIDITY(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for StatusStaticAirTemperature

// Test for StaticAirTemperature
// test for minimum value
        item.setStaticAirTemperature(-512);
        assertEquals( item.getStaticAirTemperature(), -512 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getFomSource(), 0 );
        assertEquals( item.getStatusWind(), 0 );
        assertEquals( item.getWindSpeed(), 0 );
        assertEquals( item.getWindDirection(), 0 );
        assertEquals( item.getStatusStaticAirTemperature(), 0 );
        assertEquals( item.getStatusAverageStaticPressure(), 0 );
        assertEquals( item.getAverageStaticPressure(), 0 );
        assertEquals( item.getStatusTurbulence(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getStatusHumidity(), 0 );
        assertEquals( item.getHUMIDITY(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setStaticAirTemperature(511);
        assertEquals( item.getStaticAirTemperature(), 511 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getFomSource(), 0 );
        assertEquals( item.getStatusWind(), 0 );
        assertEquals( item.getWindSpeed(), 0 );
        assertEquals( item.getWindDirection(), 0 );
        assertEquals( item.getStatusStaticAirTemperature(), 0 );
        assertEquals( item.getStatusAverageStaticPressure(), 0 );
        assertEquals( item.getAverageStaticPressure(), 0 );
        assertEquals( item.getStatusTurbulence(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getStatusHumidity(), 0 );
        assertEquals( item.getHUMIDITY(), 0 );
        assertEquals( item.getBDS(), 0 );

// test for zero value
        item.setStaticAirTemperature(0);
        assertEquals( item.getStaticAirTemperature(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getFomSource(), 0 );
        assertEquals( item.getStatusWind(), 0 );
        assertEquals( item.getWindSpeed(), 0 );
        assertEquals( item.getWindDirection(), 0 );
        assertEquals( item.getStatusStaticAirTemperature(), 0 );
        assertEquals( item.getStatusAverageStaticPressure(), 0 );
        assertEquals( item.getAverageStaticPressure(), 0 );
        assertEquals( item.getStatusTurbulence(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getStatusHumidity(), 0 );
        assertEquals( item.getHUMIDITY(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for StaticAirTemperature

// Test for StatusAverageStaticPressure
// test for minimum value
        item.setStatusAverageStaticPressure(0);
        assertEquals( item.getStatusAverageStaticPressure(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getFomSource(), 0 );
        assertEquals( item.getStatusWind(), 0 );
        assertEquals( item.getWindSpeed(), 0 );
        assertEquals( item.getWindDirection(), 0 );
        assertEquals( item.getStatusStaticAirTemperature(), 0 );
        assertEquals( item.getStaticAirTemperature(), 0 );
        assertEquals( item.getAverageStaticPressure(), 0 );
        assertEquals( item.getStatusTurbulence(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getStatusHumidity(), 0 );
        assertEquals( item.getHUMIDITY(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setStatusAverageStaticPressure(1);
        assertEquals( item.getStatusAverageStaticPressure(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getFomSource(), 0 );
        assertEquals( item.getStatusWind(), 0 );
        assertEquals( item.getWindSpeed(), 0 );
        assertEquals( item.getWindDirection(), 0 );
        assertEquals( item.getStatusStaticAirTemperature(), 0 );
        assertEquals( item.getStaticAirTemperature(), 0 );
        assertEquals( item.getAverageStaticPressure(), 0 );
        assertEquals( item.getStatusTurbulence(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getStatusHumidity(), 0 );
        assertEquals( item.getHUMIDITY(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for StatusAverageStaticPressure

// Test for AverageStaticPressure
// test for minimum value
        item.setAverageStaticPressure(0);
        assertEquals( item.getAverageStaticPressure(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getFomSource(), 0 );
        assertEquals( item.getStatusWind(), 0 );
        assertEquals( item.getWindSpeed(), 0 );
        assertEquals( item.getWindDirection(), 0 );
        assertEquals( item.getStatusStaticAirTemperature(), 0 );
        assertEquals( item.getStaticAirTemperature(), 0 );
        assertEquals( item.getStatusAverageStaticPressure(), 0 );
        assertEquals( item.getStatusTurbulence(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getStatusHumidity(), 0 );
        assertEquals( item.getHUMIDITY(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setAverageStaticPressure(2047);
        assertEquals( item.getAverageStaticPressure(), 2047 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getFomSource(), 0 );
        assertEquals( item.getStatusWind(), 0 );
        assertEquals( item.getWindSpeed(), 0 );
        assertEquals( item.getWindDirection(), 0 );
        assertEquals( item.getStatusStaticAirTemperature(), 0 );
        assertEquals( item.getStaticAirTemperature(), 0 );
        assertEquals( item.getStatusAverageStaticPressure(), 0 );
        assertEquals( item.getStatusTurbulence(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getStatusHumidity(), 0 );
        assertEquals( item.getHUMIDITY(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for AverageStaticPressure

// Test for StatusTurbulence
// test for minimum value
        item.setStatusTurbulence(0);
        assertEquals( item.getStatusTurbulence(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getFomSource(), 0 );
        assertEquals( item.getStatusWind(), 0 );
        assertEquals( item.getWindSpeed(), 0 );
        assertEquals( item.getWindDirection(), 0 );
        assertEquals( item.getStatusStaticAirTemperature(), 0 );
        assertEquals( item.getStaticAirTemperature(), 0 );
        assertEquals( item.getStatusAverageStaticPressure(), 0 );
        assertEquals( item.getAverageStaticPressure(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getStatusHumidity(), 0 );
        assertEquals( item.getHUMIDITY(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setStatusTurbulence(1);
        assertEquals( item.getStatusTurbulence(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getFomSource(), 0 );
        assertEquals( item.getStatusWind(), 0 );
        assertEquals( item.getWindSpeed(), 0 );
        assertEquals( item.getWindDirection(), 0 );
        assertEquals( item.getStatusStaticAirTemperature(), 0 );
        assertEquals( item.getStaticAirTemperature(), 0 );
        assertEquals( item.getStatusAverageStaticPressure(), 0 );
        assertEquals( item.getAverageStaticPressure(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getStatusHumidity(), 0 );
        assertEquals( item.getHUMIDITY(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for StatusTurbulence

// Test for TURBULENCE
// test for minimum value
        item.setTURBULENCE(0);
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getFomSource(), 0 );
        assertEquals( item.getStatusWind(), 0 );
        assertEquals( item.getWindSpeed(), 0 );
        assertEquals( item.getWindDirection(), 0 );
        assertEquals( item.getStatusStaticAirTemperature(), 0 );
        assertEquals( item.getStaticAirTemperature(), 0 );
        assertEquals( item.getStatusAverageStaticPressure(), 0 );
        assertEquals( item.getAverageStaticPressure(), 0 );
        assertEquals( item.getStatusTurbulence(), 0 );
        assertEquals( item.getStatusHumidity(), 0 );
        assertEquals( item.getHUMIDITY(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setTURBULENCE(3);
        assertEquals( item.getTURBULENCE(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getFomSource(), 0 );
        assertEquals( item.getStatusWind(), 0 );
        assertEquals( item.getWindSpeed(), 0 );
        assertEquals( item.getWindDirection(), 0 );
        assertEquals( item.getStatusStaticAirTemperature(), 0 );
        assertEquals( item.getStaticAirTemperature(), 0 );
        assertEquals( item.getStatusAverageStaticPressure(), 0 );
        assertEquals( item.getAverageStaticPressure(), 0 );
        assertEquals( item.getStatusTurbulence(), 0 );
        assertEquals( item.getStatusHumidity(), 0 );
        assertEquals( item.getHUMIDITY(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for TURBULENCE

// Test for StatusHumidity
// test for minimum value
        item.setStatusHumidity(0);
        assertEquals( item.getStatusHumidity(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getFomSource(), 0 );
        assertEquals( item.getStatusWind(), 0 );
        assertEquals( item.getWindSpeed(), 0 );
        assertEquals( item.getWindDirection(), 0 );
        assertEquals( item.getStatusStaticAirTemperature(), 0 );
        assertEquals( item.getStaticAirTemperature(), 0 );
        assertEquals( item.getStatusAverageStaticPressure(), 0 );
        assertEquals( item.getAverageStaticPressure(), 0 );
        assertEquals( item.getStatusTurbulence(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getHUMIDITY(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setStatusHumidity(1);
        assertEquals( item.getStatusHumidity(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getFomSource(), 0 );
        assertEquals( item.getStatusWind(), 0 );
        assertEquals( item.getWindSpeed(), 0 );
        assertEquals( item.getWindDirection(), 0 );
        assertEquals( item.getStatusStaticAirTemperature(), 0 );
        assertEquals( item.getStaticAirTemperature(), 0 );
        assertEquals( item.getStatusAverageStaticPressure(), 0 );
        assertEquals( item.getAverageStaticPressure(), 0 );
        assertEquals( item.getStatusTurbulence(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getHUMIDITY(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for StatusHumidity

// Test for HUMIDITY
// test for minimum value
        item.setHUMIDITY(0);
        assertEquals( item.getHUMIDITY(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getFomSource(), 0 );
        assertEquals( item.getStatusWind(), 0 );
        assertEquals( item.getWindSpeed(), 0 );
        assertEquals( item.getWindDirection(), 0 );
        assertEquals( item.getStatusStaticAirTemperature(), 0 );
        assertEquals( item.getStaticAirTemperature(), 0 );
        assertEquals( item.getStatusAverageStaticPressure(), 0 );
        assertEquals( item.getAverageStaticPressure(), 0 );
        assertEquals( item.getStatusTurbulence(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getStatusHumidity(), 0 );
        assertEquals( item.getBDS(), 0 );
// test for maximum value
        item.setHUMIDITY(63);
        assertEquals( item.getHUMIDITY(), 63 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getFomSource(), 0 );
        assertEquals( item.getStatusWind(), 0 );
        assertEquals( item.getWindSpeed(), 0 );
        assertEquals( item.getWindDirection(), 0 );
        assertEquals( item.getStatusStaticAirTemperature(), 0 );
        assertEquals( item.getStaticAirTemperature(), 0 );
        assertEquals( item.getStatusAverageStaticPressure(), 0 );
        assertEquals( item.getAverageStaticPressure(), 0 );
        assertEquals( item.getStatusTurbulence(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getStatusHumidity(), 0 );
        assertEquals( item.getBDS(), 0 );

        item.clear();
// End test for HUMIDITY

// Test for BDS
// test for minimum value
        item.setBDS(0);
        assertEquals( item.getBDS(), 0 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getFomSource(), 0 );
        assertEquals( item.getStatusWind(), 0 );
        assertEquals( item.getWindSpeed(), 0 );
        assertEquals( item.getWindDirection(), 0 );
        assertEquals( item.getStatusStaticAirTemperature(), 0 );
        assertEquals( item.getStaticAirTemperature(), 0 );
        assertEquals( item.getStatusAverageStaticPressure(), 0 );
        assertEquals( item.getAverageStaticPressure(), 0 );
        assertEquals( item.getStatusTurbulence(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getStatusHumidity(), 0 );
        assertEquals( item.getHUMIDITY(), 0 );
// test for maximum value
        item.setBDS(255);
        assertEquals( item.getBDS(), 255 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getFomSource(), 0 );
        assertEquals( item.getStatusWind(), 0 );
        assertEquals( item.getWindSpeed(), 0 );
        assertEquals( item.getWindDirection(), 0 );
        assertEquals( item.getStatusStaticAirTemperature(), 0 );
        assertEquals( item.getStaticAirTemperature(), 0 );
        assertEquals( item.getStatusAverageStaticPressure(), 0 );
        assertEquals( item.getAverageStaticPressure(), 0 );
        assertEquals( item.getStatusTurbulence(), 0 );
        assertEquals( item.getTURBULENCE(), 0 );
        assertEquals( item.getStatusHumidity(), 0 );
        assertEquals( item.getHUMIDITY(), 0 );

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
        final CBDS_44_MeteorologicalRoutineAirReport item = new CBDS_44_MeteorologicalRoutineAirReport();
        // Link the item to the UAP
        item.setUAPFRN(this, 5);
        // Verify that the item is empty
        assertEquals(item.isEmpty(), true);
        // Verify that uap is empty
        assertTrue(m_uap.to_string().isEmpty());

        // Test for FomSource
// test for maximum value
        item.setFomSource(15);
        assertEquals( item.getFomSource(), 15 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for FomSource

// Test for StatusWind
// test for maximum value
        item.setStatusWind(1);
        assertEquals( item.getStatusWind(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for StatusWind

// Test for WindSpeed
// test for maximum value
        item.setWindSpeed(511);
        assertEquals( item.getWindSpeed(), 511 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for WindSpeed

// Test for WindDirection
// test for maximum value
        item.setWindDirection(511);
        assertEquals( item.getWindDirection(), 511 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for WindDirection

// Test for StatusStaticAirTemperature
// test for maximum value
        item.setStatusStaticAirTemperature(1);
        assertEquals( item.getStatusStaticAirTemperature(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for StatusStaticAirTemperature

// Test for StaticAirTemperature
// test for maximum value
        item.setStaticAirTemperature(511);
        assertEquals( item.getStaticAirTemperature(), 511 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for StaticAirTemperature

// Test for StatusAverageStaticPressure
// test for maximum value
        item.setStatusAverageStaticPressure(1);
        assertEquals( item.getStatusAverageStaticPressure(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for StatusAverageStaticPressure

// Test for AverageStaticPressure
// test for maximum value
        item.setAverageStaticPressure(2047);
        assertEquals( item.getAverageStaticPressure(), 2047 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for AverageStaticPressure

// Test for StatusTurbulence
// test for maximum value
        item.setStatusTurbulence(1);
        assertEquals( item.getStatusTurbulence(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for StatusTurbulence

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

// Test for StatusHumidity
// test for maximum value
        item.setStatusHumidity(1);
        assertEquals( item.getStatusHumidity(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for StatusHumidity

// Test for HUMIDITY
// test for maximum value
        item.setHUMIDITY(63);
        assertEquals( item.getHUMIDITY(), 63 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for HUMIDITY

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
        final CBDS_44_MeteorologicalRoutineAirReport item = new CBDS_44_MeteorologicalRoutineAirReport();
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);
        assertEquals(m_uap.isEmpty(), true);

        AtxjArrayOutputStream serial = new AtxjArrayOutputStream(1000);

// serialize returns an empty string for an empty item
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "" );

// Test for FomSource
// test for maximum value
        item.setFomSource(15);
        assertEquals( item.getFomSource(), 15 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "f0 00 00 00 00 00 00 00" );
        item.clear();
// End test for FomSource

// Test for StatusWind
// test for maximum value
        item.setStatusWind(1);
        assertEquals( item.getStatusWind(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "08 00 00 00 00 00 00 00" );
        item.clear();
// End test for StatusWind

// Test for WindSpeed
// test for maximum value
        item.setWindSpeed(511);
        assertEquals( item.getWindSpeed(), 511 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "07 fc 00 00 00 00 00 00" );
        item.clear();
// End test for WindSpeed

// Test for WindDirection
// test for maximum value
        item.setWindDirection(511);
        assertEquals( item.getWindDirection(), 511 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 03 fe 00 00 00 00 00" );
        item.clear();
// End test for WindDirection

// Test for StatusStaticAirTemperature
// test for maximum value
        item.setStatusStaticAirTemperature(1);
        assertEquals( item.getStatusStaticAirTemperature(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 01 00 00 00 00 00" );
        item.clear();
// End test for StatusStaticAirTemperature

// Test for StaticAirTemperature
// test for maximum value
        item.setStaticAirTemperature(511);
        assertEquals( item.getStaticAirTemperature(), 511 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 7f c0 00 00 00" );
        item.clear();
// End test for StaticAirTemperature

// Test for StatusAverageStaticPressure
// test for maximum value
        item.setStatusAverageStaticPressure(1);
        assertEquals( item.getStatusAverageStaticPressure(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 20 00 00 00" );
        item.clear();
// End test for StatusAverageStaticPressure

// Test for AverageStaticPressure
// test for maximum value
        item.setAverageStaticPressure(2047);
        assertEquals( item.getAverageStaticPressure(), 2047 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 1f fc 00 00" );
        item.clear();
// End test for AverageStaticPressure

// Test for StatusTurbulence
// test for maximum value
        item.setStatusTurbulence(1);
        assertEquals( item.getStatusTurbulence(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 00 02 00 00" );
        item.clear();
// End test for StatusTurbulence

// Test for TURBULENCE
// test for maximum value
        item.setTURBULENCE(3);
        assertEquals( item.getTURBULENCE(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 00 01 80 00" );
        item.clear();
// End test for TURBULENCE

// Test for StatusHumidity
// test for maximum value
        item.setStatusHumidity(1);
        assertEquals( item.getStatusHumidity(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 00 00 40 00" );
        item.clear();
// End test for StatusHumidity

// Test for HUMIDITY
// test for maximum value
        item.setHUMIDITY(63);
        assertEquals( item.getHUMIDITY(), 63 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "00 00 00 00 00 00 3f 00" );
        item.clear();
// End test for HUMIDITY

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
        final CBDS_44_MeteorologicalRoutineAirReport item = new CBDS_44_MeteorologicalRoutineAirReport();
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
// verify the content of FomSource
        assertEquals( item.getFomSource(), 0 );
// verify the content of StatusWind
        assertEquals( item.getStatusWind(), 0 );
// verify the content of WindSpeed
        assertEquals( item.getWindSpeed(), 0 );
// verify the content of WindDirection
        assertEquals( item.getWindDirection(), 0 );
// verify the content of StatusStaticAirTemperature
        assertEquals( item.getStatusStaticAirTemperature(), 0 );
// verify the content of StaticAirTemperature
        assertEquals( item.getStaticAirTemperature(), 0 );
// verify the content of StatusAverageStaticPressure
        assertEquals( item.getStatusAverageStaticPressure(), 0 );
// verify the content of AverageStaticPressure
        assertEquals( item.getAverageStaticPressure(), 0 );
// verify the content of StatusTurbulence
        assertEquals( item.getStatusTurbulence(), 0 );
// verify the content of TURBULENCE
        assertEquals( item.getTURBULENCE(), 0 );
// verify the content of StatusHumidity
        assertEquals( item.getStatusHumidity(), 0 );
// verify the content of HUMIDITY
        assertEquals( item.getHUMIDITY(), 0 );
// verify the content of BDS
        assertEquals( item.getBDS(), 0 );
// verify that UAP has been set
        assertEquals( m_uap.isEmpty(), false );

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream0 ), -1 );
// clean up
        item.clear();

        byte[] src1 = utils.hexString2ByteArray( "ff ff ff 7f ff ff ff ff" );
        AtxjArrayInputStream atxjStream1 = new AtxjArrayInputStream( src1 );
        int start_position1 = src1.length;
        this.setFRN( 5 );
// unserialize the item
        item.unserialize( atxjStream1 );
// verify that all the input string has been read
        assertEquals( start_position1, atxjStream1.count() );
// verify the content of FomSource
        assertEquals( item.getFomSource(), 15);
// verify the content of StatusWind
        assertEquals( item.getStatusWind(), 1);
// verify the content of WindSpeed
        assertEquals( item.getWindSpeed(), 511);
// verify the content of WindDirection
        assertEquals( item.getWindDirection(), 511);
// verify the content of StatusStaticAirTemperature
        assertEquals( item.getStatusStaticAirTemperature(), 1);
// verify the content of StaticAirTemperature
        assertEquals( item.getStaticAirTemperature(), 511);
// verify the content of StatusAverageStaticPressure
        assertEquals( item.getStatusAverageStaticPressure(), 1);
// verify the content of AverageStaticPressure
        assertEquals( item.getAverageStaticPressure(), 2047);
// verify the content of StatusTurbulence
        assertEquals( item.getStatusTurbulence(), 1);
// verify the content of TURBULENCE
        assertEquals( item.getTURBULENCE(), 3);
// verify the content of StatusHumidity
        assertEquals( item.getStatusHumidity(), 1);
// verify the content of HUMIDITY
        assertEquals( item.getHUMIDITY(), 63);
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

        final CBDS_44_MeteorologicalRoutineAirReport item_src = new CBDS_44_MeteorologicalRoutineAirReport();
        this.setFRN(17);
        // link the uap to the item
        item_src.setUAPFRN(this, 17);

        // set the item
        item_src.setFomSource(15 );
        item_src.setStatusWind(1 );
        item_src.setWindSpeed(510 );
        item_src.setWindDirection(509 );
        item_src.setStatusStaticAirTemperature(1 );
        item_src.setStaticAirTemperature(508 );
        item_src.setStatusAverageStaticPressure(1 );
        item_src.setAverageStaticPressure(2043 );
        item_src.setStatusTurbulence(1 );
        item_src.setTURBULENCE(3 );
        item_src.setStatusHumidity(1 );
        item_src.setHUMIDITY(58 );
        item_src.setBDS(249 );

        assertEquals(item_src.isEmpty(), false);

        // verify that the UAP is changed: bit 17 high (17 starting from 0)
        String str = m_uap.to_string();
        assertEquals(str, "00000001 00000001 01000000");

        // destination item
        final CBDS_44_MeteorologicalRoutineAirReport item_dst = new CBDS_44_MeteorologicalRoutineAirReport();
        assertEquals(item_dst.isEmpty(), true);

        // assignment
        item_dst.set(item_src);

        // verify the correctness of the assignment
        // verify the content of FomSource
        assertEquals( item_dst.getFomSource(), 15);
// verify the content of StatusWind
        assertEquals( item_dst.getStatusWind(), 1);
// verify the content of WindSpeed
        assertEquals( item_dst.getWindSpeed(), 510);
// verify the content of WindDirection
        assertEquals( item_dst.getWindDirection(), 509);
// verify the content of StatusStaticAirTemperature
        assertEquals( item_dst.getStatusStaticAirTemperature(), 1);
// verify the content of StaticAirTemperature
        assertEquals( item_dst.getStaticAirTemperature(), 508);
// verify the content of StatusAverageStaticPressure
        assertEquals( item_dst.getStatusAverageStaticPressure(), 1);
// verify the content of AverageStaticPressure
        assertEquals( item_dst.getAverageStaticPressure(), 2043);
// verify the content of StatusTurbulence
        assertEquals( item_dst.getStatusTurbulence(), 1);
// verify the content of TURBULENCE
        assertEquals( item_dst.getTURBULENCE(), 3);
// verify the content of StatusHumidity
        assertEquals( item_dst.getStatusHumidity(), 1);
// verify the content of HUMIDITY
        assertEquals( item_dst.getHUMIDITY(), 58);
// verify the content of BDS
        assertEquals( item_dst.getBDS(), 249);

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

        final CBDS_44_MeteorologicalRoutineAirReport item_src = new CBDS_44_MeteorologicalRoutineAirReport();
        this.setFRN(10);
        // link the uap to the item
        item_src.setUAPFRN(this, 10);
        // set the item
        item_src.setFomSource(15 );
        item_src.setStatusWind(1 );
        item_src.setWindSpeed(500 );
        item_src.setWindDirection(499 );
        item_src.setStatusStaticAirTemperature(1 );
        item_src.setStaticAirTemperature(498 );
        item_src.setStatusAverageStaticPressure(1 );
        item_src.setAverageStaticPressure(2033 );
        item_src.setStatusTurbulence(1 );
        item_src.setTURBULENCE(3 );
        item_src.setStatusHumidity(1 );
        item_src.setHUMIDITY(48 );
        item_src.setBDS(239 );

        assertEquals(item_src.isEmpty(), false);
        // verify that the UAP has been changed: bit 10 high (10 startingfrom 0)
        assertEquals(m_uap.to_string(), "00000001 00100000");

        // Copy
        CBDS_44_MeteorologicalRoutineAirReport item_dst = new CBDS_44_MeteorologicalRoutineAirReport(item_src);

        // verify the content of FomSource
        assertEquals( item_dst.getFomSource(), 15);
// verify the content of StatusWind
        assertEquals( item_dst.getStatusWind(), 1);
// verify the content of WindSpeed
        assertEquals( item_dst.getWindSpeed(), 500);
// verify the content of WindDirection
        assertEquals( item_dst.getWindDirection(), 499);
// verify the content of StatusStaticAirTemperature
        assertEquals( item_dst.getStatusStaticAirTemperature(), 1);
// verify the content of StaticAirTemperature
        assertEquals( item_dst.getStaticAirTemperature(), 498);
// verify the content of StatusAverageStaticPressure
        assertEquals( item_dst.getStatusAverageStaticPressure(), 1);
// verify the content of AverageStaticPressure
        assertEquals( item_dst.getAverageStaticPressure(), 2033);
// verify the content of StatusTurbulence
        assertEquals( item_dst.getStatusTurbulence(), 1);
// verify the content of TURBULENCE
        assertEquals( item_dst.getTURBULENCE(), 3);
// verify the content of StatusHumidity
        assertEquals( item_dst.getStatusHumidity(), 1);
// verify the content of HUMIDITY
        assertEquals( item_dst.getHUMIDITY(), 48);
// verify the content of BDS
        assertEquals( item_dst.getBDS(), 239);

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
        assertFalse(CBDS_44_MeteorologicalRoutineAirReport.mandatory());
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("unserialize methods II")
    public void unserializeTestII() {
        // TEST 8
        // Verify that the item can be correctly deserialized
        final CBDS_44_MeteorologicalRoutineAirReport item = new CBDS_44_MeteorologicalRoutineAirReport();

        // TEST 8
        byte[] src0 = utils.hexString2ByteArray( "00 00 00 00 00 00 00 00" );
        AtxjArrayInputStream atxjStream0 = new AtxjArrayInputStream( src0 );
        int start_position0 = src0.length;
// unserialize the item
        item.unserialize( atxjStream0 );
// verify that all the input string has been read
        assertEquals( start_position0, atxjStream0.count() );
// verify the content of FomSource
        assertEquals( item.getFomSource(), 0 );
// verify the content of StatusWind
        assertEquals( item.getStatusWind(), 0 );
// verify the content of WindSpeed
        assertEquals( item.getWindSpeed(), 0 );
// verify the content of WindDirection
        assertEquals( item.getWindDirection(), 0 );
// verify the content of StatusStaticAirTemperature
        assertEquals( item.getStatusStaticAirTemperature(), 0 );
// verify the content of StaticAirTemperature
        assertEquals( item.getStaticAirTemperature(), 0 );
// verify the content of StatusAverageStaticPressure
        assertEquals( item.getStatusAverageStaticPressure(), 0 );
// verify the content of AverageStaticPressure
        assertEquals( item.getAverageStaticPressure(), 0 );
// verify the content of StatusTurbulence
        assertEquals( item.getStatusTurbulence(), 0 );
// verify the content of TURBULENCE
        assertEquals( item.getTURBULENCE(), 0 );
// verify the content of StatusHumidity
        assertEquals( item.getStatusHumidity(), 0 );
// verify the content of HUMIDITY
        assertEquals( item.getHUMIDITY(), 0 );
// verify the content of BDS
        assertEquals( item.getBDS(), 0 );

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream0 ), -1 );
// clean up
        item.clear();

        byte[] src1 = utils.hexString2ByteArray( "ff ff ff 7f ff ff ff ff" );
        AtxjArrayInputStream atxjStream1 = new AtxjArrayInputStream( src1 );
        int start_position1 = src1.length;
// unserialize the item
        item.unserialize( atxjStream1 );
// verify that all the input string has been read
        assertEquals( start_position1, atxjStream1.count() );
// verify the content of FomSource
        assertEquals( item.getFomSource(), 15);
// verify the content of StatusWind
        assertEquals( item.getStatusWind(), 1);
// verify the content of WindSpeed
        assertEquals( item.getWindSpeed(), 511);
// verify the content of WindDirection
        assertEquals( item.getWindDirection(), 511);
// verify the content of StatusStaticAirTemperature
        assertEquals( item.getStatusStaticAirTemperature(), 1);
// verify the content of StaticAirTemperature
        assertEquals( item.getStaticAirTemperature(), 511);
// verify the content of StatusAverageStaticPressure
        assertEquals( item.getStatusAverageStaticPressure(), 1);
// verify the content of AverageStaticPressure
        assertEquals( item.getAverageStaticPressure(), 2047);
// verify the content of StatusTurbulence
        assertEquals( item.getStatusTurbulence(), 1);
// verify the content of TURBULENCE
        assertEquals( item.getTURBULENCE(), 3);
// verify the content of StatusHumidity
        assertEquals( item.getStatusHumidity(), 1);
// verify the content of HUMIDITY
        assertEquals( item.getHUMIDITY(), 63);
// verify the content of BDS
        assertEquals( item.getBDS(), 255);

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream1 ), -1 );
// clean up
        item.clear();

    }
}