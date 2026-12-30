
// TYPE: Fixed

package atxj.categories.C010Ver1_1;

import java.util.Arrays;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.utils.bit;

/**
 * @brief Class Ci010_060_Mode3ACodeInOctalRepresentation 'Mode-3/A Code in Octal Representation'
 *  Mode-3/A code converted into octal representation.
 * Note:

 */

public class Ci010_060_Mode3ACodeInOctalRepresentation implements UapBasedChild<Ci010_060_Mode3ACodeInOctalRepresentation> {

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
    public Ci010_060_Mode3ACodeInOctalRepresentation() {
    }

    /**
     * @brief copy constructor
     *
     */
    public Ci010_060_Mode3ACodeInOctalRepresentation(final Ci010_060_Mode3ACodeInOctalRepresentation other) {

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
    public Ci010_060_Mode3ACodeInOctalRepresentation set(final Ci010_060_Mode3ACodeInOctalRepresentation other) {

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

    // String Ci010_060_Mode3ACodeInOctalRepresentation::to_string( int ident_chars )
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
     * @brief setter for V
     *
     * @param V :V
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
     * @brief setter for G
     *
     * @param G :G
     *     0   Default
     *     1   Garbled code
     *         Legal value in [0..1]
     */
    public void setG( int G ) {
        bit.checkUnsignedBitValue( G, 1 );
        bit.setUnsigned( m_asterix_data, G, 15, 15 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for L
     *
     * @param L :L
     *     0   Mode-2 code derived from the reply of the transponder
     *     1   Smoothed Mode-2 code as provided by a local tracker n
     *         Legal value in [0..1]
     */
    public void setL( int L ) {
        bit.checkUnsignedBitValue( L, 1 );
        bit.setUnsigned( m_asterix_data, L, 14, 14 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Spare bit set to 0
     *
     * @param Spare1 :Spare bit set to 0
     *         Legal value in [0..1]
     */
    public void setSpare1( int Spare1 ) {
        bit.checkUnsignedBitValue( Spare1, 1 );
        bit.setUnsigned( m_asterix_data, Spare1, 13, 13 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Mode-3/A reply in octal representation
     *
     * @param Mode3A :Mode-3/A reply in octal representation
     *         Legal value in [0..4095]
     */
    public void setMode3A( int Mode3A ) {
        bit.checkUnsignedBitValue( Mode3A, 12 );
        bit.setUnsigned( m_asterix_data, Mode3A, 12, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for V
     *
     * @return V :V
     *     0   Code validated
     *     1   Code not validated
     *         Legal value in [0..1]
     */
    public int getV() {
        return ( int )bit.getUnsigned( m_asterix_data, 16, 16 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for G
     *
     * @return G :G
     *     0   Default
     *     1   Garbled code
     *         Legal value in [0..1]
     */
    public int getG() {
        return ( int )bit.getUnsigned( m_asterix_data, 15, 15 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for L
     *
     * @return L :L
     *     0   Mode-2 code derived from the reply of the transponder
     *     1   Smoothed Mode-2 code as provided by a local tracker n
     *         Legal value in [0..1]
     */
    public int getL() {
        return ( int )bit.getUnsigned( m_asterix_data, 14, 14 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bit set to 0
     *
     * @return Spare1 :Spare bit set to 0
     *         Legal value in [0..1]
     */
    public int getSpare1() {
        return ( int )bit.getUnsigned( m_asterix_data, 13, 13 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Mode-3/A reply in octal representation
     *
     * @return Mode3A :Mode-3/A reply in octal representation
     *         Legal value in [0..4095]
     */
    public int getMode3A() {
        return ( int )bit.getUnsigned( m_asterix_data, 12, 1 );
    }

}
