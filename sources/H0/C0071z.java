package H0;

import C0.m;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import java.lang.reflect.Array;

/* renamed from: H0.z  reason: case insensitive filesystem */
public final class C0071z extends View {

    /* renamed from: c  reason: collision with root package name */
    public final C0067x f1208c;

    /* renamed from: d  reason: collision with root package name */
    public final C0003b f1209d;

    /* renamed from: f  reason: collision with root package name */
    public final m f1210f;
    public final C0069y g;

    /* renamed from: i  reason: collision with root package name */
    public Canvas f1211i;

    /* JADX WARNING: type inference failed for: r2v0, types: [H0.x, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r6v0, types: [H0.y, java.lang.Object] */
    public C0071z(Context context) {
        super(context);
        ? obj = new Object();
        this.f1208c = obj;
        C0003b bVar = new C0003b(context);
        int i2 = bVar.f729o;
        int i3 = bVar.n;
        this.f1209d = bVar;
        ? obj2 = new Object();
        this.g = obj2;
        this.f1210f = new m(context);
        obj.f1166a = i3;
        obj.f1167b = i2;
        obj.f1168c = -16777216;
        obj.f1169d = bVar.g;
        obj.n = new int[][]{new int[]{bVar.f734t}};
        obj.f1174j = new int[]{bVar.f723h};
        obj.g = new int[]{bVar.f735u};
        obj.f1172h = new int[]{bVar.f736v};
        obj.f1173i = new int[]{0};
        obj2.f1183a = new Paint();
        obj2.f1184b = new Paint();
        obj2.f1185c = new Paint();
        obj2.f1186d = new TextPaint();
        obj2.f1183a.setStrokeWidth((float) obj.f1169d);
        obj2.f1183a.setStyle(Paint.Style.STROKE);
        obj2.f1183a.setColor(obj.f1168c);
        obj2.f1183a.setAntiAlias(true);
        Paint paint = obj2.f1184b;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        obj2.f1184b.setColor(obj.g[0]);
        obj2.f1185c.setStyle(style);
        obj2.f1185c.setColor(obj.f1172h[0]);
        obj2.f1186d.setTextSize((float) obj.f1174j[0]);
        obj2.f1186d.setStyle(style);
        obj2.f1186d.setColor(obj.n[0][0]);
        obj2.f1186d.setAntiAlias(true);
        obj2.f1186d.setTypeface(Typeface.SANS_SERIF);
        obj2.f1187e = (float) m.s0("W", obj2.f1186d);
        obj.f1166a = i3;
        obj.f1167b = i2;
    }

    public final int a(int i2, int i3) {
        C0067x xVar = this.f1208c;
        int[][] iArr = xVar.n;
        int[] iArr2 = iArr[0];
        int i4 = iArr2[0];
        if (iArr2.length > 1) {
            i4 = iArr[i2][i3];
        }
        int[] iArr3 = xVar.f1174j;
        int i5 = iArr3[0];
        if (iArr3.length > i3) {
            i5 = iArr3[i3];
        }
        int[] iArr4 = xVar.f1173i;
        int i6 = iArr4[0];
        if (iArr4.length > i3) {
            i6 = iArr4[i3];
        }
        C0069y yVar = this.g;
        yVar.f1186d.setColor(i4);
        yVar.f1186d.setTextSize((float) i5);
        return i6;
    }

    public final void b(int[] iArr, int[] iArr2, boolean[] zArr, String[][] strArr) {
        int[] iArr3 = new int[iArr.length];
        C0067x xVar = this.f1208c;
        xVar.f1171f = iArr3;
        xVar.f1170e = new int[iArr2.length];
        xVar.f1175k = new boolean[zArr.length];
        System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        System.arraycopy(iArr2, 0, xVar.f1170e, 0, iArr2.length);
        System.arraycopy(zArr, 0, xVar.f1175k, 0, zArr.length);
        int length = strArr.length;
        int[] iArr4 = new int[2];
        iArr4[1] = strArr[0].length;
        iArr4[0] = length;
        xVar.f1177m = (String[][]) Array.newInstance(String.class, iArr4);
        System.arraycopy(strArr, 0, xVar.f1177m, 0, strArr.length);
    }

    public final void c(int i2, int i3, int[] iArr, int[] iArr2, int[][] iArr3, int[] iArr4, int[] iArr5) {
        C0067x xVar = this.f1208c;
        xVar.f1168c = i2;
        xVar.f1169d = i3;
        int length = iArr3.length;
        int[] iArr6 = new int[2];
        iArr6[1] = iArr3[0].length;
        iArr6[0] = length;
        int[][] iArr7 = (int[][]) Array.newInstance(Integer.TYPE, iArr6);
        xVar.n = iArr7;
        xVar.f1174j = new int[iArr4.length];
        xVar.f1173i = new int[iArr2.length];
        xVar.g = new int[iArr.length];
        xVar.f1172h = new int[iArr5.length];
        System.arraycopy(iArr3, 0, iArr7, 0, iArr3.length);
        System.arraycopy(iArr4, 0, xVar.f1174j, 0, iArr4.length);
        System.arraycopy(iArr2, 0, xVar.f1173i, 0, iArr2.length);
        System.arraycopy(iArr, 0, xVar.g, 0, iArr.length);
        System.arraycopy(iArr5, 0, xVar.f1172h, 0, iArr5.length);
        C0069y yVar = this.g;
        yVar.f1183a.setStrokeWidth((float) xVar.f1169d);
        yVar.f1183a.setColor(xVar.f1168c);
        yVar.f1184b.setColor(xVar.g[0]);
        yVar.f1185c.setColor(xVar.f1172h[0]);
        yVar.f1186d.setTextSize((float) xVar.f1174j[0]);
        yVar.f1186d.setColor(xVar.n[0][0]);
        TextPaint textPaint = yVar.f1186d;
        this.f1210f.getClass();
        yVar.f1187e = (float) m.s0("W", textPaint);
    }

    /* JADX WARNING: Removed duplicated region for block: B:67:0x01be  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x01c5  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x01cf  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x03c3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onDraw(android.graphics.Canvas r28) {
        /*
            r27 = this;
            r0 = r27
            r4 = 0
            super.onDraw(r28)
            r6 = r28
            r0.f1211i = r6
            H0.x r6 = r0.f1208c
            int r7 = r6.f1167b
            r8 = r4
        L_0x000f:
            java.lang.String[][] r9 = r6.f1177m
            int r9 = r9.length
            if (r8 >= r9) goto L_0x0546
            int[] r9 = r6.f1170e
            r10 = r9[r4]
            int r11 = r9.length
            if (r11 <= r8) goto L_0x001d
            r10 = r9[r8]
        L_0x001d:
            int r9 = r6.f1166a
            r11 = r4
        L_0x0020:
            java.lang.String[][] r12 = r6.f1177m
            r12 = r12[r4]
            int r12 = r12.length
            if (r11 >= r12) goto L_0x0539
            int[] r12 = r6.f1171f
            r13 = r12[r4]
            int r14 = r12.length
            if (r14 <= r11) goto L_0x0030
            r13 = r12[r11]
        L_0x0030:
            android.graphics.Rect r12 = new android.graphics.Rect
            int r13 = r13 + r9
            int r14 = r7 + r10
            r12.<init>(r9, r7, r13, r14)
            boolean[] r9 = r6.f1175k
            int r14 = r9.length
            H0.y r15 = r0.g
            if (r14 <= r8) goto L_0x0058
            boolean r9 = r9[r8]
            if (r9 == 0) goto L_0x0058
            int[] r9 = r6.g
            r14 = r9[r4]
            int r1 = r9.length
            if (r1 <= r8) goto L_0x004c
            r14 = r9[r8]
        L_0x004c:
            android.graphics.Paint r1 = r15.f1184b
            r1.setColor(r14)
            android.graphics.Canvas r1 = r0.f1211i
            android.graphics.Paint r9 = r15.f1184b
            r1.drawRect(r12, r9)
        L_0x0058:
            int[] r1 = r6.f1172h
            int r9 = r1.length
            if (r9 <= r8) goto L_0x0060
            r1 = r1[r8]
            goto L_0x0061
        L_0x0060:
            r1 = r4
        L_0x0061:
            if (r1 == 0) goto L_0x006f
            android.graphics.Paint r9 = r15.f1185c
            r9.setColor(r1)
            android.graphics.Canvas r1 = r0.f1211i
            android.graphics.Paint r9 = r15.f1185c
            r1.drawRect(r12, r9)
        L_0x006f:
            android.graphics.Canvas r1 = r0.f1211i
            android.graphics.Paint r9 = r15.f1183a
            r1.drawRect(r12, r9)
            boolean[] r1 = r6.f1176l
            H0.b r9 = r0.f1209d
            C0.m r14 = r0.f1210f
            java.lang.String r17 = ""
            java.lang.String r2 = " "
            java.lang.String r3 = "\n"
            r19 = 1073741824(0x40000000, float:2.0)
            if (r1 == 0) goto L_0x03e7
            java.lang.String[][] r1 = r6.f1177m
            r1 = r1[r8]
            r1 = r1[r11]
            android.text.TextPaint r5 = r15.f1186d
            r14.getClass()
            int r5 = C0.m.r0(r1, r5)
            float r5 = (float) r5
            int r14 = r12.width()
            float r14 = (float) r14
            float r4 = r15.f1187e
            float r4 = r4 * r19
            float r14 = r14 - r4
            int r4 = (int) r14
            if (r1 == 0) goto L_0x00a9
            boolean r14 = r1.isEmpty()
            if (r14 == 0) goto L_0x00b3
        L_0x00a9:
            r23 = r7
            r24 = r10
            r28 = r13
            r9 = 3
            r7 = r6
            goto L_0x03e3
        L_0x00b3:
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            java.lang.String[] r1 = r1.split(r3)
            int r3 = r1.length
            r28 = r13
            r13 = 0
        L_0x00c0:
            if (r13 >= r3) goto L_0x0152
            r21 = r3
            r3 = r1[r13]
            java.lang.String[] r3 = r3.split(r2)
            r22 = r1
            r23 = r7
            r24 = r10
            r7 = r17
            r1 = 0
        L_0x00d3:
            int r10 = r3.length
            if (r1 >= r10) goto L_0x013b
            java.lang.StringBuilder r10 = s.f.c(r7, r2)
            r25 = r6
            r6 = r3[r1]
            r10.append(r6)
            java.lang.String r6 = r10.toString()
            android.text.TextPaint r10 = r15.f1186d
            int r6 = C0.m.s0(r6, r10)
            if (r6 > r4) goto L_0x0101
            java.lang.StringBuilder r6 = s.f.c(r7, r2)
            r7 = r3[r1]
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.lang.String r6 = r6.trim()
        L_0x00fe:
            r7 = r6
        L_0x00ff:
            r6 = 1
            goto L_0x0137
        L_0x0101:
            r6 = r3[r1]
            android.text.TextPaint r10 = r15.f1186d
            int r6 = C0.m.s0(r6, r10)
            if (r6 <= r4) goto L_0x012d
            r6 = r3[r1]
            int r6 = r6.length()
            r7 = r3[r1]
        L_0x0113:
            android.text.TextPaint r10 = r15.f1186d
            int r10 = C0.m.s0(r7, r10)
            if (r10 <= r4) goto L_0x0123
            int r6 = r6 + -1
            r10 = 0
            java.lang.String r7 = r7.substring(r10, r6)
            goto L_0x0113
        L_0x0123:
            java.lang.String r6 = r7.trim()
            r14.add(r6)
            r7 = r17
            goto L_0x00ff
        L_0x012d:
            java.lang.String r6 = r7.trim()
            r14.add(r6)
            r6 = r3[r1]
            goto L_0x00fe
        L_0x0137:
            int r1 = r1 + r6
            r6 = r25
            goto L_0x00d3
        L_0x013b:
            r25 = r6
            r6 = 1
            java.lang.String r1 = r7.trim()
            r14.add(r1)
            int r13 = r13 + r6
            r3 = r21
            r1 = r22
            r7 = r23
            r10 = r24
            r6 = r25
            goto L_0x00c0
        L_0x0152:
            r25 = r6
            r23 = r7
            r24 = r10
            r6 = 1
            int r1 = r0.a(r8, r11)
            int r2 = r12.height()
            int r3 = r14.size()
            int r3 = r3 + r6
            int r2 = r2 / r3
            float r2 = (float) r2
            int r3 = r12.top
            float r3 = (float) r3
            float r3 = r3 + r2
            float r5 = r5 / r19
            float r5 = r5 + r3
            java.util.Iterator r3 = r14.iterator()
        L_0x0173:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x03e0
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            int r6 = r12.centerX()
            float r6 = (float) r6
            android.text.TextPaint r7 = r15.f1186d
            int r7 = C0.m.s0(r4, r7)
            float r7 = (float) r7
            float r7 = r7 / r19
            float r6 = r6 - r7
            java.util.Objects.requireNonNull(r9)
            if (r1 != 0) goto L_0x019c
            int r6 = r12.left
            int r7 = r9.n
            int r6 = r6 + r7
            float r6 = (float) r6
        L_0x0199:
            r7 = r25
            goto L_0x01b5
        L_0x019c:
            r7 = 2
            if (r1 != r7) goto L_0x0199
            int r6 = r12.right
            float r6 = (float) r6
            float r7 = r15.f1187e
            float r6 = r6 - r7
            r7 = r25
            java.lang.String[][] r10 = r7.f1177m
            r10 = r10[r8]
            r10 = r10[r11]
            android.text.TextPaint r13 = r15.f1186d
            int r10 = C0.m.s0(r10, r13)
            float r10 = (float) r10
            float r6 = r6 - r10
        L_0x01b5:
            boolean[] r10 = r7.f1175k
            int r13 = r10.length
            if (r13 <= r8) goto L_0x01c5
            boolean r10 = r10[r8]
            if (r10 == 0) goto L_0x01c5
            android.text.TextPaint r10 = r15.f1186d
            r13 = 1
        L_0x01c1:
            r10.setFakeBoldText(r13)
            goto L_0x01c9
        L_0x01c5:
            android.text.TextPaint r10 = r15.f1186d
            r13 = 0
            goto L_0x01c1
        L_0x01c9:
            boolean[] r10 = r7.f1176l
            boolean r10 = r10[r11]
            if (r10 == 0) goto L_0x03c3
            android.text.TextPaint r10 = r15.f1186d
            r13 = 9
            r14 = 12
            r17 = r1
            r1 = 8
            r21 = r9
            r9 = 5
            int[] r1 = new int[]{r9, r1, r13, r14}
            android.text.TextPaint r13 = new android.text.TextPaint
            r13.<init>()
            android.text.TextPaint r14 = new android.text.TextPaint
            r14.<init>()
            android.text.TextPaint r18 = new android.text.TextPaint
            r18.<init>()
            android.text.TextPaint r22 = new android.text.TextPaint
            r22.<init>()
            android.text.TextPaint r25 = new android.text.TextPaint
            r25.<init>()
            r26 = r3
            android.text.TextPaint[] r3 = new android.text.TextPaint[r9]
            r20 = 0
            r3[r20] = r13
            r13 = 1
            r3[r13] = r14
            r14 = 2
            r3[r14] = r18
            r16 = 3
            r3[r16] = r22
            r18 = 4
            r3[r18] = r25
            r9 = r3[r20]
            r9.set(r10)
            r9 = r3[r13]
            r9.set(r10)
            r9 = r3[r14]
            r9.set(r10)
            r9 = r3[r16]
            r9.set(r10)
            r9 = r3[r20]
            android.content.res.Resources r13 = r27.getResources()
            r14 = 2131099650(0x7f060002, float:1.781166E38)
            r22 = r12
            r12 = 0
            int r13 = r13.getColor(r14, r12)
            r9.setColor(r13)
            r9 = 1
            r13 = r3[r9]
            android.content.res.Resources r9 = r27.getResources()
            r14 = 2131099652(0x7f060004, float:1.7811663E38)
            int r9 = r9.getColor(r14, r12)
            r13.setColor(r9)
            r9 = 2
            r13 = r3[r9]
            android.content.res.Resources r9 = r27.getResources()
            r14 = 2131099650(0x7f060002, float:1.781166E38)
            int r9 = r9.getColor(r14, r12)
            r13.setColor(r9)
            r9 = 3
            r13 = r3[r9]
            android.content.res.Resources r14 = r27.getResources()
            r9 = 2131099652(0x7f060004, float:1.7811663E38)
            int r9 = r14.getColor(r9, r12)
            r13.setColor(r9)
            r9 = 0
            r12 = r3[r9]
            r13 = 1
            r12.setFakeBoldText(r13)
            r12 = r3[r13]
            r12.setFakeBoldText(r13)
            r12 = 2
            r14 = r3[r12]
            r14.setFakeBoldText(r13)
            r12 = 3
            r14 = r3[r12]
            r14.setFakeBoldText(r13)
            r12 = r1[r9]
            java.lang.String r12 = java.lang.String.valueOf(r12)
            boolean r12 = r4.contains(r12)
            if (r12 == 0) goto L_0x02d0
            r12 = r1[r9]
            java.lang.String r12 = java.lang.String.valueOf(r12)
            int r12 = r4.indexOf(r12)
            java.lang.String r12 = r4.substring(r9, r12)
            float r13 = r10.measureText(r12)
            android.graphics.Canvas r14 = r0.f1211i
            r14.drawText(r12, r6, r5, r10)
            float r6 = r6 + r13
            android.graphics.Canvas r12 = r0.f1211i
            r13 = r1[r9]
            java.lang.String r13 = java.lang.String.valueOf(r13)
            r14 = r3[r9]
            r12.drawText(r13, r6, r5, r14)
            r12 = r3[r9]
            r13 = r1[r9]
            java.lang.String r13 = java.lang.String.valueOf(r13)
            float r12 = r12.measureText(r13)
            float r6 = r6 + r12
            r12 = r1[r9]
            java.lang.String r9 = java.lang.String.valueOf(r12)
            int r9 = r4.lastIndexOf(r9)
            r12 = 1
            int r9 = r9 + r12
            java.lang.String r4 = r4.substring(r9)
            goto L_0x02d1
        L_0x02d0:
            r12 = 1
        L_0x02d1:
            r9 = r1[r12]
            java.lang.String r9 = java.lang.String.valueOf(r9)
            boolean r9 = r4.contains(r9)
            if (r9 == 0) goto L_0x0320
            r9 = r1[r12]
            java.lang.String r9 = java.lang.String.valueOf(r9)
            int r9 = r4.indexOf(r9)
            r13 = 0
            java.lang.String r9 = r4.substring(r13, r9)
            float r14 = r10.measureText(r9)
            android.graphics.Canvas r13 = r0.f1211i
            r13.drawText(r9, r6, r5, r10)
            float r6 = r6 + r14
            android.graphics.Canvas r9 = r0.f1211i
            r13 = r1[r12]
            java.lang.String r13 = java.lang.String.valueOf(r13)
            r14 = r3[r12]
            r9.drawText(r13, r6, r5, r14)
            r9 = r3[r12]
            r13 = 0
            r14 = r1[r13]
            java.lang.String r13 = java.lang.String.valueOf(r14)
            float r9 = r9.measureText(r13)
            float r6 = r6 + r9
            r9 = r1[r12]
            java.lang.String r9 = java.lang.String.valueOf(r9)
            int r9 = r4.lastIndexOf(r9)
            int r9 = r9 + r12
            java.lang.String r4 = r4.substring(r9)
        L_0x0320:
            r9 = 2
            r12 = r1[r9]
            java.lang.String r12 = java.lang.String.valueOf(r12)
            boolean r12 = r4.contains(r12)
            if (r12 == 0) goto L_0x0371
            r12 = r1[r9]
            java.lang.String r12 = java.lang.String.valueOf(r12)
            int r12 = r4.indexOf(r12)
            r13 = 0
            java.lang.String r12 = r4.substring(r13, r12)
            float r14 = r10.measureText(r12)
            android.graphics.Canvas r13 = r0.f1211i
            r13.drawText(r12, r6, r5, r10)
            float r6 = r6 + r14
            android.graphics.Canvas r12 = r0.f1211i
            r13 = r1[r9]
            java.lang.String r13 = java.lang.String.valueOf(r13)
            r14 = r3[r9]
            r12.drawText(r13, r6, r5, r14)
            r12 = r3[r9]
            r13 = 0
            r14 = r1[r13]
            java.lang.String r13 = java.lang.String.valueOf(r14)
            float r12 = r12.measureText(r13)
            float r6 = r6 + r12
            r12 = r1[r9]
            java.lang.String r9 = java.lang.String.valueOf(r12)
            int r9 = r4.lastIndexOf(r9)
            r12 = 1
            int r9 = r9 + r12
            java.lang.String r4 = r4.substring(r9)
        L_0x0371:
            r9 = 3
            r12 = r1[r9]
            java.lang.String r12 = java.lang.String.valueOf(r12)
            boolean r12 = r4.contains(r12)
            if (r12 == 0) goto L_0x03bd
            r12 = r1[r9]
            java.lang.String r12 = java.lang.String.valueOf(r12)
            int r12 = r4.indexOf(r12)
            r13 = 0
            java.lang.String r12 = r4.substring(r13, r12)
            float r13 = r10.measureText(r12)
            android.graphics.Canvas r14 = r0.f1211i
            r14.drawText(r12, r6, r5, r10)
            float r6 = r6 + r13
            android.graphics.Canvas r12 = r0.f1211i
            r13 = r1[r9]
            java.lang.String r13 = java.lang.String.valueOf(r13)
            r14 = r3[r9]
            r12.drawText(r13, r6, r5, r14)
            r3 = r3[r9]
            java.lang.String r12 = "12"
            float r3 = r3.measureText(r12)
            float r6 = r6 + r3
            r1 = r1[r9]
            java.lang.String r1 = java.lang.String.valueOf(r1)
            int r1 = r4.lastIndexOf(r1)
            r3 = 2
            int r1 = r1 + r3
            java.lang.String r4 = r4.substring(r1)
        L_0x03bd:
            android.graphics.Canvas r1 = r0.f1211i
            r1.drawText(r4, r6, r5, r10)
            goto L_0x03d3
        L_0x03c3:
            r17 = r1
            r26 = r3
            r21 = r9
            r22 = r12
            r9 = 3
            android.graphics.Canvas r1 = r0.f1211i
            android.text.TextPaint r3 = r15.f1186d
            r1.drawText(r4, r6, r5, r3)
        L_0x03d3:
            float r5 = r5 + r2
            r25 = r7
            r1 = r17
            r9 = r21
            r12 = r22
            r3 = r26
            goto L_0x0173
        L_0x03e0:
            r7 = r25
            r9 = 3
        L_0x03e3:
            r1 = 1
            r14 = 0
            goto L_0x052e
        L_0x03e7:
            r23 = r7
            r21 = r9
            r24 = r10
            r22 = r12
            r28 = r13
            r9 = 3
            r7 = r6
            java.lang.String[][] r1 = r7.f1177m
            r1 = r1[r8]
            r1 = r1[r11]
            android.text.TextPaint r4 = r15.f1186d
            r14.getClass()
            int r4 = C0.m.r0(r1, r4)
            float r4 = (float) r4
            android.text.TextPaint r5 = r15.f1186d
            java.lang.String r6 = "W"
            int r5 = C0.m.s0(r6, r5)
            float r5 = (float) r5
            r15.f1187e = r5
            int r5 = r22.width()
            float r5 = (float) r5
            float r6 = r15.f1187e
            float r6 = r6 * r19
            float r5 = r5 - r6
            int r5 = (int) r5
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.lang.String[] r1 = r1.split(r3)
            int r3 = r1.length
            r10 = 0
        L_0x0424:
            if (r10 >= r3) goto L_0x04aa
            r12 = r1[r10]
            java.lang.String[] r12 = r12.split(r2)
            r14 = r17
            r13 = 0
        L_0x042f:
            int r9 = r12.length
            if (r13 >= r9) goto L_0x049a
            java.lang.StringBuilder r9 = s.f.c(r14, r2)
            r25 = r1
            r1 = r12[r13]
            r9.append(r1)
            java.lang.String r1 = r9.toString()
            android.text.TextPaint r9 = r15.f1186d
            int r1 = C0.m.s0(r1, r9)
            if (r1 > r5) goto L_0x045d
            java.lang.StringBuilder r1 = s.f.c(r14, r2)
            r9 = r12[r13]
            r1.append(r9)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r1.trim()
        L_0x045a:
            r14 = r1
        L_0x045b:
            r1 = 1
            goto L_0x0496
        L_0x045d:
            r1 = r12[r13]
            android.text.TextPaint r9 = r15.f1186d
            int r1 = C0.m.s0(r1, r9)
            if (r1 <= r5) goto L_0x048c
            r1 = r12[r13]
            int r1 = r1.length()
            r9 = r12[r13]
        L_0x046f:
            android.text.TextPaint r14 = r15.f1186d
            int r14 = C0.m.s0(r9, r14)
            if (r14 <= r5) goto L_0x0482
            int r1 = r1 + -1
            if (r1 >= 0) goto L_0x047c
            goto L_0x0482
        L_0x047c:
            r14 = 0
            java.lang.String r9 = r9.substring(r14, r1)
            goto L_0x046f
        L_0x0482:
            java.lang.String r1 = r9.trim()
            r6.add(r1)
            r14 = r17
            goto L_0x045b
        L_0x048c:
            java.lang.String r1 = r14.trim()
            r6.add(r1)
            r1 = r12[r13]
            goto L_0x045a
        L_0x0496:
            int r13 = r13 + r1
            r1 = r25
            goto L_0x042f
        L_0x049a:
            r25 = r1
            r1 = 1
            java.lang.String r9 = r14.trim()
            r6.add(r9)
            int r10 = r10 + r1
            r1 = r25
            r9 = 3
            goto L_0x0424
        L_0x04aa:
            r1 = 1
            int r2 = r0.a(r8, r11)
            int r3 = r22.height()
            int r5 = r6.size()
            int r5 = r5 + r1
            int r3 = r3 / r5
            float r1 = (float) r3
            r3 = r22
            int r5 = r3.top
            float r5 = (float) r5
            float r5 = r5 + r1
            float r4 = r4 / r19
            float r4 = r4 + r5
            java.util.Iterator r5 = r6.iterator()
        L_0x04c7:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x052c
            java.lang.Object r6 = r5.next()
            java.lang.String r6 = (java.lang.String) r6
            int r9 = r3.centerX()
            float r9 = (float) r9
            android.text.TextPaint r10 = r15.f1186d
            int r10 = C0.m.s0(r6, r10)
            float r10 = (float) r10
            float r10 = r10 / r19
            float r9 = r9 - r10
            java.util.Objects.requireNonNull(r21)
            if (r2 != 0) goto L_0x04f1
            int r9 = r3.left
            r10 = r21
            int r12 = r10.n
            int r9 = r9 + r12
            float r9 = (float) r9
            r12 = 2
            goto L_0x050a
        L_0x04f1:
            r10 = r21
            r12 = 2
            if (r2 != r12) goto L_0x050a
            int r9 = r3.right
            float r9 = (float) r9
            float r13 = r15.f1187e
            float r9 = r9 - r13
            java.lang.String[][] r13 = r7.f1177m
            r13 = r13[r8]
            r13 = r13[r11]
            android.text.TextPaint r14 = r15.f1186d
            int r13 = C0.m.s0(r13, r14)
            float r13 = (float) r13
            float r9 = r9 - r13
        L_0x050a:
            boolean[] r13 = r7.f1175k
            int r14 = r13.length
            if (r14 <= r8) goto L_0x051b
            boolean r13 = r13[r8]
            if (r13 == 0) goto L_0x051b
            android.text.TextPaint r13 = r15.f1186d
            r14 = 1
            r13.setFakeBoldText(r14)
            r14 = 0
            goto L_0x0521
        L_0x051b:
            android.text.TextPaint r13 = r15.f1186d
            r14 = 0
            r13.setFakeBoldText(r14)
        L_0x0521:
            android.graphics.Canvas r13 = r0.f1211i
            android.text.TextPaint r12 = r15.f1186d
            r13.drawText(r6, r9, r4, r12)
            float r4 = r4 + r1
            r21 = r10
            goto L_0x04c7
        L_0x052c:
            r14 = 0
            r1 = 1
        L_0x052e:
            int r11 = r11 + r1
            r9 = r28
            r6 = r7
            r4 = r14
            r7 = r23
            r10 = r24
            goto L_0x0020
        L_0x0539:
            r14 = r4
            r23 = r7
            r24 = r10
            r1 = 1
            r7 = r6
            int r2 = r23 + r24
            int r8 = r8 + r1
            r7 = r2
            goto L_0x000f
        L_0x0546:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.C0071z.onDraw(android.graphics.Canvas):void");
    }
}
