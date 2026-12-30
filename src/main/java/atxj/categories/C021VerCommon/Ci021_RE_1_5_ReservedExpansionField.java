
package atxj.categories.C021VerCommon;

import java.util.Arrays;
import java.util.List;
import java.util.Vector;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.common.Uap;
import atxj.common.DataItemAndUapIndex;

/**
 * @brief Class Ci021_RE_1_5_ReservedExpansionField 'Reserved Expansion Field'
 *  Reserved Expansion Field of ASTERIX Cat 021 (ADS-B Reports), Edition 1.5
 * Note:

 */

// TYPE: Compound

public class Ci021_RE_1_5_ReservedExpansionField implements UapBasedChild<Ci021_RE_1_5_ReservedExpansionField>, UapBasedParent {

    protected UapBasedParent m_parent = null;
    protected int m_frn = 0xff;

    protected Uap m_uap = new Uap(8);

    public final Ci021_RE_1_5SubfieldBPS BPS = new Ci021_RE_1_5SubfieldBPS();

    public final Ci021_RE_1_5SubfieldSelH SelH = new Ci021_RE_1_5SubfieldSelH();

    public final Ci021_RE_1_5SubfieldNAV NAV = new Ci021_RE_1_5SubfieldNAV();

    public final Ci021_RE_1_5SubfieldGAO GAO = new Ci021_RE_1_5SubfieldGAO();

    public final Ci021_RE_1_5SubfieldSGV SGV = new Ci021_RE_1_5SubfieldSGV();

    public final Ci021_RE_1_5SubfieldSTA STA = new Ci021_RE_1_5SubfieldSTA();

    public final Ci021_RE_1_5SubfieldTNH TNH = new Ci021_RE_1_5SubfieldTNH();

    public final Ci021_RE_1_5SubfieldMES MES = new Ci021_RE_1_5SubfieldMES();

    final Vector<DataItemAndUapIndex> dataItems = new Vector<>(List.of( new DataItemAndUapIndex(BPS, 0),new DataItemAndUapIndex(SelH, 1),
        new DataItemAndUapIndex(NAV, 2),new DataItemAndUapIndex(GAO, 3),new DataItemAndUapIndex(SGV, 4),new DataItemAndUapIndex(STA, 5),
        new DataItemAndUapIndex(TNH, 6),new DataItemAndUapIndex(MES, 7) ));

    //////////////////////////////////////////////////////////////////////////
    /**
     * @brief class constructor
     *
     */
    public Ci021_RE_1_5_ReservedExpansionField() {

        m_uap.setFixedLength(true);
        // Initialize the item to set the UAP
        BPS.setUAPFRN( this,0 );
        SelH.setUAPFRN( this,1 );
        NAV.setUAPFRN( this,2 );
        GAO.setUAPFRN( this,3 );
        SGV.setUAPFRN( this,4 );
        STA.setUAPFRN( this,5 );
        TNH.setUAPFRN( this,6 );
        MES.setUAPFRN( this,7 );
    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief copy constructor
     *
     */
    public Ci021_RE_1_5_ReservedExpansionField( final Ci021_RE_1_5_ReservedExpansionField other ) {

        // copy the setUAP
        m_uap.set(other.m_uap);

        setUAP();

        // Initialize the item to set the UAP
        for (DataItemAndUapIndex item : dataItems) {
            item.dataItem.setUAPFRN(this, item.uapIndex);
        }

        // copy the items
        for (int inx = 0; inx < dataItems.size(); inx++)
            dataItems.get(inx).dataItem.set(other.dataItems.get(inx).dataItem);

        // copy the items
// BPS.set(other.BPS);
// SelH.set(other.SelH);
// NAV.set(other.NAV);
// GAO.set(other.GAO);
// SGV.set(other.SGV);
// STA.set(other.STA);
// TNH.set(other.TNH);
// MES.set(other.MES);

    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief assignment
     *
     */
    public Ci021_RE_1_5_ReservedExpansionField set( final Ci021_RE_1_5_ReservedExpansionField other ) {

        if ( this == other )
            return this;

        // copy the setUAP
        m_uap.set(other.m_uap);

        setUAP();

        // copy the items
        for (int inx = 0; inx < dataItems.size(); inx++)
            dataItems.get(inx).dataItem.set(other.dataItems.get(inx).dataItem);

        // copy the items
// BPS.set(other.BPS);
// SelH.set(other.SelH);
// NAV.set(other.NAV);
// GAO.set(other.GAO);
// SGV.set(other.SGV);
// STA.set(other.STA);
// TNH.set(other.TNH);
// MES.set(other.MES);
// COPY_ITEM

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
    public int serialize( AtxjArrayOutputStream output_stream ) {

        if ( isEmpty() )
            return 0; // no data available

        int marked_position = output_stream.count();

        // Make room for the lenght octet (Explicit)
        output_stream.write(0);

        if ( m_uap.serialize(output_stream) < 0 ) {
            output_stream.rollback(marked_position);
            return -1;
        }

        // serialize all the remaining fields
        for (DataItemAndUapIndex item : dataItems) {
            if (item.dataItem.serialize(output_stream) < 0) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        // check the lenght octet (Explicit)
        if ( output_stream.count() - marked_position > 0xff ) {
            output_stream.rollback( marked_position );
            return -1;
        }
        output_stream.writeAt(marked_position, output_stream.count() - marked_position);

        return ( output_stream.count() - marked_position );
    }

    public boolean isUAPSetOrEmpty(int frn) {
        if (m_parent == null)
            return true;
        else
            return m_parent.isUAPSet(frn);
    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief read the class data from an input string
     *
     * @param input_stream:     string containing the input data
     *
     * @return
     *          >=0        : number of bytes red from the input stream
     *         -1 Overflow: reached the end of input string
     */
    public int unserialize( AtxjArrayInputStream input_stream ) {

        if (!isUAPSetOrEmpty(m_frn))
            return 0;

        int marked_position = input_stream.count();

        clear();

        // explicit field
        int length = input_stream.read();
        if (length < 0 || length > input_stream.available() + 1) {
            input_stream.rollback(marked_position);
            return -1;
        }

        if ( m_uap.unserialize(input_stream) < 0 ) {
            // no space left ==> rollback
            input_stream.rollback(marked_position);
            return -1;
        }

        // unserialize all the remaining fields
        for (DataItemAndUapIndex item : dataItems) {
            if (item.dataItem.unserialize(input_stream) < 0) {
                // no space left ==> rollback
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        // explicit check
        if ( length != ( input_stream.count() - marked_position ) ) {
            input_stream.rollback(marked_position);
            return -1;
        }

        // set the presence on the parent UAP
        setUAP();

        // return the number of consumed octets
        return ( input_stream.count() - marked_position );
    }

    //////////////////////////////////////////////////////////////////////////

    public void clear() {
        // clear all the field of the object
        for (DataItemAndUapIndex item : dataItems)
            item.dataItem.clear();

        m_uap.clear();

        if ( m_parent != null )
            m_parent.resetFRN( m_frn );
    }

    //////////////////////////////////////////////////////////////

    public boolean isEmpty() {
        return m_uap.isEmpty();
    }

    //////////////////////////////////////////////////////////////

    public int setUAP() {
        if ( m_parent != null ) {
            if (m_uap.isEmpty())
                m_parent.resetFRN( m_frn );
            else
                m_parent.setFRN( m_frn );
        }
        return 0;
    }

    //////////////////////////////////////////////////////////////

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

    //////////////////////////////////////////////////////////////
    @Override
    public void setFRN( int frn ) {
        if ( m_uap.isEmpty() && m_parent != null )
            m_parent.setFRN( m_frn );

        m_uap.setPosition( frn );
    }

    //////////////////////////////////////////////////////////////
    @Override
    public void resetFRN( int frn ) {
        m_uap.resetPosition( frn );

        if ( m_uap.isEmpty() && m_parent != null )
            m_parent.resetFRN( m_frn );
    }

    /**
     * @brief return the value of the bit frn in the UAP
     * @param frn Fied Reference Number
     * @return
     *         1: if the item corresponfing to the frn is set
     *         0: not set
     */
    @Override
    public boolean isUAPSet(int frn) {
        return (m_uap.getPosition( frn ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Barometric Pressure Setting
     *
     * @return BPS :Barometric Pressure Setting
     *         Legal value in [0..1]
     */
    public boolean isBPSSet() {
        return (m_uap.getPosition( 0 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Selected Heading
     *
     * @return SelH :Selected Heading
     *         Legal value in [0..1]
     */
    public boolean isSelHSet() {
        return (m_uap.getPosition( 1 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Navigation Mode
     *
     * @return NAV :Navigation Mode
     *         Legal value in [0..1]
     */
    public boolean isNAVSet() {
        return (m_uap.getPosition( 2 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for GPS Antenna Offset
     *
     * @return GAO :GPS Antenna Offset
     *         Legal value in [0..1]
     */
    public boolean isGAOSet() {
        return (m_uap.getPosition( 3 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Surface Ground Vector
     *
     * @return SGV :Surface Ground Vector
     *         Legal value in [0..1]
     */
    public boolean isSGVSet() {
        return (m_uap.getPosition( 4 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Aircraft Status Information
     *
     * @return STA :Aircraft Status Information
     *         Legal value in [0..1]
     */
    public boolean isSTASet() {
        return (m_uap.getPosition( 5 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for True North Heading
     *
     * @return TNH :True North Heading
     *         Legal value in [0..1]
     */
    public boolean isTNHSet() {
        return (m_uap.getPosition( 6 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Military Extended Squitters
     *
     * @return MES :Military Extended Squitters
     *         Legal value in [0..1]
     */
    public boolean isMESSet() {
        return (m_uap.getPosition( 7 ) != 0);
    }

}
