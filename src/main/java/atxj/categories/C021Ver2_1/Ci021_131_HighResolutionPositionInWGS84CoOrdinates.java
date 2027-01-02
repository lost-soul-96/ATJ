
// TYPE: Fixed

package atxj.categories.C021Ver2_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_131_HighResolutionPositionInWGS84CoOrdinates 'High-Resolution Position in WGS-84 Co-ordinates'
 *  Position in WGS-84 Co-ordinates in high resolution.
 * Note:
Positive longitude indicates East. Positive latitude indicates North.
 */

public class Ci021_131_HighResolutionPositionInWGS84CoOrdinates extends FixedDataItem<Ci021_131_HighResolutionPositionInWGS84CoOrdinates> {

    static final public int SIZE = 8;

    /**
     * @brief class constructor
     *
     */
    public Ci021_131_HighResolutionPositionInWGS84CoOrdinates() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_131_HighResolutionPositionInWGS84CoOrdinates newInstance() {
    // return new Ci021_131_HighResolutionPositionInWGS84CoOrdinates();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_131_HighResolutionPositionInWGS84CoOrdinates(final Ci021_131_HighResolutionPositionInWGS84CoOrdinates other) {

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
    public Ci021_131_HighResolutionPositionInWGS84CoOrdinates set(final Ci021_131_HighResolutionPositionInWGS84CoOrdinates other) {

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

    // String Ci021_131_HighResolutionPositionInWGS84CoOrdinates::to_string( int ident_chars )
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
     * @brief setter for Latitude In WGS.84 in two's complement. Range -90 <= Lat <= 90 deg.
     *
     * @param Lat :Latitude In WGS.84 in two's complement. Range -90 <= Lat <= 90 deg.
     *         LSB: 0.0000001676380634307861328125 deg
     *         Legal value in [-2147483648..2147483647]
     */
    public void setLat( int Lat ) {
        bit.checkUnsignedBitValue( Lat, 32 );
        bit.setUnsigned( m_asterix_data, Lat, 64, 33 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Longitude In WGS.84 in two's complement. Range -180 <= longitude < 180 deg.
     *
     * @param Lon :Longitude In WGS.84 in two's complement. Range -180 <= longitude < 180 deg.
     *         LSB: 0.0000001676380634307861328125 deg
     *         Legal value in [-2147483648..2147483647]
     */
    public void setLon( int Lon ) {
        bit.checkUnsignedBitValue( Lon, 32 );
        bit.setUnsigned( m_asterix_data, Lon, 32, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Latitude In WGS.84 in two's complement. Range -90 <= Lat <= 90 deg.
     *
     * @return Lat :Latitude In WGS.84 in two's complement. Range -90 <= Lat <= 90 deg.
     *         LSB: 0.0000001676380634307861328125 deg
     *         Legal value in [-2147483648..2147483647]
     */
    public int getLat() {
        return ( int )bit.getSigned( m_asterix_data, 64, 33 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Longitude In WGS.84 in two's complement. Range -180 <= longitude < 180 deg.
     *
     * @return Lon :Longitude In WGS.84 in two's complement. Range -180 <= longitude < 180 deg.
     *         LSB: 0.0000001676380634307861328125 deg
     *         Legal value in [-2147483648..2147483647]
     */
    public int getLon() {
        return ( int )bit.getSigned( m_asterix_data, 32, 1 );
    }

}
