
// TYPE: Variable

package atxj.categories.C021Ver2_6;

import atxj.utils.bit;
import atxj.utils.variableFixedItem;
import atxj.common.VariableDataItem;

/**
 * @brief Class Ci021_271_SurfaceCapabilitiesAndCharacteristics 'Surface Capabilities and Characteristics'
 *  Operational capabilities of the aircraft while on the ground.
 * Note:
1. Version 2 (as defined in I021/210, bits 6/4) data technology protocols encode 'No Data or Unknown' with value 0. In this case data item I021/271, first extension is not generated.
2. As of edition 2.2 the structure of this data item has been changed. Edition 2.2 is not backwards compatible with previous editions.
 */

public class Ci021_271_SurfaceCapabilitiesAndCharacteristics extends VariableDataItem<Ci021_271_SurfaceCapabilitiesAndCharacteristics> {

    /**
     * @brief class constructor
     *
     */
    public Ci021_271_SurfaceCapabilitiesAndCharacteristics() {
        m_setter = new variableFixedItem[] {
            /**
            * Data structure Fixed #0
            * Spare1: Spare bits set to zero
            *      Bits 8-7
            * POA: Position Offset Applied
            *      Bits 6-6
            * CdtiS: Cockpit Display of Traffic Information Surface
            *      Bits 5-5
            * B2Low: Class B2 Transmit Power Less Than 70 Watts
            *      Bits 4-4
            * RAS: Receiving ATC Services
            *      Bits 3-3
            * IDENT: Setting of IDENT Switch
            *      Bits 2-2
            * FX1: FX Extension indicator
            *      Bits 1-1
            */
            new variableFixedItem(1),
            /**
             * Data structure Fixed #1
             * LW: Length and Width of the Aircraft
             *      Bits 8-5
             * Spare2: Spare bits set to zero
             *      Bits 4-2
             * FX2: Extension indicator
             *      Bits 1-1
             */
            new variableFixedItem(1)
        };
    }

    /**
     * @brief copy constructor
     *
     */
    public Ci021_271_SurfaceCapabilitiesAndCharacteristics(final Ci021_271_SurfaceCapabilitiesAndCharacteristics other) {

        m_setter = new variableFixedItem[] {
            /**
            * Data structure Fixed #0
            * Spare1: Spare bits set to zero
            *      Bits 8-7
            * POA: Position Offset Applied
            *      Bits 6-6
            * CdtiS: Cockpit Display of Traffic Information Surface
            *      Bits 5-5
            * B2Low: Class B2 Transmit Power Less Than 70 Watts
            *      Bits 4-4
            * RAS: Receiving ATC Services
            *      Bits 3-3
            * IDENT: Setting of IDENT Switch
            *      Bits 2-2
            * FX1: FX Extension indicator
            *      Bits 1-1
            */
            new variableFixedItem(1),
            /**
             * Data structure Fixed #1
             * LW: Length and Width of the Aircraft
             *      Bits 8-5
             * Spare2: Spare bits set to zero
             *      Bits 4-2
             * FX2: Extension indicator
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
    public Ci021_271_SurfaceCapabilitiesAndCharacteristics set(final Ci021_271_SurfaceCapabilitiesAndCharacteristics other) {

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

    // String Ci021_271_SurfaceCapabilitiesAndCharacteristics::to_string( int ident_chars )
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
     * @brief setter for Spare bits set to zero
     *
     * @param Spare1 :Spare bits set to zero
     *         Legal value in [0..3]
     */
    public void setSpare1( int Spare1 ) {
        bit.checkUnsignedBitValue( Spare1, 2 );
        bit.setUnsigned( m_setter[0].m_asterix_data, Spare1, 8, 7 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Position Offset Applied
     *
     * @param POA :Position Offset Applied
     *     0   Position transmitted is not ADS-B position reference point
     *     1   Position transmitted is the ADS-B position reference point
     *         Legal value in [0..1]
     */
    public void setPOA( int POA ) {
        bit.checkUnsignedBitValue( POA, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, POA, 6, 6 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Cockpit Display of Traffic Information Surface
     *
     * @param CdtiS :Cockpit Display of Traffic Information Surface
     *     0   CDTI not operational
     *     1   CDTI operational
     *         Legal value in [0..1]
     */
    public void setCdtiS( int CdtiS ) {
        bit.checkUnsignedBitValue( CdtiS, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, CdtiS, 5, 5 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Class B2 Transmit Power Less Than 70 Watts
     *
     * @param B2Low :Class B2 Transmit Power Less Than 70 Watts
     *     0   >= 70 Watts
     *     1   < 70 Watts
     *         Legal value in [0..1]
     */
    public void setB2Low( int B2Low ) {
        bit.checkUnsignedBitValue( B2Low, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, B2Low, 4, 4 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Receiving ATC Services
     *
     * @param RAS :Receiving ATC Services
     *     0   Aircraft not receiving ATC-services
     *     1   Aircraft receiving ATC services
     *         Legal value in [0..1]
     */
    public void setRAS( int RAS ) {
        bit.checkUnsignedBitValue( RAS, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, RAS, 3, 3 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Setting of IDENT Switch
     *
     * @param IDENT :Setting of IDENT Switch
     *     0   IDENT switch not active
     *     1   IDENT switch active
     *         Legal value in [0..1]
     */
    public void setIDENT( int IDENT ) {
        bit.checkUnsignedBitValue( IDENT, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, IDENT, 2, 2 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Length and Width of the Aircraft
     *
     * @param LW :Length and Width of the Aircraft
     *         Legal value in [0..15]
     */
    public void setLW( int LW ) {
        bit.checkUnsignedBitValue( LW, 4 );
        bit.setUnsigned( m_setter[1].m_asterix_data, LW, 8, 5 );
        setFX( 1 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Spare bits set to zero
     *
     * @param Spare2 :Spare bits set to zero
     *         Legal value in [0..7]
     */
    public void setSpare2( int Spare2 ) {
        bit.checkUnsignedBitValue( Spare2, 3 );
        bit.setUnsigned( m_setter[1].m_asterix_data, Spare2, 4, 2 );
        setFX( 1 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to zero
     *
     * @return Spare1 :Spare bits set to zero
     *         Legal value in [0..3]
     */
    public int getSpare1() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 8, 7 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Position Offset Applied
     *
     * @return POA :Position Offset Applied
     *     0   Position transmitted is not ADS-B position reference point
     *     1   Position transmitted is the ADS-B position reference point
     *         Legal value in [0..1]
     */
    public int getPOA() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 6, 6 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Cockpit Display of Traffic Information Surface
     *
     * @return CdtiS :Cockpit Display of Traffic Information Surface
     *     0   CDTI not operational
     *     1   CDTI operational
     *         Legal value in [0..1]
     */
    public int getCdtiS() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 5, 5 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Class B2 Transmit Power Less Than 70 Watts
     *
     * @return B2Low :Class B2 Transmit Power Less Than 70 Watts
     *     0   >= 70 Watts
     *     1   < 70 Watts
     *         Legal value in [0..1]
     */
    public int getB2Low() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 4, 4 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Receiving ATC Services
     *
     * @return RAS :Receiving ATC Services
     *     0   Aircraft not receiving ATC-services
     *     1   Aircraft receiving ATC services
     *         Legal value in [0..1]
     */
    public int getRAS() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 3, 3 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Setting of IDENT Switch
     *
     * @return IDENT :Setting of IDENT Switch
     *     0   IDENT switch not active
     *     1   IDENT switch active
     *         Legal value in [0..1]
     */
    public int getIDENT() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 2, 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for FX Extension indicator
     *
     * @return FX1 :FX Extension indicator
     *     0   no extension
     *     1   extension into first extent
     *         Legal value in [0..1]
     */
    public boolean isFX1Set() {
        return (bit.getUnsigned( m_setter[0].m_asterix_data, 1, 1 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Length and Width of the Aircraft
     *
     * @return LW :Length and Width of the Aircraft
     *         Legal value in [0..15]
     */
    public int getLW() {
        return ( int )bit.getUnsigned( m_setter[1].m_asterix_data, 8, 5 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to zero
     *
     * @return Spare2 :Spare bits set to zero
     *         Legal value in [0..7]
     */
    public int getSpare2() {
        return ( int )bit.getUnsigned( m_setter[1].m_asterix_data, 4, 2 );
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

}
