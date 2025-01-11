package atxj.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
// import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

public class bitTest {
    @BeforeEach
    void init() {
    }

    @Test
    @DisplayName("get byte index test")
    public void getByteIndexTest() {

        assertEquals(0x0, bit.getByteIndex(5, 40));
        assertEquals(0x0, bit.getByteIndex(5, 39));
        assertEquals(0x0, bit.getByteIndex(5, 33));

        assertEquals(0x1, bit.getByteIndex(5, 32));
        assertEquals(0x1, bit.getByteIndex(5, 31));
        assertEquals(0x1, bit.getByteIndex(5, 25));
    }

    @Test
    @DisplayName("get unsigned among one byte")
    public void getUnsigned_one_byte() {

        byte[] input = { (byte) 0xf0 };

        // bit 8-8
        assertEquals(0x1, bit.getUnsigned(input, 8, 8));
        // bit 8-7,
        assertEquals(0x3, bit.getUnsigned(input, 8, 7));
        // bit 8-6,
        assertEquals(0x7, bit.getUnsigned(input, 8, 6));
        // bit 8-5,
        assertEquals(0xf, bit.getUnsigned(input, 8, 5));
        // bit 8-4,
        assertEquals(0x1e, bit.getUnsigned(input, 8, 4));
        // bit 8-3,
        assertEquals(0x3c, bit.getUnsigned(input, 8, 3));
        // bit 8-2,
        assertEquals(0x78, bit.getUnsigned(input, 8, 2));
        // bit 8-1,
        assertEquals(0xf0, bit.getUnsigned(input, 8, 1));

    }

    @Test
    @DisplayName("get unsigned among two bytes")
    public void getUnsigned_two_bytes() {

        byte[] input = { (byte) 0xf0, (byte) 0x18 };

        // bit-16-16
        assertEquals(0x1, bit.getUnsigned(input, 16, 16));
        // bit-16-15
        assertEquals(0x3, bit.getUnsigned(input, 16, 15));
        // bit-16-14
        assertEquals(0x7, bit.getUnsigned(input, 16, 14));
        // bit-16-13
        assertEquals(0xf, bit.getUnsigned(input, 16, 13));
        // bit-16-12
        assertEquals(0x1e, bit.getUnsigned(input, 16, 12));
        // bit-16-11
        assertEquals(0x3c, bit.getUnsigned(input, 16, 11));
        // bit-16-10
        assertEquals(0x78, bit.getUnsigned(input, 16, 10));
        // bit-16-9
        assertEquals(0xf0, bit.getUnsigned(input, 16, 9));

        // bit-4-5
        assertEquals(3, bit.getUnsigned(input, 4, 5));

        // bit-12-1
        assertEquals(0x18, bit.getUnsigned(input, 1, 10));
    }

    @Test
    @DisplayName("get signed into one byte")
    public void getSigned_one_byte() {

        byte[] input = { (byte) 0xf0 };

        // bit 8-8
        assertEquals(bit.getSigned(input, 8, 8), -1);
        // bit 8-7
        assertEquals(bit.getSigned(input, 8, 7), -1);
        // bit 8-6
        assertEquals(-1, bit.getSigned(input, 8, 6));
        // bit 8-5,
        assertEquals(-1, bit.getSigned(input, 8, 5));
        // bit 8-4,
        assertEquals(-2, bit.getSigned(input, 8, 4));
        // bit 8-3,
        assertEquals(-4, bit.getSigned(input, 8, 3));
        // bit 8-2,
        assertEquals(-8, bit.getSigned(input, 8, 2));
        // bit 8-1,
        assertEquals(-16, bit.getSigned(input, 8, 1));
    }

    @Test
    @DisplayName("get signed among two bytes")
    public void getSigned_two_bytes() {

        byte[] input = { (byte) 0xf0, (byte) 0x18 };

        // bit-16-16
        assertEquals(-1, bit.getSigned(input, 16, 16));
        // bit-16-15
        assertEquals(-1, bit.getSigned(input, 16, 15));
        // bit-16-14
        assertEquals(-1, bit.getSigned(input, 16, 14));
        // bit-16-13
        assertEquals(-1, bit.getSigned(input, 16, 13));
        // bit-16-12
        assertEquals(-2, bit.getSigned(input, 16, 12));
        // bit-16-11
        assertEquals(-4, bit.getSigned(input, 16, 11));
        // bit-16-10
        assertEquals(-8, bit.getSigned(input, 16, 10));
        // bit-16-9
        assertEquals(-16, bit.getSigned(input, 16, 9));

        // bit-4-5
        assertEquals(-1, bit.getSigned(input, 4, 5));

        // bit-4-6
        assertEquals(3, bit.getSigned(input, 4, 6));

        // bit-12-1
        assertEquals(0x18, bit.getSigned(input, 1, 10));
    }

    @Test
    @DisplayName("set unsigned into one byte")
    public void setUnsigned_one_byte() {

        byte[] output = new byte[1];

        // bit 1-1
        output[0] = (byte) 0xfe;
        bit.setUnsigned(output, 1, 1, 1);
        assertEquals(-1, output[0]);

        output[0] = (byte) 0xff;
        bit.setUnsigned(output, 0, 1, 1);
        assertEquals(-2, output[0]);

        output[0] = (byte) 0xf0;
        bit.setUnsigned(output, 255, 4, 1);
        assertEquals(-1, output[0]);

        output[0] = (byte) 0xf;
        bit.setUnsigned(output, 0xf, 8, 5);
        assertEquals(-1, output[0]);

        output[0] = (byte) 0x0;
        bit.setUnsigned(output, 0xff, 8, 1);
        assertEquals(-1, output[0]);
    }

    @Test
    @DisplayName("set unsigned into two bytes")
    public void setUnsigned_two_byte() {

        byte[] output = new byte[2];

        // bit 1-1
        output[0] = (byte) 0xfe;
        output[1] = (byte) 0xfe;
        bit.setUnsigned(output, 1, 9, 9);
        assertEquals(-1, output[0]);

        output[0] = (byte) 0xfe;
        output[1] = (byte) 0x7f;
        bit.setUnsigned(output, 1, 8, 8);
        assertEquals(-1, output[1]);

        output[0] = (byte) 0xfe;
        output[1] = (byte) 0x7f;
        bit.setUnsigned(output, 3, 8, 9);
        assertEquals(-1, output[0]);
        assertEquals(-1, output[1]);

        output[0] = (byte) 0xf0;
        output[1] = (byte) 0x0;
        bit.setUnsigned(output, 255, 4, 1);
        assertEquals(-16, output[0]);
        assertEquals(15, output[1]);

        output[0] = (byte) 0xf;
        output[1] = (byte) 0xf;
        bit.setUnsigned(output, 0xf, 8, 5);
        assertEquals(15, output[0]);
        assertEquals(15, output[0]);
        assertEquals(-1, output[1]);

        output[0] = (byte) 0x0;
        output[1] = (byte) 0x0;
        bit.setUnsigned(output, 0xff, 16, 9);
        assertEquals(-1, output[0]);
        assertEquals(0, output[1]);

        output[0] = (byte) 0xf0;
        output[1] = (byte) 0x0f;
        bit.setUnsigned(output, 0xff, 12, 5);
        assertEquals(-1, output[0]);
        assertEquals(-1, output[1]);
    }

    @Test
    @DisplayName("set unsigned into four bytes")
    public void setUnsigned_four_byte() {

        byte[] output = new byte[4];

        // bit 1-1
        output[0] = (byte) 0xfe;
        output[1] = (byte) 0xfe;
        output[2] = (byte) 0xfe;
        output[3] = (byte) 0xfe;
        bit.setUnsigned(output, 1, 9, 9);
        assertEquals(-1, output[2]);

        output[0] = (byte) 0x0;
        output[1] = (byte) 0x0;
        output[2] = (byte) 0x0;
        output[3] = (byte) 0x0;
        bit.setUnsigned(output, 0x112233, 28, 5);
        assertEquals(0x1, output[0]);
        assertEquals(0x12, output[1]);
        assertEquals(0x23, output[2]);
        assertEquals(0x30, output[3]);

        output[0] = (byte) 0x10;
        output[1] = (byte) 0xf0;
        output[2] = (byte) 0xf0;
        output[3] = (byte) 0x0f;
        bit.setUnsigned(output, 0x112233, 28, 5);
        assertEquals(0x11, output[0]);
        assertEquals(0x12, output[1]);
        assertEquals(0x23, output[2]);
        assertEquals(0x3f, output[3]);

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
    }

    @Test
    @DisplayName("set unsigned into four bytes")
    public void checkBitsValues() {

        // signed values
        assertEquals(false, bit.checkSignedBitValue(8, 0));
        assertEquals(false, bit.checkSignedBitValue(8, 65));

        assertEquals(false, bit.checkSignedBitValue(8, 3));
        assertEquals(false, bit.checkSignedBitValue(4, 3));
        assertEquals(false, bit.checkSignedBitValue(-5, 3));

        assertEquals(true, bit.checkSignedBitValue(-4, 3));
        assertEquals(true, bit.checkSignedBitValue(-1, 64));

        // unsigned values
        assertEquals(false, bit.checkUnsignedBitValue(8, 0));
        assertEquals(false, bit.checkUnsignedBitValue(8, 65));
        assertEquals(false, bit.checkUnsignedBitValue(8, 3));

        assertEquals(true, bit.checkUnsignedBitValue(7, 3));
        assertEquals(true, bit.checkUnsignedBitValue(15, 4));

        assertEquals(true, bit.checkUnsignedBitValue(65535, 16));
        assertEquals(true, bit.checkUnsignedBitValue(65535, 64));

    }

}
