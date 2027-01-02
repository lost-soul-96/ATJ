
// TYPE: Fixed

package atxj.categories.C021Ver2_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_148_FinalStateSelectedAltitude 'Final State Selected Altitude'
 *  The vertical intent value that corresponds with the ATC cleared altitude, as derived from the Altitude Control Panel (MCP/FCU).
 * Note:
This item is kept for backward compatibility but shall not be used for 'version 2' ADS-B systems (as defined by data item I021/210, bits 6/4) for which item 146 will be used to forward the MCP/FCU or the FMS selected altitude information. For 'version 2' ADS-B systems, the vertical mode indications will be provided through the Reserved Expansion Field in the subfield NAV .
 */

public class Ci021_148_FinalStateSelectedAltitude extends FixedDataItem<Ci021_148_FinalStateSelectedAltitude> {

    static final public int SIZE = 2;

    /**
     * @brief class constructor
     *
     */
    public Ci021_148_FinalStateSelectedAltitude() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_148_FinalStateSelectedAltitude newInstance() {
    // return new Ci021_148_FinalStateSelectedAltitude();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_148_FinalStateSelectedAltitude(final Ci021_148_FinalStateSelectedAltitude other) {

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
    public Ci021_148_FinalStateSelectedAltitude set(final Ci021_148_FinalStateSelectedAltitude other) {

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

    // String Ci021_148_FinalStateSelectedAltitude::to_string( int ident_chars )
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
     * @brief setter for Manage Vertical Mode
     *
     * @param MV :Manage Vertical Mode
     *     0   Not active or unknown
     *     1   Active
     *         Legal value in [0..1]
     */
    public void setMV( int MV ) {
        bit.checkUnsignedBitValue( MV, 1 );
        bit.setUnsigned( m_asterix_data, MV, 16, 16 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Altitude Hold Mode
     *
     * @param AH :Altitude Hold Mode
     *     0   Not active or unknown
     *     1   Active
     *         Legal value in [0..1]
     */
    public void setAH( int AH ) {
        bit.checkUnsignedBitValue( AH, 1 );
        bit.setUnsigned( m_asterix_data, AH, 15, 15 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Approach Mode
     *
     * @param AM :Approach Mode
     *     0   Not active or unknown
     *     1   Active
     *         Legal value in [0..1]
     */
    public void setAM( int AM ) {
        bit.checkUnsignedBitValue( AM, 1 );
        bit.setUnsigned( m_asterix_data, AM, 14, 14 );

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
     * @brief getter for Manage Vertical Mode
     *
     * @return MV :Manage Vertical Mode
     *     0   Not active or unknown
     *     1   Active
     *         Legal value in [0..1]
     */
    public int getMV() {
        return ( int )bit.getUnsigned( m_asterix_data, 16, 16 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Altitude Hold Mode
     *
     * @return AH :Altitude Hold Mode
     *     0   Not active or unknown
     *     1   Active
     *         Legal value in [0..1]
     */
    public int getAH() {
        return ( int )bit.getUnsigned( m_asterix_data, 15, 15 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Approach Mode
     *
     * @return AM :Approach Mode
     *     0   Not active or unknown
     *     1   Active
     *         Legal value in [0..1]
     */
    public int getAM() {
        return ( int )bit.getUnsigned( m_asterix_data, 14, 14 );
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
