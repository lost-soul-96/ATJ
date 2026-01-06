package atxj.common;

import java.util.Arrays;

public class AtxjArrayInputStream {

    private byte[] m_byte_array;
    private int m_current_position;

    /**
     * @param buffer
     */
    public AtxjArrayInputStream(byte[] buffer) {
        m_byte_array = buffer;
        m_current_position = 0;
    }

    /**
     * @return the nummer of bytes that can be read
     */
    public int available() {
        return m_byte_array.length - m_current_position;
    }

    /** set the start of the next write to 'position' */
    public void rollback(int position) {
        if (m_current_position > position)
            m_current_position = position;
    }

    /** set the start of the next read to 0 */
    public void reset() {
        m_current_position = 0;
    }

    /**
     * @return
     */
    public int read() {
        if (m_current_position < m_byte_array.length)
            return m_byte_array[m_current_position++] & 0xff;
        else
            return -1;
    }

    /**
     * @param b
     * @param off
     * @param len
     * @return
     */
    public int read(byte[] b, int off, int len) {

        if (len > this.available() || len < 0 || off < 0 || off + len > b.length)
            return -1;
        else {
            System.arraycopy(m_byte_array, m_current_position, b, off, len);
            m_current_position += len;
            return len;
        }
    }

    /**
     * @param n
     * @return
     */
    public int skip(int n) {
        int k = Math.min(n, this.available());
        m_current_position += k;
        return k;
    }

    /**
     * @return the current read point
     */
    public int count() {
        return m_current_position;
    }

    /**
     * @return a new byte array containing the valid bytes into
     *         [0..m_current_position]
     */
    public byte[] toByteArray() {

        byte[] result = Arrays.copyOf(m_byte_array, m_current_position);
        return result;
    }

    // /**
    // * @return a new byte array all the m_byte_array
    // */
    // public byte[] getByteArray() {

    // byte[] result = Arrays.copyOf(m_byte_array, m_byte_array.length);
    // return result;
    // }
}
