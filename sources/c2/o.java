package c2;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.common.base.Ascii;
import java.io.UnsupportedEncodingException;

public abstract class o {

    /* renamed from: a  reason: collision with root package name */
    public static final String f6355a;

    /* renamed from: b  reason: collision with root package name */
    public static final char[] f6356b;

    static {
        String str = "ISO-8859-1";
        System.getProperty("line.separator", "\n");
        String property = System.getProperty("ISO_8859_1");
        if (property == null) {
            try {
                new String(new byte[]{Ascii.DC4}, str);
            } catch (UnsupportedEncodingException unused) {
                str = "ISO8859_1";
            }
        } else {
            str = property;
        }
        f6355a = str;
        char[] cArr = new char[UserVerificationMethods.USER_VERIFY_PATTERN];
        // fill-array-data instruction
        cArr[0] = 0;
        cArr[1] = 1;
        cArr[2] = 2;
        cArr[3] = 3;
        cArr[4] = 4;
        cArr[5] = 5;
        cArr[6] = 6;
        cArr[7] = 7;
        cArr[8] = 8;
        cArr[9] = 9;
        cArr[10] = 10;
        cArr[11] = 11;
        cArr[12] = 12;
        cArr[13] = 13;
        cArr[14] = 14;
        cArr[15] = 15;
        cArr[16] = 16;
        cArr[17] = 17;
        cArr[18] = 18;
        cArr[19] = 19;
        cArr[20] = 20;
        cArr[21] = 21;
        cArr[22] = 22;
        cArr[23] = 23;
        cArr[24] = 24;
        cArr[25] = 25;
        cArr[26] = 26;
        cArr[27] = 27;
        cArr[28] = 28;
        cArr[29] = 29;
        cArr[30] = 30;
        cArr[31] = 31;
        cArr[32] = 32;
        cArr[33] = 33;
        cArr[34] = 34;
        cArr[35] = 35;
        cArr[36] = 36;
        cArr[37] = 37;
        cArr[38] = 38;
        cArr[39] = 39;
        cArr[40] = 40;
        cArr[41] = 41;
        cArr[42] = 42;
        cArr[43] = 43;
        cArr[44] = 44;
        cArr[45] = 45;
        cArr[46] = 46;
        cArr[47] = 47;
        cArr[48] = 48;
        cArr[49] = 49;
        cArr[50] = 50;
        cArr[51] = 51;
        cArr[52] = 52;
        cArr[53] = 53;
        cArr[54] = 54;
        cArr[55] = 55;
        cArr[56] = 56;
        cArr[57] = 57;
        cArr[58] = 58;
        cArr[59] = 59;
        cArr[60] = 60;
        cArr[61] = 61;
        cArr[62] = 62;
        cArr[63] = 63;
        cArr[64] = 64;
        cArr[65] = 97;
        cArr[66] = 98;
        cArr[67] = 99;
        cArr[68] = 100;
        cArr[69] = 101;
        cArr[70] = 102;
        cArr[71] = 103;
        cArr[72] = 104;
        cArr[73] = 105;
        cArr[74] = 106;
        cArr[75] = 107;
        cArr[76] = 108;
        cArr[77] = 109;
        cArr[78] = 110;
        cArr[79] = 111;
        cArr[80] = 112;
        cArr[81] = 113;
        cArr[82] = 114;
        cArr[83] = 115;
        cArr[84] = 116;
        cArr[85] = 117;
        cArr[86] = 118;
        cArr[87] = 119;
        cArr[88] = 120;
        cArr[89] = 121;
        cArr[90] = 122;
        cArr[91] = 91;
        cArr[92] = 92;
        cArr[93] = 93;
        cArr[94] = 94;
        cArr[95] = 95;
        cArr[96] = 96;
        cArr[97] = 97;
        cArr[98] = 98;
        cArr[99] = 99;
        cArr[100] = 100;
        cArr[101] = 101;
        cArr[102] = 102;
        cArr[103] = 103;
        cArr[104] = 104;
        cArr[105] = 105;
        cArr[106] = 106;
        cArr[107] = 107;
        cArr[108] = 108;
        cArr[109] = 109;
        cArr[110] = 110;
        cArr[111] = 111;
        cArr[112] = 112;
        cArr[113] = 113;
        cArr[114] = 114;
        cArr[115] = 115;
        cArr[116] = 116;
        cArr[117] = 117;
        cArr[118] = 118;
        cArr[119] = 119;
        cArr[120] = 120;
        cArr[121] = 121;
        cArr[122] = 122;
        cArr[123] = 123;
        cArr[124] = 124;
        cArr[125] = 125;
        cArr[126] = 126;
        cArr[127] = 127;
        f6356b = cArr;
    }

    public static void a(StringBuffer stringBuffer, int i2) {
        if (i2 < 100) {
            stringBuffer.append((char) ((i2 / 10) + 48));
            stringBuffer.append((char) ((i2 % 10) + 48));
        }
    }

    public static boolean b(String str) {
        if (str == "UTF-8" || "UTF-8".equalsIgnoreCase(str) || "UTF8".equalsIgnoreCase(str)) {
            return true;
        }
        return false;
    }

    public static String c(String str, String str2, String str3) {
        String stringBuffer;
        int i2 = 0;
        int indexOf = str.indexOf(str2, 0);
        if (indexOf == -1) {
            return str;
        }
        StringBuffer stringBuffer2 = new StringBuffer(str3.length() + str.length());
        synchronized (stringBuffer2) {
            do {
                try {
                    stringBuffer2.append(str.substring(i2, indexOf));
                    stringBuffer2.append(str3);
                    i2 = str2.length() + indexOf;
                    indexOf = str.indexOf(str2, i2);
                } catch (Throwable th) {
                    throw th;
                }
            } while (indexOf != -1);
            if (i2 < str.length()) {
                stringBuffer2.append(str.substring(i2, str.length()));
            }
            stringBuffer = stringBuffer2.toString();
        }
        return stringBuffer;
    }

    public static String d(String str, byte[] bArr, int i2, int i3) {
        if (str != null && !b(str)) {
            try {
                return new String(bArr, i2, i3, str);
            } catch (UnsupportedEncodingException e2) {
                e2.printStackTrace();
                return null;
            }
        } else if (i3 >= 32) {
            return new String(bArr, i2, i3, "UTF-8");
        } else {
            try {
                s sVar = new s(i3);
                int i4 = i3 + i2;
                while (i2 < i4) {
                    sVar.a(bArr[i2]);
                    i2++;
                }
                return sVar.f6369a.toString();
            } catch (UnsupportedEncodingException e3) {
                e3.printStackTrace();
                return null;
            }
        }
    }
}
