
// TYPE: Fixed

package atxj.categories.CBDSVer1_0;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class CBDS_00_BDSRegister 'BDS register'
 *  BDS register
 * Note:

 */

public class CBDS_00_BDSRegister extends FixedDataItem<CBDS_00_BDSRegister> {

    static final public int SIZE = 8;

    /**
     * @brief class constructor
     *
     */
    public CBDS_00_BDSRegister() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected CBDS_00_BDSRegister newInstance() {
    // return new CBDS_00_BDSRegister();
    //}

    /**
     * @brief copy constructor
     *
     */
    public CBDS_00_BDSRegister(final CBDS_00_BDSRegister other) {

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
    public CBDS_00_BDSRegister set(final CBDS_00_BDSRegister other) {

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

    // String CBDS_00_BDSRegister::to_string( int ident_chars )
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
     * @brief setter for BDS value
     *
     * @param VAL :BDS value
     *         Legal value in [0..72057594037927935]
     */
    public void setVAL( long VAL ) {
        bit.checkUnsignedBitValue( VAL, 56 );
        bit.setUnsigned( m_asterix_data, VAL, 64, 9 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for BDS register
     *
     * @param BDS :BDS register
     *         Legal value in [0..255]
     */
    public void setBDS( int BDS ) {
        bit.checkUnsignedBitValue( BDS, 8 );
        bit.setUnsigned( m_asterix_data, BDS, 8, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for BDS value
     *
     * @return VAL :BDS value
     *         Legal value in [0..72057594037927935]
     */
    public long getVAL() {
        return ( long )bit.getUnsigned( m_asterix_data, 64, 9 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for BDS register
     *
     * @return BDS :BDS register
     *         Legal value in [0..255]
     */
    public int getBDS() {
        return ( int )bit.getUnsigned( m_asterix_data, 8, 1 );
    }

}
