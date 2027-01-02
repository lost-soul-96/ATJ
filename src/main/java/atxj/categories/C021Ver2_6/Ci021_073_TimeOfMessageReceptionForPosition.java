
// TYPE: Fixed

package atxj.categories.C021Ver2_6;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_073_TimeOfMessageReceptionForPosition 'Time of Message Reception for Position'
 *  Time of reception of the latest position squitter in the Ground Station, in the form of elapsed time since last midnight, expressed as UTC.
 * Note:
The time of message reception value is reset to zero at every midnight.
 */

public class Ci021_073_TimeOfMessageReceptionForPosition extends FixedDataItem<Ci021_073_TimeOfMessageReceptionForPosition> {

    static final public int SIZE = 3;

    /**
     * @brief class constructor
     *
     */
    public Ci021_073_TimeOfMessageReceptionForPosition() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_073_TimeOfMessageReceptionForPosition newInstance() {
    // return new Ci021_073_TimeOfMessageReceptionForPosition();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_073_TimeOfMessageReceptionForPosition(final Ci021_073_TimeOfMessageReceptionForPosition other) {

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
    public Ci021_073_TimeOfMessageReceptionForPosition set(final Ci021_073_TimeOfMessageReceptionForPosition other) {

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

    // String Ci021_073_TimeOfMessageReceptionForPosition::to_string( int ident_chars )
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
     * @brief setter for Time of Message Reception for Position
     *
     * @param TimeReceptionPosition :Time of Message Reception for Position
     *         LSB: 0.0078125 s
     *         Legal value in [0..16777215]
     */
    public void setTimeReceptionPosition( int TimeReceptionPosition ) {
        bit.checkUnsignedBitValue( TimeReceptionPosition, 24 );
        bit.setUnsigned( m_asterix_data, TimeReceptionPosition, 24, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Time of Message Reception for Position
     *
     * @return TimeReceptionPosition :Time of Message Reception for Position
     *         LSB: 0.0078125 s
     *         Legal value in [0..16777215]
     */
    public int getTimeReceptionPosition() {
        return ( int )bit.getUnsigned( m_asterix_data, 24, 1 );
    }

}
