
// TYPE: Fixed

package atxj.categories.C010Ver1_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci010_131_SignalAmplitude 'Signal Amplitude'
 *  Relative strength of received signal.
 * Note:

 */

public class Ci010_131_SignalAmplitude extends FixedDataItem<Ci010_131_SignalAmplitude> {

    static final public int SIZE = 1;

    /**
     * @brief class constructor
     *
     */
    public Ci010_131_SignalAmplitude() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci010_131_SignalAmplitude newInstance() {
    // return new Ci010_131_SignalAmplitude();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci010_131_SignalAmplitude(final Ci010_131_SignalAmplitude other) {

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
    public Ci010_131_SignalAmplitude set(final Ci010_131_SignalAmplitude other) {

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

    // String Ci010_131_SignalAmplitude::to_string( int ident_chars )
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
     * @brief setter for Primary Plot Amplitude
     *
     * @param PAM :Primary Plot Amplitude
     *         Legal value in [-128..127]
     */
    public void setPAM( int PAM ) {
        bit.checkUnsignedBitValue( PAM, 8 );
        bit.setUnsigned( m_asterix_data, PAM, 8, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Primary Plot Amplitude
     *
     * @return PAM :Primary Plot Amplitude
     *         Legal value in [-128..127]
     */
    public int getPAM() {
        return ( int )bit.getSigned( m_asterix_data, 8, 1 );
    }

}
