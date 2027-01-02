
// TYPE: Fixed

package atxj.categories.C021Ver2_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_130_PositionInWGS84CoOrdinates 'Position in WGS-84 Co-ordinates'
 *  Position in WGS-84 Co-ordinates.
 * Note:
Positive longitude indicates East. Positive latitude indicates North.
 */

public class Ci021_130_PositionInWGS84CoOrdinates extends FixedDataItem<Ci021_130_PositionInWGS84CoOrdinates> {

    static final public int SIZE = 6;

    /**
     * @brief class constructor
     *
     */
    public Ci021_130_PositionInWGS84CoOrdinates() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_130_PositionInWGS84CoOrdinates newInstance() {
    // return new Ci021_130_PositionInWGS84CoOrdinates();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_130_PositionInWGS84CoOrdinates(final Ci021_130_PositionInWGS84CoOrdinates other) {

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
    public Ci021_130_PositionInWGS84CoOrdinates set(final Ci021_130_PositionInWGS84CoOrdinates other) {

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

    // String Ci021_130_PositionInWGS84CoOrdinates::to_string( int ident_chars )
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
     * @brief setter for Latitude in WGS.84 in two's complement. Range -90 <= Lat <= 90 deg.
     *
     * @param Lat :Latitude in WGS.84 in two's complement. Range -90 <= Lat <= 90 deg.
     *         LSB: 0.000021457672119140625 deg
     *         Legal value in [-8388608..8388607]
     */
    public void setLat( int Lat ) {
        bit.checkUnsignedBitValue( Lat, 24 );
        bit.setUnsigned( m_asterix_data, Lat, 48, 25 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Longitude in WGS.84 in two's complement. Range -180 <= longitude < 180 deg.
     *
     * @param Lon :Longitude in WGS.84 in two's complement. Range -180 <= longitude < 180 deg.
     *         LSB: 0.000021457672119140625 deg
     *         Legal value in [-8388608..8388607]
     */
    public void setLon( int Lon ) {
        bit.checkUnsignedBitValue( Lon, 24 );
        bit.setUnsigned( m_asterix_data, Lon, 24, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Latitude in WGS.84 in two's complement. Range -90 <= Lat <= 90 deg.
     *
     * @return Lat :Latitude in WGS.84 in two's complement. Range -90 <= Lat <= 90 deg.
     *         LSB: 0.000021457672119140625 deg
     *         Legal value in [-8388608..8388607]
     */
    public int getLat() {
        return ( int )bit.getSigned( m_asterix_data, 48, 25 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Longitude in WGS.84 in two's complement. Range -180 <= longitude < 180 deg.
     *
     * @return Lon :Longitude in WGS.84 in two's complement. Range -180 <= longitude < 180 deg.
     *         LSB: 0.000021457672119140625 deg
     *         Legal value in [-8388608..8388607]
     */
    public int getLon() {
        return ( int )bit.getSigned( m_asterix_data, 24, 1 );
    }

}
