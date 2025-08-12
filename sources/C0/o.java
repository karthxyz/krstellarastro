package C0;

import com.google.common.math.a;
import f1.g;
import s.f;
import t0.C0408d;
import t0.C0413i;
import t0.x;

public final class o {

    /* renamed from: y  reason: collision with root package name */
    public static final String f150y;

    /* renamed from: a  reason: collision with root package name */
    public final String f151a;

    /* renamed from: b  reason: collision with root package name */
    public int f152b;

    /* renamed from: c  reason: collision with root package name */
    public final String f153c;

    /* renamed from: d  reason: collision with root package name */
    public final String f154d;

    /* renamed from: e  reason: collision with root package name */
    public final C0413i f155e;

    /* renamed from: f  reason: collision with root package name */
    public final C0413i f156f;
    public final long g;

    /* renamed from: h  reason: collision with root package name */
    public long f157h;

    /* renamed from: i  reason: collision with root package name */
    public long f158i;

    /* renamed from: j  reason: collision with root package name */
    public final C0408d f159j;

    /* renamed from: k  reason: collision with root package name */
    public final int f160k;

    /* renamed from: l  reason: collision with root package name */
    public final int f161l;

    /* renamed from: m  reason: collision with root package name */
    public final long f162m;
    public long n;

    /* renamed from: o  reason: collision with root package name */
    public final long f163o;

    /* renamed from: p  reason: collision with root package name */
    public final long f164p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f165q;

    /* renamed from: r  reason: collision with root package name */
    public final int f166r;

    /* renamed from: s  reason: collision with root package name */
    public final int f167s;

    /* renamed from: t  reason: collision with root package name */
    public final int f168t;

    /* renamed from: u  reason: collision with root package name */
    public final long f169u;

    /* renamed from: v  reason: collision with root package name */
    public final int f170v;

    /* renamed from: w  reason: collision with root package name */
    public final int f171w;

    /* renamed from: x  reason: collision with root package name */
    public String f172x;

    static {
        String g2 = x.g("WorkSpec");
        g.d(g2, "tagWithPrefix(\"WorkSpec\")");
        f150y = g2;
    }

    public o(String str, int i2, String str2, String str3, C0413i iVar, C0413i iVar2, long j2, long j3, long j4, C0408d dVar, int i3, int i4, long j5, long j6, long j7, long j8, boolean z2, int i5, int i6, int i7, long j9, int i8, int i9, String str4) {
        C0413i iVar3 = iVar;
        C0413i iVar4 = iVar2;
        C0408d dVar2 = dVar;
        int i10 = i4;
        int i11 = i5;
        g.e(str, "id");
        a.l(i2, "state");
        g.e(str2, "workerClassName");
        g.e(str3, "inputMergerClassName");
        g.e(iVar3, "input");
        g.e(iVar4, "output");
        g.e(dVar2, "constraints");
        a.l(i10, "backoffPolicy");
        a.l(i11, "outOfQuotaPolicy");
        this.f151a = str;
        this.f152b = i2;
        this.f153c = str2;
        this.f154d = str3;
        this.f155e = iVar3;
        this.f156f = iVar4;
        this.g = j2;
        this.f157h = j3;
        this.f158i = j4;
        this.f159j = dVar2;
        this.f160k = i3;
        this.f161l = i10;
        this.f162m = j5;
        this.n = j6;
        this.f163o = j7;
        this.f164p = j8;
        this.f165q = z2;
        this.f166r = i11;
        this.f167s = i6;
        this.f168t = i7;
        this.f169u = j9;
        this.f170v = i8;
        this.f171w = i9;
        this.f172x = str4;
    }

    public static o b(o oVar, String str, C0413i iVar) {
        o oVar2 = oVar;
        int i2 = oVar2.f152b;
        String str2 = oVar2.f154d;
        C0413i iVar2 = oVar2.f156f;
        long j2 = oVar2.g;
        long j3 = oVar2.f157h;
        long j4 = oVar2.f158i;
        C0408d dVar = oVar2.f159j;
        int i3 = oVar2.f160k;
        int i4 = oVar2.f161l;
        long j5 = oVar2.f162m;
        long j6 = j4;
        long j7 = oVar2.n;
        long j8 = oVar2.f163o;
        long j9 = oVar2.f164p;
        boolean z2 = oVar2.f165q;
        int i5 = i3;
        int i6 = oVar2.f166r;
        long j10 = j9;
        int i7 = oVar2.f167s;
        long j11 = oVar2.f169u;
        int i8 = oVar2.f170v;
        String str3 = oVar2.f172x;
        String str4 = oVar2.f151a;
        g.e(str4, "id");
        a.l(i2, "state");
        g.e(str2, "inputMergerClassName");
        g.e(iVar2, "output");
        g.e(dVar, "constraints");
        a.l(i4, "backoffPolicy");
        a.l(i6, "outOfQuotaPolicy");
        int i9 = oVar2.f168t;
        int i10 = oVar2.f171w;
        int i11 = i8;
        int i12 = i7;
        int i13 = i6;
        return new o(str4, i2, str, str2, iVar, iVar2, j2, j3, j6, dVar, i5, i4, j5, j7, j8, j10, z2, i13, i12, i9, j11, i11, i10, str3);
    }

    public final long a() {
        boolean z2;
        long j2;
        long j3;
        long j4;
        if (this.f152b != 1 || this.f160k <= 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        long j5 = this.n;
        boolean f2 = f();
        long j6 = this.f158i;
        long j7 = this.f157h;
        int i2 = this.f161l;
        a.l(i2, "backoffPolicy");
        long j8 = this.f169u;
        int i3 = (j8 > Long.MAX_VALUE ? 1 : (j8 == Long.MAX_VALUE ? 0 : -1));
        int i4 = this.f167s;
        if (i3 == 0 || !f2) {
            if (z2) {
                int i5 = this.f160k;
                long j9 = this.f162m;
                if (i2 == 2) {
                    j4 = j9 * ((long) i5);
                } else {
                    j4 = (long) Math.scalb((float) j9, i5 - 1);
                }
                if (j4 > 18000000) {
                    j4 = 18000000;
                }
                j2 = j4 + j5;
            } else {
                long j10 = this.g;
                if (f2) {
                    if (i4 == 0) {
                        j3 = j5 + j10;
                    } else {
                        j3 = j5 + j7;
                    }
                    if (j6 == j7 || i4 != 0) {
                        j2 = j3;
                    } else {
                        j2 = (j7 - j6) + j3;
                    }
                } else if (j5 == -1) {
                    j2 = Long.MAX_VALUE;
                } else {
                    j2 = j5 + j10;
                }
            }
            return j2;
        } else if (i4 == 0) {
            return j8;
        } else {
            long j11 = j5 + 900000;
            if (j8 < j11) {
                return j11;
            }
            return j8;
        }
    }

    public final int c() {
        return this.f168t;
    }

    public final String d() {
        return this.f172x;
    }

    public final boolean e() {
        return !g.a(C0408d.f5462j, this.f159j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (g.a(this.f151a, oVar.f151a) && this.f152b == oVar.f152b && g.a(this.f153c, oVar.f153c) && g.a(this.f154d, oVar.f154d) && g.a(this.f155e, oVar.f155e) && g.a(this.f156f, oVar.f156f) && this.g == oVar.g && this.f157h == oVar.f157h && this.f158i == oVar.f158i && g.a(this.f159j, oVar.f159j) && this.f160k == oVar.f160k && this.f161l == oVar.f161l && this.f162m == oVar.f162m && this.n == oVar.n && this.f163o == oVar.f163o && this.f164p == oVar.f164p && this.f165q == oVar.f165q && this.f166r == oVar.f166r && this.f167s == oVar.f167s && this.f168t == oVar.f168t && this.f169u == oVar.f169u && this.f170v == oVar.f170v && this.f171w == oVar.f171w && g.a(this.f172x, oVar.f172x)) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        if (this.f157h != 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i2;
        int i3;
        int d2 = f.d(this.f152b);
        int hashCode = this.f153c.hashCode();
        int hashCode2 = this.f154d.hashCode();
        int hashCode3 = this.f155e.hashCode();
        int hashCode4 = this.f156f.hashCode();
        long j2 = this.g;
        long j3 = this.f157h;
        long j4 = this.f158i;
        int hashCode5 = this.f159j.hashCode();
        int d3 = f.d(this.f161l);
        long j5 = this.f162m;
        long j6 = this.n;
        long j7 = this.f163o;
        long j8 = this.f164p;
        int hashCode6 = (((((((((d3 + ((((hashCode5 + ((((((((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + ((d2 + (this.f151a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31)) * 31) + this.f160k) * 31)) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31) + ((int) (j6 ^ (j6 >>> 32)))) * 31) + ((int) (j7 ^ (j7 >>> 32)))) * 31) + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        if (this.f165q) {
            i2 = 1231;
        } else {
            i2 = 1237;
        }
        int d4 = f.d(this.f166r);
        long j9 = this.f169u;
        int i4 = (((((((((((d4 + ((hashCode6 + i2) * 31)) * 31) + this.f167s) * 31) + this.f168t) * 31) + ((int) ((j9 >>> 32) ^ j9))) * 31) + this.f170v) * 31) + this.f171w) * 31;
        String str = this.f172x;
        if (str == null) {
            i3 = 0;
        } else {
            i3 = str.hashCode();
        }
        return i4 + i3;
    }

    public final String toString() {
        return "{WorkSpec: " + this.f151a + '}';
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ o(java.lang.String r37, int r38, java.lang.String r39, java.lang.String r40, t0.C0413i r41, t0.C0413i r42, long r43, long r45, long r47, t0.C0408d r49, int r50, int r51, long r52, long r54, long r56, long r58, boolean r60, int r61, int r62, long r63, int r65, int r66, java.lang.String r67, int r68) {
        /*
            r36 = this;
            r0 = r68
            r1 = r0 & 2
            r2 = 1
            if (r1 == 0) goto L_0x0009
            r5 = r2
            goto L_0x000b
        L_0x0009:
            r5 = r38
        L_0x000b:
            r1 = r0 & 8
            if (r1 == 0) goto L_0x0017
            java.lang.Class<androidx.work.OverwritingInputMerger> r1 = androidx.work.OverwritingInputMerger.class
            java.lang.String r1 = r1.getName()
            r7 = r1
            goto L_0x0019
        L_0x0017:
            r7 = r40
        L_0x0019:
            r1 = r0 & 16
            if (r1 == 0) goto L_0x0021
            t0.i r1 = t0.C0413i.f5477b
            r8 = r1
            goto L_0x0023
        L_0x0021:
            r8 = r41
        L_0x0023:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x002b
            t0.i r1 = t0.C0413i.f5477b
            r9 = r1
            goto L_0x002d
        L_0x002b:
            r9 = r42
        L_0x002d:
            r1 = r0 & 64
            r3 = 0
            if (r1 == 0) goto L_0x0035
            r10 = r3
            goto L_0x0037
        L_0x0035:
            r10 = r43
        L_0x0037:
            r1 = r0 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L_0x003d
            r12 = r3
            goto L_0x003f
        L_0x003d:
            r12 = r45
        L_0x003f:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x0045
            r14 = r3
            goto L_0x0047
        L_0x0045:
            r14 = r47
        L_0x0047:
            r1 = r0 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L_0x0050
            t0.d r1 = t0.C0408d.f5462j
            r16 = r1
            goto L_0x0052
        L_0x0050:
            r16 = r49
        L_0x0052:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            r6 = 0
            if (r1 == 0) goto L_0x005a
            r17 = r6
            goto L_0x005c
        L_0x005a:
            r17 = r50
        L_0x005c:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L_0x0063
            r18 = r2
            goto L_0x0065
        L_0x0063:
            r18 = r51
        L_0x0065:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L_0x006c
            r19 = 30000(0x7530, double:1.4822E-319)
            goto L_0x006e
        L_0x006c:
            r19 = r52
        L_0x006e:
            r1 = r0 & 8192(0x2000, float:1.14794E-41)
            r21 = -1
            if (r1 == 0) goto L_0x0077
            r23 = r21
            goto L_0x0079
        L_0x0077:
            r23 = r54
        L_0x0079:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L_0x0080
            r25 = r3
            goto L_0x0082
        L_0x0080:
            r25 = r56
        L_0x0082:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x008b
            r27 = r21
            goto L_0x008d
        L_0x008b:
            r27 = r58
        L_0x008d:
            r1 = 65536(0x10000, float:9.18355E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0094
            r1 = r6
            goto L_0x0096
        L_0x0094:
            r1 = r60
        L_0x0096:
            r3 = 131072(0x20000, float:1.83671E-40)
            r3 = r3 & r0
            if (r3 == 0) goto L_0x009c
            goto L_0x009e
        L_0x009c:
            r2 = r61
        L_0x009e:
            r3 = 262144(0x40000, float:3.67342E-40)
            r3 = r3 & r0
            if (r3 == 0) goto L_0x00a6
            r29 = r6
            goto L_0x00a8
        L_0x00a6:
            r29 = r62
        L_0x00a8:
            r3 = 1048576(0x100000, float:1.469368E-39)
            r3 = r3 & r0
            if (r3 == 0) goto L_0x00b5
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r31 = r3
            goto L_0x00b7
        L_0x00b5:
            r31 = r63
        L_0x00b7:
            r3 = 2097152(0x200000, float:2.938736E-39)
            r3 = r3 & r0
            if (r3 == 0) goto L_0x00bf
            r33 = r6
            goto L_0x00c1
        L_0x00bf:
            r33 = r65
        L_0x00c1:
            r3 = 4194304(0x400000, float:5.877472E-39)
            r3 = r3 & r0
            if (r3 == 0) goto L_0x00cb
            r3 = -256(0xffffffffffffff00, float:NaN)
            r34 = r3
            goto L_0x00cd
        L_0x00cb:
            r34 = r66
        L_0x00cd:
            r3 = 8388608(0x800000, float:1.17549435E-38)
            r0 = r0 & r3
            if (r0 == 0) goto L_0x00d6
            r0 = 0
            r35 = r0
            goto L_0x00d8
        L_0x00d6:
            r35 = r67
        L_0x00d8:
            r30 = 0
            r3 = r36
            r4 = r37
            r6 = r39
            r21 = r23
            r23 = r25
            r25 = r27
            r27 = r1
            r28 = r2
            r3.<init>((java.lang.String) r4, (int) r5, (java.lang.String) r6, (java.lang.String) r7, (t0.C0413i) r8, (t0.C0413i) r9, (long) r10, (long) r12, (long) r14, (t0.C0408d) r16, (int) r17, (int) r18, (long) r19, (long) r21, (long) r23, (long) r25, (boolean) r27, (int) r28, (int) r29, (int) r30, (long) r31, (int) r33, (int) r34, (java.lang.String) r35)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.o.<init>(java.lang.String, int, java.lang.String, java.lang.String, t0.i, t0.i, long, long, long, t0.d, int, int, long, long, long, long, boolean, int, int, long, int, int, java.lang.String, int):void");
    }
}
