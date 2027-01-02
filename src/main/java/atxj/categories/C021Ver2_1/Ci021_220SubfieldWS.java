
// TYPE: Fixed

package atxj.categories.C021Ver2_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_220_MetInformation 'Met Information'
 *  Meteorological information.
 * Note:

 */

public class Ci021_220SubfieldWS extends FixedDataItem<Ci021_220SubfieldWS> {

    static final public int SIZE = 2;

    /**
     * @brief class constructor
     *
     */
    public Ci021_220SubfieldWS() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_220SubfieldWS newInstance() {
    // return new Ci021_220SubfieldWS();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_220SubfieldWS(final Ci021_220SubfieldWS other) {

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
    public Ci021_220SubfieldWS set(final Ci021_220SubfieldWS other) {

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

    // String Ci021_220SubfieldWS::to_string( int ident_chars )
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
     * @brief setter for Wind Speed
     *
     * @param WindS :Wind Speed
     *         LSB: 1.0 kt
     *         Legal value in [0..65535]
     */
    public void setWindS( int WindS ) {
        bit.checkUnsignedBitValue( WindS, 16 );
        bit.setUnsigned( m_asterix_data, WindS, 16, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Wind Speed
     *
     * @return WindS :Wind Speed
     *         LSB: 1.0 kt
     *         Legal value in [0..65535]
     */
    public int getWindS() {
        return ( int )bit.getUnsigned( m_asterix_data, 16, 1 );
    }

}
