
// TYPE: Fixed

package atxj.categories.C021Ver2_1;

import java.util.Arrays;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.utils.bit;

/**
 * @brief Class Ci021_200_TargetStatus 'Target Status'
 *  Status of the target
 * Note:
Bit-8 (ICF), when set to '1' indicates that new information is available in the Mode S GICB registers 40, 41 or 42.
 */

public class Ci021_200_TargetStatus implements UapBasedChild<Ci021_200_TargetStatus> {

    static final private int SIZE = 1;

    protected byte[] m_asterix_data = new byte[SIZE];

    protected UapBasedParent m_parent = null;
    protected int m_frn = 0xff;
    protected boolean m_empty = true;

    private void setEmpty() {
        if (m_parent != null)
            m_parent.resetFRN(m_frn);
        m_empty = true;
    }

    private void setFull() {
        if (m_parent != null)
            m_parent.setFRN(m_frn);
        m_empty = false;
    }

    /**
     * @brief class constructor
     *
     */
    public Ci021_200_TargetStatus() {
    }

    /**
     * @brief copy constructor
     *
     */
    public Ci021_200_TargetStatus(final Ci021_200_TargetStatus other) {

        m_asterix_data = new byte[SIZE];
        System.arraycopy(other.m_asterix_data, 0, m_asterix_data, 0, other.m_asterix_data.length);

        m_empty = other.m_empty;
        m_parent = null;
        m_frn = 0xff;
    }

    /**
     * @brief assignment operator
     *
     */
    public Ci021_200_TargetStatus set(final Ci021_200_TargetStatus other) {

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
     * @brief write the class data into an output string
     *
     * @param output_stream:     string where the object shall written to
     *
     * @return
     *         0 ok
     *         -1 max_length reached writing the output string
     */
    public int serialize( AtxjArrayOutputStream output_stream) {

        if (isEmpty())
            return 0; // no data available

        int marked_position = output_stream.count();

        // Write into the output_stream, if there is enough space
        if (output_stream.write(m_asterix_data, 0, m_asterix_data.length) < 0) {
            // no space left ==> rollback
            output_stream.rollback(marked_position);
            return -1;
        } else {
            // item copied
            return m_asterix_data.length;
        }
    }

    public boolean isUAPSetOrEmpty(int frn) {
        if (m_parent == null)
            return true;
        else
            return m_parent.isUAPSet(frn);
    }

    /**
     * @brief read the class data from an input string
     *
     * @param input_stream:     string containing the input data
     *
     * @return
     *         >=0        : number of bytes red from the input stream
     *         -1 Overflow: reached the end of input string
     */
    public int unserialize(AtxjArrayInputStream input_stream) {

        if (!isUAPSetOrEmpty(m_frn))
            return 0;

        clear();

        int marked_position = input_stream.count();
        int res = input_stream.read(m_asterix_data, 0, m_asterix_data.length);

        if (res < m_asterix_data.length) {
            // no space left ==> rollback
            input_stream.rollback(marked_position);
            return -1;
        } else {
            setFull();
            return m_asterix_data.length;
        }
    }

    /**
     * @brief clear the data of the object
     *
     */
    public void clear() {

        // m_asterix_data = new byte[SIZE];
        Arrays.fill(m_asterix_data, (byte) 0);
        setEmpty();
    }

    /**
     * @brief checks if the item is empty (no data written)
     *
     * @return
     *         true  empty item (never written)
     *         false data item contains data
     */
    public boolean isEmpty() {
        return m_empty;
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

    /**
     * @brief set the parent and the frn (Field Reference Number)
     *        of this data item into the UAP of the parent object
     *
     * @param parent object that has a UAP
     * @param frn    index inside the UAP of the parent
     */
    @Override
    public void setUAPFRN(UapBasedParent parent, int frn) {
        m_parent = parent;
        m_frn = frn;
    }

    // String Ci021_200_TargetStatus::to_string( int ident_chars )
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
     * @brief setter for Intent Change Flag
     *
     * @param ICF :Intent Change Flag
     *     0   No intent change active
     *     1   Intent change flag raised
     *         Legal value in [0..1]
     */
    public void setICF( int ICF ) {
        bit.checkUnsignedBitValue( ICF, 1 );
        bit.setUnsigned( m_asterix_data, ICF, 8, 8 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for LNAV Mode
     *
     * @param LNAV :LNAV Mode
     *     0   LNAV Mode engaged
     *     1   LNAV Mode not engaged
     *         Legal value in [0..1]
     */
    public void setLNAV( int LNAV ) {
        bit.checkUnsignedBitValue( LNAV, 1 );
        bit.setUnsigned( m_asterix_data, LNAV, 7, 7 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Spare bits set to zero
     *
     * @param Spare1 :Spare bits set to zero
     *         Legal value in [0..1]
     */
    public void setSpare1( int Spare1 ) {
        bit.checkUnsignedBitValue( Spare1, 1 );
        bit.setUnsigned( m_asterix_data, Spare1, 6, 6 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Priority Status
     *
     * @param PS :Priority Status
     *     0   No emergency / not reported
     *     1   General emergency
     *     2   Lifeguard / medical emergency
     *     3   Minimum fuel
     *     4   No communications
     *     5   Unlawful interference
     *     6   Downed Aircraft
     *         Legal value in [0..7]
     */
    public void setPS( int PS ) {
        bit.checkUnsignedBitValue( PS, 3 );
        bit.setUnsigned( m_asterix_data, PS, 5, 3 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Surveillance Status
     *
     * @param SS :Surveillance Status
     *     0   No condition reported
     *     1   Permanent Alert (Emergency condition)
     *     2   Temporary Alert (change in Mode 3/A Code other than emergency)
     *     3   SPI set
     *         Legal value in [0..3]
     */
    public void setSS( int SS ) {
        bit.checkUnsignedBitValue( SS, 2 );
        bit.setUnsigned( m_asterix_data, SS, 2, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Intent Change Flag
     *
     * @return ICF :Intent Change Flag
     *     0   No intent change active
     *     1   Intent change flag raised
     *         Legal value in [0..1]
     */
    public int getICF() {
        return ( int )bit.getUnsigned( m_asterix_data, 8, 8 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for LNAV Mode
     *
     * @return LNAV :LNAV Mode
     *     0   LNAV Mode engaged
     *     1   LNAV Mode not engaged
     *         Legal value in [0..1]
     */
    public int getLNAV() {
        return ( int )bit.getUnsigned( m_asterix_data, 7, 7 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to zero
     *
     * @return Spare1 :Spare bits set to zero
     *         Legal value in [0..1]
     */
    public int getSpare1() {
        return ( int )bit.getUnsigned( m_asterix_data, 6, 6 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Priority Status
     *
     * @return PS :Priority Status
     *     0   No emergency / not reported
     *     1   General emergency
     *     2   Lifeguard / medical emergency
     *     3   Minimum fuel
     *     4   No communications
     *     5   Unlawful interference
     *     6   Downed Aircraft
     *         Legal value in [0..7]
     */
    public int getPS() {
        return ( int )bit.getUnsigned( m_asterix_data, 5, 3 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Surveillance Status
     *
     * @return SS :Surveillance Status
     *     0   No condition reported
     *     1   Permanent Alert (Emergency condition)
     *     2   Temporary Alert (change in Mode 3/A Code other than emergency)
     *     3   SPI set
     *         Legal value in [0..3]
     */
    public int getSS() {
        return ( int )bit.getUnsigned( m_asterix_data, 2, 1 );
    }

}
