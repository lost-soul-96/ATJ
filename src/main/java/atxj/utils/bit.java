package atxj.utils;

public class bit {

    static final byte[] READ_MASK = {
            (byte) 0x01, (byte) 0x03, (byte) 0x07, (byte) 0x0f,
            (byte) 0x1f, (byte) 0x3f, (byte) 0x7f, (byte) 0xff };

    static final byte[] WRITE_MASK = {
            (byte) 0x00, (byte) 0x01, (byte) 0x03, (byte) 0x07,
            (byte) 0x0f, (byte) 0x1f, (byte) 0x3f, (byte) 0x7f, (byte) 0xff };

    static final long[] BITS2LONG = {
            0x0000000000000001L, 0x0000000000000002L, 0x0000000000000004L, 0x0000000000000008L,
            0x0000000000000010L, 0x0000000000000020L, 0x0000000000000040L, 0x0000000000000080L,
            0x0000000000000100L, 0x0000000000000200L, 0x0000000000000400L, 0x0000000000000800L,
            0x0000000000001000L, 0x0000000000002000L, 0x0000000000004000L, 0x0000000000008000L,
            0x0000000000010000L, 0x0000000000020000L, 0x0000000000040000L, 0x0000000000080000L,
            0x0000000000100000L, 0x0000000000200000L, 0x0000000000400000L, 0x0000000000800000L,
            0x0000000001000000L, 0x0000000002000000L, 0x0000000004000000L, 0x0000000008000000L,
            0x0000000010000000L, 0x0000000020000000L, 0x0000000040000000L, 0x0000000080000000L,
            0x0000000100000000L, 0x0000000200000000L, 0x0000000400000000L, 0x0000000800000000L,
            0x0000001000000000L, 0x0000002000000000L, 0x0000004000000000L, 0x0000008000000000L,
            0x0000010000000000L, 0x0000020000000000L, 0x0000040000000000L, 0x0000080000000000L,
            0x0000100000000000L, 0x0000200000000000L, 0x0000400000000000L, 0x0000800000000000L,
            0x0001000000000000L, 0x0002000000000000L, 0x0004000000000000L, 0x0008000000000000L,
            0x0010000000000000L, 0x0020000000000000L, 0x0040000000000000L, 0x0080000000000000L,
            0x0100000000000000L, 0x0200000000000000L, 0x0400000000000000L, 0x0800000000000000L,
            0x1000000000000000L, 0x2000000000000000L, 0x4000000000000000L, 0x8000000000000000L };

    /**
     * 
     * @param size       in bytes
     * @param bit_number in [1,n]
     * @return the index of the byte corresponding to bit_number
     */
    public static int getByteIndex(int size, int bit_number) {
        int result = size * 8 - bit_number;
        return result / 8;

    }

    /**
     * 
     * @param input
     * @param i_bit
     * @param f_bit
     * @return
     */
    public static long getUnsigned(final byte[] input, int i_bit, int f_bit) {

        // assert (input != null);
        // assert (i_bit <= input.length * 8);
        // assert (f_bit <= input.length * 8);
        // assert (i_bit > 0);
        // assert (f_bit > 0);

        // High order bit
        int initial_bit = Math.max(i_bit, f_bit);
        // Low order bit
        int final_bit = Math.min(i_bit, f_bit);

        // compute the high order byte index inside input stream
        int max_byte = getByteIndex(input.length, initial_bit);
        // compute the low order byte index inside input stream
        int min_byte = getByteIndex(input.length, final_bit);

        initial_bit--;
        final_bit--;

        long result = (input[max_byte] & READ_MASK[initial_bit & 7]) & 0xff;
        for (int inx = max_byte + 1; inx <= min_byte; inx++) {
            result <<= 8;
            result |= input[inx] & 0xff;
        }

        result >>= (final_bit & 0x7);

        return result;
    }

    /**
     * 
     * @param input
     * @param i_bit
     * @param f_bit
     * @return
     */
    public static long getSigned(final byte[] input, int i_bit, int f_bit) {

        // High order bit
        int initial_bit = Math.max(i_bit - 1, f_bit - 1);
        // Low order bit
        int final_bit = Math.min(i_bit - 1, f_bit - 1);

        long result = bit.getUnsigned(input, i_bit, f_bit);

        // check the sign bit
        long sign_bit = (1 << (initial_bit - final_bit));
        if ((result & sign_bit) != 0)
            result |= (-1) << (initial_bit - final_bit + 1);

        return result;
    }

    /**
     * 
     * @param ouput
     * @param data
     * @param i_bit
     * @param f_bit
     * @return
     */
    public static void setUnsigned(byte[] ouput, long data, int i_bit, int f_bit) {

        // assert (ouput != null);
        // assert (i_bit <= ouput.length * 8);
        // assert (f_bit <= ouput.length * 8);
        // assert (i_bit > 0);
        // assert (f_bit > 0);

        // High order bit
        int initial_bit = Math.max(i_bit, f_bit);
        // Low order bit
        int final_bit = Math.min(i_bit, f_bit);

        // compute the high order byte index inside output stream: useless
        // int max_byte = getByteIndex(ouput.length, initial_bit);

        // compute the low order byte index inside output stream
        int min_byte = getByteIndex(ouput.length, final_bit);

        initial_bit--;
        final_bit--;

        int total_bit_to_copy = initial_bit - final_bit + 1;

        do {
            // number of bits available in the current byte
            int number_of_bits_available = Math.min((ouput.length - min_byte) * 8 - final_bit, total_bit_to_copy);

            // clear the space for these bits
            int mask = WRITE_MASK[number_of_bits_available] << (final_bit & 7);
            ouput[min_byte] &= ~mask;

            // set part of the value
            ouput[min_byte] |= (data & WRITE_MASK[number_of_bits_available]) << (final_bit & 7);

            // consume the bit used
            data >>= number_of_bits_available;

            // go to the previous byte
            min_byte--;

            // Move the final_bit
            final_bit += number_of_bits_available;
            // reduce the number of bit of used bits
            total_bit_to_copy -= number_of_bits_available;
        } while (total_bit_to_copy > 0);
    }

    /**
     * 
     * @param ouput
     * @param data
     * @param i_bit
     * @param f_bit
     * @return
     */
    public static boolean checkSignedBitValue(long value, int numberOfBits) {

        if (numberOfBits > 64 || numberOfBits == 0)
            return false;

        if (numberOfBits == 64)
            return true;

        long tmp = BITS2LONG[numberOfBits] / 2;
        if (value < -tmp || value >= tmp)
            return false;
        else
            return true;
    }

    public static boolean checkUnsignedBitValue(long value, int numberOfBits) {

        if (numberOfBits > 64 || numberOfBits == 0)
            return false;

        if (numberOfBits == 64)
            return true;

        long tmp = BITS2LONG[numberOfBits];
        if (value >= tmp)
            return false;
        else
            return true;
    }
}
