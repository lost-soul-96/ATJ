
// TYPE: Fixed

package atxj.categories.CBDSVer1_0;

import java.util.Arrays;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.utils.bit;

/**
 * @brief Class CBDS_50_TrackAndTurnReport 'Track and turn report'
 *  Track and turn report
 * Note:

 */

public class CBDS_50_TrackAndTurnReport implements UapBasedChild<CBDS_50_TrackAndTurnReport> {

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
    public CBDS_50_TrackAndTurnReport() {
    }

    /**
     * @brief copy constructor
     *
     */
    public CBDS_50_TrackAndTurnReport(final CBDS_50_TrackAndTurnReport other) {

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
    public CBDS_50_TrackAndTurnReport set(final CBDS_50_TrackAndTurnReport other) {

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

    // String CBDS_50_TrackAndTurnReport::to_string( int ident_chars )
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
     * @brief setter for Roll Angle Status
     *
     * @param RA_STATUS :Roll Angle Status
     *         Legal value in [0..1]
     */
    public void setRA_STATUS( int RA_STATUS ) {
        bit.checkUnsignedBitValue( RA_STATUS, 1 );
        bit.setUnsigned( m_asterix_data, RA_STATUS, 64, 64 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Roll Angle
     *
     * @param RA :Roll Angle
     *         LSB: 0.17578125 deg
     *         Legal value in [-512..511]
     */
    public void setRA( int RA ) {
        bit.checkUnsignedBitValue( RA, 10 );
        bit.setUnsigned( m_asterix_data, RA, 63, 54 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for True Track Angle Status
     *
     * @param TTA_STATUS :True Track Angle Status
     *         Legal value in [0..1]
     */
    public void setTTA_STATUS( int TTA_STATUS ) {
        bit.checkUnsignedBitValue( TTA_STATUS, 1 );
        bit.setUnsigned( m_asterix_data, TTA_STATUS, 53, 53 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for True Track Angle
     *
     * @param TTA :True Track Angle
     *         LSB: 0.17578125 deg
     *         Legal value in [-1024..1023]
     */
    public void setTTA( int TTA ) {
        bit.checkUnsignedBitValue( TTA, 11 );
        bit.setUnsigned( m_asterix_data, TTA, 52, 42 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Ground Speed Status
     *
     * @param GS_STATUS :Ground Speed Status
     *         Legal value in [0..1]
     */
    public void setGS_STATUS( int GS_STATUS ) {
        bit.checkUnsignedBitValue( GS_STATUS, 1 );
        bit.setUnsigned( m_asterix_data, GS_STATUS, 41, 41 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Ground Speed
     *
     * @param GS :Ground Speed
     *         LSB: 2 kt
     *         Legal value in [0..1023]
     */
    public void setGS( int GS ) {
        bit.checkUnsignedBitValue( GS, 10 );
        bit.setUnsigned( m_asterix_data, GS, 40, 31 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Track Angle Rate Status
     *
     * @param TAR_STATUS :Track Angle Rate Status
     *         Legal value in [0..1]
     */
    public void setTAR_STATUS( int TAR_STATUS ) {
        bit.checkUnsignedBitValue( TAR_STATUS, 1 );
        bit.setUnsigned( m_asterix_data, TAR_STATUS, 30, 30 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Track Angle Rate
     *
     * @param TAR :Track Angle Rate
     *         LSB: 0.03125 deg/sec
     *         Legal value in [-512..511]
     */
    public void setTAR( int TAR ) {
        bit.checkUnsignedBitValue( TAR, 10 );
        bit.setUnsigned( m_asterix_data, TAR, 29, 20 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for True Airspeed Status
     *
     * @param TAS_STATUS :True Airspeed Status
     *         Legal value in [0..1]
     */
    public void setTAS_STATUS( int TAS_STATUS ) {
        bit.checkUnsignedBitValue( TAS_STATUS, 1 );
        bit.setUnsigned( m_asterix_data, TAS_STATUS, 19, 19 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for True Airspeed
     *
     * @param TAS :True Airspeed
     *         LSB: 2 kt
     *         Legal value in [-512..511]
     */
    public void setTAS( int TAS ) {
        bit.checkUnsignedBitValue( TAS, 10 );
        bit.setUnsigned( m_asterix_data, TAS, 18, 9 );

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
     * @brief getter for Roll Angle Status
     *
     * @return RA_STATUS :Roll Angle Status
     *         Legal value in [0..1]
     */
    public int getRA_STATUS() {
        return ( int )bit.getUnsigned( m_asterix_data, 64, 64 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Roll Angle
     *
     * @return RA :Roll Angle
     *         LSB: 0.17578125 deg
     *         Legal value in [-512..511]
     */
    public int getRA() {
        return ( int )bit.getSigned( m_asterix_data, 63, 54 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for True Track Angle Status
     *
     * @return TTA_STATUS :True Track Angle Status
     *         Legal value in [0..1]
     */
    public int getTTA_STATUS() {
        return ( int )bit.getUnsigned( m_asterix_data, 53, 53 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for True Track Angle
     *
     * @return TTA :True Track Angle
     *         LSB: 0.17578125 deg
     *         Legal value in [-1024..1023]
     */
    public int getTTA() {
        return ( int )bit.getSigned( m_asterix_data, 52, 42 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Ground Speed Status
     *
     * @return GS_STATUS :Ground Speed Status
     *         Legal value in [0..1]
     */
    public int getGS_STATUS() {
        return ( int )bit.getUnsigned( m_asterix_data, 41, 41 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Ground Speed
     *
     * @return GS :Ground Speed
     *         LSB: 2 kt
     *         Legal value in [0..1023]
     */
    public int getGS() {
        return ( int )bit.getUnsigned( m_asterix_data, 40, 31 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Track Angle Rate Status
     *
     * @return TAR_STATUS :Track Angle Rate Status
     *         Legal value in [0..1]
     */
    public int getTAR_STATUS() {
        return ( int )bit.getUnsigned( m_asterix_data, 30, 30 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Track Angle Rate
     *
     * @return TAR :Track Angle Rate
     *         LSB: 0.03125 deg/sec
     *         Legal value in [-512..511]
     */
    public int getTAR() {
        return ( int )bit.getSigned( m_asterix_data, 29, 20 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for True Airspeed Status
     *
     * @return TAS_STATUS :True Airspeed Status
     *         Legal value in [0..1]
     */
    public int getTAS_STATUS() {
        return ( int )bit.getUnsigned( m_asterix_data, 19, 19 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for True Airspeed
     *
     * @return TAS :True Airspeed
     *         LSB: 2 kt
     *         Legal value in [-512..511]
     */
    public int getTAS() {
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
