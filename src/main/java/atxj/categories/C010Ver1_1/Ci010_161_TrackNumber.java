
// TYPE: Fixed

package atxj.categories.C010Ver1_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci010_161_TrackNumber 'Track Number'
 *  An integer value representing a unique reference to a track record within a particular track file.
 * Note:

 */

public class Ci010_161_TrackNumber extends FixedDataItem<Ci010_161_TrackNumber> {

    static final public int SIZE = 2;

    /**
     * @brief class constructor
     *
     */
    public Ci010_161_TrackNumber() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci010_161_TrackNumber newInstance() {
    // return new Ci010_161_TrackNumber();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci010_161_TrackNumber(final Ci010_161_TrackNumber other) {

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
    public Ci010_161_TrackNumber set(final Ci010_161_TrackNumber other) {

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

    // String Ci010_161_TrackNumber::to_string( int ident_chars )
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
     *         Legal value in [0..15]
     */
    public void setSpare1( int Spare1 ) {
        bit.checkUnsignedBitValue( Spare1, 4 );
        bit.setUnsigned( m_asterix_data, Spare1, 16, 13 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Track Number
     *
     * @param TrkNb :Track Number
     *         Legal value in [0..4095]
     */
    public void setTrkNb( int TrkNb ) {
        bit.checkUnsignedBitValue( TrkNb, 12 );
        bit.setUnsigned( m_asterix_data, TrkNb, 12, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to zero
     *
     * @return Spare1 :Spare bits set to zero
     *         Legal value in [0..15]
     */
    public int getSpare1() {
        return ( int )bit.getUnsigned( m_asterix_data, 16, 13 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Track Number
     *
     * @return TrkNb :Track Number
     *         Legal value in [0..4095]
     */
    public int getTrkNb() {
        return ( int )bit.getUnsigned( m_asterix_data, 12, 1 );
    }

}
