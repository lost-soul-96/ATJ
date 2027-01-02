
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

public class Ci021_RE_1_5SubfieldBPS extends FixedDataItem<Ci021_RE_1_5SubfieldBPS> {

    static final public int SIZE = 2;

    /**
     * @brief class constructor
     *
     */
    public Ci021_RE_1_5SubfieldBPS() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_RE_1_5SubfieldBPS newInstance() {
    // return new Ci021_RE_1_5SubfieldBPS();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_RE_1_5SubfieldBPS(final Ci021_RE_1_5SubfieldBPS other) {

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
    public Ci021_RE_1_5SubfieldBPS set(final Ci021_RE_1_5SubfieldBPS other) {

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

    // String Ci021_RE_1_5SubfieldBPS::to_string( int ident_chars )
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
     * @param Spare1 :Spare bits set to zero
     *         Legal value in [0..15]
     */
    public void setSpare1( int Spare1 ) {
        bit.checkUnsignedBitValue( Spare1, 4 );
        bit.setUnsigned( m_asterix_data, Spare1, 16, 13 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Barometric Pressure Setting
     *
     * @param BPS :Barometric Pressure Setting
     *         LSB: 0.1 hPa
     *         Legal value in [0..4095]
     */
    public void setBPS( int BPS ) {
        bit.checkUnsignedBitValue( BPS, 12 );
        bit.setUnsigned( m_asterix_data, BPS, 12, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to zero
     *
     * @return Spare1 :Spare bits set to zero
     *         Legal value in [0..15]
     */
    public int getSpare1() {
        return ( int )bit.getUnsigned( m_asterix_data, 16, 13 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Barometric Pressure Setting
     *
     * @return BPS :Barometric Pressure Setting
     *         LSB: 0.1 hPa
     *         Legal value in [0..4095]
     */
    public int getBPS() {
        return ( int )bit.getUnsigned( m_asterix_data, 12, 1 );
    }

}
