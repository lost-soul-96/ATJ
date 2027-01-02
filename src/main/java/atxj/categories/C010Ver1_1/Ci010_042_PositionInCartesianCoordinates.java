
// TYPE: Fixed

package atxj.categories.C010Ver1_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci010_042_PositionInCartesianCoordinates 'Position in Cartesian Coordinates'
 *  Position of target in Cartesian Coordinates, in two's complement form.
 * Note:

 */

public class Ci010_042_PositionInCartesianCoordinates extends FixedDataItem<Ci010_042_PositionInCartesianCoordinates> {

    static final public int SIZE = 4;

    /**
     * @brief class constructor
     *
     */
    public Ci010_042_PositionInCartesianCoordinates() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci010_042_PositionInCartesianCoordinates newInstance() {
    // return new Ci010_042_PositionInCartesianCoordinates();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci010_042_PositionInCartesianCoordinates(final Ci010_042_PositionInCartesianCoordinates other) {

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
    public Ci010_042_PositionInCartesianCoordinates set(final Ci010_042_PositionInCartesianCoordinates other) {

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

    // String Ci010_042_PositionInCartesianCoordinates::to_string( int ident_chars )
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
     * @brief setter for X
     *
     * @param X :X
     *         LSB: 1 m
     *         Legal value in [-32768..32767]
     */
    public void setX( int X ) {
        bit.checkUnsignedBitValue( X, 16 );
        bit.setUnsigned( m_asterix_data, X, 32, 17 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Y
     *
     * @param Y :Y
     *         LSB: 1 m
     *         Legal value in [-32768..32767]
     */
    public void setY( int Y ) {
        bit.checkUnsignedBitValue( Y, 16 );
        bit.setUnsigned( m_asterix_data, Y, 16, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for X
     *
     * @return X :X
     *         LSB: 1 m
     *         Legal value in [-32768..32767]
     */
    public int getX() {
        return ( int )bit.getSigned( m_asterix_data, 32, 17 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Y
     *
     * @return Y :Y
     *         LSB: 1 m
     *         Legal value in [-32768..32767]
     */
    public int getY() {
        return ( int )bit.getSigned( m_asterix_data, 16, 1 );
    }

}
