
// TYPE: Fixed

package atxj.categories.C021Ver2_1;

import java.util.Arrays;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.utils.bit;

/**
 * @brief Class Ci021_146_SelectedAltitude 'Selected Altitude'
 *  The Selected Altitude as provided by the avionics and corresponding either to the MCP/FCU Selected Altitude (the ATC cleared altitude entered by the flight crew into the avionics) or to the FMS Selected Altitude.
 * Note:
1. The Selected Altitude provided in this field is not necessarily the 'Target Altitude' as defined by ICAO.
2. The value of 'Source' (bits 15/14) indicating 'unknown' or 'Aircraft Altitude' is kept for backward compatibility as these indications are not provided by 'version 2' systems as defined by data item I021/210, bits 6/4.
3. Vertical mode indications supporting the determination of the nature of the Selected Altitude are provided in the Reserved Expansion Field in the subfield NAV.
 */

public class Ci021_146_SelectedAltitude implements UapBasedChild<Ci021_146_SelectedAltitude> {

    static final private int SIZE = 2;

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
    public Ci021_146_SelectedAltitude() {
    }

    /**
     * @brief copy constructor
     *
     */
    public Ci021_146_SelectedAltitude(final Ci021_146_SelectedAltitude other) {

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
    public Ci021_146_SelectedAltitude set(final Ci021_146_SelectedAltitude other) {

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

    // String Ci021_146_SelectedAltitude::to_string( int ident_chars )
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
     * @brief setter for Source Availability
     *
     * @param SAS :Source Availability
     *     0   No source information provided
     *     1   Source Information provided
     *         Legal value in [0..1]
     */
    public void setSAS( int SAS ) {
        bit.checkUnsignedBitValue( SAS, 1 );
        bit.setUnsigned( m_asterix_data, SAS, 16, 16 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Source
     *
     * @param Source :Source
     *     0   Unknown
     *     1   Aircraft Altitude (Holding Altitude)
     *     2   MCP/FCU Selected Altitude
     *     3   FMS Selected Altitude
     *         Legal value in [0..3]
     */
    public void setSource( int Source ) {
        bit.checkUnsignedBitValue( Source, 2 );
        bit.setUnsigned( m_asterix_data, Source, 15, 14 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Altitude
     *
     * @param Alt :Altitude
     *         LSB: 25 ft
     *         Legal value in [-4096..4095]
     */
    public void setAlt( int Alt ) {
        bit.checkUnsignedBitValue( Alt, 13 );
        bit.setUnsigned( m_asterix_data, Alt, 13, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Source Availability
     *
     * @return SAS :Source Availability
     *     0   No source information provided
     *     1   Source Information provided
     *         Legal value in [0..1]
     */
    public int getSAS() {
        return ( int )bit.getUnsigned( m_asterix_data, 16, 16 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Source
     *
     * @return Source :Source
     *     0   Unknown
     *     1   Aircraft Altitude (Holding Altitude)
     *     2   MCP/FCU Selected Altitude
     *     3   FMS Selected Altitude
     *         Legal value in [0..3]
     */
    public int getSource() {
        return ( int )bit.getUnsigned( m_asterix_data, 15, 14 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Altitude
     *
     * @return Alt :Altitude
     *         LSB: 25 ft
     *         Legal value in [-4096..4095]
     */
    public int getAlt() {
        return ( int )bit.getSigned( m_asterix_data, 13, 1 );
    }

}
