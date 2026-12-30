
package atxj.categories.C021Ver2_1;

// TYPE: Category

import java.util.Arrays;
import java.util.List;
import java.util.Vector;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.common.Uap;
import atxj.common.CSpecialPurpose;
import atxj.common.DataItemAndUapIndex;
import atxj.categories.C021VerCommon.Ci021_RE_1_5_ReservedExpansionField;

// ADS-B Target Reports

public class C021Ver2_1 implements UapBasedChild, UapBasedParent {

    protected UapBasedParent m_parent = null;
    protected int m_frn = 0xff;

    protected Uap m_uap = new Uap(56);

    int m_category = 21;

    int m_version = 2;

    int m_release = 1;

    String m_category_and_version = "Cat 021 Ver 2.1";

    public final Ci021_010_DataSourceIdentification i010 = new Ci021_010_DataSourceIdentification();
    public final Ci021_040_TargetReportDescriptor i040 = new Ci021_040_TargetReportDescriptor();
    public final Ci021_161_TrackNumber i161 = new Ci021_161_TrackNumber();
    public final Ci021_015_ServiceIdentification i015 = new Ci021_015_ServiceIdentification();
    public final Ci021_071_TimeOfApplicabilityForPosition i071 = new Ci021_071_TimeOfApplicabilityForPosition();
    public final Ci021_130_PositionInWGS84CoOrdinates i130 = new Ci021_130_PositionInWGS84CoOrdinates();
    public final Ci021_131_HighResolutionPositionInWGS84CoOrdinates i131 = new Ci021_131_HighResolutionPositionInWGS84CoOrdinates();
    public final Ci021_072_TimeOfApplicabilityForVelocity i072 = new Ci021_072_TimeOfApplicabilityForVelocity();
    public final Ci021_150_AirSpeed i150 = new Ci021_150_AirSpeed();
    public final Ci021_151_TrueAirSpeed i151 = new Ci021_151_TrueAirSpeed();
    public final Ci021_080_TargetAddress i080 = new Ci021_080_TargetAddress();
    public final Ci021_073_TimeOfMessageReceptionForPosition i073 = new Ci021_073_TimeOfMessageReceptionForPosition();
    public final Ci021_074_TimeOfMessageReceptionOfPositionHighPrecision i074 = new Ci021_074_TimeOfMessageReceptionOfPositionHighPrecision();
    public final Ci021_075_TimeOfMessageReceptionForVelocity i075 = new Ci021_075_TimeOfMessageReceptionForVelocity();
    public final Ci021_076_TimeOfMessageReceptionOfVelocityHighPrecision i076 = new Ci021_076_TimeOfMessageReceptionOfVelocityHighPrecision();
    public final Ci021_140_GeometricHeight i140 = new Ci021_140_GeometricHeight();
    public final Ci021_090_QualityIndicators i090 = new Ci021_090_QualityIndicators();
    public final Ci021_210_MOPSVersion i210 = new Ci021_210_MOPSVersion();
    public final Ci021_070_Mode3ACodeInOctalRepresentation i070 = new Ci021_070_Mode3ACodeInOctalRepresentation();
    public final Ci021_230_RollAngle i230 = new Ci021_230_RollAngle();
    public final Ci021_145_FlightLevel i145 = new Ci021_145_FlightLevel();
    public final Ci021_152_MagneticHeading i152 = new Ci021_152_MagneticHeading();
    public final Ci021_200_TargetStatus i200 = new Ci021_200_TargetStatus();
    public final Ci021_155_BarometricVerticalRate i155 = new Ci021_155_BarometricVerticalRate();
    public final Ci021_157_GeometricVerticalRate i157 = new Ci021_157_GeometricVerticalRate();
    public final Ci021_160_AirborneGroundVector i160 = new Ci021_160_AirborneGroundVector();
    public final Ci021_165_TrackAngleRate i165 = new Ci021_165_TrackAngleRate();
    public final Ci021_077_TimeOfASTERIXReportTransmission i077 = new Ci021_077_TimeOfASTERIXReportTransmission();
    public final Ci021_170_TargetIdentification i170 = new Ci021_170_TargetIdentification();
    public final Ci021_020_EmitterCategory i020 = new Ci021_020_EmitterCategory();
    public final Ci021_220_MetInformation i220 = new Ci021_220_MetInformation();
    public final Ci021_146_SelectedAltitude i146 = new Ci021_146_SelectedAltitude();
    public final Ci021_148_FinalStateSelectedAltitude i148 = new Ci021_148_FinalStateSelectedAltitude();
    public final Ci021_110_TrajectoryIntent i110 = new Ci021_110_TrajectoryIntent();
    public final Ci021_016_ServiceManagement i016 = new Ci021_016_ServiceManagement();
    public final Ci021_008_AircraftOperationalStatus i008 = new Ci021_008_AircraftOperationalStatus();
    public final Ci021_271_SurfaceCapabilitiesAndCharacteristics i271 = new Ci021_271_SurfaceCapabilitiesAndCharacteristics();
    public final Ci021_132_MessageAmplitude i132 = new Ci021_132_MessageAmplitude();
    public final Ci021_250_ModeSMBData i250 = new Ci021_250_ModeSMBData();
    public final Ci021_260_ACASResolutionAdvisoryReport i260 = new Ci021_260_ACASResolutionAdvisoryReport();
    public final Ci021_400_ReceiverID i400 = new Ci021_400_ReceiverID();
    public final Ci021_295_DataAges i295 = new Ci021_295_DataAges();
    public final Ci021_RE_1_5_ReservedExpansionField RE = new Ci021_RE_1_5_ReservedExpansionField();
    public final CSpecialPurpose SP = new CSpecialPurpose();

    final Vector<DataItemAndUapIndex> dataItems = new Vector<>(List.of( new DataItemAndUapIndex(i010, 0),new DataItemAndUapIndex(i040, 1),
        new DataItemAndUapIndex(i161, 2),new DataItemAndUapIndex(i015, 3),new DataItemAndUapIndex(i071, 4),new DataItemAndUapIndex(i130, 5),
        new DataItemAndUapIndex(i131, 6),new DataItemAndUapIndex(i072, 8),new DataItemAndUapIndex(i150, 9),new DataItemAndUapIndex(i151, 10),
        new DataItemAndUapIndex(i080, 11),new DataItemAndUapIndex(i073, 12),new DataItemAndUapIndex(i074, 13),new DataItemAndUapIndex(i075, 14),
        new DataItemAndUapIndex(i076, 16),new DataItemAndUapIndex(i140, 17),new DataItemAndUapIndex(i090, 18),new DataItemAndUapIndex(i210, 19),
        new DataItemAndUapIndex(i070, 20),new DataItemAndUapIndex(i230, 21),new DataItemAndUapIndex(i145, 22),new DataItemAndUapIndex(i152, 24),
        new DataItemAndUapIndex(i200, 25),new DataItemAndUapIndex(i155, 26),new DataItemAndUapIndex(i157, 27),new DataItemAndUapIndex(i160, 28),
        new DataItemAndUapIndex(i165, 29),new DataItemAndUapIndex(i077, 30),new DataItemAndUapIndex(i170, 32),new DataItemAndUapIndex(i020, 33),
        new DataItemAndUapIndex(i220, 34),new DataItemAndUapIndex(i146, 35),new DataItemAndUapIndex(i148, 36),new DataItemAndUapIndex(i110, 37),
        new DataItemAndUapIndex(i016, 38),new DataItemAndUapIndex(i008, 40),new DataItemAndUapIndex(i271, 41),new DataItemAndUapIndex(i132, 42),
        new DataItemAndUapIndex(i250, 43),new DataItemAndUapIndex(i260, 44),new DataItemAndUapIndex(i400, 45),new DataItemAndUapIndex(i295, 46),
        new DataItemAndUapIndex(RE, 53),new DataItemAndUapIndex(SP, 54)
                                                                      ));

    //////////////////////////////////////////////////////////////////////////
    /**
     * @brief class constructor
     *
     */
    public C021Ver2_1() {

        // SET_UAP_FIXED
        for (DataItemAndUapIndex item : dataItems) {
            item.dataItem.setUAPFRN(this, item.uapIndex);
        }
    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief copy constructor
     *
     */
    public C021Ver2_1( final C021Ver2_1 other ) {

        // copy the UAP
        m_uap.set(other.m_uap);

        setUAP();

        // SET_UAP_FIXED
        for (DataItemAndUapIndex item : dataItems) {
            item.dataItem.setUAPFRN(this, item.uapIndex);
        }

        // copy the items
        i010.set(other.i010);
        i040.set(other.i040);
        i161.set(other.i161);
        i015.set(other.i015);
        i071.set(other.i071);
        i130.set(other.i130);
        i131.set(other.i131);
        i072.set(other.i072);
        i150.set(other.i150);
        i151.set(other.i151);
        i080.set(other.i080);
        i073.set(other.i073);
        i074.set(other.i074);
        i075.set(other.i075);
        i076.set(other.i076);
        i140.set(other.i140);
        i090.set(other.i090);
        i210.set(other.i210);
        i070.set(other.i070);
        i230.set(other.i230);
        i145.set(other.i145);
        i152.set(other.i152);
        i200.set(other.i200);
        i155.set(other.i155);
        i157.set(other.i157);
        i160.set(other.i160);
        i165.set(other.i165);
        i077.set(other.i077);
        i170.set(other.i170);
        i020.set(other.i020);
        i220.set(other.i220);
        i146.set(other.i146);
        i148.set(other.i148);
        i110.set(other.i110);
        i016.set(other.i016);
        i008.set(other.i008);
        i271.set(other.i271);
        i132.set(other.i132);
        i250.set(other.i250);
        i260.set(other.i260);
        i400.set(other.i400);
        i295.set(other.i295);
        RE.set(other.RE);
        SP.set(other.SP);

    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief assignment
     *
     */
    public C021Ver2_1 set( final C021Ver2_1 other ) {

        if ( this == other )
            return this;

        // copy the setUAP
        m_uap.set(other.m_uap);

        i010.set(other.i010);
        i040.set(other.i040);
        i161.set(other.i161);
        i015.set(other.i015);
        i071.set(other.i071);
        i130.set(other.i130);
        i131.set(other.i131);
        i072.set(other.i072);
        i150.set(other.i150);
        i151.set(other.i151);
        i080.set(other.i080);
        i073.set(other.i073);
        i074.set(other.i074);
        i075.set(other.i075);
        i076.set(other.i076);
        i140.set(other.i140);
        i090.set(other.i090);
        i210.set(other.i210);
        i070.set(other.i070);
        i230.set(other.i230);
        i145.set(other.i145);
        i152.set(other.i152);
        i200.set(other.i200);
        i155.set(other.i155);
        i157.set(other.i157);
        i160.set(other.i160);
        i165.set(other.i165);
        i077.set(other.i077);
        i170.set(other.i170);
        i020.set(other.i020);
        i220.set(other.i220);
        i146.set(other.i146);
        i148.set(other.i148);
        i110.set(other.i110);
        i016.set(other.i016);
        i008.set(other.i008);
        i271.set(other.i271);
        i132.set(other.i132);
        i250.set(other.i250);
        i260.set(other.i260);
        i400.set(other.i400);
        i295.set(other.i295);
        RE.set(other.RE);
        SP.set(other.SP);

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

        // return the number of consumed octets
        return ( input_stream.count() - marked_position );
    }

    //////////////////////////////////////////////////////////////////////////
    /**
     * @brief clear the data of the object
     *
     */
    public void clear() {
        // clear all the field of the object
        for (DataItemAndUapIndex item : dataItems)
            item.dataItem.clear();
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief checks if the category is empty (no data written)
     *
     * @return
     *     1   Empty item (never written)
     *     0
     */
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

    /**
     * @brief set the position frn in the UAP owned by the parent
     *
     * @param frn position in the UAP
     */
    @Override
    public void setFRN( int frn ) {
        if ( m_uap.isEmpty() && m_parent != null )
            m_parent.setFRN( m_frn );

        m_uap.setPosition( frn );
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief reset the position frn in the UAP owned by the parent
     *
     * @param parent reference to the CUAPBasedParent object
     * @param frn  position in the UAP for this child
     */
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

    /**
         * @brief return the category number (Ex: 19/20/21)
         *
         */
    public int getCategory() {
        return m_category;
    }

    /**
     * @brief return the version number of category (0/1/2)
     *
     */
    public int getVersion() {
        return m_version;
    }
    /**
     * @brief return the release number of category (23/26/4/6)
     *
     */
    public int getRelease() {
        return m_release;
    }

    /**
     * @brief return the release number of category
     *
     *  @return: in Cat 21 Version 1.18 returns "Cat 21 Ver 1.18"
     */
    public String getCategoryAndVersion() {
        return m_category_and_version;
    }

    public boolean is010Set() {
        return (m_uap.getPosition(0) != 0);
    }

    public boolean is040Set() {
        return (m_uap.getPosition(1) != 0);
    }

    public boolean is161Set() {
        return (m_uap.getPosition(2) != 0);
    }

    public boolean is015Set() {
        return (m_uap.getPosition(3) != 0);
    }

    public boolean is071Set() {
        return (m_uap.getPosition(4) != 0);
    }

    public boolean is130Set() {
        return (m_uap.getPosition(5) != 0);
    }

    public boolean is131Set() {
        return (m_uap.getPosition(6) != 0);
    }

    public boolean isFX1Set() {
        return (m_uap.getPosition(7 ) != 0);
    }

    public boolean is072Set() {
        return (m_uap.getPosition(8) != 0);
    }

    public boolean is150Set() {
        return (m_uap.getPosition(9) != 0);
    }

    public boolean is151Set() {
        return (m_uap.getPosition(10) != 0);
    }

    public boolean is080Set() {
        return (m_uap.getPosition(11) != 0);
    }

    public boolean is073Set() {
        return (m_uap.getPosition(12) != 0);
    }

    public boolean is074Set() {
        return (m_uap.getPosition(13) != 0);
    }

    public boolean is075Set() {
        return (m_uap.getPosition(14) != 0);
    }

    public boolean isFX2Set() {
        return (m_uap.getPosition(15 ) != 0);
    }

    public boolean is076Set() {
        return (m_uap.getPosition(16) != 0);
    }

    public boolean is140Set() {
        return (m_uap.getPosition(17) != 0);
    }

    public boolean is090Set() {
        return (m_uap.getPosition(18) != 0);
    }

    public boolean is210Set() {
        return (m_uap.getPosition(19) != 0);
    }

    public boolean is070Set() {
        return (m_uap.getPosition(20) != 0);
    }

    public boolean is230Set() {
        return (m_uap.getPosition(21) != 0);
    }

    public boolean is145Set() {
        return (m_uap.getPosition(22) != 0);
    }

    public boolean isFX3Set() {
        return (m_uap.getPosition(23 ) != 0);
    }

    public boolean is152Set() {
        return (m_uap.getPosition(24) != 0);
    }

    public boolean is200Set() {
        return (m_uap.getPosition(25) != 0);
    }

    public boolean is155Set() {
        return (m_uap.getPosition(26) != 0);
    }

    public boolean is157Set() {
        return (m_uap.getPosition(27) != 0);
    }

    public boolean is160Set() {
        return (m_uap.getPosition(28) != 0);
    }

    public boolean is165Set() {
        return (m_uap.getPosition(29) != 0);
    }

    public boolean is077Set() {
        return (m_uap.getPosition(30) != 0);
    }

    public boolean isFX4Set() {
        return (m_uap.getPosition(31 ) != 0);
    }

    public boolean is170Set() {
        return (m_uap.getPosition(32) != 0);
    }

    public boolean is020Set() {
        return (m_uap.getPosition(33) != 0);
    }

    public boolean is220Set() {
        return (m_uap.getPosition(34) != 0);
    }

    public boolean is146Set() {
        return (m_uap.getPosition(35) != 0);
    }

    public boolean is148Set() {
        return (m_uap.getPosition(36) != 0);
    }

    public boolean is110Set() {
        return (m_uap.getPosition(37) != 0);
    }

    public boolean is016Set() {
        return (m_uap.getPosition(38) != 0);
    }

    public boolean isFX5Set() {
        return (m_uap.getPosition(39 ) != 0);
    }

    public boolean is008Set() {
        return (m_uap.getPosition(40) != 0);
    }

    public boolean is271Set() {
        return (m_uap.getPosition(41) != 0);
    }

    public boolean is132Set() {
        return (m_uap.getPosition(42) != 0);
    }

    public boolean is250Set() {
        return (m_uap.getPosition(43) != 0);
    }

    public boolean is260Set() {
        return (m_uap.getPosition(44) != 0);
    }

    public boolean is400Set() {
        return (m_uap.getPosition(45) != 0);
    }

    public boolean is295Set() {
        return (m_uap.getPosition(46) != 0);
    }

    public boolean isFX6Set() {
        return (m_uap.getPosition(47 ) != 0);
    }

    public boolean isRESet() {
        return (m_uap.getPosition(53) != 0);
    }

    public boolean isSPSet() {
        return (m_uap.getPosition(54) != 0);
    }

    public boolean isFX7Set() {
        return (m_uap.getPosition(55 ) != 0);
    }

}
