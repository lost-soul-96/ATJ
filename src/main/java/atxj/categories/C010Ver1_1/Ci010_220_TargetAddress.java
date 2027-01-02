
// TYPE: Fixed

package atxj.categories.C010Ver1_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci010_220_TargetAddress 'Target Address'
 *  Target address (ICAO 24-bit address) assigned uniquely to each Target.
 * Note:

 */

public class Ci010_220_TargetAddress extends FixedDataItem<Ci010_220_TargetAddress> {

    static final public int SIZE = 3;

    /**
     * @brief class constructor
     *
     */
    public Ci010_220_TargetAddress() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci010_220_TargetAddress newInstance() {
    // return new Ci010_220_TargetAddress();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci010_220_TargetAddress(final Ci010_220_TargetAddress other) {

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
    public Ci010_220_TargetAddress set(final Ci010_220_TargetAddress other) {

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

    // String Ci010_220_TargetAddress::to_string( int ident_chars )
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
     * @brief setter for 24-bits Target Address
     *
     * @param TAddr :24-bits Target Address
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
     * @brief getter for 24-bits Target Address
     *
     * @return TAddr :24-bits Target Address
     *         LSB: 1 NONE
     *         Legal value in [0..16777215]
     */
    public int getTAddr() {
        return ( int )bit.getUnsigned( m_asterix_data, 24, 1 );
    }

}
