
// TYPE: Fixed

package atxj.categories.C021Ver2_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_071_TimeOfApplicabilityForPosition 'Time of Applicability for Position'
 *  Time of applicability of the reported position, in the form of elapsed time since last midnight, expressed as UTC.
 * Note:
1. The time of applicability value is reset to zero at every midnight. 2. The time of applicability indicates the exact time at which the position transmitted in the target report is valid.
 */

public class Ci021_071_TimeOfApplicabilityForPosition extends FixedDataItem<Ci021_071_TimeOfApplicabilityForPosition> {

    static final public int SIZE = 3;

    /**
     * @brief class constructor
     *
     */
    public Ci021_071_TimeOfApplicabilityForPosition() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_071_TimeOfApplicabilityForPosition newInstance() {
    // return new Ci021_071_TimeOfApplicabilityForPosition();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_071_TimeOfApplicabilityForPosition(final Ci021_071_TimeOfApplicabilityForPosition other) {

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
    public Ci021_071_TimeOfApplicabilityForPosition set(final Ci021_071_TimeOfApplicabilityForPosition other) {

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

    // String Ci021_071_TimeOfApplicabilityForPosition::to_string( int ident_chars )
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
     * @brief setter for Time of Applicability for Position
     *
     * @param TimeApplicabilityPosition :Time of Applicability for Position
     *         LSB: 0.0078125 s
     *         Legal value in [0..16777215]
     */
    public void setTimeApplicabilityPosition( int TimeApplicabilityPosition ) {
        bit.checkUnsignedBitValue( TimeApplicabilityPosition, 24 );
        bit.setUnsigned( m_asterix_data, TimeApplicabilityPosition, 24, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Time of Applicability for Position
     *
     * @return TimeApplicabilityPosition :Time of Applicability for Position
     *         LSB: 0.0078125 s
     *         Legal value in [0..16777215]
     */
    public int getTimeApplicabilityPosition() {
        return ( int )bit.getUnsigned( m_asterix_data, 24, 1 );
    }

}
