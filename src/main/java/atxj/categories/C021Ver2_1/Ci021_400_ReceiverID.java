
// TYPE: Fixed

package atxj.categories.C021Ver2_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_400_ReceiverID 'Receiver ID'
 *  Designator of Ground Station in Distributed System.
 * Note:

 */

public class Ci021_400_ReceiverID extends FixedDataItem<Ci021_400_ReceiverID> {

    static final public int SIZE = 1;

    /**
     * @brief class constructor
     *
     */
    public Ci021_400_ReceiverID() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_400_ReceiverID newInstance() {
    // return new Ci021_400_ReceiverID();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_400_ReceiverID(final Ci021_400_ReceiverID other) {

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
    public Ci021_400_ReceiverID set(final Ci021_400_ReceiverID other) {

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

    // String Ci021_400_ReceiverID::to_string( int ident_chars )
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
     * @brief setter for Receiver ID
     *
     * @param RID :Receiver ID
     *         Legal value in [0..255]
     */
    public void setRID( int RID ) {
        bit.checkUnsignedBitValue( RID, 8 );
        bit.setUnsigned( m_asterix_data, RID, 8, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Receiver ID
     *
     * @return RID :Receiver ID
     *         Legal value in [0..255]
     */
    public int getRID() {
        return ( int )bit.getUnsigned( m_asterix_data, 8, 1 );
    }

}
