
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

public class Ci021_RE_1_5SubfieldSGV extends VariableDataItem<Ci021_RE_1_5SubfieldSGV> {

    /**
     * @brief class constructor
     *
     */
    public Ci021_RE_1_5SubfieldSGV() {
        m_setter = new variableFixedItem[] {
            /**
            * Data structure Fixed #5
            * STP: Aircraft stopped
            *      Bits 16-16
            * HTS: Heading/Ground Track
            *      Bits 15-15
            * HTT: Heading/Ground data
            *      Bits 14-14
            * HRD: SGV Horizontal Reference Direction
            *      Bits 13-13
            * GSS: Ground Speed
            *      Bits 12-2
            * FX1: Extension indicator
            *      Bits 1-1
            */
            new variableFixedItem(2),
            /**
             * Data structure Fixed #6
             * HGT: Heading/Ground Track information
             *      Bits 8-2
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
    public Ci021_RE_1_5SubfieldSGV(final Ci021_RE_1_5SubfieldSGV other) {

        m_setter = new variableFixedItem[] {
            /**
            * Data structure Fixed #5
            * STP: Aircraft stopped
            *      Bits 16-16
            * HTS: Heading/Ground Track
            *      Bits 15-15
            * HTT: Heading/Ground data
            *      Bits 14-14
            * HRD: SGV Horizontal Reference Direction
            *      Bits 13-13
            * GSS: Ground Speed
            *      Bits 12-2
            * FX1: Extension indicator
            *      Bits 1-1
            */
            new variableFixedItem(2),
            /**
             * Data structure Fixed #6
             * HGT: Heading/Ground Track information
             *      Bits 8-2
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
    public Ci021_RE_1_5SubfieldSGV set(final Ci021_RE_1_5SubfieldSGV other) {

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

    // String Ci021_RE_1_5SubfieldSGV::to_string( int ident_chars )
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
     * @brief setter for Aircraft stopped
     *
     * @param STP :Aircraft stopped
     *     0   Aircraft has not stopped
     *     1   Aircraft has stopped
     *         Legal value in [0..1]
     */
    public void setSTP( int STP ) {
        bit.checkUnsignedBitValue( STP, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, STP, 16, 16 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Heading/Ground Track
     *
     * @param HTS :Heading/Ground Track
     *     0   Heading/Ground Track is not valid
     *     1   Heading/Ground Track is valid
     *         Legal value in [0..1]
     */
    public void setHTS( int HTS ) {
        bit.checkUnsignedBitValue( HTS, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, HTS, 15, 15 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Heading/Ground data
     *
     * @param HTT :Heading/Ground data
     *     0   Heading data provided
     *     1   Ground Track provided
     *         Legal value in [0..1]
     */
    public void setHTT( int HTT ) {
        bit.checkUnsignedBitValue( HTT, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, HTT, 14, 14 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for SGV Horizontal Reference Direction
     *
     * @param HRD :SGV Horizontal Reference Direction
     *     0   True North
     *     1   Magnetic North
     *         Legal value in [0..1]
     */
    public void setHRD( int HRD ) {
        bit.checkUnsignedBitValue( HRD, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, HRD, 13, 13 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Ground Speed
     *
     * @param GSS :Ground Speed
     *         LSB: 0.125 kt
     *         Legal value in [0..2047]
     */
    public void setGSS( int GSS ) {
        bit.checkUnsignedBitValue( GSS, 11 );
        bit.setUnsigned( m_setter[0].m_asterix_data, GSS, 12, 2 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Heading/Ground Track information
     *
     * @param HGT :Heading/Ground Track information
     *         LSB: 2.8125 deg
     *         Legal value in [0..127]
     */
    public void setHGT( int HGT ) {
        bit.checkUnsignedBitValue( HGT, 7 );
        bit.setUnsigned( m_setter[1].m_asterix_data, HGT, 8, 2 );
        setFX( 1 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Aircraft stopped
     *
     * @return STP :Aircraft stopped
     *     0   Aircraft has not stopped
     *     1   Aircraft has stopped
     *         Legal value in [0..1]
     */
    public int getSTP() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 16, 16 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Heading/Ground Track
     *
     * @return HTS :Heading/Ground Track
     *     0   Heading/Ground Track is not valid
     *     1   Heading/Ground Track is valid
     *         Legal value in [0..1]
     */
    public int getHTS() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 15, 15 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Heading/Ground data
     *
     * @return HTT :Heading/Ground data
     *     0   Heading data provided
     *     1   Ground Track provided
     *         Legal value in [0..1]
     */
    public int getHTT() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 14, 14 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for SGV Horizontal Reference Direction
     *
     * @return HRD :SGV Horizontal Reference Direction
     *     0   True North
     *     1   Magnetic North
     *         Legal value in [0..1]
     */
    public int getHRD() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 13, 13 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Ground Speed
     *
     * @return GSS :Ground Speed
     *         LSB: 0.125 kt
     *         Legal value in [0..2047]
     */
    public int getGSS() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 12, 2 );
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
     * @brief getter for Heading/Ground Track information
     *
     * @return HGT :Heading/Ground Track information
     *         LSB: 2.8125 deg
     *         Legal value in [0..127]
     */
    public int getHGT() {
        return ( int )bit.getUnsigned( m_setter[1].m_asterix_data, 8, 2 );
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
