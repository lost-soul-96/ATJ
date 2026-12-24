error id: file:///C:/Users/srosat/documents2/java/ATXJ/src/main/java/atxj/categories/C010Ver1_1/C010Ver1_1.java:atxj/categories/C010Ver1_1/Ci010_010_DataSourceIdentifier#serialize().
file:///C:/Users/srosat/documents2/java/ATXJ/src/main/java/atxj/categories/C010Ver1_1/C010Ver1_1.java
empty definition using pc, found symbol in pc: atxj/categories/C010Ver1_1/Ci010_010_DataSourceIdentifier#serialize().
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 10947
uri: file:///C:/Users/srosat/documents2/java/ATXJ/src/main/java/atxj/categories/C010Ver1_1/C010Ver1_1.java
text:
```scala

package atxj.categories.C010Ver1_1;

// TYPE: Category

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.UapBasedChild;
import atxj.common.UapBasedParent;
import atxj.common.Uap;
import atxj.common.CSpecialPurpose;
import atxj.categories.C010Ver1_1.Ci010_010_DataSourceIdentifier;
import atxj.categories.C010Ver1_1.Ci010_000_MessageType;
import atxj.categories.C010Ver1_1.Ci010_020_TargetReportDescriptor;
import atxj.categories.C010Ver1_1.Ci010_140_TimeOfDay;
import atxj.categories.C010Ver1_1.Ci010_041_PositionInWGS84Coordinates;
import atxj.categories.C010Ver1_1.Ci010_040_MeasuredPositionInPolarCoOrdinates;
import atxj.categories.C010Ver1_1.Ci010_042_PositionInCartesianCoordinates;
import atxj.categories.C010Ver1_1.Ci010_200_CalculatedTrackVelocityInPolarCoOrdinates;
import atxj.categories.C010Ver1_1.Ci010_202_CalculatedTrackVelocityInCartesianCoordinates;
import atxj.categories.C010Ver1_1.Ci010_161_TrackNumber;
import atxj.categories.C010Ver1_1.Ci010_170_TrackStatus;
import atxj.categories.C010Ver1_1.Ci010_060_Mode3ACodeInOctalRepresentation;
import atxj.categories.C010Ver1_1.Ci010_220_TargetAddress;
import atxj.categories.C010Ver1_1.Ci010_245_TargetIdentification;
import atxj.categories.C010Ver1_1.Ci010_250_ModeSMBData;
import atxj.categories.C010Ver1_1.Ci010_300_VehicleFleetIdentification;
import atxj.categories.C010Ver1_1.Ci010_090_FlightLevelInBinaryRepresentation;
import atxj.categories.C010Ver1_1.Ci010_091_MeasuredHeightLocalCartesianCoordinates;
import atxj.categories.C010Ver1_1.Ci010_270_TargetSizeAndOrientation;
import atxj.categories.C010Ver1_1.Ci010_550_SystemStatus;
import atxj.categories.C010Ver1_1.Ci010_310_PreProgrammedMessage;
import atxj.categories.C010Ver1_1.Ci010_500_StandardDeviationOfPosition;
import atxj.categories.C010Ver1_1.Ci010_280_SpecialPurpose;
import atxj.categories.C010Ver1_1.Ci010_131_SignalAmplitude;
import atxj.categories.C010Ver1_1.Ci010_210_CalculatedAcceleration;

// Transmission of Monosensor Surface Movement Data

public class C010Ver1_1 implements UapBasedChild, UapBasedParent {

    protected UapBasedParent m_parent = null;
    protected int m_frn = 0xff;

    protected Uap m_uap = new Uap(32);

    int m_category = 10;

    int m_version = 1;

    int m_release = 1;

    String m_category_and_version = "Cat 010 Ver 1.1";

    public final Ci010_010_DataSourceIdentifier i010 = new Ci010_010_DataSourceIdentifier();
    public final Ci010_000_MessageType i000 = new Ci010_000_MessageType();
    public final Ci010_020_TargetReportDescriptor i020 = new Ci010_020_TargetReportDescriptor();
    public final Ci010_140_TimeOfDay i140 = new Ci010_140_TimeOfDay();
    public final Ci010_041_PositionInWGS84Coordinates i041 = new Ci010_041_PositionInWGS84Coordinates();
    public final Ci010_040_MeasuredPositionInPolarCoOrdinates i040 = new Ci010_040_MeasuredPositionInPolarCoOrdinates();
    public final Ci010_042_PositionInCartesianCoordinates i042 = new Ci010_042_PositionInCartesianCoordinates();
    public final Ci010_200_CalculatedTrackVelocityInPolarCoOrdinates i200 = new Ci010_200_CalculatedTrackVelocityInPolarCoOrdinates();
    public final Ci010_202_CalculatedTrackVelocityInCartesianCoordinates i202 = new Ci010_202_CalculatedTrackVelocityInCartesianCoordinates();
    public final Ci010_161_TrackNumber i161 = new Ci010_161_TrackNumber();
    public final Ci010_170_TrackStatus i170 = new Ci010_170_TrackStatus();
    public final Ci010_060_Mode3ACodeInOctalRepresentation i060 = new Ci010_060_Mode3ACodeInOctalRepresentation();
    public final Ci010_220_TargetAddress i220 = new Ci010_220_TargetAddress();
    public final Ci010_245_TargetIdentification i245 = new Ci010_245_TargetIdentification();
    public final Ci010_250_ModeSMBData i250 = new Ci010_250_ModeSMBData();
    public final Ci010_300_VehicleFleetIdentification i300 = new Ci010_300_VehicleFleetIdentification();
    public final Ci010_090_FlightLevelInBinaryRepresentation i090 = new Ci010_090_FlightLevelInBinaryRepresentation();
    public final Ci010_091_MeasuredHeightLocalCartesianCoordinates i091 = new Ci010_091_MeasuredHeightLocalCartesianCoordinates();
    public final Ci010_270_TargetSizeAndOrientation i270 = new Ci010_270_TargetSizeAndOrientation();
    public final Ci010_550_SystemStatus i550 = new Ci010_550_SystemStatus();
    public final Ci010_310_PreProgrammedMessage i310 = new Ci010_310_PreProgrammedMessage();
    public final Ci010_500_StandardDeviationOfPosition i500 = new Ci010_500_StandardDeviationOfPosition();
    public final Ci010_280_SpecialPurpose i280 = new Ci010_280_SpecialPurpose();
    public final Ci010_131_SignalAmplitude i131 = new Ci010_131_SignalAmplitude();
    public final Ci010_210_CalculatedAcceleration i210 = new Ci010_210_CalculatedAcceleration();
    public final CSpecialPurpose RE = new CSpecialPurpose();
    public final CSpecialPurpose SP = new CSpecialPurpose();

    List<UapBasedChild> xxx = Arrays.asList(i010,
            i000,
            i020,
            i140,
            i041,
            i040,
            i042,
            i200,
            i202,
            i161,
            i170,
            i060,
            i220,
            i245,
            i250,
            i300,
            i090,
            i091,
            i270,
            i550,
            i310,
            i500,
            i280,
            i131,
            i210,
            RE,
            SP);

    //////////////////////////////////////////////////////////////////////////
    /**
     * @brief class constructor
     *
     */
    public C010Ver1_1() {

        // SET_UAP_FIXED
        i010.setUAPFRN(this, 0);
        i000.setUAPFRN(this, 1);
        i020.setUAPFRN(this, 2);
        i140.setUAPFRN(this, 3);
        i041.setUAPFRN(this, 4);
        i040.setUAPFRN(this, 5);
        i042.setUAPFRN(this, 6);
        i200.setUAPFRN(this, 8);
        i202.setUAPFRN(this, 9);
        i161.setUAPFRN(this, 10);
        i170.setUAPFRN(this, 11);
        i060.setUAPFRN(this, 12);
        i220.setUAPFRN(this, 13);
        i245.setUAPFRN(this, 14);
        i250.setUAPFRN(this, 16);
        i300.setUAPFRN(this, 17);
        i090.setUAPFRN(this, 18);
        i091.setUAPFRN(this, 19);
        i270.setUAPFRN(this, 20);
        i550.setUAPFRN(this, 21);
        i310.setUAPFRN(this, 22);
        i500.setUAPFRN(this, 24);
        i280.setUAPFRN(this, 25);
        i131.setUAPFRN(this, 26);
        i210.setUAPFRN(this, 27);
        RE.setUAPFRN(this, 29);
        SP.setUAPFRN(this, 30);

    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief copy constructor
     *
     */
    public C010Ver1_1(final C010Ver1_1 other) {

        // copy the UAP
        m_uap.set(other.m_uap);

        setUAP();

        // SET_UAP_FIXED
        i010.setUAPFRN(this, 0);
        i000.setUAPFRN(this, 1);
        i020.setUAPFRN(this, 2);
        i140.setUAPFRN(this, 3);
        i041.setUAPFRN(this, 4);
        i040.setUAPFRN(this, 5);
        i042.setUAPFRN(this, 6);
        i200.setUAPFRN(this, 8);
        i202.setUAPFRN(this, 9);
        i161.setUAPFRN(this, 10);
        i170.setUAPFRN(this, 11);
        i060.setUAPFRN(this, 12);
        i220.setUAPFRN(this, 13);
        i245.setUAPFRN(this, 14);
        i250.setUAPFRN(this, 16);
        i300.setUAPFRN(this, 17);
        i090.setUAPFRN(this, 18);
        i091.setUAPFRN(this, 19);
        i270.setUAPFRN(this, 20);
        i550.setUAPFRN(this, 21);
        i310.setUAPFRN(this, 22);
        i500.setUAPFRN(this, 24);
        i280.setUAPFRN(this, 25);
        i131.setUAPFRN(this, 26);
        i210.setUAPFRN(this, 27);
        RE.setUAPFRN(this, 29);
        SP.setUAPFRN(this, 30);

        // copy the items
        i010.set(other.i010);
        i000.set(other.i000);
        i020.set(other.i020);
        i140.set(other.i140);
        i041.set(other.i041);
        i040.set(other.i040);
        i042.set(other.i042);
        i200.set(other.i200);
        i202.set(other.i202);
        i161.set(other.i161);
        i170.set(other.i170);
        i060.set(other.i060);
        i220.set(other.i220);
        i245.set(other.i245);
        i250.set(other.i250);
        i300.set(other.i300);
        i090.set(other.i090);
        i091.set(other.i091);
        i270.set(other.i270);
        i550.set(other.i550);
        i310.set(other.i310);
        i500.set(other.i500);
        i280.set(other.i280);
        i131.set(other.i131);
        i210.set(other.i210);
        RE.set(other.RE);
        SP.set(other.SP);

    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief assignment
     *
     */
    public C010Ver1_1 set(final C010Ver1_1 other) {

        if (this == other)
            return this;

        // copy the setUAP
        m_uap.set(other.m_uap);

        i010.set(other.i010);
        i000.set(other.i000);
        i020.set(other.i020);
        i140.set(other.i140);
        i041.set(other.i041);
        i040.set(other.i040);
        i042.set(other.i042);
        i200.set(other.i200);
        i202.set(other.i202);
        i161.set(other.i161);
        i170.set(other.i170);
        i060.set(other.i060);
        i220.set(other.i220);
        i245.set(other.i245);
        i250.set(other.i250);
        i300.set(other.i300);
        i090.set(other.i090);
        i091.set(other.i091);
        i270.set(other.i270);
        i550.set(other.i550);
        i310.set(other.i310);
        i500.set(other.i500);
        i280.set(other.i280);
        i131.set(other.i131);
        i210.set(other.i210);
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
    public int serialize(AtxjArrayOutputStream output_stream) {

        if (isEmpty())
            return 0; // no data available

        int marked_position = output_stream.count();

        if (m_uap.serialize(output_stream) < 0) {
            output_stream.rollback(marked_position);
            return -1;
        }

        for (UapBasedChild item : xxx) {
            if (item.serialize(output_stream) < 0) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is010Set()) {
            if (i010.seria@@lize(output_stream) < 0) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is000Set()) {
            if (i000.serialize(output_stream) < 0) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is020Set()) {
            if (i020.serialize(output_stream) < 0) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is140Set()) {
            if (i140.serialize(output_stream) < 0) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is041Set()) {
            if (i041.serialize(output_stream) < 0) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is040Set()) {
            if (i040.serialize(output_stream) < 0) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is042Set()) {
            if (i042.serialize(output_stream) < 0) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if (!isFX1Set())
            return (output_stream.count() - marked_position);

        if (is200Set()) {
            if (i200.serialize(output_stream) < 0) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is202Set()) {
            if (i202.serialize(output_stream) < 0) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is161Set()) {
            if (i161.serialize(output_stream) < 0) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is170Set()) {
            if (i170.serialize(output_stream) < 0) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is060Set()) {
            if (i060.serialize(output_stream) < 0) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is220Set()) {
            if (i220.serialize(output_stream) < 0) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is245Set()) {
            if (i245.serialize(output_stream) < 0) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if (!isFX2Set())
            return (output_stream.count() - marked_position);

        if (is250Set()) {
            if (i250.serialize(output_stream) < 0) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is300Set()) {
            if (i300.serialize(output_stream) < 0) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is090Set()) {
            if (i090.serialize(output_stream) < 0) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is091Set()) {
            if (i091.serialize(output_stream) < 0) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is270Set()) {
            if (i270.serialize(output_stream) < 0) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is550Set()) {
            if (i550.serialize(output_stream) < 0) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is310Set()) {
            if (i310.serialize(output_stream) < 0) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if (!isFX3Set())
            return (output_stream.count() - marked_position);

        if (is500Set()) {
            if (i500.serialize(output_stream) < 0) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is280Set()) {
            if (i280.serialize(output_stream) < 0) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is131Set()) {
            if (i131.serialize(output_stream) < 0) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is210Set()) {
            if (i210.serialize(output_stream) < 0) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if (isRESet()) {
            if (RE.serialize(output_stream) < 0) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if (isSPSet()) {
            if (SP.serialize(output_stream) < 0) {
                output_stream.rollback(marked_position);
                return -1;
            }
        }

        if (!isFX4Set())
            return (output_stream.count() - marked_position);

        return (output_stream.count() - marked_position);
    }

    //////////////////////////////////////////////////////////////////////////

    /**
     * @brief read the class data from an input string
     *
     * @param input_stream: string containing the input data
     *
     * @return
     *         >=0 : number of bytes red from the input stream
     *         -1 Overflow: reached the end of input string
     */
    public int unserialize(AtxjArrayInputStream input_stream) {

        int marked_position = input_stream.count();

        clear();

        if (m_uap.unserialize(input_stream) < 0) {
            input_stream.rollback(marked_position);
            return -1;
        }

        // unserialize all the remaining fields
        if (is010Set()) {
            if (i010.unserialize(input_stream) < 0) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is000Set()) {
            if (i000.unserialize(input_stream) < 0) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is020Set()) {
            if (i020.unserialize(input_stream) < 0) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is140Set()) {
            if (i140.unserialize(input_stream) < 0) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is041Set()) {
            if (i041.unserialize(input_stream) < 0) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is040Set()) {
            if (i040.unserialize(input_stream) < 0) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is042Set()) {
            if (i042.unserialize(input_stream) < 0) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if (!isFX1Set())
            return (input_stream.count() - marked_position);

        if (is200Set()) {
            if (i200.unserialize(input_stream) < 0) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is202Set()) {
            if (i202.unserialize(input_stream) < 0) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is161Set()) {
            if (i161.unserialize(input_stream) < 0) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is170Set()) {
            if (i170.unserialize(input_stream) < 0) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is060Set()) {
            if (i060.unserialize(input_stream) < 0) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is220Set()) {
            if (i220.unserialize(input_stream) < 0) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is245Set()) {
            if (i245.unserialize(input_stream) < 0) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if (!isFX2Set())
            return (input_stream.count() - marked_position);

        if (is250Set()) {
            if (i250.unserialize(input_stream) < 0) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is300Set()) {
            if (i300.unserialize(input_stream) < 0) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is090Set()) {
            if (i090.unserialize(input_stream) < 0) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is091Set()) {
            if (i091.unserialize(input_stream) < 0) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is270Set()) {
            if (i270.unserialize(input_stream) < 0) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is550Set()) {
            if (i550.unserialize(input_stream) < 0) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is310Set()) {
            if (i310.unserialize(input_stream) < 0) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if (!isFX3Set())
            return (input_stream.count() - marked_position);

        if (is500Set()) {
            if (i500.unserialize(input_stream) < 0) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is280Set()) {
            if (i280.unserialize(input_stream) < 0) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is131Set()) {
            if (i131.unserialize(input_stream) < 0) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if (is210Set()) {
            if (i210.unserialize(input_stream) < 0) {
                input_stream.rollback(marked_position);
                return -1;
            }
        }

        if (isRESet())
            if (RE.unserialize(input_stream) < 0)
                return -1;

        if (isSPSet())
            if (SP.unserialize(input_stream) < 0)
                return -1;

        if (!isFX4Set())
            return (input_stream.count() - marked_position);

        // return the number of consumed octets
        return (input_stream.count() - marked_position);
    }

    //////////////////////////////////////////////////////////////////////////
    /**
     * @brief clear the data of the object
     *
     */
    public void clear() {
        // clear all the field of the object
        i010.clear();
        i000.clear();
        i020.clear();
        i140.clear();
        i041.clear();
        i040.clear();
        i042.clear();
        i200.clear();
        i202.clear();
        i161.clear();
        i170.clear();
        i060.clear();
        i220.clear();
        i245.clear();
        i250.clear();
        i300.clear();
        i090.clear();
        i091.clear();
        i270.clear();
        i550.clear();
        i310.clear();
        i500.clear();
        i280.clear();
        i131.clear();
        i210.clear();
        RE.clear();
        SP.clear();

    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief checks if the category is empty (no data written)
     *
     * @return
     *         1 Empty item (never written)
     *         0
     */
    public boolean isEmpty() {
        return m_uap.isEmpty();
    }

    //////////////////////////////////////////////////////////////

    public int setUAP() {
        if (m_parent != null) {
            if (m_uap.isEmpty())
                m_parent.resetFRN(m_frn);
            else
                m_parent.setFRN(m_frn);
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

    /**
     * @brief return frn (Field Reference Number) of this data item
     */
    @Override
    public int getFRN() {
        return m_frn;
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief set the position frn in the UAP owned by the parent
     *
     * @param frn position in the UAP
     */
    @Override
    public void setFRN(int frn) {
        if (m_uap.isEmpty() && m_parent != null)
            m_parent.setFRN(m_frn);

        m_uap.setPosition(frn);
    }

    //////////////////////////////////////////////////////////////

    /**
     * @brief reset the position frn in the UAP owned by the parent
     *
     * @param parent reference to the CUAPBasedParent object
     * @param frn    position in the UAP for this child
     */
    @Override
    public void resetFRN(int frn) {
        m_uap.resetPosition(frn);

        if (m_uap.isEmpty() && m_parent != null)
            m_parent.resetFRN(m_frn);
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
        return (m_uap.getPosition(frn) != 0);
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
     * @return: in Cat 21 Version 1.18 returns "Cat 21 Ver 1.18"
     */
    String getCategoryAndVersion() {
        return m_category_and_version;
    }

    boolean is010Set() {
        return (m_uap.getPosition(0) != 0);
    }

    boolean is000Set() {
        return (m_uap.getPosition(1) != 0);
    }

    boolean is020Set() {
        return (m_uap.getPosition(2) != 0);
    }

    boolean is140Set() {
        return (m_uap.getPosition(3) != 0);
    }

    boolean is041Set() {
        return (m_uap.getPosition(4) != 0);
    }

    boolean is040Set() {
        return (m_uap.getPosition(5) != 0);
    }

    boolean is042Set() {
        return (m_uap.getPosition(6) != 0);
    }

    boolean isFX1Set() {
        return (m_uap.getPosition(7) != 0);
    }

    boolean is200Set() {
        return (m_uap.getPosition(8) != 0);
    }

    boolean is202Set() {
        return (m_uap.getPosition(9) != 0);
    }

    boolean is161Set() {
        return (m_uap.getPosition(10) != 0);
    }

    boolean is170Set() {
        return (m_uap.getPosition(11) != 0);
    }

    boolean is060Set() {
        return (m_uap.getPosition(12) != 0);
    }

    boolean is220Set() {
        return (m_uap.getPosition(13) != 0);
    }

    boolean is245Set() {
        return (m_uap.getPosition(14) != 0);
    }

    boolean isFX2Set() {
        return (m_uap.getPosition(15) != 0);
    }

    boolean is250Set() {
        return (m_uap.getPosition(16) != 0);
    }

    boolean is300Set() {
        return (m_uap.getPosition(17) != 0);
    }

    boolean is090Set() {
        return (m_uap.getPosition(18) != 0);
    }

    boolean is091Set() {
        return (m_uap.getPosition(19) != 0);
    }

    boolean is270Set() {
        return (m_uap.getPosition(20) != 0);
    }

    boolean is550Set() {
        return (m_uap.getPosition(21) != 0);
    }

    boolean is310Set() {
        return (m_uap.getPosition(22) != 0);
    }

    boolean isFX3Set() {
        return (m_uap.getPosition(23) != 0);
    }

    boolean is500Set() {
        return (m_uap.getPosition(24) != 0);
    }

    boolean is280Set() {
        return (m_uap.getPosition(25) != 0);
    }

    boolean is131Set() {
        return (m_uap.getPosition(26) != 0);
    }

    boolean is210Set() {
        return (m_uap.getPosition(27) != 0);
    }

    boolean isRESet() {
        return (m_uap.getPosition(29) != 0);
    }

    boolean isSPSet() {
        return (m_uap.getPosition(30) != 0);
    }

    boolean isFX4Set() {
        return (m_uap.getPosition(31) != 0);
    }

}

```


#### Short summary: 

empty definition using pc, found symbol in pc: atxj/categories/C010Ver1_1/Ci010_010_DataSourceIdentifier#serialize().