
// TYPE: Fixed

package atxj.categories.C010Ver1_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci010_041_PositionInWGS84Coordinates 'Position in WGS-84 Coordinates'
 *  Position of a target in WGS-84 Coordinates.
 * Note:

 */

public class Ci010_041_PositionInWGS84Coordinates extends FixedDataItem<Ci010_041_PositionInWGS84Coordinates> {

    static final public int SIZE = 8;

    /**
     * @brief class constructor
     *
     */
    public Ci010_041_PositionInWGS84Coordinates() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci010_041_PositionInWGS84Coordinates newInstance() {
    // return new Ci010_041_PositionInWGS84Coordinates();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci010_041_PositionInWGS84Coordinates(final Ci010_041_PositionInWGS84Coordinates other) {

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
    public Ci010_041_PositionInWGS84Coordinates set(final Ci010_041_PositionInWGS84Coordinates other) {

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
        return true;
    }

    // String Ci010_041_PositionInWGS84Coordinates::to_string( int ident_chars )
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
     * @brief setter for Latitude in WGS-84 in two's complement.
     *
     * @param Lat :Latitude in WGS-84 in two's complement.
     *         LSB: 0.00000008381903171539306640625 deg
     *         Legal value in [-2147483648..2147483647]
     */
    public void setLat( int Lat ) {
        bit.checkUnsignedBitValue( Lat, 32 );
        bit.setUnsigned( m_asterix_data, Lat, 64, 33 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Longitude in WGS-84 in two's complement.
     *
     * @param Lon :Longitude in WGS-84 in two's complement.
     *         LSB: 0.00000008381903171539306640625 deg
     *         Legal value in [-2147483648..2147483647]
     */
    public void setLon( int Lon ) {
        bit.checkUnsignedBitValue( Lon, 32 );
        bit.setUnsigned( m_asterix_data, Lon, 32, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Latitude in WGS-84 in two's complement.
     *
     * @return Lat :Latitude in WGS-84 in two's complement.
     *         LSB: 0.00000008381903171539306640625 deg
     *         Legal value in [-2147483648..2147483647]
     */
    public int getLat() {
        return ( int )bit.getSigned( m_asterix_data, 64, 33 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Longitude in WGS-84 in two's complement.
     *
     * @return Lon :Longitude in WGS-84 in two's complement.
     *         LSB: 0.00000008381903171539306640625 deg
     *         Legal value in [-2147483648..2147483647]
     */
    public int getLon() {
        return ( int )bit.getSigned( m_asterix_data, 32, 1 );
    }

}
