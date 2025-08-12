package androidx.constraintlayout.widget;

import android.util.SparseArray;

public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final ConstraintLayout f2686a;

    /* renamed from: b  reason: collision with root package name */
    public int f2687b = -1;

    /* renamed from: c  reason: collision with root package name */
    public int f2688c = -1;

    /* renamed from: d  reason: collision with root package name */
    public final SparseArray f2689d = new SparseArray();

    /* renamed from: e  reason: collision with root package name */
    public final SparseArray f2690e = new SparseArray();

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public j(android.content.Context r11, androidx.constraintlayout.widget.ConstraintLayout r12, int r13) {
        /*
            r10 = this;
            r10.<init>()
            r0 = -1
            r10.f2687b = r0
            r10.f2688c = r0
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>()
            r10.f2689d = r1
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>()
            r10.f2690e = r1
            r10.f2686a = r12
            java.lang.String r12 = "Error parsing resource: "
            java.lang.String r1 = "ConstraintLayoutStates"
            android.content.res.Resources r2 = r11.getResources()
            android.content.res.XmlResourceParser r2 = r2.getXml(r13)
            int r3 = r2.getEventType()     // Catch:{ XmlPullParserException -> 0x004b, IOException -> 0x0049 }
            r4 = 0
        L_0x0029:
            r5 = 1
            if (r3 == r5) goto L_0x00b6
            r6 = 2
            if (r3 == r6) goto L_0x0031
            goto L_0x009b
        L_0x0031:
            java.lang.String r3 = r2.getName()     // Catch:{ XmlPullParserException -> 0x004b, IOException -> 0x0049 }
            int r7 = r3.hashCode()     // Catch:{ XmlPullParserException -> 0x004b, IOException -> 0x0049 }
            r8 = 4
            r9 = 3
            switch(r7) {
                case -1349929691: goto L_0x006b;
                case 80204913: goto L_0x0061;
                case 1382829617: goto L_0x0058;
                case 1657696882: goto L_0x004e;
                case 1901439077: goto L_0x003f;
                default: goto L_0x003e;
            }     // Catch:{ XmlPullParserException -> 0x004b, IOException -> 0x0049 }
        L_0x003e:
            goto L_0x0075
        L_0x003f:
            java.lang.String r5 = "Variant"
            boolean r3 = r3.equals(r5)     // Catch:{ XmlPullParserException -> 0x004b, IOException -> 0x0049 }
            if (r3 == 0) goto L_0x0075
            r5 = r9
            goto L_0x0076
        L_0x0049:
            r11 = move-exception
            goto L_0x00a0
        L_0x004b:
            r11 = move-exception
            goto L_0x00b0
        L_0x004e:
            java.lang.String r5 = "layoutDescription"
            boolean r3 = r3.equals(r5)     // Catch:{ XmlPullParserException -> 0x004b, IOException -> 0x0049 }
            if (r3 == 0) goto L_0x0075
            r5 = 0
            goto L_0x0076
        L_0x0058:
            java.lang.String r7 = "StateSet"
            boolean r3 = r3.equals(r7)     // Catch:{ XmlPullParserException -> 0x004b, IOException -> 0x0049 }
            if (r3 == 0) goto L_0x0075
            goto L_0x0076
        L_0x0061:
            java.lang.String r5 = "State"
            boolean r3 = r3.equals(r5)     // Catch:{ XmlPullParserException -> 0x004b, IOException -> 0x0049 }
            if (r3 == 0) goto L_0x0075
            r5 = r6
            goto L_0x0076
        L_0x006b:
            java.lang.String r5 = "ConstraintSet"
            boolean r3 = r3.equals(r5)     // Catch:{ XmlPullParserException -> 0x004b, IOException -> 0x0049 }
            if (r3 == 0) goto L_0x0075
            r5 = r8
            goto L_0x0076
        L_0x0075:
            r5 = r0
        L_0x0076:
            if (r5 == r6) goto L_0x008e
            if (r5 == r9) goto L_0x0081
            if (r5 == r8) goto L_0x007d
            goto L_0x009b
        L_0x007d:
            r10.a(r11, r2)     // Catch:{ XmlPullParserException -> 0x004b, IOException -> 0x0049 }
            goto L_0x009b
        L_0x0081:
            androidx.constraintlayout.widget.i r3 = new androidx.constraintlayout.widget.i     // Catch:{ XmlPullParserException -> 0x004b, IOException -> 0x0049 }
            r3.<init>(r11, r2)     // Catch:{ XmlPullParserException -> 0x004b, IOException -> 0x0049 }
            if (r4 == 0) goto L_0x009b
            java.util.ArrayList r5 = r4.f2677b     // Catch:{ XmlPullParserException -> 0x004b, IOException -> 0x0049 }
            r5.add(r3)     // Catch:{ XmlPullParserException -> 0x004b, IOException -> 0x0049 }
            goto L_0x009b
        L_0x008e:
            androidx.constraintlayout.widget.h r3 = new androidx.constraintlayout.widget.h     // Catch:{ XmlPullParserException -> 0x004b, IOException -> 0x0049 }
            r3.<init>(r11, r2)     // Catch:{ XmlPullParserException -> 0x004b, IOException -> 0x0049 }
            android.util.SparseArray r4 = r10.f2689d     // Catch:{ XmlPullParserException -> 0x004b, IOException -> 0x0049 }
            int r5 = r3.f2676a     // Catch:{ XmlPullParserException -> 0x004b, IOException -> 0x0049 }
            r4.put(r5, r3)     // Catch:{ XmlPullParserException -> 0x004b, IOException -> 0x0049 }
            r4 = r3
        L_0x009b:
            int r3 = r2.next()     // Catch:{ XmlPullParserException -> 0x004b, IOException -> 0x0049 }
            goto L_0x0029
        L_0x00a0:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r12)
        L_0x00a5:
            r0.append(r13)
            java.lang.String r12 = r0.toString()
            android.util.Log.e(r1, r12, r11)
            goto L_0x00b6
        L_0x00b0:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r12)
            goto L_0x00a5
        L_0x00b6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.j.<init>(android.content.Context, androidx.constraintlayout.widget.ConstraintLayout, int):void");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x022f, code lost:
        continue;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00b4, code lost:
        r7 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00b5, code lost:
        if (r7 == false) goto L_0x0238;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00b7, code lost:
        if (r7 == true) goto L_0x00bf;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00b9, code lost:
        if (r7 == true) goto L_0x00bf;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00bb, code lost:
        if (r7 == true) goto L_0x00bf;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00bf, code lost:
        r0.f2802c.put(java.lang.Integer.valueOf(r9.f2702a), r9);
        r9 = null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(android.content.Context r14, android.content.res.XmlResourceParser r15) {
        /*
            r13 = this;
            androidx.constraintlayout.widget.q r0 = new androidx.constraintlayout.widget.q
            r0.<init>()
            int r1 = r15.getAttributeCount()
            r2 = 0
            r3 = r2
        L_0x000b:
            if (r3 >= r1) goto L_0x0242
            java.lang.String r4 = r15.getAttributeName(r3)
            java.lang.String r5 = r15.getAttributeValue(r3)
            if (r4 == 0) goto L_0x023e
            if (r5 != 0) goto L_0x001b
            goto L_0x023e
        L_0x001b:
            java.lang.String r6 = "id"
            boolean r4 = r6.equals(r4)
            if (r4 == 0) goto L_0x023e
            java.lang.String r1 = "/"
            boolean r1 = r5.contains(r1)
            r3 = 1
            r4 = -1
            if (r1 == 0) goto L_0x0045
            r1 = 47
            int r1 = r5.indexOf(r1)
            int r1 = r1 + r3
            java.lang.String r1 = r5.substring(r1)
            android.content.res.Resources r7 = r14.getResources()
            java.lang.String r8 = r14.getPackageName()
            int r1 = r7.getIdentifier(r1, r6, r8)
            goto L_0x0046
        L_0x0045:
            r1 = r4
        L_0x0046:
            if (r1 != r4) goto L_0x005e
            int r6 = r5.length()
            if (r6 <= r3) goto L_0x0057
            java.lang.String r1 = r5.substring(r3)
            int r1 = java.lang.Integer.parseInt(r1)
            goto L_0x005e
        L_0x0057:
            java.lang.String r5 = "ConstraintLayoutStates"
            java.lang.String r6 = "error in parsing id"
            android.util.Log.e(r5, r6)
        L_0x005e:
            java.lang.String r5 = "Error parsing XML resource"
            java.lang.String r6 = "ConstraintSet"
            int r7 = r15.getEventType()     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            r8 = 0
            r9 = r8
        L_0x0068:
            if (r7 == r3) goto L_0x0238
            if (r7 == 0) goto L_0x022c
            r10 = 3
            r11 = 2
            if (r7 == r11) goto L_0x00cd
            if (r7 == r10) goto L_0x0074
            goto L_0x022f
        L_0x0074:
            java.lang.String r7 = r15.getName()     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            java.util.Locale r12 = java.util.Locale.ROOT     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            java.lang.String r7 = r7.toLowerCase(r12)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            int r12 = r7.hashCode()     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            switch(r12) {
                case -2075718416: goto L_0x00aa;
                case -190376483: goto L_0x00a0;
                case 426575017: goto L_0x0096;
                case 2146106725: goto L_0x0086;
                default: goto L_0x0085;
            }     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
        L_0x0085:
            goto L_0x00b4
        L_0x0086:
            java.lang.String r12 = "constraintset"
            boolean r7 = r7.equals(r12)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            if (r7 == 0) goto L_0x00b4
            r7 = r2
            goto L_0x00b5
        L_0x0090:
            r14 = move-exception
            goto L_0x0235
        L_0x0093:
            r14 = move-exception
            goto L_0x0235
        L_0x0096:
            java.lang.String r12 = "constraintoverride"
            boolean r7 = r7.equals(r12)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            if (r7 == 0) goto L_0x00b4
            r7 = r11
            goto L_0x00b5
        L_0x00a0:
            java.lang.String r12 = "constraint"
            boolean r7 = r7.equals(r12)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            if (r7 == 0) goto L_0x00b4
            r7 = r3
            goto L_0x00b5
        L_0x00aa:
            java.lang.String r12 = "guideline"
            boolean r7 = r7.equals(r12)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            if (r7 == 0) goto L_0x00b4
            r7 = r10
            goto L_0x00b5
        L_0x00b4:
            r7 = r4
        L_0x00b5:
            if (r7 == 0) goto L_0x0238
            if (r7 == r3) goto L_0x00bf
            if (r7 == r11) goto L_0x00bf
            if (r7 == r10) goto L_0x00bf
            goto L_0x022f
        L_0x00bf:
            java.util.HashMap r7 = r0.f2802c     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            int r10 = r9.f2702a     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            r7.put(r10, r9)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            r9 = r8
            goto L_0x022f
        L_0x00cd:
            java.lang.String r7 = r15.getName()     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            int r12 = r7.hashCode()     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            switch(r12) {
                case -2025855158: goto L_0x0136;
                case -1984451626: goto L_0x012c;
                case -1962203927: goto L_0x0122;
                case -1269513683: goto L_0x0118;
                case -1238332596: goto L_0x010e;
                case -71750448: goto L_0x0104;
                case 366511058: goto L_0x00f9;
                case 1331510167: goto L_0x00f0;
                case 1791837707: goto L_0x00e5;
                case 1803088381: goto L_0x00da;
                default: goto L_0x00d8;
            }     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
        L_0x00d8:
            goto L_0x0140
        L_0x00da:
            java.lang.String r10 = "Constraint"
            boolean r7 = r7.equals(r10)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            if (r7 == 0) goto L_0x0140
            r10 = r2
            goto L_0x0141
        L_0x00e5:
            java.lang.String r10 = "CustomAttribute"
            boolean r7 = r7.equals(r10)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            if (r7 == 0) goto L_0x0140
            r10 = 8
            goto L_0x0141
        L_0x00f0:
            java.lang.String r11 = "Barrier"
            boolean r7 = r7.equals(r11)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            if (r7 == 0) goto L_0x0140
            goto L_0x0141
        L_0x00f9:
            java.lang.String r10 = "CustomMethod"
            boolean r7 = r7.equals(r10)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            if (r7 == 0) goto L_0x0140
            r10 = 9
            goto L_0x0141
        L_0x0104:
            java.lang.String r10 = "Guideline"
            boolean r7 = r7.equals(r10)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            if (r7 == 0) goto L_0x0140
            r10 = r11
            goto L_0x0141
        L_0x010e:
            java.lang.String r10 = "Transform"
            boolean r7 = r7.equals(r10)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            if (r7 == 0) goto L_0x0140
            r10 = 5
            goto L_0x0141
        L_0x0118:
            java.lang.String r10 = "PropertySet"
            boolean r7 = r7.equals(r10)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            if (r7 == 0) goto L_0x0140
            r10 = 4
            goto L_0x0141
        L_0x0122:
            java.lang.String r10 = "ConstraintOverride"
            boolean r7 = r7.equals(r10)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            if (r7 == 0) goto L_0x0140
            r10 = r3
            goto L_0x0141
        L_0x012c:
            java.lang.String r10 = "Motion"
            boolean r7 = r7.equals(r10)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            if (r7 == 0) goto L_0x0140
            r10 = 7
            goto L_0x0141
        L_0x0136:
            java.lang.String r10 = "Layout"
            boolean r7 = r7.equals(r10)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            if (r7 == 0) goto L_0x0140
            r10 = 6
            goto L_0x0141
        L_0x0140:
            r10 = r4
        L_0x0141:
            java.lang.String r7 = "XML parser error must be within a Constraint "
            switch(r10) {
                case 0: goto L_0x0223;
                case 1: goto L_0x021a;
                case 2: goto L_0x020d;
                case 3: goto L_0x0200;
                case 4: goto L_0x01db;
                case 5: goto L_0x01b6;
                case 6: goto L_0x0190;
                case 7: goto L_0x016a;
                case 8: goto L_0x0148;
                case 9: goto L_0x0148;
                default: goto L_0x0146;
            }
        L_0x0146:
            goto L_0x022f
        L_0x0148:
            if (r9 == 0) goto L_0x0151
            java.util.HashMap r7 = r9.f2707f     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            androidx.constraintlayout.widget.b.a(r14, r15, r7)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            goto L_0x022f
        L_0x0151:
            java.lang.RuntimeException r14 = new java.lang.RuntimeException     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            r2.<init>()     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            r2.append(r7)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            int r15 = r15.getLineNumber()     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            r2.append(r15)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            java.lang.String r15 = r2.toString()     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            r14.<init>(r15)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            throw r14     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
        L_0x016a:
            if (r9 == 0) goto L_0x0177
            androidx.constraintlayout.widget.n r7 = r9.f2704c     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            android.util.AttributeSet r10 = android.util.Xml.asAttributeSet(r15)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            r7.a(r14, r10)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            goto L_0x022f
        L_0x0177:
            java.lang.RuntimeException r14 = new java.lang.RuntimeException     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            r2.<init>()     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            r2.append(r7)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            int r15 = r15.getLineNumber()     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            r2.append(r15)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            java.lang.String r15 = r2.toString()     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            r14.<init>(r15)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            throw r14     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
        L_0x0190:
            if (r9 == 0) goto L_0x019d
            androidx.constraintlayout.widget.m r7 = r9.f2705d     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            android.util.AttributeSet r10 = android.util.Xml.asAttributeSet(r15)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            r7.a(r14, r10)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            goto L_0x022f
        L_0x019d:
            java.lang.RuntimeException r14 = new java.lang.RuntimeException     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            r2.<init>()     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            r2.append(r7)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            int r15 = r15.getLineNumber()     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            r2.append(r15)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            java.lang.String r15 = r2.toString()     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            r14.<init>(r15)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            throw r14     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
        L_0x01b6:
            if (r9 == 0) goto L_0x01c2
            androidx.constraintlayout.widget.p r7 = r9.f2706e     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            android.util.AttributeSet r10 = android.util.Xml.asAttributeSet(r15)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            r7.a(r14, r10)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            goto L_0x022f
        L_0x01c2:
            java.lang.RuntimeException r14 = new java.lang.RuntimeException     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            r2.<init>()     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            r2.append(r7)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            int r15 = r15.getLineNumber()     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            r2.append(r15)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            java.lang.String r15 = r2.toString()     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            r14.<init>(r15)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            throw r14     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
        L_0x01db:
            if (r9 == 0) goto L_0x01e7
            androidx.constraintlayout.widget.o r7 = r9.f2703b     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            android.util.AttributeSet r10 = android.util.Xml.asAttributeSet(r15)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            r7.a(r14, r10)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            goto L_0x022f
        L_0x01e7:
            java.lang.RuntimeException r14 = new java.lang.RuntimeException     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            r2.<init>()     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            r2.append(r7)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            int r15 = r15.getLineNumber()     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            r2.append(r15)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            java.lang.String r15 = r2.toString()     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            r14.<init>(r15)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            throw r14     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
        L_0x0200:
            android.util.AttributeSet r7 = android.util.Xml.asAttributeSet(r15)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            androidx.constraintlayout.widget.l r9 = androidx.constraintlayout.widget.q.d(r14, r7, r2)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            androidx.constraintlayout.widget.m r7 = r9.f2705d     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            r7.f2747h0 = r3     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            goto L_0x022f
        L_0x020d:
            android.util.AttributeSet r7 = android.util.Xml.asAttributeSet(r15)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            androidx.constraintlayout.widget.l r9 = androidx.constraintlayout.widget.q.d(r14, r7, r2)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            androidx.constraintlayout.widget.m r7 = r9.f2705d     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            r7.f2733a = r3     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            goto L_0x022f
        L_0x021a:
            android.util.AttributeSet r7 = android.util.Xml.asAttributeSet(r15)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            androidx.constraintlayout.widget.l r9 = androidx.constraintlayout.widget.q.d(r14, r7, r3)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            goto L_0x022f
        L_0x0223:
            android.util.AttributeSet r7 = android.util.Xml.asAttributeSet(r15)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            androidx.constraintlayout.widget.l r9 = androidx.constraintlayout.widget.q.d(r14, r7, r2)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            goto L_0x022f
        L_0x022c:
            r15.getName()     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
        L_0x022f:
            int r7 = r15.next()     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x0090 }
            goto L_0x0068
        L_0x0235:
            android.util.Log.e(r6, r5, r14)
        L_0x0238:
            android.util.SparseArray r14 = r13.f2690e
            r14.put(r1, r0)
            goto L_0x0242
        L_0x023e:
            int r3 = r3 + 1
            goto L_0x000b
        L_0x0242:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.j.a(android.content.Context, android.content.res.XmlResourceParser):void");
    }
}
