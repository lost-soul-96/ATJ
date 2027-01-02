
// TYPE: Fixed

package atxj.categories.C010Ver1_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci010_060_Mode3ACodeInOctalRepresentation 'Mode-3/A Code in Octal Representation'
 *  Mode-3/A code converted into octal representation.
 * Note:

 */

public class Ci010_060_Mode3ACodeInOctalRepresentation extends FixedDataItem<Ci010_060_Mode3ACodeInOctalRepresentation> {

    static final public int SIZE = 2;

    /**
     * @brief class constructor
     *
     */
    public Ci010_060_Mode3ACodeInOctalRepresentation() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci010_060_Mode3ACodeInOctalRepresentation newInstance() {
    // return new Ci010_060_Mode3ACodeInOctalRepresentation();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci010_060_Mode3ACodeInOctalRepresentation(final Ci010_060_Mode3ACodeInOctalRepresentation other) {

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
    public Ci010_060_Mode3ACodeInOctalRepresentation set(final Ci010_060_Mode3ACodeInOctalRepresentation other) {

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

    // String Ci010_060_Mode3ACodeInOctalRepresentation::to_string( int ident_chars )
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
     * @brief setter for V
     *
     * @param V :V
     *     0   Code validated
     *     1   Code not validated
     *         Legal value in [0..1]
     */
    public void setV( int V ) {
        bit.checkUnsignedBitValue( V, 1 );
        bit.setUnsigned( m_asterix_data, V, 16, 16 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for G
     *
     * @param G :G
     *     0   Default
     *     1   Garbled code
     *         Legal value in [0..1]
     */
    public void setG( int G ) {
        bit.checkUnsignedBitValue( G, 1 );
        bit.setUnsigned( m_asterix_data, G, 15, 15 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for L
     *
     * @param L :L
     *     0   Mode-2 code derived from the reply of the transponder
     *     1   Smoothed Mode-2 code as provided by a local tracker n
     *         Legal value in [0..1]
     */
    public void setL( int L ) {
        bit.checkUnsignedBitValue( L, 1 );
        bit.setUnsigned( m_asterix_data, L, 14, 14 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Spare bit set to 0
     *
     * @param Spare1 :Spare bit set to 0
     *         Legal value in [0..1]
     */
    public void setSpare1( int Spare1 ) {
        bit.checkUnsignedBitValue( Spare1, 1 );
        bit.setUnsigned( m_asterix_data, Spare1, 13, 13 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Mode-3/A reply in octal representation
     *
     * @param Mode3A :Mode-3/A reply in octal representation
     *         Legal value in [0..4095]
     */
    public void setMode3A( int Mode3A ) {
        bit.checkUnsignedBitValue( Mode3A, 12 );
        bit.setUnsigned( m_asterix_data, Mode3A, 12, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for V
     *
     * @return V :V
     *     0   Code validated
     *     1   Code not validated
     *         Legal value in [0..1]
     */
    public int getV() {
        return ( int )bit.getUnsigned( m_asterix_data, 16, 16 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for G
     *
     * @return G :G
     *     0   Default
     *     1   Garbled code
     *         Legal value in [0..1]
     */
    public int getG() {
        return ( int )bit.getUnsigned( m_asterix_data, 15, 15 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for L
     *
     * @return L :L
     *     0   Mode-2 code derived from the reply of the transponder
     *     1   Smoothed Mode-2 code as provided by a local tracker n
     *         Legal value in [0..1]
     */
    public int getL() {
        return ( int )bit.getUnsigned( m_asterix_data, 14, 14 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bit set to 0
     *
     * @return Spare1 :Spare bit set to 0
     *         Legal value in [0..1]
     */
    public int getSpare1() {
        return ( int )bit.getUnsigned( m_asterix_data, 13, 13 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Mode-3/A reply in octal representation
     *
     * @return Mode3A :Mode-3/A reply in octal representation
     *         Legal value in [0..4095]
     */
    public int getMode3A() {
        return ( int )bit.getUnsigned( m_asterix_data, 12, 1 );
    }

}
