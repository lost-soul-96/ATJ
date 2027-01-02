
// TYPE: Fixed

package atxj.categories.C021Ver2_6;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_151_TrueAirSpeed 'True Air Speed'
 *  True Air Speed.
 * Note:
The RE-Bit, if set, indicates that the value to be transmitted is beyond the range defined for this specific data item and the applied technology. In this case the True Air Speed contains the maximum value that can be downloaded from the aircraft avionics and the RE- bit indicates that the actual value is greater than the value contained in the field.
 */

public class Ci021_151_TrueAirSpeed extends FixedDataItem<Ci021_151_TrueAirSpeed> {

    static final public int SIZE = 2;

    /**
     * @brief class constructor
     *
     */
    public Ci021_151_TrueAirSpeed() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_151_TrueAirSpeed newInstance() {
    // return new Ci021_151_TrueAirSpeed();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_151_TrueAirSpeed(final Ci021_151_TrueAirSpeed other) {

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
    public Ci021_151_TrueAirSpeed set(final Ci021_151_TrueAirSpeed other) {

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

    // String Ci021_151_TrueAirSpeed::to_string( int ident_chars )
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
     * @brief setter for Range Exceeded Indicator
     *
     * @param RE :Range Exceeded Indicator
     *     0   Value in defined range
     *     1   Value exceeds defined range
     *         Legal value in [0..1]
     */
    public void setRE( int RE ) {
        bit.checkUnsignedBitValue( RE, 1 );
        bit.setUnsigned( m_asterix_data, RE, 16, 16 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for True Air Speed
     *
     * @param TAS :True Air Speed
     *         LSB: 1 knot
     *         Legal value in [0..32767]
     */
    public void setTAS( int TAS ) {
        bit.checkUnsignedBitValue( TAS, 15 );
        bit.setUnsigned( m_asterix_data, TAS, 15, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Range Exceeded Indicator
     *
     * @return RE :Range Exceeded Indicator
     *     0   Value in defined range
     *     1   Value exceeds defined range
     *         Legal value in [0..1]
     */
    public int getRE() {
        return ( int )bit.getUnsigned( m_asterix_data, 16, 16 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for True Air Speed
     *
     * @return TAS :True Air Speed
     *         LSB: 1 knot
     *         Legal value in [0..32767]
     */
    public int getTAS() {
        return ( int )bit.getUnsigned( m_asterix_data, 15, 1 );
    }

}
