
// TYPE: Fixed

package atxj.categories.C010Ver1_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci010_500_StandardDeviationOfPosition 'Standard Deviation of Position'
 *  Standard Deviation of Position
 * Note:

 */

public class Ci010_500_StandardDeviationOfPosition extends FixedDataItem<Ci010_500_StandardDeviationOfPosition> {

    static final public int SIZE = 4;

    /**
     * @brief class constructor
     *
     */
    public Ci010_500_StandardDeviationOfPosition() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci010_500_StandardDeviationOfPosition newInstance() {
    // return new Ci010_500_StandardDeviationOfPosition();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci010_500_StandardDeviationOfPosition(final Ci010_500_StandardDeviationOfPosition other) {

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
    public Ci010_500_StandardDeviationOfPosition set(final Ci010_500_StandardDeviationOfPosition other) {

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

    // String Ci010_500_StandardDeviationOfPosition::to_string( int ident_chars )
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
     * @brief setter for Standard deviation X component
     *
     * @param Qx :Standard deviation X component
     *         LSB: 0.25
     *         Legal value in [0..255]
     */
    public void setQx( int Qx ) {
        bit.checkUnsignedBitValue( Qx, 8 );
        bit.setUnsigned( m_asterix_data, Qx, 32, 25 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Standard deviation Y component
     *
     * @param Qy :Standard deviation Y component
     *         LSB: 0.25
     *         Legal value in [0..255]
     */
    public void setQy( int Qy ) {
        bit.checkUnsignedBitValue( Qy, 8 );
        bit.setUnsigned( m_asterix_data, Qy, 24, 17 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Q(X,Y)
     *
     * @param Qxy :Q(X,Y)
     *         LSB: 0.25
     *         Legal value in [-32768..32767]
     */
    public void setQxy( int Qxy ) {
        bit.checkUnsignedBitValue( Qxy, 16 );
        bit.setUnsigned( m_asterix_data, Qxy, 16, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Standard deviation X component
     *
     * @return Qx :Standard deviation X component
     *         LSB: 0.25
     *         Legal value in [0..255]
     */
    public int getQx() {
        return ( int )bit.getUnsigned( m_asterix_data, 32, 25 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Standard deviation Y component
     *
     * @return Qy :Standard deviation Y component
     *         LSB: 0.25
     *         Legal value in [0..255]
     */
    public int getQy() {
        return ( int )bit.getUnsigned( m_asterix_data, 24, 17 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Q(X,Y)
     *
     * @return Qxy :Q(X,Y)
     *         LSB: 0.25
     *         Legal value in [-32768..32767]
     */
    public int getQxy() {
        return ( int )bit.getSigned( m_asterix_data, 16, 1 );
    }

}
