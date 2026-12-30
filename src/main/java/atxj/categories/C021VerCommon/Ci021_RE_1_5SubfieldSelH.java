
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

public class Ci021_RE_1_5SubfieldSelH implements UapBasedChild<Ci021_RE_1_5SubfieldSelH> {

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
    public Ci021_RE_1_5SubfieldSelH() {
    }

    /**
     * @brief copy constructor
     *
     */
    public Ci021_RE_1_5SubfieldSelH(final Ci021_RE_1_5SubfieldSelH other) {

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
    public Ci021_RE_1_5SubfieldSelH set(final Ci021_RE_1_5SubfieldSelH other) {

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

    // String Ci021_RE_1_5SubfieldSelH::to_string( int ident_chars )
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
     * @brief setter for Spare bits set to zero
     *
     * @param Spare2 :Spare bits set to zero
     *         Legal value in [0..15]
     */
    public void setSpare2( int Spare2 ) {
        bit.checkUnsignedBitValue( Spare2, 4 );
        bit.setUnsigned( m_asterix_data, Spare2, 16, 13 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Horizontal Reference Direction
     *
     * @param HRD :Horizontal Reference Direction
     *     0   True North
     *     1   Magnetic North
     *         Legal value in [0..1]
     */
    public void setHRD( int HRD ) {
        bit.checkUnsignedBitValue( HRD, 1 );
        bit.setUnsigned( m_asterix_data, HRD, 12, 12 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Selected Heading Status
     *
     * @param Stat :Selected Heading Status
     *     0   Data is either unavailable or invalid
     *     1   Data is available and valid
     *         Legal value in [0..1]
     */
    public void setStat( int Stat ) {
        bit.checkUnsignedBitValue( Stat, 1 );
        bit.setUnsigned( m_asterix_data, Stat, 11, 11 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Selected Heading
     *
     * @param SelH :Selected Heading
     *         LSB: 0.703125 deg
     *         Legal value in [-512..511]
     */
    public void setSelH( int SelH ) {
        bit.checkUnsignedBitValue( SelH, 10 );
        bit.setUnsigned( m_asterix_data, SelH, 10, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to zero
     *
     * @return Spare2 :Spare bits set to zero
     *         Legal value in [0..15]
     */
    public int getSpare2() {
        return ( int )bit.getUnsigned( m_asterix_data, 16, 13 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Horizontal Reference Direction
     *
     * @return HRD :Horizontal Reference Direction
     *     0   True North
     *     1   Magnetic North
     *         Legal value in [0..1]
     */
    public int getHRD() {
        return ( int )bit.getUnsigned( m_asterix_data, 12, 12 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Selected Heading Status
     *
     * @return Stat :Selected Heading Status
     *     0   Data is either unavailable or invalid
     *     1   Data is available and valid
     *         Legal value in [0..1]
     */
    public int getStat() {
        return ( int )bit.getUnsigned( m_asterix_data, 11, 11 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Selected Heading
     *
     * @return SelH :Selected Heading
     *         LSB: 0.703125 deg
     *         Legal value in [-512..511]
     */
    public int getSelH() {
        return ( int )bit.getSigned( m_asterix_data, 10, 1 );
    }

}
