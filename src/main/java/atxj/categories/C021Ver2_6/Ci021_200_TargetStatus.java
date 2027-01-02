
// TYPE: Fixed

package atxj.categories.C021Ver2_6;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_200_TargetStatus 'Target Status'
 *  Status of the target
 * Note:
- 1: Bit-8 (ICF), when set to 1 indicates that new information is
                  available in the Mode S GICB registers 40, 41 or 42. As of MOPS
                  Version 3 (see I021/210) as defined in Ref. [11] this flag is no
                  longer used and shall be set to 0.
                - 2: The logic for setting the LNAV indication is reversed compared to
                  the definition of the LNAV indication in EUROCAE ED-102()/RTCA
                  DO-260(). Whether or not this bit is actively set is indicated in the\
                  setting of the "Status of the MCP/FCO Mode Bits" defined in
                  EUROCAE ED-102B/RTCA DO-260C (Ref. [11] chapter
                  2.2.3.2.7.1.3.11) and in the Reserved Expansion Field of Category
                  021, item I021/REF/NAV/MFM. If MFM#VAL is set to 0, LNAV shall
                  be set to 1.\n\n    - Bits 5/3 (PS) have been redefined in Version 3 ADS-B systems
                  as defined in EUROCAE ED-102B/RTCA DO-260C (Ref. [11]). For
                  Version 3 ADS-B systems (see I021/210 - VN) the Priority Status
                  shall be encoded in the Reserved Expansion Field, Item STA,
                  Primary Subfield Bits 6/5.
                  However, since values have been re-defined in ADS-B Version 3,
                  mapping is required to ensure that information is not lost. This
                  mapping shall be done according to the following table:

                    ADS-B Version 3 (PS3)           ADS-Version < 3 (I021/200 - PS)
                    0 (No Emergency/not reported)   0 (No Emergency/not reported)
                    1 (General emergency)           1 (General emergency)
                    2 (UAS/RPAS Lost Link)          4 (No communication)
                    3 (Minimum fuel)                3 (Minimum fuel)
                    4 (No communication)            4 (No communication)
                    5 (Unlawful interference)       5 (Unlawful interference)
                    6 (Aircraft in distress -       1 (General emergency)
                      automatic activation)
                    7 (Aircraft in distress -       1 (General emergency)
                      manual activation)\n
 */

public class Ci021_200_TargetStatus extends FixedDataItem<Ci021_200_TargetStatus> {

    static final public int SIZE = 1;

    /**
     * @brief class constructor
     *
     */
    public Ci021_200_TargetStatus() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_200_TargetStatus newInstance() {
    // return new Ci021_200_TargetStatus();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_200_TargetStatus(final Ci021_200_TargetStatus other) {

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
    public Ci021_200_TargetStatus set(final Ci021_200_TargetStatus other) {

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

    // String Ci021_200_TargetStatus::to_string( int ident_chars )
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
     * @brief setter for Intent Change Flag
     *
     * @param ICF :Intent Change Flag
     *     0   No intent change active
     *     1   Intent change flag raised
     *         Legal value in [0..1]
     */
    public void setICF( int ICF ) {
        bit.checkUnsignedBitValue( ICF, 1 );
        bit.setUnsigned( m_asterix_data, ICF, 8, 8 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for LNAV Mode
     *
     * @param LNAV :LNAV Mode
     *     0   LNAV Mode engaged
     *     1   LNAV Mode not engaged
     *         Legal value in [0..1]
     */
    public void setLNAV( int LNAV ) {
        bit.checkUnsignedBitValue( LNAV, 1 );
        bit.setUnsigned( m_asterix_data, LNAV, 7, 7 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Military Emergency
     *
     * @param ME :Military Emergency
     *     0   No military emergency
     *     1   Military emergency
     *         Legal value in [0..1]
     */
    public void setME( int ME ) {
        bit.checkUnsignedBitValue( ME, 1 );
        bit.setUnsigned( m_asterix_data, ME, 6, 6 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Priority Status
     *
     * @param PS :Priority Status
     *     0   No emergency / not reported
     *     1   General emergency
     *     2   Lifeguard / medical emergency
     *     3   Minimum fuel
     *     4   No communications
     *     5   Unlawful interference
     *     6   Downed Aircraft
     *         Legal value in [0..7]
     */
    public void setPS( int PS ) {
        bit.checkUnsignedBitValue( PS, 3 );
        bit.setUnsigned( m_asterix_data, PS, 5, 3 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Surveillance Status
     *
     * @param SS :Surveillance Status
     *     0   No condition reported
     *     1   Permanent Alert (Emergency condition)
     *     2   Temporary Alert (change in Mode 3/A Code other than emergency)
     *     3   SPI set
     *         Legal value in [0..3]
     */
    public void setSS( int SS ) {
        bit.checkUnsignedBitValue( SS, 2 );
        bit.setUnsigned( m_asterix_data, SS, 2, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Intent Change Flag
     *
     * @return ICF :Intent Change Flag
     *     0   No intent change active
     *     1   Intent change flag raised
     *         Legal value in [0..1]
     */
    public int getICF() {
        return ( int )bit.getUnsigned( m_asterix_data, 8, 8 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for LNAV Mode
     *
     * @return LNAV :LNAV Mode
     *     0   LNAV Mode engaged
     *     1   LNAV Mode not engaged
     *         Legal value in [0..1]
     */
    public int getLNAV() {
        return ( int )bit.getUnsigned( m_asterix_data, 7, 7 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Military Emergency
     *
     * @return ME :Military Emergency
     *     0   No military emergency
     *     1   Military emergency
     *         Legal value in [0..1]
     */
    public int getME() {
        return ( int )bit.getUnsigned( m_asterix_data, 6, 6 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Priority Status
     *
     * @return PS :Priority Status
     *     0   No emergency / not reported
     *     1   General emergency
     *     2   Lifeguard / medical emergency
     *     3   Minimum fuel
     *     4   No communications
     *     5   Unlawful interference
     *     6   Downed Aircraft
     *         Legal value in [0..7]
     */
    public int getPS() {
        return ( int )bit.getUnsigned( m_asterix_data, 5, 3 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Surveillance Status
     *
     * @return SS :Surveillance Status
     *     0   No condition reported
     *     1   Permanent Alert (Emergency condition)
     *     2   Temporary Alert (change in Mode 3/A Code other than emergency)
     *     3   SPI set
     *         Legal value in [0..3]
     */
    public int getSS() {
        return ( int )bit.getUnsigned( m_asterix_data, 2, 1 );
    }

}
