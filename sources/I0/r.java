package I0;

import A.a;
import C0.m;
import H0.K;
import H0.L1;
import H0.R1;
import H0.W0;
import com.google.android.gms.drive.ExecutionOptions;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.net.Socket;
import java.util.regex.Pattern;
import s.f;

public final class r {

    /* renamed from: k  reason: collision with root package name */
    public static final a[] f1449k;

    /* renamed from: a  reason: collision with root package name */
    public final q f1450a;

    /* renamed from: b  reason: collision with root package name */
    public final p f1451b;

    /* renamed from: c  reason: collision with root package name */
    public final s f1452c;

    /* renamed from: d  reason: collision with root package name */
    public m f1453d = null;

    /* renamed from: e  reason: collision with root package name */
    public final n f1454e;

    /* renamed from: f  reason: collision with root package name */
    public m f1455f = null;
    public K g = null;

    /* renamed from: h  reason: collision with root package name */
    public final int f1456h = 300;

    /* renamed from: i  reason: collision with root package name */
    public int f1457i = 0;

    /* renamed from: j  reason: collision with root package name */
    public int f1458j = 0;

    static {
        a aVar = new a(1.0d, 1.0d);
        a aVar2 = new a(0.99d, 0.999979d);
        a aVar3 = new a(0.98d, 0.99994d);
        a aVar4 = new a(0.97d, 0.999881d);
        a aVar5 = new a(0.96d, 0.999811d);
        a aVar6 = new a(0.95d, 0.999724d);
        a aVar7 = new a(0.94d, 0.999622d);
        a aVar8 = new a(0.93d, 0.999497d);
        a aVar9 = new a(0.92d, 0.999354d);
        a aVar10 = new a(0.91d, 0.999192d);
        a aVar11 = new a(0.9d, 0.999d);
        a aVar12 = new a(0.89d, 0.998786d);
        a aVar13 = new a(0.88d, 0.998535d);
        a aVar14 = aVar11;
        a aVar15 = new a(0.87d, 0.998242d);
        a aVar16 = new a(0.86d, 0.997919d);
        a aVar17 = new a(0.85d, 0.997571d);
        a aVar18 = aVar15;
        a aVar19 = new a(0.84d, 0.997198d);
        a aVar20 = new a(0.83d, 0.996792d);
        a aVar21 = new a(0.82d, 0.996316d);
        a aVar22 = aVar19;
        a aVar23 = new a(0.81d, 0.995791d);
        a aVar24 = new a(0.8d, 0.995226d);
        a aVar25 = new a(0.79d, 0.994625d);
        a aVar26 = aVar23;
        a aVar27 = new a(0.78d, 0.993991d);
        a aVar28 = new a(0.77d, 0.993326d);
        a aVar29 = new a(0.76d, 0.992598d);
        a aVar30 = aVar27;
        a aVar31 = new a(0.75d, 0.99177d);
        a aVar32 = new a(0.74d, 0.990873d);
        a aVar33 = new a(0.73d, 0.989919d);
        a aVar34 = aVar31;
        a aVar35 = new a(0.72d, 0.988912d);
        a aVar36 = new a(0.71d, 0.987856d);
        a aVar37 = new a(0.7d, 0.986755d);
        a aVar38 = aVar35;
        a aVar39 = new a(0.69d, 0.98561d);
        a aVar40 = new a(0.68d, 0.984398d);
        a aVar41 = new a(0.67d, 0.982986d);
        a aVar42 = aVar39;
        a aVar43 = new a(0.66d, 0.981437d);
        a aVar44 = new a(0.65d, 0.979779d);
        a aVar45 = new a(0.64d, 0.978024d);
        a aVar46 = aVar43;
        a aVar47 = new a(0.63d, 0.976182d);
        a aVar48 = new a(0.62d, 0.974256d);
        a aVar49 = new a(0.61d, 0.972253d);
        a aVar50 = aVar47;
        a aVar51 = new a(0.6d, 0.970174d);
        a aVar52 = new a(0.59d, 0.968024d);
        a aVar53 = new a(0.58d, 0.965594d);
        a aVar54 = aVar51;
        a aVar55 = new a(0.57d, 0.962797d);
        a aVar56 = new a(0.56d, 0.959758d);
        a aVar57 = new a(0.55d, 0.956515d);
        a aVar58 = aVar55;
        a aVar59 = new a(0.54d, 0.953088d);
        a aVar60 = new a(0.53d, 0.949495d);
        a aVar61 = new a(0.52d, 0.945741d);
        a aVar62 = aVar59;
        a aVar63 = new a(0.51d, 0.941838d);
        a aVar64 = new a(0.5d, 0.93779d);
        a aVar65 = new a(0.49d, 0.933563d);
        a aVar66 = aVar63;
        a aVar67 = new a(0.48d, 0.928668d);
        a aVar68 = new a(0.47d, 0.923288d);
        a aVar69 = new a(0.46d, 0.917527d);
        a aVar70 = aVar67;
        a aVar71 = new a(0.45d, 0.911432d);
        a aVar72 = new a(0.44d, 0.905035d);
        a aVar73 = new a(0.43d, 0.898353d);
        a aVar74 = aVar71;
        a aVar75 = new a(0.42d, 0.891022d);
        a aVar76 = new a(0.41d, 0.88294d);
        a aVar77 = new a(0.4d, 0.874312d);
        a aVar78 = aVar75;
        a aVar79 = new a(0.39d, 0.865206d);
        a aVar80 = new a(0.38d, 0.855423d);
        a aVar81 = new a(0.37d, 0.844619d);
        a aVar82 = aVar79;
        a aVar83 = new a(0.36d, 0.833074d);
        a aVar84 = new a(0.35d, 0.820876d);
        a aVar85 = new a(0.34d, 0.808031d);
        a aVar86 = aVar83;
        a aVar87 = new a(0.33d, 0.793962d);
        a aVar88 = new a(0.32d, 0.778931d);
        a aVar89 = new a(0.31d, 0.763021d);
        a aVar90 = aVar87;
        a aVar91 = new a(0.3d, 0.745815d);
        a aVar92 = new a(0.29d, 0.727557d);
        a aVar93 = new a(0.28d, 0.708234d);
        a aVar94 = aVar91;
        a aVar95 = new a(0.27d, 0.687583d);
        a aVar96 = new a(0.26d, 0.665741d);
        a aVar97 = new a(0.25d, 0.642597d);
        a aVar98 = aVar95;
        a aVar99 = new a(0.24d, 0.618252d);
        a aVar100 = new a(0.23d, 0.592586d);
        a aVar101 = new a(0.22d, 0.565747d);
        a aVar102 = aVar99;
        a aVar103 = new a(0.21d, 0.537697d);
        a aVar104 = new a(0.2d, 0.508554d);
        a aVar105 = new a(0.19d, 0.47842d);
        a aVar106 = aVar103;
        a aVar107 = new a(0.18d, 0.447322d);
        a aVar108 = new a(0.17d, 0.415454d);
        a aVar109 = new a(0.16d, 0.382892d);
        a aVar110 = aVar107;
        a aVar111 = new a(0.15d, 0.349955d);
        a aVar112 = new a(0.14d, 0.316691d);
        a aVar113 = new a(0.13d, 0.283565d);
        a aVar114 = aVar111;
        a aVar115 = new a(0.12d, 0.250431d);
        a aVar116 = new a(0.11d, 0.218327d);
        a aVar117 = new a(0.1d, 0.186794d);
        a aVar118 = aVar115;
        a aVar119 = new a(0.09d, 0.156287d);
        a aVar120 = new a(0.08d, 0.128421d);
        a aVar121 = new a(0.07d, 0.102237d);
        a aVar122 = aVar119;
        a aVar123 = new a(0.06d, 0.077393d);
        a aVar124 = aVar123;
        f1449k = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar14, aVar12, aVar13, aVar18, aVar16, aVar17, aVar22, aVar20, aVar21, aVar26, aVar24, aVar25, aVar30, aVar28, aVar29, aVar34, aVar32, aVar33, aVar38, aVar36, aVar37, aVar42, aVar40, aVar41, aVar46, aVar44, aVar45, aVar50, aVar48, aVar49, aVar54, aVar52, aVar53, aVar58, aVar56, aVar57, aVar62, aVar60, aVar61, aVar66, aVar64, aVar65, aVar70, aVar68, aVar69, aVar74, aVar72, aVar73, aVar78, aVar76, aVar77, aVar82, aVar80, aVar81, aVar86, aVar84, aVar85, aVar90, aVar88, aVar89, aVar94, aVar92, aVar93, aVar98, aVar96, aVar97, aVar102, aVar100, aVar101, aVar106, aVar104, aVar105, aVar110, aVar108, aVar109, aVar114, aVar112, aVar113, aVar118, aVar116, aVar117, aVar122, aVar120, aVar121, aVar124, new a(0.05d, 0.054833d), new a(0.04d, 0.036361d), new a(0.03d, 0.020953d), new a(0.02d, 0.009645d), new a(0.01d, 0.002767d), new a(0.0d, 0.0d)};
    }

    /* JADX WARNING: type inference failed for: r7v2, types: [I0.p, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v1, types: [double[], java.io.Serializable] */
    public r(String str) {
        if (this.f1450a == null) {
            this.f1450a = new q();
        }
        l.f1305i = this;
        s sVar = new s(this.f1450a);
        this.f1452c = sVar;
        this.f1454e = new n(this.f1450a, sVar);
        q qVar = this.f1450a;
        ? obj = new Object();
        obj.f1426a = null;
        obj.f1427b = null;
        obj.f1428c = null;
        obj.f1429d = null;
        new BigDecimal("2251799813685248");
        new BigDecimal("2");
        int[] iArr = new int[2];
        iArr[1] = 24;
        iArr[0] = 9;
        Class cls = Double.TYPE;
        obj.f1430e = (double[][]) Array.newInstance(cls, iArr);
        int[] iArr2 = new int[2];
        iArr2[1] = 24;
        iArr2[0] = 9;
        obj.f1431f = (double[][]) Array.newInstance(cls, iArr2);
        obj.g = new j[]{o.f1380d, o.f1389i, o.f1374a, o.f1378c, o.f1376b, o.g, o.f1387h, o.f1382e, o.f1384f};
        obj.f1426a = sVar;
        obj.f1427b = this;
        obj.f1428c = qVar;
        if (qVar == null) {
            obj.f1428c = new q();
        }
        obj.f1429d = new n(qVar, sVar);
        this.f1451b = obj;
        q qVar2 = this.f1450a;
        qVar2.getClass();
        qVar2.f1434a = ".:./ephe:/users/ephe2/:/users/ephe/";
        qVar2.f1435b = false;
        qVar2.f1436c = false;
        if (str != null) {
            q qVar3 = this.f1450a;
            qVar3.getClass();
            g();
            c cVar = qVar3.f1440h;
            cVar.f1252a = 0.0d;
            cVar.f1253b = 0.0d;
            cVar.f1254c = 0.0d;
            cVar.f1255d = 0.0d;
            c cVar2 = qVar3.f1441i;
            cVar2.f1252a = 0.0d;
            cVar2.f1253b = 0.0d;
            cVar2.f1254c = 0.0d;
            cVar2.f1255d = 0.0d;
            qVar3.f1442j.a();
            qVar3.f1443k.a();
            qVar3.f1444l.a();
            for (int i2 = 0; i2 < 20; i2++) {
                qVar3.f1448q[i2] = 0;
            }
            l.f1306j = -25.8d;
            l.f1307k = false;
            qVar3.f1435b = false;
            qVar3.f1436c = false;
            qVar3.f1446o = 0;
            qVar3.f1447p = "";
            L1 l12 = qVar3.f1445m;
            l12.f506d = 0.0d;
            l12.f505c = 0.0d;
            l12.f504b = 0.0d;
            l12.f503a = 0.0d;
            l12.f507e = new double[6];
            W0 w02 = qVar3.n;
            w02.f638a = 0;
            w02.f640c = 0.0d;
            w02.f639b = 0.0d;
            qVar3.f1434a = (str.length() == 0 || str.length() > 242) ? ".:./ephe:/users/ephe2/:/users/ephe/" : str;
        }
    }

    public static double f(double[] dArr, double[] dArr2) {
        return (dArr[2] * dArr2[2]) + (dArr[1] * dArr2[1]) + (dArr[0] * dArr2[0]);
    }

    public static double n(double d2) {
        if (d2 <= 0.0d) {
            return 0.0d;
        }
        if (d2 >= 1.0d) {
            return 1.0d;
        }
        int i2 = 0;
        while (true) {
            a[] aVarArr = f1449k;
            a aVar = aVarArr[i2];
            double d3 = aVar.f1249a;
            if (d3 > d2) {
                i2++;
            } else {
                a aVar2 = aVarArr[i2 - 1];
                double d4 = aVar2.f1249a;
                double d5 = aVar2.f1250b;
                return a.e(aVar.f1250b, d5, (d2 - d4) / (d3 - d4), d5);
            }
        }
    }

    public static void o(h hVar, c cVar) {
        h hVar2 = hVar;
        c cVar2 = cVar;
        double[] dArr = hVar2.f1286b;
        double d2 = dArr[0];
        double d3 = cVar2.f1253b + dArr[1];
        double sin = Math.sin(d2);
        double cos = Math.cos(d2);
        double d4 = cVar2.f1254c;
        double d5 = cVar2.f1255d;
        double sin2 = Math.sin(d3);
        double cos2 = Math.cos(d3);
        double[][] dArr2 = hVar2.f1289e;
        double[] dArr3 = dArr2[0];
        dArr3[0] = cos;
        dArr3[1] = sin * cos2;
        dArr3[2] = sin * sin2;
        double[] dArr4 = dArr2[1];
        double d6 = -sin;
        dArr4[0] = d6 * d5;
        double d7 = cos * cos2;
        dArr4[1] = (sin2 * d4) + (d7 * d5);
        double d8 = cos * sin2;
        dArr4[2] = (d8 * d5) - (cos2 * d4);
        double[] dArr5 = dArr2[2];
        dArr5[0] = d6 * d4;
        dArr5[1] = (d7 * d4) - (sin2 * d5);
        dArr5[2] = (cos2 * d5) + (d8 * d4);
    }

    public static void q(double[] dArr) {
        for (int i2 = 0; i2 < dArr.length; i2++) {
            dArr[i2] = 0.0d;
        }
    }

    public static void x(double[] dArr) {
        for (int i2 = 0; i2 < 24; i2++) {
            dArr[i2] = 0.0d;
        }
    }

    public final d A(int i2, String str, String str2, StringBuffer stringBuffer) {
        int i3 = i2;
        String str3 = str;
        StringBuffer stringBuffer2 = stringBuffer;
        String[] strArr = new String[20];
        this.f1452c.getClass();
        int s2 = s.s(str2, ";:", strArr);
        int i4 = 0;
        while (true) {
            String str4 = "";
            if (i4 < s2) {
                String str5 = strArr[i4];
                if (!str5.equals(".")) {
                    String str6 = q.f1432r;
                    if (str5.endsWith(str6) || str5.equals(str4)) {
                        str4 = str5;
                    } else {
                        str4 = com.google.common.math.a.g(str5, str6);
                    }
                }
                if (str.length() + str4.length() < 256) {
                    str4 = str4.concat(str3);
                } else if (stringBuffer2 != null) {
                    stringBuffer2.setLength(0);
                    stringBuffer2.append("error: file path and name must be shorter than 256.");
                    throw new t(stringBuffer2);
                }
                try {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(str4, "r");
                    if (i3 >= 0) {
                        this.f1450a.f1437d[i3].getClass();
                    }
                    return new d(randomAccessFile, (Socket) null, (InputStream) null, (BufferedOutputStream) null, str4, -1, this.f1456h);
                } catch (IOException unused) {
                    d H2 = H(i3, str4 + "/" + str3);
                    if (H2 != null) {
                        return H2;
                    }
                } catch (SecurityException unused2) {
                    d H3 = H(i3, str4 + "/" + str3);
                    if (H3 != null) {
                        return H3;
                    }
                }
            } else {
                String s3 = a.s("SwissEph file '", str3, "' not found in the paths of: ");
                for (int i5 = 0; i5 < 20; i5++) {
                    String str7 = strArr[i5];
                    if (str7 != null && !str4.equals(str7)) {
                        s3 = com.google.common.math.a.j(f.c(s3, "'"), strArr[i5], "', ");
                    }
                }
                if (stringBuffer2 != null) {
                    stringBuffer2.setLength(0);
                    stringBuffer2.append(s3);
                }
                throw new t(stringBuffer2);
            }
            i4++;
        }
    }

    public final void B() {
        q qVar;
        int i2 = 0;
        while (true) {
            qVar = this.f1450a;
            if (i2 >= 18) {
                break;
            }
            qVar.f1438e[i2].f1294e = -1;
            i2++;
        }
        for (int i3 = 0; i3 < 6; i3++) {
            qVar.f1439f[i3].f1294e = -1;
        }
        for (int i4 = 0; i4 < 23; i4++) {
            k kVar = qVar.g[i4];
            kVar.f1302b = 0.0d;
            kVar.f1303c = -1;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x00f5 A[LOOP:0: B:17:0x00f3->B:18:0x00f5, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0104  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0143  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0156  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0165  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0168  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int C(double r28, int r30, boolean r31, double[] r32, java.lang.StringBuffer r33) {
        /*
            r27 = this;
            r6 = r27
            r14 = r28
            r4 = r30
            r5 = r32
            r0 = r33
            r1 = 2
            double[] r2 = new double[r1]
            I0.q r3 = r6.f1450a
            boolean r7 = r3.f1435b
            r13 = 0
            if (r7 != 0) goto L_0x0020
            if (r0 == 0) goto L_0x001e
            r0.setLength(r13)
            java.lang.String r1 = "geographic position has not been set"
            r0.append(r1)
        L_0x001e:
            r0 = -1
            return r0
        L_0x0020:
            double r7 = I0.l.b(r28)
            double r17 = r14 - r7
            I0.c r0 = r3.f1440h
            double r7 = r0.f1252a
            int r7 = (r7 > r14 ? 1 : (r7 == r14 ? 0 : -1))
            I0.s r8 = r6.f1452c
            r9 = 1
            if (r7 != 0) goto L_0x0046
            I0.h r7 = r3.f1442j
            double r10 = r7.f1285a
            int r10 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            if (r10 != 0) goto L_0x0046
            double r10 = r0.f1253b
            double[] r0 = r7.f1286b
            r19 = r0[r9]
            r2[r9] = r19
            r19 = r0[r13]
            r2[r13] = r19
            goto L_0x0051
        L_0x0046:
            double r10 = r8.u(r14, r4)
            r0 = r4 & 64
            if (r0 != 0) goto L_0x0051
            r8.y(r14, r4, r2)
        L_0x0051:
            r0 = r4 & 64
            r23 = 0
            if (r0 == 0) goto L_0x005c
            r19 = r10
            r21 = r23
            goto L_0x0066
        L_0x005c:
            r19 = r2[r9]
            double r10 = r10 + r19
            r19 = r2[r13]
            r21 = r19
            r19 = r10
        L_0x0066:
            I0.s r2 = r6.f1452c
            r16 = r2
            double r10 = r16.l(r17, r19, r21)
            r16 = 4624633867356078080(0x402e000000000000, double:15.0)
            double r10 = r10 * r16
            H0.L1 r2 = r3.f1445m
            double r1 = r2.f504b
            r16 = 4580687790476533050(0x3f91df46a2529d3a, double:0.0174532925199433)
            double r1 = r1 * r16
            double r1 = java.lang.Math.cos(r1)
            H0.L1 r12 = r3.f1445m
            r18 = r8
            double r7 = r12.f504b
            double r7 = r7 * r16
            double r7 = java.lang.Math.sin(r7)
            double r19 = r1 * r1
            r21 = 4607122121023378105(0x3fefc928d47152b9, double:0.9933056020041341)
            double r25 = r21 * r7
            double r25 = r25 * r7
            double r25 = r25 + r19
            double r19 = java.lang.Math.sqrt(r25)
            r25 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r25 = r25 / r19
            double r21 = r21 * r25
            H0.L1 r12 = r3.f1445m
            double r13 = r12.f503a
            double r13 = r13 + r10
            double r13 = r13 * r16
            double r12 = java.lang.Math.cos(r13)
            H0.L1 r14 = r3.f1445m
            double r14 = r14.f503a
            double r14 = r14 + r10
            double r14 = r14 * r16
            double r10 = java.lang.Math.sin(r14)
            H0.L1 r14 = r3.f1445m
            double r14 = r14.f505c
            r16 = 4708606483001402982(0x415854a626666666, double:6378136.6)
            double r25 = r25 * r16
            double r25 = r25 + r14
            double r25 = r25 * r1
            double r12 = r12 * r25
            r1 = 0
            r5[r1] = r12
            double r25 = r25 * r10
            r5[r9] = r25
            double r21 = r21 * r16
            double r21 = r21 + r14
            double r21 = r21 * r7
            r2 = 2
            r5[r2] = r21
            r18.getClass()
            I0.s.m(r5, r1, r5, r1)
            r2 = 3
            r7 = 4618779624111790811(0x40193398c6fedadb, double:6.300387486748799)
            r5[r2] = r7
            r14 = 5
            r5[r14] = r23
            r2 = 4
            r5[r2] = r23
            I0.s.B(r5, r5, r1)
            r1 = 0
        L_0x00f3:
            if (r1 > r14) goto L_0x0102
            r7 = r5[r1]
            r10 = 4774214028411142144(0x42416a5d2d220000, double:1.4959787066E11)
            double r7 = r7 / r10
            r5[r1] = r7
            int r1 = r1 + 1
            goto L_0x00f3
        L_0x0102:
            if (r0 != 0) goto L_0x0143
            I0.h r0 = r3.f1442j
            double r1 = r0.f1287c
            double r1 = -r1
            double r7 = r0.f1288d
            I0.s r0 = r6.f1452c
            r0.getClass()
            r17 = 0
            r19 = 0
            r16 = r32
            r18 = r32
            r20 = r1
            r22 = r7
            I0.s.q(r16, r17, r18, r19, r20, r22)
            r0 = r4 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x013e
            I0.h r0 = r3.f1442j
            double r1 = r0.f1287c
            double r1 = -r1
            double r7 = r0.f1288d
            I0.s r0 = r6.f1452c
            r0.getClass()
            r17 = 3
            r19 = 3
            r16 = r32
            r18 = r32
            r20 = r1
            r22 = r7
            I0.s.q(r16, r17, r18, r19, r20, r22)
        L_0x013e:
            r0 = 0
            r6.D(r5, r0, r4, r9)
            goto L_0x0144
        L_0x0143:
            r0 = 0
        L_0x0144:
            I0.s r7 = r6.f1452c
            r9 = 0
            r13 = 1
            r8 = r32
            r10 = r28
            r12 = r30
            r15 = r0
            r7.C(r8, r9, r10, r12, r13)
            r0 = r4 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x0165
            r7 = 1
            r0 = r27
            r1 = r32
            r8 = r3
            r2 = r28
            r4 = r30
            r5 = r7
            r0.E(r1, r2, r4, r5)
            goto L_0x0166
        L_0x0165:
            r8 = r3
        L_0x0166:
            if (r31 == 0) goto L_0x017c
            r13 = r15
        L_0x0169:
            H0.L1 r0 = r8.f1445m
            if (r13 > r14) goto L_0x0178
            java.io.Serializable r0 = r0.f507e
            double[] r0 = (double[]) r0
            r1 = r32[r13]
            r0[r13] = r1
            int r13 = r13 + 1
            goto L_0x0169
        L_0x0178:
            r1 = r28
            r0.f506d = r1
        L_0x017c:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.r.C(double, int, boolean, double[], java.lang.StringBuffer):int");
    }

    public final void D(double[] dArr, int i2, int i3, boolean z2) {
        q qVar;
        double[] dArr2 = new double[6];
        double[] dArr3 = new double[6];
        int i4 = 0;
        while (true) {
            qVar = this.f1450a;
            if (i4 > 2) {
                break;
            }
            if (z2) {
                double d2 = dArr[i2];
                double[] dArr4 = qVar.f1442j.f1289e[i4];
                dArr2[i4] = (dArr[i2 + 2] * dArr4[2]) + (dArr[i2 + 1] * dArr4[1]) + (d2 * dArr4[0]);
            } else {
                double d3 = dArr[i2];
                double[][] dArr5 = qVar.f1442j.f1289e;
                dArr2[i4] = (dArr[i2 + 2] * dArr5[2][i4]) + (dArr[i2 + 1] * dArr5[1][i4]) + (d3 * dArr5[0][i4]);
            }
            i4++;
        }
        if ((i3 & 256) != 0) {
            for (int i5 = 0; i5 <= 2; i5++) {
                int i6 = i5 + 3;
                int i7 = i2 + 3;
                if (z2) {
                    double d4 = dArr[i7];
                    double[] dArr6 = qVar.f1442j.f1289e[i5];
                    dArr2[i6] = (dArr[i2 + 5] * dArr6[2]) + (dArr[i2 + 4] * dArr6[1]) + (d4 * dArr6[0]);
                } else {
                    double d5 = dArr[i7];
                    double[][] dArr7 = qVar.f1442j.f1289e;
                    dArr2[i6] = (dArr[i2 + 5] * dArr7[2][i5]) + (dArr[i2 + 4] * dArr7[1][i5]) + (d5 * dArr7[0][i5]);
                }
            }
            for (int i8 = 0; i8 <= 2; i8++) {
                if (z2) {
                    double d6 = dArr[i2];
                    double[] dArr8 = qVar.f1444l.f1289e[i8];
                    dArr3[i8] = (dArr[i2 + 2] * dArr8[2]) + (dArr[i2 + 1] * dArr8[1]) + (d6 * dArr8[0]);
                } else {
                    double d7 = dArr[i2];
                    double[][] dArr9 = qVar.f1444l.f1289e;
                    dArr3[i8] = (dArr[i2 + 2] * dArr9[2][i8]) + (dArr[i2 + 1] * dArr9[1][i8]) + (d7 * dArr9[0][i8]);
                }
                int i9 = i8 + 3;
                dArr[i9 + i2] = ((dArr2[i8] - dArr3[i8]) / 1.0E-4d) + dArr2[i9];
            }
        }
        for (int i10 = 0; i10 <= 2; i10++) {
            dArr[i10 + i2] = dArr2[i10];
        }
    }

    public final void E(double[] dArr, double d2, int i2, int i3) {
        int i4;
        double d3;
        c cVar;
        double[] dArr2 = dArr;
        double d4 = d2;
        double[] dArr3 = new double[1];
        double[] dArr4 = new double[1];
        double d5 = (d4 - 2451545.0d) / 36525.0d;
        q qVar = this.f1450a;
        int i5 = qVar.f1448q[0];
        if (i5 == 0) {
            i4 = 8;
        } else {
            i4 = i5;
        }
        if (i3 == -1) {
            cVar = qVar.f1440h;
            d3 = 1.0d;
        } else {
            cVar = qVar.f1441i;
            d3 = -1.0d;
        }
        double d6 = d5;
        int i6 = i4;
        this.f1452c.C(dArr, 3, d2, i2, i3);
        c cVar2 = cVar;
        double d7 = cVar2.f1254c;
        double d8 = cVar2.f1255d;
        this.f1452c.getClass();
        double d9 = d8;
        double[] dArr5 = dArr;
        double[] dArr6 = dArr4;
        s.q(dArr, 0, dArr5, 0, d7, d9);
        double d10 = cVar2.f1254c;
        double d11 = cVar2.f1255d;
        this.f1452c.getClass();
        s.q(dArr, 3, dArr5, 3, d10, d11);
        this.f1452c.getClass();
        s.n(dArr2, 0, dArr2, 0);
        if (i6 == 8) {
            s.w(dArr3, d4, (double[]) null);
            double[] dArr7 = dArr6;
            s.w(dArr7, d4 + 1.0d, (double[]) null);
            dArr2[3] = a.e(dArr7[0], dArr3[0], d3, dArr2[3]);
        } else {
            dArr2[3] = (((((0.0222226d * d6) + 50.290966d) / 3600.0d) / 365.25d) * 0.0174532925199433d * d3) + dArr2[3];
        }
        s.B(dArr2, dArr2, 0);
        double d12 = -cVar2.f1254c;
        double d13 = cVar2.f1255d;
        this.f1452c.getClass();
        double[] dArr8 = dArr;
        s.q(dArr, 0, dArr8, 0, d12, d13);
        double d14 = -cVar2.f1254c;
        double d15 = cVar2.f1255d;
        this.f1452c.getClass();
        s.q(dArr, 3, dArr8, 3, d14, d15);
    }

    public final void F(int i2, double[] dArr, double[] dArr2, double[] dArr3) {
        int i3 = i2;
        double[] dArr4 = new double[6];
        q qVar = this.f1450a;
        W0 w02 = qVar.n;
        for (int i4 = 0; i4 <= 5; i4++) {
            dArr4[i4] = dArr[i4];
        }
        double d2 = w02.f640c;
        if (d2 != 2451545.0d) {
            this.f1452c.C(dArr4, 0, d2, 0, -1);
            this.f1452c.C(dArr4, 3, w02.f640c, 0, -1);
        }
        for (int i5 = 0; i5 <= 5; i5++) {
            dArr3[i5 + 18] = dArr4[i5];
        }
        double u2 = this.f1452c.u(qVar.n.f640c, i3);
        double sin = Math.sin(u2);
        double cos = Math.cos(u2);
        this.f1452c.getClass();
        s.q(dArr4, 0, dArr4, 0, sin, cos);
        if ((i3 & 256) != 0) {
            this.f1452c.getClass();
            s.q(dArr4, 3, dArr4, 3, sin, cos);
        }
        s.n(dArr4, 0, dArr4, 0);
        dArr4[0] = dArr4[0] - (w02.f639b * 0.0174532925199433d);
        s.B(dArr4, dArr2, 6);
    }

    public final void G(double[] dArr, double[] dArr2, int i2) {
        double[] dArr3 = new double[6];
        double[] dArr4 = new double[6];
        q qVar = this.f1450a;
        W0 w02 = qVar.n;
        c cVar = qVar.f1441i;
        for (int i3 = 0; i3 <= 5; i3++) {
            dArr3[i3] = dArr[i3];
        }
        double d2 = cVar.f1254c;
        double d3 = cVar.f1255d;
        this.f1452c.getClass();
        s.q(dArr3, 0, dArr3, 0, d2, d3);
        if ((i2 & 256) != 0) {
            double d4 = cVar.f1254c;
            double d5 = cVar.f1255d;
            this.f1452c.getClass();
            s.q(dArr3, 3, dArr3, 3, d4, d5);
        }
        this.f1452c.getClass();
        s.n(dArr3, 0, dArr3, 0);
        dArr3[0] = dArr3[0] - 1.877670046803984d;
        s.B(dArr3, dArr3, 0);
        s.o(dArr3, 0.027553530354527005d, dArr3);
        this.f1452c.getClass();
        s.p(dArr3, 3, dArr3, 3, 0.027553530354527005d);
        s.n(dArr3, 0, dArr3, 0);
        dArr4[0] = 1.0d;
        dArr4[2] = 0.0d;
        dArr4[1] = 0.0d;
        double d6 = w02.f640c;
        if (d6 != 2451545.0d) {
            this.f1452c.C(dArr4, 0, d6, 0, 1);
        }
        double d7 = cVar.f1254c;
        double d8 = cVar.f1255d;
        this.f1452c.getClass();
        s.q(dArr4, 0, dArr4, 0, d7, d8);
        s.m(dArr4, 0, dArr4, 0);
        dArr4[0] = dArr4[0] - 1.877670046803984d;
        s.A(dArr4, 0, dArr4, 0);
        s.o(dArr4, 0.027553530354527005d, dArr4);
        s.m(dArr4, 0, dArr4, 0);
        double d9 = dArr3[0] - dArr4[0];
        dArr3[0] = d9;
        double d10 = d9 * 57.2957795130823d;
        dArr3[0] = d10;
        double d11 = d10 - w02.f639b;
        dArr3[0] = d11;
        dArr3[0] = s.g(d11) * 0.0174532925199433d;
        s.B(dArr3, dArr2, 6);
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:37|38|39) */
    /* JADX WARNING: Code restructure failed: missing block: B:38:?, code lost:
        r10.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0103, code lost:
        return null;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x0100 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final I0.d H(int r13, java.lang.String r14) {
        /*
            r12 = this;
            java.lang.String r0 = " HTTP/1.1\r\nUser-Agent: swisseph-java-2.01.00_01\r\nHost: "
            java.lang.String r1 = "HEAD "
            java.lang.String r2 = "http://"
            boolean r2 = r14.startsWith(r2)
            r9 = 0
            if (r2 != 0) goto L_0x000e
            return r9
        L_0x000e:
            java.net.URL r2 = new java.net.URL     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x00ff }
            r2.<init>(r14)     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x00ff }
            java.net.Socket r10 = new java.net.Socket     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x00ff }
            java.lang.String r3 = r2.getHost()     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x00ff }
            int r4 = r2.getPort()     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x00ff }
            r6 = 80
            if (r4 >= 0) goto L_0x0023
            r4 = r6
            goto L_0x0027
        L_0x0023:
            int r4 = r2.getPort()     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x00ff }
        L_0x0027:
            r10.<init>(r3, r4)     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x00ff }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            r3.<init>(r1)     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            r3.append(r14)     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            r3.append(r0)     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            java.lang.String r0 = r2.getHost()     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            r3.append(r0)     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            java.lang.String r0 = ":"
            r3.append(r0)     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            int r0 = r2.getPort()     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            if (r0 >= 0) goto L_0x0048
            goto L_0x004c
        L_0x0048:
            int r6 = r2.getPort()     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
        L_0x004c:
            r3.append(r6)     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            java.lang.String r0 = "\r\n\r\n"
            r3.append(r0)     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            java.lang.String r0 = r3.toString()     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            r1 = 5000(0x1388, float:7.006E-42)
            r10.setSoTimeout(r1)     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            java.io.InputStream r3 = r10.getInputStream()     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            java.io.BufferedOutputStream r4 = new java.io.BufferedOutputStream     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            java.io.OutputStream r1 = r10.getOutputStream()     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            r4.<init>(r1)     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            r1 = 0
            r2 = r1
        L_0x006c:
            int r6 = r0.length()     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            if (r2 >= r6) goto L_0x007d
            char r6 = r0.charAt(r2)     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            byte r6 = (byte) r6     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            r4.write(r6)     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            int r2 = r2 + 1
            goto L_0x006c
        L_0x007d:
            r4.flush()     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            r0.<init>()     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            java.lang.String r2 = ""
            r0.append(r2)     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            int r2 = r3.read()     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            char r2 = (char) r2     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            r0.append(r2)     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            java.lang.String r0 = r0.toString()     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
        L_0x0096:
            int r2 = r3.available()     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            if (r2 <= 0) goto L_0x00b1
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            r2.<init>()     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            r2.append(r0)     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            int r0 = r3.read()     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            char r0 = (char) r0     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            r2.append(r0)     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            java.lang.String r0 = r2.toString()     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            goto L_0x0096
        L_0x00b1:
            java.lang.String r2 = "Content-Length:"
            int r2 = r0.indexOf(r2)     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            if (r2 >= 0) goto L_0x00bd
            r10.close()     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            return r9
        L_0x00bd:
            java.lang.String r6 = "Accept-Ranges: none"
            int r6 = r0.indexOf(r6)     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            if (r6 < 0) goto L_0x00d0
            java.io.PrintStream r0 = java.lang.System.err     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            java.lang.String r1 = "Server does not accept HTTP range requests. Aborting!"
            r0.println(r1)     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            r10.close()     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            return r9
        L_0x00d0:
            int r2 = r2 + 15
            java.lang.String r0 = r0.substring(r2)     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            java.lang.String r2 = "\n"
            int r2 = r0.indexOf(r2)     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            java.lang.String r0 = r0.substring(r1, r2)     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            java.lang.String r0 = r0.trim()     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            long r6 = java.lang.Long.parseLong(r0)     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            if (r13 < 0) goto L_0x00f3
            I0.q r0 = r12.f1450a     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            H0.R1[] r0 = r0.f1437d     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            r0 = r0[r13]     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            r0.getClass()     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
        L_0x00f3:
            I0.d r11 = new I0.d     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            int r8 = r12.f1456h     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            r1 = 0
            r0 = r11
            r2 = r10
            r5 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r8)     // Catch:{ IOException | NumberFormatException | SecurityException | MalformedURLException -> 0x0100 }
            return r11
        L_0x00ff:
            r10 = r9
        L_0x0100:
            r10.close()     // Catch:{ IOException | NullPointerException -> 0x0103 }
        L_0x0103:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.r.H(int, java.lang.String):I0.d");
    }

    /* JADX WARNING: Removed duplicated region for block: B:131:0x01e6  */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x01e8  */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x01ee  */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x01f2  */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x01f4  */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x01f9 A[LOOP:3: B:140:0x01f7->B:141:0x01f9, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x0205 A[LOOP:4: B:143:0x0203->B:144:0x0205, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x020e  */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x021e  */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x0253 A[LOOP:9: B:166:0x0251->B:167:0x0253, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x025e  */
    /* JADX WARNING: Removed duplicated region for block: B:189:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int a(double r28, int r30, int r31, double[] r32, java.lang.StringBuffer r33) {
        /*
            r27 = this;
            r8 = r27
            r9 = r28
            r0 = r30
            r1 = r31
            r11 = 6
            double[] r12 = new double[r11]
            r2 = 24
            double[] r13 = new double[r2]
            double[] r14 = new double[r2]
            r3 = 11
            r15 = 2
            r7 = 5
            r5 = 4
            r4 = 3
            r6 = 1
            r2 = -1
            if (r0 == 0) goto L_0x0051
            if (r0 == r6) goto L_0x0051
            if (r0 == r15) goto L_0x0051
            if (r0 == r4) goto L_0x0051
            if (r0 == r5) goto L_0x0051
            if (r0 == r7) goto L_0x0051
            if (r0 == r11) goto L_0x0051
            r4 = 10
            if (r0 == r4) goto L_0x0051
            if (r0 == r3) goto L_0x0051
            r4 = 7
            if (r0 == r4) goto L_0x0051
            r4 = 8
            if (r0 == r4) goto L_0x0051
            r4 = 9
            if (r0 == r4) goto L_0x0051
            r4 = 15
            if (r0 == r4) goto L_0x0051
            r4 = 12
            if (r0 == r4) goto L_0x0051
            if (r0 != r2) goto L_0x0043
            goto L_0x0051
        L_0x0043:
            I0.t r1 = new I0.t
            java.lang.String r2 = "Invalid object for swe_calc() in -DASTROLOGY mode: "
            java.lang.String r3 = ".\n"
            java.lang.String r0 = A.a.p(r2, r0, r3)
            r1.<init>(r0)
            throw r1
        L_0x0051:
            r4 = 144340(0x233d4, float:2.02263E-40)
            if (r0 != r4) goto L_0x0058
            r0 = 9
        L_0x0058:
            r16 = r1 & 7
            r4 = r1 & 4
            r17 = 0
            if (r4 == 0) goto L_0x0063
            r4 = r17
            goto L_0x0065
        L_0x0063:
            r4 = r16
        L_0x0065:
            int r5 = r8.f1457i
            if (r5 == r4) goto L_0x0070
            if (r0 == r2) goto L_0x0070
            r27.g()
            r8.f1457i = r4
        L_0x0070:
            r4 = r1 & 128(0x80, float:1.794E-43)
            if (r4 == 0) goto L_0x007a
            r4 = r1 & 256(0x100, float:3.59E-43)
            if (r4 == 0) goto L_0x007a
            r1 = r1 & -129(0xffffffffffffff7f, float:NaN)
        L_0x007a:
            r4 = r1 & 4096(0x1000, float:5.74E-42)
            if (r4 == 0) goto L_0x0084
            r4 = r1 & 8192(0x2000, float:1.14794E-41)
            if (r4 == 0) goto L_0x0084
            r1 = r1 & -8193(0xffffffffffffdfff, float:NaN)
        L_0x0084:
            r5 = r1
            I0.q r1 = r8.f1450a
            r4 = 23
            if (r0 >= r4) goto L_0x0093
            if (r0 < 0) goto L_0x0093
            I0.k[] r1 = r1.g
            r1 = r1[r0]
        L_0x0091:
            r4 = r1
            goto L_0x0098
        L_0x0093:
            I0.k[] r1 = r1.g
            r1 = r1[r4]
            goto L_0x0091
        L_0x0098:
            double r7 = r4.f1302b     // Catch:{ t -> 0x00bc }
            int r1 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            double[] r8 = r4.f1304d
            r20 = 0
            if (r1 != 0) goto L_0x00c1
            int r1 = (r9 > r20 ? 1 : (r9 == r20 ? 0 : -1))
            if (r1 == 0) goto L_0x00c1
            int r1 = r4.f1301a     // Catch:{ t -> 0x00bc }
            if (r0 != r1) goto L_0x00c1
            int r1 = r4.f1303c     // Catch:{ t -> 0x00bc }
            r1 = r1 & -14337(0xffffffffffffc7ff, float:NaN)
            r7 = r5 & -14337(0xffffffffffffc7ff, float:NaN)
            if (r1 == r7) goto L_0x00b3
            goto L_0x00c1
        L_0x00b3:
            r11 = r2
            r15 = r4
            r30 = r5
            r1 = 12
        L_0x00b9:
            r3 = 3
            goto L_0x01e0
        L_0x00bc:
            r0 = move-exception
            r11 = r2
            r15 = r4
            goto L_0x0266
        L_0x00c1:
            r1 = r5 & 128(0x80, float:1.794E-43)
            if (r1 != 0) goto L_0x00f7
            r4.f1302b = r9     // Catch:{ t -> 0x00f3 }
            r4.f1301a = r0     // Catch:{ t -> 0x00f3 }
            r1 = r27
            r13 = r2
            r2 = r28
            r10 = r4
            r6 = 12
            r9 = 3
            r4 = r0
            r7 = r5
            r14 = 4
            r15 = r6
            r6 = r8
            r30 = r7
            r7 = r33
            int r1 = r1.w(r2, r4, r5, r6, r7)     // Catch:{ t -> 0x00f1 }
            r10.f1303c = r1     // Catch:{ t -> 0x00f1 }
            if (r1 != r13) goto L_0x00eb
            q(r32)     // Catch:{ t -> 0x00f1 }
            return r13
        L_0x00e7:
            r15 = r10
            r11 = r13
            goto L_0x0266
        L_0x00eb:
            r3 = r9
            r11 = r13
            r1 = r15
            r15 = r10
            goto L_0x01e0
        L_0x00f1:
            r0 = move-exception
            goto L_0x00e7
        L_0x00f3:
            r0 = move-exception
            r13 = r2
            r10 = r4
            goto L_0x00e7
        L_0x00f7:
            r30 = r5
            r5 = 3
            r7 = 4
            r15 = 12
            r26 = r4
            r4 = r2
            r2 = r26
            r2.f1302b = r9     // Catch:{ t -> 0x0263 }
            r2.f1301a = r0     // Catch:{ t -> 0x0263 }
            if (r0 == r6) goto L_0x011a
            if (r0 == r3) goto L_0x0114
            r1 = 13
            if (r0 == r1) goto L_0x0114
            r18 = 4547007122018943789(0x3f1a36e2eb1c432d, double:1.0E-4)
            goto L_0x011f
        L_0x0114:
            r18 = 4591870180066957722(0x3fb999999999999a, double:0.1)
            goto L_0x011f
        L_0x011a:
            r18 = 4542503522391573293(0x3f0a36e2eb1c432d, double:5.0E-5)
        L_0x011f:
            double r22 = r9 - r18
            r1 = r27
            r6 = r2
            r2 = r22
            r11 = r4
            r4 = r0
            r5 = r30
            r15 = r6
            r6 = r13
            r7 = r33
            int r1 = r1.w(r2, r4, r5, r6, r7)     // Catch:{ t -> 0x0261 }
            r15.f1303c = r1     // Catch:{ t -> 0x0261 }
            if (r1 != r11) goto L_0x013a
            q(r32)     // Catch:{ t -> 0x0261 }
            return r11
        L_0x013a:
            double r2 = r9 + r18
            r1 = r27
            r4 = r0
            r5 = r30
            r6 = r14
            r7 = r33
            int r1 = r1.w(r2, r4, r5, r6, r7)     // Catch:{ t -> 0x0261 }
            r15.f1303c = r1     // Catch:{ t -> 0x0261 }
            if (r1 != r11) goto L_0x0150
            q(r32)     // Catch:{ t -> 0x0261 }
            return r11
        L_0x0150:
            double[] r6 = r15.f1304d     // Catch:{ t -> 0x0261 }
            r1 = r27
            r2 = r28
            r4 = r0
            r5 = r30
            r7 = r33
            int r1 = r1.w(r2, r4, r5, r6, r7)     // Catch:{ t -> 0x0261 }
            r15.f1303c = r1     // Catch:{ t -> 0x0261 }
            if (r1 != r11) goto L_0x0167
            q(r32)     // Catch:{ t -> 0x0261 }
            return r11
        L_0x0167:
            r2 = r17
            r1 = 12
        L_0x016b:
            if (r2 > r1) goto L_0x01b3
            r3 = r8[r2]     // Catch:{ t -> 0x0261 }
            r5 = r13[r2]     // Catch:{ t -> 0x0261 }
            double r3 = r3 - r5
            r9 = -4582834833314545664(0xc066800000000000, double:-180.0)
            int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            r22 = 4645040803167600640(0x4076800000000000, double:360.0)
            if (r3 >= 0) goto L_0x0184
            double r5 = r5 - r22
            r13[r2] = r5     // Catch:{ t -> 0x0261 }
        L_0x0184:
            r3 = r8[r2]     // Catch:{ t -> 0x0261 }
            r5 = r13[r2]     // Catch:{ t -> 0x0261 }
            double r3 = r3 - r5
            r24 = 4640537203540230144(0x4066800000000000, double:180.0)
            int r3 = (r3 > r24 ? 1 : (r3 == r24 ? 0 : -1))
            if (r3 <= 0) goto L_0x0196
            double r5 = r5 + r22
            r13[r2] = r5     // Catch:{ t -> 0x0261 }
        L_0x0196:
            r3 = r8[r2]     // Catch:{ t -> 0x0261 }
            r5 = r14[r2]     // Catch:{ t -> 0x0261 }
            double r3 = r3 - r5
            int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r3 >= 0) goto L_0x01a3
            double r5 = r5 - r22
            r14[r2] = r5     // Catch:{ t -> 0x0261 }
        L_0x01a3:
            r3 = r8[r2]     // Catch:{ t -> 0x0261 }
            r5 = r14[r2]     // Catch:{ t -> 0x0261 }
            double r3 = r3 - r5
            int r3 = (r3 > r24 ? 1 : (r3 == r24 ? 0 : -1))
            if (r3 <= 0) goto L_0x01b0
            double r5 = r5 + r22
            r14[r2] = r5     // Catch:{ t -> 0x0261 }
        L_0x01b0:
            int r2 = r2 + 12
            goto L_0x016b
        L_0x01b3:
            r2 = r17
        L_0x01b5:
            r3 = 18
            if (r2 > r3) goto L_0x00b9
            r4 = r17
            r3 = 3
        L_0x01bc:
            if (r4 >= r3) goto L_0x01dd
            int r5 = r2 + r4
            r6 = r14[r5]     // Catch:{ t -> 0x0261 }
            r9 = r13[r5]     // Catch:{ t -> 0x0261 }
            double r22 = r6 - r9
            r24 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r22 = r22 / r24
            double r6 = r6 + r9
            double r6 = r6 / r24
            r9 = r8[r5]     // Catch:{ t -> 0x0261 }
            double r6 = r6 - r9
            int r5 = r5 + 3
            double r6 = r6 * r24
            double r6 = r6 + r22
            double r6 = r6 / r18
            r8[r5] = r6     // Catch:{ t -> 0x0261 }
            int r4 = r4 + 1
            goto L_0x01bc
        L_0x01dd:
            int r2 = r2 + 6
            goto L_0x01b5
        L_0x01e0:
            r2 = r30
            r4 = r2 & 2048(0x800, float:2.87E-42)
            if (r4 == 0) goto L_0x01e8
            r6 = r1
            goto L_0x01ea
        L_0x01e8:
            r6 = r17
        L_0x01ea:
            r1 = r2 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L_0x01f0
            int r6 = r6 + 6
        L_0x01f0:
            if (r0 != r11) goto L_0x01f4
            r5 = 4
            goto L_0x01f5
        L_0x01f4:
            r5 = r3
        L_0x01f5:
            r1 = r17
        L_0x01f7:
            if (r1 >= r5) goto L_0x0202
            int r4 = r1 + r6
            r9 = r8[r4]
            r12[r1] = r9
            int r1 = r1 + 1
            goto L_0x01f7
        L_0x0202:
            r1 = 6
        L_0x0203:
            if (r5 >= r1) goto L_0x020a
            r12[r5] = r20
            int r5 = r5 + 1
            goto L_0x0203
        L_0x020a:
            r4 = r2 & 384(0x180, float:5.38E-43)
            if (r4 == 0) goto L_0x021a
            r5 = r3
        L_0x020f:
            if (r5 >= r1) goto L_0x021a
            int r7 = r5 + r6
            r9 = r8[r7]
            r12[r5] = r9
            int r5 = r5 + 1
            goto L_0x020f
        L_0x021a:
            r1 = r2 & 8192(0x2000, float:1.14794E-41)
            if (r1 == 0) goto L_0x0232
            r1 = 4580687790476533050(0x3f91df46a2529d3a, double:0.0174532925199433)
            if (r0 != r11) goto L_0x0234
            r3 = r17
            r0 = 4
        L_0x0228:
            if (r3 >= r0) goto L_0x0232
            r4 = r12[r3]
            double r4 = r4 * r1
            r12[r3] = r4
            int r3 = r3 + 1
            goto L_0x0228
        L_0x0232:
            r0 = 5
            goto L_0x024f
        L_0x0234:
            r5 = r17
            r0 = 2
        L_0x0237:
            if (r5 >= r0) goto L_0x0241
            r6 = r12[r5]
            double r6 = r6 * r1
            r12[r5] = r6
            int r5 = r5 + 1
            goto L_0x0237
        L_0x0241:
            if (r4 == 0) goto L_0x0232
            r4 = r3
            r0 = 5
        L_0x0245:
            if (r4 >= r0) goto L_0x024f
            r5 = r12[r4]
            double r5 = r5 * r1
            r12[r4] = r5
            int r4 = r4 + 1
            goto L_0x0245
        L_0x024f:
            r1 = r17
        L_0x0251:
            if (r1 > r0) goto L_0x025a
            r2 = r12[r1]
            r32[r1] = r2
            int r1 = r1 + 1
            goto L_0x0251
        L_0x025a:
            int r0 = r15.f1303c
            if (r16 != 0) goto L_0x0260
            r0 = r0 & -5
        L_0x0260:
            return r0
        L_0x0261:
            r0 = move-exception
            goto L_0x0266
        L_0x0263:
            r0 = move-exception
            r15 = r2
            r11 = r4
        L_0x0266:
            r15.f1303c = r11
            q(r32)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.r.a(double, int, int, double[], java.lang.StringBuffer):int");
    }

    public final void b(int i2, int i3) {
        c cVar;
        double[] dArr = new double[6];
        double[] dArr2 = new double[6];
        q qVar = this.f1450a;
        i iVar = qVar.f1439f[i2];
        if ((i3 & -6145) == (iVar.f1294e & -6145)) {
            iVar.f1294e = i3;
            iVar.f1293d = i3 & 7;
            return;
        }
        for (int i4 = 0; i4 <= 5; i4++) {
            dArr[i4] = iVar.f1290a[i4];
        }
        this.f1452c.getClass();
        s.B(dArr, dArr, 0);
        c cVar2 = qVar.f1440h;
        double d2 = cVar2.f1255d;
        this.f1452c.getClass();
        s.q(dArr, 0, dArr, 0, -cVar2.f1254c, d2);
        c cVar3 = qVar.f1440h;
        double d3 = cVar3.f1255d;
        this.f1452c.getClass();
        s.q(dArr, 3, dArr, 3, -cVar3.f1254c, d3);
        int i5 = i3 & 256;
        if (i5 == 0) {
            for (int i6 = 3; i6 <= 5; i6++) {
                dArr[i6] = 0.0d;
            }
        }
        if (!(((65536 & i3) == 0 || (qVar.n.f638a & 256) == 0) && (qVar.n.f638a & UserVerificationMethods.USER_VERIFY_NONE) == 0)) {
            for (int i7 = 0; i7 <= 5; i7++) {
                dArr2[i7] = dArr[i7];
            }
            double d4 = iVar.f1292c;
            if (d4 != 2451545.0d) {
                this.f1452c.C(dArr2, 0, d4, i3, 1);
                if (i5 != 0) {
                    E(dArr2, iVar.f1292c, i3, 1);
                }
            }
        }
        if ((i3 & 32) != 0) {
            this.f1452c.C(dArr, 0, iVar.f1292c, i3, 1);
            if (i5 != 0) {
                E(dArr, iVar.f1292c, i3, 1);
            }
            cVar = qVar.f1441i;
        } else {
            cVar = qVar.f1440h;
        }
        d(iVar, i3, dArr, dArr2, cVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:115:0x0290 A[LOOP:19: B:113:0x028c->B:115:0x0290, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x02a4 A[LOOP:20: B:120:0x02a2->B:121:0x02a4, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x02b4  */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x02d1  */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x02e6 A[LOOP:23: B:140:0x02e4->B:141:0x02e6, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x02f1  */
    /* JADX WARNING: Removed duplicated region for block: B:149:0x0310  */
    /* JADX WARNING: Removed duplicated region for block: B:177:0x029a A[EDGE_INSN: B:177:0x029a->B:116:0x029a ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int c(int r40, int r41, java.lang.StringBuffer r42) {
        /*
            r39 = this;
            r7 = r39
            r8 = r41
            r0 = 6
            double[] r15 = new double[r0]
            r14 = 3
            double[] r9 = new double[r14]
            double[] r13 = new double[r0]
            double[] r12 = new double[r0]
            double[] r10 = new double[r0]
            double[] r11 = new double[r14]
            r24 = 0
            r25 = 0
            r11[r24] = r25
            r6 = 1
            r11[r6] = r25
            r5 = 2
            r11[r5] = r25
            double[] r4 = new double[r0]
            double[] r3 = new double[r0]
            I0.q r1 = r7.f1450a
            I0.i[] r0 = r1.f1438e
            r2 = 11
            r2 = r0[r2]
            r14 = r0[r24]
            r16 = 10
            r0 = r0[r16]
            r16 = r8 & 4
            r27 = r12
            r5 = r24
        L_0x0036:
            r12 = 5
            if (r5 > r12) goto L_0x0042
            double[] r12 = r2.f1290a
            r18 = r12[r5]
            r15[r5] = r18
            int r5 = r5 + 1
            goto L_0x0036
        L_0x0042:
            r5 = 32768(0x8000, float:4.5918E-41)
            r28 = r8 & r5
            if (r28 == 0) goto L_0x00a1
            H0.L1 r0 = r1.f1445m
            double r5 = r0.f506d
            r29 = r13
            double r12 = r14.f1292c
            int r0 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r0 != 0) goto L_0x0075
            int r0 = (r5 > r25 ? 1 : (r5 == r25 ? 0 : -1))
            if (r0 == 0) goto L_0x005a
            goto L_0x0075
        L_0x005a:
            r5 = r24
        L_0x005c:
            r0 = 5
            if (r5 > r0) goto L_0x006c
            H0.L1 r0 = r1.f1445m
            java.io.Serializable r0 = r0.f507e
            double[] r0 = (double[]) r0
            r12 = r0[r5]
            r4[r5] = r12
            int r5 = r5 + 1
            goto L_0x005c
        L_0x006c:
            r30 = r1
            r31 = r2
            r32 = r3
            r13 = r4
            r12 = -1
            goto L_0x0090
        L_0x0075:
            r5 = r8 | 64
            r6 = 1
            r0 = r39
            r30 = r1
            r31 = r2
            r1 = r12
            r32 = r3
            r3 = r5
            r13 = r4
            r4 = r6
            r6 = 2
            r12 = -1
            r5 = r13
            r6 = r42
            int r0 = r0.C(r1, r3, r4, r5, r6)
            if (r0 == 0) goto L_0x0090
            return r12
        L_0x0090:
            r1 = r24
        L_0x0092:
            r0 = 5
            if (r1 > r0) goto L_0x00e4
            r2 = r13[r1]
            double[] r0 = r14.f1290a
            r4 = r0[r1]
            double r2 = r2 + r4
            r13[r1] = r2
            int r1 = r1 + 1
            goto L_0x0092
        L_0x00a1:
            r30 = r1
            r31 = r2
            r32 = r3
            r29 = r13
            r12 = -1
            r13 = r4
            r1 = r8 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L_0x00b9
            r0 = r24
            r1 = 5
        L_0x00b2:
            if (r0 > r1) goto L_0x00e4
            r13[r0] = r25
            int r0 = r0 + 1
            goto L_0x00b2
        L_0x00b9:
            r1 = 5
            r2 = r8 & 8
            if (r2 == 0) goto L_0x00d6
            if (r16 == 0) goto L_0x00c9
            r0 = r24
        L_0x00c2:
            if (r0 > r1) goto L_0x00e4
            r13[r0] = r25
            int r0 = r0 + 1
            goto L_0x00c2
        L_0x00c9:
            r2 = r24
        L_0x00cb:
            if (r2 > r1) goto L_0x00e4
            double[] r3 = r0.f1290a
            r4 = r3[r2]
            r13[r2] = r4
            int r2 = r2 + 1
            goto L_0x00cb
        L_0x00d6:
            r0 = r24
        L_0x00d8:
            if (r0 > r1) goto L_0x00e4
            double[] r1 = r14.f1290a
            r2 = r1[r0]
            r13[r0] = r2
            int r0 = r0 + 1
            r1 = 5
            goto L_0x00d8
        L_0x00e4:
            r33 = r8 & 16
            if (r33 != 0) goto L_0x027e
            r0 = r8 & 256(0x100, float:3.59E-43)
            I0.s r1 = r7.f1452c
            r2 = 4680673776000565248(0x40f5180000000000, double:86400.0)
            r4 = 4733809291562057728(0x41b1de784a000000, double:2.99792458E8)
            r16 = 4774214028411142144(0x42416a5d2d220000, double:1.4959787066E11)
            if (r0 == 0) goto L_0x0183
            r14 = r24
            r6 = 2
        L_0x0100:
            if (r14 > r6) goto L_0x0111
            r18 = r15[r14]
            int r20 = r14 + 3
            r20 = r15[r20]
            double r18 = r18 - r20
            r11[r14] = r18
            r10[r14] = r18
            int r14 = r14 + 1
            goto L_0x0100
        L_0x0111:
            r12 = r24
            r18 = r25
        L_0x0115:
            r14 = 1
            if (r12 > r14) goto L_0x0171
            r14 = r24
        L_0x011a:
            if (r14 > r6) goto L_0x0138
            r18 = r11[r14]
            r9[r14] = r18
            r21 = r8 & 8
            if (r21 != 0) goto L_0x0134
            r6 = r8 & 16384(0x4000, float:2.2959E-41)
            if (r6 != 0) goto L_0x0134
            r21 = r13[r14]
            int r6 = r14 + 3
            r34 = r13[r6]
            double r21 = r21 - r34
            double r18 = r18 - r21
            r9[r14] = r18
        L_0x0134:
            int r14 = r14 + 1
            r6 = 2
            goto L_0x011a
        L_0x0138:
            r1.getClass()
            double r18 = I0.s.e(r9)
            double r18 = java.lang.Math.sqrt(r18)
            double r18 = r18 * r16
            double r18 = r18 / r4
            double r18 = r18 / r2
            r14 = r24
        L_0x014b:
            r6 = 2
            if (r14 > r6) goto L_0x0166
            r21 = r10[r14]
            r6 = r31
            double[] r2 = r6.f1290a
            int r3 = r14 + 3
            r36 = r2[r3]
            double r36 = r36 * r18
            double r21 = r21 - r36
            r11[r14] = r21
            int r14 = r14 + 1
            r2 = 4680673776000565248(0x40f5180000000000, double:86400.0)
            goto L_0x014b
        L_0x0166:
            r6 = r31
            int r12 = r12 + 1
            r2 = 4680673776000565248(0x40f5180000000000, double:86400.0)
            r6 = 2
            goto L_0x0115
        L_0x0171:
            r6 = r31
            r3 = r24
        L_0x0175:
            r2 = 2
            if (r3 > r2) goto L_0x0187
            r21 = r10[r3]
            r36 = r11[r3]
            double r21 = r21 - r36
            r11[r3] = r21
            int r3 = r3 + 1
            goto L_0x0175
        L_0x0183:
            r6 = r31
            r18 = r25
        L_0x0187:
            r3 = r24
            r2 = 1
        L_0x018a:
            if (r3 > r2) goto L_0x01d9
            r14 = r24
        L_0x018e:
            r12 = 2
            if (r14 > r12) goto L_0x01a6
            r18 = r15[r14]
            r9[r14] = r18
            r12 = r8 & 8
            if (r12 != 0) goto L_0x01a3
            r12 = r8 & 16384(0x4000, float:2.2959E-41)
            if (r12 != 0) goto L_0x01a3
            r20 = r13[r14]
            double r18 = r18 - r20
            r9[r14] = r18
        L_0x01a3:
            int r14 = r14 + 1
            goto L_0x018e
        L_0x01a6:
            r1.getClass()
            double r18 = I0.s.e(r9)
            double r18 = java.lang.Math.sqrt(r18)
            double r18 = r18 * r16
            double r18 = r18 / r4
            r20 = 4680673776000565248(0x40f5180000000000, double:86400.0)
            double r18 = r18 / r20
            r14 = r24
        L_0x01be:
            r12 = 2
            if (r14 > r12) goto L_0x01d6
            double[] r12 = r6.f1290a
            r22 = r12[r14]
            int r31 = r14 + 3
            r34 = r12[r31]
            double r34 = r34 * r18
            double r22 = r22 - r34
            r15[r14] = r22
            r22 = r12[r31]
            r15[r31] = r22
            int r14 = r14 + 1
            goto L_0x01be
        L_0x01d6:
            int r3 = r3 + 1
            goto L_0x018a
        L_0x01d9:
            if (r0 == 0) goto L_0x0275
            r1 = r24
            r0 = 2
        L_0x01de:
            if (r1 > r0) goto L_0x01f1
            double[] r2 = r6.f1290a
            r3 = r2[r1]
            r16 = r15[r1]
            double r3 = r3 - r16
            r16 = r11[r1]
            double r3 = r3 - r16
            r11[r1] = r3
            int r1 = r1 + 1
            goto L_0x01de
        L_0x01f1:
            double r0 = r6.f1292c
            double r1 = r0 - r18
            I0.p r0 = r7.f1451b
            r19 = 0
            r20 = 0
            r16 = r0
            r17 = r1
            r21 = r29
            r22 = r29
            r23 = r42
            int r0 = r16.d(r17, r19, r20, r21, r22, r23)
            r3 = -1
            if (r0 != r3) goto L_0x020f
            r5 = r3
            r0 = 5
            goto L_0x021b
        L_0x020f:
            r4 = r24
            r0 = 5
        L_0x0212:
            if (r4 > r0) goto L_0x0219
            r27[r4] = r25
            int r4 = r4 + 1
            goto L_0x0212
        L_0x0219:
            r5 = r24
        L_0x021b:
            int r4 = r40 + -40
            I0.p r9 = r7.f1451b
            r17 = r10
            r18 = r11
            r10 = r1
            r19 = r3
            r3 = r0
            r0 = r27
            r12 = r15
            r14 = r13
            r20 = r29
            r13 = r4
            r4 = r14
            r21 = 3
            r14 = r20
            r38 = r15
            r15 = r0
            r16 = r42
            int r0 = r9.f(r10, r12, r13, r14, r15, r16)
            if (r0 == 0) goto L_0x023f
            return r19
        L_0x023f:
            if (r5 == 0) goto L_0x0242
            return r5
        L_0x0242:
            if (r28 == 0) goto L_0x0267
            r5 = r8 | 64
            r9 = 0
            r0 = r39
            r10 = r3
            r3 = r5
            r11 = r4
            r4 = r9
            r5 = r32
            r9 = r6
            r6 = r42
            int r0 = r0.C(r1, r3, r4, r5, r6)
            if (r0 == 0) goto L_0x0259
            return r19
        L_0x0259:
            r0 = r24
        L_0x025b:
            if (r0 > r10) goto L_0x028a
            r1 = r32[r0]
            r3 = r20[r0]
            double r1 = r1 + r3
            r32[r0] = r1
            int r0 = r0 + 1
            goto L_0x025b
        L_0x0267:
            r10 = r3
            r11 = r4
            r9 = r6
            r0 = r24
        L_0x026c:
            if (r0 > r10) goto L_0x028a
            r1 = r20[r0]
            r32[r0] = r1
            int r0 = r0 + 1
            goto L_0x026c
        L_0x0275:
            r9 = r6
            r17 = r10
            r18 = r11
            r11 = r13
            r38 = r15
            goto L_0x0287
        L_0x027e:
            r17 = r10
            r18 = r11
            r11 = r13
            r38 = r15
            r9 = r31
        L_0x0287:
            r10 = 5
            r21 = 3
        L_0x028a:
            r0 = r24
        L_0x028c:
            r12 = r38
            if (r0 > r10) goto L_0x029a
            r1 = r12[r0]
            r3 = r11[r0]
            double r1 = r1 - r3
            r12[r0] = r1
            int r0 = r0 + 1
            goto L_0x028c
        L_0x029a:
            if (r33 != 0) goto L_0x02b0
            r0 = r8 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x02b0
            r14 = r21
        L_0x02a2:
            if (r14 > r10) goto L_0x02b0
            r0 = r12[r14]
            int r2 = r14 + -3
            r2 = r18[r2]
            double r0 = r0 - r2
            r12[r14] = r0
            int r14 = r14 + 1
            goto L_0x02a2
        L_0x02b0:
            r13 = r8 & 256(0x100, float:3.59E-43)
            if (r13 != 0) goto L_0x02bd
            r14 = r21
        L_0x02b6:
            if (r14 > r10) goto L_0x02bd
            r12[r14] = r25
            int r14 = r14 + 1
            goto L_0x02b6
        L_0x02bd:
            if (r33 != 0) goto L_0x02c6
            r0 = r8 & 512(0x200, float:7.175E-43)
            if (r0 != 0) goto L_0x02c6
            r7.z(r12, r8)
        L_0x02c6:
            if (r33 != 0) goto L_0x02e2
            r0 = r8 & 1024(0x400, float:1.435E-42)
            if (r0 != 0) goto L_0x02e2
            r7.y(r12, r11, r8)
            if (r13 == 0) goto L_0x02e2
            r14 = r21
        L_0x02d3:
            if (r14 > r10) goto L_0x02e2
            r0 = r12[r14]
            r2 = r11[r14]
            r4 = r32[r14]
            double r2 = r2 - r4
            double r2 = r2 + r0
            r12[r14] = r2
            int r14 = r14 + 1
            goto L_0x02d3
        L_0x02e2:
            r0 = r24
        L_0x02e4:
            if (r0 > r10) goto L_0x02ed
            r1 = r12[r0]
            r17[r0] = r1
            int r0 = r0 + 1
            goto L_0x02e4
        L_0x02ed:
            r0 = r8 & 32
            if (r0 != 0) goto L_0x0310
            double r3 = r9.f1292c
            I0.s r0 = r7.f1452c
            r2 = 0
            r6 = -1
            r1 = r12
            r5 = r41
            r0.C(r1, r2, r3, r5, r6)
            if (r13 == 0) goto L_0x030a
            double r2 = r9.f1292c
            r5 = -1
            r0 = r39
            r1 = r12
            r4 = r41
            r0.E(r1, r2, r4, r5)
        L_0x030a:
            r0 = r30
            I0.c r0 = r0.f1440h
        L_0x030e:
            r5 = r0
            goto L_0x0315
        L_0x0310:
            r0 = r30
            I0.c r0 = r0.f1441i
            goto L_0x030e
        L_0x0315:
            r0 = r39
            r1 = r9
            r2 = r41
            r3 = r12
            r4 = r17
            r0.d(r1, r2, r3, r4, r5)
            return r24
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.r.c(int, int, java.lang.StringBuffer):int");
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x00f2 A[LOOP:2: B:31:0x00ef->B:33:0x00f2, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(I0.i r19, int r20, double[] r21, double[] r22, I0.c r23) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            r11 = r21
            r12 = r22
            r13 = r23
            r14 = r2 & 64
            r15 = 0
            if (r14 != 0) goto L_0x0014
            r0.D(r11, r15, r2, r15)
        L_0x0014:
            r3 = r15
        L_0x0015:
            r9 = 5
            if (r3 > r9) goto L_0x0023
            double[] r4 = r1.f1291b
            int r5 = r3 + 18
            r6 = r11[r3]
            r4[r5] = r6
            int r3 = r3 + 1
            goto L_0x0015
        L_0x0023:
            double r7 = r13.f1254c
            double r5 = r13.f1255d
            I0.s r3 = r0.f1452c
            r3.getClass()
            r4 = 0
            r10 = 0
            r3 = r21
            r16 = r5
            r5 = r21
            r6 = r10
            r15 = r9
            r9 = r16
            I0.s.q(r3, r4, r5, r6, r7, r9)
            r9 = r2 & 256(0x100, float:3.59E-43)
            if (r9 == 0) goto L_0x0058
            double r7 = r13.f1254c
            double r5 = r13.f1255d
            I0.s r3 = r0.f1452c
            r3.getClass()
            r4 = 3
            r10 = 3
            r3 = r21
            r16 = r5
            r5 = r21
            r6 = r10
            r13 = r9
            r9 = r16
            I0.s.q(r3, r4, r5, r6, r7, r9)
            goto L_0x0059
        L_0x0058:
            r13 = r9
        L_0x0059:
            I0.q r9 = r0.f1450a
            if (r14 != 0) goto L_0x008e
            I0.h r3 = r9.f1442j
            double r7 = r3.f1287c
            double r5 = r3.f1288d
            I0.s r3 = r0.f1452c
            r3.getClass()
            r4 = 0
            r10 = 0
            r3 = r21
            r16 = r5
            r5 = r21
            r6 = r10
            r14 = r9
            r9 = r16
            I0.s.q(r3, r4, r5, r6, r7, r9)
            if (r13 == 0) goto L_0x008f
            I0.h r3 = r14.f1442j
            double r7 = r3.f1287c
            double r9 = r3.f1288d
            I0.s r3 = r0.f1452c
            r3.getClass()
            r4 = 3
            r6 = 3
            r3 = r21
            r5 = r21
            I0.s.q(r3, r4, r5, r6, r7, r9)
            goto L_0x008f
        L_0x008e:
            r14 = r9
        L_0x008f:
            r3 = 0
        L_0x0090:
            if (r3 > r15) goto L_0x009d
            double[] r4 = r1.f1291b
            int r5 = r3 + 6
            r6 = r11[r3]
            r4[r5] = r6
            int r3 = r3 + 1
            goto L_0x0090
        L_0x009d:
            r3 = 65536(0x10000, float:9.18355E-41)
            r3 = r3 & r2
            I0.s r4 = r0.f1452c
            r5 = 6
            if (r3 == 0) goto L_0x00b2
            H0.W0 r3 = r14.n
            int r3 = r3.f638a
            r6 = r3 & 256(0x100, float:3.59E-43)
            if (r6 == 0) goto L_0x00b4
            double[] r3 = r1.f1291b
            r0.F(r2, r12, r3, r3)
        L_0x00b2:
            r6 = 0
            goto L_0x00dd
        L_0x00b4:
            r3 = r3 & 512(0x200, float:7.175E-43)
            if (r3 == 0) goto L_0x00be
            double[] r3 = r1.f1291b
            r0.G(r12, r3, r2)
            goto L_0x00b2
        L_0x00be:
            double[] r3 = r1.f1291b
            r4.getClass()
            r6 = 0
            I0.s.n(r3, r5, r3, r6)
            double[] r3 = r1.f1291b
            r7 = r3[r6]
            double r9 = r1.f1292c
            double r9 = r0.r(r9)
            r11 = 4580687790476533050(0x3f91df46a2529d3a, double:0.0174532925199433)
            double r9 = r9 * r11
            double r7 = r7 - r9
            r3[r6] = r7
            I0.s.B(r3, r3, r5)
        L_0x00dd:
            double[] r3 = r1.f1291b
            r4.getClass()
            r4 = 18
            r7 = 12
            I0.s.n(r3, r4, r3, r7)
            double[] r3 = r1.f1291b
            I0.s.n(r3, r5, r3, r6)
            r15 = r6
        L_0x00ef:
            r4 = 2
            if (r15 >= r4) goto L_0x0114
            r4 = r3[r15]
            r6 = 4633260481411531253(0x404ca5dc1a63c1f5, double:57.2957795130823)
            double r4 = r4 * r6
            r3[r15] = r4
            int r4 = r15 + 3
            r8 = r3[r4]
            double r8 = r8 * r6
            r3[r4] = r8
            int r4 = r15 + 12
            r8 = r3[r4]
            double r8 = r8 * r6
            r3[r4] = r8
            int r4 = r15 + 15
            r8 = r3[r4]
            double r8 = r8 * r6
            r3[r4] = r8
            int r15 = r15 + 1
            goto L_0x00ef
        L_0x0114:
            r1.f1294e = r2
            r2 = r2 & 7
            r1.f1293d = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.r.d(I0.i, int, double[], double[], I0.c):void");
    }

    public final void e(double d2, int i2, c cVar) {
        cVar.f1252a = d2;
        double u2 = this.f1452c.u(d2, i2);
        cVar.f1253b = u2;
        cVar.f1254c = Math.sin(u2);
        cVar.f1255d = Math.cos(cVar.f1253b);
    }

    public final void g() {
        q qVar;
        int i2 = 0;
        while (true) {
            qVar = this.f1450a;
            if (i2 >= 18) {
                break;
            }
            try {
                qVar.f1438e[i2].a();
                i2++;
            } catch (Exception unused) {
                return;
            }
        }
        for (int i3 = 0; i3 <= 23; i3++) {
            k kVar = qVar.g[i3];
            int i4 = 0;
            while (true) {
                double[] dArr = kVar.f1304d;
                if (i4 >= dArr.length) {
                    break;
                }
                dArr[i4] = 0.0d;
                i4++;
            }
            kVar.f1301a = 0;
            kVar.f1302b = 0.0d;
            kVar.f1303c = 0;
        }
        for (int i5 = 0; i5 < 6; i5++) {
            qVar.f1439f[i5].a();
        }
        c cVar = qVar.f1440h;
        cVar.f1252a = 0.0d;
        cVar.f1253b = 0.0d;
        cVar.f1254c = 0.0d;
        cVar.f1255d = 0.0d;
        c cVar2 = qVar.f1441i;
        cVar2.f1252a = 0.0d;
        cVar2.f1253b = 0.0d;
        cVar2.f1254c = 0.0d;
        cVar2.f1255d = 0.0d;
        qVar.f1442j.a();
        qVar.f1443k.a();
        qVar.f1444l.a();
    }

    public final double[] h(String str) {
        boolean matches = Pattern.matches(".*\\Ws(e|[0-9])[0-9][0-9][0-9][0-9][0-9](s|).se1", str);
        q qVar = this.f1450a;
        if (matches) {
            return R1.a(this, str, qVar.f1434a, true);
        }
        if (Pattern.matches("seas[_m][0-9]+.se1", str) || Pattern.matches("semo[_m][0-9]+.se1", str) || Pattern.matches("sepl[_m][0-9]+.se1", str)) {
            return R1.a(this, str, qVar.f1434a, false);
        }
        return new double[]{Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY};
    }

    public final double i(w wVar, double d2, boolean z2) {
        double d3;
        double d4;
        if (z2) {
            d3 = -1.7976931348623157E308d;
        } else {
            d3 = Double.MAX_VALUE;
        }
        double d5 = d3;
        if (this.g == null) {
            this.g = new K(1);
        }
        boolean z3 = wVar instanceof u;
        K k2 = this.g;
        double d6 = 0.0d;
        if (z3) {
            d4 = l.b(d2);
        } else {
            d4 = 0.0d;
        }
        double b3 = k2.b(wVar, d2 - d4, z2, d5);
        if (z3) {
            d6 = l.b(d2);
        }
        return b3 + d6;
    }

    public final double j(x xVar, double d2, boolean z2) {
        double d3;
        double d4;
        if (this.g == null) {
            this.g = new K(1);
        }
        boolean z3 = xVar instanceof u;
        K k2 = this.g;
        double d5 = 0.0d;
        if (z3) {
            d3 = 0.0d;
        } else {
            d3 = l.b(d2);
        }
        double d6 = d2 + d3;
        if (z2) {
            d4 = -1.7976931348623157E308d;
        } else {
            d4 = Double.MAX_VALUE;
        }
        double b3 = k2.b(xVar, d6, z2, d4);
        if (!z3) {
            d5 = l.b(b3);
        }
        return b3 - d5;
    }

    public final int k(double d2, int i2, int i3, StringBuffer stringBuffer) {
        int i4;
        double[] dArr;
        int i5;
        int i6;
        int i7;
        int i8;
        double[] dArr2;
        int i9;
        q qVar;
        int i10;
        int i11;
        double[] dArr3;
        q qVar2;
        double[][] dArr4;
        h hVar;
        i iVar;
        int i12;
        int i13;
        int i14;
        r rVar = this;
        double d3 = d2;
        int i15 = i2;
        int i16 = i3;
        StringBuffer stringBuffer2 = stringBuffer;
        int[] iArr = new int[2];
        iArr[1] = 6;
        iArr[0] = 3;
        double[][] dArr5 = (double[][]) Array.newInstance(Double.TYPE, iArr);
        double[] dArr6 = new double[6];
        double[] dArr7 = new double[6];
        if (d3 >= 625000.5d && d3 <= 2818000.5d) {
            q qVar3 = rVar.f1450a;
            c cVar = qVar3.f1440h;
            h hVar2 = qVar3.f1442j;
            i iVar2 = qVar3.f1439f[i15];
            int i17 = i16 & -6145;
            int i18 = iVar2.f1294e;
            int i19 = i18 & -6145;
            int i20 = i18 & 256;
            c cVar2 = cVar;
            double[] dArr8 = dArr7;
            int i21 = i16 & 256;
            if (d3 != iVar2.f1292c || d3 == 0.0d || i17 != i19 || (i21 != 0 && i20 == 0)) {
                double d4 = d3 - 0.1d;
                int i22 = 0;
                while (i22 < 3) {
                    if (i21 != 0 || i22 == 1) {
                        double[] dArr9 = dArr5[i22];
                        double[] dArr10 = new double[3];
                        double d5 = (d4 - 2451545.0d) / 36525.0d;
                        n nVar = rVar.f1454e;
                        nVar.f1348o = d5;
                        nVar.f1349p = d5 * d5;
                        nVar.d();
                        nVar.e();
                        double d6 = nVar.n;
                        q qVar4 = qVar3;
                        double d7 = nVar.f1345k;
                        double d8 = n.f1335z;
                        double d9 = n.f1319A;
                        double d10 = n.f1320B;
                        double d11 = n.f1321C;
                        double d12 = n.f1322D;
                        double f2 = n.f(d6);
                        iVar = iVar2;
                        double f3 = n.f(nVar.f1347m);
                        hVar = hVar2;
                        double f4 = n.f(nVar.f1344j);
                        qVar2 = qVar4;
                        dArr4 = dArr5;
                        double f5 = n.f(nVar.f1346l);
                        dArr3 = dArr6;
                        double[] dArr11 = dArr9;
                        if (i15 == 5) {
                            nVar.f1346l = 0.0d;
                            i13 = 4;
                            i12 = 5;
                        } else {
                            i13 = 4;
                            i12 = 4;
                        }
                        if (i15 == i13) {
                            nVar.f1346l = 648000.0d;
                            i14 = 4;
                        } else {
                            i14 = i12;
                        }
                        double d13 = 18000.0d;
                        int i23 = 0;
                        while (i23 <= i14) {
                            int i24 = i14;
                            int i25 = i23;
                            double d14 = f5 - nVar.f1346l;
                            double d15 = f4 - d14;
                            double d16 = f2 - d14;
                            double d17 = f3 - d14;
                            double d18 = f5 - d14;
                            double d19 = f5;
                            int i26 = 0;
                            int i27 = 2;
                            while (i26 <= i27) {
                                double d20 = ((double) (i26 - 1)) * d13;
                                double d21 = f4;
                                nVar.f1346l = d18 + d20;
                                nVar.n = (d20 / 0.9875763144565655d) + d16;
                                nVar.f1347m = (d20 / 1.0717137083931927d) + d17;
                                nVar.f1344j = (d20 / 0.9915452119154704d) + d15;
                                nVar.f1345k = (d20 / 13.255873802718783d) + d7;
                                n.f1335z = (d20 / 8.154762138324577d) + d8;
                                n.f1319A = (d20 / 13.255755020157855d) + d9;
                                n.f1320B = (d20 / 24.931630343874083d) + d10;
                                n.f1321C = (d20 / 157.236803608421d) + d11;
                                n.f1322D = (d20 / 390.4700772415594d) + d12;
                                nVar.g();
                                nVar.h();
                                nVar.i();
                                nVar.j();
                                double[] dArr12 = nVar.f1343i;
                                if (i26 == 1) {
                                    for (int i28 = 0; i28 < 3; i28++) {
                                        dArr11[i28] = dArr12[i28];
                                    }
                                }
                                dArr10[i26] = dArr12[2];
                                i26++;
                                i27 = 2;
                                f4 = d21;
                            }
                            double d22 = f4;
                            double d23 = dArr10[0];
                            double d24 = dArr10[1] * 2.0d;
                            double d25 = dArr10[i27];
                            nVar.f1346l = (((((0.5d * d25) + ((1.5d * d23) - d24)) / ((d23 + d25) - d24)) * d13) - d13) + d18;
                            d13 /= 10.0d;
                            i23 = i25 + 1;
                            int i29 = i2;
                            i14 = i24;
                            f5 = d19;
                            f4 = d22;
                        }
                    } else {
                        qVar2 = qVar3;
                        dArr4 = dArr5;
                        dArr3 = dArr6;
                        hVar = hVar2;
                        iVar = iVar2;
                    }
                    d4 += 0.1d;
                    i22++;
                    rVar = this;
                    double d26 = d2;
                    i15 = i2;
                    int i30 = i3;
                    iVar2 = iVar;
                    hVar2 = hVar;
                    dArr5 = dArr4;
                    qVar3 = qVar2;
                    dArr6 = dArr3;
                }
                q qVar5 = qVar3;
                double[][] dArr13 = dArr5;
                double[] dArr14 = dArr6;
                h hVar3 = hVar2;
                i iVar3 = iVar2;
                int i31 = 0;
                for (int i32 = 3; i31 < i32; i32 = 3) {
                    dArr14[i31] = dArr13[1][i31];
                    dArr14[i31 + 3] = 0.0d;
                    i31++;
                }
                s sVar = this.f1452c;
                if (i21 != 0) {
                    double d27 = dArr13[2][0];
                    double d28 = dArr13[0][0];
                    sVar.getClass();
                    dArr14[3] = (s.i(d27, d28) / 0.1d) / 2.0d;
                    double[] dArr15 = dArr13[2];
                    i4 = 1;
                    double d29 = dArr15[1];
                    double[] dArr16 = dArr13[0];
                    dArr14[4] = ((d29 - dArr16[1]) / 0.1d) / 2.0d;
                    dArr14[5] = ((dArr15[2] - dArr16[2]) / 0.1d) / 2.0d;
                } else {
                    i4 = 1;
                }
                i iVar4 = iVar3;
                int i33 = 0;
                while (true) {
                    dArr = iVar4.f1291b;
                    if (i33 >= 24) {
                        break;
                    }
                    dArr[i33] = 0.0d;
                    i33++;
                }
                sVar.getClass();
                double[] dArr17 = dArr14;
                s.B(dArr17, dArr17, 0);
                int i34 = i3;
                if ((i34 & 16) == 0) {
                    double sqrt = ((Math.sqrt(s.e(dArr17)) * 1.4959787066E11d) / 2.99792458E8d) / 86400.0d;
                    while (i4 < 3) {
                        dArr17[i4] = dArr17[i4] - (dArr17[i4 + 3] * sqrt);
                        i4++;
                    }
                }
                for (int i35 = 0; i35 <= 5; i35++) {
                    dArr[i35 + 6] = dArr17[i35];
                }
                c cVar3 = cVar2;
                double d30 = cVar3.f1255d;
                s sVar2 = this.f1452c;
                double[] dArr18 = iVar4.f1291b;
                sVar2.getClass();
                s.q(dArr18, 6, dArr18, 18, -cVar3.f1254c, d30);
                if (i21 != 0) {
                    double d31 = cVar3.f1255d;
                    s sVar3 = this.f1452c;
                    double[] dArr19 = iVar4.f1291b;
                    sVar3.getClass();
                    s.q(dArr19, 9, dArr19, 21, -cVar3.f1254c, d31);
                }
                iVar4.f1292c = d2;
                iVar4.f1294e = i34;
                iVar4.f1293d = i34 & 7;
                if ((65536 & i34) != 0) {
                    q qVar6 = qVar5;
                    int i36 = qVar6.n.f638a;
                    if ((i36 & 256) == 0 && (i36 & UserVerificationMethods.USER_VERIFY_NONE) == 0) {
                        s.n(dArr, 6, dArr, 0);
                        dArr[0] = dArr[0] - (r(iVar4.f1292c) * 0.0174532925199433d);
                        s.B(dArr, dArr, 6);
                        s.n(dArr, 18, dArr, 12);
                        i5 = 0;
                        i6 = 12;
                    } else {
                        for (int i37 = 0; i37 <= 5; i37++) {
                            dArr8[i37] = dArr[i37 + 18];
                        }
                        double[] dArr20 = dArr8;
                        int i38 = i21;
                        this.f1452c.C(dArr8, 0, d2, i3, 1);
                        if (i38 != 0) {
                            i9 = 0;
                            qVar = qVar6;
                            i11 = 12;
                            i10 = i34;
                            E(dArr20, d2, i3, 1);
                        } else {
                            i9 = 0;
                            qVar = qVar6;
                            i11 = 12;
                            i10 = i34;
                        }
                        int i39 = qVar.n.f638a;
                        if ((i39 & 256) != 0) {
                            double[] dArr21 = iVar4.f1291b;
                            F(i10, dArr20, dArr21, dArr21);
                        } else {
                            double[] dArr22 = dArr20;
                            if ((i39 & UserVerificationMethods.USER_VERIFY_NONE) != 0) {
                                G(dArr22, iVar4.f1291b, i10);
                            }
                        }
                        s.n(dArr, 6, dArr, i9);
                        s.n(dArr, 18, dArr, i11);
                        i6 = i11;
                        i5 = i9;
                    }
                } else {
                    int i40 = i34;
                    double[] dArr23 = dArr8;
                    int i41 = i21;
                    q qVar7 = qVar5;
                    if ((i40 & 32) != 0) {
                        for (int i42 = 0; i42 <= 5; i42++) {
                            dArr23[i42] = dArr[i42 + 18];
                        }
                        int i43 = i40;
                        q qVar8 = qVar7;
                        this.f1452c.C(dArr23, 0, d2, i3, 1);
                        if (i41 != 0) {
                            int i44 = i43;
                            i8 = 18;
                            i7 = 6;
                            dArr2 = dArr23;
                            E(dArr23, d2, i3, 1);
                        } else {
                            i8 = 18;
                            i7 = 6;
                            dArr2 = dArr23;
                        }
                        for (int i45 = 0; i45 <= 5; i45++) {
                            dArr[i45 + 18] = dArr2[i45];
                        }
                        i6 = 12;
                        s.n(dArr, i8, dArr, 12);
                        q qVar9 = qVar8;
                        c cVar4 = qVar9.f1441i;
                        double d32 = cVar4.f1254c;
                        double d33 = cVar4.f1255d;
                        s sVar4 = this.f1452c;
                        double[] dArr24 = iVar4.f1291b;
                        sVar4.getClass();
                        s.q(dArr24, 18, dArr24, 6, d32, d33);
                        if (i41 != 0) {
                            c cVar5 = qVar9.f1441i;
                            double d34 = cVar5.f1254c;
                            double d35 = cVar5.f1255d;
                            s sVar5 = this.f1452c;
                            double[] dArr25 = iVar4.f1291b;
                            sVar5.getClass();
                            s.q(dArr25, 21, dArr25, 9, d34, d35);
                        }
                        i5 = 0;
                    } else {
                        i6 = 12;
                        int i46 = i40;
                        i5 = 0;
                        i7 = 6;
                        int i47 = i46 & 64;
                        if (i47 == 0) {
                            D(dArr, 18, i46, false);
                        }
                        s.n(dArr, 18, dArr, 12);
                        double d36 = cVar3.f1254c;
                        double d37 = cVar3.f1255d;
                        s sVar6 = this.f1452c;
                        double[] dArr26 = iVar4.f1291b;
                        sVar6.getClass();
                        s.q(dArr26, 18, dArr26, 6, d36, d37);
                        if (i41 != 0) {
                            double d38 = cVar3.f1254c;
                            double d39 = cVar3.f1255d;
                            s sVar7 = this.f1452c;
                            double[] dArr27 = iVar4.f1291b;
                            sVar7.getClass();
                            s.q(dArr27, 21, dArr27, 9, d38, d39);
                        }
                        if (i47 == 0) {
                            h hVar4 = hVar3;
                            double d40 = hVar4.f1287c;
                            double d41 = hVar4.f1288d;
                            s sVar8 = this.f1452c;
                            double[] dArr28 = iVar4.f1291b;
                            sVar8.getClass();
                            s.q(dArr28, 6, dArr28, 6, d40, d41);
                            if (i41 != 0) {
                                double d42 = hVar4.f1287c;
                                double d43 = hVar4.f1288d;
                                s sVar9 = this.f1452c;
                                double[] dArr29 = iVar4.f1291b;
                                sVar9.getClass();
                                s.q(dArr29, 9, dArr29, 9, d42, d43);
                            }
                        }
                    }
                    s.n(dArr, i7, dArr, i5);
                }
                for (int i48 = i5; i48 < 2; i48++) {
                    dArr[i48] = dArr[i48] * 57.2957795130823d;
                    int i49 = i48 + 3;
                    dArr[i49] = dArr[i49] * 57.2957795130823d;
                    int i50 = i48 + 12;
                    dArr[i50] = dArr[i50] * 57.2957795130823d;
                    int i51 = i48 + 15;
                    dArr[i51] = dArr[i51] * 57.2957795130823d;
                }
                dArr[i5] = s.g(dArr[i5]);
                dArr[i6] = s.g(dArr[i6]);
                return i5;
            }
            iVar2.f1294e = i16;
            iVar2.f1293d = 4 & i16;
            return 0;
        } else if (stringBuffer2 == null) {
            return -1;
        } else {
            String str = "jd " + d3 + " outside Moshier's Moon range 625000.5 .. 2818000.5 ";
            if (str.length() + stringBuffer.length() >= 256) {
                return -1;
            }
            stringBuffer2.append(str);
            return -1;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v0, resolved type: double[][]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v1, resolved type: double[][]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v1, resolved type: double[][]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v0, resolved type: double[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: double[][]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: double[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v2, resolved type: double[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v33, resolved type: double[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v22, resolved type: double[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v21, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v22, resolved type: double[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v34, resolved type: double[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v21, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v21, resolved type: double[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v23, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v14, resolved type: double[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v24, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v14, resolved type: double[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v25, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v37, resolved type: double[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v24, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v26, resolved type: double[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v27, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r30v6, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v27, resolved type: double[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r30v9, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r30v10, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v28, resolved type: double[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r30v13, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v2, resolved type: double[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v10, resolved type: double[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r43v8, resolved type: double[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v34, resolved type: double[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v35, resolved type: double[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r41v18, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v27, resolved type: double[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v63, resolved type: double[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v35, resolved type: double[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v35, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v15, resolved type: double[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v40, resolved type: double[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v40, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v41, resolved type: double[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v32, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v42, resolved type: double[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r30v20, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r30v21, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v37, resolved type: double[]} */
    /* JADX WARNING: type inference failed for: r11v32, types: [java.lang.Object, I0.c] */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x04aa, code lost:
        r7[r0 + 3] = ((r16[1][r0] - r16[0][r0]) / 0.1d) / 2.0d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x04bf, code lost:
        r7[r0 + 3] = 0.0d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x04c5, code lost:
        r0 = r0 + 1;
        r18 = r2;
        r61 = r3;
        r1 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x04cd, code lost:
        r4 = r57;
        r15 = r1;
        r2 = new double[6];
        r0 = 1;
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x04d5, code lost:
        if (r3 > r0) goto L_0x0742;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x04d7, code lost:
        if (r3 != 0) goto L_0x04e0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x04d9, code lost:
        r1 = r13.f1439f[r0];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x04e0, code lost:
        r1 = r13.f1439f[3];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x04e6, code lost:
        r0 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x04e7, code lost:
        r7 = r1.f1291b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x04ea, code lost:
        if (r0 >= r7.length) goto L_0x04f1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x04ec, code lost:
        r7[r0] = 0.0d;
        r0 = r0 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x04f1, code lost:
        r0 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x04f2, code lost:
        r12 = r1.f1291b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x04f5, code lost:
        if (r0 > 5) goto L_0x0502;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x04f7, code lost:
        r12[r0 + 6] = r1.f1290a[r0];
        r0 = r0 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x0502, code lost:
        r14.getClass();
        I0.s.n(r12, 6, r12, 0);
        r0 = r37;
        r9 = r0.f1255d;
        r11 = r6.f1452c;
        r15 = r1.f1291b;
        r11.getClass();
        I0.s.q(r15, 6, r15, 18, -r0.f1254c, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x0527, code lost:
        if (r38 == 0) goto L_0x0544;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x0529, code lost:
        r9 = r0.f1255d;
        r11 = r6.f1452c;
        r15 = r1.f1291b;
        r11.getClass();
        I0.s.q(r15, 9, r15, 21, -r0.f1254c, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x0544, code lost:
        r15 = r60;
        r7 = r15 & 64;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x0548, code lost:
        if (r7 != 0) goto L_0x0588;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x054a, code lost:
        r8 = r13.f1442j;
        r5 = r3;
        r3 = r8.f1288d;
        r8 = r6.f1452c;
        r11 = r1.f1291b;
        r8.getClass();
        I0.s.q(r11, 18, r11, 18, -r8.f1287c, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x0568, code lost:
        if (r38 == 0) goto L_0x0589;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x056a, code lost:
        r3 = r13.f1442j;
        r3 = r3.f1288d;
        r10 = r6.f1452c;
        r11 = r1.f1291b;
        r10.getClass();
        I0.s.q(r11, 21, r11, 21, -r3.f1287c, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x0588, code lost:
        r5 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x0589, code lost:
        I0.s.n(r12, 18, r12, 12);
        r1.f1294e = r15;
        r1.f1293d = r15 & 7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x0599, code lost:
        if ((65536 & r15) == 0) goto L_0x065d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x059b, code lost:
        r8 = r13.n.f638a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x05a1, code lost:
        if ((r8 & 256) != 0) goto L_0x05a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x05a5, code lost:
        if ((r8 & com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_NONE) == 0) goto L_0x05a9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x05a9, code lost:
        I0.s.n(r12, 6, r12, 0);
        r12[0] = r12[0] - (r(r1.f1292c) * 0.0174532925199433d);
        I0.s.B(r12, r12, 6);
        r19 = r0;
        r16 = r2;
        r25 = r5;
        r10 = r12;
        r8 = 12;
        r11 = 0;
        r22 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x05d4, code lost:
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x05d6, code lost:
        if (r3 > 5) goto L_0x05e1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x05d8, code lost:
        r2[r3] = r12[r3 + 18];
        r3 = r3 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x05e3, code lost:
        if (r7 != 0) goto L_0x05e8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x05e5, code lost:
        D(r2, 0, r15, true);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x05e8, code lost:
        r52 = r12;
        r53 = r13;
        r6.f1452c.C(r2, 0, r57, r60, 1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x0604, code lost:
        if (r38 == 0) goto L_0x0623;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x0606, code lost:
        r19 = r0;
        r13 = r1;
        r10 = r2;
        r22 = 1;
        r25 = r5;
        r12 = 6;
        r11 = 12;
        r8 = 18;
        E(r2, r57, r60, 1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x0620, code lost:
        r5 = r53;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x0623, code lost:
        r19 = r0;
        r13 = r1;
        r10 = r2;
        r22 = 1;
        r8 = 18;
        r25 = r5;
        r12 = 6;
        r11 = 12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x0632, code lost:
        r0 = r5.n.f638a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x0638, code lost:
        if ((r0 & 256) == 0) goto L_0x0643;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x063a, code lost:
        r0 = r13.f1291b;
        F(r15, r10, r0, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x063f, code lost:
        r2 = r52;
        r4 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x0645, code lost:
        if ((r0 & com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_NONE) == 0) goto L_0x063f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x0647, code lost:
        G(r10, r13.f1291b, r15);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x064d, code lost:
        I0.s.n(r2, r12, r2, 0);
        I0.s.n(r2, r8, r2, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x0653, code lost:
        r13 = r5;
        r16 = r10;
        r8 = r11;
        r0 = r12;
        r10 = r2;
        r11 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x065d, code lost:
        r19 = r0;
        r10 = r2;
        r11 = 12;
        r25 = r5;
        r2 = r12;
        r5 = r13;
        r4 = 0;
        r12 = 6;
        r22 = 1;
        r13 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x066e, code lost:
        if ((r15 & 32) == 0) goto L_0x0653;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x0670, code lost:
        r0 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x0672, code lost:
        if (r0 > 5) goto L_0x067d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x0674, code lost:
        r10[r0] = r2[r0 + 18];
        r0 = r0 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x067d, code lost:
        r16 = r10;
        r54 = r13;
        r6.f1452c.C(r10, 0, r57, r60, 1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:159:0x0690, code lost:
        if (r38 == 0) goto L_0x06a5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x0692, code lost:
        r8 = 12;
        r10 = r2;
        r9 = 5;
        r11 = 0;
        r13 = r5;
        E(r16, r57, r60, 1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x06a5, code lost:
        r8 = 12;
        r10 = r2;
        r9 = 5;
        r11 = 0;
        r13 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x06aa, code lost:
        r0 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:163:0x06ab, code lost:
        if (r0 > r9) goto L_0x06b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x06ad, code lost:
        r10[r0 + 18] = r16[r0];
        r0 = r0 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x06b6, code lost:
        I0.s.n(r10, 18, r10, r8);
        r0 = r13.f1441i;
        r1 = r0.f1254c;
        r3 = r0.f1255d;
        r0 = r6.f1452c;
        r5 = r54;
        r7 = r5.f1291b;
        r0.getClass();
        I0.s.q(r7, 18, r7, 6, r1, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:166:0x06d9, code lost:
        if (r38 == 0) goto L_0x06f7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:167:0x06db, code lost:
        r0 = r13.f1441i;
        r1 = r0.f1254c;
        r3 = r0.f1255d;
        r0 = r6.f1452c;
        r5 = r5.f1291b;
        r0.getClass();
        I0.s.q(r5, 21, r5, 9, r1, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x06f7, code lost:
        I0.s.n(r10, 6, r10, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:169:0x06fb, code lost:
        r1 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:170:0x06fd, code lost:
        if (r1 >= 2) goto L_0x0725;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:171:0x06ff, code lost:
        r10[r1] = r10[r1] * 57.2957795130823d;
        r3 = r1 + 3;
        r10[r3] = r10[r3] * 57.2957795130823d;
        r3 = r1 + 12;
        r10[r3] = r10[r3] * 57.2957795130823d;
        r3 = r1 + 15;
        r10[r3] = r10[r3] * 57.2957795130823d;
        r1 = r1 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:172:0x0725, code lost:
        r10[r11] = I0.s.g(r10[r11]);
        r10[r8] = I0.s.g(r10[r8]);
        r3 = r25 + 1;
        r4 = r57;
        r2 = r16;
        r37 = r19;
        r0 = r22;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:173:0x0742, code lost:
        return 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x022e, code lost:
        r12 = r0;
        r29 = r3;
        r14 = r7;
        r13 = r8;
        r37 = r9;
        r38 = r10;
        r39 = r11;
        r15 = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x023b, code lost:
        if (r4 == true) goto L_0x0744;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x023e, code lost:
        if (r4 == true) goto L_0x0744;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0240, code lost:
        r0 = r13.f1439f[1];
        r2 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0247, code lost:
        if (r2 > 2) goto L_0x0289;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0259, code lost:
        if (java.lang.Math.abs(r29[r2][5]) >= 1.0E-15d) goto L_0x025f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x025b, code lost:
        r29[r2][5] = 1.0E-15d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x025f, code lost:
        r1 = r29[r2];
        r4 = 2;
        r7 = r1[2];
        r9 = r1[5];
        r7 = r7 / r9;
        r9 = r9 / java.lang.Math.abs(r9);
        r1 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x026e, code lost:
        if (r1 > r4) goto L_0x0286;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0270, code lost:
        r3 = r16[r2];
        r4 = r29[r2];
        r3[r1] = (r4[r1] - (r4[r1 + 3] * r7)) * r9;
        r1 = r1 + 1;
        r4 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0286, code lost:
        r2 = r2 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0289, code lost:
        r1 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x028d, code lost:
        if (r1 > 2) goto L_0x02c7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x028f, code lost:
        r5 = r0.f1290a;
        r7 = r16[2];
        r5[r1] = r7[r1];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0297, code lost:
        if (r38 == 0) goto L_0x02ba;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0299, code lost:
        r9 = r16[1][r1];
        r30 = r16[0][r1];
        r5[r1 + 3] = (((((r9 + r30) / 2.0d) - r7[r1]) * 2.0d) + ((r9 - r30) / 2.0d)) / 0.1d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x02ba, code lost:
        r5[r1 + 3] = 0.0d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x02bf, code lost:
        r0.f1292c = r57;
        r0.f1293d = 4;
        r1 = r1 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x02c7, code lost:
        r4 = r57;
        r1 = r13.f1439f[3];
        r7 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x02ce, code lost:
        if (r12 > r7) goto L_0x046a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x02d0, code lost:
        r7 = r16[r12];
        r9 = r7[0];
        r30 = r7[1];
        r9 = java.lang.Math.sqrt((r30 * r30) + (r9 * r9));
        r7 = r16[r12];
        r2 = r7[0] / r9;
        r9 = r7[1] / r9;
        r7 = r29[r12];
        r6.f1452c.getClass();
        r11 = r39;
        I0.s.r(r15, r7, r7, r11);
        r30 = r11[0];
        r34 = r11[1];
        r34 = (r34 * r34) + (r30 * r30);
        r30 = r11[2];
        r30 = (r30 * r30) + r34;
        r7 = java.lang.Math.sqrt(r34) / java.lang.Math.sqrt(r30);
        r47 = java.lang.Math.sqrt(1.0d - (r7 * r7));
        r18 = r29[r12];
        r4 = (r18[1] * r9) + (r18[0] * r2);
        r34 = r18[2];
        r61 = r0;
        r18 = r1;
        r0 = java.lang.Math.atan2(r34 / r7, r4);
        r4 = r29[r12];
        r14.getClass();
        r4 = java.lang.Math.sqrt(I0.s.e(r4));
        r34 = r29[r12];
        r35 = r34[r15];
        r41 = r34[4];
        r43 = r34[5];
        r34 = 1.0d / ((2.0d / r4) - (((r43 * r43) + ((r41 * r41) + (r35 * r35))) / 8.997011693402468E-10d));
        r30 = java.lang.Math.sqrt(1.0d - ((r30 / 8.997011693402468E-10d) / r34));
        r43 = 1.0d / r30;
        r4 = (1.0d - (r4 / r34)) * r43;
        r43 = r43 / java.lang.Math.sqrt(8.997011693402468E-10d * r34);
        r36 = r29[r12];
        r41 = ((r36[2] * r36[5]) + ((r36[1] * r36[4]) + (r36[0] * r36[r15]))) * r43;
        r43 = r30 + 1.0d;
        r49 = r43 / (1.0d - r30);
        r4 = java.lang.Math.atan((java.lang.Math.sqrt(r49) * r41) / (r4 + 1.0d)) * 2.0d;
        r17[r12][0] = I0.s.x((r0 - r4) + 3.141592653589793d);
        r15 = r17[r12];
        r15[1] = 0.0d;
        r15[2] = r43 * r34;
        r36 = r11;
        I0.s.A(r15, 0, r15, 0);
        r43 = r17[r12];
        r6.f1452c.getClass();
        I0.s.q(r43, 0, r43, 0, -r7, r47);
        r7 = r17[r12];
        I0.s.m(r7, 0, r7, 0);
        r7 = r17[r12];
        r7[0] = java.lang.Math.atan2(r9, r2) + r7[0];
        r2 = r17[r12];
        I0.s.A(r2, 0, r2, 0);
        r25 = 0;
        r21[0] = (1.0d - (java.lang.Math.cos(java.lang.Math.atan(java.lang.Math.tan(I0.s.x(r4 - r0) / 2.0d) / java.lang.Math.sqrt(r49)) * 2.0d) * r30)) * r34;
        r2 = 1;
        r21[1] = java.lang.Math.sqrt(I0.s.e(r16[r12]));
        r0 = 0;
        r1 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0445, code lost:
        if (r0 > r1) goto L_0x045a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x0447, code lost:
        r1 = r16[r12];
        r1[r0] = (r21[r25] / r21[r2]) * r1[r0];
        r0 = r0 + 1;
        r1 = 2;
        r2 = 1;
        r25 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x045a, code lost:
        r12 = r12 + 1;
        r4 = r57;
        r0 = r61;
        r1 = r18;
        r39 = r36;
        r7 = 2;
        r15 = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x046a, code lost:
        r61 = r0;
        r18 = r1;
        r1 = r7;
        r0 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x0470, code lost:
        if (r0 > r1) goto L_0x04cd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x0472, code lost:
        r2 = r18;
        r3 = r2.f1290a;
        r3[r0] = r17[r1][r0];
        r1 = r0 + 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x047e, code lost:
        if (r38 == 0) goto L_0x0495;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x0480, code lost:
        r3[r1] = ((r17[1][r0] - r17[0][r0]) / 0.1d) / 2.0d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x0495, code lost:
        r3[r1] = 0.0d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0498, code lost:
        r2.f1292c = r57;
        r2.f1293d = 4;
        r3 = r61;
        r7 = r3.f1290a;
        r7[r0] = r16[2][r0];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x04a8, code lost:
        if (r38 == 0) goto L_0x04bf;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int l(double r57, int r59, int r60, java.lang.StringBuffer r61) {
        /*
            r56 = this;
            r6 = r56
            r14 = r57
            r5 = r60
            r0 = r61
            r4 = 2
            int[] r1 = new int[r4]
            r2 = 1
            r3 = 6
            r1[r2] = r3
            r13 = 0
            r12 = 3
            r1[r13] = r12
            java.lang.Class r7 = java.lang.Double.TYPE
            java.lang.Object r1 = java.lang.reflect.Array.newInstance(r7, r1)
            double[][] r1 = (double[][]) r1
            int[] r8 = new int[r4]
            r8[r2] = r3
            r8[r13] = r12
            java.lang.Object r8 = java.lang.reflect.Array.newInstance(r7, r8)
            r16 = r8
            double[][] r16 = (double[][]) r16
            int[] r8 = new int[r4]
            r8[r2] = r3
            r8[r13] = r12
            java.lang.Object r7 = java.lang.reflect.Array.newInstance(r7, r8)
            r17 = r7
            double[][] r17 = (double[][]) r17
            double[] r11 = new double[r3]
            double[] r10 = new double[r3]
            I0.q r8 = r6.f1450a
            I0.c r9 = r8.f1440h
            I0.i[] r7 = r8.f1439f
            r7 = r7[r59]
            r12 = r5 & -6145(0xffffffffffffe7ff, float:NaN)
            int r3 = r7.f1294e
            r4 = r3 & -6145(0xffffffffffffe7ff, float:NaN)
            r3 = r3 & 256(0x100, float:3.59E-43)
            r21 = r10
            r10 = r5 & 256(0x100, float:3.59E-43)
            r59 = r3
            double r2 = r7.f1292c
            int r2 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            r3 = r1
            r0 = 0
            if (r2 != 0) goto L_0x006b
            int r2 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r2 == 0) goto L_0x006b
            if (r12 != r4) goto L_0x006b
            if (r10 == 0) goto L_0x0064
            if (r59 == 0) goto L_0x006b
        L_0x0064:
            r7.f1294e = r5
            r0 = r5 & 7
            r7.f1293d = r0
            return r13
        L_0x006b:
            I0.i[] r2 = r8.f1438e
            r4 = 1
            r2 = r2[r4]
            r2.f1292c = r0
            r23 = r0
            if (r10 == 0) goto L_0x007a
            r0 = r13
        L_0x0077:
            r1 = r61
            goto L_0x007c
        L_0x007a:
            r0 = 2
            goto L_0x0077
        L_0x007c:
            if (r1 == 0) goto L_0x0081
            r1.setLength(r13)
        L_0x0081:
            r2 = -1
            r4 = r2
        L_0x0083:
            r12 = r0
        L_0x0084:
            I0.s r7 = r6.f1452c
            r26 = 4591870180066957722(0x3fb999999999999a, double:0.1)
            r13 = 2
            if (r12 > r13) goto L_0x022e
            if (r12 != 0) goto L_0x0093
            double r26 = r14 - r26
            goto L_0x009b
        L_0x0093:
            r4 = 1
            if (r12 != r4) goto L_0x0099
            double r26 = r14 + r26
            goto L_0x009b
        L_0x0099:
            r26 = r14
        L_0x009b:
            r4 = r3[r12]
            I0.n r13 = r6.f1454e
            r29 = 0
            r36 = r7
            r7 = r13
            r13 = r8
            r37 = r9
            r8 = r26
            r38 = r10
            r10 = r29
            r39 = r11
            r11 = r4
            r18 = r12
            r4 = 3
            r12 = r61
            int r7 = r7.n(r8, r10, r11, r12)
            if (r7 != r2) goto L_0x00bc
            return r7
        L_0x00bc:
            r7 = r5 | 256(0x100, float:3.59E-43)
            r8 = r3[r18]
            r9 = 6
            double[] r10 = new double[r9]
            I0.h r9 = new I0.h
            r9.<init>()
            I0.c r11 = new I0.c
            r11.<init>()
            I0.s r12 = r6.f1452c
            r31 = 0
            r35 = -1
            r29 = r12
            r30 = r8
            r32 = r26
            r34 = r7
            r29.C(r30, r31, r32, r34, r35)
            I0.s r12 = r6.f1452c
            r31 = 3
            r35 = -1
            r29 = r12
            r30 = r8
            r32 = r26
            r34 = r7
            r29.C(r30, r31, r32, r34, r35)
            I0.c r12 = r13.f1440h
            r29 = r3
            double r2 = r12.f1252a
            r4 = r26
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            r26 = 4702519064147263488(0x4142b42c80000000, double:2451545.0)
            if (r2 != 0) goto L_0x0102
            r11 = r12
            goto L_0x010c
        L_0x0102:
            int r2 = (r4 > r26 ? 1 : (r4 == r26 ? 0 : -1))
            if (r2 != 0) goto L_0x0109
            I0.c r11 = r13.f1441i
            goto L_0x010c
        L_0x0109:
            r6.e(r4, r7, r11)
        L_0x010c:
            r2 = r7 & 64
            if (r2 != 0) goto L_0x01af
            I0.h r3 = r13.f1442j
            r12 = r0
            double r0 = r3.f1285a
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x011b
            r9 = r3
            goto L_0x014d
        L_0x011b:
            int r0 = (r4 > r26 ? 1 : (r4 == r26 ? 0 : -1))
            if (r0 != 0) goto L_0x0122
            I0.h r9 = r13.f1443k
            goto L_0x014d
        L_0x0122:
            I0.h r0 = r13.f1444l
            double r14 = r0.f1285a
            int r1 = (r4 > r14 ? 1 : (r4 == r14 ? 0 : -1))
            if (r1 != 0) goto L_0x012c
            r9 = r0
            goto L_0x014d
        L_0x012c:
            double[] r0 = r9.f1286b
            r14 = r36
            r14.y(r4, r7, r0)
            r9.f1285a = r4
            double[] r0 = r9.f1286b
            r1 = 1
            r3 = r0[r1]
            double r3 = java.lang.Math.sin(r3)
            r9.f1287c = r3
            double[] r0 = r9.f1286b
            r3 = r0[r1]
            double r0 = java.lang.Math.cos(r3)
            r9.f1288d = r0
            o(r9, r11)
        L_0x014d:
            r0 = 0
            r1 = 2
        L_0x014f:
            if (r0 > r1) goto L_0x0174
            r3 = 0
            r4 = r8[r3]
            double[][] r7 = r9.f1289e
            r14 = r7[r3]
            r26 = r14[r0]
            double r4 = r4 * r26
            r3 = 1
            r14 = r8[r3]
            r20 = r7[r3]
            r26 = r20[r0]
            double r14 = r14 * r26
            double r14 = r14 + r4
            r3 = r8[r1]
            r5 = r7[r1]
            r26 = r5[r0]
            double r3 = r3 * r26
            double r3 = r3 + r14
            r10[r0] = r3
            int r0 = r0 + 1
            goto L_0x014f
        L_0x0174:
            r0 = 0
        L_0x0175:
            if (r0 > r1) goto L_0x01a2
            int r1 = r0 + 3
            r3 = 3
            r4 = r8[r3]
            double[][] r7 = r9.f1289e
            r14 = 0
            r15 = r7[r14]
            r14 = r15[r0]
            double r4 = r4 * r14
            r14 = 4
            r26 = r8[r14]
            r14 = 1
            r15 = r7[r14]
            r14 = r15[r0]
            double r26 = r26 * r14
            double r26 = r26 + r4
            r4 = 5
            r14 = r8[r4]
            r5 = 2
            r7 = r7[r5]
            r31 = r7[r0]
            double r14 = r14 * r31
            double r14 = r14 + r26
            r10[r1] = r14
            int r0 = r0 + 1
            r1 = 2
            goto L_0x0175
        L_0x01a2:
            r3 = 3
            r4 = 5
            r0 = 0
        L_0x01a5:
            if (r0 > r4) goto L_0x01b1
            r4 = r10[r0]
            r8[r0] = r4
            int r0 = r0 + 1
            r4 = 5
            goto L_0x01a5
        L_0x01af:
            r12 = r0
            r3 = 3
        L_0x01b1:
            double r0 = r11.f1254c
            double r4 = r11.f1255d
            I0.s r7 = r6.f1452c
            r7.getClass()
            r41 = 0
            r43 = 0
            r40 = r8
            r42 = r8
            r44 = r0
            r46 = r4
            I0.s.q(r40, r41, r42, r43, r44, r46)
            double r0 = r11.f1254c
            double r4 = r11.f1255d
            I0.s r7 = r6.f1452c
            r7.getClass()
            r41 = 3
            r43 = 3
            r40 = r8
            r42 = r8
            r44 = r0
            r46 = r4
            I0.s.q(r40, r41, r42, r43, r44, r46)
            if (r2 != 0) goto L_0x0213
            double r0 = r9.f1287c
            double r4 = r9.f1288d
            I0.s r2 = r6.f1452c
            r2.getClass()
            r41 = 0
            r43 = 0
            r40 = r8
            r42 = r8
            r44 = r0
            r46 = r4
            I0.s.q(r40, r41, r42, r43, r44, r46)
            double r0 = r9.f1287c
            double r4 = r9.f1288d
            I0.s r2 = r6.f1452c
            r2.getClass()
            r41 = 3
            r43 = 3
            r40 = r8
            r42 = r8
            r44 = r0
            r46 = r4
            I0.s.q(r40, r41, r42, r43, r44, r46)
        L_0x0213:
            int r0 = r18 + 1
            r14 = r57
            r5 = r60
            r1 = r61
            r8 = r13
            r3 = r29
            r9 = r37
            r10 = r38
            r11 = r39
            r2 = -1
            r4 = 0
            r13 = 0
            r55 = r12
            r12 = r0
            r0 = r55
            goto L_0x0084
        L_0x022e:
            r12 = r0
            r29 = r3
            r14 = r7
            r13 = r8
            r37 = r9
            r38 = r10
            r39 = r11
            r15 = 3
            r0 = -2
            if (r4 == r0) goto L_0x0744
            r0 = -3
            if (r4 == r0) goto L_0x0744
            I0.i[] r0 = r13.f1439f
            r1 = 1
            r0 = r0[r1]
            r2 = r12
        L_0x0246:
            r1 = 2
            if (r2 > r1) goto L_0x0289
            r1 = r29[r2]
            r3 = 5
            r4 = r1[r3]
            double r4 = java.lang.Math.abs(r4)
            r7 = 4382569440205035030(0x3cd203af9ee75616, double:1.0E-15)
            int r1 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r1 >= 0) goto L_0x025f
            r1 = r29[r2]
            r1[r3] = r7
        L_0x025f:
            r1 = r29[r2]
            r4 = 2
            r7 = r1[r4]
            r9 = r1[r3]
            double r7 = r7 / r9
            double r30 = java.lang.Math.abs(r9)
            double r9 = r9 / r30
            r1 = 0
        L_0x026e:
            if (r1 > r4) goto L_0x0286
            r3 = r16[r2]
            r4 = r29[r2]
            r30 = r4[r1]
            int r5 = r1 + 3
            r32 = r4[r5]
            double r32 = r32 * r7
            double r30 = r30 - r32
            double r30 = r30 * r9
            r3[r1] = r30
            int r1 = r1 + 1
            r4 = 2
            goto L_0x026e
        L_0x0286:
            int r2 = r2 + 1
            goto L_0x0246
        L_0x0289:
            r1 = 0
        L_0x028a:
            r2 = 4611686018427387904(0x4000000000000000, double:2.0)
            r4 = 2
            if (r1 > r4) goto L_0x02c7
            double[] r5 = r0.f1290a
            r7 = r16[r4]
            r8 = r7[r1]
            r5[r1] = r8
            if (r38 == 0) goto L_0x02ba
            r4 = 1
            r8 = r16[r4]
            r9 = r8[r1]
            r4 = 0
            r8 = r16[r4]
            r30 = r8[r1]
            double r32 = r9 - r30
            double r32 = r32 / r2
            double r9 = r9 + r30
            double r9 = r9 / r2
            r30 = r7[r1]
            double r9 = r9 - r30
            int r4 = r1 + 3
            double r9 = r9 * r2
            double r9 = r9 + r32
            double r9 = r9 / r26
            r5[r4] = r9
        L_0x02b7:
            r4 = r57
            goto L_0x02bf
        L_0x02ba:
            int r2 = r1 + 3
            r5[r2] = r23
            goto L_0x02b7
        L_0x02bf:
            r0.f1292c = r4
            r2 = 4
            r0.f1293d = r2
            int r1 = r1 + 1
            goto L_0x028a
        L_0x02c7:
            r4 = r57
            I0.i[] r1 = r13.f1439f
            r1 = r1[r15]
            r7 = 2
        L_0x02ce:
            if (r12 > r7) goto L_0x046a
            r7 = r16[r12]
            r8 = 0
            r9 = r7[r8]
            double r9 = r9 * r9
            r11 = 1
            r30 = r7[r11]
            double r30 = r30 * r30
            double r30 = r30 + r9
            double r9 = java.lang.Math.sqrt(r30)
            r7 = r16[r12]
            r30 = r7[r8]
            double r2 = r30 / r9
            r30 = r7[r11]
            double r9 = r30 / r9
            r7 = r29[r12]
            I0.s r11 = r6.f1452c
            r11.getClass()
            r11 = r39
            I0.s.r(r15, r7, r7, r11)
            r30 = r11[r8]
            double r30 = r30 * r30
            r7 = 1
            r34 = r11[r7]
            double r34 = r34 * r34
            double r34 = r34 + r30
            r7 = 2
            r30 = r11[r7]
            double r30 = r30 * r30
            double r30 = r30 + r34
            double r7 = java.lang.Math.sqrt(r30)
            double r34 = java.lang.Math.sqrt(r34)
            double r7 = r34 / r7
            double r34 = r7 * r7
            r39 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r34 = r39 - r34
            double r47 = java.lang.Math.sqrt(r34)
            r18 = r29[r12]
            r25 = 0
            r34 = r18[r25]
            double r34 = r34 * r2
            r22 = 1
            r41 = r18[r22]
            double r41 = r41 * r9
            double r4 = r41 + r34
            r20 = 2
            r34 = r18[r20]
            r61 = r0
            r18 = r1
            double r0 = r34 / r7
            double r0 = java.lang.Math.atan2(r0, r4)
            r4 = r29[r12]
            r14.getClass()
            double r4 = I0.s.e(r4)
            double r4 = java.lang.Math.sqrt(r4)
            r34 = r29[r12]
            r35 = r34[r15]
            double r35 = r35 * r35
            r28 = 4
            r41 = r34[r28]
            double r41 = r41 * r41
            double r41 = r41 + r35
            r35 = 5
            r43 = r34[r35]
            double r43 = r43 * r43
            double r43 = r43 + r41
            r32 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r34 = r32 / r4
            r41 = 4471768606512584721(0x3e0ee9daeced1811, double:8.997011693402468E-10)
            double r43 = r43 / r41
            double r34 = r34 - r43
            double r34 = r39 / r34
            double r30 = r30 / r41
            double r30 = r30 / r34
            double r30 = r39 - r30
            double r30 = java.lang.Math.sqrt(r30)
            double r43 = r39 / r30
            double r4 = r4 / r34
            double r4 = r39 - r4
            double r4 = r4 * r43
            double r41 = r41 * r34
            double r41 = java.lang.Math.sqrt(r41)
            double r43 = r43 / r41
            r36 = r29[r12]
            r25 = 0
            r41 = r36[r25]
            r45 = r36[r15]
            double r41 = r41 * r45
            r22 = 1
            r45 = r36[r22]
            r28 = 4
            r49 = r36[r28]
            double r45 = r45 * r49
            double r45 = r45 + r41
            r20 = 2
            r41 = r36[r20]
            r49 = 5
            r50 = r36[r49]
            double r41 = r41 * r50
            double r41 = r41 + r45
            double r41 = r41 * r43
            double r43 = r30 + r39
            double r45 = r39 - r30
            double r49 = r43 / r45
            double r45 = java.lang.Math.sqrt(r49)
            double r45 = r45 * r41
            double r4 = r4 + r39
            double r45 = r45 / r4
            double r4 = java.lang.Math.atan(r45)
            r32 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r4 = r4 * r32
            r36 = r17[r12]
            double r41 = r0 - r4
            r45 = 4614256656552045848(0x400921fb54442d18, double:3.141592653589793)
            double r41 = r41 + r45
            double r41 = I0.s.x(r41)
            r15 = 0
            r36[r15] = r41
            r15 = r17[r12]
            r22 = 1
            r15[r22] = r23
            double r43 = r43 * r34
            r20 = 2
            r15[r20] = r43
            r36 = r11
            r11 = 0
            I0.s.A(r15, r11, r15, r11)
            r43 = r17[r12]
            double r7 = -r7
            I0.s r11 = r6.f1452c
            r11.getClass()
            r42 = 0
            r44 = 0
            r41 = r43
            r45 = r7
            I0.s.q(r41, r42, r43, r44, r45, r47)
            r7 = r17[r12]
            r8 = 0
            I0.s.m(r7, r8, r7, r8)
            r7 = r17[r12]
            r41 = r7[r8]
            double r2 = java.lang.Math.atan2(r9, r2)
            double r2 = r2 + r41
            r7[r8] = r2
            r2 = r17[r12]
            I0.s.A(r2, r8, r2, r8)
            double r4 = r4 - r0
            double r0 = I0.s.x(r4)
            r2 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r0 = r0 / r2
            double r0 = java.lang.Math.tan(r0)
            double r4 = java.lang.Math.sqrt(r49)
            double r0 = r0 / r4
            double r0 = java.lang.Math.atan(r0)
            double r0 = r0 * r2
            double r0 = java.lang.Math.cos(r0)
            double r0 = r0 * r30
            double r39 = r39 - r0
            double r39 = r39 * r34
            r25 = 0
            r21[r25] = r39
            r0 = r16[r12]
            double r0 = I0.s.e(r0)
            double r0 = java.lang.Math.sqrt(r0)
            r2 = 1
            r21[r2] = r0
            r0 = r25
            r1 = 2
        L_0x0445:
            if (r0 > r1) goto L_0x045a
            r1 = r16[r12]
            r3 = r1[r0]
            r7 = r21[r25]
            r9 = r21[r2]
            double r7 = r7 / r9
            double r7 = r7 * r3
            r1[r0] = r7
            int r0 = r0 + 1
            r1 = 2
            r2 = 1
            r25 = 0
            goto L_0x0445
        L_0x045a:
            int r12 = r12 + 1
            r4 = r57
            r0 = r61
            r1 = r18
            r39 = r36
            r2 = 4611686018427387904(0x4000000000000000, double:2.0)
            r7 = 2
            r15 = 3
            goto L_0x02ce
        L_0x046a:
            r61 = r0
            r18 = r1
            r1 = r7
            r0 = 0
        L_0x0470:
            if (r0 > r1) goto L_0x04cd
            r2 = r18
            double[] r3 = r2.f1290a
            r4 = r17[r1]
            r7 = r4[r0]
            r3[r0] = r7
            int r1 = r0 + 3
            if (r38 == 0) goto L_0x0495
            r4 = 1
            r5 = r17[r4]
            r4 = r5[r0]
            r7 = 0
            r8 = r17[r7]
            r7 = r8[r0]
            double r4 = r4 - r7
            double r4 = r4 / r26
            r7 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r4 = r4 / r7
            r3[r1] = r4
        L_0x0492:
            r4 = r57
            goto L_0x0498
        L_0x0495:
            r3[r1] = r23
            goto L_0x0492
        L_0x0498:
            r2.f1292c = r4
            r1 = 4
            r2.f1293d = r1
            r3 = r61
            double[] r7 = r3.f1290a
            r15 = 2
            r8 = r16[r15]
            r9 = r8[r0]
            r7[r0] = r9
            if (r38 == 0) goto L_0x04bf
            int r8 = r0 + 3
            r9 = 1
            r10 = r16[r9]
            r9 = r10[r0]
            r11 = 0
            r12 = r16[r11]
            r11 = r12[r0]
            double r9 = r9 - r11
            double r9 = r9 / r26
            r11 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r9 = r9 / r11
            r7[r8] = r9
            goto L_0x04c5
        L_0x04bf:
            r11 = 4611686018427387904(0x4000000000000000, double:2.0)
            int r8 = r0 + 3
            r7[r8] = r23
        L_0x04c5:
            int r0 = r0 + 1
            r18 = r2
            r61 = r3
            r1 = r15
            goto L_0x0470
        L_0x04cd:
            r4 = r57
            r15 = r1
            r0 = 6
            double[] r2 = new double[r0]
            r0 = 1
            r3 = 0
        L_0x04d5:
            if (r3 > r0) goto L_0x0742
            if (r3 != 0) goto L_0x04e0
            I0.i[] r1 = r13.f1439f
            r1 = r1[r0]
            r18 = 3
            goto L_0x04e6
        L_0x04e0:
            I0.i[] r0 = r13.f1439f
            r18 = 3
            r1 = r0[r18]
        L_0x04e6:
            r0 = 0
        L_0x04e7:
            double[] r7 = r1.f1291b
            int r8 = r7.length
            if (r0 >= r8) goto L_0x04f1
            r7[r0] = r23
            int r0 = r0 + 1
            goto L_0x04e7
        L_0x04f1:
            r0 = 0
        L_0x04f2:
            double[] r12 = r1.f1291b
            r7 = 5
            if (r0 > r7) goto L_0x0502
            int r7 = r0 + 6
            double[] r8 = r1.f1290a
            r9 = r8[r0]
            r12[r7] = r9
            int r0 = r0 + 1
            goto L_0x04f2
        L_0x0502:
            r14.getClass()
            r0 = 6
            r7 = 0
            I0.s.n(r12, r0, r12, r7)
            r0 = r37
            double r7 = r0.f1254c
            double r7 = -r7
            double r9 = r0.f1255d
            I0.s r11 = r6.f1452c
            double[] r15 = r1.f1291b
            r11.getClass()
            r27 = 6
            r29 = 18
            r26 = r15
            r28 = r15
            r30 = r7
            r32 = r9
            I0.s.q(r26, r27, r28, r29, r30, r32)
            if (r38 == 0) goto L_0x0544
            double r7 = r0.f1254c
            double r7 = -r7
            double r9 = r0.f1255d
            I0.s r11 = r6.f1452c
            double[] r15 = r1.f1291b
            r11.getClass()
            r27 = 9
            r29 = 21
            r26 = r15
            r28 = r15
            r30 = r7
            r32 = r9
            I0.s.q(r26, r27, r28, r29, r30, r32)
        L_0x0544:
            r15 = r60
            r7 = r15 & 64
            if (r7 != 0) goto L_0x0588
            I0.h r8 = r13.f1442j
            double r9 = r8.f1287c
            double r9 = -r9
            r5 = r3
            double r3 = r8.f1288d
            I0.s r8 = r6.f1452c
            double[] r11 = r1.f1291b
            r8.getClass()
            r27 = 18
            r29 = 18
            r26 = r11
            r28 = r11
            r30 = r9
            r32 = r3
            I0.s.q(r26, r27, r28, r29, r30, r32)
            if (r38 == 0) goto L_0x0589
            I0.h r3 = r13.f1442j
            double r8 = r3.f1287c
            double r8 = -r8
            double r3 = r3.f1288d
            I0.s r10 = r6.f1452c
            double[] r11 = r1.f1291b
            r10.getClass()
            r27 = 21
            r29 = 21
            r26 = r11
            r28 = r11
            r30 = r8
            r32 = r3
            I0.s.q(r26, r27, r28, r29, r30, r32)
            goto L_0x0589
        L_0x0588:
            r5 = r3
        L_0x0589:
            r4 = 18
            r3 = 12
            I0.s.n(r12, r4, r12, r3)
            r1.f1294e = r15
            r8 = r15 & 7
            r1.f1293d = r8
            r8 = 65536(0x10000, float:9.18355E-41)
            r8 = r8 & r15
            if (r8 == 0) goto L_0x065d
            H0.W0 r8 = r13.n
            int r8 = r8.f638a
            r9 = r8 & 256(0x100, float:3.59E-43)
            if (r9 != 0) goto L_0x05a7
            r8 = r8 & 512(0x200, float:7.175E-43)
            if (r8 == 0) goto L_0x05a9
        L_0x05a7:
            r10 = 6
            goto L_0x05d4
        L_0x05a9:
            r8 = 0
            r10 = 6
            I0.s.n(r12, r10, r12, r8)
            r16 = r12[r8]
            double r3 = r1.f1292c
            double r3 = r6.r(r3)
            r25 = 4580687790476533050(0x3f91df46a2529d3a, double:0.0174532925199433)
            double r3 = r3 * r25
            double r16 = r16 - r3
            r12[r8] = r16
            I0.s.B(r12, r12, r10)
            r19 = r0
            r16 = r2
            r25 = r5
            r0 = r10
            r10 = r12
            r8 = 12
            r9 = 5
            r11 = 0
            r22 = 1
            goto L_0x06fb
        L_0x05d4:
            r3 = 0
            r11 = 5
        L_0x05d6:
            if (r3 > r11) goto L_0x05e1
            int r8 = r3 + 18
            r8 = r12[r8]
            r2[r3] = r8
            int r3 = r3 + 1
            goto L_0x05d6
        L_0x05e1:
            r3 = 1
            r9 = 0
            if (r7 != 0) goto L_0x05e8
            r6.D(r2, r9, r15, r3)
        L_0x05e8:
            I0.s r7 = r6.f1452c
            r16 = 0
            r17 = 1
            r8 = r2
            r19 = r9
            r9 = r16
            r16 = r10
            r21 = r11
            r10 = r57
            r52 = r12
            r12 = r60
            r53 = r13
            r13 = r17
            r7.C(r8, r9, r10, r12, r13)
            if (r38 == 0) goto L_0x0623
            r7 = 1
            r19 = r0
            r0 = r56
            r13 = r1
            r1 = r2
            r10 = r2
            r22 = r3
            r25 = r5
            r12 = r16
            r11 = 12
            r2 = r57
            r8 = r4
            r9 = 2
            r4 = r60
            r5 = r7
            r0.E(r1, r2, r4, r5)
        L_0x0620:
            r5 = r53
            goto L_0x0632
        L_0x0623:
            r19 = r0
            r13 = r1
            r10 = r2
            r22 = r3
            r8 = r4
            r25 = r5
            r12 = r16
            r9 = 2
            r11 = 12
            goto L_0x0620
        L_0x0632:
            H0.W0 r0 = r5.n
            int r0 = r0.f638a
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x0643
            double[] r0 = r13.f1291b
            r6.F(r15, r10, r0, r0)
        L_0x063f:
            r2 = r52
            r4 = 0
            goto L_0x064d
        L_0x0643:
            r0 = r0 & 512(0x200, float:7.175E-43)
            if (r0 == 0) goto L_0x063f
            double[] r0 = r13.f1291b
            r6.G(r10, r0, r15)
            goto L_0x063f
        L_0x064d:
            I0.s.n(r2, r12, r2, r4)
            I0.s.n(r2, r8, r2, r11)
        L_0x0653:
            r13 = r5
            r16 = r10
            r8 = r11
            r0 = r12
            r9 = 5
            r10 = r2
            r11 = r4
            goto L_0x06fb
        L_0x065d:
            r19 = r0
            r10 = r2
            r11 = r3
            r8 = r4
            r25 = r5
            r2 = r12
            r5 = r13
            r4 = 0
            r9 = 2
            r12 = 6
            r22 = 1
            r13 = r1
            r0 = r15 & 32
            if (r0 == 0) goto L_0x0653
            r0 = r4
            r3 = 5
        L_0x0672:
            if (r0 > r3) goto L_0x067d
            int r1 = r0 + 18
            r16 = r2[r1]
            r10[r0] = r16
            int r0 = r0 + 1
            goto L_0x0672
        L_0x067d:
            I0.s r7 = r6.f1452c
            r0 = 0
            r1 = 1
            r8 = r10
            r9 = r0
            r16 = r10
            r0 = r11
            r10 = r57
            r12 = r60
            r54 = r13
            r13 = r1
            r7.C(r8, r9, r10, r12, r13)
            if (r38 == 0) goto L_0x06a5
            r7 = 1
            r8 = r0
            r0 = r56
            r1 = r16
            r10 = r2
            r9 = r3
            r2 = r57
            r11 = r4
            r4 = r60
            r13 = r5
            r5 = r7
            r0.E(r1, r2, r4, r5)
            goto L_0x06aa
        L_0x06a5:
            r8 = r0
            r10 = r2
            r9 = r3
            r11 = r4
            r13 = r5
        L_0x06aa:
            r0 = r11
        L_0x06ab:
            if (r0 > r9) goto L_0x06b6
            int r1 = r0 + 18
            r2 = r16[r0]
            r10[r1] = r2
            int r0 = r0 + 1
            goto L_0x06ab
        L_0x06b6:
            r0 = 18
            I0.s.n(r10, r0, r10, r8)
            I0.c r0 = r13.f1441i
            double r1 = r0.f1254c
            double r3 = r0.f1255d
            I0.s r0 = r6.f1452c
            r5 = r54
            double[] r7 = r5.f1291b
            r0.getClass()
            r27 = 18
            r29 = 6
            r26 = r7
            r28 = r7
            r30 = r1
            r32 = r3
            I0.s.q(r26, r27, r28, r29, r30, r32)
            if (r38 == 0) goto L_0x06f7
            I0.c r0 = r13.f1441i
            double r1 = r0.f1254c
            double r3 = r0.f1255d
            I0.s r0 = r6.f1452c
            double[] r5 = r5.f1291b
            r0.getClass()
            r27 = 21
            r29 = 9
            r26 = r5
            r28 = r5
            r30 = r1
            r32 = r3
            I0.s.q(r26, r27, r28, r29, r30, r32)
        L_0x06f7:
            r0 = 6
            I0.s.n(r10, r0, r10, r11)
        L_0x06fb:
            r1 = r11
            r2 = 2
        L_0x06fd:
            if (r1 >= r2) goto L_0x0725
            r3 = r10[r1]
            r20 = 4633260481411531253(0x404ca5dc1a63c1f5, double:57.2957795130823)
            double r3 = r3 * r20
            r10[r1] = r3
            int r3 = r1 + 3
            r4 = r10[r3]
            double r4 = r4 * r20
            r10[r3] = r4
            int r3 = r1 + 12
            r4 = r10[r3]
            double r4 = r4 * r20
            r10[r3] = r4
            int r3 = r1 + 15
            r4 = r10[r3]
            double r4 = r4 * r20
            r10[r3] = r4
            int r1 = r1 + 1
            goto L_0x06fd
        L_0x0725:
            r3 = r10[r11]
            double r3 = I0.s.g(r3)
            r10[r11] = r3
            r3 = r10[r8]
            double r3 = I0.s.g(r3)
            r10[r8] = r3
            int r3 = r25 + 1
            r4 = r57
            r15 = r2
            r2 = r16
            r37 = r19
            r0 = r22
            goto L_0x04d5
        L_0x0742:
            r11 = 0
            return r11
        L_0x0744:
            r18 = r15
            r19 = r37
            r36 = r39
            r0 = 6
            r2 = 2
            r11 = 0
            r22 = 1
            r15 = r60
            r1 = r61
            r0 = r12
            r8 = r13
            r5 = r15
            r9 = r19
            r3 = r29
            r10 = r38
            r2 = -1
            r14 = r57
            r13 = r11
            r11 = r36
            goto L_0x0083
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.r.l(double, int, int, java.lang.StringBuffer):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:152:0x02cc, code lost:
        if (C(r4, r14 | 64, true, r11, r40) != 0) goto L_0x0094;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0092, code lost:
        if (C(r1, r5 | 64, true, r11, r40) != 0) goto L_0x0094;
     */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x01c4 A[LOOP:12: B:100:0x01c2->B:101:0x01c4, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x01cf  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x01f0  */
    /* JADX WARNING: Removed duplicated region for block: B:208:0x0410  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00f9  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0113  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x017d  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0191  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x01a5 A[LOOP:10: B:89:0x01a3->B:90:0x01a5, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x01b8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int m(double r36, int r38, int r39, java.lang.StringBuffer r40) {
        /*
            r35 = this;
            r7 = r35
            r6 = r38
            r5 = r39
            I0.p r8 = r7.f1451b
            r12 = 1
            r13 = 0
            r14 = 0
            r9 = r36
            r11 = r38
            r15 = r40
            int r0 = r8.d(r9, r11, r12, r13, r14, r15)
            r15 = -1
            if (r0 != r15) goto L_0x0019
            return r15
        L_0x0019:
            r4 = 5
            r16 = 0
            r0 = 32768(0x8000, float:4.5918E-41)
            r1 = 10
            r2 = 6
            r18 = 0
            r3 = 3
            if (r6 != 0) goto L_0x0203
            double[] r6 = new double[r2]
            double[] r15 = new double[r2]
            double[] r8 = new double[r3]
            double[] r9 = new double[r2]
            double[] r10 = new double[r2]
            double[] r11 = new double[r2]
            I0.q r2 = r7.f1450a
            I0.i[] r3 = r2.f1438e
            r12 = r3[r18]
            r13 = r3[r1]
            r1 = r5 & -6145(0xffffffffffffe7ff, float:NaN)
            int r3 = r12.f1294e
            r3 = r3 & -6145(0xffffffffffffe7ff, float:NaN)
            if (r1 != r3) goto L_0x004b
            r12.f1294e = r5
            r0 = r5 & 7
            r12.f1293d = r0
            goto L_0x051b
        L_0x004b:
            r0 = r0 & r5
            double[] r3 = r12.f1290a
            if (r0 == 0) goto L_0x00a5
            H0.L1 r0 = r2.f1445m
            double r0 = r0.f506d
            r38 = r15
            double r14 = r12.f1292c
            int r21 = (r0 > r14 ? 1 : (r0 == r14 ? 0 : -1))
            if (r21 != 0) goto L_0x0079
            int r0 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
            if (r0 != 0) goto L_0x0061
            goto L_0x0079
        L_0x0061:
            r0 = r18
        L_0x0063:
            if (r0 > r4) goto L_0x0072
            H0.L1 r1 = r2.f1445m
            java.io.Serializable r1 = r1.f507e
            double[] r1 = (double[]) r1
            r14 = r1[r0]
            r11[r0] = r14
            int r0 = r0 + 1
            goto L_0x0063
        L_0x0072:
            r29 = r2
            r14 = r3
            r15 = r4
            r30 = r6
            goto L_0x0097
        L_0x0079:
            r21 = r5 | 64
            r22 = 1
            r0 = r35
            r29 = r2
            r1 = r14
            r14 = r3
            r15 = 3
            r3 = r21
            r15 = r4
            r4 = r22
            r5 = r11
            r30 = r6
            r6 = r40
            int r0 = r0.C(r1, r3, r4, r5, r6)
            if (r0 == 0) goto L_0x0097
        L_0x0094:
            r13 = -1
            goto L_0x0448
        L_0x0097:
            r0 = r18
        L_0x0099:
            if (r0 > r15) goto L_0x00b8
            r1 = r11[r0]
            r3 = r14[r0]
            double r1 = r1 + r3
            r11[r0] = r1
            int r0 = r0 + 1
            goto L_0x0099
        L_0x00a5:
            r29 = r2
            r14 = r3
            r30 = r6
            r38 = r15
            r15 = r4
            r0 = r18
        L_0x00af:
            if (r0 > r15) goto L_0x00b8
            r1 = r14[r0]
            r11[r0] = r1
            int r0 = r0 + 1
            goto L_0x00af
        L_0x00b8:
            int r0 = r12.f1293d
            r1 = 4
            if (r0 == r1) goto L_0x00db
            r14 = r39
            r0 = r14 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L_0x00c6
        L_0x00c3:
            r6 = r30
            goto L_0x00de
        L_0x00c6:
            r0 = r18
        L_0x00c8:
            if (r0 > r15) goto L_0x00d8
            r2 = r11[r0]
            double[] r4 = r13.f1290a
            r5 = r4[r0]
            double r2 = r2 - r5
            r6 = r30
            r6[r0] = r2
            int r0 = r0 + 1
            goto L_0x00c8
        L_0x00d8:
            r6 = r30
            goto L_0x00e9
        L_0x00db:
            r14 = r39
            goto L_0x00c3
        L_0x00de:
            r0 = r18
        L_0x00e0:
            if (r0 > r15) goto L_0x00e9
            r2 = r11[r0]
            r6[r0] = r2
            int r0 = r0 + 1
            goto L_0x00e0
        L_0x00e9:
            r0 = r14 & 16
            if (r0 != 0) goto L_0x018d
            r2 = r14 & 8
            if (r2 != 0) goto L_0x00f5
            r3 = r14 & 16384(0x4000, float:2.2959E-41)
            if (r3 == 0) goto L_0x018d
        L_0x00f5:
            r3 = r18
        L_0x00f7:
            if (r3 > r15) goto L_0x010d
            r4 = r11[r3]
            r9[r3] = r4
            int r4 = r12.f1293d
            if (r4 != r1) goto L_0x0104
            r10[r3] = r16
            goto L_0x010a
        L_0x0104:
            double[] r4 = r13.f1290a
            r21 = r4[r3]
            r10[r3] = r21
        L_0x010a:
            int r3 = r3 + 1
            goto L_0x00f7
        L_0x010d:
            r3 = r18
            r4 = r3
        L_0x0110:
            r5 = 1
            if (r3 > r5) goto L_0x0179
            r13 = r18
        L_0x0115:
            r5 = 2
            if (r13 > r5) goto L_0x0129
            r21 = r9[r13]
            r8[r13] = r21
            r5 = r14 & 16384(0x4000, float:2.2959E-41)
            if (r5 != 0) goto L_0x0126
            r23 = r10[r13]
            double r21 = r21 - r23
            r8[r13] = r21
        L_0x0126:
            int r13 = r13 + 1
            goto L_0x0115
        L_0x0129:
            I0.s r5 = r7.f1452c
            r5.getClass()
            double r21 = I0.s.e(r8)
            double r21 = java.lang.Math.sqrt(r21)
            r23 = 4774214028411142144(0x42416a5d2d220000, double:1.4959787066E11)
            double r21 = r21 * r23
            r23 = 4733809291562057728(0x41b1de784a000000, double:2.99792458E8)
            double r21 = r21 / r23
            r19 = 4680673776000565248(0x40f5180000000000, double:86400.0)
            double r21 = r21 / r19
            r13 = r2
            double r1 = r12.f1292c
            double r22 = r1 - r21
            int r1 = r12.f1293d
            r2 = 4
            if (r1 == r2) goto L_0x0157
            r4 = -1
            goto L_0x016f
        L_0x0157:
            if (r13 != 0) goto L_0x015d
            r1 = r14 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L_0x016f
        L_0x015d:
            I0.p r1 = r7.f1451b
            r24 = 0
            r25 = 0
            r21 = r1
            r26 = r9
            r27 = r9
            r28 = r40
            int r4 = r21.d(r22, r24, r25, r26, r27, r28)
        L_0x016f:
            if (r4 == 0) goto L_0x0174
            r2 = -1
            goto L_0x040e
        L_0x0174:
            int r3 = r3 + 1
            r1 = r2
            r2 = r13
            goto L_0x0110
        L_0x0179:
            r1 = r18
        L_0x017b:
            if (r1 > r15) goto L_0x018d
            r2 = r9[r1]
            r6[r1] = r2
            r4 = r14 & 16384(0x4000, float:2.2959E-41)
            if (r4 != 0) goto L_0x018a
            r4 = r10[r1]
            double r2 = r2 - r4
            r6[r1] = r2
        L_0x018a:
            int r1 = r1 + 1
            goto L_0x017b
        L_0x018d:
            r8 = r14 & 256(0x100, float:3.59E-43)
            if (r8 != 0) goto L_0x0199
            r3 = 3
        L_0x0192:
            if (r3 > r15) goto L_0x0199
            r6[r3] = r16
            int r3 = r3 + 1
            goto L_0x0192
        L_0x0199:
            r1 = r14 & 8
            if (r1 != 0) goto L_0x01ad
            r1 = r14 & 16384(0x4000, float:2.2959E-41)
            if (r1 != 0) goto L_0x01ad
            r1 = r18
        L_0x01a3:
            if (r1 > r15) goto L_0x01ad
            r2 = r6[r1]
            double r2 = -r2
            r6[r1] = r2
            int r1 = r1 + 1
            goto L_0x01a3
        L_0x01ad:
            if (r0 != 0) goto L_0x01b6
            r0 = r14 & 1024(0x400, float:1.435E-42)
            if (r0 != 0) goto L_0x01b6
            r7.y(r6, r11, r14)
        L_0x01b6:
            if (r8 != 0) goto L_0x01c0
            r3 = 3
        L_0x01b9:
            if (r3 > r15) goto L_0x01c0
            r6[r3] = r16
            int r3 = r3 + 1
            goto L_0x01b9
        L_0x01c0:
            r0 = r18
        L_0x01c2:
            if (r0 > r15) goto L_0x01cb
            r1 = r6[r0]
            r38[r0] = r1
            int r0 = r0 + 1
            goto L_0x01c2
        L_0x01cb:
            r0 = r14 & 32
            if (r0 != 0) goto L_0x01f0
            double r3 = r12.f1292c
            I0.s r0 = r7.f1452c
            r2 = 0
            r9 = -1
            r1 = r6
            r5 = r39
            r10 = r6
            r6 = r9
            r0.C(r1, r2, r3, r5, r6)
            if (r8 == 0) goto L_0x01ea
            double r2 = r12.f1292c
            r5 = -1
            r0 = r35
            r1 = r10
            r4 = r39
            r0.E(r1, r2, r4, r5)
        L_0x01ea:
            r0 = r29
            I0.c r0 = r0.f1440h
        L_0x01ee:
            r5 = r0
            goto L_0x01f6
        L_0x01f0:
            r10 = r6
            r0 = r29
            I0.c r0 = r0.f1441i
            goto L_0x01ee
        L_0x01f6:
            r0 = r35
            r1 = r12
            r2 = r39
            r3 = r10
            r4 = r38
            r0.d(r1, r2, r3, r4, r5)
            goto L_0x051b
        L_0x0203:
            r15 = r4
            r14 = r5
            double[] r13 = new double[r2]
            r12 = 3
            double[] r8 = new double[r12]
            double[] r11 = new double[r2]
            double[] r9 = new double[r2]
            double[] r10 = new double[r2]
            double[] r5 = new double[r2]
            double[] r4 = new double[r2]
            I0.q r3 = r7.f1450a
            I0.i[] r2 = r3.f1438e
            r12 = r2[r18]
            r0 = r14 & 7
            r1 = 10000(0x2710, float:1.4013E-41)
            if (r6 <= r1) goto L_0x0227
            r1 = 11
            r1 = r2[r1]
            r23 = 2
            goto L_0x0249
        L_0x0227:
            r1 = 12
            if (r6 == r1) goto L_0x0245
            r1 = 13
            if (r6 == r1) goto L_0x0245
            r1 = 14
            if (r6 == r1) goto L_0x0245
            r1 = 15
            if (r6 == r1) goto L_0x0245
            r1 = 16
            if (r6 == r1) goto L_0x0245
            r1 = 17
            if (r6 != r1) goto L_0x0240
            goto L_0x0245
        L_0x0240:
            r1 = r2[r6]
            r23 = r18
            goto L_0x0249
        L_0x0245:
            r1 = r2[r6]
            r23 = 3
        L_0x0249:
            r2 = r14 & -6145(0xffffffffffffe7ff, float:NaN)
            int r15 = r1.f1294e
            r15 = r15 & -6145(0xffffffffffffe7ff, float:NaN)
            if (r2 != r15) goto L_0x0257
            r1.f1294e = r14
            r1.f1293d = r0
            goto L_0x051b
        L_0x0257:
            r0 = r18
        L_0x0259:
            double[] r15 = r1.f1290a
            r2 = 5
            if (r0 > r2) goto L_0x0265
            r24 = r15[r0]
            r13[r0] = r24
            int r0 = r0 + 1
            goto L_0x0259
        L_0x0265:
            r25 = r14 & 8
            if (r25 == 0) goto L_0x0281
            r0 = r18
        L_0x026b:
            if (r0 > r2) goto L_0x0281
            r26 = r13[r0]
            I0.i[] r2 = r3.f1438e
            r22 = 10
            r2 = r2[r22]
            double[] r2 = r2.f1290a
            r29 = r2[r0]
            double r26 = r26 - r29
            r13[r0] = r26
            int r0 = r0 + 1
            r2 = 5
            goto L_0x026b
        L_0x0281:
            r0 = 32768(0x8000, float:4.5918E-41)
            r21 = r14 & r0
            if (r21 == 0) goto L_0x02e1
            H0.L1 r0 = r3.f1445m
            r2 = r1
            double r0 = r0.f506d
            r26 = r4
            r22 = r5
            double r4 = r12.f1292c
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x02b4
            int r0 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r0 != 0) goto L_0x029c
            goto L_0x02b4
        L_0x029c:
            r1 = r18
        L_0x029e:
            r0 = 5
            if (r1 > r0) goto L_0x02ae
            H0.L1 r0 = r3.f1445m
            java.io.Serializable r0 = r0.f507e
            double[] r0 = (double[]) r0
            r4 = r0[r1]
            r11[r1] = r4
            int r1 = r1 + 1
            goto L_0x029e
        L_0x02ae:
            r31 = r3
            r29 = r9
            r9 = r2
            goto L_0x02d0
        L_0x02b4:
            r27 = r14 | 64
            r28 = 1
            r0 = r35
            r29 = r9
            r9 = r2
            r1 = r4
            r5 = r3
            r3 = r27
            r4 = r28
            r31 = r5
            r5 = r11
            r6 = r40
            int r0 = r0.C(r1, r3, r4, r5, r6)
            if (r0 == 0) goto L_0x02d0
            goto L_0x0094
        L_0x02d0:
            r1 = r18
            r0 = 5
        L_0x02d3:
            if (r1 > r0) goto L_0x02f8
            r2 = r11[r1]
            double[] r4 = r12.f1290a
            r5 = r4[r1]
            double r2 = r2 + r5
            r11[r1] = r2
            int r1 = r1 + 1
            goto L_0x02d3
        L_0x02e1:
            r31 = r3
            r26 = r4
            r22 = r5
            r29 = r9
            r0 = 5
            r9 = r1
            r1 = r18
        L_0x02ed:
            if (r1 > r0) goto L_0x02f8
            double[] r2 = r12.f1290a
            r3 = r2[r1]
            r11[r1] = r3
            int r1 = r1 + 1
            goto L_0x02ed
        L_0x02f8:
            r24 = r14 & 16
            if (r24 != 0) goto L_0x046d
            r1 = r14 & 256(0x100, float:3.59E-43)
            I0.s r2 = r7.f1452c
            if (r1 == 0) goto L_0x0375
            r4 = r18
        L_0x0304:
            r3 = 2
            if (r4 > r3) goto L_0x0316
            r5 = r13[r4]
            int r3 = r4 + 3
            r27 = r13[r3]
            double r5 = r5 - r27
            r22[r4] = r5
            r26[r4] = r5
            int r4 = r4 + 1
            goto L_0x0304
        L_0x0316:
            r4 = r18
        L_0x0318:
            if (r4 > r3) goto L_0x0334
            r5 = r22[r4]
            r8[r4] = r5
            if (r25 != 0) goto L_0x0330
            r3 = r14 & 16384(0x4000, float:2.2959E-41)
            if (r3 != 0) goto L_0x0330
            r27 = r11[r4]
            int r3 = r4 + 3
            r32 = r11[r3]
            double r27 = r27 - r32
            double r5 = r5 - r27
            r8[r4] = r5
        L_0x0330:
            int r4 = r4 + 1
            r3 = 2
            goto L_0x0318
        L_0x0334:
            r2.getClass()
            double r3 = I0.s.e(r8)
            double r3 = java.lang.Math.sqrt(r3)
            r5 = 4774214028411142144(0x42416a5d2d220000, double:1.4959787066E11)
            double r3 = r3 * r5
            r5 = 4733809291562057728(0x41b1de784a000000, double:2.99792458E8)
            double r3 = r3 / r5
            r5 = 4680673776000565248(0x40f5180000000000, double:86400.0)
            double r3 = r3 / r5
            r6 = r18
        L_0x0353:
            r5 = 2
            if (r6 > r5) goto L_0x0365
            r27 = r26[r6]
            int r5 = r6 + 3
            r32 = r15[r5]
            double r32 = r32 * r3
            double r27 = r27 - r32
            r22[r6] = r27
            int r6 = r6 + 1
            goto L_0x0353
        L_0x0365:
            r3 = r5
            r4 = r18
        L_0x0368:
            if (r4 > r3) goto L_0x0376
            r5 = r26[r4]
            r27 = r22[r4]
            double r5 = r5 - r27
            r22[r4] = r5
            int r4 = r4 + 1
            goto L_0x0368
        L_0x0375:
            r3 = 2
        L_0x0376:
            r4 = r18
        L_0x0378:
            if (r4 > r3) goto L_0x038e
            r5 = r13[r4]
            r8[r4] = r5
            if (r25 != 0) goto L_0x038a
            r3 = r14 & 16384(0x4000, float:2.2959E-41)
            if (r3 != 0) goto L_0x038a
            r27 = r11[r4]
            double r5 = r5 - r27
            r8[r4] = r5
        L_0x038a:
            int r4 = r4 + 1
            r3 = 2
            goto L_0x0378
        L_0x038e:
            r2.getClass()
            double r2 = I0.s.e(r8)
            double r2 = java.lang.Math.sqrt(r2)
            r4 = 4774214028411142144(0x42416a5d2d220000, double:1.4959787066E11)
            double r2 = r2 * r4
            r4 = 4733809291562057728(0x41b1de784a000000, double:2.99792458E8)
            double r2 = r2 / r4
            r4 = 4680673776000565248(0x40f5180000000000, double:86400.0)
            double r2 = r2 / r4
            double r4 = r9.f1292c
            double r4 = r4 - r2
            r8 = r18
        L_0x03b0:
            r6 = 2
            if (r8 > r6) goto L_0x03c2
            r19 = r15[r8]
            int r6 = r8 + 3
            r27 = r15[r6]
            double r27 = r27 * r2
            double r19 = r19 - r27
            r13[r8] = r19
            int r8 = r8 + 1
            goto L_0x03b0
        L_0x03c2:
            if (r1 == 0) goto L_0x03d8
            r3 = r18
            r2 = 2
        L_0x03c7:
            if (r3 > r2) goto L_0x03d8
            r19 = r15[r3]
            r27 = r13[r3]
            double r19 = r19 - r27
            r27 = r22[r3]
            double r19 = r19 - r27
            r22[r3] = r19
            int r3 = r3 + 1
            goto L_0x03c7
        L_0x03d8:
            if (r1 == 0) goto L_0x0422
            r2 = r14 & 16392(0x4008, float:2.297E-41)
            if (r2 != 0) goto L_0x0422
            if (r23 != 0) goto L_0x03fe
            I0.p r8 = r7.f1451b
            r12 = 0
            r6 = r9
            r20 = r10
            r19 = r29
            r9 = r4
            r3 = r11
            r11 = r38
            r2 = 3
            r15 = r13
            r13 = r26
            r14 = r20
            r23 = r2
            r34 = r15
            r2 = -1
            r15 = r40
            int r8 = r8.d(r9, r11, r12, r13, r14, r15)
            goto L_0x040b
        L_0x03fe:
            r6 = r9
            r20 = r10
            r3 = r11
            r34 = r13
            r19 = r29
            r2 = -1
            r23 = 3
            r8 = r18
        L_0x040b:
            if (r8 == 0) goto L_0x0412
            r4 = r8
        L_0x040e:
            if (r4 != r2) goto L_0x051b
            r13 = r2
            goto L_0x0448
        L_0x0412:
            r8 = r23
        L_0x0414:
            if (r8 > r0) goto L_0x041f
            r9 = r26[r8]
            r11 = r34
            r11[r8] = r9
            int r8 = r8 + 1
            goto L_0x0414
        L_0x041f:
            r11 = r34
            goto L_0x042c
        L_0x0422:
            r6 = r9
            r20 = r10
            r3 = r11
            r11 = r13
            r19 = r29
            r2 = -1
            r23 = 3
        L_0x042c:
            if (r1 == 0) goto L_0x0467
            if (r21 == 0) goto L_0x0457
            r8 = r39
            r9 = r8 | 64
            r10 = 0
            r12 = r0
            r0 = r35
            r13 = r2
            r1 = r4
            r14 = r3
            r3 = r9
            r4 = r10
            r5 = r19
            r9 = r6
            r6 = r40
            int r0 = r0.C(r1, r3, r4, r5, r6)
            if (r0 == 0) goto L_0x0449
        L_0x0448:
            return r13
        L_0x0449:
            r0 = r18
        L_0x044b:
            if (r0 > r12) goto L_0x0475
            r1 = r19[r0]
            r3 = r20[r0]
            double r1 = r1 + r3
            r19[r0] = r1
            int r0 = r0 + 1
            goto L_0x044b
        L_0x0457:
            r8 = r39
            r12 = r0
            r14 = r3
            r9 = r6
            r0 = r18
        L_0x045e:
            if (r0 > r12) goto L_0x0475
            r1 = r20[r0]
            r19[r0] = r1
            int r0 = r0 + 1
            goto L_0x045e
        L_0x0467:
            r8 = r39
            r12 = r0
            r14 = r3
            r9 = r6
            goto L_0x0475
        L_0x046d:
            r12 = r0
            r8 = r14
            r19 = r29
            r23 = 3
            r14 = r11
            r11 = r13
        L_0x0475:
            if (r25 != 0) goto L_0x049f
            r0 = r8 & 16384(0x4000, float:2.2959E-41)
            if (r0 != 0) goto L_0x049f
            r0 = r18
        L_0x047d:
            if (r0 > r12) goto L_0x0489
            r1 = r11[r0]
            r3 = r14[r0]
            double r1 = r1 - r3
            r11[r0] = r1
            int r0 = r0 + 1
            goto L_0x047d
        L_0x0489:
            if (r24 != 0) goto L_0x049f
            r0 = r8 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x049f
            r3 = r23
        L_0x0491:
            if (r3 > r12) goto L_0x049f
            r0 = r11[r3]
            int r2 = r3 + -3
            r4 = r22[r2]
            double r0 = r0 - r4
            r11[r3] = r0
            int r3 = r3 + 1
            goto L_0x0491
        L_0x049f:
            r10 = r8 & 256(0x100, float:3.59E-43)
            if (r10 != 0) goto L_0x04ac
            r3 = r23
        L_0x04a5:
            if (r3 > r12) goto L_0x04ac
            r11[r3] = r16
            int r3 = r3 + 1
            goto L_0x04a5
        L_0x04ac:
            if (r24 != 0) goto L_0x04b5
            r0 = r8 & 512(0x200, float:7.175E-43)
            if (r0 != 0) goto L_0x04b5
            r7.z(r11, r8)
        L_0x04b5:
            if (r24 != 0) goto L_0x04d2
            r0 = r8 & 1024(0x400, float:1.435E-42)
            if (r0 != 0) goto L_0x04d2
            r7.y(r11, r14, r8)
            if (r10 == 0) goto L_0x04d2
            r3 = r23
        L_0x04c2:
            if (r3 > r12) goto L_0x04d2
            r0 = r11[r3]
            r4 = r14[r3]
            r20 = r19[r3]
            double r4 = r4 - r20
            double r4 = r4 + r0
            r11[r3] = r4
            int r3 = r3 + 1
            goto L_0x04c2
        L_0x04d2:
            if (r10 != 0) goto L_0x04dd
            r3 = r23
        L_0x04d6:
            if (r3 > r12) goto L_0x04dd
            r11[r3] = r16
            int r3 = r3 + 1
            goto L_0x04d6
        L_0x04dd:
            r0 = r18
        L_0x04df:
            if (r0 > r12) goto L_0x04e8
            r1 = r11[r0]
            r26[r0] = r1
            int r0 = r0 + 1
            goto L_0x04df
        L_0x04e8:
            r0 = r8 & 32
            if (r0 != 0) goto L_0x050b
            double r3 = r9.f1292c
            I0.s r0 = r7.f1452c
            r2 = 0
            r6 = -1
            r1 = r11
            r5 = r39
            r0.C(r1, r2, r3, r5, r6)
            if (r10 == 0) goto L_0x0505
            double r2 = r9.f1292c
            r5 = -1
            r0 = r35
            r1 = r11
            r4 = r39
            r0.E(r1, r2, r4, r5)
        L_0x0505:
            r0 = r31
            I0.c r0 = r0.f1440h
        L_0x0509:
            r5 = r0
            goto L_0x0510
        L_0x050b:
            r0 = r31
            I0.c r0 = r0.f1441i
            goto L_0x0509
        L_0x0510:
            r0 = r35
            r1 = r9
            r2 = r39
            r3 = r11
            r4 = r26
            r0.d(r1, r2, r3, r4, r5)
        L_0x051b:
            return r18
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.r.m(double, int, int, java.lang.StringBuffer):int");
    }

    public final int p(double d2, int i2, int i3, double[] dArr, StringBuffer stringBuffer) {
        try {
            return a(d2, i2, i3, dArr, stringBuffer);
        } catch (t e2) {
            if (stringBuffer != null) {
                stringBuffer.setLength(0);
                stringBuffer.append(e2.getMessage());
            }
            return -1;
        }
    }

    public final double r(double d2) {
        double[] dArr = new double[6];
        q qVar = this.f1450a;
        W0 w02 = qVar.n;
        if (!qVar.f1436c) {
            v(0, 0.0d, 0.0d);
        }
        dArr[0] = 1.0d;
        dArr[2] = 0.0d;
        dArr[1] = 0.0d;
        if (d2 != 2451545.0d) {
            this.f1452c.C(dArr, 0, d2, 0, 1);
        }
        this.f1452c.C(dArr, 0, w02.f640c, 0, -1);
        s.o(dArr, this.f1452c.u(w02.f640c, 0), dArr);
        s.m(dArr, 0, dArr, 0);
        double d3 = (dArr[0] * 57.2957795130823d) - w02.f639b;
        dArr[0] = d3;
        return s.g(-d3);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00a2, code lost:
        r3 = "Vesta";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00a5, code lost:
        r3 = "Juno";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00a8, code lost:
        r3 = "Pallas";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00ab, code lost:
        r3 = "Ceres";
     */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00e8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String s(int r22) {
        /*
            r21 = this;
            r0 = r21
            r1 = 144340(0x233d4, float:2.02263E-40)
            r2 = r22
            if (r2 != r1) goto L_0x000c
            r1 = 9
            goto L_0x000d
        L_0x000c:
            r1 = r2
        L_0x000d:
            I0.q r2 = r0.f1450a
            if (r1 == 0) goto L_0x0018
            int r3 = r2.f1446o
            if (r1 != r3) goto L_0x0018
            java.lang.String r1 = r2.f1447p
            return r1
        L_0x0018:
            r3 = 12060(0x2f1c, float:1.69E-41)
            if (r1 == r3) goto L_0x00de
            r3 = 15145(0x3b29, float:2.1223E-41)
            if (r1 == r3) goto L_0x00db
            switch(r1) {
                case 0: goto L_0x00d8;
                case 1: goto L_0x00d5;
                case 2: goto L_0x00d2;
                case 3: goto L_0x00cf;
                case 4: goto L_0x00cc;
                case 5: goto L_0x00c9;
                case 6: goto L_0x00c6;
                case 7: goto L_0x00c3;
                case 8: goto L_0x00c0;
                case 9: goto L_0x00bd;
                case 10: goto L_0x00ba;
                case 11: goto L_0x00b7;
                case 12: goto L_0x00b4;
                case 13: goto L_0x00b1;
                case 14: goto L_0x00ae;
                case 15: goto L_0x00de;
                case 16: goto L_0x00db;
                case 17: goto L_0x00ab;
                case 18: goto L_0x00a8;
                case 19: goto L_0x00a5;
                case 20: goto L_0x00a2;
                case 21: goto L_0x009f;
                case 22: goto L_0x009c;
                default: goto L_0x0023;
            }
        L_0x0023:
            switch(r1) {
                case 10001: goto L_0x00ab;
                case 10002: goto L_0x00a8;
                case 10003: goto L_0x00a5;
                case 10004: goto L_0x00a2;
                default: goto L_0x0026;
            }
        L_0x0026:
            r3 = 40
            java.lang.String r4 = ""
            if (r1 < r3) goto L_0x005d
            r5 = 999(0x3e7, float:1.4E-42)
            if (r1 > r5) goto L_0x005d
            int r7 = r1 + -40
            I0.p r6 = r0.f1451b
            r6.getClass()
            java.lang.StringBuffer r1 = new java.lang.StringBuffer
            r1.<init>(r4)
            r16 = 0
            r17 = 0
            r8 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r19 = 0
            r20 = 0
            r18 = r1
            int r2 = r6.c(r7, r8, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r3 = -1
            if (r2 != r3) goto L_0x0058
            java.lang.String r1 = "name not found"
            goto L_0x005c
        L_0x0058:
            java.lang.String r1 = r1.toString()
        L_0x005c:
            return r1
        L_0x005d:
            r3 = 10000(0x2710, float:1.4013E-41)
            if (r1 <= r3) goto L_0x0097
            H0.R1[] r3 = r2.f1437d
            r4 = 3
            r3 = r3[r4]
            int[] r4 = r3.f574a
            r5 = 0
            r4 = r4[r5]
            if (r1 != r4) goto L_0x0072
            r3.getClass()
            r3 = 0
            goto L_0x0085
        L_0x0072:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            int r4 = r1 + -10000
            r3.append(r4)
            java.lang.String r4 = ": not found"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
        L_0x0085:
            char r4 = r3.charAt(r5)
            r5 = 63
            if (r4 == r5) goto L_0x00e0
            r4 = 1
            char r4 = r3.charAt(r4)
            boolean r4 = java.lang.Character.isDigit(r4)
            goto L_0x00e0
        L_0x0097:
            java.lang.String r3 = A.a.n(r1, r4)
            goto L_0x00e0
        L_0x009c:
            java.lang.String r3 = "intp. Perigee"
            goto L_0x00e0
        L_0x009f:
            java.lang.String r3 = "intp. Apogee"
            goto L_0x00e0
        L_0x00a2:
            java.lang.String r3 = "Vesta"
            goto L_0x00e0
        L_0x00a5:
            java.lang.String r3 = "Juno"
            goto L_0x00e0
        L_0x00a8:
            java.lang.String r3 = "Pallas"
            goto L_0x00e0
        L_0x00ab:
            java.lang.String r3 = "Ceres"
            goto L_0x00e0
        L_0x00ae:
            java.lang.String r3 = "Earth"
            goto L_0x00e0
        L_0x00b1:
            java.lang.String r3 = "osc. Apogee"
            goto L_0x00e0
        L_0x00b4:
            java.lang.String r3 = "mean Apogee"
            goto L_0x00e0
        L_0x00b7:
            java.lang.String r3 = "true Node"
            goto L_0x00e0
        L_0x00ba:
            java.lang.String r3 = "mean Node"
            goto L_0x00e0
        L_0x00bd:
            java.lang.String r3 = "Pluto"
            goto L_0x00e0
        L_0x00c0:
            java.lang.String r3 = "Neptune"
            goto L_0x00e0
        L_0x00c3:
            java.lang.String r3 = "Uranus"
            goto L_0x00e0
        L_0x00c6:
            java.lang.String r3 = "Saturn"
            goto L_0x00e0
        L_0x00c9:
            java.lang.String r3 = "Jupiter"
            goto L_0x00e0
        L_0x00cc:
            java.lang.String r3 = "Mars"
            goto L_0x00e0
        L_0x00cf:
            java.lang.String r3 = "Venus"
            goto L_0x00e0
        L_0x00d2:
            java.lang.String r3 = "Mercury"
            goto L_0x00e0
        L_0x00d5:
            java.lang.String r3 = "Moon"
            goto L_0x00e0
        L_0x00d8:
            java.lang.String r3 = "Sun"
            goto L_0x00e0
        L_0x00db:
            java.lang.String r3 = "Pholus"
            goto L_0x00e0
        L_0x00de:
            java.lang.String r3 = "Chiron"
        L_0x00e0:
            int r4 = r3.length()
            r5 = 80
            if (r4 >= r5) goto L_0x00ec
            r2.f1446o = r1
            r2.f1447p = r3
        L_0x00ec:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.r.s(int):java.lang.String");
    }

    public final int t(double d2, int i2, double d3, double d4, int i3, double[] dArr, double[] dArr2) {
        int i4;
        int i5;
        int i6;
        int i7 = i2;
        if (this.f1455f == null) {
            m mVar = new m(3);
            s sVar = this.f1452c;
            mVar.f145b = sVar;
            mVar.f146c = this;
            q qVar = this.f1450a;
            mVar.f147d = qVar;
            if (sVar == null) {
                mVar.f145b = new s((q) null);
            }
            if (qVar == null) {
                mVar.f147d = new q();
            }
            this.f1455f = mVar;
        }
        m mVar2 = this.f1455f;
        mVar2.getClass();
        double[] dArr3 = new double[2];
        double b3 = l.b(d2) + d2;
        q qVar2 = (q) mVar2.f147d;
        W0 w02 = qVar2.n;
        char c3 = (char) i3;
        int i8 = Character.toUpperCase(c3) == 'G' ? 36 : 12;
        int i9 = i7 & ExecutionOptions.MAX_TRACKING_TAG_STRING_LENGTH;
        if (i9 != 0 && !qVar2.f1436c) {
            ((r) mVar2.f146c).v(0, 0.0d, 0.0d);
        }
        s sVar2 = (s) mVar2.f145b;
        double u2 = sVar2.u(b3, 0) * 57.2957795130823d;
        sVar2.y(b3, 0, dArr3);
        for (int i10 = 0; i10 < 2; i10++) {
            dArr3[i10] = dArr3[i10] * 57.2957795130823d;
        }
        s sVar3 = sVar2;
        int i11 = i8;
        char c4 = c3;
        double g2 = s.g((((s) mVar2.f145b).l(d2, u2 + dArr3[1], dArr3[0]) * 15.0d) + d4);
        if (i9 != 0) {
            int i12 = w02.f638a;
            int i13 = i12 & 256;
            W0 w03 = qVar2.n;
            if (i13 != 0) {
                double[] dArr4 = new double[6];
                double[] dArr5 = new double[6];
                double[] dArr6 = new double[6];
                double[] dArr7 = new double[6];
                double d5 = u2 + dArr3[1];
                int i14 = Character.toUpperCase(c4) == 'G' ? 36 : 12;
                double[] dArr8 = dArr7;
                double u3 = sVar3.u(w03.f640c, 0);
                dArr4[4] = 1.0d;
                dArr4[0] = 1.0d;
                dArr4[5] = 0.0d;
                dArr4[3] = 0.0d;
                dArr4[2] = 0.0d;
                dArr4[1] = 0.0d;
                double d6 = -u3;
                s.o(dArr4, d6, dArr4);
                ((s) mVar2.f145b).getClass();
                s.p(dArr4, 3, dArr4, 3, d6);
                ((s) mVar2.f145b).C(dArr4, 0, w03.f640c, 0, 1);
                double d7 = d5;
                double[] dArr9 = dArr5;
                int i15 = i14;
                double[] dArr10 = dArr6;
                ((s) mVar2.f145b).C(dArr4, 0, b3, 0, -1);
                ((s) mVar2.f145b).C(dArr4, 3, w03.f640c, 0, 1);
                ((s) mVar2.f145b).C(dArr4, 3, b3, 0, -1);
                s.o(dArr4, (d7 - dArr3[1]) * 0.0174532925199433d, dArr4);
                ((s) mVar2.f145b).getClass();
                s.p(dArr4, 3, dArr4, 3, (d7 - dArr3[1]) * 0.0174532925199433d);
                s.n(dArr4, 0, dArr4, 0);
                dArr4[0] = (dArr3[0] * 0.0174532925199433d) + dArr4[0];
                s.B(dArr4, dArr4, 0);
                double d8 = (-d7) * 0.0174532925199433d;
                s.o(dArr4, d8, dArr4);
                ((s) mVar2.f145b).getClass();
                s.p(dArr4, 3, dArr4, 3, d8);
                ((s) mVar2.f145b).getClass();
                double[] dArr11 = dArr8;
                s.r(3, dArr4, dArr4, dArr11);
                double d9 = dArr11[0];
                double d10 = dArr11[1];
                double d11 = (d10 * d10) + (d9 * d9);
                double d12 = dArr11[2];
                double asin = Math.asin(Math.sqrt(d11) / Math.sqrt((d12 * d12) + d11)) * 57.2957795130823d;
                if (Math.abs(dArr4[5]) < 1.0E-15d) {
                    dArr4[5] = 1.0E-15d;
                }
                double d13 = dArr4[2];
                double d14 = dArr4[5];
                double d15 = d13 / d14;
                double abs = d14 / Math.abs(d14);
                int i16 = 0;
                for (int i17 = 2; i16 <= i17; i17 = 2) {
                    dArr9[i16] = (dArr4[i16] - (dArr4[i16 + 3] * d15)) * abs;
                    i16++;
                }
                double[] dArr12 = dArr9;
                s.m(dArr12, 0, dArr10, 0);
                W0 w04 = w03;
                i4 = mVar2.X0(s.g(g2 - (dArr10[0] * 57.2957795130823d)), d3, asin, i3, dArr, dArr2);
                double acos = Math.acos(s.t(dArr4, dArr12)) * 57.2957795130823d;
                if (b3 < w04.f640c) {
                    acos = -acos;
                }
                int i18 = i15;
                for (int i19 = 1; i19 <= i18; i19++) {
                    dArr[i19] = s.g((dArr[i19] - acos) - w04.f639b);
                }
                i6 = 8;
                for (int i20 = 0; i20 <= 8; i20++) {
                    dArr2[i20] = s.g((dArr2[i20] - acos) - w04.f639b);
                }
            } else if ((i12 & UserVerificationMethods.USER_VERIFY_NONE) != 0) {
                double d16 = u2 + dArr3[1];
                double[] dArr13 = new double[6];
                double[] dArr14 = new double[6];
                double[] dArr15 = new double[6];
                double[] dArr16 = new double[6];
                double[] dArr17 = new double[6];
                int i21 = Character.toUpperCase(c4) == 'G' ? 36 : 12;
                double[] dArr18 = dArr15;
                double u4 = sVar3.u(2451545.0d, 0);
                dArr13[4] = 1.0d;
                dArr13[0] = 1.0d;
                dArr13[5] = 0.0d;
                dArr13[3] = 0.0d;
                dArr13[2] = 0.0d;
                dArr13[1] = 0.0d;
                s.o(dArr13, -0.027553530354527005d, dArr13);
                ((s) mVar2.f145b).getClass();
                s.p(dArr13, 3, dArr13, 3, -0.027553530354527005d);
                s.n(dArr13, 0, dArr13, 0);
                dArr13[0] = dArr13[0] + 1.877670046803984d;
                s.B(dArr13, dArr13, 0);
                double d17 = -u4;
                s.o(dArr13, d17, dArr13);
                ((s) mVar2.f145b).getClass();
                s.p(dArr13, 3, dArr13, 3, d17);
                double d18 = u4;
                double[] dArr19 = dArr14;
                int i22 = i21;
                double d19 = d16;
                double[] dArr20 = dArr16;
                W0 w05 = w03;
                double[] dArr21 = dArr17;
                ((s) mVar2.f145b).C(dArr13, 0, b3, 0, -1);
                ((s) mVar2.f145b).C(dArr13, 3, b3, 0, -1);
                s.o(dArr13, (d19 - dArr3[1]) * 0.0174532925199433d, dArr13);
                ((s) mVar2.f145b).getClass();
                s.p(dArr13, 3, dArr13, 3, (d19 - dArr3[1]) * 0.0174532925199433d);
                s.n(dArr13, 0, dArr13, 0);
                dArr13[0] = (dArr3[0] * 0.0174532925199433d) + dArr13[0];
                s.B(dArr13, dArr13, 0);
                double d20 = (-d19) * 0.0174532925199433d;
                s.o(dArr13, d20, dArr13);
                ((s) mVar2.f145b).getClass();
                s.p(dArr13, 3, dArr13, 3, d20);
                ((s) mVar2.f145b).getClass();
                double[] dArr22 = dArr18;
                s.r(3, dArr13, dArr13, dArr22);
                double d21 = dArr22[0];
                double d22 = dArr22[1];
                double d23 = (d22 * d22) + (d21 * d21);
                double d24 = dArr22[2];
                double asin2 = Math.asin(Math.sqrt(d23) / Math.sqrt((d24 * d24) + d23)) * 57.2957795130823d;
                if (Math.abs(dArr13[5]) < 1.0E-15d) {
                    dArr13[5] = 1.0E-15d;
                }
                double d25 = dArr13[2];
                double d26 = dArr13[5];
                double d27 = d25 / d26;
                double abs2 = d26 / Math.abs(d26);
                int i23 = 0;
                for (int i24 = 2; i23 <= i24; i24 = 2) {
                    dArr19[i23] = (dArr13[i23] - (dArr13[i23 + 3] * d27)) * abs2;
                    i23++;
                }
                double[] dArr23 = dArr19;
                s.m(dArr23, 0, dArr21, 0);
                W0 w06 = w05;
                i4 = mVar2.X0(s.g(g2 - (dArr21[0] * 57.2957795130823d)), d3, asin2, i3, dArr, dArr2);
                double acos2 = (Math.acos(s.t(dArr13, dArr23)) * 57.2957795130823d) - 107.58883387999998d;
                double[] dArr24 = dArr20;
                dArr24[0] = 1.0d;
                dArr24[2] = 0.0d;
                dArr24[1] = 0.0d;
                double d28 = w06.f640c;
                if (d28 != 2451545.0d) {
                    ((s) mVar2.f145b).C(dArr24, 0, d28, 0, 1);
                }
                s.o(dArr24, d18, dArr24);
                s.m(dArr24, 0, dArr24, 0);
                dArr24[0] = dArr24[0] - 1.877670046803984d;
                s.A(dArr24, 0, dArr24, 0);
                s.o(dArr24, 0.027553530354527005d, dArr24);
                s.m(dArr24, 0, dArr24, 0);
                double d29 = dArr24[0] + 1.8777793895872261d;
                dArr24[0] = d29;
                double d30 = d29 * 57.2957795130823d;
                int i25 = i22;
                for (int i26 = 1; i26 <= i25; i26++) {
                    dArr[i26] = s.g(((dArr[i26] - acos2) - w06.f639b) - d30);
                }
                i6 = 8;
                for (int i27 = 0; i27 <= 8; i27++) {
                    dArr2[i27] = s.g(((dArr2[i27] - acos2) - w06.f639b) - d30);
                }
            } else {
                double d31 = u2 + dArr3[1];
                double d32 = dArr3[0];
                char upperCase = Character.toUpperCase(c4);
                double r2 = ((r) mVar2.f146c).r(b3);
                int i28 = upperCase == 'G' ? 36 : 12;
                i5 = 8;
                i4 = mVar2.X0(g2, d3, d31, upperCase == 'W' ? 'E' : upperCase, dArr, dArr2);
                int i29 = 1;
                while (i29 <= i28) {
                    dArr[i29] = s.g((dArr[i29] - r2) - d32);
                    i29++;
                }
                if (upperCase == 'W') {
                    double d33 = dArr[i29];
                    dArr[i29] = d33 - (d33 % 30.0d);
                }
                for (int i30 = 0; i30 < 8; i30++) {
                    if (i30 != 2) {
                        dArr2[i30] = s.g((dArr2[i30] - r2) - d32);
                    }
                }
            }
            i5 = i6;
        } else {
            i5 = 8;
            i4 = mVar2.X0(g2, d3, u2 + dArr3[1], i3, dArr, dArr2);
        }
        if ((i2 & 8192) != 0) {
            int i31 = i11;
            for (int i32 = 1; i32 <= i31; i32++) {
                dArr[i32] = dArr[i32] * 0.0174532925199433d;
            }
            for (int i33 = 0; i33 < i5; i33++) {
                dArr2[i33] = dArr2[i33] * 0.0174532925199433d;
            }
        }
        return i4;
    }

    /* JADX WARNING: type inference failed for: r1v59, types: [I0.m, java.lang.Object] */
    public final void u(double d2, int i2, double[] dArr, b bVar, StringBuffer stringBuffer) {
        int i3;
        double d3;
        m mVar;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        m mVar2;
        int i9;
        double d4;
        double d5;
        int i10;
        int i11;
        int i12;
        m mVar3;
        double d6;
        b bVar2;
        boolean z2;
        b bVar3 = bVar;
        StringBuffer stringBuffer2 = stringBuffer;
        if (this.f1453d == null) {
            ? obj = new Object();
            obj.f1317a = this;
            s sVar = this.f1452c;
            obj.f1318b = sVar;
            q qVar = this.f1450a;
            if (sVar == null) {
                obj.f1318b = new s((q) null);
            }
            if (this.f1454e == null) {
                new n((q) null, (s) null);
            }
            if (qVar == null) {
                new q();
            }
            this.f1453d = obj;
        }
        m mVar4 = this.f1453d;
        mVar4.getClass();
        l.b(d2);
        double[] dArr2 = new double[6];
        int[] iArr = new int[2];
        iArr[1] = 6;
        iArr[0] = 20;
        double[][] dArr3 = (double[][]) Array.newInstance(Double.TYPE, iArr);
        double[] dArr4 = new double[6];
        double[] dArr5 = new double[4];
        double[] dArr6 = new double[20];
        double[] dArr7 = new double[20];
        double[] dArr8 = new double[6];
        double[] dArr9 = new double[6];
        b bVar4 = new b();
        b bVar5 = new b();
        double d7 = dArr[2];
        if (d7 < -500.0d || d7 > 25000.0d) {
            StringBuffer stringBuffer3 = stringBuffer2;
            stringBuffer3.setLength(0);
            stringBuffer3.append("location for swe_rise_trans() must be between -500 and 25000 m above sea");
            return;
        }
        l.m(2);
        double[] dArr10 = dArr5;
        bVar3.f1251a = 0.0d;
        double d8 = dArr[0];
        double d9 = dArr[1];
        double[] dArr11 = dArr9;
        double d10 = dArr[2];
        r rVar = mVar4.f1317a;
        q qVar2 = rVar.f1450a;
        double[] dArr12 = dArr4;
        L1 l12 = qVar2.f1445m;
        l12.f503a = d8;
        l12.f504b = d9;
        l12.f505c = d10;
        int i13 = 1;
        qVar2.f1435b = true;
        double d11 = 0.0d;
        l12.f506d = 0.0d;
        rVar.B();
        if ((i2 & 3) == 0) {
            i3 = i2 | 1;
        } else {
            i3 = i2;
        }
        int i14 = -1;
        double d12 = d2 - 0.08333333333333333d;
        int i15 = -1;
        double d13 = 0.0d;
        int i16 = 0;
        while (i16 <= 14) {
            dArr6[i16] = d12;
            b bVar6 = bVar4;
            double[] dArr13 = dArr7;
            double[] dArr14 = dArr8;
            double[] dArr15 = dArr6;
            double d14 = d11;
            double[] dArr16 = dArr10;
            if (mVar4.f1317a.p(l.b(d12) + d12, 0, 34818, dArr2, stringBuffer) != i14) {
                if (i16 == 0) {
                    d5 = o.n[0];
                } else {
                    d5 = d13;
                }
                int i17 = 0;
                double[] dArr17 = dArr11;
                int i18 = i16;
                int i19 = i15;
                double[] dArr18 = dArr12;
                int i20 = 1;
                int i21 = i14;
                double[] dArr19 = dArr2;
                m mVar5 = mVar4;
                mVar4.b(d12, dArr, dArr2, dArr3[i16]);
                double[] dArr20 = dArr3[i18];
                dArr20[1] = dArr20[1] + (Math.asin(((d5 / 2.0d) / 1.4959787066E11d) / dArr2[2]) * 57.2957795130823d);
                m mVar6 = mVar5;
                double d15 = d12;
                double[] dArr21 = dArr;
                mVar6.c(d15, dArr21, dArr20, dArr19);
                mVar6.b(d15, dArr21, dArr19, dArr3[i18]);
                double[] dArr22 = dArr3[i18];
                double d16 = 0.0d;
                dArr22[1] = dArr22[1] - 0.0d;
                double d17 = dArr22[2] - 0.0d;
                dArr22[2] = d17;
                dArr13[i18] = d17;
                if (i18 > 1) {
                    double d18 = dArr3[i18 - 2][1];
                    dArr17[0] = d18;
                    double d19 = dArr3[i18 - 1][1];
                    dArr17[1] = d19;
                    double d20 = dArr22[1];
                    dArr17[2] = d20;
                    if (d19 <= d18 || d19 <= d20) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if ((d19 < d18 && d19 < d20) || z2) {
                        m.a(d18, d19, d20, 0.08333333333333333d, bVar6, bVar5);
                        b bVar7 = bVar6;
                        double d21 = 0.027777777777777776d;
                        double d22 = bVar7.f1251a + 0.08333333333333333d + (d12 - 0.08333333333333333d);
                        while (d21 > 1.0E-4d) {
                            double d23 = d22 - d21;
                            int i22 = 0;
                            while (i22 < 3) {
                                m mVar7 = mVar5;
                                int i23 = i21;
                                int i24 = i18;
                                int i25 = i20;
                                int i26 = i17;
                                if (mVar7.f1317a.p(l.b(d23) + d23, i17, 34818, dArr19, stringBuffer) != i23) {
                                    int i27 = i23;
                                    int i28 = i22;
                                    double d24 = d16;
                                    mVar7.b(d23, dArr, dArr19, dArr18);
                                    double d25 = dArr18[i25] - d24;
                                    dArr18[i25] = d25;
                                    dArr17[i28] = d25;
                                    d23 += d21;
                                    i22 = i28 + 1;
                                    i17 = i26;
                                    bVar7 = bVar7;
                                    d16 = d24;
                                    mVar5 = mVar7;
                                    i21 = i27;
                                    i18 = i24;
                                    i20 = i25;
                                } else {
                                    return;
                                }
                            }
                            b bVar8 = bVar7;
                            double d26 = d16;
                            int i29 = i18;
                            int i30 = i20;
                            int i31 = i17;
                            m mVar8 = mVar5;
                            int i32 = i21;
                            m.a(dArr17[0], dArr17[i30], dArr17[2], d21, bVar8, bVar5);
                            d22 = bVar8.f1251a + d21 + d22;
                            d21 /= 3.0d;
                            i18 = i29;
                            i20 = i30;
                        }
                        bVar2 = bVar7;
                        d6 = d16;
                        i11 = i18;
                        i10 = i20;
                        mVar3 = mVar5;
                        i12 = i21;
                        i15 = i19 + 1;
                        dArr16[i15] = d22;
                        i16 = i11 + 1;
                        d12 += 0.08333333333333333d;
                        bVar4 = bVar2;
                        mVar4 = mVar3;
                        i14 = i12;
                        dArr10 = dArr16;
                        dArr7 = dArr13;
                        i13 = i10;
                        d13 = d5;
                        dArr11 = dArr17;
                        dArr12 = dArr18;
                        dArr2 = dArr19;
                        d11 = d6;
                        dArr6 = dArr15;
                        dArr8 = dArr14;
                    }
                }
                bVar2 = bVar6;
                d6 = 0.0d;
                i11 = i18;
                i10 = 1;
                mVar3 = mVar5;
                i12 = i21;
                i15 = i19;
                i16 = i11 + 1;
                d12 += 0.08333333333333333d;
                bVar4 = bVar2;
                mVar4 = mVar3;
                i14 = i12;
                dArr10 = dArr16;
                dArr7 = dArr13;
                i13 = i10;
                d13 = d5;
                dArr11 = dArr17;
                dArr12 = dArr18;
                dArr2 = dArr19;
                d11 = d6;
                dArr6 = dArr15;
                dArr8 = dArr14;
            } else {
                return;
            }
        }
        int i33 = i13;
        double[] dArr23 = dArr2;
        double[] dArr24 = dArr7;
        double[] dArr25 = dArr8;
        double[] dArr26 = dArr6;
        double d27 = d11;
        double[] dArr27 = dArr10;
        double[] dArr28 = dArr11;
        double[] dArr29 = dArr12;
        int i34 = i14;
        m mVar9 = mVar4;
        int i35 = i15;
        int i36 = 0;
        int i37 = 14;
        while (i36 <= i35) {
            int i38 = i33;
            while (true) {
                if (i38 > i37) {
                    i7 = i35;
                    i8 = i34;
                    mVar2 = mVar9;
                    double d28 = d27;
                    int i39 = i37;
                    i9 = i36;
                    d4 = d28;
                    break;
                } else if (dArr27[i36] < dArr26[i38]) {
                    for (int i40 = i37; i40 >= i38; i40--) {
                        int i41 = i40 + 1;
                        dArr26[i41] = dArr26[i40];
                        dArr24[i41] = dArr24[i40];
                    }
                    double d29 = dArr27[i36];
                    dArr26[i38] = d29;
                    m mVar10 = mVar9;
                    int i42 = i34;
                    if (mVar9.f1317a.p(l.b(d29) + d29, 0, 34818, dArr23, stringBuffer) != i42) {
                        i8 = i42;
                        int i43 = i38;
                        mVar2 = mVar10;
                        int i44 = i37;
                        i9 = i36;
                        i7 = i35;
                        mVar10.b(dArr26[i38], dArr, dArr23, dArr29);
                        dArr29[i33] = dArr29[i33] + (Math.asin(((d13 / 2.0d) / 1.4959787066E11d) / dArr23[2]) * 57.2957795130823d);
                        m mVar11 = mVar2;
                        double[] dArr30 = dArr;
                        mVar11.c(dArr26[i43], dArr30, dArr29, dArr23);
                        mVar11.b(dArr26[i43], dArr30, dArr23, dArr29);
                        d4 = 0.0d;
                        dArr29[i33] = dArr29[i33] - 0.0d;
                        double d30 = dArr29[2] - 0.0d;
                        dArr29[2] = d30;
                        dArr24[i43] = d30;
                        i37 = i44 + 1;
                    } else {
                        return;
                    }
                } else {
                    double d31 = d27;
                    int i45 = i37;
                    int i46 = i36;
                    double d32 = d31;
                    i38++;
                    mVar9 = mVar9;
                    i34 = i34;
                    i36 = i46;
                    d27 = d31;
                    i35 = i35;
                }
            }
            int i47 = i9 + 1;
            d27 = d4;
            mVar9 = mVar2;
            i34 = i8;
            i35 = i7;
            i36 = i47;
        }
        double d33 = d27;
        int i48 = i34;
        int i49 = i37;
        m mVar12 = mVar9;
        bVar3.f1251a = d33;
        int i50 = i33;
        while (i50 <= i49) {
            int i51 = i50 - 1;
            double d34 = dArr24[i51];
            double d35 = dArr24[i50];
            if (d34 * d35 < d33 && ((d34 >= d35 || (i3 & 1) != 0) && (d34 <= d35 || (i3 & 2) != 0))) {
                dArr28[0] = d34;
                dArr28[i33] = dArr24[i50];
                dArr25[0] = dArr26[i51];
                dArr25[i33] = dArr26[i50];
                int i52 = 0;
                double d36 = d12;
                int i53 = 20;
                while (i52 < i53) {
                    double d37 = (dArr25[0] + dArr25[i33]) / 2.0d;
                    int i54 = i49;
                    m mVar13 = mVar12;
                    int i55 = i48;
                    if (mVar12.f1317a.p(l.b(d37) + d37, 0, 34818, dArr23, stringBuffer) != i55) {
                        int i56 = i55;
                        int i57 = i52;
                        int i58 = i53;
                        int i59 = i50;
                        double d38 = d33;
                        mVar13.b(d37, dArr, dArr23, dArr29);
                        dArr29[i33] = dArr29[i33] + (Math.asin(((d13 / 2.0d) / 1.4959787066E11d) / dArr23[2]) * 57.2957795130823d);
                        m mVar14 = mVar13;
                        double d39 = d37;
                        double[] dArr31 = dArr;
                        mVar14.c(d39, dArr31, dArr29, dArr23);
                        mVar14.b(d39, dArr31, dArr23, dArr29);
                        dArr29[i33] = dArr29[i33] - d38;
                        double d40 = dArr29[2] - d38;
                        dArr29[2] = d40;
                        if (dArr28[0] * d40 <= d38) {
                            dArr28[i33] = d40;
                            dArr25[i33] = d37;
                        } else {
                            dArr28[0] = d40;
                            dArr25[0] = d37;
                        }
                        i52 = i57 + 1;
                        i48 = i56;
                        i53 = i58;
                        i50 = i59;
                        d36 = d37;
                        i49 = i54;
                        mVar12 = mVar13;
                        d33 = d38;
                    } else {
                        return;
                    }
                }
                d3 = d33;
                i4 = i49;
                mVar = mVar12;
                i6 = i48;
                int i60 = i53;
                i5 = i50;
                if (d36 > d2) {
                    bVar3.f1251a = d36;
                    return;
                }
                d12 = d36;
            } else {
                d3 = d33;
                i4 = i49;
                mVar = mVar12;
                i6 = i48;
                i5 = i50;
            }
            i50 = i5 + 1;
            i48 = i6;
            i49 = i4;
            mVar12 = mVar;
            d33 = d3;
        }
        StringBuffer stringBuffer4 = stringBuffer;
        stringBuffer4.setLength(0);
        stringBuffer4.append("rise or set not found for planet ");
        stringBuffer4.append(0);
    }

    public final void v(int i2, double d2, double d3) {
        int i3;
        int i4 = 0;
        if (i2 < 0) {
            i2 = 0;
        }
        q qVar = this.f1450a;
        W0 w02 = qVar.n;
        w02.f638a = i2;
        if (i2 >= 256) {
            i3 = i2 % 256;
        } else {
            i3 = i2;
        }
        if (i3 == 18 || i3 == 19 || i3 == 20) {
            w02.f638a = (i2 & -513) | 256;
        }
        if (i3 < 30 || i3 == 255) {
            i4 = i3;
        } else {
            w02.f638a = 0;
        }
        qVar.f1436c = true;
        if (i4 == 255) {
            w02.f640c = d2;
            w02.f639b = d3;
        } else {
            a aVar = o.f1400o[i4];
            w02.f640c = aVar.f1249a;
            w02.f639b = aVar.f1250b;
        }
        B();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:131:0x02b7, code lost:
        if (C(r1, r2 | 64, true, r10, (java.lang.StringBuffer) null) != 0) goto L_0x0398;
     */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x01d4  */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x0337  */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x03cd  */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x03d1 A[LOOP:16: B:189:0x03cf->B:190:0x03d1, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:196:0x03e6  */
    /* JADX WARNING: Removed duplicated region for block: B:200:0x03f9  */
    /* JADX WARNING: Removed duplicated region for block: B:205:0x0404 A[LOOP:19: B:204:0x0402->B:205:0x0404, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:208:0x040f  */
    /* JADX WARNING: Removed duplicated region for block: B:213:0x0434  */
    /* JADX WARNING: Removed duplicated region for block: B:460:0x080d A[LOOP:31: B:459:0x080b->B:460:0x080d, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x00da  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x00f6  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0108  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0111  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0126  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0141  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x01a9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int w(double r40, int r42, int r43, double[] r44, java.lang.StringBuffer r45) {
        /*
            r39 = this;
            r7 = r39
            r9 = r40
            r6 = r42
            r15 = r45
            I0.q r14 = r7.f1450a
            I0.i[] r0 = r14.f1438e
            r13 = 0
            r8 = r0[r13]
            r12 = 10
            r11 = r0[r12]
            if (r15 == 0) goto L_0x0018
            r15.setLength(r13)
        L_0x0018:
            int[] r0 = r14.f1448q
            r4 = 5
            r1 = r0[r4]
            r5 = 6
            r0 = r0[r5]
            if (r0 != 0) goto L_0x0023
            r0 = 1
        L_0x0023:
            r1 = 262144(0x40000, float:3.67342E-40)
            r3 = r43 & r1
            if (r3 == 0) goto L_0x002f
            r3 = -524289(0xfffffffffff7ffff, float:NaN)
            r3 = r43 & r3
            goto L_0x0031
        L_0x002f:
            r3 = r43
        L_0x0031:
            r16 = 32768(0x8000, float:4.5918E-41)
            r17 = r3 & r16
            if (r17 == 0) goto L_0x003d
            r17 = -802825(0xfffffffffff3bff7, float:NaN)
            r3 = r3 & r17
        L_0x003d:
            r17 = r3 & 8
            if (r17 == 0) goto L_0x0043
            r3 = r3 | 1536(0x600, float:2.152E-42)
        L_0x0043:
            r4 = r3 & 16384(0x4000, float:2.2959E-41)
            if (r4 == 0) goto L_0x0049
            r3 = r3 | 1536(0x600, float:2.152E-42)
        L_0x0049:
            r4 = r3 & 32
            if (r4 == 0) goto L_0x004f
            r3 = r3 | 64
        L_0x004f:
            r4 = r3 & 16
            if (r4 == 0) goto L_0x0055
            r3 = r3 | 1536(0x600, float:2.152E-42)
        L_0x0055:
            r18 = 65536(0x10000, float:9.18355E-41)
            r4 = r3 & r18
            r19 = -786433(0xfffffffffff3ffff, float:NaN)
            if (r4 == 0) goto L_0x0062
            r3 = r3 | 64
            r3 = r3 & r19
        L_0x0062:
            r4 = r3 & 4
            r20 = r11
            if (r4 == 0) goto L_0x006a
            r4 = 4
            goto L_0x006b
        L_0x006a:
            r4 = r13
        L_0x006b:
            if (r4 != 0) goto L_0x006e
            r4 = 4
        L_0x006e:
            r3 = r3 & -8
            r3 = r3 | r4
            r4 = 22
            r11 = 21
            r5 = 11
            r2 = 12
            r13 = 13
            if (r6 == r13) goto L_0x0087
            if (r6 == r5) goto L_0x0087
            if (r6 == r2) goto L_0x0087
            if (r6 == r12) goto L_0x0087
            if (r6 == r11) goto L_0x0087
            if (r6 != r4) goto L_0x0089
        L_0x0087:
            r3 = r3 & r19
        L_0x0089:
            r12 = 999(0x3e7, float:1.4E-42)
            r11 = 40
            if (r6 < r11) goto L_0x0093
            if (r6 > r12) goto L_0x0093
            r3 = r3 & r19
        L_0x0093:
            r19 = r3 & r1
            r25 = 524288(0x80000, float:7.34684E-40)
            if (r19 == 0) goto L_0x00aa
            if (r15 == 0) goto L_0x00a4
            r2 = 0
            r15.setLength(r2)
            java.lang.String r2 = "you did not call swe_set_jpl_file(); default to SEFLG_JPLHOR_APPROX"
            r15.append(r2)
        L_0x00a4:
            r2 = -262145(0xfffffffffffbffff, float:NaN)
            r2 = r2 & r3
            r3 = r2 | r25
        L_0x00aa:
            r1 = r1 & r3
            r2 = 131072(0x20000, float:1.83671E-40)
            if (r1 == 0) goto L_0x00b0
            r3 = r3 | r2
        L_0x00b0:
            r1 = r3 & r25
            if (r1 == 0) goto L_0x00bb
            r1 = 1
            if (r0 == r1) goto L_0x00bc
            r0 = r3 | r2
            r2 = r0
            goto L_0x00bd
        L_0x00bb:
            r1 = 1
        L_0x00bc:
            r2 = r3
        L_0x00bd:
            r0 = r2 & 4
            r3 = r2 & 16384(0x4000, float:2.2959E-41)
            if (r3 == 0) goto L_0x00d2
            if (r0 == 0) goto L_0x00d2
            if (r15 == 0) goto L_0x00cc
            java.lang.String r0 = "barycentric Moshier positions are not supported."
            r15.append(r0)
        L_0x00cc:
            I0.t r0 = new I0.t
            r0.<init>(r15)
            throw r0
        L_0x00d2:
            r22 = r2 & r18
            if (r22 == 0) goto L_0x00f6
            boolean r0 = r14.f1436c
            if (r0 != 0) goto L_0x00f6
            r25 = 0
            r27 = 0
            r28 = 0
            r0 = r39
            r30 = r1
            r1 = r27
            r13 = r2
            r31 = r3
            r12 = r30
            r11 = 12
            r2 = r28
            r11 = r5
            r4 = r25
            r0.v(r1, r2, r4)
            goto L_0x00fb
        L_0x00f6:
            r12 = r1
            r13 = r2
            r31 = r3
            r11 = r5
        L_0x00fb:
            I0.c r0 = r14.f1441i
            double r1 = r0.f1252a
            r3 = 4702519064147263488(0x4142b42c80000000, double:2451545.0)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L_0x010b
            r7.e(r3, r13, r0)
        L_0x010b:
            int r0 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            r25 = 0
            if (r0 != 0) goto L_0x0126
            I0.c r0 = r14.f1441i
            double r1 = r0.f1252a
            I0.c r3 = r14.f1440h
            r3.f1252a = r1
            double r1 = r0.f1253b
            r3.f1253b = r1
            double r1 = r0.f1254c
            r3.f1254c = r1
            double r0 = r0.f1255d
            r3.f1255d = r0
            goto L_0x0135
        L_0x0126:
            I0.c r0 = r14.f1440h
            double r1 = r0.f1252a
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r1 != 0) goto L_0x0132
            int r1 = (r9 > r25 ? 1 : (r9 == r25 ? 0 : -1))
            if (r1 != 0) goto L_0x0135
        L_0x0132:
            r7.e(r9, r13, r0)
        L_0x0135:
            int r0 = r7.f1458j
            r0 = r0 & 256(0x100, float:3.59E-43)
            r5 = r13 & 256(0x100, float:3.59E-43)
            r1 = r13 & 64
            I0.s r4 = r7.f1452c
            if (r1 != 0) goto L_0x01a4
            I0.h r1 = r14.f1442j
            double r2 = r1.f1285a
            int r2 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r2 != 0) goto L_0x0151
            int r2 = (r9 > r25 ? 1 : (r9 == r25 ? 0 : -1))
            if (r2 == 0) goto L_0x0151
            if (r0 != 0) goto L_0x01a4
            if (r5 == 0) goto L_0x01a4
        L_0x0151:
            double[] r0 = r1.f1286b
            r4.y(r9, r13, r0)
            I0.h r0 = r14.f1442j
            r0.f1285a = r9
            double[] r1 = r0.f1286b
            r2 = r1[r12]
            double r1 = java.lang.Math.sin(r2)
            r0.f1287c = r1
            I0.h r0 = r14.f1442j
            double[] r1 = r0.f1286b
            r2 = r1[r12]
            double r1 = java.lang.Math.cos(r2)
            r0.f1288d = r1
            r7.f1458j = r13
            I0.h r0 = r14.f1442j
            I0.c r1 = r14.f1440h
            o(r0, r1)
            if (r5 == 0) goto L_0x01a4
            r0 = 4547007122018943789(0x3f1a36e2eb1c432d, double:1.0E-4)
            double r0 = r9 - r0
            I0.h r2 = r14.f1444l
            double[] r3 = r2.f1286b
            r4.y(r0, r13, r3)
            r2.f1285a = r0
            double[] r0 = r2.f1286b
            r34 = r0[r12]
            double r0 = java.lang.Math.sin(r34)
            r2.f1287c = r0
            double[] r0 = r2.f1286b
            r34 = r0[r12]
            double r0 = java.lang.Math.cos(r34)
            r2.f1288d = r0
            I0.c r0 = r14.f1440h
            o(r2, r0)
        L_0x01a4:
            r3 = 3
            r1 = 2
            r2 = -1
            if (r6 != r2) goto L_0x01d4
            I0.c r0 = r14.f1440h
            double r4 = r0.f1253b
            I0.h r0 = r14.f1442j
            double[] r0 = r0.f1286b
            r8 = r0[r12]
            double r8 = r8 + r4
            r17 = 0
            r44[r17] = r8
            r44[r12] = r4
            r4 = r0[r17]
            r44[r1] = r4
            r1 = r0[r12]
            r44[r3] = r1
            r0 = r17
        L_0x01c4:
            if (r0 > r3) goto L_0x01d3
            r1 = r44[r0]
            r4 = 4633260481411531253(0x404ca5dc1a63c1f5, double:57.2957795130823)
            double r1 = r1 * r4
            r44[r0] = r1
            int r0 = r0 + 1
            goto L_0x01c4
        L_0x01d3:
            return r13
        L_0x01d4:
            r17 = 0
            r0 = 24
            if (r6 != r12) goto L_0x044a
            I0.i[] r6 = r14.f1438e
            r6 = r6[r12]
            double[] r6 = r6.f1291b
            I0.n r8 = r7.f1454e
            r18 = 1
            r11 = 0
            r0 = r8
            r8 = r1
            r19 = r6
            r6 = r2
            r1 = r40
            r3 = r18
            r21 = r4
            r4 = r11
            r20 = r5
            r5 = r45
            int r0 = r0.n(r1, r3, r4, r5)
            if (r0 != r6) goto L_0x01fc
            goto L_0x021a
        L_0x01fc:
            I0.p r0 = r7.f1451b
            r1 = 0
            r2 = 0
            r11 = 0
            r5 = r8
            r8 = r0
            r9 = r40
            r4 = 4
            r3 = r12
            r0 = 10
            r12 = r18
            r36 = r13
            r4 = r17
            r13 = r1
            r1 = r14
            r14 = r2
            r15 = r45
            int r2 = r8.d(r9, r11, r12, r13, r14, r15)
            if (r2 != r6) goto L_0x021e
        L_0x021a:
            x(r44)
            return r6
        L_0x021e:
            r2 = 6
            double[] r8 = new double[r2]
            double[] r9 = new double[r2]
            double[] r10 = new double[r2]
            double[] r11 = new double[r2]
            double[] r12 = new double[r2]
            double[] r13 = new double[r2]
            double[] r14 = new double[r2]
            I0.i[] r2 = r1.f1438e
            r15 = r2[r4]
            r0 = r2[r0]
            r3 = r2[r3]
            r2 = r36
            r4 = r2 & -6145(0xffffffffffffe7ff, float:NaN)
            int r5 = r3.f1294e
            r5 = r5 & -6145(0xffffffffffffe7ff, float:NaN)
            if (r4 != r5) goto L_0x024a
            r3.f1294e = r2
            r0 = r2 & 7
            r3.f1293d = r0
            r15 = r2
            r17 = r19
            goto L_0x0442
        L_0x024a:
            r4 = 0
            r5 = 5
        L_0x024c:
            if (r4 > r5) goto L_0x025a
            double[] r6 = r3.f1290a
            r23 = r6[r4]
            r8[r4] = r23
            r11[r4] = r23
            int r4 = r4 + 1
            r6 = -1
            goto L_0x024c
        L_0x025a:
            r4 = 0
        L_0x025b:
            if (r4 > r5) goto L_0x026a
            r23 = r8[r4]
            double[] r6 = r15.f1290a
            r27 = r6[r4]
            double r23 = r23 + r27
            r8[r4] = r23
            int r4 = r4 + 1
            goto L_0x025b
        L_0x026a:
            r16 = r2 & r16
            if (r16 == 0) goto L_0x02da
            H0.L1 r0 = r1.f1445m
            double r5 = r0.f506d
            r18 = r12
            r22 = r13
            double r12 = r3.f1292c
            int r0 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r0 != 0) goto L_0x0280
            int r0 = (r5 > r25 ? 1 : (r5 == r25 ? 0 : -1))
            if (r0 != 0) goto L_0x0282
        L_0x0280:
            r5 = 5
            goto L_0x029c
        L_0x0282:
            r5 = 5
            r13 = 0
        L_0x0284:
            if (r13 > r5) goto L_0x0293
            H0.L1 r0 = r1.f1445m
            java.io.Serializable r0 = r0.f507e
            double[] r0 = (double[]) r0
            r23 = r0[r13]
            r10[r13] = r23
            int r13 = r13 + 1
            goto L_0x0284
        L_0x0293:
            r37 = r1
            r38 = r2
            r12 = r3
            r13 = r5
            r17 = r19
            goto L_0x02bb
        L_0x029c:
            r4 = r2 | 64
            r6 = 1
            r23 = 0
            r0 = r39
            r37 = r1
            r38 = r2
            r1 = r12
            r12 = r3
            r3 = r4
            r13 = 4
            r4 = r6
            r6 = r5
            r5 = r10
            r13 = r6
            r17 = r19
            r6 = r23
            int r0 = r0.C(r1, r3, r4, r5, r6)
            if (r0 == 0) goto L_0x02bb
            goto L_0x0398
        L_0x02bb:
            r0 = 0
        L_0x02bc:
            if (r0 > r13) goto L_0x02c8
            r1 = r11[r0]
            r3 = r10[r0]
            double r1 = r1 - r3
            r11[r0] = r1
            int r0 = r0 + 1
            goto L_0x02bc
        L_0x02c8:
            r0 = 0
        L_0x02c9:
            if (r0 > r13) goto L_0x02d7
            r1 = r10[r0]
            double[] r3 = r15.f1290a
            r4 = r3[r0]
            double r1 = r1 + r4
            r10[r0] = r1
            int r0 = r0 + 1
            goto L_0x02c9
        L_0x02d7:
            r6 = r38
            goto L_0x0333
        L_0x02da:
            r37 = r1
            r38 = r2
            r18 = r12
            r22 = r13
            r17 = r19
            r12 = r3
            r13 = r5
            if (r31 == 0) goto L_0x02ff
            r0 = 0
        L_0x02e9:
            if (r0 > r13) goto L_0x02f0
            r10[r0] = r25
            int r0 = r0 + 1
            goto L_0x02e9
        L_0x02f0:
            r0 = 0
        L_0x02f1:
            if (r0 > r13) goto L_0x02d7
            r1 = r11[r0]
            double[] r3 = r15.f1290a
            r4 = r3[r0]
            double r1 = r1 + r4
            r11[r0] = r1
            int r0 = r0 + 1
            goto L_0x02f1
        L_0x02ff:
            r6 = r38
            r1 = r6 & 8
            if (r1 == 0) goto L_0x0327
            r1 = 0
        L_0x0306:
            if (r1 > r13) goto L_0x0311
            double[] r2 = r0.f1290a
            r3 = r2[r1]
            r10[r1] = r3
            int r1 = r1 + 1
            goto L_0x0306
        L_0x0311:
            r1 = 0
        L_0x0312:
            if (r1 > r13) goto L_0x0333
            r2 = r11[r1]
            double[] r4 = r15.f1290a
            r23 = r4[r1]
            double[] r4 = r0.f1290a
            r27 = r4[r1]
            double r23 = r23 - r27
            double r23 = r23 + r2
            r11[r1] = r23
            int r1 = r1 + 1
            goto L_0x0312
        L_0x0327:
            r0 = 0
        L_0x0328:
            if (r0 > r13) goto L_0x0333
            double[] r1 = r15.f1290a
            r2 = r1[r0]
            r10[r0] = r2
            int r0 = r0 + 1
            goto L_0x0328
        L_0x0333:
            r19 = r6 & 16
            if (r19 != 0) goto L_0x03cd
            r21.getClass()
            double r0 = I0.s.e(r11)
            double r0 = java.lang.Math.sqrt(r0)
            r2 = 4774214028411142144(0x42416a5d2d220000, double:1.4959787066E11)
            double r0 = r0 * r2
            r2 = 4733809291562057728(0x41b1de784a000000, double:2.99792458E8)
            double r0 = r0 / r2
            r2 = 4680673776000565248(0x40f5180000000000, double:86400.0)
            double r0 = r0 / r2
            double r2 = r12.f1292c
            double r2 = r2 - r0
            int r4 = r12.f1293d
            r5 = 4
            if (r4 == r5) goto L_0x035d
            goto L_0x0384
        L_0x035d:
            r4 = 0
        L_0x035e:
            r5 = 2
            if (r4 > r5) goto L_0x0384
            r23 = r8[r4]
            int r11 = r4 + 3
            r27 = r8[r11]
            double r27 = r27 * r0
            double r23 = r23 - r27
            r8[r4] = r23
            double[] r5 = r15.f1290a
            r23 = r5[r4]
            r27 = r5[r11]
            double r27 = r27 * r0
            double r23 = r23 - r27
            r22[r4] = r23
            r23 = r5[r11]
            r22[r11] = r23
            r18[r4] = r25
            r18[r11] = r25
            int r4 = r4 + 1
            goto L_0x035e
        L_0x0384:
            if (r16 == 0) goto L_0x03aa
            r4 = r6 | 64
            r5 = 0
            r11 = 0
            r0 = r39
            r1 = r2
            r3 = r4
            r4 = r5
            r5 = r14
            r15 = r6
            r6 = r11
            int r0 = r0.C(r1, r3, r4, r5, r6)
            if (r0 == 0) goto L_0x039d
        L_0x0398:
            x(r44)
            r14 = -1
            return r14
        L_0x039d:
            r0 = 0
        L_0x039e:
            if (r0 > r13) goto L_0x03ce
            r1 = r14[r0]
            r3 = r22[r0]
            double r1 = r1 + r3
            r14[r0] = r1
            int r0 = r0 + 1
            goto L_0x039e
        L_0x03aa:
            r15 = r6
            if (r31 == 0) goto L_0x03b5
            r0 = 0
        L_0x03ae:
            if (r0 > r13) goto L_0x03ce
            r14[r0] = r25
            int r0 = r0 + 1
            goto L_0x03ae
        L_0x03b5:
            r0 = r15 & 8
            if (r0 == 0) goto L_0x03c3
            r0 = 0
        L_0x03ba:
            if (r0 > r13) goto L_0x03ce
            r1 = r18[r0]
            r14[r0] = r1
            int r0 = r0 + 1
            goto L_0x03ba
        L_0x03c3:
            r0 = 0
        L_0x03c4:
            if (r0 > r13) goto L_0x03ce
            r1 = r22[r0]
            r14[r0] = r1
            int r0 = r0 + 1
            goto L_0x03c4
        L_0x03cd:
            r15 = r6
        L_0x03ce:
            r0 = 0
        L_0x03cf:
            if (r0 > r13) goto L_0x03db
            r1 = r8[r0]
            r3 = r10[r0]
            double r1 = r1 - r3
            r8[r0] = r1
            int r0 = r0 + 1
            goto L_0x03cf
        L_0x03db:
            if (r19 != 0) goto L_0x03f7
            r0 = r15 & 1024(0x400, float:1.435E-42)
            if (r0 != 0) goto L_0x03f7
            r7.y(r8, r10, r15)
            if (r20 == 0) goto L_0x03f7
            r3 = 3
        L_0x03e7:
            if (r3 > r13) goto L_0x03f7
            r0 = r8[r3]
            r4 = r10[r3]
            r18 = r14[r3]
            double r4 = r4 - r18
            double r4 = r4 + r0
            r8[r3] = r4
            int r3 = r3 + 1
            goto L_0x03e7
        L_0x03f7:
            if (r20 != 0) goto L_0x0401
            r3 = 3
        L_0x03fa:
            if (r3 > r13) goto L_0x0401
            r8[r3] = r25
            int r3 = r3 + 1
            goto L_0x03fa
        L_0x0401:
            r0 = 0
        L_0x0402:
            if (r0 > r13) goto L_0x040b
            r1 = r8[r0]
            r9[r0] = r1
            int r0 = r0 + 1
            goto L_0x0402
        L_0x040b:
            r0 = r15 & 32
            if (r0 != 0) goto L_0x0434
            double r0 = r12.f1292c
            I0.s r2 = r7.f1452c
            r27 = 0
            r31 = -1
            r25 = r2
            r26 = r8
            r28 = r0
            r30 = r15
            r25.C(r26, r27, r28, r30, r31)
            if (r20 == 0) goto L_0x042e
            double r2 = r12.f1292c
            r5 = -1
            r0 = r39
            r1 = r8
            r4 = r15
            r0.E(r1, r2, r4, r5)
        L_0x042e:
            r5 = r37
            I0.c r0 = r5.f1440h
        L_0x0432:
            r5 = r0
            goto L_0x0439
        L_0x0434:
            r5 = r37
            I0.c r0 = r5.f1441i
            goto L_0x0432
        L_0x0439:
            r0 = r39
            r1 = r12
            r2 = r15
            r3 = r8
            r4 = r9
            r0.d(r1, r2, r3, r4, r5)
        L_0x0442:
            r2 = r15
            r6 = r17
        L_0x0445:
            r14 = 0
            r15 = 24
            goto L_0x080a
        L_0x044a:
            r21 = r4
            r3 = r12
            r12 = r13
            r5 = r14
            r0 = 10
            r13 = 5
            r14 = r2
            r2 = 6
            if (r6 != 0) goto L_0x045b
            if (r31 == 0) goto L_0x045b
            double[] r0 = r8.f1291b
            return r14
        L_0x045b:
            r1 = 14
            if (r6 == 0) goto L_0x0479
            r4 = 2
            if (r6 == r4) goto L_0x0479
            r4 = 3
            if (r6 == r4) goto L_0x0479
            r3 = 4
            if (r6 == r3) goto L_0x0479
            if (r6 == r13) goto L_0x0479
            if (r6 == r2) goto L_0x0479
            r2 = 7
            if (r6 == r2) goto L_0x0479
            r3 = 8
            if (r6 == r3) goto L_0x0479
            r2 = 9
            if (r6 == r2) goto L_0x0479
            if (r6 != r1) goto L_0x0481
        L_0x0479:
            r8 = r5
            r11 = r14
            r13 = r15
            r2 = 24
            r14 = 0
            goto L_0x07ce
        L_0x0481:
            r32 = 4562254508917369340(0x3f50624dd2f1a9fc, double:0.001)
            if (r6 != r0) goto L_0x0507
            r0 = r12 & 8
            if (r0 != 0) goto L_0x04fc
            if (r31 == 0) goto L_0x0490
            goto L_0x04fc
        L_0x0490:
            I0.i[] r0 = r5.f1439f
            r1 = 0
            r6 = r0[r1]
            double[] r8 = r6.f1291b
            I0.n r0 = r7.f1454e
            double[] r5 = r6.f1290a
            r17 = 0
            r1 = r40
            r16 = r3
            r11 = 1
            r3 = r5
            r29 = r4
            r4 = r17
            r17 = r5
            r5 = r45
            int r0 = r0.m(r1, r3, r4, r5)
            if (r0 != r14) goto L_0x04b5
            x(r44)
            return r14
        L_0x04b5:
            double r1 = r9 - r32
            r4 = 3
            I0.n r0 = r7.f1454e
            r3 = r17
            r5 = r45
            int r0 = r0.m(r1, r3, r4, r5)
            if (r0 != r14) goto L_0x04c8
            x(r44)
            return r14
        L_0x04c8:
            r0 = 0
            r1 = r17[r0]
            r3 = r17[r29]
            r21.getClass()
            double r1 = I0.s.i(r1, r3)
            double r1 = r1 / r32
            r17[r29] = r1
            r17[r13] = r25
            r1 = 4
            r17[r1] = r25
            r6.f1292c = r9
            r6.f1294e = r14
            r7.b(r0, r12)
            if (r22 != 0) goto L_0x04f8
            r0 = r12 & 32
            if (r0 != 0) goto L_0x04f8
            double[] r0 = r6.f1291b
            r0[r11] = r25
            r0[r1] = r25
            r0[r13] = r25
            r0[r16] = r25
            r1 = 11
            r0[r1] = r25
        L_0x04f8:
            r6 = r8
            r2 = r12
            goto L_0x0445
        L_0x04fc:
            r4 = 24
            r13 = 0
        L_0x04ff:
            if (r13 >= r4) goto L_0x0506
            r44[r13] = r25
            int r13 = r13 + 1
            goto L_0x04ff
        L_0x0506:
            return r12
        L_0x0507:
            r16 = r3
            r29 = r4
            r0 = 12
            r4 = 24
            r11 = 1
            if (r6 != r0) goto L_0x057c
            r0 = r12 & 8
            if (r0 != 0) goto L_0x0571
            if (r31 == 0) goto L_0x0519
            goto L_0x0571
        L_0x0519:
            I0.i[] r0 = r5.f1439f
            r5 = 2
            r6 = r0[r5]
            double[] r8 = r6.f1291b
            I0.n r0 = r7.f1454e
            double[] r3 = r6.f1290a
            r16 = 0
            r1 = r40
            r17 = r3
            r4 = r16
            r5 = r45
            int r0 = r0.l(r1, r3, r4, r5)
            if (r0 != r14) goto L_0x0538
            x(r44)
            return r14
        L_0x0538:
            double r1 = r9 - r32
            r4 = 3
            I0.n r0 = r7.f1454e
            r3 = r17
            r5 = r45
            int r0 = r0.l(r1, r3, r4, r5)
            if (r0 != r14) goto L_0x054b
            x(r44)
            return r14
        L_0x054b:
            r0 = 0
        L_0x054c:
            if (r0 > r11) goto L_0x0562
            int r1 = r0 + 3
            r2 = r17[r0]
            r4 = r17[r1]
            r21.getClass()
            double r2 = I0.s.i(r2, r4)
            double r2 = r2 / r32
            r17[r1] = r2
            int r0 = r0 + 1
            goto L_0x054c
        L_0x0562:
            r17[r13] = r25
            r6.f1292c = r9
            r6.f1294e = r14
            r0 = 2
            r7.b(r0, r12)
            double[] r0 = r6.f1291b
            r0[r13] = r25
            goto L_0x04f8
        L_0x0571:
            r4 = 24
            r13 = 0
        L_0x0574:
            if (r13 >= r4) goto L_0x057b
            r44[r13] = r25
            int r13 = r13 + 1
            goto L_0x0574
        L_0x057b:
            return r12
        L_0x057c:
            r0 = 11
            if (r6 != r0) goto L_0x05c6
            r0 = r12 & 8
            if (r0 != 0) goto L_0x0586
            if (r31 == 0) goto L_0x0588
        L_0x0586:
            r9 = r4
            goto L_0x05bd
        L_0x0588:
            I0.i[] r0 = r5.f1439f
            r6 = r0[r11]
            double[] r8 = r6.f1291b
            r3 = 1
            r0 = r39
            r1 = r40
            r9 = r4
            r4 = r12
            r5 = r45
            int r0 = r0.l(r1, r3, r4, r5)
            int r2 = r6.f1294e
            r1 = r2 & r18
            if (r1 != 0) goto L_0x05b2
            r1 = r2 & 32
            if (r1 != 0) goto L_0x05b2
            double[] r1 = r6.f1291b
            r1[r11] = r25
            r3 = 4
            r1[r3] = r25
            r1[r16] = r25
            r3 = 11
            r1[r3] = r25
        L_0x05b2:
            if (r0 != r14) goto L_0x05b8
            x(r44)
            return r14
        L_0x05b8:
            r6 = r8
            r15 = r9
        L_0x05ba:
            r14 = 0
            goto L_0x080a
        L_0x05bd:
            r13 = 0
        L_0x05be:
            if (r13 >= r9) goto L_0x05c5
            r44[r13] = r25
            int r13 = r13 + 1
            goto L_0x05be
        L_0x05c5:
            return r12
        L_0x05c6:
            r11 = r4
            r0 = 13
            if (r6 != r0) goto L_0x05f8
            r0 = r12 & 8
            if (r0 != 0) goto L_0x05ef
            if (r31 == 0) goto L_0x05d2
            goto L_0x05ef
        L_0x05d2:
            I0.i[] r0 = r5.f1439f
            r6 = r0[r29]
            double[] r8 = r6.f1291b
            r3 = 3
            r0 = r39
            r1 = r40
            r4 = r12
            r5 = r45
            int r0 = r0.l(r1, r3, r4, r5)
            int r2 = r6.f1294e
            if (r0 != r14) goto L_0x05ec
            x(r44)
            return r14
        L_0x05ec:
            r6 = r8
            r15 = r11
            goto L_0x05ba
        L_0x05ef:
            r13 = 0
        L_0x05f0:
            if (r13 >= r11) goto L_0x05f7
            r44[r13] = r25
            int r13 = r13 + 1
            goto L_0x05f0
        L_0x05f7:
            return r12
        L_0x05f8:
            r0 = 4693615925507653632(0x412312d100000000, double:625000.5)
            r2 = 21
            if (r6 != r2) goto L_0x064e
            r2 = r12 & 8
            if (r2 != 0) goto L_0x0645
            if (r31 == 0) goto L_0x0608
            goto L_0x0645
        L_0x0608:
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 < 0) goto L_0x0631
            r0 = 4703306021341233152(0x41457fe840000000, double:2818000.5)
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x0616
            goto L_0x0631
        L_0x0616:
            I0.i[] r0 = r5.f1439f
            r1 = 4
            r6 = r0[r1]
            double[] r8 = r6.f1291b
            r3 = 4
            r0 = r39
            r1 = r40
            r4 = r12
            r5 = r45
            int r0 = r0.k(r1, r3, r4, r5)
            int r2 = r6.f1294e
            if (r0 != r14) goto L_0x05ec
            x(r44)
            return r14
        L_0x0631:
            r13 = 0
        L_0x0632:
            if (r13 >= r11) goto L_0x0639
            r44[r13] = r25
            int r13 = r13 + 1
            goto L_0x0632
        L_0x0639:
            if (r15 == 0) goto L_0x0644
            r0 = 0
            r15.setLength(r0)
            java.lang.String r0 = "Interpolated apsides are restricted to JD 625000.5 - JD 2818000.5"
            r15.append(r0)
        L_0x0644:
            return r14
        L_0x0645:
            r13 = 0
        L_0x0646:
            if (r13 >= r11) goto L_0x064d
            r44[r13] = r25
            int r13 = r13 + 1
            goto L_0x0646
        L_0x064d:
            return r12
        L_0x064e:
            r2 = 22
            if (r6 != r2) goto L_0x069e
            r2 = r12 & 8
            if (r2 != 0) goto L_0x0695
            if (r31 == 0) goto L_0x0659
            goto L_0x0695
        L_0x0659:
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 < 0) goto L_0x0681
            r0 = 4703306021341233152(0x41457fe840000000, double:2818000.5)
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x0667
            goto L_0x0681
        L_0x0667:
            I0.i[] r0 = r5.f1439f
            r6 = r0[r13]
            double[] r8 = r6.f1291b
            r3 = 5
            r0 = r39
            r1 = r40
            r4 = r12
            r5 = r45
            int r0 = r0.k(r1, r3, r4, r5)
            int r2 = r6.f1294e
            if (r0 != r14) goto L_0x05ec
            x(r44)
            return r14
        L_0x0681:
            r13 = 0
        L_0x0682:
            if (r13 >= r11) goto L_0x0689
            r44[r13] = r25
            int r13 = r13 + 1
            goto L_0x0682
        L_0x0689:
            if (r15 == 0) goto L_0x0694
            r0 = 0
            r15.setLength(r0)
            java.lang.String r0 = "Interpolated apsides are restricted to JD 625000.5 - JD 2818000.5"
            r15.append(r0)
        L_0x0694:
            return r14
        L_0x0695:
            r13 = 0
        L_0x0696:
            if (r13 >= r11) goto L_0x069d
            r44[r13] = r25
            int r13 = r13 + 1
            goto L_0x0696
        L_0x069d:
            return r12
        L_0x069e:
            r0 = 15
            if (r6 == r0) goto L_0x06ba
            r0 = 16
            if (r6 == r0) goto L_0x06ba
            r0 = 17
            if (r6 == r0) goto L_0x06ba
            r0 = 18
            if (r6 == r0) goto L_0x06ba
            r0 = 19
            if (r6 == r0) goto L_0x06ba
            r0 = 20
            if (r6 == r0) goto L_0x06ba
            r0 = 10000(0x2710, float:1.4013E-41)
            if (r6 <= r0) goto L_0x06c2
        L_0x06ba:
            r8 = r5
            r3 = r14
            r4 = r15
            r1 = 11
            r5 = 0
            goto L_0x074e
        L_0x06c2:
            r0 = 40
            if (r6 < r0) goto L_0x072c
            r0 = 999(0x3e7, float:1.4E-42)
            if (r6 > r0) goto L_0x072c
            I0.i[] r0 = r5.f1438e
            r1 = 11
            r13 = r0[r1]
            double[] r4 = r13.f1291b
            r3 = 0
            r0 = r39
            r1 = r40
            r16 = r4
            r4 = r12
            r12 = r5
            r5 = r45
            int r0 = r0.m(r1, r3, r4, r5)
            I0.i[] r1 = r12.f1438e
            r2 = 0
            r1 = r1[r2]
            int r1 = r1.f1294e
            int r12 = r6 + -40
            double[] r3 = r8.f1290a
            r4 = r20
            double[] r4 = r4.f1290a
            I0.p r8 = r7.f1451b
            double[] r5 = r13.f1290a
            r9 = r40
            r13 = r11
            r11 = r5
            r5 = r2
            r2 = r13
            r13 = r3
            r3 = r14
            r14 = r4
            r4 = r15
            r15 = r45
            int r8 = r8.f(r9, r11, r12, r13, r14, r15)
            if (r8 == 0) goto L_0x070a
            x(r44)
            return r3
        L_0x070a:
            if (r0 != r3) goto L_0x0710
            x(r44)
            return r3
        L_0x0710:
            int r0 = r7.c(r6, r1, r4)
            if (r0 != r3) goto L_0x071a
            x(r44)
            return r3
        L_0x071a:
            r4 = -2
            if (r0 == r4) goto L_0x0728
            r4 = -3
            if (r0 != r4) goto L_0x0721
            goto L_0x0728
        L_0x0721:
            r15 = r2
            r14 = r5
            r6 = r16
            r2 = r1
            goto L_0x080a
        L_0x0728:
            x(r44)
            return r3
        L_0x072c:
            r3 = r14
            r4 = r15
            r5 = 0
            if (r4 == 0) goto L_0x074a
            r4.setLength(r5)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "illegal planet number "
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r1 = "."
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r4.append(r0)
        L_0x074a:
            x(r44)
            return r3
        L_0x074e:
            r0 = 23
            if (r6 >= r0) goto L_0x0757
            int[] r0 = I0.q.f1433s
            r0 = r0[r6]
            goto L_0x075f
        L_0x0757:
            r0 = 10004(0x2714, float:1.4019E-41)
            if (r6 > r0) goto L_0x075e
            int r0 = r6 + -9987
            goto L_0x075f
        L_0x075e:
            r0 = r1
        L_0x075f:
            I0.i[] r1 = r8.f1438e
            r1 = r1[r0]
            double[] r1 = r1.f1291b
            r1 = 12
            if (r0 != r1) goto L_0x077c
            r1 = 4701201595814117376(0x413e05f180000000, double:1967601.5)
            int r1 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r1 < 0) goto L_0x077f
            r1 = 4704597597464035328(0x414a1696c0000000, double:3419437.5)
            int r1 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r1 <= 0) goto L_0x077c
            goto L_0x077f
        L_0x077c:
            r1 = 13
            goto L_0x078a
        L_0x077f:
            if (r4 == 0) goto L_0x0789
            r4.setLength(r5)
            java.lang.String r0 = "Chiron's ephemeris is restricted to JD 1967601.5 - JD 3419437.5"
            r4.append(r0)
        L_0x0789:
            return r3
        L_0x078a:
            if (r0 != r1) goto L_0x07a9
            r0 = 4693750340804149248(0x41238d1100000000, double:640648.5)
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 < 0) goto L_0x079e
            r0 = 4706472400617734144(0x4150bfb660000000, double:4390617.5)
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x07a9
        L_0x079e:
            if (r4 == 0) goto L_0x07a8
            r4.setLength(r5)
            java.lang.String r0 = "Pholus's ephemeris is restricted to JD 640648.5 - JD 4390617.5"
            r4.append(r0)
        L_0x07a8:
            return r3
        L_0x07a9:
            r6 = 0
            r0 = r39
            r1 = r40
            r11 = r3
            r3 = r6
            r13 = r4
            r4 = r12
            r14 = r5
            r5 = r45
            int r0 = r0.m(r1, r3, r4, r5)
            if (r0 != r11) goto L_0x07bf
            x(r44)
            return r11
        L_0x07bf:
            I0.i[] r0 = r8.f1438e
            r0 = r0[r14]
            int r0 = r0.f1294e
            if (r13 == 0) goto L_0x07ca
            r13.setLength(r14)
        L_0x07ca:
            x(r44)
            return r11
        L_0x07ce:
            r0 = r12 & 8
            if (r0 == 0) goto L_0x07dd
            if (r6 != 0) goto L_0x07eb
            r13 = r14
        L_0x07d5:
            if (r13 >= r2) goto L_0x07dc
            r44[r13] = r25
            int r13 = r13 + 1
            goto L_0x07d5
        L_0x07dc:
            return r12
        L_0x07dd:
            if (r31 == 0) goto L_0x07e0
            goto L_0x07eb
        L_0x07e0:
            if (r6 != r1) goto L_0x07eb
            r13 = r14
        L_0x07e3:
            if (r13 >= r2) goto L_0x07ea
            r44[r13] = r25
            int r13 = r13 + 1
            goto L_0x07e3
        L_0x07ea:
            return r12
        L_0x07eb:
            int[] r0 = I0.q.f1433s
            r3 = r0[r6]
            I0.i[] r0 = r8.f1438e
            r6 = r0[r3]
            double[] r8 = r6.f1291b
            r0 = r39
            r15 = r2
            r1 = r40
            r4 = r12
            r5 = r45
            int r0 = r0.m(r1, r3, r4, r5)
            if (r0 != r11) goto L_0x0807
            x(r44)
            return r11
        L_0x0807:
            int r2 = r6.f1294e
            r6 = r8
        L_0x080a:
            r13 = r14
        L_0x080b:
            if (r13 >= r15) goto L_0x0814
            r0 = r6[r13]
            r44[r13] = r0
            int r13 = r13 + 1
            goto L_0x080b
        L_0x0814:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.r.w(double, int, int, double[], java.lang.StringBuffer):int");
    }

    public final void y(double[] dArr, double[] dArr2, int i2) {
        double[] dArr3 = new double[6];
        double[] dArr4 = new double[6];
        double[] dArr5 = new double[6];
        double[] dArr6 = new double[6];
        for (int i3 = 0; i3 <= 5; i3++) {
            double d2 = dArr[i3];
            dArr3[i3] = d2;
            dArr5[i3] = d2;
        }
        this.f1452c.getClass();
        double sqrt = Math.sqrt(s.e(dArr5));
        for (int i4 = 0; i4 <= 2; i4++) {
            dArr4[i4] = (((dArr2[i4 + 3] / 24.0d) / 3600.0d) / 2.99792458E8d) * 1.4959787066E11d;
        }
        double sqrt2 = Math.sqrt(1.0d - s.e(dArr4));
        double f2 = f(dArr5, dArr4) / sqrt;
        double d3 = sqrt2 + 1.0d;
        double d4 = (f2 / d3) + 1.0d;
        for (int i5 = 0; i5 <= 2; i5++) {
            dArr[i5] = (((d4 * sqrt) * dArr4[i5]) + (dArr[i5] * sqrt2)) / (f2 + 1.0d);
        }
        if ((i2 & 256) != 0) {
            for (int i6 = 0; i6 <= 2; i6++) {
                dArr5[i6] = dArr3[i6] - (1.0E-4d * dArr3[i6 + 3]);
            }
            double sqrt3 = Math.sqrt(s.e(dArr5));
            double f3 = f(dArr5, dArr4) / sqrt3;
            double d5 = (f3 / d3) + 1.0d;
            for (int i7 = 0; i7 <= 2; i7++) {
                dArr6[i7] = (((d5 * sqrt3) * dArr4[i7]) + (dArr5[i7] * sqrt2)) / (f3 + 1.0d);
            }
            for (int i8 = 0; i8 <= 2; i8++) {
                int i9 = i8 + 3;
                dArr[i9] = (((dArr[i8] - dArr3[i8]) - (dArr6[i8] - dArr5[i8])) / 1.0E-4d) + dArr[i9];
            }
        }
    }

    public final void z(double[] dArr, int i2) {
        double d2;
        double d3;
        int i3 = i2;
        double[] dArr2 = new double[6];
        double[] dArr3 = new double[6];
        double[] dArr4 = new double[6];
        double[] dArr5 = new double[6];
        double[] dArr6 = new double[6];
        double[] dArr7 = new double[6];
        double[] dArr8 = new double[6];
        q qVar = this.f1450a;
        i[] iVarArr = qVar.f1438e;
        i iVar = iVarArr[0];
        i iVar2 = iVarArr[10];
        int i4 = iVar.f1293d;
        for (int i5 = 0; i5 <= 5; i5++) {
            dArr8[i5] = iVar.f1290a[i5];
        }
        if ((32768 & i3) != 0) {
            for (int i6 = 0; i6 <= 5; i6++) {
                dArr8[i6] = dArr8[i6] + ((double[]) qVar.f1445m.f507e)[i6];
            }
        }
        for (int i7 = 0; i7 <= 2; i7++) {
            dArr3[i7] = dArr[i7];
        }
        for (int i8 = 0; i8 <= 2; i8++) {
            dArr4[i8] = dArr8[i8];
        }
        for (int i9 = 0; i9 <= 5; i9++) {
            dArr7[i9] = iVar2.f1290a[i9];
        }
        for (int i10 = 0; i10 <= 2; i10++) {
            dArr5[i10] = (dArr[i10] + dArr8[i10]) - dArr7[i10];
        }
        this.f1452c.getClass();
        double sqrt = Math.sqrt(s.e(dArr3));
        double sqrt2 = Math.sqrt(s.e(dArr5));
        double sqrt3 = Math.sqrt(s.e(dArr4));
        for (int i11 = 0; i11 <= 2; i11++) {
            dArr3[i11] = dArr3[i11] / sqrt;
            dArr5[i11] = dArr5[i11] / sqrt2;
            dArr4[i11] = dArr4[i11] / sqrt3;
        }
        double f2 = f(dArr3, dArr5);
        double f3 = f(dArr3, dArr4);
        double f4 = f(dArr5, dArr4);
        double sqrt4 = Math.sqrt(1.0d - (f3 * f3));
        double d4 = 0.004652417528031441d / sqrt3;
        if (sqrt4 < d4) {
            d2 = n(sqrt4 / d4);
        } else {
            d2 = 1.0d;
        }
        double d5 = ((((d2 * 2.65424880035974E20d) / 2.99792458E8d) / 2.99792458E8d) / 1.4959787066E11d) / sqrt3;
        double d6 = f4 + 1.0d;
        for (int i12 = 0; i12 <= 2; i12++) {
            dArr2[i12] = ((((dArr4[i12] * f2) - (dArr5[i12] * f3)) * (d5 / d6)) + dArr3[i12]) * sqrt;
        }
        if ((i3 & 256) != 0) {
            for (int i13 = 0; i13 <= 2; i13++) {
                dArr3[i13] = dArr[i13] - (-5.0E-7d * dArr[i13 + 3]);
            }
            for (int i14 = 0; i14 <= 2; i14++) {
                dArr4[i14] = dArr8[i14] - (dArr8[i14 + 3] * -5.0E-7d);
            }
            for (int i15 = 0; i15 <= 2; i15++) {
                int i16 = i15 + 3;
                dArr5[i15] = ((dArr3[i15] + dArr8[i15]) - dArr7[i15]) - ((dArr8[i16] - dArr7[i16]) * -5.0E-7d);
            }
            double sqrt5 = Math.sqrt(s.e(dArr3));
            double sqrt6 = Math.sqrt(s.e(dArr5));
            double sqrt7 = Math.sqrt(s.e(dArr4));
            for (int i17 = 0; i17 <= 2; i17++) {
                dArr3[i17] = dArr3[i17] / sqrt5;
                dArr5[i17] = dArr5[i17] / sqrt6;
                dArr4[i17] = dArr4[i17] / sqrt7;
            }
            double f5 = f(dArr3, dArr5);
            double f6 = f(dArr3, dArr4);
            double f7 = f(dArr5, dArr4);
            double sqrt8 = Math.sqrt(1.0d - (f6 * f6));
            double d7 = 0.004652417528031441d / sqrt7;
            if (sqrt8 < d7) {
                d3 = n(sqrt8 / d7);
            } else {
                d3 = 1.0d;
            }
            double d8 = ((((d3 * 2.65424880035974E20d) / 2.99792458E8d) / 2.99792458E8d) / 1.4959787066E11d) / sqrt7;
            double d9 = f7 + 1.0d;
            for (int i18 = 0; i18 <= 2; i18++) {
                dArr6[i18] = ((((dArr4[i18] * f5) - (dArr5[i18] * f6)) * (d8 / d9)) + dArr3[i18]) * sqrt5;
            }
            for (int i19 = 0; i19 <= 2; i19++) {
                int i20 = i19 + 3;
                dArr[i20] = (((dArr2[i19] - dArr[i19]) - (dArr6[i19] - (dArr3[i19] * sqrt5))) / -5.0E-7d) + dArr[i20];
            }
        }
        for (int i21 = 0; i21 <= 2; i21++) {
            dArr[i21] = dArr2[i21];
        }
    }
}
