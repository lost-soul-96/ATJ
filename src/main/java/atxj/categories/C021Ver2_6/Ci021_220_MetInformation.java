
package atxj.categories.C021Ver2_6;

// TYPE: Compound

import java.util.Vector;
import atxj.common.CompoundDataItem;
import atxj.common.DataItemAndUapIndex;
import atxj.common.Uap;
import java.util.List;

/**
 * @brief Class Ci021_220_MetInformation 'Met Information'
 *  Meteorological information.
 * Note:

 */

public class Ci021_220_MetInformation extends CompoundDataItem<Ci021_220_MetInformation> {

    static final public int UAP_BITS = 8;
    static final public boolean EXPLICIT = false;

    public final Ci021_220SubfieldWS WS = new Ci021_220SubfieldWS();

    public final Ci021_220SubfieldWD WD = new Ci021_220SubfieldWD();

    public final Ci021_220SubfieldTMP TMP = new Ci021_220SubfieldTMP();

    public final Ci021_220SubfieldTRB TRB = new Ci021_220SubfieldTRB();

    //////////////////////////////////////////////////////////////////////////
    /**
     * @brief class constructor
     *
     */
    public Ci021_220_MetInformation() {

        super(EXPLICIT);
        m_uap = new Uap(UAP_BITS);
        dataItems = new Vector<>(List.of( new DataItemAndUapIndex(WS, 0),new DataItemAndUapIndex(WD, 1),new DataItemAndUapIndex(TMP, 2),
                                          new DataItemAndUapIndex(TRB, 3) ));
        for (DataItemAndUapIndex item : dataItems) {
            item.dataItem.setUAPFRN(this, item.uapIndex);
        }
    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief copy constructor
     *
     */
    public Ci021_220_MetInformation( final Ci021_220_MetInformation other ) {

        super(EXPLICIT);
        m_uap = new Uap(UAP_BITS);
        dataItems = new Vector<>(List.of( new DataItemAndUapIndex(WS, 0),new DataItemAndUapIndex(WD, 1),new DataItemAndUapIndex(TMP, 2),
                                          new DataItemAndUapIndex(TRB, 3) ));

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
// WS.set(other.WS);
// WD.set(other.WD);
// TMP.set(other.TMP);
// TRB.set(other.TRB);

    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief assignment
     *
     */
    public Ci021_220_MetInformation set( final Ci021_220_MetInformation other ) {

        if ( this == other )
            return this;

        // copy the setUAP
        m_uap.set(other.m_uap);

        setUAP();

        // copy the items
        for (int inx = 0; inx < dataItems.size(); inx++)
            dataItems.get(inx).dataItem.set(other.dataItems.get(inx).dataItem);

        // copy the items
// WS.set(other.WS);
// WD.set(other.WD);
// TMP.set(other.TMP);
// TRB.set(other.TRB);
// COPY_ITEM

        return this;

    }

    //////////////////////////////////////////////////////////////

    public static boolean mandatory() {
        return false;
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Wind Speed
     *
     * @return WS :Wind Speed
     *         Legal value in [0..1]
     */
    public boolean isWSSet() {
        return (m_uap.getPosition( 0 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Wind Direction
     *
     * @return WD :Wind Direction
     *         Legal value in [0..1]
     */
    public boolean isWDSet() {
        return (m_uap.getPosition( 1 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Temperature
     *
     * @return TMP :Temperature
     *         Legal value in [0..1]
     */
    public boolean isTMPSet() {
        return (m_uap.getPosition( 2 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Turbulence
     *
     * @return TRB :Turbulence
     *         Legal value in [0..1]
     */
    public boolean isTRBSet() {
        return (m_uap.getPosition( 3 ) != 0);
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
