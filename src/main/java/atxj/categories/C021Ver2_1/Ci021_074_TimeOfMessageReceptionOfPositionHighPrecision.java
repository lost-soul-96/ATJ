
// TYPE: Fixed

package atxj.categories.C021Ver2_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_074_TimeOfMessageReceptionOfPositionHighPrecision 'Time of Message Reception of Position-High Precision'
 *  Time at which the latest ADS-B position information was received by the ground station, expressed as fraction of the second of the UTC Time.
 * Note:

 */

public class Ci021_074_TimeOfMessageReceptionOfPositionHighPrecision extends FixedDataItem<Ci021_074_TimeOfMessageReceptionOfPositionHighPrecision> {

    static final public int SIZE = 4;

    /**
     * @brief class constructor
     *
     */
    public Ci021_074_TimeOfMessageReceptionOfPositionHighPrecision() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_074_TimeOfMessageReceptionOfPositionHighPrecision newInstance() {
    // return new Ci021_074_TimeOfMessageReceptionOfPositionHighPrecision();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_074_TimeOfMessageReceptionOfPositionHighPrecision(final Ci021_074_TimeOfMessageReceptionOfPositionHighPrecision other) {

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
    public Ci021_074_TimeOfMessageReceptionOfPositionHighPrecision set(final Ci021_074_TimeOfMessageReceptionOfPositionHighPrecision other) {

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

    // String Ci021_074_TimeOfMessageReceptionOfPositionHighPrecision::to_string( int ident_chars )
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
     *     0   TOMRp whole seconds = (I021/073) Whole seconds
     *     1   TOMRp whole seconds = (I021/073) Whole seconds + 1
     *     2   TOMRp whole seconds = (I021/073) Whole seconds - 1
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
     * @brief setter for Fractional part of the time of message reception for position in the ground station.
     *
     * @param TimeReceptionPositionHighprecision :Fractional part of the time of message reception for position in the ground station.
     *         LSB: 0.931322574615478515625 ns
     *         Legal value in [0..1073741823]
     */
    public void setTimeReceptionPositionHighprecision( int TimeReceptionPositionHighprecision ) {
        bit.checkUnsignedBitValue( TimeReceptionPositionHighprecision, 30 );
        bit.setUnsigned( m_asterix_data, TimeReceptionPositionHighprecision, 30, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Full Second Indication
     *
     * @return FSI :Full Second Indication
     *     0   TOMRp whole seconds = (I021/073) Whole seconds
     *     1   TOMRp whole seconds = (I021/073) Whole seconds + 1
     *     2   TOMRp whole seconds = (I021/073) Whole seconds - 1
     *     3   Reserved
     *         Legal value in [0..3]
     */
    public int getFSI() {
        return ( int )bit.getUnsigned( m_asterix_data, 32, 31 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Fractional part of the time of message reception for position in the ground station.
     *
     * @return TimeReceptionPositionHighprecision :Fractional part of the time of message reception for position in the ground station.
     *         LSB: 0.931322574615478515625 ns
     *         Legal value in [0..1073741823]
     */
    public int getTimeReceptionPositionHighprecision() {
        return ( int )bit.getUnsigned( m_asterix_data, 30, 1 );
    }

}
