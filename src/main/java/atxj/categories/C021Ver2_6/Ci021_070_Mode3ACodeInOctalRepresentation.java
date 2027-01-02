
// TYPE: Fixed

package atxj.categories.C021Ver2_6;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_070_Mode3ACodeInOctalRepresentation 'Mode 3/A Code in Octal Representation'
 *  Mode-3/A code converted into octal representation.
 * Note:

 */

public class Ci021_070_Mode3ACodeInOctalRepresentation extends FixedDataItem<Ci021_070_Mode3ACodeInOctalRepresentation> {

    static final public int SIZE = 2;

    /**
     * @brief class constructor
     *
     */
    public Ci021_070_Mode3ACodeInOctalRepresentation() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_070_Mode3ACodeInOctalRepresentation newInstance() {
    // return new Ci021_070_Mode3ACodeInOctalRepresentation();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_070_Mode3ACodeInOctalRepresentation(final Ci021_070_Mode3ACodeInOctalRepresentation other) {

        super(SIZE);
        System.arraycopy(other.m_asterix_data, 0, m_asterix_data, 0, other.m_asterix_data.length);

        m_empty = other.m_empty;
        m_parent = null;
        m_frn = 0xff;
    }

    /**
     * @brief assignment operator
     *
     */
    public Ci021_070_Mode3ACodeInOctalRepresentation set(final Ci021_070_Mode3ACodeInOctalRepresentation other) {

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
     * @brief checks if this data items is mandatory
     *
     * @return
     *         true mandatory
     *
     */
    public static boolean mandatory() {
        return false;
    }

    // String Ci021_070_Mode3ACodeInOctalRepresentation::to_string( int ident_chars )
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
     * @brief setter for Spare bits set to 0
     *
     * @param Spare1 :Spare bits set to 0
     *         Legal value in [0..15]
     */
    public void setSpare1( int Spare1 ) {
        bit.checkUnsignedBitValue( Spare1, 4 );
        bit.setUnsigned( m_asterix_data, Spare1, 16, 13 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Mode-3/A Reply in Octal Representation
     *
     * @param Mode3A :Mode-3/A Reply in Octal Representation
     *         Legal value in [0..4095]
     */
    public void setMode3A( int Mode3A ) {
        bit.checkUnsignedBitValue( Mode3A, 12 );
        bit.setUnsigned( m_asterix_data, Mode3A, 12, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to 0
     *
     * @return Spare1 :Spare bits set to 0
     *         Legal value in [0..15]
     */
    public int getSpare1() {
        return ( int )bit.getUnsigned( m_asterix_data, 16, 13 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Mode-3/A Reply in Octal Representation
     *
     * @return Mode3A :Mode-3/A Reply in Octal Representation
     *         Legal value in [0..4095]
     */
    public int getMode3A() {
        return ( int )bit.getUnsigned( m_asterix_data, 12, 1 );
    }

}
