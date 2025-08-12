package I0;

import H0.L1;
import H0.R1;
import H0.W0;

public final class q {

    /* renamed from: r  reason: collision with root package name */
    public static final String f1432r;

    /* renamed from: s  reason: collision with root package name */
    public static final int[] f1433s = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 0, 0, 0, 0, 0, 12, 13, 14, 15, 16, 17};

    /* renamed from: a  reason: collision with root package name */
    public String f1434a = ".:./ephe:/users/ephe2/:/users/ephe/";

    /* renamed from: b  reason: collision with root package name */
    public boolean f1435b = false;

    /* renamed from: c  reason: collision with root package name */
    public boolean f1436c = false;

    /* renamed from: d  reason: collision with root package name */
    public final R1[] f1437d = new R1[7];

    /* renamed from: e  reason: collision with root package name */
    public final i[] f1438e = new i[18];

    /* renamed from: f  reason: collision with root package name */
    public final i[] f1439f = new i[6];
    public final k[] g = new k[24];

    /* renamed from: h  reason: collision with root package name */
    public final c f1440h;

    /* renamed from: i  reason: collision with root package name */
    public final c f1441i;

    /* renamed from: j  reason: collision with root package name */
    public final h f1442j;

    /* renamed from: k  reason: collision with root package name */
    public final h f1443k;

    /* renamed from: l  reason: collision with root package name */
    public final h f1444l;

    /* renamed from: m  reason: collision with root package name */
    public final L1 f1445m;
    public final W0 n;

    /* renamed from: o  reason: collision with root package name */
    public int f1446o;

    /* renamed from: p  reason: collision with root package name */
    public String f1447p;

    /* renamed from: q  reason: collision with root package name */
    public final int[] f1448q = new int[20];

    static {
        String str;
        if (System.getProperty("file.separator") == null) {
            str = "/";
        } else {
            str = System.getProperty("file.separator");
        }
        f1432r = str;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: I0.k[]} */
    /* JADX WARNING: type inference failed for: r1v7, types: [java.lang.Object, I0.c] */
    /* JADX WARNING: type inference failed for: r1v8, types: [java.lang.Object, I0.c] */
    /* JADX WARNING: type inference failed for: r1v12, types: [H0.L1, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v2, types: [double[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r1v13, types: [H0.W0, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r7v0, types: [I0.k, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public q() {
        /*
            r9 = this;
            r9.<init>()
            java.lang.String r0 = ".:./ephe:/users/ephe2/:/users/ephe/"
            r9.f1434a = r0
            r0 = 0
            r9.f1435b = r0
            r9.f1436c = r0
            r1 = 7
            H0.R1[] r2 = new H0.R1[r1]
            r9.f1437d = r2
            r2 = 18
            I0.i[] r3 = new I0.i[r2]
            r9.f1438e = r3
            r3 = 6
            I0.i[] r4 = new I0.i[r3]
            r9.f1439f = r4
            r4 = 24
            I0.k[] r5 = new I0.k[r4]
            r9.g = r5
            r5 = 20
            int[] r5 = new int[r5]
            r9.f1448q = r5
            r5 = r0
        L_0x0029:
            if (r5 >= r1) goto L_0x0038
            H0.R1[] r6 = r9.f1437d
            H0.R1 r7 = new H0.R1
            r8 = 1
            r7.<init>(r8)
            r6[r5] = r7
            int r5 = r5 + 1
            goto L_0x0029
        L_0x0038:
            r1 = r0
        L_0x0039:
            if (r1 >= r2) goto L_0x0047
            I0.i[] r5 = r9.f1438e
            I0.i r6 = new I0.i
            r6.<init>()
            r5[r1] = r6
            int r1 = r1 + 1
            goto L_0x0039
        L_0x0047:
            r1 = r0
        L_0x0048:
            if (r1 >= r3) goto L_0x0056
            I0.i[] r2 = r9.f1439f
            I0.i r5 = new I0.i
            r5.<init>()
            r2[r1] = r5
            int r1 = r1 + 1
            goto L_0x0048
        L_0x0056:
            r1 = r0
        L_0x0057:
            r5 = 0
            if (r1 >= r4) goto L_0x006d
            I0.k[] r2 = r9.g
            I0.k r7 = new I0.k
            r7.<init>()
            r7.f1302b = r5
            double[] r5 = new double[r4]
            r7.f1304d = r5
            r2[r1] = r7
            int r1 = r1 + 1
            goto L_0x0057
        L_0x006d:
            I0.c r1 = new I0.c
            r1.<init>()
            r9.f1440h = r1
            I0.c r1 = new I0.c
            r1.<init>()
            r9.f1441i = r1
            I0.h r1 = new I0.h
            r1.<init>()
            r9.f1442j = r1
            I0.h r1 = new I0.h
            r1.<init>()
            r9.f1443k = r1
            I0.h r1 = new I0.h
            r1.<init>()
            r9.f1444l = r1
            H0.L1 r1 = new H0.L1
            r1.<init>()
            double[] r2 = new double[r3]
            r1.f507e = r2
            r9.f1445m = r1
            H0.W0 r1 = new H0.W0
            r1.<init>()
            r1.f638a = r0
            r1.f639b = r5
            r1.f640c = r5
            r9.n = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.q.<init>():void");
    }
}
