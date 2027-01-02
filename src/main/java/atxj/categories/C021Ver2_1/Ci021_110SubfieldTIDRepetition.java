
// TYPE: Fixed

package atxj.categories.C021Ver2_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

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

public class Ci021_110SubfieldTIDRepetition extends FixedDataItem<Ci021_110SubfieldTIDRepetition> {

    static final public int SIZE = 15;

    /**
     * @brief class constructor
     *
     */
    public Ci021_110SubfieldTIDRepetition() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_110SubfieldTIDRepetition newInstance() {
    // return new Ci021_110SubfieldTIDRepetition();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_110SubfieldTIDRepetition(final Ci021_110SubfieldTIDRepetition other) {

        super(SIZE);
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
     * @brief checks if this data items is mandatory
     *
     * @return
     *         true mandatory
     *
     */
    public static boolean mandatory() {
        return false;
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
