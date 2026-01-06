
// TYPE: Fixed

package atxj.categories.C021Ver2_6;

import java.util.Arrays;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.utils.bit;

/**
 * @brief Class Ci021_030_WarningErrorConditions 'Warning/Error Conditions'
 *  Warning/error conditions detected by a radar station for the target report involved.
 * Note:

 */

public class Ci021_030_WarningErrorConditionsExtent implements UapBasedChild {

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
    public Ci021_030_WarningErrorConditionsExtent() {
    }

    /**
     * @brief copy constructor
     *
     */
    public Ci021_030_WarningErrorConditionsExtent(final Ci021_030_WarningErrorConditionsExtent other) {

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
    public Ci021_030_WarningErrorConditionsExtent set(final Ci021_030_WarningErrorConditionsExtent other) {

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
    public int serialize(AtxjArrayOutputStream output_stream) {

        if (isEmpty())
            return 0; // no data available

        int marked_position = output_stream.count();

        // Write into the output_stream, if there is enough space
        if (output_stream.write(m_asterix_data, 0, m_asterix_data.length) < 0) {
            output_stream.rollback(marked_position);
            return -1;
        } else
            // no space to copy this item
            return m_asterix_data.length;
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

        clear();

        int marked_position = input_stream.count();
        int res = input_stream.read(m_asterix_data, 0, m_asterix_data.length);

        if (res < m_asterix_data.length) {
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
    public void setUAPFRN(UapBasedParent parent, int frn) {
        m_parent = parent;
        m_frn = frn;
    }

    // String Ci021_030_WarningErrorConditionsExtent::to_string( int ident_chars )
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
     * @brief setter for Warning/error condition value
     *
     * @param WE :Warning/error condition value
     *     0   Not defined, never used
     *     1   Multipath Reply (Reflection)
     *     2   Sidelobe Reply
     *     3   Split plot
     *     4   Second time around reply
     *     5   Angel
     *     6   Terrestrial vehicles
     *     7   Fixed PSR plot
     *     8   Slow PSR plot
     *     9   Low quality PSR plot
     *     10   Phantom SSR plot
     *     11   Non-Matching Mode-3/A Code
     *     12   Mode C code/Mode S altitude code abnormal value compared to the track
     *     13   Target in Clutter Area
     *     14   Maximum doppler Responsein Zero Filter
     *     15   Transponder anomaly detected
     *     16   Duplicated or Illegal Mode S Aircraft Address
     *     17   Mode S error correction applied
     *     18   Undecodable Mode C code / Mode S altitude code
     *     19   Birds
     *     20   Flock of Birds
     *     21   Mode 1 was present in original reply
     *     22   Mode 2 was present in original reply
     *     23   Plot potentially caused by Wind Turbine
     *     24   Helicopter
     *     25   Maximum number of re-interrogations reached (surveillance information)
     *     26   Maximum number of re-interrogations reached (BDS Extractions)
     *     27   BDS Overlay Incoherence
     *     28   Potential BDS Swap Detected
     *     29   Track Update in the Zenithal Gap
     *     30   Mode S Track re-acquired
     *     31   Duplicated Mode 5 Pair NO/PIN detected
     *     32   Wrong DF reply format detected
     *     33   Transponder anomaly (MS XPD replies with Mode A/C to Mode A/Conly all-call)
     *     34   Transponder anomaly (SI capability report wrong)
     *     35   Potential IC Conflict
     *     36   IC Conflict detection possible – no conflict currently detected
     *         Legal value in [0..127]
     */
    public void setWE( int WE ) {
        bit.checkUnsignedBitValue( WE, 7 );
        bit.setUnsigned( m_asterix_data, WE, 8, 2 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Warning/error condition value
     *
     * @return WE :Warning/error condition value
     *     0   Not defined, never used
     *     1   Multipath Reply (Reflection)
     *     2   Sidelobe Reply
     *     3   Split plot
     *     4   Second time around reply
     *     5   Angel
     *     6   Terrestrial vehicles
     *     7   Fixed PSR plot
     *     8   Slow PSR plot
     *     9   Low quality PSR plot
     *     10   Phantom SSR plot
     *     11   Non-Matching Mode-3/A Code
     *     12   Mode C code/Mode S altitude code abnormal value compared to the track
     *     13   Target in Clutter Area
     *     14   Maximum doppler Responsein Zero Filter
     *     15   Transponder anomaly detected
     *     16   Duplicated or Illegal Mode S Aircraft Address
     *     17   Mode S error correction applied
     *     18   Undecodable Mode C code / Mode S altitude code
     *     19   Birds
     *     20   Flock of Birds
     *     21   Mode 1 was present in original reply
     *     22   Mode 2 was present in original reply
     *     23   Plot potentially caused by Wind Turbine
     *     24   Helicopter
     *     25   Maximum number of re-interrogations reached (surveillance information)
     *     26   Maximum number of re-interrogations reached (BDS Extractions)
     *     27   BDS Overlay Incoherence
     *     28   Potential BDS Swap Detected
     *     29   Track Update in the Zenithal Gap
     *     30   Mode S Track re-acquired
     *     31   Duplicated Mode 5 Pair NO/PIN detected
     *     32   Wrong DF reply format detected
     *     33   Transponder anomaly (MS XPD replies with Mode A/C to Mode A/Conly all-call)
     *     34   Transponder anomaly (SI capability report wrong)
     *     35   Potential IC Conflict
     *     36   IC Conflict detection possible – no conflict currently detected
     *         Legal value in [0..127]
     */
    public int getWE() {
        return ( int )bit.getUnsigned( m_asterix_data, 8, 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for FX
     *
     * @return FX1 :FX
     *     0   End of Data Item
     *     1   Extension into next extent
     *         Legal value in [0..1]
     */
    public boolean isFX1Set() {
        return (bit.getUnsigned( m_asterix_data, 1, 1 ) != 0);
    }

    /**
     * @brief setter for FX
     *
     * @param new FX value
     *         0 End of Data Item
     *         1 Extension into next extent
     *         Legal value in [0..1]
     */
    public void setFX(int FX) {

        setFull();
        if (FX == 0)
            bit.setUnsigned(m_asterix_data, 0, 1, 1);
        else
            bit.setUnsigned(m_asterix_data, 1, 1, 1);
    }
}
