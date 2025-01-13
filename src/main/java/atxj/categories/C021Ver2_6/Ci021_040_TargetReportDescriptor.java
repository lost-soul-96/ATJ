
// TYPE Variable

package atxj.categories.C021Ver2_6;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.utils.bit;
import atxj.utils.variableFixedItem;

/**
 * @brief ClassCi021_040_TargetReportDescriptor 'Target Report Descriptor'
 *        Type and characteristics of the data as transmitted by a system.
 *        Note:
 *        1. Bit 3 indicates that the position reported by the target is
 *        within a credible range from the ground station. The range
 *        check is followed by the CPR validation to ensure that global
 *        and local position decoding both indicate valid position
 *        information. Bit 3=1 indicates that the range check was done,
 *        but the CPR validation is not yet completed.
 *        Once CPR validation is completed, Bit 3 will be reset to 0.
 *        2. Bits 8/6 (ATP): values 0, 2 and 3 depend on the value of the
 *        Control Field (CF) in the Downlink Format 18 Message as defined
 *        in the ADS-B MOPS (EUROCAE ED-102/RTCA DO-260, Ref [11] Table
 *        2-7).
 * 
 *        CF=0 denotes a 24-bit ICAO address and shall be encoded with ATP=0.
 * 
 *        CF=1 denotes another kind of address for the transmitting ADS-B
 *        participant: a self assigned anonymous address, a ground vehicle
 *        address, or a surface obstruction address.
 * 
 *        Thus, from the downlinked information it is not possible to
 *        distinguish between a Surface Vehicle Address - ATP=2 or an
 *        Anonymous Address - ATP=3.
 * 
 *        Therefore how CF=1 in the received 1090 MHz Extended Squitter
 *        is encoded in ATP shall be described in the ICD of the ASTERIX
 *        system.
 * 
 *        It should be noted, however, that EUROCAE Document ED-129B
 *        (the Technical Specification for a 1090MHz Extended Squitter
 *        ADS-B Ground System, Ref. [12]) requires ATP to be set to 3 if
 *        CF=1. Therefore it is recommended that a value of CF=1 received
 *        in the Extended Squitter should be encoded as ATP=3.
 * 
 *        3. Except for Bit 5 (NOGO), the second extension signals the
 *        reasons for which the report has been indicated as suspect
 *        (indication Confidence Level (CL) in the first extension).
 *        4. Bit 7, if set to 1, indicates that a lookup in a
 *        Black-list/White-list
 *        identified that the target may be suspect.
 *        5. Bit 6, if set to 1, indicates that the position reported by the
 *        target
 *        was validated by an independent means and a discrepancy was
 *        detected. If no independent position check is implemented, the
 *        default value 0 is to be used.
 *        6. Bit 5 represents the setting of the GO/NOGO-bit as defined in item
 *        I023/100 of Category 023 [Ref. 2].
 *        7. Bit 2 indicates that the Range Check failed, i.e. the target is
 *        reported outside the credible range for the Ground Station. For
 *        operational users such a target will be suppressed. In services
 *        used for monitoring the Ground Station, the target will be
 *        transmitted with bit 2 indicating the fault condition.
 *        8. Bits 7/2 contain the total number of bit corrections applied to all
 *        Extended Squitter Messages used for the composition of this
 *        Category 021 Target Report (regardless of the ages of the
 *        Extended Squitter messages). More details on the techniques
 *        applied for error correction can be found in EUROCAE ED-102B/RTCA
 *        DO-260C[11], Appendix I �Extended Squitter Enhanced Reception
 *        Techniques�.
 *
 * 
 * 
 */

public class Ci021_040_TargetReportDescriptor implements UapBasedChild {

    // index of the last m_asterix_data touched with a setXXX
    protected int m_last_m_asterix_data_set;

    protected UapBasedParent m_parent;
    protected int m_frn;

    protected variableFixedItem[] m_setter;

    private void setEmpty() {
        if (isEmpty() && m_parent != null)
            m_parent.resetFRN(m_frn);
    }

    private void setFull() {
        if (!isEmpty() && m_parent != null)
            m_parent.setFRN(m_frn);
    }

    /**
     * @brief class constructor
     *
     */
    public Ci021_040_TargetReportDescriptor() {
        m_parent = null;
        m_frn = 0xff;

        // nobody made a setXXX, so far
        m_last_m_asterix_data_set = 0;
        variableFixedItem[] tmp_setter = {
                /**
                 * Data structure Fixed #0
                 * ATP: Address Type
                 * Bits 8-6
                 * ARC: Altitude Reporting Capability
                 * Bits 5-4
                 * RC: Range Check
                 * Bits 3-3
                 * RAB: Report Type
                 * Bits 2-2
                 * FX1: Field Extension
                 * Bits 1-1
                 */
                new variableFixedItem(1),
                /**
                 * Data structure Fixed #1
                 * DCR: Differential Correction
                 * Bits 8-8
                 * GBS: Ground Bit Setting
                 * Bits 7-7
                 * SIM: Simulated Target
                 * Bits 6-6
                 * TST: Test Target
                 * Bits 5-5
                 * SAA: Selected Altitude Available
                 * Bits 4-4
                 * CL: Confidence Level
                 * Bits 3-2
                 * FX2: Field Extension
                 * Bits 1-1
                 */
                new variableFixedItem(1),
                /**
                 * Data structure Fixed #2
                 * Spare1: Spare bits set to 0
                 * Bits 8-8
                 * LLC: List Lookup Check
                 * Bits 7-7
                 * IPC: Independent Position Check
                 * Bits 6-6
                 * NOGO: No-go Bit Status
                 * Bits 5-5
                 * CPR: Compact Position Reporting
                 * Bits 4-4
                 * LDPJ: Local Decoding Position Jump
                 * Bits 3-3
                 * RCF: Range Check
                 * Bits 2-2
                 * FX3: Field Extension
                 * Bits 1-1
                 */
                new variableFixedItem(1),
                /**
                 * Data structure Fixed #3
                 * TBC_EP: Total Bits Corrected - Populated Bit
                 * Bits 8-8
                 * TBC_VALUE: Total Bits Corrected - vALUE
                 * Bits 7-2
                 * FX4: Extension Indicator
                 * Bits 1-1
                 */
                new variableFixedItem(1) };

        m_setter = tmp_setter;

        clear();
    }

    public void clear() {
        m_last_m_asterix_data_set = 0;

        for (int inx = 0; inx < m_setter.length; inx++)
            m_setter[inx].clear();

        setEmpty();
    }

    public boolean isEmpty() {
        // is empty if nobody made a setXXX
        return (m_last_m_asterix_data_set == 0);
    }

    /**
     * @brief copy constructor
     *
     */
    public Ci021_040_TargetReportDescriptor(final Ci021_040_TargetReportDescriptor other) {

        m_last_m_asterix_data_set = other.m_last_m_asterix_data_set;

        m_setter = new variableFixedItem[other.m_setter.length];

        for (int inx = 0; inx < m_setter.length; inx++) {
            m_setter[inx] = new variableFixedItem(other.m_setter[inx]);
        }

        if (!isEmpty())
            setFull();
    }

    /**
     * @brief assignment
     *
     */
    public Ci021_040_TargetReportDescriptor set(final Ci021_040_TargetReportDescriptor other) {

        if (this == other)
            return this;

        m_last_m_asterix_data_set = other.m_last_m_asterix_data_set;

        for (int inx = 0; inx < m_setter.length; inx++)
            m_setter[inx].set(other.m_setter[inx]);

        if (isEmpty())
            setEmpty();
        else
            setFull();

        return this;
    }

    /**
     * @brief write the class data into an output string
     *
     * @param output_stream: string where the object shall written to
     *
     * @return
     *         0 ok
     *         -1 max_length reached writing the output string
     */
    public int serialize(AtxjArrayOutputStream output_stream) {

        if (isEmpty())
            return 0; // no data available

        int marked_position = output_stream.count();

        // Write into the output_stream, if there is enough space
        for (int inx = 0; inx < m_last_m_asterix_data_set; inx++) {
            int result = m_setter[inx].serialize(output_stream);
            if (result < 0) {
                // not enough space to copy this item
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        // Compute the size of moved octets
        return (output_stream.count() - marked_position);
    }

    /**
     * @brief read the class data from an input string
     *
     * @param input_stream: string containing the input data
     * 
     * @return
     *         0 ok
     *         -1 Overflow: reached the end of input string
     */
    public int unserialize(AtxjArrayInputStream input_stream) {

        int marked_position = input_stream.count();

        clear();

        for (int inx = 0; inx < m_setter.length; inx++) {

            // get the item at index inx
            variableFixedItem item = m_setter[inx];
            int result = item.unserialize(input_stream);

            if (result < 0) {
                // not enough space to copy this item
                input_stream.rollback(marked_position);
                return -1;
            }

            m_last_m_asterix_data_set = inx + 1;

            if (!item.isFXSet())
                break;

        }

        setFull();

        // return the number of octets used
        return (input_stream.count() - marked_position);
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

    /**
     * @brief set the parent and the frn (Field Reference Number)
     *        of this data item into the UAP of the parent object
     *
     * @param parent object that has a UAP
     * @param frn    index inside the UAP of the parent
     */
    public void setUAPFRN(UapBasedParent parent, int frn) {
        m_parent = parent;
        m_frn = frn;
    }

    public void setFX(int fx_index) {

        if (m_last_m_asterix_data_set < fx_index + 1)
            m_last_m_asterix_data_set = fx_index + 1;

        if (fx_index == 0) {
            setFull();
            return;
        }

        if (m_setter[fx_index - 1].isFXSet() == false) {
            bit.setUnsigned(m_setter[fx_index - 1].m_asterix_data, 1, 1, 1);
            setFX(fx_index - 1);
        }
    }

    //////////////////////////////////////////////////////////////

    // String Ci021_040_TargetReportDescriptor::to_string( int ident_chars )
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
     * @brief setter for Address Type
     * 
     * @param ATP :Address Type
     *            0 24-Bit ICAO address
     *            1 Duplicate address
     *            2 Surface vehicle address
     *            3 Anonymous address
     *            4 Reserved for future use
     *            5 Reserved for future use
     *            6 Reserved for future use
     *            7 Reserved for future use
     *            Legal value in [0..7]
     */
    public void setATP(int ATP) {
        bit.checkUnsignedBitValue(ATP, 3);
        bit.setUnsigned(m_setter[0].m_asterix_data, ATP, 8, 6);
        setFX(0);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief setter for Altitude Reporting Capability
     * 
     * @param ARC :Altitude Reporting Capability
     *            0 25 ft
     *            1 100 ft
     *            2 Unknown
     *            3 Invalid
     *            Legal value in [0..3]
     */
    public void setARC(int ARC) {
        bit.checkUnsignedBitValue(ARC, 2);
        bit.setUnsigned(m_setter[0].m_asterix_data, ARC, 5, 4);
        setFX(0);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief setter for Range Check
     * 
     * @param RC :Range Check
     *           0 Default
     *           1 Range Check passed, CPR Validation pending
     *           Legal value in [0..1]
     */
    public void setRC(int RC) {
        bit.checkUnsignedBitValue(RC, 1);
        bit.setUnsigned(m_setter[0].m_asterix_data, RC, 3, 3);
        setFX(0);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief setter for Report Type
     * 
     * @param RAB :Report Type
     *            0 Report from target transponder
     *            1 Report from field monitor (fixed transponder)
     *            Legal value in [0..1]
     */
    public void setRAB(int RAB) {
        bit.checkUnsignedBitValue(RAB, 1);
        bit.setUnsigned(m_setter[0].m_asterix_data, RAB, 2, 2);
        setFX(0);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief setter for Differential Correction
     * 
     * @param DCR :Differential Correction
     *            0 No differential correction (ADS-B)
     *            1 Differential correction (ADS-B)
     *            Legal value in [0..1]
     */
    public void setDCR(int DCR) {
        bit.checkUnsignedBitValue(DCR, 1);
        bit.setUnsigned(m_setter[1].m_asterix_data, DCR, 8, 8);
        setFX(1);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief setter for Ground Bit Setting
     * 
     * @param GBS :Ground Bit Setting
     *            0 Ground Bit not set
     *            1 Ground Bit set
     *            Legal value in [0..1]
     */
    public void setGBS(int GBS) {
        bit.checkUnsignedBitValue(GBS, 1);
        bit.setUnsigned(m_setter[1].m_asterix_data, GBS, 7, 7);
        setFX(1);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief setter for Simulated Target
     * 
     * @param SIM :Simulated Target
     *            0 Actual target report
     *            1 Simulated target report
     *            Legal value in [0..1]
     */
    public void setSIM(int SIM) {
        bit.checkUnsignedBitValue(SIM, 1);
        bit.setUnsigned(m_setter[1].m_asterix_data, SIM, 6, 6);
        setFX(1);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief setter for Test Target
     * 
     * @param TST :Test Target
     *            0 Default
     *            1 Test Target
     *            Legal value in [0..1]
     */
    public void setTST(int TST) {
        bit.checkUnsignedBitValue(TST, 1);
        bit.setUnsigned(m_setter[1].m_asterix_data, TST, 5, 5);
        setFX(1);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief setter for Selected Altitude Available
     * 
     * @param SAA :Selected Altitude Available
     *            0 Equipment capable to provide Selected Altitude
     *            1 Equipment not capable to provide Selected Altitude
     *            Legal value in [0..1]
     */
    public void setSAA(int SAA) {
        bit.checkUnsignedBitValue(SAA, 1);
        bit.setUnsigned(m_setter[1].m_asterix_data, SAA, 4, 4);
        setFX(1);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief setter for Confidence Level
     * 
     * @param CL :Confidence Level
     *           0 Report valid
     *           1 Report suspect
     *           2 No information
     *           3 Reserved for future use
     *           Legal value in [0..3]
     */
    public void setCL(int CL) {
        bit.checkUnsignedBitValue(CL, 2);
        bit.setUnsigned(m_setter[1].m_asterix_data, CL, 3, 2);
        setFX(1);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief setter for Spare bits set to 0
     * 
     * @param Spare1 :Spare bits set to 0
     *               Legal value in [0..1]
     */
    public void setSpare1(int Spare1) {
        bit.checkUnsignedBitValue(Spare1, 1);
        bit.setUnsigned(m_setter[2].m_asterix_data, Spare1, 8, 8);
        setFX(2);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief setter for List Lookup Check
     * 
     * @param LLC :List Lookup Check
     *            0 Default
     *            1 List Lookup failed
     *            Legal value in [0..1]
     */
    public void setLLC(int LLC) {
        bit.checkUnsignedBitValue(LLC, 1);
        bit.setUnsigned(m_setter[2].m_asterix_data, LLC, 7, 7);
        setFX(2);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief setter for Independent Position Check
     * 
     * @param IPC :Independent Position Check
     *            0 default
     *            1 Independent Position Check failed
     *            Legal value in [0..1]
     */
    public void setIPC(int IPC) {
        bit.checkUnsignedBitValue(IPC, 1);
        bit.setUnsigned(m_setter[2].m_asterix_data, IPC, 6, 6);
        setFX(2);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief setter for No-go Bit Status
     * 
     * @param NOGO :No-go Bit Status
     *             0 NOGO-bit not set
     *             1 NOGO-bit set
     *             Legal value in [0..1]
     */
    public void setNOGO(int NOGO) {
        bit.checkUnsignedBitValue(NOGO, 1);
        bit.setUnsigned(m_setter[2].m_asterix_data, NOGO, 5, 5);
        setFX(2);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief setter for Compact Position Reporting
     * 
     * @param CPR :Compact Position Reporting
     *            0 CPR Validation correct
     *            1 CPR Validation failed
     *            Legal value in [0..1]
     */
    public void setCPR(int CPR) {
        bit.checkUnsignedBitValue(CPR, 1);
        bit.setUnsigned(m_setter[2].m_asterix_data, CPR, 4, 4);
        setFX(2);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief setter for Local Decoding Position Jump
     * 
     * @param LDPJ :Local Decoding Position Jump
     *             0 LDPJ not detected
     *             1 LDPJ detected
     *             Legal value in [0..1]
     */
    public void setLDPJ(int LDPJ) {
        bit.checkUnsignedBitValue(LDPJ, 1);
        bit.setUnsigned(m_setter[2].m_asterix_data, LDPJ, 3, 3);
        setFX(2);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief setter for Range Check
     * 
     * @param RCF :Range Check
     *            0 Default
     *            1 Range Check failed
     *            Legal value in [0..1]
     */
    public void setRCF(int RCF) {
        bit.checkUnsignedBitValue(RCF, 1);
        bit.setUnsigned(m_setter[2].m_asterix_data, RCF, 2, 2);
        setFX(2);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief setter for Total Bits Corrected - Populated Bit
     * 
     * @param TBC_EP :Total Bits Corrected - Populated Bit
     *               0 Element not populated
     *               1 Element populated
     *               Legal value in [0..1]
     */
    public void setTBC_EP(int TBC_EP) {
        bit.checkUnsignedBitValue(TBC_EP, 1);
        bit.setUnsigned(m_setter[3].m_asterix_data, TBC_EP, 8, 8);
        setFX(3);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief setter for Total Bits Corrected - vALUE
     * 
     * @param TBC_VALUE :Total Bits Corrected - vALUE
     *                  Legal value in [0..63]
     */
    public void setTBC_VALUE(int TBC_VALUE) {
        bit.checkUnsignedBitValue(TBC_VALUE, 6);
        bit.setUnsigned(m_setter[3].m_asterix_data, TBC_VALUE, 7, 2);
        setFX(3);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for Address Type
     * 
     * @return ATP :Address Type
     *         0 24-Bit ICAO address
     *         1 Duplicate address
     *         2 Surface vehicle address
     *         3 Anonymous address
     *         4 Reserved for future use
     *         5 Reserved for future use
     *         6 Reserved for future use
     *         7 Reserved for future use
     *         Legal value in [0..7]
     */
    public int getATP() {
        return (int) bit.getUnsigned(m_setter[0].m_asterix_data, 8, 6);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for Altitude Reporting Capability
     * 
     * @return ARC :Altitude Reporting Capability
     *         0 25 ft
     *         1 100 ft
     *         2 Unknown
     *         3 Invalid
     *         Legal value in [0..3]
     */
    public int getARC() {
        return (int) bit.getUnsigned(m_setter[0].m_asterix_data, 5, 4);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for Range Check
     * 
     * @return RC :Range Check
     *         0 Default
     *         1 Range Check passed, CPR Validation pending
     *         Legal value in [0..1]
     */
    public int getRC() {
        return (int) bit.getUnsigned(m_setter[0].m_asterix_data, 3, 3);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for Report Type
     * 
     * @return RAB :Report Type
     *         0 Report from target transponder
     *         1 Report from field monitor (fixed transponder)
     *         Legal value in [0..1]
     */
    public int getRAB() {
        return (int) bit.getUnsigned(m_setter[0].m_asterix_data, 2, 2);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for Field Extension
     * 
     * @return FX1 :Field Extension
     *         0 End of item
     *         1 Extension into first extent
     *         Legal value in [0..1]
     */
    public int isFX1Set() {
        return (int) bit.getUnsigned(m_setter[0].m_asterix_data, 1, 1);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for Differential Correction
     * 
     * @return DCR :Differential Correction
     *         0 No differential correction (ADS-B)
     *         1 Differential correction (ADS-B)
     *         Legal value in [0..1]
     */
    public int getDCR() {
        return (int) bit.getUnsigned(m_setter[1].m_asterix_data, 8, 8);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for Ground Bit Setting
     * 
     * @return GBS :Ground Bit Setting
     *         0 Ground Bit not set
     *         1 Ground Bit set
     *         Legal value in [0..1]
     */
    public int getGBS() {
        return (int) bit.getUnsigned(m_setter[1].m_asterix_data, 7, 7);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for Simulated Target
     * 
     * @return SIM :Simulated Target
     *         0 Actual target report
     *         1 Simulated target report
     *         Legal value in [0..1]
     */
    public int getSIM() {
        return (int) bit.getUnsigned(m_setter[1].m_asterix_data, 6, 6);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for Test Target
     * 
     * @return TST :Test Target
     *         0 Default
     *         1 Test Target
     *         Legal value in [0..1]
     */
    public int getTST() {
        return (int) bit.getUnsigned(m_setter[1].m_asterix_data, 5, 5);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for Selected Altitude Available
     * 
     * @return SAA :Selected Altitude Available
     *         0 Equipment capable to provide Selected Altitude
     *         1 Equipment not capable to provide Selected Altitude
     *         Legal value in [0..1]
     */
    public int getSAA() {
        return (int) bit.getUnsigned(m_setter[1].m_asterix_data, 4, 4);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for Confidence Level
     * 
     * @return CL :Confidence Level
     *         0 Report valid
     *         1 Report suspect
     *         2 No information
     *         3 Reserved for future use
     *         Legal value in [0..3]
     */
    public int getCL() {
        return (int) bit.getUnsigned(m_setter[1].m_asterix_data, 3, 2);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for Field Extension
     * 
     * @return FX2 :Field Extension
     *         0 End of item
     *         1 Extension into second extent
     *         Legal value in [0..1]
     */
    public int isFX2Set() {
        return (int) bit.getUnsigned(m_setter[1].m_asterix_data, 1, 1);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to 0
     * 
     * @return Spare1 :Spare bits set to 0
     *         Legal value in [0..1]
     */
    public int getSpare1() {
        return (int) bit.getUnsigned(m_setter[2].m_asterix_data, 8, 8);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for List Lookup Check
     * 
     * @return LLC :List Lookup Check
     *         0 Default
     *         1 List Lookup failed
     *         Legal value in [0..1]
     */
    public int getLLC() {
        return (int) bit.getUnsigned(m_setter[2].m_asterix_data, 7, 7);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for Independent Position Check
     * 
     * @return IPC :Independent Position Check
     *         0 default
     *         1 Independent Position Check failed
     *         Legal value in [0..1]
     */
    public int getIPC() {
        return (int) bit.getUnsigned(m_setter[2].m_asterix_data, 6, 6);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for No-go Bit Status
     * 
     * @return NOGO :No-go Bit Status
     *         0 NOGO-bit not set
     *         1 NOGO-bit set
     *         Legal value in [0..1]
     */
    public int getNOGO() {
        return (int) bit.getUnsigned(m_setter[2].m_asterix_data, 5, 5);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for Compact Position Reporting
     * 
     * @return CPR :Compact Position Reporting
     *         0 CPR Validation correct
     *         1 CPR Validation failed
     *         Legal value in [0..1]
     */
    public int getCPR() {
        return (int) bit.getUnsigned(m_setter[2].m_asterix_data, 4, 4);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for Local Decoding Position Jump
     * 
     * @return LDPJ :Local Decoding Position Jump
     *         0 LDPJ not detected
     *         1 LDPJ detected
     *         Legal value in [0..1]
     */
    public int getLDPJ() {
        return (int) bit.getUnsigned(m_setter[2].m_asterix_data, 3, 3);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for Range Check
     * 
     * @return RCF :Range Check
     *         0 Default
     *         1 Range Check failed
     *         Legal value in [0..1]
     */
    public int getRCF() {
        return (int) bit.getUnsigned(m_setter[2].m_asterix_data, 2, 2);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for Field Extension
     * 
     * @return FX3 :Field Extension
     *         0 End of data item
     *         1 Extension into third extent
     *         Legal value in [0..1]
     */
    public int isFX3Set() {
        return (int) bit.getUnsigned(m_setter[2].m_asterix_data, 1, 1);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for Total Bits Corrected - Populated Bit
     * 
     * @return TBC_EP :Total Bits Corrected - Populated Bit
     *         0 Element not populated
     *         1 Element populated
     *         Legal value in [0..1]
     */
    public int getTBC_EP() {
        return (int) bit.getUnsigned(m_setter[3].m_asterix_data, 8, 8);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for Total Bits Corrected - vALUE
     * 
     * @return TBC_VALUE :Total Bits Corrected - vALUE
     *         Legal value in [0..63]
     */
    public int getTBC_VALUE() {
        return (int) bit.getUnsigned(m_setter[3].m_asterix_data, 7, 2);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief getter for Extension Indicator
     * 
     * @return FX4 :Extension Indicator
     *         0 End of Data Item
     *         1 Extension
     *         Legal value in [0..1]
     */
    public int isFX4Set() {
        return (int) bit.getUnsigned(m_setter[3].m_asterix_data, 1, 1);
    }

}
