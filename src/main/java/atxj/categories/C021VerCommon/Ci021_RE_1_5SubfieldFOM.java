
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

public class Ci021_RE_1_5SubfieldFOM extends FixedDataItem<Ci021_RE_1_5SubfieldFOM> {

    static final public int SIZE = 1;

    /**
     * @brief class constructor
     *
     */
    public Ci021_RE_1_5SubfieldFOM() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_RE_1_5SubfieldFOM newInstance() {
    // return new Ci021_RE_1_5SubfieldFOM();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_RE_1_5SubfieldFOM(final Ci021_RE_1_5SubfieldFOM other) {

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
    public Ci021_RE_1_5SubfieldFOM set(final Ci021_RE_1_5SubfieldFOM other) {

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

    // String Ci021_RE_1_5SubfieldFOM::to_string( int ident_chars )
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
     * @param Spare6 :Spare bits set to 0
     *         Legal value in [0..7]
     */
    public void setSpare6( int Spare6 ) {
        bit.checkUnsignedBitValue( Spare6, 3 );
        bit.setUnsigned( m_asterix_data, Spare6, 8, 6 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Figure of Merit Position Accuracy as extracted and provided by a Mode 5 transponder
     *
     * @param FOM :Figure of Merit Position Accuracy as extracted and provided by a Mode 5 transponder
     *         Legal value in [0..31]
     */
    public void setFOM( int FOM ) {
        bit.checkUnsignedBitValue( FOM, 5 );
        bit.setUnsigned( m_asterix_data, FOM, 5, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to 0
     *
     * @return Spare6 :Spare bits set to 0
     *         Legal value in [0..7]
     */
    public int getSpare6() {
        return ( int )bit.getUnsigned( m_asterix_data, 8, 6 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Figure of Merit Position Accuracy as extracted and provided by a Mode 5 transponder
     *
     * @return FOM :Figure of Merit Position Accuracy as extracted and provided by a Mode 5 transponder
     *         Legal value in [0..31]
     */
    public int getFOM() {
        return ( int )bit.getUnsigned( m_asterix_data, 5, 1 );
    }

}
