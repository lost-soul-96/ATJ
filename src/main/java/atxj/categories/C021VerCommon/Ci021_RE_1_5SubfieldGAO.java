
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

public class Ci021_RE_1_5SubfieldGAO extends FixedDataItem<Ci021_RE_1_5SubfieldGAO> {

    static final public int SIZE = 1;

    /**
     * @brief class constructor
     *
     */
    public Ci021_RE_1_5SubfieldGAO() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_RE_1_5SubfieldGAO newInstance() {
    // return new Ci021_RE_1_5SubfieldGAO();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_RE_1_5SubfieldGAO(final Ci021_RE_1_5SubfieldGAO other) {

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
    public Ci021_RE_1_5SubfieldGAO set(final Ci021_RE_1_5SubfieldGAO other) {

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

    // String Ci021_RE_1_5SubfieldGAO::to_string( int ident_chars )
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
     * @brief setter for GPS Antenna Offset
     *
     * @param GAO :GPS Antenna Offset
     *         Legal value in [0..255]
     */
    public void setGAO( int GAO ) {
        bit.checkUnsignedBitValue( GAO, 8 );
        bit.setUnsigned( m_asterix_data, GAO, 8, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for GPS Antenna Offset
     *
     * @return GAO :GPS Antenna Offset
     *         Legal value in [0..255]
     */
    public int getGAO() {
        return ( int )bit.getUnsigned( m_asterix_data, 8, 1 );
    }

}
