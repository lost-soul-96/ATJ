
// TYPE: Fixed

package atxj.categories.CBDSVer1_0;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class CBDS_50_TrackAndTurnReport 'Track and turn report'
 *  Track and turn report
 * Note:

 */

public class CBDS_50_TrackAndTurnReport extends FixedDataItem<CBDS_50_TrackAndTurnReport> {

    static final public int SIZE = 8;

    /**
     * @brief class constructor
     *
     */
    public CBDS_50_TrackAndTurnReport() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected CBDS_50_TrackAndTurnReport newInstance() {
    // return new CBDS_50_TrackAndTurnReport();
    //}

    /**
     * @brief copy constructor
     *
     */
    public CBDS_50_TrackAndTurnReport(final CBDS_50_TrackAndTurnReport other) {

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
     * @brief checks if this data items is mandatory
     *
     * @return
     *         true mandatory
     *
     */
    public static boolean mandatory() {
        return false;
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
     * @param RaStatus :Roll Angle Status
     *         Legal value in [0..1]
     */
    public void setRaStatus( int RaStatus ) {
        bit.checkUnsignedBitValue( RaStatus, 1 );
        bit.setUnsigned( m_asterix_data, RaStatus, 64, 64 );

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
     * @param TtaStatus :True Track Angle Status
     *         Legal value in [0..1]
     */
    public void setTtaStatus( int TtaStatus ) {
        bit.checkUnsignedBitValue( TtaStatus, 1 );
        bit.setUnsigned( m_asterix_data, TtaStatus, 53, 53 );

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
     * @param GsStatus :Ground Speed Status
     *         Legal value in [0..1]
     */
    public void setGsStatus( int GsStatus ) {
        bit.checkUnsignedBitValue( GsStatus, 1 );
        bit.setUnsigned( m_asterix_data, GsStatus, 41, 41 );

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
     * @param TarStatus :Track Angle Rate Status
     *         Legal value in [0..1]
     */
    public void setTarStatus( int TarStatus ) {
        bit.checkUnsignedBitValue( TarStatus, 1 );
        bit.setUnsigned( m_asterix_data, TarStatus, 30, 30 );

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
     * @param TasStatus :True Airspeed Status
     *         Legal value in [0..1]
     */
    public void setTasStatus( int TasStatus ) {
        bit.checkUnsignedBitValue( TasStatus, 1 );
        bit.setUnsigned( m_asterix_data, TasStatus, 19, 19 );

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
     * @return RaStatus :Roll Angle Status
     *         Legal value in [0..1]
     */
    public int getRaStatus() {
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
     * @return TtaStatus :True Track Angle Status
     *         Legal value in [0..1]
     */
    public int getTtaStatus() {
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
     * @return GsStatus :Ground Speed Status
     *         Legal value in [0..1]
     */
    public int getGsStatus() {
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
     * @return TarStatus :Track Angle Rate Status
     *         Legal value in [0..1]
     */
    public int getTarStatus() {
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
     * @return TasStatus :True Airspeed Status
     *         Legal value in [0..1]
     */
    public int getTasStatus() {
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
