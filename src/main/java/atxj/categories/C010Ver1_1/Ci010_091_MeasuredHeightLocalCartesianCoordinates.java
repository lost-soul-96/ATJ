
// TYPE: Fixed

package atxj.categories.C010Ver1_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci010_091_MeasuredHeightLocalCartesianCoordinates 'Measured Height (Local Cartesian Coordinates)'
 *  Height above local 2D co-ordinate system in reference to the MLT System Reference Point as defined in item I019/610, in two's complement form, based on a direct measurement not related to barometric pressure.
 * Note:

 */

public class Ci010_091_MeasuredHeightLocalCartesianCoordinates extends FixedDataItem<Ci010_091_MeasuredHeightLocalCartesianCoordinates> {

    static final public int SIZE = 2;

    /**
     * @brief class constructor
     *
     */
    public Ci010_091_MeasuredHeightLocalCartesianCoordinates() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci010_091_MeasuredHeightLocalCartesianCoordinates newInstance() {
    // return new Ci010_091_MeasuredHeightLocalCartesianCoordinates();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci010_091_MeasuredHeightLocalCartesianCoordinates(final Ci010_091_MeasuredHeightLocalCartesianCoordinates other) {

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
    public Ci010_091_MeasuredHeightLocalCartesianCoordinates set(final Ci010_091_MeasuredHeightLocalCartesianCoordinates other) {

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

    // String Ci010_091_MeasuredHeightLocalCartesianCoordinates::to_string( int ident_chars )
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
     * @brief setter for Measured Height
     *
     * @param MHeight :Measured Height
     *         LSB: 6.25 ft
     *         Legal value in [-32768..32767]
     */
    public void setMHeight( int MHeight ) {
        bit.checkUnsignedBitValue( MHeight, 16 );
        bit.setUnsigned( m_asterix_data, MHeight, 16, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Measured Height
     *
     * @return MHeight :Measured Height
     *         LSB: 6.25 ft
     *         Legal value in [-32768..32767]
     */
    public int getMHeight() {
        return ( int )bit.getSigned( m_asterix_data, 16, 1 );
    }

}
