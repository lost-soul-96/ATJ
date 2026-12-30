
// TYPE: Fixed

package atxj.categories.C010Ver1_1;

import java.util.Arrays;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.utils.bit;

/**
 * @brief Class Ci010_300_VehicleFleetIdentification 'Vehicle Fleet Identification'
 *  Vehicle fleet identification number.
 * Note:

 */

public class Ci010_300_VehicleFleetIdentification implements UapBasedChild<Ci010_300_VehicleFleetIdentification> {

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
    public Ci010_300_VehicleFleetIdentification() {
    }

    /**
     * @brief copy constructor
     *
     */
    public Ci010_300_VehicleFleetIdentification(final Ci010_300_VehicleFleetIdentification other) {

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
    public Ci010_300_VehicleFleetIdentification set(final Ci010_300_VehicleFleetIdentification other) {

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

    // String Ci010_300_VehicleFleetIdentification::to_string( int ident_chars )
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
     * @brief setter for Vehicle Fleet Identification
     *
     * @param VFI :Vehicle Fleet Identification
     *     0   Unknown
     *     1   ATC equipment maintenance
     *     2   Airport maintenance
     *     3   Fire
     *     4   Bird scarer
     *     5   Snow plough
     *     6   Runway sweeper
     *     7   Emergency
     *     8   Police
     *     9   Bus
     *     10   Tug (push/tow)
     *     11   Grass cutter
     *     12   Fuel
     *     13   Baggage
     *     14   Catering
     *     15   Aircraft maintenance
     *     16   Flyco (follow me)
     *         Legal value in [0..255]
     */
    public void setVFI( int VFI ) {
        bit.checkUnsignedBitValue( VFI, 8 );
        bit.setUnsigned( m_asterix_data, VFI, 8, 1 );

        setFull();
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Vehicle Fleet Identification
     *
     * @return VFI :Vehicle Fleet Identification
     *     0   Unknown
     *     1   ATC equipment maintenance
     *     2   Airport maintenance
     *     3   Fire
     *     4   Bird scarer
     *     5   Snow plough
     *     6   Runway sweeper
     *     7   Emergency
     *     8   Police
     *     9   Bus
     *     10   Tug (push/tow)
     *     11   Grass cutter
     *     12   Fuel
     *     13   Baggage
     *     14   Catering
     *     15   Aircraft maintenance
     *     16   Flyco (follow me)
     *         Legal value in [0..255]
     */
    public int getVFI() {
        return ( int )bit.getUnsigned( m_asterix_data, 8, 1 );
    }

}
