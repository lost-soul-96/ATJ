
// TYPE: Fixed

package atxj.categories.C010Ver1_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci010_310_PreProgrammedMessage 'Pre-programmed Message'
 *  Number related to a pre-programmed message that can be transmitted by a vehicle.
 * Note:

 */

public class Ci010_310_PreProgrammedMessage extends FixedDataItem<Ci010_310_PreProgrammedMessage> {

    static final public int SIZE = 1;

    /**
     * @brief class constructor
     *
     */
    public Ci010_310_PreProgrammedMessage() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci010_310_PreProgrammedMessage newInstance() {
    // return new Ci010_310_PreProgrammedMessage();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci010_310_PreProgrammedMessage(final Ci010_310_PreProgrammedMessage other) {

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
    public Ci010_310_PreProgrammedMessage set(final Ci010_310_PreProgrammedMessage other) {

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

    // String Ci010_310_PreProgrammedMessage::to_string( int ident_chars )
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
     * @brief setter for TRB
     *
     * @param TRB :
     *     0   Default
     *     1   In Trouble
     *         Legal value in [0..1]
     */
    public void setTRB( int TRB ) {
        bit.checkUnsignedBitValue( TRB, 1 );
        bit.setUnsigned( m_asterix_data, TRB, 8, 8 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for MSG
     *
     * @param MSG :
     *     1   Towing aircraft
     *     2   "Follow me" operation
     *     3   Runway check
     *     4   Emergency operation (fire, medical...)
     *     5   Work in progress (maintenance, birds scarer, sweepers...)
     *         Legal value in [0..127]
     */
    public void setMSG( int MSG ) {
        bit.checkUnsignedBitValue( MSG, 7 );
        bit.setUnsigned( m_asterix_data, MSG, 7, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for TRB
     *
     * @return TRB :
     *     0   Default
     *     1   In Trouble
     *         Legal value in [0..1]
     */
    public int getTRB() {
        return ( int )bit.getUnsigned( m_asterix_data, 8, 8 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for MSG
     *
     * @return MSG :
     *     1   Towing aircraft
     *     2   "Follow me" operation
     *     3   Runway check
     *     4   Emergency operation (fire, medical...)
     *     5   Work in progress (maintenance, birds scarer, sweepers...)
     *         Legal value in [0..127]
     */
    public int getMSG() {
        return ( int )bit.getUnsigned( m_asterix_data, 7, 1 );
    }

}
