
// TYPE: Fixed

package atxj.categories.C021Ver2_6;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_146_SelectedAltitude 'Selected Altitude'
 *  The Selected Altitude as provided by the avionics and corresponding either to the MCP/FCU Selected Altitude (the ATC cleared altitude entered by the flight crew into the avionics) or to the FMS Selected Altitude.
 * Note:
1. The Selected Altitude provided in this field is not necessarily the 'Target Altitude' as defined by ICAO.
2. The value of 'Source' (bits 15/14) indicating 'unknown' or 'Aircraft Altitude' is kept for backward compatibility as these indications are not provided by 'version 2' systems as defined by data item I021/210, bits 6/4.
3. Vertical mode indications supporting the determination of the nature of the Selected Altitude are provided in the Reserved Expansion Field in the subfield NAV.
 */

public class Ci021_146_SelectedAltitude extends FixedDataItem<Ci021_146_SelectedAltitude> {

    static final public int SIZE = 2;

    /**
     * @brief class constructor
     *
     */
    public Ci021_146_SelectedAltitude() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_146_SelectedAltitude newInstance() {
    // return new Ci021_146_SelectedAltitude();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_146_SelectedAltitude(final Ci021_146_SelectedAltitude other) {

        super(SIZE);
        System.arraycopy(other.m_asterix_data, 0, m_asterix_data, 0, other.m_asterix_data.length);

        m_empty = other.m_empty;
        m_parent = null;
        m_frn = 0xff;
    }

    /**
     * @brief assignment operator
     *
     */
    public Ci021_146_SelectedAltitude set(final Ci021_146_SelectedAltitude other) {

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
     * @brief checks if this data items is mandatory
     *
     * @return
     *         true mandatory
     *
     */
    public static boolean mandatory() {
        return false;
    }

    // String Ci021_146_SelectedAltitude::to_string( int ident_chars )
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
     * @brief setter for Source Availability
     *
     * @param SAS :Source Availability
     *     0   No source information provided
     *     1   Source Information provided
     *         Legal value in [0..1]
     */
    public void setSAS( int SAS ) {
        bit.checkUnsignedBitValue( SAS, 1 );
        bit.setUnsigned( m_asterix_data, SAS, 16, 16 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Source
     *
     * @param Source :Source
     *     0   Unknown
     *     1   Aircraft Altitude (Holding Altitude)
     *     2   MCP/FCU Selected Altitude
     *     3   FMS Selected Altitude
     *         Legal value in [0..3]
     */
    public void setSource( int Source ) {
        bit.checkUnsignedBitValue( Source, 2 );
        bit.setUnsigned( m_asterix_data, Source, 15, 14 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Altitude
     *
     * @param Alt :Altitude
     *         LSB: 25 ft
     *         Legal value in [-4096..4095]
     */
    public void setAlt( int Alt ) {
        bit.checkUnsignedBitValue( Alt, 13 );
        bit.setUnsigned( m_asterix_data, Alt, 13, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Source Availability
     *
     * @return SAS :Source Availability
     *     0   No source information provided
     *     1   Source Information provided
     *         Legal value in [0..1]
     */
    public int getSAS() {
        return ( int )bit.getUnsigned( m_asterix_data, 16, 16 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Source
     *
     * @return Source :Source
     *     0   Unknown
     *     1   Aircraft Altitude (Holding Altitude)
     *     2   MCP/FCU Selected Altitude
     *     3   FMS Selected Altitude
     *         Legal value in [0..3]
     */
    public int getSource() {
        return ( int )bit.getUnsigned( m_asterix_data, 15, 14 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Altitude
     *
     * @return Alt :Altitude
     *         LSB: 25 ft
     *         Legal value in [-4096..4095]
     */
    public int getAlt() {
        return ( int )bit.getSigned( m_asterix_data, 13, 1 );
    }

}
