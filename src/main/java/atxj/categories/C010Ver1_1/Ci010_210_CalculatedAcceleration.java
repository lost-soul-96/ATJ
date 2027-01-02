
// TYPE: Fixed

package atxj.categories.C010Ver1_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci010_210_CalculatedAcceleration 'Calculated Acceleration'
 *  Calculated Acceleration of the target, in two's complement form.
 * Note:

 */

public class Ci010_210_CalculatedAcceleration extends FixedDataItem<Ci010_210_CalculatedAcceleration> {

    static final public int SIZE = 2;

    /**
     * @brief class constructor
     *
     */
    public Ci010_210_CalculatedAcceleration() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci010_210_CalculatedAcceleration newInstance() {
    // return new Ci010_210_CalculatedAcceleration();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci010_210_CalculatedAcceleration(final Ci010_210_CalculatedAcceleration other) {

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
    public Ci010_210_CalculatedAcceleration set(final Ci010_210_CalculatedAcceleration other) {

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

    // String Ci010_210_CalculatedAcceleration::to_string( int ident_chars )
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
     * @brief setter for Ax
     *
     * @param Ax :Ax
     *         LSB: 0.25 m/s**2
     *         Legal value in [-128..127]
     */
    public void setAx( int Ax ) {
        bit.checkUnsignedBitValue( Ax, 8 );
        bit.setUnsigned( m_asterix_data, Ax, 16, 9 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Ay
     *
     * @param Ay :Ay
     *         LSB: 0.25 m/s**2
     *         Legal value in [-128..127]
     */
    public void setAy( int Ay ) {
        bit.checkUnsignedBitValue( Ay, 8 );
        bit.setUnsigned( m_asterix_data, Ay, 8, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Ax
     *
     * @return Ax :Ax
     *         LSB: 0.25 m/s**2
     *         Legal value in [-128..127]
     */
    public int getAx() {
        return ( int )bit.getSigned( m_asterix_data, 16, 9 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Ay
     *
     * @return Ay :Ay
     *         LSB: 0.25 m/s**2
     *         Legal value in [-128..127]
     */
    public int getAy() {
        return ( int )bit.getSigned( m_asterix_data, 8, 1 );
    }

}
