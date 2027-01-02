
// TYPE: Fixed

package atxj.categories.C021VerCommon;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_RE_1_5_ReservedExpansionField 'Reserved Expansion Field'
 *  Reserved Expansion Field of ASTERIX Cat 021 (ADS-B Reports), Edition 1.5
 * Note:

 */

public class Ci021_RE_1_5SubfieldXP extends FixedDataItem<Ci021_RE_1_5SubfieldXP> {

    static final public int SIZE = 1;

    /**
     * @brief class constructor
     *
     */
    public Ci021_RE_1_5SubfieldXP() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_RE_1_5SubfieldXP newInstance() {
    // return new Ci021_RE_1_5SubfieldXP();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_RE_1_5SubfieldXP(final Ci021_RE_1_5SubfieldXP other) {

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
    public Ci021_RE_1_5SubfieldXP set(final Ci021_RE_1_5SubfieldXP other) {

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

    // String Ci021_RE_1_5SubfieldXP::to_string( int ident_chars )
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
     * @brief setter for Spare bits set to 0
     *
     * @param Spare5 :Spare bits set to 0
     *         Legal value in [0..3]
     */
    public void setSpare5( int Spare5 ) {
        bit.checkUnsignedBitValue( Spare5, 2 );
        bit.setUnsigned( m_asterix_data, Spare5, 8, 7 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for X-pulse from Mode 5 PIN reply/report
     *
     * @param XP :X-pulse from Mode 5 PIN reply/report
     *     0   X-Pulse not present
     *     1   X-pulse present
     *         Legal value in [0..1]
     */
    public void setXP( int XP ) {
        bit.checkUnsignedBitValue( XP, 1 );
        bit.setUnsigned( m_asterix_data, XP, 6, 6 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for X-pulse from Mode 5 Data reply or Report.
     *
     * @param X5 :X-pulse from Mode 5 Data reply or Report.
     *     0   X-pulse set to zero or no authenticated Data reply or Report received.
     *     1   X-pulse set to one (present)
     *         Legal value in [0..1]
     */
    public void setX5( int X5 ) {
        bit.checkUnsignedBitValue( X5, 1 );
        bit.setUnsigned( m_asterix_data, X5, 5, 5 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for X-pulse from Mode C reply
     *
     * @param XC :X-pulse from Mode C reply
     *     0   X-pulse set to zero or no Mode C reply
     *     1   X-pulse set to one (present)
     *         Legal value in [0..1]
     */
    public void setXC( int XC ) {
        bit.checkUnsignedBitValue( XC, 1 );
        bit.setUnsigned( m_asterix_data, XC, 4, 4 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for X-pulse from Mode 3/A reply
     *
     * @param X3 :X-pulse from Mode 3/A reply
     *     0   X-pulse set to zero or no Mode 3/A reply
     *     1   X-pulse set to one (present)
     *         Legal value in [0..1]
     */
    public void setX3( int X3 ) {
        bit.checkUnsignedBitValue( X3, 1 );
        bit.setUnsigned( m_asterix_data, X3, 3, 3 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for X-pulse from Mode 2 reply
     *
     * @param X2 :X-pulse from Mode 2 reply
     *     0   X-pulse set to zero or no Mode 2 reply
     *     1   X-pulse set to one (present)
     *         Legal value in [0..1]
     */
    public void setX2( int X2 ) {
        bit.checkUnsignedBitValue( X2, 1 );
        bit.setUnsigned( m_asterix_data, X2, 2, 2 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for X-pulse from Mode 1 reply
     *
     * @param X1 :X-pulse from Mode 1 reply
     *     0   X-pulse set to zero or no Mode 1 reply
     *     1   X-pulse set to one (present)
     *         Legal value in [0..1]
     */
    public void setX1( int X1 ) {
        bit.checkUnsignedBitValue( X1, 1 );
        bit.setUnsigned( m_asterix_data, X1, 1, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to 0
     *
     * @return Spare5 :Spare bits set to 0
     *         Legal value in [0..3]
     */
    public int getSpare5() {
        return ( int )bit.getUnsigned( m_asterix_data, 8, 7 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for X-pulse from Mode 5 PIN reply/report
     *
     * @return XP :X-pulse from Mode 5 PIN reply/report
     *     0   X-Pulse not present
     *     1   X-pulse present
     *         Legal value in [0..1]
     */
    public int getXP() {
        return ( int )bit.getUnsigned( m_asterix_data, 6, 6 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for X-pulse from Mode 5 Data reply or Report.
     *
     * @return X5 :X-pulse from Mode 5 Data reply or Report.
     *     0   X-pulse set to zero or no authenticated Data reply or Report received.
     *     1   X-pulse set to one (present)
     *         Legal value in [0..1]
     */
    public int getX5() {
        return ( int )bit.getUnsigned( m_asterix_data, 5, 5 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for X-pulse from Mode C reply
     *
     * @return XC :X-pulse from Mode C reply
     *     0   X-pulse set to zero or no Mode C reply
     *     1   X-pulse set to one (present)
     *         Legal value in [0..1]
     */
    public int getXC() {
        return ( int )bit.getUnsigned( m_asterix_data, 4, 4 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for X-pulse from Mode 3/A reply
     *
     * @return X3 :X-pulse from Mode 3/A reply
     *     0   X-pulse set to zero or no Mode 3/A reply
     *     1   X-pulse set to one (present)
     *         Legal value in [0..1]
     */
    public int getX3() {
        return ( int )bit.getUnsigned( m_asterix_data, 3, 3 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for X-pulse from Mode 2 reply
     *
     * @return X2 :X-pulse from Mode 2 reply
     *     0   X-pulse set to zero or no Mode 2 reply
     *     1   X-pulse set to one (present)
     *         Legal value in [0..1]
     */
    public int getX2() {
        return ( int )bit.getUnsigned( m_asterix_data, 2, 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for X-pulse from Mode 1 reply
     *
     * @return X1 :X-pulse from Mode 1 reply
     *     0   X-pulse set to zero or no Mode 1 reply
     *     1   X-pulse set to one (present)
     *         Legal value in [0..1]
     */
    public int getX1() {
        return ( int )bit.getUnsigned( m_asterix_data, 1, 1 );
    }

}
