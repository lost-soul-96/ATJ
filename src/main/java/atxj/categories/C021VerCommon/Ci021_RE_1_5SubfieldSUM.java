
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

public class Ci021_RE_1_5SubfieldSUM implements UapBasedChild<Ci021_RE_1_5SubfieldSUM> {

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
    public Ci021_RE_1_5SubfieldSUM() {
    }

    /**
     * @brief copy constructor
     *
     */
    public Ci021_RE_1_5SubfieldSUM(final Ci021_RE_1_5SubfieldSUM other) {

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
    public Ci021_RE_1_5SubfieldSUM set(final Ci021_RE_1_5SubfieldSUM other) {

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

    // String Ci021_RE_1_5SubfieldSUM::to_string( int ident_chars )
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
     * @brief setter for Mode 5 interrogation
     *
     * @param M5 :Mode 5 interrogation
     *     0   No Mode 5 interrogation
     *     1   Mode 5 interrogation
     *         Legal value in [0..1]
     */
    public void setM5( int M5 ) {
        bit.checkUnsignedBitValue( M5, 1 );
        bit.setUnsigned( m_asterix_data, M5, 8, 8 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Authenticated Mode 5 ID
     *
     * @param ID :Authenticated Mode 5 ID
     *     0   No authenticated Mode 5 ID reply/report
     *     1   Authenticated Mode 5 ID reply/report
     *         Legal value in [0..1]
     */
    public void setID( int ID ) {
        bit.checkUnsignedBitValue( ID, 1 );
        bit.setUnsigned( m_asterix_data, ID, 7, 7 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Authenticated Mode 5 Data reply or Report
     *
     * @param DA :Authenticated Mode 5 Data reply or Report
     *     0   No authenticated Mode 5 Data reply or Report
     *     1   Authenticated Mode 5 Data reply or Report
     *         Legal value in [0..1]
     */
    public void setDA( int DA ) {
        bit.checkUnsignedBitValue( DA, 1 );
        bit.setUnsigned( m_asterix_data, DA, 6, 6 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Mode 1 code
     *
     * @param M1 :Mode 1 code
     *     0   Mode 1 code not present or not from Mode 5 reply/report
     *     1   Mode 1 code from Mode 5 reply/report
     *         Legal value in [0..1]
     */
    public void setM1( int M1 ) {
        bit.checkUnsignedBitValue( M1, 1 );
        bit.setUnsigned( m_asterix_data, M1, 5, 5 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Mode 2 code
     *
     * @param M2 :Mode 2 code
     *     0   Mode 2 code not present or not from Mode 5 reply/report
     *     1   Mode 2 code from Mode 5 reply/report
     *         Legal value in [0..1]
     */
    public void setM2( int M2 ) {
        bit.checkUnsignedBitValue( M2, 1 );
        bit.setUnsigned( m_asterix_data, M2, 4, 4 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Mode 3 code
     *
     * @param M3 :Mode 3 code
     *     0   Mode 3 code not present or not from Mode 5 reply/report
     *     1   Mode 3 code from Mode 5 reply/report
     *         Legal value in [0..1]
     */
    public void setM3( int M3 ) {
        bit.checkUnsignedBitValue( M3, 1 );
        bit.setUnsigned( m_asterix_data, M3, 3, 3 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Flight Level
     *
     * @param MC :Flight Level
     *     0   Flight level not present or not from Mode 5 reply/report
     *     1   Flight level from Mode 5 reply/report
     *         Legal value in [0..1]
     */
    public void setMC( int MC ) {
        bit.checkUnsignedBitValue( MC, 1 );
        bit.setUnsigned( m_asterix_data, MC, 2, 2 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Position from Mode 5 Report
     *
     * @param PO :Position from Mode 5 Report
     *     0   Position not from Mode 5 report (ADS-B report)
     *     1   Position from Mode 5 report
     *         Legal value in [0..1]
     */
    public void setPO( int PO ) {
        bit.checkUnsignedBitValue( PO, 1 );
        bit.setUnsigned( m_asterix_data, PO, 1, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Mode 5 interrogation
     *
     * @return M5 :Mode 5 interrogation
     *     0   No Mode 5 interrogation
     *     1   Mode 5 interrogation
     *         Legal value in [0..1]
     */
    public int getM5() {
        return ( int )bit.getUnsigned( m_asterix_data, 8, 8 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Authenticated Mode 5 ID
     *
     * @return ID :Authenticated Mode 5 ID
     *     0   No authenticated Mode 5 ID reply/report
     *     1   Authenticated Mode 5 ID reply/report
     *         Legal value in [0..1]
     */
    public int getID() {
        return ( int )bit.getUnsigned( m_asterix_data, 7, 7 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Authenticated Mode 5 Data reply or Report
     *
     * @return DA :Authenticated Mode 5 Data reply or Report
     *     0   No authenticated Mode 5 Data reply or Report
     *     1   Authenticated Mode 5 Data reply or Report
     *         Legal value in [0..1]
     */
    public int getDA() {
        return ( int )bit.getUnsigned( m_asterix_data, 6, 6 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Mode 1 code
     *
     * @return M1 :Mode 1 code
     *     0   Mode 1 code not present or not from Mode 5 reply/report
     *     1   Mode 1 code from Mode 5 reply/report
     *         Legal value in [0..1]
     */
    public int getM1() {
        return ( int )bit.getUnsigned( m_asterix_data, 5, 5 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Mode 2 code
     *
     * @return M2 :Mode 2 code
     *     0   Mode 2 code not present or not from Mode 5 reply/report
     *     1   Mode 2 code from Mode 5 reply/report
     *         Legal value in [0..1]
     */
    public int getM2() {
        return ( int )bit.getUnsigned( m_asterix_data, 4, 4 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Mode 3 code
     *
     * @return M3 :Mode 3 code
     *     0   Mode 3 code not present or not from Mode 5 reply/report
     *     1   Mode 3 code from Mode 5 reply/report
     *         Legal value in [0..1]
     */
    public int getM3() {
        return ( int )bit.getUnsigned( m_asterix_data, 3, 3 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Flight Level
     *
     * @return MC :Flight Level
     *     0   Flight level not present or not from Mode 5 reply/report
     *     1   Flight level from Mode 5 reply/report
     *         Legal value in [0..1]
     */
    public int getMC() {
        return ( int )bit.getUnsigned( m_asterix_data, 2, 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Position from Mode 5 Report
     *
     * @return PO :Position from Mode 5 Report
     *     0   Position not from Mode 5 report (ADS-B report)
     *     1   Position from Mode 5 report
     *         Legal value in [0..1]
     */
    public int getPO() {
        return ( int )bit.getUnsigned( m_asterix_data, 1, 1 );
    }

}
