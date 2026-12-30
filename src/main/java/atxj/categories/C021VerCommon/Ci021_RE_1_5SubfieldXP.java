
// TYPE: Fixed

package atxj.categories.C021VerCommon;

import java.util.Arrays;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.utils.bit;

/**
 * @brief Class Ci021_RE_1_5_ReservedExpansionField 'Reserved Expansion Field'
 *  Reserved Expansion Field of ASTERIX Cat 021 (ADS-B Reports), Edition 1.5
 * Note:

 */

public class Ci021_RE_1_5SubfieldXP implements UapBasedChild<Ci021_RE_1_5SubfieldXP> {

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
    public Ci021_RE_1_5SubfieldXP() {
    }

    /**
     * @brief copy constructor
     *
     */
    public Ci021_RE_1_5SubfieldXP(final Ci021_RE_1_5SubfieldXP other) {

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
    public Ci021_RE_1_5SubfieldXP set(final Ci021_RE_1_5SubfieldXP other) {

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

    // String Ci021_RE_1_5SubfieldXP::to_string( int ident_chars )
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
     * @brief setter for Spare bits set to 0
     *
     * @param Spare5 :Spare bits set to 0
     *         Legal value in [0..3]
     */
    public void setSpare5( int Spare5 ) {
        bit.checkUnsignedBitValue( Spare5, 2 );
        bit.setUnsigned( m_asterix_data, Spare5, 8, 7 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for X-pulse from Mode 5 PIN reply/report
     *
     * @param XP :X-pulse from Mode 5 PIN reply/report
     *     0   X-Pulse not present
     *     1   X-pulse present
     *         Legal value in [0..1]
     */
    public void setXP( int XP ) {
        bit.checkUnsignedBitValue( XP, 1 );
        bit.setUnsigned( m_asterix_data, XP, 6, 6 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for X-pulse from Mode 5 Data reply or Report.
     *
     * @param X5 :X-pulse from Mode 5 Data reply or Report.
     *     0   X-pulse set to zero or no authenticated Data reply or Report received.
     *     1   X-pulse set to one (present)
     *         Legal value in [0..1]
     */
    public void setX5( int X5 ) {
        bit.checkUnsignedBitValue( X5, 1 );
        bit.setUnsigned( m_asterix_data, X5, 5, 5 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for X-pulse from Mode C reply
     *
     * @param XC :X-pulse from Mode C reply
     *     0   X-pulse set to zero or no Mode C reply
     *     1   X-pulse set to one (present)
     *         Legal value in [0..1]
     */
    public void setXC( int XC ) {
        bit.checkUnsignedBitValue( XC, 1 );
        bit.setUnsigned( m_asterix_data, XC, 4, 4 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for X-pulse from Mode 3/A reply
     *
     * @param X3 :X-pulse from Mode 3/A reply
     *     0   X-pulse set to zero or no Mode 3/A reply
     *     1   X-pulse set to one (present)
     *         Legal value in [0..1]
     */
    public void setX3( int X3 ) {
        bit.checkUnsignedBitValue( X3, 1 );
        bit.setUnsigned( m_asterix_data, X3, 3, 3 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for X-pulse from Mode 2 reply
     *
     * @param X2 :X-pulse from Mode 2 reply
     *     0   X-pulse set to zero or no Mode 2 reply
     *     1   X-pulse set to one (present)
     *         Legal value in [0..1]
     */
    public void setX2( int X2 ) {
        bit.checkUnsignedBitValue( X2, 1 );
        bit.setUnsigned( m_asterix_data, X2, 2, 2 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for X-pulse from Mode 1 reply
     *
     * @param X1 :X-pulse from Mode 1 reply
     *     0   X-pulse set to zero or no Mode 1 reply
     *     1   X-pulse set to one (present)
     *         Legal value in [0..1]
     */
    public void setX1( int X1 ) {
        bit.checkUnsignedBitValue( X1, 1 );
        bit.setUnsigned( m_asterix_data, X1, 1, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to 0
     *
     * @return Spare5 :Spare bits set to 0
     *         Legal value in [0..3]
     */
    public int getSpare5() {
        return ( int )bit.getUnsigned( m_asterix_data, 8, 7 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for X-pulse from Mode 5 PIN reply/report
     *
     * @return XP :X-pulse from Mode 5 PIN reply/report
     *     0   X-Pulse not present
     *     1   X-pulse present
     *         Legal value in [0..1]
     */
    public int getXP() {
        return ( int )bit.getUnsigned( m_asterix_data, 6, 6 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for X-pulse from Mode 5 Data reply or Report.
     *
     * @return X5 :X-pulse from Mode 5 Data reply or Report.
     *     0   X-pulse set to zero or no authenticated Data reply or Report received.
     *     1   X-pulse set to one (present)
     *         Legal value in [0..1]
     */
    public int getX5() {
        return ( int )bit.getUnsigned( m_asterix_data, 5, 5 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for X-pulse from Mode C reply
     *
     * @return XC :X-pulse from Mode C reply
     *     0   X-pulse set to zero or no Mode C reply
     *     1   X-pulse set to one (present)
     *         Legal value in [0..1]
     */
    public int getXC() {
        return ( int )bit.getUnsigned( m_asterix_data, 4, 4 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for X-pulse from Mode 3/A reply
     *
     * @return X3 :X-pulse from Mode 3/A reply
     *     0   X-pulse set to zero or no Mode 3/A reply
     *     1   X-pulse set to one (present)
     *         Legal value in [0..1]
     */
    public int getX3() {
        return ( int )bit.getUnsigned( m_asterix_data, 3, 3 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for X-pulse from Mode 2 reply
     *
     * @return X2 :X-pulse from Mode 2 reply
     *     0   X-pulse set to zero or no Mode 2 reply
     *     1   X-pulse set to one (present)
     *         Legal value in [0..1]
     */
    public int getX2() {
        return ( int )bit.getUnsigned( m_asterix_data, 2, 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for X-pulse from Mode 1 reply
     *
     * @return X1 :X-pulse from Mode 1 reply
     *     0   X-pulse set to zero or no Mode 1 reply
     *     1   X-pulse set to one (present)
     *         Legal value in [0..1]
     */
    public int getX1() {
        return ( int )bit.getUnsigned( m_asterix_data, 1, 1 );
    }

}
