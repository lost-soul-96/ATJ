package atxj.common;

import java.util.Arrays;

// TYPE: Fixed

public class CSpecialPurpose implements UapBasedChild<CSpecialPurpose> {

    byte[] m_asterix_data;

    UapBasedParent m_parent;
    int m_frn;
    boolean m_empty;

    private void setEmpty() {

        if (!m_empty && m_parent != null)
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
     */
    public CSpecialPurpose() {

        m_asterix_data = null;
        m_parent = null;
        m_frn = 0xff;
        m_empty = true;
    }

    /**
     * @brief assignment operator
     */
    public CSpecialPurpose set(final CSpecialPurpose other) {

        if (other.isEmpty())
            setEmpty(); // clear the parent fspec
        else {
            m_asterix_data = new byte[other.m_asterix_data.length];
            System.arraycopy(other.m_asterix_data, 0, m_asterix_data, 0, other.m_asterix_data.length);
            setFull(); // set the parent fspec
        }

        return this;
    }

    /**
     * @brief copy constructor
     */
    public CSpecialPurpose(final CSpecialPurpose other) {

        m_asterix_data = new byte[other.m_asterix_data.length];
        System.arraycopy(other.m_asterix_data, 0, m_asterix_data, 0, other.m_asterix_data.length);

        m_empty = other.m_empty;
        m_parent = null;
        m_frn = 0xff;
    }

    /**
     * @brief write the class data into an output string
     * @param output:     string where the object shall written to
     * @param max_length: maximum number of octets that can be written inside the
     *                    output string
     * @return 0 ok -1 max_length reached writing the output string
     */
    public int serialize(AtxjArrayOutputStream output_stream) {

        if (isEmpty())
            return 0; // no data available

        int marked_position = output_stream.count();

        if (output_stream.write(m_asterix_data, 0, m_asterix_data.length) < 0) {
            output_stream.rollback(marked_position);
            return -1;
        } else
            return m_asterix_data.length;
    }

    /**
     * @brief read the class data from an input string
     * @param input:            string containing the input data
     * @param current_position: initial index of the input string where the
     *                          unserialization will start
     * @return 0 ok -1 Overflow: reached the end of input string
     */
    public int unserialize(AtxjArrayInputStream input_stream) {

        if (!isUAPSetOrEmpty(m_frn))
            return 0;

        clear();

        int marked_position = input_stream.count();

        int octets = input_stream.read();

        if (octets < 1 /* && octets == 0 */) {
            input_stream.rollback(marked_position);
            return -1;
        }

        m_asterix_data = new byte[octets];
        m_asterix_data[0] = (byte) octets;

        int res = input_stream.read(m_asterix_data, 1, octets - 1);

        if (res + 1 < m_asterix_data.length) {
            input_stream.rollback(marked_position);
            return -1;
        } else {
            setFull();
            return m_asterix_data.length;
        }
    }

    /**
     * @brief clear the data of the object
     */
    public void clear() {
        m_asterix_data = null;
        setEmpty();
    }

    /**
     * @brief checks if the item is empty (no data written)
     * @return true empty item (never written) 0
     */
    public boolean isEmpty() {
        return m_empty;
    }

    /**
     * @brief checks if this data items is mandatory
     * @return true mandatory
     */
    public static boolean mandatory() {
        return false;
    }

    /**
     * @brief set the parent and the frn (Field Reference Number) of this data item
     *        into the UAP of
     *        the parent object
     * @param parent object that has a UAP
     * @param frn    index inside the UAP of the parent
     */
    public void setUAPFRN(UapBasedParent parent, int frn) {
        m_parent = parent;
        m_frn = frn;
    }

    //////////////////////////////
    // ASTERIX Methods
    //////////////////////////////

    /**
     * @brief setter for special purpose
     * @param sp special purpose data max 254 octets
     */
    public void setSP(byte[] sp) {
        if (sp.length > 255 || (sp[0] & 0xff) != sp.length)
            return;

        m_asterix_data = new byte[sp.length];
        System.arraycopy(sp, 0, m_asterix_data, 0, sp.length);
        setFull();
    }

    /**
     * @brief getter for special purpose
     * @return special purpose data max 254 octets
     */
    public byte[] getSP() {

        if (isEmpty())
            return null;

        return Arrays.copyOf(m_asterix_data, m_asterix_data.length);

        // byte[] result = new byte[m_asterix_data.length];
        // System.arraycopy(m_asterix_data, 0, result, 0, m_asterix_data.length);

        // return result;
    }

    /**
     * @brief convert the object to a string
     * @param ident_chars indentation characters
     */
    //////////////////////////////////////////////////////////////

    // String to_string( int ident_chars )
    // {

    // String identation = Strings.repeat(" ", 10);

    // String to_be_written = identation + "Generic Explicit Field\n";

    // to_be_written += identation + " Size: " +
    // std::to_string(m_pimpl.m_special_purpose.size() + 1) + "\n";

    // to_be_written += identation + " Hex : " + charVector2HexString( getSP() );

    // return to_be_written;
    // }

    public boolean isUAPSetOrEmpty(int frn) {
        if (m_parent == null)
            return true;
        else
            return m_parent.isUAPSet(frn);
    }
}
