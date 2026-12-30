
// TYPE: Fixed

package atxj.categories.CBDSVer1_0;

import java.util.Arrays;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.utils.bit;

/**
 * @brief Class CBDS_45_MeteorologicalHazardReport 'Meteorological hazard report'
 *  To provide reports on the severity of meteorological hazards, in particular for low flight.
 * Note:

 */

public class CBDS_45_MeteorologicalHazardReport implements UapBasedChild<CBDS_45_MeteorologicalHazardReport> {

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
    public CBDS_45_MeteorologicalHazardReport() {
    }

    /**
     * @brief copy constructor
     *
     */
    public CBDS_45_MeteorologicalHazardReport(final CBDS_45_MeteorologicalHazardReport other) {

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
    public CBDS_45_MeteorologicalHazardReport set(final CBDS_45_MeteorologicalHazardReport other) {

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

    // String CBDS_45_MeteorologicalHazardReport::to_string( int ident_chars )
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
     * @brief setter for Status Turbulence
     *
     * @param STATUS_TURBULENCE :Status Turbulence
     *     0   Invalid
     *     1   Valid
     *         Legal value in [0..1]
     */
    public void setSTATUS_TURBULENCE( int STATUS_TURBULENCE ) {
        bit.checkUnsignedBitValue( STATUS_TURBULENCE, 1 );
        bit.setUnsigned( m_asterix_data, STATUS_TURBULENCE, 64, 64 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Turbulence
     *
     * @param TURBULENCE :Turbulence
     *     0   NIL
     *     1   LIGHT
     *     2   MODERATE
     *     3   SEVERE
     *         Legal value in [0..3]
     */
    public void setTURBULENCE( int TURBULENCE ) {
        bit.checkUnsignedBitValue( TURBULENCE, 2 );
        bit.setUnsigned( m_asterix_data, TURBULENCE, 63, 62 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Status Wind Shear
     *
     * @param STATUS_WIND_SHEAR :Status Wind Shear
     *     0   Invalid
     *     1   Valid
     *         Legal value in [0..1]
     */
    public void setSTATUS_WIND_SHEAR( int STATUS_WIND_SHEAR ) {
        bit.checkUnsignedBitValue( STATUS_WIND_SHEAR, 1 );
        bit.setUnsigned( m_asterix_data, STATUS_WIND_SHEAR, 61, 61 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Wind Shear
     *
     * @param WIND_SHEAR :Wind Shear
     *     0   NIL
     *     1   LIGHT
     *     2   MODERATE
     *     3   SEVERE
     *         Legal value in [0..3]
     */
    public void setWIND_SHEAR( int WIND_SHEAR ) {
        bit.checkUnsignedBitValue( WIND_SHEAR, 2 );
        bit.setUnsigned( m_asterix_data, WIND_SHEAR, 60, 59 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Status Microburst
     *
     * @param STATUS_MICROBURST :Status Microburst
     *     0   Invalid
     *     1   Valid
     *         Legal value in [0..1]
     */
    public void setSTATUS_MICROBURST( int STATUS_MICROBURST ) {
        bit.checkUnsignedBitValue( STATUS_MICROBURST, 1 );
        bit.setUnsigned( m_asterix_data, STATUS_MICROBURST, 58, 58 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Microburst
     *
     * @param MICROBURST :Microburst
     *     0   NIL
     *     1   LIGHT
     *     2   MODERATE
     *     3   SEVERE
     *         Legal value in [0..3]
     */
    public void setMICROBURST( int MICROBURST ) {
        bit.checkUnsignedBitValue( MICROBURST, 2 );
        bit.setUnsigned( m_asterix_data, MICROBURST, 57, 56 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Status Icing
     *
     * @param STATUS_ICING :Status Icing
     *     0   Invalid
     *     1   Valid
     *         Legal value in [0..1]
     */
    public void setSTATUS_ICING( int STATUS_ICING ) {
        bit.checkUnsignedBitValue( STATUS_ICING, 1 );
        bit.setUnsigned( m_asterix_data, STATUS_ICING, 55, 55 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Icing
     *
     * @param ICING :Icing
     *     0   NIL
     *     1   LIGHT
     *     2   MODERATE
     *     3   SEVERE
     *         Legal value in [0..3]
     */
    public void setICING( int ICING ) {
        bit.checkUnsignedBitValue( ICING, 2 );
        bit.setUnsigned( m_asterix_data, ICING, 54, 53 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Status Wake Vortex
     *
     * @param STATUS_WAKE_VORTEX :Status Wake Vortex
     *     0   Invalid
     *     1   Valid
     *         Legal value in [0..1]
     */
    public void setSTATUS_WAKE_VORTEX( int STATUS_WAKE_VORTEX ) {
        bit.checkUnsignedBitValue( STATUS_WAKE_VORTEX, 1 );
        bit.setUnsigned( m_asterix_data, STATUS_WAKE_VORTEX, 52, 52 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Wake Vortex
     *
     * @param WAKE_VORTEX :Wake Vortex
     *     0   NIL
     *     1   LIGHT
     *     2   MODERATE
     *     3   SEVERE
     *         Legal value in [0..3]
     */
    public void setWAKE_VORTEX( int WAKE_VORTEX ) {
        bit.checkUnsignedBitValue( WAKE_VORTEX, 2 );
        bit.setUnsigned( m_asterix_data, WAKE_VORTEX, 51, 50 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Status Static Air Temperature
     *
     * @param STATUS_STATIC_AIR_TEMPERATURE :Status Static Air Temperature
     *     0   Invalid
     *     1   Valid
     *         Legal value in [0..1]
     */
    public void setSTATUS_STATIC_AIR_TEMPERATURE( int STATUS_STATIC_AIR_TEMPERATURE ) {
        bit.checkUnsignedBitValue( STATUS_STATIC_AIR_TEMPERATURE, 1 );
        bit.setUnsigned( m_asterix_data, STATUS_STATIC_AIR_TEMPERATURE, 49, 49 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Static Air Temperature
     *
     * @param STATIC_AIR_TEMPERATURE :Static Air Temperature
     *         LSB: 0.25 deg_C
     *         Legal value in [-512..511]
     */
    public void setSTATIC_AIR_TEMPERATURE( int STATIC_AIR_TEMPERATURE ) {
        bit.checkUnsignedBitValue( STATIC_AIR_TEMPERATURE, 10 );
        bit.setUnsigned( m_asterix_data, STATIC_AIR_TEMPERATURE, 48, 39 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Status Average Static Pressure
     *
     * @param STATUS_AVERAGE_STATIC_PRESSURE :Status Average Static Pressure
     *     0   Invalid
     *     1   Valid
     *         Legal value in [0..1]
     */
    public void setSTATUS_AVERAGE_STATIC_PRESSURE( int STATUS_AVERAGE_STATIC_PRESSURE ) {
        bit.checkUnsignedBitValue( STATUS_AVERAGE_STATIC_PRESSURE, 1 );
        bit.setUnsigned( m_asterix_data, STATUS_AVERAGE_STATIC_PRESSURE, 38, 38 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Status Average Static Pressure
     *
     * @param AVERAGE_STATIC_PRESSURE :Status Average Static Pressure
     *         LSB: 1 hPa
     *         Legal value in [0..2047]
     */
    public void setAVERAGE_STATIC_PRESSURE( int AVERAGE_STATIC_PRESSURE ) {
        bit.checkUnsignedBitValue( AVERAGE_STATIC_PRESSURE, 11 );
        bit.setUnsigned( m_asterix_data, AVERAGE_STATIC_PRESSURE, 37, 27 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Status Radio Height
     *
     * @param STATUS_RADIO_HEIGHT :Status Radio Height
     *     0   Invalid
     *     1   Valid
     *         Legal value in [0..1]
     */
    public void setSTATUS_RADIO_HEIGHT( int STATUS_RADIO_HEIGHT ) {
        bit.checkUnsignedBitValue( STATUS_RADIO_HEIGHT, 1 );
        bit.setUnsigned( m_asterix_data, STATUS_RADIO_HEIGHT, 26, 26 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Radio Height
     *
     * @param RADIO_HEIGHT :Radio Height
     *         LSB: 16 ft
     *         Legal value in [0..4095]
     */
    public void setRADIO_HEIGHT( int RADIO_HEIGHT ) {
        bit.checkUnsignedBitValue( RADIO_HEIGHT, 12 );
        bit.setUnsigned( m_asterix_data, RADIO_HEIGHT, 25, 14 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Reserved
     *
     * @param RESERVED :Reserved
     *         Legal value in [0..31]
     */
    public void setRESERVED( int RESERVED ) {
        bit.checkUnsignedBitValue( RESERVED, 5 );
        bit.setUnsigned( m_asterix_data, RESERVED, 13, 9 );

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
     * @brief getter for Status Turbulence
     *
     * @return STATUS_TURBULENCE :Status Turbulence
     *     0   Invalid
     *     1   Valid
     *         Legal value in [0..1]
     */
    public int getSTATUS_TURBULENCE() {
        return ( int )bit.getUnsigned( m_asterix_data, 64, 64 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Turbulence
     *
     * @return TURBULENCE :Turbulence
     *     0   NIL
     *     1   LIGHT
     *     2   MODERATE
     *     3   SEVERE
     *         Legal value in [0..3]
     */
    public int getTURBULENCE() {
        return ( int )bit.getUnsigned( m_asterix_data, 63, 62 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Status Wind Shear
     *
     * @return STATUS_WIND_SHEAR :Status Wind Shear
     *     0   Invalid
     *     1   Valid
     *         Legal value in [0..1]
     */
    public int getSTATUS_WIND_SHEAR() {
        return ( int )bit.getUnsigned( m_asterix_data, 61, 61 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Wind Shear
     *
     * @return WIND_SHEAR :Wind Shear
     *     0   NIL
     *     1   LIGHT
     *     2   MODERATE
     *     3   SEVERE
     *         Legal value in [0..3]
     */
    public int getWIND_SHEAR() {
        return ( int )bit.getUnsigned( m_asterix_data, 60, 59 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Status Microburst
     *
     * @return STATUS_MICROBURST :Status Microburst
     *     0   Invalid
     *     1   Valid
     *         Legal value in [0..1]
     */
    public int getSTATUS_MICROBURST() {
        return ( int )bit.getUnsigned( m_asterix_data, 58, 58 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Microburst
     *
     * @return MICROBURST :Microburst
     *     0   NIL
     *     1   LIGHT
     *     2   MODERATE
     *     3   SEVERE
     *         Legal value in [0..3]
     */
    public int getMICROBURST() {
        return ( int )bit.getUnsigned( m_asterix_data, 57, 56 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Status Icing
     *
     * @return STATUS_ICING :Status Icing
     *     0   Invalid
     *     1   Valid
     *         Legal value in [0..1]
     */
    public int getSTATUS_ICING() {
        return ( int )bit.getUnsigned( m_asterix_data, 55, 55 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Icing
     *
     * @return ICING :Icing
     *     0   NIL
     *     1   LIGHT
     *     2   MODERATE
     *     3   SEVERE
     *         Legal value in [0..3]
     */
    public int getICING() {
        return ( int )bit.getUnsigned( m_asterix_data, 54, 53 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Status Wake Vortex
     *
     * @return STATUS_WAKE_VORTEX :Status Wake Vortex
     *     0   Invalid
     *     1   Valid
     *         Legal value in [0..1]
     */
    public int getSTATUS_WAKE_VORTEX() {
        return ( int )bit.getUnsigned( m_asterix_data, 52, 52 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Wake Vortex
     *
     * @return WAKE_VORTEX :Wake Vortex
     *     0   NIL
     *     1   LIGHT
     *     2   MODERATE
     *     3   SEVERE
     *         Legal value in [0..3]
     */
    public int getWAKE_VORTEX() {
        return ( int )bit.getUnsigned( m_asterix_data, 51, 50 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Status Static Air Temperature
     *
     * @return STATUS_STATIC_AIR_TEMPERATURE :Status Static Air Temperature
     *     0   Invalid
     *     1   Valid
     *         Legal value in [0..1]
     */
    public int getSTATUS_STATIC_AIR_TEMPERATURE() {
        return ( int )bit.getUnsigned( m_asterix_data, 49, 49 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Static Air Temperature
     *
     * @return STATIC_AIR_TEMPERATURE :Static Air Temperature
     *         LSB: 0.25 deg_C
     *         Legal value in [-512..511]
     */
    public int getSTATIC_AIR_TEMPERATURE() {
        return ( int )bit.getSigned( m_asterix_data, 48, 39 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Status Average Static Pressure
     *
     * @return STATUS_AVERAGE_STATIC_PRESSURE :Status Average Static Pressure
     *     0   Invalid
     *     1   Valid
     *         Legal value in [0..1]
     */
    public int getSTATUS_AVERAGE_STATIC_PRESSURE() {
        return ( int )bit.getUnsigned( m_asterix_data, 38, 38 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Status Average Static Pressure
     *
     * @return AVERAGE_STATIC_PRESSURE :Status Average Static Pressure
     *         LSB: 1 hPa
     *         Legal value in [0..2047]
     */
    public int getAVERAGE_STATIC_PRESSURE() {
        return ( int )bit.getUnsigned( m_asterix_data, 37, 27 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Status Radio Height
     *
     * @return STATUS_RADIO_HEIGHT :Status Radio Height
     *     0   Invalid
     *     1   Valid
     *         Legal value in [0..1]
     */
    public int getSTATUS_RADIO_HEIGHT() {
        return ( int )bit.getUnsigned( m_asterix_data, 26, 26 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Radio Height
     *
     * @return RADIO_HEIGHT :Radio Height
     *         LSB: 16 ft
     *         Legal value in [0..4095]
     */
    public int getRADIO_HEIGHT() {
        return ( int )bit.getUnsigned( m_asterix_data, 25, 14 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Reserved
     *
     * @return RESERVED :Reserved
     *         Legal value in [0..31]
     */
    public int getRESERVED() {
        return ( int )bit.getUnsigned( m_asterix_data, 13, 9 );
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
