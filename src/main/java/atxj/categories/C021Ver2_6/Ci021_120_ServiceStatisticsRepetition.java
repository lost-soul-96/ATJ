
// TYPE: Fixed

package atxj.categories.C021Ver2_6;

import java.util.Arrays;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.utils.bit;

/**
 * @brief Class Ci021_120_ServiceStatistics 'Service Statistics'
 *  Statistics concerning the service. Provides counts of various ADS-B message types that have been received since the report was last sent.
 * Note:

 */

public class Ci021_120_ServiceStatisticsRepetition implements UapBasedChild {

    static final private int SIZE = 6;

    protected byte[] m_asterix_data = new byte[SIZE];

    protected UapBasedParent m_parent = null;
    protected int m_frn = 0xff;
    protected boolean m_empty = true;

    private void setEmpty() {
        if (m_parent != null)
            m_parent.resetFRN(m_frn);
        m_empty = true;
    }

    private void setFull() {
        if (m_parent != null)
            m_parent.setFRN(m_frn);
        m_empty = false;
    }

    /**
     * @brief class constructor
     *
     */
    public Ci021_120_ServiceStatisticsRepetition() {
    }

    /**
     * @brief copy constructor
     *
     */
    public Ci021_120_ServiceStatisticsRepetition(final Ci021_120_ServiceStatisticsRepetition other) {

        m_asterix_data = new byte[SIZE];
        System.arraycopy(other.m_asterix_data, 0, m_asterix_data, 0, other.m_asterix_data.length);

        m_empty = other.m_empty;
        m_parent = null;
        m_frn = 0xff;
    }

    /**
     * @brief assignment operator
     *
     */
    public Ci021_120_ServiceStatisticsRepetition set(final Ci021_120_ServiceStatisticsRepetition other) {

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
     * @brief write the class data into an output string
     *
     * @param output_stream:     string where the object shall written to
     *
     * @return
     *         0 ok
     *         -1 max_length reached writing the output string
     */
    public int serialize(AtxjArrayOutputStream output_stream) {

        if (isEmpty())
            return 0; // no data available

        int marked_position = output_stream.count();

        // Write into the output_stream, if there is enough space
        if (output_stream.write(m_asterix_data, 0, m_asterix_data.length) < 0) {
            output_stream.rollback(marked_position);
            return -1;
        } else
            // no space to copy this item
            return m_asterix_data.length;
    }

    /**
     * @brief read the class data from an input string
     *
     * @param input_stream:     string containing the input data
     *
     * @return
     *         >=0        : number of bytes red from the input stream
     *         -1 Overflow: reached the end of input string
     */
    public int unserialize(AtxjArrayInputStream input_stream) {

        clear();

        int marked_position = input_stream.count();
        int res = input_stream.read(m_asterix_data, 0, m_asterix_data.length);

        if (res < m_asterix_data.length) {
            input_stream.rollback(marked_position);
            return -1;
        } else {
            setFull();
            return m_asterix_data.length;
        }
    }

    /**
     * @brief clear the data of the object
     *
     */
    public void clear() {

        // m_asterix_data = new byte[SIZE];
        Arrays.fill(m_asterix_data, (byte) 0);
        setEmpty();
    }

    /**
     * @brief checks if the item is empty (no data written)
     *
     * @return
     *         true  empty item (never written)
     *         false data item contains data
     */
    public boolean isEmpty() {
        return m_empty;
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

    /**
     * @brief set the parent and the frn (Field Reference Number)
     *        of this data item into the UAP of the parent object
     *
     * @param parent object that has a UAP
     * @param frn    index inside the UAP of the parent
     */
    public void setUAPFRN(UapBasedParent parent, int frn) {
        m_parent = parent;
        m_frn = frn;
    }

    // String Ci021_120_ServiceStatisticsRepetition::to_string( int ident_chars )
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
     * @brief setter for Type of report counter
     *
     * @param TYPE :Type of report counter
     *     0   Number of unknown messages received
     *     1   Number of too old messages received
     *     2   Number of failed message conversions
     *     3   Total Number of messages received
     *     4   Total number of messages transmitted
     *     20   Number of TIS-B management messages received
     *     21   Number of Basic messages received
     *     22   Number of High Dynamic messages received
     *     23   Number of Full Position messages received
     *     24   Number of Basic Ground messages received
     *     25   Number of TCP messages received
     *     26   Number of UTC time messages received
     *     27   Number of Data messages received
     *     28   Number of High Resolution messages received
     *     29   Number of Aircraft Target Airborne messages received
     *     30   Number of Aircraft Target Ground messages received
     *     31   Number of Ground Vehicle Target messages received
     *     32   Number of 2 slots TCP messages received
     *         Legal value in [0..255]
     */
    public void setTYPE( int TYPE ) {
        bit.checkUnsignedBitValue( TYPE, 8 );
        bit.setUnsigned( m_asterix_data, TYPE, 48, 41 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Reference from which the messages are countered
     *
     * @param REF :Reference from which the messages are countered
     *     0   From midnight
     *     1   From the last report
     *         Legal value in [0..1]
     */
    public void setREF( int REF ) {
        bit.checkUnsignedBitValue( REF, 1 );
        bit.setUnsigned( m_asterix_data, REF, 40, 40 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Spare bits set to 0
     *
     * @param Spare1 :Spare bits set to 0
     *         Legal value in [0..127]
     */
    public void setSpare1( int Spare1 ) {
        bit.checkUnsignedBitValue( Spare1, 7 );
        bit.setUnsigned( m_asterix_data, Spare1, 39, 33 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for 32-bit counter value
     *
     * @param counter :32-bit counter value
     *         Legal value in [0..4294967295]
     */
    public void setcounter( long counter ) {
        bit.checkUnsignedBitValue( counter, 32 );
        bit.setUnsigned( m_asterix_data, counter, 32, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Type of report counter
     *
     * @return TYPE :Type of report counter
     *     0   Number of unknown messages received
     *     1   Number of too old messages received
     *     2   Number of failed message conversions
     *     3   Total Number of messages received
     *     4   Total number of messages transmitted
     *     20   Number of TIS-B management messages received
     *     21   Number of Basic messages received
     *     22   Number of High Dynamic messages received
     *     23   Number of Full Position messages received
     *     24   Number of Basic Ground messages received
     *     25   Number of TCP messages received
     *     26   Number of UTC time messages received
     *     27   Number of Data messages received
     *     28   Number of High Resolution messages received
     *     29   Number of Aircraft Target Airborne messages received
     *     30   Number of Aircraft Target Ground messages received
     *     31   Number of Ground Vehicle Target messages received
     *     32   Number of 2 slots TCP messages received
     *         Legal value in [0..255]
     */
    public int getTYPE() {
        return ( int )bit.getUnsigned( m_asterix_data, 48, 41 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Reference from which the messages are countered
     *
     * @return REF :Reference from which the messages are countered
     *     0   From midnight
     *     1   From the last report
     *         Legal value in [0..1]
     */
    public int getREF() {
        return ( int )bit.getUnsigned( m_asterix_data, 40, 40 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to 0
     *
     * @return Spare1 :Spare bits set to 0
     *         Legal value in [0..127]
     */
    public int getSpare1() {
        return ( int )bit.getUnsigned( m_asterix_data, 39, 33 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for 32-bit counter value
     *
     * @return counter :32-bit counter value
     *         Legal value in [0..4294967295]
     */
    public long getcounter() {
        return ( long )bit.getUnsigned( m_asterix_data, 32, 1 );
    }

}
