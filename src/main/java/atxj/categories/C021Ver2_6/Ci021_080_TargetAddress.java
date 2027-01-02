
// TYPE: Fixed

package atxj.categories.C021Ver2_6;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_080_TargetAddress 'Target Address'
 *  Target address (emitter identifier) assigned uniquely to each target.
 * Note:
- The type of address encoded in Data Item I021/080 is transmitted
                  in the ATP indication in the Primary Subfield of Data Item I021/040.
 */

public class Ci021_080_TargetAddress extends FixedDataItem<Ci021_080_TargetAddress> {

    static final public int SIZE = 3;

    /**
     * @brief class constructor
     *
     */
    public Ci021_080_TargetAddress() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_080_TargetAddress newInstance() {
    // return new Ci021_080_TargetAddress();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_080_TargetAddress(final Ci021_080_TargetAddress other) {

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
    public Ci021_080_TargetAddress set(final Ci021_080_TargetAddress other) {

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

    // String Ci021_080_TargetAddress::to_string( int ident_chars )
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
     * @brief setter for Target Address
     *
     * @param TAddr :Target Address
     *         LSB: 1 NONE
     *         Legal value in [0..16777215]
     */
    public void setTAddr( int TAddr ) {
        bit.checkUnsignedBitValue( TAddr, 24 );
        bit.setUnsigned( m_asterix_data, TAddr, 24, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Target Address
     *
     * @return TAddr :Target Address
     *         LSB: 1 NONE
     *         Legal value in [0..16777215]
     */
    public int getTAddr() {
        return ( int )bit.getUnsigned( m_asterix_data, 24, 1 );
    }

}
