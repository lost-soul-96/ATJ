package atxj.utils;

import java.io.ByteArrayOutputStream;

public class utils {

    public static final boolean isxdigit(char digit) {
        if ((digit >= '0' && digit <= '9') || (digit >= 'a' && digit <= 'f') || (digit >= 'A' && digit <= 'F'))
            return true;
        else
            return false;
    }

    static final String HexDigit2string[] = {
            "0000", "0001", "0010", "0011", "0100", "0101", "0110", "0111",
            "1000", "1001", "1010", "1011", "1100", "1101", "1110", "1111" };

    static final char Nibble2Hex[] = {
            '0', '1', '2', '3', '4', '5', '6', '7',
            '8', '9', 'a', 'b', 'c', 'd', 'e', 'f' };

    static final byte mask_8[] = { 0x01, 0x03, 0x07, 0x0f, 0x1f, 0x3f, 0x7f, (byte) 0xff };

    //////////////////////////////////////////////////////////
    // example {0x01 0x01 0x40} => "00000001 00000001 0100000"
    public static String byteArray2BitString(byte[] vect, int len) {
        String result = new String();

        for (int inx = 0; inx < len; ++inx)
            result += byte2BinaryString(vect[inx]) + ' ';

        // Remove the last ' '
        if (result.length() != 0)
            result = result.substring(0, result.length() - 1);

        return result;
    }

    //////////////////////////////////////////////////////////
    // example "00 00" ==> {0, 0}
    public static byte[] hexString2ByteArray(String vect) {
        ByteArrayOutputStream result = new ByteArrayOutputStream();
        String value = new String();
        for (int inx = 0; inx < vect.length(); inx++) {
            if (isxdigit(vect.charAt(inx))) {
                value += vect.charAt(inx);
                if (value.length() == 2) {
                    result.write(Integer.parseInt(value, 16));
                    value = "";
                }
            }
        }
        if (value.length() != 0)
            result.write(Integer.parseInt(value, 16));

        return result.toByteArray();
    }

    //////////////////////////////////////////////////////////
    // example {0x20} ==> {"00100000"}
    public static String byte2BinaryString(byte value) {
        String result = new String();
        result += HexDigit2string[(value >> 4) & 0xf];
        result += HexDigit2string[value & 0xf];
        return result;
    }

    //////////////////////////////////////////////////////////
    // example {0x20} ==> {"20"}
    public static String byte2HexString(byte value) {
        String result = new String();
        result += (Nibble2Hex[(value >> 4) & 0xf]);
        result += Nibble2Hex[value & 0xf];
        return result;
    }

    //////////////////////////////////////////////////////////
    // example {0x20 0x40} ==> {"20 40"}
    public static String byteArray2HexString(byte[] vect, int len) {
        String result = new String();

        for (int inx = 0; inx < len; ++inx)
            result += byte2HexString(vect[inx]) + ' ';

        // Remove the last ' '
        if (result.length() != 0)
            result = result.substring(0, result.length() - 1);

        return result;
    }

    //////////////////////////////////////////////////////////
    public static String byteArray2HexString(byte[] vect) {
        return byteArray2HexString(vect, vect.length);
    }

    public static String val2HexString(long x, int number_of_bits) {
        assert (number_of_bits > 0);
        String tmp = new String();
        for (int inx = 0; inx < number_of_bits / 4; inx++)
            tmp = Nibble2Hex[(int) ((x >> (inx * 4)) & 0xf)] + tmp;

        if ((number_of_bits & 3) != 0) {
            long shifter = (number_of_bits >> 2) * 4;
            int mask = mask_8[number_of_bits & 3] & 0xff;
            tmp = Nibble2Hex[(int) ((x >> shifter) & mask)] + tmp;
        }

        return tmp;
    }

    public static String val2OctalString(long x, int number_of_bits) {
        assert (number_of_bits > 0);
        String tmp = new String();
        for (int inx = 0; inx < number_of_bits / 3; inx++)
            tmp = Nibble2Hex[(int) ((x >> (inx * 3)) & 0x7)] + tmp;

        if ((number_of_bits % 3) != 0) {
            int shifter = (number_of_bits / 3) * 3;
            int mask = mask_8[number_of_bits % 3] & 0xff;
            tmp = Nibble2Hex[(int) ((x >> shifter) & mask)] + tmp;
        }

        return tmp;
    }

    public static byte[] getByteArray(int length, int value) {
        // assert (length > 0);
        byte[] tmp = new byte[length];
        for (int inx = 0; inx < length; inx++)
            tmp[inx] = (byte) value;

        return tmp;
    }

    //////////////////////////////////////////////////////////
    // duplicates public static String byte2HexString(byte value)
    // public static String byte2hex(byte x) {
    // String tmp = new String();

    // tmp = Nibble2Hex[(x >> 8) & 0xf] + Nibble2Hex[x & 0xf] + tmp;

    // return tmp;

    // }

    //////////////////////////////////////////////////////////
    public static String long2HexString(long x) {
        return val2HexString(x, 64);
    }

    //////////////////////////////////////////////////////////
    public static int make_int(byte high, byte low) {
        int result = (high & 0xff) << 8;
        result += (low & 0xff);

        return result;
    }

    // //////////////////////////////////////////////////////////
    // public static void string2targetID(const unsigned char *string, unsigned char
    // *targetID)
    // {
    // unsigned char appoStr[8] = { ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ' };

    // for ( unsigned inx = 0; inx < sizeof( appoStr ); inx++ )
    // {
    // if ( string[inx] == 0 )
    // break;
    // else
    // appoStr[inx] = string[inx];
    // }

    // for (int i = 0; i < sizeof(appoStr)/sizeof(appoStr[0]); i++)
    // {
    // if ( appoStr[i] == 0 )
    // break;
    // if ((appoStr[i] >= 'A') &&
    // (appoStr[i] <= 'Z'))
    // {
    // appoStr[i] -= ('A' - 1);
    // }
    // }

    // targetID[0] = (appoStr[0] & 0x3f) << 2;
    // targetID[0] |= (appoStr[1] & 0x3f) >> 4;
    // targetID[1] = (appoStr[1] & 0x3f) << 4;
    // targetID[1] |= (appoStr[2] & 0x3f) >> 2;
    // targetID[2] = (appoStr[2] & 3) << 6;
    // targetID[2] |= (appoStr[3] & 0x3f) ;
    // targetID[3] = (appoStr[4] & 0x3f) << 2;
    // targetID[3] |= (appoStr[5] & 0x3f) >> 4;
    // targetID[4] = (appoStr[5] & 0x3f) << 4;
    // targetID[4] |= (appoStr[6] & 0x3f) >> 2;
    // targetID[5] = (appoStr[6] & 3) << 6;
    // targetID[5] |= (appoStr[7] & 0x3f);
    // }

    // //////////////////////////////////////////////////////////
    // public static void targetID2string(const unsigned char *targetID, unsigned
    // char *string)
    // {
    // string[0] = targetID[0] >> 2;
    // string[1] = (targetID[0] & 3) << 4;
    // string[1] |= targetID[1] >> 4;
    // string[2] = (targetID[1] & 0x0f) << 2;
    // string[2] |= targetID[2] >> 6;
    // string[3] = targetID[2] & 0x3f;
    // string[4] = targetID[3] >> 2;
    // string[5] = (targetID[3] & 3) << 4;
    // string[5] |= (targetID[4] & 0xf0) >> 4;
    // string[6] = (targetID[4] & 0x0f) << 2;
    // string[6] |= targetID[5] >> 6;
    // string[7] = (targetID[5] & 0x3f);

    // for (int i = 0; i < 8; i++ )
    // {
    // if ((string[i] >= 1) &&
    // (string[i] <= 26))
    // {
    // string[i] += ('A' - 1);
    // }
    // else if(string[i] == ' ')
    // {
    // string[i] = ' ';
    // }
    // else if ((string[i] < '0') ||
    // (string[i] > '9'))
    // {
    // string[i] = '*';
    // }
    // }
    // }

    // //////////////////////////////////////////////////////////
    // public static String targetID2string( const char* targetID )
    // {
    // char string[8] = { 0 };

    // targetID2string( reinterpret_cast< const unsigned char * >( targetID ),
    // reinterpret_cast< unsigned char * >( string ) );

    // return String( string, sizeof( string ) );
    // }

    // //////////////////////////////////////////////////////////

    // public static String string2targetID(String string) {
    // unsigned char tmp[64];string2targetID(reinterpret_cast<const unsigned
    // char*>(string.c_str()),tmp);return String(reinterpret_cast<const
    // char*>(tmp));}

}
