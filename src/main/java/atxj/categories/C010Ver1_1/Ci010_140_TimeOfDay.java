
// TYPE: Fixed

package atxj.categories.C010Ver1_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci010_140_TimeOfDay 'Time of Day'
 *  Absolute time stamping expressed as UTC.
 * Note:

 */

public class Ci010_140_TimeOfDay extends FixedDataItem<Ci010_140_TimeOfDay> {

    static final public int SIZE = 3;

    /**
     * @brief class constructor
     *
     */
    public Ci010_140_TimeOfDay() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci010_140_TimeOfDay newInstance() {
    // return new Ci010_140_TimeOfDay();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci010_140_TimeOfDay(final Ci010_140_TimeOfDay other) {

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
    public Ci010_140_TimeOfDay set(final Ci010_140_TimeOfDay other) {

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
        return true;
    }

    // String Ci010_140_TimeOfDay::to_string( int ident_chars )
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
     * @brief setter for Time of Day
     *
     * @param ToD :Time of Day
     *         LSB: 0.0078125 s
     *         Legal value in [0..16777215]
     */
    public void setToD( int ToD ) {
        bit.checkUnsignedBitValue( ToD, 24 );
        bit.setUnsigned( m_asterix_data, ToD, 24, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Time of Day
     *
     * @return ToD :Time of Day
     *         LSB: 0.0078125 s
     *         Legal value in [0..16777215]
     */
    public int getToD() {
        return ( int )bit.getUnsigned( m_asterix_data, 24, 1 );
    }

}
