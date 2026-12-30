
// TYPE Variable

package atxj.categories.C010Ver1_1;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.utils.bit;
import atxj.utils.variableFixedItem;

/**
 * @brief Class Ci010_170_TrackStatus 'Track Status'
 *  Status of track.
 * Note:

 */

public class Ci010_170_TrackStatus implements UapBasedChild<Ci010_170_TrackStatus> {

    // index of the last m_asterix_data touched with a setXXX
    protected int m_last_m_asterix_data_set = 0;

    protected UapBasedParent m_parent = null;
    protected int m_frn = 0xff;

    protected variableFixedItem[] m_setter = new variableFixedItem[] {
        /**
        * Data structure Fixed #0
        * CNF:
        *      Bits 8-8
        * TRE:
        *      Bits 7-7
        * CST:
        *      Bits 6-5
        * MAH:
        *      Bits 4-4
        * TCC:
        *      Bits 3-3
        * STH:
        *      Bits 2-2
        * FX1:
        *      Bits 1-1
        */
        new variableFixedItem(1),
        /**
         * Data structure Fixed #1
         * TOM:
         *      Bits 8-7
         * DOU:
         *      Bits 6-4
         * MRS:
         *      Bits 3-2
         * FX2:
         *      Bits 1-1
         */
        new variableFixedItem(1),
        /**
         * Data structure Fixed #2
         * GHO:
         *      Bits 8-8
         * Spare1: Spare bits set to zero
         *      Bits 7-2
         * FX3:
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
    public Ci010_170_TrackStatus() {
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
    public Ci010_170_TrackStatus(final Ci010_170_TrackStatus other) {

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
    public Ci010_170_TrackStatus set(final Ci010_170_TrackStatus other) {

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

    // String Ci010_170_TrackStatus::to_string( int ident_chars )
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
     * @brief setter for CNF
     *
     * @param CNF :
     *     0   Confirmed track
     *     1   Track in initiation phase
     *         Legal value in [0..1]
     */
    public void setCNF( int CNF ) {
        bit.checkUnsignedBitValue( CNF, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, CNF, 8, 8 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for TRE
     *
     * @param TRE :
     *     0   Default
     *     1   Last report for a track
     *         Legal value in [0..1]
     */
    public void setTRE( int TRE ) {
        bit.checkUnsignedBitValue( TRE, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, TRE, 7, 7 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for CST
     *
     * @param CST :
     *     0   No extrapolation
     *     1   Predictable extrapolation due to sensor refresh period
     *     2   Predictable extrapolation in masked area
     *     3   Extrapoltion due to unpredictable absence of detection
     *         Legal value in [0..3]
     */
    public void setCST( int CST ) {
        bit.checkUnsignedBitValue( CST, 2 );
        bit.setUnsigned( m_setter[0].m_asterix_data, CST, 6, 5 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for MAH
     *
     * @param MAH :
     *     0   Default
     *     1   Horizontal manoeuvre
     *         Legal value in [0..1]
     */
    public void setMAH( int MAH ) {
        bit.checkUnsignedBitValue( MAH, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, MAH, 4, 4 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for TCC
     *
     * @param TCC :
     *     0   Tracking performed in 'Sensore Plane', i.e. neither slant range correction nor projection was applied.
     *     1   Slant range correction and a suitable projection technique are used to track in a 2D. referance plane, tangential to the earth model at the sensor Site co-ordinates.
     *         Legal value in [0..1]
     */
    public void setTCC( int TCC ) {
        bit.checkUnsignedBitValue( TCC, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, TCC, 3, 3 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for STH
     *
     * @param STH :
     *     0   Measured position
     *     1   Smoothed position
     *         Legal value in [0..1]
     */
    public void setSTH( int STH ) {
        bit.checkUnsignedBitValue( STH, 1 );
        bit.setUnsigned( m_setter[0].m_asterix_data, STH, 2, 2 );
        setFX( 0 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for TOM
     *
     * @param TOM :
     *     0   Unknown type of movement
     *     1   Taking-off
     *     2   Landing
     *     3   Other type of movements
     *         Legal value in [0..3]
     */
    public void setTOM( int TOM ) {
        bit.checkUnsignedBitValue( TOM, 2 );
        bit.setUnsigned( m_setter[1].m_asterix_data, TOM, 8, 7 );
        setFX( 1 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for DOU
     *
     * @param DOU :
     *     0   No doubt
     *     1   Doubtful correlation (Undetermined reason)
     *     2   Doubtful correlation in clutter
     *     3   Loss of accuracy
     *     4   Loss of accuracy in clutter
     *     5   Unstable track
     *     6   Previously coasted
     *         Legal value in [0..7]
     */
    public void setDOU( int DOU ) {
        bit.checkUnsignedBitValue( DOU, 3 );
        bit.setUnsigned( m_setter[1].m_asterix_data, DOU, 6, 4 );
        setFX( 1 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for MRS
     *
     * @param MRS :
     *     0   Nerge or split indication undetermined
     *     1   Track merged by association to plot
     *     2   Track merged by no-association to plot
     *     3   Split track
     *         Legal value in [0..3]
     */
    public void setMRS( int MRS ) {
        bit.checkUnsignedBitValue( MRS, 2 );
        bit.setUnsigned( m_setter[1].m_asterix_data, MRS, 3, 2 );
        setFX( 1 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for GHO
     *
     * @param GHO :
     *     0   Default
     *     1   Ghost track
     *         Legal value in [0..1]
     */
    public void setGHO( int GHO ) {
        bit.checkUnsignedBitValue( GHO, 1 );
        bit.setUnsigned( m_setter[2].m_asterix_data, GHO, 8, 8 );
        setFX( 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief setter for Spare bits set to zero
     *
     * @param Spare1 :Spare bits set to zero
     *         Legal value in [0..63]
     */
    public void setSpare1( int Spare1 ) {
        bit.checkUnsignedBitValue( Spare1, 6 );
        bit.setUnsigned( m_setter[2].m_asterix_data, Spare1, 7, 2 );
        setFX( 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for CNF
     *
     * @return CNF :
     *     0   Confirmed track
     *     1   Track in initiation phase
     *         Legal value in [0..1]
     */
    public int getCNF() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 8, 8 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for TRE
     *
     * @return TRE :
     *     0   Default
     *     1   Last report for a track
     *         Legal value in [0..1]
     */
    public int getTRE() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 7, 7 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for CST
     *
     * @return CST :
     *     0   No extrapolation
     *     1   Predictable extrapolation due to sensor refresh period
     *     2   Predictable extrapolation in masked area
     *     3   Extrapoltion due to unpredictable absence of detection
     *         Legal value in [0..3]
     */
    public int getCST() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 6, 5 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for MAH
     *
     * @return MAH :
     *     0   Default
     *     1   Horizontal manoeuvre
     *         Legal value in [0..1]
     */
    public int getMAH() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 4, 4 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for TCC
     *
     * @return TCC :
     *     0   Tracking performed in 'Sensore Plane', i.e. neither slant range correction nor projection was applied.
     *     1   Slant range correction and a suitable projection technique are used to track in a 2D. referance plane, tangential to the earth model at the sensor Site co-ordinates.
     *         Legal value in [0..1]
     */
    public int getTCC() {
        return ( int )bit.getUnsigned( m_setter[0].m_asterix_data, 3, 3 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for STH
     *
     * @return STH :
     *     0   Measured position
     *     1   Smoothed position
     *         Legal value in [0..1]
     */
    public int getSTH() {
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
     * @brief getter for TOM
     *
     * @return TOM :
     *     0   Unknown type of movement
     *     1   Taking-off
     *     2   Landing
     *     3   Other type of movements
     *         Legal value in [0..3]
     */
    public int getTOM() {
        return ( int )bit.getUnsigned( m_setter[1].m_asterix_data, 8, 7 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for DOU
     *
     * @return DOU :
     *     0   No doubt
     *     1   Doubtful correlation (Undetermined reason)
     *     2   Doubtful correlation in clutter
     *     3   Loss of accuracy
     *     4   Loss of accuracy in clutter
     *     5   Unstable track
     *     6   Previously coasted
     *         Legal value in [0..7]
     */
    public int getDOU() {
        return ( int )bit.getUnsigned( m_setter[1].m_asterix_data, 6, 4 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for MRS
     *
     * @return MRS :
     *     0   Nerge or split indication undetermined
     *     1   Track merged by association to plot
     *     2   Track merged by no-association to plot
     *     3   Split track
     *         Legal value in [0..3]
     */
    public int getMRS() {
        return ( int )bit.getUnsigned( m_setter[1].m_asterix_data, 3, 2 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for FX2
     *
     * @return FX2 :
     *     0   End of Data Item
     *     1   Extension into second extent
     *         Legal value in [0..1]
     */
    public boolean isFX2Set() {
        return (bit.getUnsigned( m_setter[1].m_asterix_data, 1, 1 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for GHO
     *
     * @return GHO :
     *     0   Default
     *     1   Ghost track
     *         Legal value in [0..1]
     */
    public int getGHO() {
        return ( int )bit.getUnsigned( m_setter[2].m_asterix_data, 8, 8 );
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Spare bits set to zero
     *
     * @return Spare1 :Spare bits set to zero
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
     *     1   Extension into second extent
     *         Legal value in [0..1]
     */
    public boolean isFX3Set() {
        return (bit.getUnsigned( m_setter[2].m_asterix_data, 1, 1 ) != 0);
    }

}
