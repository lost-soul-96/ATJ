package atxj.common;

public class AtxjArrayInputStream {

    private byte[] m_byte_array;

    private int m_current_position;

    private int m_count;

    private int m_mark;

    /**
     *
     * @param buffer
     */
    public AtxjArrayInputStream(byte[] buffer) {
        m_byte_array = buffer;
        m_mark = 0;
        m_current_position = 0;
        m_count = buffer.length;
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
    */
    public void rollback() {
        m_current_position = m_mark;
        m_mark = 0;
    }

    /**
     *
     * @return
     */
    public int read() {
        if (m_current_position < m_count)
            return m_byte_array[m_current_position++] & 0xff;
        else
            return -1;
    }

    /**
     *
     * @param b
     * @param off
     * @param len
     * @return
     */
    public int read(byte[] b, int off, int len) {
        if (m_current_position == m_count)
            return -1;
        else {
            int k = Math.min(len, this.available());
            if (k > 0) {
                System.arraycopy(m_byte_array, 0, b, off, k);
                m_current_position += k;
                return k;
            } else
                return 0;
        }
    }

    /**
     *
     * @param n
     * @return
     */
    public int skip(int n) {
        int k = Math.min(n, this.available());
        m_current_position += k;
        return k;
    }
}