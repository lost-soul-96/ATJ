
// TYPE: Fixed

package atxj.categories.C021Ver2_6;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_210_MOPSVersion 'MOPS Version'
 *  Identification of the MOPS version used by a/c to supply ADS-B information.
 * Note:
- VN sub-field shall contain a value describing the MOPS used by each aircraft.
                  The versions of other link technologies are assumed to be in line
                  with the 1090 ES MOPS versions and the corresponding MASPS versions.

                - Bit 7 (VNS) when set to 1 indicates that the aircraft transmits a
                  MOPS Version indication that is not supported by the Ground Station.
                  However, since MOPS versions are supposed to be backwards compatible,
                  the GS has attempted to interpret the message and achieved a credible
                  result. The fact that the MOPS version received is not supported by
                  the GS is submitted as additional information to subsequent processing
                  systems.

                - In Bits 6/4 (VN) the possibility has been added to indicate an
                  Extended Squitter received from a Version 3 ADS-B System
                  conforming to Ref. [11]. This edition of the Category 021
                  Specification has NOT been extended to process additional data
                  contained in VERSION 3 Extended Squitters. Thus, systems in line
                  with this specification cannot benefit from the changes applied.
                  Adding Version 3 to the permitted Version Numbers only permits to
                  utilise the Version 3 Extended Squitters by decoding the information
                  that can be encoded in the version of this specification.
 */

public class Ci021_210_MOPSVersion extends FixedDataItem<Ci021_210_MOPSVersion> {

    static final public int SIZE = 1;

    /**
     * @brief class constructor
     *
     */
    public Ci021_210_MOPSVersion() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_210_MOPSVersion newInstance() {
    // return new Ci021_210_MOPSVersion();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_210_MOPSVersion(final Ci021_210_MOPSVersion other) {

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
    public Ci021_210_MOPSVersion set(final Ci021_210_MOPSVersion other) {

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

    // String Ci021_210_MOPSVersion::to_string( int ident_chars )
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
     * @brief setter for Spare bits set to zero
     *
     * @param Spare1 :Spare bits set to zero
     *         Legal value in [0..1]
     */
    public void setSpare1( int Spare1 ) {
        bit.checkUnsignedBitValue( Spare1, 1 );
        bit.setUnsigned( m_asterix_data, Spare1, 8, 8 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Version Not Supported
     *
     * @param VNS :Version Not Supported
     *     0   The MOPS Version is supported by the GS
     *     1   The MOPS Version is not supported by the GS
     *         Legal value in [0..1]
     */
    public void setVNS( int VNS ) {
        bit.checkUnsignedBitValue( VNS, 1 );
        bit.setUnsigned( m_asterix_data, VNS, 7, 7 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Version Number
     *
     * @param VN :Version Number
     *     0   ED102/DO-260
     *     1   DO-260A
     *     2   ED102A/DO-260B
     *     3   ED-102B/DO-260C
     *         Legal value in [0..7]
     */
    public void setVN( int VN ) {
        bit.checkUnsignedBitValue( VN, 3 );
        bit.setUnsigned( m_asterix_data, VN, 6, 4 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Link Technology Type
     *
     * @param LTT :Link Technology Type
     *     0   Other
     *     1   UAT
     *     2   1090 ES
     *     3   VDL 4
     *     4   Not assigned
     *     5   Not assigned
     *     6   Not assigned
     *     7   Not assigned
     *         Legal value in [0..7]
     */
    public void setLTT( int LTT ) {
        bit.checkUnsignedBitValue( LTT, 3 );
        bit.setUnsigned( m_asterix_data, LTT, 3, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to zero
     *
     * @return Spare1 :Spare bits set to zero
     *         Legal value in [0..1]
     */
    public int getSpare1() {
        return ( int )bit.getUnsigned( m_asterix_data, 8, 8 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Version Not Supported
     *
     * @return VNS :Version Not Supported
     *     0   The MOPS Version is supported by the GS
     *     1   The MOPS Version is not supported by the GS
     *         Legal value in [0..1]
     */
    public int getVNS() {
        return ( int )bit.getUnsigned( m_asterix_data, 7, 7 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Version Number
     *
     * @return VN :Version Number
     *     0   ED102/DO-260
     *     1   DO-260A
     *     2   ED102A/DO-260B
     *     3   ED-102B/DO-260C
     *         Legal value in [0..7]
     */
    public int getVN() {
        return ( int )bit.getUnsigned( m_asterix_data, 6, 4 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Link Technology Type
     *
     * @return LTT :Link Technology Type
     *     0   Other
     *     1   UAT
     *     2   1090 ES
     *     3   VDL 4
     *     4   Not assigned
     *     5   Not assigned
     *     6   Not assigned
     *     7   Not assigned
     *         Legal value in [0..7]
     */
    public int getLTT() {
        return ( int )bit.getUnsigned( m_asterix_data, 3, 1 );
    }

}
