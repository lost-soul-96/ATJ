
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

public class Ci021_295SubfieldGV extends FixedDataItem<Ci021_295SubfieldGV> {

    static final public int SIZE = 1;

    /**
     * @brief class constructor
     *
     */
    public Ci021_295SubfieldGV() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_295SubfieldGV newInstance() {
    // return new Ci021_295SubfieldGV();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_295SubfieldGV(final Ci021_295SubfieldGV other) {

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
    public Ci021_295SubfieldGV set(final Ci021_295SubfieldGV other) {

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

    // String Ci021_295SubfieldGV::to_string( int ident_chars )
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
     * @brief setter for Age of the Ground Vector in item I021/160
     *
     * @param GV :Age of the Ground Vector in item I021/160
     *         LSB: 0.1 s
     *         Legal value in [0..255]
     */
    public void setGV( int GV ) {
        bit.checkUnsignedBitValue( GV, 8 );
        bit.setUnsigned( m_asterix_data, GV, 8, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Age of the Ground Vector in item I021/160
     *
     * @return GV :Age of the Ground Vector in item I021/160
     *         LSB: 0.1 s
     *         Legal value in [0..255]
     */
    public int getGV() {
        return ( int )bit.getUnsigned( m_asterix_data, 8, 1 );
    }

}
