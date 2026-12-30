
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

public class Ci021_RE_1_5SubfieldEM1 implements UapBasedChild<Ci021_RE_1_5SubfieldEM1> {

    static final private int SIZE = 2;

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
    public Ci021_RE_1_5SubfieldEM1() {
    }

    /**
     * @brief copy constructor
     *
     */
    public Ci021_RE_1_5SubfieldEM1(final Ci021_RE_1_5SubfieldEM1 other) {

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
    public Ci021_RE_1_5SubfieldEM1 set(final Ci021_RE_1_5SubfieldEM1 other) {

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

    // String Ci021_RE_1_5SubfieldEM1::to_string( int ident_chars )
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
     * @brief setter for Code validated
     *
     * @param V :Code validated
     *     0   Code validated
     *     1   Code not validated
     *         Legal value in [0..1]
     */
    public void setV( int V ) {
        bit.checkUnsignedBitValue( V, 1 );
        bit.setUnsigned( m_asterix_data, V, 16, 16 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Spare bits set to 0
     *
     * @param Spare3 :Spare bits set to 0
     *         Legal value in [0..1]
     */
    public void setSpare3( int Spare3 ) {
        bit.checkUnsignedBitValue( Spare3, 1 );
        bit.setUnsigned( m_asterix_data, Spare3, 15, 15 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Mode 1 code from transponder or smoothed
     *
     * @param L :Mode 1 code from transponder or smoothed
     *     0   Mode 1 code as derived from the report of the transponder
     *     1   Smoothed Mode 1 code as provided by a local tracker
     *         Legal value in [0..1]
     */
    public void setL( int L ) {
        bit.checkUnsignedBitValue( L, 1 );
        bit.setUnsigned( m_asterix_data, L, 14, 14 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Spare bits set to 0
     *
     * @param Spare4 :Spare bits set to 0
     *         Legal value in [0..1]
     */
    public void setSpare4( int Spare4 ) {
        bit.checkUnsignedBitValue( Spare4, 1 );
        bit.setUnsigned( m_asterix_data, Spare4, 13, 13 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Extended Mode 1 Code in octal representation
     *
     * @param EM1 :Extended Mode 1 Code in octal representation
     *         Legal value in [0..4095]
     */
    public void setEM1( int EM1 ) {
        bit.checkUnsignedBitValue( EM1, 12 );
        bit.setUnsigned( m_asterix_data, EM1, 12, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Code validated
     *
     * @return V :Code validated
     *     0   Code validated
     *     1   Code not validated
     *         Legal value in [0..1]
     */
    public int getV() {
        return ( int )bit.getUnsigned( m_asterix_data, 16, 16 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to 0
     *
     * @return Spare3 :Spare bits set to 0
     *         Legal value in [0..1]
     */
    public int getSpare3() {
        return ( int )bit.getUnsigned( m_asterix_data, 15, 15 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Mode 1 code from transponder or smoothed
     *
     * @return L :Mode 1 code from transponder or smoothed
     *     0   Mode 1 code as derived from the report of the transponder
     *     1   Smoothed Mode 1 code as provided by a local tracker
     *         Legal value in [0..1]
     */
    public int getL() {
        return ( int )bit.getUnsigned( m_asterix_data, 14, 14 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to 0
     *
     * @return Spare4 :Spare bits set to 0
     *         Legal value in [0..1]
     */
    public int getSpare4() {
        return ( int )bit.getUnsigned( m_asterix_data, 13, 13 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Extended Mode 1 Code in octal representation
     *
     * @return EM1 :Extended Mode 1 Code in octal representation
     *         Legal value in [0..4095]
     */
    public int getEM1() {
        return ( int )bit.getUnsigned( m_asterix_data, 12, 1 );
    }

}
