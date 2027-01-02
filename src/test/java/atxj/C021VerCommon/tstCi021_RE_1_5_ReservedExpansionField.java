// TYPE: Compound

package atxj.C021VerCommon;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import atxj.categories.C021VerCommon.Ci021_RE_1_5_ReservedExpansionField;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.Uap;
import atxj.common.CompoundDataItem;
import atxj.utils.utils;

public class tstCi021_RE_1_5_ReservedExpansionField extends CompoundDataItem<Ci021_RE_1_5_ReservedExpansionField> {

    protected Uap m_uap = new Uap(72);

    protected byte[] m_string;
    protected byte[] m_zeroed_string;

    int m_sp = 0;

    AtxjArrayOutputStream m_serial = new AtxjArrayOutputStream(1000);

    tstCi021_RE_1_5_ReservedExpansionField() {
        super(Ci021_RE_1_5_ReservedExpansionField.EXPLICIT);
        m_string = new byte[255];
        Arrays.fill(m_string, (byte) 255);

        m_zeroed_string = new byte[255];
    }

    // Class members declared here can be used by all tests in the test suite
    // for Foo.
    @Override
    public void setFRN(int frn) {
        m_uap.setPosition(frn);
    }

    @Override
    public void resetFRN(int frn) {
        m_uap.resetPosition(frn);
    }

    @Override
    public boolean isUAPSet(int frn) {
        return (m_uap.getPosition(frn) != 0);
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("empty method")
    public void emptyTest() {

        // check that the empty item can not be serialized
        final Ci021_RE_1_5_ReservedExpansionField item = new Ci021_RE_1_5_ReservedExpansionField();

        item.setUAPFRN( this, 5 );

        // check the UAP: empty
        assertEquals( m_uap.isEmpty(), true );
        // check the item: empty
        assertEquals( item.isEmpty(), true );

        // check the item: empty
        assertEquals(item.isEmpty(), true);

        AtxjArrayOutputStream str = new AtxjArrayOutputStream(100);
        int len = item.serialize( str );

        // check that the returned length is 0
        assertEquals( len, 0 );

        // check that the item is still empty
        assertEquals(item.isEmpty(), true);

        // check the UAP: empty
        assertEquals( m_uap.isEmpty(), true );

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("set/get methods")
    public void setGetTest() {
        // TEST 1
        // verify that after filling one field of the item the others remain set to 0
        final Ci021_RE_1_5_ReservedExpansionField item = new Ci021_RE_1_5_ReservedExpansionField();
        assertEquals( item.isEmpty(), true );
        item.setUAP();
        this.setFRN(5);
        item.setUAPFRN( this, 5 );
        item.setUAP();

        // TEST 1
// test for the BPS field
        item.BPS.setBPS(4095);
        assertEquals(item.isEmpty(), false);
// check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals( utils.byteArray2HexString( m_serial.toByteArray() ), "04 80 0f ff" );
        assertEquals(item.SelH.isEmpty(), true);
        assertEquals(item.NAV.isEmpty(), true);
        assertEquals(item.GAO.isEmpty(), true);
        assertEquals(item.SGV.isEmpty(), true);
        assertEquals(item.STA.isEmpty(), true);
        assertEquals(item.TNH.isEmpty(), true);
        assertEquals(item.MES.isEmpty(), true);

// clean up the field item
        item.BPS.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// End test for the BPS field

// test for the SelH field
        item.SelH.setHRD(1);
        item.SelH.setStat(1);
        item.SelH.setSelH(511);
        assertEquals(item.isEmpty(), false);
// check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals( utils.byteArray2HexString( m_serial.toByteArray() ), "04 40 0d ff" );
        assertEquals(item.BPS.isEmpty(), true);
        assertEquals(item.NAV.isEmpty(), true);
        assertEquals(item.GAO.isEmpty(), true);
        assertEquals(item.SGV.isEmpty(), true);
        assertEquals(item.STA.isEmpty(), true);
        assertEquals(item.TNH.isEmpty(), true);
        assertEquals(item.MES.isEmpty(), true);

// clean up the field item
        item.SelH.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// End test for the SelH field

// test for the NAV field
        item.NAV.setAP(1);
        item.NAV.setVN(1);
        item.NAV.setAH(1);
        item.NAV.setAM(1);
        assertEquals(item.isEmpty(), false);
// check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals( utils.byteArray2HexString( m_serial.toByteArray() ), "03 20 f0" );
        assertEquals(item.BPS.isEmpty(), true);
        assertEquals(item.SelH.isEmpty(), true);
        assertEquals(item.GAO.isEmpty(), true);
        assertEquals(item.SGV.isEmpty(), true);
        assertEquals(item.STA.isEmpty(), true);
        assertEquals(item.TNH.isEmpty(), true);
        assertEquals(item.MES.isEmpty(), true);

// clean up the field item
        item.NAV.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// End test for the NAV field

// test for the GAO field
        item.GAO.setGAO(255);
        assertEquals(item.isEmpty(), false);
// check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals( utils.byteArray2HexString( m_serial.toByteArray() ), "03 10 ff" );
        assertEquals(item.BPS.isEmpty(), true);
        assertEquals(item.SelH.isEmpty(), true);
        assertEquals(item.NAV.isEmpty(), true);
        assertEquals(item.SGV.isEmpty(), true);
        assertEquals(item.STA.isEmpty(), true);
        assertEquals(item.TNH.isEmpty(), true);
        assertEquals(item.MES.isEmpty(), true);

// clean up the field item
        item.GAO.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// End test for the GAO field

// test for the SGV field
        item.SGV.setSTP(1);
        item.SGV.setHTS(1);
        item.SGV.setHTT(1);
        item.SGV.setHRD(1);
        item.SGV.setGSS(2047);
        item.SGV.setHGT(127);
        assertEquals(item.isEmpty(), false);
// check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals( utils.byteArray2HexString( m_serial.toByteArray() ), "05 08 ff ff fe" );
        assertEquals(item.BPS.isEmpty(), true);
        assertEquals(item.SelH.isEmpty(), true);
        assertEquals(item.NAV.isEmpty(), true);
        assertEquals(item.GAO.isEmpty(), true);
        assertEquals(item.STA.isEmpty(), true);
        assertEquals(item.TNH.isEmpty(), true);
        assertEquals(item.MES.isEmpty(), true);

// clean up the field item
        item.SGV.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// End test for the SGV field

// test for the STA field
        item.STA.setES(1);
        item.STA.setUAT(1);
        item.STA.setRceEp(1);
        item.STA.setRceValue(3);
        item.STA.setRrlEp(1);
        item.STA.setRrlValue(1);
        item.STA.setPs3Ep(1);
        item.STA.setPs3Value(7);
        item.STA.setTpwEp(1);
        item.STA.setTwpValue(3);
        item.STA.setTsiEp(1);
        item.STA.setTsiValue(3);
        item.STA.setMuoEp(1);
        item.STA.setMuoValue(1);
        item.STA.setRwcEp(1);
        item.STA.setRwcValue(1);
        item.STA.setDaaEp(1);
        item.STA.setDaaValue(3);
        item.STA.setDf17caEp(1);
        item.STA.setDf17caValue(7);
        item.STA.setSvhEp(1);
        item.STA.setSvhValue(3);
        item.STA.setCatcEp(1);
        item.STA.setCatcValue(7);
        item.STA.setTaoEp(1);
        item.STA.setTaoValue(31);
        assertEquals(item.isEmpty(), false);
// check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals( utils.byteArray2HexString( m_serial.toByteArray() ), "08 04 ff ff ff ff ff fc" );
        assertEquals(item.BPS.isEmpty(), true);
        assertEquals(item.SelH.isEmpty(), true);
        assertEquals(item.NAV.isEmpty(), true);
        assertEquals(item.GAO.isEmpty(), true);
        assertEquals(item.SGV.isEmpty(), true);
        assertEquals(item.TNH.isEmpty(), true);
        assertEquals(item.MES.isEmpty(), true);

// clean up the field item
        item.STA.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// End test for the STA field

// test for the TNH field
        item.TNH.setTNH(65535);
        assertEquals(item.isEmpty(), false);
// check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals( utils.byteArray2HexString( m_serial.toByteArray() ), "04 02 ff ff" );
        assertEquals(item.BPS.isEmpty(), true);
        assertEquals(item.SelH.isEmpty(), true);
        assertEquals(item.NAV.isEmpty(), true);
        assertEquals(item.GAO.isEmpty(), true);
        assertEquals(item.SGV.isEmpty(), true);
        assertEquals(item.STA.isEmpty(), true);
        assertEquals(item.MES.isEmpty(), true);

// clean up the field item
        item.TNH.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// End test for the TNH field

// test for the MES field
        item.MES.SUM.setM5(1);
        item.MES.SUM.setID(1);
        item.MES.SUM.setDA(1);
        item.MES.SUM.setM1(1);
        item.MES.SUM.setM2(1);
        item.MES.SUM.setM3(1);
        item.MES.SUM.setMC(1);
        item.MES.SUM.setPO(1);
        item.MES.PNO.setPIN(16383);
        item.MES.PNO.setNO(2047);
        item.MES.EM1.setV(1);
        item.MES.EM1.setL(1);
        item.MES.EM1.setEM1(4095);
        item.MES.XP.setXP(1);
        item.MES.XP.setX5(1);
        item.MES.XP.setXC(1);
        item.MES.XP.setX3(1);
        item.MES.XP.setX2(1);
        item.MES.XP.setX1(1);
        item.MES.FOM.setFOM(31);
        item.MES.M2.setV(1);
        item.MES.M2.setL(1);
        item.MES.M2.setM2(4095);
        assertEquals(item.isEmpty(), false);
// check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals( utils.byteArray2HexString( m_serial.toByteArray() ), "0e 01 fc ff 3f ff 07 ff af ff 3f 1f af ff" );
        assertEquals(item.BPS.isEmpty(), true);
        assertEquals(item.SelH.isEmpty(), true);
        assertEquals(item.NAV.isEmpty(), true);
        assertEquals(item.GAO.isEmpty(), true);
        assertEquals(item.SGV.isEmpty(), true);
        assertEquals(item.STA.isEmpty(), true);
        assertEquals(item.TNH.isEmpty(), true);

// clean up the field item
        item.MES.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// End test for the MES field

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("uap methods")
    public void uapTest() {
        // TEST 2
        // 1. verify that as setting a single field of the item the UAP is filled in
        // 2. each time the item is cleaned up, the UAP becomes empty
        final Ci021_RE_1_5_ReservedExpansionField item = new Ci021_RE_1_5_ReservedExpansionField();

        // Link the item to the UAP
        item.setUAPFRN( this, 5 );
        // Verify that the item is empty
        assertEquals( item.isEmpty(), true );
        // Verify that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );

        // TEST 2
// load the BPS field
        item.BPS.setBPS(4095);
// verify that now the UAP is not empty
        assertEquals( m_uap.to_string(), "00000100" );
// clean up the field item
        item.BPS.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// verify that the UAP is empty
        assertTrue( m_uap.to_string().isEmpty() == true );
// End test for the BPS field

// load the SelH field
        item.SelH.setHRD(1);
        item.SelH.setStat(1);
        item.SelH.setSelH(511);
// verify that now the UAP is not empty
        assertEquals( m_uap.to_string(), "00000100" );
// clean up the field item
        item.SelH.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// verify that the UAP is empty
        assertTrue( m_uap.to_string().isEmpty() == true );
// End test for the SelH field

// load the NAV field
        item.NAV.setAP(1);
        item.NAV.setVN(1);
        item.NAV.setAH(1);
        item.NAV.setAM(1);
// verify that now the UAP is not empty
        assertEquals( m_uap.to_string(), "00000100" );
// clean up the field item
        item.NAV.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// verify that the UAP is empty
        assertTrue( m_uap.to_string().isEmpty() == true );
// End test for the NAV field

// load the GAO field
        item.GAO.setGAO(255);
// verify that now the UAP is not empty
        assertEquals( m_uap.to_string(), "00000100" );
// clean up the field item
        item.GAO.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// verify that the UAP is empty
        assertTrue( m_uap.to_string().isEmpty() == true );
// End test for the GAO field

// load the SGV field
        item.SGV.setSTP(1);
        item.SGV.setHTS(1);
        item.SGV.setHTT(1);
        item.SGV.setHRD(1);
        item.SGV.setGSS(2047);
        item.SGV.setHGT(127);
// verify that now the UAP is not empty
        assertEquals( m_uap.to_string(), "00000100" );
// clean up the field item
        item.SGV.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// verify that the UAP is empty
        assertTrue( m_uap.to_string().isEmpty() == true );
// End test for the SGV field

// load the STA field
        item.STA.setES(1);
        item.STA.setUAT(1);
        item.STA.setRceEp(1);
        item.STA.setRceValue(3);
        item.STA.setRrlEp(1);
        item.STA.setRrlValue(1);
        item.STA.setPs3Ep(1);
        item.STA.setPs3Value(7);
        item.STA.setTpwEp(1);
        item.STA.setTwpValue(3);
        item.STA.setTsiEp(1);
        item.STA.setTsiValue(3);
        item.STA.setMuoEp(1);
        item.STA.setMuoValue(1);
        item.STA.setRwcEp(1);
        item.STA.setRwcValue(1);
        item.STA.setDaaEp(1);
        item.STA.setDaaValue(3);
        item.STA.setDf17caEp(1);
        item.STA.setDf17caValue(7);
        item.STA.setSvhEp(1);
        item.STA.setSvhValue(3);
        item.STA.setCatcEp(1);
        item.STA.setCatcValue(7);
        item.STA.setTaoEp(1);
        item.STA.setTaoValue(31);
// verify that now the UAP is not empty
        assertEquals( m_uap.to_string(), "00000100" );
// clean up the field item
        item.STA.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// verify that the UAP is empty
        assertTrue( m_uap.to_string().isEmpty() == true );
// End test for the STA field

// load the TNH field
        item.TNH.setTNH(65535);
// verify that now the UAP is not empty
        assertEquals( m_uap.to_string(), "00000100" );
// clean up the field item
        item.TNH.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// verify that the UAP is empty
        assertTrue( m_uap.to_string().isEmpty() == true );
// End test for the TNH field

// load the MES field
        item.MES.SUM.setM5(1);
        item.MES.SUM.setID(1);
        item.MES.SUM.setDA(1);
        item.MES.SUM.setM1(1);
        item.MES.SUM.setM2(1);
        item.MES.SUM.setM3(1);
        item.MES.SUM.setMC(1);
        item.MES.SUM.setPO(1);
        item.MES.PNO.setPIN(16383);
        item.MES.PNO.setNO(2047);
        item.MES.EM1.setV(1);
        item.MES.EM1.setL(1);
        item.MES.EM1.setEM1(4095);
        item.MES.XP.setXP(1);
        item.MES.XP.setX5(1);
        item.MES.XP.setXC(1);
        item.MES.XP.setX3(1);
        item.MES.XP.setX2(1);
        item.MES.XP.setX1(1);
        item.MES.FOM.setFOM(31);
        item.MES.M2.setV(1);
        item.MES.M2.setL(1);
        item.MES.M2.setM2(4095);
// verify that now the UAP is not empty
        assertEquals( m_uap.to_string(), "00000100" );
// clean up the field item
        item.MES.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// verify that the UAP is empty
        assertTrue( m_uap.to_string().isEmpty() == true );
// End test for the MES field

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("serialize methods")
    public void serializeTest() {
        // TEST 3
        final Ci021_RE_1_5_ReservedExpansionField item_src = new Ci021_RE_1_5_ReservedExpansionField();

        final Ci021_RE_1_5_ReservedExpansionField item_dst = new Ci021_RE_1_5_ReservedExpansionField();
        item_src.setUAPFRN( this, 5 );
        assertEquals( item_src.isEmpty(), true );
        assertEquals( m_uap.isEmpty(), true );

        AtxjArrayInputStream atxjStream;

        // TEST 3
// upload the BPS field
        item_src.BPS.setBPS(4095);
// upload the SelH field
        item_src.SelH.setHRD(1);
        item_src.SelH.setStat(1);
        item_src.SelH.setSelH(511);
// upload the NAV field
        item_src.NAV.setAP(1);
        item_src.NAV.setVN(1);
        item_src.NAV.setAH(1);
        item_src.NAV.setAM(1);
// upload the GAO field
        item_src.GAO.setGAO(255);
// upload the SGV field
        item_src.SGV.setSTP(1);
        item_src.SGV.setHTS(1);
        item_src.SGV.setHTT(1);
        item_src.SGV.setHRD(1);
        item_src.SGV.setGSS(2047);
        item_src.SGV.setHGT(127);
// upload the STA field
        item_src.STA.setES(1);
        item_src.STA.setUAT(1);
        item_src.STA.setRceEp(1);
        item_src.STA.setRceValue(3);
        item_src.STA.setRrlEp(1);
        item_src.STA.setRrlValue(1);
        item_src.STA.setPs3Ep(1);
        item_src.STA.setPs3Value(7);
        item_src.STA.setTpwEp(1);
        item_src.STA.setTwpValue(3);
        item_src.STA.setTsiEp(1);
        item_src.STA.setTsiValue(3);
        item_src.STA.setMuoEp(1);
        item_src.STA.setMuoValue(1);
        item_src.STA.setRwcEp(1);
        item_src.STA.setRwcValue(1);
        item_src.STA.setDaaEp(1);
        item_src.STA.setDaaValue(3);
        item_src.STA.setDf17caEp(1);
        item_src.STA.setDf17caValue(7);
        item_src.STA.setSvhEp(1);
        item_src.STA.setSvhValue(3);
        item_src.STA.setCatcEp(1);
        item_src.STA.setCatcValue(7);
        item_src.STA.setTaoEp(1);
        item_src.STA.setTaoValue(31);
// upload the TNH field
        item_src.TNH.setTNH(65535);
// upload the MES field
        item_src.MES.SUM.setM5(1);
        item_src.MES.SUM.setID(1);
        item_src.MES.SUM.setDA(1);
        item_src.MES.SUM.setM1(1);
        item_src.MES.SUM.setM2(1);
        item_src.MES.SUM.setM3(1);
        item_src.MES.SUM.setMC(1);
        item_src.MES.SUM.setPO(1);
        item_src.MES.PNO.setPIN(16383);
        item_src.MES.PNO.setNO(2047);
        item_src.MES.EM1.setV(1);
        item_src.MES.EM1.setL(1);
        item_src.MES.EM1.setEM1(4095);
        item_src.MES.XP.setXP(1);
        item_src.MES.XP.setX5(1);
        item_src.MES.XP.setXC(1);
        item_src.MES.XP.setX3(1);
        item_src.MES.XP.setX2(1);
        item_src.MES.XP.setX1(1);
        item_src.MES.FOM.setFOM(31);
        item_src.MES.M2.setV(1);
        item_src.MES.M2.setL(1);
        item_src.MES.M2.setM2(4095);
// serialize item_src
        m_serial.reset();
        item_src.serialize(m_serial);

// unserialize item_dst
        atxjStream = new AtxjArrayInputStream(m_serial.toByteArray());
        item_dst.unserialize( atxjStream );

        assertEquals(item_src.BPS.getSpare1(), item_dst.BPS.getSpare1() );
        assertEquals(item_src.BPS.getBPS(), item_dst.BPS.getBPS() );
        assertEquals(item_src.SelH.getSpare2(), item_dst.SelH.getSpare2() );
        assertEquals(item_src.SelH.getHRD(), item_dst.SelH.getHRD() );
        assertEquals(item_src.SelH.getStat(), item_dst.SelH.getStat() );
        assertEquals(item_src.SelH.getSelH(), item_dst.SelH.getSelH() );
        assertEquals(item_src.NAV.getAP(), item_dst.NAV.getAP() );
        assertEquals(item_src.NAV.getVN(), item_dst.NAV.getVN() );
        assertEquals(item_src.NAV.getAH(), item_dst.NAV.getAH() );
        assertEquals(item_src.NAV.getAM(), item_dst.NAV.getAM() );
        assertEquals(item_src.NAV.getSpare3(), item_dst.NAV.getSpare3() );
        assertEquals(item_src.GAO.getGAO(), item_dst.GAO.getGAO() );
        assertEquals(item_src.SGV.getSTP(), item_dst.SGV.getSTP() );
        assertEquals(item_src.SGV.getHTS(), item_dst.SGV.getHTS() );
        assertEquals(item_src.SGV.getHTT(), item_dst.SGV.getHTT() );
        assertEquals(item_src.SGV.getHRD(), item_dst.SGV.getHRD() );
        assertEquals(item_src.SGV.getGSS(), item_dst.SGV.getGSS() );
        assertEquals(item_src.SGV.isFX1Set(), item_dst.SGV.isFX1Set() );
        assertEquals(item_src.SGV.getHGT(), item_dst.SGV.getHGT() );
        assertEquals(item_src.SGV.isFX2Set(), item_dst.SGV.isFX2Set() );
        assertEquals(item_src.STA.getES(), item_dst.STA.getES() );
        assertEquals(item_src.STA.getUAT(), item_dst.STA.getUAT() );
        assertEquals(item_src.STA.getRceEp(), item_dst.STA.getRceEp() );
        assertEquals(item_src.STA.getRceValue(), item_dst.STA.getRceValue() );
        assertEquals(item_src.STA.getRrlEp(), item_dst.STA.getRrlEp() );
        assertEquals(item_src.STA.getRrlValue(), item_dst.STA.getRrlValue() );
        assertEquals(item_src.STA.isFX1Set(), item_dst.STA.isFX1Set() );
        assertEquals(item_src.STA.getPs3Ep(), item_dst.STA.getPs3Ep() );
        assertEquals(item_src.STA.getPs3Value(), item_dst.STA.getPs3Value() );
        assertEquals(item_src.STA.getTpwEp(), item_dst.STA.getTpwEp() );
        assertEquals(item_src.STA.getTwpValue(), item_dst.STA.getTwpValue() );
        assertEquals(item_src.STA.isFX2Set(), item_dst.STA.isFX2Set() );
        assertEquals(item_src.STA.getTsiEp(), item_dst.STA.getTsiEp() );
        assertEquals(item_src.STA.getTsiValue(), item_dst.STA.getTsiValue() );
        assertEquals(item_src.STA.getMuoEp(), item_dst.STA.getMuoEp() );
        assertEquals(item_src.STA.getMuoValue(), item_dst.STA.getMuoValue() );
        assertEquals(item_src.STA.getRwcEp(), item_dst.STA.getRwcEp() );
        assertEquals(item_src.STA.getRwcValue(), item_dst.STA.getRwcValue() );
        assertEquals(item_src.STA.isFX3Set(), item_dst.STA.isFX3Set() );
        assertEquals(item_src.STA.getDaaEp(), item_dst.STA.getDaaEp() );
        assertEquals(item_src.STA.getDaaValue(), item_dst.STA.getDaaValue() );
        assertEquals(item_src.STA.getDf17caEp(), item_dst.STA.getDf17caEp() );
        assertEquals(item_src.STA.getDf17caValue(), item_dst.STA.getDf17caValue() );
        assertEquals(item_src.STA.isFX4Set(), item_dst.STA.isFX4Set() );
        assertEquals(item_src.STA.getSvhEp(), item_dst.STA.getSvhEp() );
        assertEquals(item_src.STA.getSvhValue(), item_dst.STA.getSvhValue() );
        assertEquals(item_src.STA.getCatcEp(), item_dst.STA.getCatcEp() );
        assertEquals(item_src.STA.getCatcValue(), item_dst.STA.getCatcValue() );
        assertEquals(item_src.STA.isFX5Set(), item_dst.STA.isFX5Set() );
        assertEquals(item_src.STA.getTaoEp(), item_dst.STA.getTaoEp() );
        assertEquals(item_src.STA.getTaoValue(), item_dst.STA.getTaoValue() );
        assertEquals(item_src.STA.getSpare1(), item_dst.STA.getSpare1() );
        assertEquals(item_src.STA.isFX6Set(), item_dst.STA.isFX6Set() );
        assertEquals(item_src.TNH.getTNH(), item_dst.TNH.getTNH() );
        assertEquals(item_src.isBPSSet(), item_dst.isBPSSet() );
        assertEquals(item_src.isSelHSet(), item_dst.isSelHSet() );
        assertEquals(item_src.isNAVSet(), item_dst.isNAVSet() );
        assertEquals(item_src.isGAOSet(), item_dst.isGAOSet() );
        assertEquals(item_src.isSGVSet(), item_dst.isSGVSet() );
        assertEquals(item_src.isSTASet(), item_dst.isSTASet() );
        assertEquals(item_src.isTNHSet(), item_dst.isTNHSet() );
        assertEquals(item_src.isMESSet(), item_dst.isMESSet() );

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("unserialize methods")
    public void unserializeTest() {
        // TEST 5
        // Verify that an assigned item does not inherit the capability
        // of setting the UAP of the source item

        // check that the UAP is empty
        assertTrue( m_uap.to_string().isEmpty() );

        final Ci021_RE_1_5_ReservedExpansionField item_src = new Ci021_RE_1_5_ReservedExpansionField();
        this.setFRN(17);
        // link the uap to the item
        item_src.setUAPFRN( this, 17 );

        // set the item
        // upload the BPS field
        item_src.BPS.setBPS(4095);
// upload the SelH field
        item_src.SelH.setHRD(1);
        item_src.SelH.setStat(1);
        item_src.SelH.setSelH(511);
// upload the NAV field
        item_src.NAV.setAP(1);
        item_src.NAV.setVN(1);
        item_src.NAV.setAH(1);
        item_src.NAV.setAM(1);
// upload the GAO field
        item_src.GAO.setGAO(255);
// upload the SGV field
        item_src.SGV.setSTP(1);
        item_src.SGV.setHTS(1);
        item_src.SGV.setHTT(1);
        item_src.SGV.setHRD(1);
        item_src.SGV.setGSS(2047);
        item_src.SGV.setHGT(127);
// upload the STA field
        item_src.STA.setES(1);
        item_src.STA.setUAT(1);
        item_src.STA.setRceEp(1);
        item_src.STA.setRceValue(3);
        item_src.STA.setRrlEp(1);
        item_src.STA.setRrlValue(1);
        item_src.STA.setPs3Ep(1);
        item_src.STA.setPs3Value(7);
        item_src.STA.setTpwEp(1);
        item_src.STA.setTwpValue(3);
        item_src.STA.setTsiEp(1);
        item_src.STA.setTsiValue(3);
        item_src.STA.setMuoEp(1);
        item_src.STA.setMuoValue(1);
        item_src.STA.setRwcEp(1);
        item_src.STA.setRwcValue(1);
        item_src.STA.setDaaEp(1);
        item_src.STA.setDaaValue(3);
        item_src.STA.setDf17caEp(1);
        item_src.STA.setDf17caValue(7);
        item_src.STA.setSvhEp(1);
        item_src.STA.setSvhValue(3);
        item_src.STA.setCatcEp(1);
        item_src.STA.setCatcValue(7);
        item_src.STA.setTaoEp(1);
        item_src.STA.setTaoValue(31);
// upload the TNH field
        item_src.TNH.setTNH(65535);
// upload the MES field
        item_src.MES.SUM.setM5(1);
        item_src.MES.SUM.setID(1);
        item_src.MES.SUM.setDA(1);
        item_src.MES.SUM.setM1(1);
        item_src.MES.SUM.setM2(1);
        item_src.MES.SUM.setM3(1);
        item_src.MES.SUM.setMC(1);
        item_src.MES.SUM.setPO(1);
        item_src.MES.PNO.setPIN(16383);
        item_src.MES.PNO.setNO(2047);
        item_src.MES.EM1.setV(1);
        item_src.MES.EM1.setL(1);
        item_src.MES.EM1.setEM1(4095);
        item_src.MES.XP.setXP(1);
        item_src.MES.XP.setX5(1);
        item_src.MES.XP.setXC(1);
        item_src.MES.XP.setX3(1);
        item_src.MES.XP.setX2(1);
        item_src.MES.XP.setX1(1);
        item_src.MES.FOM.setFOM(31);
        item_src.MES.M2.setV(1);
        item_src.MES.M2.setL(1);
        item_src.MES.M2.setM2(4095);

        assertEquals( item_src.isEmpty(), false );

        // verify that the UAP is changed: bit 17 high (17 starting from 0)
        assertEquals(m_uap.to_string(), "00000001 00000001 01000000");

        // destination item
        final Ci021_RE_1_5_ReservedExpansionField item_dst = new Ci021_RE_1_5_ReservedExpansionField();
        assertEquals( item_dst.isEmpty(), true );

        item_dst.set( item_src);

        // verify the correctness of the assignment
        assertEquals(item_src.BPS.getSpare1(), item_dst.BPS.getSpare1() );
        assertEquals(item_src.BPS.getBPS(), item_dst.BPS.getBPS() );
        assertEquals(item_src.SelH.getSpare2(), item_dst.SelH.getSpare2() );
        assertEquals(item_src.SelH.getHRD(), item_dst.SelH.getHRD() );
        assertEquals(item_src.SelH.getStat(), item_dst.SelH.getStat() );
        assertEquals(item_src.SelH.getSelH(), item_dst.SelH.getSelH() );
        assertEquals(item_src.NAV.getAP(), item_dst.NAV.getAP() );
        assertEquals(item_src.NAV.getVN(), item_dst.NAV.getVN() );
        assertEquals(item_src.NAV.getAH(), item_dst.NAV.getAH() );
        assertEquals(item_src.NAV.getAM(), item_dst.NAV.getAM() );
        assertEquals(item_src.NAV.getSpare3(), item_dst.NAV.getSpare3() );
        assertEquals(item_src.GAO.getGAO(), item_dst.GAO.getGAO() );
        assertEquals(item_src.SGV.getSTP(), item_dst.SGV.getSTP() );
        assertEquals(item_src.SGV.getHTS(), item_dst.SGV.getHTS() );
        assertEquals(item_src.SGV.getHTT(), item_dst.SGV.getHTT() );
        assertEquals(item_src.SGV.getHRD(), item_dst.SGV.getHRD() );
        assertEquals(item_src.SGV.getGSS(), item_dst.SGV.getGSS() );
        assertEquals(item_src.SGV.isFX1Set(), item_dst.SGV.isFX1Set() );
        assertEquals(item_src.SGV.getHGT(), item_dst.SGV.getHGT() );
        assertEquals(item_src.SGV.isFX2Set(), item_dst.SGV.isFX2Set() );
        assertEquals(item_src.STA.getES(), item_dst.STA.getES() );
        assertEquals(item_src.STA.getUAT(), item_dst.STA.getUAT() );
        assertEquals(item_src.STA.getRceEp(), item_dst.STA.getRceEp() );
        assertEquals(item_src.STA.getRceValue(), item_dst.STA.getRceValue() );
        assertEquals(item_src.STA.getRrlEp(), item_dst.STA.getRrlEp() );
        assertEquals(item_src.STA.getRrlValue(), item_dst.STA.getRrlValue() );
        assertEquals(item_src.STA.isFX1Set(), item_dst.STA.isFX1Set() );
        assertEquals(item_src.STA.getPs3Ep(), item_dst.STA.getPs3Ep() );
        assertEquals(item_src.STA.getPs3Value(), item_dst.STA.getPs3Value() );
        assertEquals(item_src.STA.getTpwEp(), item_dst.STA.getTpwEp() );
        assertEquals(item_src.STA.getTwpValue(), item_dst.STA.getTwpValue() );
        assertEquals(item_src.STA.isFX2Set(), item_dst.STA.isFX2Set() );
        assertEquals(item_src.STA.getTsiEp(), item_dst.STA.getTsiEp() );
        assertEquals(item_src.STA.getTsiValue(), item_dst.STA.getTsiValue() );
        assertEquals(item_src.STA.getMuoEp(), item_dst.STA.getMuoEp() );
        assertEquals(item_src.STA.getMuoValue(), item_dst.STA.getMuoValue() );
        assertEquals(item_src.STA.getRwcEp(), item_dst.STA.getRwcEp() );
        assertEquals(item_src.STA.getRwcValue(), item_dst.STA.getRwcValue() );
        assertEquals(item_src.STA.isFX3Set(), item_dst.STA.isFX3Set() );
        assertEquals(item_src.STA.getDaaEp(), item_dst.STA.getDaaEp() );
        assertEquals(item_src.STA.getDaaValue(), item_dst.STA.getDaaValue() );
        assertEquals(item_src.STA.getDf17caEp(), item_dst.STA.getDf17caEp() );
        assertEquals(item_src.STA.getDf17caValue(), item_dst.STA.getDf17caValue() );
        assertEquals(item_src.STA.isFX4Set(), item_dst.STA.isFX4Set() );
        assertEquals(item_src.STA.getSvhEp(), item_dst.STA.getSvhEp() );
        assertEquals(item_src.STA.getSvhValue(), item_dst.STA.getSvhValue() );
        assertEquals(item_src.STA.getCatcEp(), item_dst.STA.getCatcEp() );
        assertEquals(item_src.STA.getCatcValue(), item_dst.STA.getCatcValue() );
        assertEquals(item_src.STA.isFX5Set(), item_dst.STA.isFX5Set() );
        assertEquals(item_src.STA.getTaoEp(), item_dst.STA.getTaoEp() );
        assertEquals(item_src.STA.getTaoValue(), item_dst.STA.getTaoValue() );
        assertEquals(item_src.STA.getSpare1(), item_dst.STA.getSpare1() );
        assertEquals(item_src.STA.isFX6Set(), item_dst.STA.isFX6Set() );
        assertEquals(item_src.TNH.getTNH(), item_dst.TNH.getTNH() );
        assertEquals(item_src.isBPSSet(), item_dst.isBPSSet() );
        assertEquals(item_src.isSelHSet(), item_dst.isSelHSet() );
        assertEquals(item_src.isNAVSet(), item_dst.isNAVSet() );
        assertEquals(item_src.isGAOSet(), item_dst.isGAOSet() );
        assertEquals(item_src.isSGVSet(), item_dst.isSGVSet() );
        assertEquals(item_src.isSTASet(), item_dst.isSTASet() );
        assertEquals(item_src.isTNHSet(), item_dst.isTNHSet() );
        assertEquals(item_src.isMESSet(), item_dst.isMESSet() );

        assertEquals( item_dst.isEmpty(), false );

        // Verify that clearing the item_dst, the UAP does not change
        item_dst.clear();

        // verify that the UAP is not changed: bit 17 high (17 startingfrom 0)
        assertEquals( m_uap.to_string(), "00000001 00000001 01000000" );

        // clear the item and verify that the UAP becomes empty
        item_src.clear();
        // verify that the UAP is not changed: bit 17 high
        assertEquals( m_uap.to_string(), "" );
        assertTrue( m_uap.to_string().isEmpty() );
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("assignment methods")
    public void assignmentTest() {
        // TEST 6
        // Verify that a copy of an item linked to a UAP modify the UAP

        // check that the UAP is empty
        assertTrue( m_uap.to_string().isEmpty() );

        final Ci021_RE_1_5_ReservedExpansionField item_src = new Ci021_RE_1_5_ReservedExpansionField();
        this.setFRN(10);
        // link the uap to the item
        item_src.setUAPFRN( this, 10 );

        // set the item
        // TEST 6
// upload the BPS field
        item_src.BPS.setBPS(4095);
// upload the SelH field
        item_src.SelH.setHRD(1);
        item_src.SelH.setStat(1);
        item_src.SelH.setSelH(511);
// upload the NAV field
        item_src.NAV.setAP(1);
        item_src.NAV.setVN(1);
        item_src.NAV.setAH(1);
        item_src.NAV.setAM(1);
// upload the GAO field
        item_src.GAO.setGAO(255);
// upload the SGV field
        item_src.SGV.setSTP(1);
        item_src.SGV.setHTS(1);
        item_src.SGV.setHTT(1);
        item_src.SGV.setHRD(1);
        item_src.SGV.setGSS(2047);
        item_src.SGV.setHGT(127);
// upload the STA field
        item_src.STA.setES(1);
        item_src.STA.setUAT(1);
        item_src.STA.setRceEp(1);
        item_src.STA.setRceValue(3);
        item_src.STA.setRrlEp(1);
        item_src.STA.setRrlValue(1);
        item_src.STA.setPs3Ep(1);
        item_src.STA.setPs3Value(7);
        item_src.STA.setTpwEp(1);
        item_src.STA.setTwpValue(3);
        item_src.STA.setTsiEp(1);
        item_src.STA.setTsiValue(3);
        item_src.STA.setMuoEp(1);
        item_src.STA.setMuoValue(1);
        item_src.STA.setRwcEp(1);
        item_src.STA.setRwcValue(1);
        item_src.STA.setDaaEp(1);
        item_src.STA.setDaaValue(3);
        item_src.STA.setDf17caEp(1);
        item_src.STA.setDf17caValue(7);
        item_src.STA.setSvhEp(1);
        item_src.STA.setSvhValue(3);
        item_src.STA.setCatcEp(1);
        item_src.STA.setCatcValue(7);
        item_src.STA.setTaoEp(1);
        item_src.STA.setTaoValue(31);
// upload the TNH field
        item_src.TNH.setTNH(65535);
// upload the MES field
        item_src.MES.SUM.setM5(1);
        item_src.MES.SUM.setID(1);
        item_src.MES.SUM.setDA(1);
        item_src.MES.SUM.setM1(1);
        item_src.MES.SUM.setM2(1);
        item_src.MES.SUM.setM3(1);
        item_src.MES.SUM.setMC(1);
        item_src.MES.SUM.setPO(1);
        item_src.MES.PNO.setPIN(16383);
        item_src.MES.PNO.setNO(2047);
        item_src.MES.EM1.setV(1);
        item_src.MES.EM1.setL(1);
        item_src.MES.EM1.setEM1(4095);
        item_src.MES.XP.setXP(1);
        item_src.MES.XP.setX5(1);
        item_src.MES.XP.setXC(1);
        item_src.MES.XP.setX3(1);
        item_src.MES.XP.setX2(1);
        item_src.MES.XP.setX1(1);
        item_src.MES.FOM.setFOM(31);
        item_src.MES.M2.setV(1);
        item_src.MES.M2.setL(1);
        item_src.MES.M2.setM2(4095);

        assertEquals( item_src.isEmpty(), false );
        // verify that the UAP has been changed: bit 10 high (10 startingfrom 0)
        assertEquals( m_uap.to_string(), "00000001 00100000" );

        // Copy
        final Ci021_RE_1_5_ReservedExpansionField item_dst = new Ci021_RE_1_5_ReservedExpansionField(item_src);

        assertEquals(item_src.BPS.getSpare1(), item_dst.BPS.getSpare1() );
        assertEquals(item_src.BPS.getBPS(), item_dst.BPS.getBPS() );
        assertEquals(item_src.SelH.getSpare2(), item_dst.SelH.getSpare2() );
        assertEquals(item_src.SelH.getHRD(), item_dst.SelH.getHRD() );
        assertEquals(item_src.SelH.getStat(), item_dst.SelH.getStat() );
        assertEquals(item_src.SelH.getSelH(), item_dst.SelH.getSelH() );
        assertEquals(item_src.NAV.getAP(), item_dst.NAV.getAP() );
        assertEquals(item_src.NAV.getVN(), item_dst.NAV.getVN() );
        assertEquals(item_src.NAV.getAH(), item_dst.NAV.getAH() );
        assertEquals(item_src.NAV.getAM(), item_dst.NAV.getAM() );
        assertEquals(item_src.NAV.getSpare3(), item_dst.NAV.getSpare3() );
        assertEquals(item_src.GAO.getGAO(), item_dst.GAO.getGAO() );
        assertEquals(item_src.SGV.getSTP(), item_dst.SGV.getSTP() );
        assertEquals(item_src.SGV.getHTS(), item_dst.SGV.getHTS() );
        assertEquals(item_src.SGV.getHTT(), item_dst.SGV.getHTT() );
        assertEquals(item_src.SGV.getHRD(), item_dst.SGV.getHRD() );
        assertEquals(item_src.SGV.getGSS(), item_dst.SGV.getGSS() );
        assertEquals(item_src.SGV.isFX1Set(), item_dst.SGV.isFX1Set() );
        assertEquals(item_src.SGV.getHGT(), item_dst.SGV.getHGT() );
        assertEquals(item_src.SGV.isFX2Set(), item_dst.SGV.isFX2Set() );
        assertEquals(item_src.STA.getES(), item_dst.STA.getES() );
        assertEquals(item_src.STA.getUAT(), item_dst.STA.getUAT() );
        assertEquals(item_src.STA.getRceEp(), item_dst.STA.getRceEp() );
        assertEquals(item_src.STA.getRceValue(), item_dst.STA.getRceValue() );
        assertEquals(item_src.STA.getRrlEp(), item_dst.STA.getRrlEp() );
        assertEquals(item_src.STA.getRrlValue(), item_dst.STA.getRrlValue() );
        assertEquals(item_src.STA.isFX1Set(), item_dst.STA.isFX1Set() );
        assertEquals(item_src.STA.getPs3Ep(), item_dst.STA.getPs3Ep() );
        assertEquals(item_src.STA.getPs3Value(), item_dst.STA.getPs3Value() );
        assertEquals(item_src.STA.getTpwEp(), item_dst.STA.getTpwEp() );
        assertEquals(item_src.STA.getTwpValue(), item_dst.STA.getTwpValue() );
        assertEquals(item_src.STA.isFX2Set(), item_dst.STA.isFX2Set() );
        assertEquals(item_src.STA.getTsiEp(), item_dst.STA.getTsiEp() );
        assertEquals(item_src.STA.getTsiValue(), item_dst.STA.getTsiValue() );
        assertEquals(item_src.STA.getMuoEp(), item_dst.STA.getMuoEp() );
        assertEquals(item_src.STA.getMuoValue(), item_dst.STA.getMuoValue() );
        assertEquals(item_src.STA.getRwcEp(), item_dst.STA.getRwcEp() );
        assertEquals(item_src.STA.getRwcValue(), item_dst.STA.getRwcValue() );
        assertEquals(item_src.STA.isFX3Set(), item_dst.STA.isFX3Set() );
        assertEquals(item_src.STA.getDaaEp(), item_dst.STA.getDaaEp() );
        assertEquals(item_src.STA.getDaaValue(), item_dst.STA.getDaaValue() );
        assertEquals(item_src.STA.getDf17caEp(), item_dst.STA.getDf17caEp() );
        assertEquals(item_src.STA.getDf17caValue(), item_dst.STA.getDf17caValue() );
        assertEquals(item_src.STA.isFX4Set(), item_dst.STA.isFX4Set() );
        assertEquals(item_src.STA.getSvhEp(), item_dst.STA.getSvhEp() );
        assertEquals(item_src.STA.getSvhValue(), item_dst.STA.getSvhValue() );
        assertEquals(item_src.STA.getCatcEp(), item_dst.STA.getCatcEp() );
        assertEquals(item_src.STA.getCatcValue(), item_dst.STA.getCatcValue() );
        assertEquals(item_src.STA.isFX5Set(), item_dst.STA.isFX5Set() );
        assertEquals(item_src.STA.getTaoEp(), item_dst.STA.getTaoEp() );
        assertEquals(item_src.STA.getTaoValue(), item_dst.STA.getTaoValue() );
        assertEquals(item_src.STA.getSpare1(), item_dst.STA.getSpare1() );
        assertEquals(item_src.STA.isFX6Set(), item_dst.STA.isFX6Set() );
        assertEquals(item_src.TNH.getTNH(), item_dst.TNH.getTNH() );
        assertEquals(item_src.isBPSSet(), item_dst.isBPSSet() );
        assertEquals(item_src.isSelHSet(), item_dst.isSelHSet() );
        assertEquals(item_src.isNAVSet(), item_dst.isNAVSet() );
        assertEquals(item_src.isGAOSet(), item_dst.isGAOSet() );
        assertEquals(item_src.isSGVSet(), item_dst.isSGVSet() );
        assertEquals(item_src.isSTASet(), item_dst.isSTASet() );
        assertEquals(item_src.isTNHSet(), item_dst.isTNHSet() );
        assertEquals(item_src.isMESSet(), item_dst.isMESSet() );

        // verify that clearing the item_dst the UAP remains unchanged
        item_dst.clear();
        assertEquals( item_dst.isEmpty(), true );
        // UAP not changed
        assertEquals( m_uap.to_string(), "00000001 00100000" );

        // clear the item src and verify that the UAP becomes empty
        assertEquals( item_src.isEmpty(), false );
        item_src.clear();
        // verify that the UAP now is empty
        assertEquals( m_uap.to_string(), "" );
        assertTrue( m_uap.to_string().isEmpty() );
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("mandatory methods")
    public void mandatoryTest() {
        // TEST 7
        assertFalse(Ci021_RE_1_5_ReservedExpansionField.mandatory());
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("self assignment")
    public void selfAssignment() {

        final Ci021_RE_1_5_ReservedExpansionField item_src = new Ci021_RE_1_5_ReservedExpansionField();

        item_src.set(item_src);
    }
}