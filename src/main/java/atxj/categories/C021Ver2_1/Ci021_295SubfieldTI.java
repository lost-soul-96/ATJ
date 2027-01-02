
// TYPE: Fixed

package atxj.categories.C021Ver2_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_295_DataAges 'Data Ages'
 *  Ages of the data provided.
 * Note:
1. In all the subfields, the age is the time delay since the latest update received from the target. 2. In all the subfields, the maximum value indicates "maximum value or above".
 */

public class Ci021_295SubfieldTI extends FixedDataItem<Ci021_295SubfieldTI> {

    static final public int SIZE = 1;

    /**
     * @brief class constructor
     *
     */
    public Ci021_295SubfieldTI() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_295SubfieldTI newInstance() {
    // return new Ci021_295SubfieldTI();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_295SubfieldTI(final Ci021_295SubfieldTI other) {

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
    public Ci021_295SubfieldTI set(final Ci021_295SubfieldTI other) {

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

    // String Ci021_295SubfieldTI::to_string( int ident_chars )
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
     * @brief setter for Age of the last update of the Trajectory Intent information updating item I021/110
     *
     * @param TI :Age of the last update of the Trajectory Intent information updating item I021/110
     *         LSB: 0.1 s
     *         Legal value in [0..255]
     */
    public void setTI( int TI ) {
        bit.checkUnsignedBitValue( TI, 8 );
        bit.setUnsigned( m_asterix_data, TI, 8, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Age of the last update of the Trajectory Intent information updating item I021/110
     *
     * @return TI :Age of the last update of the Trajectory Intent information updating item I021/110
     *         LSB: 0.1 s
     *         Legal value in [0..255]
     */
    public int getTI() {
        return ( int )bit.getUnsigned( m_asterix_data, 8, 1 );
    }

}
