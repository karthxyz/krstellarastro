package B;

import C0.m;
import H0.C0018g;
import android.content.Context;
import android.content.res.ColorStateList;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Shader;
import android.util.Log;
import f.O;
import g0.e;
import java.io.File;
import l0.c;
import l1.k;

public final class d {

    /* renamed from: a  reason: collision with root package name */
    public int f42a;

    /* renamed from: b  reason: collision with root package name */
    public Object f43b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f44c;

    public d(Context context) {
        this.f44c = new m(context);
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [java.lang.Object, C0.c] */
    /* JADX WARNING: type inference failed for: r3v4, types: [android.graphics.Shader] */
    /* JADX WARNING: type inference failed for: r0v16, types: [java.lang.Object, C0.c] */
    /* JADX WARNING: type inference failed for: r18v3, types: [android.graphics.RadialGradient] */
    /* JADX WARNING: type inference failed for: r3v10 */
    /* JADX WARNING: type inference failed for: r13v6, types: [android.graphics.LinearGradient] */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x01be, code lost:
        throw new org.xmlpull.v1.XmlPullParserException(r7.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
     */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x0266  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x022e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static B.d b(android.content.res.Resources r29, int r30, android.content.res.Resources.Theme r31) {
        /*
            r0 = r29
            r1 = r31
            r2 = 0
            r3 = 3
            r4 = 1
            r5 = 2
            r6 = 0
            android.content.res.XmlResourceParser r7 = r29.getXml(r30)
            android.util.AttributeSet r8 = android.util.Xml.asAttributeSet(r7)
        L_0x0011:
            int r9 = r7.next()
            if (r9 == r5) goto L_0x001a
            if (r9 == r4) goto L_0x001a
            goto L_0x0011
        L_0x001a:
            if (r9 != r5) goto L_0x02c7
            java.lang.String r9 = r7.getName()
            r9.getClass()
            java.lang.String r10 = "gradient"
            boolean r11 = r9.equals(r10)
            r12 = 0
            if (r11 != 0) goto L_0x0060
            java.lang.String r2 = "selector"
            boolean r2 = r9.equals(r2)
            if (r2 == 0) goto L_0x0042
            android.content.res.ColorStateList r0 = B.c.b(r0, r7, r8, r1)
            B.d r1 = new B.d
            int r2 = r0.getDefaultColor()
            r1.<init>(r12, r0, r2)
            return r1
        L_0x0042:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r7.getPositionDescription()
            r1.append(r2)
            java.lang.String r2 = ": unsupported complex color tag "
            r1.append(r2)
            r1.append(r9)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0060:
            java.lang.String r9 = r7.getName()
            boolean r10 = r9.equals(r10)
            if (r10 == 0) goto L_0x02a9
            int[] r9 = y.C0473a.f5913d
            android.content.res.TypedArray r9 = B.b.f(r0, r1, r8, r9)
            java.lang.String r10 = "startX"
            boolean r10 = B.b.c(r7, r10)
            if (r10 != 0) goto L_0x007a
            r14 = r6
            goto L_0x0081
        L_0x007a:
            r10 = 8
            float r10 = r9.getFloat(r10, r6)
            r14 = r10
        L_0x0081:
            java.lang.String r10 = "startY"
            boolean r10 = B.b.c(r7, r10)
            if (r10 != 0) goto L_0x008b
            r15 = r6
            goto L_0x0092
        L_0x008b:
            r10 = 9
            float r10 = r9.getFloat(r10, r6)
            r15 = r10
        L_0x0092:
            java.lang.String r10 = "endX"
            boolean r10 = B.b.c(r7, r10)
            if (r10 != 0) goto L_0x009d
            r16 = r6
            goto L_0x00a5
        L_0x009d:
            r10 = 10
            float r10 = r9.getFloat(r10, r6)
            r16 = r10
        L_0x00a5:
            java.lang.String r10 = "endY"
            boolean r10 = B.b.c(r7, r10)
            if (r10 != 0) goto L_0x00b0
            r17 = r6
            goto L_0x00b8
        L_0x00b0:
            r10 = 11
            float r10 = r9.getFloat(r10, r6)
            r17 = r10
        L_0x00b8:
            java.lang.String r10 = "centerX"
            boolean r10 = B.b.c(r7, r10)
            if (r10 != 0) goto L_0x00c2
            r10 = r6
            goto L_0x00c6
        L_0x00c2:
            float r10 = r9.getFloat(r3, r6)
        L_0x00c6:
            java.lang.String r11 = "centerY"
            boolean r11 = B.b.c(r7, r11)
            if (r11 != 0) goto L_0x00d0
            r11 = r6
            goto L_0x00d5
        L_0x00d0:
            r11 = 4
            float r11 = r9.getFloat(r11, r6)
        L_0x00d5:
            java.lang.String r13 = "type"
            boolean r13 = B.b.c(r7, r13)
            if (r13 != 0) goto L_0x00df
            r13 = r2
            goto L_0x00e3
        L_0x00df:
            int r13 = r9.getInt(r5, r2)
        L_0x00e3:
            java.lang.String r12 = "startColor"
            boolean r12 = B.b.c(r7, r12)
            if (r12 != 0) goto L_0x00ed
            r12 = r2
            goto L_0x00f1
        L_0x00ed:
            int r12 = r9.getColor(r2, r2)
        L_0x00f1:
            java.lang.String r5 = "centerColor"
            boolean r19 = B.b.c(r7, r5)
            boolean r5 = B.b.c(r7, r5)
            if (r5 != 0) goto L_0x00ff
            r5 = r2
            goto L_0x0104
        L_0x00ff:
            r5 = 7
            int r5 = r9.getColor(r5, r2)
        L_0x0104:
            java.lang.String r3 = "endColor"
            boolean r3 = B.b.c(r7, r3)
            if (r3 != 0) goto L_0x010e
            r3 = r2
            goto L_0x0112
        L_0x010e:
            int r3 = r9.getColor(r4, r2)
        L_0x0112:
            java.lang.String r4 = "tileMode"
            boolean r4 = B.b.c(r7, r4)
            if (r4 != 0) goto L_0x011c
            r4 = r2
            goto L_0x0121
        L_0x011c:
            r4 = 6
            int r4 = r9.getInt(r4, r2)
        L_0x0121:
            java.lang.String r2 = "gradientRadius"
            boolean r2 = B.b.c(r7, r2)
            if (r2 != 0) goto L_0x012b
            r2 = r6
            goto L_0x0130
        L_0x012b:
            r2 = 5
            float r2 = r9.getFloat(r2, r6)
        L_0x0130:
            r9.recycle()
            int r9 = r7.getDepth()
            r6 = 1
            int r9 = r9 + r6
            java.util.ArrayList r6 = new java.util.ArrayList
            r23 = r2
            r2 = 20
            r6.<init>(r2)
            r24 = r10
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>(r2)
        L_0x0149:
            int r2 = r7.next()
            r25 = r11
            r11 = 1
            if (r2 == r11) goto L_0x01bf
            int r11 = r7.getDepth()
            r26 = r15
            if (r11 >= r9) goto L_0x015d
            r15 = 3
            if (r2 == r15) goto L_0x01c1
        L_0x015d:
            r15 = 2
            if (r2 == r15) goto L_0x0165
        L_0x0160:
            r11 = r25
            r15 = r26
            goto L_0x0149
        L_0x0165:
            if (r11 > r9) goto L_0x0160
            java.lang.String r2 = r7.getName()
            java.lang.String r11 = "item"
            boolean r2 = r2.equals(r11)
            if (r2 != 0) goto L_0x0174
            goto L_0x0160
        L_0x0174:
            int[] r2 = y.C0473a.f5914e
            android.content.res.TypedArray r2 = B.b.f(r0, r1, r8, r2)
            r11 = 0
            boolean r15 = r2.hasValue(r11)
            r11 = 1
            boolean r21 = r2.hasValue(r11)
            if (r15 == 0) goto L_0x01a4
            if (r21 == 0) goto L_0x01a4
            r15 = 0
            int r27 = r2.getColor(r15, r15)
            r15 = 0
            float r28 = r2.getFloat(r11, r15)
            r2.recycle()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r27)
            r10.add(r2)
            java.lang.Float r2 = java.lang.Float.valueOf(r28)
            r6.add(r2)
            goto L_0x0160
        L_0x01a4:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r7.getPositionDescription()
            r1.append(r2)
            java.lang.String r2 = ": <item> tag requires a 'color' attribute and a 'offset' attribute!"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x01bf:
            r26 = r15
        L_0x01c1:
            int r0 = r10.size()
            if (r0 <= 0) goto L_0x01fe
            C0.c r0 = new C0.c
            r0.<init>()
            int r1 = r10.size()
            int[] r2 = new int[r1]
            r0.f122c = r2
            float[] r2 = new float[r1]
            r0.f123d = r2
            r11 = 0
        L_0x01d9:
            if (r11 >= r1) goto L_0x01ff
            java.lang.Object r2 = r0.f122c
            int[] r2 = (int[]) r2
            java.lang.Object r7 = r10.get(r11)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            r2[r11] = r7
            java.lang.Object r2 = r0.f123d
            float[] r2 = (float[]) r2
            java.lang.Object r7 = r6.get(r11)
            java.lang.Float r7 = (java.lang.Float) r7
            float r7 = r7.floatValue()
            r2[r11] = r7
            r2 = 1
            int r11 = r11 + r2
            goto L_0x01d9
        L_0x01fe:
            r0 = 0
        L_0x01ff:
            if (r0 == 0) goto L_0x0204
        L_0x0201:
            r1 = 2
        L_0x0202:
            r2 = 1
            goto L_0x022c
        L_0x0204:
            C0.c r0 = new C0.c
            if (r19 == 0) goto L_0x021a
            r0.<init>()
            int[] r1 = new int[]{r12, r5, r3}
            r0.f122c = r1
            r1 = 3
            float[] r1 = new float[r1]
            r1 = {0, 1056964608, 1065353216} // fill-array
            r0.f123d = r1
            goto L_0x0201
        L_0x021a:
            r0.<init>()
            int[] r1 = new int[]{r12, r3}
            r0.f122c = r1
            r1 = 2
            float[] r2 = new float[r1]
            r2 = {0, 1065353216} // fill-array
            r0.f123d = r2
            goto L_0x0202
        L_0x022c:
            if (r13 == r2) goto L_0x0266
            if (r13 == r1) goto L_0x0254
            android.graphics.LinearGradient r3 = new android.graphics.LinearGradient
            if (r4 == r2) goto L_0x023e
            if (r4 == r1) goto L_0x023b
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.CLAMP
        L_0x0238:
            r20 = r1
            goto L_0x0241
        L_0x023b:
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.MIRROR
            goto L_0x0238
        L_0x023e:
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.REPEAT
            goto L_0x0238
        L_0x0241:
            java.lang.Object r1 = r0.f122c
            r18 = r1
            int[] r18 = (int[]) r18
            java.lang.Object r0 = r0.f123d
            r19 = r0
            float[] r19 = (float[]) r19
            r13 = r3
            r15 = r26
            r13.<init>(r14, r15, r16, r17, r18, r19, r20)
            goto L_0x0299
        L_0x0254:
            android.graphics.SweepGradient r3 = new android.graphics.SweepGradient
            java.lang.Object r1 = r0.f122c
            int[] r1 = (int[]) r1
            java.lang.Object r0 = r0.f123d
            float[] r0 = (float[]) r0
            r6 = r24
            r11 = r25
            r3.<init>(r6, r11, r1, r0)
            goto L_0x0299
        L_0x0266:
            r6 = r24
            r11 = r25
            r1 = 0
            int r1 = (r23 > r1 ? 1 : (r23 == r1 ? 0 : -1))
            if (r1 <= 0) goto L_0x02a1
            android.graphics.RadialGradient r3 = new android.graphics.RadialGradient
            r1 = 1
            if (r4 == r1) goto L_0x027f
            r1 = 2
            if (r4 == r1) goto L_0x027c
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.CLAMP
        L_0x0279:
            r24 = r1
            goto L_0x0282
        L_0x027c:
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.MIRROR
            goto L_0x0279
        L_0x027f:
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.REPEAT
            goto L_0x0279
        L_0x0282:
            java.lang.Object r1 = r0.f122c
            r22 = r1
            int[] r22 = (int[]) r22
            java.lang.Object r0 = r0.f123d
            float[] r0 = (float[]) r0
            r18 = r3
            r19 = r6
            r20 = r11
            r21 = r23
            r23 = r0
            r18.<init>(r19, r20, r21, r22, r23, r24)
        L_0x0299:
            B.d r0 = new B.d
            r1 = 0
            r2 = 0
            r0.<init>(r3, r1, r2)
            return r0
        L_0x02a1:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r1 = "<gradient> tag requires 'gradientRadius' attribute with radial type"
            r0.<init>(r1)
            throw r0
        L_0x02a9:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r7.getPositionDescription()
            r1.append(r2)
            java.lang.String r2 = ": invalid gradient color tag "
            r1.append(r2)
            r1.append(r9)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x02c7:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r1 = "No start tag found"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B.d.b(android.content.res.Resources, int, android.content.res.Resources$Theme):B.d");
    }

    public static void c(String str) {
        int i2;
        boolean z2;
        if (!k.H(str, ":memory:")) {
            int length = str.length() - 1;
            int i3 = 0;
            boolean z3 = false;
            while (i3 <= length) {
                if (!z3) {
                    i2 = i3;
                } else {
                    i2 = length;
                }
                char charAt = str.charAt(i2);
                if (charAt >= ' ' && charAt != ' ') {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z3) {
                    if (!z2) {
                        z3 = true;
                    } else {
                        i3++;
                    }
                } else if (!z2) {
                    break;
                } else {
                    length--;
                }
            }
            if (str.subSequence(i3, length + 1).toString().length() != 0) {
                Log.w("SupportSQLite", "deleting the database file: ".concat(str));
                try {
                    SQLiteDatabase.deleteDatabase(new File(str));
                } catch (Exception e2) {
                    Log.w("SupportSQLite", "delete failed: ", e2);
                }
            }
        }
    }

    public static C0018g e(int i2, double d2, C0018g[] gVarArr) {
        C0018g gVar = new C0018g();
        for (C0018g gVar2 : gVarArr) {
            if (gVar2.f851d <= d2 && gVar2.f852e > d2) {
                C0018g[] gVarArr2 = gVar2.f853f;
                if (gVarArr2 == null || i2 == 0) {
                    gVar = gVar2;
                } else {
                    i2--;
                    gVar = e(i2, d2, gVarArr2);
                }
            }
        }
        return gVar;
    }

    public static String f(int i2, double d2, C0018g[] gVarArr) {
        String str = "";
        for (C0018g gVar : gVarArr) {
            if (gVar.f851d <= d2 && gVar.f852e > d2) {
                str = gVar.f850c;
                C0018g[] gVarArr2 = gVar.f853f;
                if (!(gVarArr2 == null || i2 == 0)) {
                    i2--;
                    str = f(i2, d2, gVarArr2);
                }
            }
        }
        return str;
    }

    public C0018g[] a(int i2, float f2, double d2, double d3, String[] strArr) {
        String[] strArr2 = strArr;
        String[] strArr3 = new String[strArr2.length];
        this.f43b = strArr3;
        System.arraycopy(strArr2, 0, strArr3, 0, strArr2.length);
        double d4 = 60.0d * d2;
        int i3 = (int) (d4 / 800.0d);
        this.f42a = i3;
        ((m) this.f44c).getClass();
        double I02 = m.I0(d4, 800);
        int i4 = new int[]{8, 5, 0, 1, 2, 7, 4, 6, 3}[i3 % 9];
        double d5 = (double) f2;
        double d6 = d3 - (((I02 * ((double) new int[]{6, 10, 7, 17, 16, 20, 19, 18, 7}[i4])) * d5) / 800.0d);
        return g(i2, this.f42a, i4, d6, d5, 120.0d);
    }

    public double d(double d2, C0018g[] gVarArr) {
        for (int i2 = 0; i2 < gVarArr.length; i2++) {
            C0018g gVar = gVarArr[i2];
            double d3 = gVar.f851d;
            if (d3 <= d2) {
                double d4 = gVar.f852e;
                if (d4 > d2) {
                    double d5 = (((d2 - d3) * 800.0d) / (d4 - d3)) / 60.0d;
                    ((m) this.f44c).getClass();
                    return m.I0(d5 + (((double) ((i2 + this.f42a) * 800)) / 60.0d), 360);
                }
            }
        }
        return -1.0d;
    }

    public C0018g[] g(int i2, int i3, int i4, double d2, double d3, double d4) {
        int i5;
        C0018g[] gVarArr;
        int i6;
        double[] dArr = {6.0d, 10.0d, 7.0d, 17.0d, 16.0d, 20.0d, 19.0d, 18.0d, 7.0d};
        int[] iArr = {8, 5, 0, 1, 2, 7, 4, 6, 3};
        int[] iArr2 = {2, 3, 4, 8, 6, 1, 7, 5, 0};
        C0018g[] gVarArr2 = new C0018g[9];
        int i7 = i2 - 1;
        int i8 = i4;
        double d5 = d2;
        int i9 = 0;
        while (i9 < 9) {
            C0018g gVar = new C0018g();
            gVarArr2[i9] = gVar;
            gVar.f850c = ((String[]) this.f43b)[i8];
            gVar.f849b = i8;
            ((m) this.f44c).getClass();
            gVar.f848a = m.J0(i3 + i9, 27);
            C0018g gVar2 = gVarArr2[i9];
            gVar2.f851d = d5;
            double d6 = dArr[i8];
            int[] iArr3 = iArr;
            gVar2.f852e = (((d6 * d3) * d4) / 120.0d) + d5;
            gVar2.f853f = new C0018g[9];
            if (i7 > 0) {
                i6 = i9;
                gVarArr = gVarArr2;
                i5 = i8;
                System.arraycopy(g(i7, gVar2.f848a, i8, d5, d3, (d6 * d4) / 120.0d), 0, gVarArr[i6].f853f, 0, 9);
            } else {
                i6 = i9;
                gVarArr = gVarArr2;
                i5 = i8;
            }
            i8 = iArr3[m.J0(iArr2[i5] + 1, 9)];
            d5 = gVarArr[i6].f852e;
            i9 = i6 + 1;
            gVarArr2 = gVarArr;
            iArr = iArr3;
        }
        return gVarArr2;
    }

    public boolean h() {
        ColorStateList colorStateList;
        if (((Shader) this.f43b) != null || (colorStateList = (ColorStateList) this.f44c) == null || !colorStateList.isStateful()) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0069, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x006a, code lost:
        C0.f.l(r0, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006d, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void j(l0.c r4) {
        /*
            r3 = this;
            java.lang.String r0 = "SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'"
            android.database.Cursor r0 = r4.p(r0)
            boolean r1 = r0.moveToFirst()     // Catch:{ all -> 0x0015 }
            r2 = 0
            if (r1 == 0) goto L_0x0017
            int r1 = r0.getInt(r2)     // Catch:{ all -> 0x0015 }
            if (r1 != 0) goto L_0x0017
            r2 = 1
            goto L_0x0017
        L_0x0015:
            r4 = move-exception
            goto L_0x0068
        L_0x0017:
            r1 = 0
            C0.f.l(r0, r1)
            java.lang.Object r0 = r3.f44c
            f.O r0 = (f.O) r0
            r0.getClass()
            f.O.b(r4)
            if (r2 != 0) goto L_0x0048
            I.j r1 = f.O.c(r4)
            boolean r2 = r1.f1243a
            if (r2 == 0) goto L_0x0030
            goto L_0x0048
        L_0x0030:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Pre-packaged database has an invalid schema: "
            r0.<init>(r2)
            java.lang.Object r1 = r1.f1244b
            java.lang.String r1 = (java.lang.String) r1
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r4.<init>(r0)
            throw r4
        L_0x0048:
            r3.n(r4)
            java.lang.Object r4 = r0.f4755a
            androidx.work.impl.WorkDatabase_Impl r4 = (androidx.work.impl.WorkDatabase_Impl) r4
            java.util.List r4 = r4.g
            if (r4 == 0) goto L_0x0067
            java.util.Iterator r4 = r4.iterator()
        L_0x0057:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L_0x0067
            java.lang.Object r0 = r4.next()
            u0.a r0 = (u0.C0427a) r0
            r0.getClass()
            goto L_0x0057
        L_0x0067:
            return
        L_0x0068:
            throw r4     // Catch:{ all -> 0x0069 }
        L_0x0069:
            r1 = move-exception
            C0.f.l(r0, r4)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: B.d.j(l0.c):void");
    }

    public void k(c cVar, int i2, int i3) {
        m(cVar, i2, i3);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x005a, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x005b, code lost:
        C0.f.l(r0, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x005e, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0125, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0126, code lost:
        C0.f.l(r0, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0129, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void l(l0.c r10) {
        /*
            r9 = this;
            java.lang.String r0 = "SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'"
            android.database.Cursor r0 = r10.p(r0)
            boolean r1 = r0.moveToFirst()     // Catch:{ all -> 0x0016 }
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x0019
            int r1 = r0.getInt(r3)     // Catch:{ all -> 0x0016 }
            if (r1 == 0) goto L_0x0019
            r1 = r2
            goto L_0x001a
        L_0x0016:
            r10 = move-exception
            goto L_0x0124
        L_0x0019:
            r1 = r3
        L_0x001a:
            r4 = 0
            C0.f.l(r0, r4)
            if (r1 == 0) goto L_0x005f
            J0.a r0 = new J0.a
            java.lang.String r1 = "SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"
            r0.<init>(r1)
            android.database.Cursor r0 = r10.q(r0)
            boolean r1 = r0.moveToFirst()     // Catch:{ all -> 0x0036 }
            if (r1 == 0) goto L_0x0038
            java.lang.String r1 = r0.getString(r3)     // Catch:{ all -> 0x0036 }
            goto L_0x0039
        L_0x0036:
            r10 = move-exception
            goto L_0x0059
        L_0x0038:
            r1 = r4
        L_0x0039:
            C0.f.l(r0, r4)
            java.lang.String r0 = "86254750241babac4b8d52996a675549"
            boolean r0 = f1.g.a(r0, r1)
            if (r0 != 0) goto L_0x0071
            java.lang.String r0 = "1cbd3130fa23b59692c061c594c16cc0"
            boolean r0 = f1.g.a(r0, r1)
            if (r0 == 0) goto L_0x004d
            goto L_0x0071
        L_0x004d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: 86254750241babac4b8d52996a675549, found: "
            java.lang.String r0 = A.a.r(r0, r1)
            r10.<init>(r0)
            throw r10
        L_0x0059:
            throw r10     // Catch:{ all -> 0x005a }
        L_0x005a:
            r1 = move-exception
            C0.f.l(r0, r10)
            throw r1
        L_0x005f:
            java.lang.Object r0 = r9.f44c
            f.O r0 = (f.O) r0
            r0.getClass()
            I.j r0 = f.O.c(r10)
            boolean r1 = r0.f1243a
            if (r1 == 0) goto L_0x010c
            r9.n(r10)
        L_0x0071:
            java.lang.Object r0 = r9.f44c
            f.O r0 = (f.O) r0
            java.lang.Object r1 = r0.f4755a
            androidx.work.impl.WorkDatabase_Impl r1 = (androidx.work.impl.WorkDatabase_Impl) r1
            r1.f4053a = r10
            java.lang.String r1 = "PRAGMA foreign_keys = ON"
            r10.g(r1)
            java.lang.Object r1 = r0.f4755a
            androidx.work.impl.WorkDatabase_Impl r1 = (androidx.work.impl.WorkDatabase_Impl) r1
            r1.getClass()
            g0.m r1 = r1.f4057e
            r1.getClass()
            java.lang.Object r3 = r1.f4969l
            monitor-enter(r3)
            boolean r5 = r1.g     // Catch:{ all -> 0x009c }
            if (r5 == 0) goto L_0x009e
            java.lang.String r1 = "ROOM"
            java.lang.String r2 = "Invalidation tracker is initialized twice :/."
            android.util.Log.e(r1, r2)     // Catch:{ all -> 0x009c }
        L_0x009a:
            monitor-exit(r3)
            goto L_0x00bb
        L_0x009c:
            r10 = move-exception
            goto L_0x010a
        L_0x009e:
            java.lang.String r5 = "PRAGMA temp_store = MEMORY;"
            r10.g(r5)     // Catch:{ all -> 0x009c }
            java.lang.String r5 = "PRAGMA recursive_triggers='ON';"
            r10.g(r5)     // Catch:{ all -> 0x009c }
            java.lang.String r5 = "CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)"
            r10.g(r5)     // Catch:{ all -> 0x009c }
            r1.e(r10)     // Catch:{ all -> 0x009c }
            java.lang.String r5 = "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1"
            l0.j r5 = r10.e(r5)     // Catch:{ all -> 0x009c }
            r1.f4965h = r5     // Catch:{ all -> 0x009c }
            r1.g = r2     // Catch:{ all -> 0x009c }
            goto L_0x009a
        L_0x00bb:
            java.lang.Object r0 = r0.f4755a
            androidx.work.impl.WorkDatabase_Impl r0 = (androidx.work.impl.WorkDatabase_Impl) r0
            java.util.List r0 = r0.g
            if (r0 == 0) goto L_0x0107
            java.util.Iterator r0 = r0.iterator()
        L_0x00c7:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0107
            java.lang.Object r1 = r0.next()
            u0.a r1 = (u0.C0427a) r1
            r1.getClass()
            r10.a()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0102 }
            java.lang.String r3 = "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < "
            r2.<init>(r3)     // Catch:{ all -> 0x0102 }
            t0.k r1 = r1.f5708a     // Catch:{ all -> 0x0102 }
            r1.getClass()     // Catch:{ all -> 0x0102 }
            long r5 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0102 }
            long r7 = u0.C0444r.f5756a     // Catch:{ all -> 0x0102 }
            long r5 = r5 - r7
            r2.append(r5)     // Catch:{ all -> 0x0102 }
            java.lang.String r1 = " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))"
            r2.append(r1)     // Catch:{ all -> 0x0102 }
            java.lang.String r1 = r2.toString()     // Catch:{ all -> 0x0102 }
            r10.g(r1)     // Catch:{ all -> 0x0102 }
            r10.s()     // Catch:{ all -> 0x0102 }
            r10.f()
            goto L_0x00c7
        L_0x0102:
            r0 = move-exception
            r10.f()
            throw r0
        L_0x0107:
            r9.f43b = r4
            return
        L_0x010a:
            monitor-exit(r3)
            throw r10
        L_0x010c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Pre-packaged database has an invalid schema: "
            r1.<init>(r2)
            java.lang.Object r0 = r0.f1244b
            java.lang.String r0 = (java.lang.String) r0
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r10.<init>(r0)
            throw r10
        L_0x0124:
            throw r10     // Catch:{ all -> 0x0125 }
        L_0x0125:
            r1 = move-exception
            C0.f.l(r0, r10)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: B.d.l(l0.c):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x008d, code lost:
        r4 = r10;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void m(l0.c r17, int r18, int r19) {
        /*
            r16 = this;
            r1 = r16
            r0 = r17
            r2 = r18
            r3 = r19
            java.lang.Object r4 = r1.f43b
            g0.e r4 = (g0.e) r4
            java.lang.Object r5 = r1.f44c
            f.O r5 = (f.O) r5
            if (r4 == 0) goto L_0x011e
            g0.q r4 = r4.f4939d
            r4.getClass()
            r6 = 0
            r7 = 0
            if (r2 != r3) goto L_0x001f
            U0.n r4 = U0.n.f1787c
            goto L_0x008e
        L_0x001f:
            if (r3 <= r2) goto L_0x0023
            r9 = 1
            goto L_0x0024
        L_0x0023:
            r9 = r7
        L_0x0024:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            r11 = r2
        L_0x002a:
            if (r9 == 0) goto L_0x002f
            if (r11 >= r3) goto L_0x008d
            goto L_0x0031
        L_0x002f:
            if (r11 <= r3) goto L_0x008d
        L_0x0031:
            java.util.LinkedHashMap r12 = r4.f4988c
            java.lang.Integer r13 = java.lang.Integer.valueOf(r11)
            java.lang.Object r12 = r12.get(r13)
            java.util.TreeMap r12 = (java.util.TreeMap) r12
            if (r12 != 0) goto L_0x0041
        L_0x003f:
            r4 = r6
            goto L_0x008e
        L_0x0041:
            if (r9 == 0) goto L_0x0048
            java.util.NavigableSet r13 = r12.descendingKeySet()
            goto L_0x004c
        L_0x0048:
            java.util.Set r13 = r12.keySet()
        L_0x004c:
            java.util.Iterator r13 = r13.iterator()
        L_0x0050:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L_0x0089
            java.lang.Object r14 = r13.next()
            java.lang.Integer r14 = (java.lang.Integer) r14
            java.lang.String r15 = "targetVersion"
            if (r9 == 0) goto L_0x006e
            int r8 = r11 + 1
            f1.g.d(r14, r15)
            int r15 = r14.intValue()
            if (r8 > r15) goto L_0x0050
            if (r15 > r3) goto L_0x0050
            goto L_0x0079
        L_0x006e:
            f1.g.d(r14, r15)
            int r8 = r14.intValue()
            if (r3 > r8) goto L_0x0050
            if (r8 >= r11) goto L_0x0050
        L_0x0079:
            java.lang.Object r8 = r12.get(r14)
            f1.g.b(r8)
            r10.add(r8)
            int r11 = r14.intValue()
            r8 = 1
            goto L_0x008a
        L_0x0089:
            r8 = r7
        L_0x008a:
            if (r8 != 0) goto L_0x002a
            goto L_0x003f
        L_0x008d:
            r4 = r10
        L_0x008e:
            if (r4 == 0) goto L_0x011e
            r5.getClass()
            V0.b r2 = new V0.b
            r2.<init>()
            java.lang.String r3 = "SELECT name FROM sqlite_master WHERE type = 'trigger'"
            android.database.Cursor r3 = r0.p(r3)
        L_0x009e:
            boolean r5 = r3.moveToNext()     // Catch:{ all -> 0x00ac }
            if (r5 == 0) goto L_0x00af
            java.lang.String r5 = r3.getString(r7)     // Catch:{ all -> 0x00ac }
            r2.add(r5)     // Catch:{ all -> 0x00ac }
            goto L_0x009e
        L_0x00ac:
            r0 = move-exception
            r2 = r0
            goto L_0x0117
        L_0x00af:
            C0.f.l(r3, r6)
            android.support.v4.media.session.b.a(r2)
            java.util.Iterator r2 = r2.iterator()
        L_0x00b9:
            r3 = r2
            V0.a r3 = (V0.a) r3
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L_0x00df
            java.lang.Object r3 = r3.next()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r5 = "triggerName"
            f1.g.d(r3, r5)
            java.lang.String r5 = "room_fts_content_sync_"
            boolean r5 = r3.startsWith(r5)
            if (r5 == 0) goto L_0x00b9
            java.lang.String r5 = "DROP TRIGGER IF EXISTS "
            java.lang.String r3 = r5.concat(r3)
            r0.g(r3)
            goto L_0x00b9
        L_0x00df:
            java.util.Iterator r2 = r4.iterator()
        L_0x00e3:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x00f3
            java.lang.Object r3 = r2.next()
            h0.a r3 = (h0.C0339a) r3
            r3.a(r0)
            goto L_0x00e3
        L_0x00f3:
            I.j r2 = f.O.c(r17)
            boolean r3 = r2.f1243a
            if (r3 == 0) goto L_0x00ff
            r16.n(r17)
            goto L_0x016f
        L_0x00ff:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Migration didn't properly handle: "
            r3.<init>(r4)
            java.lang.Object r2 = r2.f1244b
            java.lang.String r2 = (java.lang.String) r2
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r0.<init>(r2)
            throw r0
        L_0x0117:
            throw r2     // Catch:{ all -> 0x0118 }
        L_0x0118:
            r0 = move-exception
            r4 = r0
            C0.f.l(r3, r2)
            throw r4
        L_0x011e:
            java.lang.Object r4 = r1.f43b
            g0.e r4 = (g0.e) r4
            if (r4 == 0) goto L_0x0170
            boolean r4 = r4.a(r2, r3)
            if (r4 != 0) goto L_0x0170
            r5.getClass()
            java.lang.String r2 = "DROP TABLE IF EXISTS `Dependency`"
            r0.g(r2)
            java.lang.String r2 = "DROP TABLE IF EXISTS `WorkSpec`"
            r0.g(r2)
            java.lang.String r2 = "DROP TABLE IF EXISTS `WorkTag`"
            r0.g(r2)
            java.lang.String r2 = "DROP TABLE IF EXISTS `SystemIdInfo`"
            r0.g(r2)
            java.lang.String r2 = "DROP TABLE IF EXISTS `WorkName`"
            r0.g(r2)
            java.lang.String r2 = "DROP TABLE IF EXISTS `WorkProgress`"
            r0.g(r2)
            java.lang.String r2 = "DROP TABLE IF EXISTS `Preference`"
            r0.g(r2)
            java.lang.Object r2 = r5.f4755a
            androidx.work.impl.WorkDatabase_Impl r2 = (androidx.work.impl.WorkDatabase_Impl) r2
            java.util.List r2 = r2.g
            if (r2 == 0) goto L_0x016c
            java.util.Iterator r2 = r2.iterator()
        L_0x015c:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x016c
            java.lang.Object r3 = r2.next()
            u0.a r3 = (u0.C0427a) r3
            r3.getClass()
            goto L_0x015c
        L_0x016c:
            f.O.b(r17)
        L_0x016f:
            return
        L_0x0170:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "A migration from "
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r2 = " to "
            r4.append(r2)
            r4.append(r3)
            java.lang.String r2 = " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods."
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B.d.m(l0.c, int, int):void");
    }

    public void n(c cVar) {
        cVar.g("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        cVar.g("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '86254750241babac4b8d52996a675549')");
    }

    public d(Shader shader, ColorStateList colorStateList, int i2) {
        this.f43b = shader;
        this.f44c = colorStateList;
        this.f42a = i2;
    }

    public d(e eVar, O o2) {
        this.f42a = 23;
        this.f43b = eVar;
        this.f44c = o2;
    }

    public void i(c cVar) {
    }
}
