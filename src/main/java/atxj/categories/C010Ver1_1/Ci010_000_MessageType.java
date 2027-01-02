
// TYPE: Fixed

package atxj.categories.C010Ver1_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci010_000_MessageType 'Message Type'
 *  This data item allows for a more convenient handling of the messages at the receiver side by further defining the type of transaction.
 * Note:

 */

public class Ci010_000_MessageType extends FixedDataItem<Ci010_000_MessageType> {

    static final public int SIZE = 1;

    /**
     * @brief class constructor
     *
     */
    public Ci010_000_MessageType() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci010_000_MessageType newInstance() {
    // return new Ci010_000_MessageType();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci010_000_MessageType(final Ci010_000_MessageType other) {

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
    public Ci010_000_MessageType set(final Ci010_000_MessageType other) {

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

    // String Ci010_000_MessageType::to_string( int ident_chars )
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
     * @brief setter for Type of msg.
     *
     * @param MsgTyp :Type of msg.
     *     1   Target Report
     *     2   Start of Update Cycle
     *     3   Periodic Status Message
     *     4   Event-triggered Status Message
     *         Legal value in [0..255]
     */
    public void setMsgTyp( int MsgTyp ) {
        bit.checkUnsignedBitValue( MsgTyp, 8 );
        bit.setUnsigned( m_asterix_data, MsgTyp, 8, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Type of msg.
     *
     * @return MsgTyp :Type of msg.
     *     1   Target Report
     *     2   Start of Update Cycle
     *     3   Periodic Status Message
     *     4   Event-triggered Status Message
     *         Legal value in [0..255]
     */
    public int getMsgTyp() {
        return ( int )bit.getUnsigned( m_asterix_data, 8, 1 );
    }

}
