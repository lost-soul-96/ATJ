// TYPE: Variable

package atxj.C021VerCommon;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import atxj.categories.C021VerCommon.Ci021_RE_1_5SubfieldSTA;

import atxj.common.AtxjArrayInputStream;
import atxj.common.AtxjArrayOutputStream;
import atxj.common.Uap;
import atxj.common.VariableDataItem;
import atxj.utils.utils;

public class tstCi021_RE_1_5SubfieldSTA extends VariableDataItem<Ci021_RE_1_5SubfieldSTA> {

    protected Uap m_uap = new Uap(32);

    protected byte[] m_string;
    protected byte[] m_zeroed_string;

    // You can remove any or all of the following functions if their bodies would
    // be empty.

    public tstCi021_RE_1_5SubfieldSTA() {
        m_string = new byte[255];
        Arrays.fill(m_string, (byte) 255);

        m_zeroed_string = new byte[255];

        Arrays.fill(m_zeroed_string, (byte) 0);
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
    @DisplayName("empty objects")
    public void emptyTest() {
        // check that the empty item can not be serialized
        final Ci021_RE_1_5SubfieldSTA item = new Ci021_RE_1_5SubfieldSTA();

        this.setFRN(5);
        item.setUAPFRN(this, 5);

        // check the item: empty
        assertEquals(item.isEmpty(), true);

        AtxjArrayOutputStream str = new AtxjArrayOutputStream(100);
        int len = 0;
        len = item.serialize(str);

        // check that the returned length is 0
        assertEquals(len, 0);

        // check that the item is still empty
        assertEquals(item.isEmpty(), true);

        // copy construction of an empty item
        final Ci021_RE_1_5SubfieldSTA dst = new Ci021_RE_1_5SubfieldSTA(item);
        assertEquals(dst.isEmpty(), true);

    }

///////////////////////////////////////////////////////////
    @Test
    @DisplayName("set/get methods")
    public void setGetTest() {
        // TEST 1
        // verify that after filling one field of the item the others remain set to 0
        final Ci021_RE_1_5SubfieldSTA item = new Ci021_RE_1_5SubfieldSTA();
        // Link the item to the UAP
        item.setUAPFRN(this, 5);
        assertEquals(item.isEmpty(), true);
        // Verify that the item is empty
        assertEquals(item.isEmpty(), true);
        // Verify that uap is empty
        assertTrue(m_uap.to_string().isEmpty());

        // cotrollo degli Fx
        // TEST 1
// Test for ES
// test for maximum value
        item.setES(1);
        assertEquals( item.getES(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRceEp(), 0 );
        assertEquals( item.getRceValue(), 0 );
        assertEquals( item.getRrlEp(), 0 );
        assertEquals( item.getRrlValue(), 0 );
        assertEquals( item.getPs3Ep(), 0 );
        assertEquals( item.getPs3Value(), 0 );
        assertEquals( item.getTpwEp(), 0 );
        assertEquals( item.getTwpValue(), 0 );
        assertEquals( item.getTsiEp(), 0 );
        assertEquals( item.getTsiValue(), 0 );
        assertEquals( item.getMuoEp(), 0 );
        assertEquals( item.getMuoValue(), 0 );
        assertEquals( item.getRwcEp(), 0 );
        assertEquals( item.getRwcValue(), 0 );
        assertEquals( item.getDaaEp(), 0 );
        assertEquals( item.getDaaValue(), 0 );
        assertEquals( item.getDf17caEp(), 0 );
        assertEquals( item.getDf17caValue(), 0 );
        assertEquals( item.getSvhEp(), 0 );
        assertEquals( item.getSvhValue(), 0 );
        assertEquals( item.getCatcEp(), 0 );
        assertEquals( item.getCatcValue(), 0 );
        assertEquals( item.getTaoEp(), 0 );
        assertEquals( item.getTaoValue(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), false);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for ES

// Test for UAT
// test for maximum value
        item.setUAT(1);
        assertEquals( item.getUAT(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getRceEp(), 0 );
        assertEquals( item.getRceValue(), 0 );
        assertEquals( item.getRrlEp(), 0 );
        assertEquals( item.getRrlValue(), 0 );
        assertEquals( item.getPs3Ep(), 0 );
        assertEquals( item.getPs3Value(), 0 );
        assertEquals( item.getTpwEp(), 0 );
        assertEquals( item.getTwpValue(), 0 );
        assertEquals( item.getTsiEp(), 0 );
        assertEquals( item.getTsiValue(), 0 );
        assertEquals( item.getMuoEp(), 0 );
        assertEquals( item.getMuoValue(), 0 );
        assertEquals( item.getRwcEp(), 0 );
        assertEquals( item.getRwcValue(), 0 );
        assertEquals( item.getDaaEp(), 0 );
        assertEquals( item.getDaaValue(), 0 );
        assertEquals( item.getDf17caEp(), 0 );
        assertEquals( item.getDf17caValue(), 0 );
        assertEquals( item.getSvhEp(), 0 );
        assertEquals( item.getSvhValue(), 0 );
        assertEquals( item.getCatcEp(), 0 );
        assertEquals( item.getCatcValue(), 0 );
        assertEquals( item.getTaoEp(), 0 );
        assertEquals( item.getTaoValue(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), false);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for UAT

// Test for RceEp
// test for maximum value
        item.setRceEp(1);
        assertEquals( item.getRceEp(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRceValue(), 0 );
        assertEquals( item.getRrlEp(), 0 );
        assertEquals( item.getRrlValue(), 0 );
        assertEquals( item.getPs3Ep(), 0 );
        assertEquals( item.getPs3Value(), 0 );
        assertEquals( item.getTpwEp(), 0 );
        assertEquals( item.getTwpValue(), 0 );
        assertEquals( item.getTsiEp(), 0 );
        assertEquals( item.getTsiValue(), 0 );
        assertEquals( item.getMuoEp(), 0 );
        assertEquals( item.getMuoValue(), 0 );
        assertEquals( item.getRwcEp(), 0 );
        assertEquals( item.getRwcValue(), 0 );
        assertEquals( item.getDaaEp(), 0 );
        assertEquals( item.getDaaValue(), 0 );
        assertEquals( item.getDf17caEp(), 0 );
        assertEquals( item.getDf17caValue(), 0 );
        assertEquals( item.getSvhEp(), 0 );
        assertEquals( item.getSvhValue(), 0 );
        assertEquals( item.getCatcEp(), 0 );
        assertEquals( item.getCatcValue(), 0 );
        assertEquals( item.getTaoEp(), 0 );
        assertEquals( item.getTaoValue(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), false);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for RceEp

// Test for RceValue
// test for maximum value
        item.setRceValue(3);
        assertEquals( item.getRceValue(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRceEp(), 0 );
        assertEquals( item.getRrlEp(), 0 );
        assertEquals( item.getRrlValue(), 0 );
        assertEquals( item.getPs3Ep(), 0 );
        assertEquals( item.getPs3Value(), 0 );
        assertEquals( item.getTpwEp(), 0 );
        assertEquals( item.getTwpValue(), 0 );
        assertEquals( item.getTsiEp(), 0 );
        assertEquals( item.getTsiValue(), 0 );
        assertEquals( item.getMuoEp(), 0 );
        assertEquals( item.getMuoValue(), 0 );
        assertEquals( item.getRwcEp(), 0 );
        assertEquals( item.getRwcValue(), 0 );
        assertEquals( item.getDaaEp(), 0 );
        assertEquals( item.getDaaValue(), 0 );
        assertEquals( item.getDf17caEp(), 0 );
        assertEquals( item.getDf17caValue(), 0 );
        assertEquals( item.getSvhEp(), 0 );
        assertEquals( item.getSvhValue(), 0 );
        assertEquals( item.getCatcEp(), 0 );
        assertEquals( item.getCatcValue(), 0 );
        assertEquals( item.getTaoEp(), 0 );
        assertEquals( item.getTaoValue(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), false);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for RceValue

// Test for RrlEp
// test for maximum value
        item.setRrlEp(1);
        assertEquals( item.getRrlEp(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRceEp(), 0 );
        assertEquals( item.getRceValue(), 0 );
        assertEquals( item.getRrlValue(), 0 );
        assertEquals( item.getPs3Ep(), 0 );
        assertEquals( item.getPs3Value(), 0 );
        assertEquals( item.getTpwEp(), 0 );
        assertEquals( item.getTwpValue(), 0 );
        assertEquals( item.getTsiEp(), 0 );
        assertEquals( item.getTsiValue(), 0 );
        assertEquals( item.getMuoEp(), 0 );
        assertEquals( item.getMuoValue(), 0 );
        assertEquals( item.getRwcEp(), 0 );
        assertEquals( item.getRwcValue(), 0 );
        assertEquals( item.getDaaEp(), 0 );
        assertEquals( item.getDaaValue(), 0 );
        assertEquals( item.getDf17caEp(), 0 );
        assertEquals( item.getDf17caValue(), 0 );
        assertEquals( item.getSvhEp(), 0 );
        assertEquals( item.getSvhValue(), 0 );
        assertEquals( item.getCatcEp(), 0 );
        assertEquals( item.getCatcValue(), 0 );
        assertEquals( item.getTaoEp(), 0 );
        assertEquals( item.getTaoValue(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), false);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for RrlEp

// Test for RrlValue
// test for maximum value
        item.setRrlValue(1);
        assertEquals( item.getRrlValue(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRceEp(), 0 );
        assertEquals( item.getRceValue(), 0 );
        assertEquals( item.getRrlEp(), 0 );
        assertEquals( item.getPs3Ep(), 0 );
        assertEquals( item.getPs3Value(), 0 );
        assertEquals( item.getTpwEp(), 0 );
        assertEquals( item.getTwpValue(), 0 );
        assertEquals( item.getTsiEp(), 0 );
        assertEquals( item.getTsiValue(), 0 );
        assertEquals( item.getMuoEp(), 0 );
        assertEquals( item.getMuoValue(), 0 );
        assertEquals( item.getRwcEp(), 0 );
        assertEquals( item.getRwcValue(), 0 );
        assertEquals( item.getDaaEp(), 0 );
        assertEquals( item.getDaaValue(), 0 );
        assertEquals( item.getDf17caEp(), 0 );
        assertEquals( item.getDf17caValue(), 0 );
        assertEquals( item.getSvhEp(), 0 );
        assertEquals( item.getSvhValue(), 0 );
        assertEquals( item.getCatcEp(), 0 );
        assertEquals( item.getCatcValue(), 0 );
        assertEquals( item.getTaoEp(), 0 );
        assertEquals( item.getTaoValue(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), false);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for RrlValue

// Test for Ps3Ep
// test for maximum value
        item.setPs3Ep(1);
        assertEquals( item.getPs3Ep(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRceEp(), 0 );
        assertEquals( item.getRceValue(), 0 );
        assertEquals( item.getRrlEp(), 0 );
        assertEquals( item.getRrlValue(), 0 );
        assertEquals( item.getPs3Value(), 0 );
        assertEquals( item.getTpwEp(), 0 );
        assertEquals( item.getTwpValue(), 0 );
        assertEquals( item.getTsiEp(), 0 );
        assertEquals( item.getTsiValue(), 0 );
        assertEquals( item.getMuoEp(), 0 );
        assertEquals( item.getMuoValue(), 0 );
        assertEquals( item.getRwcEp(), 0 );
        assertEquals( item.getRwcValue(), 0 );
        assertEquals( item.getDaaEp(), 0 );
        assertEquals( item.getDaaValue(), 0 );
        assertEquals( item.getDf17caEp(), 0 );
        assertEquals( item.getDf17caValue(), 0 );
        assertEquals( item.getSvhEp(), 0 );
        assertEquals( item.getSvhValue(), 0 );
        assertEquals( item.getCatcEp(), 0 );
        assertEquals( item.getCatcValue(), 0 );
        assertEquals( item.getTaoEp(), 0 );
        assertEquals( item.getTaoValue(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for Ps3Ep

// Test for Ps3Value
// test for maximum value
        item.setPs3Value(7);
        assertEquals( item.getPs3Value(), 7 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRceEp(), 0 );
        assertEquals( item.getRceValue(), 0 );
        assertEquals( item.getRrlEp(), 0 );
        assertEquals( item.getRrlValue(), 0 );
        assertEquals( item.getPs3Ep(), 0 );
        assertEquals( item.getTpwEp(), 0 );
        assertEquals( item.getTwpValue(), 0 );
        assertEquals( item.getTsiEp(), 0 );
        assertEquals( item.getTsiValue(), 0 );
        assertEquals( item.getMuoEp(), 0 );
        assertEquals( item.getMuoValue(), 0 );
        assertEquals( item.getRwcEp(), 0 );
        assertEquals( item.getRwcValue(), 0 );
        assertEquals( item.getDaaEp(), 0 );
        assertEquals( item.getDaaValue(), 0 );
        assertEquals( item.getDf17caEp(), 0 );
        assertEquals( item.getDf17caValue(), 0 );
        assertEquals( item.getSvhEp(), 0 );
        assertEquals( item.getSvhValue(), 0 );
        assertEquals( item.getCatcEp(), 0 );
        assertEquals( item.getCatcValue(), 0 );
        assertEquals( item.getTaoEp(), 0 );
        assertEquals( item.getTaoValue(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for Ps3Value

// Test for TpwEp
// test for maximum value
        item.setTpwEp(1);
        assertEquals( item.getTpwEp(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRceEp(), 0 );
        assertEquals( item.getRceValue(), 0 );
        assertEquals( item.getRrlEp(), 0 );
        assertEquals( item.getRrlValue(), 0 );
        assertEquals( item.getPs3Ep(), 0 );
        assertEquals( item.getPs3Value(), 0 );
        assertEquals( item.getTwpValue(), 0 );
        assertEquals( item.getTsiEp(), 0 );
        assertEquals( item.getTsiValue(), 0 );
        assertEquals( item.getMuoEp(), 0 );
        assertEquals( item.getMuoValue(), 0 );
        assertEquals( item.getRwcEp(), 0 );
        assertEquals( item.getRwcValue(), 0 );
        assertEquals( item.getDaaEp(), 0 );
        assertEquals( item.getDaaValue(), 0 );
        assertEquals( item.getDf17caEp(), 0 );
        assertEquals( item.getDf17caValue(), 0 );
        assertEquals( item.getSvhEp(), 0 );
        assertEquals( item.getSvhValue(), 0 );
        assertEquals( item.getCatcEp(), 0 );
        assertEquals( item.getCatcValue(), 0 );
        assertEquals( item.getTaoEp(), 0 );
        assertEquals( item.getTaoValue(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for TpwEp

// Test for TwpValue
// test for maximum value
        item.setTwpValue(3);
        assertEquals( item.getTwpValue(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRceEp(), 0 );
        assertEquals( item.getRceValue(), 0 );
        assertEquals( item.getRrlEp(), 0 );
        assertEquals( item.getRrlValue(), 0 );
        assertEquals( item.getPs3Ep(), 0 );
        assertEquals( item.getPs3Value(), 0 );
        assertEquals( item.getTpwEp(), 0 );
        assertEquals( item.getTsiEp(), 0 );
        assertEquals( item.getTsiValue(), 0 );
        assertEquals( item.getMuoEp(), 0 );
        assertEquals( item.getMuoValue(), 0 );
        assertEquals( item.getRwcEp(), 0 );
        assertEquals( item.getRwcValue(), 0 );
        assertEquals( item.getDaaEp(), 0 );
        assertEquals( item.getDaaValue(), 0 );
        assertEquals( item.getDf17caEp(), 0 );
        assertEquals( item.getDf17caValue(), 0 );
        assertEquals( item.getSvhEp(), 0 );
        assertEquals( item.getSvhValue(), 0 );
        assertEquals( item.getCatcEp(), 0 );
        assertEquals( item.getCatcValue(), 0 );
        assertEquals( item.getTaoEp(), 0 );
        assertEquals( item.getTaoValue(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), false);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for TwpValue

// Test for TsiEp
// test for maximum value
        item.setTsiEp(1);
        assertEquals( item.getTsiEp(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRceEp(), 0 );
        assertEquals( item.getRceValue(), 0 );
        assertEquals( item.getRrlEp(), 0 );
        assertEquals( item.getRrlValue(), 0 );
        assertEquals( item.getPs3Ep(), 0 );
        assertEquals( item.getPs3Value(), 0 );
        assertEquals( item.getTpwEp(), 0 );
        assertEquals( item.getTwpValue(), 0 );
        assertEquals( item.getTsiValue(), 0 );
        assertEquals( item.getMuoEp(), 0 );
        assertEquals( item.getMuoValue(), 0 );
        assertEquals( item.getRwcEp(), 0 );
        assertEquals( item.getRwcValue(), 0 );
        assertEquals( item.getDaaEp(), 0 );
        assertEquals( item.getDaaValue(), 0 );
        assertEquals( item.getDf17caEp(), 0 );
        assertEquals( item.getDf17caValue(), 0 );
        assertEquals( item.getSvhEp(), 0 );
        assertEquals( item.getSvhValue(), 0 );
        assertEquals( item.getCatcEp(), 0 );
        assertEquals( item.getCatcValue(), 0 );
        assertEquals( item.getTaoEp(), 0 );
        assertEquals( item.getTaoValue(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for TsiEp

// Test for TsiValue
// test for maximum value
        item.setTsiValue(3);
        assertEquals( item.getTsiValue(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRceEp(), 0 );
        assertEquals( item.getRceValue(), 0 );
        assertEquals( item.getRrlEp(), 0 );
        assertEquals( item.getRrlValue(), 0 );
        assertEquals( item.getPs3Ep(), 0 );
        assertEquals( item.getPs3Value(), 0 );
        assertEquals( item.getTpwEp(), 0 );
        assertEquals( item.getTwpValue(), 0 );
        assertEquals( item.getTsiEp(), 0 );
        assertEquals( item.getMuoEp(), 0 );
        assertEquals( item.getMuoValue(), 0 );
        assertEquals( item.getRwcEp(), 0 );
        assertEquals( item.getRwcValue(), 0 );
        assertEquals( item.getDaaEp(), 0 );
        assertEquals( item.getDaaValue(), 0 );
        assertEquals( item.getDf17caEp(), 0 );
        assertEquals( item.getDf17caValue(), 0 );
        assertEquals( item.getSvhEp(), 0 );
        assertEquals( item.getSvhValue(), 0 );
        assertEquals( item.getCatcEp(), 0 );
        assertEquals( item.getCatcValue(), 0 );
        assertEquals( item.getTaoEp(), 0 );
        assertEquals( item.getTaoValue(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for TsiValue

// Test for MuoEp
// test for maximum value
        item.setMuoEp(1);
        assertEquals( item.getMuoEp(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRceEp(), 0 );
        assertEquals( item.getRceValue(), 0 );
        assertEquals( item.getRrlEp(), 0 );
        assertEquals( item.getRrlValue(), 0 );
        assertEquals( item.getPs3Ep(), 0 );
        assertEquals( item.getPs3Value(), 0 );
        assertEquals( item.getTpwEp(), 0 );
        assertEquals( item.getTwpValue(), 0 );
        assertEquals( item.getTsiEp(), 0 );
        assertEquals( item.getTsiValue(), 0 );
        assertEquals( item.getMuoValue(), 0 );
        assertEquals( item.getRwcEp(), 0 );
        assertEquals( item.getRwcValue(), 0 );
        assertEquals( item.getDaaEp(), 0 );
        assertEquals( item.getDaaValue(), 0 );
        assertEquals( item.getDf17caEp(), 0 );
        assertEquals( item.getDf17caValue(), 0 );
        assertEquals( item.getSvhEp(), 0 );
        assertEquals( item.getSvhValue(), 0 );
        assertEquals( item.getCatcEp(), 0 );
        assertEquals( item.getCatcValue(), 0 );
        assertEquals( item.getTaoEp(), 0 );
        assertEquals( item.getTaoValue(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for MuoEp

// Test for MuoValue
// test for maximum value
        item.setMuoValue(1);
        assertEquals( item.getMuoValue(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRceEp(), 0 );
        assertEquals( item.getRceValue(), 0 );
        assertEquals( item.getRrlEp(), 0 );
        assertEquals( item.getRrlValue(), 0 );
        assertEquals( item.getPs3Ep(), 0 );
        assertEquals( item.getPs3Value(), 0 );
        assertEquals( item.getTpwEp(), 0 );
        assertEquals( item.getTwpValue(), 0 );
        assertEquals( item.getTsiEp(), 0 );
        assertEquals( item.getTsiValue(), 0 );
        assertEquals( item.getMuoEp(), 0 );
        assertEquals( item.getRwcEp(), 0 );
        assertEquals( item.getRwcValue(), 0 );
        assertEquals( item.getDaaEp(), 0 );
        assertEquals( item.getDaaValue(), 0 );
        assertEquals( item.getDf17caEp(), 0 );
        assertEquals( item.getDf17caValue(), 0 );
        assertEquals( item.getSvhEp(), 0 );
        assertEquals( item.getSvhValue(), 0 );
        assertEquals( item.getCatcEp(), 0 );
        assertEquals( item.getCatcValue(), 0 );
        assertEquals( item.getTaoEp(), 0 );
        assertEquals( item.getTaoValue(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for MuoValue

// Test for RwcEp
// test for maximum value
        item.setRwcEp(1);
        assertEquals( item.getRwcEp(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRceEp(), 0 );
        assertEquals( item.getRceValue(), 0 );
        assertEquals( item.getRrlEp(), 0 );
        assertEquals( item.getRrlValue(), 0 );
        assertEquals( item.getPs3Ep(), 0 );
        assertEquals( item.getPs3Value(), 0 );
        assertEquals( item.getTpwEp(), 0 );
        assertEquals( item.getTwpValue(), 0 );
        assertEquals( item.getTsiEp(), 0 );
        assertEquals( item.getTsiValue(), 0 );
        assertEquals( item.getMuoEp(), 0 );
        assertEquals( item.getMuoValue(), 0 );
        assertEquals( item.getRwcValue(), 0 );
        assertEquals( item.getDaaEp(), 0 );
        assertEquals( item.getDaaValue(), 0 );
        assertEquals( item.getDf17caEp(), 0 );
        assertEquals( item.getDf17caValue(), 0 );
        assertEquals( item.getSvhEp(), 0 );
        assertEquals( item.getSvhValue(), 0 );
        assertEquals( item.getCatcEp(), 0 );
        assertEquals( item.getCatcValue(), 0 );
        assertEquals( item.getTaoEp(), 0 );
        assertEquals( item.getTaoValue(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for RwcEp

// Test for RwcValue
// test for maximum value
        item.setRwcValue(1);
        assertEquals( item.getRwcValue(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRceEp(), 0 );
        assertEquals( item.getRceValue(), 0 );
        assertEquals( item.getRrlEp(), 0 );
        assertEquals( item.getRrlValue(), 0 );
        assertEquals( item.getPs3Ep(), 0 );
        assertEquals( item.getPs3Value(), 0 );
        assertEquals( item.getTpwEp(), 0 );
        assertEquals( item.getTwpValue(), 0 );
        assertEquals( item.getTsiEp(), 0 );
        assertEquals( item.getTsiValue(), 0 );
        assertEquals( item.getMuoEp(), 0 );
        assertEquals( item.getMuoValue(), 0 );
        assertEquals( item.getRwcEp(), 0 );
        assertEquals( item.getDaaEp(), 0 );
        assertEquals( item.getDaaValue(), 0 );
        assertEquals( item.getDf17caEp(), 0 );
        assertEquals( item.getDf17caValue(), 0 );
        assertEquals( item.getSvhEp(), 0 );
        assertEquals( item.getSvhValue(), 0 );
        assertEquals( item.getCatcEp(), 0 );
        assertEquals( item.getCatcValue(), 0 );
        assertEquals( item.getTaoEp(), 0 );
        assertEquals( item.getTaoValue(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), false);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for RwcValue

// Test for DaaEp
// test for maximum value
        item.setDaaEp(1);
        assertEquals( item.getDaaEp(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRceEp(), 0 );
        assertEquals( item.getRceValue(), 0 );
        assertEquals( item.getRrlEp(), 0 );
        assertEquals( item.getRrlValue(), 0 );
        assertEquals( item.getPs3Ep(), 0 );
        assertEquals( item.getPs3Value(), 0 );
        assertEquals( item.getTpwEp(), 0 );
        assertEquals( item.getTwpValue(), 0 );
        assertEquals( item.getTsiEp(), 0 );
        assertEquals( item.getTsiValue(), 0 );
        assertEquals( item.getMuoEp(), 0 );
        assertEquals( item.getMuoValue(), 0 );
        assertEquals( item.getRwcEp(), 0 );
        assertEquals( item.getRwcValue(), 0 );
        assertEquals( item.getDaaValue(), 0 );
        assertEquals( item.getDf17caEp(), 0 );
        assertEquals( item.getDf17caValue(), 0 );
        assertEquals( item.getSvhEp(), 0 );
        assertEquals( item.getSvhValue(), 0 );
        assertEquals( item.getCatcEp(), 0 );
        assertEquals( item.getCatcValue(), 0 );
        assertEquals( item.getTaoEp(), 0 );
        assertEquals( item.getTaoValue(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), true);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for DaaEp

// Test for DaaValue
// test for maximum value
        item.setDaaValue(3);
        assertEquals( item.getDaaValue(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRceEp(), 0 );
        assertEquals( item.getRceValue(), 0 );
        assertEquals( item.getRrlEp(), 0 );
        assertEquals( item.getRrlValue(), 0 );
        assertEquals( item.getPs3Ep(), 0 );
        assertEquals( item.getPs3Value(), 0 );
        assertEquals( item.getTpwEp(), 0 );
        assertEquals( item.getTwpValue(), 0 );
        assertEquals( item.getTsiEp(), 0 );
        assertEquals( item.getTsiValue(), 0 );
        assertEquals( item.getMuoEp(), 0 );
        assertEquals( item.getMuoValue(), 0 );
        assertEquals( item.getRwcEp(), 0 );
        assertEquals( item.getRwcValue(), 0 );
        assertEquals( item.getDaaEp(), 0 );
        assertEquals( item.getDf17caEp(), 0 );
        assertEquals( item.getDf17caValue(), 0 );
        assertEquals( item.getSvhEp(), 0 );
        assertEquals( item.getSvhValue(), 0 );
        assertEquals( item.getCatcEp(), 0 );
        assertEquals( item.getCatcValue(), 0 );
        assertEquals( item.getTaoEp(), 0 );
        assertEquals( item.getTaoValue(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), true);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for DaaValue

// Test for Df17caEp
// test for maximum value
        item.setDf17caEp(1);
        assertEquals( item.getDf17caEp(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRceEp(), 0 );
        assertEquals( item.getRceValue(), 0 );
        assertEquals( item.getRrlEp(), 0 );
        assertEquals( item.getRrlValue(), 0 );
        assertEquals( item.getPs3Ep(), 0 );
        assertEquals( item.getPs3Value(), 0 );
        assertEquals( item.getTpwEp(), 0 );
        assertEquals( item.getTwpValue(), 0 );
        assertEquals( item.getTsiEp(), 0 );
        assertEquals( item.getTsiValue(), 0 );
        assertEquals( item.getMuoEp(), 0 );
        assertEquals( item.getMuoValue(), 0 );
        assertEquals( item.getRwcEp(), 0 );
        assertEquals( item.getRwcValue(), 0 );
        assertEquals( item.getDaaEp(), 0 );
        assertEquals( item.getDaaValue(), 0 );
        assertEquals( item.getDf17caValue(), 0 );
        assertEquals( item.getSvhEp(), 0 );
        assertEquals( item.getSvhValue(), 0 );
        assertEquals( item.getCatcEp(), 0 );
        assertEquals( item.getCatcValue(), 0 );
        assertEquals( item.getTaoEp(), 0 );
        assertEquals( item.getTaoValue(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), true);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for Df17caEp

// Test for Df17caValue
// test for maximum value
        item.setDf17caValue(7);
        assertEquals( item.getDf17caValue(), 7 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRceEp(), 0 );
        assertEquals( item.getRceValue(), 0 );
        assertEquals( item.getRrlEp(), 0 );
        assertEquals( item.getRrlValue(), 0 );
        assertEquals( item.getPs3Ep(), 0 );
        assertEquals( item.getPs3Value(), 0 );
        assertEquals( item.getTpwEp(), 0 );
        assertEquals( item.getTwpValue(), 0 );
        assertEquals( item.getTsiEp(), 0 );
        assertEquals( item.getTsiValue(), 0 );
        assertEquals( item.getMuoEp(), 0 );
        assertEquals( item.getMuoValue(), 0 );
        assertEquals( item.getRwcEp(), 0 );
        assertEquals( item.getRwcValue(), 0 );
        assertEquals( item.getDaaEp(), 0 );
        assertEquals( item.getDaaValue(), 0 );
        assertEquals( item.getDf17caEp(), 0 );
        assertEquals( item.getSvhEp(), 0 );
        assertEquals( item.getSvhValue(), 0 );
        assertEquals( item.getCatcEp(), 0 );
        assertEquals( item.getCatcValue(), 0 );
        assertEquals( item.getTaoEp(), 0 );
        assertEquals( item.getTaoValue(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), true);
        assertEquals( item.isFX4Set(), false);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for Df17caValue

// Test for SvhEp
// test for maximum value
        item.setSvhEp(1);
        assertEquals( item.getSvhEp(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRceEp(), 0 );
        assertEquals( item.getRceValue(), 0 );
        assertEquals( item.getRrlEp(), 0 );
        assertEquals( item.getRrlValue(), 0 );
        assertEquals( item.getPs3Ep(), 0 );
        assertEquals( item.getPs3Value(), 0 );
        assertEquals( item.getTpwEp(), 0 );
        assertEquals( item.getTwpValue(), 0 );
        assertEquals( item.getTsiEp(), 0 );
        assertEquals( item.getTsiValue(), 0 );
        assertEquals( item.getMuoEp(), 0 );
        assertEquals( item.getMuoValue(), 0 );
        assertEquals( item.getRwcEp(), 0 );
        assertEquals( item.getRwcValue(), 0 );
        assertEquals( item.getDaaEp(), 0 );
        assertEquals( item.getDaaValue(), 0 );
        assertEquals( item.getDf17caEp(), 0 );
        assertEquals( item.getDf17caValue(), 0 );
        assertEquals( item.getSvhValue(), 0 );
        assertEquals( item.getCatcEp(), 0 );
        assertEquals( item.getCatcValue(), 0 );
        assertEquals( item.getTaoEp(), 0 );
        assertEquals( item.getTaoValue(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), true);
        assertEquals( item.isFX4Set(), true);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for SvhEp

// Test for SvhValue
// test for maximum value
        item.setSvhValue(3);
        assertEquals( item.getSvhValue(), 3 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRceEp(), 0 );
        assertEquals( item.getRceValue(), 0 );
        assertEquals( item.getRrlEp(), 0 );
        assertEquals( item.getRrlValue(), 0 );
        assertEquals( item.getPs3Ep(), 0 );
        assertEquals( item.getPs3Value(), 0 );
        assertEquals( item.getTpwEp(), 0 );
        assertEquals( item.getTwpValue(), 0 );
        assertEquals( item.getTsiEp(), 0 );
        assertEquals( item.getTsiValue(), 0 );
        assertEquals( item.getMuoEp(), 0 );
        assertEquals( item.getMuoValue(), 0 );
        assertEquals( item.getRwcEp(), 0 );
        assertEquals( item.getRwcValue(), 0 );
        assertEquals( item.getDaaEp(), 0 );
        assertEquals( item.getDaaValue(), 0 );
        assertEquals( item.getDf17caEp(), 0 );
        assertEquals( item.getDf17caValue(), 0 );
        assertEquals( item.getSvhEp(), 0 );
        assertEquals( item.getCatcEp(), 0 );
        assertEquals( item.getCatcValue(), 0 );
        assertEquals( item.getTaoEp(), 0 );
        assertEquals( item.getTaoValue(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), true);
        assertEquals( item.isFX4Set(), true);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for SvhValue

// Test for CatcEp
// test for maximum value
        item.setCatcEp(1);
        assertEquals( item.getCatcEp(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRceEp(), 0 );
        assertEquals( item.getRceValue(), 0 );
        assertEquals( item.getRrlEp(), 0 );
        assertEquals( item.getRrlValue(), 0 );
        assertEquals( item.getPs3Ep(), 0 );
        assertEquals( item.getPs3Value(), 0 );
        assertEquals( item.getTpwEp(), 0 );
        assertEquals( item.getTwpValue(), 0 );
        assertEquals( item.getTsiEp(), 0 );
        assertEquals( item.getTsiValue(), 0 );
        assertEquals( item.getMuoEp(), 0 );
        assertEquals( item.getMuoValue(), 0 );
        assertEquals( item.getRwcEp(), 0 );
        assertEquals( item.getRwcValue(), 0 );
        assertEquals( item.getDaaEp(), 0 );
        assertEquals( item.getDaaValue(), 0 );
        assertEquals( item.getDf17caEp(), 0 );
        assertEquals( item.getDf17caValue(), 0 );
        assertEquals( item.getSvhEp(), 0 );
        assertEquals( item.getSvhValue(), 0 );
        assertEquals( item.getCatcValue(), 0 );
        assertEquals( item.getTaoEp(), 0 );
        assertEquals( item.getTaoValue(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), true);
        assertEquals( item.isFX4Set(), true);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for CatcEp

// Test for CatcValue
// test for maximum value
        item.setCatcValue(7);
        assertEquals( item.getCatcValue(), 7 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRceEp(), 0 );
        assertEquals( item.getRceValue(), 0 );
        assertEquals( item.getRrlEp(), 0 );
        assertEquals( item.getRrlValue(), 0 );
        assertEquals( item.getPs3Ep(), 0 );
        assertEquals( item.getPs3Value(), 0 );
        assertEquals( item.getTpwEp(), 0 );
        assertEquals( item.getTwpValue(), 0 );
        assertEquals( item.getTsiEp(), 0 );
        assertEquals( item.getTsiValue(), 0 );
        assertEquals( item.getMuoEp(), 0 );
        assertEquals( item.getMuoValue(), 0 );
        assertEquals( item.getRwcEp(), 0 );
        assertEquals( item.getRwcValue(), 0 );
        assertEquals( item.getDaaEp(), 0 );
        assertEquals( item.getDaaValue(), 0 );
        assertEquals( item.getDf17caEp(), 0 );
        assertEquals( item.getDf17caValue(), 0 );
        assertEquals( item.getSvhEp(), 0 );
        assertEquals( item.getSvhValue(), 0 );
        assertEquals( item.getCatcEp(), 0 );
        assertEquals( item.getTaoEp(), 0 );
        assertEquals( item.getTaoValue(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), true);
        assertEquals( item.isFX4Set(), true);
        assertEquals( item.isFX5Set(), false);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for CatcValue

// Test for TaoEp
// test for maximum value
        item.setTaoEp(1);
        assertEquals( item.getTaoEp(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRceEp(), 0 );
        assertEquals( item.getRceValue(), 0 );
        assertEquals( item.getRrlEp(), 0 );
        assertEquals( item.getRrlValue(), 0 );
        assertEquals( item.getPs3Ep(), 0 );
        assertEquals( item.getPs3Value(), 0 );
        assertEquals( item.getTpwEp(), 0 );
        assertEquals( item.getTwpValue(), 0 );
        assertEquals( item.getTsiEp(), 0 );
        assertEquals( item.getTsiValue(), 0 );
        assertEquals( item.getMuoEp(), 0 );
        assertEquals( item.getMuoValue(), 0 );
        assertEquals( item.getRwcEp(), 0 );
        assertEquals( item.getRwcValue(), 0 );
        assertEquals( item.getDaaEp(), 0 );
        assertEquals( item.getDaaValue(), 0 );
        assertEquals( item.getDf17caEp(), 0 );
        assertEquals( item.getDf17caValue(), 0 );
        assertEquals( item.getSvhEp(), 0 );
        assertEquals( item.getSvhValue(), 0 );
        assertEquals( item.getCatcEp(), 0 );
        assertEquals( item.getCatcValue(), 0 );
        assertEquals( item.getTaoValue(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), true);
        assertEquals( item.isFX4Set(), true);
        assertEquals( item.isFX5Set(), true);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for TaoEp

// Test for TaoValue
// test for maximum value
        item.setTaoValue(31);
        assertEquals( item.getTaoValue(), 31 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRceEp(), 0 );
        assertEquals( item.getRceValue(), 0 );
        assertEquals( item.getRrlEp(), 0 );
        assertEquals( item.getRrlValue(), 0 );
        assertEquals( item.getPs3Ep(), 0 );
        assertEquals( item.getPs3Value(), 0 );
        assertEquals( item.getTpwEp(), 0 );
        assertEquals( item.getTwpValue(), 0 );
        assertEquals( item.getTsiEp(), 0 );
        assertEquals( item.getTsiValue(), 0 );
        assertEquals( item.getMuoEp(), 0 );
        assertEquals( item.getMuoValue(), 0 );
        assertEquals( item.getRwcEp(), 0 );
        assertEquals( item.getRwcValue(), 0 );
        assertEquals( item.getDaaEp(), 0 );
        assertEquals( item.getDaaValue(), 0 );
        assertEquals( item.getDf17caEp(), 0 );
        assertEquals( item.getDf17caValue(), 0 );
        assertEquals( item.getSvhEp(), 0 );
        assertEquals( item.getSvhValue(), 0 );
        assertEquals( item.getCatcEp(), 0 );
        assertEquals( item.getCatcValue(), 0 );
        assertEquals( item.getTaoEp(), 0 );
        assertEquals( item.getSpare1(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), true);
        assertEquals( item.isFX4Set(), true);
        assertEquals( item.isFX5Set(), true);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for TaoValue

// Test for Spare1
// test for maximum value
        item.setSpare1(1);
        assertEquals( item.getSpare1(), 1 );
        assertEquals( item.isEmpty(), false );
// check that other fields are empty
        assertEquals( item.getES(), 0 );
        assertEquals( item.getUAT(), 0 );
        assertEquals( item.getRceEp(), 0 );
        assertEquals( item.getRceValue(), 0 );
        assertEquals( item.getRrlEp(), 0 );
        assertEquals( item.getRrlValue(), 0 );
        assertEquals( item.getPs3Ep(), 0 );
        assertEquals( item.getPs3Value(), 0 );
        assertEquals( item.getTpwEp(), 0 );
        assertEquals( item.getTwpValue(), 0 );
        assertEquals( item.getTsiEp(), 0 );
        assertEquals( item.getTsiValue(), 0 );
        assertEquals( item.getMuoEp(), 0 );
        assertEquals( item.getMuoValue(), 0 );
        assertEquals( item.getRwcEp(), 0 );
        assertEquals( item.getRwcValue(), 0 );
        assertEquals( item.getDaaEp(), 0 );
        assertEquals( item.getDaaValue(), 0 );
        assertEquals( item.getDf17caEp(), 0 );
        assertEquals( item.getDf17caValue(), 0 );
        assertEquals( item.getSvhEp(), 0 );
        assertEquals( item.getSvhValue(), 0 );
        assertEquals( item.getCatcEp(), 0 );
        assertEquals( item.getCatcValue(), 0 );
        assertEquals( item.getTaoEp(), 0 );
        assertEquals( item.getTaoValue(), 0 );
// check the value of FX bits
        assertEquals( item.isFX1Set(), true);
        assertEquals( item.isFX2Set(), true);
        assertEquals( item.isFX3Set(), true);
        assertEquals( item.isFX4Set(), true);
        assertEquals( item.isFX5Set(), true);
        assertEquals( item.isFX6Set(), false);

        item.clear();
// End test for Spare1

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("uap methods")
    public void uapTest() {
        // TEST 2
        // 1. verify that as setting a single field of the item the UAP is filled in
        // 2. each time the item is cleaned up, the UAP becomes empty
        final Ci021_RE_1_5SubfieldSTA item = new Ci021_RE_1_5SubfieldSTA();
        // Link the item to the UAP
        item.setUAPFRN( this, 5 );
        // Verify that the item is empty
        assertEquals( item.isEmpty(), true );
        // Verify that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );

        // TEST 2
// Test for ES
// test for maximum value
        item.setES(1);
        assertEquals( item.getES(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for ES

// Test for UAT
// test for maximum value
        item.setUAT(1);
        assertEquals( item.getUAT(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for UAT

// Test for RceEp
// test for maximum value
        item.setRceEp(1);
        assertEquals( item.getRceEp(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for RceEp

// Test for RceValue
// test for maximum value
        item.setRceValue(3);
        assertEquals( item.getRceValue(), 3 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for RceValue

// Test for RrlEp
// test for maximum value
        item.setRrlEp(1);
        assertEquals( item.getRrlEp(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for RrlEp

// Test for RrlValue
// test for maximum value
        item.setRrlValue(1);
        assertEquals( item.getRrlValue(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for RrlValue

// Test for Ps3Ep
// test for maximum value
        item.setPs3Ep(1);
        assertEquals( item.getPs3Ep(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for Ps3Ep

// Test for Ps3Value
// test for maximum value
        item.setPs3Value(7);
        assertEquals( item.getPs3Value(), 7 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for Ps3Value

// Test for TpwEp
// test for maximum value
        item.setTpwEp(1);
        assertEquals( item.getTpwEp(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TpwEp

// Test for TwpValue
// test for maximum value
        item.setTwpValue(3);
        assertEquals( item.getTwpValue(), 3 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TwpValue

// Test for TsiEp
// test for maximum value
        item.setTsiEp(1);
        assertEquals( item.getTsiEp(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TsiEp

// Test for TsiValue
// test for maximum value
        item.setTsiValue(3);
        assertEquals( item.getTsiValue(), 3 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TsiValue

// Test for MuoEp
// test for maximum value
        item.setMuoEp(1);
        assertEquals( item.getMuoEp(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for MuoEp

// Test for MuoValue
// test for maximum value
        item.setMuoValue(1);
        assertEquals( item.getMuoValue(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for MuoValue

// Test for RwcEp
// test for maximum value
        item.setRwcEp(1);
        assertEquals( item.getRwcEp(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for RwcEp

// Test for RwcValue
// test for maximum value
        item.setRwcValue(1);
        assertEquals( item.getRwcValue(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for RwcValue

// Test for DaaEp
// test for maximum value
        item.setDaaEp(1);
        assertEquals( item.getDaaEp(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for DaaEp

// Test for DaaValue
// test for maximum value
        item.setDaaValue(3);
        assertEquals( item.getDaaValue(), 3 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for DaaValue

// Test for Df17caEp
// test for maximum value
        item.setDf17caEp(1);
        assertEquals( item.getDf17caEp(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for Df17caEp

// Test for Df17caValue
// test for maximum value
        item.setDf17caValue(7);
        assertEquals( item.getDf17caValue(), 7 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for Df17caValue

// Test for SvhEp
// test for maximum value
        item.setSvhEp(1);
        assertEquals( item.getSvhEp(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for SvhEp

// Test for SvhValue
// test for maximum value
        item.setSvhValue(3);
        assertEquals( item.getSvhValue(), 3 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for SvhValue

// Test for CatcEp
// test for maximum value
        item.setCatcEp(1);
        assertEquals( item.getCatcEp(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for CatcEp

// Test for CatcValue
// test for maximum value
        item.setCatcValue(7);
        assertEquals( item.getCatcValue(), 7 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for CatcValue

// Test for TaoEp
// test for maximum value
        item.setTaoEp(1);
        assertEquals( item.getTaoEp(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TaoEp

// Test for TaoValue
// test for maximum value
        item.setTaoValue(31);
        assertEquals( item.getTaoValue(), 31 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for TaoValue

// Test for Spare1
// test for maximum value
        item.setSpare1(1);
        assertEquals( item.getSpare1(), 1 );
        assertEquals( item.isEmpty(), false );
// check that uap is not empty
        assertTrue( !m_uap.to_string().isEmpty() );
        item.clear();
// check that uap is empty
        assertTrue( m_uap.to_string().isEmpty() );
// End test for Spare1

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("serialize methods")
    public void serializeTest() {
        // TEST 3
        final Ci021_RE_1_5SubfieldSTA item = new Ci021_RE_1_5SubfieldSTA();
        item.setUAPFRN( this, 5 );
        assertEquals( item.isEmpty(), true );
        assertEquals( m_uap.isEmpty(), true );

        // TEST 3
        AtxjArrayOutputStream serial = new AtxjArrayOutputStream(1000);

// serialize returns an empty string for an empty item
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "" );

// Test for ES
// test for maximum value
        item.setES(1);
        assertEquals( item.getES(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "80" );
        item.clear();
// End test for ES

// Test for UAT
// test for maximum value
        item.setUAT(1);
        assertEquals( item.getUAT(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "40" );
        item.clear();
// End test for UAT

// Test for RceEp
// test for maximum value
        item.setRceEp(1);
        assertEquals( item.getRceEp(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "20" );
        item.clear();
// End test for RceEp

// Test for RceValue
// test for maximum value
        item.setRceValue(3);
        assertEquals( item.getRceValue(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "18" );
        item.clear();
// End test for RceValue

// Test for RrlEp
// test for maximum value
        item.setRrlEp(1);
        assertEquals( item.getRrlEp(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "04" );
        item.clear();
// End test for RrlEp

// Test for RrlValue
// test for maximum value
        item.setRrlValue(1);
        assertEquals( item.getRrlValue(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "02" );
        item.clear();
// End test for RrlValue

// Test for Ps3Ep
// test for maximum value
        item.setPs3Ep(1);
        assertEquals( item.getPs3Ep(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 80" );
        item.clear();
// End test for Ps3Ep

// Test for Ps3Value
// test for maximum value
        item.setPs3Value(7);
        assertEquals( item.getPs3Value(), 7 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 70" );
        item.clear();
// End test for Ps3Value

// Test for TpwEp
// test for maximum value
        item.setTpwEp(1);
        assertEquals( item.getTpwEp(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 08" );
        item.clear();
// End test for TpwEp

// Test for TwpValue
// test for maximum value
        item.setTwpValue(3);
        assertEquals( item.getTwpValue(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 06" );
        item.clear();
// End test for TwpValue

// Test for TsiEp
// test for maximum value
        item.setTsiEp(1);
        assertEquals( item.getTsiEp(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 80" );
        item.clear();
// End test for TsiEp

// Test for TsiValue
// test for maximum value
        item.setTsiValue(3);
        assertEquals( item.getTsiValue(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 60" );
        item.clear();
// End test for TsiValue

// Test for MuoEp
// test for maximum value
        item.setMuoEp(1);
        assertEquals( item.getMuoEp(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 10" );
        item.clear();
// End test for MuoEp

// Test for MuoValue
// test for maximum value
        item.setMuoValue(1);
        assertEquals( item.getMuoValue(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 08" );
        item.clear();
// End test for MuoValue

// Test for RwcEp
// test for maximum value
        item.setRwcEp(1);
        assertEquals( item.getRwcEp(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 04" );
        item.clear();
// End test for RwcEp

// Test for RwcValue
// test for maximum value
        item.setRwcValue(1);
        assertEquals( item.getRwcValue(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 02" );
        item.clear();
// End test for RwcValue

// Test for DaaEp
// test for maximum value
        item.setDaaEp(1);
        assertEquals( item.getDaaEp(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 01 80" );
        item.clear();
// End test for DaaEp

// Test for DaaValue
// test for maximum value
        item.setDaaValue(3);
        assertEquals( item.getDaaValue(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 01 60" );
        item.clear();
// End test for DaaValue

// Test for Df17caEp
// test for maximum value
        item.setDf17caEp(1);
        assertEquals( item.getDf17caEp(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 01 10" );
        item.clear();
// End test for Df17caEp

// Test for Df17caValue
// test for maximum value
        item.setDf17caValue(7);
        assertEquals( item.getDf17caValue(), 7 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 01 0e" );
        item.clear();
// End test for Df17caValue

// Test for SvhEp
// test for maximum value
        item.setSvhEp(1);
        assertEquals( item.getSvhEp(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 01 01 80" );
        item.clear();
// End test for SvhEp

// Test for SvhValue
// test for maximum value
        item.setSvhValue(3);
        assertEquals( item.getSvhValue(), 3 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 01 01 60" );
        item.clear();
// End test for SvhValue

// Test for CatcEp
// test for maximum value
        item.setCatcEp(1);
        assertEquals( item.getCatcEp(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 01 01 10" );
        item.clear();
// End test for CatcEp

// Test for CatcValue
// test for maximum value
        item.setCatcValue(7);
        assertEquals( item.getCatcValue(), 7 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 01 01 0e" );
        item.clear();
// End test for CatcValue

// Test for TaoEp
// test for maximum value
        item.setTaoEp(1);
        assertEquals( item.getTaoEp(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 01 01 01 80" );
        item.clear();
// End test for TaoEp

// Test for TaoValue
// test for maximum value
        item.setTaoValue(31);
        assertEquals( item.getTaoValue(), 31 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 01 01 01 7c" );
        item.clear();
// End test for TaoValue

// Test for Spare1
// test for maximum value
        item.setSpare1(1);
        assertEquals( item.getSpare1(), 1 );
        assertEquals( item.isEmpty(), false );
        serial.reset();
        item.serialize( serial );
        assertEquals( utils.byteArray2HexString(serial.toByteArray()), "01 01 01 01 01 02" );
        item.clear();
// End test for Spare1

        // test for serialize overflow
        serial.reset();
        // test for maximum value
        item.setES(1);
        assertEquals( item.getES(), 1 );
        assertEquals( item.isEmpty(), false );

        item.serialize(serial);
        int availableOctets = serial.available();
        int individualLength = serial.count();
        // insert data until there is enough room
        while (availableOctets >= individualLength) {
            assertTrue(item.serialize(serial) > 0);
            availableOctets = serial.available();
        }
        // oveflow
        assertEquals(item.serialize(serial), -1);
        // end test for serialize overflow
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("unserialize methods")
    public void unserializeTest() {
        // TEST 4
        // Verify that the item can be correctly deserialized
        final Ci021_RE_1_5SubfieldSTA item = new Ci021_RE_1_5SubfieldSTA();
        item.setUAPFRN( this, 5 );

        byte[] src0 = utils.hexString2ByteArray( "01 01 01 01 01 00" );
        AtxjArrayInputStream atxjStream0 = new AtxjArrayInputStream( src0 );
        int start_position0 = src0.length;
        this.setFRN(5);
// unserialize the item
        item.unserialize( atxjStream0 );
// verify that all the input string has been read
        assertEquals( start_position0, atxjStream0.count() );
// verify the content of ES
        assertEquals( item.getES(), 0 );
// verify the content of UAT
        assertEquals( item.getUAT(), 0 );
// verify the content of RceEp
        assertEquals( item.getRceEp(), 0 );
// verify the content of RceValue
        assertEquals( item.getRceValue(), 0 );
// verify the content of RrlEp
        assertEquals( item.getRrlEp(), 0 );
// verify the content of RrlValue
        assertEquals( item.getRrlValue(), 0 );
// verify the content of Ps3Ep
        assertEquals( item.getPs3Ep(), 0 );
// verify the content of Ps3Value
        assertEquals( item.getPs3Value(), 0 );
// verify the content of TpwEp
        assertEquals( item.getTpwEp(), 0 );
// verify the content of TwpValue
        assertEquals( item.getTwpValue(), 0 );
// verify the content of TsiEp
        assertEquals( item.getTsiEp(), 0 );
// verify the content of TsiValue
        assertEquals( item.getTsiValue(), 0 );
// verify the content of MuoEp
        assertEquals( item.getMuoEp(), 0 );
// verify the content of MuoValue
        assertEquals( item.getMuoValue(), 0 );
// verify the content of RwcEp
        assertEquals( item.getRwcEp(), 0 );
// verify the content of RwcValue
        assertEquals( item.getRwcValue(), 0 );
// verify the content of DaaEp
        assertEquals( item.getDaaEp(), 0 );
// verify the content of DaaValue
        assertEquals( item.getDaaValue(), 0 );
// verify the content of Df17caEp
        assertEquals( item.getDf17caEp(), 0 );
// verify the content of Df17caValue
        assertEquals( item.getDf17caValue(), 0 );
// verify the content of SvhEp
        assertEquals( item.getSvhEp(), 0 );
// verify the content of SvhValue
        assertEquals( item.getSvhValue(), 0 );
// verify the content of CatcEp
        assertEquals( item.getCatcEp(), 0 );
// verify the content of CatcValue
        assertEquals( item.getCatcValue(), 0 );
// verify the content of TaoEp
        assertEquals( item.getTaoEp(), 0 );
// verify the content of TaoValue
        assertEquals( item.getTaoValue(), 0 );
// verify the content of Spare1
        assertEquals( item.getSpare1(), 0 );
// verify that UAP has been set
        assertEquals( m_uap.isEmpty(), false );

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream0 ), -1 );
// clean up
        item.clear();

        byte[] src1 = utils.hexString2ByteArray( "ff ff ff ff ff fe" );
        AtxjArrayInputStream atxjStream1 = new AtxjArrayInputStream( src1 );
        int start_position1 = src1.length;
        this.setFRN(5);
// unserialize the item
        item.unserialize( atxjStream1 );
// verify that all the input string has been read
        assertEquals( start_position1, atxjStream1.count() );
// verify the content of ES
        assertEquals( item.getES(), 1);
// verify the content of UAT
        assertEquals( item.getUAT(), 1);
// verify the content of RceEp
        assertEquals( item.getRceEp(), 1);
// verify the content of RceValue
        assertEquals( item.getRceValue(), 3);
// verify the content of RrlEp
        assertEquals( item.getRrlEp(), 1);
// verify the content of RrlValue
        assertEquals( item.getRrlValue(), 1);
// verify the content of Ps3Ep
        assertEquals( item.getPs3Ep(), 1);
// verify the content of Ps3Value
        assertEquals( item.getPs3Value(), 7);
// verify the content of TpwEp
        assertEquals( item.getTpwEp(), 1);
// verify the content of TwpValue
        assertEquals( item.getTwpValue(), 3);
// verify the content of TsiEp
        assertEquals( item.getTsiEp(), 1);
// verify the content of TsiValue
        assertEquals( item.getTsiValue(), 3);
// verify the content of MuoEp
        assertEquals( item.getMuoEp(), 1);
// verify the content of MuoValue
        assertEquals( item.getMuoValue(), 1);
// verify the content of RwcEp
        assertEquals( item.getRwcEp(), 1);
// verify the content of RwcValue
        assertEquals( item.getRwcValue(), 1);
// verify the content of DaaEp
        assertEquals( item.getDaaEp(), 1);
// verify the content of DaaValue
        assertEquals( item.getDaaValue(), 3);
// verify the content of Df17caEp
        assertEquals( item.getDf17caEp(), 1);
// verify the content of Df17caValue
        assertEquals( item.getDf17caValue(), 7);
// verify the content of SvhEp
        assertEquals( item.getSvhEp(), 1);
// verify the content of SvhValue
        assertEquals( item.getSvhValue(), 3);
// verify the content of CatcEp
        assertEquals( item.getCatcEp(), 1);
// verify the content of CatcValue
        assertEquals( item.getCatcValue(), 7);
// verify the content of TaoEp
        assertEquals( item.getTaoEp(), 1);
// verify the content of TaoValue
        assertEquals( item.getTaoValue(), 31);
// verify the content of Spare1
        assertEquals( item.getSpare1(), 1);
// verify that UAP has been set
        assertEquals( m_uap.isEmpty(), false );

// read it again => overflow: all data have been already read
        assertEquals( item.unserialize( atxjStream1 ), -1 );
// clean up
        item.clear();

    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("assignment methods")
    public void assignmentTest() {
        // TEST 5
        // Verify that an assigned item does not inherit the capability
        // of setting the UAP of the source item

        // check that the UAP is empty
        assertTrue( m_uap.to_string().isEmpty() );

        final Ci021_RE_1_5SubfieldSTA item_src = new Ci021_RE_1_5SubfieldSTA();
        this.setFRN(17);
        // link the uap to the item
        item_src.setUAPFRN( this, 17 );

        // set the item
        item_src.setES(1 );
        item_src.setUAT(1 );
        item_src.setRceEp(1 );
        item_src.setRceValue(3 );
        item_src.setRrlEp(1 );
        item_src.setRrlValue(1 );
        item_src.setPs3Ep(1 );
        item_src.setPs3Value(7 );
        item_src.setTpwEp(1 );
        item_src.setTwpValue(3 );
        item_src.setTsiEp(1 );
        item_src.setTsiValue(3 );
        item_src.setMuoEp(1 );
        item_src.setMuoValue(1 );
        item_src.setRwcEp(1 );
        item_src.setRwcValue(1 );
        item_src.setDaaEp(1 );
        item_src.setDaaValue(3 );
        item_src.setDf17caEp(1 );
        item_src.setDf17caValue(7 );
        item_src.setSvhEp(1 );
        item_src.setSvhValue(3 );
        item_src.setCatcEp(1 );
        item_src.setCatcValue(7 );
        item_src.setTaoEp(1 );
        item_src.setTaoValue(31 );
        item_src.setSpare1(1 );

        assertEquals( item_src.isEmpty(), false );

        // verify that the UAP is changed: bit 17 high (17 starting from 0)
        String str = m_uap.to_string();
        assertEquals(str, "00000001 00000001 01000000");

        // destination item
        final Ci021_RE_1_5SubfieldSTA item_dst = new Ci021_RE_1_5SubfieldSTA();
        assertEquals( item_dst.isEmpty(), true );

        // assignment
        item_dst.set(item_src);

        // verify the correctness of the assignment
        // verify the content of ES
        assertEquals( item_dst.getES(), 1);
// verify the content of UAT
        assertEquals( item_dst.getUAT(), 1);
// verify the content of RceEp
        assertEquals( item_dst.getRceEp(), 1);
// verify the content of RceValue
        assertEquals( item_dst.getRceValue(), 3);
// verify the content of RrlEp
        assertEquals( item_dst.getRrlEp(), 1);
// verify the content of RrlValue
        assertEquals( item_dst.getRrlValue(), 1);
// verify the content of Ps3Ep
        assertEquals( item_dst.getPs3Ep(), 1);
// verify the content of Ps3Value
        assertEquals( item_dst.getPs3Value(), 7);
// verify the content of TpwEp
        assertEquals( item_dst.getTpwEp(), 1);
// verify the content of TwpValue
        assertEquals( item_dst.getTwpValue(), 3);
// verify the content of TsiEp
        assertEquals( item_dst.getTsiEp(), 1);
// verify the content of TsiValue
        assertEquals( item_dst.getTsiValue(), 3);
// verify the content of MuoEp
        assertEquals( item_dst.getMuoEp(), 1);
// verify the content of MuoValue
        assertEquals( item_dst.getMuoValue(), 1);
// verify the content of RwcEp
        assertEquals( item_dst.getRwcEp(), 1);
// verify the content of RwcValue
        assertEquals( item_dst.getRwcValue(), 1);
// verify the content of DaaEp
        assertEquals( item_dst.getDaaEp(), 1);
// verify the content of DaaValue
        assertEquals( item_dst.getDaaValue(), 3);
// verify the content of Df17caEp
        assertEquals( item_dst.getDf17caEp(), 1);
// verify the content of Df17caValue
        assertEquals( item_dst.getDf17caValue(), 7);
// verify the content of SvhEp
        assertEquals( item_dst.getSvhEp(), 1);
// verify the content of SvhValue
        assertEquals( item_dst.getSvhValue(), 3);
// verify the content of CatcEp
        assertEquals( item_dst.getCatcEp(), 1);
// verify the content of CatcValue
        assertEquals( item_dst.getCatcValue(), 7);
// verify the content of TaoEp
        assertEquals( item_dst.getTaoEp(), 1);
// verify the content of TaoValue
        assertEquals( item_dst.getTaoValue(), 31);
// verify the content of Spare1
        assertEquals( item_dst.getSpare1(), 1);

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

        // Assign to src an empty item
        item_src.set(item_dst);
        // verify that the uap has been cleared
        assertEquals(m_uap.to_string(), "");

        // self assignement
        item_dst.set(item_dst);
    }

    ///////////////////////////////////////////////////////////
    @Test
    @DisplayName("copy methods")
    public void copyTest() {

        // TEST 6
        // Verify that a copy of an item linked to a UAP modify the UAP

        // check that the UAP is empty
        assertTrue(m_uap.isEmpty());

        final Ci021_RE_1_5SubfieldSTA item_src = new Ci021_RE_1_5SubfieldSTA();
        this.setFRN(10);
        // link the uap to the item
        item_src.setUAPFRN( this, 10 );
        // set the item
        item_src.setES(1 );
        item_src.setUAT(1 );
        item_src.setRceEp(1 );
        item_src.setRceValue(3 );
        item_src.setRrlEp(1 );
        item_src.setRrlValue(1 );
        item_src.setPs3Ep(1 );
        item_src.setPs3Value(7 );
        item_src.setTpwEp(1 );
        item_src.setTwpValue(3 );
        item_src.setTsiEp(1 );
        item_src.setTsiValue(3 );
        item_src.setMuoEp(1 );
        item_src.setMuoValue(1 );
        item_src.setRwcEp(1 );
        item_src.setRwcValue(1 );
        item_src.setDaaEp(1 );
        item_src.setDaaValue(3 );
        item_src.setDf17caEp(1 );
        item_src.setDf17caValue(7 );
        item_src.setSvhEp(1 );
        item_src.setSvhValue(3 );
        item_src.setCatcEp(1 );
        item_src.setCatcValue(7 );
        item_src.setTaoEp(1 );
        item_src.setTaoValue(31 );
        item_src.setSpare1(1 );

        assertEquals( item_src.isEmpty(), false );
        // verify that the UAP has been changed: bit 10 high (10 startingfrom 0)
        assertEquals( m_uap.to_string(), "00000001 00100000" );

        // Copy
        Ci021_RE_1_5SubfieldSTA item_dst = new Ci021_RE_1_5SubfieldSTA(item_src);

        // verify the content of ES
        assertEquals( item_dst.getES(), 1);
// verify the content of UAT
        assertEquals( item_dst.getUAT(), 1);
// verify the content of RceEp
        assertEquals( item_dst.getRceEp(), 1);
// verify the content of RceValue
        assertEquals( item_dst.getRceValue(), 3);
// verify the content of RrlEp
        assertEquals( item_dst.getRrlEp(), 1);
// verify the content of RrlValue
        assertEquals( item_dst.getRrlValue(), 1);
// verify the content of Ps3Ep
        assertEquals( item_dst.getPs3Ep(), 1);
// verify the content of Ps3Value
        assertEquals( item_dst.getPs3Value(), 7);
// verify the content of TpwEp
        assertEquals( item_dst.getTpwEp(), 1);
// verify the content of TwpValue
        assertEquals( item_dst.getTwpValue(), 3);
// verify the content of TsiEp
        assertEquals( item_dst.getTsiEp(), 1);
// verify the content of TsiValue
        assertEquals( item_dst.getTsiValue(), 3);
// verify the content of MuoEp
        assertEquals( item_dst.getMuoEp(), 1);
// verify the content of MuoValue
        assertEquals( item_dst.getMuoValue(), 1);
// verify the content of RwcEp
        assertEquals( item_dst.getRwcEp(), 1);
// verify the content of RwcValue
        assertEquals( item_dst.getRwcValue(), 1);
// verify the content of DaaEp
        assertEquals( item_dst.getDaaEp(), 1);
// verify the content of DaaValue
        assertEquals( item_dst.getDaaValue(), 3);
// verify the content of Df17caEp
        assertEquals( item_dst.getDf17caEp(), 1);
// verify the content of Df17caValue
        assertEquals( item_dst.getDf17caValue(), 7);
// verify the content of SvhEp
        assertEquals( item_dst.getSvhEp(), 1);
// verify the content of SvhValue
        assertEquals( item_dst.getSvhValue(), 3);
// verify the content of CatcEp
        assertEquals( item_dst.getCatcEp(), 1);
// verify the content of CatcValue
        assertEquals( item_dst.getCatcValue(), 7);
// verify the content of TaoEp
        assertEquals( item_dst.getTaoEp(), 1);
// verify the content of TaoValue
        assertEquals( item_dst.getTaoValue(), 31);
// verify the content of Spare1
        assertEquals( item_dst.getSpare1(), 1);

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
        assertFalse(Ci021_RE_1_5SubfieldSTA.mandatory());

    }
}
