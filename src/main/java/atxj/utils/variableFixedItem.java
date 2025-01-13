
package atxj.utils;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;

import java.util.Arrays;

public class variableFixedItem {

    // m_asterix_data
    public byte[] m_asterix_data;
    // byte where the Fx is stored: (last_byte_index + 1) is also the size of the
    // m_asterix_data
    public int last_byte_index;

    /**
     * @brief class constructor
     *
     */
    public variableFixedItem(int size) {
        assert (size > 0);
        m_asterix_data = new byte[size];
        last_byte_index = size - 1;
    }

    /**
     * @brief copy constructor
     *
     */
    public variableFixedItem(final variableFixedItem other) {
        m_asterix_data = Arrays.copyOf(other.m_asterix_data, other.m_asterix_data.length);
        last_byte_index = other.last_byte_index;
    }

    /**
     * @brief assignemnt
     *
     */
    public void set(final variableFixedItem other) {
        assert (last_byte_index == other.last_byte_index);
        System.arraycopy(other.m_asterix_data, 0, m_asterix_data, 0,
                m_asterix_data.length);
    }

    /**
     * @brief write the class data into an output string
     *
     * @param output_stream: string where the object shall written to
     *
     * @return
     *         0 ok
     *         -1 max_length reached writing the output string
     */
    public int serialize(AtxjArrayOutputStream output_stream) {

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
     * @param input_stream: string containing the input data
     * 
     * @return
     *         0 ok
     *         -1 Overflow: reached the end of input string
     */
    public int unserialize(AtxjArrayInputStream input_stream) {

        clear();

        int marked_position = input_stream.count();
        int res = input_stream.read(m_asterix_data, 0, m_asterix_data.length);

        if (res < 0)
            input_stream.rollback(marked_position);

        return res;
    }

    public boolean isFXSet() {
        return ((m_asterix_data[last_byte_index] & 1) == 1);
    }

    public void setFX() {
        m_asterix_data[last_byte_index] |= 1;
    }

    public void clear() {
        Arrays.fill(m_asterix_data, (byte) 0);
    }

    public byte[] get() {
        return Arrays.copyOf(m_asterix_data, m_asterix_data.length);
    }
};