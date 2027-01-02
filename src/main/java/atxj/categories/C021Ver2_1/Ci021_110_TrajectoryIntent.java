
package atxj.categories.C021Ver2_1;

// TYPE: Compound

import java.util.Vector;
import atxj.common.CompoundDataItem;
import atxj.common.DataItemAndUapIndex;
import atxj.common.Uap;
import java.util.List;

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

public class Ci021_110_TrajectoryIntent extends CompoundDataItem<Ci021_110_TrajectoryIntent> {

    static final public int UAP_BITS = 8;
    static final public boolean EXPLICIT = false;

    public final Ci021_110SubfieldTIS TIS = new Ci021_110SubfieldTIS();

    public final Ci021_110SubfieldTID TID = new Ci021_110SubfieldTID();

    //////////////////////////////////////////////////////////////////////////
    /**
     * @brief class constructor
     *
     */
    public Ci021_110_TrajectoryIntent() {

        super(EXPLICIT);
        m_uap = new Uap(UAP_BITS);
        dataItems = new Vector<>(List.of( new DataItemAndUapIndex(TIS, 0),new DataItemAndUapIndex(TID, 1) ));
        for (DataItemAndUapIndex item : dataItems) {
            item.dataItem.setUAPFRN(this, item.uapIndex);
        }
    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief copy constructor
     *
     */
    public Ci021_110_TrajectoryIntent( final Ci021_110_TrajectoryIntent other ) {

        super(EXPLICIT);
        m_uap = new Uap(UAP_BITS);
        dataItems = new Vector<>(List.of( new DataItemAndUapIndex(TIS, 0),new DataItemAndUapIndex(TID, 1) ));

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

    //////////////////////////////////////////////////////////////

    public static boolean mandatory() {
        return false;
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
