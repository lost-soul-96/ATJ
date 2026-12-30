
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

public class Ci021_RE_1_5SubfieldMES implements UapBasedChild<Ci021_RE_1_5SubfieldMES>, UapBasedParent {

    protected UapBasedParent m_parent = null;
    protected int m_frn = 0xff;

    protected Uap m_uap = new Uap(8);

    public final Ci021_RE_1_5SubfieldSUM SUM = new Ci021_RE_1_5SubfieldSUM();

    public final Ci021_RE_1_5SubfieldPNO PNO = new Ci021_RE_1_5SubfieldPNO();

    public final Ci021_RE_1_5SubfieldEM1 EM1 = new Ci021_RE_1_5SubfieldEM1();

    public final Ci021_RE_1_5SubfieldXP XP = new Ci021_RE_1_5SubfieldXP();

    public final Ci021_RE_1_5SubfieldFOM FOM = new Ci021_RE_1_5SubfieldFOM();

    public final Ci021_RE_1_5SubfieldM2 M2 = new Ci021_RE_1_5SubfieldM2();

    final Vector<DataItemAndUapIndex> dataItems = new Vector<>(List.of( new DataItemAndUapIndex(SUM, 0),new DataItemAndUapIndex(PNO, 1),
        new DataItemAndUapIndex(EM1, 2),new DataItemAndUapIndex(XP, 3),new DataItemAndUapIndex(FOM, 4),new DataItemAndUapIndex(M2, 5) ));

    //////////////////////////////////////////////////////////////////////////
    /**
     * @brief class constructor
     *
     */
    public Ci021_RE_1_5SubfieldMES() {

        // Initialize the item to set the UAP
        SUM.setUAPFRN( this,0 );
        PNO.setUAPFRN( this,1 );
        EM1.setUAPFRN( this,2 );
        XP.setUAPFRN( this,3 );
        FOM.setUAPFRN( this,4 );
        M2.setUAPFRN( this,5 );
        // 7 --> Fx
    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief copy constructor
     *
     */
    public Ci021_RE_1_5SubfieldMES( final Ci021_RE_1_5SubfieldMES other ) {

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
// SUM.set(other.SUM);
// PNO.set(other.PNO);
// EM1.set(other.EM1);
// XP.set(other.XP);
// FOM.set(other.FOM);
// M2.set(other.M2);

    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief assignment
     *
     */
    public Ci021_RE_1_5SubfieldMES set( final Ci021_RE_1_5SubfieldMES other ) {

        if ( this == other )
            return this;

        // copy the setUAP
        m_uap.set(other.m_uap);

        setUAP();

        // copy the items
        for (int inx = 0; inx < dataItems.size(); inx++)
            dataItems.get(inx).dataItem.set(other.dataItems.get(inx).dataItem);

        // copy the items
// SUM.set(other.SUM);
// PNO.set(other.PNO);
// EM1.set(other.EM1);
// XP.set(other.XP);
// FOM.set(other.FOM);
// M2.set(other.M2);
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
     * @brief getter for Mode 5 Summary
     *
     * @return SUM :Mode 5 Summary
     *         Legal value in [0..1]
     */
    public boolean isSUMSet() {
        return (m_uap.getPosition( 0 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Mode 5 PIN/National Origin
     *
     * @return PNO :Mode 5 PIN/National Origin
     *         Legal value in [0..1]
     */
    public boolean isPNOSet() {
        return (m_uap.getPosition( 1 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Extended Mode 1 Code in Octal Representation
     *
     * @return EM1 :Extended Mode 1 Code in Octal Representation
     *         Legal value in [0..1]
     */
    public boolean isEM1Set() {
        return (m_uap.getPosition( 2 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for X Pulse Presence
     *
     * @return XP :X Pulse Presence
     *         Legal value in [0..1]
     */
    public boolean isXPSet() {
        return (m_uap.getPosition( 3 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Figure of Merit
     *
     * @return FOM :Figure of Merit
     *         Legal value in [0..1]
     */
    public boolean isFOMSet() {
        return (m_uap.getPosition( 4 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Mode 2 Code in Octal Representation
     *
     * @return M2 :Mode 2 Code in Octal Representation
     *         Legal value in [0..1]
     */
    public boolean isM2Set() {
        return (m_uap.getPosition( 5 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Extension indicator
     *
     * @return FX1 :Extension indicator
     *     0   no extension
     *     1   extension
     *         Legal value in [0..1]
     */
    public boolean isFX1Set() {
        return (m_uap.getPosition( 7 ) != 0);
    }

}
