
// TYPE: Fixed

package atxj.categories.C010Ver1_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci010_040_MeasuredPositionInPolarCoOrdinates 'Measured Position in Polar Co-ordinates.'
 *  Measured Position of a target in local polar co-ordinates.
 * Note:

 */

public class Ci010_040_MeasuredPositionInPolarCoOrdinates extends FixedDataItem<Ci010_040_MeasuredPositionInPolarCoOrdinates> {

    static final public int SIZE = 4;

    /**
     * @brief class constructor
     *
     */
    public Ci010_040_MeasuredPositionInPolarCoOrdinates() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci010_040_MeasuredPositionInPolarCoOrdinates newInstance() {
    // return new Ci010_040_MeasuredPositionInPolarCoOrdinates();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci010_040_MeasuredPositionInPolarCoOrdinates(final Ci010_040_MeasuredPositionInPolarCoOrdinates other) {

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
    public Ci010_040_MeasuredPositionInPolarCoOrdinates set(final Ci010_040_MeasuredPositionInPolarCoOrdinates other) {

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

    // String Ci010_040_MeasuredPositionInPolarCoOrdinates::to_string( int ident_chars )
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
     * @brief setter for Rho
     *
     * @param Rho :Rho
     *         LSB: 1 m
     *         Legal value in [0..65535]
     */
    public void setRho( int Rho ) {
        bit.checkUnsignedBitValue( Rho, 16 );
        bit.setUnsigned( m_asterix_data, Rho, 32, 17 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Theta
     *
     * @param Theta :Theta
     *         LSB: 0.0054931640625 deg
     *         Legal value in [0..65535]
     */
    public void setTheta( int Theta ) {
        bit.checkUnsignedBitValue( Theta, 16 );
        bit.setUnsigned( m_asterix_data, Theta, 16, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Rho
     *
     * @return Rho :Rho
     *         LSB: 1 m
     *         Legal value in [0..65535]
     */
    public int getRho() {
        return ( int )bit.getUnsigned( m_asterix_data, 32, 17 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Theta
     *
     * @return Theta :Theta
     *         LSB: 0.0054931640625 deg
     *         Legal value in [0..65535]
     */
    public int getTheta() {
        return ( int )bit.getUnsigned( m_asterix_data, 16, 1 );
    }

}
