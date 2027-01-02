
// TYPE: Variable

package atxj.categories.C021VerCommon;

import atxj.utils.bit;
import atxj.utils.variableFixedItem;
import atxj.common.VariableDataItem;

/**
 * @brief Class Ci021_RE_1_5_ReservedExpansionField 'Reserved Expansion Field'
 *  Reserved Expansion Field of ASTERIX Cat 021 (ADS-B Reports), Edition 1.5
 * Note:

 */

public class Ci021_RE_1_5SubfieldSTA extends VariableDataItem<Ci021_RE_1_5SubfieldSTA> {

    /**
     * @brief class constructor
     *
     */
    public Ci021_RE_1_5SubfieldSTA() {
        m_setter = new variableFixedItem[] {
            /**
            * Data structure Fixed #7
            * ES: 1090 ES IN capability
            *      Bits 8-8
            * UAT: UAT capability
            *      Bits 7-7
            * RceEp: Reduced Capability Equipment - Populated Bit
            *      Bits 6-6
            * RceValue: Reduced Capability Equipment - Value
            *      Bits 5-4
            * RrlEp: Reply Rate Limiting - Populated Bit
            *      Bits 3-3
            * RrlValue: Reply Rate Limiting - Populated Bit
            *      Bits 2-2
            * FX1: Extension indicator
            *      Bits 1-1
            */
            new variableFixedItem(1),
            /**
             * Data structure Fixed #8
             * Ps3Ep: Priority Status for Version 3 ADS-B - Populated Bit
             *      Bits 8-8
             * Ps3Value: Priority Status for Version 3 ADS-B - Value
             *      Bits 7-5
             * TpwEp: Transmit Power - Populated Bit
             *      Bits 4-4
             * TwpValue: Reduced Capability Equipment - Value
             *      Bits 3-2
             * FX2: Extension indicator
             *      Bits 1-1
             */
            new variableFixedItem(1),
            /**
             * Data structure Fixed #9
             * TsiEp: Transponder Side Indication - Populated Bit
             *      Bits 8-8
             * TsiValue: Transponder Side Indication - Value
             *      Bits 7-6
             * MuoEp: Manned/Unmanned Operation - Populated Bit
             *      Bits 5-5
             * MuoValue: Manned/Unmanned Operation - Value
             *      Bits 4-4
             * RwcEp: Remain Well Clear Corrective Alert - Populated Bit
             *      Bits 3-3
             * RwcValue: Remain Well Clear Corrective Alert - Value
             *      Bits 2-2
             * FX3: Extension indicator
             *      Bits 1-1
             */
            new variableFixedItem(1),
            /**
             * Data structure Fixed #10
             * DaaEp: Detect and Avoid Capabilities - Populated Bit
             *      Bits 8-8
             * DaaValue: Detect and Avoid Capabilities - Value
             *      Bits 7-6
             * Df17caEp: Transponder Capability - Populated Bit
             *      Bits 5-5
             * Df17caValue: Transponder Capability - Value
             *      Bits 4-2
             * FX4: Extension indicator
             *      Bits 1-1
             */
            new variableFixedItem(1),
            /**
             * Data structure Fixed #11
             * SvhEp: Sense Vertical & Horizontal - Populated Bit
             *      Bits 8-8
             * SvhValue: Detect and Avoid Capabilities - Value
             *      Bits 7-6
             * CatcEp: CAS Type & Capability - Populated Bit
             *      Bits 5-5
             * CatcValue: CAS Type & Capability - Value
             *      Bits 4-2
             * FX5: Extension indicator
             *      Bits 1-1
             */
            new variableFixedItem(1),
            /**
             * Data structure Fixed #12
             * TaoEp: Transponder Antenna Offset - Populated Bit
             *      Bits 8-8
             * TaoValue: Transponder Antenna Offset - Value
             *      Bits 7-3
             * Spare1: Spare bits set to zero
             *      Bits 2-2
             * FX6: Extension indicator
             *      Bits 1-1
             */
            new variableFixedItem(1)
        };
    }

    /**
     * @brief copy constructor
     *
     */
    public Ci021_RE_1_5SubfieldSTA(final Ci021_RE_1_5SubfieldSTA other) {

        m_setter = new variableFixedItem[] {
            /**
            * Data structure Fixed #7
            * ES: 1090 ES IN capability
            *      Bits 8-8
            * UAT: UAT capability
            *      Bits 7-7
            * RceEp: Reduced Capability Equipment - Populated Bit
            *      Bits 6-6
            * RceValue: Reduced Capability Equipment - Value
            *      Bits 5-4
            * RrlEp: Reply Rate Limiting - Populated Bit
            *      Bits 3-3
            * RrlValue: Reply Rate Limiting - Populated Bit
            *      Bits 2-2
            * FX1: Extension indicator
            *      Bits 1-1
            */
            new variableFixedItem(1),
            /**
             * Data structure Fixed #8
             * Ps3Ep: Priority Status for Version 3 ADS-B - Populated Bit
             *      Bits 8-8
             * Ps3Value: Priority Status for Version 3 ADS-B - Value
             *      Bits 7-5
             * TpwEp: Transmit Power - Populated Bit
             *      Bits 4-4
             * TwpValue: Reduced Capability Equipment - Value
             *      Bits 3-2
             * FX2: Extension indicator
             *      Bits 1-1
             */
            new variableFixedItem(1),
            /**
             * Data structure Fixed #9
             * TsiEp: Transponder Side Indication - Populated Bit
             *      Bits 8-8
             * TsiValue: Transponder Side Indication - Value
             *      Bits 7-6
             * MuoEp: Manned/Unmanned Operation - Populated Bit
             *      Bits 5-5
             * MuoValue: Manned/Unmanned Operation - Value
             *      Bits 4-4
             * RwcEp: Remain Well Clear Corrective Alert - Populated Bit
             *      Bits 3-3
             * RwcValue: Remain Well Clear Corrective Alert - Value
             *      Bits 2-2
             * FX3: Extension indicator
             *      Bits 1-1
             */
            new variableFixedItem(1),
            /**
             * Data structure Fixed #10
             * DaaEp: Detect and Avoid Capabilities - Populated Bit
             *      Bits 8-8
             * DaaValue: Detect and Avoid Capabilities - Value
             *      Bits 7-6
             * Df17caEp: Transponder Capability - Populated Bit
             *      Bits 5-5
             * Df17caValue: Transponder Capability - Value
             *      Bits 4-2
             * FX4: Extension indicator
             *      Bits 1-1
             */
            new variableFixedItem(1),
            /**
             * Data structure Fixed #11
             * SvhEp: Sense Vertical & Horizontal - Populated Bit
             *      Bits 8-8
             * SvhValue: Detect and Avoid Capabilities - Value
             *      Bits 7-6
             * CatcEp: CAS Type & Capability - Populated Bit
             *      Bits 5-5
             * CatcValue: CAS Type & Capability - Value
             *      Bits 4-2
             * FX5: Extension indicator
             *      Bits 1-1
             */
            new variableFixedItem(1),
            /**
             * Data structure Fixed #12
             * TaoEp: Transponder Antenna Offset - Populated Bit
             *      Bits 8-8
             * TaoValue: Transponder Antenna Offset - Value
             *      Bits 7-3
             * Spare1: Spare bits set to zero
             *      Bits 2-2
             * FX6: Extension indicator
             *      Bits 1-1
             */
            new variableFixedItem(1)
        };

        m_last_m_asterix_data_set = other.m_last_m_asterix_data_set;

        for (int inx = 0; inx < m_setter.length; inx++) {
            m_setter[inx].set(other.m_setter[inx]);
        }

        if (!other.isEmpty())
            setFull();
    }

    /**
     * @brief assignment
     *
     */
    public Ci021_RE_1_5SubfieldSTA set(final Ci021_RE_1_5SubfieldSTA other) {

        if ( this == other )
            return this;

        m_last_m_asterix_data_set = other.m_last_m_asterix_data_set;

        for ( int inx = 0; inx < m_setter.length; inx++ )
            m_setter[inx].set(other.m_setter[inx]);

        if ( other.isEmpty() )
            setEmpty();
        else
            setFull();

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

    //////////////////////////////////////////////////////////////

    // String Ci021_RE_1_5SubfieldSTA::to_string( int ident_chars )
    // {
    // String to_be_written;
    // String identation(ident_chars * 3, ' ');
    //
    // // CLASS_PRINTER
    // return to_be_written;
    // }

//////////////////////////////////////////////////////////////
//////////////////////////////////////////////////////////////
// END PIMPL CLASS
//////////////////////////////////////////////////////////////
//////////////////////////////////////////////////////////////

    //////////////////////////////////////////////////////////////

    /**
     * @brief setter for 1090 ES IN capability
     *
     * @param ES :1090 ES IN capability
     *     0   Target is not 1090 ES IN capable
     *     1   Target is 1090 ES IN capable
     *         Legal value in [0..1]
     */
    public void setES( int ES ) {
        bit.checkUnsignedBitValue( ES, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, ES, 8, 8 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for UAT capability
     *
     * @param UAT :UAT capability
     *     0   Target is not UAT IN capable
     *     1   Target is UAT IN capable
     *         Legal value in [0..1]
     */
    public void setUAT( int UAT ) {
        bit.checkUnsignedBitValue( UAT, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, UAT, 7, 7 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Reduced Capability Equipment - Populated Bit
     *
     * @param RceEp :Reduced Capability Equipment - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public void setRceEp( int RceEp ) {
        bit.checkUnsignedBitValue( RceEp, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, RceEp, 6, 6 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Reduced Capability Equipment - Value
     *
     * @param RceValue :Reduced Capability Equipment - Value
     *     0   Not RCE
     *     1   Traffic Awareness Beacon System
     *     2   Reserved for future use
     *     3   Other RCE
     *         Legal value in [0..3]
     */
    public void setRceValue( int RceValue ) {
        bit.checkUnsignedBitValue( RceValue, 2 );
        bit.setUnsigned( m_setter[0].m_asterix_data, RceValue, 5, 4 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Reply Rate Limiting - Populated Bit
     *
     * @param RrlEp :Reply Rate Limiting - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public void setRrlEp( int RrlEp ) {
        bit.checkUnsignedBitValue( RrlEp, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, RrlEp, 3, 3 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Reply Rate Limiting - Populated Bit
     *
     * @param RrlValue :Reply Rate Limiting - Populated Bit
     *     0   Reply Rate Limiting is not active
     *     1   Reply Rate Limiting is active
     *         Legal value in [0..1]
     */
    public void setRrlValue( int RrlValue ) {
        bit.checkUnsignedBitValue( RrlValue, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, RrlValue, 2, 2 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Priority Status for Version 3 ADS-B - Populated Bit
     *
     * @param Ps3Ep :Priority Status for Version 3 ADS-B - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public void setPs3Ep( int Ps3Ep ) {
        bit.checkUnsignedBitValue( Ps3Ep, 1 );
        bit.setUnsigned( m_setter[1].m_asterix_data, Ps3Ep, 8, 8 );
        setFX( 1 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Priority Status for Version 3 ADS-B - Value
     *
     * @param Ps3Value :Priority Status for Version 3 ADS-B - Value
     *     0   No emergency/not reported
     *     1   General emergency
     *     2   UAS/RPAS - Lost Link
     *     3   Minimum fuel
     *     4   No communications
     *     5   Unlawful interference
     *     6   Aircraft in Distress Automatic Activation
     *     7   Aircraft in Distress Manual Activation
     *         Legal value in [0..7]
     */
    public void setPs3Value( int Ps3Value ) {
        bit.checkUnsignedBitValue( Ps3Value, 3 );
        bit.setUnsigned( m_setter[1].m_asterix_data, Ps3Value, 7, 5 );
        setFX( 1 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Transmit Power - Populated Bit
     *
     * @param TpwEp :Transmit Power - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public void setTpwEp( int TpwEp ) {
        bit.checkUnsignedBitValue( TpwEp, 1 );
        bit.setUnsigned( m_setter[1].m_asterix_data, TpwEp, 4, 4 );
        setFX( 1 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Reduced Capability Equipment - Value
     *
     * @param TwpValue :Reduced Capability Equipment - Value
     *     0   Unavailable, Unknown, or less than 70 W
     *     1   70 W
     *     2   125 W
     *     3   200 W
     *         Legal value in [0..3]
     */
    public void setTwpValue( int TwpValue ) {
        bit.checkUnsignedBitValue( TwpValue, 2 );
        bit.setUnsigned( m_setter[1].m_asterix_data, TwpValue, 3, 2 );
        setFX( 1 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Transponder Side Indication - Populated Bit
     *
     * @param TsiEp :Transponder Side Indication - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public void setTsiEp( int TsiEp ) {
        bit.checkUnsignedBitValue( TsiEp, 1 );
        bit.setUnsigned( m_setter[2].m_asterix_data, TsiEp, 8, 8 );
        setFX( 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Transponder Side Indication - Value
     *
     * @param TsiValue :Transponder Side Indication - Value
     *     0   Unknown
     *     1   Transponder #1 (left/pilot side or single)
     *     2   Transponder #2 (right/co-pilot side)
     *     3   Transponder #3 (auxiliary or Back-up)
     *         Legal value in [0..3]
     */
    public void setTsiValue( int TsiValue ) {
        bit.checkUnsignedBitValue( TsiValue, 2 );
        bit.setUnsigned( m_setter[2].m_asterix_data, TsiValue, 7, 6 );
        setFX( 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Manned/Unmanned Operation - Populated Bit
     *
     * @param MuoEp :Manned/Unmanned Operation - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public void setMuoEp( int MuoEp ) {
        bit.checkUnsignedBitValue( MuoEp, 1 );
        bit.setUnsigned( m_setter[2].m_asterix_data, MuoEp, 5, 5 );
        setFX( 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Manned/Unmanned Operation - Value
     *
     * @param MuoValue :Manned/Unmanned Operation - Value
     *     0   Manned Operation
     *     1   Unmanned Operation
     *         Legal value in [0..1]
     */
    public void setMuoValue( int MuoValue ) {
        bit.checkUnsignedBitValue( MuoValue, 1 );
        bit.setUnsigned( m_setter[2].m_asterix_data, MuoValue, 4, 4 );
        setFX( 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Remain Well Clear Corrective Alert - Populated Bit
     *
     * @param RwcEp :Remain Well Clear Corrective Alert - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public void setRwcEp( int RwcEp ) {
        bit.checkUnsignedBitValue( RwcEp, 1 );
        bit.setUnsigned( m_setter[2].m_asterix_data, RwcEp, 3, 3 );
        setFX( 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Remain Well Clear Corrective Alert - Value
     *
     * @param RwcValue :Remain Well Clear Corrective Alert - Value
     *     0   RWC Corrective Alert not active
     *     1   RWC Corrective Alert active
     *         Legal value in [0..1]
     */
    public void setRwcValue( int RwcValue ) {
        bit.checkUnsignedBitValue( RwcValue, 1 );
        bit.setUnsigned( m_setter[2].m_asterix_data, RwcValue, 2, 2 );
        setFX( 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Detect and Avoid Capabilities - Populated Bit
     *
     * @param DaaEp :Detect and Avoid Capabilities - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public void setDaaEp( int DaaEp ) {
        bit.checkUnsignedBitValue( DaaEp, 1 );
        bit.setUnsigned( m_setter[3].m_asterix_data, DaaEp, 8, 8 );
        setFX( 3 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Detect and Avoid Capabilities - Value
     *
     * @param DaaValue :Detect and Avoid Capabilities - Value
     *     0   No RWC Capability
     *     1   RWC/RA/OCM Capability
     *     2   RWC/OCM Capability
     *     3   Invalid ASTERIX Value
     *         Legal value in [0..3]
     */
    public void setDaaValue( int DaaValue ) {
        bit.checkUnsignedBitValue( DaaValue, 2 );
        bit.setUnsigned( m_setter[3].m_asterix_data, DaaValue, 7, 6 );
        setFX( 3 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Transponder Capability - Populated Bit
     *
     * @param Df17caEp :Transponder Capability - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public void setDf17caEp( int Df17caEp ) {
        bit.checkUnsignedBitValue( Df17caEp, 1 );
        bit.setUnsigned( m_setter[3].m_asterix_data, Df17caEp, 5, 5 );
        setFX( 3 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Transponder Capability - Value
     *
     * @param Df17caValue :Transponder Capability - Value
     *         Legal value in [0..7]
     */
    public void setDf17caValue( int Df17caValue ) {
        bit.checkUnsignedBitValue( Df17caValue, 3 );
        bit.setUnsigned( m_setter[3].m_asterix_data, Df17caValue, 4, 2 );
        setFX( 3 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Sense Vertical & Horizontal - Populated Bit
     *
     * @param SvhEp :Sense Vertical & Horizontal - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public void setSvhEp( int SvhEp ) {
        bit.checkUnsignedBitValue( SvhEp, 1 );
        bit.setUnsigned( m_setter[4].m_asterix_data, SvhEp, 8, 8 );
        setFX( 4 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Detect and Avoid Capabilities - Value
     *
     * @param SvhValue :Detect and Avoid Capabilities - Value
     *     0   Vertical Only
     *     1   Horizontal Only
     *     2   Blended
     *     3   Vertical Only or Horizontal Only per intruder
     *         Legal value in [0..3]
     */
    public void setSvhValue( int SvhValue ) {
        bit.checkUnsignedBitValue( SvhValue, 2 );
        bit.setUnsigned( m_setter[4].m_asterix_data, SvhValue, 7, 6 );
        setFX( 4 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for CAS Type & Capability - Populated Bit
     *
     * @param CatcEp :CAS Type & Capability - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public void setCatcEp( int CatcEp ) {
        bit.checkUnsignedBitValue( CatcEp, 1 );
        bit.setUnsigned( m_setter[4].m_asterix_data, CatcEp, 5, 5 );
        setFX( 4 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for CAS Type & Capability - Value
     *
     * @param CatcValue :CAS Type & Capability - Value
     *     0   Active CAS (TCAS II) or no CAS
     *     1   Active CAS (not TCAS II)
     *     2   Active CAS (not TCAS II) with OCM transmit capability
     *     3   Active CAS of Junior Status
     *     4   Passive CAS with 1030 TCAS Resolution Message receive capability
     *     5   Passive CAS with only OCM receive capability
     *     6   Reserved for future use
     *     7   Reserved for future use
     *         Legal value in [0..7]
     */
    public void setCatcValue( int CatcValue ) {
        bit.checkUnsignedBitValue( CatcValue, 3 );
        bit.setUnsigned( m_setter[4].m_asterix_data, CatcValue, 4, 2 );
        setFX( 4 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Transponder Antenna Offset - Populated Bit
     *
     * @param TaoEp :Transponder Antenna Offset - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public void setTaoEp( int TaoEp ) {
        bit.checkUnsignedBitValue( TaoEp, 1 );
        bit.setUnsigned( m_setter[5].m_asterix_data, TaoEp, 8, 8 );
        setFX( 5 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Transponder Antenna Offset - Value
     *
     * @param TaoValue :Transponder Antenna Offset - Value
     *     0   No Data
     *     1   0 = TAO = 1
     *     2   1 < TAO = 2
     *     3   2 < TAO = 4
     *     4   4 < TAO = 6
     *     30   56 < TAO = 58
     *     31   TAO > 58
     *         Legal value in [0..31]
     */
    public void setTaoValue( int TaoValue ) {
        bit.checkUnsignedBitValue( TaoValue, 5 );
        bit.setUnsigned( m_setter[5].m_asterix_data, TaoValue, 7, 3 );
        setFX( 5 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Spare bits set to zero
     *
     * @param Spare1 :Spare bits set to zero
     *         Legal value in [0..1]
     */
    public void setSpare1( int Spare1 ) {
        bit.checkUnsignedBitValue( Spare1, 1 );
        bit.setUnsigned( m_setter[5].m_asterix_data, Spare1, 2, 2 );
        setFX( 5 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for 1090 ES IN capability
     *
     * @return ES :1090 ES IN capability
     *     0   Target is not 1090 ES IN capable
     *     1   Target is 1090 ES IN capable
     *         Legal value in [0..1]
     */
    public int getES() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 8, 8 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for UAT capability
     *
     * @return UAT :UAT capability
     *     0   Target is not UAT IN capable
     *     1   Target is UAT IN capable
     *         Legal value in [0..1]
     */
    public int getUAT() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 7, 7 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Reduced Capability Equipment - Populated Bit
     *
     * @return RceEp :Reduced Capability Equipment - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public int getRceEp() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 6, 6 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Reduced Capability Equipment - Value
     *
     * @return RceValue :Reduced Capability Equipment - Value
     *     0   Not RCE
     *     1   Traffic Awareness Beacon System
     *     2   Reserved for future use
     *     3   Other RCE
     *         Legal value in [0..3]
     */
    public int getRceValue() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 5, 4 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Reply Rate Limiting - Populated Bit
     *
     * @return RrlEp :Reply Rate Limiting - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public int getRrlEp() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 3, 3 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Reply Rate Limiting - Populated Bit
     *
     * @return RrlValue :Reply Rate Limiting - Populated Bit
     *     0   Reply Rate Limiting is not active
     *     1   Reply Rate Limiting is active
     *         Legal value in [0..1]
     */
    public int getRrlValue() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 2, 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Extension indicator
     *
     * @return FX1 :Extension indicator
     *     0   no extension
     *     1   extension
     *         Legal value in [0..1]
     */
    public boolean isFX1Set() {
        return (bit.getUnsigned( m_setter[0].m_asterix_data, 1, 1 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Priority Status for Version 3 ADS-B - Populated Bit
     *
     * @return Ps3Ep :Priority Status for Version 3 ADS-B - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public int getPs3Ep() {
        return ( int )bit.getUnsigned( m_setter[1].m_asterix_data, 8, 8 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Priority Status for Version 3 ADS-B - Value
     *
     * @return Ps3Value :Priority Status for Version 3 ADS-B - Value
     *     0   No emergency/not reported
     *     1   General emergency
     *     2   UAS/RPAS - Lost Link
     *     3   Minimum fuel
     *     4   No communications
     *     5   Unlawful interference
     *     6   Aircraft in Distress Automatic Activation
     *     7   Aircraft in Distress Manual Activation
     *         Legal value in [0..7]
     */
    public int getPs3Value() {
        return ( int )bit.getUnsigned( m_setter[1].m_asterix_data, 7, 5 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Transmit Power - Populated Bit
     *
     * @return TpwEp :Transmit Power - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public int getTpwEp() {
        return ( int )bit.getUnsigned( m_setter[1].m_asterix_data, 4, 4 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Reduced Capability Equipment - Value
     *
     * @return TwpValue :Reduced Capability Equipment - Value
     *     0   Unavailable, Unknown, or less than 70 W
     *     1   70 W
     *     2   125 W
     *     3   200 W
     *         Legal value in [0..3]
     */
    public int getTwpValue() {
        return ( int )bit.getUnsigned( m_setter[1].m_asterix_data, 3, 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Extension indicator
     *
     * @return FX2 :Extension indicator
     *     0   no extension
     *     1   extension
     *         Legal value in [0..1]
     */
    public boolean isFX2Set() {
        return (bit.getUnsigned( m_setter[1].m_asterix_data, 1, 1 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Transponder Side Indication - Populated Bit
     *
     * @return TsiEp :Transponder Side Indication - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public int getTsiEp() {
        return ( int )bit.getUnsigned( m_setter[2].m_asterix_data, 8, 8 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Transponder Side Indication - Value
     *
     * @return TsiValue :Transponder Side Indication - Value
     *     0   Unknown
     *     1   Transponder #1 (left/pilot side or single)
     *     2   Transponder #2 (right/co-pilot side)
     *     3   Transponder #3 (auxiliary or Back-up)
     *         Legal value in [0..3]
     */
    public int getTsiValue() {
        return ( int )bit.getUnsigned( m_setter[2].m_asterix_data, 7, 6 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Manned/Unmanned Operation - Populated Bit
     *
     * @return MuoEp :Manned/Unmanned Operation - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public int getMuoEp() {
        return ( int )bit.getUnsigned( m_setter[2].m_asterix_data, 5, 5 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Manned/Unmanned Operation - Value
     *
     * @return MuoValue :Manned/Unmanned Operation - Value
     *     0   Manned Operation
     *     1   Unmanned Operation
     *         Legal value in [0..1]
     */
    public int getMuoValue() {
        return ( int )bit.getUnsigned( m_setter[2].m_asterix_data, 4, 4 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Remain Well Clear Corrective Alert - Populated Bit
     *
     * @return RwcEp :Remain Well Clear Corrective Alert - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public int getRwcEp() {
        return ( int )bit.getUnsigned( m_setter[2].m_asterix_data, 3, 3 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Remain Well Clear Corrective Alert - Value
     *
     * @return RwcValue :Remain Well Clear Corrective Alert - Value
     *     0   RWC Corrective Alert not active
     *     1   RWC Corrective Alert active
     *         Legal value in [0..1]
     */
    public int getRwcValue() {
        return ( int )bit.getUnsigned( m_setter[2].m_asterix_data, 2, 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Extension indicator
     *
     * @return FX3 :Extension indicator
     *     0   no extension
     *     1   extension
     *         Legal value in [0..1]
     */
    public boolean isFX3Set() {
        return (bit.getUnsigned( m_setter[2].m_asterix_data, 1, 1 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Detect and Avoid Capabilities - Populated Bit
     *
     * @return DaaEp :Detect and Avoid Capabilities - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public int getDaaEp() {
        return ( int )bit.getUnsigned( m_setter[3].m_asterix_data, 8, 8 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Detect and Avoid Capabilities - Value
     *
     * @return DaaValue :Detect and Avoid Capabilities - Value
     *     0   No RWC Capability
     *     1   RWC/RA/OCM Capability
     *     2   RWC/OCM Capability
     *     3   Invalid ASTERIX Value
     *         Legal value in [0..3]
     */
    public int getDaaValue() {
        return ( int )bit.getUnsigned( m_setter[3].m_asterix_data, 7, 6 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Transponder Capability - Populated Bit
     *
     * @return Df17caEp :Transponder Capability - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public int getDf17caEp() {
        return ( int )bit.getUnsigned( m_setter[3].m_asterix_data, 5, 5 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Transponder Capability - Value
     *
     * @return Df17caValue :Transponder Capability - Value
     *         Legal value in [0..7]
     */
    public int getDf17caValue() {
        return ( int )bit.getUnsigned( m_setter[3].m_asterix_data, 4, 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Extension indicator
     *
     * @return FX4 :Extension indicator
     *     0   no extension
     *     1   extension
     *         Legal value in [0..1]
     */
    public boolean isFX4Set() {
        return (bit.getUnsigned( m_setter[3].m_asterix_data, 1, 1 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Sense Vertical & Horizontal - Populated Bit
     *
     * @return SvhEp :Sense Vertical & Horizontal - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public int getSvhEp() {
        return ( int )bit.getUnsigned( m_setter[4].m_asterix_data, 8, 8 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Detect and Avoid Capabilities - Value
     *
     * @return SvhValue :Detect and Avoid Capabilities - Value
     *     0   Vertical Only
     *     1   Horizontal Only
     *     2   Blended
     *     3   Vertical Only or Horizontal Only per intruder
     *         Legal value in [0..3]
     */
    public int getSvhValue() {
        return ( int )bit.getUnsigned( m_setter[4].m_asterix_data, 7, 6 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for CAS Type & Capability - Populated Bit
     *
     * @return CatcEp :CAS Type & Capability - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public int getCatcEp() {
        return ( int )bit.getUnsigned( m_setter[4].m_asterix_data, 5, 5 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for CAS Type & Capability - Value
     *
     * @return CatcValue :CAS Type & Capability - Value
     *     0   Active CAS (TCAS II) or no CAS
     *     1   Active CAS (not TCAS II)
     *     2   Active CAS (not TCAS II) with OCM transmit capability
     *     3   Active CAS of Junior Status
     *     4   Passive CAS with 1030 TCAS Resolution Message receive capability
     *     5   Passive CAS with only OCM receive capability
     *     6   Reserved for future use
     *     7   Reserved for future use
     *         Legal value in [0..7]
     */
    public int getCatcValue() {
        return ( int )bit.getUnsigned( m_setter[4].m_asterix_data, 4, 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Extension indicator
     *
     * @return FX5 :Extension indicator
     *     0   no extension
     *     1   extension
     *         Legal value in [0..1]
     */
    public boolean isFX5Set() {
        return (bit.getUnsigned( m_setter[4].m_asterix_data, 1, 1 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Transponder Antenna Offset - Populated Bit
     *
     * @return TaoEp :Transponder Antenna Offset - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public int getTaoEp() {
        return ( int )bit.getUnsigned( m_setter[5].m_asterix_data, 8, 8 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Transponder Antenna Offset - Value
     *
     * @return TaoValue :Transponder Antenna Offset - Value
     *     0   No Data
     *     1   0 = TAO = 1
     *     2   1 < TAO = 2
     *     3   2 < TAO = 4
     *     4   4 < TAO = 6
     *     30   56 < TAO = 58
     *     31   TAO > 58
     *         Legal value in [0..31]
     */
    public int getTaoValue() {
        return ( int )bit.getUnsigned( m_setter[5].m_asterix_data, 7, 3 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to zero
     *
     * @return Spare1 :Spare bits set to zero
     *         Legal value in [0..1]
     */
    public int getSpare1() {
        return ( int )bit.getUnsigned( m_setter[5].m_asterix_data, 2, 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Extension indicator
     *
     * @return FX6 :Extension indicator
     *     0   no extension
     *     1   extension
     *         Legal value in [0..1]
     */
    public boolean isFX6Set() {
        return (bit.getUnsigned( m_setter[5].m_asterix_data, 1, 1 ) != 0);
    }

}
