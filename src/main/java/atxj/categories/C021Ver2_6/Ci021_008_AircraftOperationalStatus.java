
// TYPE: Fixed

package atxj.categories.C021Ver2_6;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_008_AircraftOperationalStatus 'Aircraft Operational Status'
 *  Identification of the operational services available in the aircraft while airborne.
 * Note:
- Additional Aircraft Status Information is available in the Reserved
                  Expansion Field of Category 021.
 */

public class Ci021_008_AircraftOperationalStatus extends FixedDataItem<Ci021_008_AircraftOperationalStatus> {

    static final public int SIZE = 1;

    /**
     * @brief class constructor
     *
     */
    public Ci021_008_AircraftOperationalStatus() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_008_AircraftOperationalStatus newInstance() {
    // return new Ci021_008_AircraftOperationalStatus();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_008_AircraftOperationalStatus(final Ci021_008_AircraftOperationalStatus other) {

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
    public Ci021_008_AircraftOperationalStatus set(final Ci021_008_AircraftOperationalStatus other) {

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

    // String Ci021_008_AircraftOperationalStatus::to_string( int ident_chars )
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
     * @brief setter for TCAS Resolution Advisory Active
     *
     * @param RA :TCAS Resolution Advisory Active
     *     0   TCAS II or ACAS RA not active
     *     1   TCAS RA active
     *         Legal value in [0..1]
     */
    public void setRA( int RA ) {
        bit.checkUnsignedBitValue( RA, 1 );
        bit.setUnsigned( m_asterix_data, RA, 8, 8 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Target Trajectory Change Report Capability
     *
     * @param TC :Target Trajectory Change Report Capability
     *     0   No capability for Trajectory Change Reports
     *     1   Support for TC+0 reports only
     *     2   Support for multiple TC reports
     *     3   Reserved
     *         Legal value in [0..3]
     */
    public void setTC( int TC ) {
        bit.checkUnsignedBitValue( TC, 2 );
        bit.setUnsigned( m_asterix_data, TC, 7, 6 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Target State Report Capability
     *
     * @param TS :Target State Report Capability
     *     0   No capability to support Target State Reports
     *     1   Capable of supporting target State Reports
     *         Legal value in [0..1]
     */
    public void setTS( int TS ) {
        bit.checkUnsignedBitValue( TS, 1 );
        bit.setUnsigned( m_asterix_data, TS, 5, 5 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Air-Referenced Velocity Report Capability
     *
     * @param ARV :Air-Referenced Velocity Report Capability
     *     0   No capability to generate ARV-reports
     *     1   Capable of generate ARV-reports
     *         Legal value in [0..1]
     */
    public void setARV( int ARV ) {
        bit.checkUnsignedBitValue( ARV, 1 );
        bit.setUnsigned( m_asterix_data, ARV, 4, 4 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Cockpit Display of Traffic Information Airborne
     *
     * @param CdtiA :Cockpit Display of Traffic Information Airborne
     *     0   CDTI not operational
     *     1   CDTI operational
     *         Legal value in [0..1]
     */
    public void setCdtiA( int CdtiA ) {
        bit.checkUnsignedBitValue( CdtiA, 1 );
        bit.setUnsigned( m_asterix_data, CdtiA, 3, 3 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for TCAS System Status
     *
     * @param NotTcas :TCAS System Status
     *     0   TCAS operational
     *     1   TCAS not operational
     *         Legal value in [0..1]
     */
    public void setNotTcas( int NotTcas ) {
        bit.checkUnsignedBitValue( NotTcas, 1 );
        bit.setUnsigned( m_asterix_data, NotTcas, 2, 2 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Single Antenna
     *
     * @param SA :Single Antenna
     *     0   Antenna Diversity
     *     1   Single Antenna only
     *         Legal value in [0..1]
     */
    public void setSA( int SA ) {
        bit.checkUnsignedBitValue( SA, 1 );
        bit.setUnsigned( m_asterix_data, SA, 1, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for TCAS Resolution Advisory Active
     *
     * @return RA :TCAS Resolution Advisory Active
     *     0   TCAS II or ACAS RA not active
     *     1   TCAS RA active
     *         Legal value in [0..1]
     */
    public int getRA() {
        return ( int )bit.getUnsigned( m_asterix_data, 8, 8 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Target Trajectory Change Report Capability
     *
     * @return TC :Target Trajectory Change Report Capability
     *     0   No capability for Trajectory Change Reports
     *     1   Support for TC+0 reports only
     *     2   Support for multiple TC reports
     *     3   Reserved
     *         Legal value in [0..3]
     */
    public int getTC() {
        return ( int )bit.getUnsigned( m_asterix_data, 7, 6 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Target State Report Capability
     *
     * @return TS :Target State Report Capability
     *     0   No capability to support Target State Reports
     *     1   Capable of supporting target State Reports
     *         Legal value in [0..1]
     */
    public int getTS() {
        return ( int )bit.getUnsigned( m_asterix_data, 5, 5 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Air-Referenced Velocity Report Capability
     *
     * @return ARV :Air-Referenced Velocity Report Capability
     *     0   No capability to generate ARV-reports
     *     1   Capable of generate ARV-reports
     *         Legal value in [0..1]
     */
    public int getARV() {
        return ( int )bit.getUnsigned( m_asterix_data, 4, 4 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Cockpit Display of Traffic Information Airborne
     *
     * @return CdtiA :Cockpit Display of Traffic Information Airborne
     *     0   CDTI not operational
     *     1   CDTI operational
     *         Legal value in [0..1]
     */
    public int getCdtiA() {
        return ( int )bit.getUnsigned( m_asterix_data, 3, 3 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for TCAS System Status
     *
     * @return NotTcas :TCAS System Status
     *     0   TCAS operational
     *     1   TCAS not operational
     *         Legal value in [0..1]
     */
    public int getNotTcas() {
        return ( int )bit.getUnsigned( m_asterix_data, 2, 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Single Antenna
     *
     * @return SA :Single Antenna
     *     0   Antenna Diversity
     *     1   Single Antenna only
     *         Legal value in [0..1]
     */
    public int getSA() {
        return ( int )bit.getUnsigned( m_asterix_data, 1, 1 );
    }

}
