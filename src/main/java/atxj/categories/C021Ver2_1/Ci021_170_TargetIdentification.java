
// TYPE: Fixed

package atxj.categories.C021Ver2_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_170_TargetIdentification 'Target Identification'
 *  Target (aircraft or vehicle) identification in 8 characters, as reported by the target.
 * Note:

 */

public class Ci021_170_TargetIdentification extends FixedDataItem<Ci021_170_TargetIdentification> {

    static final public int SIZE = 6;

    /**
     * @brief class constructor
     *
     */
    public Ci021_170_TargetIdentification() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_170_TargetIdentification newInstance() {
    // return new Ci021_170_TargetIdentification();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_170_TargetIdentification(final Ci021_170_TargetIdentification other) {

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
    public Ci021_170_TargetIdentification set(final Ci021_170_TargetIdentification other) {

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

    // String Ci021_170_TargetIdentification::to_string( int ident_chars )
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
     * @brief setter for Target Identification
     *
     * @param TI :Target Identification
     *         string containing 6 octect(s)
     */
    public void setTI( byte[] TI ) {
        // TODO check the input length;
        System.arraycopy( TI, 0, m_asterix_data, 0, Math.min( TI.length, 6 ) );
        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Target Identification
     *
     * @return TI :Target Identification
     *         string containing 6 octect(s)
     */
    public byte[] getTI() {
        return Arrays.copyOfRange(m_asterix_data, 0, 6);
    }

}
