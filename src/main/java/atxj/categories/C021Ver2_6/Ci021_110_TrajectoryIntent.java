
package atxj.categories.C021Ver2_6;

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

// TYPE: Compound

public class Ci021_110_TrajectoryIntent implements UapBasedChild<Ci021_110_TrajectoryIntent>, UapBasedParent {

    protected UapBasedParent m_parent = null;
    protected int m_frn = 0xff;

    protected Uap m_uap = new Uap(8);

    public final Ci021_110SubfieldTIS TIS = new Ci021_110SubfieldTIS();

    public final Ci021_110SubfieldTID TID = new Ci021_110SubfieldTID();

    final Vector<DataItemAndUapIndex> dataItems = new Vector<>(List.of( new DataItemAndUapIndex(TIS, 0),new DataItemAndUapIndex(TID, 1) ));

    //////////////////////////////////////////////////////////////////////////
    /**
     * @brief class constructor
     *
     */
    public Ci021_110_TrajectoryIntent() {

        // Initialize the item to set the UAP
        TIS.setUAPFRN( this,0 );
        TID.setUAPFRN( this,1 );
        // 7 --> Fx
    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief copy constructor
     *
     */
    public Ci021_110_TrajectoryIntent( final Ci021_110_TrajectoryIntent other ) {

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
// TIS.set(other.TIS);
// TID.set(other.TID);

    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief assignment
     *
     */
    public Ci021_110_TrajectoryIntent set( final Ci021_110_TrajectoryIntent other ) {

        if ( this == other )
            return this;

        // copy the setUAP
        m_uap.set(other.m_uap);

        setUAP();

        // copy the items
        for (int inx = 0; inx < dataItems.size(); inx++)
            dataItems.get(inx).dataItem.set(other.dataItems.get(inx).dataItem);

        // copy the items
// TIS.set(other.TIS);
// TID.set(other.TID);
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
     * @brief getter for Trajectory Intent Status
     *
     * @return TIS :Trajectory Intent Status
     *         Legal value in [0..1]
     */
    public boolean isTISSet() {
        return (m_uap.getPosition( 0 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Trajectory Intent Data
     *
     * @return TID :Trajectory Intent Data
     *         Legal value in [0..1]
     */
    public boolean isTIDSet() {
        return (m_uap.getPosition( 1 ) != 0);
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
        return (m_uap.getPosition( 7 ) != 0);
    }

}
