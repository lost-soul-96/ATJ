
// TYPE: Variable

package atxj.categories.C021Ver2_6;

import atxj.utils.bit;
import atxj.utils.variableFixedItem;
import atxj.common.VariableDataItem;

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

public class Ci021_090_QualityIndicators extends VariableDataItem<Ci021_090_QualityIndicators> {

    /**
     * @brief class constructor
     *
     */
    public Ci021_090_QualityIndicators() {
        m_setter = new variableFixedItem[] {
            /**
            * Data structure Fixed #0
            * NucrOrNacv: Navigation Uncertainty Category for velocity or Navigation Accuracy Category for Velocity
            *      Bits 8-6
            * NucpOrNic: Navigation Uncertainty Category for Position NUCp or Navigation Integrity Category NIC.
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
    }

    /**
     * @brief copy constructor
     *
     */
    public Ci021_090_QualityIndicators(final Ci021_090_QualityIndicators other) {

        m_setter = new variableFixedItem[] {
            /**
            * Data structure Fixed #0
            * NucrOrNacv: Navigation Uncertainty Category for velocity or Navigation Accuracy Category for Velocity
            *      Bits 8-6
            * NucpOrNic: Navigation Uncertainty Category for Position NUCp or Navigation Integrity Category NIC.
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
     * @brief checks if this data items is mandatory
     *
     * @return
     *         true mandatory
     *
     */
    public static boolean mandatory() {
        return true;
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
     * @param NucrOrNacv :Navigation Uncertainty Category for velocity or Navigation Accuracy Category for Velocity
     *         Legal value in [0..7]
     */
    public void setNucrOrNacv( int NucrOrNacv ) {
        bit.checkUnsignedBitValue( NucrOrNacv, 3 );
        bit.setUnsigned( m_setter[0].m_asterix_data, NucrOrNacv, 8, 6 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Navigation Uncertainty Category for Position NUCp or Navigation Integrity Category NIC.
     *
     * @param NucpOrNic :Navigation Uncertainty Category for Position NUCp or Navigation Integrity Category NIC.
     *         Legal value in [0..15]
     */
    public void setNucpOrNic( int NucpOrNic ) {
        bit.checkUnsignedBitValue( NucpOrNic, 4 );
        bit.setUnsigned( m_setter[0].m_asterix_data, NucpOrNic, 5, 2 );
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
     * @return NucrOrNacv :Navigation Uncertainty Category for velocity or Navigation Accuracy Category for Velocity
     *         Legal value in [0..7]
     */
    public int getNucrOrNacv() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 8, 6 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Navigation Uncertainty Category for Position NUCp or Navigation Integrity Category NIC.
     *
     * @return NucpOrNic :Navigation Uncertainty Category for Position NUCp or Navigation Integrity Category NIC.
     *         Legal value in [0..15]
     */
    public int getNucpOrNic() {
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
