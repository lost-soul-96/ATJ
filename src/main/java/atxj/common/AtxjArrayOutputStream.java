package atxj.common;

public class AtxjArrayOutputStream {

    protected byte[] m_byte_array;

    protected int m_current_position;

    protected int m_count;

    protected int m_mark;

    /**
     * 
     * @param buffer
     */
    public AtxjArrayOutputStream(int size) {
        m_count = size;
        m_byte_array = new byte[m_count];
        m_current_position = 0;
        m_mark = 0;
    }

    /**
     * 
     * @return
     */
    public int available() {
        return m_count - m_current_position;
    }

    /**
     */
    public void mark() {
        m_mark = m_current_position;
    }

    /**
     * restore the size of the stream to the previous marked position
     * The marked position is cancelled
     */
    public void rollback() {
        m_current_position = m_mark;
        m_mark = 0;
    }

    /**
     */
    public void reset() {
        m_current_position = 0;
        m_mark = 0;
    }

    /**
     * 
     * @return
     *         1: the byte has been written
     *         0: the buffer if full and the byte has not been written
     */
    int write(int b) {
        if (m_current_position < m_count) {
            m_byte_array[m_current_position++] = (byte) b;
            return 1;
        } else
            return -1;
    }

    /**
     * 
     * @param b
     * @param off
     * @param len
     * @return
     *         -1: overflow
     *         len: number of written bytes
     */
    public int write(byte[] b, int off, int len) {
        if (len > this.available() || len < 0 || off < 0 || off + len > b.length)
            return -1;
        else {
            System.arraycopy(b, off, m_byte_array, m_current_position, len);
            m_current_position += len;
            return len;
        }
    }

    /**
     * 
     * @return a new byte array containing the valid bytes into the stream
     */
    public byte[] toByteArray() {

        byte[] result = new byte[m_current_position];
        System.arraycopy(m_byte_array, 0, result, 0, m_current_position);
        return result;
    }

    /**
     * 
     * @return the current valid bytes into the stream
     */
    public int size() {
        return m_current_position;
    }
}
