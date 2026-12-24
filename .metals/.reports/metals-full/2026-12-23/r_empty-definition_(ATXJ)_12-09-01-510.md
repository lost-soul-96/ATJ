file:///C:/Users/srosat/documents2/java/ATXJ/src/main/java/atxj/common/Uap.java
empty definition using pc, found symbol in pc: 
semanticdb not found
empty definition using fallback
non-local guesses:

offset: 5654
uri: file:///C:/Users/srosat/documents2/java/ATXJ/src/main/java/atxj/common/Uap.java
text:
```scala
package atxj.common;

import atxj.utils.utils;
import java.io.ByteArrayInputStream;
import java.util.Arrays;

public class Uap {

    /**
     * @brief Data of the UAP
     */
    public static final int MAX_UAP_LEN = 9;

    protected byte[] m_uap = new byte[MAX_UAP_LEN];

    protected int m_max_number_of_bits;

    protected int m_max_bytes;

    protected int m_length;

    protected boolean m_fixed_length;

    /**
     * @brief Construct a new CUAP object
     * @param number_of_bits is the right-most position that can be set by
     *                       setPosition or read by a
     *                       getPosition
     */
    public Uap(int number_of_bits) {

        m_max_number_of_bits = number_of_bits;

        m_length = 0;

        m_max_number_of_bits = Math.min(number_of_bits, MAX_UAP_LEN * 8);

        m_max_bytes = number_of_bits / 8;

        m_fixed_length = false;
    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief assignment
     *
     */
    public Uap set(final Uap other) {

        if (this == other)
            return this;

        m_max_number_of_bits = other.m_max_number_of_bits;
        m_length = other.m_length;
        m_max_number_of_bits = other.m_max_number_of_bits;
        m_max_bytes = other.m_max_bytes;
        m_fixed_length = other.m_fixed_length;
        System.arraycopy(other.m_uap, 0, m_uap, 0, m_uap.length);

        return this;
    }

    /**
     * @brief Set the bit (written as 1) at the position position number The
     *        left-most position is 0
     *        The righ-most position is ( sizeof( m_uap ) * 8 ) - 1 Ex: bit vs
     *        position number bits: 16 1
     *        +------------------------+ | left | ........| right |
     *        +------------------------+ Position:
     *        0 15
     * @param position_number if position_number > right-most position a failure is
     *                        raised
     * @return true : the bits at position_number has been set
     * @return false : the bits at position_number has not been set (overflow in
     *         position number ?)
     */
    public boolean setPosition(int position_number) {

        if (position_number >= m_max_number_of_bits)
            return false;

        // if (position_number >= m_uap.length * 8)
        // return false;

        int index = position_number / 8;
        int shifter = position_number % 8;

        // DON'T SET the FX bits, they are set automatically when the bits in the next
        // octet change
        // changed after the item MES in the cat 21 2.4 of the reserved expansion field
        // that has wrong specified uap
        if ((shifter == 7) && !(m_fixed_length && index + 1 == m_max_bytes))
            return false;

        byte setter = (byte) (0x80 >> shifter);

        if ((m_uap[index] & setter) != 0)
            return true; // aready set do nothing

        // Set the position
        m_uap[index] |= setter;

        // set the new length
        if (index + 1 > m_length)
            m_length = index + 1;

        // Set Fx on previous bytes, if any
        for (int inx = index - 1; inx >= 0; --inx) {
            if ((m_uap[inx] & 1) != 0)
                break;
            m_uap[inx] |= 1;
        }

        return true;
    }

    /**
     * @brief reset the bit (written as 0) at the position position number The
     *        left-most position is 0
     *        The righ-most position is ( sizeof( m_uap ) * 8 ) - 1
     *        Ex: octets vs position number
     *        Octets: 16 1
     *        +------------------------+
     *        | left | ........| right |
     *        +------------------------+
     *        Position: 0 15
     * @param position_number if position_number > right-most position a failure is
     *                        raised
     */
    public boolean resetPosition(int position_number) {
        if (position_number >= m_max_number_of_bits)
            return false;

        // if (position_number >= m_uap.length * 8)
        // return false;

        int index = position_number / 8;
        int shifter = position_number % 8;

        // DON'T RESET the FX bits, they are set when the other bits change
        // changed after the item MES in the cat 21 2.4 of the reserved expansion field
        // that has wrong specified uap
        if ((shifter == 7) && !(m_fixed_length && index + 1 == m_max_bytes))
            return false;

        byte setter = (byte) (0x80 >> shifter);

        if ((m_uap[index] & setter) == 0)
            return true; // aready 0 do nothing

        // Reset the position
        m_uap[index] &= ~setter;

        while (index >= 0) {
            // if the fx bit is not set -> last byte
            if (m_uap[index] == 0) {
                m_length--;
                if (index != 0) // only if not 0
                    m_uap[index - 1] &= 0xfe; // reset the fx bit on previous byte
                --index;
            } else
                break;
        }
        return true;
    }

    /**
     * @brief Get the value of the bit in position_number
     * @param position_number
     * @return int: 1 the position is set, else 0
     *         <p>
     *         Ex: bit vs position number bits: 16 1
     *         +------------------------+
     *         | left | ........| right |
     *         +------------------------+
     *         Position: 0 15
     */
    public int getPosition(int@@ position_number) {
        if (position_number >= m_max_number_of_bits)
            return 0;

        // if (position_number >= m_uap.length * 8)
        // return -1;

        int shifter = 7 - (position_number % 8);
        return (m_uap[position_number / 8] >> shifter) & 1;
    }

    /**
     * @brief converts the m_uap in strings of binary digits
     * @return String
     */
    public String to_string() {

        String result = utils.byteArray2BitString(m_uap, m_length);

        return result;
    }

    // /**
    // * @brief converts the m_uap in strings of hex digits
    // *
    // * @return String
    // */
    // public String to_hex_string() {

    // String result = utils.byteArray2HexString(m_uap, m_length);

    // return result;
    // }

    /**
     * @brief Reset the object but not the number of bits give in the constructor
     */
    public void clear() {
        m_length = 0;
        Arrays.fill(m_uap, (byte) 0);
    }

    /**
     * @brief copy the object into a string
     * @return -1: overflow. string has not been changed
     * @return n : n octetst added
     */
    public int serialize(AtxjArrayOutputStream output) {

        if (m_length > output.available())
            return -1; // overflow
        else {
            output.write(m_uap, 0, m_length);
            return m_length;
        }
    }

    /**
     * @brief fill a CUAP object from a string
     * @return -1: overflow. object not filled out
     * @return n : octets consumed by the the unserialize
     */
    public int unserialize(AtxjArrayInputStream input) {

        int marked_position = input.count();
        this.clear();

        do {
            // read the current byte
            int tmp = input.read();
            if (tmp < 0) {
                input.rollback(marked_position);
                return -1;
            }

            m_uap[m_length++] = (byte) tmp;

            if ((tmp & 1) == 0 || ( m_fixed_length && m_length == m_max_bytes))
                break;
            else {
                if (m_length == m_uap.length) {
                    input.rollback(marked_position);
                    return -1;
                }
            }

        } while (true);

        return (m_length);
    }

    /**
     * @brief checks if the item is empty (no data written)
     * @return true Empty item (never written) false
     */
    public boolean isEmpty() {
        if (m_length != 0)
            return false;
        else
            return true;
    }

    /**
     * @brief return the number of the busy octets
     * @return 0 uap is empty n number of valid octets
     */
    public int size() {
        return m_length;
    }

    public void setFixedLength(boolean true_false) {
        // introduced for field MES in cat 21 2.4 RE record
        m_fixed_length = true_false;
    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: 