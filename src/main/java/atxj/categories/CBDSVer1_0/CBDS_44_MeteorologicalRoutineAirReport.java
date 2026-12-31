
// TYPE: Fixed

package atxj.categories.CBDSVer1_0;

import java.util.Arrays;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.utils.bit;

/**
 * @brief Class CBDS_44_MeteorologicalRoutineAirReport 'Meteorological routine air report'
 *  To allow meteorological data to be collected by ground system
 * Note:

 */

public class CBDS_44_MeteorologicalRoutineAirReport implements UapBasedChild<CBDS_44_MeteorologicalRoutineAirReport> {

    static final private int SIZE = 8;

    protected byte[] m_asterix_data = new byte[SIZE];

    protected UapBasedParent m_parent = null;
    protected int m_frn = 0xff;
    protected boolean m_empty = true;

    private void setEmpty() {
        if (m_parent != null)
            m_parent.resetFRN(m_frn);
        m_empty = true;
    }

    private void setFull() {
        if (m_parent != null)
            m_parent.setFRN(m_frn);
        m_empty = false;
    }

    /**
     * @brief class constructor
     *
     */
    public CBDS_44_MeteorologicalRoutineAirReport() {
    }

    /**
     * @brief copy constructor
     *
     */
    public CBDS_44_MeteorologicalRoutineAirReport(final CBDS_44_MeteorologicalRoutineAirReport other) {

        m_asterix_data = new byte[SIZE];
        System.arraycopy(other.m_asterix_data, 0, m_asterix_data, 0, other.m_asterix_data.length);

        m_empty = other.m_empty;
        m_parent = null;
        m_frn = 0xff;
    }

    /**
     * @brief assignment operator
     *
     */
    public CBDS_44_MeteorologicalRoutineAirReport set(final CBDS_44_MeteorologicalRoutineAirReport other) {

        if (this == other)
            return this;

        System.arraycopy(other.m_asterix_data, 0, m_asterix_data, 0, other.m_asterix_data.length);

        if (other.isEmpty())
            setEmpty(); // clear the parent fspec
        else
            setFull(); // set the parent fspec

        return this;
    }

    /**
     * @brief write the class data into an output string
     *
     * @param output_stream:     string where the object shall written to
     *
     * @return
     *         0 ok
     *         -1 max_length reached writing the output string
     */
    public int serialize( AtxjArrayOutputStream output_stream) {

        if (isEmpty())
            return 0; // no data available

        int marked_position = output_stream.count();

        // Write into the output_stream, if there is enough space
        if (output_stream.write(m_asterix_data, 0, m_asterix_data.length) < 0) {
            // no space left ==> rollback
            output_stream.rollback(marked_position);
            return -1;
        } else {
            // item copied
            return m_asterix_data.length;
        }
    }

    public boolean isUAPSetOrEmpty(int frn) {
        if (m_parent == null)
            return true;
        else
            return m_parent.isUAPSet(frn);
    }

    /**
     * @brief read the class data from an input string
     *
     * @param input_stream:     string containing the input data
     *
     * @return
     *         >=0        : number of bytes red from the input stream
     *         -1 Overflow: reached the end of input string
     */
    public int unserialize(AtxjArrayInputStream input_stream) {

        if (!isUAPSetOrEmpty(m_frn))
            return 0;

        clear();

        int marked_position = input_stream.count();
        int res = input_stream.read(m_asterix_data, 0, m_asterix_data.length);

        if (res < m_asterix_data.length) {
            // no space left ==> rollback
            input_stream.rollback(marked_position);
            return -1;
        } else {
            setFull();
            return m_asterix_data.length;
        }
    }

    /**
     * @brief clear the data of the object
     *
     */
    public void clear() {

        // m_asterix_data = new byte[SIZE];
        Arrays.fill(m_asterix_data, (byte) 0);
        setEmpty();
    }

    /**
     * @brief checks if the item is empty (no data written)
     *
     * @return
     *         true  empty item (never written)
     *         false data item contains data
     */
    public boolean isEmpty() {
        return m_empty;
    }

    /**
     * @brief checks if this data items is mandatory
     *
     * @return
     *         true mandatory
     *
     */
    public static boolean mandatory() {
        return false;
    }

    /**
     * @brief set the parent and the frn (Field Reference Number)
     *        of this data item into the UAP of the parent object
     *
     * @param parent object that has a UAP
     * @param frn    index inside the UAP of the parent
     */
    @Override
    public void setUAPFRN(UapBasedParent parent, int frn) {
        m_parent = parent;
        m_frn = frn;
    }

    // String CBDS_44_MeteorologicalRoutineAirReport::to_string( int ident_chars )
    // {
    // String to_be_written;
    // String identation(ident_chars * 3, ' ');
    //
    // // CLASS_PRINTER
    // return to_be_written;
    // }

    //////////////////////////////
    // ASTERIX Methods
    //////////////////////////////

    //////////////////////////////////////////////////////////////

    /**
     * @brief setter for Figure of Merit
     *
     * @param FomSource :Figure of Merit
     *     0   Invalid
     *     1   INS
     *     2   GNSS
     *     3   DME/DME
     *     4   VOR/DME
     *     5   Reserved
     *     6   Reserved
     *     7   Reserved
     *     8   Reserved
     *     9   Reserved
     *     10   Reserved
     *     11   Reserved
     *     12   Reserved
     *     13   Reserved
     *     14   Reserved
     *     15   Reserved
     *         Legal value in [0..15]
     */
    public void setFomSource( int FomSource ) {
        bit.checkUnsignedBitValue( FomSource, 4 );
        bit.setUnsigned( m_asterix_data, FomSource, 64, 61 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Status Wind speed and Direction
     *
     * @param StatusWind :Status Wind speed and Direction
     *     0   Invalid
     *     1   Valid
     *         Legal value in [0..1]
     */
    public void setStatusWind( int StatusWind ) {
        bit.checkUnsignedBitValue( StatusWind, 1 );
        bit.setUnsigned( m_asterix_data, StatusWind, 60, 60 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Wind speed
     *
     * @param WindSpeed :Wind speed
     *         LSB: 1 kt
     *         Legal value in [0..511]
     */
    public void setWindSpeed( int WindSpeed ) {
        bit.checkUnsignedBitValue( WindSpeed, 9 );
        bit.setUnsigned( m_asterix_data, WindSpeed, 59, 51 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Wind direction (True)
     *
     * @param WindDirection :Wind direction (True)
     *         LSB: 0.703125 deg
     *         Legal value in [0..511]
     */
    public void setWindDirection( int WindDirection ) {
        bit.checkUnsignedBitValue( WindDirection, 9 );
        bit.setUnsigned( m_asterix_data, WindDirection, 50, 42 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Status Static Air Temperature
     *
     * @param StatusStaticAirTemperature :Status Static Air Temperature
     *     0   Invalid
     *     1   Valid
     *         Legal value in [0..1]
     */
    public void setStatusStaticAirTemperature( int StatusStaticAirTemperature ) {
        bit.checkUnsignedBitValue( StatusStaticAirTemperature, 1 );
        bit.setUnsigned( m_asterix_data, StatusStaticAirTemperature, 41, 41 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Static Air Temperature
     *
     * @param StaticAirTemperature :Static Air Temperature
     *         LSB: 0.25 deg_C
     *         Legal value in [-512..511]
     */
    public void setStaticAirTemperature( int StaticAirTemperature ) {
        bit.checkUnsignedBitValue( StaticAirTemperature, 10 );
        bit.setUnsigned( m_asterix_data, StaticAirTemperature, 40, 31 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Status Average Static Pressure
     *
     * @param StatusAverageStaticPressure :Status Average Static Pressure
     *     0   Invalid
     *     1   Valid
     *         Legal value in [0..1]
     */
    public void setStatusAverageStaticPressure( int StatusAverageStaticPressure ) {
        bit.checkUnsignedBitValue( StatusAverageStaticPressure, 1 );
        bit.setUnsigned( m_asterix_data, StatusAverageStaticPressure, 30, 30 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Status Average Static Pressure
     *
     * @param AverageStaticPressure :Status Average Static Pressure
     *         LSB: 1 hPa
     *         Legal value in [0..2047]
     */
    public void setAverageStaticPressure( int AverageStaticPressure ) {
        bit.checkUnsignedBitValue( AverageStaticPressure, 11 );
        bit.setUnsigned( m_asterix_data, AverageStaticPressure, 29, 19 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Status Turbulence
     *
     * @param StatusTurbulence :Status Turbulence
     *     0   Invalid
     *     1   Valid
     *         Legal value in [0..1]
     */
    public void setStatusTurbulence( int StatusTurbulence ) {
        bit.checkUnsignedBitValue( StatusTurbulence, 1 );
        bit.setUnsigned( m_asterix_data, StatusTurbulence, 18, 18 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Turbulence
     *
     * @param TURBULENCE :Turbulence
     *     0   NIL
     *     1   Light
     *     2   Moderate
     *     3   Severe
     *         Legal value in [0..3]
     */
    public void setTURBULENCE( int TURBULENCE ) {
        bit.checkUnsignedBitValue( TURBULENCE, 2 );
        bit.setUnsigned( m_asterix_data, TURBULENCE, 17, 16 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Status Humidity
     *
     * @param StatusHumidity :Status Humidity
     *     0   Invalid
     *     1   Valid
     *         Legal value in [0..1]
     */
    public void setStatusHumidity( int StatusHumidity ) {
        bit.checkUnsignedBitValue( StatusHumidity, 1 );
        bit.setUnsigned( m_asterix_data, StatusHumidity, 15, 15 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Humidity
     *
     * @param HUMIDITY :Humidity
     *         LSB: 1.5625 %
     *         Legal value in [0..63]
     */
    public void setHUMIDITY( int HUMIDITY ) {
        bit.checkUnsignedBitValue( HUMIDITY, 6 );
        bit.setUnsigned( m_asterix_data, HUMIDITY, 14, 9 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for BDS register
     *
     * @param BDS :BDS register
     *         Legal value in [0..255]
     */
    public void setBDS( int BDS ) {
        bit.checkUnsignedBitValue( BDS, 8 );
        bit.setUnsigned( m_asterix_data, BDS, 8, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Figure of Merit
     *
     * @return FomSource :Figure of Merit
     *     0   Invalid
     *     1   INS
     *     2   GNSS
     *     3   DME/DME
     *     4   VOR/DME
     *     5   Reserved
     *     6   Reserved
     *     7   Reserved
     *     8   Reserved
     *     9   Reserved
     *     10   Reserved
     *     11   Reserved
     *     12   Reserved
     *     13   Reserved
     *     14   Reserved
     *     15   Reserved
     *         Legal value in [0..15]
     */
    public int getFomSource() {
        return ( int )bit.getUnsigned( m_asterix_data, 64, 61 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Status Wind speed and Direction
     *
     * @return StatusWind :Status Wind speed and Direction
     *     0   Invalid
     *     1   Valid
     *         Legal value in [0..1]
     */
    public int getStatusWind() {
        return ( int )bit.getUnsigned( m_asterix_data, 60, 60 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Wind speed
     *
     * @return WindSpeed :Wind speed
     *         LSB: 1 kt
     *         Legal value in [0..511]
     */
    public int getWindSpeed() {
        return ( int )bit.getUnsigned( m_asterix_data, 59, 51 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Wind direction (True)
     *
     * @return WindDirection :Wind direction (True)
     *         LSB: 0.703125 deg
     *         Legal value in [0..511]
     */
    public int getWindDirection() {
        return ( int )bit.getUnsigned( m_asterix_data, 50, 42 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Status Static Air Temperature
     *
     * @return StatusStaticAirTemperature :Status Static Air Temperature
     *     0   Invalid
     *     1   Valid
     *         Legal value in [0..1]
     */
    public int getStatusStaticAirTemperature() {
        return ( int )bit.getUnsigned( m_asterix_data, 41, 41 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Static Air Temperature
     *
     * @return StaticAirTemperature :Static Air Temperature
     *         LSB: 0.25 deg_C
     *         Legal value in [-512..511]
     */
    public int getStaticAirTemperature() {
        return ( int )bit.getSigned( m_asterix_data, 40, 31 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Status Average Static Pressure
     *
     * @return StatusAverageStaticPressure :Status Average Static Pressure
     *     0   Invalid
     *     1   Valid
     *         Legal value in [0..1]
     */
    public int getStatusAverageStaticPressure() {
        return ( int )bit.getUnsigned( m_asterix_data, 30, 30 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Status Average Static Pressure
     *
     * @return AverageStaticPressure :Status Average Static Pressure
     *         LSB: 1 hPa
     *         Legal value in [0..2047]
     */
    public int getAverageStaticPressure() {
        return ( int )bit.getUnsigned( m_asterix_data, 29, 19 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Status Turbulence
     *
     * @return StatusTurbulence :Status Turbulence
     *     0   Invalid
     *     1   Valid
     *         Legal value in [0..1]
     */
    public int getStatusTurbulence() {
        return ( int )bit.getUnsigned( m_asterix_data, 18, 18 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Turbulence
     *
     * @return TURBULENCE :Turbulence
     *     0   NIL
     *     1   Light
     *     2   Moderate
     *     3   Severe
     *         Legal value in [0..3]
     */
    public int getTURBULENCE() {
        return ( int )bit.getUnsigned( m_asterix_data, 17, 16 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Status Humidity
     *
     * @return StatusHumidity :Status Humidity
     *     0   Invalid
     *     1   Valid
     *         Legal value in [0..1]
     */
    public int getStatusHumidity() {
        return ( int )bit.getUnsigned( m_asterix_data, 15, 15 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Humidity
     *
     * @return HUMIDITY :Humidity
     *         LSB: 1.5625 %
     *         Legal value in [0..63]
     */
    public int getHUMIDITY() {
        return ( int )bit.getUnsigned( m_asterix_data, 14, 9 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for BDS register
     *
     * @return BDS :BDS register
     *         Legal value in [0..255]
     */
    public int getBDS() {
        return ( int )bit.getUnsigned( m_asterix_data, 8, 1 );
    }

}
