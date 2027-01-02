
// TYPE: Variable

package atxj.categories.C021Ver2_1;

import atxj.utils.bit;
import atxj.utils.variableFixedItem;
import atxj.common.VariableDataItem;

/**
 * @brief Class Ci021_110_TrajectoryIntent 'Trajectory Intent'
 *  Reports indicating the 4D intended trajectory of the aircraft.
 * Note:
1. NC is set to one when the aircraft will not fly the path described by the TCP data.
2. TCP numbers start from zero.
3. LT = Lateral Type
4. VT = Vertical Type
5. TOV gives the estimated time before reaching the point. It is defined as the absolute time from midnight.
6. TOV is meaningful only if TOA is set to 1.
 */

public class Ci021_110SubfieldTIS extends VariableDataItem<Ci021_110SubfieldTIS> {

    /**
     * @brief class constructor
     *
     */
    public Ci021_110SubfieldTIS() {
        m_setter = new variableFixedItem[] {
            /**
            * Data structure Fixed #1
            * NAV: NAV
            *      Bits 8-8
            * NVB: NVB
            *      Bits 7-7
            * Spare1: Spare bits set to zero
            *      Bits 6-2
            * FX1: Extension Indicator
            *      Bits 1-1
            */
            new variableFixedItem(1)
        };
    }

    /**
     * @brief copy constructor
     *
     */
    public Ci021_110SubfieldTIS(final Ci021_110SubfieldTIS other) {

        m_setter = new variableFixedItem[] {
            /**
            * Data structure Fixed #1
            * NAV: NAV
            *      Bits 8-8
            * NVB: NVB
            *      Bits 7-7
            * Spare1: Spare bits set to zero
            *      Bits 6-2
            * FX1: Extension Indicator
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
    public Ci021_110SubfieldTIS set(final Ci021_110SubfieldTIS other) {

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

    // String Ci021_110SubfieldTIS::to_string( int ident_chars )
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
     * @brief setter for NAV
     *
     * @param NAV :NAV
     *     0   Trajectory Intent Data is available for this aircraft
     *     1   Trajectory Intent Data is not available for this aircraft
     *         Legal value in [0..1]
     */
    public void setNAV( int NAV ) {
        bit.checkUnsignedBitValue( NAV, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, NAV, 8, 8 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for NVB
     *
     * @param NVB :NVB
     *     0   Trajectory Intent Data is valid
     *     1   Trajectory Intent Data is not valid
     *         Legal value in [0..1]
     */
    public void setNVB( int NVB ) {
        bit.checkUnsignedBitValue( NVB, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, NVB, 7, 7 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Spare bits set to zero
     *
     * @param Spare1 :Spare bits set to zero
     *         Legal value in [0..31]
     */
    public void setSpare1( int Spare1 ) {
        bit.checkUnsignedBitValue( Spare1, 5 );
        bit.setUnsigned( m_setter[0].m_asterix_data, Spare1, 6, 2 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for NAV
     *
     * @return NAV :NAV
     *     0   Trajectory Intent Data is available for this aircraft
     *     1   Trajectory Intent Data is not available for this aircraft
     *         Legal value in [0..1]
     */
    public int getNAV() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 8, 8 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for NVB
     *
     * @return NVB :NVB
     *     0   Trajectory Intent Data is valid
     *     1   Trajectory Intent Data is not valid
     *         Legal value in [0..1]
     */
    public int getNVB() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 7, 7 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to zero
     *
     * @return Spare1 :Spare bits set to zero
     *         Legal value in [0..31]
     */
    public int getSpare1() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 6, 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Extension Indicator
     *
     * @return FX1 :Extension Indicator
     *     0   End of Data Item
     *     1   Extension into next extent
     *         Legal value in [0..1]
     */
    public boolean isFX1Set() {
        return (bit.getUnsigned( m_setter[0].m_asterix_data, 1, 1 ) != 0);
    }

}
