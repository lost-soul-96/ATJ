
package atxj.categories.C010Ver1_1;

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

    final Vector<DataItemAndUapIndex> dataItems = new Vector<>(List.of( new DataItemAndUapIndex(i010, 0),new DataItemAndUapIndex(i000, 1),
        new DataItemAndUapIndex(i020, 2),new DataItemAndUapIndex(i140, 3),new DataItemAndUapIndex(i041, 4),new DataItemAndUapIndex(i040, 5),
        new DataItemAndUapIndex(i042, 6),new DataItemAndUapIndex(i200, 8),new DataItemAndUapIndex(i202, 9),new DataItemAndUapIndex(i161, 10),
        new DataItemAndUapIndex(i170, 11),new DataItemAndUapIndex(i060, 12),new DataItemAndUapIndex(i220, 13),new DataItemAndUapIndex(i245, 14),
        new DataItemAndUapIndex(i250, 16),new DataItemAndUapIndex(i300, 17),new DataItemAndUapIndex(i090, 18),new DataItemAndUapIndex(i091, 19),
        new DataItemAndUapIndex(i270, 20),new DataItemAndUapIndex(i550, 21),new DataItemAndUapIndex(i310, 22),new DataItemAndUapIndex(i500, 24),
        new DataItemAndUapIndex(i280, 25),new DataItemAndUapIndex(i131, 26),new DataItemAndUapIndex(i210, 27),new DataItemAndUapIndex(RE, 29),
        new DataItemAndUapIndex(SP, 30)
                                                                      ));

    //////////////////////////////////////////////////////////////////////////
    /**
     * @brief class constructor
     *
     */
    public C010Ver1_1() {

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
    public C010Ver1_1( final C010Ver1_1 other ) {

        // copy the UAP
        m_uap.set(other.m_uap);

        setUAP();

        // SET_UAP_FIXED
        for (DataItemAndUapIndex item : dataItems) {
            item.dataItem.setUAPFRN(this, item.uapIndex);
        }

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
    public C010Ver1_1 set( final C010Ver1_1 other ) {

        if ( this == other )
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

    public boolean is000Set() {
        return (m_uap.getPosition(1) != 0);
    }

    public boolean is020Set() {
        return (m_uap.getPosition(2) != 0);
    }

    public boolean is140Set() {
        return (m_uap.getPosition(3) != 0);
    }

    public boolean is041Set() {
        return (m_uap.getPosition(4) != 0);
    }

    public boolean is040Set() {
        return (m_uap.getPosition(5) != 0);
    }

    public boolean is042Set() {
        return (m_uap.getPosition(6) != 0);
    }

    public boolean isFX1Set() {
        return (m_uap.getPosition(7 ) != 0);
    }

    public boolean is200Set() {
        return (m_uap.getPosition(8) != 0);
    }

    public boolean is202Set() {
        return (m_uap.getPosition(9) != 0);
    }

    public boolean is161Set() {
        return (m_uap.getPosition(10) != 0);
    }

    public boolean is170Set() {
        return (m_uap.getPosition(11) != 0);
    }

    public boolean is060Set() {
        return (m_uap.getPosition(12) != 0);
    }

    public boolean is220Set() {
        return (m_uap.getPosition(13) != 0);
    }

    public boolean is245Set() {
        return (m_uap.getPosition(14) != 0);
    }

    public boolean isFX2Set() {
        return (m_uap.getPosition(15 ) != 0);
    }

    public boolean is250Set() {
        return (m_uap.getPosition(16) != 0);
    }

    public boolean is300Set() {
        return (m_uap.getPosition(17) != 0);
    }

    public boolean is090Set() {
        return (m_uap.getPosition(18) != 0);
    }

    public boolean is091Set() {
        return (m_uap.getPosition(19) != 0);
    }

    public boolean is270Set() {
        return (m_uap.getPosition(20) != 0);
    }

    public boolean is550Set() {
        return (m_uap.getPosition(21) != 0);
    }

    public boolean is310Set() {
        return (m_uap.getPosition(22) != 0);
    }

    public boolean isFX3Set() {
        return (m_uap.getPosition(23 ) != 0);
    }

    public boolean is500Set() {
        return (m_uap.getPosition(24) != 0);
    }

    public boolean is280Set() {
        return (m_uap.getPosition(25) != 0);
    }

    public boolean is131Set() {
        return (m_uap.getPosition(26) != 0);
    }

    public boolean is210Set() {
        return (m_uap.getPosition(27) != 0);
    }

    public boolean isRESet() {
        return (m_uap.getPosition(29) != 0);
    }

    public boolean isSPSet() {
        return (m_uap.getPosition(30) != 0);
    }

    public boolean isFX4Set() {
        return (m_uap.getPosition(31 ) != 0);
    }

}
