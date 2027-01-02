
// TYPE: Fixed

package atxj.categories.C021Ver2_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_160_AirborneGroundVector 'Airborne Ground Vector'
 *  Ground Speed and Track Angle elements of Airborne Ground Vector.
 * Note:
1. The RE-Bit, if set, indicates that the value to be transmitted is beyond the range defined for this specific data item and the applied technology. In this case the Ground Speed contains the maximum value that can be downloaded from the aircraft avionics and the RE- bit indicates that the actual value is greater than the value contained in the field.
2. The Surface Ground Vector format is defined in the Reserved Expansion Field in the subfield SGV.
 */

public class Ci021_160_AirborneGroundVector extends FixedDataItem<Ci021_160_AirborneGroundVector> {

    static final public int SIZE = 4;

    /**
     * @brief class constructor
     *
     */
    public Ci021_160_AirborneGroundVector() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_160_AirborneGroundVector newInstance() {
    // return new Ci021_160_AirborneGroundVector();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_160_AirborneGroundVector(final Ci021_160_AirborneGroundVector other) {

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
    public Ci021_160_AirborneGroundVector set(final Ci021_160_AirborneGroundVector other) {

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

    // String Ci021_160_AirborneGroundVector::to_string( int ident_chars )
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
        bit.setUnsigned( m_asterix_data, RE, 32, 32 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Ground Speed Referenced to WGS-84
     *
     * @param GS :Ground Speed Referenced to WGS-84
     *         LSB: 0.00006103515625 NM/s
     *         Legal value in [0..32767]
     */
    public void setGS( int GS ) {
        bit.checkUnsignedBitValue( GS, 15 );
        bit.setUnsigned( m_asterix_data, GS, 31, 17 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Track Angle Clockwise Reference to True North
     *
     * @param TA :Track Angle Clockwise Reference to True North
     *         LSB: 0.0054931640625 deg
     *         Legal value in [0..65535]
     */
    public void setTA( int TA ) {
        bit.checkUnsignedBitValue( TA, 16 );
        bit.setUnsigned( m_asterix_data, TA, 16, 1 );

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
        return ( int )bit.getUnsigned( m_asterix_data, 32, 32 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Ground Speed Referenced to WGS-84
     *
     * @return GS :Ground Speed Referenced to WGS-84
     *         LSB: 0.00006103515625 NM/s
     *         Legal value in [0..32767]
     */
    public int getGS() {
        return ( int )bit.getUnsigned( m_asterix_data, 31, 17 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Track Angle Clockwise Reference to True North
     *
     * @return TA :Track Angle Clockwise Reference to True North
     *         LSB: 0.0054931640625 deg
     *         Legal value in [0..65535]
     */
    public int getTA() {
        return ( int )bit.getUnsigned( m_asterix_data, 16, 1 );
    }

}
