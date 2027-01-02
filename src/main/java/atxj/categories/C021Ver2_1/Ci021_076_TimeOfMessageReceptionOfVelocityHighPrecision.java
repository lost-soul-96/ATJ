
// TYPE: Fixed

package atxj.categories.C021Ver2_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_076_TimeOfMessageReceptionOfVelocityHighPrecision 'Time of Message Reception of Velocity-High Precision'
 *  Time at which the latest ADS-B velocity information was received by the ground station, expressed as fraction of the second of the UTC Time.
 * Note:

 */

public class Ci021_076_TimeOfMessageReceptionOfVelocityHighPrecision extends FixedDataItem<Ci021_076_TimeOfMessageReceptionOfVelocityHighPrecision> {

    static final public int SIZE = 4;

    /**
     * @brief class constructor
     *
     */
    public Ci021_076_TimeOfMessageReceptionOfVelocityHighPrecision() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_076_TimeOfMessageReceptionOfVelocityHighPrecision newInstance() {
    // return new Ci021_076_TimeOfMessageReceptionOfVelocityHighPrecision();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_076_TimeOfMessageReceptionOfVelocityHighPrecision(final Ci021_076_TimeOfMessageReceptionOfVelocityHighPrecision other) {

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
    public Ci021_076_TimeOfMessageReceptionOfVelocityHighPrecision set(final Ci021_076_TimeOfMessageReceptionOfVelocityHighPrecision other) {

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

    // String Ci021_076_TimeOfMessageReceptionOfVelocityHighPrecision::to_string( int ident_chars )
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
     * @brief setter for Full Second Indication
     *
     * @param FSI :Full Second Indication
     *     0   TOMRv whole seconds = (I021/075) Whole seconds
     *     1   TOMRv whole seconds = (I021/075) Whole seconds + 1
     *     2   TOMRv whole seconds = (I021/075) Whole seconds - 1
     *     3   Reserved
     *         Legal value in [0..3]
     */
    public void setFSI( int FSI ) {
        bit.checkUnsignedBitValue( FSI, 2 );
        bit.setUnsigned( m_asterix_data, FSI, 32, 31 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Fractional part of the time of message reception for velocity in the ground station.
     *
     * @param TimeReceptionVelocityHighprecision :Fractional part of the time of message reception for velocity in the ground station.
     *         LSB: 0.9313225746154785 ns
     *         Legal value in [0..1073741823]
     */
    public void setTimeReceptionVelocityHighprecision( int TimeReceptionVelocityHighprecision ) {
        bit.checkUnsignedBitValue( TimeReceptionVelocityHighprecision, 30 );
        bit.setUnsigned( m_asterix_data, TimeReceptionVelocityHighprecision, 30, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Full Second Indication
     *
     * @return FSI :Full Second Indication
     *     0   TOMRv whole seconds = (I021/075) Whole seconds
     *     1   TOMRv whole seconds = (I021/075) Whole seconds + 1
     *     2   TOMRv whole seconds = (I021/075) Whole seconds - 1
     *     3   Reserved
     *         Legal value in [0..3]
     */
    public int getFSI() {
        return ( int )bit.getUnsigned( m_asterix_data, 32, 31 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Fractional part of the time of message reception for velocity in the ground station.
     *
     * @return TimeReceptionVelocityHighprecision :Fractional part of the time of message reception for velocity in the ground station.
     *         LSB: 0.9313225746154785 ns
     *         Legal value in [0..1073741823]
     */
    public int getTimeReceptionVelocityHighprecision() {
        return ( int )bit.getUnsigned( m_asterix_data, 30, 1 );
    }

}
