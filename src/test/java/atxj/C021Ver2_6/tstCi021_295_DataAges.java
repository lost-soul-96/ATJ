
package atxj.C021Ver2_6;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import atxj.categories.C021Ver2_6.Ci021_295_DataAges;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.Uap;
import atxj.common.UapBasedParent;
import atxj.utils.utils;

// compound

public class tstCi021_295_DataAges implements UapBasedParent {

    protected Uap m_uap = new Uap(72);

    protected byte[] m_string;
    protected byte[] m_zeroed_string;

    int m_sp = 0;

    AtxjArrayOutputStream m_serial = new AtxjArrayOutputStream(1000);

    tstCi021_295_DataAges() {
        m_string = new byte[255];
        Arrays.fill(m_string, (byte) 255);

        m_zeroed_string = new byte[255];
    }

    // Class members declared here can be used by all tests in the test suite
    // for Foo.
    public void setFRN(int frn) {
        m_uap.setPosition(frn);
    }

    public void resetFRN(int frn) {
        m_uap.resetPosition(frn);
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("empty method")
    public void emptyTest() {

        // check that the empty item can not be serialized
        final Ci021_295_DataAges item = new Ci021_295_DataAges();

        item.setUAPFRN(this, 5);
        // check the UAP: empty
        assertEquals(m_uap.isEmpty(), true);
        // check the item: empty
        assertEquals(item.isEmpty(), true);

        // check the item: empty
        assertEquals(item.isEmpty(), true);

        AtxjArrayOutputStream str = new AtxjArrayOutputStream(100);
        int len = item.serialize(str);

        // check that the returned length is 0
        assertEquals(len, 0);

        // check that the item is still empty
        assertEquals(item.isEmpty(), true);

        // check the UAP: empty
        assertEquals(m_uap.isEmpty(), true);

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("set/get methods")
    public void setGetTest() {
        // TEST 1
        // verify that after filling one field of the item the others remain set to 0
        final Ci021_295_DataAges item = new Ci021_295_DataAges();
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);

        byte[] src;
        AtxjArrayInputStream atxjStream;

        // TEST 1
        // test for the AOS field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.AOS.unserialize(atxjStream);
        assertEquals(item.isEmpty(), false);
        // check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals(utils.byteArray2HexString(m_serial.toByteArray()), "80 ff");
        assertEquals(item.TRD.isEmpty(), true);
        assertEquals(item.M3A.isEmpty(), true);
        assertEquals(item.QI.isEmpty(), true);
        assertEquals(item.TI.isEmpty(), true);
        assertEquals(item.MAM.isEmpty(), true);
        assertEquals(item.GH.isEmpty(), true);
        assertEquals(item.FL.isEmpty(), true);
        assertEquals(item.SAL.isEmpty(), true);
        assertEquals(item.FSA.isEmpty(), true);
        assertEquals(item.AS.isEmpty(), true);
        assertEquals(item.TAS.isEmpty(), true);
        assertEquals(item.MH.isEmpty(), true);
        assertEquals(item.BVR.isEmpty(), true);
        assertEquals(item.GVR.isEmpty(), true);
        assertEquals(item.GV.isEmpty(), true);
        assertEquals(item.TAR.isEmpty(), true);
        assertEquals(item.TID.isEmpty(), true);
        assertEquals(item.TS.isEmpty(), true);
        assertEquals(item.MET.isEmpty(), true);
        assertEquals(item.ROA.isEmpty(), true);
        assertEquals(item.ARA.isEmpty(), true);
        assertEquals(item.SCC.isEmpty(), true);
        // clean up the field item
        item.AOS.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // End test for the AOS field

        // test for the TRD field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.TRD.unserialize(atxjStream);
        assertEquals(item.isEmpty(), false);
        // check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals(utils.byteArray2HexString(m_serial.toByteArray()), "40 ff");
        assertEquals(item.AOS.isEmpty(), true);
        assertEquals(item.M3A.isEmpty(), true);
        assertEquals(item.QI.isEmpty(), true);
        assertEquals(item.TI.isEmpty(), true);
        assertEquals(item.MAM.isEmpty(), true);
        assertEquals(item.GH.isEmpty(), true);
        assertEquals(item.FL.isEmpty(), true);
        assertEquals(item.SAL.isEmpty(), true);
        assertEquals(item.FSA.isEmpty(), true);
        assertEquals(item.AS.isEmpty(), true);
        assertEquals(item.TAS.isEmpty(), true);
        assertEquals(item.MH.isEmpty(), true);
        assertEquals(item.BVR.isEmpty(), true);
        assertEquals(item.GVR.isEmpty(), true);
        assertEquals(item.GV.isEmpty(), true);
        assertEquals(item.TAR.isEmpty(), true);
        assertEquals(item.TID.isEmpty(), true);
        assertEquals(item.TS.isEmpty(), true);
        assertEquals(item.MET.isEmpty(), true);
        assertEquals(item.ROA.isEmpty(), true);
        assertEquals(item.ARA.isEmpty(), true);
        assertEquals(item.SCC.isEmpty(), true);
        // clean up the field item
        item.TRD.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // End test for the TRD field

        // test for the M3A field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.M3A.unserialize(atxjStream);
        assertEquals(item.isEmpty(), false);
        // check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals(utils.byteArray2HexString(m_serial.toByteArray()), "20 ff");
        assertEquals(item.AOS.isEmpty(), true);
        assertEquals(item.TRD.isEmpty(), true);
        assertEquals(item.QI.isEmpty(), true);
        assertEquals(item.TI.isEmpty(), true);
        assertEquals(item.MAM.isEmpty(), true);
        assertEquals(item.GH.isEmpty(), true);
        assertEquals(item.FL.isEmpty(), true);
        assertEquals(item.SAL.isEmpty(), true);
        assertEquals(item.FSA.isEmpty(), true);
        assertEquals(item.AS.isEmpty(), true);
        assertEquals(item.TAS.isEmpty(), true);
        assertEquals(item.MH.isEmpty(), true);
        assertEquals(item.BVR.isEmpty(), true);
        assertEquals(item.GVR.isEmpty(), true);
        assertEquals(item.GV.isEmpty(), true);
        assertEquals(item.TAR.isEmpty(), true);
        assertEquals(item.TID.isEmpty(), true);
        assertEquals(item.TS.isEmpty(), true);
        assertEquals(item.MET.isEmpty(), true);
        assertEquals(item.ROA.isEmpty(), true);
        assertEquals(item.ARA.isEmpty(), true);
        assertEquals(item.SCC.isEmpty(), true);
        // clean up the field item
        item.M3A.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // End test for the M3A field

        // test for the QI field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.QI.unserialize(atxjStream);
        assertEquals(item.isEmpty(), false);
        // check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals(utils.byteArray2HexString(m_serial.toByteArray()), "10 ff");
        assertEquals(item.AOS.isEmpty(), true);
        assertEquals(item.TRD.isEmpty(), true);
        assertEquals(item.M3A.isEmpty(), true);
        assertEquals(item.TI.isEmpty(), true);
        assertEquals(item.MAM.isEmpty(), true);
        assertEquals(item.GH.isEmpty(), true);
        assertEquals(item.FL.isEmpty(), true);
        assertEquals(item.SAL.isEmpty(), true);
        assertEquals(item.FSA.isEmpty(), true);
        assertEquals(item.AS.isEmpty(), true);
        assertEquals(item.TAS.isEmpty(), true);
        assertEquals(item.MH.isEmpty(), true);
        assertEquals(item.BVR.isEmpty(), true);
        assertEquals(item.GVR.isEmpty(), true);
        assertEquals(item.GV.isEmpty(), true);
        assertEquals(item.TAR.isEmpty(), true);
        assertEquals(item.TID.isEmpty(), true);
        assertEquals(item.TS.isEmpty(), true);
        assertEquals(item.MET.isEmpty(), true);
        assertEquals(item.ROA.isEmpty(), true);
        assertEquals(item.ARA.isEmpty(), true);
        assertEquals(item.SCC.isEmpty(), true);
        // clean up the field item
        item.QI.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // End test for the QI field

        // test for the TI field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.TI.unserialize(atxjStream);
        assertEquals(item.isEmpty(), false);
        // check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals(utils.byteArray2HexString(m_serial.toByteArray()), "08 ff");
        assertEquals(item.AOS.isEmpty(), true);
        assertEquals(item.TRD.isEmpty(), true);
        assertEquals(item.M3A.isEmpty(), true);
        assertEquals(item.QI.isEmpty(), true);
        assertEquals(item.MAM.isEmpty(), true);
        assertEquals(item.GH.isEmpty(), true);
        assertEquals(item.FL.isEmpty(), true);
        assertEquals(item.SAL.isEmpty(), true);
        assertEquals(item.FSA.isEmpty(), true);
        assertEquals(item.AS.isEmpty(), true);
        assertEquals(item.TAS.isEmpty(), true);
        assertEquals(item.MH.isEmpty(), true);
        assertEquals(item.BVR.isEmpty(), true);
        assertEquals(item.GVR.isEmpty(), true);
        assertEquals(item.GV.isEmpty(), true);
        assertEquals(item.TAR.isEmpty(), true);
        assertEquals(item.TID.isEmpty(), true);
        assertEquals(item.TS.isEmpty(), true);
        assertEquals(item.MET.isEmpty(), true);
        assertEquals(item.ROA.isEmpty(), true);
        assertEquals(item.ARA.isEmpty(), true);
        assertEquals(item.SCC.isEmpty(), true);
        // clean up the field item
        item.TI.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // End test for the TI field

        // test for the MAM field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.MAM.unserialize(atxjStream);
        assertEquals(item.isEmpty(), false);
        // check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals(utils.byteArray2HexString(m_serial.toByteArray()), "04 ff");
        assertEquals(item.AOS.isEmpty(), true);
        assertEquals(item.TRD.isEmpty(), true);
        assertEquals(item.M3A.isEmpty(), true);
        assertEquals(item.QI.isEmpty(), true);
        assertEquals(item.TI.isEmpty(), true);
        assertEquals(item.GH.isEmpty(), true);
        assertEquals(item.FL.isEmpty(), true);
        assertEquals(item.SAL.isEmpty(), true);
        assertEquals(item.FSA.isEmpty(), true);
        assertEquals(item.AS.isEmpty(), true);
        assertEquals(item.TAS.isEmpty(), true);
        assertEquals(item.MH.isEmpty(), true);
        assertEquals(item.BVR.isEmpty(), true);
        assertEquals(item.GVR.isEmpty(), true);
        assertEquals(item.GV.isEmpty(), true);
        assertEquals(item.TAR.isEmpty(), true);
        assertEquals(item.TID.isEmpty(), true);
        assertEquals(item.TS.isEmpty(), true);
        assertEquals(item.MET.isEmpty(), true);
        assertEquals(item.ROA.isEmpty(), true);
        assertEquals(item.ARA.isEmpty(), true);
        assertEquals(item.SCC.isEmpty(), true);
        // clean up the field item
        item.MAM.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // End test for the MAM field

        // test for the GH field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.GH.unserialize(atxjStream);
        assertEquals(item.isEmpty(), false);
        // check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals(utils.byteArray2HexString(m_serial.toByteArray()), "02 ff");
        assertEquals(item.AOS.isEmpty(), true);
        assertEquals(item.TRD.isEmpty(), true);
        assertEquals(item.M3A.isEmpty(), true);
        assertEquals(item.QI.isEmpty(), true);
        assertEquals(item.TI.isEmpty(), true);
        assertEquals(item.MAM.isEmpty(), true);
        assertEquals(item.FL.isEmpty(), true);
        assertEquals(item.SAL.isEmpty(), true);
        assertEquals(item.FSA.isEmpty(), true);
        assertEquals(item.AS.isEmpty(), true);
        assertEquals(item.TAS.isEmpty(), true);
        assertEquals(item.MH.isEmpty(), true);
        assertEquals(item.BVR.isEmpty(), true);
        assertEquals(item.GVR.isEmpty(), true);
        assertEquals(item.GV.isEmpty(), true);
        assertEquals(item.TAR.isEmpty(), true);
        assertEquals(item.TID.isEmpty(), true);
        assertEquals(item.TS.isEmpty(), true);
        assertEquals(item.MET.isEmpty(), true);
        assertEquals(item.ROA.isEmpty(), true);
        assertEquals(item.ARA.isEmpty(), true);
        assertEquals(item.SCC.isEmpty(), true);
        // clean up the field item
        item.GH.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // End test for the GH field

        // test for the FL field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.FL.unserialize(atxjStream);
        assertEquals(item.isEmpty(), false);
        // check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals(utils.byteArray2HexString(m_serial.toByteArray()), "01 80 ff");
        assertEquals(item.AOS.isEmpty(), true);
        assertEquals(item.TRD.isEmpty(), true);
        assertEquals(item.M3A.isEmpty(), true);
        assertEquals(item.QI.isEmpty(), true);
        assertEquals(item.TI.isEmpty(), true);
        assertEquals(item.MAM.isEmpty(), true);
        assertEquals(item.GH.isEmpty(), true);
        assertEquals(item.SAL.isEmpty(), true);
        assertEquals(item.FSA.isEmpty(), true);
        assertEquals(item.AS.isEmpty(), true);
        assertEquals(item.TAS.isEmpty(), true);
        assertEquals(item.MH.isEmpty(), true);
        assertEquals(item.BVR.isEmpty(), true);
        assertEquals(item.GVR.isEmpty(), true);
        assertEquals(item.GV.isEmpty(), true);
        assertEquals(item.TAR.isEmpty(), true);
        assertEquals(item.TID.isEmpty(), true);
        assertEquals(item.TS.isEmpty(), true);
        assertEquals(item.MET.isEmpty(), true);
        assertEquals(item.ROA.isEmpty(), true);
        assertEquals(item.ARA.isEmpty(), true);
        assertEquals(item.SCC.isEmpty(), true);
        // clean up the field item
        item.FL.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // End test for the FL field

        // test for the SAL field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.SAL.unserialize(atxjStream);
        assertEquals(item.isEmpty(), false);
        // check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals(utils.byteArray2HexString(m_serial.toByteArray()), "01 40 ff");
        assertEquals(item.AOS.isEmpty(), true);
        assertEquals(item.TRD.isEmpty(), true);
        assertEquals(item.M3A.isEmpty(), true);
        assertEquals(item.QI.isEmpty(), true);
        assertEquals(item.TI.isEmpty(), true);
        assertEquals(item.MAM.isEmpty(), true);
        assertEquals(item.GH.isEmpty(), true);
        assertEquals(item.FL.isEmpty(), true);
        assertEquals(item.FSA.isEmpty(), true);
        assertEquals(item.AS.isEmpty(), true);
        assertEquals(item.TAS.isEmpty(), true);
        assertEquals(item.MH.isEmpty(), true);
        assertEquals(item.BVR.isEmpty(), true);
        assertEquals(item.GVR.isEmpty(), true);
        assertEquals(item.GV.isEmpty(), true);
        assertEquals(item.TAR.isEmpty(), true);
        assertEquals(item.TID.isEmpty(), true);
        assertEquals(item.TS.isEmpty(), true);
        assertEquals(item.MET.isEmpty(), true);
        assertEquals(item.ROA.isEmpty(), true);
        assertEquals(item.ARA.isEmpty(), true);
        assertEquals(item.SCC.isEmpty(), true);
        // clean up the field item
        item.SAL.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // End test for the SAL field

        // test for the FSA field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.FSA.unserialize(atxjStream);
        assertEquals(item.isEmpty(), false);
        // check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals(utils.byteArray2HexString(m_serial.toByteArray()), "01 20 ff");
        assertEquals(item.AOS.isEmpty(), true);
        assertEquals(item.TRD.isEmpty(), true);
        assertEquals(item.M3A.isEmpty(), true);
        assertEquals(item.QI.isEmpty(), true);
        assertEquals(item.TI.isEmpty(), true);
        assertEquals(item.MAM.isEmpty(), true);
        assertEquals(item.GH.isEmpty(), true);
        assertEquals(item.FL.isEmpty(), true);
        assertEquals(item.SAL.isEmpty(), true);
        assertEquals(item.AS.isEmpty(), true);
        assertEquals(item.TAS.isEmpty(), true);
        assertEquals(item.MH.isEmpty(), true);
        assertEquals(item.BVR.isEmpty(), true);
        assertEquals(item.GVR.isEmpty(), true);
        assertEquals(item.GV.isEmpty(), true);
        assertEquals(item.TAR.isEmpty(), true);
        assertEquals(item.TID.isEmpty(), true);
        assertEquals(item.TS.isEmpty(), true);
        assertEquals(item.MET.isEmpty(), true);
        assertEquals(item.ROA.isEmpty(), true);
        assertEquals(item.ARA.isEmpty(), true);
        assertEquals(item.SCC.isEmpty(), true);
        // clean up the field item
        item.FSA.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // End test for the FSA field

        // test for the AS field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.AS.unserialize(atxjStream);
        assertEquals(item.isEmpty(), false);
        // check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals(utils.byteArray2HexString(m_serial.toByteArray()), "01 10 ff");
        assertEquals(item.AOS.isEmpty(), true);
        assertEquals(item.TRD.isEmpty(), true);
        assertEquals(item.M3A.isEmpty(), true);
        assertEquals(item.QI.isEmpty(), true);
        assertEquals(item.TI.isEmpty(), true);
        assertEquals(item.MAM.isEmpty(), true);
        assertEquals(item.GH.isEmpty(), true);
        assertEquals(item.FL.isEmpty(), true);
        assertEquals(item.SAL.isEmpty(), true);
        assertEquals(item.FSA.isEmpty(), true);
        assertEquals(item.TAS.isEmpty(), true);
        assertEquals(item.MH.isEmpty(), true);
        assertEquals(item.BVR.isEmpty(), true);
        assertEquals(item.GVR.isEmpty(), true);
        assertEquals(item.GV.isEmpty(), true);
        assertEquals(item.TAR.isEmpty(), true);
        assertEquals(item.TID.isEmpty(), true);
        assertEquals(item.TS.isEmpty(), true);
        assertEquals(item.MET.isEmpty(), true);
        assertEquals(item.ROA.isEmpty(), true);
        assertEquals(item.ARA.isEmpty(), true);
        assertEquals(item.SCC.isEmpty(), true);
        // clean up the field item
        item.AS.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // End test for the AS field

        // test for the TAS field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.TAS.unserialize(atxjStream);
        assertEquals(item.isEmpty(), false);
        // check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals(utils.byteArray2HexString(m_serial.toByteArray()), "01 08 ff");
        assertEquals(item.AOS.isEmpty(), true);
        assertEquals(item.TRD.isEmpty(), true);
        assertEquals(item.M3A.isEmpty(), true);
        assertEquals(item.QI.isEmpty(), true);
        assertEquals(item.TI.isEmpty(), true);
        assertEquals(item.MAM.isEmpty(), true);
        assertEquals(item.GH.isEmpty(), true);
        assertEquals(item.FL.isEmpty(), true);
        assertEquals(item.SAL.isEmpty(), true);
        assertEquals(item.FSA.isEmpty(), true);
        assertEquals(item.AS.isEmpty(), true);
        assertEquals(item.MH.isEmpty(), true);
        assertEquals(item.BVR.isEmpty(), true);
        assertEquals(item.GVR.isEmpty(), true);
        assertEquals(item.GV.isEmpty(), true);
        assertEquals(item.TAR.isEmpty(), true);
        assertEquals(item.TID.isEmpty(), true);
        assertEquals(item.TS.isEmpty(), true);
        assertEquals(item.MET.isEmpty(), true);
        assertEquals(item.ROA.isEmpty(), true);
        assertEquals(item.ARA.isEmpty(), true);
        assertEquals(item.SCC.isEmpty(), true);
        // clean up the field item
        item.TAS.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // End test for the TAS field

        // test for the MH field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.MH.unserialize(atxjStream);
        assertEquals(item.isEmpty(), false);
        // check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals(utils.byteArray2HexString(m_serial.toByteArray()), "01 04 ff");
        assertEquals(item.AOS.isEmpty(), true);
        assertEquals(item.TRD.isEmpty(), true);
        assertEquals(item.M3A.isEmpty(), true);
        assertEquals(item.QI.isEmpty(), true);
        assertEquals(item.TI.isEmpty(), true);
        assertEquals(item.MAM.isEmpty(), true);
        assertEquals(item.GH.isEmpty(), true);
        assertEquals(item.FL.isEmpty(), true);
        assertEquals(item.SAL.isEmpty(), true);
        assertEquals(item.FSA.isEmpty(), true);
        assertEquals(item.AS.isEmpty(), true);
        assertEquals(item.TAS.isEmpty(), true);
        assertEquals(item.BVR.isEmpty(), true);
        assertEquals(item.GVR.isEmpty(), true);
        assertEquals(item.GV.isEmpty(), true);
        assertEquals(item.TAR.isEmpty(), true);
        assertEquals(item.TID.isEmpty(), true);
        assertEquals(item.TS.isEmpty(), true);
        assertEquals(item.MET.isEmpty(), true);
        assertEquals(item.ROA.isEmpty(), true);
        assertEquals(item.ARA.isEmpty(), true);
        assertEquals(item.SCC.isEmpty(), true);
        // clean up the field item
        item.MH.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // End test for the MH field

        // test for the BVR field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.BVR.unserialize(atxjStream);
        assertEquals(item.isEmpty(), false);
        // check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals(utils.byteArray2HexString(m_serial.toByteArray()), "01 02 ff");
        assertEquals(item.AOS.isEmpty(), true);
        assertEquals(item.TRD.isEmpty(), true);
        assertEquals(item.M3A.isEmpty(), true);
        assertEquals(item.QI.isEmpty(), true);
        assertEquals(item.TI.isEmpty(), true);
        assertEquals(item.MAM.isEmpty(), true);
        assertEquals(item.GH.isEmpty(), true);
        assertEquals(item.FL.isEmpty(), true);
        assertEquals(item.SAL.isEmpty(), true);
        assertEquals(item.FSA.isEmpty(), true);
        assertEquals(item.AS.isEmpty(), true);
        assertEquals(item.TAS.isEmpty(), true);
        assertEquals(item.MH.isEmpty(), true);
        assertEquals(item.GVR.isEmpty(), true);
        assertEquals(item.GV.isEmpty(), true);
        assertEquals(item.TAR.isEmpty(), true);
        assertEquals(item.TID.isEmpty(), true);
        assertEquals(item.TS.isEmpty(), true);
        assertEquals(item.MET.isEmpty(), true);
        assertEquals(item.ROA.isEmpty(), true);
        assertEquals(item.ARA.isEmpty(), true);
        assertEquals(item.SCC.isEmpty(), true);
        // clean up the field item
        item.BVR.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // End test for the BVR field

        // test for the GVR field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.GVR.unserialize(atxjStream);
        assertEquals(item.isEmpty(), false);
        // check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals(utils.byteArray2HexString(m_serial.toByteArray()), "01 01 80 ff");
        assertEquals(item.AOS.isEmpty(), true);
        assertEquals(item.TRD.isEmpty(), true);
        assertEquals(item.M3A.isEmpty(), true);
        assertEquals(item.QI.isEmpty(), true);
        assertEquals(item.TI.isEmpty(), true);
        assertEquals(item.MAM.isEmpty(), true);
        assertEquals(item.GH.isEmpty(), true);
        assertEquals(item.FL.isEmpty(), true);
        assertEquals(item.SAL.isEmpty(), true);
        assertEquals(item.FSA.isEmpty(), true);
        assertEquals(item.AS.isEmpty(), true);
        assertEquals(item.TAS.isEmpty(), true);
        assertEquals(item.MH.isEmpty(), true);
        assertEquals(item.BVR.isEmpty(), true);
        assertEquals(item.GV.isEmpty(), true);
        assertEquals(item.TAR.isEmpty(), true);
        assertEquals(item.TID.isEmpty(), true);
        assertEquals(item.TS.isEmpty(), true);
        assertEquals(item.MET.isEmpty(), true);
        assertEquals(item.ROA.isEmpty(), true);
        assertEquals(item.ARA.isEmpty(), true);
        assertEquals(item.SCC.isEmpty(), true);
        // clean up the field item
        item.GVR.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // End test for the GVR field

        // test for the GV field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.GV.unserialize(atxjStream);
        assertEquals(item.isEmpty(), false);
        // check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals(utils.byteArray2HexString(m_serial.toByteArray()), "01 01 40 ff");
        assertEquals(item.AOS.isEmpty(), true);
        assertEquals(item.TRD.isEmpty(), true);
        assertEquals(item.M3A.isEmpty(), true);
        assertEquals(item.QI.isEmpty(), true);
        assertEquals(item.TI.isEmpty(), true);
        assertEquals(item.MAM.isEmpty(), true);
        assertEquals(item.GH.isEmpty(), true);
        assertEquals(item.FL.isEmpty(), true);
        assertEquals(item.SAL.isEmpty(), true);
        assertEquals(item.FSA.isEmpty(), true);
        assertEquals(item.AS.isEmpty(), true);
        assertEquals(item.TAS.isEmpty(), true);
        assertEquals(item.MH.isEmpty(), true);
        assertEquals(item.BVR.isEmpty(), true);
        assertEquals(item.GVR.isEmpty(), true);
        assertEquals(item.TAR.isEmpty(), true);
        assertEquals(item.TID.isEmpty(), true);
        assertEquals(item.TS.isEmpty(), true);
        assertEquals(item.MET.isEmpty(), true);
        assertEquals(item.ROA.isEmpty(), true);
        assertEquals(item.ARA.isEmpty(), true);
        assertEquals(item.SCC.isEmpty(), true);
        // clean up the field item
        item.GV.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // End test for the GV field

        // test for the TAR field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.TAR.unserialize(atxjStream);
        assertEquals(item.isEmpty(), false);
        // check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals(utils.byteArray2HexString(m_serial.toByteArray()), "01 01 20 ff");
        assertEquals(item.AOS.isEmpty(), true);
        assertEquals(item.TRD.isEmpty(), true);
        assertEquals(item.M3A.isEmpty(), true);
        assertEquals(item.QI.isEmpty(), true);
        assertEquals(item.TI.isEmpty(), true);
        assertEquals(item.MAM.isEmpty(), true);
        assertEquals(item.GH.isEmpty(), true);
        assertEquals(item.FL.isEmpty(), true);
        assertEquals(item.SAL.isEmpty(), true);
        assertEquals(item.FSA.isEmpty(), true);
        assertEquals(item.AS.isEmpty(), true);
        assertEquals(item.TAS.isEmpty(), true);
        assertEquals(item.MH.isEmpty(), true);
        assertEquals(item.BVR.isEmpty(), true);
        assertEquals(item.GVR.isEmpty(), true);
        assertEquals(item.GV.isEmpty(), true);
        assertEquals(item.TID.isEmpty(), true);
        assertEquals(item.TS.isEmpty(), true);
        assertEquals(item.MET.isEmpty(), true);
        assertEquals(item.ROA.isEmpty(), true);
        assertEquals(item.ARA.isEmpty(), true);
        assertEquals(item.SCC.isEmpty(), true);
        // clean up the field item
        item.TAR.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // End test for the TAR field

        // test for the TID field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.TID.unserialize(atxjStream);
        assertEquals(item.isEmpty(), false);
        // check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals(utils.byteArray2HexString(m_serial.toByteArray()), "01 01 10 ff");
        assertEquals(item.AOS.isEmpty(), true);
        assertEquals(item.TRD.isEmpty(), true);
        assertEquals(item.M3A.isEmpty(), true);
        assertEquals(item.QI.isEmpty(), true);
        assertEquals(item.TI.isEmpty(), true);
        assertEquals(item.MAM.isEmpty(), true);
        assertEquals(item.GH.isEmpty(), true);
        assertEquals(item.FL.isEmpty(), true);
        assertEquals(item.SAL.isEmpty(), true);
        assertEquals(item.FSA.isEmpty(), true);
        assertEquals(item.AS.isEmpty(), true);
        assertEquals(item.TAS.isEmpty(), true);
        assertEquals(item.MH.isEmpty(), true);
        assertEquals(item.BVR.isEmpty(), true);
        assertEquals(item.GVR.isEmpty(), true);
        assertEquals(item.GV.isEmpty(), true);
        assertEquals(item.TAR.isEmpty(), true);
        assertEquals(item.TS.isEmpty(), true);
        assertEquals(item.MET.isEmpty(), true);
        assertEquals(item.ROA.isEmpty(), true);
        assertEquals(item.ARA.isEmpty(), true);
        assertEquals(item.SCC.isEmpty(), true);
        // clean up the field item
        item.TID.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // End test for the TID field

        // test for the TS field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.TS.unserialize(atxjStream);
        assertEquals(item.isEmpty(), false);
        // check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals(utils.byteArray2HexString(m_serial.toByteArray()), "01 01 08 ff");
        assertEquals(item.AOS.isEmpty(), true);
        assertEquals(item.TRD.isEmpty(), true);
        assertEquals(item.M3A.isEmpty(), true);
        assertEquals(item.QI.isEmpty(), true);
        assertEquals(item.TI.isEmpty(), true);
        assertEquals(item.MAM.isEmpty(), true);
        assertEquals(item.GH.isEmpty(), true);
        assertEquals(item.FL.isEmpty(), true);
        assertEquals(item.SAL.isEmpty(), true);
        assertEquals(item.FSA.isEmpty(), true);
        assertEquals(item.AS.isEmpty(), true);
        assertEquals(item.TAS.isEmpty(), true);
        assertEquals(item.MH.isEmpty(), true);
        assertEquals(item.BVR.isEmpty(), true);
        assertEquals(item.GVR.isEmpty(), true);
        assertEquals(item.GV.isEmpty(), true);
        assertEquals(item.TAR.isEmpty(), true);
        assertEquals(item.TID.isEmpty(), true);
        assertEquals(item.MET.isEmpty(), true);
        assertEquals(item.ROA.isEmpty(), true);
        assertEquals(item.ARA.isEmpty(), true);
        assertEquals(item.SCC.isEmpty(), true);
        // clean up the field item
        item.TS.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // End test for the TS field

        // test for the MET field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.MET.unserialize(atxjStream);
        assertEquals(item.isEmpty(), false);
        // check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals(utils.byteArray2HexString(m_serial.toByteArray()), "01 01 04 ff");
        assertEquals(item.AOS.isEmpty(), true);
        assertEquals(item.TRD.isEmpty(), true);
        assertEquals(item.M3A.isEmpty(), true);
        assertEquals(item.QI.isEmpty(), true);
        assertEquals(item.TI.isEmpty(), true);
        assertEquals(item.MAM.isEmpty(), true);
        assertEquals(item.GH.isEmpty(), true);
        assertEquals(item.FL.isEmpty(), true);
        assertEquals(item.SAL.isEmpty(), true);
        assertEquals(item.FSA.isEmpty(), true);
        assertEquals(item.AS.isEmpty(), true);
        assertEquals(item.TAS.isEmpty(), true);
        assertEquals(item.MH.isEmpty(), true);
        assertEquals(item.BVR.isEmpty(), true);
        assertEquals(item.GVR.isEmpty(), true);
        assertEquals(item.GV.isEmpty(), true);
        assertEquals(item.TAR.isEmpty(), true);
        assertEquals(item.TID.isEmpty(), true);
        assertEquals(item.TS.isEmpty(), true);
        assertEquals(item.ROA.isEmpty(), true);
        assertEquals(item.ARA.isEmpty(), true);
        assertEquals(item.SCC.isEmpty(), true);
        // clean up the field item
        item.MET.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // End test for the MET field

        // test for the ROA field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.ROA.unserialize(atxjStream);
        assertEquals(item.isEmpty(), false);
        // check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals(utils.byteArray2HexString(m_serial.toByteArray()), "01 01 02 ff");
        assertEquals(item.AOS.isEmpty(), true);
        assertEquals(item.TRD.isEmpty(), true);
        assertEquals(item.M3A.isEmpty(), true);
        assertEquals(item.QI.isEmpty(), true);
        assertEquals(item.TI.isEmpty(), true);
        assertEquals(item.MAM.isEmpty(), true);
        assertEquals(item.GH.isEmpty(), true);
        assertEquals(item.FL.isEmpty(), true);
        assertEquals(item.SAL.isEmpty(), true);
        assertEquals(item.FSA.isEmpty(), true);
        assertEquals(item.AS.isEmpty(), true);
        assertEquals(item.TAS.isEmpty(), true);
        assertEquals(item.MH.isEmpty(), true);
        assertEquals(item.BVR.isEmpty(), true);
        assertEquals(item.GVR.isEmpty(), true);
        assertEquals(item.GV.isEmpty(), true);
        assertEquals(item.TAR.isEmpty(), true);
        assertEquals(item.TID.isEmpty(), true);
        assertEquals(item.TS.isEmpty(), true);
        assertEquals(item.MET.isEmpty(), true);
        assertEquals(item.ARA.isEmpty(), true);
        assertEquals(item.SCC.isEmpty(), true);
        // clean up the field item
        item.ROA.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // End test for the ROA field

        // test for the ARA field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.ARA.unserialize(atxjStream);
        assertEquals(item.isEmpty(), false);
        // check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals(utils.byteArray2HexString(m_serial.toByteArray()), "01 01 01 80 ff");
        assertEquals(item.AOS.isEmpty(), true);
        assertEquals(item.TRD.isEmpty(), true);
        assertEquals(item.M3A.isEmpty(), true);
        assertEquals(item.QI.isEmpty(), true);
        assertEquals(item.TI.isEmpty(), true);
        assertEquals(item.MAM.isEmpty(), true);
        assertEquals(item.GH.isEmpty(), true);
        assertEquals(item.FL.isEmpty(), true);
        assertEquals(item.SAL.isEmpty(), true);
        assertEquals(item.FSA.isEmpty(), true);
        assertEquals(item.AS.isEmpty(), true);
        assertEquals(item.TAS.isEmpty(), true);
        assertEquals(item.MH.isEmpty(), true);
        assertEquals(item.BVR.isEmpty(), true);
        assertEquals(item.GVR.isEmpty(), true);
        assertEquals(item.GV.isEmpty(), true);
        assertEquals(item.TAR.isEmpty(), true);
        assertEquals(item.TID.isEmpty(), true);
        assertEquals(item.TS.isEmpty(), true);
        assertEquals(item.MET.isEmpty(), true);
        assertEquals(item.ROA.isEmpty(), true);
        assertEquals(item.SCC.isEmpty(), true);
        // clean up the field item
        item.ARA.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // End test for the ARA field

        // test for the SCC field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.SCC.unserialize(atxjStream);
        assertEquals(item.isEmpty(), false);
        // check the result of serializing the item
        m_serial.reset();
        item.serialize(m_serial);
        assertEquals(utils.byteArray2HexString(m_serial.toByteArray()), "01 01 01 40 ff");
        assertEquals(item.AOS.isEmpty(), true);
        assertEquals(item.TRD.isEmpty(), true);
        assertEquals(item.M3A.isEmpty(), true);
        assertEquals(item.QI.isEmpty(), true);
        assertEquals(item.TI.isEmpty(), true);
        assertEquals(item.MAM.isEmpty(), true);
        assertEquals(item.GH.isEmpty(), true);
        assertEquals(item.FL.isEmpty(), true);
        assertEquals(item.SAL.isEmpty(), true);
        assertEquals(item.FSA.isEmpty(), true);
        assertEquals(item.AS.isEmpty(), true);
        assertEquals(item.TAS.isEmpty(), true);
        assertEquals(item.MH.isEmpty(), true);
        assertEquals(item.BVR.isEmpty(), true);
        assertEquals(item.GVR.isEmpty(), true);
        assertEquals(item.GV.isEmpty(), true);
        assertEquals(item.TAR.isEmpty(), true);
        assertEquals(item.TID.isEmpty(), true);
        assertEquals(item.TS.isEmpty(), true);
        assertEquals(item.MET.isEmpty(), true);
        assertEquals(item.ROA.isEmpty(), true);
        assertEquals(item.ARA.isEmpty(), true);
        // clean up the field item
        item.SCC.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // End test for the SCC field

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("uap methods")
    public void uapTest() {
        // TEST 2
        // 1. verify that as setting a single field of the item the UAP is filled in
        // 2. each time the item is cleaned up, the UAP becomes empty
        final Ci021_295_DataAges item = new Ci021_295_DataAges();
        // Link the item to the UAP
        item.setUAPFRN(this, 5);
        // Verify that the item is empty
        assertEquals(item.isEmpty(), true);
        // Verify that uap is empty
        assertTrue(m_uap.to_string().isEmpty());

        byte[] src;
        AtxjArrayInputStream atxjStream;

        // TEST 2
        // load the AOS field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.AOS.unserialize(atxjStream);
        // verify that now the UAP is not empty
        assertEquals(m_uap.to_string(), "00000100");
        // clean up the field item
        item.AOS.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // verify that the UAP is empty
        assertTrue(m_uap.to_string().isEmpty() == true);
        // End test for the AOS field

        // load the TRD field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.TRD.unserialize(atxjStream);
        // verify that now the UAP is not empty
        assertEquals(m_uap.to_string(), "00000100");
        // clean up the field item
        item.TRD.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // verify that the UAP is empty
        assertTrue(m_uap.to_string().isEmpty() == true);
        // End test for the TRD field

        // load the M3A field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.M3A.unserialize(atxjStream);
        // verify that now the UAP is not empty
        assertEquals(m_uap.to_string(), "00000100");
        // clean up the field item
        item.M3A.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // verify that the UAP is empty
        assertTrue(m_uap.to_string().isEmpty() == true);
        // End test for the M3A field

        // load the QI field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.QI.unserialize(atxjStream);
        // verify that now the UAP is not empty
        assertEquals(m_uap.to_string(), "00000100");
        // clean up the field item
        item.QI.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // verify that the UAP is empty
        assertTrue(m_uap.to_string().isEmpty() == true);
        // End test for the QI field

        // load the TI field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.TI.unserialize(atxjStream);
        // verify that now the UAP is not empty
        assertEquals(m_uap.to_string(), "00000100");
        // clean up the field item
        item.TI.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // verify that the UAP is empty
        assertTrue(m_uap.to_string().isEmpty() == true);
        // End test for the TI field

        // load the MAM field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.MAM.unserialize(atxjStream);
        // verify that now the UAP is not empty
        assertEquals(m_uap.to_string(), "00000100");
        // clean up the field item
        item.MAM.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // verify that the UAP is empty
        assertTrue(m_uap.to_string().isEmpty() == true);
        // End test for the MAM field

        // load the GH field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.GH.unserialize(atxjStream);
        // verify that now the UAP is not empty
        assertEquals(m_uap.to_string(), "00000100");
        // clean up the field item
        item.GH.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // verify that the UAP is empty
        assertTrue(m_uap.to_string().isEmpty() == true);
        // End test for the GH field

        // load the FL field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.FL.unserialize(atxjStream);
        // verify that now the UAP is not empty
        assertEquals(m_uap.to_string(), "00000100");
        // clean up the field item
        item.FL.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // verify that the UAP is empty
        assertTrue(m_uap.to_string().isEmpty() == true);
        // End test for the FL field

        // load the SAL field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.SAL.unserialize(atxjStream);
        // verify that now the UAP is not empty
        assertEquals(m_uap.to_string(), "00000100");
        // clean up the field item
        item.SAL.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // verify that the UAP is empty
        assertTrue(m_uap.to_string().isEmpty() == true);
        // End test for the SAL field

        // load the FSA field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.FSA.unserialize(atxjStream);
        // verify that now the UAP is not empty
        assertEquals(m_uap.to_string(), "00000100");
        // clean up the field item
        item.FSA.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // verify that the UAP is empty
        assertTrue(m_uap.to_string().isEmpty() == true);
        // End test for the FSA field

        // load the AS field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.AS.unserialize(atxjStream);
        // verify that now the UAP is not empty
        assertEquals(m_uap.to_string(), "00000100");
        // clean up the field item
        item.AS.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // verify that the UAP is empty
        assertTrue(m_uap.to_string().isEmpty() == true);
        // End test for the AS field

        // load the TAS field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.TAS.unserialize(atxjStream);
        // verify that now the UAP is not empty
        assertEquals(m_uap.to_string(), "00000100");
        // clean up the field item
        item.TAS.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // verify that the UAP is empty
        assertTrue(m_uap.to_string().isEmpty() == true);
        // End test for the TAS field

        // load the MH field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.MH.unserialize(atxjStream);
        // verify that now the UAP is not empty
        assertEquals(m_uap.to_string(), "00000100");
        // clean up the field item
        item.MH.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // verify that the UAP is empty
        assertTrue(m_uap.to_string().isEmpty() == true);
        // End test for the MH field

        // load the BVR field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.BVR.unserialize(atxjStream);
        // verify that now the UAP is not empty
        assertEquals(m_uap.to_string(), "00000100");
        // clean up the field item
        item.BVR.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // verify that the UAP is empty
        assertTrue(m_uap.to_string().isEmpty() == true);
        // End test for the BVR field

        // load the GVR field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.GVR.unserialize(atxjStream);
        // verify that now the UAP is not empty
        assertEquals(m_uap.to_string(), "00000100");
        // clean up the field item
        item.GVR.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // verify that the UAP is empty
        assertTrue(m_uap.to_string().isEmpty() == true);
        // End test for the GVR field

        // load the GV field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.GV.unserialize(atxjStream);
        // verify that now the UAP is not empty
        assertEquals(m_uap.to_string(), "00000100");
        // clean up the field item
        item.GV.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // verify that the UAP is empty
        assertTrue(m_uap.to_string().isEmpty() == true);
        // End test for the GV field

        // load the TAR field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.TAR.unserialize(atxjStream);
        // verify that now the UAP is not empty
        assertEquals(m_uap.to_string(), "00000100");
        // clean up the field item
        item.TAR.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // verify that the UAP is empty
        assertTrue(m_uap.to_string().isEmpty() == true);
        // End test for the TAR field

        // load the TID field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.TID.unserialize(atxjStream);
        // verify that now the UAP is not empty
        assertEquals(m_uap.to_string(), "00000100");
        // clean up the field item
        item.TID.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // verify that the UAP is empty
        assertTrue(m_uap.to_string().isEmpty() == true);
        // End test for the TID field

        // load the TS field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.TS.unserialize(atxjStream);
        // verify that now the UAP is not empty
        assertEquals(m_uap.to_string(), "00000100");
        // clean up the field item
        item.TS.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // verify that the UAP is empty
        assertTrue(m_uap.to_string().isEmpty() == true);
        // End test for the TS field

        // load the MET field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.MET.unserialize(atxjStream);
        // verify that now the UAP is not empty
        assertEquals(m_uap.to_string(), "00000100");
        // clean up the field item
        item.MET.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // verify that the UAP is empty
        assertTrue(m_uap.to_string().isEmpty() == true);
        // End test for the MET field

        // load the ROA field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.ROA.unserialize(atxjStream);
        // verify that now the UAP is not empty
        assertEquals(m_uap.to_string(), "00000100");
        // clean up the field item
        item.ROA.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // verify that the UAP is empty
        assertTrue(m_uap.to_string().isEmpty() == true);
        // End test for the ROA field

        // load the ARA field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.ARA.unserialize(atxjStream);
        // verify that now the UAP is not empty
        assertEquals(m_uap.to_string(), "00000100");
        // clean up the field item
        item.ARA.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // verify that the UAP is empty
        assertTrue(m_uap.to_string().isEmpty() == true);
        // End test for the ARA field

        // load the SCC field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item.SCC.unserialize(atxjStream);
        // verify that now the UAP is not empty
        assertEquals(m_uap.to_string(), "00000100");
        // clean up the field item
        item.SCC.clear();
        // verify that item is empty
        assertEquals(item.isEmpty(), true);
        // verify that the UAP is empty
        assertTrue(m_uap.to_string().isEmpty() == true);
        // End test for the SCC field

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("serialize methods")
    public void serializeTest() {
        // TEST 3
        final Ci021_295_DataAges item_src = new Ci021_295_DataAges();

        final Ci021_295_DataAges item_dst = new Ci021_295_DataAges();
        item_src.setUAPFRN(this, 5);
        assertEquals(item_src.isEmpty(), true);
        assertEquals(m_uap.isEmpty(), true);

        byte[] src;
        AtxjArrayInputStream atxjStream;

        // TEST 3
        // upload the AOS field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.AOS.unserialize(atxjStream);
        // upload the TRD field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.TRD.unserialize(atxjStream);
        // upload the M3A field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.M3A.unserialize(atxjStream);
        // upload the QI field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.QI.unserialize(atxjStream);
        // upload the TI field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.TI.unserialize(atxjStream);
        // upload the MAM field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.MAM.unserialize(atxjStream);
        // upload the GH field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.GH.unserialize(atxjStream);
        // upload the FL field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.FL.unserialize(atxjStream);
        // upload the SAL field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.SAL.unserialize(atxjStream);
        // upload the FSA field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.FSA.unserialize(atxjStream);
        // upload the AS field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.AS.unserialize(atxjStream);
        // upload the TAS field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.TAS.unserialize(atxjStream);
        // upload the MH field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.MH.unserialize(atxjStream);
        // upload the BVR field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.BVR.unserialize(atxjStream);
        // upload the GVR field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.GVR.unserialize(atxjStream);
        // upload the GV field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.GV.unserialize(atxjStream);
        // upload the TAR field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.TAR.unserialize(atxjStream);
        // upload the TID field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.TID.unserialize(atxjStream);
        // upload the TS field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.TS.unserialize(atxjStream);
        // upload the MET field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.MET.unserialize(atxjStream);
        // upload the ROA field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.ROA.unserialize(atxjStream);
        // upload the ARA field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.ARA.unserialize(atxjStream);
        // upload the SCC field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.SCC.unserialize(atxjStream);
        // serialize item_src
        m_serial.reset();
        item_src.serialize(m_serial);

        // unserialize item_dst
        atxjStream = new AtxjArrayInputStream(m_serial.toByteArray());
        item_dst.unserialize(atxjStream);

        assertEquals(item_src.AOS.getAOS(), item_dst.AOS.getAOS());
        assertEquals(item_src.TRD.getTRD(), item_dst.TRD.getTRD());
        assertEquals(item_src.M3A.getM3A(), item_dst.M3A.getM3A());
        assertEquals(item_src.QI.getQI(), item_dst.QI.getQI());
        assertEquals(item_src.TI.getTI(), item_dst.TI.getTI());
        assertEquals(item_src.MAM.getMAM(), item_dst.MAM.getMAM());
        assertEquals(item_src.GH.getGH(), item_dst.GH.getGH());
        assertEquals(item_src.FL.getFL(), item_dst.FL.getFL());
        assertEquals(item_src.SAL.getSAL(), item_dst.SAL.getSAL());
        assertEquals(item_src.FSA.getFSA(), item_dst.FSA.getFSA());
        assertEquals(item_src.AS.getAS(), item_dst.AS.getAS());
        assertEquals(item_src.TAS.getTAS(), item_dst.TAS.getTAS());
        assertEquals(item_src.MH.getMH(), item_dst.MH.getMH());
        assertEquals(item_src.BVR.getBVR(), item_dst.BVR.getBVR());
        assertEquals(item_src.GVR.getGVR(), item_dst.GVR.getGVR());
        assertEquals(item_src.GV.getGV(), item_dst.GV.getGV());
        assertEquals(item_src.TAR.getTAR(), item_dst.TAR.getTAR());
        assertEquals(item_src.TID.getTID(), item_dst.TID.getTID());
        assertEquals(item_src.TS.getTS(), item_dst.TS.getTS());
        assertEquals(item_src.MET.getMET(), item_dst.MET.getMET());
        assertEquals(item_src.ROA.getROA(), item_dst.ROA.getROA());
        assertEquals(item_src.ARA.getARA(), item_dst.ARA.getARA());
        assertEquals(item_src.SCC.getSCC(), item_dst.SCC.getSCC());
        assertEquals(item_src.isAOSSet(), item_dst.isAOSSet());
        assertEquals(item_src.isTRDSet(), item_dst.isTRDSet());
        assertEquals(item_src.isM3ASet(), item_dst.isM3ASet());
        assertEquals(item_src.isQISet(), item_dst.isQISet());
        assertEquals(item_src.isTISet(), item_dst.isTISet());
        assertEquals(item_src.isMAMSet(), item_dst.isMAMSet());
        assertEquals(item_src.isGHSet(), item_dst.isGHSet());
        assertEquals(item_src.isFX1Set(), item_dst.isFX1Set());
        assertEquals(item_src.isFLSet(), item_dst.isFLSet());
        assertEquals(item_src.isSALSet(), item_dst.isSALSet());
        assertEquals(item_src.isFSASet(), item_dst.isFSASet());
        assertEquals(item_src.isASSet(), item_dst.isASSet());
        assertEquals(item_src.isTASSet(), item_dst.isTASSet());
        assertEquals(item_src.isMHSet(), item_dst.isMHSet());
        assertEquals(item_src.isBVRSet(), item_dst.isBVRSet());
        assertEquals(item_src.isFX2Set(), item_dst.isFX2Set());
        assertEquals(item_src.isGVRSet(), item_dst.isGVRSet());
        assertEquals(item_src.isGVSet(), item_dst.isGVSet());
        assertEquals(item_src.isTARSet(), item_dst.isTARSet());
        assertEquals(item_src.isTIDSet(), item_dst.isTIDSet());
        assertEquals(item_src.isTSSet(), item_dst.isTSSet());
        assertEquals(item_src.isMETSet(), item_dst.isMETSet());
        assertEquals(item_src.isROASet(), item_dst.isROASet());
        assertEquals(item_src.isFX3Set(), item_dst.isFX3Set());
        assertEquals(item_src.isARASet(), item_dst.isARASet());
        assertEquals(item_src.isSCCSet(), item_dst.isSCCSet());
        assertEquals(item_src.isFX4Set(), item_dst.isFX4Set());

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("unserialize methods")
    public void unserializeTest() {
        // TEST 5
        // Verify that an assigned item does not inherit the capability
        // of setting the UAP of the source item

        // check that the UAP is empty
        assertTrue(m_uap.to_string().isEmpty());

        final Ci021_295_DataAges item_src = new Ci021_295_DataAges();
        // link the uap to the item
        item_src.setUAPFRN(this, 17);

        AtxjArrayInputStream atxjStream;

        // set the item
        // upload the AOS field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.AOS.unserialize(atxjStream);
        // upload the TRD field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.TRD.unserialize(atxjStream);
        // upload the M3A field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.M3A.unserialize(atxjStream);
        // upload the QI field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.QI.unserialize(atxjStream);
        // upload the TI field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.TI.unserialize(atxjStream);
        // upload the MAM field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.MAM.unserialize(atxjStream);
        // upload the GH field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.GH.unserialize(atxjStream);
        // upload the FL field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.FL.unserialize(atxjStream);
        // upload the SAL field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.SAL.unserialize(atxjStream);
        // upload the FSA field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.FSA.unserialize(atxjStream);
        // upload the AS field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.AS.unserialize(atxjStream);
        // upload the TAS field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.TAS.unserialize(atxjStream);
        // upload the MH field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.MH.unserialize(atxjStream);
        // upload the BVR field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.BVR.unserialize(atxjStream);
        // upload the GVR field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.GVR.unserialize(atxjStream);
        // upload the GV field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.GV.unserialize(atxjStream);
        // upload the TAR field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.TAR.unserialize(atxjStream);
        // upload the TID field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.TID.unserialize(atxjStream);
        // upload the TS field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.TS.unserialize(atxjStream);
        // upload the MET field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.MET.unserialize(atxjStream);
        // upload the ROA field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.ROA.unserialize(atxjStream);
        // upload the ARA field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.ARA.unserialize(atxjStream);
        // upload the SCC field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.SCC.unserialize(atxjStream);

        assertEquals(item_src.isEmpty(), false);

        // verify that the UAP is changed: bit 17 high (17 starting from 0)
        assertEquals(m_uap.to_string(), "00000001 00000001 01000000");

        // destination item
        final Ci021_295_DataAges item_dst = new Ci021_295_DataAges();
        assertEquals(item_dst.isEmpty(), true);

        item_dst.set(item_src);

        // verify the correctness of the assignment
        assertEquals(item_src.AOS.getAOS(), item_dst.AOS.getAOS());
        assertEquals(item_src.TRD.getTRD(), item_dst.TRD.getTRD());
        assertEquals(item_src.M3A.getM3A(), item_dst.M3A.getM3A());
        assertEquals(item_src.QI.getQI(), item_dst.QI.getQI());
        assertEquals(item_src.TI.getTI(), item_dst.TI.getTI());
        assertEquals(item_src.MAM.getMAM(), item_dst.MAM.getMAM());
        assertEquals(item_src.GH.getGH(), item_dst.GH.getGH());
        assertEquals(item_src.FL.getFL(), item_dst.FL.getFL());
        assertEquals(item_src.SAL.getSAL(), item_dst.SAL.getSAL());
        assertEquals(item_src.FSA.getFSA(), item_dst.FSA.getFSA());
        assertEquals(item_src.AS.getAS(), item_dst.AS.getAS());
        assertEquals(item_src.TAS.getTAS(), item_dst.TAS.getTAS());
        assertEquals(item_src.MH.getMH(), item_dst.MH.getMH());
        assertEquals(item_src.BVR.getBVR(), item_dst.BVR.getBVR());
        assertEquals(item_src.GVR.getGVR(), item_dst.GVR.getGVR());
        assertEquals(item_src.GV.getGV(), item_dst.GV.getGV());
        assertEquals(item_src.TAR.getTAR(), item_dst.TAR.getTAR());
        assertEquals(item_src.TID.getTID(), item_dst.TID.getTID());
        assertEquals(item_src.TS.getTS(), item_dst.TS.getTS());
        assertEquals(item_src.MET.getMET(), item_dst.MET.getMET());
        assertEquals(item_src.ROA.getROA(), item_dst.ROA.getROA());
        assertEquals(item_src.ARA.getARA(), item_dst.ARA.getARA());
        assertEquals(item_src.SCC.getSCC(), item_dst.SCC.getSCC());
        assertEquals(item_src.isAOSSet(), item_dst.isAOSSet());
        assertEquals(item_src.isTRDSet(), item_dst.isTRDSet());
        assertEquals(item_src.isM3ASet(), item_dst.isM3ASet());
        assertEquals(item_src.isQISet(), item_dst.isQISet());
        assertEquals(item_src.isTISet(), item_dst.isTISet());
        assertEquals(item_src.isMAMSet(), item_dst.isMAMSet());
        assertEquals(item_src.isGHSet(), item_dst.isGHSet());
        assertEquals(item_src.isFX1Set(), item_dst.isFX1Set());
        assertEquals(item_src.isFLSet(), item_dst.isFLSet());
        assertEquals(item_src.isSALSet(), item_dst.isSALSet());
        assertEquals(item_src.isFSASet(), item_dst.isFSASet());
        assertEquals(item_src.isASSet(), item_dst.isASSet());
        assertEquals(item_src.isTASSet(), item_dst.isTASSet());
        assertEquals(item_src.isMHSet(), item_dst.isMHSet());
        assertEquals(item_src.isBVRSet(), item_dst.isBVRSet());
        assertEquals(item_src.isFX2Set(), item_dst.isFX2Set());
        assertEquals(item_src.isGVRSet(), item_dst.isGVRSet());
        assertEquals(item_src.isGVSet(), item_dst.isGVSet());
        assertEquals(item_src.isTARSet(), item_dst.isTARSet());
        assertEquals(item_src.isTIDSet(), item_dst.isTIDSet());
        assertEquals(item_src.isTSSet(), item_dst.isTSSet());
        assertEquals(item_src.isMETSet(), item_dst.isMETSet());
        assertEquals(item_src.isROASet(), item_dst.isROASet());
        assertEquals(item_src.isFX3Set(), item_dst.isFX3Set());
        assertEquals(item_src.isARASet(), item_dst.isARASet());
        assertEquals(item_src.isSCCSet(), item_dst.isSCCSet());
        assertEquals(item_src.isFX4Set(), item_dst.isFX4Set());

        assertEquals(item_dst.isEmpty(), false);

        // Verify that clearing the item_dst, the UAP does not change
        item_dst.clear();

        // verify that the UAP is not changed: bit 17 high (17 startingfrom 0)
        assertEquals(m_uap.to_string(), "00000001 00000001 01000000");

        // clear the item and verify that the UAP becomes empty
        item_src.clear();
        // verify that the UAP is not changed: bit 17 high
        assertEquals(m_uap.to_string(), "");
        assertTrue(m_uap.to_string().isEmpty());
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("assignment methods")
    public void assignmentTest() {
        // TEST 6
        // Verify that a copy of an item linked to a UAP modify the UAP

        // check that the UAP is empty
        assertTrue(m_uap.to_string().isEmpty());

        final Ci021_295_DataAges item_src = new Ci021_295_DataAges();
        // link the uap to the item
        item_src.setUAPFRN(this, 10);

        AtxjArrayInputStream atxjStream;

        // set the item
        // TEST 6
        // upload the AOS field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.AOS.unserialize(atxjStream);
        // upload the TRD field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.TRD.unserialize(atxjStream);
        // upload the M3A field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.M3A.unserialize(atxjStream);
        // upload the QI field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.QI.unserialize(atxjStream);
        // upload the TI field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.TI.unserialize(atxjStream);
        // upload the MAM field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.MAM.unserialize(atxjStream);
        // upload the GH field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.GH.unserialize(atxjStream);
        // upload the FL field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.FL.unserialize(atxjStream);
        // upload the SAL field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.SAL.unserialize(atxjStream);
        // upload the FSA field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.FSA.unserialize(atxjStream);
        // upload the AS field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.AS.unserialize(atxjStream);
        // upload the TAS field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.TAS.unserialize(atxjStream);
        // upload the MH field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.MH.unserialize(atxjStream);
        // upload the BVR field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.BVR.unserialize(atxjStream);
        // upload the GVR field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.GVR.unserialize(atxjStream);
        // upload the GV field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.GV.unserialize(atxjStream);
        // upload the TAR field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.TAR.unserialize(atxjStream);
        // upload the TID field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.TID.unserialize(atxjStream);
        // upload the TS field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.TS.unserialize(atxjStream);
        // upload the MET field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.MET.unserialize(atxjStream);
        // upload the ROA field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.ROA.unserialize(atxjStream);
        // upload the ARA field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.ARA.unserialize(atxjStream);
        // upload the SCC field
        atxjStream = new AtxjArrayInputStream(utils.hexString2ByteArray("ff"));
        item_src.SCC.unserialize(atxjStream);

        assertEquals(item_src.isEmpty(), false);
        // verify that the UAP has been changed: bit 10 high (10 startingfrom 0)
        assertEquals(m_uap.to_string(), "00000001 00100000");

        // Copy
        final Ci021_295_DataAges item_dst = new Ci021_295_DataAges(item_src);

        assertEquals(item_src.AOS.getAOS(), item_dst.AOS.getAOS());
        assertEquals(item_src.TRD.getTRD(), item_dst.TRD.getTRD());
        assertEquals(item_src.M3A.getM3A(), item_dst.M3A.getM3A());
        assertEquals(item_src.QI.getQI(), item_dst.QI.getQI());
        assertEquals(item_src.TI.getTI(), item_dst.TI.getTI());
        assertEquals(item_src.MAM.getMAM(), item_dst.MAM.getMAM());
        assertEquals(item_src.GH.getGH(), item_dst.GH.getGH());
        assertEquals(item_src.FL.getFL(), item_dst.FL.getFL());
        assertEquals(item_src.SAL.getSAL(), item_dst.SAL.getSAL());
        assertEquals(item_src.FSA.getFSA(), item_dst.FSA.getFSA());
        assertEquals(item_src.AS.getAS(), item_dst.AS.getAS());
        assertEquals(item_src.TAS.getTAS(), item_dst.TAS.getTAS());
        assertEquals(item_src.MH.getMH(), item_dst.MH.getMH());
        assertEquals(item_src.BVR.getBVR(), item_dst.BVR.getBVR());
        assertEquals(item_src.GVR.getGVR(), item_dst.GVR.getGVR());
        assertEquals(item_src.GV.getGV(), item_dst.GV.getGV());
        assertEquals(item_src.TAR.getTAR(), item_dst.TAR.getTAR());
        assertEquals(item_src.TID.getTID(), item_dst.TID.getTID());
        assertEquals(item_src.TS.getTS(), item_dst.TS.getTS());
        assertEquals(item_src.MET.getMET(), item_dst.MET.getMET());
        assertEquals(item_src.ROA.getROA(), item_dst.ROA.getROA());
        assertEquals(item_src.ARA.getARA(), item_dst.ARA.getARA());
        assertEquals(item_src.SCC.getSCC(), item_dst.SCC.getSCC());
        assertEquals(item_src.isAOSSet(), item_dst.isAOSSet());
        assertEquals(item_src.isTRDSet(), item_dst.isTRDSet());
        assertEquals(item_src.isM3ASet(), item_dst.isM3ASet());
        assertEquals(item_src.isQISet(), item_dst.isQISet());
        assertEquals(item_src.isTISet(), item_dst.isTISet());
        assertEquals(item_src.isMAMSet(), item_dst.isMAMSet());
        assertEquals(item_src.isGHSet(), item_dst.isGHSet());
        assertEquals(item_src.isFX1Set(), item_dst.isFX1Set());
        assertEquals(item_src.isFLSet(), item_dst.isFLSet());
        assertEquals(item_src.isSALSet(), item_dst.isSALSet());
        assertEquals(item_src.isFSASet(), item_dst.isFSASet());
        assertEquals(item_src.isASSet(), item_dst.isASSet());
        assertEquals(item_src.isTASSet(), item_dst.isTASSet());
        assertEquals(item_src.isMHSet(), item_dst.isMHSet());
        assertEquals(item_src.isBVRSet(), item_dst.isBVRSet());
        assertEquals(item_src.isFX2Set(), item_dst.isFX2Set());
        assertEquals(item_src.isGVRSet(), item_dst.isGVRSet());
        assertEquals(item_src.isGVSet(), item_dst.isGVSet());
        assertEquals(item_src.isTARSet(), item_dst.isTARSet());
        assertEquals(item_src.isTIDSet(), item_dst.isTIDSet());
        assertEquals(item_src.isTSSet(), item_dst.isTSSet());
        assertEquals(item_src.isMETSet(), item_dst.isMETSet());
        assertEquals(item_src.isROASet(), item_dst.isROASet());
        assertEquals(item_src.isFX3Set(), item_dst.isFX3Set());
        assertEquals(item_src.isARASet(), item_dst.isARASet());
        assertEquals(item_src.isSCCSet(), item_dst.isSCCSet());
        assertEquals(item_src.isFX4Set(), item_dst.isFX4Set());

        // verify that clearing the item_dst the UAP remains unchanged
        item_dst.clear();
        assertEquals(item_dst.isEmpty(), true);
        // UAP not changed
        assertEquals(m_uap.to_string(), "00000001 00100000");

        // clear the item src and verify that the UAP becomes empty
        assertEquals(item_src.isEmpty(), false);
        item_src.clear();
        // verify that the UAP now is empty
        assertEquals(m_uap.to_string(), "");
        assertTrue(m_uap.to_string().isEmpty());
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("mandatory methods")
    public void mandatoryTest() {
        // TEST 7
        assertFalse(Ci021_295_DataAges.mandatory());
    }
}