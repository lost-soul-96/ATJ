
// TYPE: Fixed

package atxj.categories.C021Ver2_6;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_220_MetInformation 'Met Information'
 *  Meteorological information.
 * Note:

 */

public class Ci021_220SubfieldTRB extends FixedDataItem<Ci021_220SubfieldTRB> {

    static final public int SIZE = 1;

    /**
     * @brief class constructor
     *
     */
    public Ci021_220SubfieldTRB() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_220SubfieldTRB newInstance() {
    // return new Ci021_220SubfieldTRB();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_220SubfieldTRB(final Ci021_220SubfieldTRB other) {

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
    public Ci021_220SubfieldTRB set(final Ci021_220SubfieldTRB other) {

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

    // String Ci021_220SubfieldTRB::to_string( int ident_chars )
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
     * @brief setter for Turbulence
     *
     * @param Turb :Turbulence
     *         LSB: 1
     *         Legal value in [0..255]
     */
    public void setTurb( int Turb ) {
        bit.checkUnsignedBitValue( Turb, 8 );
        bit.setUnsigned( m_asterix_data, Turb, 8, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Turbulence
     *
     * @return Turb :Turbulence
     *         LSB: 1
     *         Legal value in [0..255]
     */
    public int getTurb() {
        return ( int )bit.getUnsigned( m_asterix_data, 8, 1 );
    }

}
