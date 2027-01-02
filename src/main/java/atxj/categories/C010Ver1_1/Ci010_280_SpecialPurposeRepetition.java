
// TYPE: Fixed

package atxj.categories.C010Ver1_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci010_280_SpecialPurpose 'Special Purpose'
 *  Special information
 * Note:

 */

public class Ci010_280_SpecialPurposeRepetition extends FixedDataItem<Ci010_280_SpecialPurposeRepetition> {

    static final public int SIZE = 2;

    /**
     * @brief class constructor
     *
     */
    public Ci010_280_SpecialPurposeRepetition() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci010_280_SpecialPurposeRepetition newInstance() {
    // return new Ci010_280_SpecialPurposeRepetition();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci010_280_SpecialPurposeRepetition(final Ci010_280_SpecialPurposeRepetition other) {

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
    public Ci010_280_SpecialPurposeRepetition set(final Ci010_280_SpecialPurposeRepetition other) {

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

    // String Ci010_280_SpecialPurposeRepetition::to_string( int ident_chars )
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
     * @brief setter for DeltaRho
     *
     * @param DeltaRho :DeltaRho
     *         LSB: 1 m
     *         Legal value in [-128..127]
     */
    public void setDeltaRho( int DeltaRho ) {
        bit.checkUnsignedBitValue( DeltaRho, 8 );
        bit.setUnsigned( m_asterix_data, DeltaRho, 16, 9 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for DeltaTheta
     *
     * @param DeltaTheta :DeltaTheta
     *         LSB: 0.15 deg
     *         Legal value in [-128..127]
     */
    public void setDeltaTheta( int DeltaTheta ) {
        bit.checkUnsignedBitValue( DeltaTheta, 8 );
        bit.setUnsigned( m_asterix_data, DeltaTheta, 8, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for DeltaRho
     *
     * @return DeltaRho :DeltaRho
     *         LSB: 1 m
     *         Legal value in [-128..127]
     */
    public int getDeltaRho() {
        return ( int )bit.getSigned( m_asterix_data, 16, 9 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for DeltaTheta
     *
     * @return DeltaTheta :DeltaTheta
     *         LSB: 0.15 deg
     *         Legal value in [-128..127]
     */
    public int getDeltaTheta() {
        return ( int )bit.getSigned( m_asterix_data, 8, 1 );
    }

}
