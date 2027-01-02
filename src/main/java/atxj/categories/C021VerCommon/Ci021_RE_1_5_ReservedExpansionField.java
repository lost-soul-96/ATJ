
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

public class Ci021_RE_1_5_ReservedExpansionField extends CompoundDataItem<Ci021_RE_1_5_ReservedExpansionField> {

    static final public int UAP_BITS = 8;
    static final public boolean EXPLICIT = true;

    public final Ci021_RE_1_5SubfieldBPS BPS = new Ci021_RE_1_5SubfieldBPS();

    public final Ci021_RE_1_5SubfieldSelH SelH = new Ci021_RE_1_5SubfieldSelH();

    public final Ci021_RE_1_5SubfieldNAV NAV = new Ci021_RE_1_5SubfieldNAV();

    public final Ci021_RE_1_5SubfieldGAO GAO = new Ci021_RE_1_5SubfieldGAO();

    public final Ci021_RE_1_5SubfieldSGV SGV = new Ci021_RE_1_5SubfieldSGV();

    public final Ci021_RE_1_5SubfieldSTA STA = new Ci021_RE_1_5SubfieldSTA();

    public final Ci021_RE_1_5SubfieldTNH TNH = new Ci021_RE_1_5SubfieldTNH();

    public final Ci021_RE_1_5SubfieldMES MES = new Ci021_RE_1_5SubfieldMES();

    //////////////////////////////////////////////////////////////////////////
    /**
     * @brief class constructor
     *
     */
    public Ci021_RE_1_5_ReservedExpansionField() {

        super(EXPLICIT);
        m_uap = new Uap(UAP_BITS);
        m_uap.setFixedLength(true);
        dataItems = new Vector<>(List.of( new DataItemAndUapIndex(BPS, 0),new DataItemAndUapIndex(SelH, 1),new DataItemAndUapIndex(NAV, 2),
                                          new DataItemAndUapIndex(GAO, 3),new DataItemAndUapIndex(SGV, 4),new DataItemAndUapIndex(STA, 5),new DataItemAndUapIndex(TNH, 6),
                                          new DataItemAndUapIndex(MES, 7) ));
        for (DataItemAndUapIndex item : dataItems) {
            item.dataItem.setUAPFRN(this, item.uapIndex);
        }
    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief copy constructor
     *
     */
    public Ci021_RE_1_5_ReservedExpansionField( final Ci021_RE_1_5_ReservedExpansionField other ) {

        super(EXPLICIT);
        m_uap = new Uap(UAP_BITS);
        m_uap.setFixedLength(true);
        dataItems = new Vector<>(List.of( new DataItemAndUapIndex(BPS, 0),new DataItemAndUapIndex(SelH, 1),new DataItemAndUapIndex(NAV, 2),
                                          new DataItemAndUapIndex(GAO, 3),new DataItemAndUapIndex(SGV, 4),new DataItemAndUapIndex(STA, 5),new DataItemAndUapIndex(TNH, 6),
                                          new DataItemAndUapIndex(MES, 7) ));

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

    //////////////////////////////////////////////////////////////

    public static boolean mandatory() {
        return false;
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
