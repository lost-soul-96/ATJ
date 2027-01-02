
// TYPE: Fixed

package atxj.categories.C021Ver2_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_152_MagneticHeading 'Magnetic Heading'
 *  Magnetic Heading (Element of Air Vector).
 * Note:
True North Heading is defined in the Reserved Expansion Field in the subfield TNH.
 */

public class Ci021_152_MagneticHeading extends FixedDataItem<Ci021_152_MagneticHeading> {

    static final public int SIZE = 2;

    /**
     * @brief class constructor
     *
     */
    public Ci021_152_MagneticHeading() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_152_MagneticHeading newInstance() {
    // return new Ci021_152_MagneticHeading();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_152_MagneticHeading(final Ci021_152_MagneticHeading other) {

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
    public Ci021_152_MagneticHeading set(final Ci021_152_MagneticHeading other) {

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

    // String Ci021_152_MagneticHeading::to_string( int ident_chars )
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
     * @brief setter for Magnetic Heading
     *
     * @param MHdg :Magnetic Heading
     *         LSB: 0.0054931640625 deg
     *         Legal value in [0..65535]
     */
    public void setMHdg( int MHdg ) {
        bit.checkUnsignedBitValue( MHdg, 16 );
        bit.setUnsigned( m_asterix_data, MHdg, 16, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Magnetic Heading
     *
     * @return MHdg :Magnetic Heading
     *         LSB: 0.0054931640625 deg
     *         Legal value in [0..65535]
     */
    public int getMHdg() {
        return ( int )bit.getUnsigned( m_asterix_data, 16, 1 );
    }

}
