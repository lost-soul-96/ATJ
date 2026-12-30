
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

public class Ci021_RE_1_5SubfieldNAV implements UapBasedChild<Ci021_RE_1_5SubfieldNAV> {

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
    public Ci021_RE_1_5SubfieldNAV() {
    }

    /**
     * @brief copy constructor
     *
     */
    public Ci021_RE_1_5SubfieldNAV(final Ci021_RE_1_5SubfieldNAV other) {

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
    public Ci021_RE_1_5SubfieldNAV set(final Ci021_RE_1_5SubfieldNAV other) {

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

    // String Ci021_RE_1_5SubfieldNAV::to_string( int ident_chars )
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
     * @brief setter for Autopilot
     *
     * @param AP :Autopilot
     *     0   Autopilot not engaged
     *     1   Autopilot engaged
     *         Legal value in [0..1]
     */
    public void setAP( int AP ) {
        bit.checkUnsignedBitValue( AP, 1 );
        bit.setUnsigned( m_asterix_data, AP, 8, 8 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for VNAV (Vertical Navigation)
     *
     * @param VN :VNAV (Vertical Navigation)
     *     0   VNAV not active
     *     1   VNAV active
     *         Legal value in [0..1]
     */
    public void setVN( int VN ) {
        bit.checkUnsignedBitValue( VN, 1 );
        bit.setUnsigned( m_asterix_data, VN, 7, 7 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Altitude Hold
     *
     * @param AH :Altitude Hold
     *     0   Altitude Hold not engaged
     *     1   Altitude Hold engaged
     *         Legal value in [0..1]
     */
    public void setAH( int AH ) {
        bit.checkUnsignedBitValue( AH, 1 );
        bit.setUnsigned( m_asterix_data, AH, 6, 6 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Approach Mode
     *
     * @param AM :Approach Mode
     *     0   Approach Mode not active
     *     1   Approach Mode active
     *         Legal value in [0..1]
     */
    public void setAM( int AM ) {
        bit.checkUnsignedBitValue( AM, 1 );
        bit.setUnsigned( m_asterix_data, AM, 5, 5 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Spare bits set to zero
     *
     * @param Spare3 :Spare bits set to zero
     *         Legal value in [0..15]
     */
    public void setSpare3( int Spare3 ) {
        bit.checkUnsignedBitValue( Spare3, 4 );
        bit.setUnsigned( m_asterix_data, Spare3, 4, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Autopilot
     *
     * @return AP :Autopilot
     *     0   Autopilot not engaged
     *     1   Autopilot engaged
     *         Legal value in [0..1]
     */
    public int getAP() {
        return ( int )bit.getUnsigned( m_asterix_data, 8, 8 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for VNAV (Vertical Navigation)
     *
     * @return VN :VNAV (Vertical Navigation)
     *     0   VNAV not active
     *     1   VNAV active
     *         Legal value in [0..1]
     */
    public int getVN() {
        return ( int )bit.getUnsigned( m_asterix_data, 7, 7 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Altitude Hold
     *
     * @return AH :Altitude Hold
     *     0   Altitude Hold not engaged
     *     1   Altitude Hold engaged
     *         Legal value in [0..1]
     */
    public int getAH() {
        return ( int )bit.getUnsigned( m_asterix_data, 6, 6 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Approach Mode
     *
     * @return AM :Approach Mode
     *     0   Approach Mode not active
     *     1   Approach Mode active
     *         Legal value in [0..1]
     */
    public int getAM() {
        return ( int )bit.getUnsigned( m_asterix_data, 5, 5 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to zero
     *
     * @return Spare3 :Spare bits set to zero
     *         Legal value in [0..15]
     */
    public int getSpare3() {
        return ( int )bit.getUnsigned( m_asterix_data, 4, 1 );
    }

}
