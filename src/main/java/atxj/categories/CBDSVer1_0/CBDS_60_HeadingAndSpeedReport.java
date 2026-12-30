
// TYPE: Fixed

package atxj.categories.CBDSVer1_0;

import java.util.Arrays;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.utils.bit;

/**
 * @brief Class CBDS_60_HeadingAndSpeedReport 'Heading and Speed Report'
 *  Heading and Speed Report
 * Note:

 */

public class CBDS_60_HeadingAndSpeedReport implements UapBasedChild<CBDS_60_HeadingAndSpeedReport> {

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
    public CBDS_60_HeadingAndSpeedReport() {
    }

    /**
     * @brief copy constructor
     *
     */
    public CBDS_60_HeadingAndSpeedReport(final CBDS_60_HeadingAndSpeedReport other) {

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
    public CBDS_60_HeadingAndSpeedReport set(final CBDS_60_HeadingAndSpeedReport other) {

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

    // String CBDS_60_HeadingAndSpeedReport::to_string( int ident_chars )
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
     * @brief setter for Heading Status
     *
     * @param HDG_STATUS :Heading Status
     *         Legal value in [0..1]
     */
    public void setHDG_STATUS( int HDG_STATUS ) {
        bit.checkUnsignedBitValue( HDG_STATUS, 1 );
        bit.setUnsigned( m_asterix_data, HDG_STATUS, 64, 64 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Magnetic Heading
     *
     * @param HDG :Magnetic Heading
     *         LSB: 0.17578125 deg
     *         Legal value in [-1024..1023]
     */
    public void setHDG( int HDG ) {
        bit.checkUnsignedBitValue( HDG, 11 );
        bit.setUnsigned( m_asterix_data, HDG, 63, 53 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Indicated Airspeed Status
     *
     * @param IAS_STAT :Indicated Airspeed Status
     *         Legal value in [0..1]
     */
    public void setIAS_STAT( int IAS_STAT ) {
        bit.checkUnsignedBitValue( IAS_STAT, 1 );
        bit.setUnsigned( m_asterix_data, IAS_STAT, 52, 52 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Indicated Airspeed
     *
     * @param IAS :Indicated Airspeed
     *         LSB: 1 kt
     *         Legal value in [0..1023]
     */
    public void setIAS( int IAS ) {
        bit.checkUnsignedBitValue( IAS, 10 );
        bit.setUnsigned( m_asterix_data, IAS, 51, 42 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Mach Speed Status
     *
     * @param MACH_STATUS :Mach Speed Status
     *         Legal value in [0..1]
     */
    public void setMACH_STATUS( int MACH_STATUS ) {
        bit.checkUnsignedBitValue( MACH_STATUS, 1 );
        bit.setUnsigned( m_asterix_data, MACH_STATUS, 41, 41 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Mach Speed
     *
     * @param MACH :Mach Speed
     *         LSB: .004 MACH
     *         Legal value in [0..1023]
     */
    public void setMACH( int MACH ) {
        bit.checkUnsignedBitValue( MACH, 10 );
        bit.setUnsigned( m_asterix_data, MACH, 40, 31 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Barometric Altitude Rate Status
     *
     * @param BAR_STATUS :Barometric Altitude Rate Status
     *         Legal value in [0..1]
     */
    public void setBAR_STATUS( int BAR_STATUS ) {
        bit.checkUnsignedBitValue( BAR_STATUS, 1 );
        bit.setUnsigned( m_asterix_data, BAR_STATUS, 30, 30 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Barometric Altitude Rate
     *
     * @param BAR :Barometric Altitude Rate
     *         LSB: 32 ft/min
     *         Legal value in [-512..511]
     */
    public void setBAR( int BAR ) {
        bit.checkUnsignedBitValue( BAR, 10 );
        bit.setUnsigned( m_asterix_data, BAR, 29, 20 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Inertial Vertical Velocity Status
     *
     * @param IVV_STATUS :Inertial Vertical Velocity Status
     *         Legal value in [0..1]
     */
    public void setIVV_STATUS( int IVV_STATUS ) {
        bit.checkUnsignedBitValue( IVV_STATUS, 1 );
        bit.setUnsigned( m_asterix_data, IVV_STATUS, 19, 19 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Inertial Vertical Velocity
     *
     * @param IVV :Inertial Vertical Velocity
     *         LSB: 32 ft/min
     *         Legal value in [-512..511]
     */
    public void setIVV( int IVV ) {
        bit.checkUnsignedBitValue( IVV, 10 );
        bit.setUnsigned( m_asterix_data, IVV, 18, 9 );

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
     * @brief getter for Heading Status
     *
     * @return HDG_STATUS :Heading Status
     *         Legal value in [0..1]
     */
    public int getHDG_STATUS() {
        return ( int )bit.getUnsigned( m_asterix_data, 64, 64 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Magnetic Heading
     *
     * @return HDG :Magnetic Heading
     *         LSB: 0.17578125 deg
     *         Legal value in [-1024..1023]
     */
    public int getHDG() {
        return ( int )bit.getSigned( m_asterix_data, 63, 53 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Indicated Airspeed Status
     *
     * @return IAS_STAT :Indicated Airspeed Status
     *         Legal value in [0..1]
     */
    public int getIAS_STAT() {
        return ( int )bit.getUnsigned( m_asterix_data, 52, 52 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Indicated Airspeed
     *
     * @return IAS :Indicated Airspeed
     *         LSB: 1 kt
     *         Legal value in [0..1023]
     */
    public int getIAS() {
        return ( int )bit.getUnsigned( m_asterix_data, 51, 42 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Mach Speed Status
     *
     * @return MACH_STATUS :Mach Speed Status
     *         Legal value in [0..1]
     */
    public int getMACH_STATUS() {
        return ( int )bit.getUnsigned( m_asterix_data, 41, 41 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Mach Speed
     *
     * @return MACH :Mach Speed
     *         LSB: .004 MACH
     *         Legal value in [0..1023]
     */
    public int getMACH() {
        return ( int )bit.getUnsigned( m_asterix_data, 40, 31 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Barometric Altitude Rate Status
     *
     * @return BAR_STATUS :Barometric Altitude Rate Status
     *         Legal value in [0..1]
     */
    public int getBAR_STATUS() {
        return ( int )bit.getUnsigned( m_asterix_data, 30, 30 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Barometric Altitude Rate
     *
     * @return BAR :Barometric Altitude Rate
     *         LSB: 32 ft/min
     *         Legal value in [-512..511]
     */
    public int getBAR() {
        return ( int )bit.getSigned( m_asterix_data, 29, 20 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Inertial Vertical Velocity Status
     *
     * @return IVV_STATUS :Inertial Vertical Velocity Status
     *         Legal value in [0..1]
     */
    public int getIVV_STATUS() {
        return ( int )bit.getUnsigned( m_asterix_data, 19, 19 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Inertial Vertical Velocity
     *
     * @return IVV :Inertial Vertical Velocity
     *         LSB: 32 ft/min
     *         Legal value in [-512..511]
     */
    public int getIVV() {
        return ( int )bit.getSigned( m_asterix_data, 18, 9 );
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
