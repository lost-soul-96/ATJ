
// TYPE: Fixed

package atxj.categories.C021Ver2_6;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_165_TrackAngleRate 'Track Angle Rate'
 *  Rate of Turn, in two's complement form.
 * Note:
1. A positive value represents a right turn, whereas a negative value represents a left turn.
2. 'Maximum value' means Maximum value or above.
3. This item will not be transmitted for the technology '1090 MHz Extended Squitter'.
 */

public class Ci021_165_TrackAngleRate extends FixedDataItem<Ci021_165_TrackAngleRate> {

    static final public int SIZE = 2;

    /**
     * @brief class constructor
     *
     */
    public Ci021_165_TrackAngleRate() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_165_TrackAngleRate newInstance() {
    // return new Ci021_165_TrackAngleRate();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_165_TrackAngleRate(final Ci021_165_TrackAngleRate other) {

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
    public Ci021_165_TrackAngleRate set(final Ci021_165_TrackAngleRate other) {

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

    // String Ci021_165_TrackAngleRate::to_string( int ident_chars )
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
     * @brief setter for Spare bits set to zero
     *
     * @param Spare1 :Spare bits set to zero
     *         Legal value in [0..63]
     */
    public void setSpare1( int Spare1 ) {
        bit.checkUnsignedBitValue( Spare1, 6 );
        bit.setUnsigned( m_asterix_data, Spare1, 16, 11 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Track Angle Rate
     *
     * @param TAR :Track Angle Rate
     *         LSB: 0.03125 deg/s
     *         Legal value in [-512..511]
     */
    public void setTAR( int TAR ) {
        bit.checkUnsignedBitValue( TAR, 10 );
        bit.setUnsigned( m_asterix_data, TAR, 10, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to zero
     *
     * @return Spare1 :Spare bits set to zero
     *         Legal value in [0..63]
     */
    public int getSpare1() {
        return ( int )bit.getUnsigned( m_asterix_data, 16, 11 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Track Angle Rate
     *
     * @return TAR :Track Angle Rate
     *         LSB: 0.03125 deg/s
     *         Legal value in [-512..511]
     */
    public int getTAR() {
        return ( int )bit.getSigned( m_asterix_data, 10, 1 );
    }

}
