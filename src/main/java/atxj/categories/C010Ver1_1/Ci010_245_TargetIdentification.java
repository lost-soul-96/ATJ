
// TYPE: Fixed

package atxj.categories.C010Ver1_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci010_245_TargetIdentification 'Target Identification'
 *  Target (aircraft or vehicle) identification in 8 characters.
 * Note:

 */

public class Ci010_245_TargetIdentification extends FixedDataItem<Ci010_245_TargetIdentification> {

    static final public int SIZE = 7;

    /**
     * @brief class constructor
     *
     */
    public Ci010_245_TargetIdentification() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci010_245_TargetIdentification newInstance() {
    // return new Ci010_245_TargetIdentification();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci010_245_TargetIdentification(final Ci010_245_TargetIdentification other) {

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
    public Ci010_245_TargetIdentification set(final Ci010_245_TargetIdentification other) {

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

    // String Ci010_245_TargetIdentification::to_string( int ident_chars )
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
     * @brief setter for STI
     *
     * @param STI :
     *     0   Callsign or registration not downlinked from transponder
     *     1   Registration downlinked from transponder
     *     2   Callsign downlinked from transponder
     *     3   Not defined
     *         Legal value in [0..3]
     */
    public void setSTI( int STI ) {
        bit.checkUnsignedBitValue( STI, 2 );
        bit.setUnsigned( m_asterix_data, STI, 56, 55 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Spare bits set to zero
     *
     * @param Spare1 :Spare bits set to zero
     *         Legal value in [0..63]
     */
    public void setSpare1( int Spare1 ) {
        bit.checkUnsignedBitValue( Spare1, 6 );
        bit.setUnsigned( m_asterix_data, Spare1, 54, 49 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Characters 1-8 (coded on 6 bits each) defining target identification
     *
     * @param TID :Characters 1-8 (coded on 6 bits each) defining target identification
     *         string containing 6 octect(s)
     */
    public void setTID( byte[] TID ) {
        // TODO check the input length;
        System.arraycopy( TID, 0, m_asterix_data, 1, Math.min( TID.length, 6 ) );
        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for STI
     *
     * @return STI :
     *     0   Callsign or registration not downlinked from transponder
     *     1   Registration downlinked from transponder
     *     2   Callsign downlinked from transponder
     *     3   Not defined
     *         Legal value in [0..3]
     */
    public int getSTI() {
        return ( int )bit.getUnsigned( m_asterix_data, 56, 55 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to zero
     *
     * @return Spare1 :Spare bits set to zero
     *         Legal value in [0..63]
     */
    public int getSpare1() {
        return ( int )bit.getUnsigned( m_asterix_data, 54, 49 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Characters 1-8 (coded on 6 bits each) defining target identification
     *
     * @return TID :Characters 1-8 (coded on 6 bits each) defining target identification
     *         string containing 6 octect(s)
     */
    public byte[] getTID() {
        return Arrays.copyOfRange(m_asterix_data, 1, 7);
    }

}
