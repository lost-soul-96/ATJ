
// TYPE Variable

package atxj.categories.C021Ver2_6;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.utils.bit;
import atxj.utils.variableFixedItem;

/**
 * @brief Class Ci021_090_QualityIndicators 'Quality Indicators'
 *  ADS-B quality indicators transmitted by a/c according to MOPS version.
 * Note:
1. Apart from the PIC item, all items are defined as per the
                   respective link technology protocol version (MOPS version,
                   see I021/210).
                2. The primary subfield is kept for backwards compatibility reasons.
                   Version 2 NIC-values shall be mapped accordingly. This is required
                   to ensure that downstream systems, which are not capable of
                   interpreting extensions 2 and 3 (because they use an ASTERIX
                   edition earlier than 2.0) still get the required information
                3. Version 1 or Version 2 refers to the MOPS version as defined
                   in data item I021/210, bits 6/4
                4. Version 2 refers to the MOPS version as defined in data item
                   I021/210, bits 6/4
                5. PIC=0 is defined for completeness only. In this case the third
                   extension shall not be generated.
                6. For ED102A/DO260B PIC values of 7 and 9, the NIC supplements
                   for airborne messages (NIC supplements A/B) and surface messages
                   (NIC supplements A/C) are listed.
                   For ED102A/DO260B PIC=8, the NIC supplements A/B for airborne
                   messages are listed.
                   For DO260A PIC values of 7 and 8, the NIC supplement for airborne
                   messages is shown in brackets.
                   The aircraft air-ground status, and hence message type (airborne
                   or surface), is derived from the GBS-bit in I021/040, 1 st extension.
 */

public class Ci021_090_QualityIndicators implements UapBasedChild<Ci021_090_QualityIndicators> {

    // index of the last m_asterix_data touched with a setXXX
    protected int m_last_m_asterix_data_set = 0;

    protected UapBasedParent m_parent = null;
    protected int m_frn = 0xff;

    protected variableFixedItem[] m_setter = new variableFixedItem[] {
        /**
        * Data structure Fixed #0
        * NUCr_or_NACv: Navigation Uncertainty Category for velocity or Navigation Accuracy Category for Velocity
        *      Bits 8-6
        * NUCp_or_NIC: Navigation Uncertainty Category for Position NUCp or Navigation Integrity Category NIC.
        *      Bits 5-2
        * FX1: Extension Indicator
        *      Bits 1-1
        */
        new variableFixedItem(1),
        /**
         * Data structure Fixed #1
         * NICbaro: Navigation Integrity Category for Barometric Altitude
         *      Bits 8-8
         * SIL: Surveillance (version 1) or Source (version 2) Integrity Level
         *      Bits 7-6
         * NACp: Navigation Accuracy Category for Position
         *      Bits 5-2
         * FX2: Extension Indicator
         *      Bits 1-1
         */
        new variableFixedItem(1),
        /**
         * Data structure Fixed #2
         * Spare1: Spare bits set to 0
         *      Bits 8-7
         * SILS: SIL-Supplement
         *      Bits 6-6
         * SDA: Horizontal Position System Design Assurance Level (as defined in version 2)
         *      Bits 5-4
         * GVA: Geometric Altitude Accuracy
         *      Bits 3-2
         * FX3: Extension Indicator
         *      Bits 1-1
         */
        new variableFixedItem(1),
        /**
         * Data structure Fixed #3
         * PIC: Position Integrity Category
         *      Bits 8-5
         * Spare2: Spare bits set to 0
         *      Bits 4-2
         * FX4: Extension Indicator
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
    public Ci021_090_QualityIndicators() {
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
    public Ci021_090_QualityIndicators(final Ci021_090_QualityIndicators other) {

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
    public Ci021_090_QualityIndicators set(final Ci021_090_QualityIndicators other) {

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
        return true;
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

    // String Ci021_090_QualityIndicators::to_string( int ident_chars )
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
     * @brief setter for Navigation Uncertainty Category for velocity or Navigation Accuracy Category for Velocity
     *
     * @param NUCr_or_NACv :Navigation Uncertainty Category for velocity or Navigation Accuracy Category for Velocity
     *         Legal value in [0..7]
     */
    public void setNUCr_or_NACv( int NUCr_or_NACv ) {
        bit.checkUnsignedBitValue( NUCr_or_NACv, 3 );
        bit.setUnsigned( m_setter[0].m_asterix_data, NUCr_or_NACv, 8, 6 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Navigation Uncertainty Category for Position NUCp or Navigation Integrity Category NIC.
     *
     * @param NUCp_or_NIC :Navigation Uncertainty Category for Position NUCp or Navigation Integrity Category NIC.
     *         Legal value in [0..15]
     */
    public void setNUCp_or_NIC( int NUCp_or_NIC ) {
        bit.checkUnsignedBitValue( NUCp_or_NIC, 4 );
        bit.setUnsigned( m_setter[0].m_asterix_data, NUCp_or_NIC, 5, 2 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Navigation Integrity Category for Barometric Altitude
     *
     * @param NICbaro :Navigation Integrity Category for Barometric Altitude
     *         Legal value in [0..1]
     */
    public void setNICbaro( int NICbaro ) {
        bit.checkUnsignedBitValue( NICbaro, 1 );
        bit.setUnsigned( m_setter[1].m_asterix_data, NICbaro, 8, 8 );
        setFX( 1 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Surveillance (version 1) or Source (version 2) Integrity Level
     *
     * @param SIL :Surveillance (version 1) or Source (version 2) Integrity Level
     *         Legal value in [0..3]
     */
    public void setSIL( int SIL ) {
        bit.checkUnsignedBitValue( SIL, 2 );
        bit.setUnsigned( m_setter[1].m_asterix_data, SIL, 7, 6 );
        setFX( 1 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Navigation Accuracy Category for Position
     *
     * @param NACp :Navigation Accuracy Category for Position
     *         Legal value in [0..15]
     */
    public void setNACp( int NACp ) {
        bit.checkUnsignedBitValue( NACp, 4 );
        bit.setUnsigned( m_setter[1].m_asterix_data, NACp, 5, 2 );
        setFX( 1 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Spare bits set to 0
     *
     * @param Spare1 :Spare bits set to 0
     *         Legal value in [0..3]
     */
    public void setSpare1( int Spare1 ) {
        bit.checkUnsignedBitValue( Spare1, 2 );
        bit.setUnsigned( m_setter[2].m_asterix_data, Spare1, 8, 7 );
        setFX( 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for SIL-Supplement
     *
     * @param SILS :SIL-Supplement
     *     0   Measured per flight-hour
     *     1   Measured per sample
     *         Legal value in [0..1]
     */
    public void setSILS( int SILS ) {
        bit.checkUnsignedBitValue( SILS, 1 );
        bit.setUnsigned( m_setter[2].m_asterix_data, SILS, 6, 6 );
        setFX( 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Horizontal Position System Design Assurance Level (as defined in version 2)
     *
     * @param SDA :Horizontal Position System Design Assurance Level (as defined in version 2)
     *         Legal value in [0..3]
     */
    public void setSDA( int SDA ) {
        bit.checkUnsignedBitValue( SDA, 2 );
        bit.setUnsigned( m_setter[2].m_asterix_data, SDA, 5, 4 );
        setFX( 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Geometric Altitude Accuracy
     *
     * @param GVA :Geometric Altitude Accuracy
     *         Legal value in [0..3]
     */
    public void setGVA( int GVA ) {
        bit.checkUnsignedBitValue( GVA, 2 );
        bit.setUnsigned( m_setter[2].m_asterix_data, GVA, 3, 2 );
        setFX( 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Position Integrity Category
     *
     * @param PIC :Position Integrity Category
     *         Legal value in [0..15]
     */
    public void setPIC( int PIC ) {
        bit.checkUnsignedBitValue( PIC, 4 );
        bit.setUnsigned( m_setter[3].m_asterix_data, PIC, 8, 5 );
        setFX( 3 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Spare bits set to 0
     *
     * @param Spare2 :Spare bits set to 0
     *         Legal value in [0..7]
     */
    public void setSpare2( int Spare2 ) {
        bit.checkUnsignedBitValue( Spare2, 3 );
        bit.setUnsigned( m_setter[3].m_asterix_data, Spare2, 4, 2 );
        setFX( 3 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Navigation Uncertainty Category for velocity or Navigation Accuracy Category for Velocity
     *
     * @return NUCr_or_NACv :Navigation Uncertainty Category for velocity or Navigation Accuracy Category for Velocity
     *         Legal value in [0..7]
     */
    public int getNUCr_or_NACv() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 8, 6 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Navigation Uncertainty Category for Position NUCp or Navigation Integrity Category NIC.
     *
     * @return NUCp_or_NIC :Navigation Uncertainty Category for Position NUCp or Navigation Integrity Category NIC.
     *         Legal value in [0..15]
     */
    public int getNUCp_or_NIC() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 5, 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Extension Indicator
     *
     * @return FX1 :Extension Indicator
     *     0   End of Data Item
     *     1   Extension into first extent
     *         Legal value in [0..1]
     */
    public boolean isFX1Set() {
        return (bit.getUnsigned( m_setter[0].m_asterix_data, 1, 1 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Navigation Integrity Category for Barometric Altitude
     *
     * @return NICbaro :Navigation Integrity Category for Barometric Altitude
     *         Legal value in [0..1]
     */
    public int getNICbaro() {
        return ( int )bit.getUnsigned( m_setter[1].m_asterix_data, 8, 8 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Surveillance (version 1) or Source (version 2) Integrity Level
     *
     * @return SIL :Surveillance (version 1) or Source (version 2) Integrity Level
     *         Legal value in [0..3]
     */
    public int getSIL() {
        return ( int )bit.getUnsigned( m_setter[1].m_asterix_data, 7, 6 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Navigation Accuracy Category for Position
     *
     * @return NACp :Navigation Accuracy Category for Position
     *         Legal value in [0..15]
     */
    public int getNACp() {
        return ( int )bit.getUnsigned( m_setter[1].m_asterix_data, 5, 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Extension Indicator
     *
     * @return FX2 :Extension Indicator
     *     0   End of Data Item
     *     1   Extension into next extent
     *         Legal value in [0..1]
     */
    public boolean isFX2Set() {
        return (bit.getUnsigned( m_setter[1].m_asterix_data, 1, 1 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to 0
     *
     * @return Spare1 :Spare bits set to 0
     *         Legal value in [0..3]
     */
    public int getSpare1() {
        return ( int )bit.getUnsigned( m_setter[2].m_asterix_data, 8, 7 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for SIL-Supplement
     *
     * @return SILS :SIL-Supplement
     *     0   Measured per flight-hour
     *     1   Measured per sample
     *         Legal value in [0..1]
     */
    public int getSILS() {
        return ( int )bit.getUnsigned( m_setter[2].m_asterix_data, 6, 6 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Horizontal Position System Design Assurance Level (as defined in version 2)
     *
     * @return SDA :Horizontal Position System Design Assurance Level (as defined in version 2)
     *         Legal value in [0..3]
     */
    public int getSDA() {
        return ( int )bit.getUnsigned( m_setter[2].m_asterix_data, 5, 4 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Geometric Altitude Accuracy
     *
     * @return GVA :Geometric Altitude Accuracy
     *         Legal value in [0..3]
     */
    public int getGVA() {
        return ( int )bit.getUnsigned( m_setter[2].m_asterix_data, 3, 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Extension Indicator
     *
     * @return FX3 :Extension Indicator
     *     0   End of Data Item
     *     1   Extension into next extent
     *         Legal value in [0..1]
     */
    public boolean isFX3Set() {
        return (bit.getUnsigned( m_setter[2].m_asterix_data, 1, 1 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Position Integrity Category
     *
     * @return PIC :Position Integrity Category
     *         Legal value in [0..15]
     */
    public int getPIC() {
        return ( int )bit.getUnsigned( m_setter[3].m_asterix_data, 8, 5 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to 0
     *
     * @return Spare2 :Spare bits set to 0
     *         Legal value in [0..7]
     */
    public int getSpare2() {
        return ( int )bit.getUnsigned( m_setter[3].m_asterix_data, 4, 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Extension Indicator
     *
     * @return FX4 :Extension Indicator
     *     0   End of Data Item
     *     1   Extension into next extent
     *         Legal value in [0..1]
     */
    public boolean isFX4Set() {
        return (bit.getUnsigned( m_setter[3].m_asterix_data, 1, 1 ) != 0);
    }

}
