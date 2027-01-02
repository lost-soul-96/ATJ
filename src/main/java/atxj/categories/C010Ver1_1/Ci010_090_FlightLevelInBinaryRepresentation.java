
// TYPE: Fixed

package atxj.categories.C010Ver1_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci010_090_FlightLevelInBinaryRepresentation 'Flight Level in Binary Representation'
 *  Flight Level (Mode S Altitude) converted into binary two's complement representation.
 * Note:

 */

public class Ci010_090_FlightLevelInBinaryRepresentation extends FixedDataItem<Ci010_090_FlightLevelInBinaryRepresentation> {

    static final public int SIZE = 2;

    /**
     * @brief class constructor
     *
     */
    public Ci010_090_FlightLevelInBinaryRepresentation() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci010_090_FlightLevelInBinaryRepresentation newInstance() {
    // return new Ci010_090_FlightLevelInBinaryRepresentation();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci010_090_FlightLevelInBinaryRepresentation(final Ci010_090_FlightLevelInBinaryRepresentation other) {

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
    public Ci010_090_FlightLevelInBinaryRepresentation set(final Ci010_090_FlightLevelInBinaryRepresentation other) {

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

    // String Ci010_090_FlightLevelInBinaryRepresentation::to_string( int ident_chars )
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
     * @param V :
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
     * @param G :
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
     * @brief setter for Flight Level
     *
     * @param FL :Flight Level
     *         LSB: 0.25 FL
     *         Legal value in [-8192..8191]
     */
    public void setFL( int FL ) {
        bit.checkUnsignedBitValue( FL, 14 );
        bit.setUnsigned( m_asterix_data, FL, 14, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for V
     *
     * @return V :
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
     * @return G :
     *     0   Default
     *     1   Garbled code
     *         Legal value in [0..1]
     */
    public int getG() {
        return ( int )bit.getUnsigned( m_asterix_data, 15, 15 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Flight Level
     *
     * @return FL :Flight Level
     *         LSB: 0.25 FL
     *         Legal value in [-8192..8191]
     */
    public int getFL() {
        return ( int )bit.getSigned( m_asterix_data, 14, 1 );
    }

}
