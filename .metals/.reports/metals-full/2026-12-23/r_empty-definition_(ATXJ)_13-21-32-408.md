file:///C:/Users/srosat/documents2/java/ATXJ/src/main/java/atxj/categories/C021Ver2_6/C021Ver2_6.java
empty definition using pc, found symbol in pc: 
semanticdb not found
empty definition using fallback
non-local guesses:

offset: 5561
uri: file:///C:/Users/srosat/documents2/java/ATXJ/src/main/java/atxj/categories/C021Ver2_6/C021Ver2_6.java
text:
```scala

package atxj.categories.C021Ver2_6;

// TYPE: Category

import java.util.ArrayList;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.common.Uap;
import atxj.common.CSpecialPurpose;
import atxj.categories.C021Ver2_6.Ci021_010_DataSourceIdentification;
import atxj.categories.C021Ver2_6.Ci021_040_TargetReportDescriptor;
import atxj.categories.C021Ver2_6.Ci021_161_TrackNumber;
import atxj.categories.C021Ver2_6.Ci021_015_ServiceIdentification;
import atxj.categories.C021Ver2_6.Ci021_071_TimeOfApplicabilityForPosition;
import atxj.categories.C021Ver2_6.Ci021_130_PositionInWGS84CoOrdinates;
import atxj.categories.C021Ver2_6.Ci021_131_HighResolutionPositionInWGS84CoOrdinates;
import atxj.categories.C021Ver2_6.Ci021_072_TimeOfApplicabilityForVelocity;
import atxj.categories.C021Ver2_6.Ci021_150_AirSpeed;
import atxj.categories.C021Ver2_6.Ci021_151_TrueAirSpeed;
import atxj.categories.C021Ver2_6.Ci021_080_TargetAddress;
import atxj.categories.C021Ver2_6.Ci021_073_TimeOfMessageReceptionForPosition;
import atxj.categories.C021Ver2_6.Ci021_074_TimeOfMessageReceptionOfPositionHighPrecision;
import atxj.categories.C021Ver2_6.Ci021_075_TimeOfMessageReceptionForVelocity;
import atxj.categories.C021Ver2_6.Ci021_076_TimeOfMessageReceptionOfVelocityHighPrecision;
import atxj.categories.C021Ver2_6.Ci021_140_GeometricHeight;
import atxj.categories.C021Ver2_6.Ci021_090_QualityIndicators;
import atxj.categories.C021Ver2_6.Ci021_210_MOPSVersion;
import atxj.categories.C021Ver2_6.Ci021_070_Mode3ACodeInOctalRepresentation;
import atxj.categories.C021Ver2_6.Ci021_230_RollAngle;
import atxj.categories.C021Ver2_6.Ci021_145_FlightLevel;
import atxj.categories.C021Ver2_6.Ci021_152_MagneticHeading;
import atxj.categories.C021Ver2_6.Ci021_200_TargetStatus;
import atxj.categories.C021Ver2_6.Ci021_155_BarometricVerticalRate;
import atxj.categories.C021Ver2_6.Ci021_157_GeometricVerticalRate;
import atxj.categories.C021Ver2_6.Ci021_160_AirborneGroundVector;
import atxj.categories.C021Ver2_6.Ci021_165_TrackAngleRate;
import atxj.categories.C021Ver2_6.Ci021_077_TimeOfASTERIXReportTransmission;
import atxj.categories.C021Ver2_6.Ci021_170_TargetIdentification;
import atxj.categories.C021Ver2_6.Ci021_020_EmitterCategory;
import atxj.categories.C021Ver2_6.Ci021_220_MetInformation;
import atxj.categories.C021Ver2_6.Ci021_146_SelectedAltitude;
import atxj.categories.C021Ver2_6.Ci021_148_FinalStateSelectedAltitude;
import atxj.categories.C021Ver2_6.Ci021_110_TrajectoryIntent;
import atxj.categories.C021Ver2_6.Ci021_016_ServiceManagement;
import atxj.categories.C021Ver2_6.Ci021_008_AircraftOperationalStatus;
import atxj.categories.C021Ver2_6.Ci021_271_SurfaceCapabilitiesAndCharacteristics;
import atxj.categories.C021Ver2_6.Ci021_132_MessageAmplitude;
import atxj.categories.C021Ver2_6.Ci021_250_ModeSMBData;
import atxj.categories.C021Ver2_6.Ci021_260_ACASResolutionAdvisoryReport;
import atxj.categories.C021Ver2_6.Ci021_400_ReceiverID;
import atxj.categories.C021Ver2_6.Ci021_295_DataAges;

// ADS-B Target Reports

public class C021Ver2_6 /* implements UapBasedChild, UapBasedParent */ {

    protected UapBasedParent m_parent = null;
    protected int m_frn = 0xff;

    protected Uap m_uap = new Uap(56);

    int m_category = 21;

    int m_version = 2;

    int m_release = 6;

    String m_category_and_version = "Cat 021 Ver 2.6";

    public final Ci021_010_DataSourceIdentification i010 = new Ci021_010_DataSourceIdentification();
    public final Ci021_040_TargetReportDescriptor i040 = new Ci021_040_TargetReportDescriptor();
    public final Ci021_161_TrackNumber i161 = new Ci021_161_TrackNumber();
    public final Ci021_015_ServiceIdentification i015 = new Ci021_015_ServiceIdentification();
    public final Ci021_071_TimeOfApplicabilityForPosition i071 = new Ci021_071_TimeOfApplicabilityForPosition();
    public final Ci021_130_PositionInWGS84CoOrdinates i130 = new Ci021_130_PositionInWGS84CoOrdinates();
    public final Ci021_131_HighResolutionPositionInWGS84CoOrdinates i131 = new
        Ci021_131_HighResolutionPositionInWGS84CoOrdinates();
    public final Ci021_072_TimeOfApplicabilityForVelocity i072 = new Ci021_072_TimeOfApplicabilityForVelocity();
    public final Ci021_150_AirSpeed i150 = new Ci021_150_AirSpeed();
    public final Ci021_151_TrueAirSpeed i151 = new Ci021_151_TrueAirSpeed();
    public final Ci021_080_TargetAddress i080 = new Ci021_080_TargetAddress();
    public final Ci021_073_TimeOfMessageReceptionForPosition i073 = new Ci021_073_TimeOfMessageReceptionForPosition();
    public final Ci021_074_TimeOfMessageReceptionOfPositionHighPrecision i074 = new
        Ci021_074_TimeOfMessageReceptionOfPositionHighPrecision();
    public final Ci021_075_TimeOfMessageReceptionForVelocity i075 = new Ci021_075_TimeOfMessageReceptionForVelocity();
    public final Ci021_076_TimeOfMessageReceptionOfVelocityHighPrecision i076 = new
        Ci021_076_TimeOfMessageReceptionOfVelocityHighPrecision();
    public final Ci021_140_GeometricHeight i140 = new Ci021_140_GeometricHeight();
    public final Ci021_090_QualityIndicators i090 = new Ci021_090_QualityIndicators();
    public final Ci021_210_MOPSVersion i210 = new Ci021_210_MOPSVersion();
    public final Ci021_070_Mode3ACodeInOctalRepresentation i070 = new Ci021_070_Mode3ACodeInOctalRepresentation();
    public final Ci021_230_RollAngle i230@@ = new Ci021_230_RollAngle();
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
    public final Ci021_271_SurfaceCapabilitiesAndCharacteristics i271 = new
        Ci021_271_SurfaceCapabilitiesAndCharacteristics();
    public final Ci021_132_MessageAmplitude i132 = new Ci021_132_MessageAmplitude();
    public final Ci021_250_ModeSMBData i250 = new Ci021_250_ModeSMBData();
    public final Ci021_260_ACASResolutionAdvisoryReport i260 = new Ci021_260_ACASResolutionAdvisoryReport();
    public final Ci021_400_ReceiverID i400 = new Ci021_400_ReceiverID();
    public final Ci021_295_DataAges i295 = new Ci021_295_DataAges();
    public final Ci021_RE_ReservedExpansionField RE = new Ci021_RE_ReservedExpansionField();
    public final CSpecialPurpose SP = new CSpecialPurpose();

    //////////////////////////////////////////////////////////////////////////
    /**
     * @brief class constructor
     *
     */
    public C021Ver2_6() {

        // SET_UAP_FIXED
        i010.setUAPFRN( this, 0);
        i040.setUAPFRN( this, 1);
        i161.setUAPFRN( this, 2);
        i015.setUAPFRN( this, 3);
        i071.setUAPFRN( this, 4);
        i130.setUAPFRN( this, 5);
        i131.setUAPFRN( this, 6);
        i072.setUAPFRN( this, 8);
        i150.setUAPFRN( this, 9);
        i151.setUAPFRN( this, 10);
        i080.setUAPFRN( this, 11);
        i073.setUAPFRN( this, 12);
        i074.setUAPFRN( this, 13);
        i075.setUAPFRN( this, 14);
        i076.setUAPFRN( this, 16);
        i140.setUAPFRN( this, 17);
        i090.setUAPFRN( this, 18);
        i210.setUAPFRN( this, 19);
        i070.setUAPFRN( this, 20);
        i230.setUAPFRN( this, 21);
        i145.setUAPFRN( this, 22);
        i152.setUAPFRN( this, 24);
        i200.setUAPFRN( this, 25);
        i155.setUAPFRN( this, 26);
        i157.setUAPFRN( this, 27);
        i160.setUAPFRN( this, 28);
        i165.setUAPFRN( this, 29);
        i077.setUAPFRN( this, 30);
        i170.setUAPFRN( this, 32);
        i020.setUAPFRN( this, 33);
        i220.setUAPFRN( this, 34);
        i146.setUAPFRN( this, 35);
        i148.setUAPFRN( this, 36);
        i110.setUAPFRN( this, 37);
        i016.setUAPFRN( this, 38);
        i008.setUAPFRN( this, 40);
        i271.setUAPFRN( this, 41);
        i132.setUAPFRN( this, 42);
        i250.setUAPFRN( this, 43);
        i260.setUAPFRN( this, 44);
        i400.setUAPFRN( this, 45);
        i295.setUAPFRN( this, 46);
        RE.setUAPFRN( this, 53);
        SP.setUAPFRN( this, 54);

    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief copy constructor
     *
     */
    public C021Ver2_6( final C021Ver2_6 other ) {

        // copy the UAP
        m_uap.set(other.m_uap);

        setUAP();

        // SET_UAP_FIXED
        i010.setUAPFRN( this, 0);
        i040.setUAPFRN( this, 1);
        i161.setUAPFRN( this, 2);
        i015.setUAPFRN( this, 3);
        i071.setUAPFRN( this, 4);
        i130.setUAPFRN( this, 5);
        i131.setUAPFRN( this, 6);
        i072.setUAPFRN( this, 8);
        i150.setUAPFRN( this, 9);
        i151.setUAPFRN( this, 10);
        i080.setUAPFRN( this, 11);
        i073.setUAPFRN( this, 12);
        i074.setUAPFRN( this, 13);
        i075.setUAPFRN( this, 14);
        i076.setUAPFRN( this, 16);
        i140.setUAPFRN( this, 17);
        i090.setUAPFRN( this, 18);
        i210.setUAPFRN( this, 19);
        i070.setUAPFRN( this, 20);
        i230.setUAPFRN( this, 21);
        i145.setUAPFRN( this, 22);
        i152.setUAPFRN( this, 24);
        i200.setUAPFRN( this, 25);
        i155.setUAPFRN( this, 26);
        i157.setUAPFRN( this, 27);
        i160.setUAPFRN( this, 28);
        i165.setUAPFRN( this, 29);
        i077.setUAPFRN( this, 30);
        i170.setUAPFRN( this, 32);
        i020.setUAPFRN( this, 33);
        i220.setUAPFRN( this, 34);
        i146.setUAPFRN( this, 35);
        i148.setUAPFRN( this, 36);
        i110.setUAPFRN( this, 37);
        i016.setUAPFRN( this, 38);
        i008.setUAPFRN( this, 40);
        i271.setUAPFRN( this, 41);
        i132.setUAPFRN( this, 42);
        i250.setUAPFRN( this, 43);
        i260.setUAPFRN( this, 44);
        i400.setUAPFRN( this, 45);
        i295.setUAPFRN( this, 46);
        RE.setUAPFRN( this, 53);
        SP.setUAPFRN( this, 54);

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
    public C021Ver2_6 set( final C021Ver2_6 other ) {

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

        if ( is010Set()) {
            if (i010.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is040Set()) {
            if (i040.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is161Set()) {
            if (i161.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is015Set()) {
            if (i015.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is071Set()) {
            if (i071.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is130Set()) {
            if (i130.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is131Set()) {
            if (i131.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if (!isFX1Set())
            return ( output_stream.count() - marked_position );

        if ( is072Set()) {
            if (i072.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is150Set()) {
            if (i150.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is151Set()) {
            if (i151.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is080Set()) {
            if (i080.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is073Set()) {
            if (i073.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is074Set()) {
            if (i074.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is075Set()) {
            if (i075.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if (!isFX2Set())
            return ( output_stream.count() - marked_position );

        if ( is076Set()) {
            if (i076.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is140Set()) {
            if (i140.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is090Set()) {
            if (i090.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is210Set()) {
            if (i210.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is070Set()) {
            if (i070.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is230Set()) {
            if (i230.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is145Set()) {
            if (i145.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if (!isFX3Set())
            return ( output_stream.count() - marked_position );

        if ( is152Set()) {
            if (i152.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is200Set()) {
            if (i200.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is155Set()) {
            if (i155.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is157Set()) {
            if (i157.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is160Set()) {
            if (i160.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is165Set()) {
            if (i165.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is077Set()) {
            if (i077.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if (!isFX4Set())
            return ( output_stream.count() - marked_position );

        if ( is170Set()) {
            if (i170.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is020Set()) {
            if (i020.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is220Set()) {
            if (i220.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is146Set()) {
            if (i146.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is148Set()) {
            if (i148.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is110Set()) {
            if (i110.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is016Set()) {
            if (i016.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if (!isFX5Set())
            return ( output_stream.count() - marked_position );

        if ( is008Set()) {
            if (i008.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is271Set()) {
            if (i271.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is132Set()) {
            if (i132.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is250Set()) {
            if (i250.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is260Set()) {
            if (i260.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is400Set()) {
            if (i400.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is295Set()) {
            if (i295.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if (!isFX6Set())
            return ( output_stream.count() - marked_position );

        if ( isRESet()) {
            if (RE.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( isSPSet()) {
            if (SP.serialize( output_stream ) < 0 ) {
                output_stream.rollback( marked_position );
                return -1;
            }
        }

        if (!isFX7Set())
            return ( output_stream.count() - marked_position );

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
        if ( is010Set()) {
            if (i010.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is040Set()) {
            if (i040.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is161Set()) {
            if (i161.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is015Set()) {
            if (i015.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is071Set()) {
            if (i071.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is130Set()) {
            if (i130.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is131Set()) {
            if (i131.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if (!isFX1Set())
            return ( input_stream.count() - marked_position );

        if ( is072Set()) {
            if (i072.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is150Set()) {
            if (i150.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is151Set()) {
            if (i151.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is080Set()) {
            if (i080.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is073Set()) {
            if (i073.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is074Set()) {
            if (i074.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is075Set()) {
            if (i075.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if (!isFX2Set())
            return ( input_stream.count() - marked_position );

        if ( is076Set()) {
            if (i076.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is140Set()) {
            if (i140.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is090Set()) {
            if (i090.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is210Set()) {
            if (i210.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is070Set()) {
            if (i070.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is230Set()) {
            if (i230.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is145Set()) {
            if (i145.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if (!isFX3Set())
            return ( input_stream.count() - marked_position );

        if ( is152Set()) {
            if (i152.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is200Set()) {
            if (i200.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is155Set()) {
            if (i155.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is157Set()) {
            if (i157.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is160Set()) {
            if (i160.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is165Set()) {
            if (i165.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is077Set()) {
            if (i077.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if (!isFX4Set())
            return ( input_stream.count() - marked_position );

        if ( is170Set()) {
            if (i170.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is020Set()) {
            if (i020.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is220Set()) {
            if (i220.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is146Set()) {
            if (i146.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is148Set()) {
            if (i148.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is110Set()) {
            if (i110.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is016Set()) {
            if (i016.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if (!isFX5Set())
            return ( input_stream.count() - marked_position );

        if ( is008Set()) {
            if (i008.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is271Set()) {
            if (i271.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is132Set()) {
            if (i132.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is250Set()) {
            if (i250.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is260Set()) {
            if (i260.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is400Set()) {
            if (i400.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if ( is295Set()) {
            if (i295.unserialize( input_stream ) < 0 ) {
                input_stream.rollback( marked_position );
                return -1;
            }
        }

        if (!isFX6Set())
            return ( input_stream.count() - marked_position );

        if ( isRESet())
            if (RE.unserialize( input_stream ) < 0 )
                return -1;

        if ( isSPSet())
            if (SP.unserialize( input_stream ) < 0 )
                return -1;

        if (!isFX7Set())
            return ( input_stream.count() - marked_position );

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
        i010.clear();
        i040.clear();
        i161.clear();
        i015.clear();
        i071.clear();
        i130.clear();
        i131.clear();
        i072.clear();
        i150.clear();
        i151.clear();
        i080.clear();
        i073.clear();
        i074.clear();
        i075.clear();
        i076.clear();
        i140.clear();
        i090.clear();
        i210.clear();
        i070.clear();
        i230.clear();
        i145.clear();
        i152.clear();
        i200.clear();
        i155.clear();
        i157.clear();
        i160.clear();
        i165.clear();
        i077.clear();
        i170.clear();
        i020.clear();
        i220.clear();
        i146.clear();
        i148.clear();
        i110.clear();
        i016.clear();
        i008.clear();
        i271.clear();
        i132.clear();
        i250.clear();
        i260.clear();
        i400.clear();
        i295.clear();
        RE.clear();
        SP.clear();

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

    // //////////////////////////////////////////////////////////////

    // public int setUAP() {
    //     if ( m_parent != null ) {
    //         if (m_uap.isEmpty())
    //             m_parent.resetFRN( m_frn );
    //         else
    //             m_parent.setFRN( m_frn );
    //     }
    //     return 0;
    // }

    // /**
    //  * @brief set the parent and the frn (Field Reference Number)
    //  *        of this data item into the UAP of the parent object
    //  *
    //  * @param parent object that has a UAP
    //  * @param frn    index inside the UAP of the parent
    //  */
    // public void setUAPFRN(UapBasedParent parent, int frn) {
    //     m_parent = parent;
    //     m_frn = frn;
    // }

    // //////////////////////////////////////////////////////////////

    // /**
    //  * @brief set the position frn in the UAP owned by the parent
    //  *
    //  * @param frn position in the UAP
    //  */
    // public void setFRN( int frn ) {
    //     if ( m_uap.isEmpty() && m_parent != null )
    //         m_parent.setFRN( m_frn );

    //     m_uap.setPosition( frn );
    // }

    // //////////////////////////////////////////////////////////////

    // /**
    //  * @brief reset the position frn in the UAP owned by the parent
    //  *
    //  * @param parent reference to the CUAPBasedParent object
    //  * @param frn  position in the UAP for this child
    //  */
    // public void resetFRN( int frn ) {
    //     m_uap.resetPosition( frn );

    //     if ( m_uap.isEmpty() && m_parent != null )
    //         m_parent.resetFRN( m_frn );
    // }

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
    String getCategoryAndVersion() {
        return m_category_and_version;
    }

    boolean is010Set() {
        return (m_uap.getPosition(0) != 0);
    }

    boolean is040Set() {
        return (m_uap.getPosition(1) != 0);
    }

    boolean is161Set() {
        return (m_uap.getPosition(2) != 0);
    }

    boolean is015Set() {
        return (m_uap.getPosition(3) != 0);
    }

    boolean is071Set() {
        return (m_uap.getPosition(4) != 0);
    }

    boolean is130Set() {
        return (m_uap.getPosition(5) != 0);
    }

    boolean is131Set() {
        return (m_uap.getPosition(6) != 0);
    }

    boolean isFX1Set() {
        return (m_uap.getPosition(7 ) != 0);
    }

    boolean is072Set() {
        return (m_uap.getPosition(8) != 0);
    }

    boolean is150Set() {
        return (m_uap.getPosition(9) != 0);
    }

    boolean is151Set() {
        return (m_uap.getPosition(10) != 0);
    }

    boolean is080Set() {
        return (m_uap.getPosition(11) != 0);
    }

    boolean is073Set() {
        return (m_uap.getPosition(12) != 0);
    }

    boolean is074Set() {
        return (m_uap.getPosition(13) != 0);
    }

    boolean is075Set() {
        return (m_uap.getPosition(14) != 0);
    }

    boolean isFX2Set() {
        return (m_uap.getPosition(15 ) != 0);
    }

    boolean is076Set() {
        return (m_uap.getPosition(16) != 0);
    }

    boolean is140Set() {
        return (m_uap.getPosition(17) != 0);
    }

    boolean is090Set() {
        return (m_uap.getPosition(18) != 0);
    }

    boolean is210Set() {
        return (m_uap.getPosition(19) != 0);
    }

    boolean is070Set() {
        return (m_uap.getPosition(20) != 0);
    }

    boolean is230Set() {
        return (m_uap.getPosition(21) != 0);
    }

    boolean is145Set() {
        return (m_uap.getPosition(22) != 0);
    }

    boolean isFX3Set() {
        return (m_uap.getPosition(23 ) != 0);
    }

    boolean is152Set() {
        return (m_uap.getPosition(24) != 0);
    }

    boolean is200Set() {
        return (m_uap.getPosition(25) != 0);
    }

    boolean is155Set() {
        return (m_uap.getPosition(26) != 0);
    }

    boolean is157Set() {
        return (m_uap.getPosition(27) != 0);
    }

    boolean is160Set() {
        return (m_uap.getPosition(28) != 0);
    }

    boolean is165Set() {
        return (m_uap.getPosition(29) != 0);
    }

    boolean is077Set() {
        return (m_uap.getPosition(30) != 0);
    }

    boolean isFX4Set() {
        return (m_uap.getPosition(31 ) != 0);
    }

    boolean is170Set() {
        return (m_uap.getPosition(32) != 0);
    }

    boolean is020Set() {
        return (m_uap.getPosition(33) != 0);
    }

    boolean is220Set() {
        return (m_uap.getPosition(34) != 0);
    }

    boolean is146Set() {
        return (m_uap.getPosition(35) != 0);
    }

    boolean is148Set() {
        return (m_uap.getPosition(36) != 0);
    }

    boolean is110Set() {
        return (m_uap.getPosition(37) != 0);
    }

    boolean is016Set() {
        return (m_uap.getPosition(38) != 0);
    }

    boolean isFX5Set() {
        return (m_uap.getPosition(39 ) != 0);
    }

    boolean is008Set() {
        return (m_uap.getPosition(40) != 0);
    }

    boolean is271Set() {
        return (m_uap.getPosition(41) != 0);
    }

    boolean is132Set() {
        return (m_uap.getPosition(42) != 0);
    }

    boolean is250Set() {
        return (m_uap.getPosition(43) != 0);
    }

    boolean is260Set() {
        return (m_uap.getPosition(44) != 0);
    }

    boolean is400Set() {
        return (m_uap.getPosition(45) != 0);
    }

    boolean is295Set() {
        return (m_uap.getPosition(46) != 0);
    }

    boolean isFX6Set() {
        return (m_uap.getPosition(47 ) != 0);
    }

    boolean isRESet() {
        return (m_uap.getPosition(53) != 0);
    }

    boolean isSPSet() {
        return (m_uap.getPosition(54) != 0);
    }

    boolean isFX7Set() {
        return (m_uap.getPosition(55 ) != 0);
    }

}

```


#### Short summary: 

empty definition using pc, found symbol in pc: 