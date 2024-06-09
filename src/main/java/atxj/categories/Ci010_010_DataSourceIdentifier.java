
// TYPE: Fixed

package atxj.categories;

import java.util.Arrays;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.CUAPBasedChild;
import atxj.common.CUAPBasedParent;
import atxj.utils.bit;

/**
 * @brief ClassCi001_010_DataSourceIdentifier 'Data Source Identifier'
 *        Identification of the radar station from which the data are received.
 *        Note:
 *
 * 
 */

class Ci001_010_DataSourceIdentifier implements CUAPBasedChild {

    static final private int SIZE = 2;

    byte[] m_asterix_data;

    CUAPBasedParent m_parent;
    int m_frn;
    boolean m_empty;

    private void setEmpty() {
        if (m_empty && m_parent != null)
            m_parent.resetFRN(m_frn);
        m_empty = true;
    }

    private void setFull() {
        if (m_empty && m_parent != null)
            m_parent.setFRN(m_frn);
        m_empty = false;
    }

    /**
     * @brief class constructor
     *
     */
    public Ci001_010_DataSourceIdentifier() {
        m_asterix_data = new byte[SIZE];
        Arrays.fill(m_asterix_data, (byte) 0);
        m_parent = null;
        m_frn = 0xff;
        m_empty = true;
    }

    /**
     * @brief assignment operator
     *
     */
    public Ci001_010_DataSourceIdentifier set(final Ci001_010_DataSourceIdentifier other) {

        System.arraycopy(other.m_asterix_data, 0, m_asterix_data, 0, other.m_asterix_data.length);

        if (other.empty())
            setEmpty(); // clear the parent fspec
        else
            setFull(); // set the parent fspec

        return this;
    }

    /**
     * @brief copy constructor
     *
     */
    public Ci001_010_DataSourceIdentifier(final Ci001_010_DataSourceIdentifier other) {

        m_asterix_data = new byte[SIZE];
        System.arraycopy(other.m_asterix_data, 0, m_asterix_data, 0, other.m_asterix_data.length);

        m_empty = other.m_empty;
        m_parent = null;
        m_frn = 0xff;
    }

    /**
     * @brief write the class data into an output string
     *
     * @param output:     string where the object shall written to
     * @param max_length: maximum number of octets that can be written inside the
     *                    output string
     * @return
     *         0 ok
     *         -1 max_length reached writing the output string
     */
    public int serialize(AtxjArrayOutputStream output_stream) {

        if (empty())
            return 0; // no data available

        output_stream.mark();

        if (output_stream.write(m_asterix_data, 0, m_asterix_data.length) < 0) {
            output_stream.rollback();
            return -1;
        } else
            return m_asterix_data.length;
    }

    /**
     * @brief read the class data from an input string
     *
     * @param input:            string containing the input data
     * @param current_position: initial index of the input string where the
     *                          unserialization will start
     * @return
     *         0 ok
     *         -1 Overflow: reached the end of input string
     */
    public int unserialize(AtxjArrayInputStream input_stream) {

        clear();

        input_stream.mark();
        int res = input_stream.read(m_asterix_data, 0, m_asterix_data.length);

        if (res < m_asterix_data.length) {
            input_stream.rollback();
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

        Arrays.fill(m_asterix_data, (byte) 0);
        setEmpty();
    }

    /**
     * @brief checks if the item is empty (no data written)
     *
     * @return
     *         true empty item (never written)
     *         0
     */
    public boolean empty() {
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
        return true;
    }

    /**
     * @brief set the parent and the frn (Field Reference Number)
     *        of this data item into the UAP of the parent object
     *
     * @param parent object that has a UAP
     * @param frn    index inside the UAP of the parent
     */
    public void setUAPFRN(CUAPBasedParent parent, int frn) {
        m_parent = parent;
        m_frn = frn;
    }

    //////////////////////////////
    // ASTERIX Methods
    //////////////////////////////

    /**
     * @brief setter for System Area Code
     *
     * @param SAC :System Area Code
     *            Legal value in [0..255]
     */
    public void setSAC(short SAC) {
        bit.setUnsigned(m_asterix_data, SAC, 16, 9);
    }

    /**
     * @brief getter for System Area Code
     *
     * @return SAC :System Area Code
     *         Legal value in [0..255]
     */
    public short getSAC() {
        return (short) bit.getUnsigned(m_asterix_data, 16, 9);
    }

    /**
     * @brief setter for System Identification Code
     *
     * @param SIC :System Identification Code
     *            Legal value in [0..255]
     */
    public void setSIC(short SIC) {
        bit.setUnsigned(m_asterix_data, SIC, 8, 1);
    }

    /**
     * @brief getter for System Identification Code
     *
     * @return SIC :System Identification Code
     *         Legal value in [0..255]
     */
    public short getSIC() {
        return (short) bit.getUnsigned(m_asterix_data, 8, 1);
    }
}
