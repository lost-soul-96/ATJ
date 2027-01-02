
// TYPE: Fixed

package atxj.categories.C021Ver2_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_140_GeometricHeight 'Geometric Height'
 *  Minimum height from a plane tangent to the earth's ellipsoid, defined by WGS-84, in two's complement form.
 * Note:
1. LSB is required to be less than 10 ft by ICAO.
2. A value of '0111111111111111' indicates that the aircraft transmits a 'greater than' indication.
 */

public class Ci021_140_GeometricHeight extends FixedDataItem<Ci021_140_GeometricHeight> {

    static final public int SIZE = 2;

    /**
     * @brief class constructor
     *
     */
    public Ci021_140_GeometricHeight() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_140_GeometricHeight newInstance() {
    // return new Ci021_140_GeometricHeight();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_140_GeometricHeight(final Ci021_140_GeometricHeight other) {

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
    public Ci021_140_GeometricHeight set(final Ci021_140_GeometricHeight other) {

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

    // String Ci021_140_GeometricHeight::to_string( int ident_chars )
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
     * @brief setter for Geometric Height
     *
     * @param GeometricHeight :Geometric Height
     *         LSB: 6.25 ft
     *         Legal value in [-32768..32767]
     */
    public void setGeometricHeight( int GeometricHeight ) {
        bit.checkUnsignedBitValue( GeometricHeight, 16 );
        bit.setUnsigned( m_asterix_data, GeometricHeight, 16, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Geometric Height
     *
     * @return GeometricHeight :Geometric Height
     *         LSB: 6.25 ft
     *         Legal value in [-32768..32767]
     */
    public int getGeometricHeight() {
        return ( int )bit.getSigned( m_asterix_data, 16, 1 );
    }

}
