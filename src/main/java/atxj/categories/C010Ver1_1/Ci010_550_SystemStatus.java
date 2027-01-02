
// TYPE: Fixed

package atxj.categories.C010Ver1_1;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci010_550_SystemStatus 'System Status'
 *  Information concerning the configuration and status of a System.
 * Note:

 */

public class Ci010_550_SystemStatus extends FixedDataItem<Ci010_550_SystemStatus> {

    static final public int SIZE = 1;

    /**
     * @brief class constructor
     *
     */
    public Ci010_550_SystemStatus() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci010_550_SystemStatus newInstance() {
    // return new Ci010_550_SystemStatus();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci010_550_SystemStatus(final Ci010_550_SystemStatus other) {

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
    public Ci010_550_SystemStatus set(final Ci010_550_SystemStatus other) {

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

    // String Ci010_550_SystemStatus::to_string( int ident_chars )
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
     * @brief setter for Operational Release Status of System
     *
     * @param NOGO :Operational Release Status of System
     *     0   Operational
     *     1   Degraded
     *     2   NOGO
     *         Legal value in [0..3]
     */
    public void setNOGO( int NOGO ) {
        bit.checkUnsignedBitValue( NOGO, 2 );
        bit.setUnsigned( m_asterix_data, NOGO, 8, 7 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Overload indicator
     *
     * @param OVL :Overload indicator
     *     0   NO Overload
     *     1   Overload
     *         Legal value in [0..1]
     */
    public void setOVL( int OVL ) {
        bit.checkUnsignedBitValue( OVL, 1 );
        bit.setUnsigned( m_asterix_data, OVL, 6, 6 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Time Source Validity
     *
     * @param TSV :Time Source Validity
     *     0   valid
     *     1   invalid
     *         Legal value in [0..1]
     */
    public void setTSV( int TSV ) {
        bit.checkUnsignedBitValue( TSV, 1 );
        bit.setUnsigned( m_asterix_data, TSV, 5, 5 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Diversity indicator
     *
     * @param DIV :Diversity indicator
     *     0   Normal Operation
     *     1   Diversity degraded
     *         Legal value in [0..1]
     */
    public void setDIV( int DIV ) {
        bit.checkUnsignedBitValue( DIV, 1 );
        bit.setUnsigned( m_asterix_data, DIV, 4, 4 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Test Target indicator
     *
     * @param TTF :Test Target indicator
     *     0   Test Target Operative
     *     1   Test Target Failure
     *         Legal value in [0..1]
     */
    public void setTTF( int TTF ) {
        bit.checkUnsignedBitValue( TTF, 1 );
        bit.setUnsigned( m_asterix_data, TTF, 3, 3 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Spare bits set to zero
     *
     * @param Spare1 :Spare bits set to zero
     *         Legal value in [0..3]
     */
    public void setSpare1( int Spare1 ) {
        bit.checkUnsignedBitValue( Spare1, 2 );
        bit.setUnsigned( m_asterix_data, Spare1, 2, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Operational Release Status of System
     *
     * @return NOGO :Operational Release Status of System
     *     0   Operational
     *     1   Degraded
     *     2   NOGO
     *         Legal value in [0..3]
     */
    public int getNOGO() {
        return ( int )bit.getUnsigned( m_asterix_data, 8, 7 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Overload indicator
     *
     * @return OVL :Overload indicator
     *     0   NO Overload
     *     1   Overload
     *         Legal value in [0..1]
     */
    public int getOVL() {
        return ( int )bit.getUnsigned( m_asterix_data, 6, 6 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Time Source Validity
     *
     * @return TSV :Time Source Validity
     *     0   valid
     *     1   invalid
     *         Legal value in [0..1]
     */
    public int getTSV() {
        return ( int )bit.getUnsigned( m_asterix_data, 5, 5 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Diversity indicator
     *
     * @return DIV :Diversity indicator
     *     0   Normal Operation
     *     1   Diversity degraded
     *         Legal value in [0..1]
     */
    public int getDIV() {
        return ( int )bit.getUnsigned( m_asterix_data, 4, 4 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Test Target indicator
     *
     * @return TTF :Test Target indicator
     *     0   Test Target Operative
     *     1   Test Target Failure
     *         Legal value in [0..1]
     */
    public int getTTF() {
        return ( int )bit.getUnsigned( m_asterix_data, 3, 3 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to zero
     *
     * @return Spare1 :Spare bits set to zero
     *         Legal value in [0..3]
     */
    public int getSpare1() {
        return ( int )bit.getUnsigned( m_asterix_data, 2, 1 );
    }

}
