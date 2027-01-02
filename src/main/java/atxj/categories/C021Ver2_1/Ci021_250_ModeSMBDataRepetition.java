
// TYPE: Fixed

package atxj.categories.C021Ver2_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_250_ModeSMBData 'Mode S MB Data'
 *  Mode S Comm B data as extracted from the aircraft transponder.
 * Note:
1. For the transmission of BDS20, item 170 should be used.
2. For the transmission of BDS30, item 260 is used.
 */

public class Ci021_250_ModeSMBDataRepetition extends FixedDataItem<Ci021_250_ModeSMBDataRepetition> {

    static final public int SIZE = 8;

    /**
     * @brief class constructor
     *
     */
    public Ci021_250_ModeSMBDataRepetition() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_250_ModeSMBDataRepetition newInstance() {
    // return new Ci021_250_ModeSMBDataRepetition();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_250_ModeSMBDataRepetition(final Ci021_250_ModeSMBDataRepetition other) {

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
    public Ci021_250_ModeSMBDataRepetition set(final Ci021_250_ModeSMBDataRepetition other) {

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

    // String Ci021_250_ModeSMBDataRepetition::to_string( int ident_chars )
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
     * @brief setter for (MB Data) 56-bit message conveying Mode S Comm B message data
     *
     * @param MB :(MB Data) 56-bit message conveying Mode S Comm B message data
     *         Legal value in [0..72057594037927935]
     */
    public void setMB( long MB ) {
        bit.checkUnsignedBitValue( MB, 56 );
        bit.setUnsigned( m_asterix_data, MB, 64, 9 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for BDS register
     *
     * @param BDS :BDS register
     *         Legal value in [0..255]
     */
    public void setBDS( int BDS ) {
        bit.checkUnsignedBitValue( BDS, 8 );
        bit.setUnsigned( m_asterix_data, BDS, 8, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for (MB Data) 56-bit message conveying Mode S Comm B message data
     *
     * @return MB :(MB Data) 56-bit message conveying Mode S Comm B message data
     *         Legal value in [0..72057594037927935]
     */
    public long getMB() {
        return ( long )bit.getUnsigned( m_asterix_data, 64, 9 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for BDS register
     *
     * @return BDS :BDS register
     *         Legal value in [0..255]
     */
    public int getBDS() {
        return ( int )bit.getUnsigned( m_asterix_data, 8, 1 );
    }

}
