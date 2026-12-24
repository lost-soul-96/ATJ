error id: file:///C:/Users/srosat/documents2/java/ATXJ/src/main/java/atxj/categories/C010Ver1_1/Ci010_245_TargetIdentification.java:_empty_/Array#length.
file:///C:/Users/srosat/documents2/java/ATXJ/src/main/java/atxj/categories/C010Ver1_1/Ci010_245_TargetIdentification.java
empty definition using pc, found symbol in pc: _empty_/Array#length.
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 6616
uri: file:///C:/Users/srosat/documents2/java/ATXJ/src/main/java/atxj/categories/C010Ver1_1/Ci010_245_TargetIdentification.java
text:
```scala

// TYPE: Fixed

package atxj.categories.C010Ver1_1;

import java.util.Arrays;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.utils.bit;

/**
 * @brief Class Ci010_245_TargetIdentification 'Target Identification'
 *        Target (aircraft or vehicle) identification in 8 characters.
 *        Note:
 * 
 */

public class Ci010_245_TargetIdentification implements UapBasedChild {

    static final private int SIZE = 7;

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
    public Ci010_245_TargetIdentification() {
    }

    /**
     * @brief copy constructor
     *
     */
    public Ci010_245_TargetIdentification(final Ci010_245_TargetIdentification other) {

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
    public Ci010_245_TargetIdentification set(final Ci010_245_TargetIdentification other) {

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
     *         >=0 : number of bytes red from the input stream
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
    public void setUAPFRN(UapBasedParent parent, int frn) {
        m_parent = parent;
        m_frn = frn;
    }

    /**
     * @brief return frn (Field Reference Number) of this data item
     */
    public int getFRN() {
        return m_frn;
    }

    // String Ci010_245_TargetIdentification::to_string( int ident_chars )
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
     * @brief setter for STI
     *
     * @param STI :
     *            0 Callsign or registration not downlinked from transponder
     *            1 Registration downlinked from transponder
     *            2 Callsign downlinked from transponder
     *            3 Not defined
     *            Legal value in [0..3]
     */
    public void setSTI(int STI) {
        bit.checkUnsignedBitValue(STI, 2);
        bit.setUnsigned(m_asterix_data, STI, 56, 55);

        setFull();
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief setter for Spare bits set to zero
     *
     * @param Spare1 :Spare bits set to zero
     *               Legal value in [0..63]
     */
    public void setSpare1(int Spare1) {
        bit.checkUnsignedBitValue(Spare1, 6);
        bit.setUnsigned(m_asterix_data, Spare1, 54, 49);

        setFull();
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief setter for Characters 1-8 (coded on 6 bits each) defining target
     *        identification
     *
     * @param TId :Characters 1-8 (coded on 6 bits each) defining target
     *            identification
     *            string containing 6 octect(s)
     */
    public void setTId(byte[] TId) {
        // TODO check the input length;
        System.arraycopy(TId, 0, m_asterix_data, 1, Math.min() m_asterix_data.length@@);
        setFull();
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for STI
     *
     * @return STI :
     *         0 Callsign or registration not downlinked from transponder
     *         1 Registration downlinked from transponder
     *         2 Callsign downlinked from transponder
     *         3 Not defined
     *         Legal value in [0..3]
     */
    public int getSTI() {
        return (int) bit.getUnsigned(m_asterix_data, 56, 55);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to zero
     *
     * @return Spare1 :Spare bits set to zero
     *         Legal value in [0..63]
     */
    public int getSpare1() {
        return (int) bit.getUnsigned(m_asterix_data, 54, 49);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for Characters 1-8 (coded on 6 bits each) defining target
     *        identification
     *
     * @return TId :Characters 1-8 (coded on 6 bits each) defining target
     *         identification
     *         string containing 6 octect(s)
     */
    public byte[] getTId() {
        return Arrays.copyOfRange(m_asterix_data, 1, m_asterix_data.length);
    }

}

```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/Array#length.