
// TYPE Variable

package atxj.categories.C021VerCommon;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.utils.bit;
import atxj.utils.variableFixedItem;

/**
 * @brief Class Ci021_RE_1_5_ReservedExpansionField 'Reserved Expansion Field'
 *  Reserved Expansion Field of ASTERIX Cat 021 (ADS-B Reports), Edition 1.5
 * Note:

 */

public class Ci021_RE_1_5SubfieldSTA implements UapBasedChild<Ci021_RE_1_5SubfieldSTA> {

    // index of the last m_asterix_data touched with a setXXX
    protected int m_last_m_asterix_data_set = 0;

    protected UapBasedParent m_parent = null;
    protected int m_frn = 0xff;

    protected variableFixedItem[] m_setter = new variableFixedItem[] {
        /**
        * Data structure Fixed #7
        * ES: 1090 ES IN capability
        *      Bits 8-8
        * UAT: UAT capability
        *      Bits 7-7
        * RCE_EP: Reduced Capability Equipment - Populated Bit
        *      Bits 6-6
        * RCE_VALUE: Reduced Capability Equipment - Value
        *      Bits 5-4
        * RRL_EP: Reply Rate Limiting - Populated Bit
        *      Bits 3-3
        * RRL_VALUE: Reply Rate Limiting - Populated Bit
        *      Bits 2-2
        * FX1: Extension indicator
        *      Bits 1-1
        */
        new variableFixedItem(1),
        /**
         * Data structure Fixed #8
         * PS3_EP: Priority Status for Version 3 ADS-B - Populated Bit
         *      Bits 8-8
         * PS3_VALUE: Priority Status for Version 3 ADS-B - Value
         *      Bits 7-5
         * TPW_EP: Transmit Power - Populated Bit
         *      Bits 4-4
         * TWP_VALUE: Reduced Capability Equipment - Value
         *      Bits 3-2
         * FX2: Extension indicator
         *      Bits 1-1
         */
        new variableFixedItem(1),
        /**
         * Data structure Fixed #9
         * TSI_EP: Transponder Side Indication - Populated Bit
         *      Bits 8-8
         * TSI_VALUE: Transponder Side Indication - Value
         *      Bits 7-6
         * MUO_EP: Manned/Unmanned Operation - Populated Bit
         *      Bits 5-5
         * MUO_VALUE: Manned/Unmanned Operation - Value
         *      Bits 4-4
         * RWC_EP: Remain Well Clear Corrective Alert - Populated Bit
         *      Bits 3-3
         * RWC_VALUE: Remain Well Clear Corrective Alert - Value
         *      Bits 2-2
         * FX3: Extension indicator
         *      Bits 1-1
         */
        new variableFixedItem(1),
        /**
         * Data structure Fixed #10
         * DAA_EP: Detect and Avoid Capabilities - Populated Bit
         *      Bits 8-8
         * DAA_VALUE: Detect and Avoid Capabilities - Value
         *      Bits 7-6
         * DF17CA_EP: Transponder Capability - Populated Bit
         *      Bits 5-5
         * DF17CA_VALUE: Transponder Capability - Value
         *      Bits 4-2
         * FX4: Extension indicator
         *      Bits 1-1
         */
        new variableFixedItem(1),
        /**
         * Data structure Fixed #11
         * SVH_EP: Sense Vertical & Horizontal - Populated Bit
         *      Bits 8-8
         * SVH_VALUE: Detect and Avoid Capabilities - Value
         *      Bits 7-6
         * CATC_EP: CAS Type & Capability - Populated Bit
         *      Bits 5-5
         * CATC_VALUE: CAS Type & Capability - Value
         *      Bits 4-2
         * FX5: Extension indicator
         *      Bits 1-1
         */
        new variableFixedItem(1),
        /**
         * Data structure Fixed #12
         * TAO_EP: Transponder Antenna Offset - Populated Bit
         *      Bits 8-8
         * TAO_VALUE: Transponder Antenna Offset - Value
         *      Bits 7-3
         * Spare1: Spare bits set to zero
         *      Bits 2-2
         * FX6: Extension indicator
         *      Bits 1-1
         */
        new variableFixedItem(1)
    };

    private void setEmpty() {
        if (m_parent != null)
            m_parent.resetFRN(m_frn);
    }

    private void setFull() {
        if (m_parent != null)
            m_parent.setFRN(m_frn);
    }

    /**
     * @brief class constructor
     *
     */
    public Ci021_RE_1_5SubfieldSTA() {
    }

    public void clear() {
        m_last_m_asterix_data_set = 0;

        for ( int inx =0; inx < m_setter.length; inx++ )
            m_setter[inx].clear();

        setEmpty();
    }

    public boolean isEmpty() {
        // is empty if nobody made a setXXX
        return ( m_last_m_asterix_data_set == 0 );
    }

    /**
     * @brief copy constructor
     *
     */
    public Ci021_RE_1_5SubfieldSTA(final Ci021_RE_1_5SubfieldSTA other) {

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
      * @brief write the class data into an output string
      *
      * @param output_stream: string where the object shall written to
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
        for ( int inx = 0; inx < m_last_m_asterix_data_set; inx++ ) {
            int result = m_setter[inx].serialize(output_stream);
            if (result < 0) {
                // no enough space to copy this item
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        // Compute the size of moved octets
        return (output_stream.count() - marked_position);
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
     *          >=0        : number of bytes red from the input stream
     *         -1 Overflow: reached the end of input string
     */
    public int unserialize(AtxjArrayInputStream input_stream) {

        if (!isUAPSetOrEmpty(m_frn))
            return 0;

        int marked_position = input_stream.count();

        clear();

        for ( int inx = 0; inx < m_setter.length; inx++ ) {

            // get the item at index inx
            variableFixedItem item = m_setter[inx];
            int result = item.unserialize(input_stream);

            if (result < 0) {
                // no space left ==> rollback
                input_stream.rollback(marked_position);
                return -1;
            }

            m_last_m_asterix_data_set = inx + 1;

            if (!item.isFXSet())
                break;

        }

        setFull();

        // return the number of octets used
        return ( input_stream.count() - marked_position );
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

    private void setFX(int fx_index) {

        if (m_last_m_asterix_data_set < fx_index + 1)
            m_last_m_asterix_data_set = fx_index + 1;

        if (fx_index == 0) {
            setFull();
            return;
        }

        if (m_setter[fx_index - 1].isFXSet() == false) {
            bit.setUnsigned(m_setter[fx_index - 1].m_asterix_data, 1, 1, 1);
            setFX(fx_index - 1);
        }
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
     * @param RCE_EP :Reduced Capability Equipment - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public void setRCE_EP( int RCE_EP ) {
        bit.checkUnsignedBitValue( RCE_EP, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, RCE_EP, 6, 6 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Reduced Capability Equipment - Value
     *
     * @param RCE_VALUE :Reduced Capability Equipment - Value
     *     0   Not RCE
     *     1   Traffic Awareness Beacon System
     *     2   Reserved for future use
     *     3   Other RCE
     *         Legal value in [0..3]
     */
    public void setRCE_VALUE( int RCE_VALUE ) {
        bit.checkUnsignedBitValue( RCE_VALUE, 2 );
        bit.setUnsigned( m_setter[0].m_asterix_data, RCE_VALUE, 5, 4 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Reply Rate Limiting - Populated Bit
     *
     * @param RRL_EP :Reply Rate Limiting - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public void setRRL_EP( int RRL_EP ) {
        bit.checkUnsignedBitValue( RRL_EP, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, RRL_EP, 3, 3 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Reply Rate Limiting - Populated Bit
     *
     * @param RRL_VALUE :Reply Rate Limiting - Populated Bit
     *     0   Reply Rate Limiting is not active
     *     1   Reply Rate Limiting is active
     *         Legal value in [0..1]
     */
    public void setRRL_VALUE( int RRL_VALUE ) {
        bit.checkUnsignedBitValue( RRL_VALUE, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, RRL_VALUE, 2, 2 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Priority Status for Version 3 ADS-B - Populated Bit
     *
     * @param PS3_EP :Priority Status for Version 3 ADS-B - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public void setPS3_EP( int PS3_EP ) {
        bit.checkUnsignedBitValue( PS3_EP, 1 );
        bit.setUnsigned( m_setter[1].m_asterix_data, PS3_EP, 8, 8 );
        setFX( 1 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Priority Status for Version 3 ADS-B - Value
     *
     * @param PS3_VALUE :Priority Status for Version 3 ADS-B - Value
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
    public void setPS3_VALUE( int PS3_VALUE ) {
        bit.checkUnsignedBitValue( PS3_VALUE, 3 );
        bit.setUnsigned( m_setter[1].m_asterix_data, PS3_VALUE, 7, 5 );
        setFX( 1 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Transmit Power - Populated Bit
     *
     * @param TPW_EP :Transmit Power - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public void setTPW_EP( int TPW_EP ) {
        bit.checkUnsignedBitValue( TPW_EP, 1 );
        bit.setUnsigned( m_setter[1].m_asterix_data, TPW_EP, 4, 4 );
        setFX( 1 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Reduced Capability Equipment - Value
     *
     * @param TWP_VALUE :Reduced Capability Equipment - Value
     *     0   Unavailable, Unknown, or less than 70 W
     *     1   70 W
     *     2   125 W
     *     3   200 W
     *         Legal value in [0..3]
     */
    public void setTWP_VALUE( int TWP_VALUE ) {
        bit.checkUnsignedBitValue( TWP_VALUE, 2 );
        bit.setUnsigned( m_setter[1].m_asterix_data, TWP_VALUE, 3, 2 );
        setFX( 1 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Transponder Side Indication - Populated Bit
     *
     * @param TSI_EP :Transponder Side Indication - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public void setTSI_EP( int TSI_EP ) {
        bit.checkUnsignedBitValue( TSI_EP, 1 );
        bit.setUnsigned( m_setter[2].m_asterix_data, TSI_EP, 8, 8 );
        setFX( 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Transponder Side Indication - Value
     *
     * @param TSI_VALUE :Transponder Side Indication - Value
     *     0   Unknown
     *     1   Transponder #1 (left/pilot side or single)
     *     2   Transponder #2 (right/co-pilot side)
     *     3   Transponder #3 (auxiliary or Back-up)
     *         Legal value in [0..3]
     */
    public void setTSI_VALUE( int TSI_VALUE ) {
        bit.checkUnsignedBitValue( TSI_VALUE, 2 );
        bit.setUnsigned( m_setter[2].m_asterix_data, TSI_VALUE, 7, 6 );
        setFX( 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Manned/Unmanned Operation - Populated Bit
     *
     * @param MUO_EP :Manned/Unmanned Operation - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public void setMUO_EP( int MUO_EP ) {
        bit.checkUnsignedBitValue( MUO_EP, 1 );
        bit.setUnsigned( m_setter[2].m_asterix_data, MUO_EP, 5, 5 );
        setFX( 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Manned/Unmanned Operation - Value
     *
     * @param MUO_VALUE :Manned/Unmanned Operation - Value
     *     0   Manned Operation
     *     1   Unmanned Operation
     *         Legal value in [0..1]
     */
    public void setMUO_VALUE( int MUO_VALUE ) {
        bit.checkUnsignedBitValue( MUO_VALUE, 1 );
        bit.setUnsigned( m_setter[2].m_asterix_data, MUO_VALUE, 4, 4 );
        setFX( 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Remain Well Clear Corrective Alert - Populated Bit
     *
     * @param RWC_EP :Remain Well Clear Corrective Alert - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public void setRWC_EP( int RWC_EP ) {
        bit.checkUnsignedBitValue( RWC_EP, 1 );
        bit.setUnsigned( m_setter[2].m_asterix_data, RWC_EP, 3, 3 );
        setFX( 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Remain Well Clear Corrective Alert - Value
     *
     * @param RWC_VALUE :Remain Well Clear Corrective Alert - Value
     *     0   RWC Corrective Alert not active
     *     1   RWC Corrective Alert active
     *         Legal value in [0..1]
     */
    public void setRWC_VALUE( int RWC_VALUE ) {
        bit.checkUnsignedBitValue( RWC_VALUE, 1 );
        bit.setUnsigned( m_setter[2].m_asterix_data, RWC_VALUE, 2, 2 );
        setFX( 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Detect and Avoid Capabilities - Populated Bit
     *
     * @param DAA_EP :Detect and Avoid Capabilities - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public void setDAA_EP( int DAA_EP ) {
        bit.checkUnsignedBitValue( DAA_EP, 1 );
        bit.setUnsigned( m_setter[3].m_asterix_data, DAA_EP, 8, 8 );
        setFX( 3 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Detect and Avoid Capabilities - Value
     *
     * @param DAA_VALUE :Detect and Avoid Capabilities - Value
     *     0   No RWC Capability
     *     1   RWC/RA/OCM Capability
     *     2   RWC/OCM Capability
     *     3   Invalid ASTERIX Value
     *         Legal value in [0..3]
     */
    public void setDAA_VALUE( int DAA_VALUE ) {
        bit.checkUnsignedBitValue( DAA_VALUE, 2 );
        bit.setUnsigned( m_setter[3].m_asterix_data, DAA_VALUE, 7, 6 );
        setFX( 3 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Transponder Capability - Populated Bit
     *
     * @param DF17CA_EP :Transponder Capability - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public void setDF17CA_EP( int DF17CA_EP ) {
        bit.checkUnsignedBitValue( DF17CA_EP, 1 );
        bit.setUnsigned( m_setter[3].m_asterix_data, DF17CA_EP, 5, 5 );
        setFX( 3 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Transponder Capability - Value
     *
     * @param DF17CA_VALUE :Transponder Capability - Value
     *         Legal value in [0..7]
     */
    public void setDF17CA_VALUE( int DF17CA_VALUE ) {
        bit.checkUnsignedBitValue( DF17CA_VALUE, 3 );
        bit.setUnsigned( m_setter[3].m_asterix_data, DF17CA_VALUE, 4, 2 );
        setFX( 3 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Sense Vertical & Horizontal - Populated Bit
     *
     * @param SVH_EP :Sense Vertical & Horizontal - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public void setSVH_EP( int SVH_EP ) {
        bit.checkUnsignedBitValue( SVH_EP, 1 );
        bit.setUnsigned( m_setter[4].m_asterix_data, SVH_EP, 8, 8 );
        setFX( 4 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Detect and Avoid Capabilities - Value
     *
     * @param SVH_VALUE :Detect and Avoid Capabilities - Value
     *     0   Vertical Only
     *     1   Horizontal Only
     *     2   Blended
     *     3   Vertical Only or Horizontal Only per intruder
     *         Legal value in [0..3]
     */
    public void setSVH_VALUE( int SVH_VALUE ) {
        bit.checkUnsignedBitValue( SVH_VALUE, 2 );
        bit.setUnsigned( m_setter[4].m_asterix_data, SVH_VALUE, 7, 6 );
        setFX( 4 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for CAS Type & Capability - Populated Bit
     *
     * @param CATC_EP :CAS Type & Capability - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public void setCATC_EP( int CATC_EP ) {
        bit.checkUnsignedBitValue( CATC_EP, 1 );
        bit.setUnsigned( m_setter[4].m_asterix_data, CATC_EP, 5, 5 );
        setFX( 4 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for CAS Type & Capability - Value
     *
     * @param CATC_VALUE :CAS Type & Capability - Value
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
    public void setCATC_VALUE( int CATC_VALUE ) {
        bit.checkUnsignedBitValue( CATC_VALUE, 3 );
        bit.setUnsigned( m_setter[4].m_asterix_data, CATC_VALUE, 4, 2 );
        setFX( 4 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Transponder Antenna Offset - Populated Bit
     *
     * @param TAO_EP :Transponder Antenna Offset - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public void setTAO_EP( int TAO_EP ) {
        bit.checkUnsignedBitValue( TAO_EP, 1 );
        bit.setUnsigned( m_setter[5].m_asterix_data, TAO_EP, 8, 8 );
        setFX( 5 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Transponder Antenna Offset - Value
     *
     * @param TAO_VALUE :Transponder Antenna Offset - Value
     *     0   No Data
     *     1   0 = TAO = 1
     *     2   1 < TAO = 2
     *     3   2 < TAO = 4
     *     4   4 < TAO = 6
     *     30   56 < TAO = 58
     *     31   TAO > 58
     *         Legal value in [0..31]
     */
    public void setTAO_VALUE( int TAO_VALUE ) {
        bit.checkUnsignedBitValue( TAO_VALUE, 5 );
        bit.setUnsigned( m_setter[5].m_asterix_data, TAO_VALUE, 7, 3 );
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
     * @return RCE_EP :Reduced Capability Equipment - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public int getRCE_EP() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 6, 6 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Reduced Capability Equipment - Value
     *
     * @return RCE_VALUE :Reduced Capability Equipment - Value
     *     0   Not RCE
     *     1   Traffic Awareness Beacon System
     *     2   Reserved for future use
     *     3   Other RCE
     *         Legal value in [0..3]
     */
    public int getRCE_VALUE() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 5, 4 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Reply Rate Limiting - Populated Bit
     *
     * @return RRL_EP :Reply Rate Limiting - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public int getRRL_EP() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 3, 3 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Reply Rate Limiting - Populated Bit
     *
     * @return RRL_VALUE :Reply Rate Limiting - Populated Bit
     *     0   Reply Rate Limiting is not active
     *     1   Reply Rate Limiting is active
     *         Legal value in [0..1]
     */
    public int getRRL_VALUE() {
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
     * @return PS3_EP :Priority Status for Version 3 ADS-B - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public int getPS3_EP() {
        return ( int )bit.getUnsigned( m_setter[1].m_asterix_data, 8, 8 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Priority Status for Version 3 ADS-B - Value
     *
     * @return PS3_VALUE :Priority Status for Version 3 ADS-B - Value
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
    public int getPS3_VALUE() {
        return ( int )bit.getUnsigned( m_setter[1].m_asterix_data, 7, 5 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Transmit Power - Populated Bit
     *
     * @return TPW_EP :Transmit Power - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public int getTPW_EP() {
        return ( int )bit.getUnsigned( m_setter[1].m_asterix_data, 4, 4 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Reduced Capability Equipment - Value
     *
     * @return TWP_VALUE :Reduced Capability Equipment - Value
     *     0   Unavailable, Unknown, or less than 70 W
     *     1   70 W
     *     2   125 W
     *     3   200 W
     *         Legal value in [0..3]
     */
    public int getTWP_VALUE() {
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
     * @return TSI_EP :Transponder Side Indication - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public int getTSI_EP() {
        return ( int )bit.getUnsigned( m_setter[2].m_asterix_data, 8, 8 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Transponder Side Indication - Value
     *
     * @return TSI_VALUE :Transponder Side Indication - Value
     *     0   Unknown
     *     1   Transponder #1 (left/pilot side or single)
     *     2   Transponder #2 (right/co-pilot side)
     *     3   Transponder #3 (auxiliary or Back-up)
     *         Legal value in [0..3]
     */
    public int getTSI_VALUE() {
        return ( int )bit.getUnsigned( m_setter[2].m_asterix_data, 7, 6 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Manned/Unmanned Operation - Populated Bit
     *
     * @return MUO_EP :Manned/Unmanned Operation - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public int getMUO_EP() {
        return ( int )bit.getUnsigned( m_setter[2].m_asterix_data, 5, 5 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Manned/Unmanned Operation - Value
     *
     * @return MUO_VALUE :Manned/Unmanned Operation - Value
     *     0   Manned Operation
     *     1   Unmanned Operation
     *         Legal value in [0..1]
     */
    public int getMUO_VALUE() {
        return ( int )bit.getUnsigned( m_setter[2].m_asterix_data, 4, 4 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Remain Well Clear Corrective Alert - Populated Bit
     *
     * @return RWC_EP :Remain Well Clear Corrective Alert - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public int getRWC_EP() {
        return ( int )bit.getUnsigned( m_setter[2].m_asterix_data, 3, 3 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Remain Well Clear Corrective Alert - Value
     *
     * @return RWC_VALUE :Remain Well Clear Corrective Alert - Value
     *     0   RWC Corrective Alert not active
     *     1   RWC Corrective Alert active
     *         Legal value in [0..1]
     */
    public int getRWC_VALUE() {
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
     * @return DAA_EP :Detect and Avoid Capabilities - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public int getDAA_EP() {
        return ( int )bit.getUnsigned( m_setter[3].m_asterix_data, 8, 8 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Detect and Avoid Capabilities - Value
     *
     * @return DAA_VALUE :Detect and Avoid Capabilities - Value
     *     0   No RWC Capability
     *     1   RWC/RA/OCM Capability
     *     2   RWC/OCM Capability
     *     3   Invalid ASTERIX Value
     *         Legal value in [0..3]
     */
    public int getDAA_VALUE() {
        return ( int )bit.getUnsigned( m_setter[3].m_asterix_data, 7, 6 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Transponder Capability - Populated Bit
     *
     * @return DF17CA_EP :Transponder Capability - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public int getDF17CA_EP() {
        return ( int )bit.getUnsigned( m_setter[3].m_asterix_data, 5, 5 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Transponder Capability - Value
     *
     * @return DF17CA_VALUE :Transponder Capability - Value
     *         Legal value in [0..7]
     */
    public int getDF17CA_VALUE() {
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
     * @return SVH_EP :Sense Vertical & Horizontal - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public int getSVH_EP() {
        return ( int )bit.getUnsigned( m_setter[4].m_asterix_data, 8, 8 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Detect and Avoid Capabilities - Value
     *
     * @return SVH_VALUE :Detect and Avoid Capabilities - Value
     *     0   Vertical Only
     *     1   Horizontal Only
     *     2   Blended
     *     3   Vertical Only or Horizontal Only per intruder
     *         Legal value in [0..3]
     */
    public int getSVH_VALUE() {
        return ( int )bit.getUnsigned( m_setter[4].m_asterix_data, 7, 6 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for CAS Type & Capability - Populated Bit
     *
     * @return CATC_EP :CAS Type & Capability - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public int getCATC_EP() {
        return ( int )bit.getUnsigned( m_setter[4].m_asterix_data, 5, 5 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for CAS Type & Capability - Value
     *
     * @return CATC_VALUE :CAS Type & Capability - Value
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
    public int getCATC_VALUE() {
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
     * @return TAO_EP :Transponder Antenna Offset - Populated Bit
     *     0   Element not populated
     *     1   Element populated
     *         Legal value in [0..1]
     */
    public int getTAO_EP() {
        return ( int )bit.getUnsigned( m_setter[5].m_asterix_data, 8, 8 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Transponder Antenna Offset - Value
     *
     * @return TAO_VALUE :Transponder Antenna Offset - Value
     *     0   No Data
     *     1   0 = TAO = 1
     *     2   1 < TAO = 2
     *     3   2 < TAO = 4
     *     4   4 < TAO = 6
     *     30   56 < TAO = 58
     *     31   TAO > 58
     *         Legal value in [0..31]
     */
    public int getTAO_VALUE() {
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
