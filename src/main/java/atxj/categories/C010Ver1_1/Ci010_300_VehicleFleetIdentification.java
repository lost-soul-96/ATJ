
// TYPE: Fixed

package atxj.categories.C010Ver1_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci010_300_VehicleFleetIdentification 'Vehicle Fleet Identification'
 *  Vehicle fleet identification number.
 * Note:

 */

public class Ci010_300_VehicleFleetIdentification extends FixedDataItem<Ci010_300_VehicleFleetIdentification> {

    static final public int SIZE = 1;

    /**
     * @brief class constructor
     *
     */
    public Ci010_300_VehicleFleetIdentification() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci010_300_VehicleFleetIdentification newInstance() {
    // return new Ci010_300_VehicleFleetIdentification();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci010_300_VehicleFleetIdentification(final Ci010_300_VehicleFleetIdentification other) {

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
    public Ci010_300_VehicleFleetIdentification set(final Ci010_300_VehicleFleetIdentification other) {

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

    // String Ci010_300_VehicleFleetIdentification::to_string( int ident_chars )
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
     * @brief setter for Vehicle Fleet Identification
     *
     * @param VFI :Vehicle Fleet Identification
     *     0   Unknown
     *     1   ATC equipment maintenance
     *     2   Airport maintenance
     *     3   Fire
     *     4   Bird scarer
     *     5   Snow plough
     *     6   Runway sweeper
     *     7   Emergency
     *     8   Police
     *     9   Bus
     *     10   Tug (push/tow)
     *     11   Grass cutter
     *     12   Fuel
     *     13   Baggage
     *     14   Catering
     *     15   Aircraft maintenance
     *     16   Flyco (follow me)
     *         Legal value in [0..255]
     */
    public void setVFI( int VFI ) {
        bit.checkUnsignedBitValue( VFI, 8 );
        bit.setUnsigned( m_asterix_data, VFI, 8, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Vehicle Fleet Identification
     *
     * @return VFI :Vehicle Fleet Identification
     *     0   Unknown
     *     1   ATC equipment maintenance
     *     2   Airport maintenance
     *     3   Fire
     *     4   Bird scarer
     *     5   Snow plough
     *     6   Runway sweeper
     *     7   Emergency
     *     8   Police
     *     9   Bus
     *     10   Tug (push/tow)
     *     11   Grass cutter
     *     12   Fuel
     *     13   Baggage
     *     14   Catering
     *     15   Aircraft maintenance
     *     16   Flyco (follow me)
     *         Legal value in [0..255]
     */
    public int getVFI() {
        return ( int )bit.getUnsigned( m_asterix_data, 8, 1 );
    }

}
