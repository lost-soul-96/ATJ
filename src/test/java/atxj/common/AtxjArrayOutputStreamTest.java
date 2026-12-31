package atxj.common;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
// import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

// import org.junit.Test;

public class AtxjArrayOutputStreamTest {
    private final AtxjArrayOutputStream atxjStream = new AtxjArrayOutputStream(512);

    @BeforeEach
    void init() {
        atxjStream.reset();
    }

    @Test
    @DisplayName("size of the stream")
    public void checkInitialSize() {
        assertTrue(atxjStream.available() == 512);
    }

    @Test
    @DisplayName("add some bytes")
    public void addBytes() {

        for (int inx = 0; inx < 500; inx++)
            assertTrue(atxjStream.write(inx) == 1);
        assertTrue(atxjStream.available() == 12);
        assertTrue(atxjStream.count() == 500);

        for (int inx = 0; inx < 12; inx++)
            assertTrue(atxjStream.write(inx) == 1);
        assertTrue(atxjStream.available() == 0);

        assertTrue(atxjStream.write(3) == -1);
        assertTrue(atxjStream.count() == 512);
    }

    @Test
    @DisplayName("add array test")
    public void addArray() {
        byte[] src = new byte[512];
        Arrays.fill(src, (byte) 2);

        assertTrue(atxjStream.write(src, 0, 512) == 512);
        assertTrue(atxjStream.available() == 0);
        assertTrue(atxjStream.count() == 512);

        assertTrue(atxjStream.write(3) == -1);

        atxjStream.reset();
        assertTrue(atxjStream.available() == 512);
        assertTrue(atxjStream.count() == 0);

        assertTrue(atxjStream.write(src, 0, -1) == -1);
        assertTrue(atxjStream.available() == 512);
        assertTrue(atxjStream.count() == 0);

        assertTrue(atxjStream.write(src, -1, 500) == -1);
        assertTrue(atxjStream.available() == 512);
        assertTrue(atxjStream.count() == 0);

        assertTrue(atxjStream.write(src, 0, 600) == -1);
        assertTrue(atxjStream.available() == 512);
        assertTrue(atxjStream.count() == 0);

        assertTrue(atxjStream.write(src, 100, 500) == -1);
        assertTrue(atxjStream.available() == 512);
        assertTrue(atxjStream.count() == 0);
    }

    @Test
    @DisplayName("get array test")
    public void getArrayTest() {
        byte[] src = new byte[512];
        Arrays.fill(src, (byte) 2);

        assertTrue(atxjStream.write(src, 0, 512) == 512);
        assertTrue(atxjStream.available() == 0);
        assertTrue(atxjStream.count() == 512);

        byte[] dst = atxjStream.toByteArray();
        assertTrue(dst.length == 512);

        atxjStream.reset();

        byte[] src2 = new byte[12];
        Arrays.fill(src2, (byte) 2);
        assertTrue(atxjStream.write(src, 0, src2.length) == src2.length);
        byte[] dst2 = atxjStream.toByteArray();
        assertTrue(dst2.length == src2.length);

        atxjStream.reset();
        for (int inx = 0; inx < 12; inx++)
            assertTrue(atxjStream.write(inx) == 1);
        byte[] dst3 = atxjStream.toByteArray();
        assertTrue(dst3.length == 12);
    }

    @Test
    @DisplayName("mark and rollback test")
    public void rollbackTest() {

        for (int inx = 0; inx < 12; inx++)
            assertTrue(atxjStream.write(inx) == 1);

        int marked_position = atxjStream.count();

        for (int inx = 0; inx < 12; inx++)
            assertTrue(atxjStream.write(inx) == 1);

        assertEquals(24, atxjStream.count());

        atxjStream.rollback(marked_position);

        assertEquals(12, atxjStream.count());

        // won't work: the position is ahead the current position
        atxjStream.rollback(marked_position + 1);
        assertEquals(12, atxjStream.count());
    }
}
