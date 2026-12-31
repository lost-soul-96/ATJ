
// TYPE: Fixed

package atxj.categories.CBDSVer1_0;

import java.util.Arrays;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.utils.bit;

/**
 * @brief Class CBDS_40_SelectedVerticalIntention 'Selected vertical intention'
 *  Selected vertical intention
 * Note:

 */

public class CBDS_40_SelectedVerticalIntention implements UapBasedChild<CBDS_40_SelectedVerticalIntention> {

    static final private int SIZE = 8;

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
    public CBDS_40_SelectedVerticalIntention() {
    }

    /**
     * @brief copy constructor
     *
     */
    public CBDS_40_SelectedVerticalIntention(final CBDS_40_SelectedVerticalIntention other) {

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
    public CBDS_40_SelectedVerticalIntention set(final CBDS_40_SelectedVerticalIntention other) {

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

    // String CBDS_40_SelectedVerticalIntention::to_string( int ident_chars )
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
     * @brief setter for MCP Altitude Status
     *
     * @param McpAltStatus :MCP Altitude Status
     *         Legal value in [0..1]
     */
    public void setMcpAltStatus( int McpAltStatus ) {
        bit.checkUnsignedBitValue( McpAltStatus, 1 );
        bit.setUnsigned( m_asterix_data, McpAltStatus, 64, 64 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for MCP/FCU Selected Altitude
     *
     * @param McpAlt :MCP/FCU Selected Altitude
     *         LSB: 16 ft
     *         Legal value in [0..4095]
     */
    public void setMcpAlt( int McpAlt ) {
        bit.checkUnsignedBitValue( McpAlt, 12 );
        bit.setUnsigned( m_asterix_data, McpAlt, 63, 52 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for FMS Altitude Status
     *
     * @param FmsAltStatus :FMS Altitude Status
     *         Legal value in [0..1]
     */
    public void setFmsAltStatus( int FmsAltStatus ) {
        bit.checkUnsignedBitValue( FmsAltStatus, 1 );
        bit.setUnsigned( m_asterix_data, FmsAltStatus, 51, 51 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for FMS Selected Altitude
     *
     * @param FmsAlt :FMS Selected Altitude
     *         LSB: 16 ft
     *         Legal value in [0..4095]
     */
    public void setFmsAlt( int FmsAlt ) {
        bit.checkUnsignedBitValue( FmsAlt, 12 );
        bit.setUnsigned( m_asterix_data, FmsAlt, 50, 39 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Barometric Pressure Status
     *
     * @param BpStatus :Barometric Pressure Status
     *         Legal value in [0..1]
     */
    public void setBpStatus( int BpStatus ) {
        bit.checkUnsignedBitValue( BpStatus, 1 );
        bit.setUnsigned( m_asterix_data, BpStatus, 38, 38 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Barometric Pressure
     *
     * @param BP :Barometric Pressure
     *         LSB: 0.1 mb
     *         Legal value in [0..4095]
     */
    public void setBP( int BP ) {
        bit.checkUnsignedBitValue( BP, 12 );
        bit.setUnsigned( m_asterix_data, BP, 37, 26 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Reserved 1
     *
     * @param res1 :Reserved 1
     *         Legal value in [0..255]
     */
    public void setres1( int res1 ) {
        bit.checkUnsignedBitValue( res1, 8 );
        bit.setUnsigned( m_asterix_data, res1, 25, 18 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Status of MCP/FCU Mode Bits
     *
     * @param ModeStatus :Status of MCP/FCU Mode Bits
     *         Legal value in [0..1]
     */
    public void setModeStatus( int ModeStatus ) {
        bit.checkUnsignedBitValue( ModeStatus, 1 );
        bit.setUnsigned( m_asterix_data, ModeStatus, 17, 17 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for VNAV Mode
     *
     * @param VNAV :VNAV Mode
     *     0   Not active
     *     1   Active
     *         Legal value in [0..1]
     */
    public void setVNAV( int VNAV ) {
        bit.checkUnsignedBitValue( VNAV, 1 );
        bit.setUnsigned( m_asterix_data, VNAV, 16, 16 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for ALT HOLD Mode
     *
     * @param AltHold :ALT HOLD Mode
     *     0   Not active
     *     1   Active
     *         Legal value in [0..1]
     */
    public void setAltHold( int AltHold ) {
        bit.checkUnsignedBitValue( AltHold, 1 );
        bit.setUnsigned( m_asterix_data, AltHold, 15, 15 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for APPROACH Mode
     *
     * @param APP :APPROACH Mode
     *     0   Not active
     *     1   Active
     *         Legal value in [0..1]
     */
    public void setAPP( int APP ) {
        bit.checkUnsignedBitValue( APP, 1 );
        bit.setUnsigned( m_asterix_data, APP, 14, 14 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Reserved 2
     *
     * @param res2 :Reserved 2
     *         Legal value in [0..3]
     */
    public void setres2( int res2 ) {
        bit.checkUnsignedBitValue( res2, 2 );
        bit.setUnsigned( m_asterix_data, res2, 13, 12 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Status of Target ALT source bits
     *
     * @param TargetAltStatus :Status of Target ALT source bits
     *     0   No source information provided
     *     1   Source information deliberately provided
     *         Legal value in [0..1]
     */
    public void setTargetAltStatus( int TargetAltStatus ) {
        bit.checkUnsignedBitValue( TargetAltStatus, 1 );
        bit.setUnsigned( m_asterix_data, TargetAltStatus, 11, 11 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Target ALT source
     *
     * @param TargetAltSource :Target ALT source
     *     0   Unknown
     *     1   Aircraft Altitude
     *     2   FCU/MCP selected altitude
     *     3   FMS selected altitude
     *         Legal value in [0..3]
     */
    public void setTargetAltSource( int TargetAltSource ) {
        bit.checkUnsignedBitValue( TargetAltSource, 2 );
        bit.setUnsigned( m_asterix_data, TargetAltSource, 10, 9 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for BDS register
     *
     * @param BDS :BDS register
     *         Legal value in [0..255]
     */
    public void setBDS( int BDS ) {
        bit.checkUnsignedBitValue( BDS, 8 );
        bit.setUnsigned( m_asterix_data, BDS, 8, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for MCP Altitude Status
     *
     * @return McpAltStatus :MCP Altitude Status
     *         Legal value in [0..1]
     */
    public int getMcpAltStatus() {
        return ( int )bit.getUnsigned( m_asterix_data, 64, 64 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for MCP/FCU Selected Altitude
     *
     * @return McpAlt :MCP/FCU Selected Altitude
     *         LSB: 16 ft
     *         Legal value in [0..4095]
     */
    public int getMcpAlt() {
        return ( int )bit.getUnsigned( m_asterix_data, 63, 52 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for FMS Altitude Status
     *
     * @return FmsAltStatus :FMS Altitude Status
     *         Legal value in [0..1]
     */
    public int getFmsAltStatus() {
        return ( int )bit.getUnsigned( m_asterix_data, 51, 51 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for FMS Selected Altitude
     *
     * @return FmsAlt :FMS Selected Altitude
     *         LSB: 16 ft
     *         Legal value in [0..4095]
     */
    public int getFmsAlt() {
        return ( int )bit.getUnsigned( m_asterix_data, 50, 39 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Barometric Pressure Status
     *
     * @return BpStatus :Barometric Pressure Status
     *         Legal value in [0..1]
     */
    public int getBpStatus() {
        return ( int )bit.getUnsigned( m_asterix_data, 38, 38 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Barometric Pressure
     *
     * @return BP :Barometric Pressure
     *         LSB: 0.1 mb
     *         Legal value in [0..4095]
     */
    public int getBP() {
        return ( int )bit.getUnsigned( m_asterix_data, 37, 26 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Reserved 1
     *
     * @return res1 :Reserved 1
     *         Legal value in [0..255]
     */
    public int getres1() {
        return ( int )bit.getUnsigned( m_asterix_data, 25, 18 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Status of MCP/FCU Mode Bits
     *
     * @return ModeStatus :Status of MCP/FCU Mode Bits
     *         Legal value in [0..1]
     */
    public int getModeStatus() {
        return ( int )bit.getUnsigned( m_asterix_data, 17, 17 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for VNAV Mode
     *
     * @return VNAV :VNAV Mode
     *     0   Not active
     *     1   Active
     *         Legal value in [0..1]
     */
    public int getVNAV() {
        return ( int )bit.getUnsigned( m_asterix_data, 16, 16 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for ALT HOLD Mode
     *
     * @return AltHold :ALT HOLD Mode
     *     0   Not active
     *     1   Active
     *         Legal value in [0..1]
     */
    public int getAltHold() {
        return ( int )bit.getUnsigned( m_asterix_data, 15, 15 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for APPROACH Mode
     *
     * @return APP :APPROACH Mode
     *     0   Not active
     *     1   Active
     *         Legal value in [0..1]
     */
    public int getAPP() {
        return ( int )bit.getUnsigned( m_asterix_data, 14, 14 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Reserved 2
     *
     * @return res2 :Reserved 2
     *         Legal value in [0..3]
     */
    public int getres2() {
        return ( int )bit.getUnsigned( m_asterix_data, 13, 12 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Status of Target ALT source bits
     *
     * @return TargetAltStatus :Status of Target ALT source bits
     *     0   No source information provided
     *     1   Source information deliberately provided
     *         Legal value in [0..1]
     */
    public int getTargetAltStatus() {
        return ( int )bit.getUnsigned( m_asterix_data, 11, 11 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Target ALT source
     *
     * @return TargetAltSource :Target ALT source
     *     0   Unknown
     *     1   Aircraft Altitude
     *     2   FCU/MCP selected altitude
     *     3   FMS selected altitude
     *         Legal value in [0..3]
     */
    public int getTargetAltSource() {
        return ( int )bit.getUnsigned( m_asterix_data, 10, 9 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for BDS register
     *
     * @return BDS :BDS register
     *         Legal value in [0..255]
     */
    public int getBDS() {
        return ( int )bit.getUnsigned( m_asterix_data, 8, 1 );
    }

}
