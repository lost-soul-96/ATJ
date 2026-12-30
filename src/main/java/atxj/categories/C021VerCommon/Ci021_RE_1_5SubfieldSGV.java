
// TYPE Variable

package atxj.categories.C021VerCommon;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.utils.bit;
import atxj.utils.variableFixedItem;

/**
 * @brief Class Ci021_RE_1_5_ReservedExpansionField 'Reserved Expansion Field'
 *  Reserved Expansion Field of ASTERIX Cat 021 (ADS-B Reports), Edition 1.5
 * Note:

 */

public class Ci021_RE_1_5SubfieldSGV implements UapBasedChild<Ci021_RE_1_5SubfieldSGV> {

    // index of the last m_asterix_data touched with a setXXX
    protected int m_last_m_asterix_data_set = 0;

    protected UapBasedParent m_parent = null;
    protected int m_frn = 0xff;

    protected variableFixedItem[] m_setter = new variableFixedItem[] {
        /**
        * Data structure Fixed #5
        * STP: Aircraft stopped
        *      Bits 16-16
        * HTS: Heading/Ground Track
        *      Bits 15-15
        * HTT: Heading/Ground data
        *      Bits 14-14
        * HRD: SGV Horizontal Reference Direction
        *      Bits 13-13
        * GSS: Ground Speed
        *      Bits 12-2
        * FX1: Extension indicator
        *      Bits 1-1
        */
        new variableFixedItem(2),
        /**
         * Data structure Fixed #6
         * HGT: Heading/Ground Track information
         *      Bits 8-2
         * FX2: Extension indicator
         *      Bits 1-1
         */
        new variableFixedItem(1)
    };

    private void setEmpty() {
        if (m_parent != null)
            m_parent.resetFRN(m_frn);
    }

    private void setFull() {
        if (m_parent != null)
            m_parent.setFRN(m_frn);
    }

    /**
     * @brief class constructor
     *
     */
    public Ci021_RE_1_5SubfieldSGV() {
    }

    public void clear() {
        m_last_m_asterix_data_set = 0;

        for ( int inx =0; inx < m_setter.length; inx++ )
            m_setter[inx].clear();

        setEmpty();
    }

    public boolean isEmpty() {
        // is empty if nobody made a setXXX
        return ( m_last_m_asterix_data_set == 0 );
    }

    /**
     * @brief copy constructor
     *
     */
    public Ci021_RE_1_5SubfieldSGV(final Ci021_RE_1_5SubfieldSGV other) {

        m_last_m_asterix_data_set = other.m_last_m_asterix_data_set;

        for (int inx = 0; inx < m_setter.length; inx++) {
            m_setter[inx].set(other.m_setter[inx]);
        }

        if (!other.isEmpty())
            setFull();
    }

    /**
     * @brief assignment
     *
     */
    public Ci021_RE_1_5SubfieldSGV set(final Ci021_RE_1_5SubfieldSGV other) {

        if ( this == other )
            return this;

        m_last_m_asterix_data_set = other.m_last_m_asterix_data_set;

        for ( int inx = 0; inx < m_setter.length; inx++ )
            m_setter[inx].set(other.m_setter[inx]);

        if ( other.isEmpty() )
            setEmpty();
        else
            setFull();

        return this;
    }

    /**
      * @brief write the class data into an output string
      *
      * @param output_stream: string where the object shall written to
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
        for ( int inx = 0; inx < m_last_m_asterix_data_set; inx++ ) {
            int result = m_setter[inx].serialize(output_stream);
            if (result < 0) {
                // no enough space to copy this item
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        // Compute the size of moved octets
        return (output_stream.count() - marked_position);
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
     *          >=0        : number of bytes red from the input stream
     *         -1 Overflow: reached the end of input string
     */
    public int unserialize(AtxjArrayInputStream input_stream) {

        if (!isUAPSetOrEmpty(m_frn))
            return 0;

        int marked_position = input_stream.count();

        clear();

        for ( int inx = 0; inx < m_setter.length; inx++ ) {

            // get the item at index inx
            variableFixedItem item = m_setter[inx];
            int result = item.unserialize(input_stream);

            if (result < 0) {
                // no space left ==> rollback
                input_stream.rollback(marked_position);
                return -1;
            }

            m_last_m_asterix_data_set = inx + 1;

            if (!item.isFXSet())
                break;

        }

        setFull();

        // return the number of octets used
        return ( input_stream.count() - marked_position );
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

    private void setFX(int fx_index) {

        if (m_last_m_asterix_data_set < fx_index + 1)
            m_last_m_asterix_data_set = fx_index + 1;

        if (fx_index == 0) {
            setFull();
            return;
        }

        if (m_setter[fx_index - 1].isFXSet() == false) {
            bit.setUnsigned(m_setter[fx_index - 1].m_asterix_data, 1, 1, 1);
            setFX(fx_index - 1);
        }
    }

    //////////////////////////////////////////////////////////////

    // String Ci021_RE_1_5SubfieldSGV::to_string( int ident_chars )
    // {
    // String to_be_written;
    // String identation(ident_chars * 3, ' ');
    //
    // // CLASS_PRINTER
    // return to_be_written;
    // }

//////////////////////////////////////////////////////////////
//////////////////////////////////////////////////////////////
// END PIMPL CLASS
//////////////////////////////////////////////////////////////
//////////////////////////////////////////////////////////////

    //////////////////////////////////////////////////////////////

    /**
     * @brief setter for Aircraft stopped
     *
     * @param STP :Aircraft stopped
     *     0   Aircraft has not stopped
     *     1   Aircraft has stopped
     *         Legal value in [0..1]
     */
    public void setSTP( int STP ) {
        bit.checkUnsignedBitValue( STP, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, STP, 16, 16 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Heading/Ground Track
     *
     * @param HTS :Heading/Ground Track
     *     0   Heading/Ground Track is not valid
     *     1   Heading/Ground Track is valid
     *         Legal value in [0..1]
     */
    public void setHTS( int HTS ) {
        bit.checkUnsignedBitValue( HTS, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, HTS, 15, 15 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Heading/Ground data
     *
     * @param HTT :Heading/Ground data
     *     0   Heading data provided
     *     1   Ground Track provided
     *         Legal value in [0..1]
     */
    public void setHTT( int HTT ) {
        bit.checkUnsignedBitValue( HTT, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, HTT, 14, 14 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for SGV Horizontal Reference Direction
     *
     * @param HRD :SGV Horizontal Reference Direction
     *     0   True North
     *     1   Magnetic North
     *         Legal value in [0..1]
     */
    public void setHRD( int HRD ) {
        bit.checkUnsignedBitValue( HRD, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, HRD, 13, 13 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Ground Speed
     *
     * @param GSS :Ground Speed
     *         LSB: 0.125 kt
     *         Legal value in [0..2047]
     */
    public void setGSS( int GSS ) {
        bit.checkUnsignedBitValue( GSS, 11 );
        bit.setUnsigned( m_setter[0].m_asterix_data, GSS, 12, 2 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Heading/Ground Track information
     *
     * @param HGT :Heading/Ground Track information
     *         LSB: 2.8125 deg
     *         Legal value in [0..127]
     */
    public void setHGT( int HGT ) {
        bit.checkUnsignedBitValue( HGT, 7 );
        bit.setUnsigned( m_setter[1].m_asterix_data, HGT, 8, 2 );
        setFX( 1 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Aircraft stopped
     *
     * @return STP :Aircraft stopped
     *     0   Aircraft has not stopped
     *     1   Aircraft has stopped
     *         Legal value in [0..1]
     */
    public int getSTP() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 16, 16 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Heading/Ground Track
     *
     * @return HTS :Heading/Ground Track
     *     0   Heading/Ground Track is not valid
     *     1   Heading/Ground Track is valid
     *         Legal value in [0..1]
     */
    public int getHTS() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 15, 15 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Heading/Ground data
     *
     * @return HTT :Heading/Ground data
     *     0   Heading data provided
     *     1   Ground Track provided
     *         Legal value in [0..1]
     */
    public int getHTT() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 14, 14 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for SGV Horizontal Reference Direction
     *
     * @return HRD :SGV Horizontal Reference Direction
     *     0   True North
     *     1   Magnetic North
     *         Legal value in [0..1]
     */
    public int getHRD() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 13, 13 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Ground Speed
     *
     * @return GSS :Ground Speed
     *         LSB: 0.125 kt
     *         Legal value in [0..2047]
     */
    public int getGSS() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 12, 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Extension indicator
     *
     * @return FX1 :Extension indicator
     *     0   no extension
     *     1   extension
     *         Legal value in [0..1]
     */
    public boolean isFX1Set() {
        return (bit.getUnsigned( m_setter[0].m_asterix_data, 1, 1 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Heading/Ground Track information
     *
     * @return HGT :Heading/Ground Track information
     *         LSB: 2.8125 deg
     *         Legal value in [0..127]
     */
    public int getHGT() {
        return ( int )bit.getUnsigned( m_setter[1].m_asterix_data, 8, 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Extension indicator
     *
     * @return FX2 :Extension indicator
     *     0   no extension
     *     1   extension
     *         Legal value in [0..1]
     */
    public boolean isFX2Set() {
        return (bit.getUnsigned( m_setter[1].m_asterix_data, 1, 1 ) != 0);
    }

}
