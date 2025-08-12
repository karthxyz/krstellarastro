package e0;

import T1.g;
import android.content.pm.PackageInfo;
import com.google.common.math.a;
import com.google.common.primitives.UnsignedBytes;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Map;
import java.util.TreeMap;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

public abstract class f {

    /* renamed from: a  reason: collision with root package name */
    public static final g f4650a = new g(17);

    /* renamed from: b  reason: collision with root package name */
    public static final byte[] f4651b = {112, 114, 111, 0};

    /* renamed from: c  reason: collision with root package name */
    public static final byte[] f4652c = {112, 114, 109, 0};

    /* renamed from: d  reason: collision with root package name */
    public static final byte[] f4653d = {48, 49, 53, 0};

    /* renamed from: e  reason: collision with root package name */
    public static final byte[] f4654e = {48, 49, 48, 0};

    /* renamed from: f  reason: collision with root package name */
    public static final byte[] f4655f = {48, 48, 57, 0};
    public static final byte[] g = {48, 48, 53, 0};

    /* renamed from: h  reason: collision with root package name */
    public static final byte[] f4656h = {48, 48, 49, 0};

    /* renamed from: i  reason: collision with root package name */
    public static final byte[] f4657i = {48, 48, 49, 0};

    /* renamed from: j  reason: collision with root package name */
    public static final byte[] f4658j = {48, 48, 50, 0};

    public static byte[] a(byte[] bArr) {
        DeflaterOutputStream deflaterOutputStream;
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            deflaterOutputStream.write(bArr);
            deflaterOutputStream.close();
            deflater.end();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
        throw th;
    }

    public static byte[] b(c[] cVarArr, byte[] bArr) {
        int i2 = 0;
        int i3 = 0;
        for (c cVar : cVarArr) {
            i3 += ((((cVar.g * 2) + 7) & -8) / 8) + (cVar.f4645e * 2) + d(bArr, cVar.f4641a, cVar.f4642b).getBytes(StandardCharsets.UTF_8).length + 16 + cVar.f4646f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i3);
        if (Arrays.equals(bArr, f4655f)) {
            int length = cVarArr.length;
            while (i2 < length) {
                c cVar2 = cVarArr[i2];
                r(byteArrayOutputStream, cVar2, d(bArr, cVar2.f4641a, cVar2.f4642b));
                q(byteArrayOutputStream, cVar2);
                i2++;
            }
        } else {
            for (c cVar3 : cVarArr) {
                r(byteArrayOutputStream, cVar3, d(bArr, cVar3.f4641a, cVar3.f4642b));
            }
            int length2 = cVarArr.length;
            while (i2 < length2) {
                q(byteArrayOutputStream, cVarArr[i2]);
                i2++;
            }
        }
        if (byteArrayOutputStream.size() == i3) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i3);
    }

    public static boolean c(File file) {
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                return false;
            }
            boolean z2 = true;
            for (File c3 : listFiles) {
                if (!c(c3) || !z2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            return z2;
        }
        file.delete();
        return true;
    }

    public static String d(byte[] bArr, String str, String str2) {
        String str3;
        byte[] bArr2 = f4656h;
        boolean equals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = g;
        String str4 = "!";
        if (!equals && !Arrays.equals(bArr, bArr3)) {
            str3 = str4;
        } else {
            str3 = ":";
        }
        if (str.length() <= 0) {
            if (str4.equals(str3)) {
                return str2.replace(":", str4);
            }
            if (":".equals(str3)) {
                return str2.replace(str4, ":");
            }
            return str2;
        } else if (str2.equals("classes.dex")) {
            return str;
        } else {
            if (str2.contains(str4) || str2.contains(":")) {
                if (str4.equals(str3)) {
                    return str2.replace(":", str4);
                }
                if (":".equals(str3)) {
                    return str2.replace(str4, ":");
                }
                return str2;
            } else if (str2.endsWith(".apk")) {
                return str2;
            } else {
                StringBuilder b3 = s.f.b(str);
                if (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) {
                    str4 = ":";
                }
                return a.j(b3, str4, str2);
            }
        }
    }

    public static int e(int i2, int i3, int i4) {
        if (i2 == 1) {
            throw new IllegalStateException("HOT methods are not stored in the bitmap");
        } else if (i2 == 2) {
            return i3;
        } else {
            if (i2 == 4) {
                return i3 + i4;
            }
            throw new IllegalStateException(A.a.n(i2, "Unexpected flag: "));
        }
    }

    public static void f(PackageInfo packageInfo, File file) {
        DataOutputStream dataOutputStream;
        try {
            dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            dataOutputStream.writeLong(packageInfo.lastUpdateTime);
            dataOutputStream.close();
            return;
        } catch (IOException unused) {
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public static byte[] g(InputStream inputStream, int i2) {
        byte[] bArr = new byte[i2];
        int i3 = 0;
        while (i3 < i2) {
            int read = inputStream.read(bArr, i3, i2 - i3);
            if (read >= 0) {
                i3 += read;
            } else {
                throw new IllegalStateException(A.a.n(i2, "Not enough bytes to read: "));
            }
        }
        return bArr;
    }

    public static int[] h(ByteArrayInputStream byteArrayInputStream, int i2) {
        int[] iArr = new int[i2];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 += (int) n(byteArrayInputStream, 2);
            iArr[i4] = i3;
        }
        return iArr;
    }

    public static byte[] i(FileInputStream fileInputStream, int i2, int i3) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i3];
            byte[] bArr2 = new byte[2048];
            int i4 = 0;
            int i5 = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i4 < i2) {
                int read = fileInputStream.read(bArr2);
                if (read >= 0) {
                    inflater.setInput(bArr2, 0, read);
                    i5 += inflater.inflate(bArr, i5, i3 - i5);
                    i4 += read;
                } else {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i2 + " bytes");
                }
            }
            if (i4 != i2) {
                throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i2 + " actual=" + i4);
            } else if (inflater.finished()) {
                inflater.end();
                return bArr;
            } else {
                throw new IllegalStateException("Inflater did not finish");
            }
        } catch (DataFormatException e2) {
            throw new IllegalStateException(e2.getMessage());
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    public static c[] j(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, c[] cVarArr) {
        byte[] bArr3 = f4657i;
        if (Arrays.equals(bArr, bArr3)) {
            if (Arrays.equals(f4653d, bArr2)) {
                throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            } else if (Arrays.equals(bArr, bArr3)) {
                int n = (int) n(fileInputStream, 1);
                byte[] i2 = i(fileInputStream, (int) n(fileInputStream, 4), (int) n(fileInputStream, 4));
                if (fileInputStream.read() <= 0) {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(i2);
                    try {
                        c[] k2 = k(byteArrayInputStream, n, cVarArr);
                        byteArrayInputStream.close();
                        return k2;
                    } catch (Throwable th) {
                        th.addSuppressed(th);
                    }
                } else {
                    throw new IllegalStateException("Content found after the end of file");
                }
            } else {
                throw new IllegalStateException("Unsupported meta version");
            }
        } else if (Arrays.equals(bArr, f4658j)) {
            int n2 = (int) n(fileInputStream, 2);
            byte[] i3 = i(fileInputStream, (int) n(fileInputStream, 4), (int) n(fileInputStream, 4));
            if (fileInputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(i3);
                try {
                    c[] l2 = l(byteArrayInputStream2, bArr2, n2, cVarArr);
                    byteArrayInputStream2.close();
                    return l2;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            } else {
                throw new IllegalStateException("Content found after the end of file");
            }
        } else {
            throw new IllegalStateException("Unsupported meta version");
        }
        throw th;
        throw th;
    }

    public static c[] k(ByteArrayInputStream byteArrayInputStream, int i2, c[] cVarArr) {
        int i3 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new c[0];
        }
        if (i2 == cVarArr.length) {
            String[] strArr = new String[i2];
            int[] iArr = new int[i2];
            for (int i4 = 0; i4 < i2; i4++) {
                iArr[i4] = (int) n(byteArrayInputStream, 2);
                strArr[i4] = new String(g(byteArrayInputStream, (int) n(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            }
            while (i3 < i2) {
                c cVar = cVarArr[i3];
                if (cVar.f4642b.equals(strArr[i3])) {
                    int i5 = iArr[i3];
                    cVar.f4645e = i5;
                    cVar.f4647h = h(byteArrayInputStream, i5);
                    i3++;
                } else {
                    throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
                }
            }
            return cVarArr;
        }
        throw new IllegalStateException("Mismatched number of dex files found in metadata");
    }

    public static c[] l(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i2, c[] cVarArr) {
        String str;
        if (byteArrayInputStream.available() == 0) {
            return new c[0];
        }
        if (i2 == cVarArr.length) {
            int i3 = 0;
            while (i3 < i2) {
                n(byteArrayInputStream, 2);
                String str2 = new String(g(byteArrayInputStream, (int) n(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
                long n = n(byteArrayInputStream, 4);
                int n2 = (int) n(byteArrayInputStream, 2);
                c cVar = null;
                if (cVarArr.length > 0) {
                    int indexOf = str2.indexOf("!");
                    if (indexOf < 0) {
                        indexOf = str2.indexOf(":");
                    }
                    if (indexOf > 0) {
                        str = str2.substring(indexOf + 1);
                    } else {
                        str = str2;
                    }
                    int i4 = 0;
                    while (true) {
                        if (i4 >= cVarArr.length) {
                            break;
                        } else if (cVarArr[i4].f4642b.equals(str)) {
                            cVar = cVarArr[i4];
                            break;
                        } else {
                            i4++;
                        }
                    }
                }
                if (cVar != null) {
                    cVar.f4644d = n;
                    int[] h2 = h(byteArrayInputStream, n2);
                    if (Arrays.equals(bArr, f4656h)) {
                        cVar.f4645e = n2;
                        cVar.f4647h = h2;
                    }
                    i3++;
                } else {
                    throw new IllegalStateException("Missing profile key: ".concat(str2));
                }
            }
            return cVarArr;
        }
        throw new IllegalStateException("Mismatched number of dex files found in metadata");
    }

    public static c[] m(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (Arrays.equals(bArr, f4654e)) {
            int n = (int) n(fileInputStream, 1);
            byte[] i2 = i(fileInputStream, (int) n(fileInputStream, 4), (int) n(fileInputStream, 4));
            if (fileInputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(i2);
                try {
                    c[] o2 = o(byteArrayInputStream, str, n);
                    byteArrayInputStream.close();
                    return o2;
                } catch (Throwable th) {
                    th.addSuppressed(th);
                }
            } else {
                throw new IllegalStateException("Content found after the end of file");
            }
        } else {
            throw new IllegalStateException("Unsupported version");
        }
        throw th;
    }

    public static long n(InputStream inputStream, int i2) {
        byte[] g2 = g(inputStream, i2);
        long j2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j2 += ((long) (g2[i3] & UnsignedBytes.MAX_VALUE)) << (i3 * 8);
        }
        return j2;
    }

    public static c[] o(ByteArrayInputStream byteArrayInputStream, String str, int i2) {
        TreeMap treeMap;
        int i3;
        ByteArrayInputStream byteArrayInputStream2 = byteArrayInputStream;
        int i4 = i2;
        if (byteArrayInputStream.available() == 0) {
            return new c[0];
        }
        c[] cVarArr = new c[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            int n = (int) n(byteArrayInputStream2, 2);
            long n2 = n(byteArrayInputStream2, 4);
            String str2 = str;
            cVarArr[i5] = new c(str2, new String(g(byteArrayInputStream2, (int) n(byteArrayInputStream2, 2)), StandardCharsets.UTF_8), n(byteArrayInputStream2, 4), n, (int) n2, (int) n(byteArrayInputStream2, 4), new int[n], new TreeMap());
        }
        int i6 = 0;
        while (i6 < i4) {
            c cVar = cVarArr[i6];
            int available = byteArrayInputStream.available() - cVar.f4646f;
            int i7 = 0;
            while (true) {
                int available2 = byteArrayInputStream.available();
                treeMap = cVar.f4648i;
                if (available2 <= available) {
                    break;
                }
                i7 += (int) n(byteArrayInputStream2, 2);
                treeMap.put(Integer.valueOf(i7), 1);
                for (int n3 = (int) n(byteArrayInputStream2, 2); n3 > 0; n3--) {
                    n(byteArrayInputStream2, 2);
                    int n4 = (int) n(byteArrayInputStream2, 1);
                    if (!(n4 == 6 || n4 == 7)) {
                        while (n4 > 0) {
                            n(byteArrayInputStream2, 1);
                            for (int n5 = (int) n(byteArrayInputStream2, 1); n5 > 0; n5--) {
                                n(byteArrayInputStream2, 2);
                            }
                            n4--;
                        }
                    }
                }
            }
            if (byteArrayInputStream.available() == available) {
                cVar.f4647h = h(byteArrayInputStream2, cVar.f4645e);
                int i8 = cVar.g;
                BitSet valueOf = BitSet.valueOf(g(byteArrayInputStream2, (((i8 * 2) + 7) & -8) / 8));
                for (int i9 = 0; i9 < i8; i9++) {
                    if (valueOf.get(e(2, i9, i8))) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    if (valueOf.get(e(4, i9, i8))) {
                        i3 |= 4;
                    }
                    if (i3 != 0) {
                        Integer num = (Integer) treeMap.get(Integer.valueOf(i9));
                        if (num == null) {
                            num = 0;
                        }
                        treeMap.put(Integer.valueOf(i9), Integer.valueOf(i3 | num.intValue()));
                    }
                }
                i6++;
            } else {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
        }
        return cVarArr;
    }

    public static boolean p(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, c[] cVarArr) {
        Throwable th;
        Throwable th2;
        Throwable th3;
        ArrayList arrayList;
        int length;
        ByteArrayOutputStream byteArrayOutputStream2;
        Throwable th4;
        ByteArrayOutputStream byteArrayOutputStream3;
        Throwable th5;
        ByteArrayOutputStream byteArrayOutputStream4 = byteArrayOutputStream;
        byte[] bArr2 = bArr;
        c[] cVarArr2 = cVarArr;
        byte[] bArr3 = f4653d;
        int i2 = 0;
        if (Arrays.equals(bArr2, bArr3)) {
            ArrayList arrayList2 = new ArrayList(3);
            ArrayList arrayList3 = new ArrayList(3);
            ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
            try {
                w(byteArrayOutputStream5, cVarArr2.length);
                int i3 = 2;
                int i4 = 2;
                for (c cVar : cVarArr2) {
                    v(byteArrayOutputStream5, cVar.f4643c, 4);
                    v(byteArrayOutputStream5, cVar.f4644d, 4);
                    v(byteArrayOutputStream5, (long) cVar.g, 4);
                    String d2 = d(bArr3, cVar.f4641a, cVar.f4642b);
                    Charset charset = StandardCharsets.UTF_8;
                    int length2 = d2.getBytes(charset).length;
                    w(byteArrayOutputStream5, length2);
                    i4 = i4 + 14 + length2;
                    byteArrayOutputStream5.write(d2.getBytes(charset));
                }
                byte[] byteArray = byteArrayOutputStream5.toByteArray();
                if (i4 == byteArray.length) {
                    l lVar = new l(1, byteArray, false);
                    byteArrayOutputStream5.close();
                    arrayList2.add(lVar);
                    ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                    int i5 = 0;
                    int i6 = 0;
                    while (i5 < cVarArr2.length) {
                        try {
                            c cVar2 = cVarArr2[i5];
                            w(byteArrayOutputStream6, i5);
                            w(byteArrayOutputStream6, cVar2.f4645e);
                            i6 = i6 + 4 + (cVar2.f4645e * 2);
                            int[] iArr = cVar2.f4647h;
                            int length3 = iArr.length;
                            int i7 = i2;
                            while (i2 < length3) {
                                int i8 = iArr[i2];
                                w(byteArrayOutputStream6, i8 - i7);
                                i2++;
                                i7 = i8;
                            }
                            i5++;
                            i2 = 0;
                        } catch (Throwable th6) {
                            th2.addSuppressed(th6);
                        }
                    }
                    byte[] byteArray2 = byteArrayOutputStream6.toByteArray();
                    if (i6 == byteArray2.length) {
                        l lVar2 = new l(3, byteArray2, true);
                        byteArrayOutputStream6.close();
                        arrayList2.add(lVar2);
                        ByteArrayOutputStream byteArrayOutputStream7 = new ByteArrayOutputStream();
                        int i9 = 0;
                        int i10 = 0;
                        while (i9 < cVarArr2.length) {
                            try {
                                c cVar3 = cVarArr2[i9];
                                int i11 = 0;
                                for (Map.Entry value : cVar3.f4648i.entrySet()) {
                                    i11 |= ((Integer) value.getValue()).intValue();
                                }
                                byteArrayOutputStream2 = new ByteArrayOutputStream();
                                s(byteArrayOutputStream2, i11, cVar3);
                                byte[] byteArray3 = byteArrayOutputStream2.toByteArray();
                                byteArrayOutputStream2.close();
                                byteArrayOutputStream3 = new ByteArrayOutputStream();
                                t(byteArrayOutputStream3, cVar3);
                                byte[] byteArray4 = byteArrayOutputStream3.toByteArray();
                                byteArrayOutputStream3.close();
                                w(byteArrayOutputStream7, i9);
                                int length4 = byteArray3.length + i3 + byteArray4.length;
                                int i12 = i10 + 6;
                                ArrayList arrayList4 = arrayList3;
                                v(byteArrayOutputStream7, (long) length4, 4);
                                w(byteArrayOutputStream7, i11);
                                byteArrayOutputStream7.write(byteArray3);
                                byteArrayOutputStream7.write(byteArray4);
                                i10 = i12 + length4;
                                i9++;
                                arrayList3 = arrayList4;
                                i3 = 2;
                            } catch (Throwable th7) {
                                th3.addSuppressed(th7);
                            }
                        }
                        ArrayList arrayList5 = arrayList3;
                        byte[] byteArray5 = byteArrayOutputStream7.toByteArray();
                        if (i10 == byteArray5.length) {
                            l lVar3 = new l(4, byteArray5, true);
                            byteArrayOutputStream7.close();
                            arrayList2.add(lVar3);
                            long j2 = (long) 4;
                            long size = j2 + j2 + 4 + ((long) (arrayList2.size() * 16));
                            int i13 = 4;
                            v(byteArrayOutputStream4, (long) arrayList2.size(), 4);
                            int i14 = 0;
                            while (i14 < arrayList2.size()) {
                                l lVar4 = (l) arrayList2.get(i14);
                                v(byteArrayOutputStream4, a.b(lVar4.f4670a), i13);
                                v(byteArrayOutputStream4, size, i13);
                                boolean z2 = lVar4.f4672c;
                                byte[] bArr4 = lVar4.f4671b;
                                if (z2) {
                                    byte[] a3 = a(bArr4);
                                    arrayList = arrayList5;
                                    arrayList.add(a3);
                                    v(byteArrayOutputStream4, (long) a3.length, 4);
                                    v(byteArrayOutputStream4, (long) bArr4.length, 4);
                                    length = a3.length;
                                } else {
                                    arrayList = arrayList5;
                                    arrayList.add(bArr4);
                                    v(byteArrayOutputStream4, (long) bArr4.length, 4);
                                    v(byteArrayOutputStream4, 0, 4);
                                    length = bArr4.length;
                                }
                                size += (long) length;
                                i14++;
                                arrayList5 = arrayList;
                                i13 = 4;
                            }
                            ArrayList arrayList6 = arrayList5;
                            for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                                byteArrayOutputStream4.write((byte[]) arrayList6.get(i15));
                            }
                            return true;
                        }
                        throw new IllegalStateException("Expected size " + i10 + ", does not match actual size " + byteArray5.length);
                    }
                    throw new IllegalStateException("Expected size " + i6 + ", does not match actual size " + byteArray2.length);
                }
                throw new IllegalStateException("Expected size " + i4 + ", does not match actual size " + byteArray.length);
            } catch (Throwable th8) {
                th.addSuppressed(th8);
            }
        } else {
            byte[] bArr5 = f4654e;
            if (Arrays.equals(bArr2, bArr5)) {
                byte[] b3 = b(cVarArr2, bArr5);
                v(byteArrayOutputStream4, (long) cVarArr2.length, 1);
                v(byteArrayOutputStream4, (long) b3.length, 4);
                byte[] a4 = a(b3);
                v(byteArrayOutputStream4, (long) a4.length, 4);
                byteArrayOutputStream4.write(a4);
                return true;
            }
            byte[] bArr6 = g;
            if (Arrays.equals(bArr2, bArr6)) {
                v(byteArrayOutputStream4, (long) cVarArr2.length, 1);
                for (c cVar4 : cVarArr2) {
                    String d3 = d(bArr6, cVar4.f4641a, cVar4.f4642b);
                    Charset charset2 = StandardCharsets.UTF_8;
                    w(byteArrayOutputStream4, d3.getBytes(charset2).length);
                    w(byteArrayOutputStream4, cVar4.f4647h.length);
                    v(byteArrayOutputStream4, (long) (cVar4.f4648i.size() * 4), 4);
                    v(byteArrayOutputStream4, cVar4.f4643c, 4);
                    byteArrayOutputStream4.write(d3.getBytes(charset2));
                    for (Integer intValue : cVar4.f4648i.keySet()) {
                        w(byteArrayOutputStream4, intValue.intValue());
                        w(byteArrayOutputStream4, 0);
                    }
                    for (int w2 : cVar4.f4647h) {
                        w(byteArrayOutputStream4, w2);
                    }
                }
                return true;
            }
            byte[] bArr7 = f4655f;
            if (Arrays.equals(bArr2, bArr7)) {
                byte[] b4 = b(cVarArr2, bArr7);
                v(byteArrayOutputStream4, (long) cVarArr2.length, 1);
                v(byteArrayOutputStream4, (long) b4.length, 4);
                byte[] a5 = a(b4);
                v(byteArrayOutputStream4, (long) a5.length, 4);
                byteArrayOutputStream4.write(a5);
                return true;
            }
            byte[] bArr8 = f4656h;
            if (!Arrays.equals(bArr2, bArr8)) {
                return false;
            }
            w(byteArrayOutputStream4, cVarArr2.length);
            for (c cVar5 : cVarArr2) {
                String d4 = d(bArr8, cVar5.f4641a, cVar5.f4642b);
                Charset charset3 = StandardCharsets.UTF_8;
                w(byteArrayOutputStream4, d4.getBytes(charset3).length);
                TreeMap treeMap = cVar5.f4648i;
                w(byteArrayOutputStream4, treeMap.size());
                w(byteArrayOutputStream4, cVar5.f4647h.length);
                v(byteArrayOutputStream4, cVar5.f4643c, 4);
                byteArrayOutputStream4.write(d4.getBytes(charset3));
                for (Integer intValue2 : treeMap.keySet()) {
                    w(byteArrayOutputStream4, intValue2.intValue());
                }
                for (int w3 : cVar5.f4647h) {
                    w(byteArrayOutputStream4, w3);
                }
            }
            return true;
        }
        throw th3;
        throw th2;
        throw th4;
        throw th5;
        throw th;
    }

    public static void q(ByteArrayOutputStream byteArrayOutputStream, c cVar) {
        t(byteArrayOutputStream, cVar);
        int[] iArr = cVar.f4647h;
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = iArr[i2];
            w(byteArrayOutputStream, i4 - i3);
            i2++;
            i3 = i4;
        }
        int i5 = cVar.g;
        byte[] bArr = new byte[((((i5 * 2) + 7) & -8) / 8)];
        for (Map.Entry entry : cVar.f4648i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                int e2 = e(2, intValue, i5);
                int i6 = e2 / 8;
                bArr[i6] = (byte) ((1 << (e2 % 8)) | bArr[i6]);
            }
            if ((intValue2 & 4) != 0) {
                int e3 = e(4, intValue, i5);
                int i7 = e3 / 8;
                bArr[i7] = (byte) ((1 << (e3 % 8)) | bArr[i7]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void r(ByteArrayOutputStream byteArrayOutputStream, c cVar, String str) {
        Charset charset = StandardCharsets.UTF_8;
        w(byteArrayOutputStream, str.getBytes(charset).length);
        w(byteArrayOutputStream, cVar.f4645e);
        v(byteArrayOutputStream, (long) cVar.f4646f, 4);
        v(byteArrayOutputStream, cVar.f4643c, 4);
        v(byteArrayOutputStream, (long) cVar.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void s(ByteArrayOutputStream byteArrayOutputStream, int i2, c cVar) {
        int bitCount = Integer.bitCount(i2 & -2);
        int i3 = cVar.g;
        byte[] bArr = new byte[((((bitCount * i3) + 7) & -8) / 8)];
        for (Map.Entry entry : cVar.f4648i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            int i4 = 0;
            for (int i5 = 1; i5 <= 4; i5 <<= 1) {
                if (!(i5 == 1 || (i5 & i2) == 0)) {
                    if ((i5 & intValue2) == i5) {
                        int i6 = (i4 * i3) + intValue;
                        int i7 = i6 / 8;
                        bArr[i7] = (byte) ((1 << (i6 % 8)) | bArr[i7]);
                    }
                    i4++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void t(ByteArrayOutputStream byteArrayOutputStream, c cVar) {
        int i2 = 0;
        for (Map.Entry entry : cVar.f4648i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                w(byteArrayOutputStream, intValue - i2);
                w(byteArrayOutputStream, 0);
                i2 = intValue;
            }
        }
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x01c9, code lost:
        if (r7 == null) goto L_0x01cc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:211:0x027e, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:213:0x0281, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:215:0x0284, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:228:0x029d, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:231:?, code lost:
        r6.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:238:0x02ac, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:241:?, code lost:
        r5.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:247:0x02b9, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:250:?, code lost:
        r4.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00d7, code lost:
        if (r0.canWrite() == false) goto L_0x00d9;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:197:0x0260, B:226:0x0299] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:199:0x0263, B:236:0x02a8] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:201:0x0266, B:245:0x02b5] */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x0180 A[SYNTHETIC, Splitter:B:107:0x0180] */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x01b5 A[Catch:{ all -> 0x01a2, all -> 0x01af, FileNotFoundException -> 0x01a0, IOException -> 0x019d, IllegalStateException -> 0x019b }] */
    /* JADX WARNING: Removed duplicated region for block: B:226:0x0299 A[SYNTHETIC, Splitter:B:226:0x0299] */
    /* JADX WARNING: Removed duplicated region for block: B:236:0x02a8 A[SYNTHETIC, Splitter:B:236:0x02a8] */
    /* JADX WARNING: Removed duplicated region for block: B:269:0x02dc  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0107 A[SYNTHETIC, Splitter:B:56:0x0107] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void u(android.content.Context r18, java.util.concurrent.Executor r19, e0.e r20, boolean r21) {
        /*
            r1 = r18
            r8 = r20
            android.content.Context r0 = r18.getApplicationContext()
            java.lang.String r2 = r0.getPackageName()
            android.content.pm.ApplicationInfo r3 = r0.getApplicationInfo()
            android.content.res.AssetManager r9 = r0.getAssets()
            java.io.File r0 = new java.io.File
            java.lang.String r3 = r3.sourceDir
            r0.<init>(r3)
            java.lang.String r6 = r0.getName()
            android.content.pm.PackageManager r0 = r18.getPackageManager()
            r11 = 0
            android.content.pm.PackageInfo r12 = r0.getPackageInfo(r2, r11)     // Catch:{ NameNotFoundException -> 0x02f5 }
            java.io.File r13 = r18.getFilesDir()
            java.lang.String r3 = "ProfileInstaller"
            r14 = 0
            r15 = 1
            if (r21 != 0) goto L_0x0089
            java.io.File r0 = new java.io.File
            java.lang.String r4 = "profileinstaller_profileWrittenFor_lastUpdateTime.dat"
            r0.<init>(r13, r4)
            boolean r4 = r0.exists()
            if (r4 != 0) goto L_0x0040
            goto L_0x0089
        L_0x0040:
            java.io.DataInputStream r4 = new java.io.DataInputStream     // Catch:{ IOException -> 0x0089 }
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch:{ IOException -> 0x0089 }
            r5.<init>(r0)     // Catch:{ IOException -> 0x0089 }
            r4.<init>(r5)     // Catch:{ IOException -> 0x0089 }
            long r16 = r4.readLong()     // Catch:{ all -> 0x007d }
            r4.close()     // Catch:{ IOException -> 0x0089 }
            long r4 = r12.lastUpdateTime
            int r0 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x0059
            r0 = r15
            goto L_0x005a
        L_0x0059:
            r0 = r11
        L_0x005a:
            if (r0 == 0) goto L_0x0060
            r4 = 2
            r8.k(r4, r14)
        L_0x0060:
            if (r0 != 0) goto L_0x0063
            goto L_0x0089
        L_0x0063:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Skipping profile installation for "
            r0.<init>(r2)
            java.lang.String r2 = r18.getPackageName()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            android.util.Log.d(r3, r0)
        L_0x0078:
            e0.k.c(r1, r11)
            goto L_0x02f4
        L_0x007d:
            r0 = move-exception
            r5 = r0
            r4.close()     // Catch:{ all -> 0x0083 }
            goto L_0x0088
        L_0x0083:
            r0 = move-exception
            r4 = r0
            r5.addSuppressed(r4)     // Catch:{ IOException -> 0x0089 }
        L_0x0088:
            throw r5     // Catch:{ IOException -> 0x0089 }
        L_0x0089:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "Installing profile for "
            r0.<init>(r4)
            java.lang.String r4 = r18.getPackageName()
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            android.util.Log.d(r3, r0)
            java.io.File r0 = new java.io.File
            java.io.File r3 = new java.io.File
            java.lang.String r4 = "/data/misc/profiles/cur/0"
            r3.<init>(r4, r2)
            java.lang.String r2 = "primary.prof"
            r0.<init>(r3, r2)
            e0.b r7 = new e0.b
            java.lang.String r5 = "dexopt/baseline.prof"
            r2 = r7
            r3 = r9
            r4 = r19
            r11 = r5
            r5 = r20
            r10 = r7
            r7 = r0
            r2.<init>(r3, r4, r5, r6, r7)
            byte[] r2 = r10.f4636c
            if (r2 != 0) goto L_0x00cc
            int r0 = android.os.Build.VERSION.SDK_INT
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2 = 3
            r10.b(r2, r0)
            goto L_0x02f1
        L_0x00cc:
            boolean r3 = r0.exists()
            r4 = 4
            if (r3 == 0) goto L_0x00de
            boolean r0 = r0.canWrite()
            if (r0 != 0) goto L_0x00e9
        L_0x00d9:
            r10.b(r4, r14)
            goto L_0x02f1
        L_0x00de:
            boolean r0 = r0.createNewFile()     // Catch:{ IOException -> 0x00d9 }
            if (r0 != 0) goto L_0x00e9
            r10.b(r4, r14)     // Catch:{ IOException -> 0x00d9 }
            goto L_0x02f1
        L_0x00e9:
            r10.f4639f = r15
            byte[] r3 = f4651b
            r5 = 6
            java.io.FileInputStream r0 = r10.a(r9, r11)     // Catch:{ FileNotFoundException -> 0x00fb, IOException -> 0x00f4 }
            r6 = r0
            goto L_0x0101
        L_0x00f4:
            r0 = move-exception
            r6 = r0
            r7 = 7
            r8.k(r7, r6)
            goto L_0x0100
        L_0x00fb:
            r0 = move-exception
            r6 = r0
            r8.k(r5, r6)
        L_0x0100:
            r6 = r14
        L_0x0101:
            java.lang.String r7 = "Invalid magic"
            r11 = 8
            if (r6 == 0) goto L_0x0160
            byte[] r0 = g(r6, r4)     // Catch:{ IOException -> 0x012e, IllegalStateException -> 0x012c }
            boolean r0 = java.util.Arrays.equals(r3, r0)     // Catch:{ IOException -> 0x012e, IllegalStateException -> 0x012c }
            if (r0 == 0) goto L_0x0130
            byte[] r0 = g(r6, r4)     // Catch:{ IOException -> 0x012e, IllegalStateException -> 0x012c }
            java.lang.String r5 = r10.f4638e     // Catch:{ IOException -> 0x012e, IllegalStateException -> 0x012c }
            e0.c[] r5 = m(r6, r0, r5)     // Catch:{ IOException -> 0x012e, IllegalStateException -> 0x012c }
            r6.close()     // Catch:{ IOException -> 0x011f }
            goto L_0x0152
        L_0x011f:
            r0 = move-exception
            r6 = r0
            r15 = 7
            r8.k(r15, r6)
            goto L_0x0152
        L_0x0126:
            r1 = r0
            goto L_0x0155
        L_0x0128:
            r15 = 7
            goto L_0x0147
        L_0x012a:
            r0 = move-exception
            goto L_0x0126
        L_0x012c:
            r0 = move-exception
            goto L_0x0136
        L_0x012e:
            r0 = move-exception
            goto L_0x0128
        L_0x0130:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ IOException -> 0x012e, IllegalStateException -> 0x012c }
            r0.<init>(r7)     // Catch:{ IOException -> 0x012e, IllegalStateException -> 0x012c }
            throw r0     // Catch:{ IOException -> 0x012e, IllegalStateException -> 0x012c }
        L_0x0136:
            r8.k(r11, r0)     // Catch:{ all -> 0x0144 }
            r6.close()     // Catch:{ IOException -> 0x013d }
            goto L_0x0151
        L_0x013d:
            r0 = move-exception
            r5 = r0
            r15 = 7
        L_0x0140:
            r8.k(r15, r5)
            goto L_0x0151
        L_0x0144:
            r0 = move-exception
            r15 = 7
            goto L_0x0126
        L_0x0147:
            r8.k(r15, r0)     // Catch:{ all -> 0x012a }
            r6.close()     // Catch:{ IOException -> 0x014e }
            goto L_0x0151
        L_0x014e:
            r0 = move-exception
            r5 = r0
            goto L_0x0140
        L_0x0151:
            r5 = r14
        L_0x0152:
            r10.g = r5
            goto L_0x0160
        L_0x0155:
            r6.close()     // Catch:{ IOException -> 0x0159 }
            goto L_0x015f
        L_0x0159:
            r0 = move-exception
            r2 = r0
            r3 = 7
            r8.k(r3, r2)
        L_0x015f:
            throw r1
        L_0x0160:
            e0.c[] r0 = r10.g
            if (r0 == 0) goto L_0x01cc
            int r5 = android.os.Build.VERSION.SDK_INT
            r6 = 24
            if (r5 >= r6) goto L_0x016c
            goto L_0x01cc
        L_0x016c:
            r15 = 31
            if (r5 < r15) goto L_0x0171
            goto L_0x0178
        L_0x0171:
            if (r5 == r6) goto L_0x0178
            r6 = 25
            if (r5 == r6) goto L_0x0178
            goto L_0x01cc
        L_0x0178:
            java.lang.String r5 = "dexopt/baseline.profm"
            java.io.FileInputStream r5 = r10.a(r9, r5)     // Catch:{ FileNotFoundException -> 0x01a0, IOException -> 0x019d, IllegalStateException -> 0x019b }
            if (r5 == 0) goto L_0x01b5
            byte[] r6 = f4652c     // Catch:{ all -> 0x01a2 }
            byte[] r9 = g(r5, r4)     // Catch:{ all -> 0x01a2 }
            boolean r6 = java.util.Arrays.equals(r6, r9)     // Catch:{ all -> 0x01a2 }
            if (r6 == 0) goto L_0x01a5
            byte[] r4 = g(r5, r4)     // Catch:{ all -> 0x01a2 }
            e0.c[] r0 = j(r5, r4, r2, r0)     // Catch:{ all -> 0x01a2 }
            r10.g = r0     // Catch:{ all -> 0x01a2 }
            r5.close()     // Catch:{ FileNotFoundException -> 0x01a0, IOException -> 0x019d, IllegalStateException -> 0x019b }
            r7 = r10
            goto L_0x01c9
        L_0x019b:
            r0 = move-exception
            goto L_0x01bb
        L_0x019d:
            r0 = move-exception
            r2 = 7
            goto L_0x01c1
        L_0x01a0:
            r0 = move-exception
            goto L_0x01c5
        L_0x01a2:
            r0 = move-exception
            r2 = r0
            goto L_0x01ab
        L_0x01a5:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x01a2 }
            r0.<init>(r7)     // Catch:{ all -> 0x01a2 }
            throw r0     // Catch:{ all -> 0x01a2 }
        L_0x01ab:
            r5.close()     // Catch:{ all -> 0x01af }
            goto L_0x01b4
        L_0x01af:
            r0 = move-exception
            r4 = r0
            r2.addSuppressed(r4)     // Catch:{ FileNotFoundException -> 0x01a0, IOException -> 0x019d, IllegalStateException -> 0x019b }
        L_0x01b4:
            throw r2     // Catch:{ FileNotFoundException -> 0x01a0, IOException -> 0x019d, IllegalStateException -> 0x019b }
        L_0x01b5:
            if (r5 == 0) goto L_0x01c8
            r5.close()     // Catch:{ FileNotFoundException -> 0x01a0, IOException -> 0x019d, IllegalStateException -> 0x019b }
            goto L_0x01c8
        L_0x01bb:
            r10.g = r14
            r8.k(r11, r0)
            goto L_0x01c8
        L_0x01c1:
            r8.k(r2, r0)
            goto L_0x01c8
        L_0x01c5:
            r2 = 9
            goto L_0x01c1
        L_0x01c8:
            r7 = r14
        L_0x01c9:
            if (r7 == 0) goto L_0x01cc
            goto L_0x01cd
        L_0x01cc:
            r7 = r10
        L_0x01cd:
            e0.e r2 = r7.f4635b
            e0.c[] r0 = r7.g
            java.lang.String r4 = "This device doesn't support aot. Did you call deviceSupportsAotProfile()?"
            if (r0 == 0) goto L_0x0225
            byte[] r5 = r7.f4636c
            if (r5 != 0) goto L_0x01da
            goto L_0x0225
        L_0x01da:
            boolean r6 = r7.f4639f
            if (r6 == 0) goto L_0x021f
            java.io.ByteArrayOutputStream r6 = new java.io.ByteArrayOutputStream     // Catch:{ IOException -> 0x01fb, IllegalStateException -> 0x01f9 }
            r6.<init>()     // Catch:{ IOException -> 0x01fb, IllegalStateException -> 0x01f9 }
            r6.write(r3)     // Catch:{ all -> 0x01fe }
            r6.write(r5)     // Catch:{ all -> 0x01fe }
            boolean r0 = p(r6, r5, r0)     // Catch:{ all -> 0x01fe }
            if (r0 != 0) goto L_0x0201
            r0 = 5
            r2.k(r0, r14)     // Catch:{ all -> 0x01fe }
            r7.g = r14     // Catch:{ all -> 0x01fe }
            r6.close()     // Catch:{ IOException -> 0x01fb, IllegalStateException -> 0x01f9 }
            goto L_0x0225
        L_0x01f9:
            r0 = move-exception
            goto L_0x0215
        L_0x01fb:
            r0 = move-exception
            r3 = 7
            goto L_0x0219
        L_0x01fe:
            r0 = move-exception
            r3 = r0
            goto L_0x020b
        L_0x0201:
            byte[] r0 = r6.toByteArray()     // Catch:{ all -> 0x01fe }
            r7.f4640h = r0     // Catch:{ all -> 0x01fe }
            r6.close()     // Catch:{ IOException -> 0x01fb, IllegalStateException -> 0x01f9 }
            goto L_0x021c
        L_0x020b:
            r6.close()     // Catch:{ all -> 0x020f }
            goto L_0x0214
        L_0x020f:
            r0 = move-exception
            r5 = r0
            r3.addSuppressed(r5)     // Catch:{ IOException -> 0x01fb, IllegalStateException -> 0x01f9 }
        L_0x0214:
            throw r3     // Catch:{ IOException -> 0x01fb, IllegalStateException -> 0x01f9 }
        L_0x0215:
            r2.k(r11, r0)
            goto L_0x021c
        L_0x0219:
            r2.k(r3, r0)
        L_0x021c:
            r7.g = r14
            goto L_0x0225
        L_0x021f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r4)
            throw r0
        L_0x0225:
            byte[] r0 = r7.f4640h
            if (r0 != 0) goto L_0x022d
            r0 = 0
            r8 = 1
            goto L_0x02da
        L_0x022d:
            boolean r2 = r7.f4639f
            if (r2 == 0) goto L_0x02eb
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch:{ FileNotFoundException -> 0x02cf, IOException -> 0x02cc }
            r2.<init>(r0)     // Catch:{ FileNotFoundException -> 0x02cf, IOException -> 0x02cc }
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch:{ all -> 0x02bf }
            java.io.File r0 = r7.f4637d     // Catch:{ all -> 0x02bf }
            r3.<init>(r0)     // Catch:{ all -> 0x02bf }
            java.nio.channels.FileChannel r4 = r3.getChannel()     // Catch:{ all -> 0x02b2 }
            java.nio.channels.FileLock r5 = r4.tryLock()     // Catch:{ all -> 0x02a3 }
            if (r5 == 0) goto L_0x028a
            boolean r0 = r5.isValid()     // Catch:{ all -> 0x028c }
            if (r0 == 0) goto L_0x028a
            r0 = 512(0x200, float:7.175E-43)
            byte[] r0 = new byte[r0]     // Catch:{ all -> 0x028c }
        L_0x0251:
            int r6 = r2.read(r0)     // Catch:{ all -> 0x028c }
            if (r6 <= 0) goto L_0x025c
            r8 = 0
            r3.write(r0, r8, r6)     // Catch:{ all -> 0x028c }
            goto L_0x0251
        L_0x025c:
            r8 = 1
            r7.b(r8, r14)     // Catch:{ all -> 0x0287 }
            r5.close()     // Catch:{ all -> 0x0284 }
            r4.close()     // Catch:{ all -> 0x0281 }
            r3.close()     // Catch:{ all -> 0x027e }
            r2.close()     // Catch:{ FileNotFoundException -> 0x027a, IOException -> 0x0276 }
            r7.f4640h = r14
            r7.g = r14
            r0 = r8
            goto L_0x02da
        L_0x0273:
            r0 = move-exception
            goto L_0x02e6
        L_0x0276:
            r0 = move-exception
        L_0x0277:
            r2 = 7
            goto L_0x02d2
        L_0x027a:
            r0 = move-exception
        L_0x027b:
            r2 = 6
            goto L_0x02d2
        L_0x027e:
            r0 = move-exception
        L_0x027f:
            r3 = r0
            goto L_0x02c2
        L_0x0281:
            r0 = move-exception
        L_0x0282:
            r4 = r0
            goto L_0x02b5
        L_0x0284:
            r0 = move-exception
        L_0x0285:
            r5 = r0
            goto L_0x02a6
        L_0x0287:
            r0 = move-exception
        L_0x0288:
            r6 = r0
            goto L_0x0297
        L_0x028a:
            r8 = 1
            goto L_0x028f
        L_0x028c:
            r0 = move-exception
            r8 = 1
            goto L_0x0288
        L_0x028f:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x0287 }
            java.lang.String r6 = "Unable to acquire a lock on the underlying file channel."
            r0.<init>(r6)     // Catch:{ all -> 0x0287 }
            throw r0     // Catch:{ all -> 0x0287 }
        L_0x0297:
            if (r5 == 0) goto L_0x02a2
            r5.close()     // Catch:{ all -> 0x029d }
            goto L_0x02a2
        L_0x029d:
            r0 = move-exception
            r5 = r0
            r6.addSuppressed(r5)     // Catch:{ all -> 0x0284 }
        L_0x02a2:
            throw r6     // Catch:{ all -> 0x0284 }
        L_0x02a3:
            r0 = move-exception
            r8 = 1
            goto L_0x0285
        L_0x02a6:
            if (r4 == 0) goto L_0x02b1
            r4.close()     // Catch:{ all -> 0x02ac }
            goto L_0x02b1
        L_0x02ac:
            r0 = move-exception
            r4 = r0
            r5.addSuppressed(r4)     // Catch:{ all -> 0x0281 }
        L_0x02b1:
            throw r5     // Catch:{ all -> 0x0281 }
        L_0x02b2:
            r0 = move-exception
            r8 = 1
            goto L_0x0282
        L_0x02b5:
            r3.close()     // Catch:{ all -> 0x02b9 }
            goto L_0x02be
        L_0x02b9:
            r0 = move-exception
            r3 = r0
            r4.addSuppressed(r3)     // Catch:{ all -> 0x027e }
        L_0x02be:
            throw r4     // Catch:{ all -> 0x027e }
        L_0x02bf:
            r0 = move-exception
            r8 = 1
            goto L_0x027f
        L_0x02c2:
            r2.close()     // Catch:{ all -> 0x02c6 }
            goto L_0x02cb
        L_0x02c6:
            r0 = move-exception
            r2 = r0
            r3.addSuppressed(r2)     // Catch:{ FileNotFoundException -> 0x027a, IOException -> 0x0276 }
        L_0x02cb:
            throw r3     // Catch:{ FileNotFoundException -> 0x027a, IOException -> 0x0276 }
        L_0x02cc:
            r0 = move-exception
            r8 = 1
            goto L_0x0277
        L_0x02cf:
            r0 = move-exception
            r8 = 1
            goto L_0x027b
        L_0x02d2:
            r7.b(r2, r0)     // Catch:{ all -> 0x0273 }
            r7.f4640h = r14
            r7.g = r14
            r0 = 0
        L_0x02da:
            if (r0 == 0) goto L_0x02df
            f(r12, r13)
        L_0x02df:
            if (r0 == 0) goto L_0x02f1
            if (r21 == 0) goto L_0x02f1
            r11 = r8
            goto L_0x0078
        L_0x02e6:
            r7.f4640h = r14
            r7.g = r14
            throw r0
        L_0x02eb:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r4)
            throw r0
        L_0x02f1:
            r11 = 0
            goto L_0x0078
        L_0x02f4:
            return
        L_0x02f5:
            r0 = move-exception
            r2 = r0
            r3 = 7
            r8.k(r3, r2)
            r2 = 0
            e0.k.c(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.f.u(android.content.Context, java.util.concurrent.Executor, e0.e, boolean):void");
    }

    public static void v(ByteArrayOutputStream byteArrayOutputStream, long j2, int i2) {
        byte[] bArr = new byte[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bArr[i3] = (byte) ((int) ((j2 >> (i3 * 8)) & 255));
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void w(ByteArrayOutputStream byteArrayOutputStream, int i2) {
        v(byteArrayOutputStream, (long) i2, 2);
    }
}
