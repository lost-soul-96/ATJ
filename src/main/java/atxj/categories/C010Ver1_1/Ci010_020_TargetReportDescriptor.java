
// TYPE: Variable

package atxj.categories.C010Ver1_1;

import atxj.utils.bit;
import atxj.utils.variableFixedItem;
import atxj.common.VariableDataItem;

/**
 * @brief Class Ci010_020_TargetReportDescriptor 'Target Report Descriptor'
 *  Type and characteristics of the data as transmitted by a system.
 * Note:

 */

public class Ci010_020_TargetReportDescriptor extends VariableDataItem<Ci010_020_TargetReportDescriptor> {

    /**
     * @brief class constructor
     *
     */
    public Ci010_020_TargetReportDescriptor() {
        m_setter = new variableFixedItem[] {
            /**
            * Data structure Fixed #0
            * TYP: TYP
            *      Bits 8-6
            * DCR: Differential Correction
            *      Bits 5-5
            * CHN:
            *      Bits 4-4
            * GBS: Ground Bit Setting
            *      Bits 3-3
            * CRT:
            *      Bits 2-2
            * FX1:
            *      Bits 1-1
            */
            new variableFixedItem(1),
            /**
             * Data structure Fixed #1
             * SIM:
             *      Bits 8-8
             * TST:
             *      Bits 7-7
             * RAB:
             *      Bits 6-6
             * LOP: LOP
             *      Bits 5-4
             * TOT: Type of target
             *      Bits 3-2
             * FX2:
             *      Bits 1-1
             */
            new variableFixedItem(1),
            /**
             * Data structure Fixed #2
             * SPI:
             *      Bits 8-8
             * Spare1: Spare bit set to 0
             *      Bits 7-2
             * FX3:
             *      Bits 1-1
             */
            new variableFixedItem(1)
        };
    }

    /**
     * @brief copy constructor
     *
     */
    public Ci010_020_TargetReportDescriptor(final Ci010_020_TargetReportDescriptor other) {

        m_setter = new variableFixedItem[] {
            /**
            * Data structure Fixed #0
            * TYP: TYP
            *      Bits 8-6
            * DCR: Differential Correction
            *      Bits 5-5
            * CHN:
            *      Bits 4-4
            * GBS: Ground Bit Setting
            *      Bits 3-3
            * CRT:
            *      Bits 2-2
            * FX1:
            *      Bits 1-1
            */
            new variableFixedItem(1),
            /**
             * Data structure Fixed #1
             * SIM:
             *      Bits 8-8
             * TST:
             *      Bits 7-7
             * RAB:
             *      Bits 6-6
             * LOP: LOP
             *      Bits 5-4
             * TOT: Type of target
             *      Bits 3-2
             * FX2:
             *      Bits 1-1
             */
            new variableFixedItem(1),
            /**
             * Data structure Fixed #2
             * SPI:
             *      Bits 8-8
             * Spare1: Spare bit set to 0
             *      Bits 7-2
             * FX3:
             *      Bits 1-1
             */
            new variableFixedItem(1)
        };

        m_last_m_asterix_data_set = other.m_last_m_asterix_data_set;

        for (int inx = 0; inx < m_setter.length; inx++) {
            m_setter[inx].set(other.m_setter[inx]);
        }

        if (!other.isEmpty())
            setFull();
    }

    /**
     * @brief assignment
     *
     */
    public Ci010_020_TargetReportDescriptor set(final Ci010_020_TargetReportDescriptor other) {

        if ( this == other )
            return this;

        m_last_m_asterix_data_set = other.m_last_m_asterix_data_set;

        for ( int inx = 0; inx < m_setter.length; inx++ )
            m_setter[inx].set(other.m_setter[inx]);

        if ( other.isEmpty() )
            setEmpty();
        else
            setFull();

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
        return true;
    }

    //////////////////////////////////////////////////////////////

    // String Ci010_020_TargetReportDescriptor::to_string( int ident_chars )
    // {
    // String to_be_written;
    // String identation(ident_chars * 3, ' ');
    //
    // // CLASS_PRINTER
    // return to_be_written;
    // }

//////////////////////////////////////////////////////////////
//////////////////////////////////////////////////////////////
// END PIMPL CLASS
//////////////////////////////////////////////////////////////
//////////////////////////////////////////////////////////////

    //////////////////////////////////////////////////////////////

    /**
     * @brief setter for TYP
     *
     * @param TYP :TYP
     *     0   SSR multilateration
     *     1   Mode-S multilateration
     *     2   ADS-B
     *     3   PSR
     *     4   Magnetic Loop System
     *     5   HF multilateration
     *     6   Not defined
     *     7   Other types
     *         Legal value in [0..7]
     */
    public void setTYP( int TYP ) {
        bit.checkUnsignedBitValue( TYP, 3 );
        bit.setUnsigned( m_setter[0].m_asterix_data, TYP, 8, 6 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Differential Correction
     *
     * @param DCR :Differential Correction
     *     0   No differential correction (ADS-B)
     *     1   Differential correction (ADS-B)
     *         Legal value in [0..1]
     */
    public void setDCR( int DCR ) {
        bit.checkUnsignedBitValue( DCR, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, DCR, 5, 5 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for CHN
     *
     * @param CHN :
     *     0   Chain 1
     *     1   Chain 2
     *         Legal value in [0..1]
     */
    public void setCHN( int CHN ) {
        bit.checkUnsignedBitValue( CHN, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, CHN, 4, 4 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Ground Bit Setting
     *
     * @param GBS :Ground Bit Setting
     *     0   Ground Bit not set
     *     1   Ground Bit set
     *         Legal value in [0..1]
     */
    public void setGBS( int GBS ) {
        bit.checkUnsignedBitValue( GBS, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, GBS, 3, 3 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for CRT
     *
     * @param CRT :
     *     0   No Corrupted reply in multilateration
     *     1   Corrupted reply in multilateration
     *         Legal value in [0..1]
     */
    public void setCRT( int CRT ) {
        bit.checkUnsignedBitValue( CRT, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, CRT, 2, 2 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for SIM
     *
     * @param SIM :
     *     0   Actual target report
     *     1   Simulated target report
     *         Legal value in [0..1]
     */
    public void setSIM( int SIM ) {
        bit.checkUnsignedBitValue( SIM, 1 );
        bit.setUnsigned( m_setter[1].m_asterix_data, SIM, 8, 8 );
        setFX( 1 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for TST
     *
     * @param TST :
     *     0   Default
     *     1   Test Target
     *         Legal value in [0..1]
     */
    public void setTST( int TST ) {
        bit.checkUnsignedBitValue( TST, 1 );
        bit.setUnsigned( m_setter[1].m_asterix_data, TST, 7, 7 );
        setFX( 1 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for RAB
     *
     * @param RAB :
     *     0   Report from target transponder
     *     1   Report from field monitor (fixed transponder)
     *         Legal value in [0..1]
     */
    public void setRAB( int RAB ) {
        bit.checkUnsignedBitValue( RAB, 1 );
        bit.setUnsigned( m_setter[1].m_asterix_data, RAB, 6, 6 );
        setFX( 1 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for LOP
     *
     * @param LOP :LOP
     *     0   Undetermined
     *     1   Loop start
     *     2   Loop stop
     *         Legal value in [0..3]
     */
    public void setLOP( int LOP ) {
        bit.checkUnsignedBitValue( LOP, 2 );
        bit.setUnsigned( m_setter[1].m_asterix_data, LOP, 5, 4 );
        setFX( 1 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Type of target
     *
     * @param TOT :Type of target
     *     0   Undetermined
     *     1   Aircraft
     *     2   Ground vehicle
     *     3   Helicopter
     *         Legal value in [0..3]
     */
    public void setTOT( int TOT ) {
        bit.checkUnsignedBitValue( TOT, 2 );
        bit.setUnsigned( m_setter[1].m_asterix_data, TOT, 3, 2 );
        setFX( 1 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for SPI
     *
     * @param SPI :
     *     0   Absence of SPI
     *     1   Special Position Identification
     *         Legal value in [0..1]
     */
    public void setSPI( int SPI ) {
        bit.checkUnsignedBitValue( SPI, 1 );
        bit.setUnsigned( m_setter[2].m_asterix_data, SPI, 8, 8 );
        setFX( 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Spare bit set to 0
     *
     * @param Spare1 :Spare bit set to 0
     *         Legal value in [0..63]
     */
    public void setSpare1( int Spare1 ) {
        bit.checkUnsignedBitValue( Spare1, 6 );
        bit.setUnsigned( m_setter[2].m_asterix_data, Spare1, 7, 2 );
        setFX( 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for TYP
     *
     * @return TYP :TYP
     *     0   SSR multilateration
     *     1   Mode-S multilateration
     *     2   ADS-B
     *     3   PSR
     *     4   Magnetic Loop System
     *     5   HF multilateration
     *     6   Not defined
     *     7   Other types
     *         Legal value in [0..7]
     */
    public int getTYP() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 8, 6 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Differential Correction
     *
     * @return DCR :Differential Correction
     *     0   No differential correction (ADS-B)
     *     1   Differential correction (ADS-B)
     *         Legal value in [0..1]
     */
    public int getDCR() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 5, 5 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for CHN
     *
     * @return CHN :
     *     0   Chain 1
     *     1   Chain 2
     *         Legal value in [0..1]
     */
    public int getCHN() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 4, 4 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Ground Bit Setting
     *
     * @return GBS :Ground Bit Setting
     *     0   Ground Bit not set
     *     1   Ground Bit set
     *         Legal value in [0..1]
     */
    public int getGBS() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 3, 3 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for CRT
     *
     * @return CRT :
     *     0   No Corrupted reply in multilateration
     *     1   Corrupted reply in multilateration
     *         Legal value in [0..1]
     */
    public int getCRT() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 2, 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for FX1
     *
     * @return FX1 :
     *     0   End of Data Item
     *     1   Extension into first extent
     *         Legal value in [0..1]
     */
    public boolean isFX1Set() {
        return (bit.getUnsigned( m_setter[0].m_asterix_data, 1, 1 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for SIM
     *
     * @return SIM :
     *     0   Actual target report
     *     1   Simulated target report
     *         Legal value in [0..1]
     */
    public int getSIM() {
        return ( int )bit.getUnsigned( m_setter[1].m_asterix_data, 8, 8 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for TST
     *
     * @return TST :
     *     0   Default
     *     1   Test Target
     *         Legal value in [0..1]
     */
    public int getTST() {
        return ( int )bit.getUnsigned( m_setter[1].m_asterix_data, 7, 7 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for RAB
     *
     * @return RAB :
     *     0   Report from target transponder
     *     1   Report from field monitor (fixed transponder)
     *         Legal value in [0..1]
     */
    public int getRAB() {
        return ( int )bit.getUnsigned( m_setter[1].m_asterix_data, 6, 6 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for LOP
     *
     * @return LOP :LOP
     *     0   Undetermined
     *     1   Loop start
     *     2   Loop stop
     *         Legal value in [0..3]
     */
    public int getLOP() {
        return ( int )bit.getUnsigned( m_setter[1].m_asterix_data, 5, 4 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Type of target
     *
     * @return TOT :Type of target
     *     0   Undetermined
     *     1   Aircraft
     *     2   Ground vehicle
     *     3   Helicopter
     *         Legal value in [0..3]
     */
    public int getTOT() {
        return ( int )bit.getUnsigned( m_setter[1].m_asterix_data, 3, 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for FX2
     *
     * @return FX2 :
     *     0   End of Data Item
     *     1   Extension into next extent
     *         Legal value in [0..1]
     */
    public boolean isFX2Set() {
        return (bit.getUnsigned( m_setter[1].m_asterix_data, 1, 1 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for SPI
     *
     * @return SPI :
     *     0   Absence of SPI
     *     1   Special Position Identification
     *         Legal value in [0..1]
     */
    public int getSPI() {
        return ( int )bit.getUnsigned( m_setter[2].m_asterix_data, 8, 8 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bit set to 0
     *
     * @return Spare1 :Spare bit set to 0
     *         Legal value in [0..63]
     */
    public int getSpare1() {
        return ( int )bit.getUnsigned( m_setter[2].m_asterix_data, 7, 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for FX3
     *
     * @return FX3 :
     *     0   End of Data Item
     *     1   Extension into next extent
     *         Legal value in [0..1]
     */
    public boolean isFX3Set() {
        return (bit.getUnsigned( m_setter[2].m_asterix_data, 1, 1 ) != 0);
    }

}
