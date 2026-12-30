
// TYPE: Fixed

package atxj.categories.C021Ver2_6;

import java.util.Arrays;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.utils.bit;

/**
 * @brief Class Ci021_131_HighResolutionPositionInWGS84CoOrdinates 'High-Resolution Position in WGS-84 Co-ordinates'
 *  Position in WGS-84 Co-ordinates in high resolution.
 * Note:
Positive longitude indicates East. Positive latitude indicates North.
 */

public class Ci021_131_HighResolutionPositionInWGS84CoOrdinates implements UapBasedChild<Ci021_131_HighResolutionPositionInWGS84CoOrdinates> {

    static final private int SIZE = 8;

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
    public Ci021_131_HighResolutionPositionInWGS84CoOrdinates() {
    }

    /**
     * @brief copy constructor
     *
     */
    public Ci021_131_HighResolutionPositionInWGS84CoOrdinates(final Ci021_131_HighResolutionPositionInWGS84CoOrdinates other) {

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
    public Ci021_131_HighResolutionPositionInWGS84CoOrdinates set(final Ci021_131_HighResolutionPositionInWGS84CoOrdinates other) {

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

    // String Ci021_131_HighResolutionPositionInWGS84CoOrdinates::to_string( int ident_chars )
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
     * @brief setter for Latitude In WGS.84 in two's complement. Range -90 <= Lat <= 90 deg.
     *
     * @param Lat :Latitude In WGS.84 in two's complement. Range -90 <= Lat <= 90 deg.
     *         LSB: 0.0000001676380634307861328125 deg
     *         Legal value in [-2147483648..2147483647]
     */
    public void setLat( int Lat ) {
        bit.checkUnsignedBitValue( Lat, 32 );
        bit.setUnsigned( m_asterix_data, Lat, 64, 33 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Longitude In WGS.84 in two's complement. Range -180 <= longitude < 180 deg.
     *
     * @param Lon :Longitude In WGS.84 in two's complement. Range -180 <= longitude < 180 deg.
     *         LSB: 0.0000001676380634307861328125 deg
     *         Legal value in [-2147483648..2147483647]
     */
    public void setLon( int Lon ) {
        bit.checkUnsignedBitValue( Lon, 32 );
        bit.setUnsigned( m_asterix_data, Lon, 32, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Latitude In WGS.84 in two's complement. Range -90 <= Lat <= 90 deg.
     *
     * @return Lat :Latitude In WGS.84 in two's complement. Range -90 <= Lat <= 90 deg.
     *         LSB: 0.0000001676380634307861328125 deg
     *         Legal value in [-2147483648..2147483647]
     */
    public int getLat() {
        return ( int )bit.getSigned( m_asterix_data, 64, 33 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Longitude In WGS.84 in two's complement. Range -180 <= longitude < 180 deg.
     *
     * @return Lon :Longitude In WGS.84 in two's complement. Range -180 <= longitude < 180 deg.
     *         LSB: 0.0000001676380634307861328125 deg
     *         Legal value in [-2147483648..2147483647]
     */
    public int getLon() {
        return ( int )bit.getSigned( m_asterix_data, 32, 1 );
    }

}
