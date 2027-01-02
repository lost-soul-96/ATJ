
// TYPE: Fixed

package atxj.categories.C021VerCommon;

import java.util.Arrays;
import atxj.common.FixedDataItem;
import atxj.utils.bit;
import java.util.List;

/**
 * @brief Class Ci021_RE_1_5_ReservedExpansionField 'Reserved Expansion Field'
 *  Reserved Expansion Field of ASTERIX Cat 021 (ADS-B Reports), Edition 1.5
 * Note:

 */

public class Ci021_RE_1_5SubfieldSUM extends FixedDataItem<Ci021_RE_1_5SubfieldSUM> {

    static final public int SIZE = 1;

    /**
     * @brief class constructor
     *
     */
    public Ci021_RE_1_5SubfieldSUM() {
        super(SIZE);
    }

    /**
     * @brief factory method
     *
     */
    //protected Ci021_RE_1_5SubfieldSUM newInstance() {
    // return new Ci021_RE_1_5SubfieldSUM();
    //}

    /**
     * @brief copy constructor
     *
     */
    public Ci021_RE_1_5SubfieldSUM(final Ci021_RE_1_5SubfieldSUM other) {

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
    public Ci021_RE_1_5SubfieldSUM set(final Ci021_RE_1_5SubfieldSUM other) {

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

    // String Ci021_RE_1_5SubfieldSUM::to_string( int ident_chars )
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
     * @brief setter for Mode 5 interrogation
     *
     * @param M5 :Mode 5 interrogation
     *     0   No Mode 5 interrogation
     *     1   Mode 5 interrogation
     *         Legal value in [0..1]
     */
    public void setM5( int M5 ) {
        bit.checkUnsignedBitValue( M5, 1 );
        bit.setUnsigned( m_asterix_data, M5, 8, 8 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Authenticated Mode 5 ID
     *
     * @param ID :Authenticated Mode 5 ID
     *     0   No authenticated Mode 5 ID reply/report
     *     1   Authenticated Mode 5 ID reply/report
     *         Legal value in [0..1]
     */
    public void setID( int ID ) {
        bit.checkUnsignedBitValue( ID, 1 );
        bit.setUnsigned( m_asterix_data, ID, 7, 7 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Authenticated Mode 5 Data reply or Report
     *
     * @param DA :Authenticated Mode 5 Data reply or Report
     *     0   No authenticated Mode 5 Data reply or Report
     *     1   Authenticated Mode 5 Data reply or Report
     *         Legal value in [0..1]
     */
    public void setDA( int DA ) {
        bit.checkUnsignedBitValue( DA, 1 );
        bit.setUnsigned( m_asterix_data, DA, 6, 6 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Mode 1 code
     *
     * @param M1 :Mode 1 code
     *     0   Mode 1 code not present or not from Mode 5 reply/report
     *     1   Mode 1 code from Mode 5 reply/report
     *         Legal value in [0..1]
     */
    public void setM1( int M1 ) {
        bit.checkUnsignedBitValue( M1, 1 );
        bit.setUnsigned( m_asterix_data, M1, 5, 5 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Mode 2 code
     *
     * @param M2 :Mode 2 code
     *     0   Mode 2 code not present or not from Mode 5 reply/report
     *     1   Mode 2 code from Mode 5 reply/report
     *         Legal value in [0..1]
     */
    public void setM2( int M2 ) {
        bit.checkUnsignedBitValue( M2, 1 );
        bit.setUnsigned( m_asterix_data, M2, 4, 4 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Mode 3 code
     *
     * @param M3 :Mode 3 code
     *     0   Mode 3 code not present or not from Mode 5 reply/report
     *     1   Mode 3 code from Mode 5 reply/report
     *         Legal value in [0..1]
     */
    public void setM3( int M3 ) {
        bit.checkUnsignedBitValue( M3, 1 );
        bit.setUnsigned( m_asterix_data, M3, 3, 3 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Flight Level
     *
     * @param MC :Flight Level
     *     0   Flight level not present or not from Mode 5 reply/report
     *     1   Flight level from Mode 5 reply/report
     *         Legal value in [0..1]
     */
    public void setMC( int MC ) {
        bit.checkUnsignedBitValue( MC, 1 );
        bit.setUnsigned( m_asterix_data, MC, 2, 2 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Position from Mode 5 Report
     *
     * @param PO :Position from Mode 5 Report
     *     0   Position not from Mode 5 report (ADS-B report)
     *     1   Position from Mode 5 report
     *         Legal value in [0..1]
     */
    public void setPO( int PO ) {
        bit.checkUnsignedBitValue( PO, 1 );
        bit.setUnsigned( m_asterix_data, PO, 1, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Mode 5 interrogation
     *
     * @return M5 :Mode 5 interrogation
     *     0   No Mode 5 interrogation
     *     1   Mode 5 interrogation
     *         Legal value in [0..1]
     */
    public int getM5() {
        return ( int )bit.getUnsigned( m_asterix_data, 8, 8 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Authenticated Mode 5 ID
     *
     * @return ID :Authenticated Mode 5 ID
     *     0   No authenticated Mode 5 ID reply/report
     *     1   Authenticated Mode 5 ID reply/report
     *         Legal value in [0..1]
     */
    public int getID() {
        return ( int )bit.getUnsigned( m_asterix_data, 7, 7 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Authenticated Mode 5 Data reply or Report
     *
     * @return DA :Authenticated Mode 5 Data reply or Report
     *     0   No authenticated Mode 5 Data reply or Report
     *     1   Authenticated Mode 5 Data reply or Report
     *         Legal value in [0..1]
     */
    public int getDA() {
        return ( int )bit.getUnsigned( m_asterix_data, 6, 6 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Mode 1 code
     *
     * @return M1 :Mode 1 code
     *     0   Mode 1 code not present or not from Mode 5 reply/report
     *     1   Mode 1 code from Mode 5 reply/report
     *         Legal value in [0..1]
     */
    public int getM1() {
        return ( int )bit.getUnsigned( m_asterix_data, 5, 5 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Mode 2 code
     *
     * @return M2 :Mode 2 code
     *     0   Mode 2 code not present or not from Mode 5 reply/report
     *     1   Mode 2 code from Mode 5 reply/report
     *         Legal value in [0..1]
     */
    public int getM2() {
        return ( int )bit.getUnsigned( m_asterix_data, 4, 4 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Mode 3 code
     *
     * @return M3 :Mode 3 code
     *     0   Mode 3 code not present or not from Mode 5 reply/report
     *     1   Mode 3 code from Mode 5 reply/report
     *         Legal value in [0..1]
     */
    public int getM3() {
        return ( int )bit.getUnsigned( m_asterix_data, 3, 3 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Flight Level
     *
     * @return MC :Flight Level
     *     0   Flight level not present or not from Mode 5 reply/report
     *     1   Flight level from Mode 5 reply/report
     *         Legal value in [0..1]
     */
    public int getMC() {
        return ( int )bit.getUnsigned( m_asterix_data, 2, 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Position from Mode 5 Report
     *
     * @return PO :Position from Mode 5 Report
     *     0   Position not from Mode 5 report (ADS-B report)
     *     1   Position from Mode 5 report
     *         Legal value in [0..1]
     */
    public int getPO() {
        return ( int )bit.getUnsigned( m_asterix_data, 1, 1 );
    }

}
