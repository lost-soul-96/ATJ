
// TYPE: Fixed

package atxj.categories.C021Ver2_6;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_016_ServiceManagement 'Service Management'
 *  Identification of services offered by a ground station (identified by a SIC code).
 * Note:
1. This item contains the same information as item I023/101 in ASTERIX category 023 [Ref. 3]. Since not all service users receive category 023 data, this information has to be conveyed in category 021 as well. 2. If this item is due to be sent according to the encoding rule above, it shall be sent with the next target report
 */

public class Ci021_016_ServiceManagement extends FixedDataItem<Ci021_016_ServiceManagement> {

    static final public int SIZE = 1;

    /**
     * @brief class constructor
     *
     */
    public Ci021_016_ServiceManagement() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_016_ServiceManagement newInstance() {
    // return new Ci021_016_ServiceManagement();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_016_ServiceManagement(final Ci021_016_ServiceManagement other) {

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
    public Ci021_016_ServiceManagement set(final Ci021_016_ServiceManagement other) {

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

    // String Ci021_016_ServiceManagement::to_string( int ident_chars )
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
     * @brief setter for Report Period
     *
     * @param RP :Report Period
     *         LSB: 0.5 s
     *         Legal value in [0..255]
     */
    public void setRP( int RP ) {
        bit.checkUnsignedBitValue( RP, 8 );
        bit.setUnsigned( m_asterix_data, RP, 8, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Report Period
     *
     * @return RP :Report Period
     *         LSB: 0.5 s
     *         Legal value in [0..255]
     */
    public int getRP() {
        return ( int )bit.getUnsigned( m_asterix_data, 8, 1 );
    }

}
