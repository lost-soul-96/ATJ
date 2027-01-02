package atxj.common;

import java.util.Arrays;

// TYPE: Fixed

public class CSpecialPurpose extends FixedDataItem<CSpecialPurpose> {

    /**
     * @brief class constructor
     */
    public CSpecialPurpose() {
        super(0);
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

        super(other.m_asterix_data.length);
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
    @Override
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
    @Override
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
     * @brief checks if this data items is mandatory
     * @return true mandatory
     */
    public static boolean mandatory() {
        return false;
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
}
