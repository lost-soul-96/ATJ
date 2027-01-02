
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

public class Ci021_220SubfieldTMP extends FixedDataItem<Ci021_220SubfieldTMP> {

    static final public int SIZE = 2;

    /**
     * @brief class constructor
     *
     */
    public Ci021_220SubfieldTMP() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_220SubfieldTMP newInstance() {
    // return new Ci021_220SubfieldTMP();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_220SubfieldTMP(final Ci021_220SubfieldTMP other) {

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
    public Ci021_220SubfieldTMP set(final Ci021_220SubfieldTMP other) {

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

    // String Ci021_220SubfieldTMP::to_string( int ident_chars )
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
     * @brief setter for Temperature
     *
     * @param Temp :Temperature
     *         LSB: 0.25 C
     *         Legal value in [-32768..32767]
     */
    public void setTemp( int Temp ) {
        bit.checkUnsignedBitValue( Temp, 16 );
        bit.setUnsigned( m_asterix_data, Temp, 16, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Temperature
     *
     * @return Temp :Temperature
     *         LSB: 0.25 C
     *         Legal value in [-32768..32767]
     */
    public int getTemp() {
        return ( int )bit.getSigned( m_asterix_data, 16, 1 );
    }

}
