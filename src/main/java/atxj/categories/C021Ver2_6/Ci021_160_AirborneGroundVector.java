
// TYPE: Fixed

package atxj.categories.C021Ver2_6;

import java.util.Arrays;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.utils.bit;

/**
 * @brief Class Ci021_160_AirborneGroundVector 'Airborne Ground Vector'
 *  Ground Speed and Track Angle elements of Airborne Ground Vector.
 * Note:
1. The RE-Bit, if set, indicates that the value to be transmitted is beyond the range defined for this specific data item and the applied technology. In this case the Ground Speed contains the maximum value that can be downloaded from the aircraft avionics and the RE- bit indicates that the actual value is greater than the value contained in the field.
2. The Surface Ground Vector format is defined in the Reserved Expansion Field in the subfield SGV.
 */

public class Ci021_160_AirborneGroundVector implements UapBasedChild<Ci021_160_AirborneGroundVector> {

    static final private int SIZE = 4;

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
    public Ci021_160_AirborneGroundVector() {
    }

    /**
     * @brief copy constructor
     *
     */
    public Ci021_160_AirborneGroundVector(final Ci021_160_AirborneGroundVector other) {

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
    public Ci021_160_AirborneGroundVector set(final Ci021_160_AirborneGroundVector other) {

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

    // String Ci021_160_AirborneGroundVector::to_string( int ident_chars )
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
     * @brief setter for Range Exceeded Indicator
     *
     * @param RE :Range Exceeded Indicator
     *     0   Value in defined range
     *     1   Value exceeds defined range
     *         Legal value in [0..1]
     */
    public void setRE( int RE ) {
        bit.checkUnsignedBitValue( RE, 1 );
        bit.setUnsigned( m_asterix_data, RE, 32, 32 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Ground Speed Referenced to WGS-84
     *
     * @param GS :Ground Speed Referenced to WGS-84
     *         LSB: 0.00006103515625 NM/s
     *         Legal value in [0..32767]
     */
    public void setGS( int GS ) {
        bit.checkUnsignedBitValue( GS, 15 );
        bit.setUnsigned( m_asterix_data, GS, 31, 17 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Track Angle Clockwise Reference to True North
     *
     * @param TA :Track Angle Clockwise Reference to True North
     *         LSB: 0.0054931640625 deg
     *         Legal value in [0..65535]
     */
    public void setTA( int TA ) {
        bit.checkUnsignedBitValue( TA, 16 );
        bit.setUnsigned( m_asterix_data, TA, 16, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Range Exceeded Indicator
     *
     * @return RE :Range Exceeded Indicator
     *     0   Value in defined range
     *     1   Value exceeds defined range
     *         Legal value in [0..1]
     */
    public int getRE() {
        return ( int )bit.getUnsigned( m_asterix_data, 32, 32 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Ground Speed Referenced to WGS-84
     *
     * @return GS :Ground Speed Referenced to WGS-84
     *         LSB: 0.00006103515625 NM/s
     *         Legal value in [0..32767]
     */
    public int getGS() {
        return ( int )bit.getUnsigned( m_asterix_data, 31, 17 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Track Angle Clockwise Reference to True North
     *
     * @return TA :Track Angle Clockwise Reference to True North
     *         LSB: 0.0054931640625 deg
     *         Legal value in [0..65535]
     */
    public int getTA() {
        return ( int )bit.getUnsigned( m_asterix_data, 16, 1 );
    }

}
