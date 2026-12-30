
// TYPE Variable

package atxj.categories.C021Ver2_6;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.utils.bit;
import atxj.utils.variableFixedItem;

/**
 * @brief Class Ci021_271_SurfaceCapabilitiesAndCharacteristics 'Surface Capabilities and Characteristics'
 *  Operational capabilities of the aircraft while on the ground.
 * Note:
1. Version 2 (as defined in I021/210, bits 6/4) data technology protocols encode 'No Data or Unknown' with value 0. In this case data item I021/271, first extension is not generated.
2. As of edition 2.2 the structure of this data item has been changed. Edition 2.2 is not backwards compatible with previous editions.
 */

public class Ci021_271_SurfaceCapabilitiesAndCharacteristics implements UapBasedChild<Ci021_271_SurfaceCapabilitiesAndCharacteristics> {

    // index of the last m_asterix_data touched with a setXXX
    protected int m_last_m_asterix_data_set = 0;

    protected UapBasedParent m_parent = null;
    protected int m_frn = 0xff;

    protected variableFixedItem[] m_setter = new variableFixedItem[] {
        /**
        * Data structure Fixed #0
        * Spare1: Spare bits set to zero
        *      Bits 8-7
        * POA: Position Offset Applied
        *      Bits 6-6
        * CDTI_S: Cockpit Display of Traffic Information Surface
        *      Bits 5-5
        * B2_low: Class B2 Transmit Power Less Than 70 Watts
        *      Bits 4-4
        * RAS: Receiving ATC Services
        *      Bits 3-3
        * IDENT: Setting of IDENT Switch
        *      Bits 2-2
        * FX1: FX Extension indicator
        *      Bits 1-1
        */
        new variableFixedItem(1),
        /**
         * Data structure Fixed #1
         * LW: Length and Width of the Aircraft
         *      Bits 8-5
         * Spare2: Spare bits set to zero
         *      Bits 4-2
         * FX2: Extension indicator
         *      Bits 1-1
         */
        new variableFixedItem(1)
    };

    private void setEmpty() {
        if (m_parent != null)
            m_parent.resetFRN(m_frn);
    }

    private void setFull() {
        if (m_parent != null)
            m_parent.setFRN(m_frn);
    }

    /**
     * @brief class constructor
     *
     */
    public Ci021_271_SurfaceCapabilitiesAndCharacteristics() {
    }

    public void clear() {
        m_last_m_asterix_data_set = 0;

        for ( int inx =0; inx < m_setter.length; inx++ )
            m_setter[inx].clear();

        setEmpty();
    }

    public boolean isEmpty() {
        // is empty if nobody made a setXXX
        return ( m_last_m_asterix_data_set == 0 );
    }

    /**
     * @brief copy constructor
     *
     */
    public Ci021_271_SurfaceCapabilitiesAndCharacteristics(final Ci021_271_SurfaceCapabilitiesAndCharacteristics other) {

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
    public Ci021_271_SurfaceCapabilitiesAndCharacteristics set(final Ci021_271_SurfaceCapabilitiesAndCharacteristics other) {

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
      * @brief write the class data into an output string
      *
      * @param output_stream: string where the object shall written to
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
        for ( int inx = 0; inx < m_last_m_asterix_data_set; inx++ ) {
            int result = m_setter[inx].serialize(output_stream);
            if (result < 0) {
                // no enough space to copy this item
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        // Compute the size of moved octets
        return (output_stream.count() - marked_position);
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
     *          >=0        : number of bytes red from the input stream
     *         -1 Overflow: reached the end of input string
     */
    public int unserialize(AtxjArrayInputStream input_stream) {

        if (!isUAPSetOrEmpty(m_frn))
            return 0;

        int marked_position = input_stream.count();

        clear();

        for ( int inx = 0; inx < m_setter.length; inx++ ) {

            // get the item at index inx
            variableFixedItem item = m_setter[inx];
            int result = item.unserialize(input_stream);

            if (result < 0) {
                // no space left ==> rollback
                input_stream.rollback(marked_position);
                return -1;
            }

            m_last_m_asterix_data_set = inx + 1;

            if (!item.isFXSet())
                break;

        }

        setFull();

        // return the number of octets used
        return ( input_stream.count() - marked_position );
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

    private void setFX(int fx_index) {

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

    // String Ci021_271_SurfaceCapabilitiesAndCharacteristics::to_string( int ident_chars )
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
     * @brief setter for Spare bits set to zero
     *
     * @param Spare1 :Spare bits set to zero
     *         Legal value in [0..3]
     */
    public void setSpare1( int Spare1 ) {
        bit.checkUnsignedBitValue( Spare1, 2 );
        bit.setUnsigned( m_setter[0].m_asterix_data, Spare1, 8, 7 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Position Offset Applied
     *
     * @param POA :Position Offset Applied
     *     0   Position transmitted is not ADS-B position reference point
     *     1   Position transmitted is the ADS-B position reference point
     *         Legal value in [0..1]
     */
    public void setPOA( int POA ) {
        bit.checkUnsignedBitValue( POA, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, POA, 6, 6 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Cockpit Display of Traffic Information Surface
     *
     * @param CDTI_S :Cockpit Display of Traffic Information Surface
     *     0   CDTI not operational
     *     1   CDTI operational
     *         Legal value in [0..1]
     */
    public void setCDTI_S( int CDTI_S ) {
        bit.checkUnsignedBitValue( CDTI_S, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, CDTI_S, 5, 5 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Class B2 Transmit Power Less Than 70 Watts
     *
     * @param B2_low :Class B2 Transmit Power Less Than 70 Watts
     *     0   >= 70 Watts
     *     1   < 70 Watts
     *         Legal value in [0..1]
     */
    public void setB2_low( int B2_low ) {
        bit.checkUnsignedBitValue( B2_low, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, B2_low, 4, 4 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Receiving ATC Services
     *
     * @param RAS :Receiving ATC Services
     *     0   Aircraft not receiving ATC-services
     *     1   Aircraft receiving ATC services
     *         Legal value in [0..1]
     */
    public void setRAS( int RAS ) {
        bit.checkUnsignedBitValue( RAS, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, RAS, 3, 3 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Setting of IDENT Switch
     *
     * @param IDENT :Setting of IDENT Switch
     *     0   IDENT switch not active
     *     1   IDENT switch active
     *         Legal value in [0..1]
     */
    public void setIDENT( int IDENT ) {
        bit.checkUnsignedBitValue( IDENT, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, IDENT, 2, 2 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Length and Width of the Aircraft
     *
     * @param LW :Length and Width of the Aircraft
     *         Legal value in [0..15]
     */
    public void setLW( int LW ) {
        bit.checkUnsignedBitValue( LW, 4 );
        bit.setUnsigned( m_setter[1].m_asterix_data, LW, 8, 5 );
        setFX( 1 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Spare bits set to zero
     *
     * @param Spare2 :Spare bits set to zero
     *         Legal value in [0..7]
     */
    public void setSpare2( int Spare2 ) {
        bit.checkUnsignedBitValue( Spare2, 3 );
        bit.setUnsigned( m_setter[1].m_asterix_data, Spare2, 4, 2 );
        setFX( 1 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to zero
     *
     * @return Spare1 :Spare bits set to zero
     *         Legal value in [0..3]
     */
    public int getSpare1() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 8, 7 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Position Offset Applied
     *
     * @return POA :Position Offset Applied
     *     0   Position transmitted is not ADS-B position reference point
     *     1   Position transmitted is the ADS-B position reference point
     *         Legal value in [0..1]
     */
    public int getPOA() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 6, 6 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Cockpit Display of Traffic Information Surface
     *
     * @return CDTI_S :Cockpit Display of Traffic Information Surface
     *     0   CDTI not operational
     *     1   CDTI operational
     *         Legal value in [0..1]
     */
    public int getCDTI_S() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 5, 5 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Class B2 Transmit Power Less Than 70 Watts
     *
     * @return B2_low :Class B2 Transmit Power Less Than 70 Watts
     *     0   >= 70 Watts
     *     1   < 70 Watts
     *         Legal value in [0..1]
     */
    public int getB2_low() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 4, 4 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Receiving ATC Services
     *
     * @return RAS :Receiving ATC Services
     *     0   Aircraft not receiving ATC-services
     *     1   Aircraft receiving ATC services
     *         Legal value in [0..1]
     */
    public int getRAS() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 3, 3 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Setting of IDENT Switch
     *
     * @return IDENT :Setting of IDENT Switch
     *     0   IDENT switch not active
     *     1   IDENT switch active
     *         Legal value in [0..1]
     */
    public int getIDENT() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 2, 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for FX Extension indicator
     *
     * @return FX1 :FX Extension indicator
     *     0   no extension
     *     1   extension into first extent
     *         Legal value in [0..1]
     */
    public boolean isFX1Set() {
        return (bit.getUnsigned( m_setter[0].m_asterix_data, 1, 1 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Length and Width of the Aircraft
     *
     * @return LW :Length and Width of the Aircraft
     *         Legal value in [0..15]
     */
    public int getLW() {
        return ( int )bit.getUnsigned( m_setter[1].m_asterix_data, 8, 5 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to zero
     *
     * @return Spare2 :Spare bits set to zero
     *         Legal value in [0..7]
     */
    public int getSpare2() {
        return ( int )bit.getUnsigned( m_setter[1].m_asterix_data, 4, 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Extension indicator
     *
     * @return FX2 :Extension indicator
     *     0   no extension
     *     1   extension
     *         Legal value in [0..1]
     */
    public boolean isFX2Set() {
        return (bit.getUnsigned( m_setter[1].m_asterix_data, 1, 1 ) != 0);
    }

}
