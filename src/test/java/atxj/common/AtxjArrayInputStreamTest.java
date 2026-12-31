package atxj.common;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import atxj.utils.utils;
import java.util.Arrays;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

// import org.junit.Test;

public class AtxjArrayInputStreamTest {

    byte[] wrapped_array = new byte[512];

    private final AtxjArrayInputStream atxjStream = new AtxjArrayInputStream(wrapped_array);

    @BeforeEach
    void initAll() {
        Arrays.fill(wrapped_array, (byte) 2);
    }

    @BeforeEach
    void init() {
    }

    @Test
    @DisplayName("size of the stream")
    public void checkInitialSize() {

        // get the current read position
        assertTrue(atxjStream.count() == 0);
        // get the number of bytes that can be read
        assertTrue(atxjStream.available() == 512);
    }

    @Test
    @DisplayName("reading the stream")
    public void readTest() {

        int octet = atxjStream.read();

        // get the current read position
        assertTrue(atxjStream.count() == 1);
        // get the number of bytes that can be read
        assertTrue(atxjStream.available() == 511);

        assertEquals(2, octet);

        // Skip all the rest of the stream
        atxjStream.skip(atxjStream.available());
        // get the current read position
        assertTrue(atxjStream.count() == 512);
        // get the number of bytes that can be read
        assertTrue(atxjStream.available() == 0);

        // go to the end
        atxjStream.skip(atxjStream.available());
        // cannot read over the end of the stream
        assertEquals(-1, atxjStream.read());
    }

    @Test
    @DisplayName("reading the stream with an array")
    public void readArrayTest() {

        byte[] dst = new byte[10];

        // read 10 bytes
        assertEquals(10, atxjStream.read(dst, 0, dst.length));

        // overflow: you cannot read out of bound the dst array
        assertEquals(-1, atxjStream.read(dst, 2, dst.length));

        // overflow: you cannot read out of bound the stream
        atxjStream.rollback(0);
        atxjStream.skip(503);
        assertEquals(-1, atxjStream.read(dst, 0, dst.length));

        // overflow: you cannot read out of bound the stream
        atxjStream.rollback(0);
        atxjStream.skip(503);
        assertEquals(-1, atxjStream.read(dst, 0, dst.length));

        // overflow: negative values
        atxjStream.rollback(0);
        assertEquals(-1, atxjStream.read(dst, -1, dst.length));
        assertEquals(-1, atxjStream.read(dst, 0, -1));
    }

    @Test
    @DisplayName("mark and rollback test")
    public void rollbackTest() {

        // go to the initial point
        atxjStream.rollback(0);
        // get the current read position
        assertTrue(atxjStream.count() == 0);
        // get the number of bytes that can be read
        assertTrue(atxjStream.available() == 512);

        // won't work: you cannot go ahed to the stream
        atxjStream.rollback(20);
        // get the current read position
        assertTrue(atxjStream.count() == 0);
        // get the number of bytes that can be read
        assertTrue(atxjStream.available() == 512);

        // skip will work
        atxjStream.skip(20);
        // get the current read position
        assertTrue(atxjStream.count() == 20);
        // get the number of bytes that can be read
        assertTrue(atxjStream.available() == 492);

        // skip will work
        atxjStream.rollback(10);
        // get the current read position
        assertTrue(atxjStream.count() == 10);
        // get the number of bytes that can be read
        assertTrue(atxjStream.available() == 502);
    }

    @Test
    @DisplayName("with hexString2ByteArray")
    public void getBytes() {

        byte[] src0 = utils.hexString2ByteArray("01 00 20 30");
        AtxjArrayInputStream atxjStream0 = new AtxjArrayInputStream(src0);

        assertEquals(atxjStream0.read(), 0x01);
        assertEquals(atxjStream0.read(), 0x00);
        assertEquals(atxjStream0.read(), 0x20);
        assertEquals(atxjStream0.read(), 0x30);

        atxjStream0.rollback(0);

        byte[] result = new byte[src0.length];

        atxjStream0.read(result, 0, src0.length);

        assertTrue(Arrays.equals(src0, result));
    }

    // for (int inx = 0; inx < 500; inx++)
    // assertTrue(atxjStream.write(inx) == 1);
    // assertTrue(atxjStream.available() == 12);
    // assertTrue(atxjStream.count() == 500);

    // for (int inx = 0; inx < 12; inx++)
    // assertTrue(atxjStream.write(inx) == 1);
    // assertTrue(atxjStream.available() == 0);

    // assertTrue(atxjStream.write(3) == -1);
    // assertTrue(atxjStream.count() == 512);
    // }

    // @Test
    // @DisplayName("add array test")
    // public void addArray() {
    // byte[] src = new byte[512];
    // Arrays.fill(src, (byte) 2);

    // assertTrue(atxjStream.write(src, 0, 512) == 512);
    // assertTrue(atxjStream.available() == 0);
    // assertTrue(atxjStream.count() == 512);

    // assertTrue(atxjStream.write(3) == -1);

    // atxjStream.reset();
    // assertTrue(atxjStream.available() == 512);
    // assertTrue(atxjStream.count() == 0);

    // assertTrue(atxjStream.write(src, 0, -1) == -1);
    // assertTrue(atxjStream.available() == 512);
    // assertTrue(atxjStream.count() == 0);

    // assertTrue(atxjStream.write(src, -1, 500) == -1);
    // assertTrue(atxjStream.available() == 512);
    // assertTrue(atxjStream.count() == 0);

    // assertTrue(atxjStream.write(src, 0, 600) == -1);
    // assertTrue(atxjStream.available() == 512);
    // assertTrue(atxjStream.count() == 0);

    // assertTrue(atxjStream.write(src, 100, 500) == -1);
    // assertTrue(atxjStream.available() == 512);
    // assertTrue(atxjStream.count() == 0);

    // }

    // @Test
    // @DisplayName("get array test")
    // public void getArrayTest() {
    // byte[] src = new byte[512];
    // Arrays.fill(src, (byte) 2);

    // assertTrue(atxjStream.write(src, 0, 512) == 512);
    // assertTrue(atxjStream.available() == 0);
    // assertTrue(atxjStream.count() == 512);

    // byte[] dst = atxjStream.toByteArray();
    // assertTrue(dst.length == 512);

    // atxjStream.reset();

    // byte[] src2 = new byte[12];
    // Arrays.fill(src2, (byte) 2);
    // assertTrue(atxjStream.write(src, 0, src2.length) == src2.length);
    // byte[] dst2 = atxjStream.toByteArray();
    // assertTrue(dst2.length == src2.length);

    // atxjStream.reset();
    // for (int inx = 0; inx < 12; inx++)
    // assertTrue(atxjStream.write(inx) == 1);
    // byte[] dst3 = atxjStream.toByteArray();
    // assertTrue(dst3.length == 12);

    // }

    // @Test
    // @DisplayName("mark and rollback test")
    // public void rollbackTest() {

    // for (int inx = 0; inx < 12; inx++)
    // assertTrue(atxjStream.write(inx) == 1);

    // int marked_position = atxjStream.count();

    // for (int inx = 0; inx < 12; inx++)
    // assertTrue(atxjStream.write(inx) == 1);

    // assertEquals(24, atxjStream.count());

    // atxjStream.rollback(marked_position);

    // assertEquals(12, atxjStream.count());

    // // won't work: the position is ahead the current position
    // atxjStream.rollback(marked_position + 1);
    // assertEquals(12, atxjStream.count());

    // }
}
