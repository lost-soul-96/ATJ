
// TYPE: Fixed

package atxj.categories.C021Ver2_6;

import java.util.Arrays;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.utils.bit;

/**
 * @brief Class Ci021_008_AircraftOperationalStatus 'Aircraft Operational Status'
 *  Identification of the operational services available in the aircraft while airborne.
 * Note:
- Additional Aircraft Status Information is available in the Reserved
                  Expansion Field of Category 021.
 */

public class Ci021_008_AircraftOperationalStatus implements UapBasedChild<Ci021_008_AircraftOperationalStatus> {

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
    public Ci021_008_AircraftOperationalStatus() {
    }

    /**
     * @brief copy constructor
     *
     */
    public Ci021_008_AircraftOperationalStatus(final Ci021_008_AircraftOperationalStatus other) {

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
     * @param CDTI_A :Cockpit Display of Traffic Information Airborne
     *     0   CDTI not operational
     *     1   CDTI operational
     *         Legal value in [0..1]
     */
    public void setCDTI_A( int CDTI_A ) {
        bit.checkUnsignedBitValue( CDTI_A, 1 );
        bit.setUnsigned( m_asterix_data, CDTI_A, 3, 3 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for TCAS System Status
     *
     * @param Not_TCAS :TCAS System Status
     *     0   TCAS operational
     *     1   TCAS not operational
     *         Legal value in [0..1]
     */
    public void setNot_TCAS( int Not_TCAS ) {
        bit.checkUnsignedBitValue( Not_TCAS, 1 );
        bit.setUnsigned( m_asterix_data, Not_TCAS, 2, 2 );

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
     * @return CDTI_A :Cockpit Display of Traffic Information Airborne
     *     0   CDTI not operational
     *     1   CDTI operational
     *         Legal value in [0..1]
     */
    public int getCDTI_A() {
        return ( int )bit.getUnsigned( m_asterix_data, 3, 3 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for TCAS System Status
     *
     * @return Not_TCAS :TCAS System Status
     *     0   TCAS operational
     *     1   TCAS not operational
     *         Legal value in [0..1]
     */
    public int getNot_TCAS() {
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
