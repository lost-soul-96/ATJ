
// TYPE: Fixed

package atxj.categories.C021Ver2_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_200_TargetStatus 'Target Status'
 *  Status of the target
 * Note:
Bit-8 (ICF), when set to '1' indicates that new information is available in the Mode S GICB registers 40, 41 or 42.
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
     * @brief setter for Spare bits set to zero
     *
     * @param Spare1 :Spare bits set to zero
     *         Legal value in [0..1]
     */
    public void setSpare1( int Spare1 ) {
        bit.checkUnsignedBitValue( Spare1, 1 );
        bit.setUnsigned( m_asterix_data, Spare1, 6, 6 );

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
     * @brief getter for Spare bits set to zero
     *
     * @return Spare1 :Spare bits set to zero
     *         Legal value in [0..1]
     */
    public int getSpare1() {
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
