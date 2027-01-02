
// TYPE: Fixed

package atxj.categories.C010Ver1_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci010_202_CalculatedTrackVelocityInCartesianCoordinates 'Calculated Track Velocity in Cartesian Coordinates'
 *  Calculated track velocity expressed in Cartesian Coordinates, in two's complement representation.
 * Note:

 */

public class Ci010_202_CalculatedTrackVelocityInCartesianCoordinates extends FixedDataItem<Ci010_202_CalculatedTrackVelocityInCartesianCoordinates> {

    static final public int SIZE = 4;

    /**
     * @brief class constructor
     *
     */
    public Ci010_202_CalculatedTrackVelocityInCartesianCoordinates() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci010_202_CalculatedTrackVelocityInCartesianCoordinates newInstance() {
    // return new Ci010_202_CalculatedTrackVelocityInCartesianCoordinates();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci010_202_CalculatedTrackVelocityInCartesianCoordinates(final Ci010_202_CalculatedTrackVelocityInCartesianCoordinates other) {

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
    public Ci010_202_CalculatedTrackVelocityInCartesianCoordinates set(final Ci010_202_CalculatedTrackVelocityInCartesianCoordinates other) {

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

    // String Ci010_202_CalculatedTrackVelocityInCartesianCoordinates::to_string( int ident_chars )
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
     * @brief setter for Vx
     *
     * @param Vx :Vx
     *         LSB: 0.25 m/s
     *         Legal value in [-32768..32767]
     */
    public void setVx( int Vx ) {
        bit.checkUnsignedBitValue( Vx, 16 );
        bit.setUnsigned( m_asterix_data, Vx, 32, 17 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Vy
     *
     * @param Vy :Vy
     *         LSB: 0.25 m/s
     *         Legal value in [-32768..32767]
     */
    public void setVy( int Vy ) {
        bit.checkUnsignedBitValue( Vy, 16 );
        bit.setUnsigned( m_asterix_data, Vy, 16, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Vx
     *
     * @return Vx :Vx
     *         LSB: 0.25 m/s
     *         Legal value in [-32768..32767]
     */
    public int getVx() {
        return ( int )bit.getSigned( m_asterix_data, 32, 17 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Vy
     *
     * @return Vy :Vy
     *         LSB: 0.25 m/s
     *         Legal value in [-32768..32767]
     */
    public int getVy() {
        return ( int )bit.getSigned( m_asterix_data, 16, 1 );
    }

}
