
package atxj.categories.C021Ver2_1;

// TYPE: Compound

import java.util.Vector;
import atxj.common.CompoundDataItem;
import atxj.common.DataItemAndUapIndex;
import atxj.common.Uap;
import java.util.List;

/**
 * @brief Class Ci021_295_DataAges 'Data Ages'
 *  Ages of the data provided.
 * Note:
1. In all the subfields, the age is the time delay since the latest update received from the target. 2. In all the subfields, the maximum value indicates "maximum value or above".
 */

public class Ci021_295_DataAges extends CompoundDataItem<Ci021_295_DataAges> {

    static final public int UAP_BITS = 32;
    static final public boolean EXPLICIT = false;

    public final Ci021_295SubfieldAOS AOS = new Ci021_295SubfieldAOS();

    public final Ci021_295SubfieldTRD TRD = new Ci021_295SubfieldTRD();

    public final Ci021_295SubfieldM3A M3A = new Ci021_295SubfieldM3A();

    public final Ci021_295SubfieldQI QI = new Ci021_295SubfieldQI();

    public final Ci021_295SubfieldTI TI = new Ci021_295SubfieldTI();

    public final Ci021_295SubfieldMAM MAM = new Ci021_295SubfieldMAM();

    public final Ci021_295SubfieldGH GH = new Ci021_295SubfieldGH();

    public final Ci021_295SubfieldFL FL = new Ci021_295SubfieldFL();

    public final Ci021_295SubfieldISA ISA = new Ci021_295SubfieldISA();

    public final Ci021_295SubfieldFSA FSA = new Ci021_295SubfieldFSA();

    public final Ci021_295SubfieldAS AS = new Ci021_295SubfieldAS();

    public final Ci021_295SubfieldTAS TAS = new Ci021_295SubfieldTAS();

    public final Ci021_295SubfieldMH MH = new Ci021_295SubfieldMH();

    public final Ci021_295SubfieldBVR BVR = new Ci021_295SubfieldBVR();

    public final Ci021_295SubfieldGVR GVR = new Ci021_295SubfieldGVR();

    public final Ci021_295SubfieldGV GV = new Ci021_295SubfieldGV();

    public final Ci021_295SubfieldTAR TAR = new Ci021_295SubfieldTAR();

    public final Ci021_295SubfieldTID TID = new Ci021_295SubfieldTID();

    public final Ci021_295SubfieldTS TS = new Ci021_295SubfieldTS();

    public final Ci021_295SubfieldMET MET = new Ci021_295SubfieldMET();

    public final Ci021_295SubfieldROA ROA = new Ci021_295SubfieldROA();

    public final Ci021_295SubfieldARA ARA = new Ci021_295SubfieldARA();

    public final Ci021_295SubfieldSCC SCC = new Ci021_295SubfieldSCC();

    //////////////////////////////////////////////////////////////////////////
    /**
     * @brief class constructor
     *
     */
    public Ci021_295_DataAges() {

        super(EXPLICIT);
        m_uap = new Uap(UAP_BITS);
        dataItems = new Vector<>(List.of( new DataItemAndUapIndex(AOS, 0),new DataItemAndUapIndex(TRD, 1),new DataItemAndUapIndex(M3A, 2),
                                          new DataItemAndUapIndex(QI, 3),new DataItemAndUapIndex(TI, 4),new DataItemAndUapIndex(MAM, 5),new DataItemAndUapIndex(GH, 6),
                                          new DataItemAndUapIndex(FL, 8),new DataItemAndUapIndex(ISA, 9),new DataItemAndUapIndex(FSA, 10),new DataItemAndUapIndex(AS, 11),
                                          new DataItemAndUapIndex(TAS, 12),new DataItemAndUapIndex(MH, 13),new DataItemAndUapIndex(BVR, 14),new DataItemAndUapIndex(GVR, 16),
                                          new DataItemAndUapIndex(GV, 17),new DataItemAndUapIndex(TAR, 18),new DataItemAndUapIndex(TID, 19),new DataItemAndUapIndex(TS, 20),
                                          new DataItemAndUapIndex(MET, 21),new DataItemAndUapIndex(ROA, 22),new DataItemAndUapIndex(ARA, 24),new DataItemAndUapIndex(SCC, 25) ));
        for (DataItemAndUapIndex item : dataItems) {
            item.dataItem.setUAPFRN(this, item.uapIndex);
        }
    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief copy constructor
     *
     */
    public Ci021_295_DataAges( final Ci021_295_DataAges other ) {

        super(EXPLICIT);
        m_uap = new Uap(UAP_BITS);
        dataItems = new Vector<>(List.of( new DataItemAndUapIndex(AOS, 0),new DataItemAndUapIndex(TRD, 1),new DataItemAndUapIndex(M3A, 2),
                                          new DataItemAndUapIndex(QI, 3),new DataItemAndUapIndex(TI, 4),new DataItemAndUapIndex(MAM, 5),new DataItemAndUapIndex(GH, 6),
                                          new DataItemAndUapIndex(FL, 8),new DataItemAndUapIndex(ISA, 9),new DataItemAndUapIndex(FSA, 10),new DataItemAndUapIndex(AS, 11),
                                          new DataItemAndUapIndex(TAS, 12),new DataItemAndUapIndex(MH, 13),new DataItemAndUapIndex(BVR, 14),new DataItemAndUapIndex(GVR, 16),
                                          new DataItemAndUapIndex(GV, 17),new DataItemAndUapIndex(TAR, 18),new DataItemAndUapIndex(TID, 19),new DataItemAndUapIndex(TS, 20),
                                          new DataItemAndUapIndex(MET, 21),new DataItemAndUapIndex(ROA, 22),new DataItemAndUapIndex(ARA, 24),new DataItemAndUapIndex(SCC, 25) ));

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
// AOS.set(other.AOS);
// TRD.set(other.TRD);
// M3A.set(other.M3A);
// QI.set(other.QI);
// TI.set(other.TI);
// MAM.set(other.MAM);
// GH.set(other.GH);
// FL.set(other.FL);
// ISA.set(other.ISA);
// FSA.set(other.FSA);
// AS.set(other.AS);
// TAS.set(other.TAS);
// MH.set(other.MH);
// BVR.set(other.BVR);
// GVR.set(other.GVR);
// GV.set(other.GV);
// TAR.set(other.TAR);
// TID.set(other.TID);
// TS.set(other.TS);
// MET.set(other.MET);
// ROA.set(other.ROA);
// ARA.set(other.ARA);
// SCC.set(other.SCC);

    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief assignment
     *
     */
    public Ci021_295_DataAges set( final Ci021_295_DataAges other ) {

        if ( this == other )
            return this;

        // copy the setUAP
        m_uap.set(other.m_uap);

        setUAP();

        // copy the items
        for (int inx = 0; inx < dataItems.size(); inx++)
            dataItems.get(inx).dataItem.set(other.dataItems.get(inx).dataItem);

        // copy the items
// AOS.set(other.AOS);
// TRD.set(other.TRD);
// M3A.set(other.M3A);
// QI.set(other.QI);
// TI.set(other.TI);
// MAM.set(other.MAM);
// GH.set(other.GH);
// FL.set(other.FL);
// ISA.set(other.ISA);
// FSA.set(other.FSA);
// AS.set(other.AS);
// TAS.set(other.TAS);
// MH.set(other.MH);
// BVR.set(other.BVR);
// GVR.set(other.GVR);
// GV.set(other.GV);
// TAR.set(other.TAR);
// TID.set(other.TID);
// TS.set(other.TS);
// MET.set(other.MET);
// ROA.set(other.ROA);
// ARA.set(other.ARA);
// SCC.set(other.SCC);
// COPY_ITEM

        return this;

    }

    //////////////////////////////////////////////////////////////

    public static boolean mandatory() {
        return false;
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Aircraft Operational Status Age
     *
     * @return AOS :Aircraft Operational Status Age
     *         Legal value in [0..1]
     */
    public boolean isAOSSet() {
        return (m_uap.getPosition( 0 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Target Report Descriptor Age
     *
     * @return TRD :Target Report Descriptor Age
     *         Legal value in [0..1]
     */
    public boolean isTRDSet() {
        return (m_uap.getPosition( 1 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Mode 3/A Code Age
     *
     * @return M3A :Mode 3/A Code Age
     *         Legal value in [0..1]
     */
    public boolean isM3ASet() {
        return (m_uap.getPosition( 2 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Quality Indicators Age
     *
     * @return QI :Quality Indicators Age
     *         Legal value in [0..1]
     */
    public boolean isQISet() {
        return (m_uap.getPosition( 3 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Trajectory Intent Age
     *
     * @return TI :Trajectory Intent Age
     *         Legal value in [0..1]
     */
    public boolean isTISet() {
        return (m_uap.getPosition( 4 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Message Amplitude Age
     *
     * @return MAM :Message Amplitude Age
     *         Legal value in [0..1]
     */
    public boolean isMAMSet() {
        return (m_uap.getPosition( 5 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Geometric Height Age
     *
     * @return GH :Geometric Height Age
     *         Legal value in [0..1]
     */
    public boolean isGHSet() {
        return (m_uap.getPosition( 6 ) != 0);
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

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Flight Level Age
     *
     * @return FL :Flight Level Age
     *         Legal value in [0..1]
     */
    public boolean isFLSet() {
        return (m_uap.getPosition( 8 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Intermediate State Selected Altitude Age
     *
     * @return ISA :Intermediate State Selected Altitude Age
     *         Legal value in [0..1]
     */
    public boolean isISASet() {
        return (m_uap.getPosition( 9 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Final State Selected Altitude Age
     *
     * @return FSA :Final State Selected Altitude Age
     *         Legal value in [0..1]
     */
    public boolean isFSASet() {
        return (m_uap.getPosition( 10 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Air Speed Age
     *
     * @return AS :Air Speed Age
     *         Legal value in [0..1]
     */
    public boolean isASSet() {
        return (m_uap.getPosition( 11 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for True Air Speed Age
     *
     * @return TAS :True Air Speed Age
     *         Legal value in [0..1]
     */
    public boolean isTASSet() {
        return (m_uap.getPosition( 12 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Magnetic Heading Age
     *
     * @return MH :Magnetic Heading Age
     *         Legal value in [0..1]
     */
    public boolean isMHSet() {
        return (m_uap.getPosition( 13 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Barometric Vertical Rate Age
     *
     * @return BVR :Barometric Vertical Rate Age
     *         Legal value in [0..1]
     */
    public boolean isBVRSet() {
        return (m_uap.getPosition( 14 ) != 0);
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
        return (m_uap.getPosition( 15 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Geometric Vertical Rate Age
     *
     * @return GVR :Geometric Vertical Rate Age
     *         Legal value in [0..1]
     */
    public boolean isGVRSet() {
        return (m_uap.getPosition( 16 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Ground Vector Age
     *
     * @return GV :Ground Vector Age
     *         Legal value in [0..1]
     */
    public boolean isGVSet() {
        return (m_uap.getPosition( 17 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Track Angle Rate Age
     *
     * @return TAR :Track Angle Rate Age
     *         Legal value in [0..1]
     */
    public boolean isTARSet() {
        return (m_uap.getPosition( 18 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Target Identification Age
     *
     * @return TID :Target Identification Age
     *         Legal value in [0..1]
     */
    public boolean isTIDSet() {
        return (m_uap.getPosition( 19 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Target Status Age
     *
     * @return TS :Target Status Age
     *         Legal value in [0..1]
     */
    public boolean isTSSet() {
        return (m_uap.getPosition( 20 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Met Information Age
     *
     * @return MET :Met Information Age
     *         Legal value in [0..1]
     */
    public boolean isMETSet() {
        return (m_uap.getPosition( 21 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Roll Angle Age
     *
     * @return ROA :Roll Angle Age
     *         Legal value in [0..1]
     */
    public boolean isROASet() {
        return (m_uap.getPosition( 22 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Extension indicator
     *
     * @return FX3 :Extension indicator
     *     0   no extension
     *     1   extension
     *         Legal value in [0..1]
     */
    public boolean isFX3Set() {
        return (m_uap.getPosition( 23 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for ACAS Resolution Advisory Age
     *
     * @return ARA :ACAS Resolution Advisory Age
     *         Legal value in [0..1]
     */
    public boolean isARASet() {
        return (m_uap.getPosition( 24 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Surface Capabilities and Characteristics Age
     *
     * @return SCC :Surface Capabilities and Characteristics Age
     *         Legal value in [0..1]
     */
    public boolean isSCCSet() {
        return (m_uap.getPosition( 25 ) != 0);
    }

//////////////////////////////////////////////////////////////

    /**
     * @brief getter for Extension indicator
     *
     * @return FX4 :Extension indicator
     *     0   no extension
     *     1   extension
     *         Legal value in [0..1]
     */
    public boolean isFX4Set() {
        return (m_uap.getPosition( 31 ) != 0);
    }

}
