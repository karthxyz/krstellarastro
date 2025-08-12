package I0;

import A.a;

public final class p {

    /* renamed from: h  reason: collision with root package name */
    public static final int[] f1421h = {2, 2, 0, 1, 3, 4, 5, 6, 7, 8};

    /* renamed from: i  reason: collision with root package name */
    public static final double[] f1422i = {5.38101628688982E10d, 2.10664136433548E10d, 1.29597742283429E10d, 6.8905077493988E9d, 1.0925660377991E9d, 4.399609855372E8d, 1.542481193933E8d, 7.86550320744E7d, 5.22722451795E7d};

    /* renamed from: j  reason: collision with root package name */
    public static final double[] f1423j = {908103.259872d, 655127.28306d, 361679.244588d, 1279558.798488d, 123665.46746400002d, 180278.79948000002d, 1130598.0183960001d, 1095655.195728d, 860492.1546d};

    /* renamed from: k  reason: collision with root package name */
    public static final String[] f1424k = {"Cupido", "Hades", "Zeus", "Kronos", "Apollon", "Admetos", "Vulkanus", "Poseidon", "Isis-Transpluto", "Nibiru", "Harrington", "Leverrier", "Adams", "Lowell", "Pickering"};

    /* renamed from: l  reason: collision with root package name */
    public static final double[][] f1425l = {new double[]{2415020.0d, 2415020.0d, 104.5959d, 40.99837d, 0.0d, 0.0d, 0.0d, 0.0d}, new double[]{2415020.0d, 2415020.0d, 337.4517d, 50.667443d, 0.0d, 0.0d, 0.0d, 0.0d}, new double[]{2415020.0d, 2415020.0d, 104.0904d, 59.214362d, 0.0d, 0.0d, 0.0d, 0.0d}, new double[]{2415020.0d, 2415020.0d, 17.7346d, 64.816896d, 0.0d, 0.0d, 0.0d, 0.0d}, new double[]{2415020.0d, 2415020.0d, 138.0354d, 70.361652d, 0.0d, 0.0d, 0.0d, 0.0d}, new double[]{2415020.0d, 2415020.0d, -8.678d, 73.736476d, 0.0d, 0.0d, 0.0d, 0.0d}, new double[]{2415020.0d, 2415020.0d, 55.9826d, 77.445895d, 0.0d, 0.0d, 0.0d, 0.0d}, new double[]{2415020.0d, 2415020.0d, 165.3595d, 83.493733d, 0.0d, 0.0d, 0.0d, 0.0d}, new double[]{2368547.66d, 2431456.5d, 0.0d, 77.775d, 0.3d, 0.7d, 0.0d, 0.0d}, new double[]{1856113.380954d, 1856113.380954d, 0.0d, 234.8921d, 0.981092d, 103.966d, -44.567d, 158.708d}, new double[]{2374696.5d, 2451545.0d, 0.0d, 101.2d, 0.411d, 208.5d, 275.4d, 32.4d}, new double[]{2395662.5d, 2395662.5d, 34.05d, 36.15d, 0.10761d, 284.75d, 0.0d, 0.0d}, new double[]{2395662.5d, 2395662.5d, 24.28d, 37.25d, 0.12062d, 299.11d, 0.0d, 0.0d}, new double[]{2425977.5d, 2425977.5d, 281.0d, 43.0d, 0.202d, 204.9d, 0.0d, 0.0d}, new double[]{2425977.5d, 2425977.5d, 48.95d, 55.1d, 0.31d, 280.1d, 100.0d, 15.0d}};

    /* renamed from: a  reason: collision with root package name */
    public s f1426a;

    /* renamed from: b  reason: collision with root package name */
    public r f1427b;

    /* renamed from: c  reason: collision with root package name */
    public q f1428c;

    /* renamed from: d  reason: collision with root package name */
    public n f1429d;

    /* renamed from: e  reason: collision with root package name */
    public double[][] f1430e;

    /* renamed from: f  reason: collision with root package name */
    public double[][] f1431f;
    public j[] g;

    /* JADX WARNING: Removed duplicated region for block: B:94:0x0175  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x0174 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int a(double r21, java.lang.String r23, I0.b r24) {
        /*
            r0 = r23
            r1 = r24
            r2 = 4675252771358769152(0x40e1d5a000000000, double:36525.0)
            double r2 = r21 / r2
            double r4 = r2 * r2
            double r6 = r4 * r2
            double r8 = r6 * r2
            r10 = 5
            double[] r10 = new double[r10]
            r11 = 0
            r10[r11] = r2
            r12 = 1
            r10[r12] = r2
            r2 = 2
            r10[r2] = r4
            r2 = 3
            r10[r2] = r6
            r2 = 4
            r10[r2] = r8
            r3 = 43
            int r4 = r0.indexOf(r3)
            r5 = 45
            int r6 = r0.indexOf(r5)
            int r6 = r6 + r4
            r4 = -2
            if (r6 <= r4) goto L_0x0035
            r4 = r12
            goto L_0x0036
        L_0x0035:
            r4 = r11
        L_0x0036:
            r6 = 0
            r1.f1251a = r6
            r8 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r13 = r11
            r14 = r13
        L_0x003e:
            int r15 = r23.length()
            r6 = 9
            r7 = 32
            if (r13 >= r15) goto L_0x0058
            char r15 = r0.charAt(r13)
            if (r15 == r7) goto L_0x0054
            char r15 = r0.charAt(r13)
            if (r15 != r6) goto L_0x0058
        L_0x0054:
            int r13 = r13 + r12
            r6 = 0
            goto L_0x003e
        L_0x0058:
            int r15 = r23.length()
            if (r13 == r15) goto L_0x006a
            char r15 = r0.charAt(r13)
            if (r15 == r3) goto L_0x006a
            char r15 = r0.charAt(r13)
            if (r15 != r5) goto L_0x006f
        L_0x006a:
            r3 = r2
            r19 = 0
            goto L_0x0153
        L_0x006f:
            int r15 = r23.length()
            if (r13 >= r15) goto L_0x008c
            char r15 = r0.charAt(r13)
            r2 = 42
            if (r15 == r2) goto L_0x0089
            char r2 = r0.charAt(r13)
            if (r2 == r7) goto L_0x0089
            char r2 = r0.charAt(r13)
            if (r2 != r6) goto L_0x008c
        L_0x0089:
            int r13 = r13 + r12
            r2 = 4
            goto L_0x006f
        L_0x008c:
            int r2 = r23.length()
            r6 = 46
            if (r13 >= r2) goto L_0x00a5
            char r2 = r0.charAt(r13)
            r15 = 116(0x74, float:1.63E-43)
            if (r2 == r15) goto L_0x00a8
            char r2 = r0.charAt(r13)
            r15 = 84
            if (r2 != r15) goto L_0x00a5
            goto L_0x00a8
        L_0x00a5:
            r3 = 4
            goto L_0x0121
        L_0x00a8:
            int r13 = r13 + r12
            int r2 = r23.length()
            if (r13 >= r2) goto L_0x00c4
            char r2 = r0.charAt(r13)
            if (r2 == r3) goto L_0x00bb
            char r2 = r0.charAt(r13)
            if (r2 != r5) goto L_0x00c4
        L_0x00bb:
            r17 = r10[r11]
            double r8 = r8 * r17
            r3 = 4
        L_0x00c0:
            r19 = 0
            goto L_0x0138
        L_0x00c4:
            int r2 = r23.length()
            int r2 = java.lang.Math.min(r2, r13)
            java.lang.String r2 = r0.substring(r2)
            java.lang.Class<I0.s> r15 = I0.s.class
            monitor-enter(r15)
            java.lang.String r2 = r2.trim()     // Catch:{ all -> 0x00ea }
            r3 = r11
        L_0x00d8:
            int r5 = r2.length()     // Catch:{ all -> 0x00ea }
            if (r3 >= r5) goto L_0x00ec
            char r5 = r2.charAt(r3)     // Catch:{ all -> 0x00ea }
            boolean r5 = java.lang.Character.isDigit(r5)     // Catch:{ all -> 0x00ea }
            if (r5 == 0) goto L_0x00ec
            int r3 = r3 + r12
            goto L_0x00d8
        L_0x00ea:
            r0 = move-exception
            goto L_0x011f
        L_0x00ec:
            java.lang.String r2 = r2.substring(r11, r3)     // Catch:{ all -> 0x00ea }
            java.lang.String r2 = r2.trim()     // Catch:{ all -> 0x00ea }
            int r3 = r2.length()     // Catch:{ all -> 0x00ea }
            if (r3 == 0) goto L_0x0114
            java.lang.String r3 = r2.replace(r6, r7)     // Catch:{ all -> 0x00ea }
            java.lang.String r3 = r3.trim()     // Catch:{ all -> 0x00ea }
            int r3 = r3.length()     // Catch:{ all -> 0x00ea }
            if (r3 != 0) goto L_0x0109
            goto L_0x0114
        L_0x0109:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x00ea }
            int r2 = r2.intValue()     // Catch:{ all -> 0x00ea }
            monitor-exit(r15)
        L_0x0112:
            r3 = 4
            goto L_0x0117
        L_0x0114:
            monitor-exit(r15)
            r2 = r11
            goto L_0x0112
        L_0x0117:
            if (r2 > r3) goto L_0x00c0
            if (r2 < 0) goto L_0x00c0
            r15 = r10[r2]
            double r8 = r8 * r15
            goto L_0x00c0
        L_0x011f:
            monitor-exit(r15)
            throw r0
        L_0x0121:
            java.lang.String r2 = r0.substring(r13)
            double r15 = I0.s.a(r2)
            r19 = 0
            int r2 = (r15 > r19 ? 1 : (r15 == r19 ? 0 : -1))
            if (r2 != 0) goto L_0x0137
            char r2 = r0.charAt(r13)
            r5 = 48
            if (r2 != r5) goto L_0x0138
        L_0x0137:
            double r8 = r8 * r15
        L_0x0138:
            int r2 = r23.length()
            if (r13 >= r2) goto L_0x0150
            char r2 = r0.charAt(r13)
            boolean r2 = java.lang.Character.isDigit(r2)
            if (r2 != 0) goto L_0x014e
            char r2 = r0.charAt(r13)
            if (r2 != r6) goto L_0x0150
        L_0x014e:
            int r13 = r13 + r12
            goto L_0x0138
        L_0x0150:
            r5 = 45
            goto L_0x0177
        L_0x0153:
            if (r14 <= 0) goto L_0x015a
            double r5 = r1.f1251a
            double r5 = r5 + r8
            r1.f1251a = r5
        L_0x015a:
            int r2 = r23.length()
            if (r13 == r2) goto L_0x016a
            char r2 = r0.charAt(r13)
            r5 = 45
            if (r2 != r5) goto L_0x016c
            r2 = -1
            goto L_0x016d
        L_0x016a:
            r5 = 45
        L_0x016c:
            r2 = r12
        L_0x016d:
            double r6 = (double) r2
            int r2 = r23.length()
            if (r13 != r2) goto L_0x0175
            return r4
        L_0x0175:
            int r13 = r13 + r12
            r8 = r6
        L_0x0177:
            int r14 = r14 + r12
            r2 = r3
            r6 = r19
            r3 = 43
            goto L_0x003e
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.p.a(double, java.lang.String, I0.b):int");
    }

    public final void b(double d2, double[] dArr) {
        double[] dArr2 = new double[6];
        c cVar = this.f1428c.f1440h;
        double d3 = cVar.f1254c;
        double d4 = cVar.f1255d;
        double d5 = (d2 - 2415020.0d) / 36525.0d;
        this.f1426a.getClass();
        double g2 = s.g((((((1.44E-5d * d5) + 0.009192d) * d5) + 477198.8491d) * d5) + 296.104608d) * 0.0174532925199433d;
        double sin = Math.sin(g2);
        double cos = Math.cos(g2);
        double d6 = 1.9E-6d * d5;
        double g3 = s.g(((((d6 - 0.001436d) * d5) + 445267.1142d) * d5) + 350.737486d) * 0.0349065850398866d;
        double sin2 = Math.sin(g3);
        double cos2 = Math.cos(g3);
        double g4 = s.g((((((-3.0E-7d * d5) - 0.003211d) * d5) + 483202.0251d) * d5) + 11.250889d) * 0.0174532925199433d;
        double sin3 = Math.sin(g4);
        double cos3 = Math.cos(g4);
        double d7 = 6.28875d * sin;
        double d8 = ((sin2 * cos) - (cos2 * sin)) * 1.274018d;
        double d9 = 0.658309d * sin2;
        double d10 = sin * 2.0d * cos * 0.213616d;
        double sin4 = ((d10 + (d9 + (d8 + (d7 + (((((d6 - 0.001133d) * d5) + 481267.8831d) * d5) + 270.434164d))))) - (Math.sin(s.g((((((-3.3E-6d * d5) - 1.5E-4d) * d5) + 35999.0498d) * d5) + 358.475833d) * 0.0174532925199433d) * 0.185596d)) - (((2.0d * sin3) * cos3) * 0.114336d);
        double d11 = sin * cos3;
        double d12 = cos * sin3;
        double d13 = ((sin2 * cos3) - (sin3 * cos2)) * 0.173238d;
        double d14 = cos2 * 0.007843d;
        double d15 = ((cos * cos) - (sin * sin)) * 0.002824d;
        double sin5 = 4.263523E-5d / Math.sin((d15 + (d14 + ((((sin2 * sin) + (cos2 * cos)) * 0.009531d) + ((cos * 0.051818d) + 0.950724d)))) * 0.0174532925199433d);
        dArr2[0] = s.g(sin4) * 0.0174532925199433d;
        dArr2[1] = (d13 + a.e(d11, d12, 0.277693d, ((d11 + d12) * 0.280606d) + (5.128189d * sin3))) * 0.0174532925199433d;
        dArr2[2] = sin5;
        s.A(dArr2, 0, dArr2, 0);
        this.f1426a.getClass();
        s.q(dArr2, 0, dArr2, 0, -d3, d4);
        this.f1426a.C(dArr2, 0, d2, 0, 1);
        for (int i2 = 0; i2 <= 2; i2++) {
            dArr[i2] = dArr[i2] - (dArr2[i2] / 82.30055985272827d);
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(7:3|4|5|(3:6|7|(3:9|(3:16|178|226)(4:17|(1:19)(1:24)|25|(2:224|(2:28|231)(1:232))(2:29|(2:31|225)(20:223|32|(7:34|35|36|(1:38)(1:39)|40|(1:42)(2:43|(1:45)(2:46|(1:48)(5:49|(2:51|(1:53)(1:54))|(1:57)|58|59)))|55)(1:60)|61|(6:63|(2:64|(2:68|95)(1:227))|69|(1:71)(1:72)|73|(1:75)(2:76|(1:78)(2:79|(1:81)(2:82|(1:84)(5:85|(2:87|(1:89)(1:90))|(1:92)|93|94)))))(1:96)|(2:98|(3:(1:101)|102|103)(3:104|(1:106)|107))(1:109)|108|(5:111|(2:113|(1:115))|(1:118)|119|120)|116|(5:122|(2:126|(1:128))|(1:131)|132|133)|129|(2:135|(3:(1:138)|139|140)(1:141))|142|(2:144|(3:(1:147)|148|149)(1:150))|151|(2:153|(3:(1:156)|157|158)(1:159))|160|(3:162|(3:163|(1:229)(2:165|(2:167|230)(1:228))|169)|168)(1:170)|(2:174|(1:176))|177)))|221)(2:222|179))|187|188|233) */
    /* JADX WARNING: Code restructure failed: missing block: B:180:0x03c7, code lost:
        if (r12 != 0) goto L_0x03e2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:181:0x03c9, code lost:
        if (r14 == null) goto L_0x03dd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:182:0x03cb, code lost:
        r14.append(r0);
        r14.append(" elements for planet ");
        r14.append(r36);
        r14.append(" not found");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:183:0x03dd, code lost:
        r27.c();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:184:0x03e1, code lost:
        return -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:185:0x03e2, code lost:
        r27.c();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:186:0x03e5, code lost:
        return 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:234:?, code lost:
        return -1;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:187:0x03e7 */
    /* JADX WARNING: Removed duplicated region for block: B:197:0x0402  */
    /* JADX WARNING: Removed duplicated region for block: B:199:0x0412  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int c(int r36, double r37, I0.b r39, I0.b r40, I0.b r41, I0.b r42, I0.b r43, I0.b r44, I0.b r45, I0.b r46, java.lang.StringBuffer r47, I0.g r48, java.lang.StringBuffer r49) {
        /*
            r35 = this;
            r0 = r35
            r1 = r36
            r2 = r37
            r4 = r39
            r5 = r40
            r6 = r41
            r7 = r42
            r8 = r43
            r9 = r44
            r10 = r45
            r11 = r46
            r12 = r47
            r13 = r48
            r14 = r49
            I0.s r15 = r0.f1426a
            r13 = 20
            java.lang.String[] r13 = new java.lang.String[r13]
            r16 = 7
            r17 = 6
            r18 = 4
            r19 = 3
            r20 = 2
            r21 = 4580687790476533050(0x3f91df46a2529d3a, double:0.0174532925199433)
            I0.r r12 = r0.f1427b     // Catch:{ t -> 0x03f7 }
            java.lang.String r11 = "seorbel.txt"
            I0.q r10 = r0.f1428c     // Catch:{ t -> 0x03ec }
            java.lang.String r10 = r10.f1434a     // Catch:{ t -> 0x03ec }
            r0 = -1
            I0.d r10 = r12.A(r0, r11, r10, r14)     // Catch:{ t -> 0x03ec }
            java.lang.String r0 = ""
            r12 = r0
            r11 = -1
        L_0x0042:
            java.lang.String r24 = r10.g()     // Catch:{ IOException -> 0x008d, BufferUnderflowException -> 0x0089 }
            if (r24 == 0) goto L_0x03c0
            r25 = r0
            java.lang.String r0 = r24.trim()     // Catch:{ IOException -> 0x008d, BufferUnderflowException -> 0x0089 }
            r24 = r12
            r12 = 0
            char r9 = r0.charAt(r12)     // Catch:{ IOException -> 0x008d, BufferUnderflowException -> 0x0089 }
            r12 = 35
            if (r9 == r12) goto L_0x0063
            r12 = 13
            if (r9 == r12) goto L_0x0063
            r12 = 10
            if (r9 == r12) goto L_0x0063
            if (r9 != 0) goto L_0x0073
        L_0x0063:
            r12 = r45
            r0 = r4
            r9 = r7
            r1 = r8
            r27 = r10
            r4 = 1
            r10 = r44
            r7 = r47
            r8 = r48
            goto L_0x03b2
        L_0x0073:
            r9 = 35
            int r12 = r0.indexOf(r9)     // Catch:{ IOException -> 0x008d, BufferUnderflowException -> 0x0089 }
            if (r12 < 0) goto L_0x0091
            int r9 = r0.indexOf(r9)     // Catch:{ IOException -> 0x008d, BufferUnderflowException -> 0x0089 }
            r24 = r12
            r12 = 0
            java.lang.String r0 = r0.substring(r12, r9)     // Catch:{ IOException -> 0x008d, BufferUnderflowException -> 0x0089 }
            r9 = r25
            goto L_0x0094
        L_0x0089:
            r27 = r10
            goto L_0x03e7
        L_0x008d:
            r27 = r10
            goto L_0x03e7
        L_0x0091:
            r24 = r12
            r9 = 0
        L_0x0094:
            java.lang.String r12 = ","
            r15.getClass()     // Catch:{ IOException -> 0x008d, BufferUnderflowException -> 0x0089 }
            int r0 = I0.s.s(r0, r12, r13)     // Catch:{ IOException -> 0x008d, BufferUnderflowException -> 0x0089 }
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x008d, BufferUnderflowException -> 0x0089 }
            r12.<init>()     // Catch:{ IOException -> 0x008d, BufferUnderflowException -> 0x0089 }
            r26 = r9
            java.lang.String r9 = "error in file seorbel.txt, line "
            r12.append(r9)     // Catch:{ IOException -> 0x008d, BufferUnderflowException -> 0x0089 }
            r9 = 0
            r12.append(r9)     // Catch:{ IOException -> 0x008d, BufferUnderflowException -> 0x0089 }
            java.lang.String r9 = ":"
            r12.append(r9)     // Catch:{ IOException -> 0x008d, BufferUnderflowException -> 0x0089 }
            java.lang.String r12 = r12.toString()     // Catch:{ IOException -> 0x008d, BufferUnderflowException -> 0x0089 }
            r9 = 9
            if (r0 >= r9) goto L_0x00ca
            if (r14 == 0) goto L_0x00c8
            r0 = 0
            r14.setLength(r0)     // Catch:{ IOException -> 0x008d, BufferUnderflowException -> 0x0089 }
            r14.append(r12)     // Catch:{ IOException -> 0x008d, BufferUnderflowException -> 0x0089 }
            java.lang.String r0 = " nine elements required"
            r14.append(r0)     // Catch:{ IOException -> 0x008d, BufferUnderflowException -> 0x0089 }
        L_0x00c8:
            r0 = -1
            return r0
        L_0x00ca:
            int r11 = r11 + 1
            if (r11 == r1) goto L_0x00d4
            r9 = r44
            r0 = r25
            goto L_0x0042
        L_0x00d4:
            r27 = r10
            java.lang.String r11 = "j1900"
            java.lang.String r15 = "b1950"
            java.lang.String r9 = "j2000"
            r30 = 0
            if (r4 == 0) goto L_0x0168
            r10 = 0
            r1 = r13[r10]     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            int r10 = r1.length()     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r32 = r0
            r0 = 5
            if (r10 > r0) goto L_0x00f1
            java.lang.String r1 = r1.toLowerCase()     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            goto L_0x010e
        L_0x00f1:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r10.<init>()     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r8 = 0
            java.lang.String r23 = r1.substring(r8, r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            java.lang.String r8 = r23.toLowerCase()     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r10.append(r8)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            java.lang.String r1 = r1.substring(r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r10.append(r1)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            java.lang.String r0 = r10.toString()     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r1 = r0
        L_0x010e:
            boolean r0 = r1.startsWith(r9)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            if (r0 == 0) goto L_0x011c
            r7 = 4702519064147263488(0x4142b42c80000000, double:2451545.0)
            r4.f1251a = r7     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            goto L_0x0150
        L_0x011c:
            boolean r0 = r1.startsWith(r15)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            if (r0 == 0) goto L_0x012a
            r7 = 4702479845562771449(0x414290813633e7f9, double:2433282.42345905)
            r4.f1251a = r7     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            goto L_0x0150
        L_0x012a:
            boolean r0 = r1.startsWith(r11)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            if (r0 == 0) goto L_0x0138
            r7 = 4702440627307020288(0x41426cd600000000, double:2415020.0)
            r4.f1251a = r7     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            goto L_0x0150
        L_0x0138:
            r0 = 0
            char r7 = r1.charAt(r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r8 = 106(0x6a, float:1.49E-43)
            if (r7 == r8) goto L_0x0155
            char r7 = r1.charAt(r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r0 = 98
            if (r7 != r0) goto L_0x014a
            goto L_0x0155
        L_0x014a:
            double r7 = I0.s.a(r1)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r4.f1251a = r7     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
        L_0x0150:
            double r7 = r4.f1251a     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            double r7 = r2 - r7
            goto L_0x016e
        L_0x0155:
            if (r14 == 0) goto L_0x0163
            r0 = 0
            r14.setLength(r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r14.append(r12)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            java.lang.String r0 = " invalid epoch"
            r14.append(r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
        L_0x0163:
            r27.c()     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r0 = -1
            return r0
        L_0x0168:
            r32 = r0
            r1 = r26
            r7 = r30
        L_0x016e:
            r0 = 32
            if (r5 == 0) goto L_0x0236
            r10 = 1
            r1 = r13[r10]     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r10 = 0
        L_0x0176:
            char r4 = r1.charAt(r10)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            if (r4 == r0) goto L_0x0184
            char r4 = r1.charAt(r10)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r0 = 9
            if (r4 != r0) goto L_0x019b
        L_0x0184:
            r33 = r7
            r0 = 98
            r4 = 106(0x6a, float:1.49E-43)
            r7 = 4702519064147263488(0x4142b42c80000000, double:2451545.0)
            r24 = 4702440627307020288(0x41426cd600000000, double:2415020.0)
            r28 = 4702479845562771449(0x414290813633e7f9, double:2433282.42345905)
            goto L_0x022e
        L_0x019b:
            java.lang.String r0 = r1.substring(r10)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            int r1 = r0.length()     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r4 = 5
            if (r1 >= r4) goto L_0x01ae
            java.lang.String r0 = r0.toLowerCase()     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r1 = r0
            r33 = r7
            goto L_0x01cd
        L_0x01ae:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r1.<init>()     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r33 = r7
            r7 = 0
            java.lang.String r8 = r0.substring(r7, r4)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            java.lang.String r7 = r8.toLowerCase()     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r1.append(r7)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            java.lang.String r0 = r0.substring(r4)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r1.append(r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            java.lang.String r0 = r1.toString()     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r1 = r0
        L_0x01cd:
            boolean r0 = r1.startsWith(r9)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            if (r0 == 0) goto L_0x01db
            r7 = 4702519064147263488(0x4142b42c80000000, double:2451545.0)
            r5.f1251a = r7     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            goto L_0x023a
        L_0x01db:
            boolean r0 = r1.startsWith(r15)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            if (r0 == 0) goto L_0x01e9
            r7 = 4702479845562771449(0x414290813633e7f9, double:2433282.42345905)
            r5.f1251a = r7     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            goto L_0x023a
        L_0x01e9:
            boolean r0 = r1.startsWith(r11)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            if (r0 == 0) goto L_0x01f7
            r7 = 4702440627307020288(0x41426cd600000000, double:2415020.0)
            r5.f1251a = r7     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            goto L_0x023a
        L_0x01f7:
            java.lang.String r0 = "jdate"
            boolean r0 = r1.startsWith(r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            if (r0 == 0) goto L_0x0202
            r5.f1251a = r2     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            goto L_0x023a
        L_0x0202:
            r0 = 0
            char r4 = r1.charAt(r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r7 = 106(0x6a, float:1.49E-43)
            if (r4 == r7) goto L_0x021b
            char r4 = r1.charAt(r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r0 = 98
            if (r4 != r0) goto L_0x0214
            goto L_0x021b
        L_0x0214:
            double r7 = I0.s.a(r1)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r5.f1251a = r7     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            goto L_0x023a
        L_0x021b:
            if (r14 == 0) goto L_0x0229
            r0 = 0
            r14.setLength(r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r14.append(r12)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            java.lang.String r0 = " invalid equinox"
            r14.append(r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
        L_0x0229:
            r27.c()     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r0 = -1
            return r0
        L_0x022e:
            int r10 = r10 + 1
            r7 = r33
            r0 = 32
            goto L_0x0176
        L_0x0236:
            r33 = r7
            r10 = r24
        L_0x023a:
            if (r6 == 0) goto L_0x026e
            r0 = r13[r20]     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r7 = r33
            int r0 = a(r7, r0, r6)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            double r4 = r6.f1251a     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            double r4 = I0.s.g(r4)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r6.f1251a = r4     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r4 = -1
            if (r0 != r4) goto L_0x025e
            if (r14 == 0) goto L_0x0259
            r14.append(r12)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            java.lang.String r0 = " mean anomaly value invalid"
            r14.append(r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
        L_0x0259:
            r27.c()     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r0 = -1
            return r0
        L_0x025e:
            r4 = 1
            if (r0 != r4) goto L_0x0265
            r0 = r39
            r0.f1251a = r2     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
        L_0x0265:
            double r2 = r6.f1251a     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            double r2 = r2 * r21
            r6.f1251a = r2     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
        L_0x026b:
            r9 = r42
            goto L_0x0272
        L_0x026e:
            r7 = r33
            r4 = 1
            goto L_0x026b
        L_0x0272:
            if (r9 == 0) goto L_0x0284
            r0 = r13[r19]     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            int r0 = a(r7, r0, r9)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            double r2 = r9.f1251a     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            int r2 = (r2 > r30 ? 1 : (r2 == r30 ? 0 : -1))
            if (r2 <= 0) goto L_0x0287
            r2 = -1
            if (r0 != r2) goto L_0x0284
            goto L_0x0287
        L_0x0284:
            r0 = r43
            goto L_0x0296
        L_0x0287:
            if (r14 == 0) goto L_0x0291
            r14.append(r12)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            java.lang.String r0 = " semi-axis value invalid"
            r14.append(r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
        L_0x0291:
            r27.c()     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r0 = -1
            return r0
        L_0x0296:
            if (r0 == 0) goto L_0x02ae
            r2 = r13[r18]     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            int r2 = a(r7, r2, r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            double r5 = r0.f1251a     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r18 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r0 = (r5 > r18 ? 1 : (r5 == r18 ? 0 : -1))
            if (r0 >= 0) goto L_0x02b1
            int r0 = (r5 > r30 ? 1 : (r5 == r30 ? 0 : -1))
            if (r0 < 0) goto L_0x02b1
            r0 = -1
            if (r2 != r0) goto L_0x02ae
            goto L_0x02b1
        L_0x02ae:
            r0 = r44
            goto L_0x02c4
        L_0x02b1:
            if (r14 == 0) goto L_0x02bf
            r0 = 0
            r14.setLength(r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r14.append(r12)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            java.lang.String r0 = " eccentricity invalid (no parabolic or hyperbolic or bits allowed)"
            r14.append(r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
        L_0x02bf:
            r27.c()     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r0 = -1
            return r0
        L_0x02c4:
            if (r0 == 0) goto L_0x02ef
            r2 = 5
            r2 = r13[r2]     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            int r2 = a(r7, r2, r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            double r5 = r0.f1251a     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            double r5 = I0.s.g(r5)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r0.f1251a = r5     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r3 = -1
            if (r2 != r3) goto L_0x02eb
            if (r14 == 0) goto L_0x02e6
            r0 = 0
            r14.setLength(r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r14.append(r12)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            java.lang.String r0 = " perihelion argument value invalid"
            r14.append(r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
        L_0x02e6:
            r27.c()     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r0 = -1
            return r0
        L_0x02eb:
            double r5 = r5 * r21
            r0.f1251a = r5     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
        L_0x02ef:
            r0 = r45
            if (r0 == 0) goto L_0x031b
            r2 = r13[r17]     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            int r2 = a(r7, r2, r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            double r5 = r0.f1251a     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            double r5 = I0.s.g(r5)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r0.f1251a = r5     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r3 = -1
            if (r2 != r3) goto L_0x0317
            if (r14 == 0) goto L_0x0312
            r0 = 0
            r14.setLength(r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r14.append(r12)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            java.lang.String r0 = " node value invalid"
            r14.append(r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
        L_0x0312:
            r27.c()     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r0 = -1
            return r0
        L_0x0317:
            double r5 = r5 * r21
            r0.f1251a = r5     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
        L_0x031b:
            r0 = r46
            if (r0 == 0) goto L_0x0347
            r2 = r13[r16]     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            int r2 = a(r7, r2, r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            double r5 = r0.f1251a     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            double r5 = I0.s.g(r5)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r0.f1251a = r5     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r3 = -1
            if (r2 != r3) goto L_0x0343
            if (r14 == 0) goto L_0x033e
            r0 = 0
            r14.setLength(r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r14.append(r12)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            java.lang.String r0 = " inclination value invalid"
            r14.append(r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
        L_0x033e:
            r27.c()     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r0 = -1
            return r0
        L_0x0343:
            double r5 = r5 * r21
            r0.f1251a = r5     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
        L_0x0347:
            r7 = r47
            if (r7 == 0) goto L_0x0378
            r0 = 8
            r0 = r13[r0]     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r1 = 0
        L_0x0350:
            char r2 = r0.charAt(r1)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r3 = 32
            if (r2 == r3) goto L_0x0375
            char r2 = r0.charAt(r1)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r5 = 9
            if (r2 != r5) goto L_0x0361
            goto L_0x0375
        L_0x0361:
            java.lang.String r0 = r0.substring(r1)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            java.lang.String r0 = r0.trim()     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r2 = 0
            r7.setLength(r2)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r7.append(r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r8 = r48
            r10 = r1
            r1 = r0
            goto L_0x037a
        L_0x0375:
            int r1 = r1 + 1
            goto L_0x0350
        L_0x0378:
            r8 = r48
        L_0x037a:
            if (r8 == 0) goto L_0x03af
            r0 = r32
            r2 = 9
            if (r0 <= r2) goto L_0x03af
            int r0 = r1.length()     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            int r10 = r10 + r2
            int r0 = java.lang.Math.min(r0, r10)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r2 = 0
            r1.substring(r2, r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            int r0 = r1.length()     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            int r0 = java.lang.Math.min(r0, r10)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            java.lang.String r0 = r1.substring(r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r0.toLowerCase()     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r0 = 9
            r0 = r13[r0]     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            java.lang.String r1 = "geo"
            int r0 = r0.indexOf(r1)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            if (r0 < 0) goto L_0x03af
            int r0 = r8.f1284a     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r0 = r0 | r4
            r8.f1284a = r0     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
        L_0x03af:
            r0 = r12
            r12 = r4
            goto L_0x03c7
        L_0x03b2:
            r4 = r0
            r8 = r1
            r7 = r9
            r9 = r10
            r12 = r24
            r0 = r25
            r10 = r27
            r1 = r36
            goto L_0x0042
        L_0x03c0:
            r27 = r10
            r24 = r12
            r0 = r24
            r12 = 0
        L_0x03c7:
            if (r12 != 0) goto L_0x03e2
            if (r14 == 0) goto L_0x03dd
            r14.append(r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            java.lang.String r0 = " elements for planet "
            r14.append(r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r2 = r36
            r14.append(r2)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            java.lang.String r0 = " not found"
            r14.append(r0)     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
        L_0x03dd:
            r27.c()     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r0 = -1
            return r0
        L_0x03e2:
            r27.c()     // Catch:{ IOException | BufferUnderflowException -> 0x03e7 }
            r0 = 0
            return r0
        L_0x03e7:
            r27.c()     // Catch:{ IOException -> 0x03ea }
        L_0x03ea:
            r0 = -1
            return r0
        L_0x03ec:
            r12 = r45
            r2 = r1
            r0 = r4
            r1 = r8
            r10 = r9
            r4 = 1
        L_0x03f3:
            r9 = r7
            r7 = r47
            goto L_0x03fe
        L_0x03f7:
            r2 = r1
            r0 = r4
            r1 = r8
            r12 = r10
            r4 = 1
            r10 = r9
            goto L_0x03f3
        L_0x03fe:
            r3 = 15
            if (r2 < r3) goto L_0x0412
            if (r14 == 0) goto L_0x0410
            r3 = 0
            r14.setLength(r3)
            java.lang.String r0 = "error no elements for fictitious body no "
            r14.append(r0)
            r14.append(r2)
        L_0x0410:
            r0 = -1
            return r0
        L_0x0412:
            r3 = 0
            double[][] r8 = f1425l
            if (r0 == 0) goto L_0x041d
            r11 = r8[r2]
            r13 = r11[r3]
            r0.f1251a = r13
        L_0x041d:
            if (r5 == 0) goto L_0x0425
            r0 = r8[r2]
            r3 = r0[r4]
            r5.f1251a = r3
        L_0x0425:
            if (r6 == 0) goto L_0x042f
            r0 = r8[r2]
            r3 = r0[r20]
            double r3 = r3 * r21
            r6.f1251a = r3
        L_0x042f:
            if (r9 == 0) goto L_0x0437
            r0 = r8[r2]
            r3 = r0[r19]
            r9.f1251a = r3
        L_0x0437:
            if (r1 == 0) goto L_0x043f
            r0 = r8[r2]
            r3 = r0[r18]
            r1.f1251a = r3
        L_0x043f:
            if (r10 == 0) goto L_0x044a
            r0 = r8[r2]
            r1 = 5
            r3 = r0[r1]
            double r3 = r3 * r21
            r10.f1251a = r3
        L_0x044a:
            if (r12 == 0) goto L_0x0454
            r0 = r8[r2]
            r3 = r0[r17]
            double r3 = r3 * r21
            r12.f1251a = r3
        L_0x0454:
            r0 = r46
            if (r0 == 0) goto L_0x0460
            r1 = r8[r2]
            r3 = r1[r16]
            double r3 = r3 * r21
            r0.f1251a = r3
        L_0x0460:
            r0 = 0
            if (r7 == 0) goto L_0x046d
            r7.setLength(r0)
            java.lang.String[] r1 = f1424k
            r1 = r1[r2]
            r7.append(r1)
        L_0x046d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.p.c(int, double, I0.b, I0.b, I0.b, I0.b, I0.b, I0.b, I0.b, I0.b, java.lang.StringBuffer, I0.g, java.lang.StringBuffer):int");
    }

    public final int d(double d2, int i2, boolean z2, double[] dArr, double[] dArr2, StringBuffer stringBuffer) {
        double[] dArr3;
        boolean z3;
        int i3;
        int i4;
        StringBuffer stringBuffer2;
        double[] dArr4;
        double d3;
        i iVar;
        double d4;
        int i5;
        double[] dArr5;
        double[] dArr6;
        double d5 = d2;
        StringBuffer stringBuffer3 = stringBuffer;
        double[] dArr7 = new double[3];
        double[] dArr8 = new double[3];
        double[] dArr9 = new double[6];
        int[] iArr = f1421h;
        int i6 = iArr[i2];
        q qVar = this.f1428c;
        i[] iVarArr = qVar.f1438e;
        i iVar2 = iVarArr[i2];
        i iVar3 = iVarArr[0];
        c cVar = qVar.f1441i;
        double[] dArr10 = new double[6];
        double d6 = cVar.f1254c;
        int[] iArr2 = iArr;
        double d7 = cVar.f1255d;
        if (z2) {
            dArr9 = iVar2.f1290a;
            dArr3 = iVar3.f1290a;
        } else {
            dArr3 = dArr10;
        }
        double[] dArr11 = dArr9;
        if (z2 || i2 == 0 || dArr2 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (d5 < 625000.2d) {
            i3 = 0;
            i4 = -1;
            stringBuffer2 = stringBuffer;
        } else if (d5 > 2818000.8d) {
            stringBuffer2 = stringBuffer;
            i4 = -1;
            i3 = 0;
        } else {
            s sVar = this.f1426a;
            int i7 = i6;
            if (z3) {
                iVar = iVar2;
                if (d5 == iVar3.f1292c && iVar3.f1293d == 4) {
                    dArr6 = iVar3.f1290a;
                    d3 = d6;
                    dArr4 = dArr11;
                    d4 = d7;
                    i5 = 0;
                } else {
                    e(d5, iArr2[0], dArr3);
                    sVar.getClass();
                    s.A(dArr3, 0, dArr3, 0);
                    double d8 = -d6;
                    this.f1426a.getClass();
                    s.q(dArr3, 0, dArr3, 0, d8, d7);
                    b(d5, dArr3);
                    if (z2) {
                        iVar3.f1292c = d5;
                        iVar3.f1294e = -1;
                        iVar3.f1293d = 4;
                    }
                    double[] dArr12 = dArr3;
                    double d9 = d5 - 1.0E-4d;
                    e(d9, iArr2[0], dArr8);
                    s.A(dArr8, 0, dArr8, 0);
                    this.f1426a.getClass();
                    d3 = d6;
                    dArr4 = dArr11;
                    double d10 = d8;
                    d4 = d7;
                    i5 = 0;
                    s.q(dArr8, 0, dArr8, 0, d10, d7);
                    b(d9, dArr8);
                    for (int i8 = 0; i8 <= 2; i8++) {
                        dArr7[i8] = (dArr12[i8] - dArr8[i8]) / 1.0E-4d;
                    }
                    int i9 = 0;
                    for (int i10 = 2; i9 <= i10; i10 = 2) {
                        dArr12[i9 + 3] = dArr7[i9];
                        i9++;
                    }
                    dArr6 = dArr12;
                }
                if (dArr2 != null) {
                    for (int i11 = i5; i11 <= 5; i11++) {
                        dArr2[i11] = dArr6[i11];
                    }
                }
            } else {
                d3 = d6;
                dArr4 = dArr11;
                d4 = d7;
                iVar = iVar2;
                i5 = 0;
            }
            if (i2 != 0) {
                i iVar4 = iVar;
                if (d5 == iVar4.f1292c && iVar4.f1293d == 4) {
                    dArr5 = iVar4.f1290a;
                } else {
                    int i12 = i7;
                    double[] dArr13 = dArr4;
                    e(d5, i12, dArr13);
                    sVar.getClass();
                    s.A(dArr13, i5, dArr13, i5);
                    double d11 = -d3;
                    this.f1426a.getClass();
                    s.q(dArr13, 0, dArr13, 0, d11, d4);
                    if (z2) {
                        iVar4.f1292c = d5;
                        iVar4.f1294e = -1;
                        iVar4.f1293d = 4;
                    }
                    e(d5 - 1.0E-4d, i12, dArr8);
                    s.A(dArr8, i5, dArr8, i5);
                    this.f1426a.getClass();
                    s.q(dArr8, 0, dArr8, 0, d11, d4);
                    for (int i13 = i5; i13 <= 2; i13++) {
                        dArr7[i13] = (dArr13[i13] - dArr8[i13]) / 1.0E-4d;
                    }
                    for (int i14 = i5; i14 <= 2; i14++) {
                        dArr13[i14 + 3] = dArr7[i14];
                    }
                    dArr5 = dArr13;
                }
                if (dArr != null) {
                    for (int i15 = i5; i15 <= 5; i15++) {
                        dArr[i15] = dArr5[i15];
                    }
                }
            }
            return i5;
        }
        if (stringBuffer2 != null) {
            stringBuffer2.setLength(i3);
            String str = "jd " + d5 + " outside Moshier planet range 625000.5 .. 2818000.5 ";
            if (str.length() + stringBuffer.length() < 256) {
                stringBuffer2.append(str);
            }
        }
        return i4;
    }

    public final void e(double d2, int i2, double[] dArr) {
        double[][] dArr2;
        double[][] dArr3;
        n nVar;
        int i3;
        char c3;
        double d3;
        double[][] dArr4;
        n nVar2;
        int i4;
        j jVar = this.g[i2];
        double d4 = (d2 - 2451545.0d) / 3652500.0d;
        char c4 = 0;
        int i5 = 0;
        while (true) {
            dArr2 = this.f1431f;
            dArr3 = this.f1430e;
            nVar = this.f1429d;
            i3 = 2;
            c3 = 1;
            d3 = 4.84813681109536E-6d;
            if (i5 >= 9) {
                break;
            }
            short s2 = jVar.f1295a[i5];
            if (s2 > 0) {
                nVar.getClass();
                double f2 = (n.f(f1422i[i5] * d4) + f1423j[i5]) * 4.84813681109536E-6d;
                double sin = Math.sin(f2);
                double cos = Math.cos(f2);
                double[] dArr5 = dArr3[i5];
                dArr5[0] = sin;
                double[] dArr6 = dArr2[i5];
                dArr6[0] = cos;
                double d5 = 2.0d * sin * cos;
                double d6 = (cos * cos) - (sin * sin);
                dArr5[1] = d5;
                dArr6[1] = d6;
                while (i3 < s2) {
                    double d7 = (cos * d5) + (sin * d6);
                    d6 = (d6 * cos) - (d5 * sin);
                    dArr3[i5][i3] = d7;
                    dArr2[i5][i3] = d6;
                    i3++;
                    d5 = d7;
                }
            }
            i5++;
        }
        byte[] bArr = jVar.f1296b;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        double d8 = 0.0d;
        double d9 = 0.0d;
        double d10 = 0.0d;
        while (true) {
            int i10 = i6 + 1;
            byte b3 = bArr[i6];
            if (b3 < 0) {
                dArr[c4] = d8 * d3;
                dArr[c3] = d9 * d3;
                double d11 = jVar.f1300f;
                dArr[i3] = (d3 * d11 * d10) + d11;
                return;
            }
            double[] dArr7 = jVar.f1297c;
            double[] dArr8 = jVar.f1298d;
            double[] dArr9 = jVar.f1299e;
            if (b3 == 0) {
                i6 += 2;
                byte b4 = bArr[i10];
                double d12 = dArr7[i7];
                i7++;
                int i11 = 0;
                while (i11 < b4) {
                    d12 = (d12 * d4) + dArr7[i7];
                    i11++;
                    i7++;
                }
                nVar.getClass();
                d8 = n.f(d12) + d8;
                double d13 = dArr8[i8];
                i8++;
                int i12 = 0;
                while (i12 < b4) {
                    d13 = (d13 * d4) + dArr8[i8];
                    i12++;
                    i8++;
                }
                d9 += d13;
                double d14 = dArr9[i9];
                i9++;
                int i13 = 0;
                while (i13 < b4) {
                    d14 = (d14 * d4) + dArr9[i9];
                    i13++;
                    i9++;
                }
                d10 += d14;
            } else {
                int i14 = 0;
                double d15 = 0.0d;
                boolean z2 = false;
                double d16 = 0.0d;
                while (i14 < b3) {
                    int i15 = i10 + 1;
                    byte b5 = bArr[i10];
                    i10 += 2;
                    int i16 = bArr[i15] - 1;
                    if (b5 != 0) {
                        if (b5 < 0) {
                            i4 = -b5;
                        } else {
                            i4 = b5;
                        }
                        int i17 = i4 - 1;
                        dArr4 = dArr3;
                        nVar2 = nVar;
                        double d17 = dArr3[i16][i17];
                        if (b5 < 0) {
                            d17 = -d17;
                        }
                        double d18 = dArr2[i16][i17];
                        if (!z2) {
                            d16 = d17;
                            d15 = d18;
                            z2 = true;
                        } else {
                            d15 = (d18 * d15) - (d17 * d16);
                            d16 = (d18 * d16) + (d17 * d15);
                        }
                    } else {
                        dArr4 = dArr3;
                        nVar2 = nVar;
                    }
                    i14++;
                    c3 = 1;
                    nVar = nVar2;
                    dArr3 = dArr4;
                }
                double[][] dArr10 = dArr3;
                n nVar3 = nVar;
                char c5 = c3;
                i6 = i10 + 1;
                byte b6 = bArr[i10];
                int i18 = i7 + 1;
                double d19 = dArr7[i7];
                int i19 = i7 + 2;
                double d20 = dArr7[i18];
                for (int i20 = 0; i20 < b6; i20++) {
                    int i21 = i7 + 1;
                    d19 = (d19 * d4) + dArr7[i7];
                    i19 = i7 + 2;
                    d20 = (d20 * d4) + dArr7[i21];
                }
                d8 = com.google.common.math.a.d(d20, d16, d19 * d15, d8);
                double d21 = dArr8[i8];
                int i22 = i8 + 2;
                double d22 = dArr8[i8 + 1];
                for (int i23 = 0; i23 < b6; i23++) {
                    int i24 = i22 + 1;
                    d21 = (d21 * d4) + dArr8[i22];
                    i22 += 2;
                    d22 = (d22 * d4) + dArr8[i24];
                }
                d9 = com.google.common.math.a.d(d22, d16, d21 * d15, d9);
                double d23 = dArr9[i9];
                int i25 = i9 + 2;
                double d24 = dArr9[i9 + 1];
                for (int i26 = 0; i26 < b6; i26++) {
                    int i27 = i25 + 1;
                    d23 = (d23 * d4) + dArr9[i25];
                    i25 += 2;
                    d24 = (d24 * d4) + dArr9[i27];
                }
                d10 = com.google.common.math.a.d(d24, d16, d23 * d15, d10);
                i9 = i25;
                i8 = i22;
                c3 = c5;
                nVar = nVar3;
                dArr3 = dArr10;
            }
            c4 = 0;
            i3 = 2;
            d3 = 4.84813681109536E-6d;
        }
    }

    /* JADX WARNING: type inference failed for: r12v1, types: [I0.g, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x01e9  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0208  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0246  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0255  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0307  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0323  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0334  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0346  */
    /* JADX WARNING: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int f(double r51, double[] r53, int r54, double[] r55, double[] r56, java.lang.StringBuffer r57) {
        /*
            r50 = this;
            r15 = r50
            r14 = r53
            r16 = 7
            r13 = 5
            r17 = 4
            r18 = 3
            r19 = 2
            r20 = 1
            r12 = 6
            double[] r11 = new double[r12]
            I0.b r10 = new I0.b
            r10.<init>()
            I0.b r9 = new I0.b
            r9.<init>()
            I0.b r8 = new I0.b
            r8.<init>()
            I0.b r7 = new I0.b
            r7.<init>()
            I0.b r6 = new I0.b
            r6.<init>()
            I0.b r5 = new I0.b
            r5.<init>()
            I0.b r4 = new I0.b
            r4.<init>()
            I0.b r2 = new I0.b
            r2.<init>()
            I0.q r0 = r15.f1428c
            I0.i[] r0 = r0.f1438e
            r3 = 0
            r1 = r0[r3]
            r21 = 11
            r0 = r0[r21]
            I0.g r12 = new I0.g
            r12.<init>()
            r12.f1284a = r3
            r22 = 0
            r23 = r0
            r0 = r50
            r24 = r1
            r1 = r54
            r54 = r2
            r2 = r51
            r26 = r4
            r4 = r10
            r27 = r5
            r5 = r9
            r28 = r6
            r6 = r8
            r29 = r7
            r30 = r8
            r8 = r28
            r31 = r9
            r9 = r27
            r32 = r10
            r10 = r26
            r33 = r11
            r11 = r54
            r34 = r12
            r21 = 6
            r12 = r22
            r13 = r34
            r14 = r57
            int r0 = r0.c(r1, r2, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r1 = -1
            if (r0 != r1) goto L_0x0087
            return r1
        L_0x0087:
            r0 = r29
            double r1 = r0.f1251a
            r3 = 4580615388859374235(0x3f919d6d51a69a9b, double:0.017202098949975136)
            double r3 = r3 / r1
            double r1 = java.lang.Math.sqrt(r1)
            double r3 = r3 / r1
            r7 = r34
            int r1 = r7.f1284a
            r1 = r1 & 1
            if (r1 == 0) goto L_0x00a8
            r1 = 4689463582065021346(0x41145248341dd1a2, double:332946.050895)
            double r1 = java.lang.Math.sqrt(r1)
            double r3 = r3 / r1
        L_0x00a8:
            r40 = r3
            r1 = r26
            double r2 = r1.f1251a
            double r2 = java.lang.Math.cos(r2)
            double r4 = r1.f1251a
            double r4 = java.lang.Math.sin(r4)
            r1 = r54
            double r8 = r1.f1251a
            double r8 = java.lang.Math.cos(r8)
            double r10 = r1.f1251a
            double r10 = java.lang.Math.sin(r10)
            r1 = r27
            double r12 = r1.f1251a
            double r12 = java.lang.Math.cos(r12)
            r29 = r0
            double r0 = r1.f1251a
            double r0 = java.lang.Math.sin(r0)
            double r26 = r12 * r2
            double r36 = r0 * r8
            double r38 = r36 * r4
            double r26 = r26 - r38
            r34 = r7
            double r6 = -r0
            double r38 = r6 * r2
            double r42 = r12 * r8
            double r44 = r42 * r4
            double r38 = r38 - r44
            double r44 = r10 * r4
            double r46 = r12 * r4
            double r36 = r36 * r2
            double r36 = r36 + r46
            double r6 = r6 * r4
            double r42 = r42 * r2
            double r42 = r42 + r6
            double r4 = -r10
            double r4 = r4 * r2
            double r0 = r0 * r10
            double r12 = r12 * r10
            r2 = 9
            double[] r2 = new double[r2]
            r7 = 0
            r2[r7] = r26
            r2[r20] = r38
            r2[r19] = r44
            r2[r18] = r36
            r2[r17] = r42
            r10 = 5
            r2[r10] = r4
            r2[r21] = r0
            r2[r16] = r12
            r0 = 8
            r2[r0] = r8
            r0 = r30
            double r0 = r0.f1251a
            r3 = r32
            double r3 = r3.f1251a
            r36 = r51
            r38 = r3
            r42 = r0
            double r0 = A.a.e(r36, r38, r40, r42)
            I0.s r3 = r15.f1426a
            r3.getClass()
            double r0 = I0.s.x(r0)
            r4 = r28
            double r5 = r4.f1251a
            r8 = 4606957238818648883(0x3fef333333333333, double:0.975)
            int r8 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r8 <= 0) goto L_0x01d8
            r8 = 4633260481411531253(0x404ca5dc1a63c1f5, double:57.2957795130823)
            double r8 = r8 * r0
            r13 = 4639481672377565184(0x4062c00000000000, double:150.0)
            int r13 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
            r10 = 0
            if (r13 <= 0) goto L_0x015d
            r12 = 4641592734702895104(0x406a400000000000, double:210.0)
            int r12 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r12 >= 0) goto L_0x015d
            r12 = 4640537203540230144(0x4066800000000000, double:180.0)
            double r8 = r8 - r12
            goto L_0x015e
        L_0x015d:
            r12 = r10
        L_0x015e:
            r27 = 4644513037586268160(0x4074a00000000000, double:330.0)
            int r14 = (r8 > r27 ? 1 : (r8 == r27 ? 0 : -1))
            if (r14 <= 0) goto L_0x016e
            r27 = 4645040803167600640(0x4076800000000000, double:360.0)
            double r8 = r8 - r27
        L_0x016e:
            int r14 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r14 >= 0) goto L_0x0176
            double r8 = -r8
            r27 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            goto L_0x0178
        L_0x0176:
            r27 = 4607182418800017408(0x3ff0000000000000, double:1.0)
        L_0x0178:
            r35 = 4629137466983448576(0x403e000000000000, double:30.0)
            int r14 = (r8 > r35 ? 1 : (r8 == r35 ? 0 : -1))
            if (r14 >= 0) goto L_0x01d8
            r35 = 4580687790476533050(0x3f91df46a2529d3a, double:0.0174532925199433)
            double r8 = r8 * r35
            r25 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r35 = r25 - r5
            r37 = 4616189618054758400(0x4010000000000000, double:4.0)
            double r39 = r5 * r37
            r41 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            double r39 = r39 + r41
            double r35 = r35 / r39
            r39 = 4620693217682128896(0x4020000000000000, double:8.0)
            double r5 = r5 * r39
            double r5 = r5 + r25
            double r5 = r8 / r5
            double r39 = r5 * r5
            double r41 = r35 * r35
            double r41 = r41 + r39
            double r39 = java.lang.Math.sqrt(r41)
            double r5 = r39 + r5
            double r5 = java.lang.Math.pow(r5, r10)
            r10 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r35 = r35 / r10
            double r5 = r5 - r35
            r10 = 4590284912998123307(0x3fb3f7ced916872b, double:0.078)
            double r10 = r10 * r5
            double r10 = r10 * r5
            double r10 = r10 * r5
            double r10 = r10 * r5
            double r10 = r10 * r5
            r35 = r8
            double r7 = r4.f1251a
            r25 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r39 = r7 + r25
            double r10 = r10 / r39
            double r5 = r5 - r10
            r9 = 4613937818241073152(0x4008000000000000, double:3.0)
            double r9 = r9 * r5
            double r37 = r37 * r5
            double r37 = r37 * r5
            double r37 = r37 * r5
            double r9 = r9 - r37
            double r9 = r9 * r7
            double r9 = r9 + r35
            double r9 = r9 * r27
            double r9 = r9 + r12
            goto L_0x01d9
        L_0x01d8:
            r9 = r0
        L_0x01d9:
            double r5 = r4.f1251a
            r7 = 4600877379321698714(0x3fd999999999999a, double:0.4)
            int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            r11 = 4427486594234968593(0x3d719799812dea11, double:1.0E-12)
            if (r7 >= 0) goto L_0x0208
            r7 = 4607182418800017408(0x3ff0000000000000, double:1.0)
        L_0x01eb:
            int r7 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r7 <= 0) goto L_0x0205
            r35 = r9
            r37 = r5
            r39 = r0
            double r7 = com.google.common.math.a.c(r35, r37, r39)
            double r9 = r7 - r9
            double r9 = java.lang.Math.abs(r9)
            r48 = r7
            r7 = r9
            r9 = r48
            goto L_0x01eb
        L_0x0205:
            r7 = r34
            goto L_0x0240
        L_0x0208:
            r7 = 4607182418800017408(0x3ff0000000000000, double:1.0)
        L_0x020a:
            int r7 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r7 <= 0) goto L_0x0205
            double r7 = java.lang.Math.sin(r9)
            double r7 = r7 * r5
            double r7 = r7 + r0
            double r7 = r7 - r9
            double r13 = java.lang.Math.cos(r9)
            double r13 = r13 * r5
            r25 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r13 = r25 - r13
            double r7 = r7 / r13
            double r13 = java.lang.Math.abs(r7)
            r27 = 4576918229304087675(0x3f847ae147ae147b, double:0.01)
            int r22 = (r13 > r27 ? 1 : (r13 == r27 ? 0 : -1))
            if (r22 >= 0) goto L_0x022f
            double r9 = r9 + r7
            r7 = r13
            goto L_0x020a
        L_0x022f:
            double r7 = r7 + r9
            double r7 = I0.s.x(r7)
            double r9 = r7 - r9
            double r9 = java.lang.Math.abs(r9)
            r48 = r7
            r7 = r9
            r9 = r48
            goto L_0x020a
        L_0x0240:
            int r0 = r7.f1284a
            r0 = r0 & 1
            if (r0 == 0) goto L_0x0255
            r0 = r29
            double r5 = r0.f1251a
            double r5 = java.lang.Math.sqrt(r5)
            r11 = 4539420243938603126(0x3eff42a9362d7076, double:2.98122353216E-5)
        L_0x0253:
            double r11 = r11 / r5
            goto L_0x0263
        L_0x0255:
            r0 = r29
            double r5 = r0.f1251a
            double r5 = java.lang.Math.sqrt(r5)
            r11 = 4580615388859381402(0x3f919d6d51a6b69a, double:0.01720209895)
            goto L_0x0253
        L_0x0263:
            double r5 = java.lang.Math.cos(r9)
            double r8 = java.lang.Math.sin(r9)
            double r13 = r4.f1251a
            r25 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r27 = r25 - r13
            double r13 = r13 + r25
            double r13 = r13 * r27
            double r13 = java.lang.Math.sqrt(r13)
            r1 = r3
            double r3 = r4.f1251a
            double r27 = r3 * r5
            double r25 = r25 - r27
            r10 = r1
            double r0 = r0.f1251a
            double r3 = r5 - r3
            double r3 = r3 * r0
            r22 = 0
            r33[r22] = r3
            double r0 = r0 * r13
            double r0 = r0 * r8
            r33[r20] = r0
            r27 = r0
            double r0 = -r11
            double r0 = r0 * r8
            double r0 = r0 / r25
            r33[r18] = r0
            double r11 = r11 * r13
            double r11 = r11 * r5
            double r11 = r11 / r25
            r33[r17] = r11
            r5 = 0
            r8 = r2[r5]
            double r8 = r8 * r3
            r3 = r2[r20]
            double r3 = r3 * r27
            double r3 = r3 + r8
            r8 = r53
            r8[r5] = r3
            r3 = r2[r18]
            r13 = r33[r5]
            double r3 = r3 * r13
            r5 = r2[r17]
            double r25 = r5 * r27
            double r25 = r25 + r3
            r8[r20] = r25
            r3 = r2[r21]
            double r13 = r13 * r3
            r21 = r2[r16]
            r25 = r33[r20]
            double r25 = r25 * r21
            double r25 = r25 + r13
            r8[r19] = r25
            r9 = 0
            r13 = r2[r9]
            double r13 = r13 * r0
            r0 = r2[r20]
            double r0 = r0 * r11
            double r0 = r0 + r13
            r8[r18] = r0
            r0 = r2[r18]
            r13 = r33[r18]
            double r0 = r0 * r13
            double r5 = r5 * r11
            double r5 = r5 + r0
            r8[r17] = r5
            double r3 = r3 * r13
            r0 = r33[r17]
            double r21 = r21 * r0
            double r21 = r21 + r3
            r0 = 5
            r8[r0] = r21
            r9 = r31
            double r0 = r9.f1251a
            r3 = r10
            r2 = 0
            double r0 = r3.u(r0, r2)
            double r4 = -r0
            I0.s.o(r8, r4, r8)
            I0.s r0 = r15.f1426a
            r0.getClass()
            r1 = 3
            r3 = 3
            r0 = r53
            r2 = r53
            I0.s.p(r0, r1, r2, r3, r4)
            double r3 = r9.f1251a
            r0 = 4702519064147263488(0x4142b42c80000000, double:2451545.0)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 == 0) goto L_0x031d
            I0.s r0 = r15.f1426a
            r2 = 0
            r5 = 0
            r6 = 1
            r1 = r53
            r0.C(r1, r2, r3, r5, r6)
            double r3 = r9.f1251a
            I0.s r0 = r15.f1426a
            r2 = 3
            r5 = 0
            r6 = 1
            r1 = r53
            r0.C(r1, r2, r3, r5, r6)
        L_0x031d:
            int r0 = r7.f1284a
            r0 = r0 & 1
            if (r0 == 0) goto L_0x0334
            r0 = 5
            r3 = 0
        L_0x0325:
            if (r3 > r0) goto L_0x0331
            r1 = r8[r3]
            r4 = r55[r3]
            double r1 = r1 + r4
            r8[r3] = r1
            int r3 = r3 + 1
            goto L_0x0325
        L_0x0331:
            r0 = r23
            goto L_0x0342
        L_0x0334:
            r0 = 5
            r3 = 0
        L_0x0336:
            if (r3 > r0) goto L_0x0331
            r1 = r8[r3]
            r4 = r56[r3]
            double r1 = r1 + r4
            r8[r3] = r1
            int r3 = r3 + 1
            goto L_0x0336
        L_0x0342:
            double[] r1 = r0.f1290a
            if (r1 != r8) goto L_0x0350
            r1 = r51
            r0.f1292c = r1
            r1 = r24
            int r1 = r1.f1293d
            r0.f1293d = r1
        L_0x0350:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.p.f(double, double[], int, double[], double[], java.lang.StringBuffer):int");
    }
}
