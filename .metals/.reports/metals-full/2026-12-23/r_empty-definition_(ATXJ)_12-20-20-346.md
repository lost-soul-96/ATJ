file:///C:/Users/srosat/documents2/java/ATXJ/src/main/java/atxj/categories/C021Ver2_6/Ci021_110SubfieldTIS.java
empty definition using pc, found symbol in pc: 
semanticdb not found
empty definition using fallback
non-local guesses:

offset: 816
uri: file:///C:/Users/srosat/documents2/java/ATXJ/src/main/java/atxj/categories/C021Ver2_6/Ci021_110SubfieldTIS.java
text:
```scala

// TYPE Variable

package atxj.categories.C021Ver2_6;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.utils.bit;
import atxj.utils.variableFixedItem;

/**
 * @brief Class Ci021_110_TrajectoryIntent 'Trajectory Intent'
 *  Reports indicating the 4D intended trajectory of the aircraft.
 * Note:
1. NC is set to one when the aircraft will not fly the path described by the TCP data.
2. TCP numbers start from zero.
3. LT = Lateral Type
4. VT = Vertical Type
5. TOV gives the estimated time before reaching the point. It is defined as the absolute time from midnight.
6. TOV is meaningful only if TOA is set to 1.
 */

public class Ci021_110SubfieldTIS implements UapBasedChild@@ {

    // index of the last m_asterix_data touched with a setXXX
    protected int m_last_m_asterix_data_set = 0;

    protected UapBasedParent m_parent = null;
    protected int m_frn = 0xff;

    protected variableFixedItem[] m_setter = new variableFixedItem[] {
        /**
        * Data structure Fixed #1
        * NAV: NAV
        *      Bits 8-8
        * NVB: NVB
        *      Bits 7-7
        * Spare1: Spare bits set to zero
        *      Bits 6-2
        * FX1: Extension Indicator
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
    public Ci021_110SubfieldTIS() {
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
    public Ci021_110SubfieldTIS(final Ci021_110SubfieldTIS other) {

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
    public Ci021_110SubfieldTIS set(final Ci021_110SubfieldTIS other) {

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
    public int serialize(AtxjArrayOutputStream output_stream) {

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

        int marked_position = input_stream.count();

        clear();

        for ( int inx = 0; inx < m_setter.length; inx++ ) {

            // get the item at index inx
            variableFixedItem item = m_setter[inx];
            int result = item.unserialize(input_stream);

            if (result < 0) {
                // no enough space to copy this item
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

    // String Ci021_110SubfieldTIS::to_string( int ident_chars )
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
     * @brief setter for NAV
     *
     * @param NAV :NAV
     *     0   Trajectory Intent Data is available for this aircraft
     *     1   Trajectory Intent Data is not available for this aircraft
     *         Legal value in [0..1]
     */
    public void setNAV( int NAV ) {
        bit.checkUnsignedBitValue( NAV, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, NAV, 8, 8 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for NVB
     *
     * @param NVB :NVB
     *     0   Trajectory Intent Data is valid
     *     1   Trajectory Intent Data is not valid
     *         Legal value in [0..1]
     */
    public void setNVB( int NVB ) {
        bit.checkUnsignedBitValue( NVB, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, NVB, 7, 7 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Spare bits set to zero
     *
     * @param Spare1 :Spare bits set to zero
     *         Legal value in [0..31]
     */
    public void setSpare1( int Spare1 ) {
        bit.checkUnsignedBitValue( Spare1, 5 );
        bit.setUnsigned( m_setter[0].m_asterix_data, Spare1, 6, 2 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for NAV
     *
     * @return NAV :NAV
     *     0   Trajectory Intent Data is available for this aircraft
     *     1   Trajectory Intent Data is not available for this aircraft
     *         Legal value in [0..1]
     */
    public int getNAV() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 8, 8 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for NVB
     *
     * @return NVB :NVB
     *     0   Trajectory Intent Data is valid
     *     1   Trajectory Intent Data is not valid
     *         Legal value in [0..1]
     */
    public int getNVB() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 7, 7 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to zero
     *
     * @return Spare1 :Spare bits set to zero
     *         Legal value in [0..31]
     */
    public int getSpare1() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 6, 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Extension Indicator
     *
     * @return FX1 :Extension Indicator
     *     0   End of Data Item
     *     1   Extension into next extent
     *         Legal value in [0..1]
     */
    public boolean isFX1Set() {
        return (bit.getUnsigned( m_setter[0].m_asterix_data, 1, 1 ) != 0);
    }

}

```


#### Short summary: 

empty definition using pc, found symbol in pc: 