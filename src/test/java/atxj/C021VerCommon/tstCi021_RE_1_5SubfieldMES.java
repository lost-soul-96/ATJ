// TYPE: Compound

package atxj.C021VerCommon;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import atxj.categories.C021VerCommon.Ci021_RE_1_5SubfieldMES;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.Uap;
import atxj.common.CompoundDataItem;
import atxj.utils.utils;

public class tstCi021_RE_1_5SubfieldMES extends CompoundDataItem<Ci021_RE_1_5SubfieldMES> {

    protected Uap m_uap = new Uap(72);

    protected byte[] m_string;
    protected byte[] m_zeroed_string;

    int m_sp = 0;

    AtxjArrayOutputStream m_serial = new AtxjArrayOutputStream(1000);

    tstCi021_RE_1_5SubfieldMES() {
        super(Ci021_RE_1_5SubfieldMES.EXPLICIT);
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
        final Ci021_RE_1_5SubfieldMES item = new Ci021_RE_1_5SubfieldMES();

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
        final Ci021_RE_1_5SubfieldMES item = new Ci021_RE_1_5SubfieldMES();
        assertEquals( item.isEmpty(), true );
        item.setUAP();
        this.setFRN(5);
        item.setUAPFRN( this, 5 );
        item.setUAP();

        // TEST 1
// test for the SUM field
        item.SUM.setM5(1);
        item.SUM.setID(1);
        item.SUM.setDA(1);
        item.SUM.setM1(1);
        item.SUM.setM2(1);
        item.SUM.setM3(1);
        item.SUM.setMC(1);
        item.SUM.setPO(1);
        assertEquals(item.isEmpty(), false);
// check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals( utils.byteArray2HexString( m_serial.toByteArray() ), "80 ff" );
        assertEquals(item.PNO.isEmpty(), true);
        assertEquals(item.EM1.isEmpty(), true);
        assertEquals(item.XP.isEmpty(), true);
        assertEquals(item.FOM.isEmpty(), true);
        assertEquals(item.M2.isEmpty(), true);

        assertEquals( item.isFX1Set(),false);

// clean up the field item
        item.SUM.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// End test for the SUM field

// test for the PNO field
        item.PNO.setPIN(16383);
        item.PNO.setNO(2047);
        assertEquals(item.isEmpty(), false);
// check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals( utils.byteArray2HexString( m_serial.toByteArray() ), "40 3f ff 07 ff" );
        assertEquals(item.SUM.isEmpty(), true);
        assertEquals(item.EM1.isEmpty(), true);
        assertEquals(item.XP.isEmpty(), true);
        assertEquals(item.FOM.isEmpty(), true);
        assertEquals(item.M2.isEmpty(), true);

        assertEquals( item.isFX1Set(),false);

// clean up the field item
        item.PNO.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// End test for the PNO field

// test for the EM1 field
        item.EM1.setV(1);
        item.EM1.setL(1);
        item.EM1.setEM1(4095);
        assertEquals(item.isEmpty(), false);
// check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals( utils.byteArray2HexString( m_serial.toByteArray() ), "20 af ff" );
        assertEquals(item.SUM.isEmpty(), true);
        assertEquals(item.PNO.isEmpty(), true);
        assertEquals(item.XP.isEmpty(), true);
        assertEquals(item.FOM.isEmpty(), true);
        assertEquals(item.M2.isEmpty(), true);

        assertEquals( item.isFX1Set(),false);

// clean up the field item
        item.EM1.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// End test for the EM1 field

// test for the XP field
        item.XP.setXP(1);
        item.XP.setX5(1);
        item.XP.setXC(1);
        item.XP.setX3(1);
        item.XP.setX2(1);
        item.XP.setX1(1);
        assertEquals(item.isEmpty(), false);
// check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals( utils.byteArray2HexString( m_serial.toByteArray() ), "10 3f" );
        assertEquals(item.SUM.isEmpty(), true);
        assertEquals(item.PNO.isEmpty(), true);
        assertEquals(item.EM1.isEmpty(), true);
        assertEquals(item.FOM.isEmpty(), true);
        assertEquals(item.M2.isEmpty(), true);

        assertEquals( item.isFX1Set(),false);

// clean up the field item
        item.XP.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// End test for the XP field

// test for the FOM field
        item.FOM.setFOM(31);
        assertEquals(item.isEmpty(), false);
// check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals( utils.byteArray2HexString( m_serial.toByteArray() ), "08 1f" );
        assertEquals(item.SUM.isEmpty(), true);
        assertEquals(item.PNO.isEmpty(), true);
        assertEquals(item.EM1.isEmpty(), true);
        assertEquals(item.XP.isEmpty(), true);
        assertEquals(item.M2.isEmpty(), true);

        assertEquals( item.isFX1Set(),false);

// clean up the field item
        item.FOM.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// End test for the FOM field

// test for the M2 field
        item.M2.setV(1);
        item.M2.setL(1);
        item.M2.setM2(4095);
        assertEquals(item.isEmpty(), false);
// check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals( utils.byteArray2HexString( m_serial.toByteArray() ), "04 af ff" );
        assertEquals(item.SUM.isEmpty(), true);
        assertEquals(item.PNO.isEmpty(), true);
        assertEquals(item.EM1.isEmpty(), true);
        assertEquals(item.XP.isEmpty(), true);
        assertEquals(item.FOM.isEmpty(), true);

        assertEquals( item.isFX1Set(),false);

// clean up the field item
        item.M2.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// End test for the M2 field

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("uap methods")
    public void uapTest() {
        // TEST 2
        // 1. verify that as setting a single field of the item the UAP is filled in
        // 2. each time the item is cleaned up, the UAP becomes empty
        final Ci021_RE_1_5SubfieldMES item = new Ci021_RE_1_5SubfieldMES();

        // Link the item to the UAP
        item.setUAPFRN( this, 5 );
        // Verify that the item is empty
        assertEquals( item.isEmpty(), true );
        // Verify that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );

        // TEST 2
// load the SUM field
        item.SUM.setM5(1);
        item.SUM.setID(1);
        item.SUM.setDA(1);
        item.SUM.setM1(1);
        item.SUM.setM2(1);
        item.SUM.setM3(1);
        item.SUM.setMC(1);
        item.SUM.setPO(1);
// verify that now the UAP is not empty
        assertEquals( m_uap.to_string(), "00000100" );
// clean up the field item
        item.SUM.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// verify that the UAP is empty
        assertTrue( m_uap.to_string().isEmpty() == true );
// End test for the SUM field

// load the PNO field
        item.PNO.setPIN(16383);
        item.PNO.setNO(2047);
// verify that now the UAP is not empty
        assertEquals( m_uap.to_string(), "00000100" );
// clean up the field item
        item.PNO.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// verify that the UAP is empty
        assertTrue( m_uap.to_string().isEmpty() == true );
// End test for the PNO field

// load the EM1 field
        item.EM1.setV(1);
        item.EM1.setL(1);
        item.EM1.setEM1(4095);
// verify that now the UAP is not empty
        assertEquals( m_uap.to_string(), "00000100" );
// clean up the field item
        item.EM1.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// verify that the UAP is empty
        assertTrue( m_uap.to_string().isEmpty() == true );
// End test for the EM1 field

// load the XP field
        item.XP.setXP(1);
        item.XP.setX5(1);
        item.XP.setXC(1);
        item.XP.setX3(1);
        item.XP.setX2(1);
        item.XP.setX1(1);
// verify that now the UAP is not empty
        assertEquals( m_uap.to_string(), "00000100" );
// clean up the field item
        item.XP.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// verify that the UAP is empty
        assertTrue( m_uap.to_string().isEmpty() == true );
// End test for the XP field

// load the FOM field
        item.FOM.setFOM(31);
// verify that now the UAP is not empty
        assertEquals( m_uap.to_string(), "00000100" );
// clean up the field item
        item.FOM.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// verify that the UAP is empty
        assertTrue( m_uap.to_string().isEmpty() == true );
// End test for the FOM field

// load the M2 field
        item.M2.setV(1);
        item.M2.setL(1);
        item.M2.setM2(4095);
// verify that now the UAP is not empty
        assertEquals( m_uap.to_string(), "00000100" );
// clean up the field item
        item.M2.clear();
// verify that item is empty
        assertEquals(item.isEmpty(), true);
// verify that the UAP is empty
        assertTrue( m_uap.to_string().isEmpty() == true );
// End test for the M2 field

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("serialize methods")
    public void serializeTest() {
        // TEST 3
        final Ci021_RE_1_5SubfieldMES item_src = new Ci021_RE_1_5SubfieldMES();

        final Ci021_RE_1_5SubfieldMES item_dst = new Ci021_RE_1_5SubfieldMES();
        item_src.setUAPFRN( this, 5 );
        assertEquals( item_src.isEmpty(), true );
        assertEquals( m_uap.isEmpty(), true );

        AtxjArrayInputStream atxjStream;

        // TEST 3
// upload the SUM field
        item_src.SUM.setM5(1);
        item_src.SUM.setID(1);
        item_src.SUM.setDA(1);
        item_src.SUM.setM1(1);
        item_src.SUM.setM2(1);
        item_src.SUM.setM3(1);
        item_src.SUM.setMC(1);
        item_src.SUM.setPO(1);
// upload the PNO field
        item_src.PNO.setPIN(16383);
        item_src.PNO.setNO(2047);
// upload the EM1 field
        item_src.EM1.setV(1);
        item_src.EM1.setL(1);
        item_src.EM1.setEM1(4095);
// upload the XP field
        item_src.XP.setXP(1);
        item_src.XP.setX5(1);
        item_src.XP.setXC(1);
        item_src.XP.setX3(1);
        item_src.XP.setX2(1);
        item_src.XP.setX1(1);
// upload the FOM field
        item_src.FOM.setFOM(31);
// upload the M2 field
        item_src.M2.setV(1);
        item_src.M2.setL(1);
        item_src.M2.setM2(4095);
// serialize item_src
        m_serial.reset();
        item_src.serialize(m_serial);

// unserialize item_dst
        atxjStream = new AtxjArrayInputStream(m_serial.toByteArray());
        item_dst.unserialize( atxjStream );

        assertEquals(item_src.SUM.getM5(), item_dst.SUM.getM5() );
        assertEquals(item_src.SUM.getID(), item_dst.SUM.getID() );
        assertEquals(item_src.SUM.getDA(), item_dst.SUM.getDA() );
        assertEquals(item_src.SUM.getM1(), item_dst.SUM.getM1() );
        assertEquals(item_src.SUM.getM2(), item_dst.SUM.getM2() );
        assertEquals(item_src.SUM.getM3(), item_dst.SUM.getM3() );
        assertEquals(item_src.SUM.getMC(), item_dst.SUM.getMC() );
        assertEquals(item_src.SUM.getPO(), item_dst.SUM.getPO() );
        assertEquals(item_src.PNO.getSpare1(), item_dst.PNO.getSpare1() );
        assertEquals(item_src.PNO.getPIN(), item_dst.PNO.getPIN() );
        assertEquals(item_src.PNO.getSpare2(), item_dst.PNO.getSpare2() );
        assertEquals(item_src.PNO.getNO(), item_dst.PNO.getNO() );
        assertEquals(item_src.EM1.getV(), item_dst.EM1.getV() );
        assertEquals(item_src.EM1.getSpare3(), item_dst.EM1.getSpare3() );
        assertEquals(item_src.EM1.getL(), item_dst.EM1.getL() );
        assertEquals(item_src.EM1.getSpare4(), item_dst.EM1.getSpare4() );
        assertEquals(item_src.EM1.getEM1(), item_dst.EM1.getEM1() );
        assertEquals(item_src.XP.getSpare5(), item_dst.XP.getSpare5() );
        assertEquals(item_src.XP.getXP(), item_dst.XP.getXP() );
        assertEquals(item_src.XP.getX5(), item_dst.XP.getX5() );
        assertEquals(item_src.XP.getXC(), item_dst.XP.getXC() );
        assertEquals(item_src.XP.getX3(), item_dst.XP.getX3() );
        assertEquals(item_src.XP.getX2(), item_dst.XP.getX2() );
        assertEquals(item_src.XP.getX1(), item_dst.XP.getX1() );
        assertEquals(item_src.FOM.getSpare6(), item_dst.FOM.getSpare6() );
        assertEquals(item_src.FOM.getFOM(), item_dst.FOM.getFOM() );
        assertEquals(item_src.M2.getV(), item_dst.M2.getV() );
        assertEquals(item_src.M2.getSpare7(), item_dst.M2.getSpare7() );
        assertEquals(item_src.M2.getL(), item_dst.M2.getL() );
        assertEquals(item_src.M2.getSpare8(), item_dst.M2.getSpare8() );
        assertEquals(item_src.M2.getM2(), item_dst.M2.getM2() );
        assertEquals(item_src.isSUMSet(), item_dst.isSUMSet() );
        assertEquals(item_src.isPNOSet(), item_dst.isPNOSet() );
        assertEquals(item_src.isEM1Set(), item_dst.isEM1Set() );
        assertEquals(item_src.isXPSet(), item_dst.isXPSet() );
        assertEquals(item_src.isFOMSet(), item_dst.isFOMSet() );
        assertEquals(item_src.isM2Set(), item_dst.isM2Set() );
        assertEquals(item_src.isFX1Set(), item_dst.isFX1Set() );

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

        final Ci021_RE_1_5SubfieldMES item_src = new Ci021_RE_1_5SubfieldMES();
        this.setFRN(17);
        // link the uap to the item
        item_src.setUAPFRN( this, 17 );

        // set the item
        // upload the SUM field
        item_src.SUM.setM5(1);
        item_src.SUM.setID(1);
        item_src.SUM.setDA(1);
        item_src.SUM.setM1(1);
        item_src.SUM.setM2(1);
        item_src.SUM.setM3(1);
        item_src.SUM.setMC(1);
        item_src.SUM.setPO(1);
// upload the PNO field
        item_src.PNO.setPIN(16383);
        item_src.PNO.setNO(2047);
// upload the EM1 field
        item_src.EM1.setV(1);
        item_src.EM1.setL(1);
        item_src.EM1.setEM1(4095);
// upload the XP field
        item_src.XP.setXP(1);
        item_src.XP.setX5(1);
        item_src.XP.setXC(1);
        item_src.XP.setX3(1);
        item_src.XP.setX2(1);
        item_src.XP.setX1(1);
// upload the FOM field
        item_src.FOM.setFOM(31);
// upload the M2 field
        item_src.M2.setV(1);
        item_src.M2.setL(1);
        item_src.M2.setM2(4095);

        assertEquals( item_src.isEmpty(), false );

        // verify that the UAP is changed: bit 17 high (17 starting from 0)
        assertEquals(m_uap.to_string(), "00000001 00000001 01000000");

        // destination item
        final Ci021_RE_1_5SubfieldMES item_dst = new Ci021_RE_1_5SubfieldMES();
        assertEquals( item_dst.isEmpty(), true );

        item_dst.set( item_src);

        // verify the correctness of the assignment
        assertEquals(item_src.SUM.getM5(), item_dst.SUM.getM5() );
        assertEquals(item_src.SUM.getID(), item_dst.SUM.getID() );
        assertEquals(item_src.SUM.getDA(), item_dst.SUM.getDA() );
        assertEquals(item_src.SUM.getM1(), item_dst.SUM.getM1() );
        assertEquals(item_src.SUM.getM2(), item_dst.SUM.getM2() );
        assertEquals(item_src.SUM.getM3(), item_dst.SUM.getM3() );
        assertEquals(item_src.SUM.getMC(), item_dst.SUM.getMC() );
        assertEquals(item_src.SUM.getPO(), item_dst.SUM.getPO() );
        assertEquals(item_src.PNO.getSpare1(), item_dst.PNO.getSpare1() );
        assertEquals(item_src.PNO.getPIN(), item_dst.PNO.getPIN() );
        assertEquals(item_src.PNO.getSpare2(), item_dst.PNO.getSpare2() );
        assertEquals(item_src.PNO.getNO(), item_dst.PNO.getNO() );
        assertEquals(item_src.EM1.getV(), item_dst.EM1.getV() );
        assertEquals(item_src.EM1.getSpare3(), item_dst.EM1.getSpare3() );
        assertEquals(item_src.EM1.getL(), item_dst.EM1.getL() );
        assertEquals(item_src.EM1.getSpare4(), item_dst.EM1.getSpare4() );
        assertEquals(item_src.EM1.getEM1(), item_dst.EM1.getEM1() );
        assertEquals(item_src.XP.getSpare5(), item_dst.XP.getSpare5() );
        assertEquals(item_src.XP.getXP(), item_dst.XP.getXP() );
        assertEquals(item_src.XP.getX5(), item_dst.XP.getX5() );
        assertEquals(item_src.XP.getXC(), item_dst.XP.getXC() );
        assertEquals(item_src.XP.getX3(), item_dst.XP.getX3() );
        assertEquals(item_src.XP.getX2(), item_dst.XP.getX2() );
        assertEquals(item_src.XP.getX1(), item_dst.XP.getX1() );
        assertEquals(item_src.FOM.getSpare6(), item_dst.FOM.getSpare6() );
        assertEquals(item_src.FOM.getFOM(), item_dst.FOM.getFOM() );
        assertEquals(item_src.M2.getV(), item_dst.M2.getV() );
        assertEquals(item_src.M2.getSpare7(), item_dst.M2.getSpare7() );
        assertEquals(item_src.M2.getL(), item_dst.M2.getL() );
        assertEquals(item_src.M2.getSpare8(), item_dst.M2.getSpare8() );
        assertEquals(item_src.M2.getM2(), item_dst.M2.getM2() );
        assertEquals(item_src.isSUMSet(), item_dst.isSUMSet() );
        assertEquals(item_src.isPNOSet(), item_dst.isPNOSet() );
        assertEquals(item_src.isEM1Set(), item_dst.isEM1Set() );
        assertEquals(item_src.isXPSet(), item_dst.isXPSet() );
        assertEquals(item_src.isFOMSet(), item_dst.isFOMSet() );
        assertEquals(item_src.isM2Set(), item_dst.isM2Set() );
        assertEquals(item_src.isFX1Set(), item_dst.isFX1Set() );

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

        final Ci021_RE_1_5SubfieldMES item_src = new Ci021_RE_1_5SubfieldMES();
        this.setFRN(10);
        // link the uap to the item
        item_src.setUAPFRN( this, 10 );

        // set the item
        // TEST 6
// upload the SUM field
        item_src.SUM.setM5(1);
        item_src.SUM.setID(1);
        item_src.SUM.setDA(1);
        item_src.SUM.setM1(1);
        item_src.SUM.setM2(1);
        item_src.SUM.setM3(1);
        item_src.SUM.setMC(1);
        item_src.SUM.setPO(1);
// upload the PNO field
        item_src.PNO.setPIN(16383);
        item_src.PNO.setNO(2047);
// upload the EM1 field
        item_src.EM1.setV(1);
        item_src.EM1.setL(1);
        item_src.EM1.setEM1(4095);
// upload the XP field
        item_src.XP.setXP(1);
        item_src.XP.setX5(1);
        item_src.XP.setXC(1);
        item_src.XP.setX3(1);
        item_src.XP.setX2(1);
        item_src.XP.setX1(1);
// upload the FOM field
        item_src.FOM.setFOM(31);
// upload the M2 field
        item_src.M2.setV(1);
        item_src.M2.setL(1);
        item_src.M2.setM2(4095);

        assertEquals( item_src.isEmpty(), false );
        // verify that the UAP has been changed: bit 10 high (10 startingfrom 0)
        assertEquals( m_uap.to_string(), "00000001 00100000" );

        // Copy
        final Ci021_RE_1_5SubfieldMES item_dst = new Ci021_RE_1_5SubfieldMES(item_src);

        assertEquals(item_src.SUM.getM5(), item_dst.SUM.getM5() );
        assertEquals(item_src.SUM.getID(), item_dst.SUM.getID() );
        assertEquals(item_src.SUM.getDA(), item_dst.SUM.getDA() );
        assertEquals(item_src.SUM.getM1(), item_dst.SUM.getM1() );
        assertEquals(item_src.SUM.getM2(), item_dst.SUM.getM2() );
        assertEquals(item_src.SUM.getM3(), item_dst.SUM.getM3() );
        assertEquals(item_src.SUM.getMC(), item_dst.SUM.getMC() );
        assertEquals(item_src.SUM.getPO(), item_dst.SUM.getPO() );
        assertEquals(item_src.PNO.getSpare1(), item_dst.PNO.getSpare1() );
        assertEquals(item_src.PNO.getPIN(), item_dst.PNO.getPIN() );
        assertEquals(item_src.PNO.getSpare2(), item_dst.PNO.getSpare2() );
        assertEquals(item_src.PNO.getNO(), item_dst.PNO.getNO() );
        assertEquals(item_src.EM1.getV(), item_dst.EM1.getV() );
        assertEquals(item_src.EM1.getSpare3(), item_dst.EM1.getSpare3() );
        assertEquals(item_src.EM1.getL(), item_dst.EM1.getL() );
        assertEquals(item_src.EM1.getSpare4(), item_dst.EM1.getSpare4() );
        assertEquals(item_src.EM1.getEM1(), item_dst.EM1.getEM1() );
        assertEquals(item_src.XP.getSpare5(), item_dst.XP.getSpare5() );
        assertEquals(item_src.XP.getXP(), item_dst.XP.getXP() );
        assertEquals(item_src.XP.getX5(), item_dst.XP.getX5() );
        assertEquals(item_src.XP.getXC(), item_dst.XP.getXC() );
        assertEquals(item_src.XP.getX3(), item_dst.XP.getX3() );
        assertEquals(item_src.XP.getX2(), item_dst.XP.getX2() );
        assertEquals(item_src.XP.getX1(), item_dst.XP.getX1() );
        assertEquals(item_src.FOM.getSpare6(), item_dst.FOM.getSpare6() );
        assertEquals(item_src.FOM.getFOM(), item_dst.FOM.getFOM() );
        assertEquals(item_src.M2.getV(), item_dst.M2.getV() );
        assertEquals(item_src.M2.getSpare7(), item_dst.M2.getSpare7() );
        assertEquals(item_src.M2.getL(), item_dst.M2.getL() );
        assertEquals(item_src.M2.getSpare8(), item_dst.M2.getSpare8() );
        assertEquals(item_src.M2.getM2(), item_dst.M2.getM2() );
        assertEquals(item_src.isSUMSet(), item_dst.isSUMSet() );
        assertEquals(item_src.isPNOSet(), item_dst.isPNOSet() );
        assertEquals(item_src.isEM1Set(), item_dst.isEM1Set() );
        assertEquals(item_src.isXPSet(), item_dst.isXPSet() );
        assertEquals(item_src.isFOMSet(), item_dst.isFOMSet() );
        assertEquals(item_src.isM2Set(), item_dst.isM2Set() );
        assertEquals(item_src.isFX1Set(), item_dst.isFX1Set() );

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
        assertFalse(Ci021_RE_1_5SubfieldMES.mandatory());
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("self assignment")
    public void selfAssignment() {

        final Ci021_RE_1_5SubfieldMES item_src = new Ci021_RE_1_5SubfieldMES();

        item_src.set(item_src);
    }
}