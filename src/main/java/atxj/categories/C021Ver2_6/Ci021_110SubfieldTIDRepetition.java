
// TYPE: Fixed

package atxj.categories.C021Ver2_6;

import java.util.Arrays;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.utils.bit;

/**
 * @brief Class Ci021_110_TrajectoryIntent 'Trajectory Intent'
 *  Reports indicating the 4D intended trajectory of the aircraft.
 * Note:
1. NC is set to one when the aircraft will not fly the path described by the TCP data.
2. TCP numbers start from zero.
3. LT = Lateral Type
4. VT = Vertical Type
5. TOV gives the estimated time before reaching the point. It is defined as the absolute time from midnight.
6. TOV is meaningful only if TOA is set to 1.
 */

public class Ci021_110SubfieldTIDRepetition implements UapBasedChild<Ci021_110SubfieldTIDRepetition> {

    static final private int SIZE = 15;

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
    public Ci021_110SubfieldTIDRepetition() {
    }

    /**
     * @brief copy constructor
     *
     */
    public Ci021_110SubfieldTIDRepetition(final Ci021_110SubfieldTIDRepetition other) {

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
    public Ci021_110SubfieldTIDRepetition set(final Ci021_110SubfieldTIDRepetition other) {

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

    // String Ci021_110SubfieldTIDRepetition::to_string( int ident_chars )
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
     * @brief setter for TCA
     *
     * @param TCA :
     *     0   TCP number available
     *     1   TCP number not available
     *         Legal value in [0..1]
     */
    public void setTCA( int TCA ) {
        bit.checkUnsignedBitValue( TCA, 1 );
        bit.setUnsigned( m_asterix_data, TCA, 120, 120 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for NC
     *
     * @param NC :
     *     0   TCP compliance
     *     1   TCP non-compliance
     *         Legal value in [0..1]
     */
    public void setNC( int NC ) {
        bit.checkUnsignedBitValue( NC, 1 );
        bit.setUnsigned( m_asterix_data, NC, 119, 119 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Trajectory Change Point Number
     *
     * @param TcpN :Trajectory Change Point Number
     *         Legal value in [0..63]
     */
    public void setTcpN( int TcpN ) {
        bit.checkUnsignedBitValue( TcpN, 6 );
        bit.setUnsigned( m_asterix_data, TcpN, 118, 113 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Altitude
     *
     * @param Alt :Altitude
     *         LSB: 10 ft
     *         Legal value in [-32768..32767]
     */
    public void setAlt( int Alt ) {
        bit.checkUnsignedBitValue( Alt, 16 );
        bit.setUnsigned( m_asterix_data, Alt, 112, 97 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for In WGS.84 in Two's Complement
     *
     * @param Lat :In WGS.84 in Two's Complement
     *         LSB: 0.000021457672119140625 deg
     *         Legal value in [-8388608..8388607]
     */
    public void setLat( int Lat ) {
        bit.checkUnsignedBitValue( Lat, 24 );
        bit.setUnsigned( m_asterix_data, Lat, 96, 73 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for In WGS.84 in Two's Complement
     *
     * @param Lon :In WGS.84 in Two's Complement
     *         LSB: 0.000021457672119140625 deg
     *         Legal value in [-8388608..8388607]
     */
    public void setLon( int Lon ) {
        bit.checkUnsignedBitValue( Lon, 24 );
        bit.setUnsigned( m_asterix_data, Lon, 72, 49 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Point Type
     *
     * @param PType :Point Type
     *     0   Unknown
     *     1   Fly by waypoint (LT)
     *     2   Fly over waypoint (LT)
     *     3   Hold pattern (LT)
     *     4   Procedure hold (LT)
     *     5   Procedure turn (LT)
     *     6   RF leg (LT)
     *     7   Top of climb (VT)
     *     8   Top of descent (VT)
     *     9   Start of level (VT)
     *     10   Cross-over altitude (VT)
     *     11   Transition altitude (VT)
     *         Legal value in [0..15]
     */
    public void setPType( int PType ) {
        bit.checkUnsignedBitValue( PType, 4 );
        bit.setUnsigned( m_asterix_data, PType, 48, 45 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for TD
     *
     * @param TD :
     *     0   N/A
     *     1   Turn right
     *     2   Turn left
     *     3   No turn
     *         Legal value in [0..3]
     */
    public void setTD( int TD ) {
        bit.checkUnsignedBitValue( TD, 2 );
        bit.setUnsigned( m_asterix_data, TD, 44, 43 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Turn Radius Availability
     *
     * @param TRA :Turn Radius Availability
     *     0   TTR not available
     *     1   TTR available
     *         Legal value in [0..1]
     */
    public void setTRA( int TRA ) {
        bit.checkUnsignedBitValue( TRA, 1 );
        bit.setUnsigned( m_asterix_data, TRA, 42, 42 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for TOA
     *
     * @param TOA :
     *     0   TOV available
     *     1   TOV not available
     *         Legal value in [0..1]
     */
    public void setTOA( int TOA ) {
        bit.checkUnsignedBitValue( TOA, 1 );
        bit.setUnsigned( m_asterix_data, TOA, 41, 41 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Time Over Point
     *
     * @param TOV :Time Over Point
     *         LSB: 1 s
     *         Legal value in [0..16777215]
     */
    public void setTOV( int TOV ) {
        bit.checkUnsignedBitValue( TOV, 24 );
        bit.setUnsigned( m_asterix_data, TOV, 40, 17 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for TCP Turn Radius
     *
     * @param TTR :TCP Turn Radius
     *         LSB: 0.01 Nm
     *         Legal value in [0..65535]
     */
    public void setTTR( int TTR ) {
        bit.checkUnsignedBitValue( TTR, 16 );
        bit.setUnsigned( m_asterix_data, TTR, 16, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for TCA
     *
     * @return TCA :
     *     0   TCP number available
     *     1   TCP number not available
     *         Legal value in [0..1]
     */
    public int getTCA() {
        return ( int )bit.getUnsigned( m_asterix_data, 120, 120 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for NC
     *
     * @return NC :
     *     0   TCP compliance
     *     1   TCP non-compliance
     *         Legal value in [0..1]
     */
    public int getNC() {
        return ( int )bit.getUnsigned( m_asterix_data, 119, 119 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Trajectory Change Point Number
     *
     * @return TcpN :Trajectory Change Point Number
     *         Legal value in [0..63]
     */
    public int getTcpN() {
        return ( int )bit.getUnsigned( m_asterix_data, 118, 113 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Altitude
     *
     * @return Alt :Altitude
     *         LSB: 10 ft
     *         Legal value in [-32768..32767]
     */
    public int getAlt() {
        return ( int )bit.getSigned( m_asterix_data, 112, 97 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for In WGS.84 in Two's Complement
     *
     * @return Lat :In WGS.84 in Two's Complement
     *         LSB: 0.000021457672119140625 deg
     *         Legal value in [-8388608..8388607]
     */
    public int getLat() {
        return ( int )bit.getSigned( m_asterix_data, 96, 73 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for In WGS.84 in Two's Complement
     *
     * @return Lon :In WGS.84 in Two's Complement
     *         LSB: 0.000021457672119140625 deg
     *         Legal value in [-8388608..8388607]
     */
    public int getLon() {
        return ( int )bit.getSigned( m_asterix_data, 72, 49 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Point Type
     *
     * @return PType :Point Type
     *     0   Unknown
     *     1   Fly by waypoint (LT)
     *     2   Fly over waypoint (LT)
     *     3   Hold pattern (LT)
     *     4   Procedure hold (LT)
     *     5   Procedure turn (LT)
     *     6   RF leg (LT)
     *     7   Top of climb (VT)
     *     8   Top of descent (VT)
     *     9   Start of level (VT)
     *     10   Cross-over altitude (VT)
     *     11   Transition altitude (VT)
     *         Legal value in [0..15]
     */
    public int getPType() {
        return ( int )bit.getUnsigned( m_asterix_data, 48, 45 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for TD
     *
     * @return TD :
     *     0   N/A
     *     1   Turn right
     *     2   Turn left
     *     3   No turn
     *         Legal value in [0..3]
     */
    public int getTD() {
        return ( int )bit.getUnsigned( m_asterix_data, 44, 43 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Turn Radius Availability
     *
     * @return TRA :Turn Radius Availability
     *     0   TTR not available
     *     1   TTR available
     *         Legal value in [0..1]
     */
    public int getTRA() {
        return ( int )bit.getUnsigned( m_asterix_data, 42, 42 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for TOA
     *
     * @return TOA :
     *     0   TOV available
     *     1   TOV not available
     *         Legal value in [0..1]
     */
    public int getTOA() {
        return ( int )bit.getUnsigned( m_asterix_data, 41, 41 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Time Over Point
     *
     * @return TOV :Time Over Point
     *         LSB: 1 s
     *         Legal value in [0..16777215]
     */
    public int getTOV() {
        return ( int )bit.getUnsigned( m_asterix_data, 40, 17 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for TCP Turn Radius
     *
     * @return TTR :TCP Turn Radius
     *         LSB: 0.01 Nm
     *         Legal value in [0..65535]
     */
    public int getTTR() {
        return ( int )bit.getUnsigned( m_asterix_data, 16, 1 );
    }

}
