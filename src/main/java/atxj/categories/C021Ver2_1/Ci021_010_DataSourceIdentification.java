
// TYPE: Fixed

package atxj.categories.C021Ver2_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_010_DataSourceIdentification 'Data Source Identification'
 *  Identification of the ADS-B station providing information.
 * Note:
The up-to-date list of SACs is published on the EUROCONTROL ASTERIX Web Site (http://www.eurocontrol.int/services/system-area-code-list).
 */

public class Ci021_010_DataSourceIdentification extends FixedDataItem<Ci021_010_DataSourceIdentification> {

    static final public int SIZE = 2;

    /**
     * @brief class constructor
     *
     */
    public Ci021_010_DataSourceIdentification() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_010_DataSourceIdentification newInstance() {
    // return new Ci021_010_DataSourceIdentification();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_010_DataSourceIdentification(final Ci021_010_DataSourceIdentification other) {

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
    public Ci021_010_DataSourceIdentification set(final Ci021_010_DataSourceIdentification other) {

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
        return true;
    }

    // String Ci021_010_DataSourceIdentification::to_string( int ident_chars )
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
     * @brief setter for System Area Code
     *
     * @param SAC :System Area Code
     *         Legal value in [0..255]
     */
    public void setSAC( int SAC ) {
        bit.checkUnsignedBitValue( SAC, 8 );
        bit.setUnsigned( m_asterix_data, SAC, 16, 9 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for System Identification Code
     *
     * @param SIC :System Identification Code
     *         Legal value in [0..255]
     */
    public void setSIC( int SIC ) {
        bit.checkUnsignedBitValue( SIC, 8 );
        bit.setUnsigned( m_asterix_data, SIC, 8, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for System Area Code
     *
     * @return SAC :System Area Code
     *         Legal value in [0..255]
     */
    public int getSAC() {
        return ( int )bit.getUnsigned( m_asterix_data, 16, 9 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for System Identification Code
     *
     * @return SIC :System Identification Code
     *         Legal value in [0..255]
     */
    public int getSIC() {
        return ( int )bit.getUnsigned( m_asterix_data, 8, 1 );
    }

}
