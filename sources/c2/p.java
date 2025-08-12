package c2;

import com.google.common.primitives.UnsignedBytes;

public abstract class p {

    /* renamed from: a  reason: collision with root package name */
    public static final int f6357a;

    /* renamed from: b  reason: collision with root package name */
    public static final String[] f6358b;

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ Class f6359c;

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ Class f6360d;

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ Class f6361e;

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ Class f6362f;
    public static final /* synthetic */ Class g;

    /* renamed from: h  reason: collision with root package name */
    public static final /* synthetic */ Class f6363h;

    /* renamed from: i  reason: collision with root package name */
    public static final /* synthetic */ Class f6364i;

    /* renamed from: j  reason: collision with root package name */
    public static final /* synthetic */ Class f6365j;

    /* renamed from: k  reason: collision with root package name */
    public static final /* synthetic */ Class f6366k;

    /* JADX WARNING: Removed duplicated region for block: B:162:0x03cf  */
    static {
        /*
            java.lang.String r0 = "valueOf"
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.lang.Class r2 = java.lang.Boolean.TYPE
            java.lang.String r3 = "boolean"
            r1.put(r3, r2)
            java.lang.Class r4 = java.lang.Byte.TYPE
            java.lang.String r5 = "byte"
            r1.put(r5, r4)
            java.lang.Class r6 = java.lang.Character.TYPE
            java.lang.String r7 = "char"
            r1.put(r7, r6)
            java.lang.Class r8 = java.lang.Double.TYPE
            java.lang.String r9 = "double"
            r1.put(r9, r8)
            java.lang.Class r10 = java.lang.Float.TYPE
            java.lang.String r11 = "float"
            r1.put(r11, r10)
            java.lang.Class r12 = java.lang.Integer.TYPE
            java.lang.String r13 = "int"
            r1.put(r13, r12)
            java.lang.Class r14 = java.lang.Long.TYPE
            java.lang.String r15 = "long"
            r1.put(r15, r14)
            r16 = r0
            java.lang.Class r0 = java.lang.Short.TYPE
            r17 = r15
            java.lang.String r15 = "short"
            r1.put(r15, r0)
            r18 = r15
            java.lang.Class r15 = java.lang.Void.TYPE
            r19 = r13
            java.lang.String r13 = "void"
            r1.put(r13, r15)
            r20 = r13
            java.lang.String r13 = "java.lang.Boolean.TYPE"
            r1.put(r13, r2)
            java.lang.String r13 = "java.lang.Byte.TYPE"
            r1.put(r13, r4)
            java.lang.String r13 = "java.lang.Character.TYPE"
            r1.put(r13, r6)
            java.lang.String r13 = "java.lang.Double.TYPE"
            r1.put(r13, r8)
            java.lang.String r13 = "java.lang.Float.TYPE"
            r1.put(r13, r10)
            java.lang.String r13 = "java.lang.Integer.TYPE"
            r1.put(r13, r12)
            java.lang.String r13 = "java.lang.Long.TYPE"
            r1.put(r13, r14)
            java.lang.String r13 = "java.lang.Short.TYPE"
            r1.put(r13, r0)
            java.lang.String r13 = "java.lang.Void.TYPE"
            r1.put(r13, r15)
            java.lang.Class r13 = f6359c
            r21 = r0
            java.lang.String r0 = "java.lang.Boolean"
            if (r13 != 0) goto L_0x008b
            java.lang.Class r13 = a(r0)
            f6359c = r13
        L_0x008b:
            r1.put(r0, r13)
            java.lang.Class r13 = f6360d
            r22 = r14
            java.lang.String r14 = "java.lang.Byte"
            if (r13 != 0) goto L_0x009c
            java.lang.Class r13 = a(r14)
            f6360d = r13
        L_0x009c:
            r1.put(r14, r13)
            java.lang.Class r13 = f6361e
            r23 = r12
            java.lang.String r12 = "java.lang.Character"
            if (r13 != 0) goto L_0x00ad
            java.lang.Class r13 = a(r12)
            f6361e = r13
        L_0x00ad:
            r1.put(r12, r13)
            java.lang.Class r13 = f6362f
            r24 = r10
            java.lang.String r10 = "java.lang.Double"
            if (r13 != 0) goto L_0x00be
            java.lang.Class r13 = a(r10)
            f6362f = r13
        L_0x00be:
            r1.put(r10, r13)
            java.lang.Class r13 = g
            r25 = r11
            java.lang.String r11 = "java.lang.Float"
            if (r13 != 0) goto L_0x00cf
            java.lang.Class r13 = a(r11)
            g = r13
        L_0x00cf:
            r1.put(r11, r13)
            java.lang.Class r13 = f6363h
            r26 = r8
            java.lang.String r8 = "java.lang.Integer"
            if (r13 != 0) goto L_0x00e0
            java.lang.Class r13 = a(r8)
            f6363h = r13
        L_0x00e0:
            r1.put(r8, r13)
            java.lang.Class r13 = f6364i
            r27 = r9
            java.lang.String r9 = "java.lang.Long"
            if (r13 != 0) goto L_0x00f1
            java.lang.Class r13 = a(r9)
            f6364i = r13
        L_0x00f1:
            r1.put(r9, r13)
            java.lang.Class r13 = f6365j
            r28 = r6
            java.lang.String r6 = "java.lang.Short"
            if (r13 != 0) goto L_0x0102
            java.lang.Class r13 = a(r6)
            f6365j = r13
        L_0x0102:
            r1.put(r6, r13)
            java.lang.Class r13 = f6359c
            if (r13 != 0) goto L_0x010f
            java.lang.Class r13 = a(r0)
            f6359c = r13
        L_0x010f:
            r29 = r0
            java.lang.String r0 = "Boolean"
            r1.put(r0, r13)
            java.lang.Class r0 = f6360d
            if (r0 != 0) goto L_0x0120
            java.lang.Class r0 = a(r14)
            f6360d = r0
        L_0x0120:
            java.lang.String r13 = "Byte"
            r1.put(r13, r0)
            java.lang.Class r0 = f6361e
            if (r0 != 0) goto L_0x012f
            java.lang.Class r0 = a(r12)
            f6361e = r0
        L_0x012f:
            java.lang.String r13 = "Character"
            r1.put(r13, r0)
            java.lang.Class r0 = f6362f
            if (r0 != 0) goto L_0x013e
            java.lang.Class r0 = a(r10)
            f6362f = r0
        L_0x013e:
            java.lang.String r13 = "Double"
            r1.put(r13, r0)
            java.lang.Class r0 = g
            if (r0 != 0) goto L_0x014d
            java.lang.Class r0 = a(r11)
            g = r0
        L_0x014d:
            java.lang.String r13 = "Float"
            r1.put(r13, r0)
            java.lang.Class r0 = f6363h
            if (r0 != 0) goto L_0x015c
            java.lang.Class r0 = a(r8)
            f6363h = r0
        L_0x015c:
            java.lang.String r13 = "Integer"
            r1.put(r13, r0)
            java.lang.Class r0 = f6364i
            if (r0 != 0) goto L_0x016b
            java.lang.Class r0 = a(r9)
            f6364i = r0
        L_0x016b:
            java.lang.String r13 = "Long"
            r1.put(r13, r0)
            java.lang.Class r0 = f6365j
            if (r0 != 0) goto L_0x017a
            java.lang.Class r0 = a(r6)
            f6365j = r0
        L_0x017a:
            java.lang.String r13 = "Short"
            r1.put(r13, r0)
            r0 = 0
            r1.put(r0, r15)
            java.lang.Class r13 = f6366k
            r30 = r6
            java.lang.String r6 = "java.lang.String"
            if (r13 != 0) goto L_0x0191
            java.lang.Class r13 = a(r6)
            f6366k = r13
        L_0x0191:
            java.lang.String r0 = "string"
            r1.put(r0, r13)
            java.lang.Class r0 = f6366k
            if (r0 != 0) goto L_0x01a0
            java.lang.Class r0 = a(r6)
            f6366k = r0
        L_0x01a0:
            java.lang.String r13 = "String"
            r1.put(r13, r0)
            java.lang.Class r0 = f6366k
            if (r0 != 0) goto L_0x01af
            java.lang.Class r0 = a(r6)
            f6366k = r0
        L_0x01af:
            r1.put(r6, r0)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r0.put(r2, r3)
            r0.put(r4, r5)
            r1 = r28
            r0.put(r1, r7)
            r1 = r26
            r3 = r27
            r0.put(r1, r3)
            r3 = r24
            r5 = r25
            r0.put(r3, r5)
            r7 = r19
            r5 = r23
            r0.put(r5, r7)
            r13 = r17
            r7 = r22
            r0.put(r7, r13)
            r7 = r18
            r13 = r21
            r0.put(r13, r7)
            r7 = r20
            r0.put(r15, r7)
            java.lang.Class r15 = f6359c
            if (r15 != 0) goto L_0x01f4
            java.lang.Class r15 = a(r29)
            f6359c = r15
        L_0x01f4:
            r21 = r13
            r13 = r29
            r0.put(r15, r13)
            java.lang.Class r15 = f6360d
            if (r15 != 0) goto L_0x0205
            java.lang.Class r15 = a(r14)
            f6360d = r15
        L_0x0205:
            r0.put(r15, r14)
            java.lang.Class r15 = f6361e
            if (r15 != 0) goto L_0x0212
            java.lang.Class r15 = a(r12)
            f6361e = r15
        L_0x0212:
            r0.put(r15, r12)
            java.lang.Class r12 = f6362f
            if (r12 != 0) goto L_0x021f
            java.lang.Class r12 = a(r10)
            f6362f = r12
        L_0x021f:
            r0.put(r12, r10)
            java.lang.Class r12 = g
            if (r12 != 0) goto L_0x022c
            java.lang.Class r12 = a(r11)
            g = r12
        L_0x022c:
            r0.put(r12, r11)
            java.lang.Class r12 = f6363h
            if (r12 != 0) goto L_0x0239
            java.lang.Class r12 = a(r8)
            f6363h = r12
        L_0x0239:
            r0.put(r12, r8)
            java.lang.Class r12 = f6364i
            if (r12 != 0) goto L_0x0246
            java.lang.Class r12 = a(r9)
            f6364i = r12
        L_0x0246:
            r0.put(r12, r9)
            java.lang.Class r12 = f6365j
            if (r12 != 0) goto L_0x0253
            java.lang.Class r12 = a(r30)
            f6365j = r12
        L_0x0253:
            r15 = r30
            r0.put(r12, r15)
            r12 = 0
            r0.put(r12, r7)
            java.lang.Class r7 = f6366k
            if (r7 != 0) goto L_0x0266
            java.lang.Class r7 = a(r6)
            f6366k = r7
        L_0x0266:
            r0.put(r7, r6)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.Class r7 = f6366k     // Catch:{ Exception -> 0x0279 }
            if (r7 != 0) goto L_0x027e
            java.lang.Class r7 = a(r6)     // Catch:{ Exception -> 0x0279 }
            f6366k = r7     // Catch:{ Exception -> 0x0279 }
            goto L_0x027e
        L_0x0279:
            r0 = move-exception
            r16 = r6
            goto L_0x03c8
        L_0x027e:
            r12 = 1
            java.lang.Class[] r12 = new java.lang.Class[r12]     // Catch:{ Exception -> 0x0279 }
            r17 = 0
            r12[r17] = r7     // Catch:{ Exception -> 0x0279 }
            java.lang.Class r7 = f6359c     // Catch:{ Exception -> 0x0279 }
            if (r7 != 0) goto L_0x028f
            java.lang.Class r7 = a(r13)     // Catch:{ Exception -> 0x0279 }
            f6359c = r7     // Catch:{ Exception -> 0x0279 }
        L_0x028f:
            r31 = r16
            r16 = r6
            r6 = r31
            java.lang.reflect.Method r7 = r7.getMethod(r6, r12)     // Catch:{ Exception -> 0x02a7 }
            r0.put(r2, r7)     // Catch:{ Exception -> 0x02a7 }
            java.lang.Class r2 = f6360d     // Catch:{ Exception -> 0x02a7 }
            if (r2 != 0) goto L_0x02aa
            java.lang.Class r2 = a(r14)     // Catch:{ Exception -> 0x02a7 }
            f6360d = r2     // Catch:{ Exception -> 0x02a7 }
            goto L_0x02aa
        L_0x02a7:
            r0 = move-exception
            goto L_0x03c8
        L_0x02aa:
            java.lang.reflect.Method r2 = r2.getMethod(r6, r12)     // Catch:{ Exception -> 0x02a7 }
            r0.put(r4, r2)     // Catch:{ Exception -> 0x02a7 }
            java.lang.Class r2 = f6362f     // Catch:{ Exception -> 0x02a7 }
            if (r2 != 0) goto L_0x02bb
            java.lang.Class r2 = a(r10)     // Catch:{ Exception -> 0x02a7 }
            f6362f = r2     // Catch:{ Exception -> 0x02a7 }
        L_0x02bb:
            java.lang.reflect.Method r2 = r2.getMethod(r6, r12)     // Catch:{ Exception -> 0x02a7 }
            r0.put(r1, r2)     // Catch:{ Exception -> 0x02a7 }
            java.lang.Class r1 = g     // Catch:{ Exception -> 0x02a7 }
            if (r1 != 0) goto L_0x02cc
            java.lang.Class r1 = a(r11)     // Catch:{ Exception -> 0x02a7 }
            g = r1     // Catch:{ Exception -> 0x02a7 }
        L_0x02cc:
            java.lang.reflect.Method r1 = r1.getMethod(r6, r12)     // Catch:{ Exception -> 0x02a7 }
            r0.put(r3, r1)     // Catch:{ Exception -> 0x02a7 }
            java.lang.Class r1 = f6363h     // Catch:{ Exception -> 0x02a7 }
            if (r1 != 0) goto L_0x02dd
            java.lang.Class r1 = a(r8)     // Catch:{ Exception -> 0x02a7 }
            f6363h = r1     // Catch:{ Exception -> 0x02a7 }
        L_0x02dd:
            java.lang.reflect.Method r1 = r1.getMethod(r6, r12)     // Catch:{ Exception -> 0x02a7 }
            r0.put(r5, r1)     // Catch:{ Exception -> 0x02a7 }
            java.lang.Class r1 = f6364i     // Catch:{ Exception -> 0x02a7 }
            if (r1 != 0) goto L_0x02ee
            java.lang.Class r1 = a(r9)     // Catch:{ Exception -> 0x02a7 }
            f6364i = r1     // Catch:{ Exception -> 0x02a7 }
        L_0x02ee:
            java.lang.reflect.Method r1 = r1.getMethod(r6, r12)     // Catch:{ Exception -> 0x02a7 }
            r2 = r22
            r0.put(r2, r1)     // Catch:{ Exception -> 0x02a7 }
            java.lang.Class r1 = f6365j     // Catch:{ Exception -> 0x02a7 }
            if (r1 != 0) goto L_0x0301
            java.lang.Class r1 = a(r15)     // Catch:{ Exception -> 0x02a7 }
            f6365j = r1     // Catch:{ Exception -> 0x02a7 }
        L_0x0301:
            java.lang.reflect.Method r1 = r1.getMethod(r6, r12)     // Catch:{ Exception -> 0x02a7 }
            r2 = r21
            r0.put(r2, r1)     // Catch:{ Exception -> 0x02a7 }
            java.lang.Class r1 = f6359c     // Catch:{ Exception -> 0x02a7 }
            if (r1 != 0) goto L_0x0314
            java.lang.Class r1 = a(r13)     // Catch:{ Exception -> 0x02a7 }
            f6359c = r1     // Catch:{ Exception -> 0x02a7 }
        L_0x0314:
            java.lang.Class r2 = f6359c     // Catch:{ Exception -> 0x02a7 }
            if (r2 != 0) goto L_0x031e
            java.lang.Class r2 = a(r13)     // Catch:{ Exception -> 0x02a7 }
            f6359c = r2     // Catch:{ Exception -> 0x02a7 }
        L_0x031e:
            java.lang.reflect.Method r2 = r2.getMethod(r6, r12)     // Catch:{ Exception -> 0x02a7 }
            r0.put(r1, r2)     // Catch:{ Exception -> 0x02a7 }
            java.lang.Class r1 = f6360d     // Catch:{ Exception -> 0x02a7 }
            if (r1 != 0) goto L_0x032f
            java.lang.Class r1 = a(r14)     // Catch:{ Exception -> 0x02a7 }
            f6360d = r1     // Catch:{ Exception -> 0x02a7 }
        L_0x032f:
            java.lang.Class r2 = f6360d     // Catch:{ Exception -> 0x02a7 }
            if (r2 != 0) goto L_0x0339
            java.lang.Class r2 = a(r14)     // Catch:{ Exception -> 0x02a7 }
            f6360d = r2     // Catch:{ Exception -> 0x02a7 }
        L_0x0339:
            java.lang.reflect.Method r2 = r2.getMethod(r6, r12)     // Catch:{ Exception -> 0x02a7 }
            r0.put(r1, r2)     // Catch:{ Exception -> 0x02a7 }
            java.lang.Class r1 = f6362f     // Catch:{ Exception -> 0x02a7 }
            if (r1 != 0) goto L_0x034a
            java.lang.Class r1 = a(r10)     // Catch:{ Exception -> 0x02a7 }
            f6362f = r1     // Catch:{ Exception -> 0x02a7 }
        L_0x034a:
            java.lang.Class r2 = f6362f     // Catch:{ Exception -> 0x02a7 }
            if (r2 != 0) goto L_0x0354
            java.lang.Class r2 = a(r10)     // Catch:{ Exception -> 0x02a7 }
            f6362f = r2     // Catch:{ Exception -> 0x02a7 }
        L_0x0354:
            java.lang.reflect.Method r2 = r2.getMethod(r6, r12)     // Catch:{ Exception -> 0x02a7 }
            r0.put(r1, r2)     // Catch:{ Exception -> 0x02a7 }
            java.lang.Class r1 = g     // Catch:{ Exception -> 0x02a7 }
            if (r1 != 0) goto L_0x0365
            java.lang.Class r1 = a(r11)     // Catch:{ Exception -> 0x02a7 }
            g = r1     // Catch:{ Exception -> 0x02a7 }
        L_0x0365:
            java.lang.Class r2 = g     // Catch:{ Exception -> 0x02a7 }
            if (r2 != 0) goto L_0x036f
            java.lang.Class r2 = a(r11)     // Catch:{ Exception -> 0x02a7 }
            g = r2     // Catch:{ Exception -> 0x02a7 }
        L_0x036f:
            java.lang.reflect.Method r2 = r2.getMethod(r6, r12)     // Catch:{ Exception -> 0x02a7 }
            r0.put(r1, r2)     // Catch:{ Exception -> 0x02a7 }
            java.lang.Class r1 = f6363h     // Catch:{ Exception -> 0x02a7 }
            if (r1 != 0) goto L_0x0380
            java.lang.Class r1 = a(r8)     // Catch:{ Exception -> 0x02a7 }
            f6363h = r1     // Catch:{ Exception -> 0x02a7 }
        L_0x0380:
            java.lang.Class r2 = f6363h     // Catch:{ Exception -> 0x02a7 }
            if (r2 != 0) goto L_0x038a
            java.lang.Class r2 = a(r8)     // Catch:{ Exception -> 0x02a7 }
            f6363h = r2     // Catch:{ Exception -> 0x02a7 }
        L_0x038a:
            java.lang.reflect.Method r2 = r2.getMethod(r6, r12)     // Catch:{ Exception -> 0x02a7 }
            r0.put(r1, r2)     // Catch:{ Exception -> 0x02a7 }
            java.lang.Class r1 = f6364i     // Catch:{ Exception -> 0x02a7 }
            if (r1 != 0) goto L_0x039b
            java.lang.Class r1 = a(r9)     // Catch:{ Exception -> 0x02a7 }
            f6364i = r1     // Catch:{ Exception -> 0x02a7 }
        L_0x039b:
            java.lang.Class r2 = f6364i     // Catch:{ Exception -> 0x02a7 }
            if (r2 != 0) goto L_0x03a5
            java.lang.Class r2 = a(r9)     // Catch:{ Exception -> 0x02a7 }
            f6364i = r2     // Catch:{ Exception -> 0x02a7 }
        L_0x03a5:
            java.lang.reflect.Method r2 = r2.getMethod(r6, r12)     // Catch:{ Exception -> 0x02a7 }
            r0.put(r1, r2)     // Catch:{ Exception -> 0x02a7 }
            java.lang.Class r1 = f6365j     // Catch:{ Exception -> 0x02a7 }
            if (r1 != 0) goto L_0x03b6
            java.lang.Class r1 = a(r15)     // Catch:{ Exception -> 0x02a7 }
            f6365j = r1     // Catch:{ Exception -> 0x02a7 }
        L_0x03b6:
            java.lang.Class r2 = f6365j     // Catch:{ Exception -> 0x02a7 }
            if (r2 != 0) goto L_0x03c0
            java.lang.Class r2 = a(r15)     // Catch:{ Exception -> 0x02a7 }
            f6365j = r2     // Catch:{ Exception -> 0x02a7 }
        L_0x03c0:
            java.lang.reflect.Method r2 = r2.getMethod(r6, r12)     // Catch:{ Exception -> 0x02a7 }
            r0.put(r1, r2)     // Catch:{ Exception -> 0x02a7 }
            goto L_0x03cb
        L_0x03c8:
            r0.printStackTrace()
        L_0x03cb:
            java.lang.Class r0 = f6366k
            if (r0 != 0) goto L_0x03d5
            java.lang.Class r0 = a(r16)
            f6366k = r0
        L_0x03d5:
            java.lang.String r0 = "org.mortbay.util.TypeUtil.IntegerCacheSize"
            r1 = 600(0x258, float:8.41E-43)
            java.lang.Integer r0 = java.lang.Integer.getInteger(r0, r1)
            int r0 = r0.intValue()
            f6357a = r0
            java.lang.Integer[] r1 = new java.lang.Integer[r0]
            java.lang.String[] r0 = new java.lang.String[r0]
            f6358b = r0
            java.lang.Integer r0 = new java.lang.Integer
            r1 = -1
            r0.<init>(r1)
            java.lang.String r0 = "org.mortbay.util.TypeUtil.LongCacheSize"
            r1 = 64
            java.lang.Integer r0 = java.lang.Integer.getInteger(r0, r1)
            int r0 = r0.intValue()
            java.lang.Long[] r0 = new java.lang.Long[r0]
            java.lang.Long r0 = new java.lang.Long
            r1 = -1
            r0.<init>(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c2.p.<clinit>():void");
    }

    public static /* synthetic */ Class a(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw new NoClassDefFoundError().initCause(e2);
        }
    }

    public static byte b(byte b3) {
        int i2;
        if (b3 >= 48 && b3 <= 57) {
            i2 = b3 - 48;
        } else if (b3 >= 97 && b3 <= 102) {
            i2 = b3 - 87;
        } else if (b3 < 65 || b3 > 70) {
            return 0;
        } else {
            i2 = b3 - 55;
        }
        return (byte) i2;
    }

    public static int c(int i2, int i3, byte[] bArr, int i4) {
        if (i3 < 0) {
            i3 = bArr.length - i2;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < i3; i6++) {
            char c3 = (char) (bArr[i2 + i6] & UnsignedBytes.MAX_VALUE);
            int i7 = c3 - '0';
            if ((i7 < 0 || i7 >= i4 || i7 >= 10) && (c3 - '7' < 10 || i7 >= i4)) {
                i7 = c3 - 'W';
            }
            if (i7 < 0 || i7 >= i4) {
                throw new NumberFormatException(new String(bArr, i2, i3));
            }
            i5 = (i5 * i4) + i7;
        }
        return i5;
    }

    public static int d(int i2, String str) {
        int i3 = 0;
        for (int i4 = 0; i4 < 2; i4++) {
            char charAt = str.charAt(i2 + i4);
            int i5 = charAt - '0';
            if ((i5 < 0 || i5 >= 16 || i5 >= 10) && (charAt - '7' < 10 || i5 >= 16)) {
                i5 = charAt - 'W';
            }
            if (i5 < 0 || i5 >= 16) {
                throw new NumberFormatException(str.substring(i2, i2 + 2));
            }
            i3 = (i3 * 16) + i5;
        }
        return i3;
    }
}
