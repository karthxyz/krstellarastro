package W1;

import c2.o;
import com.google.android.gms.drive.DriveFile;
import com.google.android.gms.drive.ExecutionOptions;
import com.google.common.base.Ascii;
import java.io.UnsupportedEncodingException;

public abstract class f {

    /* renamed from: a  reason: collision with root package name */
    public static final byte[] f6071a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};

    /* renamed from: b  reason: collision with root package name */
    public static final int[] f6072b = {DriveFile.MODE_READ_ONLY, 16777216, 1048576, ExecutionOptions.MAX_TRACKING_TAG_STRING_LENGTH, 4096, 256, 16, 1};

    /* renamed from: c  reason: collision with root package name */
    public static final long[] f6073c = {1000000000000000000L, 100000000000000000L, 10000000000000000L, 1000000000000000L, 100000000000000L, 10000000000000L, 1000000000000L, 100000000000L, 10000000000L, 1000000000, 100000000, 10000000, 1000000, 100000, 10000, 1000, 100, 10, 1};

    public static byte[] a(String str) {
        try {
            return str.getBytes(o.f6355a);
        } catch (Exception unused) {
            return str.getBytes();
        }
    }

    public static void b(c cVar, long j2) {
        if (j2 < 0) {
            a aVar = (a) cVar;
            aVar.w((byte) 45);
            if (j2 == Long.MIN_VALUE) {
                aVar.w((byte) 57);
                j2 = 223372036854775808L;
            } else {
                j2 = -j2;
            }
        }
        int i2 = (j2 > 10 ? 1 : (j2 == 10 ? 0 : -1));
        byte[] bArr = f6071a;
        if (i2 < 0) {
            ((a) cVar).w(bArr[(int) j2]);
            return;
        }
        boolean z2 = false;
        for (int i3 = 0; i3 < 19; i3++) {
            long[] jArr = f6073c;
            long j3 = jArr[i3];
            if (j2 >= j3) {
                long j4 = j2 / j3;
                ((a) cVar).w(bArr[(int) j4]);
                j2 -= j4 * jArr[i3];
                z2 = true;
            } else if (z2) {
                ((a) cVar).w((byte) 48);
            }
        }
    }

    public static String c(c cVar) {
        a aVar = (a) cVar;
        if (aVar.r()) {
            return aVar.toString();
        }
        try {
            byte[] p2 = aVar.p();
            if (p2 != null) {
                return new String(p2, aVar.f6062f, aVar.s(), o.f6355a);
            }
            StringBuffer stringBuffer = new StringBuffer(aVar.s());
            int i2 = aVar.f6062f;
            for (int i3 = 0; i3 < aVar.s(); i3++) {
                stringBuffer.append((char) (aVar.l(i2) & Ascii.DEL));
                i2++;
            }
            return stringBuffer.toString();
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
            return aVar.toString();
        }
    }

    public static int d(c cVar) {
        boolean z2 = false;
        int i2 = 0;
        boolean z3 = false;
        for (int i3 = ((a) cVar).f6062f; i3 < ((a) cVar).g; i3++) {
            byte l2 = cVar.l(i3);
            if (l2 <= 32) {
                if (z2) {
                    break;
                }
            } else if (l2 < 48 || l2 > 57) {
                if (l2 != 45 || z2) {
                    break;
                }
                z3 = true;
            } else {
                i2 = (l2 - 48) + (i2 * 10);
                z2 = true;
            }
        }
        if (!z2) {
            throw new NumberFormatException(cVar.toString());
        } else if (z3) {
            return -i2;
        } else {
            return i2;
        }
    }

    public static long e(c cVar) {
        long j2 = 0;
        boolean z2 = false;
        boolean z3 = false;
        for (int i2 = ((a) cVar).f6062f; i2 < ((a) cVar).g; i2++) {
            byte l2 = cVar.l(i2);
            if (l2 <= 32) {
                if (z2) {
                    break;
                }
            } else if (l2 < 48 || l2 > 57) {
                if (l2 != 45 || z2) {
                    break;
                }
                z3 = true;
            } else {
                j2 = (j2 * 10) + ((long) (l2 - 48));
                z2 = true;
            }
        }
        if (!z2) {
            throw new NumberFormatException(cVar.toString());
        } else if (z3) {
            return -j2;
        } else {
            return j2;
        }
    }
}
