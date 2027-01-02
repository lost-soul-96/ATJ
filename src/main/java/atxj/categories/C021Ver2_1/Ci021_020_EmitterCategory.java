
// TYPE: Fixed

package atxj.categories.C021Ver2_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_020_EmitterCategory 'Emitter Category'
 *  Characteristics of the originating ADS-B unit.
 * Note:

 */

public class Ci021_020_EmitterCategory extends FixedDataItem<Ci021_020_EmitterCategory> {

    static final public int SIZE = 1;

    /**
     * @brief class constructor
     *
     */
    public Ci021_020_EmitterCategory() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_020_EmitterCategory newInstance() {
    // return new Ci021_020_EmitterCategory();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_020_EmitterCategory(final Ci021_020_EmitterCategory other) {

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
    public Ci021_020_EmitterCategory set(final Ci021_020_EmitterCategory other) {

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

    // String Ci021_020_EmitterCategory::to_string( int ident_chars )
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
     * @brief setter for Emitter Category
     *
     * @param ECAT :Emitter Category
     *     0   No ADS-B Emitter Category Information
     *     1   Light aircraft <= 15500 lbs
     *     2   15500 lbs < small aircraft <75000 lbs
     *     3   75000 lbs < medium a/c < 300000 lbs
     *     4   High Vortex Large
     *     5   300000 lbs <= heavy aircraft
     *     6   Highly manoeuvrable (5g acceleration capability) and high speed (>400 knots cruise)
     *     7   Reserved
     *     8   Reserved
     *     9   Reserved
     *     10   Rotocraft
     *     11   Glider / sailplane
     *     12   Lighter-than-air
     *     13   Unmanned aerial vehicle
     *     14   Space / transatmospheric vehicle
     *     15   Ultralight / handglider / paraglider
     *     16   Parachutist / skydiver
     *     17   Reserved
     *     18   Reserved
     *     19   Reserved
     *     20   Surface emergency vehicle
     *     21   Surface service vehicle
     *     22   Fixed ground or tethered obstruction
     *     23   Cluster obstacle
     *     24   Line obstacle
     *         Legal value in [0..255]
     */
    public void setECAT( int ECAT ) {
        bit.checkUnsignedBitValue( ECAT, 8 );
        bit.setUnsigned( m_asterix_data, ECAT, 8, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Emitter Category
     *
     * @return ECAT :Emitter Category
     *     0   No ADS-B Emitter Category Information
     *     1   Light aircraft <= 15500 lbs
     *     2   15500 lbs < small aircraft <75000 lbs
     *     3   75000 lbs < medium a/c < 300000 lbs
     *     4   High Vortex Large
     *     5   300000 lbs <= heavy aircraft
     *     6   Highly manoeuvrable (5g acceleration capability) and high speed (>400 knots cruise)
     *     7   Reserved
     *     8   Reserved
     *     9   Reserved
     *     10   Rotocraft
     *     11   Glider / sailplane
     *     12   Lighter-than-air
     *     13   Unmanned aerial vehicle
     *     14   Space / transatmospheric vehicle
     *     15   Ultralight / handglider / paraglider
     *     16   Parachutist / skydiver
     *     17   Reserved
     *     18   Reserved
     *     19   Reserved
     *     20   Surface emergency vehicle
     *     21   Surface service vehicle
     *     22   Fixed ground or tethered obstruction
     *     23   Cluster obstacle
     *     24   Line obstacle
     *         Legal value in [0..255]
     */
    public int getECAT() {
        return ( int )bit.getUnsigned( m_asterix_data, 8, 1 );
    }

}
