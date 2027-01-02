
// TYPE: Fixed

package atxj.categories.C021Ver2_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_150_AirSpeed 'Air Speed'
 *  Calculated Air Speed (Element of Air Vector).
 * Note:

 */

public class Ci021_150_AirSpeed extends FixedDataItem<Ci021_150_AirSpeed> {

    static final public int SIZE = 2;

    /**
     * @brief class constructor
     *
     */
    public Ci021_150_AirSpeed() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_150_AirSpeed newInstance() {
    // return new Ci021_150_AirSpeed();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_150_AirSpeed(final Ci021_150_AirSpeed other) {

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
    public Ci021_150_AirSpeed set(final Ci021_150_AirSpeed other) {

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

    // String Ci021_150_AirSpeed::to_string( int ident_chars )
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
     * @brief setter for Air Speed type
     *
     * @param IM :Air Speed type
     *     0   Air Speed = IAS, LSB = 1/16384 NM/s
     *     1   Air Speed = Mach, LSB = 0.001
     *         Legal value in [0..1]
     */
    public void setIM( int IM ) {
        bit.checkUnsignedBitValue( IM, 1 );
        bit.setUnsigned( m_asterix_data, IM, 16, 16 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Air Speed (IAS or Mach)
     *
     * @param ASpeed :Air Speed (IAS or Mach)
     *         Legal value in [0..32767]
     */
    public void setASpeed( int ASpeed ) {
        bit.checkUnsignedBitValue( ASpeed, 15 );
        bit.setUnsigned( m_asterix_data, ASpeed, 15, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Air Speed type
     *
     * @return IM :Air Speed type
     *     0   Air Speed = IAS, LSB = 1/16384 NM/s
     *     1   Air Speed = Mach, LSB = 0.001
     *         Legal value in [0..1]
     */
    public int getIM() {
        return ( int )bit.getUnsigned( m_asterix_data, 16, 16 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Air Speed (IAS or Mach)
     *
     * @return ASpeed :Air Speed (IAS or Mach)
     *         Legal value in [0..32767]
     */
    public int getASpeed() {
        return ( int )bit.getUnsigned( m_asterix_data, 15, 1 );
    }

}
