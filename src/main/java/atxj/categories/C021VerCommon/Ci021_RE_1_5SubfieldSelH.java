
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

public class Ci021_RE_1_5SubfieldSelH extends FixedDataItem<Ci021_RE_1_5SubfieldSelH> {

    static final public int SIZE = 2;

    /**
     * @brief class constructor
     *
     */
    public Ci021_RE_1_5SubfieldSelH() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_RE_1_5SubfieldSelH newInstance() {
    // return new Ci021_RE_1_5SubfieldSelH();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_RE_1_5SubfieldSelH(final Ci021_RE_1_5SubfieldSelH other) {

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
    public Ci021_RE_1_5SubfieldSelH set(final Ci021_RE_1_5SubfieldSelH other) {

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

    // String Ci021_RE_1_5SubfieldSelH::to_string( int ident_chars )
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
     * @brief setter for Spare bits set to zero
     *
     * @param Spare2 :Spare bits set to zero
     *         Legal value in [0..15]
     */
    public void setSpare2( int Spare2 ) {
        bit.checkUnsignedBitValue( Spare2, 4 );
        bit.setUnsigned( m_asterix_data, Spare2, 16, 13 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Horizontal Reference Direction
     *
     * @param HRD :Horizontal Reference Direction
     *     0   True North
     *     1   Magnetic North
     *         Legal value in [0..1]
     */
    public void setHRD( int HRD ) {
        bit.checkUnsignedBitValue( HRD, 1 );
        bit.setUnsigned( m_asterix_data, HRD, 12, 12 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Selected Heading Status
     *
     * @param Stat :Selected Heading Status
     *     0   Data is either unavailable or invalid
     *     1   Data is available and valid
     *         Legal value in [0..1]
     */
    public void setStat( int Stat ) {
        bit.checkUnsignedBitValue( Stat, 1 );
        bit.setUnsigned( m_asterix_data, Stat, 11, 11 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Selected Heading
     *
     * @param SelH :Selected Heading
     *         LSB: 0.703125 deg
     *         Legal value in [-512..511]
     */
    public void setSelH( int SelH ) {
        bit.checkUnsignedBitValue( SelH, 10 );
        bit.setUnsigned( m_asterix_data, SelH, 10, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to zero
     *
     * @return Spare2 :Spare bits set to zero
     *         Legal value in [0..15]
     */
    public int getSpare2() {
        return ( int )bit.getUnsigned( m_asterix_data, 16, 13 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Horizontal Reference Direction
     *
     * @return HRD :Horizontal Reference Direction
     *     0   True North
     *     1   Magnetic North
     *         Legal value in [0..1]
     */
    public int getHRD() {
        return ( int )bit.getUnsigned( m_asterix_data, 12, 12 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Selected Heading Status
     *
     * @return Stat :Selected Heading Status
     *     0   Data is either unavailable or invalid
     *     1   Data is available and valid
     *         Legal value in [0..1]
     */
    public int getStat() {
        return ( int )bit.getUnsigned( m_asterix_data, 11, 11 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Selected Heading
     *
     * @return SelH :Selected Heading
     *         LSB: 0.703125 deg
     *         Legal value in [-512..511]
     */
    public int getSelH() {
        return ( int )bit.getSigned( m_asterix_data, 10, 1 );
    }

}
