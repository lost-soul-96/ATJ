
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

public class Ci021_RE_1_5SubfieldM2 extends FixedDataItem<Ci021_RE_1_5SubfieldM2> {

    static final public int SIZE = 2;

    /**
     * @brief class constructor
     *
     */
    public Ci021_RE_1_5SubfieldM2() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_RE_1_5SubfieldM2 newInstance() {
    // return new Ci021_RE_1_5SubfieldM2();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_RE_1_5SubfieldM2(final Ci021_RE_1_5SubfieldM2 other) {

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
    public Ci021_RE_1_5SubfieldM2 set(final Ci021_RE_1_5SubfieldM2 other) {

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

    // String Ci021_RE_1_5SubfieldM2::to_string( int ident_chars )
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
     * @param Spare7 :Spare bits set to 0
     *         Legal value in [0..1]
     */
    public void setSpare7( int Spare7 ) {
        bit.checkUnsignedBitValue( Spare7, 1 );
        bit.setUnsigned( m_asterix_data, Spare7, 15, 15 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Mode 2 code from transponder or smoothed
     *
     * @param L :Mode 2 code from transponder or smoothed
     *     0   Mode-2 code as derived from the reply of the transponder
     *     1   Smoothed Mode-2 code as provided by a local tracker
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
     * @param Spare8 :Spare bits set to 0
     *         Legal value in [0..1]
     */
    public void setSpare8( int Spare8 ) {
        bit.checkUnsignedBitValue( Spare8, 1 );
        bit.setUnsigned( m_asterix_data, Spare8, 13, 13 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Mode-2 code in octal representation
     *
     * @param M2 :Mode-2 code in octal representation
     *         Legal value in [0..4095]
     */
    public void setM2( int M2 ) {
        bit.checkUnsignedBitValue( M2, 12 );
        bit.setUnsigned( m_asterix_data, M2, 12, 1 );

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
     * @return Spare7 :Spare bits set to 0
     *         Legal value in [0..1]
     */
    public int getSpare7() {
        return ( int )bit.getUnsigned( m_asterix_data, 15, 15 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Mode 2 code from transponder or smoothed
     *
     * @return L :Mode 2 code from transponder or smoothed
     *     0   Mode-2 code as derived from the reply of the transponder
     *     1   Smoothed Mode-2 code as provided by a local tracker
     *         Legal value in [0..1]
     */
    public int getL() {
        return ( int )bit.getUnsigned( m_asterix_data, 14, 14 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to 0
     *
     * @return Spare8 :Spare bits set to 0
     *         Legal value in [0..1]
     */
    public int getSpare8() {
        return ( int )bit.getUnsigned( m_asterix_data, 13, 13 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Mode-2 code in octal representation
     *
     * @return M2 :Mode-2 code in octal representation
     *         Legal value in [0..4095]
     */
    public int getM2() {
        return ( int )bit.getUnsigned( m_asterix_data, 12, 1 );
    }

}
