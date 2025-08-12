package M0;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.util.Arrays;

public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    public static final char[] f1695a;

    static {
        char[] cArr = new char[UserVerificationMethods.USER_VERIFY_NONE];
        for (int i2 = 0; i2 < 256; i2++) {
            cArr[i2] = "0123456789abcdef".charAt(i2 >>> 4);
            cArr[i2 | 256] = "0123456789abcdef".charAt(i2 & 15);
        }
        f1695a = cArr;
        byte[] bArr = new byte[UserVerificationMethods.USER_VERIFY_PATTERN];
        Arrays.fill(bArr, (byte) -1);
        for (int i3 = 0; i3 < 16; i3++) {
            bArr["0123456789abcdef".charAt(i3)] = (byte) i3;
        }
    }

    public static void a(byte b3, char[] cArr, int i2) {
        byte b4 = b3 & UnsignedBytes.MAX_VALUE;
        char[] cArr2 = f1695a;
        cArr[i2] = cArr2[b4];
        cArr[i2 + 1] = cArr2[b4 | Ascii.NUL];
    }

    public static void b(char[] cArr, int i2) {
        a((byte) ((int) 0), cArr, i2);
        a((byte) ((int) 0), cArr, i2 + 2);
        a((byte) ((int) 0), cArr, i2 + 4);
        a((byte) ((int) 0), cArr, i2 + 6);
        a((byte) ((int) 0), cArr, i2 + 8);
        a((byte) ((int) 0), cArr, i2 + 10);
        a((byte) ((int) 0), cArr, i2 + 12);
        a((byte) ((int) 0), cArr, i2 + 14);
    }
}
