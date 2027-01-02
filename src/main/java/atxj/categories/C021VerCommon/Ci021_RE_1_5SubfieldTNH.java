
// TYPE: Fixed

package atxj.categories.C021VerCommon;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_RE_1_5_ReservedExpansionField 'Reserved Expansion Field'
 *  Reserved Expansion Field of ASTERIX Cat 021 (ADS-B Reports), Edition 1.5
 * Note:

 */

public class Ci021_RE_1_5SubfieldTNH extends FixedDataItem<Ci021_RE_1_5SubfieldTNH> {

    static final public int SIZE = 2;

    /**
     * @brief class constructor
     *
     */
    public Ci021_RE_1_5SubfieldTNH() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_RE_1_5SubfieldTNH newInstance() {
    // return new Ci021_RE_1_5SubfieldTNH();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_RE_1_5SubfieldTNH(final Ci021_RE_1_5SubfieldTNH other) {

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
    public Ci021_RE_1_5SubfieldTNH set(final Ci021_RE_1_5SubfieldTNH other) {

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

    // String Ci021_RE_1_5SubfieldTNH::to_string( int ident_chars )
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
     * @brief setter for True North Heading
     *
     * @param TNH :True North Heading
     *         LSB: 0.0054931640625 deg
     *         Legal value in [0..65535]
     */
    public void setTNH( int TNH ) {
        bit.checkUnsignedBitValue( TNH, 16 );
        bit.setUnsigned( m_asterix_data, TNH, 16, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for True North Heading
     *
     * @return TNH :True North Heading
     *         LSB: 0.0054931640625 deg
     *         Legal value in [0..65535]
     */
    public int getTNH() {
        return ( int )bit.getUnsigned( m_asterix_data, 16, 1 );
    }

}
