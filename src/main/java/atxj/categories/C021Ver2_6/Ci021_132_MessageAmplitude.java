
// TYPE: Fixed

package atxj.categories.C021Ver2_6;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_132_MessageAmplitude 'Message Amplitude'
 *  Amplitude, in dBm, of ADS-B messages received by the ground station, coded in two's complement.
 * Note:
- The value gives the amplitude of the latest received squitter.
 */

public class Ci021_132_MessageAmplitude extends FixedDataItem<Ci021_132_MessageAmplitude> {

    static final public int SIZE = 1;

    /**
     * @brief class constructor
     *
     */
    public Ci021_132_MessageAmplitude() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_132_MessageAmplitude newInstance() {
    // return new Ci021_132_MessageAmplitude();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_132_MessageAmplitude(final Ci021_132_MessageAmplitude other) {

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
    public Ci021_132_MessageAmplitude set(final Ci021_132_MessageAmplitude other) {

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

    // String Ci021_132_MessageAmplitude::to_string( int ident_chars )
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
     * @brief setter for Message Amplitude
     *
     * @param MAM :Message Amplitude
     *         LSB: 1 dBm
     *         Legal value in [-128..127]
     */
    public void setMAM( int MAM ) {
        bit.checkUnsignedBitValue( MAM, 8 );
        bit.setUnsigned( m_asterix_data, MAM, 8, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Message Amplitude
     *
     * @return MAM :Message Amplitude
     *         LSB: 1 dBm
     *         Legal value in [-128..127]
     */
    public int getMAM() {
        return ( int )bit.getSigned( m_asterix_data, 8, 1 );
    }

}
