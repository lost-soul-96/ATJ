
// TYPE: Fixed

package atxj.categories.C010Ver1_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci010_200_CalculatedTrackVelocityInPolarCoOrdinates 'Calculated Track Velocity in Polar Co-ordinates'
 *  Calculated track velocity expressed in polar co-ordinates.
 * Note:

 */

public class Ci010_200_CalculatedTrackVelocityInPolarCoOrdinates extends FixedDataItem<Ci010_200_CalculatedTrackVelocityInPolarCoOrdinates> {

    static final public int SIZE = 4;

    /**
     * @brief class constructor
     *
     */
    public Ci010_200_CalculatedTrackVelocityInPolarCoOrdinates() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci010_200_CalculatedTrackVelocityInPolarCoOrdinates newInstance() {
    // return new Ci010_200_CalculatedTrackVelocityInPolarCoOrdinates();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci010_200_CalculatedTrackVelocityInPolarCoOrdinates(final Ci010_200_CalculatedTrackVelocityInPolarCoOrdinates other) {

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
    public Ci010_200_CalculatedTrackVelocityInPolarCoOrdinates set(final Ci010_200_CalculatedTrackVelocityInPolarCoOrdinates other) {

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

    // String Ci010_200_CalculatedTrackVelocityInPolarCoOrdinates::to_string( int ident_chars )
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
     * @brief setter for Ground Speed
     *
     * @param GS :Ground Speed
     *         LSB: 0.00006103515625 NM/s
     *         Legal value in [0..65535]
     */
    public void setGS( int GS ) {
        bit.checkUnsignedBitValue( GS, 16 );
        bit.setUnsigned( m_asterix_data, GS, 32, 17 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Track Angle clockwise reference to True North
     *
     * @param TA :Track Angle clockwise reference to True North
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
     * @brief getter for Ground Speed
     *
     * @return GS :Ground Speed
     *         LSB: 0.00006103515625 NM/s
     *         Legal value in [0..65535]
     */
    public int getGS() {
        return ( int )bit.getUnsigned( m_asterix_data, 32, 17 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Track Angle clockwise reference to True North
     *
     * @return TA :Track Angle clockwise reference to True North
     *         LSB: 0.0054931640625 deg
     *         Legal value in [0..65535]
     */
    public int getTA() {
        return ( int )bit.getUnsigned( m_asterix_data, 16, 1 );
    }

}
