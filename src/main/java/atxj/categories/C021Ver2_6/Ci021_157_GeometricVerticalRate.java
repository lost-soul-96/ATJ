
// TYPE: Fixed

package atxj.categories.C021Ver2_6;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_157_GeometricVerticalRate 'Geometric Vertical Rate'
 *  Geometric Vertical Rate, in two's complement form, with reference to WGS-84.
 * Note:
The RE-Bit, if set, indicates that the value to be transmitted is beyond the range defined for this specific data item and the applied technology. In this case the Geometric Vertical Rate contains the maximum value that can be downloaded from the aircraft avionics and the RE-bit indicates that the actual value is greater than the value contained in the field.
 */

public class Ci021_157_GeometricVerticalRate extends FixedDataItem<Ci021_157_GeometricVerticalRate> {

    static final public int SIZE = 2;

    /**
     * @brief class constructor
     *
     */
    public Ci021_157_GeometricVerticalRate() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_157_GeometricVerticalRate newInstance() {
    // return new Ci021_157_GeometricVerticalRate();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_157_GeometricVerticalRate(final Ci021_157_GeometricVerticalRate other) {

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
    public Ci021_157_GeometricVerticalRate set(final Ci021_157_GeometricVerticalRate other) {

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

    // String Ci021_157_GeometricVerticalRate::to_string( int ident_chars )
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
     * @brief setter for Range Exceeded Indicator
     *
     * @param RE :Range Exceeded Indicator
     *     0   Value in defined range
     *     1   Value exceeds defined range
     *         Legal value in [0..1]
     */
    public void setRE( int RE ) {
        bit.checkUnsignedBitValue( RE, 1 );
        bit.setUnsigned( m_asterix_data, RE, 16, 16 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Geometric Vertical Rate
     *
     * @param GVR :Geometric Vertical Rate
     *         LSB: 6.25 feet/min
     *         Legal value in [-16384..16383]
     */
    public void setGVR( int GVR ) {
        bit.checkUnsignedBitValue( GVR, 15 );
        bit.setUnsigned( m_asterix_data, GVR, 15, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Range Exceeded Indicator
     *
     * @return RE :Range Exceeded Indicator
     *     0   Value in defined range
     *     1   Value exceeds defined range
     *         Legal value in [0..1]
     */
    public int getRE() {
        return ( int )bit.getUnsigned( m_asterix_data, 16, 16 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Geometric Vertical Rate
     *
     * @return GVR :Geometric Vertical Rate
     *         LSB: 6.25 feet/min
     *         Legal value in [-16384..16383]
     */
    public int getGVR() {
        return ( int )bit.getSigned( m_asterix_data, 15, 1 );
    }

}
