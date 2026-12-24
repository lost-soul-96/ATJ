
package atxj.categories.C021Ver2_6;

import java.util.ArrayList;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.common.Uap;

/**
 * @brief Class Ci021_295_DataAges 'Data Ages'
 *  Ages of the data provided.
 * Note:
1. In all the subfields, the maximum value indicates 'maximum value or above'.
 */

// TYPE: Compound

public class Ci021_295_DataAges implements UapBasedChild, UapBasedParent {

    protected UapBasedParent m_parent = null;
    protected int m_frn = 0xff;

    protected Uap m_uap = new Uap(32);

    public final Ci021_295SubfieldAOS AOS = new Ci021_295SubfieldAOS();

    public final Ci021_295SubfieldTRD TRD = new Ci021_295SubfieldTRD();

    public final Ci021_295SubfieldM3A M3A = new Ci021_295SubfieldM3A();

    public final Ci021_295SubfieldQI QI = new Ci021_295SubfieldQI();

    public final Ci021_295SubfieldTI TI = new Ci021_295SubfieldTI();

    public final Ci021_295SubfieldMAM MAM = new Ci021_295SubfieldMAM();

    public final Ci021_295SubfieldGH GH = new Ci021_295SubfieldGH();

    public final Ci021_295SubfieldFL FL = new Ci021_295SubfieldFL();

    public final Ci021_295SubfieldSAL SAL = new Ci021_295SubfieldSAL();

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

        // Initialize the item to set the UAP
        AOS.setUAPFRN( this,0 );
        TRD.setUAPFRN( this,1 );
        M3A.setUAPFRN( this,2 );
        QI.setUAPFRN( this,3 );
        TI.setUAPFRN( this,4 );
        MAM.setUAPFRN( this,5 );
        GH.setUAPFRN( this,6 );
        // 7 --> Fx
        FL.setUAPFRN( this,8 );
        SAL.setUAPFRN( this,9 );
        FSA.setUAPFRN( this,10 );
        AS.setUAPFRN( this,11 );
        TAS.setUAPFRN( this,12 );
        MH.setUAPFRN( this,13 );
        BVR.setUAPFRN( this,14 );
        // 15 --> Fx
        GVR.setUAPFRN( this,16 );
        GV.setUAPFRN( this,17 );
        TAR.setUAPFRN( this,18 );
        TID.setUAPFRN( this,19 );
        TS.setUAPFRN( this,20 );
        MET.setUAPFRN( this,21 );
        ROA.setUAPFRN( this,22 );
        // 23 --> Fx
        ARA.setUAPFRN( this,24 );
        SCC.setUAPFRN( this,25 );
        // 31 --> Fx
    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief copy constructor
     *
     */
    public Ci021_295_DataAges( final Ci021_295_DataAges other ) {

        // copy the setUAP
        m_uap.set(other.m_uap);

        setUAP();

        // Initialize the item to set the UAP
        AOS.setUAPFRN( this,0 );
        TRD.setUAPFRN( this,1 );
        M3A.setUAPFRN( this,2 );
        QI.setUAPFRN( this,3 );
        TI.setUAPFRN( this,4 );
        MAM.setUAPFRN( this,5 );
        GH.setUAPFRN( this,6 );
        // 7 --> Fx
        FL.setUAPFRN( this,8 );
        SAL.setUAPFRN( this,9 );
        FSA.setUAPFRN( this,10 );
        AS.setUAPFRN( this,11 );
        TAS.setUAPFRN( this,12 );
        MH.setUAPFRN( this,13 );
        BVR.setUAPFRN( this,14 );
        // 15 --> Fx
        GVR.setUAPFRN( this,16 );
        GV.setUAPFRN( this,17 );
        TAR.setUAPFRN( this,18 );
        TID.setUAPFRN( this,19 );
        TS.setUAPFRN( this,20 );
        MET.setUAPFRN( this,21 );
        ROA.setUAPFRN( this,22 );
        // 23 --> Fx
        ARA.setUAPFRN( this,24 );
        SCC.setUAPFRN( this,25 );
        // 31 --> Fx

        // copy the items
        AOS.set(other.AOS);
        TRD.set(other.TRD);
        M3A.set(other.M3A);
        QI.set(other.QI);
        TI.set(other.TI);
        MAM.set(other.MAM);
        GH.set(other.GH);
        FL.set(other.FL);
        SAL.set(other.SAL);
        FSA.set(other.FSA);
        AS.set(other.AS);
        TAS.set(other.TAS);
        MH.set(other.MH);
        BVR.set(other.BVR);
        GVR.set(other.GVR);
        GV.set(other.GV);
        TAR.set(other.TAR);
        TID.set(other.TID);
        TS.set(other.TS);
        MET.set(other.MET);
        ROA.set(other.ROA);
        ARA.set(other.ARA);
        SCC.set(other.SCC);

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
        AOS.set(other.AOS);
        TRD.set(other.TRD);
        M3A.set(other.M3A);
        QI.set(other.QI);
        TI.set(other.TI);
        MAM.set(other.MAM);
        GH.set(other.GH);
        FL.set(other.FL);
        SAL.set(other.SAL);
        FSA.set(other.FSA);
        AS.set(other.AS);
        TAS.set(other.TAS);
        MH.set(other.MH);
        BVR.set(other.BVR);
        GVR.set(other.GVR);
        GV.set(other.GV);
        TAR.set(other.TAR);
        TID.set(other.TID);
        TS.set(other.TS);
        MET.set(other.MET);
        ROA.set(other.ROA);
        ARA.set(other.ARA);
        SCC.set(other.SCC);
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

        if ( isAOSSet() ) {
            if ( AOS.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isTRDSet() ) {
            if ( TRD.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isM3ASet() ) {
            if ( M3A.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isQISet() ) {
            if ( QI.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isTISet() ) {
            if ( TI.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isMAMSet() ) {
            if ( MAM.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isGHSet() ) {
            if ( GH.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isFLSet() ) {
            if ( FL.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isSALSet() ) {
            if ( SAL.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isFSASet() ) {
            if ( FSA.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isASSet() ) {
            if ( AS.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isTASSet() ) {
            if ( TAS.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isMHSet() ) {
            if ( MH.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isBVRSet() ) {
            if ( BVR.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isGVRSet() ) {
            if ( GVR.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isGVSet() ) {
            if ( GV.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isTARSet() ) {
            if ( TAR.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isTIDSet() ) {
            if ( TID.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isTSSet() ) {
            if ( TS.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isMETSet() ) {
            if ( MET.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isROASet() ) {
            if ( ROA.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isARASet() ) {
            if ( ARA.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isSCCSet() ) {
            if ( SCC.serialize(output_stream) < 0 ) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        return ( output_stream.count() - marked_position );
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

        int marked_position = input_stream.count();

        clear();

        if ( m_uap.unserialize(input_stream) < 0 ) {
            input_stream.rollback(marked_position);
            return -1;
        }

        // unserialize all the remaining fields

        if ( isAOSSet()) {
            if ( AOS.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isTRDSet()) {
            if ( TRD.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isM3ASet()) {
            if ( M3A.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isQISet()) {
            if ( QI.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isTISet()) {
            if ( TI.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isMAMSet()) {
            if ( MAM.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isGHSet()) {
            if ( GH.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isFLSet()) {
            if ( FL.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isSALSet()) {
            if ( SAL.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isFSASet()) {
            if ( FSA.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isASSet()) {
            if ( AS.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isTASSet()) {
            if ( TAS.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isMHSet()) {
            if ( MH.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isBVRSet()) {
            if ( BVR.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isGVRSet()) {
            if ( GVR.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isGVSet()) {
            if ( GV.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isTARSet()) {
            if ( TAR.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isTIDSet()) {
            if ( TID.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isTSSet()) {
            if ( TS.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isMETSet()) {
            if ( MET.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isROASet()) {
            if ( ROA.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isARASet()) {
            if ( ARA.unserialize(input_stream) < 0 ) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if ( isSCCSet()) {
            if ( SCC.unserialize(input_stream) < 0 ) {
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
        AOS.clear();
        TRD.clear();
        M3A.clear();
        QI.clear();
        TI.clear();
        MAM.clear();
        GH.clear();
        FL.clear();
        SAL.clear();
        FSA.clear();
        AS.clear();
        TAS.clear();
        MH.clear();
        BVR.clear();
        GVR.clear();
        GV.clear();
        TAR.clear();
        TID.clear();
        TS.clear();
        MET.clear();
        ROA.clear();
        ARA.clear();
        SCC.clear();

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

    /**
     * @brief return frn (Field Reference Number) of this data item
     */
    @Override
    public int getFRN() {
        return m_frn;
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
//////////////////////////////////////////////////////////////
// END PIMPL CLASS
//////////////////////////////////////////////////////////////
//////////////////////////////////////////////////////////////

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
     * @brief getter for Selected Altitude Age
     *
     * @return SAL :Selected Altitude Age
     *         Legal value in [0..1]
     */
    public boolean isSALSet() {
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
