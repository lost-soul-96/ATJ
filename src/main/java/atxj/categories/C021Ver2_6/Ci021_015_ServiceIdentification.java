
// TYPE: Fixed

package atxj.categories.C021Ver2_6;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_015_ServiceIdentification 'Service Identification'
 *
            Identification of the service provided to one or more users.

 * Note:
1- The service identification is allocated by the system.
2- The service identification is also available in item I023/015 [Ref. 3].
 */

public class Ci021_015_ServiceIdentification extends FixedDataItem<Ci021_015_ServiceIdentification> {

    static final public int SIZE = 1;

    /**
     * @brief class constructor
     *
     */
    public Ci021_015_ServiceIdentification() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_015_ServiceIdentification newInstance() {
    // return new Ci021_015_ServiceIdentification();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_015_ServiceIdentification(final Ci021_015_ServiceIdentification other) {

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
    public Ci021_015_ServiceIdentification set(final Ci021_015_ServiceIdentification other) {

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

    // String Ci021_015_ServiceIdentification::to_string( int ident_chars )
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
     * @brief setter for Service Identification
     *
     * @param SI :Service Identification
     *         Legal value in [0..255]
     */
    public void setSI( int SI ) {
        bit.checkUnsignedBitValue( SI, 8 );
        bit.setUnsigned( m_asterix_data, SI, 8, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Service Identification
     *
     * @return SI :Service Identification
     *         Legal value in [0..255]
     */
    public int getSI() {
        return ( int )bit.getUnsigned( m_asterix_data, 8, 1 );
    }

}
