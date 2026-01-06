package atxj.common;

import java.util.Arrays;

public class AtxjArrayOutputStream {

    protected byte[] m_byte_array;
    protected int m_current_position;

    /**
     * @param buffer
     */
    public AtxjArrayOutputStream(int size) {
        m_byte_array = new byte[size];
        m_current_position = 0;
    }

    /**
     * @return the nummer of bytes that can be written
     */
    public int available() {
        return m_byte_array.length - m_current_position;
    }

    /** set the start of the next write to 'position' */
    public void rollback(int position) {
        if (m_current_position > position)
            m_current_position = position;
    }

    /** set the start of the next write to 0 */
    public void reset() {
        m_current_position = 0;
    }

    /**
     * @return
     *         1: the byte has been written
     *         0: the buffer if full and the byte has
     *         not been written
     */
    public int write(int b) {
        if (m_current_position < m_byte_array.length) {
            m_byte_array[m_current_position++] = (byte) b;
            return 1;
        } else
            return -1;
    }

    /**
     * @param b
     * @param off
     * @param len
     * @return
     *         number of written bytes
     *         -1: overflow
     *
     */
    public int write(byte[] b, int off, int len) {
        if ((len > this.available()) || (len < 0) || (off < 0) || (off + len > b.length))
            return -1;
        else {
            System.arraycopy(b, off, m_byte_array, m_current_position, len);
            m_current_position += len;
            return len;
        }
    }

    /**
     * @return a new byte array containing the valid bytes into
     *         [0..m_current_position]
     */
    public byte[] toByteArray() {

        byte[] result = Arrays.copyOf(m_byte_array, m_current_position);
        return result;
    }

    /**
     * @return the current valid bytes into the stream
     */
    public int count() {
        return m_current_position;
    }

    public int writeAt(int position, int b) {
        if ((position < 0) || (position > m_current_position ))
            return -1;
        else {
            m_byte_array[position] = (byte)b;
            return 1;
        }
    }

    // /**
    // * @return a new byte array all the m_byte_array
    // */
    // public byte[] getByteArray() {

    // byte[] result = Arrays.copyOf(m_byte_array, m_byte_array.length);
    // return result;
    // }
}
