
package atxj.categories.C021VerCommon;

// TYPE: Compound

import java.util.Vector;
import atxj.common.CompoundDataItem;
import atxj.common.DataItemAndUapIndex;
import atxj.common.Uap;
import java.util.List;

/**
 * @brief Class Ci021_RE_1_5_ReservedExpansionField 'Reserved Expansion Field'
 *  Reserved Expansion Field of ASTERIX Cat 021 (ADS-B Reports), Edition 1.5
 * Note:

 */

public class Ci021_RE_1_5SubfieldMES extends CompoundDataItem<Ci021_RE_1_5SubfieldMES> {

    static final public int UAP_BITS = 8;
    static final public boolean EXPLICIT = false;

    public final Ci021_RE_1_5SubfieldSUM SUM = new Ci021_RE_1_5SubfieldSUM();

    public final Ci021_RE_1_5SubfieldPNO PNO = new Ci021_RE_1_5SubfieldPNO();

    public final Ci021_RE_1_5SubfieldEM1 EM1 = new Ci021_RE_1_5SubfieldEM1();

    public final Ci021_RE_1_5SubfieldXP XP = new Ci021_RE_1_5SubfieldXP();

    public final Ci021_RE_1_5SubfieldFOM FOM = new Ci021_RE_1_5SubfieldFOM();

    public final Ci021_RE_1_5SubfieldM2 M2 = new Ci021_RE_1_5SubfieldM2();

    //////////////////////////////////////////////////////////////////////////
    /**
     * @brief class constructor
     *
     */
    public Ci021_RE_1_5SubfieldMES() {

        super(EXPLICIT);
        m_uap = new Uap(UAP_BITS);
        dataItems = new Vector<>(List.of( new DataItemAndUapIndex(SUM, 0),new DataItemAndUapIndex(PNO, 1),new DataItemAndUapIndex(EM1, 2),
                                          new DataItemAndUapIndex(XP, 3),new DataItemAndUapIndex(FOM, 4),new DataItemAndUapIndex(M2, 5) ));
        for (DataItemAndUapIndex item : dataItems) {
            item.dataItem.setUAPFRN(this, item.uapIndex);
        }
    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief copy constructor
     *
     */
    public Ci021_RE_1_5SubfieldMES( final Ci021_RE_1_5SubfieldMES other ) {

        super(EXPLICIT);
        m_uap = new Uap(UAP_BITS);
        dataItems = new Vector<>(List.of( new DataItemAndUapIndex(SUM, 0),new DataItemAndUapIndex(PNO, 1),new DataItemAndUapIndex(EM1, 2),
                                          new DataItemAndUapIndex(XP, 3),new DataItemAndUapIndex(FOM, 4),new DataItemAndUapIndex(M2, 5) ));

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

    //////////////////////////////////////////////////////////////

    public static boolean mandatory() {
        return false;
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
