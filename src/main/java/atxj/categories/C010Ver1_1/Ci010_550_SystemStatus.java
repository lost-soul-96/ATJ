
// TYPE: Fixed

package atxj.categories.C010Ver1_1;

import java.util.Arrays;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.utils.bit;

/**
 * @brief Class Ci010_550_SystemStatus 'System Status'
 *        Information concerning the configuration and status of a System.
 *        Note:
 * 
 */

public class Ci010_550_SystemStatus implements UapBasedChild<Ci010_550_SystemStatus> {

    static final private int SIZE = 1;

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
    public Ci010_550_SystemStatus() {
    }

    /**
     * @brief copy constructor
     *
     */
    public Ci010_550_SystemStatus(final Ci010_550_SystemStatus other) {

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
    public Ci010_550_SystemStatus set(final Ci010_550_SystemStatus other) {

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
     * @param output_stream: string where the object shall written to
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
            // no space left ==> rollback
            output_stream.rollback(marked_position);
            return -1;
        } else {
            // item copied
            return m_asterix_data.length;
        }
    }

    public boolean isUAPSetOrEmpty(int frn) {
        if (m_parent == null)
            return true;
        else
            return m_parent.isUAPSet(frn);
    }

    /**
     * @brief read the class data from an input string
     *
     * @param input_stream: string containing the input data
     *
     * @return
     *         >=0 : number of bytes red from the input stream
     *         -1 Overflow: reached the end of input string
     */
    public int unserialize(AtxjArrayInputStream input_stream) {

        if (!isUAPSetOrEmpty(m_frn))
            return 0;

        clear();

        int marked_position = input_stream.count();
        int res = input_stream.read(m_asterix_data, 0, m_asterix_data.length);

        if (res < m_asterix_data.length) {
            // no space left ==> rollback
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
     *         true empty item (never written)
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
    @Override
    public void setUAPFRN(UapBasedParent parent, int frn) {
        m_parent = parent;
        m_frn = frn;
    }

    // String Ci010_550_SystemStatus::to_string( int ident_chars )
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
     * @brief setter for Operational Release Status of System
     *
     * @param NOGO :Operational Release Status of System
     *             0 Operational
     *             1 Degraded
     *             2 NOGO
     *             Legal value in [0..3]
     */
    public void setNOGO(int NOGO) {
        bit.checkUnsignedBitValue(NOGO, 2);
        bit.setUnsigned(m_asterix_data, NOGO, 8, 7);

        setFull();
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief setter for Overload indicator
     *
     * @param OVL :Overload indicator
     *            0 NO Overload
     *            1 Overload
     *            Legal value in [0..1]
     */
    public void setOVL(int OVL) {
        bit.checkUnsignedBitValue(OVL, 1);
        bit.setUnsigned(m_asterix_data, OVL, 6, 6);

        setFull();
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief setter for Time Source Validity
     *
     * @param TSV :Time Source Validity
     *            0 valid
     *            1 invalid
     *            Legal value in [0..1]
     */
    public void setTSV(int TSV) {
        bit.checkUnsignedBitValue(TSV, 1);
        bit.setUnsigned(m_asterix_data, TSV, 5, 5);

        setFull();
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief setter for Diversity indicator
     *
     * @param DIV :Diversity indicator
     *            0 Normal Operation
     *            1 Diversity degraded
     *            Legal value in [0..1]
     */
    public void setDIV(int DIV) {
        bit.checkUnsignedBitValue(DIV, 1);
        bit.setUnsigned(m_asterix_data, DIV, 4, 4);

        setFull();
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief setter for Test Target indicator
     *
     * @param TTF :Test Target indicator
     *            0 Test Target Operative
     *            1 Test Target Failure
     *            Legal value in [0..1]
     */
    public void setTTF(int TTF) {
        bit.checkUnsignedBitValue(TTF, 1);
        bit.setUnsigned(m_asterix_data, TTF, 3, 3);

        setFull();
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief setter for Spare bits set to zero
     *
     * @param Spare1 :Spare bits set to zero
     *               Legal value in [0..3]
     */
    public void setSpare1(int Spare1) {
        bit.checkUnsignedBitValue(Spare1, 2);
        bit.setUnsigned(m_asterix_data, Spare1, 2, 1);

        setFull();
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for Operational Release Status of System
     *
     * @return NOGO :Operational Release Status of System
     *         0 Operational
     *         1 Degraded
     *         2 NOGO
     *         Legal value in [0..3]
     */
    public int getNOGO() {
        return (int) bit.getUnsigned(m_asterix_data, 8, 7);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for Overload indicator
     *
     * @return OVL :Overload indicator
     *         0 NO Overload
     *         1 Overload
     *         Legal value in [0..1]
     */
    public int getOVL() {
        return (int) bit.getUnsigned(m_asterix_data, 6, 6);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for Time Source Validity
     *
     * @return TSV :Time Source Validity
     *         0 valid
     *         1 invalid
     *         Legal value in [0..1]
     */
    public int getTSV() {
        return (int) bit.getUnsigned(m_asterix_data, 5, 5);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for Diversity indicator
     *
     * @return DIV :Diversity indicator
     *         0 Normal Operation
     *         1 Diversity degraded
     *         Legal value in [0..1]
     */
    public int getDIV() {
        return (int) bit.getUnsigned(m_asterix_data, 4, 4);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for Test Target indicator
     *
     * @return TTF :Test Target indicator
     *         0 Test Target Operative
     *         1 Test Target Failure
     *         Legal value in [0..1]
     */
    public int getTTF() {
        return (int) bit.getUnsigned(m_asterix_data, 3, 3);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to zero
     *
     * @return Spare1 :Spare bits set to zero
     *         Legal value in [0..3]
     */
    public int getSpare1() {
        return (int) bit.getUnsigned(m_asterix_data, 2, 1);
    }

}
