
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

public class Ci021_RE_1_5SubfieldEM1 extends FixedDataItem<Ci021_RE_1_5SubfieldEM1> {

    static final public int SIZE = 2;

    /**
     * @brief class constructor
     *
     */
    public Ci021_RE_1_5SubfieldEM1() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_RE_1_5SubfieldEM1 newInstance() {
    // return new Ci021_RE_1_5SubfieldEM1();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_RE_1_5SubfieldEM1(final Ci021_RE_1_5SubfieldEM1 other) {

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
    public Ci021_RE_1_5SubfieldEM1 set(final Ci021_RE_1_5SubfieldEM1 other) {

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

    // String Ci021_RE_1_5SubfieldEM1::to_string( int ident_chars )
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
     * @brief setter for Code validated
     *
     * @param V :Code validated
     *     0   Code validated
     *     1   Code not validated
     *         Legal value in [0..1]
     */
    public void setV( int V ) {
        bit.checkUnsignedBitValue( V, 1 );
        bit.setUnsigned( m_asterix_data, V, 16, 16 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Spare bits set to 0
     *
     * @param Spare3 :Spare bits set to 0
     *         Legal value in [0..1]
     */
    public void setSpare3( int Spare3 ) {
        bit.checkUnsignedBitValue( Spare3, 1 );
        bit.setUnsigned( m_asterix_data, Spare3, 15, 15 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Mode 1 code from transponder or smoothed
     *
     * @param L :Mode 1 code from transponder or smoothed
     *     0   Mode 1 code as derived from the report of the transponder
     *     1   Smoothed Mode 1 code as provided by a local tracker
     *         Legal value in [0..1]
     */
    public void setL( int L ) {
        bit.checkUnsignedBitValue( L, 1 );
        bit.setUnsigned( m_asterix_data, L, 14, 14 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Spare bits set to 0
     *
     * @param Spare4 :Spare bits set to 0
     *         Legal value in [0..1]
     */
    public void setSpare4( int Spare4 ) {
        bit.checkUnsignedBitValue( Spare4, 1 );
        bit.setUnsigned( m_asterix_data, Spare4, 13, 13 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Extended Mode 1 Code in octal representation
     *
     * @param EM1 :Extended Mode 1 Code in octal representation
     *         Legal value in [0..4095]
     */
    public void setEM1( int EM1 ) {
        bit.checkUnsignedBitValue( EM1, 12 );
        bit.setUnsigned( m_asterix_data, EM1, 12, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Code validated
     *
     * @return V :Code validated
     *     0   Code validated
     *     1   Code not validated
     *         Legal value in [0..1]
     */
    public int getV() {
        return ( int )bit.getUnsigned( m_asterix_data, 16, 16 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to 0
     *
     * @return Spare3 :Spare bits set to 0
     *         Legal value in [0..1]
     */
    public int getSpare3() {
        return ( int )bit.getUnsigned( m_asterix_data, 15, 15 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Mode 1 code from transponder or smoothed
     *
     * @return L :Mode 1 code from transponder or smoothed
     *     0   Mode 1 code as derived from the report of the transponder
     *     1   Smoothed Mode 1 code as provided by a local tracker
     *         Legal value in [0..1]
     */
    public int getL() {
        return ( int )bit.getUnsigned( m_asterix_data, 14, 14 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to 0
     *
     * @return Spare4 :Spare bits set to 0
     *         Legal value in [0..1]
     */
    public int getSpare4() {
        return ( int )bit.getUnsigned( m_asterix_data, 13, 13 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Extended Mode 1 Code in octal representation
     *
     * @return EM1 :Extended Mode 1 Code in octal representation
     *         Legal value in [0..4095]
     */
    public int getEM1() {
        return ( int )bit.getUnsigned( m_asterix_data, 12, 1 );
    }

}
