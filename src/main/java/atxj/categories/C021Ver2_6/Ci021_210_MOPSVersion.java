
// TYPE: Fixed

package atxj.categories.C021Ver2_6;

import java.util.Arrays;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.utils.bit;

/**
 * @brief Class Ci021_210_MOPSVersion 'MOPS Version'
 *  Identification of the MOPS version used by a/c to supply ADS-B information.
 * Note:
- VN sub-field shall contain a value describing the MOPS used by each aircraft.
                  The versions of other link technologies are assumed to be in line
                  with the 1090 ES MOPS versions and the corresponding MASPS versions.

                - Bit 7 (VNS) when set to 1 indicates that the aircraft transmits a
                  MOPS Version indication that is not supported by the Ground Station.
                  However, since MOPS versions are supposed to be backwards compatible,
                  the GS has attempted to interpret the message and achieved a credible
                  result. The fact that the MOPS version received is not supported by
                  the GS is submitted as additional information to subsequent processing
                  systems.

                - In Bits 6/4 (VN) the possibility has been added to indicate an
                  Extended Squitter received from a Version 3 ADS-B System
                  conforming to Ref. [11]. This edition of the Category 021
                  Specification has NOT been extended to process additional data
                  contained in VERSION 3 Extended Squitters. Thus, systems in line
                  with this specification cannot benefit from the changes applied.
                  Adding Version 3 to the permitted Version Numbers only permits to
                  utilise the Version 3 Extended Squitters by decoding the information
                  that can be encoded in the version of this specification.
 */

public class Ci021_210_MOPSVersion implements UapBasedChild<Ci021_210_MOPSVersion> {

    static final private int SIZE = 1;

    protected byte[] m_asterix_data = new byte[SIZE];

    protected UapBasedParent m_parent = null;
    protected int m_frn = 0xff;
    protected boolean m_empty = true;

    private void setEmpty() {
        if (m_parent != null)
            m_parent.resetFRN(m_frn);
        m_empty = true;
    }

    private void setFull() {
        if (m_parent != null)
            m_parent.setFRN(m_frn);
        m_empty = false;
    }

    /**
     * @brief class constructor
     *
     */
    public Ci021_210_MOPSVersion() {
    }

    /**
     * @brief copy constructor
     *
     */
    public Ci021_210_MOPSVersion(final Ci021_210_MOPSVersion other) {

        m_asterix_data = new byte[SIZE];
        System.arraycopy(other.m_asterix_data, 0, m_asterix_data, 0, other.m_asterix_data.length);

        m_empty = other.m_empty;
        m_parent = null;
        m_frn = 0xff;
    }

    /**
     * @brief assignment operator
     *
     */
    public Ci021_210_MOPSVersion set(final Ci021_210_MOPSVersion other) {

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
     * @brief write the class data into an output string
     *
     * @param output_stream:     string where the object shall written to
     *
     * @return
     *         0 ok
     *         -1 max_length reached writing the output string
     */
    public int serialize( AtxjArrayOutputStream output_stream) {

        if (isEmpty())
            return 0; // no data available

        int marked_position = output_stream.count();

        // Write into the output_stream, if there is enough space
        if (output_stream.write(m_asterix_data, 0, m_asterix_data.length) < 0) {
            // no space left ==> rollback
            output_stream.rollback(marked_position);
            return -1;
        } else {
            // item copied
            return m_asterix_data.length;
        }
    }

    public boolean isUAPSetOrEmpty(int frn) {
        if (m_parent == null)
            return true;
        else
            return m_parent.isUAPSet(frn);
    }

    /**
     * @brief read the class data from an input string
     *
     * @param input_stream:     string containing the input data
     *
     * @return
     *         >=0        : number of bytes red from the input stream
     *         -1 Overflow: reached the end of input string
     */
    public int unserialize(AtxjArrayInputStream input_stream) {

        if (!isUAPSetOrEmpty(m_frn))
            return 0;

        clear();

        int marked_position = input_stream.count();
        int res = input_stream.read(m_asterix_data, 0, m_asterix_data.length);

        if (res < m_asterix_data.length) {
            // no space left ==> rollback
            input_stream.rollback(marked_position);
            return -1;
        } else {
            setFull();
            return m_asterix_data.length;
        }
    }

    /**
     * @brief clear the data of the object
     *
     */
    public void clear() {

        // m_asterix_data = new byte[SIZE];
        Arrays.fill(m_asterix_data, (byte) 0);
        setEmpty();
    }

    /**
     * @brief checks if the item is empty (no data written)
     *
     * @return
     *         true  empty item (never written)
     *         false data item contains data
     */
    public boolean isEmpty() {
        return m_empty;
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

    /**
     * @brief set the parent and the frn (Field Reference Number)
     *        of this data item into the UAP of the parent object
     *
     * @param parent object that has a UAP
     * @param frn    index inside the UAP of the parent
     */
    @Override
    public void setUAPFRN(UapBasedParent parent, int frn) {
        m_parent = parent;
        m_frn = frn;
    }

    // String Ci021_210_MOPSVersion::to_string( int ident_chars )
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
     *         Legal value in [0..1]
     */
    public void setSpare1( int Spare1 ) {
        bit.checkUnsignedBitValue( Spare1, 1 );
        bit.setUnsigned( m_asterix_data, Spare1, 8, 8 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Version Not Supported
     *
     * @param VNS :Version Not Supported
     *     0   The MOPS Version is supported by the GS
     *     1   The MOPS Version is not supported by the GS
     *         Legal value in [0..1]
     */
    public void setVNS( int VNS ) {
        bit.checkUnsignedBitValue( VNS, 1 );
        bit.setUnsigned( m_asterix_data, VNS, 7, 7 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Version Number
     *
     * @param VN :Version Number
     *     0   ED102/DO-260
     *     1   DO-260A
     *     2   ED102A/DO-260B
     *     3   ED-102B/DO-260C
     *         Legal value in [0..7]
     */
    public void setVN( int VN ) {
        bit.checkUnsignedBitValue( VN, 3 );
        bit.setUnsigned( m_asterix_data, VN, 6, 4 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Link Technology Type
     *
     * @param LTT :Link Technology Type
     *     0   Other
     *     1   UAT
     *     2   1090 ES
     *     3   VDL 4
     *     4   Not assigned
     *     5   Not assigned
     *     6   Not assigned
     *     7   Not assigned
     *         Legal value in [0..7]
     */
    public void setLTT( int LTT ) {
        bit.checkUnsignedBitValue( LTT, 3 );
        bit.setUnsigned( m_asterix_data, LTT, 3, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to zero
     *
     * @return Spare1 :Spare bits set to zero
     *         Legal value in [0..1]
     */
    public int getSpare1() {
        return ( int )bit.getUnsigned( m_asterix_data, 8, 8 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Version Not Supported
     *
     * @return VNS :Version Not Supported
     *     0   The MOPS Version is supported by the GS
     *     1   The MOPS Version is not supported by the GS
     *         Legal value in [0..1]
     */
    public int getVNS() {
        return ( int )bit.getUnsigned( m_asterix_data, 7, 7 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Version Number
     *
     * @return VN :Version Number
     *     0   ED102/DO-260
     *     1   DO-260A
     *     2   ED102A/DO-260B
     *     3   ED-102B/DO-260C
     *         Legal value in [0..7]
     */
    public int getVN() {
        return ( int )bit.getUnsigned( m_asterix_data, 6, 4 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Link Technology Type
     *
     * @return LTT :Link Technology Type
     *     0   Other
     *     1   UAT
     *     2   1090 ES
     *     3   VDL 4
     *     4   Not assigned
     *     5   Not assigned
     *     6   Not assigned
     *     7   Not assigned
     *         Legal value in [0..7]
     */
    public int getLTT() {
        return ( int )bit.getUnsigned( m_asterix_data, 3, 1 );
    }

}
