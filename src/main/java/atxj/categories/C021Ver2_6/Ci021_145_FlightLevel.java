
// TYPE: Fixed

package atxj.categories.C021Ver2_6;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_145_FlightLevel 'Flight Level'
 *  Flight Level from barometric measurements, not QNH corrected, in two's complement form.
 * Note:

 */

public class Ci021_145_FlightLevel extends FixedDataItem<Ci021_145_FlightLevel> {

    static final public int SIZE = 2;

    /**
     * @brief class constructor
     *
     */
    public Ci021_145_FlightLevel() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_145_FlightLevel newInstance() {
    // return new Ci021_145_FlightLevel();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_145_FlightLevel(final Ci021_145_FlightLevel other) {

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
    public Ci021_145_FlightLevel set(final Ci021_145_FlightLevel other) {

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

    // String Ci021_145_FlightLevel::to_string( int ident_chars )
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
     * @brief setter for Flight Level
     *
     * @param FL :Flight Level
     *         LSB: 0.25 FL
     *         Legal value in [-32768..32767]
     */
    public void setFL( int FL ) {
        bit.checkUnsignedBitValue( FL, 16 );
        bit.setUnsigned( m_asterix_data, FL, 16, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Flight Level
     *
     * @return FL :Flight Level
     *         LSB: 0.25 FL
     *         Legal value in [-32768..32767]
     */
    public int getFL() {
        return ( int )bit.getSigned( m_asterix_data, 16, 1 );
    }

}
