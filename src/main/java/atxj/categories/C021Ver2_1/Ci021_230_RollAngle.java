
// TYPE: Fixed

package atxj.categories.C021Ver2_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_230_RollAngle 'Roll Angle'
 *  The roll angle, in two's complement form, of an aircraft executing a turn.
 * Note:
1. Negative Value indicates 'Left Wing Down'. 2. Resolution provided by the technology '1090 MHz Extended Squitter' is 1 degree.
 */

public class Ci021_230_RollAngle extends FixedDataItem<Ci021_230_RollAngle> {

    static final public int SIZE = 2;

    /**
     * @brief class constructor
     *
     */
    public Ci021_230_RollAngle() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_230_RollAngle newInstance() {
    // return new Ci021_230_RollAngle();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_230_RollAngle(final Ci021_230_RollAngle other) {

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
    public Ci021_230_RollAngle set(final Ci021_230_RollAngle other) {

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

    // String Ci021_230_RollAngle::to_string( int ident_chars )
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
     * @brief setter for Roll Angle
     *
     * @param RollA :Roll Angle
     *         LSB: 0.01 deg
     *         Legal value in [-32768..32767]
     */
    public void setRollA( int RollA ) {
        bit.checkUnsignedBitValue( RollA, 16 );
        bit.setUnsigned( m_asterix_data, RollA, 16, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Roll Angle
     *
     * @return RollA :Roll Angle
     *         LSB: 0.01 deg
     *         Legal value in [-32768..32767]
     */
    public int getRollA() {
        return ( int )bit.getSigned( m_asterix_data, 16, 1 );
    }

}
