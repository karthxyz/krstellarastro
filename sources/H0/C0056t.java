package H0;

import C0.m;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import s.f;

/* renamed from: H0.t  reason: case insensitive filesystem */
public final class C0056t extends View {

    /* renamed from: c  reason: collision with root package name */
    public C0053s f1081c;

    /* renamed from: d  reason: collision with root package name */
    public Canvas f1082d;

    /* renamed from: f  reason: collision with root package name */
    public C0003b f1083f;
    public m g;

    /* renamed from: i  reason: collision with root package name */
    public String f1084i;

    public final void a(boolean z2, String str, Rect rect) {
        TextPaint textPaint = new TextPaint();
        C0053s sVar = this.f1081c;
        textPaint.set(sVar.f1065l);
        if (z2) {
            textPaint.set(sVar.f1066m);
        }
        this.g.getClass();
        int r02 = m.r0(str, textPaint);
        String[] split = str.split(" ");
        int width = rect.width() - m.s0("   ", textPaint);
        ArrayList arrayList = new ArrayList();
        String str2 = "";
        for (int i2 = 0; i2 < split.length; i2++) {
            StringBuilder c3 = f.c(str2, " ");
            c3.append(split[i2]);
            if (m.s0(c3.toString(), textPaint) <= width) {
                StringBuilder c4 = f.c(str2, " ");
                c4.append(split[i2]);
                str2 = c4.toString().trim();
            } else {
                arrayList.add(str2);
                str2 = split[i2];
            }
        }
        arrayList.add(str2);
        float f2 = (float) r02;
        float centerY = (((float) rect.centerY()) - (((float) (arrayList.size() * r02)) / 2.0f)) + f2;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            this.f1082d.drawText(str3, ((float) rect.centerX()) - (((float) m.s0(str3, textPaint)) / 2.0f), centerY, textPaint);
            centerY += 1.1f * f2;
        }
    }

    public final void b(String str, RectF rectF) {
        TextPaint textPaint = new TextPaint();
        textPaint.set(this.f1081c.f1065l);
        this.g.getClass();
        float r02 = (((float) m.r0(str, textPaint)) / 2.0f) + rectF.centerY();
        this.f1082d.drawText(str, rectF.centerX() - (((float) m.s0(str, textPaint)) / 2.0f), r02, textPaint);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0159, code lost:
        r4 = r37;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x01c9, code lost:
        r12 = r4 + r38;
        r11 = r5 + r38;
        r0.f1082d.drawRect(new android.graphics.RectF(r4, r5, r12, r11), r3.f1062i);
        r17 = r4;
        r19 = r2;
        r0.f1082d.drawLine(r17, r5, r19, r10, r3.f1062i);
        r0.f1082d.drawLine(r17, r11, r19, r1, r3.f1062i);
        r0.f1082d.drawLine(r7, r1, r12, r11, r3.f1062i);
        r0.f1082d.drawLine(r12, r5, r7, r10, r3.f1062i);
        r6 = new android.graphics.RectF(r2, r5, r7, r10);
        r0.f1082d.drawRect(r6, r3.f1062i);
        b(r40[0], r6);
        r8 = r36;
        j(r4, r5, r8, r40[1]);
        m(r4, r5, r8, r40[2]);
        r6 = new android.graphics.RectF(r4, r10, r2, r1);
        r0.f1082d.drawRect(r6, r3.f1062i);
        b(r40[3], r6);
        l(r2, r1, r8, r40[4]);
        k(r4, r1, r8, r40[5]);
        r4 = new android.graphics.RectF(r2, r1, r7, r15);
        r0.f1082d.drawRect(r4, r3.f1062i);
        b(r40[6], r4);
        m(r7, r1, r8, r40[7]);
        j(r7, r1, r8, r40[8]);
        r2 = new android.graphics.RectF(r7, r10, r12, r1);
        r0.f1082d.drawRect(r2, r3.f1062i);
        b(r40[9], r2);
        k(r7, r5, r8, r40[10]);
        l(r12, r5, r8, r40[11]);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x029c, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0102, code lost:
        r4 = r37;
        r3 = r30;
        r2 = r31;
        r15 = r32;
        r1 = r33;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x010c, code lost:
        r5 = r34;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x012a, code lost:
        r4 = r37;
        r2 = r31;
        r15 = r32;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(int r36, int r37, float r38, int r39, java.lang.String[] r40) {
        /*
            r35 = this;
            r0 = r35
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            r9 = 8
            H0.s r11 = r0.f1081c
            int r12 = r11.f1057c
            int r12 = r36 + r12
            int r13 = r11.f1058d
            int r13 = r37 + r13
            r14 = 1084227584(0x40a00000, float:5.0)
            float r15 = r38 / r14
            android.graphics.RectF r14 = new android.graphics.RectF
            r14.<init>()
            float r12 = (float) r12
            float r13 = (float) r13
            r16 = 1073741824(0x40000000, float:2.0)
            float r1 = r15 * r16
            float r2 = r1 + r12
            float r10 = r1 + r13
            float[] r3 = new float[r9]
            r3[r8] = r12
            r3[r7] = r13
            r3[r6] = r2
            r3[r5] = r13
            r3[r4] = r2
            r17 = 5
            r3[r17] = r10
            r16 = -1082130432(0xffffffffbf800000, float:-1.0)
            r18 = 6
            r3[r18] = r16
            r19 = 7
            r3[r19] = r16
            float[] r4 = new float[r9]
            r4[r8] = r12
            r4[r7] = r13
            r4[r6] = r2
            r4[r5] = r10
            r20 = 4
            r4[r20] = r12
            r4[r17] = r10
            r4[r18] = r16
            r4[r19] = r16
            r17 = 1077936128(0x40400000, float:3.0)
            float r17 = r17 * r15
            float r5 = r17 + r13
            r18 = 1084227584(0x40a00000, float:5.0)
            float r15 = r15 * r18
            float r6 = r15 + r13
            r36 = r1
            float[] r1 = new float[r9]
            r1[r8] = r12
            r1[r7] = r5
            r18 = 2
            r1[r18] = r2
            r19 = 3
            r1[r19] = r5
            r20 = 4
            r1[r20] = r12
            r21 = 5
            r1[r21] = r6
            r16 = -1082130432(0xffffffffbf800000, float:-1.0)
            r23 = 6
            r1[r23] = r16
            r22 = 7
            r1[r22] = r16
            r30 = r11
            float[] r11 = new float[r9]
            r11[r8] = r12
            r11[r7] = r6
            r11[r18] = r2
            r11[r19] = r5
            r11[r20] = r2
            r11[r21] = r6
            r11[r23] = r16
            r11[r22] = r16
            float r7 = r17 + r12
            float r15 = r15 + r12
            r37 = r12
            float[] r12 = new float[r9]
            r12[r8] = r7
            r17 = 1
            r12[r17] = r5
            r12[r18] = r7
            r12[r19] = r6
            r12[r20] = r15
            r12[r21] = r6
            r12[r23] = r16
            r12[r22] = r16
            r31 = r2
            float[] r2 = new float[r9]
            r2[r8] = r7
            r2[r17] = r5
            r2[r18] = r15
            r2[r19] = r5
            r2[r20] = r15
            r2[r21] = r6
            r2[r23] = r16
            r2[r22] = r16
            r32 = r6
            float[] r6 = new float[r9]
            r6[r8] = r7
            r6[r17] = r10
            r6[r18] = r15
            r6[r19] = r10
            r6[r20] = r15
            r6[r21] = r13
            r6[r23] = r16
            r6[r22] = r16
            r33 = r5
            float[] r5 = new float[r9]
            r5[r8] = r7
            r5[r17] = r10
            r5[r18] = r15
            r5[r19] = r13
            r5[r20] = r7
            r5[r21] = r13
            r5[r23] = r16
            r5[r22] = r16
            r34 = r13
            float[][] r13 = new float[r9][]
            r13[r8] = r3
            r13[r17] = r4
            r13[r18] = r1
            r13[r19] = r11
            r13[r20] = r12
            r13[r21] = r2
            r13[r23] = r6
            r13[r22] = r5
            switch(r39) {
                case 0: goto L_0x01b3;
                case 1: goto L_0x01a2;
                case 2: goto L_0x0190;
                case 3: goto L_0x017a;
                case 4: goto L_0x016b;
                case 5: goto L_0x015c;
                case 6: goto L_0x0147;
                case 7: goto L_0x013c;
                case 8: goto L_0x0131;
                case 9: goto L_0x011c;
                case 10: goto L_0x0116;
                case 11: goto L_0x0110;
                default: goto L_0x0102;
            }
        L_0x0102:
            r4 = r37
            r3 = r30
            r2 = r31
            r15 = r32
            r1 = r33
        L_0x010c:
            r5 = r34
            goto L_0x01c9
        L_0x0110:
            r1 = r13[r22]
            r0.o(r1)
            goto L_0x0102
        L_0x0116:
            r1 = r13[r23]
            r0.o(r1)
            goto L_0x0102
        L_0x011c:
            r1 = r33
            r14.set(r7, r10, r15, r1)
            android.graphics.Canvas r2 = r0.f1082d
            r3 = r30
            android.graphics.Paint r4 = r3.f1063j
            r2.drawRect(r14, r4)
        L_0x012a:
            r4 = r37
            r2 = r31
            r15 = r32
            goto L_0x010c
        L_0x0131:
            r3 = r30
            r1 = r33
            r2 = 5
            r4 = r13[r2]
            r0.o(r4)
            goto L_0x012a
        L_0x013c:
            r3 = r30
            r1 = r33
            r2 = 4
            r4 = r13[r2]
            r0.o(r4)
            goto L_0x012a
        L_0x0147:
            r3 = r30
            r2 = r31
            r15 = r32
            r1 = r33
            r14.set(r2, r1, r7, r15)
            android.graphics.Canvas r4 = r0.f1082d
            android.graphics.Paint r5 = r3.f1063j
            r4.drawRect(r14, r5)
        L_0x0159:
            r4 = r37
            goto L_0x010c
        L_0x015c:
            r3 = r30
            r2 = r31
            r15 = r32
            r1 = r33
            r4 = 3
            r5 = r13[r4]
            r0.o(r5)
            goto L_0x0159
        L_0x016b:
            r3 = r30
            r2 = r31
            r15 = r32
            r1 = r33
            r4 = 2
            r5 = r13[r4]
            r0.o(r5)
            goto L_0x0159
        L_0x017a:
            r4 = r37
            r3 = r30
            r2 = r31
            r15 = r32
            r1 = r33
            r14.set(r4, r10, r2, r1)
            android.graphics.Canvas r5 = r0.f1082d
            android.graphics.Paint r6 = r3.f1063j
            r5.drawRect(r14, r6)
            goto L_0x010c
        L_0x0190:
            r4 = r37
            r3 = r30
            r2 = r31
            r15 = r32
            r1 = r33
            r5 = 1
            r6 = r13[r5]
            r0.o(r6)
            goto L_0x010c
        L_0x01a2:
            r4 = r37
            r3 = r30
            r2 = r31
            r15 = r32
            r1 = r33
            r5 = r13[r8]
            r0.o(r5)
            goto L_0x010c
        L_0x01b3:
            r4 = r37
            r3 = r30
            r2 = r31
            r15 = r32
            r1 = r33
            r5 = r34
            r14.set(r2, r5, r7, r10)
            android.graphics.Canvas r6 = r0.f1082d
            android.graphics.Paint r11 = r3.f1063j
            r6.drawRect(r14, r11)
        L_0x01c9:
            android.graphics.RectF r6 = new android.graphics.RectF
            float r12 = r4 + r38
            float r11 = r5 + r38
            r6.<init>(r4, r5, r12, r11)
            android.graphics.Canvas r13 = r0.f1082d
            android.graphics.Paint r14 = r3.f1062i
            r13.drawRect(r6, r14)
            android.graphics.Canvas r6 = r0.f1082d
            android.graphics.Paint r13 = r3.f1062i
            r16 = r6
            r17 = r4
            r18 = r5
            r19 = r2
            r20 = r10
            r21 = r13
            r16.drawLine(r17, r18, r19, r20, r21)
            android.graphics.Canvas r6 = r0.f1082d
            android.graphics.Paint r13 = r3.f1062i
            r16 = r6
            r18 = r11
            r20 = r1
            r21 = r13
            r16.drawLine(r17, r18, r19, r20, r21)
            android.graphics.Canvas r6 = r0.f1082d
            android.graphics.Paint r13 = r3.f1062i
            r24 = r6
            r25 = r7
            r26 = r1
            r27 = r12
            r28 = r11
            r29 = r13
            r24.drawLine(r25, r26, r27, r28, r29)
            android.graphics.Canvas r6 = r0.f1082d
            android.graphics.Paint r11 = r3.f1062i
            r16 = r6
            r17 = r12
            r18 = r5
            r19 = r7
            r20 = r10
            r21 = r11
            r16.drawLine(r17, r18, r19, r20, r21)
            android.graphics.RectF r6 = new android.graphics.RectF
            r6.<init>(r2, r5, r7, r10)
            android.graphics.Canvas r11 = r0.f1082d
            android.graphics.Paint r13 = r3.f1062i
            r11.drawRect(r6, r13)
            r8 = r40[r8]
            r0.b(r8, r6)
            r6 = 1
            r6 = r40[r6]
            r8 = r36
            r0.j(r4, r5, r8, r6)
            r6 = 2
            r6 = r40[r6]
            r0.m(r4, r5, r8, r6)
            android.graphics.RectF r6 = new android.graphics.RectF
            r6.<init>(r4, r10, r2, r1)
            android.graphics.Canvas r11 = r0.f1082d
            android.graphics.Paint r13 = r3.f1062i
            r11.drawRect(r6, r13)
            r11 = 3
            r11 = r40[r11]
            r0.b(r11, r6)
            r6 = 4
            r6 = r40[r6]
            r0.l(r2, r1, r8, r6)
            r6 = 5
            r6 = r40[r6]
            r0.k(r4, r1, r8, r6)
            android.graphics.RectF r4 = new android.graphics.RectF
            r4.<init>(r2, r1, r7, r15)
            android.graphics.Canvas r2 = r0.f1082d
            android.graphics.Paint r6 = r3.f1062i
            r2.drawRect(r4, r6)
            r2 = 6
            r2 = r40[r2]
            r0.b(r2, r4)
            r2 = 7
            r2 = r40[r2]
            r0.m(r7, r1, r8, r2)
            r2 = r40[r9]
            r0.j(r7, r1, r8, r2)
            android.graphics.RectF r2 = new android.graphics.RectF
            r2.<init>(r7, r10, r12, r1)
            android.graphics.Canvas r1 = r0.f1082d
            android.graphics.Paint r3 = r3.f1062i
            r1.drawRect(r2, r3)
            r1 = 9
            r1 = r40[r1]
            r0.b(r1, r2)
            r1 = 10
            r1 = r40[r1]
            r0.k(r7, r5, r8, r1)
            r1 = 11
            r1 = r40[r1]
            r0.l(r12, r5, r8, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.C0056t.c(int, int, float, int, java.lang.String[]):void");
    }

    public final void d(int i2, int i3, float f2, int i4, String[] strArr) {
        C0053s sVar = this.f1081c;
        int i5 = i2 + sVar.f1057c;
        int i6 = i3 + sVar.f1058d;
        int i7 = (int) (f2 / 2.0f);
        int i8 = (int) ((f2 * 2.0f) / 4.0f);
        this.g.getClass();
        int J02 = m.J0(i4 - sVar.f1074v.f317a, 12);
        float f3 = (float) (i5 + i7);
        float f4 = (float) i6;
        float f5 = (float) i5;
        float f6 = (((float) (i7 * 3)) / 2.0f) + f5;
        float f7 = (float) i8;
        float f8 = f7 / 2.0f;
        float f9 = f4 + f8;
        float f10 = (float) (i6 + i8);
        float f11 = (float) i7;
        float f12 = f11 / 2.0f;
        float f13 = f12 + f5;
        float f14 = f11;
        float f15 = f7;
        float[] fArr = {f3, f4, f6, f9, f3, f10, f13, f9};
        C0053s sVar2 = sVar;
        float[] fArr2 = {f5, f4, f3, f4, f13, f9, -1.0f, -1.0f};
        float f16 = (((float) (i8 * 3)) / 2.0f) + f4;
        int i9 = J02;
        float[] fArr3 = {f5, f4, f5 + f8, f9, f5, f10, -1.0f, -1.0f};
        int i10 = (i8 * 2) + i6;
        int i11 = i6;
        float f17 = (float) i10;
        int i12 = i10;
        float[] fArr4 = {f13, f9, f3, f10, f13, f16, f5, f10};
        float[] fArr5 = {f5, f10, f13, f16, f5, f17, -1.0f, -1.0f};
        float[] fArr6 = {f5, f17, f13, f16, f3, f17, -1.0f, -1.0f};
        float f18 = f5;
        float[] fArr7 = {f3, f10, f6, f16, f3, f17, f13, f16};
        int i13 = (i7 * 2) + i5;
        float f19 = f13;
        float f20 = (float) i13;
        int i14 = i13;
        float f21 = f17;
        int i15 = i8;
        float f22 = f16;
        float f23 = f6;
        float[][] fArr8 = {fArr, fArr2, fArr3, fArr4, fArr5, fArr6, fArr7, new float[]{f3, f17, f6, f16, f20, f17, -1.0f, -1.0f}, new float[]{f20, f17, f6, f16, f20, f10, -1.0f, -1.0f}, new float[]{f6, f9, f20, f10, f6, f16, (float) (i5 + i8), f10}, new float[]{f20, f10, f6, f9, f20, f4, -1.0f, -1.0f}, new float[]{f3, f4, f20, f4, f6, f9, -1.0f, -1.0f}};
        o(fArr8[i9]);
        C0053s sVar3 = sVar2;
        this.f1082d.drawRect(new Rect(i5, i11, i14, i12), sVar3.f1062i);
        float f24 = f18;
        float f25 = f20;
        this.f1082d.drawLine(f24, f4, f25, f21, sVar3.f1062i);
        float f26 = f4;
        this.f1082d.drawLine(f24, f21, f25, f26, sVar3.f1062i);
        this.f1082d.drawLine(f24, f10, f3, f26, sVar3.f1062i);
        this.f1082d.drawLine(f3, f4, f20, f10, sVar3.f1062i);
        this.f1082d.drawLine(f20, f10, f3, f21, sVar3.f1062i);
        this.f1082d.drawLine(f3, f21, f18, f10, sVar3.f1062i);
        int i16 = sVar3.f1074v.f317a + 1;
        float f27 = (float) (i15 / i7);
        float s02 = f10 - ((((float) m.s0("12", sVar3.f1064k)) / 2.0f) * f27);
        this.f1082d.drawText(String.valueOf(i16), f3 - (((float) m.s0(String.valueOf(i16), sVar3.f1064k)) / 2.0f), s02, sVar3.f1064k);
        int i17 = (i16 % 12) + 1;
        this.f1082d.drawText(String.valueOf(i17), f19 - (((float) m.s0(String.valueOf(i17), sVar3.f1064k)) / 2.0f), f9 - ((((float) m.s0("12", sVar3.f1064k)) / 2.0f) * f27), sVar3.f1064k);
        int i18 = (i17 % 12) + 1;
        this.f1082d.drawText(String.valueOf(i18), (f19 - (((float) m.r0(String.valueOf(i18), sVar3.f1064k)) / 2.0f)) - ((float) m.s0(String.valueOf(i18), sVar3.f1064k)), (((float) m.r0("12", sVar3.f1064k)) / 2.0f) + f9, sVar3.f1064k);
        int i19 = (i18 % 12) + 1;
        this.f1082d.drawText(String.valueOf(i19), (f3 - (((float) m.r0(String.valueOf(i19), sVar3.f1064k)) / 2.0f)) - ((float) m.s0(String.valueOf(i19), sVar3.f1064k)), (((float) m.r0("12", sVar3.f1064k)) / 2.0f) + f10, sVar3.f1064k);
        int i20 = (i19 % 12) + 1;
        this.f1082d.drawText(String.valueOf(i20), (f19 - (((float) m.r0(String.valueOf(i20), sVar3.f1064k)) / 2.0f)) - ((float) m.s0(String.valueOf(i20), sVar3.f1064k)), (((float) m.r0("12", sVar3.f1064k)) / 2.0f) + f22, sVar3.f1064k);
        int i21 = (i20 % 12) + 1;
        this.f1082d.drawText(String.valueOf(i21), f19 - (((float) m.s0(String.valueOf(i21), sVar3.f1064k)) / 2.0f), ((((float) m.s0("12", sVar3.f1064k)) / 2.0f) * f27) + (((float) m.s0("12", sVar3.f1064k)) / 2.0f) + f22, sVar3.f1064k);
        int i22 = (i21 % 12) + 1;
        float s03 = ((((float) m.s0("12", sVar3.f1064k)) / 2.0f) * f27) + (((float) m.s0("12", sVar3.f1064k)) / 2.0f) + f10;
        this.f1082d.drawText(String.valueOf(i22), f3 - (((float) m.s0(String.valueOf(i22), sVar3.f1064k)) / 2.0f), s03, sVar3.f1064k);
        int i23 = (i22 % 12) + 1;
        float s04 = ((((float) m.s0("12", sVar3.f1064k)) / 2.0f) * f27) + (((float) m.s0("12", sVar3.f1064k)) / 2.0f) + f22;
        this.f1082d.drawText(String.valueOf(i23), f23 - (((float) m.s0(String.valueOf(i23), sVar3.f1064k)) / 2.0f), s04, sVar3.f1064k);
        int i24 = (i23 % 12) + 1;
        this.f1082d.drawText(String.valueOf(i24), (((float) m.r0(String.valueOf(i24), sVar3.f1064k)) / 2.0f) + f23, (((float) m.r0("12", sVar3.f1064k)) / 2.0f) + f22, sVar3.f1064k);
        int i25 = (i24 % 12) + 1;
        this.f1082d.drawText(String.valueOf(i25), (((float) m.r0(String.valueOf(i25), sVar3.f1064k)) / 2.0f) + f3, (((float) m.r0("12", sVar3.f1064k)) / 2.0f) + f10, sVar3.f1064k);
        int i26 = (i25 % 12) + 1;
        this.f1082d.drawText(String.valueOf(i26), (((float) m.r0(String.valueOf(i26), sVar3.f1064k)) / 2.0f) + f23, (((float) m.r0("12", sVar3.f1064k)) / 2.0f) + f9, sVar3.f1064k);
        int i27 = (i26 % 12) + 1;
        this.f1082d.drawText(String.valueOf(i27), f23 - (((float) m.s0(String.valueOf(i27), sVar3.f1064k)) / 2.0f), f9 - ((((float) m.s0("12", sVar3.f1064k)) / 2.0f) * f27), sVar3.f1064k);
        int i28 = sVar3.f1074v.f317a;
        float f28 = f15;
        f(f3, f4, f28, strArr[i28]);
        int J03 = m.J0(i28 + 1, 12);
        float f29 = f3;
        float f30 = f4;
        float f31 = f18;
        float f32 = f10;
        float f33 = f14;
        float f34 = f8;
        e(strArr[J03], f18, f30, f14, f34);
        int J04 = m.J0(J03 + 1, 12);
        g(f31, f30, f28, strArr[J04]);
        int J05 = m.J0(J04 + 1, 12);
        f(f19, f9, f28, strArr[J05]);
        int J06 = m.J0(J05 + 1, 12);
        g(f31, f32, f28, strArr[J06]);
        int J07 = m.J0(J06 + 1, 12);
        float f35 = f21;
        float f36 = f33;
        i(strArr[J07], f31, f35, f36, f34);
        int J08 = m.J0(J07 + 1, 12);
        f(f29, f32, f28, strArr[J08]);
        int J09 = m.J0(J08 + 1, 12);
        i(strArr[J09], f29, f35, f36, f34);
        int J010 = m.J0(J09 + 1, 12);
        float f37 = (f33 * 2.0f) + f31;
        float f38 = f12;
        float f39 = f28;
        h(strArr[J010], f37, f32, f38, f39);
        int J011 = m.J0(J010 + 1, 12);
        f(f23, f9, f28, strArr[J011]);
        int J012 = m.J0(J011 + 1, 12);
        float f40 = f30;
        h(strArr[J012], f37, f40, f38, f39);
        e(strArr[m.J0(J012 + 1, 12)], f29, f40, f33, f8);
    }

    public final void e(String str, float f2, float f3, float f4, float f5) {
        TextPaint textPaint = this.f1081c.f1065l;
        float f6 = 0.5f / (f5 / f4);
        this.g.getClass();
        float r02 = ((float) m.r0("W", textPaint)) * 1.5f;
        float f7 = r02 * 2.0f;
        float s02 = (((f4 - (f7 * f6)) / 2.0f) + ((f6 * r02) + f2)) - (((float) m.s0(str, textPaint)) / 2.0f);
        Canvas canvas = this.f1082d;
        canvas.drawText(str, s02, ((f5 - f7) / 2.0f) + f3 + r02, textPaint);
    }

    public final void f(float f2, float f3, float f4, String str) {
        TextPaint textPaint = this.f1081c.f1065l;
        this.g.getClass();
        float s02 = f2 - (((float) m.s0(str, textPaint)) / 2.0f);
        Canvas canvas = this.f1082d;
        canvas.drawText(str, s02, (f4 / 2.0f) + ((((float) m.r0("W", textPaint)) * 1.5f) / 2.0f) + f3, textPaint);
    }

    public final void g(float f2, float f3, float f4, String str) {
        C0053s sVar = this.f1081c;
        TextPaint textPaint = sVar.f1065l;
        this.g.getClass();
        float f5 = f2 + ((float) sVar.f1057c);
        Canvas canvas = this.f1082d;
        canvas.drawText(str, f5, (f4 / 2.0f) + (((float) m.r0("W", textPaint)) / 2.0f) + f3, textPaint);
    }

    public final void h(String str, float f2, float f3, float f4, float f5) {
        C0053s sVar = this.f1081c;
        TextPaint textPaint = sVar.f1065l;
        this.g.getClass();
        float s02 = ((f2 - ((float) sVar.f1057c)) - (f4 / 4.0f)) - (((float) m.s0(str, textPaint)) / 2.0f);
        Canvas canvas = this.f1082d;
        canvas.drawText(str, s02, (f5 / 2.0f) + (((float) m.r0("W", textPaint)) / 2.0f) + f3, textPaint);
    }

    public final void i(String str, float f2, float f3, float f4, float f5) {
        TextPaint textPaint = this.f1081c.f1065l;
        float f6 = 0.5f / (f5 / f4);
        this.g.getClass();
        float r02 = ((float) m.r0("W", textPaint)) * 1.5f;
        float f7 = r02 * 2.0f;
        float s02 = (((f4 - (f7 * f6)) / 2.0f) + ((f6 * r02) + f2)) - (((float) m.s0(str, textPaint)) / 2.0f);
        this.f1082d.drawText(str, s02, (f3 - (r02 / 2.0f)) - ((f5 - f7) / 2.0f), textPaint);
    }

    public final void j(float f2, float f3, float f4, String str) {
        TextPaint textPaint = this.f1081c.f1065l;
        this.g.getClass();
        float r02 = ((float) m.r0("W", textPaint)) / 2.0f;
        this.f1082d.drawText(str, (((f4 * 2.0f) / 3.0f) + f2) - (((float) m.s0(str, textPaint)) / 2.0f), r02 + (f4 / 3.0f) + f3, textPaint);
    }

    public final void k(float f2, float f3, float f4, String str) {
        TextPaint textPaint = this.f1081c.f1065l;
        this.g.getClass();
        float f5 = (f4 * 2.0f) / 3.0f;
        float s02 = (f2 + f5) - (((float) m.s0(str, textPaint)) / 2.0f);
        this.f1082d.drawText(str, s02, (((float) m.r0("W", textPaint)) / 2.0f) + f3 + f5, textPaint);
    }

    public final void l(float f2, float f3, float f4, String str) {
        TextPaint textPaint = this.f1081c.f1065l;
        this.g.getClass();
        float r02 = ((float) m.r0("W", textPaint)) / 2.0f;
        float s02 = (f2 - ((f4 * 2.0f) / 3.0f)) - (((float) m.s0(str, textPaint)) / 2.0f);
        this.f1082d.drawText(str, s02, r02 + (f4 / 3.0f) + f3, textPaint);
    }

    public final void m(float f2, float f3, float f4, String str) {
        TextPaint textPaint = this.f1081c.f1065l;
        this.g.getClass();
        float r02 = ((float) m.r0("W", textPaint)) / 2.0f;
        float s02 = ((f4 / 3.0f) + f2) - (((float) m.s0(str, textPaint)) / 2.0f);
        this.f1082d.drawText(str, s02, r02 + ((f4 * 2.0f) / 3.0f) + f3, textPaint);
    }

    public final void n(int i2, int i3, float f2, int i4, String[] strArr) {
        C0053s sVar = this.f1081c;
        int i5 = (int) (f2 / 4.0f);
        int i6 = sVar.f1057c + i5 + i2;
        int i7 = i3 + sVar.f1058d;
        Rect rect = new Rect();
        for (int i8 = 0; i8 < 12; i8++) {
            int i9 = i6 + i5;
            int i10 = i7 + i5;
            rect.set(i6, i7, i9, i10);
            this.f1082d.drawRect(rect, sVar.f1062i);
            if (i4 == i8) {
                this.f1082d.drawRect(rect, sVar.f1063j);
            }
            a(false, strArr[i8], rect);
            if (i8 < 2) {
                i6 = i9;
            } else if (i8 < 5) {
                i7 = i10;
            } else if (i8 < 8) {
                i6 -= i5;
            } else {
                i7 -= i5;
            }
        }
    }

    public final void o(float[] fArr) {
        Path path = new Path();
        path.moveTo(fArr[0], fArr[1]);
        path.lineTo(fArr[2], fArr[3]);
        path.lineTo(fArr[4], fArr[5]);
        float f2 = fArr[6];
        if (f2 != -1.0f) {
            path.lineTo(f2, fArr[7]);
        }
        path.lineTo(fArr[0], fArr[1]);
        this.f1082d.drawPath(path, this.f1081c.f1063j);
    }

    /* JADX WARNING: Removed duplicated region for block: B:102:0x0af8  */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x0b23  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x0ba5  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x0bc5  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x0c71  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x0c96  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x0d19  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x0d3d  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x016a  */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x0dbf  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x0ddf  */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x0e8a  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0191  */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x0eaf  */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x0f32  */
    /* JADX WARNING: Removed duplicated region for block: B:149:0x0f56  */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x0fd6  */
    /* JADX WARNING: Removed duplicated region for block: B:156:0x0ff6  */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x10a2  */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x10c7  */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x114a  */
    /* JADX WARNING: Removed duplicated region for block: B:172:0x116e  */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x11ee  */
    /* JADX WARNING: Removed duplicated region for block: B:179:0x120e  */
    /* JADX WARNING: Removed duplicated region for block: B:185:0x12ba  */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x12df  */
    /* JADX WARNING: Removed duplicated region for block: B:193:0x1362  */
    /* JADX WARNING: Removed duplicated region for block: B:195:0x1386  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x023f  */
    /* JADX WARNING: Removed duplicated region for block: B:201:0x1406  */
    /* JADX WARNING: Removed duplicated region for block: B:202:0x1426  */
    /* JADX WARNING: Removed duplicated region for block: B:208:0x14d2  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0275  */
    /* JADX WARNING: Removed duplicated region for block: B:210:0x14f7  */
    /* JADX WARNING: Removed duplicated region for block: B:216:0x157a  */
    /* JADX WARNING: Removed duplicated region for block: B:218:0x159e  */
    /* JADX WARNING: Removed duplicated region for block: B:224:0x161e  */
    /* JADX WARNING: Removed duplicated region for block: B:225:0x163e  */
    /* JADX WARNING: Removed duplicated region for block: B:231:0x16eb  */
    /* JADX WARNING: Removed duplicated region for block: B:232:0x170c  */
    /* JADX WARNING: Removed duplicated region for block: B:238:0x178c  */
    /* JADX WARNING: Removed duplicated region for block: B:239:0x17ad  */
    /* JADX WARNING: Removed duplicated region for block: B:245:0x182a  */
    /* JADX WARNING: Removed duplicated region for block: B:246:0x184a  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x032e  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0354  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x03fa  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0421  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x04c8  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x04f0  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x05a1  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x05c5  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x066d  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0692  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0738  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x075d  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x0a40  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0a6e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onDraw(android.graphics.Canvas r30) {
        /*
            r29 = this;
            r6 = r29
            super.onDraw(r30)
            r0 = r30
            r6.f1082d = r0
            C0.m r0 = r6.g
            java.lang.String r1 = "CHART_STYLE"
            int r7 = r0.d0(r1)
            int r0 = r0.k0()
            float r0 = (float) r0
            r8 = 1077936128(0x40400000, float:3.0)
            float r0 = r0 / r8
            H0.s r9 = r6.f1081c
            int r1 = r9.f1057c
            float r1 = (float) r1
            float r10 = r0 - r1
            android.graphics.Rect r11 = new android.graphics.Rect
            r11.<init>()
            java.lang.String r0 = r6.f1084i
            java.lang.String r1 = "SUMMARY"
            boolean r1 = r0.equalsIgnoreCase(r1)
            H0.b r12 = r6.f1083f
            r16 = 3
            r17 = 0
            r18 = 0
            java.lang.String r4 = " "
            r19 = 4616189618054758400(0x4010000000000000, double:4.0)
            r2 = 2
            r13 = 1
            r14 = 0
            if (r1 == 0) goto L_0x07b4
            android.text.TextPaint r0 = r9.f1066m
            int r1 = r12.f732r
            float r1 = (float) r1
            r0.setTextSize(r1)
            android.text.TextPaint r0 = r9.f1066m
            int r1 = r12.f724i
            float r1 = (float) r1
            r21 = 1069547520(0x3fc00000, float:1.5)
            float r1 = r1 * r21
            r0.setTextSize(r1)
            android.content.res.Resources r0 = r29.getResources()
            r1 = 2131886820(0x7f1202e4, float:1.940823E38)
            java.lang.String r0 = r0.getString(r1)
            android.text.TextPaint r1 = r9.f1066m
            int r1 = C0.m.r0(r0, r1)
            float r1 = (float) r1
            float r3 = r1 + r18
            int r3 = (int) r3
            int r5 = r9.f1057c
            int r5 = r5 + r3
            r9.f1058d = r5
            android.text.TextPaint r5 = r9.f1065l
            int r15 = r12.f723h
            int r15 = r15 * r2
            float r15 = (float) r15
            r5.setTextSize(r15)
            android.text.TextPaint r5 = r9.f1064k
            float r15 = r9.f1060f
            r5.setTextSize(r15)
            r15 = 1073741824(0x40000000, float:2.0)
            if (r7 != r13) goto L_0x00b3
            int r5 = r9.f1057c
            int r2 = r9.f1058d
            float r2 = (float) r2
            float r2 = r2 * r21
            int r2 = (int) r2
            float r18 = r10 * r15
            float r8 = (float) r5
            float r8 = r18 - r8
            int r8 = (int) r8
            r11.set(r5, r2, r8, r3)
            r6.a(r13, r0, r11)
            int r2 = r9.f1058d
            H.i r0 = r9.n
            int r5 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r8 = r0
            java.lang.String[] r8 = (java.lang.String[]) r8
            r0 = r29
            r24 = r1
            r1 = r14
            r14 = 2
            r13 = r3
            r3 = r18
            r25 = r4
            r4 = r5
            r5 = r8
            r0.d(r1, r2, r3, r4, r5)
        L_0x00af:
            r8 = r24
            r0 = 0
            goto L_0x0114
        L_0x00b3:
            r24 = r1
            r14 = r2
            r13 = r3
            r25 = r4
            if (r7 != r14) goto L_0x00e3
            int r1 = r9.f1057c
            int r2 = r9.f1058d
            float r2 = (float) r2
            float r2 = r2 * r21
            int r2 = (int) r2
            float r3 = r10 * r15
            float r4 = (float) r1
            float r4 = r3 - r4
            int r4 = (int) r4
            r11.set(r1, r2, r4, r13)
            r1 = 1
            r6.a(r1, r0, r11)
            int r2 = r9.f1058d
            H.i r0 = r9.n
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r8 = 0
            r1 = r8
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x00af
        L_0x00e3:
            float r1 = r10 / r15
            int r1 = (int) r1
            int r2 = r9.f1058d
            r8 = r24
            int r3 = (int) r8
            int r2 = r2 + r3
            int r3 = r2 + r1
            r4 = 1077936128(0x40400000, float:3.0)
            float r5 = r10 * r4
            float r5 = r5 / r15
            int r4 = (int) r5
            int r2 = r2 + r4
            r11.set(r1, r3, r4, r2)
            r1 = 1
            r6.a(r1, r0, r11)
            int r2 = r9.f1058d
            float r3 = r10 * r15
            H.i r0 = r9.n
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r18 = 0
            r1 = r18
            r0.n(r1, r2, r3, r4, r5)
            r0 = r18
        L_0x0114:
            float r5 = (float) r0
            float r15 = r15 * r10
            int r0 = r9.f1057c
            float r0 = (float) r0
            float r15 = r15 + r0
            float r15 = r15 + r5
            int r15 = (int) r15
            android.text.TextPaint r0 = r9.f1066m
            int r1 = r12.f723h
            float r1 = (float) r1
            r0.setTextSize(r1)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            android.content.res.Resources r1 = r29.getResources()
            r4 = 2131886175(0x7f12005f, float:1.9406921E38)
            java.lang.String r1 = r1.getString(r4)
            r0.append(r1)
            r3 = r25
            r0.append(r3)
            android.content.res.Resources r1 = r29.getResources()
            r2 = 2131886439(0x7f120167, float:1.9407457E38)
            java.lang.String r1 = r1.getString(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            int r1 = r9.f1057c
            int r1 = r1 + r13
            r9.f1058d = r1
            android.text.TextPaint r1 = r9.f1065l
            int r2 = r12.f723h
            float r2 = (float) r2
            r1.setTextSize(r2)
            android.text.TextPaint r1 = r9.f1064k
            int r2 = r12.f724i
            int r2 = r2 * r14
            int r4 = r12.f723h
            int r2 = r2 - r4
            float r2 = (float) r2
            r1.setTextSize(r2)
            r1 = 1
            if (r7 != r1) goto L_0x0191
            int r2 = r9.f1057c
            int r4 = r15 + r2
            float r14 = (float) r15
            float r14 = r14 + r10
            float r1 = (float) r2
            float r14 = r14 - r1
            int r1 = (int) r14
            r11.set(r4, r2, r1, r13)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1074v
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r14 = r0
            java.lang.String[] r14 = (java.lang.String[]) r14
            r0 = r29
            r1 = r15
            r2 = 0
            r26 = r3
            r3 = r10
            r18 = r5
            r5 = r14
            r0.d(r1, r2, r3, r4, r5)
            goto L_0x01e9
        L_0x0191:
            r26 = r3
            r18 = r5
            r1 = r14
            if (r7 != r1) goto L_0x01ba
            int r1 = r9.f1057c
            int r2 = r15 + r1
            float r3 = (float) r15
            float r3 = r3 + r10
            float r4 = (float) r1
            float r3 = r3 - r4
            int r3 = (int) r3
            r11.set(r2, r1, r3, r13)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1074v
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r1 = r15
            r2 = 0
            r3 = r10
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x01e9
        L_0x01ba:
            int r1 = r9.f1057c
            int r2 = r15 + r1
            double r3 = (double) r10
            double r3 = r3 / r19
            int r3 = (int) r3
            int r2 = r2 + r3
            int r4 = (int) r8
            int r1 = r1 + r4
            int r3 = r3 + r1
            r4 = 1077936128(0x40400000, float:3.0)
            float r5 = r10 * r4
            double r4 = (double) r5
            double r4 = r4 / r19
            int r4 = (int) r4
            int r5 = r15 + r4
            int r1 = r1 + r4
            r11.set(r2, r3, r5, r1)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1074v
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r1 = r15
            r2 = 0
            r3 = r10
            r0.n(r1, r2, r3, r4, r5)
        L_0x01e9:
            int r0 = r9.f1058d
            float r0 = (float) r0
            float r0 = r0 + r10
            int r1 = r9.f1057c
            float r1 = (float) r1
            float r0 = r0 + r1
            float r0 = r0 + r18
            int r14 = (int) r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            android.content.res.Resources r1 = r29.getResources()
            r5 = 2131886175(0x7f12005f, float:1.9406921E38)
            java.lang.String r1 = r1.getString(r5)
            r0.append(r1)
            r4 = r26
            r0.append(r4)
            android.content.res.Resources r1 = r29.getResources()
            r3 = 2130903151(0x7f03006f, float:1.7413112E38)
            java.lang.String[] r1 = r1.getStringArray(r3)
            r1 = r1[r17]
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            int r1 = r9.f1057c
            int r1 = r1 + r13
            r9.f1058d = r1
            android.text.TextPaint r1 = r9.f1065l
            int r2 = r12.f723h
            float r2 = (float) r2
            r1.setTextSize(r2)
            android.text.TextPaint r1 = r9.f1064k
            int r2 = r12.f724i
            r17 = 2
            int r2 = r2 * 2
            int r3 = r12.f723h
            int r2 = r2 - r3
            float r2 = (float) r2
            r1.setTextSize(r2)
            r1 = 1
            if (r7 != r1) goto L_0x0275
            int r1 = r9.f1057c
            int r2 = r15 + r1
            float r3 = (float) r15
            float r3 = r3 + r10
            float r1 = (float) r1
            float r3 = r3 - r1
            int r1 = (int) r3
            float r3 = (float) r14
            float r3 = r3 + r8
            int r3 = (int) r3
            r11.set(r2, r14, r1, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1067o
            int r3 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r17 = r0
            java.lang.String[] r17 = (java.lang.String[]) r17
            r0 = r29
            r1 = r15
            r2 = r14
            r21 = r3
            r15 = 2130903151(0x7f03006f, float:1.7413112E38)
            r3 = r10
            r22 = r12
            r12 = r4
            r4 = r21
            r21 = r13
            r13 = r5
            r5 = r17
            r0.d(r1, r2, r3, r4, r5)
            goto L_0x02db
        L_0x0275:
            r22 = r12
            r21 = r13
            r1 = 2
            r12 = r4
            r13 = r5
            r5 = 2130903151(0x7f03006f, float:1.7413112E38)
            if (r7 != r1) goto L_0x02aa
            int r1 = r9.f1057c
            int r2 = r15 + r1
            float r3 = (float) r15
            float r3 = r3 + r10
            float r1 = (float) r1
            float r3 = r3 - r1
            int r1 = (int) r3
            float r3 = (float) r14
            float r3 = r3 + r8
            int r3 = (int) r3
            r11.set(r2, r14, r1, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1067o
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r17 = r0
            java.lang.String[] r17 = (java.lang.String[]) r17
            r0 = r29
            r1 = r15
            r2 = r14
            r3 = r10
            r15 = r5
            r5 = r17
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x02db
        L_0x02aa:
            int r1 = r9.f1057c
            int r1 = r1 + r15
            double r2 = (double) r10
            double r2 = r2 / r19
            int r2 = (int) r2
            int r1 = r1 + r2
            int r3 = (int) r8
            int r3 = r3 + r14
            int r2 = r2 + r3
            r4 = 1077936128(0x40400000, float:3.0)
            float r5 = r10 * r4
            double r4 = (double) r5
            double r4 = r4 / r19
            int r4 = (int) r4
            int r5 = r15 + r4
            int r3 = r3 + r4
            r11.set(r1, r2, r5, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1067o
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r1 = r15
            r2 = r14
            r3 = r10
            r15 = 2130903151(0x7f03006f, float:1.7413112E38)
            r0.n(r1, r2, r3, r4, r5)
        L_0x02db:
            float r0 = (float) r14
            int r1 = r9.f1058d
            float r1 = (float) r1
            float r1 = r1 + r10
            int r2 = r9.f1057c
            float r3 = (float) r2
            float r1 = r1 + r3
            float r1 = r1 + r0
            int r0 = (int) r1
            int r14 = r0 + r2
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            android.content.res.Resources r1 = r29.getResources()
            java.lang.String r1 = r1.getString(r13)
            r0.append(r1)
            r0.append(r12)
            android.content.res.Resources r1 = r29.getResources()
            java.lang.String[] r1 = r1.getStringArray(r15)
            r2 = 1
            r1 = r1[r2]
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            int r1 = r9.f1057c
            int r3 = r21 + r1
            r9.f1058d = r3
            android.text.TextPaint r1 = r9.f1065l
            r5 = r22
            int r2 = r5.f723h
            float r2 = (float) r2
            r1.setTextSize(r2)
            android.text.TextPaint r1 = r9.f1064k
            int r2 = r5.f724i
            r3 = 2
            int r2 = r2 * r3
            int r3 = r5.f723h
            int r2 = r2 - r3
            float r2 = (float) r2
            r1.setTextSize(r2)
            r1 = 0
            r2 = 1
            if (r7 != r2) goto L_0x0354
            int r3 = r9.f1057c
            float r4 = r18 + r10
            float r15 = (float) r3
            float r4 = r4 - r15
            int r4 = (int) r4
            float r15 = (float) r14
            float r15 = r15 + r8
            int r15 = (int) r15
            r11.set(r3, r14, r4, r15)
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1068p
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r15 = r0
            java.lang.String[] r15 = (java.lang.String[]) r15
            r0 = r29
            r2 = r14
            r3 = r10
            r27 = r5
            r5 = r15
            r0.d(r1, r2, r3, r4, r5)
        L_0x0351:
            r17 = r14
            goto L_0x03a8
        L_0x0354:
            r27 = r5
            r2 = 2
            if (r7 != r2) goto L_0x037b
            int r2 = r9.f1057c
            float r5 = r18 + r10
            float r3 = (float) r2
            float r5 = r5 - r3
            int r3 = (int) r5
            float r4 = (float) r14
            float r4 = r4 + r8
            int r4 = (int) r4
            r11.set(r2, r14, r3, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1068p
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r2 = r14
            r3 = r10
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x0351
        L_0x037b:
            int r2 = r9.f1057c
            double r3 = (double) r10
            double r3 = r3 / r19
            int r3 = (int) r3
            int r2 = r2 + r3
            int r4 = (int) r8
            int r4 = r4 + r14
            int r3 = r3 + r4
            r5 = 1077936128(0x40400000, float:3.0)
            float r15 = r10 * r5
            r17 = r14
            double r13 = (double) r15
            double r13 = r13 / r19
            int r5 = (int) r13
            int r4 = r4 + r5
            r11.set(r2, r3, r5, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1068p
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r2 = r17
            r3 = r10
            r0.n(r1, r2, r3, r4, r5)
        L_0x03a8:
            int r0 = r9.f1057c
            float r0 = (float) r0
            float r0 = r0 + r10
            float r0 = r0 + r18
            int r13 = (int) r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            android.content.res.Resources r1 = r29.getResources()
            r2 = 2131886175(0x7f12005f, float:1.9406921E38)
            java.lang.String r1 = r1.getString(r2)
            r0.append(r1)
            r0.append(r12)
            android.content.res.Resources r1 = r29.getResources()
            r2 = 2130903151(0x7f03006f, float:1.7413112E38)
            java.lang.String[] r1 = r1.getStringArray(r2)
            r2 = 2
            r1 = r1[r2]
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            int r1 = r9.f1057c
            int r3 = r21 + r1
            r9.f1058d = r3
            android.text.TextPaint r1 = r9.f1065l
            r14 = r27
            int r2 = r14.f723h
            float r2 = (float) r2
            r1.setTextSize(r2)
            android.text.TextPaint r1 = r9.f1064k
            int r2 = r14.f724i
            r3 = 2
            int r2 = r2 * r3
            int r3 = r14.f723h
            int r2 = r2 - r3
            float r2 = (float) r2
            r1.setTextSize(r2)
            r1 = 1
            if (r7 != r1) goto L_0x0421
            int r1 = r9.f1057c
            int r2 = r13 + r1
            float r3 = (float) r13
            float r3 = r3 + r10
            float r1 = (float) r1
            float r3 = r3 - r1
            int r1 = (int) r3
            r15 = r17
            float r3 = (float) r15
            float r3 = r3 + r8
            int r3 = (int) r3
            r11.set(r2, r15, r1, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1069q
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r1 = r13
            r2 = r15
            r3 = r10
            r0.d(r1, r2, r3, r4, r5)
            goto L_0x0479
        L_0x0421:
            r15 = r17
            r1 = 2
            if (r7 != r1) goto L_0x044b
            int r1 = r9.f1057c
            int r2 = r13 + r1
            float r3 = (float) r13
            float r3 = r3 + r10
            float r1 = (float) r1
            float r3 = r3 - r1
            int r1 = (int) r3
            float r3 = (float) r15
            float r3 = r3 + r8
            int r3 = (int) r3
            r11.set(r2, r15, r1, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1069q
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r1 = r13
            r2 = r15
            r3 = r10
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x0479
        L_0x044b:
            int r1 = r9.f1057c
            int r1 = r1 + r13
            double r2 = (double) r10
            double r2 = r2 / r19
            int r2 = (int) r2
            int r1 = r1 + r2
            int r3 = (int) r8
            int r3 = r3 + r15
            int r2 = r2 + r3
            r4 = 1077936128(0x40400000, float:3.0)
            float r5 = r10 * r4
            double r4 = (double) r5
            double r4 = r4 / r19
            int r4 = (int) r4
            int r5 = r13 + r4
            int r3 = r3 + r4
            r11.set(r1, r2, r5, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1069q
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r1 = r13
            r2 = r15
            r3 = r10
            r0.n(r1, r2, r3, r4, r5)
        L_0x0479:
            float r0 = (float) r13
            int r1 = r9.f1057c
            float r1 = (float) r1
            float r1 = r1 + r10
            float r1 = r1 + r0
            int r1 = (int) r1
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            android.content.res.Resources r2 = r29.getResources()
            r3 = 2131886175(0x7f12005f, float:1.9406921E38)
            java.lang.String r2 = r2.getString(r3)
            r0.append(r2)
            r0.append(r12)
            android.content.res.Resources r2 = r29.getResources()
            r3 = 2130903151(0x7f03006f, float:1.7413112E38)
            java.lang.String[] r2 = r2.getStringArray(r3)
            r2 = r2[r16]
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            int r2 = r9.f1057c
            int r3 = r21 + r2
            r9.f1058d = r3
            android.text.TextPaint r2 = r9.f1065l
            int r3 = r14.f723h
            float r3 = (float) r3
            r2.setTextSize(r3)
            android.text.TextPaint r2 = r9.f1064k
            int r3 = r14.f724i
            r4 = 2
            int r3 = r3 * r4
            int r4 = r14.f723h
            int r3 = r3 - r4
            float r3 = (float) r3
            r2.setTextSize(r3)
            r2 = 1
            if (r7 != r2) goto L_0x04f0
            int r2 = r9.f1057c
            int r3 = r1 + r2
            float r4 = (float) r1
            float r4 = r4 + r10
            float r2 = (float) r2
            float r4 = r4 - r2
            int r2 = (int) r4
            float r4 = (float) r15
            float r4 = r4 + r8
            int r4 = (int) r4
            r11.set(r3, r15, r2, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1070r
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r2 = r15
            r3 = r10
            r0.d(r1, r2, r3, r4, r5)
        L_0x04eb:
            r22 = r7
            r24 = r8
            goto L_0x0548
        L_0x04f0:
            r2 = 2
            if (r7 != r2) goto L_0x0517
            int r2 = r9.f1057c
            int r3 = r1 + r2
            float r4 = (float) r1
            float r4 = r4 + r10
            float r2 = (float) r2
            float r4 = r4 - r2
            int r2 = (int) r4
            float r4 = (float) r15
            float r4 = r4 + r8
            int r4 = (int) r4
            r11.set(r3, r15, r2, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1070r
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r2 = r15
            r3 = r10
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x04eb
        L_0x0517:
            int r2 = r9.f1057c
            int r2 = r2 + r1
            double r3 = (double) r10
            double r3 = r3 / r19
            int r3 = (int) r3
            int r2 = r2 + r3
            int r4 = (int) r8
            int r4 = r4 + r15
            int r3 = r3 + r4
            r5 = 1077936128(0x40400000, float:3.0)
            float r13 = r10 * r5
            r22 = r7
            r24 = r8
            double r7 = (double) r13
            double r7 = r7 / r19
            int r5 = (int) r7
            int r7 = r1 + r5
            int r4 = r4 + r5
            r11.set(r2, r3, r7, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1070r
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r2 = r15
            r3 = r10
            r0.n(r1, r2, r3, r4, r5)
        L_0x0548:
            float r0 = (float) r15
            int r1 = r9.f1058d
            float r1 = (float) r1
            float r1 = r1 + r10
            int r2 = r9.f1057c
            float r3 = (float) r2
            float r1 = r1 + r3
            float r1 = r1 + r0
            int r0 = (int) r1
            int r7 = r0 + r2
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            android.content.res.Resources r1 = r29.getResources()
            r2 = 2131886175(0x7f12005f, float:1.9406921E38)
            java.lang.String r1 = r1.getString(r2)
            r0.append(r1)
            r0.append(r12)
            android.content.res.Resources r1 = r29.getResources()
            r2 = 2130903151(0x7f03006f, float:1.7413112E38)
            java.lang.String[] r1 = r1.getStringArray(r2)
            r2 = 4
            r1 = r1[r2]
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            int r1 = r9.f1057c
            int r3 = r21 + r1
            r9.f1058d = r3
            android.text.TextPaint r1 = r9.f1065l
            int r2 = r14.f723h
            float r2 = (float) r2
            r1.setTextSize(r2)
            android.text.TextPaint r1 = r9.f1064k
            int r2 = r14.f724i
            r3 = 2
            int r2 = r2 * r3
            int r3 = r14.f723h
            int r2 = r2 - r3
            float r2 = (float) r2
            r1.setTextSize(r2)
            r1 = 0
            r8 = r22
            r2 = 1
            if (r8 != r2) goto L_0x05c5
            int r3 = r9.f1057c
            float r5 = r18 + r10
            float r4 = (float) r3
            float r5 = r5 - r4
            int r4 = (int) r5
            float r5 = (float) r7
            float r5 = r5 + r24
            int r5 = (int) r5
            r11.set(r3, r7, r4, r5)
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1071s
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r2 = r7
            r3 = r10
            r0.d(r1, r2, r3, r4, r5)
        L_0x05c2:
            r13 = r24
            goto L_0x061d
        L_0x05c5:
            r2 = 2
            if (r8 != r2) goto L_0x05eb
            int r2 = r9.f1057c
            float r5 = r18 + r10
            float r3 = (float) r2
            float r5 = r5 - r3
            int r3 = (int) r5
            float r4 = (float) r7
            float r4 = r4 + r24
            int r4 = (int) r4
            r11.set(r2, r7, r3, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1071s
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r2 = r7
            r3 = r10
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x05c2
        L_0x05eb:
            int r2 = r9.f1057c
            double r3 = (double) r10
            double r3 = r3 / r19
            int r3 = (int) r3
            int r2 = r2 + r3
            r13 = r24
            int r4 = (int) r13
            int r4 = r4 + r7
            int r3 = r3 + r4
            r5 = 1077936128(0x40400000, float:3.0)
            float r15 = r10 * r5
            r16 = r2
            double r1 = (double) r15
            double r1 = r1 / r19
            int r1 = (int) r1
            int r4 = r4 + r1
            r2 = r16
            r11.set(r2, r3, r1, r4)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1071s
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r15 = r0
            java.lang.String[] r15 = (java.lang.String[]) r15
            r0 = r29
            r1 = 0
            r2 = r7
            r3 = r10
            r5 = r15
            r0.n(r1, r2, r3, r4, r5)
        L_0x061d:
            int r0 = r9.f1057c
            float r0 = (float) r0
            float r0 = r0 + r10
            float r0 = r0 + r18
            int r15 = (int) r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            android.content.res.Resources r1 = r29.getResources()
            r2 = 2131886175(0x7f12005f, float:1.9406921E38)
            java.lang.String r1 = r1.getString(r2)
            r0.append(r1)
            r0.append(r12)
            android.content.res.Resources r1 = r29.getResources()
            r2 = 2130903151(0x7f03006f, float:1.7413112E38)
            java.lang.String[] r1 = r1.getStringArray(r2)
            r2 = 5
            r1 = r1[r2]
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            int r1 = r9.f1057c
            int r3 = r21 + r1
            r9.f1058d = r3
            android.text.TextPaint r1 = r9.f1065l
            int r2 = r14.f723h
            float r2 = (float) r2
            r1.setTextSize(r2)
            android.text.TextPaint r1 = r9.f1064k
            int r2 = r14.f724i
            r3 = 2
            int r2 = r2 * r3
            int r3 = r14.f723h
            int r2 = r2 - r3
            float r2 = (float) r2
            r1.setTextSize(r2)
            r1 = 1
            if (r8 != r1) goto L_0x0692
            int r1 = r9.f1057c
            int r2 = r15 + r1
            float r3 = (float) r15
            float r3 = r3 + r10
            float r1 = (float) r1
            float r3 = r3 - r1
            int r1 = (int) r3
            float r3 = (float) r7
            float r3 = r3 + r13
            int r3 = (int) r3
            r11.set(r2, r7, r1, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1072t
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r1 = r15
            r2 = r7
            r3 = r10
            r0.d(r1, r2, r3, r4, r5)
            goto L_0x06e8
        L_0x0692:
            r1 = 2
            if (r8 != r1) goto L_0x06ba
            int r1 = r9.f1057c
            int r2 = r15 + r1
            float r3 = (float) r15
            float r3 = r3 + r10
            float r1 = (float) r1
            float r3 = r3 - r1
            int r1 = (int) r3
            float r3 = (float) r7
            float r3 = r3 + r13
            int r3 = (int) r3
            r11.set(r2, r7, r1, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1072t
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r1 = r15
            r2 = r7
            r3 = r10
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x06e8
        L_0x06ba:
            int r1 = r9.f1057c
            int r1 = r1 + r15
            double r2 = (double) r10
            double r2 = r2 / r19
            int r2 = (int) r2
            int r1 = r1 + r2
            int r3 = (int) r13
            int r3 = r3 + r7
            int r2 = r2 + r3
            r4 = 1077936128(0x40400000, float:3.0)
            float r5 = r10 * r4
            double r4 = (double) r5
            double r4 = r4 / r19
            int r4 = (int) r4
            int r5 = r15 + r4
            int r3 = r3 + r4
            r11.set(r1, r2, r5, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1072t
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r1 = r15
            r2 = r7
            r3 = r10
            r0.n(r1, r2, r3, r4, r5)
        L_0x06e8:
            float r0 = (float) r15
            int r1 = r9.f1057c
            float r1 = (float) r1
            float r1 = r1 + r10
            float r1 = r1 + r0
            int r1 = (int) r1
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            android.content.res.Resources r2 = r29.getResources()
            r3 = 2131886175(0x7f12005f, float:1.9406921E38)
            java.lang.String r2 = r2.getString(r3)
            r0.append(r2)
            r0.append(r12)
            android.content.res.Resources r2 = r29.getResources()
            r3 = 2130903151(0x7f03006f, float:1.7413112E38)
            java.lang.String[] r2 = r2.getStringArray(r3)
            r3 = 6
            r2 = r2[r3]
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            int r2 = r9.f1057c
            int r3 = r21 + r2
            r9.f1058d = r3
            android.text.TextPaint r2 = r9.f1065l
            int r3 = r14.f723h
            float r3 = (float) r3
            r2.setTextSize(r3)
            android.text.TextPaint r2 = r9.f1064k
            int r3 = r14.f724i
            r4 = 2
            int r3 = r3 * r4
            int r4 = r14.f723h
            int r3 = r3 - r4
            float r3 = (float) r3
            r2.setTextSize(r3)
            r2 = 1
            if (r8 != r2) goto L_0x075d
            int r2 = r9.f1057c
            int r3 = r1 + r2
            float r4 = (float) r1
            float r4 = r4 + r10
            float r2 = (float) r2
            float r4 = r4 - r2
            int r2 = (int) r4
            float r4 = (float) r7
            float r4 = r4 + r13
            int r4 = (int) r4
            r11.set(r3, r7, r2, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1073u
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r2 = r7
            r3 = r10
            r0.d(r1, r2, r3, r4, r5)
            goto L_0x1896
        L_0x075d:
            r2 = 2
            if (r8 != r2) goto L_0x0785
            int r2 = r9.f1057c
            int r3 = r1 + r2
            float r4 = (float) r1
            float r4 = r4 + r10
            float r2 = (float) r2
            float r4 = r4 - r2
            int r2 = (int) r4
            float r4 = (float) r7
            float r4 = r4 + r13
            int r4 = (int) r4
            r11.set(r3, r7, r2, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1073u
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r2 = r7
            r3 = r10
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x1896
        L_0x0785:
            int r2 = r9.f1057c
            int r2 = r2 + r1
            double r3 = (double) r10
            double r3 = r3 / r19
            int r3 = (int) r3
            int r2 = r2 + r3
            int r4 = (int) r13
            int r4 = r4 + r7
            int r3 = r3 + r4
            r5 = 1077936128(0x40400000, float:3.0)
            float r8 = r10 * r5
            double r12 = (double) r8
            double r12 = r12 / r19
            int r5 = (int) r12
            int r8 = r1 + r5
            int r4 = r4 + r5
            r11.set(r2, r3, r8, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1073u
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r2 = r7
            r3 = r10
            r0.n(r1, r2, r3, r4, r5)
            goto L_0x1896
        L_0x07b4:
            r8 = r7
            r14 = r12
            r12 = r4
            java.lang.String r1 = "BAV"
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 == 0) goto L_0x1896
            android.text.TextPaint r0 = r9.f1066m
            int r1 = r14.f724i
            float r1 = (float) r1
            r0.setTextSize(r1)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            android.content.res.Resources r1 = r29.getResources()
            r2 = 2131886175(0x7f12005f, float:1.9406921E38)
            java.lang.String r1 = r1.getString(r2)
            r0.append(r1)
            r0.append(r12)
            android.content.res.Resources r1 = r29.getResources()
            r2 = 2130903151(0x7f03006f, float:1.7413112E38)
            java.lang.String[] r1 = r1.getStringArray(r2)
            r1 = r1[r17]
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            android.text.TextPaint r1 = r9.f1066m
            int r1 = C0.m.r0(r0, r1)
            float r7 = (float) r1
            float r1 = r7 + r18
            int r13 = (int) r1
            int r1 = r9.f1057c
            int r1 = r1 + r13
            r9.f1058d = r1
            android.text.TextPaint r1 = r9.f1065l
            int r2 = r14.f723h
            float r2 = (float) r2
            r1.setTextSize(r2)
            android.text.TextPaint r1 = r9.f1064k
            int r2 = r14.f724i
            r3 = 2
            int r2 = r2 * r3
            int r3 = r14.f723h
            int r2 = r2 - r3
            float r2 = (float) r2
            r1.setTextSize(r2)
            r1 = 1
            if (r8 != r1) goto L_0x0842
            int r2 = r9.f1057c
            r3 = 0
            float r4 = (float) r3
            float r3 = r4 + r10
            float r5 = (float) r2
            float r3 = r3 - r5
            int r3 = (int) r3
            float r4 = r4 + r7
            int r4 = (int) r4
            r5 = 0
            r11.set(r2, r5, r3, r4)
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1067o
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r15 = r0
            java.lang.String[] r15 = (java.lang.String[]) r15
            r0 = r29
            r3 = 0
            r1 = r3
            r2 = r5
            r5 = r3
            r3 = r10
            r25 = r12
            r12 = r5
            r5 = r15
            r0.d(r1, r2, r3, r4, r5)
            goto L_0x089c
        L_0x0842:
            r25 = r12
            r1 = 2
            r12 = 0
            if (r8 != r1) goto L_0x0870
            int r1 = r9.f1057c
            float r2 = (float) r12
            float r3 = r2 + r10
            float r4 = (float) r1
            float r3 = r3 - r4
            int r3 = (int) r3
            float r2 = r2 + r7
            int r2 = (int) r2
            r4 = 0
            r11.set(r1, r4, r3, r2)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1067o
            int r5 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r12 = r0
            java.lang.String[] r12 = (java.lang.String[]) r12
            r0 = r29
            r2 = 0
            r1 = r2
            r2 = r4
            r3 = r10
            r4 = r5
            r5 = r12
            r0.c(r1, r2, r3, r4, r5)
            r12 = 0
            goto L_0x089c
        L_0x0870:
            int r1 = r9.f1057c
            double r2 = (double) r10
            double r2 = r2 / r19
            int r2 = (int) r2
            int r1 = r1 + r2
            int r3 = (int) r7
            int r2 = r2 + r3
            r4 = 1077936128(0x40400000, float:3.0)
            float r5 = r10 * r4
            double r4 = (double) r5
            double r4 = r4 / r19
            int r4 = (int) r4
            int r3 = r3 + r4
            r11.set(r1, r2, r4, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1067o
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r12 = 0
            r1 = r12
            r3 = 0
            r2 = r3
            r3 = r10
            r0.n(r1, r2, r3, r4, r5)
        L_0x089c:
            float r12 = (float) r12
            int r0 = r9.f1057c
            float r0 = (float) r0
            float r0 = r0 + r10
            float r0 = r0 + r12
            int r15 = (int) r0
            android.content.res.Resources r0 = r29.getResources()
            r5 = 2131886956(0x7f12036c, float:1.9408505E38)
            java.lang.String r0 = r0.getString(r5)
            int r1 = r9.f1057c
            int r1 = r1 + r13
            r9.f1058d = r1
            android.text.TextPaint r1 = r9.f1065l
            int r2 = r14.f723h
            float r2 = (float) r2
            r1.setTextSize(r2)
            android.text.TextPaint r1 = r9.f1064k
            int r2 = r14.f724i
            r3 = 2
            int r2 = r2 * r3
            int r3 = r14.f723h
            int r2 = r2 - r3
            float r2 = (float) r2
            r1.setTextSize(r2)
            r1 = 1
            if (r8 != r1) goto L_0x08ef
            int r2 = r9.f1057c
            int r3 = r15 + r2
            float r4 = (float) r15
            float r4 = r4 + r10
            float r2 = (float) r2
            float r4 = r4 - r2
            int r2 = (int) r4
            float r4 = r12 + r7
            int r4 = (int) r4
            r5 = 0
            r11.set(r3, r5, r2, r4)
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1067o
            int r4 = r0.f317a
            r21 = 0
            r0 = r29
            r1 = r15
            r2 = r5
            r3 = r10
            r5 = r21
            r0.d(r1, r2, r3, r4, r5)
            goto L_0x0942
        L_0x08ef:
            r1 = 2
            if (r8 != r1) goto L_0x0918
            int r1 = r9.f1057c
            int r2 = r15 + r1
            float r3 = (float) r15
            float r3 = r3 + r10
            float r1 = (float) r1
            float r3 = r3 - r1
            int r1 = (int) r3
            float r3 = r12 + r7
            int r3 = (int) r3
            r4 = 0
            r11.set(r2, r4, r1, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1067o
            int r5 = r0.f317a
            r17 = 0
            r0 = r29
            r1 = r15
            r2 = r4
            r3 = r10
            r4 = r5
            r5 = r17
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x0942
        L_0x0918:
            int r1 = r9.f1057c
            int r1 = r1 + r15
            double r2 = (double) r10
            double r2 = r2 / r19
            int r2 = (int) r2
            int r1 = r1 + r2
            int r3 = (int) r7
            int r2 = r2 + r3
            r4 = 1077936128(0x40400000, float:3.0)
            float r5 = r10 * r4
            double r4 = (double) r5
            double r4 = r4 / r19
            int r4 = (int) r4
            int r5 = r15 + r4
            int r3 = r3 + r4
            r11.set(r1, r2, r5, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1067o
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r1 = r15
            r3 = 0
            r2 = r3
            r3 = r10
            r0.n(r1, r2, r3, r4, r5)
        L_0x0942:
            float r0 = (float) r15
            int r1 = r9.f1057c
            float r1 = (float) r1
            float r1 = r1 + r10
            float r1 = r1 + r0
            int r1 = (int) r1
            android.content.res.Resources r0 = r29.getResources()
            r15 = 2131886343(0x7f120107, float:1.9407262E38)
            java.lang.String r0 = r0.getString(r15)
            int r2 = r9.f1057c
            int r13 = r13 + r2
            r9.f1058d = r13
            android.text.TextPaint r2 = r9.f1065l
            int r3 = r14.f723h
            float r3 = (float) r3
            r2.setTextSize(r3)
            android.text.TextPaint r2 = r9.f1064k
            int r3 = r14.f724i
            r4 = 2
            int r3 = r3 * r4
            int r4 = r14.f723h
            int r3 = r3 - r4
            float r3 = (float) r3
            r2.setTextSize(r3)
            r2 = 1
            if (r8 != r2) goto L_0x0992
            int r3 = r9.f1057c
            int r4 = r1 + r3
            float r5 = (float) r1
            float r5 = r5 + r10
            float r3 = (float) r3
            float r5 = r5 - r3
            int r3 = (int) r5
            float r7 = r7 + r12
            int r5 = (int) r7
            r7 = 0
            r11.set(r4, r7, r3, r5)
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1067o
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r2 = r7
            r3 = r10
            r0.d(r1, r2, r3, r4, r5)
        L_0x098f:
            r22 = r8
            goto L_0x09e0
        L_0x0992:
            r2 = 2
            if (r8 != r2) goto L_0x09b6
            int r2 = r9.f1057c
            int r3 = r1 + r2
            float r4 = (float) r1
            float r4 = r4 + r10
            float r2 = (float) r2
            float r4 = r4 - r2
            int r2 = (int) r4
            float r7 = r7 + r12
            int r4 = (int) r7
            r5 = 0
            r11.set(r3, r5, r2, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1067o
            int r4 = r0.f317a
            r7 = 0
            r0 = r29
            r2 = r5
            r3 = r10
            r5 = r7
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x098f
        L_0x09b6:
            int r2 = r9.f1057c
            int r2 = r2 + r1
            double r3 = (double) r10
            double r3 = r3 / r19
            int r3 = (int) r3
            int r2 = r2 + r3
            int r4 = (int) r7
            int r3 = r3 + r4
            r5 = 1077936128(0x40400000, float:3.0)
            float r7 = r10 * r5
            r22 = r8
            double r7 = (double) r7
            double r7 = r7 / r19
            int r5 = (int) r7
            int r7 = r1 + r5
            int r4 = r4 + r5
            r11.set(r2, r3, r7, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1067o
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r2 = 0
            r3 = r10
            r0.n(r1, r2, r3, r4, r5)
        L_0x09e0:
            int r0 = r9.f1058d
            float r0 = (float) r0
            float r0 = r0 + r10
            int r1 = r9.f1057c
            float r1 = (float) r1
            float r0 = r0 + r1
            float r0 = r0 + r12
            int r7 = (int) r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            android.content.res.Resources r1 = r29.getResources()
            r2 = 2131886175(0x7f12005f, float:1.9406921E38)
            java.lang.String r1 = r1.getString(r2)
            r0.append(r1)
            r8 = r25
            r0.append(r8)
            android.content.res.Resources r1 = r29.getResources()
            r2 = 2130903151(0x7f03006f, float:1.7413112E38)
            java.lang.String[] r1 = r1.getStringArray(r2)
            r2 = 1
            r1 = r1[r2]
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            android.text.TextPaint r1 = r9.f1066m
            int r1 = C0.m.r0(r0, r1)
            float r13 = (float) r1
            float r1 = r13 + r18
            int r5 = (int) r1
            int r1 = r9.f1057c
            int r1 = r1 + r5
            r9.f1058d = r1
            android.text.TextPaint r1 = r9.f1065l
            int r2 = r14.f723h
            float r2 = (float) r2
            r1.setTextSize(r2)
            android.text.TextPaint r1 = r9.f1064k
            int r2 = r14.f724i
            r3 = 2
            int r2 = r2 * r3
            int r3 = r14.f723h
            int r2 = r2 - r3
            float r2 = (float) r2
            r1.setTextSize(r2)
            r4 = r22
            r2 = 1
            if (r4 != r2) goto L_0x0a6e
            int r3 = r9.f1057c
            float r17 = r12 + r10
            float r15 = (float) r3
            float r15 = r17 - r15
            int r15 = (int) r15
            float r1 = (float) r7
            float r1 = r1 + r13
            int r1 = (int) r1
            r11.set(r3, r7, r15, r1)
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1068p
            int r15 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r22 = r0
            java.lang.String[] r22 = (java.lang.String[]) r22
            r0 = r29
            r1 = 0
            r2 = r7
            r3 = r10
            r28 = r4
            r4 = r15
            r15 = r5
            r5 = r22
            r0.d(r1, r2, r3, r4, r5)
            r25 = r8
            r8 = r28
            goto L_0x0aca
        L_0x0a6e:
            r15 = r5
            r1 = 2
            r5 = r4
            if (r5 != r1) goto L_0x0a9c
            int r1 = r9.f1057c
            float r2 = r12 + r10
            float r3 = (float) r1
            float r2 = r2 - r3
            int r2 = (int) r2
            float r3 = (float) r7
            float r3 = r3 + r13
            int r3 = (int) r3
            r11.set(r1, r7, r2, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1068p
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r22 = r0
            java.lang.String[] r22 = (java.lang.String[]) r22
            r0 = r29
            r1 = 0
            r2 = r7
            r3 = r10
            r25 = r8
            r8 = r5
            r5 = r22
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x0aca
        L_0x0a9c:
            r25 = r8
            r8 = r5
            int r1 = r9.f1057c
            double r2 = (double) r10
            double r2 = r2 / r19
            int r2 = (int) r2
            int r1 = r1 + r2
            int r3 = (int) r13
            int r3 = r3 + r7
            int r2 = r2 + r3
            r4 = 1077936128(0x40400000, float:3.0)
            float r5 = r10 * r4
            double r4 = (double) r5
            double r4 = r4 / r19
            int r4 = (int) r4
            int r3 = r3 + r4
            r11.set(r1, r2, r4, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1068p
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r1 = 0
            r2 = r7
            r3 = r10
            r0.n(r1, r2, r3, r4, r5)
        L_0x0aca:
            int r0 = r9.f1057c
            float r0 = (float) r0
            float r0 = r0 + r10
            float r0 = r0 + r12
            int r5 = (int) r0
            android.content.res.Resources r0 = r29.getResources()
            r4 = 2131886956(0x7f12036c, float:1.9408505E38)
            java.lang.String r0 = r0.getString(r4)
            int r1 = r9.f1057c
            int r1 = r1 + r15
            r9.f1058d = r1
            android.text.TextPaint r1 = r9.f1065l
            int r2 = r14.f723h
            float r2 = (float) r2
            r1.setTextSize(r2)
            android.text.TextPaint r1 = r9.f1064k
            int r2 = r14.f724i
            r3 = 2
            int r2 = r2 * r3
            int r3 = r14.f723h
            int r2 = r2 - r3
            float r2 = (float) r2
            r1.setTextSize(r2)
            r1 = 1
            if (r8 != r1) goto L_0x0b23
            int r1 = r9.f1057c
            int r2 = r5 + r1
            float r3 = (float) r5
            float r3 = r3 + r10
            float r1 = (float) r1
            float r3 = r3 - r1
            int r1 = (int) r3
            float r3 = (float) r7
            float r3 = r3 + r13
            int r3 = (int) r3
            r11.set(r2, r7, r1, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1068p
            int r3 = r0.f317a
            r17 = 0
            r0 = r29
            r1 = r5
            r2 = r7
            r22 = r3
            r3 = r10
            r4 = r22
            r22 = r12
            r12 = r5
            r5 = r17
            r0.d(r1, r2, r3, r4, r5)
            goto L_0x0b75
        L_0x0b23:
            r22 = r12
            r1 = 2
            r12 = r5
            if (r8 != r1) goto L_0x0b4a
            int r1 = r9.f1057c
            int r5 = r12 + r1
            float r2 = (float) r12
            float r2 = r2 + r10
            float r1 = (float) r1
            float r2 = r2 - r1
            int r1 = (int) r2
            float r2 = (float) r7
            float r2 = r2 + r13
            int r2 = (int) r2
            r11.set(r5, r7, r1, r2)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1068p
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r1 = r12
            r2 = r7
            r3 = r10
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x0b75
        L_0x0b4a:
            int r1 = r9.f1057c
            int r5 = r12 + r1
            double r1 = (double) r10
            double r1 = r1 / r19
            int r1 = (int) r1
            int r5 = r5 + r1
            int r2 = (int) r13
            int r2 = r2 + r7
            int r1 = r1 + r2
            r3 = 1077936128(0x40400000, float:3.0)
            float r4 = r10 * r3
            double r3 = (double) r4
            double r3 = r3 / r19
            int r3 = (int) r3
            int r4 = r12 + r3
            int r2 = r2 + r3
            r11.set(r5, r1, r4, r2)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1068p
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r1 = r12
            r2 = r7
            r3 = r10
            r0.n(r1, r2, r3, r4, r5)
        L_0x0b75:
            float r0 = (float) r12
            int r1 = r9.f1057c
            float r1 = (float) r1
            float r1 = r1 + r10
            float r1 = r1 + r0
            int r1 = (int) r1
            android.content.res.Resources r0 = r29.getResources()
            r2 = 2131886343(0x7f120107, float:1.9407262E38)
            java.lang.String r0 = r0.getString(r2)
            int r2 = r9.f1057c
            int r5 = r15 + r2
            r9.f1058d = r5
            android.text.TextPaint r2 = r9.f1065l
            int r3 = r14.f723h
            float r3 = (float) r3
            r2.setTextSize(r3)
            android.text.TextPaint r2 = r9.f1064k
            int r3 = r14.f724i
            r4 = 2
            int r3 = r3 * r4
            int r4 = r14.f723h
            int r3 = r3 - r4
            float r3 = (float) r3
            r2.setTextSize(r3)
            r2 = 1
            if (r8 != r2) goto L_0x0bc5
            int r2 = r9.f1057c
            int r3 = r1 + r2
            float r4 = (float) r1
            float r4 = r4 + r10
            float r2 = (float) r2
            float r4 = r4 - r2
            int r2 = (int) r4
            float r4 = (float) r7
            float r4 = r4 + r13
            int r4 = (int) r4
            r11.set(r3, r7, r2, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1068p
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r2 = r7
            r3 = r10
            r0.d(r1, r2, r3, r4, r5)
            goto L_0x0c11
        L_0x0bc5:
            r2 = 2
            if (r8 != r2) goto L_0x0be8
            int r2 = r9.f1057c
            int r3 = r1 + r2
            float r4 = (float) r1
            float r4 = r4 + r10
            float r2 = (float) r2
            float r4 = r4 - r2
            int r2 = (int) r4
            float r4 = (float) r7
            float r4 = r4 + r13
            int r4 = (int) r4
            r11.set(r3, r7, r2, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1068p
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r2 = r7
            r3 = r10
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x0c11
        L_0x0be8:
            int r2 = r9.f1057c
            int r2 = r2 + r1
            double r3 = (double) r10
            double r3 = r3 / r19
            int r3 = (int) r3
            int r2 = r2 + r3
            int r4 = (int) r13
            int r4 = r4 + r7
            int r3 = r3 + r4
            r5 = 1077936128(0x40400000, float:3.0)
            float r12 = r10 * r5
            double r12 = (double) r12
            double r12 = r12 / r19
            int r5 = (int) r12
            int r12 = r1 + r5
            int r4 = r4 + r5
            r11.set(r2, r3, r12, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1068p
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r2 = r7
            r3 = r10
            r0.n(r1, r2, r3, r4, r5)
        L_0x0c11:
            float r0 = (float) r7
            int r1 = r9.f1058d
            float r1 = (float) r1
            float r1 = r1 + r10
            int r2 = r9.f1057c
            float r2 = (float) r2
            float r1 = r1 + r2
            float r1 = r1 + r0
            int r7 = (int) r1
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            android.content.res.Resources r1 = r29.getResources()
            r2 = 2131886175(0x7f12005f, float:1.9406921E38)
            java.lang.String r1 = r1.getString(r2)
            r0.append(r1)
            r12 = r25
            r0.append(r12)
            android.content.res.Resources r1 = r29.getResources()
            r2 = 2130903151(0x7f03006f, float:1.7413112E38)
            java.lang.String[] r1 = r1.getStringArray(r2)
            r2 = 2
            r1 = r1[r2]
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            android.text.TextPaint r1 = r9.f1066m
            int r1 = C0.m.r0(r0, r1)
            float r13 = (float) r1
            float r1 = r13 + r18
            int r15 = (int) r1
            int r1 = r9.f1057c
            int r1 = r1 + r15
            r9.f1058d = r1
            android.text.TextPaint r1 = r9.f1065l
            int r2 = r14.f723h
            float r2 = (float) r2
            r1.setTextSize(r2)
            android.text.TextPaint r1 = r9.f1064k
            int r2 = r14.f724i
            r3 = 2
            int r2 = r2 * r3
            int r3 = r14.f723h
            int r2 = r2 - r3
            float r2 = (float) r2
            r1.setTextSize(r2)
            r1 = 0
            r2 = 1
            if (r8 != r2) goto L_0x0c96
            int r3 = r9.f1057c
            float r4 = r22 + r10
            float r5 = (float) r3
            float r4 = r4 - r5
            int r4 = (int) r4
            float r5 = (float) r7
            float r5 = r5 + r13
            int r5 = (int) r5
            r11.set(r3, r7, r4, r5)
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1069q
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r2 = r7
            r3 = r10
            r0.d(r1, r2, r3, r4, r5)
        L_0x0c91:
            r25 = r12
            r23 = r13
            goto L_0x0cea
        L_0x0c96:
            r2 = 2
            if (r8 != r2) goto L_0x0cbb
            int r2 = r9.f1057c
            float r3 = r22 + r10
            float r4 = (float) r2
            float r3 = r3 - r4
            int r3 = (int) r3
            float r4 = (float) r7
            float r4 = r4 + r13
            int r4 = (int) r4
            r11.set(r2, r7, r3, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1069q
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r2 = r7
            r3 = r10
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x0c91
        L_0x0cbb:
            int r2 = r9.f1057c
            double r3 = (double) r10
            double r3 = r3 / r19
            int r3 = (int) r3
            int r2 = r2 + r3
            int r4 = (int) r13
            int r4 = r4 + r7
            int r3 = r3 + r4
            r5 = 1077936128(0x40400000, float:3.0)
            float r1 = r10 * r5
            r25 = r12
            r23 = r13
            double r12 = (double) r1
            double r12 = r12 / r19
            int r1 = (int) r12
            int r4 = r4 + r1
            r11.set(r2, r3, r1, r4)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1069q
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r1 = 0
            r2 = r7
            r3 = r10
            r0.n(r1, r2, r3, r4, r5)
        L_0x0cea:
            int r0 = r9.f1057c
            float r0 = (float) r0
            float r0 = r0 + r10
            float r0 = r0 + r22
            int r12 = (int) r0
            android.content.res.Resources r0 = r29.getResources()
            r13 = 2131886956(0x7f12036c, float:1.9408505E38)
            java.lang.String r0 = r0.getString(r13)
            int r1 = r9.f1057c
            int r1 = r1 + r15
            r9.f1058d = r1
            android.text.TextPaint r1 = r9.f1065l
            int r2 = r14.f723h
            float r2 = (float) r2
            r1.setTextSize(r2)
            android.text.TextPaint r1 = r9.f1064k
            int r2 = r14.f724i
            r3 = 2
            int r2 = r2 * r3
            int r3 = r14.f723h
            int r2 = r2 - r3
            float r2 = (float) r2
            r1.setTextSize(r2)
            r1 = 1
            if (r8 != r1) goto L_0x0d3d
            int r1 = r9.f1057c
            int r2 = r12 + r1
            float r3 = (float) r12
            float r3 = r3 + r10
            float r1 = (float) r1
            float r3 = r3 - r1
            int r1 = (int) r3
            float r3 = (float) r7
            float r3 = r3 + r23
            int r3 = (int) r3
            r11.set(r2, r7, r1, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1069q
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r1 = r12
            r2 = r7
            r3 = r10
            r0.d(r1, r2, r3, r4, r5)
        L_0x0d3a:
            r13 = r23
            goto L_0x0d90
        L_0x0d3d:
            r1 = 2
            if (r8 != r1) goto L_0x0d62
            int r1 = r9.f1057c
            int r2 = r12 + r1
            float r3 = (float) r12
            float r3 = r3 + r10
            float r1 = (float) r1
            float r3 = r3 - r1
            int r1 = (int) r3
            float r3 = (float) r7
            float r3 = r3 + r23
            int r3 = (int) r3
            r11.set(r2, r7, r1, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1069q
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r1 = r12
            r2 = r7
            r3 = r10
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x0d3a
        L_0x0d62:
            int r1 = r9.f1057c
            int r1 = r1 + r12
            double r2 = (double) r10
            double r2 = r2 / r19
            int r2 = (int) r2
            int r1 = r1 + r2
            r5 = r23
            int r3 = (int) r5
            int r3 = r3 + r7
            int r2 = r2 + r3
            r4 = 1077936128(0x40400000, float:3.0)
            float r13 = r10 * r4
            double r4 = (double) r13
            double r4 = r4 / r19
            int r4 = (int) r4
            int r5 = r12 + r4
            int r3 = r3 + r4
            r11.set(r1, r2, r5, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1069q
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r1 = r12
            r2 = r7
            r3 = r10
            r13 = r23
            r0.n(r1, r2, r3, r4, r5)
        L_0x0d90:
            float r0 = (float) r12
            int r1 = r9.f1057c
            float r1 = (float) r1
            float r1 = r1 + r10
            float r1 = r1 + r0
            int r1 = (int) r1
            android.content.res.Resources r0 = r29.getResources()
            r2 = 2131886343(0x7f120107, float:1.9407262E38)
            java.lang.String r0 = r0.getString(r2)
            int r2 = r9.f1057c
            int r15 = r15 + r2
            r9.f1058d = r15
            android.text.TextPaint r2 = r9.f1065l
            int r3 = r14.f723h
            float r3 = (float) r3
            r2.setTextSize(r3)
            android.text.TextPaint r2 = r9.f1064k
            int r3 = r14.f724i
            r4 = 2
            int r3 = r3 * r4
            int r4 = r14.f723h
            int r3 = r3 - r4
            float r3 = (float) r3
            r2.setTextSize(r3)
            r2 = 1
            if (r8 != r2) goto L_0x0ddf
            int r2 = r9.f1057c
            int r3 = r1 + r2
            float r4 = (float) r1
            float r4 = r4 + r10
            float r2 = (float) r2
            float r4 = r4 - r2
            int r2 = (int) r4
            float r4 = (float) r7
            float r4 = r4 + r13
            int r4 = (int) r4
            r11.set(r3, r7, r2, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1069q
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r2 = r7
            r3 = r10
            r0.d(r1, r2, r3, r4, r5)
            goto L_0x0e2b
        L_0x0ddf:
            r2 = 2
            if (r8 != r2) goto L_0x0e02
            int r2 = r9.f1057c
            int r3 = r1 + r2
            float r4 = (float) r1
            float r4 = r4 + r10
            float r2 = (float) r2
            float r4 = r4 - r2
            int r2 = (int) r4
            float r4 = (float) r7
            float r4 = r4 + r13
            int r4 = (int) r4
            r11.set(r3, r7, r2, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1069q
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r2 = r7
            r3 = r10
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x0e2b
        L_0x0e02:
            int r2 = r9.f1057c
            int r2 = r2 + r1
            double r3 = (double) r10
            double r3 = r3 / r19
            int r3 = (int) r3
            int r2 = r2 + r3
            int r4 = (int) r13
            int r4 = r4 + r7
            int r3 = r3 + r4
            r5 = 1077936128(0x40400000, float:3.0)
            float r12 = r10 * r5
            double r12 = (double) r12
            double r12 = r12 / r19
            int r5 = (int) r12
            int r12 = r1 + r5
            int r4 = r4 + r5
            r11.set(r2, r3, r12, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1069q
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r2 = r7
            r3 = r10
            r0.n(r1, r2, r3, r4, r5)
        L_0x0e2b:
            float r0 = (float) r7
            int r1 = r9.f1058d
            float r1 = (float) r1
            float r1 = r1 + r10
            int r2 = r9.f1057c
            float r2 = (float) r2
            float r1 = r1 + r2
            float r1 = r1 + r0
            int r7 = (int) r1
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            android.content.res.Resources r1 = r29.getResources()
            r2 = 2131886175(0x7f12005f, float:1.9406921E38)
            java.lang.String r1 = r1.getString(r2)
            r0.append(r1)
            r12 = r25
            r0.append(r12)
            android.content.res.Resources r1 = r29.getResources()
            r2 = 2130903151(0x7f03006f, float:1.7413112E38)
            java.lang.String[] r1 = r1.getStringArray(r2)
            r1 = r1[r16]
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            android.text.TextPaint r1 = r9.f1066m
            int r1 = C0.m.r0(r0, r1)
            float r13 = (float) r1
            float r1 = r13 + r18
            int r15 = (int) r1
            int r1 = r9.f1057c
            int r1 = r1 + r15
            r9.f1058d = r1
            android.text.TextPaint r1 = r9.f1065l
            int r2 = r14.f723h
            float r2 = (float) r2
            r1.setTextSize(r2)
            android.text.TextPaint r1 = r9.f1064k
            int r2 = r14.f724i
            r3 = 2
            int r2 = r2 * r3
            int r3 = r14.f723h
            int r2 = r2 - r3
            float r2 = (float) r2
            r1.setTextSize(r2)
            r1 = 0
            r2 = 1
            if (r8 != r2) goto L_0x0eaf
            int r3 = r9.f1057c
            float r4 = r22 + r10
            float r5 = (float) r3
            float r4 = r4 - r5
            int r4 = (int) r4
            float r5 = (float) r7
            float r5 = r5 + r13
            int r5 = (int) r5
            r11.set(r3, r7, r4, r5)
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1070r
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r2 = r7
            r3 = r10
            r0.d(r1, r2, r3, r4, r5)
        L_0x0eaa:
            r25 = r12
            r17 = r13
            goto L_0x0f03
        L_0x0eaf:
            r2 = 2
            if (r8 != r2) goto L_0x0ed4
            int r2 = r9.f1057c
            float r3 = r22 + r10
            float r4 = (float) r2
            float r3 = r3 - r4
            int r3 = (int) r3
            float r4 = (float) r7
            float r4 = r4 + r13
            int r4 = (int) r4
            r11.set(r2, r7, r3, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1070r
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r2 = r7
            r3 = r10
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x0eaa
        L_0x0ed4:
            int r2 = r9.f1057c
            double r3 = (double) r10
            double r3 = r3 / r19
            int r3 = (int) r3
            int r2 = r2 + r3
            int r4 = (int) r13
            int r4 = r4 + r7
            int r3 = r3 + r4
            r5 = 1077936128(0x40400000, float:3.0)
            float r1 = r10 * r5
            r25 = r12
            r17 = r13
            double r12 = (double) r1
            double r12 = r12 / r19
            int r1 = (int) r12
            int r4 = r4 + r1
            r11.set(r2, r3, r1, r4)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1070r
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r1 = 0
            r2 = r7
            r3 = r10
            r0.n(r1, r2, r3, r4, r5)
        L_0x0f03:
            int r0 = r9.f1057c
            float r0 = (float) r0
            float r0 = r0 + r10
            float r0 = r0 + r22
            int r12 = (int) r0
            android.content.res.Resources r0 = r29.getResources()
            r1 = 2131886956(0x7f12036c, float:1.9408505E38)
            java.lang.String r0 = r0.getString(r1)
            int r1 = r9.f1057c
            int r1 = r1 + r15
            r9.f1058d = r1
            android.text.TextPaint r1 = r9.f1065l
            int r2 = r14.f723h
            float r2 = (float) r2
            r1.setTextSize(r2)
            android.text.TextPaint r1 = r9.f1064k
            int r2 = r14.f724i
            r3 = 2
            int r2 = r2 * r3
            int r3 = r14.f723h
            int r2 = r2 - r3
            float r2 = (float) r2
            r1.setTextSize(r2)
            r1 = 1
            if (r8 != r1) goto L_0x0f56
            int r1 = r9.f1057c
            int r2 = r12 + r1
            float r3 = (float) r12
            float r3 = r3 + r10
            float r1 = (float) r1
            float r3 = r3 - r1
            int r1 = (int) r3
            float r3 = (float) r7
            float r3 = r3 + r17
            int r3 = (int) r3
            r11.set(r2, r7, r1, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1070r
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r1 = r12
            r2 = r7
            r3 = r10
            r0.d(r1, r2, r3, r4, r5)
        L_0x0f53:
            r13 = r17
            goto L_0x0fa7
        L_0x0f56:
            r1 = 2
            if (r8 != r1) goto L_0x0f7b
            int r1 = r9.f1057c
            int r2 = r12 + r1
            float r3 = (float) r12
            float r3 = r3 + r10
            float r1 = (float) r1
            float r3 = r3 - r1
            int r1 = (int) r3
            float r3 = (float) r7
            float r3 = r3 + r17
            int r3 = (int) r3
            r11.set(r2, r7, r1, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1070r
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r1 = r12
            r2 = r7
            r3 = r10
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x0f53
        L_0x0f7b:
            int r1 = r9.f1057c
            int r1 = r1 + r12
            double r2 = (double) r10
            double r2 = r2 / r19
            int r2 = (int) r2
            int r1 = r1 + r2
            r13 = r17
            int r3 = (int) r13
            int r3 = r3 + r7
            int r2 = r2 + r3
            r4 = 1077936128(0x40400000, float:3.0)
            float r5 = r10 * r4
            double r4 = (double) r5
            double r4 = r4 / r19
            int r4 = (int) r4
            int r5 = r12 + r4
            int r3 = r3 + r4
            r11.set(r1, r2, r5, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1070r
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r1 = r12
            r2 = r7
            r3 = r10
            r0.n(r1, r2, r3, r4, r5)
        L_0x0fa7:
            float r0 = (float) r12
            int r1 = r9.f1057c
            float r1 = (float) r1
            float r1 = r1 + r10
            float r1 = r1 + r0
            int r1 = (int) r1
            android.content.res.Resources r0 = r29.getResources()
            r2 = 2131886343(0x7f120107, float:1.9407262E38)
            java.lang.String r0 = r0.getString(r2)
            int r2 = r9.f1057c
            int r15 = r15 + r2
            r9.f1058d = r15
            android.text.TextPaint r2 = r9.f1065l
            int r3 = r14.f723h
            float r3 = (float) r3
            r2.setTextSize(r3)
            android.text.TextPaint r2 = r9.f1064k
            int r3 = r14.f724i
            r4 = 2
            int r3 = r3 * r4
            int r4 = r14.f723h
            int r3 = r3 - r4
            float r3 = (float) r3
            r2.setTextSize(r3)
            r2 = 1
            if (r8 != r2) goto L_0x0ff6
            int r2 = r9.f1057c
            int r3 = r1 + r2
            float r4 = (float) r1
            float r4 = r4 + r10
            float r2 = (float) r2
            float r4 = r4 - r2
            int r2 = (int) r4
            float r4 = (float) r7
            float r4 = r4 + r13
            int r4 = (int) r4
            r11.set(r3, r7, r2, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1070r
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r2 = r7
            r3 = r10
            r0.d(r1, r2, r3, r4, r5)
            goto L_0x1042
        L_0x0ff6:
            r2 = 2
            if (r8 != r2) goto L_0x1019
            int r2 = r9.f1057c
            int r3 = r1 + r2
            float r4 = (float) r1
            float r4 = r4 + r10
            float r2 = (float) r2
            float r4 = r4 - r2
            int r2 = (int) r4
            float r4 = (float) r7
            float r4 = r4 + r13
            int r4 = (int) r4
            r11.set(r3, r7, r2, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1070r
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r2 = r7
            r3 = r10
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x1042
        L_0x1019:
            int r2 = r9.f1057c
            int r2 = r2 + r1
            double r3 = (double) r10
            double r3 = r3 / r19
            int r3 = (int) r3
            int r2 = r2 + r3
            int r4 = (int) r13
            int r4 = r4 + r7
            int r3 = r3 + r4
            r5 = 1077936128(0x40400000, float:3.0)
            float r12 = r10 * r5
            double r12 = (double) r12
            double r12 = r12 / r19
            int r5 = (int) r12
            int r12 = r1 + r5
            int r4 = r4 + r5
            r11.set(r2, r3, r12, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1070r
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r2 = r7
            r3 = r10
            r0.n(r1, r2, r3, r4, r5)
        L_0x1042:
            float r0 = (float) r7
            int r1 = r9.f1058d
            float r1 = (float) r1
            float r1 = r1 + r10
            int r2 = r9.f1057c
            float r2 = (float) r2
            float r1 = r1 + r2
            float r1 = r1 + r0
            int r7 = (int) r1
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            android.content.res.Resources r1 = r29.getResources()
            r2 = 2131886175(0x7f12005f, float:1.9406921E38)
            java.lang.String r1 = r1.getString(r2)
            r0.append(r1)
            r12 = r25
            r0.append(r12)
            android.content.res.Resources r1 = r29.getResources()
            r2 = 2130903151(0x7f03006f, float:1.7413112E38)
            java.lang.String[] r1 = r1.getStringArray(r2)
            r2 = 4
            r1 = r1[r2]
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            android.text.TextPaint r1 = r9.f1066m
            int r1 = C0.m.r0(r0, r1)
            float r13 = (float) r1
            float r1 = r13 + r18
            int r15 = (int) r1
            int r1 = r9.f1057c
            int r1 = r1 + r15
            r9.f1058d = r1
            android.text.TextPaint r1 = r9.f1065l
            int r2 = r14.f723h
            float r2 = (float) r2
            r1.setTextSize(r2)
            android.text.TextPaint r1 = r9.f1064k
            int r2 = r14.f724i
            r3 = 2
            int r2 = r2 * r3
            int r3 = r14.f723h
            int r2 = r2 - r3
            float r2 = (float) r2
            r1.setTextSize(r2)
            r1 = 0
            r2 = 1
            if (r8 != r2) goto L_0x10c7
            int r3 = r9.f1057c
            float r4 = r22 + r10
            float r5 = (float) r3
            float r4 = r4 - r5
            int r4 = (int) r4
            float r5 = (float) r7
            float r5 = r5 + r13
            int r5 = (int) r5
            r11.set(r3, r7, r4, r5)
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1071s
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r2 = r7
            r3 = r10
            r0.d(r1, r2, r3, r4, r5)
        L_0x10c2:
            r25 = r12
            r17 = r13
            goto L_0x111b
        L_0x10c7:
            r2 = 2
            if (r8 != r2) goto L_0x10ec
            int r2 = r9.f1057c
            float r3 = r22 + r10
            float r4 = (float) r2
            float r3 = r3 - r4
            int r3 = (int) r3
            float r4 = (float) r7
            float r4 = r4 + r13
            int r4 = (int) r4
            r11.set(r2, r7, r3, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1071s
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r2 = r7
            r3 = r10
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x10c2
        L_0x10ec:
            int r2 = r9.f1057c
            double r3 = (double) r10
            double r3 = r3 / r19
            int r3 = (int) r3
            int r2 = r2 + r3
            int r4 = (int) r13
            int r4 = r4 + r7
            int r3 = r3 + r4
            r5 = 1077936128(0x40400000, float:3.0)
            float r1 = r10 * r5
            r25 = r12
            r17 = r13
            double r12 = (double) r1
            double r12 = r12 / r19
            int r1 = (int) r12
            int r4 = r4 + r1
            r11.set(r2, r3, r1, r4)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1071s
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r1 = 0
            r2 = r7
            r3 = r10
            r0.n(r1, r2, r3, r4, r5)
        L_0x111b:
            int r0 = r9.f1057c
            float r0 = (float) r0
            float r0 = r0 + r10
            float r0 = r0 + r22
            int r12 = (int) r0
            android.content.res.Resources r0 = r29.getResources()
            r1 = 2131886956(0x7f12036c, float:1.9408505E38)
            java.lang.String r0 = r0.getString(r1)
            int r1 = r9.f1057c
            int r1 = r1 + r15
            r9.f1058d = r1
            android.text.TextPaint r1 = r9.f1065l
            int r2 = r14.f723h
            float r2 = (float) r2
            r1.setTextSize(r2)
            android.text.TextPaint r1 = r9.f1064k
            int r2 = r14.f724i
            r3 = 2
            int r2 = r2 * r3
            int r3 = r14.f723h
            int r2 = r2 - r3
            float r2 = (float) r2
            r1.setTextSize(r2)
            r1 = 1
            if (r8 != r1) goto L_0x116e
            int r1 = r9.f1057c
            int r2 = r12 + r1
            float r3 = (float) r12
            float r3 = r3 + r10
            float r1 = (float) r1
            float r3 = r3 - r1
            int r1 = (int) r3
            float r3 = (float) r7
            float r3 = r3 + r17
            int r3 = (int) r3
            r11.set(r2, r7, r1, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1071s
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r1 = r12
            r2 = r7
            r3 = r10
            r0.d(r1, r2, r3, r4, r5)
        L_0x116b:
            r13 = r17
            goto L_0x11bf
        L_0x116e:
            r1 = 2
            if (r8 != r1) goto L_0x1193
            int r1 = r9.f1057c
            int r2 = r12 + r1
            float r3 = (float) r12
            float r3 = r3 + r10
            float r1 = (float) r1
            float r3 = r3 - r1
            int r1 = (int) r3
            float r3 = (float) r7
            float r3 = r3 + r17
            int r3 = (int) r3
            r11.set(r2, r7, r1, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1071s
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r1 = r12
            r2 = r7
            r3 = r10
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x116b
        L_0x1193:
            int r1 = r9.f1057c
            int r1 = r1 + r12
            double r2 = (double) r10
            double r2 = r2 / r19
            int r2 = (int) r2
            int r1 = r1 + r2
            r13 = r17
            int r3 = (int) r13
            int r3 = r3 + r7
            int r2 = r2 + r3
            r4 = 1077936128(0x40400000, float:3.0)
            float r5 = r10 * r4
            double r4 = (double) r5
            double r4 = r4 / r19
            int r4 = (int) r4
            int r5 = r12 + r4
            int r3 = r3 + r4
            r11.set(r1, r2, r5, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1071s
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r1 = r12
            r2 = r7
            r3 = r10
            r0.n(r1, r2, r3, r4, r5)
        L_0x11bf:
            float r0 = (float) r12
            int r1 = r9.f1057c
            float r1 = (float) r1
            float r1 = r1 + r10
            float r1 = r1 + r0
            int r1 = (int) r1
            android.content.res.Resources r0 = r29.getResources()
            r2 = 2131886343(0x7f120107, float:1.9407262E38)
            java.lang.String r0 = r0.getString(r2)
            int r2 = r9.f1057c
            int r15 = r15 + r2
            r9.f1058d = r15
            android.text.TextPaint r2 = r9.f1065l
            int r3 = r14.f723h
            float r3 = (float) r3
            r2.setTextSize(r3)
            android.text.TextPaint r2 = r9.f1064k
            int r3 = r14.f724i
            r4 = 2
            int r3 = r3 * r4
            int r4 = r14.f723h
            int r3 = r3 - r4
            float r3 = (float) r3
            r2.setTextSize(r3)
            r2 = 1
            if (r8 != r2) goto L_0x120e
            int r2 = r9.f1057c
            int r3 = r1 + r2
            float r4 = (float) r1
            float r4 = r4 + r10
            float r2 = (float) r2
            float r4 = r4 - r2
            int r2 = (int) r4
            float r4 = (float) r7
            float r4 = r4 + r13
            int r4 = (int) r4
            r11.set(r3, r7, r2, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1071s
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r2 = r7
            r3 = r10
            r0.d(r1, r2, r3, r4, r5)
            goto L_0x125a
        L_0x120e:
            r2 = 2
            if (r8 != r2) goto L_0x1231
            int r2 = r9.f1057c
            int r3 = r1 + r2
            float r4 = (float) r1
            float r4 = r4 + r10
            float r2 = (float) r2
            float r4 = r4 - r2
            int r2 = (int) r4
            float r4 = (float) r7
            float r4 = r4 + r13
            int r4 = (int) r4
            r11.set(r3, r7, r2, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1071s
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r2 = r7
            r3 = r10
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x125a
        L_0x1231:
            int r2 = r9.f1057c
            int r2 = r2 + r1
            double r3 = (double) r10
            double r3 = r3 / r19
            int r3 = (int) r3
            int r2 = r2 + r3
            int r4 = (int) r13
            int r4 = r4 + r7
            int r3 = r3 + r4
            r5 = 1077936128(0x40400000, float:3.0)
            float r12 = r10 * r5
            double r12 = (double) r12
            double r12 = r12 / r19
            int r5 = (int) r12
            int r12 = r1 + r5
            int r4 = r4 + r5
            r11.set(r2, r3, r12, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1071s
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r2 = r7
            r3 = r10
            r0.n(r1, r2, r3, r4, r5)
        L_0x125a:
            float r0 = (float) r7
            int r1 = r9.f1058d
            float r1 = (float) r1
            float r1 = r1 + r10
            int r2 = r9.f1057c
            float r2 = (float) r2
            float r1 = r1 + r2
            float r1 = r1 + r0
            int r7 = (int) r1
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            android.content.res.Resources r1 = r29.getResources()
            r2 = 2131886175(0x7f12005f, float:1.9406921E38)
            java.lang.String r1 = r1.getString(r2)
            r0.append(r1)
            r12 = r25
            r0.append(r12)
            android.content.res.Resources r1 = r29.getResources()
            r2 = 2130903151(0x7f03006f, float:1.7413112E38)
            java.lang.String[] r1 = r1.getStringArray(r2)
            r2 = 5
            r1 = r1[r2]
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            android.text.TextPaint r1 = r9.f1066m
            int r1 = C0.m.r0(r0, r1)
            float r13 = (float) r1
            float r1 = r13 + r18
            int r15 = (int) r1
            int r1 = r9.f1057c
            int r1 = r1 + r15
            r9.f1058d = r1
            android.text.TextPaint r1 = r9.f1065l
            int r2 = r14.f723h
            float r2 = (float) r2
            r1.setTextSize(r2)
            android.text.TextPaint r1 = r9.f1064k
            int r2 = r14.f724i
            r3 = 2
            int r2 = r2 * r3
            int r3 = r14.f723h
            int r2 = r2 - r3
            float r2 = (float) r2
            r1.setTextSize(r2)
            r1 = 0
            r2 = 1
            if (r8 != r2) goto L_0x12df
            int r3 = r9.f1057c
            float r4 = r22 + r10
            float r5 = (float) r3
            float r4 = r4 - r5
            int r4 = (int) r4
            float r5 = (float) r7
            float r5 = r5 + r13
            int r5 = (int) r5
            r11.set(r3, r7, r4, r5)
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1072t
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r2 = r7
            r3 = r10
            r0.d(r1, r2, r3, r4, r5)
        L_0x12da:
            r25 = r12
            r17 = r13
            goto L_0x1333
        L_0x12df:
            r2 = 2
            if (r8 != r2) goto L_0x1304
            int r2 = r9.f1057c
            float r3 = r22 + r10
            float r4 = (float) r2
            float r3 = r3 - r4
            int r3 = (int) r3
            float r4 = (float) r7
            float r4 = r4 + r13
            int r4 = (int) r4
            r11.set(r2, r7, r3, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1072t
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r2 = r7
            r3 = r10
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x12da
        L_0x1304:
            int r2 = r9.f1057c
            double r3 = (double) r10
            double r3 = r3 / r19
            int r3 = (int) r3
            int r2 = r2 + r3
            int r4 = (int) r13
            int r4 = r4 + r7
            int r3 = r3 + r4
            r5 = 1077936128(0x40400000, float:3.0)
            float r1 = r10 * r5
            r25 = r12
            r17 = r13
            double r12 = (double) r1
            double r12 = r12 / r19
            int r1 = (int) r12
            int r4 = r4 + r1
            r11.set(r2, r3, r1, r4)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1072t
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r1 = 0
            r2 = r7
            r3 = r10
            r0.n(r1, r2, r3, r4, r5)
        L_0x1333:
            int r0 = r9.f1057c
            float r0 = (float) r0
            float r0 = r0 + r10
            float r0 = r0 + r22
            int r12 = (int) r0
            android.content.res.Resources r0 = r29.getResources()
            r1 = 2131886956(0x7f12036c, float:1.9408505E38)
            java.lang.String r0 = r0.getString(r1)
            int r1 = r9.f1057c
            int r1 = r1 + r15
            r9.f1058d = r1
            android.text.TextPaint r1 = r9.f1065l
            int r2 = r14.f723h
            float r2 = (float) r2
            r1.setTextSize(r2)
            android.text.TextPaint r1 = r9.f1064k
            int r2 = r14.f724i
            r3 = 2
            int r2 = r2 * r3
            int r3 = r14.f723h
            int r2 = r2 - r3
            float r2 = (float) r2
            r1.setTextSize(r2)
            r1 = 1
            if (r8 != r1) goto L_0x1386
            int r1 = r9.f1057c
            int r2 = r12 + r1
            float r3 = (float) r12
            float r3 = r3 + r10
            float r1 = (float) r1
            float r3 = r3 - r1
            int r1 = (int) r3
            float r3 = (float) r7
            float r3 = r3 + r17
            int r3 = (int) r3
            r11.set(r2, r7, r1, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1072t
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r1 = r12
            r2 = r7
            r3 = r10
            r0.d(r1, r2, r3, r4, r5)
        L_0x1383:
            r13 = r17
            goto L_0x13d7
        L_0x1386:
            r1 = 2
            if (r8 != r1) goto L_0x13ab
            int r1 = r9.f1057c
            int r2 = r12 + r1
            float r3 = (float) r12
            float r3 = r3 + r10
            float r1 = (float) r1
            float r3 = r3 - r1
            int r1 = (int) r3
            float r3 = (float) r7
            float r3 = r3 + r17
            int r3 = (int) r3
            r11.set(r2, r7, r1, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1072t
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r1 = r12
            r2 = r7
            r3 = r10
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x1383
        L_0x13ab:
            int r1 = r9.f1057c
            int r1 = r1 + r12
            double r2 = (double) r10
            double r2 = r2 / r19
            int r2 = (int) r2
            int r1 = r1 + r2
            r13 = r17
            int r3 = (int) r13
            int r3 = r3 + r7
            int r2 = r2 + r3
            r4 = 1077936128(0x40400000, float:3.0)
            float r5 = r10 * r4
            double r4 = (double) r5
            double r4 = r4 / r19
            int r4 = (int) r4
            int r5 = r12 + r4
            int r3 = r3 + r4
            r11.set(r1, r2, r5, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1072t
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r1 = r12
            r2 = r7
            r3 = r10
            r0.n(r1, r2, r3, r4, r5)
        L_0x13d7:
            float r0 = (float) r12
            int r1 = r9.f1057c
            float r1 = (float) r1
            float r1 = r1 + r10
            float r1 = r1 + r0
            int r1 = (int) r1
            android.content.res.Resources r0 = r29.getResources()
            r2 = 2131886343(0x7f120107, float:1.9407262E38)
            java.lang.String r0 = r0.getString(r2)
            int r2 = r9.f1057c
            int r15 = r15 + r2
            r9.f1058d = r15
            android.text.TextPaint r2 = r9.f1065l
            int r3 = r14.f723h
            float r3 = (float) r3
            r2.setTextSize(r3)
            android.text.TextPaint r2 = r9.f1064k
            int r3 = r14.f724i
            r4 = 2
            int r3 = r3 * r4
            int r4 = r14.f723h
            int r3 = r3 - r4
            float r3 = (float) r3
            r2.setTextSize(r3)
            r2 = 1
            if (r8 != r2) goto L_0x1426
            int r2 = r9.f1057c
            int r3 = r1 + r2
            float r4 = (float) r1
            float r4 = r4 + r10
            float r2 = (float) r2
            float r4 = r4 - r2
            int r2 = (int) r4
            float r4 = (float) r7
            float r4 = r4 + r13
            int r4 = (int) r4
            r11.set(r3, r7, r2, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1072t
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r2 = r7
            r3 = r10
            r0.d(r1, r2, r3, r4, r5)
            goto L_0x1472
        L_0x1426:
            r2 = 2
            if (r8 != r2) goto L_0x1449
            int r2 = r9.f1057c
            int r3 = r1 + r2
            float r4 = (float) r1
            float r4 = r4 + r10
            float r2 = (float) r2
            float r4 = r4 - r2
            int r2 = (int) r4
            float r4 = (float) r7
            float r4 = r4 + r13
            int r4 = (int) r4
            r11.set(r3, r7, r2, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1072t
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r2 = r7
            r3 = r10
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x1472
        L_0x1449:
            int r2 = r9.f1057c
            int r2 = r2 + r1
            double r3 = (double) r10
            double r3 = r3 / r19
            int r3 = (int) r3
            int r2 = r2 + r3
            int r4 = (int) r13
            int r4 = r4 + r7
            int r3 = r3 + r4
            r5 = 1077936128(0x40400000, float:3.0)
            float r12 = r10 * r5
            double r12 = (double) r12
            double r12 = r12 / r19
            int r5 = (int) r12
            int r12 = r1 + r5
            int r4 = r4 + r5
            r11.set(r2, r3, r12, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1072t
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r2 = r7
            r3 = r10
            r0.n(r1, r2, r3, r4, r5)
        L_0x1472:
            float r0 = (float) r7
            int r1 = r9.f1058d
            float r1 = (float) r1
            float r1 = r1 + r10
            int r2 = r9.f1057c
            float r2 = (float) r2
            float r1 = r1 + r2
            float r1 = r1 + r0
            int r7 = (int) r1
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            android.content.res.Resources r1 = r29.getResources()
            r2 = 2131886175(0x7f12005f, float:1.9406921E38)
            java.lang.String r1 = r1.getString(r2)
            r0.append(r1)
            r12 = r25
            r0.append(r12)
            android.content.res.Resources r1 = r29.getResources()
            r2 = 2130903151(0x7f03006f, float:1.7413112E38)
            java.lang.String[] r1 = r1.getStringArray(r2)
            r2 = 6
            r1 = r1[r2]
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            android.text.TextPaint r1 = r9.f1066m
            int r1 = C0.m.r0(r0, r1)
            float r13 = (float) r1
            float r1 = r13 + r18
            int r15 = (int) r1
            int r1 = r9.f1057c
            int r1 = r1 + r15
            r9.f1058d = r1
            android.text.TextPaint r1 = r9.f1065l
            int r2 = r14.f723h
            float r2 = (float) r2
            r1.setTextSize(r2)
            android.text.TextPaint r1 = r9.f1064k
            int r2 = r14.f724i
            r3 = 2
            int r2 = r2 * r3
            int r3 = r14.f723h
            int r2 = r2 - r3
            float r2 = (float) r2
            r1.setTextSize(r2)
            r1 = 0
            r2 = 1
            if (r8 != r2) goto L_0x14f7
            int r3 = r9.f1057c
            float r4 = r22 + r10
            float r5 = (float) r3
            float r4 = r4 - r5
            int r4 = (int) r4
            float r5 = (float) r7
            float r5 = r5 + r13
            int r5 = (int) r5
            r11.set(r3, r7, r4, r5)
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1073u
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r2 = r7
            r3 = r10
            r0.d(r1, r2, r3, r4, r5)
        L_0x14f2:
            r25 = r12
            r16 = r13
            goto L_0x154b
        L_0x14f7:
            r2 = 2
            if (r8 != r2) goto L_0x151c
            int r2 = r9.f1057c
            float r3 = r22 + r10
            float r4 = (float) r2
            float r3 = r3 - r4
            int r3 = (int) r3
            float r4 = (float) r7
            float r4 = r4 + r13
            int r4 = (int) r4
            r11.set(r2, r7, r3, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1073u
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r2 = r7
            r3 = r10
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x14f2
        L_0x151c:
            int r2 = r9.f1057c
            double r3 = (double) r10
            double r3 = r3 / r19
            int r3 = (int) r3
            int r2 = r2 + r3
            int r4 = (int) r13
            int r4 = r4 + r7
            int r3 = r3 + r4
            r5 = 1077936128(0x40400000, float:3.0)
            float r1 = r10 * r5
            r25 = r12
            r16 = r13
            double r12 = (double) r1
            double r12 = r12 / r19
            int r1 = (int) r12
            int r4 = r4 + r1
            r11.set(r2, r3, r1, r4)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1073u
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r1 = 0
            r2 = r7
            r3 = r10
            r0.n(r1, r2, r3, r4, r5)
        L_0x154b:
            int r0 = r9.f1057c
            float r0 = (float) r0
            float r0 = r0 + r10
            float r0 = r0 + r22
            int r12 = (int) r0
            android.content.res.Resources r0 = r29.getResources()
            r1 = 2131886956(0x7f12036c, float:1.9408505E38)
            java.lang.String r0 = r0.getString(r1)
            int r1 = r9.f1057c
            int r1 = r1 + r15
            r9.f1058d = r1
            android.text.TextPaint r1 = r9.f1065l
            int r2 = r14.f723h
            float r2 = (float) r2
            r1.setTextSize(r2)
            android.text.TextPaint r1 = r9.f1064k
            int r2 = r14.f724i
            r3 = 2
            int r2 = r2 * r3
            int r3 = r14.f723h
            int r2 = r2 - r3
            float r2 = (float) r2
            r1.setTextSize(r2)
            r1 = 1
            if (r8 != r1) goto L_0x159e
            int r1 = r9.f1057c
            int r2 = r12 + r1
            float r3 = (float) r12
            float r3 = r3 + r10
            float r1 = (float) r1
            float r3 = r3 - r1
            int r1 = (int) r3
            float r3 = (float) r7
            float r3 = r3 + r16
            int r3 = (int) r3
            r11.set(r2, r7, r1, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1073u
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r1 = r12
            r2 = r7
            r3 = r10
            r0.d(r1, r2, r3, r4, r5)
        L_0x159b:
            r13 = r16
            goto L_0x15ef
        L_0x159e:
            r1 = 2
            if (r8 != r1) goto L_0x15c3
            int r1 = r9.f1057c
            int r2 = r12 + r1
            float r3 = (float) r12
            float r3 = r3 + r10
            float r1 = (float) r1
            float r3 = r3 - r1
            int r1 = (int) r3
            float r3 = (float) r7
            float r3 = r3 + r16
            int r3 = (int) r3
            r11.set(r2, r7, r1, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1073u
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r1 = r12
            r2 = r7
            r3 = r10
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x159b
        L_0x15c3:
            int r1 = r9.f1057c
            int r1 = r1 + r12
            double r2 = (double) r10
            double r2 = r2 / r19
            int r2 = (int) r2
            int r1 = r1 + r2
            r13 = r16
            int r3 = (int) r13
            int r3 = r3 + r7
            int r2 = r2 + r3
            r4 = 1077936128(0x40400000, float:3.0)
            float r5 = r10 * r4
            double r4 = (double) r5
            double r4 = r4 / r19
            int r4 = (int) r4
            int r5 = r12 + r4
            int r3 = r3 + r4
            r11.set(r1, r2, r5, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1073u
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r1 = r12
            r2 = r7
            r3 = r10
            r0.n(r1, r2, r3, r4, r5)
        L_0x15ef:
            float r0 = (float) r12
            int r1 = r9.f1057c
            float r1 = (float) r1
            float r1 = r1 + r10
            float r1 = r1 + r0
            int r1 = (int) r1
            android.content.res.Resources r0 = r29.getResources()
            r2 = 2131886343(0x7f120107, float:1.9407262E38)
            java.lang.String r0 = r0.getString(r2)
            int r2 = r9.f1057c
            int r15 = r15 + r2
            r9.f1058d = r15
            android.text.TextPaint r2 = r9.f1065l
            int r3 = r14.f723h
            float r3 = (float) r3
            r2.setTextSize(r3)
            android.text.TextPaint r2 = r9.f1064k
            int r3 = r14.f724i
            r4 = 2
            int r3 = r3 * r4
            int r4 = r14.f723h
            int r3 = r3 - r4
            float r3 = (float) r3
            r2.setTextSize(r3)
            r2 = 1
            if (r8 != r2) goto L_0x163e
            int r2 = r9.f1057c
            int r3 = r1 + r2
            float r4 = (float) r1
            float r4 = r4 + r10
            float r2 = (float) r2
            float r4 = r4 - r2
            int r2 = (int) r4
            float r4 = (float) r7
            float r4 = r4 + r13
            int r4 = (int) r4
            r11.set(r3, r7, r2, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1073u
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r2 = r7
            r3 = r10
            r0.d(r1, r2, r3, r4, r5)
            goto L_0x168a
        L_0x163e:
            r2 = 2
            if (r8 != r2) goto L_0x1661
            int r2 = r9.f1057c
            int r3 = r1 + r2
            float r4 = (float) r1
            float r4 = r4 + r10
            float r2 = (float) r2
            float r4 = r4 - r2
            int r2 = (int) r4
            float r4 = (float) r7
            float r4 = r4 + r13
            int r4 = (int) r4
            r11.set(r3, r7, r2, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1073u
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r2 = r7
            r3 = r10
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x168a
        L_0x1661:
            int r2 = r9.f1057c
            int r2 = r2 + r1
            double r3 = (double) r10
            double r3 = r3 / r19
            int r3 = (int) r3
            int r2 = r2 + r3
            int r4 = (int) r13
            int r4 = r4 + r7
            int r3 = r3 + r4
            r5 = 1077936128(0x40400000, float:3.0)
            float r12 = r10 * r5
            double r12 = (double) r12
            double r12 = r12 / r19
            int r5 = (int) r12
            int r12 = r1 + r5
            int r4 = r4 + r5
            r11.set(r2, r3, r12, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1073u
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r2 = r7
            r3 = r10
            r0.n(r1, r2, r3, r4, r5)
        L_0x168a:
            float r0 = (float) r7
            int r1 = r9.f1058d
            float r1 = (float) r1
            float r1 = r1 + r10
            int r2 = r9.f1057c
            float r2 = (float) r2
            float r1 = r1 + r2
            float r1 = r1 + r0
            int r7 = (int) r1
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            android.content.res.Resources r1 = r29.getResources()
            r2 = 2131886175(0x7f12005f, float:1.9406921E38)
            java.lang.String r1 = r1.getString(r2)
            r0.append(r1)
            r1 = r25
            r0.append(r1)
            android.content.res.Resources r1 = r29.getResources()
            r2 = 2130903151(0x7f03006f, float:1.7413112E38)
            java.lang.String[] r1 = r1.getStringArray(r2)
            r2 = 9
            r1 = r1[r2]
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            android.text.TextPaint r1 = r9.f1066m
            int r1 = C0.m.r0(r0, r1)
            float r12 = (float) r1
            float r1 = r12 + r18
            int r13 = (int) r1
            int r1 = r9.f1057c
            int r1 = r1 + r13
            r9.f1058d = r1
            android.text.TextPaint r1 = r9.f1065l
            int r2 = r14.f723h
            float r2 = (float) r2
            r1.setTextSize(r2)
            android.text.TextPaint r1 = r9.f1064k
            int r2 = r14.f724i
            r3 = 2
            int r2 = r2 * r3
            int r3 = r14.f723h
            int r2 = r2 - r3
            float r2 = (float) r2
            r1.setTextSize(r2)
            r1 = 0
            r2 = 1
            if (r8 != r2) goto L_0x170c
            int r3 = r9.f1057c
            float r4 = r22 + r10
            float r5 = (float) r3
            float r4 = r4 - r5
            int r4 = (int) r4
            float r5 = (float) r7
            float r5 = r5 + r12
            int r5 = (int) r5
            r11.set(r3, r7, r4, r5)
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1074v
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r2 = r7
            r3 = r10
            r0.d(r1, r2, r3, r4, r5)
            goto L_0x175d
        L_0x170c:
            r2 = 2
            if (r8 != r2) goto L_0x1731
            int r2 = r9.f1057c
            float r3 = r22 + r10
            float r4 = (float) r2
            float r3 = r3 - r4
            int r3 = (int) r3
            float r4 = (float) r7
            float r4 = r4 + r12
            int r4 = (int) r4
            r11.set(r2, r7, r3, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1074v
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r2 = r7
            r3 = r10
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x175d
        L_0x1731:
            int r2 = r9.f1057c
            double r3 = (double) r10
            double r3 = r3 / r19
            int r3 = (int) r3
            int r2 = r2 + r3
            int r4 = (int) r12
            int r4 = r4 + r7
            int r3 = r3 + r4
            r5 = 1077936128(0x40400000, float:3.0)
            float r15 = r10 * r5
            r5 = r2
            double r1 = (double) r15
            double r1 = r1 / r19
            int r1 = (int) r1
            int r4 = r4 + r1
            r11.set(r5, r3, r1, r4)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1074v
            int r4 = r0.f317a
            java.lang.Object[] r0 = r0.f318b
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0 = r29
            r1 = 0
            r2 = r7
            r3 = r10
            r0.n(r1, r2, r3, r4, r5)
        L_0x175d:
            int r0 = r9.f1057c
            float r0 = (float) r0
            float r0 = r0 + r10
            float r0 = r0 + r22
            int r15 = (int) r0
            android.content.res.Resources r0 = r29.getResources()
            r1 = 2131886956(0x7f12036c, float:1.9408505E38)
            java.lang.String r0 = r0.getString(r1)
            int r1 = r9.f1057c
            int r1 = r1 + r13
            r9.f1058d = r1
            android.text.TextPaint r1 = r9.f1065l
            int r2 = r14.f723h
            float r2 = (float) r2
            r1.setTextSize(r2)
            android.text.TextPaint r1 = r9.f1064k
            int r2 = r14.f724i
            r3 = 2
            int r2 = r2 * r3
            int r3 = r14.f723h
            int r2 = r2 - r3
            float r2 = (float) r2
            r1.setTextSize(r2)
            r1 = 1
            if (r8 != r1) goto L_0x17ad
            int r1 = r9.f1057c
            int r2 = r15 + r1
            float r3 = (float) r15
            float r3 = r3 + r10
            float r1 = (float) r1
            float r3 = r3 - r1
            int r1 = (int) r3
            float r3 = (float) r7
            float r3 = r3 + r12
            int r3 = (int) r3
            r11.set(r2, r7, r1, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1074v
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r1 = r15
            r2 = r7
            r3 = r10
            r0.d(r1, r2, r3, r4, r5)
            goto L_0x17fb
        L_0x17ad:
            r1 = 2
            if (r8 != r1) goto L_0x17d1
            int r1 = r9.f1057c
            int r2 = r15 + r1
            float r3 = (float) r15
            float r3 = r3 + r10
            float r1 = (float) r1
            float r3 = r3 - r1
            int r1 = (int) r3
            float r3 = (float) r7
            float r3 = r3 + r12
            int r3 = (int) r3
            r11.set(r2, r7, r1, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1074v
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r1 = r15
            r2 = r7
            r3 = r10
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x17fb
        L_0x17d1:
            int r1 = r9.f1057c
            int r1 = r1 + r15
            double r2 = (double) r10
            double r2 = r2 / r19
            int r2 = (int) r2
            int r1 = r1 + r2
            int r3 = (int) r12
            int r3 = r3 + r7
            int r2 = r2 + r3
            r4 = 1077936128(0x40400000, float:3.0)
            float r5 = r10 * r4
            double r4 = (double) r5
            double r4 = r4 / r19
            int r4 = (int) r4
            int r5 = r15 + r4
            int r3 = r3 + r4
            r11.set(r1, r2, r5, r3)
            r1 = 1
            r6.a(r1, r0, r11)
            H.i r0 = r9.f1074v
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r1 = r15
            r2 = r7
            r3 = r10
            r0.n(r1, r2, r3, r4, r5)
        L_0x17fb:
            float r0 = (float) r15
            int r1 = r9.f1057c
            float r1 = (float) r1
            float r1 = r1 + r10
            float r1 = r1 + r0
            int r1 = (int) r1
            android.content.res.Resources r0 = r29.getResources()
            r2 = 2131886343(0x7f120107, float:1.9407262E38)
            java.lang.String r0 = r0.getString(r2)
            int r2 = r9.f1057c
            int r13 = r13 + r2
            r9.f1058d = r13
            android.text.TextPaint r2 = r9.f1065l
            int r3 = r14.f723h
            float r3 = (float) r3
            r2.setTextSize(r3)
            android.text.TextPaint r2 = r9.f1064k
            int r3 = r14.f724i
            r4 = 2
            int r3 = r3 * r4
            int r4 = r14.f723h
            int r3 = r3 - r4
            float r3 = (float) r3
            r2.setTextSize(r3)
            r2 = 1
            if (r8 != r2) goto L_0x184a
            int r2 = r9.f1057c
            int r3 = r1 + r2
            float r4 = (float) r1
            float r4 = r4 + r10
            float r2 = (float) r2
            float r4 = r4 - r2
            int r2 = (int) r4
            float r4 = (float) r7
            float r4 = r4 + r12
            int r4 = (int) r4
            r11.set(r3, r7, r2, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1074v
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r2 = r7
            r3 = r10
            r0.d(r1, r2, r3, r4, r5)
            goto L_0x1896
        L_0x184a:
            r2 = 2
            if (r8 != r2) goto L_0x186d
            int r2 = r9.f1057c
            int r3 = r1 + r2
            float r4 = (float) r1
            float r4 = r4 + r10
            float r2 = (float) r2
            float r4 = r4 - r2
            int r2 = (int) r4
            float r4 = (float) r7
            float r4 = r4 + r12
            int r4 = (int) r4
            r11.set(r3, r7, r2, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1074v
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r2 = r7
            r3 = r10
            r0.c(r1, r2, r3, r4, r5)
            goto L_0x1896
        L_0x186d:
            int r2 = r9.f1057c
            int r2 = r2 + r1
            double r3 = (double) r10
            double r3 = r3 / r19
            int r3 = (int) r3
            int r2 = r2 + r3
            int r4 = (int) r12
            int r4 = r4 + r7
            int r3 = r3 + r4
            r5 = 1077936128(0x40400000, float:3.0)
            float r8 = r10 * r5
            double r12 = (double) r8
            double r12 = r12 / r19
            int r5 = (int) r12
            int r8 = r1 + r5
            int r4 = r4 + r5
            r11.set(r2, r3, r8, r4)
            r2 = 1
            r6.a(r2, r0, r11)
            H.i r0 = r9.f1074v
            int r4 = r0.f317a
            r5 = 0
            r0 = r29
            r2 = r7
            r3 = r10
            r0.n(r1, r2, r3, r4, r5)
        L_0x1896:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.C0056t.onDraw(android.graphics.Canvas):void");
    }

    public void setTitleSize(int i2) {
        TextPaint textPaint = this.f1081c.f1066m;
        this.g.getClass();
        textPaint.setTextSize((float) i2);
    }
}
