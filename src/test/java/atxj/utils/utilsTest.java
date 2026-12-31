package atxj.utils;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class utilsTest {
    @BeforeEach
    void init() {
    }

    @Test
    @DisplayName("byte Array to BitString test")
    public void byteArray2BitStringTest() {

        byte[] src = { (byte) 0xff, 0x22, 0x33, 0x44 };
        assertEquals("11111111 00100010 00110011 01000100", utils.byteArray2BitString(src, src.length));

        assertEquals("11111111 00100010", utils.byteArray2BitString(src, 2));

        assertEquals("", utils.byteArray2BitString(src, 0));
    }

    @Test
    @DisplayName("byte String to byte Array test")
    public void hexString2ByteArrayTest() {

        String src = "ff 22 33 44";
        byte[] cmp = { (byte) 0xff, 0x22, 0x33, 0x44 };
        assertTrue(Arrays.compare(cmp, utils.hexString2ByteArray(src)) == 0);

        assertTrue(Arrays.compare(new byte[0], utils.hexString2ByteArray("")) == 0);

        src = "fF 22 33 4";
        cmp[3] = 0x4;
        assertTrue(Arrays.compare(cmp, utils.hexString2ByteArray(src)) == 0);
    }

    @Test
    @DisplayName("byte Array to Hex String test")
    public void byteArray2HexStringTest() {

        byte[] src = { (byte) 0xff, 0x22, 0x33, 0x44 };
        assertEquals("ff 22 33 44", utils.byteArray2HexString(src, src.length));

        assertEquals("ff 22", utils.byteArray2HexString(src, 2));

        assertEquals("", utils.byteArray2HexString(src, 0));

        assertEquals("ff 22 33 44", utils.byteArray2HexString(src));
    }

    @Test
    @DisplayName("long to hex")
    public void val2HexStringTest() {

        long src = -1;
        assertEquals("ffffffffffffffff", utils.val2HexString(src, 64));

        assertEquals("ffffffff", utils.val2HexString(src, 32));

        src = 0x15;
        assertEquals("0000000000000015", utils.val2HexString(src, 64));

        src = 0x15;
        assertEquals("15", utils.val2HexString(src, 8));

        src = 0x15;
        assertEquals("015", utils.val2HexString(src, 9));
    }

    @Test
    @DisplayName("long to octal")
    public void val2OctalStringTest() {

        long src = -1;
        assertEquals("77", utils.val2OctalString(src, 6));

        assertEquals("7777", utils.val2OctalString(src, 12));

        src = 0x15;
        assertEquals("25", utils.val2OctalString(src, 5));

        // src = 0x15;
        // assertEquals("15", utils.val2OctalString(src, 8));

        // src = 0x15;
        // assertEquals("015", utils.val2OctalString(src, 9));
    }

    @Test
    @DisplayName("long to hex")
    public void long2HexStringTest() {

        long src = -1;
        assertEquals("ffffffffffffffff", utils.long2HexString(src));
    }

    @Test
    @DisplayName("make int")
    public void make_intTest() {

        assertEquals(0xff, utils.make_int((byte) 0x0, (byte) 0xff));
        assertEquals(0x102, utils.make_int((byte) 0x1, (byte) 0x2));
    }

    @Test
    @DisplayName("get byte array")
    public void getByteArrayTest() {

        byte[] res = new byte[] { (byte) 0xff, (byte) 0xff, (byte) 0xff };

        byte[] returned = utils.getByteArray(3, 0xff);
        assertTrue(Arrays.equals(returned, res));
    }

    // @Test
    // @DisplayName("get unsigned among one byte")
    // public void getUnsigned_one_byte() {

    // byte[] input = { (byte) 0xf0 };

    // // bit 8-8
    // assertEquals(0x1, bit.getUnsigned(input, 8, 8));
    // // bit 8-7,
    // assertEquals(0x3, bit.getUnsigned(input, 8, 7));
    // // bit 8-6,
    // assertEquals(0x7, bit.getUnsigned(input, 8, 6));
    // // bit 8-5,
    // assertEquals(0xf, bit.getUnsigned(input, 8, 5));
    // // bit 8-4,
    // assertEquals(0x1e, bit.getUnsigned(input, 8, 4));
    // // bit 8-3,
    // assertEquals(0x3c, bit.getUnsigned(input, 8, 3));
    // // bit 8-2,
    // assertEquals(0x78, bit.getUnsigned(input, 8, 2));
    // // bit 8-1,
    // assertEquals(0xf0, bit.getUnsigned(input, 8, 1));

    // }

    // @Test
    // @DisplayName("get unsigned among two bytes")
    // public void getUnsigned_two_bytes() {

    // byte[] input = { (byte) 0xf0, (byte) 0x18 };

    // // bit-16-16
    // assertEquals(0x1, bit.getUnsigned(input, 16, 16));
    // // bit-16-15
    // assertEquals(0x3, bit.getUnsigned(input, 16, 15));
    // // bit-16-14
    // assertEquals(0x7, bit.getUnsigned(input, 16, 14));
    // // bit-16-13
    // assertEquals(0xf, bit.getUnsigned(input, 16, 13));
    // // bit-16-12
    // assertEquals(0x1e, bit.getUnsigned(input, 16, 12));
    // // bit-16-11
    // assertEquals(0x3c, bit.getUnsigned(input, 16, 11));
    // // bit-16-10
    // assertEquals(0x78, bit.getUnsigned(input, 16, 10));
    // // bit-16-9
    // assertEquals(0xf0, bit.getUnsigned(input, 16, 9));

    // // bit-4-5
    // assertEquals(3, bit.getUnsigned(input, 4, 5));

    // // bit-12-1
    // assertEquals(0x18, bit.getUnsigned(input, 1, 10));
    // }

    // @Test
    // @DisplayName("get signed into one byte")
    // public void getSigned_one_byte() {

    // byte[] input = { (byte) 0xf0 };

    // // bit 8-8
    // assertEquals(bit.getSigned(input, 8, 8), -1);
    // // bit 8-7
    // assertEquals(bit.getSigned(input, 8, 7), -1);
    // // bit 8-6
    // assertEquals(-1, bit.getSigned(input, 8, 6));
    // // bit 8-5,
    // assertEquals(-1, bit.getSigned(input, 8, 5));
    // // bit 8-4,
    // assertEquals(-2, bit.getSigned(input, 8, 4));
    // // bit 8-3,
    // assertEquals(-4, bit.getSigned(input, 8, 3));
    // // bit 8-2,
    // assertEquals(-8, bit.getSigned(input, 8, 2));
    // // bit 8-1,
    // assertEquals(-16, bit.getSigned(input, 8, 1));
    // }

    // @Test
    // @DisplayName("get signed among two bytes")
    // public void getSigned_two_bytes() {

    // byte[] input = { (byte) 0xf0, (byte) 0x18 };

    // // bit-16-16
    // assertEquals(-1, bit.getSigned(input, 16, 16));
    // // bit-16-15
    // assertEquals(-1, bit.getSigned(input, 16, 15));
    // // bit-16-14
    // assertEquals(-1, bit.getSigned(input, 16, 14));
    // // bit-16-13
    // assertEquals(-1, bit.getSigned(input, 16, 13));
    // // bit-16-12
    // assertEquals(-2, bit.getSigned(input, 16, 12));
    // // bit-16-11
    // assertEquals(-4, bit.getSigned(input, 16, 11));
    // // bit-16-10
    // assertEquals(-8, bit.getSigned(input, 16, 10));
    // // bit-16-9
    // assertEquals(-16, bit.getSigned(input, 16, 9));

    // // bit-4-5
    // assertEquals(-1, bit.getSigned(input, 4, 5));

    // // bit-4-6
    // assertEquals(3, bit.getSigned(input, 4, 6));

    // // bit-12-1
    // assertEquals(0x18, bit.getSigned(input, 1, 10));
    // }

    // @Test
    // @DisplayName("set unsigned into one byte")
    // public void setUnsigned_one_byte() {

    // byte[] output = new byte[1];

    // // bit 1-1
    // output[0] = (byte) 0xfe;
    // bit.setUnsigned(output, 1, 1, 1);
    // assertEquals(-1, output[0]);

    // output[0] = (byte) 0xff;
    // bit.setUnsigned(output, 0, 1, 1);
    // assertEquals(-2, output[0]);

    // output[0] = (byte) 0xf0;
    // bit.setUnsigned(output, 255, 4, 1);
    // assertEquals(-1, output[0]);

    // output[0] = (byte) 0xf;
    // bit.setUnsigned(output, 0xf, 8, 5);
    // assertEquals(-1, output[0]);

    // output[0] = (byte) 0x0;
    // bit.setUnsigned(output, 0xff, 8, 1);
    // assertEquals(-1, output[0]);
    // }

    // @Test
    // @DisplayName("set unsigned into two bytes")
    // public void setUnsigned_two_byte() {

    // byte[] output = new byte[2];

    // // bit 1-1
    // output[0] = (byte) 0xfe;
    // output[1] = (byte) 0xfe;
    // bit.setUnsigned(output, 1, 9, 9);
    // assertEquals(-1, output[0]);

    // output[0] = (byte) 0xfe;
    // output[1] = (byte) 0x7f;
    // bit.setUnsigned(output, 1, 8, 8);
    // assertEquals(-1, output[1]);

    // output[0] = (byte) 0xfe;
    // output[1] = (byte) 0x7f;
    // bit.setUnsigned(output, 3, 8, 9);
    // assertEquals(-1, output[0]);
    // assertEquals(-1, output[1]);

    // output[0] = (byte) 0xf0;
    // output[1] = (byte) 0x0;
    // bit.setUnsigned(output, 255, 4, 1);
    // assertEquals(-16, output[0]);
    // assertEquals(15, output[1]);

    // output[0] = (byte) 0xf;
    // output[1] = (byte) 0xf;
    // bit.setUnsigned(output, 0xf, 8, 5);
    // assertEquals(15, output[0]);
    // assertEquals(15, output[0]);
    // assertEquals(-1, output[1]);

    // output[0] = (byte) 0x0;
    // output[1] = (byte) 0x0;
    // bit.setUnsigned(output, 0xff, 16, 9);
    // assertEquals(-1, output[0]);
    // assertEquals(0, output[1]);

    // output[0] = (byte) 0xf0;
    // output[1] = (byte) 0x0f;
    // bit.setUnsigned(output, 0xff, 12, 5);
    // assertEquals(-1, output[0]);
    // assertEquals(-1, output[1]);
    // }

    // @Test
    // @DisplayName("set unsigned into four bytes")
    // public void setUnsigned_four_byte() {

    // byte[] output = new byte[4];

    // // bit 1-1
    // output[0] = (byte) 0xfe;
    // output[1] = (byte) 0xfe;
    // output[2] = (byte) 0xfe;
    // output[3] = (byte) 0xfe;
    // bit.setUnsigned(output, 1, 9, 9);
    // assertEquals(-1, output[2]);

    // output[0] = (byte) 0x0;
    // output[1] = (byte) 0x0;
    // output[2] = (byte) 0x0;
    // output[3] = (byte) 0x0;
    // bit.setUnsigned(output, 0x112233, 28, 5);
    // assertEquals(0x1, output[0]);
    // assertEquals(0x12, output[1]);
    // assertEquals(0x23, output[2]);
    // assertEquals(0x30, output[3]);

    // output[0] = (byte) 0x10;
    // output[1] = (byte) 0xf0;
    // output[2] = (byte) 0xf0;
    // output[3] = (byte) 0x0f;
    // bit.setUnsigned(output, 0x112233, 28, 5);
    // assertEquals(0x11, output[0]);
    // assertEquals(0x12, output[1]);
    // assertEquals(0x23, output[2]);
    // assertEquals(0x3f, output[3]);

    // // output[0] = (byte) 0xfe;
    // // output[1] = (byte) 0x7f;
    // // bit.setUnsigned(output, 3, 8, 9);
    // // assertEquals(-1, output[0]);
    // // assertEquals(-1, output[1]);

    // // output[0] = (byte) 0xf0;
    // // output[1] = (byte) 0x0;
    // // bit.setUnsigned(output, 255, 4, 1);
    // // assertEquals(-16, output[0]);
    // // assertEquals(15, output[1]);

    // // output[0] = (byte) 0xf;
    // // output[1] = (byte) 0xf;
    // // bit.setUnsigned(output, 0xf, 8, 5);
    // // assertEquals(15, output[0]);
    // // assertEquals(15, output[0]);
    // // assertEquals(-1, output[1]);

    // // output[0] = (byte) 0x0;
    // // output[1] = (byte) 0x0;
    // // bit.setUnsigned(output, 0xff, 16, 9);
    // // assertEquals(-1, output[0]);
    // // assertEquals(0, output[1]);

    // // output[0] = (byte) 0xf0;
    // // output[1] = (byte) 0x0f;
    // // bit.setUnsigned(output, 0xff, 12, 5);
    // // assertEquals(-1, output[0]);
    // // assertEquals(-1, output[1]);
    // }
}
