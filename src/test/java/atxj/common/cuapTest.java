package atxj.common;

import static org.junit.Assert.assertTrue;

import java.io.ByteArrayInputStream;
import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
// import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

public class cuapTest {

    @BeforeEach
    void init() {
    }

    @Test
    @DisplayName("size of the uap")
    public void checkInitialSize() {
        cuap uap = new cuap(21);
        assertTrue(uap.size() == 0);

        assertTrue(uap.setPosition(21) == false);
        assertTrue(uap.size() == 0);
        assertTrue(uap.setPosition(22) == false);
        assertTrue(uap.size() == 0);
        assertTrue(uap.setPosition(20) == true);
        assertTrue(uap.size() == 3);
    }

    @Test
    @DisplayName("set/reset position")
    public void setResetPosition() {
        cuap uap = new cuap(21);

        assertTrue(uap.setPosition(20) == true);
        assertTrue(uap.size() == 3);

        assertTrue(uap.resetPosition(20) == true);
        assertTrue(uap.size() == 0);

        assertTrue(uap.setPosition(1) == true);
        assertTrue(uap.size() == 1);

        assertTrue(uap.setPosition(9) == true);
        assertTrue(uap.size() == 2);

        assertTrue(uap.resetPosition(9) == true);
        assertTrue(uap.size() == 1);

        // don't set the FX bit
        assertTrue(uap.setPosition(7) == false);
        assertTrue(uap.size() == 1);

        //
        assertTrue(uap.setPosition(9) == true);
        assertTrue(uap.size() == 2);
        assertTrue(uap.setPosition(10) == true);
        assertTrue(uap.size() == 2);
        assertTrue(uap.setPosition(10) == true);
        assertTrue(uap.size() == 2);

        //
        assertTrue(uap.resetPosition(10) == true);
        assertTrue(uap.resetPosition(10) == true);
        assertTrue(uap.size() == 2);

        assertTrue(uap.resetPosition(21) == false);
    }

    @Test
    @DisplayName("get position")
    public void getPosition() {
        cuap uap = new cuap(21);

        assertTrue(uap.setPosition(20) == true);
        assertTrue(uap.getPosition(20) == 1);
        assertTrue(uap.getPosition(22) == 0);
        assertTrue(uap.getPosition(19) == 0);
    }

    @Test
    @DisplayName("clear/empty")
    public void clear() {
        cuap uap = new cuap(21);

        assert (uap.empty() == true);

        assertTrue(uap.setPosition(20) == true);
        assert (uap.empty() == false);
        uap.clear();
        assert (uap.empty() == true);

    }

    @Test
    @DisplayName("fixed length")
    public void fixedLength() {

        cuap uap = new cuap(32);
        uap.setFixedLength(true);

        // when setFixedLength = true => only the last FX field can be set
        assertTrue(uap.setPosition(31) == true);

        // when setFixedLength = true => the non last FX field cannot be set
        assertTrue(uap.setPosition(15) == false);

        // when setFixedLength = true => only the last FX field can be reset
        assertTrue(uap.resetPosition(31) == true);

        // when setFixedLength = true => the non last FX field cannot be reset
        assertTrue(uap.resetPosition(15) == false);

        ////////////////////////////////////////////
        uap.clear();
        uap.setFixedLength(false);

        // when setFixedLength = false => the last FX field cannot be set
        assertTrue(uap.setPosition(31) == false);

        // when setFixedLength = false => the non last FX field cannot be set
        assertTrue(uap.setPosition(15) == false);

        // when setFixedLength = false => the last FX field cannot be reset
        assertTrue(uap.resetPosition(31) == false);

        // when setFixedLength = false => the non last FX field cannot be reset
        assertTrue(uap.resetPosition(15) == false);
    }

    @Test
    @DisplayName("Serialize/Unserialize")
    public void serializeUnserialize() {
        cuap uap = new cuap(32);

        AtxjArrayOutputStream output = new AtxjArrayOutputStream(3);

        assertTrue(uap.serialize(output) == 0);
        assertTrue(output.size() == 0);

        uap.setPosition(22);
        assertTrue(uap.serialize(output) == 3);
        assertTrue(output.size() == 3);

        output.reset();

        uap.setPosition(30);
        // overflow
        assertTrue(uap.serialize(output) == -1);
        assertTrue(output.size() == 0);

        // serialize
        output.reset();
        uap.clear();
        uap.setPosition(20);
        assertTrue(uap.serialize(output) == 3);
        assertTrue(output.size() == 3);

        byte[] dst = output.toByteArray();

        // unserialize
        ByteArrayInputStream input = new ByteArrayInputStream(dst);
        cuap dst_uap = new cuap(32);
        assertTrue(dst_uap.unserialize(input) == 3);

        // empty unserialize
        input.skip(input.available());
        assertTrue(dst_uap.unserialize(input) == 0);
    }

    @Test
    @DisplayName("Serialize/Unserialize overflow")
    public void serializeUnserializeOverflow() {

        cuap uap = new cuap(32);
        AtxjArrayOutputStream output = new AtxjArrayOutputStream(4);

        uap.setPosition(30);
        assertTrue(uap.serialize(output) == 4);
        assertTrue(output.size() == 4);

        /////////////////////////////////////////////////////////////////////////
        // Overflow: when the length, in octets, of the input uap is greater than
        // cuap.MAX_UAP_LEN
        /////////////////////////////////////////////////////////////////////////
        cuap dst_uap = new cuap(24);
        ByteArrayInputStream input = new ByteArrayInputStream(output.toByteArray());

        // no overflow
        assertTrue(dst_uap.unserialize(input) == uap.size());

        /////////////////////////////////////////////////////////////////////////
        byte[] ovf_input = new byte[cuap.MAX_UAP_LEN];
        Arrays.fill(ovf_input, (byte) 1);
        input = new ByteArrayInputStream(ovf_input);

        // overflow
        assertTrue(dst_uap.unserialize(input) == -1);

        /////////////////////////////////////////////////////////////////////////
        ovf_input[cuap.MAX_UAP_LEN - 1] = 0;
        input = new ByteArrayInputStream(ovf_input);

        // NO overflow
        assertTrue(dst_uap.unserialize(input) == cuap.MAX_UAP_LEN);
    }
}
