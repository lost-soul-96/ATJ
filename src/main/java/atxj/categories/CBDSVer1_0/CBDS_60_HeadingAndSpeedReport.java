
// TYPE: Fixed

package atxj.categories.CBDSVer1_0;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class CBDS_60_HeadingAndSpeedReport 'Heading and Speed Report'
 *  Heading and Speed Report
 * Note:

 */

public class CBDS_60_HeadingAndSpeedReport extends FixedDataItem<CBDS_60_HeadingAndSpeedReport> {

    static final public int SIZE = 8;

    /**
     * @brief class constructor
     *
     */
    public CBDS_60_HeadingAndSpeedReport() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected CBDS_60_HeadingAndSpeedReport newInstance() {
    // return new CBDS_60_HeadingAndSpeedReport();
    //}

    /**
     * @brief copy constructor
     *
     */
    public CBDS_60_HeadingAndSpeedReport(final CBDS_60_HeadingAndSpeedReport other) {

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
     * @brief checks if this data items is mandatory
     *
     * @return
     *         true mandatory
     *
     */
    public static boolean mandatory() {
        return false;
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
     * @param HdgStatus :Heading Status
     *         Legal value in [0..1]
     */
    public void setHdgStatus( int HdgStatus ) {
        bit.checkUnsignedBitValue( HdgStatus, 1 );
        bit.setUnsigned( m_asterix_data, HdgStatus, 64, 64 );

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
     * @param IasStat :Indicated Airspeed Status
     *         Legal value in [0..1]
     */
    public void setIasStat( int IasStat ) {
        bit.checkUnsignedBitValue( IasStat, 1 );
        bit.setUnsigned( m_asterix_data, IasStat, 52, 52 );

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
     * @param MachStatus :Mach Speed Status
     *         Legal value in [0..1]
     */
    public void setMachStatus( int MachStatus ) {
        bit.checkUnsignedBitValue( MachStatus, 1 );
        bit.setUnsigned( m_asterix_data, MachStatus, 41, 41 );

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
     * @param BarStatus :Barometric Altitude Rate Status
     *         Legal value in [0..1]
     */
    public void setBarStatus( int BarStatus ) {
        bit.checkUnsignedBitValue( BarStatus, 1 );
        bit.setUnsigned( m_asterix_data, BarStatus, 30, 30 );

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
     * @param IvvStatus :Inertial Vertical Velocity Status
     *         Legal value in [0..1]
     */
    public void setIvvStatus( int IvvStatus ) {
        bit.checkUnsignedBitValue( IvvStatus, 1 );
        bit.setUnsigned( m_asterix_data, IvvStatus, 19, 19 );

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
     * @return HdgStatus :Heading Status
     *         Legal value in [0..1]
     */
    public int getHdgStatus() {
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
     * @return IasStat :Indicated Airspeed Status
     *         Legal value in [0..1]
     */
    public int getIasStat() {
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
     * @return MachStatus :Mach Speed Status
     *         Legal value in [0..1]
     */
    public int getMachStatus() {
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
     * @return BarStatus :Barometric Altitude Rate Status
     *         Legal value in [0..1]
     */
    public int getBarStatus() {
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
     * @return IvvStatus :Inertial Vertical Velocity Status
     *         Legal value in [0..1]
     */
    public int getIvvStatus() {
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
