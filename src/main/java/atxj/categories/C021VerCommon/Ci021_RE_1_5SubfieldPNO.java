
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

public class Ci021_RE_1_5SubfieldPNO extends FixedDataItem<Ci021_RE_1_5SubfieldPNO> {

    static final public int SIZE = 4;

    /**
     * @brief class constructor
     *
     */
    public Ci021_RE_1_5SubfieldPNO() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_RE_1_5SubfieldPNO newInstance() {
    // return new Ci021_RE_1_5SubfieldPNO();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_RE_1_5SubfieldPNO(final Ci021_RE_1_5SubfieldPNO other) {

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
    public Ci021_RE_1_5SubfieldPNO set(final Ci021_RE_1_5SubfieldPNO other) {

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

    // String Ci021_RE_1_5SubfieldPNO::to_string( int ident_chars )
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
     * @param Spare1 :Spare bits set to 0
     *         Legal value in [0..3]
     */
    public void setSpare1( int Spare1 ) {
        bit.checkUnsignedBitValue( Spare1, 2 );
        bit.setUnsigned( m_asterix_data, Spare1, 32, 31 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for PIN Code
     *
     * @param PIN :PIN Code
     *         Legal value in [0..16383]
     */
    public void setPIN( int PIN ) {
        bit.checkUnsignedBitValue( PIN, 14 );
        bit.setUnsigned( m_asterix_data, PIN, 30, 17 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Spare bits set to 0
     *
     * @param Spare2 :Spare bits set to 0
     *         Legal value in [0..31]
     */
    public void setSpare2( int Spare2 ) {
        bit.checkUnsignedBitValue( Spare2, 5 );
        bit.setUnsigned( m_asterix_data, Spare2, 16, 12 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for National Origin Code
     *
     * @param NO :National Origin Code
     *         Legal value in [0..2047]
     */
    public void setNO( int NO ) {
        bit.checkUnsignedBitValue( NO, 11 );
        bit.setUnsigned( m_asterix_data, NO, 11, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to 0
     *
     * @return Spare1 :Spare bits set to 0
     *         Legal value in [0..3]
     */
    public int getSpare1() {
        return ( int )bit.getUnsigned( m_asterix_data, 32, 31 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for PIN Code
     *
     * @return PIN :PIN Code
     *         Legal value in [0..16383]
     */
    public int getPIN() {
        return ( int )bit.getUnsigned( m_asterix_data, 30, 17 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to 0
     *
     * @return Spare2 :Spare bits set to 0
     *         Legal value in [0..31]
     */
    public int getSpare2() {
        return ( int )bit.getUnsigned( m_asterix_data, 16, 12 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for National Origin Code
     *
     * @return NO :National Origin Code
     *         Legal value in [0..2047]
     */
    public int getNO() {
        return ( int )bit.getUnsigned( m_asterix_data, 11, 1 );
    }

}
