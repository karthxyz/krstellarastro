package H0;

import C0.m;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import com.guruvashishta.brahmaved.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import s.f;

/* renamed from: H0.w  reason: case insensitive filesystem */
public final class C0065w extends View {

    /* renamed from: c  reason: collision with root package name */
    public final C0062v f1151c;

    /* renamed from: d  reason: collision with root package name */
    public final Context f1152d;

    /* renamed from: f  reason: collision with root package name */
    public Canvas f1153f;
    public final C0003b g;

    /* renamed from: i  reason: collision with root package name */
    public final m f1154i;

    /* renamed from: j  reason: collision with root package name */
    public String f1155j;

    /* renamed from: o  reason: collision with root package name */
    public boolean f1156o;

    public C0065w(Context context) {
        super(context);
        this.f1152d = context;
        C0003b bVar = new C0003b(context);
        this.g = bVar;
        this.f1154i = new m(context);
        C0062v vVar = new C0062v(this);
        this.f1151c = vVar;
        Paint paint = new Paint();
        vVar.f1121i = paint;
        paint.setColor(vVar.f1114a);
        Paint paint2 = vVar.f1121i;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        vVar.f1121i.setStrokeWidth(vVar.f1119f);
        vVar.f1121i.setAntiAlias(true);
        Paint paint3 = new Paint();
        vVar.f1124l = paint3;
        paint3.setColor(context.getResources().getColor(R.color.goldRod));
        vVar.f1124l.setStyle(style);
        vVar.f1124l.setStrokeWidth(context.getResources().getDimension(R.dimen.dp3));
        vVar.f1124l.setAntiAlias(true);
        Paint paint4 = new Paint();
        vVar.f1122j = paint4;
        paint4.setColor(vVar.f1115b);
        Paint paint5 = vVar.f1122j;
        Paint.Style style2 = Paint.Style.FILL;
        paint5.setStyle(style2);
        vVar.f1122j.setAlpha(50);
        Paint paint6 = new Paint();
        vVar.f1123k = paint6;
        paint6.setColor(getResources().getColor(R.color.SkyBlue));
        vVar.f1123k.setStyle(style2);
        vVar.f1122j.setAlpha(20);
        TextPaint textPaint = new TextPaint();
        vVar.f1125m = textPaint;
        textPaint.setColor(context.getResources().getColor(R.color.BloodRed));
        vVar.f1125m.setStyle(Paint.Style.FILL_AND_STROKE);
        vVar.f1125m.setTextSize(vVar.g);
        vVar.f1125m.setAntiAlias(true);
        TextPaint textPaint2 = vVar.f1125m;
        Typeface typeface = Typeface.SANS_SERIF;
        textPaint2.setTypeface(typeface);
        TextPaint textPaint3 = new TextPaint();
        vVar.n = textPaint3;
        textPaint3.setColor(-16777216);
        vVar.n.setFakeBoldText(true);
        vVar.n.setTextSize((float) bVar.f732r);
        vVar.n.setAntiAlias(true);
        vVar.n.setTypeface(typeface);
    }

    public static boolean p(String str, String str2) {
        return Pattern.compile("\\b" + str2 + "\\b").matcher(str).find();
    }

    public final void a(float f2, float f3, int i2) {
        C0062v vVar;
        RectF rectF;
        Canvas canvas;
        RectF rectF2 = new RectF();
        C0062v vVar2 = this.f1151c;
        float f4 = (float) vVar2.f1116c;
        float f5 = (float) vVar2.f1118e;
        float f6 = (f2 * 2.0f) + f4;
        float f7 = (2.0f * f3) + f5;
        float[] fArr = {f4, f5, f6, f5, f6, f7, -1.0f, -1.0f};
        float[] fArr2 = {f4, f5, f6, f7, f4, f7, -1.0f, -1.0f};
        float f8 = (f3 * 3.0f) + f5;
        float f9 = (f3 * 5.0f) + f5;
        float[] fArr3 = {f4, f8, f6, f8, f4, f9, -1.0f, -1.0f};
        float[] fArr4 = {f4, f9, f6, f8, f6, f9, -1.0f, -1.0f};
        float f10 = (3.0f * f2) + f4;
        float f11 = f6;
        float f12 = (f2 * 5.0f) + f4;
        float f13 = f4;
        C0062v vVar3 = vVar2;
        float f14 = f9;
        RectF rectF3 = rectF2;
        float[][] fArr5 = {fArr, fArr2, fArr3, fArr4, new float[]{f10, f8, f10, f9, f12, f9, -1.0f, -1.0f}, new float[]{f10, f8, f12, f8, f12, f9, -1.0f, -1.0f}, new float[]{f10, f7, f12, f7, f12, f5, -1.0f, -1.0f}, new float[]{f10, f7, f12, f5, f10, f5, -1.0f, -1.0f}};
        switch (i2) {
            case 0:
                vVar = vVar3;
                rectF = rectF3;
                rectF.set(f11, f5, f10, f7);
                break;
            case 1:
                m(fArr5[0]);
                return;
            case 2:
                m(fArr5[1]);
                return;
            case 3:
                vVar = vVar3;
                rectF = rectF3;
                rectF.set(f13, f7, f11, f8);
                break;
            case 4:
                m(fArr5[2]);
                return;
            case 5:
                m(fArr5[3]);
                return;
            case 6:
                vVar = vVar3;
                rectF = rectF3;
                rectF.set(f11, f8, f10, f14);
                break;
            case 7:
                m(fArr5[4]);
                return;
            case 8:
                m(fArr5[5]);
                return;
            case 9:
                rectF = rectF3;
                rectF.set(f10, f7, f12, f8);
                canvas = this.f1153f;
                vVar = vVar3;
                break;
            case 10:
                m(fArr5[6]);
                return;
            case 11:
                m(fArr5[7]);
                return;
            default:
                return;
        }
        canvas = this.f1153f;
        canvas.drawRect(rectF, vVar.f1122j);
    }

    /* JADX WARNING: Removed duplicated region for block: B:47:0x015e  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0160  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(boolean r21, java.lang.String r22, android.graphics.Rect r23, H0.C0059u r24) {
        /*
            r20 = this;
            r0 = r20
            r1 = r22
            r2 = r24
            android.text.TextPaint r3 = new android.text.TextPaint
            r3.<init>()
            android.text.TextPaint r4 = r2.f1112f
            r3.set(r4)
            H0.v r4 = r0.f1151c
            if (r21 == 0) goto L_0x0019
            android.text.TextPaint r5 = r4.n
            r3.set(r5)
        L_0x0019:
            C0.m r5 = r0.f1154i
            r5.getClass()
            int r5 = C0.m.r0(r1, r3)
            int r6 = r23.width()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.lang.String r8 = "\n"
            java.lang.String[] r1 = r1.split(r8)
            int r8 = r1.length
            r12 = 0
            r13 = 1
            r14 = -1
        L_0x0035:
            H0.b r15 = r0.g
            if (r12 >= r8) goto L_0x00ce
            r9 = r1[r12]
            java.lang.String r11 = " "
            java.lang.String[] r9 = r9.split(r11)
            java.lang.String r17 = ""
            r18 = r1
            r19 = r8
            r1 = r17
            r10 = 0
        L_0x004a:
            int r8 = r9.length
            if (r10 >= r8) goto L_0x00ad
            java.lang.StringBuilder r8 = s.f.c(r1, r11)
            r0 = r9[r10]
            r8.append(r0)
            java.lang.String r0 = r8.toString()
            int r0 = C0.m.s0(r0, r3)
            if (r0 > r6) goto L_0x0074
            java.lang.StringBuilder r0 = s.f.c(r1, r11)
            r1 = r9[r10]
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r0.trim()
            r1 = r0
            r8 = 0
            goto L_0x00a8
        L_0x0074:
            r0 = r9[r10]
            int r0 = C0.m.s0(r0, r3)
            if (r0 <= r6) goto L_0x009d
            r0 = r9[r10]
            int r0 = r0.length()
            r1 = r9[r10]
        L_0x0084:
            int r8 = C0.m.s0(r1, r3)
            if (r8 <= r6) goto L_0x0092
            r8 = -1
            int r0 = r0 + r8
            r8 = 0
            java.lang.String r1 = r1.substring(r8, r0)
            goto L_0x0084
        L_0x0092:
            r8 = 0
            java.lang.String r0 = r1.trim()
            r7.add(r0)
            r1 = r17
            goto L_0x00a8
        L_0x009d:
            r8 = 0
            java.lang.String r0 = r1.trim()
            r7.add(r0)
            r0 = r9[r10]
            r1 = r0
        L_0x00a8:
            int r10 = r10 + 1
            r0 = r20
            goto L_0x004a
        L_0x00ad:
            r8 = 0
            java.lang.String r0 = r1.trim()
            r7.add(r0)
            if (r21 == 0) goto L_0x00c4
            if (r13 == 0) goto L_0x00c4
            int r14 = r7.size()
            int r0 = r15.f724i
            float r0 = (float) r0
            r3.setTextSize(r0)
            r13 = r8
        L_0x00c4:
            int r12 = r12 + 1
            r0 = r20
            r1 = r18
            r8 = r19
            goto L_0x0035
        L_0x00ce:
            r8 = 0
            if (r21 == 0) goto L_0x00d6
            android.text.TextPaint r0 = r4.n
            r3.set(r0)
        L_0x00d6:
            int r0 = r23.height()
            int r1 = r7.size()
            r6 = 1
            int r1 = r1 + r6
            int r0 = r0 / r1
            float r0 = (float) r0
            r1 = r23
            int r6 = r1.top
            float r6 = (float) r6
            float r6 = r6 + r0
            float r5 = (float) r5
            r9 = 1073741824(0x40000000, float:2.0)
            float r10 = r5 / r9
            float r10 = r10 + r6
            java.util.Iterator r6 = r7.iterator()
            r11 = r8
        L_0x00f3:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x016a
            java.lang.Object r7 = r6.next()
            java.lang.String r7 = (java.lang.String) r7
            if (r21 == 0) goto L_0x0109
            if (r11 < r14) goto L_0x0109
            int r8 = r15.f728m
            float r8 = (float) r8
            r3.setTextSize(r8)
        L_0x0109:
            int r8 = r23.centerX()
            float r8 = (float) r8
            int r12 = C0.m.s0(r7, r3)
            float r12 = (float) r12
            float r12 = r12 / r9
            float r8 = r8 - r12
            boolean r12 = r2.f1113h
            if (r12 == 0) goto L_0x0152
            r12 = r20
            boolean r13 = r12.f1156o
            if (r13 == 0) goto L_0x014d
            java.lang.String r13 = r12.f1155j
            boolean r13 = p(r7, r13)
            if (r13 == 0) goto L_0x014d
            android.graphics.Canvas r13 = r12.f1153f
            float r9 = r12.o(r8, r3, r7)
            java.lang.String r1 = "W"
            int r1 = C0.m.r0(r1, r3)
            float r1 = (float) r1
            r16 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r16
            float r1 = r10 - r1
            android.content.res.Resources r2 = r20.getResources()
            r22 = r6
            r6 = 2131166042(0x7f07035a, float:1.7946318E38)
            float r2 = r2.getDimension(r6)
            android.graphics.Paint r6 = r4.f1123k
            r13.drawCircle(r9, r1, r2, r6)
            goto L_0x0155
        L_0x014d:
            r22 = r6
            r16 = r9
            goto L_0x0155
        L_0x0152:
            r12 = r20
            goto L_0x014d
        L_0x0155:
            android.graphics.Canvas r1 = r12.f1153f
            r1.drawText(r7, r8, r10, r3)
            int r11 = r11 + 1
            if (r21 == 0) goto L_0x0160
            float r10 = r10 + r5
            goto L_0x0161
        L_0x0160:
            float r10 = r10 + r0
        L_0x0161:
            r6 = r22
            r1 = r23
            r2 = r24
            r9 = r16
            goto L_0x00f3
        L_0x016a:
            r12 = r20
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.C0065w.b(boolean, java.lang.String, android.graphics.Rect, H0.u):void");
    }

    public final void c(String str, RectF rectF, C0059u uVar) {
        String str2 = str;
        C0059u uVar2 = uVar;
        TextPaint textPaint = uVar2.f1112f;
        this.f1154i.getClass();
        int r02 = m.r0(str2, textPaint);
        float width = rectF.width();
        ArrayList arrayList = new ArrayList();
        for (String split : str2.split("\n")) {
            String[] split2 = split.split(" ");
            String str3 = "";
            for (int i2 = 0; i2 < split2.length; i2++) {
                StringBuilder c3 = f.c(str3, " ");
                c3.append(split2[i2]);
                if (((float) m.s0(c3.toString(), uVar2.f1112f)) <= width) {
                    StringBuilder c4 = f.c(str3, " ");
                    c4.append(split2[i2]);
                    str3 = c4.toString().trim();
                } else if (((float) m.s0(split2[i2], uVar2.f1112f)) > width) {
                    int length = split2[i2].length();
                    String str4 = split2[i2];
                    while (((float) m.s0(str4, uVar2.f1112f)) > width) {
                        length--;
                        str4 = str4.substring(0, length);
                    }
                    arrayList.add(str4.trim());
                    str3 = "";
                } else {
                    arrayList.add(str3.trim());
                    str3 = split2[i2];
                }
            }
            arrayList.add(str3.trim());
        }
        float height = rectF.height() / ((float) (arrayList.size() + 1));
        float f2 = (((float) r02) / 2.0f) + rectF.top + height;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str5 = (String) it.next();
            float centerX = rectF.centerX() - (((float) m.s0(str5, uVar2.f1112f)) / 2.0f);
            if (uVar2.f1113h && this.f1156o && p(str5, this.f1155j)) {
                this.f1153f.drawCircle(o(centerX, uVar2.f1112f, str5), f2 - (((float) m.r0("W", uVar2.f1112f)) / 2.0f), getResources().getDimension(R.dimen.sp8), this.f1151c.f1123k);
            }
            this.f1153f.drawText(str5, centerX, f2, uVar2.f1112f);
            f2 += height;
        }
    }

    public final void d(int i2, int i3, float f2, float f3, float f4, float f5) {
        int n;
        int n2;
        String str;
        String str2;
        int i4 = i3;
        C0062v vVar = this.f1151c;
        C0059u uVar = vVar.f1127p;
        TextPaint textPaint = uVar.f1112f;
        String str3 = uVar.f1107a[i2];
        float f6 = 0.5f / (f5 / f4);
        float dimension = getResources().getDimension(R.dimen.dp2);
        this.f1154i.getClass();
        String str4 = "W";
        float r02 = ((float) m.r0(str4, textPaint)) + dimension;
        float f7 = 2.0f;
        float f8 = r02 * 2.0f * f6;
        float f9 = f4 - f8;
        float f10 = f6 * r02;
        float f11 = f2 + f10;
        float f12 = f3 + r02;
        while (!str3.isEmpty() && f9 > ((float) m.r0(str4, textPaint)) && (n2 = n(f9, textPaint, str3)) > 0) {
            String substring = str3.substring(0, n2);
            String trim = str3.substring(n2).trim();
            float s02 = ((f9 / f7) + f11) - (((float) m.s0(substring, textPaint)) / f7);
            if (!this.f1156o || !p(substring, this.f1155j)) {
                str2 = trim;
                str = str4;
            } else {
                str2 = trim;
                str = str4;
                this.f1153f.drawCircle(o(s02, textPaint, substring), f12 - (((float) m.r0(str4, textPaint)) / 2.0f), getResources().getDimension(R.dimen.sp8), vVar.f1123k);
            }
            this.f1153f.drawText(substring, s02, f12, textPaint);
            f11 += f10;
            f12 += r02;
            f9 -= f8;
            int i5 = i3;
            str3 = str2;
            str4 = str;
            f7 = 2.0f;
        }
        String str5 = str4;
        int i6 = i3;
        if (i6 != -1) {
            C0059u uVar2 = vVar.f1128q;
            TextPaint textPaint2 = uVar2.f1112f;
            String str6 = uVar2.f1107a[i6];
            while (!str6.isEmpty()) {
                String str7 = str5;
                if (f9 > ((float) m.r0(str7, textPaint2)) && (n = n(f9, textPaint2, str6)) > 0) {
                    String substring2 = str6.substring(0, n);
                    str6 = str6.substring(n).trim();
                    this.f1153f.drawText(substring2, ((f9 / 2.0f) + f11) - (((float) m.s0(substring2, textPaint2)) / 2.0f), f12, textPaint2);
                    f11 += f10;
                    f12 += r02;
                    f9 -= f8;
                    str5 = str7;
                } else {
                    return;
                }
            }
        }
    }

    public final void e(int i2, int i3, float f2, float f3, float f4, float f5) {
        float f6;
        float f7;
        float f8;
        String str;
        String str2;
        int i4 = i3;
        C0062v vVar = this.f1151c;
        C0059u uVar = vVar.f1127p;
        TextPaint textPaint = uVar.f1112f;
        String str3 = uVar.f1107a[i2];
        float f9 = 0.5f / (f5 / f4);
        this.f1154i.getClass();
        String str4 = "W";
        float r02 = ((float) m.r0(str4, textPaint)) * 1.5f;
        float f10 = 2.0f;
        float f11 = r02 * 2.0f;
        float f12 = f11 * f9;
        float f13 = f2 - (r02 / 2.0f);
        float f14 = f3 + f11;
        float f15 = f12;
        boolean z2 = true;
        while (!str3.isEmpty() && f14 < f3 + f5) {
            int n = n(f15, textPaint, str3);
            if (n <= 0) {
                f14 += r02;
                if (f14 >= (f5 / f10) + f3) {
                    break;
                }
                f15 += f12;
            } else {
                String substring = str3.substring(0, n);
                String trim = str3.substring(n).trim();
                float s02 = ((f15 / f10) + f13) - (((float) m.s0(substring, textPaint)) / f10);
                if (!this.f1156o || !p(substring, this.f1155j)) {
                    str2 = trim;
                    str = str4;
                    f8 = f12;
                } else {
                    str2 = trim;
                    str = str4;
                    f8 = f12;
                    this.f1153f.drawCircle(o(s02, textPaint, substring), f14 - (((float) m.r0(str4, textPaint)) / 2.0f), getResources().getDimension(R.dimen.sp8), vVar.f1123k);
                }
                this.f1153f.drawText(substring, s02, f14, textPaint);
                f14 += r02;
                if (f14 < (f5 / 2.0f) + f3) {
                    f13 -= r02;
                    f15 = (4.0f * r02 * f9) + f15;
                } else if (z2) {
                    f13 -= r02 * 1.5f;
                    f15 = (r02 * 0.5f) + (4.0f * r02 * f9) + f15;
                    z2 = false;
                } else {
                    f15 -= (4.0f * r02) * f9;
                    f13 += r02;
                }
                str3 = str2;
                str4 = str;
                f12 = f8;
                f10 = 2.0f;
            }
        }
        float f16 = f12;
        if (i4 != -1) {
            C0059u uVar2 = vVar.f1128q;
            String str5 = uVar2.f1107a[i4];
            TextPaint textPaint2 = uVar2.f1112f;
            boolean z3 = true;
            while (!str5.isEmpty() && f6 < f3 + f5) {
                int n2 = n(f15, textPaint2, str5);
                if (n2 <= 0) {
                    f6 += r02;
                    if (f6 < (f5 / 2.0f) + f3) {
                        f7 = f15 + f16;
                    } else {
                        return;
                    }
                } else {
                    String substring2 = str5.substring(0, n2);
                    str5 = str5.substring(n2).trim();
                    this.f1153f.drawText(substring2, ((f15 / 2.0f) + f13) - (((float) m.s0(substring2, textPaint2)) / 2.0f), f6, textPaint2);
                    f6 += r02;
                    if (f6 < (f5 / 2.0f) + f3) {
                        f13 -= r02;
                        f7 = (r02 * 4.0f * f9) + f15;
                    } else if (z3) {
                        f13 -= r02 * 1.5f;
                        z3 = false;
                        f7 = (r02 * 0.5f) + (r02 * 4.0f * f9) + f15;
                    } else {
                        f7 = f15 - ((r02 * 4.0f) * f9);
                        f13 += r02;
                    }
                }
            }
        }
    }

    public final void f(int i2, int i3, float f2, float f3, float f4, float f5) {
        float f6;
        float f7;
        float f8;
        boolean z2;
        String str;
        int i4 = i3;
        C0062v vVar = this.f1151c;
        C0059u uVar = vVar.f1127p;
        TextPaint textPaint = uVar.f1112f;
        String str2 = uVar.f1107a[i2];
        float f9 = 3.0f / (f5 / f4);
        float dimension = getResources().getDimension(R.dimen.dp3);
        this.f1154i.getClass();
        float r02 = (float) m.r0("W", textPaint);
        float f10 = 0.0f;
        boolean z3 = true;
        float f11 = f3;
        while (!str2.isEmpty() && f11 < (f4 * 2.0f) + f3) {
            int n = n(f10, textPaint, str2);
            if (n <= 0) {
                f11 += ((float) m.r0("W", textPaint)) + dimension;
                if (f11 >= f3 + f4) {
                    break;
                }
                f10 += r02;
            } else {
                String substring = str2.substring(0, n);
                String trim = str2.substring(n).trim();
                float s02 = ((f10 / 2.0f) + f2) - (((float) m.s0(substring, textPaint)) / 2.0f);
                if (!this.f1156o || !p(substring, this.f1155j)) {
                    str = trim;
                    f8 = f9;
                    z2 = z3;
                } else {
                    str = trim;
                    z2 = z3;
                    f8 = f9;
                    this.f1153f.drawCircle(o(s02, textPaint, substring), f11 - (((float) m.r0("W", textPaint)) / 2.0f), getResources().getDimension(R.dimen.sp8), vVar.f1123k);
                }
                this.f1153f.drawText(substring, s02, f11, textPaint);
                float f12 = r02 + dimension;
                f11 += f12;
                float f13 = f3 + f4;
                if (f11 < f13) {
                    f10 += f12;
                    z3 = z2;
                } else {
                    f10 = (f13 - f11) + f4;
                    z3 = false;
                }
                str2 = str;
                f9 = f8;
            }
        }
        float f14 = f9;
        boolean z4 = z3;
        if (i4 != -1) {
            C0059u uVar2 = vVar.f1128q;
            TextPaint textPaint2 = uVar2.f1112f;
            String str3 = uVar2.f1107a[i4];
            boolean z5 = z4;
            while (!str3.isEmpty() && f6 < (f4 * 2.0f) + f3) {
                int n2 = n(f10, textPaint2, str3);
                if (n2 <= 0) {
                    f6 += ((float) m.r0("W", textPaint2)) + dimension;
                    if (f6 < (f3 + f4) - ((float) m.s0("(Ra)", textPaint2))) {
                        f7 = f10 + r02 + dimension;
                    } else {
                        return;
                    }
                } else {
                    String substring2 = str3.substring(0, n2);
                    str3 = str3.substring(n2).trim();
                    this.f1153f.drawText(substring2, ((f10 / 2.0f) + f2) - (((float) m.s0(substring2, textPaint2)) / 2.0f), f6, textPaint2);
                    float f15 = r02 + dimension;
                    f6 += f15;
                    if (f6 < f3 + f4) {
                        f7 = f10 + f15;
                    } else if (z5) {
                        f7 = f10 - ((r02 * f14) - r02);
                        z5 = false;
                    } else {
                        f7 = (f10 - r02) - dimension;
                    }
                }
            }
        }
    }

    public final void g(int i2, int i3, float f2, float f3, float f4) {
        float f5;
        float f6;
        float f7;
        boolean z2;
        String str;
        int i4 = i3;
        C0062v vVar = this.f1151c;
        C0059u uVar = vVar.f1127p;
        TextPaint textPaint = uVar.f1112f;
        String str2 = uVar.f1107a[i2];
        float dimension = getResources().getDimension(R.dimen.dp3);
        this.f1154i.getClass();
        float r02 = (float) m.r0("W", textPaint);
        float f8 = 0.0f;
        boolean z3 = true;
        float f9 = f2;
        float f10 = f3;
        while (!str2.isEmpty() && f10 < (f4 * 2.0f) + f3) {
            int n = n(f8, textPaint, str2);
            if (n <= 0) {
                f10 += ((float) m.r0("W", textPaint)) + dimension;
                if (f10 >= f3 + f4) {
                    break;
                }
                f8 += r02 + dimension;
                f9 = f2 - f8;
            } else {
                String substring = str2.substring(0, n);
                String trim = str2.substring(n).trim();
                float s02 = ((f8 / 2.0f) + f9) - (((float) m.s0(substring, textPaint)) / 2.0f);
                if (!this.f1156o || !p(substring, this.f1155j)) {
                    str = trim;
                    z2 = z3;
                } else {
                    str = trim;
                    z2 = z3;
                    this.f1153f.drawCircle(o(s02, textPaint, substring), f10 - (((float) m.r0("W", textPaint)) / 2.0f), getResources().getDimension(R.dimen.sp8), vVar.f1123k);
                }
                this.f1153f.drawText(substring, s02, f10, textPaint);
                f10 += r02 + dimension;
                float f11 = f3 + f4;
                if (f10 < f11) {
                    f8 += r02;
                    f9 = f2 - f8;
                    z3 = z2;
                } else {
                    float f12 = (f11 - f10) + f4;
                    f9 = f2 - f12;
                    z3 = false;
                    f8 = f12;
                }
                str2 = str;
            }
        }
        boolean z4 = z3;
        if (i4 != -1) {
            C0059u uVar2 = vVar.f1128q;
            TextPaint textPaint2 = uVar2.f1112f;
            String str3 = uVar2.f1107a[i4];
            boolean z5 = z4;
            while (!str3.isEmpty() && f5 < (f4 * 2.0f) + f3) {
                int n2 = n(f8, textPaint2, str3);
                if (n2 <= 0) {
                    f5 += ((float) m.r0("W", textPaint2)) + dimension;
                    if (f5 < (f3 + f4) - ((float) m.s0("(Ra)", textPaint2))) {
                        f6 = f8 + r02;
                    } else {
                        return;
                    }
                } else {
                    String substring2 = str3.substring(0, n2);
                    str3 = str3.substring(n2).trim();
                    float s03 = ((f8 / 2.0f) + f9) - (((float) m.s0(substring2, textPaint2)) / 2.0f);
                    if (s03 > f2) {
                        s03 = (((float) m.s0(substring2, textPaint2)) / 2.0f) + ((f9 - f8) - dimension);
                    }
                    this.f1153f.drawText(substring2, s03, f5, textPaint2);
                    float f13 = r02 + dimension;
                    f5 += f13;
                    float f14 = f3 + f4;
                    if (f5 < f14) {
                        f6 = f8 + f13;
                    } else if (z5) {
                        float f15 = (f14 - f5) + f4;
                        f7 = f2 - f15;
                        z5 = false;
                        f6 = f15;
                        f9 = f7;
                    } else {
                        f6 = (f8 - r02) - dimension;
                    }
                    f7 = f2 - f6;
                    f9 = f7;
                }
            }
        }
    }

    public final void h(int i2, int i3, float f2, float f3, float f4, float f5) {
        int n;
        int n2;
        String str;
        String str2;
        int i4 = i3;
        C0062v vVar = this.f1151c;
        C0059u uVar = vVar.f1127p;
        TextPaint textPaint = uVar.f1112f;
        String str3 = uVar.f1107a[i2];
        float f6 = 0.5f / (f5 / f4);
        float dimension = getResources().getDimension(R.dimen.dp2);
        this.f1154i.getClass();
        String str4 = "W";
        float r02 = ((float) m.r0(str4, textPaint)) + dimension;
        float f7 = 2.0f;
        float f8 = r02 * 2.0f * f6;
        float f9 = f4 - f8;
        float f10 = f6 * r02;
        float f11 = f2 + f10;
        float f12 = f3 - (0.5f * r02);
        while (!str3.isEmpty() && f9 > ((float) m.r0(str4, textPaint)) && (n2 = n(f9, textPaint, str3)) > 0) {
            String substring = str3.substring(0, n2);
            String trim = str3.substring(n2).trim();
            float s02 = ((f9 / f7) + f11) - (((float) m.s0(substring, textPaint)) / f7);
            if (!this.f1156o || !p(substring, this.f1155j)) {
                str2 = trim;
                str = str4;
            } else {
                str2 = trim;
                str = str4;
                this.f1153f.drawCircle(o(s02, textPaint, substring), f12 - (((float) m.r0(str4, textPaint)) / 2.0f), getResources().getDimension(R.dimen.sp8), vVar.f1123k);
            }
            this.f1153f.drawText(substring, s02, f12, textPaint);
            f11 += f10;
            f12 -= r02;
            f9 -= f8;
            int i5 = i3;
            str3 = str2;
            str4 = str;
            f7 = 2.0f;
        }
        String str5 = str4;
        int i6 = i3;
        if (i6 != -1) {
            C0059u uVar2 = vVar.f1128q;
            TextPaint textPaint2 = uVar2.f1112f;
            String str6 = uVar2.f1107a[i6];
            while (!str6.isEmpty()) {
                String str7 = str5;
                if (f9 > ((float) m.r0(str7, textPaint2)) && (n = n(f9, textPaint2, str6)) > 0) {
                    String substring2 = str6.substring(0, n);
                    str6 = str6.substring(n).trim();
                    this.f1153f.drawText(substring2, ((f9 / 2.0f) + f11) - (((float) m.s0(substring2, textPaint2)) / 2.0f), f12, textPaint2);
                    f11 += f10;
                    f12 -= r02;
                    f9 -= f8;
                    str5 = str7;
                } else {
                    return;
                }
            }
        }
    }

    public final void i(int i2, int i3, float f2, float f3, float f4, float f5) {
        int n;
        int n2;
        String str;
        String str2;
        int i4 = i3;
        C0062v vVar = this.f1151c;
        C0059u uVar = vVar.f1127p;
        String str3 = uVar.f1107a[i2];
        TextPaint textPaint = uVar.f1112f;
        float f6 = 0.5f / (f5 / f4);
        this.f1154i.getClass();
        String str4 = "W";
        float r02 = ((float) m.r0(str4, textPaint)) * 1.5f;
        float f7 = f4 - r02;
        float f8 = f2 + r02;
        float f9 = f3 + r02;
        while (!str3.isEmpty() && f9 < f3 + f5 && (n2 = n(f7, textPaint, str3)) > 0) {
            String substring = str3.substring(0, n2);
            String trim = str3.substring(n2).trim();
            float s02 = ((f7 / 2.0f) + f8) - (((float) m.s0(substring, textPaint)) / 2.0f);
            if (!this.f1156o || !p(substring, this.f1155j)) {
                str = trim;
                str2 = str4;
            } else {
                str = trim;
                str2 = str4;
                this.f1153f.drawCircle(o(s02, textPaint, substring), f9 - (((float) m.r0(str4, textPaint)) / 2.0f), getResources().getDimension(R.dimen.sp8), vVar.f1123k);
            }
            this.f1153f.drawText(substring, s02, f9, textPaint);
            f8 += r02;
            f9 += r02;
            f7 -= (r02 * 2.0f) * f6;
            str3 = str;
            str4 = str2;
        }
        if (i4 != -1) {
            C0059u uVar2 = vVar.f1128q;
            String str5 = uVar2.f1107a[i4];
            TextPaint textPaint2 = uVar2.f1112f;
            while (!str5.isEmpty() && f9 < f3 + f5 && (n = n(f7, textPaint2, str5)) > 0) {
                String substring2 = str5.substring(0, n);
                str5 = str5.substring(n).trim();
                this.f1153f.drawText(substring2, ((f7 / 2.0f) + f8) - (((float) m.s0(substring2, textPaint2)) / 2.0f), f9, textPaint2);
                f8 += r02;
                f9 += r02;
                f7 -= (r02 * 2.0f) * f6;
            }
        }
    }

    public final void j(int i2, int i3, float f2, float f3, float f4, float f5) {
        int n;
        int n2;
        String str;
        int i4 = i3;
        C0062v vVar = this.f1151c;
        C0059u uVar = vVar.f1127p;
        String str2 = uVar.f1107a[i2];
        TextPaint textPaint = uVar.f1112f;
        float f6 = 0.5f / (f5 / f4);
        this.f1154i.getClass();
        float r02 = ((float) m.r0("W", textPaint)) * 1.5f;
        float f7 = f4 - r02;
        float f8 = f3 + r02;
        while (!str2.isEmpty() && f8 < f3 + f5 && (n2 = n(f7, textPaint, str2)) > 0) {
            String substring = str2.substring(0, n2);
            String trim = str2.substring(n2).trim();
            float s02 = ((f7 / 2.0f) + f2) - (((float) m.s0(substring, textPaint)) / 2.0f);
            if (!this.f1156o || !p(substring, this.f1155j)) {
                str = trim;
            } else {
                str = trim;
                this.f1153f.drawCircle(o(s02, textPaint, substring), f8 - (((float) m.r0("W", textPaint)) / 2.0f), getResources().getDimension(R.dimen.sp8), vVar.f1123k);
            }
            this.f1153f.drawText(substring, s02, f8, textPaint);
            f8 += r02;
            f7 -= (r02 * 2.0f) * f6;
            str2 = str;
        }
        if (i4 != -1) {
            C0059u uVar2 = vVar.f1128q;
            String str3 = uVar2.f1107a[i4];
            TextPaint textPaint2 = uVar2.f1112f;
            while (!str3.isEmpty() && f8 < f3 + f5 && (n = n(f7, textPaint2, str3)) > 0) {
                String substring2 = str3.substring(0, n);
                str3 = str3.substring(n).trim();
                this.f1153f.drawText(substring2, ((f7 / 2.0f) + f2) - (((float) m.s0(substring2, textPaint2)) / 2.0f), f8, textPaint2);
                f8 += r02;
                f7 -= (r02 * 2.0f) * f6;
            }
        }
    }

    public final void k(int i2, int i3, float f2, float f3, float f4, float f5) {
        float f6;
        float f7;
        float f8;
        String str;
        String str2;
        int i4 = i3;
        C0062v vVar = this.f1151c;
        C0059u uVar = vVar.f1127p;
        String str3 = uVar.f1107a[i2];
        TextPaint textPaint = uVar.f1112f;
        float f9 = 0.5f / (f5 / f4);
        this.f1154i.getClass();
        String str4 = "W";
        float r02 = ((float) m.r0(str4, textPaint)) * 1.5f;
        float f10 = 2.0f;
        float f11 = r02 * 2.0f;
        float f12 = f3 + f11;
        float f13 = f2 - r02;
        float f14 = r02;
        while (!str3.isEmpty()) {
            float f15 = f3 + f5;
            if (f12 >= f15) {
                break;
            }
            int n = n(f14, textPaint, str3);
            if (n <= 0) {
                f12 += r02;
                if (f12 >= f15) {
                    break;
                }
                f14 += r02;
                f13 -= r02;
            } else {
                String substring = str3.substring(0, n);
                String trim = str3.substring(n).trim();
                float s02 = ((f14 / f10) + f13) - (((float) m.s0(substring, textPaint)) / f10);
                if (!this.f1156o || !p(substring, this.f1155j)) {
                    str2 = trim;
                    str = str4;
                } else {
                    str2 = trim;
                    str = str4;
                    this.f1153f.drawCircle(o(s02, textPaint, substring), f12 - (((float) m.r0(str4, textPaint)) / 2.0f), getResources().getDimension(R.dimen.sp8), vVar.f1123k);
                }
                this.f1153f.drawText(substring, s02, f12, textPaint);
                f13 -= r02;
                f12 += r02;
                f14 += f11 * f9;
                int i5 = i3;
                str3 = str2;
                str4 = str;
                f10 = 2.0f;
            }
        }
        int i6 = i3;
        if (i6 != -1) {
            C0059u uVar2 = vVar.f1128q;
            String str5 = uVar2.f1107a[i6];
            TextPaint textPaint2 = uVar2.f1112f;
            while (!str5.isEmpty()) {
                float f16 = f3 + f5;
                if (f6 < f16) {
                    int n2 = n(f14, textPaint2, str5);
                    if (n2 <= 0) {
                        f6 += r02;
                        if (f6 < f16) {
                            f8 = f14 + r02;
                            f7 = f13 - r02;
                        } else {
                            return;
                        }
                    } else {
                        String substring2 = str5.substring(0, n2);
                        str5 = str5.substring(n2).trim();
                        this.f1153f.drawText(substring2, ((f14 / 2.0f) + f13) - (((float) m.s0(substring2, textPaint2)) / 2.0f), f6, textPaint2);
                        f7 = f13 - r02;
                        f6 += r02;
                        f8 = f14 + (f11 * f9);
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final void l(int i2, int i3, float f2, float f3, float f4, float f5) {
        float f6;
        float f7;
        String str;
        String str2;
        int i4 = i3;
        C0062v vVar = this.f1151c;
        C0059u uVar = vVar.f1127p;
        String str3 = uVar.f1107a[i2];
        TextPaint textPaint = uVar.f1112f;
        float f8 = 0.5f / (f5 / f4);
        this.f1154i.getClass();
        String str4 = "W";
        float r02 = ((float) m.r0(str4, textPaint)) * 1.5f;
        float f9 = 2.0f;
        float f10 = r02 * 2.0f;
        float f11 = f3 + f10;
        float f12 = r02;
        while (!str3.isEmpty()) {
            float f13 = f3 + f5;
            if (f11 >= f13) {
                break;
            }
            int n = n(f12, textPaint, str3);
            if (n <= 0) {
                f11 += r02;
                if (f11 >= f13) {
                    break;
                }
                f12 += r02;
            } else {
                String substring = str3.substring(0, n);
                String trim = str3.substring(n).trim();
                float s02 = ((f12 / f9) + f2) - (((float) m.s0(substring, textPaint)) / f9);
                if (!this.f1156o || !p(substring, this.f1155j)) {
                    str = trim;
                    str2 = str4;
                } else {
                    str = trim;
                    str2 = str4;
                    this.f1153f.drawCircle(o(s02, textPaint, substring), f11 - (((float) m.r0(str4, textPaint)) / f9), getResources().getDimension(R.dimen.sp8), vVar.f1123k);
                }
                this.f1153f.drawText(substring, s02, f11, textPaint);
                f11 += r02;
                f12 += f10 * f8;
                str3 = str;
                str4 = str2;
                f9 = 2.0f;
            }
        }
        if (i4 != -1) {
            C0059u uVar2 = vVar.f1128q;
            String str5 = uVar2.f1107a[i4];
            TextPaint textPaint2 = uVar2.f1112f;
            while (!str5.isEmpty()) {
                float f14 = f3 + f5;
                if (f6 < f14) {
                    int n2 = n(f12, textPaint2, str5);
                    if (n2 <= 0) {
                        f6 += r02;
                        if (f6 < f14) {
                            f7 = f12 + r02;
                        } else {
                            return;
                        }
                    } else {
                        String substring2 = str5.substring(0, n2);
                        str5 = str5.substring(n2).trim();
                        this.f1153f.drawText(substring2, ((f12 / 2.0f) + f2) - (((float) m.s0(substring2, textPaint2)) / 2.0f), f6, textPaint2);
                        f6 += r02;
                        f7 = f12 + (f10 * f8);
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final void m(float[] fArr) {
        Path path = new Path();
        path.moveTo(fArr[0], fArr[1]);
        path.lineTo(fArr[2], fArr[3]);
        path.lineTo(fArr[4], fArr[5]);
        float f2 = fArr[6];
        if (f2 != -1.0f) {
            path.lineTo(f2, fArr[7]);
        }
        path.lineTo(fArr[0], fArr[1]);
        this.f1153f.drawPath(path, this.f1151c.f1122j);
    }

    public final int n(float f2, TextPaint textPaint, String str) {
        String[] split = str.trim().split("\\s+");
        String str2 = split[0];
        this.f1154i.getClass();
        if (f2 < ((float) m.s0(str2, textPaint))) {
            return -1;
        }
        int i2 = 1;
        if (split.length == 1) {
            return str.length();
        }
        String str3 = split[0];
        do {
            StringBuilder c3 = f.c(str3, " ");
            c3.append(split[i2]);
            if (f2 <= ((float) m.s0(c3.toString(), textPaint))) {
                break;
            }
            StringBuilder c4 = f.c(str3, " ");
            c4.append(split[i2]);
            str3 = c4.toString();
            i2++;
        } while (i2 < split.length);
        return str3.trim().length();
    }

    public final float o(float f2, TextPaint textPaint, String str) {
        String substring = str.substring(0, str.indexOf(this.f1155j));
        this.f1154i.getClass();
        return (((float) m.s0(this.f1155j, textPaint)) / 2.0f) + f2 + ((float) m.s0(substring, textPaint));
    }

    public final void onDraw(Canvas canvas) {
        int i2;
        int i3;
        float f2;
        float f3;
        float f4;
        C0065w wVar;
        float f5;
        int i4;
        int i5;
        C0065w wVar2;
        float f6;
        C0065w wVar3;
        float f7;
        int J02;
        int J03;
        super.onDraw(canvas);
        this.f1153f = canvas;
        int d02 = this.f1154i.d0("CHART_STYLE");
        C0062v vVar = this.f1151c;
        if (d02 == 1) {
            Rect rect = new Rect();
            float r02 = ((float) m.r0(vVar.f1126o, vVar.n)) * 1.5f;
            int i6 = vVar.f1116c;
            rect.set(i6, 0, (int) (vVar.f1120h - ((float) i6)), (int) (r02 + 0.0f));
            b(true, vVar.f1126o, rect, vVar.f1127p);
            int i7 = (int) ((r02 * 1.5f) + 0.0f);
            vVar.f1118e = i7;
            int i8 = vVar.f1116c;
            float f8 = vVar.f1120h;
            int i9 = (int) (f8 / 2.0f);
            int i10 = (int) ((f8 * 2.0f) / 4.0f);
            float f9 = (float) (i8 + i9);
            float f10 = (float) i7;
            float f11 = (float) i8;
            float f12 = (((float) (i9 * 3)) / 2.0f) + f11;
            float f13 = (float) i10;
            float f14 = f13 / 2.0f;
            float f15 = f10 + f14;
            float f16 = (float) (i7 + i10);
            float f17 = (float) i9;
            float f18 = f17 / 2.0f;
            float f19 = f18 + f11;
            float f20 = f17;
            float[] fArr = {f11, f10, f9, f10, f19, f15, -1.0f, -1.0f};
            float f21 = f13;
            float[] fArr2 = {f11, f10, f11 + f14, f15, f11, f16, -1.0f, -1.0f};
            float f22 = (((float) (i10 * 3)) / 2.0f) + f10;
            float[] fArr3 = {f19, f15, f9, f16, f19, f22, f11, f16};
            int i11 = (i10 * 2) + i7;
            int i12 = i7;
            float f23 = (float) i11;
            int i13 = i11;
            float[] fArr4 = {f11, f16, f19, f22, f11, f23, -1.0f, -1.0f};
            C0062v vVar2 = vVar;
            float[] fArr5 = {f11, f23, f19, f22, f9, f23, -1.0f, -1.0f};
            float f24 = f11;
            int i14 = i9;
            int i15 = (i9 * 2) + i8;
            float[] fArr6 = {f9, f16, f12, f22, f9, f23, f19, f22};
            float f25 = (float) i15;
            int i16 = i15;
            float f26 = f23;
            int i17 = i10;
            float f27 = f22;
            float f28 = f9;
            float[][] fArr7 = {new float[]{f9, f10, f12, f15, f9, f16, f19, f15}, fArr, fArr2, fArr3, fArr4, fArr5, fArr6, new float[]{f9, f23, f12, f22, f25, f23, -1.0f, -1.0f}, new float[]{f25, f23, f12, f22, f25, f16, -1.0f, -1.0f}, new float[]{f12, f15, f25, f16, f12, f22, (float) (i8 + i10), f16}, new float[]{f25, f16, f12, f15, f25, f10, -1.0f, -1.0f}, new float[]{f9, f10, f25, f10, f12, f15, -1.0f, -1.0f}};
            C0062v vVar3 = vVar2;
            C0059u uVar = vVar3.f1127p;
            int i18 = uVar.g[0];
            if (i18 >= 0) {
                wVar2 = this;
                wVar2.m(fArr7[m.J0(i18 - uVar.f1110d, 12)]);
                C0059u uVar2 = vVar3.f1127p;
                wVar2.m(fArr7[m.J0(uVar2.g[1] - uVar2.f1110d, 12)]);
                C0059u uVar3 = vVar3.f1127p;
                int[] iArr = uVar3.g;
                if (iArr.length > 2) {
                    wVar2.m(fArr7[m.J0(iArr[2] - uVar3.f1110d, 12)]);
                    C0059u uVar4 = vVar3.f1127p;
                    wVar2.m(fArr7[m.J0(uVar4.g[3] - uVar4.f1110d, 12)]);
                }
            } else {
                wVar2 = this;
            }
            wVar2.f1153f.drawRect(new Rect(i8, i12, i16, i13), vVar3.f1121i);
            float f29 = f24;
            float f30 = f25;
            wVar2.f1153f.drawLine(f29, f10, f30, f26, vVar3.f1121i);
            float f31 = f10;
            wVar2.f1153f.drawLine(f29, f26, f30, f31, vVar3.f1121i);
            wVar2.f1153f.drawLine(f29, f16, f28, f31, vVar3.f1121i);
            wVar2.f1153f.drawLine(f28, f10, f25, f16, vVar3.f1121i);
            wVar2.f1153f.drawLine(f25, f16, f28, f26, vVar3.f1121i);
            wVar2.f1153f.drawLine(f28, f26, f24, f16, vVar3.f1121i);
            int i19 = vVar3.f1127p.f1110d + 1;
            float f32 = (float) (i17 / i14);
            wVar2.f1153f.drawText(String.valueOf(i19), f28 - (((float) m.s0(String.valueOf(i19), vVar3.f1125m)) / 2.0f), f16 - ((((float) m.s0("12", vVar3.f1125m)) / 2.0f) * f32), vVar3.f1125m);
            int i20 = (i19 % 12) + 1;
            float s02 = f15 - ((((float) m.s0("12", vVar3.f1125m)) / 2.0f) * f32);
            wVar2.f1153f.drawText(String.valueOf(i20), f19 - (((float) m.s0(String.valueOf(i20), vVar3.f1125m)) / 2.0f), s02, vVar3.f1125m);
            int i21 = (i20 % 12) + 1;
            wVar2.f1153f.drawText(String.valueOf(i21), (f19 - (((float) m.r0(String.valueOf(i21), vVar3.f1125m)) / 2.0f)) - ((float) m.s0(String.valueOf(i21), vVar3.f1125m)), (((float) m.r0("12", vVar3.f1125m)) / 2.0f) + f15, vVar3.f1125m);
            int i22 = (i21 % 12) + 1;
            wVar2.f1153f.drawText(String.valueOf(i22), (f28 - (((float) m.r0(String.valueOf(i22), vVar3.f1125m)) / 2.0f)) - ((float) m.s0(String.valueOf(i22), vVar3.f1125m)), (((float) m.r0("12", vVar3.f1125m)) / 2.0f) + f16, vVar3.f1125m);
            int i23 = (i22 % 12) + 1;
            wVar2.f1153f.drawText(String.valueOf(i23), (f19 - (((float) m.r0(String.valueOf(i23), vVar3.f1125m)) / 2.0f)) - ((float) m.s0(String.valueOf(i23), vVar3.f1125m)), (((float) m.r0("12", vVar3.f1125m)) / 2.0f) + f27, vVar3.f1125m);
            int i24 = (i23 % 12) + 1;
            float s03 = ((((float) m.s0("12", vVar3.f1125m)) / 2.0f) * f32) + (((float) m.s0("12", vVar3.f1125m)) / 2.0f) + f27;
            wVar2.f1153f.drawText(String.valueOf(i24), f19 - (((float) m.s0(String.valueOf(i24), vVar3.f1125m)) / 2.0f), s03, vVar3.f1125m);
            int i25 = (i24 % 12) + 1;
            wVar2.f1153f.drawText(String.valueOf(i25), f28 - (((float) m.s0(String.valueOf(i25), vVar3.f1125m)) / 2.0f), ((((float) m.s0("12", vVar3.f1125m)) / 2.0f) * f32) + (((float) m.s0("12", vVar3.f1125m)) / 2.0f) + f16, vVar3.f1125m);
            int i26 = (i25 % 12) + 1;
            float s04 = ((((float) m.s0("12", vVar3.f1125m)) / 2.0f) * f32) + (((float) m.s0("12", vVar3.f1125m)) / 2.0f) + f27;
            wVar2.f1153f.drawText(String.valueOf(i26), f12 - (((float) m.s0(String.valueOf(i26), vVar3.f1125m)) / 2.0f), s04, vVar3.f1125m);
            int i27 = (i26 % 12) + 1;
            wVar2.f1153f.drawText(String.valueOf(i27), (((float) m.r0(String.valueOf(i27), vVar3.f1125m)) / 2.0f) + f12, (((float) m.r0("12", vVar3.f1125m)) / 2.0f) + f27, vVar3.f1125m);
            int i28 = (i27 % 12) + 1;
            wVar2.f1153f.drawText(String.valueOf(i28), (((float) m.r0(String.valueOf(i28), vVar3.f1125m)) / 2.0f) + f28, (((float) m.r0("12", vVar3.f1125m)) / 2.0f) + f16, vVar3.f1125m);
            int i29 = (i28 % 12) + 1;
            wVar2.f1153f.drawText(String.valueOf(i29), (((float) m.r0(String.valueOf(i29), vVar3.f1125m)) / 2.0f) + f12, (((float) m.r0("12", vVar3.f1125m)) / 2.0f) + f15, vVar3.f1125m);
            int i30 = (i29 % 12) + 1;
            wVar2.f1153f.drawText(String.valueOf(i30), f12 - (((float) m.s0(String.valueOf(i30), vVar3.f1125m)) / 2.0f), f15 - ((((float) m.s0("12", vVar3.f1125m)) / 2.0f) * f32), vVar3.f1125m);
            if (vVar3.f1128q == null) {
                int i31 = vVar3.f1127p.f1110d;
                J03 = -1;
                f6 = f20;
                float f33 = f26;
                float f34 = f21;
                float f35 = f10;
                float f36 = f16;
                float f37 = f6;
                e(i31, -1, f28, f35, f37, f34);
                int J04 = m.J0(i31 + 1, 12);
                float f38 = f24;
                d(J04, -1, f38, f35, f37, f14);
                int J05 = m.J0(J04 + 1, 12);
                float f39 = f34;
                f(J05, -1, f38, f35, f18, f39);
                int J06 = m.J0(J05 + 1, 12);
                e(J06, -1, f19, f15, f6, f39);
                int J07 = m.J0(J06 + 1, 12);
                float f40 = f24;
                f(J07, -1, f40, f36, f18, f39);
                int J08 = m.J0(J07 + 1, 12);
                float f41 = f6;
                h(J08, -1, f40, f33, f41, f14);
                int J09 = m.J0(J08 + 1, 12);
                float f42 = f28;
                e(J09, -1, f42, f36, f41, f34);
                int J010 = m.J0(J09 + 1, 12);
                h(J010, -1, f42, f33, f41, f14);
                int J011 = m.J0(J010 + 1, 12);
                float f43 = (f6 * 2.0f) + f24;
                wVar3 = this;
                wVar3.g(J011, -1, f43, f36, f18);
                int J012 = m.J0(J011 + 1, 12);
                wVar3.e(J012, -1, f12, f15, f6, f34);
                int J013 = m.J0(J012 + 1, 12);
                f7 = f10;
                wVar3.g(J013, -1, f43, f7, f18);
                J02 = m.J0(J013 + 1, 12);
            } else {
                float f44 = f16;
                f6 = f20;
                float f45 = f21;
                float f46 = f26;
                int i32 = vVar3.f1127p.f1110d;
                float f47 = f10;
                float f48 = f6;
                e(i32, i32, f28, f47, f48, f45);
                int i33 = i32 + 1;
                int J014 = m.J0(i33, 12);
                int J015 = m.J0(i33, 12);
                float f49 = f24;
                d(J014, J015, f49, f47, f48, f14);
                int J016 = m.J0(J014 + 1, 12);
                int J017 = m.J0(J015 + 1, 12);
                float f50 = f45;
                f(J016, J017, f49, f47, f18, f50);
                int J018 = m.J0(J016 + 1, 12);
                int J019 = m.J0(J017 + 1, 12);
                e(J018, J019, f19, f15, f6, f50);
                int J020 = m.J0(J018 + 1, 12);
                int J021 = m.J0(J019 + 1, 12);
                float f51 = f24;
                f(J020, J021, f51, f44, f18, f50);
                int J022 = m.J0(J020 + 1, 12);
                int J023 = m.J0(J021 + 1, 12);
                float f52 = f6;
                h(J022, J023, f51, f46, f52, f14);
                int J024 = m.J0(J022 + 1, 12);
                int J025 = m.J0(J023 + 1, 12);
                float f53 = f28;
                e(J024, J025, f53, f44, f52, f45);
                int J026 = m.J0(J024 + 1, 12);
                int J027 = m.J0(J025 + 1, 12);
                h(J026, J027, f53, f46, f52, f14);
                int J028 = m.J0(J026 + 1, 12);
                int J029 = m.J0(J027 + 1, 12);
                float f54 = (f6 * 2.0f) + f24;
                wVar3 = this;
                wVar3.g(J028, J029, f54, f44, f18);
                int J030 = m.J0(J028 + 1, 12);
                int J031 = m.J0(J029 + 1, 12);
                wVar3.e(J030, J031, f12, f15, f6, f45);
                int J032 = m.J0(J030 + 1, 12);
                int J033 = m.J0(J031 + 1, 12);
                f7 = f10;
                wVar3.g(J032, J033, f54, f7, f18);
                J02 = m.J0(J032 + 1, 12);
                J03 = m.J0(J033 + 1, 12);
            }
            wVar3.d(J02, J03, f28, f7, f6, f14);
            return;
        }
        C0062v vVar4 = vVar;
        Context context = this.f1152d;
        if (d02 == 2) {
            Rect rect2 = new Rect();
            float r03 = ((float) m.r0(vVar4.f1126o, vVar4.n)) * 1.5f;
            int i34 = vVar4.f1116c;
            rect2.set(i34, 0, (int) (vVar4.f1120h - ((float) i34)), (int) r03);
            b(true, vVar4.f1126o, rect2, vVar4.f1127p);
            int i35 = (int) ((r03 * 1.5f) + 0.0f);
            vVar4.f1118e = i35;
            int i36 = vVar4.f1116c;
            float f55 = vVar4.f1120h;
            float f56 = f55 / 5.0f;
            int i37 = vVar4.f1127p.g[0];
            if (i37 >= 0) {
                a(f56, f56, i37);
                a(f56, f56, vVar4.f1127p.g[1]);
                int[] iArr2 = vVar4.f1127p.g;
                if (iArr2.length > 2) {
                    a(f56, f56, iArr2[2]);
                    a(f56, f56, vVar4.f1127p.g[3]);
                }
            }
            float f57 = (float) i36;
            float f58 = (float) i35;
            float f59 = f57 + f55;
            float f60 = f58 + f55;
            this.f1153f.drawRect(new RectF(f57, f58, f59, f60), vVar4.f1121i);
            float f61 = f56 * 2.0f;
            float f62 = f57 + f61;
            float f63 = f58 + f61;
            float f64 = f57;
            float f65 = f62;
            this.f1153f.drawLine(f64, f58, f65, f63, vVar4.f1121i);
            float f66 = f56 * 3.0f;
            float f67 = f66 + f58;
            this.f1153f.drawLine(f64, f60, f65, f67, vVar4.f1121i);
            float f68 = f66 + f57;
            this.f1153f.drawLine(f68, f67, f59, f60, vVar4.f1121i);
            this.f1153f.drawLine(f59, f58, f68, f63, vVar4.f1121i);
            float f69 = (float) 4;
            float f70 = (2.0f * f55) / 5.0f;
            float f71 = f57 + f70;
            float f72 = 9.0f * f69;
            float f73 = f71 + f72;
            float f74 = f58 + f72;
            float f75 = 10.0f * f69;
            float f76 = f71 + f75;
            float f77 = f58 + f75;
            float f78 = f67;
            float f79 = f69;
            float[] fArr8 = {f73, f58, f71, f74, f76, f58, f71, f77};
            float f80 = f71 - f72;
            float f81 = f71 - f75;
            float f82 = f56;
            float[] fArr9 = {f80, f58, f71, f74, f81, f58, f71, f77};
            float f83 = f70 + f58;
            float f84 = f83 - f72;
            float f85 = f57 + f72;
            float f86 = f83 - f75;
            float f87 = f57 + f75;
            float f88 = f63;
            float f89 = f61;
            float[] fArr10 = {f57, f84, f85, f83, f57, f86, f87, f83};
            float f90 = f83 + f72;
            float f91 = f83 + f75;
            float f92 = f62;
            float[] fArr11 = {f85, f83, f57, f90, f87, f83, f57, f91};
            float f93 = (f55 * 3.0f) / 5.0f;
            float f94 = f58 + f93;
            float f95 = f94 + f72;
            float f96 = f94 + f75;
            float f97 = f68;
            float[] fArr12 = {f57, f95, f85, f94, f57, f96, f87, f94};
            float f98 = f60 - f72;
            float f99 = f60 - f75;
            C0062v vVar5 = vVar4;
            float[] fArr13 = {f80, f60, f71, f98, f81, f60, f71, f99};
            Context context2 = context;
            float[] fArr14 = {f71, f95, f73, f94, f71, f96, f76, f94};
            float f100 = f93 + f57;
            float f101 = f100 + f72;
            float f102 = f100 + f75;
            float[] fArr15 = fArr14;
            float f103 = f57;
            float[] fArr16 = {f100, f98, f101, f60, f100, f99, f102, f60};
            float f104 = f59 - f72;
            float f105 = f59 - f75;
            float f106 = f60;
            float[] fArr17 = {f104, f94, f59, f95, f105, f94, f59, f96};
            float f107 = f94;
            float[][] fArr18 = {fArr8, fArr9, fArr10, fArr11, fArr12, fArr13, fArr15, fArr16, fArr17, new float[]{f101, f83, f100, f90, f102, f83, f100, f91}, new float[]{f104, f83, f59, f84, f105, f83, f59, f86}, new float[]{f100, f74, f101, f58, f100, f77, f102, f58}};
            Paint paint = new Paint();
            paint.setColor(context2.getResources().getColor(R.color.BloodRed));
            C0062v vVar6 = vVar5;
            paint.setStrokeWidth(vVar6.f1121i.getStrokeWidth());
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            if (vVar6.f1128q == null) {
                Canvas canvas2 = this.f1153f;
                float[] fArr19 = fArr18[vVar6.f1127p.f1110d];
                Paint paint2 = paint;
                canvas2.drawLine(fArr19[0], fArr19[1], fArr19[2], fArr19[3], paint2);
                Canvas canvas3 = this.f1153f;
                float[] fArr20 = fArr18[vVar6.f1127p.f1110d];
                canvas3.drawLine(fArr20[4], fArr20[5], fArr20[6], fArr20[7], paint2);
                float f108 = f88;
                float f109 = f92;
                f2 = f97;
                RectF rectF = new RectF(f109, f58, f2, f108);
                this.f1153f.drawRect(rectF, vVar6.f1121i);
                C0059u uVar5 = vVar6.f1127p;
                c(uVar5.f1107a[0], rectF, uVar5);
                float f110 = f78;
                float f111 = f103;
                float f112 = f58;
                f4 = f89;
                float f113 = f109;
                float f114 = f89;
                i(1, -1, f111, f112, f4, f114);
                l(2, -1, f111, f112, f4, f114);
                float f115 = f103;
                RectF rectF2 = new RectF(f115, f108, f113, f110);
                this.f1153f.drawRect(rectF2, vVar6.f1121i);
                C0059u uVar6 = vVar6.f1127p;
                c(uVar6.f1107a[3], rectF2, uVar6);
                float f116 = f115;
                float f117 = f110;
                f3 = f89;
                j(4, -1, f116, f117, f4, f3);
                k(5, -1, f113, f117, f4, f3);
                RectF rectF3 = new RectF(f113, f110, f2, (5.0f * f82) + f58);
                this.f1153f.drawRect(rectF3, vVar6.f1121i);
                C0059u uVar7 = vVar6.f1127p;
                c(uVar7.f1107a[6], rectF3, uVar7);
                float f118 = f2;
                l(7, -1, f118, f117, f4, f3);
                i(8, -1, f118, f117, f4, f3);
                RectF rectF4 = new RectF(f2, f108, f59, f110);
                this.f1153f.drawRect(rectF4, vVar6.f1121i);
                C0059u uVar8 = vVar6.f1127p;
                c(uVar8.f1107a[9], rectF4, uVar8);
                i5 = -1;
                wVar = this;
                f5 = f58;
                wVar.k(10, -1, f59, f5, f4, f3);
                i4 = 11;
            } else {
                float f119 = f103;
                float f120 = f88;
                float f121 = f92;
                float f122 = f97;
                float f123 = f79 * 6.0f;
                float f124 = f71 + f123;
                float f125 = f58 + f123;
                float f126 = 7.0f * f79;
                float f127 = f71 + f126;
                float f128 = f58 + f126;
                float f129 = f78;
                float[] fArr21 = {f124, f58, f71, f125, f127, f58, f71, f128};
                float f130 = f71 - f123;
                float f131 = f71 - f126;
                float[] fArr22 = {f130, f58, f71, f125, f131, f58, f71, f128};
                float f132 = f83 - f123;
                float f133 = f119 + f123;
                float f134 = f83 - f126;
                float f135 = f119 + f126;
                float f136 = f120;
                float[] fArr23 = {f119, f132, f133, f83, f119, f134, f135, f83};
                float f137 = f83 + f123;
                float f138 = f83 + f126;
                float[][] fArr24 = fArr18;
                float[] fArr25 = {f133, f83, f119, f137, f135, f83, f119, f138};
                float f139 = f107 + f123;
                float f140 = f107 + f126;
                float[] fArr26 = {f119, f139, f133, f107, f119, f140, f135, f107};
                float f141 = f106 - f123;
                float f142 = f106 - f126;
                float f143 = f119;
                float[] fArr27 = {f130, f106, f71, f141, f131, f106, f71, f142};
                Paint.Style style2 = style;
                float[] fArr28 = {f71, f139, f124, f107, f71, f140, f127, f107};
                float f144 = f100 + f123;
                float f145 = f100 + f126;
                Paint paint3 = paint;
                float f146 = f59 - f123;
                float f147 = f59 - f126;
                C0062v vVar7 = vVar6;
                float[][] fArr29 = {fArr21, fArr22, fArr23, fArr25, fArr26, fArr27, fArr28, new float[]{f100, f141, f144, f106, f100, f142, f145, f106}, new float[]{f146, f107, f59, f139, f147, f107, f59, f140}, new float[]{f144, f83, f100, f137, f145, f83, f100, f138}, new float[]{f146, f83, f59, f132, f147, f83, f59, f134}, new float[]{f100, f125, f144, f58, f100, f128, f145, f58}};
                C0062v vVar8 = vVar7;
                Paint paint4 = paint3;
                paint4.setColor(vVar8.f1127p.f1109c);
                Paint paint5 = new Paint();
                paint5.setColor(context2.getResources().getColor(R.color.BloodRed));
                paint5.setStrokeWidth(vVar8.f1121i.getStrokeWidth());
                paint5.setStyle(style2);
                Canvas canvas4 = this.f1153f;
                float[] fArr30 = fArr24[vVar8.f1127p.f1110d];
                Paint paint6 = paint4;
                canvas4.drawLine(fArr30[0], fArr30[1], fArr30[2], fArr30[3], paint6);
                Canvas canvas5 = this.f1153f;
                float[] fArr31 = fArr24[vVar8.f1127p.f1110d];
                canvas5.drawLine(fArr31[4], fArr31[5], fArr31[6], fArr31[7], paint6);
                int i38 = vVar8.f1128q.f1110d;
                if (i38 != -1) {
                    Canvas canvas6 = this.f1153f;
                    float[] fArr32 = fArr29[i38];
                    Paint paint7 = paint5;
                    canvas6.drawLine(fArr32[0], fArr32[1], fArr32[2], fArr32[3], paint7);
                    Canvas canvas7 = this.f1153f;
                    float[] fArr33 = fArr29[vVar8.f1128q.f1110d];
                    canvas7.drawLine(fArr33[4], fArr33[5], fArr33[6], fArr33[7], paint7);
                }
                float f148 = f136;
                float f149 = f92;
                f2 = f97;
                this.f1153f.drawRect(new RectF(f149, f58, f2, f148), vVar8.f1121i);
                RectF rectF5 = new RectF(f149, f58, f2, ((f82 * 6.0f) / 5.0f) + f58);
                C0059u uVar9 = vVar8.f1127p;
                c(uVar9.f1107a[0], rectF5, uVar9);
                RectF rectF6 = new RectF(f149, rectF5.bottom, f2, f148);
                C0059u uVar10 = vVar8.f1128q;
                c(uVar10.f1107a[0], rectF6, uVar10);
                float f150 = f58;
                float f151 = f89;
                float f152 = f143;
                f3 = f89;
                i(1, 1, f143, f150, f151, f3);
                float f153 = f152;
                l(2, 2, f153, f150, f151, f3);
                float f154 = f129;
                this.f1153f.drawRect(new RectF(f152, f148, f149, f154), vVar8.f1121i);
                float f155 = f82 * 5.0f;
                RectF rectF7 = new RectF(f152, f148, (f155 / 4.0f) + f152, f154);
                C0059u uVar11 = vVar8.f1127p;
                c(uVar11.f1107a[3], rectF7, uVar11);
                RectF rectF8 = new RectF(rectF7.right, f148, f149, f154);
                C0059u uVar12 = vVar8.f1128q;
                c(uVar12.f1107a[3], rectF8, uVar12);
                float f156 = f154;
                j(4, 4, f153, f156, f151, f3);
                k(5, 5, f149, f156, f151, f3);
                this.f1153f.drawRect(new RectF(f149, f154, f2, f155 + f58), vVar8.f1121i);
                RectF rectF9 = new RectF(f149, f154, f2, ((21.0f * f82) / 5.0f) + f58);
                C0059u uVar13 = vVar8.f1127p;
                c(uVar13.f1107a[6], rectF9, uVar13);
                RectF rectF10 = new RectF(f149, rectF9.bottom, f2, f106);
                C0059u uVar14 = vVar8.f1128q;
                c(uVar14.f1107a[6], rectF10, uVar14);
                float f157 = f2;
                f4 = f89;
                l(7, 7, f157, f156, f4, f3);
                i(8, 8, f157, f156, f4, f3);
                this.f1153f.drawRect(new RectF(f2, f148, f59, f154), vVar8.f1121i);
                RectF rectF11 = new RectF(f2, f148, ((17.0f * f82) / 4.0f) + f152, f154);
                C0059u uVar15 = vVar8.f1127p;
                c(uVar15.f1107a[9], rectF11, uVar15);
                RectF rectF12 = new RectF(rectF11.right, f148, f59, f154);
                C0059u uVar16 = vVar8.f1128q;
                c(uVar16.f1107a[9], rectF12, uVar16);
                wVar = this;
                f5 = f58;
                wVar.k(10, 10, f59, f5, f4, f3);
                i4 = 11;
                i5 = 11;
            }
            wVar.j(i4, i5, f2, f5, f4, f3);
            return;
        }
        Context context3 = context;
        float f158 = vVar4.f1120h / 4.0f;
        int i39 = (int) f158;
        int i40 = vVar4.f1116c + i39;
        int i41 = vVar4.f1118e;
        Rect rect3 = new Rect();
        new Rect();
        for (int i42 = 0; i42 < 12; i42++) {
            int i43 = i40 + i39;
            int i44 = i41 + i39;
            rect3.set(i40, i41, i43, i44);
            int[] iArr3 = vVar4.f1127p.g;
            int i45 = iArr3[0];
            if (i45 >= 0) {
                if (i45 == i42 || iArr3[1] == i42) {
                    this.f1153f.drawRect(rect3, vVar4.f1122j);
                }
                int[] iArr4 = vVar4.f1127p.g;
                if (iArr4.length > 2 && (iArr4[2] == i42 || iArr4[3] == i42)) {
                    this.f1153f.drawRect(rect3, vVar4.f1122j);
                }
            }
            this.f1153f.drawRect(rect3, vVar4.f1121i);
            C0059u uVar17 = vVar4.f1128q;
            if (uVar17 == null) {
                C0059u uVar18 = vVar4.f1127p;
                int i46 = uVar18.f1110d;
                if (i46 != i42 || uVar18.f1108b) {
                    i2 = i43;
                    if (i46 == i42 && uVar18.f1108b) {
                        Paint paint8 = new Paint();
                        paint8.setColor(context3.getResources().getColor(R.color.BloodRed));
                        paint8.setStrokeWidth(vVar4.f1121i.getStrokeWidth());
                        paint8.setStyle(Paint.Style.STROKE);
                        this.f1153f.drawRect(rect3, paint8);
                    }
                } else {
                    Paint paint9 = new Paint();
                    paint9.setColor(context3.getResources().getColor(R.color.BloodRed));
                    paint9.setStrokeWidth(vVar4.f1121i.getStrokeWidth());
                    paint9.setStyle(Paint.Style.STROKE);
                    Canvas canvas8 = this.f1153f;
                    int i47 = rect3.left;
                    int i48 = rect3.top;
                    int i49 = this.g.f729o;
                    i2 = i43;
                    canvas8.drawLine((float) i47, (float) ((i49 * 2) + i48), (float) ((i49 * 2) + i47), (float) i48, paint9);
                    Canvas canvas9 = this.f1153f;
                    int i50 = rect3.left;
                    int i51 = rect3.top;
                    int i52 = i49 * 3;
                    canvas9.drawLine((float) i50, (float) (i52 + i51), (float) (i52 + i50), (float) i51, paint9);
                }
                C0059u uVar19 = vVar4.f1127p;
                b(false, uVar19.f1107a[i42], rect3, uVar19);
                i3 = i44;
            } else {
                i2 = i43;
                C0059u uVar20 = vVar4.f1127p;
                int i53 = uVar20.f1110d;
                if ((i42 != i53 || !uVar20.f1108b) && (i42 != uVar17.f1110d || !uVar17.f1108b)) {
                    if (i53 == i42 && !uVar20.f1108b) {
                        Paint paint10 = new Paint();
                        paint10.setColor(vVar4.f1127p.f1112f.getColor());
                        paint10.setStrokeWidth(vVar4.f1121i.getStrokeWidth());
                        paint10.setStyle(Paint.Style.STROKE);
                        Canvas canvas10 = this.f1153f;
                        int i54 = rect3.left;
                        int i55 = rect3.top;
                        int i56 = vVar4.f1118e;
                        canvas10.drawLine((float) i54, (float) ((i56 * 2) + i55), (float) ((i56 * 2) + i54), (float) i55, paint10);
                        Canvas canvas11 = this.f1153f;
                        int i57 = rect3.left;
                        int i58 = rect3.top;
                        int i59 = vVar4.f1118e * 3;
                        canvas11.drawLine((float) i57, (float) (i59 + i58), (float) (i59 + i57), (float) i58, paint10);
                    }
                    C0059u uVar21 = vVar4.f1128q;
                    if (uVar21.f1110d == i42 && !uVar21.f1108b) {
                        Paint paint11 = new Paint();
                        paint11.setColor(vVar4.f1128q.f1112f.getColor());
                        paint11.setStrokeWidth(vVar4.f1121i.getStrokeWidth());
                        paint11.setStyle(Paint.Style.STROKE);
                        Canvas canvas12 = this.f1153f;
                        int i60 = rect3.right;
                        int i61 = rect3.bottom;
                        int i62 = vVar4.f1118e;
                        i3 = i44;
                        canvas12.drawLine((float) i60, (float) (i61 - (i62 * 2)), (float) (i60 - (i62 * 2)), (float) i61, paint11);
                        Canvas canvas13 = this.f1153f;
                        int i63 = rect3.right;
                        int i64 = rect3.bottom;
                        int i65 = vVar4.f1118e * 3;
                        canvas13.drawLine((float) i63, (float) (i64 - i65), (float) (i63 - i65), (float) i64, paint11);
                        Rect rect4 = new Rect(rect3.left, rect3.top, rect3.right, rect3.bottom - ((int) (((double) f158) / 2.0d)));
                        C0059u uVar22 = vVar4.f1127p;
                        b(false, uVar22.f1107a[i42], rect4, uVar22);
                        Rect rect5 = new Rect(rect3.left, rect4.bottom, rect3.right, rect3.bottom);
                        C0059u uVar23 = vVar4.f1128q;
                        b(false, uVar23.f1107a[i42], rect5, uVar23);
                    }
                } else {
                    Paint paint12 = new Paint();
                    paint12.setColor(context3.getResources().getColor(R.color.BloodRed));
                    paint12.setStrokeWidth(vVar4.f1121i.getStrokeWidth());
                    paint12.setStyle(Paint.Style.STROKE);
                    this.f1153f.drawRect(rect3, paint12);
                }
                i3 = i44;
                Rect rect42 = new Rect(rect3.left, rect3.top, rect3.right, rect3.bottom - ((int) (((double) f158) / 2.0d)));
                C0059u uVar222 = vVar4.f1127p;
                b(false, uVar222.f1107a[i42], rect42, uVar222);
                Rect rect52 = new Rect(rect3.left, rect42.bottom, rect3.right, rect3.bottom);
                C0059u uVar232 = vVar4.f1128q;
                b(false, uVar232.f1107a[i42], rect52, uVar232);
            }
            if (i42 < 2) {
                i40 = i2;
            } else if (i42 < 5) {
                i41 = i3;
            } else {
                if (i42 < 8) {
                    i40 -= i39;
                } else {
                    i41 -= i39;
                }
            }
        }
        Rect rect6 = new Rect();
        float f159 = (float) vVar4.f1116c;
        float f160 = vVar4.f1120h;
        float f161 = f160 / 4.0f;
        float f162 = (float) vVar4.f1118e;
        float f163 = (f160 * 3.0f) / 4.0f;
        rect6.set((int) (f161 + f159), (int) (f161 + f162), (int) (f159 + f163), (int) (f163 + f162));
        b(true, vVar4.f1126o, rect6, vVar4.f1127p);
    }

    public final void q(String[] strArr, int i2, int[] iArr, int i3, String str) {
        C0059u uVar = new C0059u(this);
        C0062v vVar = this.f1151c;
        vVar.f1127p = uVar;
        String[] strArr2 = new String[strArr.length];
        uVar.f1107a = strArr2;
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        C0059u uVar2 = vVar.f1127p;
        uVar2.f1110d = i2;
        int[] iArr2 = new int[iArr.length];
        uVar2.g = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        vVar.f1127p.f1112f = new TextPaint();
        C0059u uVar3 = vVar.f1127p;
        uVar3.f1112f.setTextSize(uVar3.f1111e);
        vVar.f1127p.f1112f.setStyle(Paint.Style.FILL_AND_STROKE);
        C0059u uVar4 = vVar.f1127p;
        uVar4.f1112f.setColor(uVar4.f1109c);
        vVar.f1127p.f1112f.setAntiAlias(true);
        vVar.f1127p.f1112f.setFakeBoldText(true);
        vVar.f1127p.f1112f.setTypeface(Typeface.SANS_SERIF);
        vVar.f1126o = str;
        C0059u uVar5 = vVar.f1127p;
        uVar5.f1108b = false;
        if (i3 != 0) {
            float f2 = (float) i3;
            uVar5.f1111e = f2;
            uVar5.f1112f.setTextSize(f2);
        }
    }

    public final void r(String[] strArr, int i2, int i3, int i4, Typeface typeface) {
        C0059u uVar = new C0059u(this);
        C0062v vVar = this.f1151c;
        vVar.f1128q = uVar;
        String[] strArr2 = new String[strArr.length];
        uVar.f1107a = strArr2;
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        C0059u uVar2 = vVar.f1128q;
        uVar2.f1110d = i2;
        uVar2.f1112f = new TextPaint();
        C0059u uVar3 = vVar.f1128q;
        uVar3.f1112f.setTextSize((float) ((int) (((double) uVar3.f1111e) * 1.25d)));
        vVar.f1128q.f1112f.setStyle(Paint.Style.FILL_AND_STROKE);
        TextPaint textPaint = vVar.f1128q.f1112f;
        Context context = this.f1152d;
        textPaint.setColor(context.getResources().getColor(R.color.DARKRED));
        vVar.f1128q.f1112f.setTypeface(Typeface.createFromAsset(context.getAssets(), "AstroGadget.ttf"));
        vVar.f1128q.f1112f.setAntiAlias(true);
        vVar.f1128q.f1112f.setFakeBoldText(true);
        C0059u uVar4 = vVar.f1128q;
        uVar4.f1113h = false;
        uVar4.f1108b = false;
        if (i3 != 0) {
            uVar4.f1109c = i3;
            uVar4.f1112f.setColor(i3);
        }
        if (i4 != 0) {
            C0059u uVar5 = vVar.f1128q;
            float f2 = (float) i4;
            uVar5.f1111e = f2;
            uVar5.f1112f.setTextSize(f2);
        }
        if (typeface != null) {
            C0059u uVar6 = vVar.f1128q;
            uVar6.f1108b = false;
            uVar6.f1112f.setTypeface(typeface);
        }
    }

    public void setHighlight(String str) {
        this.f1156o = true;
        this.f1155j = str;
    }

    public void setIDENTIFY_TRINES(int i2) {
        this.f1151c.getClass();
    }

    public void setTitleSize(int i2) {
        TextPaint textPaint = this.f1151c.n;
        this.f1154i.getClass();
        textPaint.setTextSize((float) i2);
    }
}
