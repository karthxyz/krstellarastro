package androidx.emoji2.text;

import U.a;
import a.C0073a;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import java.nio.ByteBuffer;

public final class v extends ReplacementSpan {

    /* renamed from: a  reason: collision with root package name */
    public final Paint.FontMetricsInt f3136a = new Paint.FontMetricsInt();

    /* renamed from: b  reason: collision with root package name */
    public final u f3137b;

    /* renamed from: c  reason: collision with root package name */
    public short f3138c = -1;

    /* renamed from: d  reason: collision with root package name */
    public float f3139d = 1.0f;

    /* renamed from: e  reason: collision with root package name */
    public TextPaint f3140e;

    public v(u uVar) {
        C0073a.g(uVar, "rasterizer cannot be null");
        this.f3137b = uVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0040, code lost:
        if ((r2 instanceof android.text.TextPaint) != false) goto L_0x0042;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0048, code lost:
        if ((r2 instanceof android.text.TextPaint) != false) goto L_0x0042;
     */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0087  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void draw(android.graphics.Canvas r14, java.lang.CharSequence r15, int r16, int r17, float r18, int r19, int r20, int r21, android.graphics.Paint r22) {
        /*
            r13 = this;
            r0 = r13
            r1 = r15
            r2 = r22
            boolean r3 = r1 instanceof android.text.Spanned
            r4 = 0
            if (r3 == 0) goto L_0x0046
            android.text.Spanned r1 = (android.text.Spanned) r1
            java.lang.Class<android.text.style.CharacterStyle> r3 = android.text.style.CharacterStyle.class
            r5 = r16
            r6 = r17
            java.lang.Object[] r1 = r1.getSpans(r5, r6, r3)
            android.text.style.CharacterStyle[] r1 = (android.text.style.CharacterStyle[]) r1
            int r3 = r1.length
            if (r3 == 0) goto L_0x003e
            int r3 = r1.length
            r5 = 1
            r6 = 0
            if (r3 != r5) goto L_0x0024
            r3 = r1[r6]
            if (r3 != r0) goto L_0x0024
            goto L_0x003e
        L_0x0024:
            android.text.TextPaint r3 = r0.f3140e
            if (r3 != 0) goto L_0x002f
            android.text.TextPaint r3 = new android.text.TextPaint
            r3.<init>()
            r0.f3140e = r3
        L_0x002f:
            r4 = r3
            r4.set(r2)
        L_0x0033:
            int r3 = r1.length
            if (r6 >= r3) goto L_0x004b
            r3 = r1[r6]
            r3.updateDrawState(r4)
            int r6 = r6 + 1
            goto L_0x0033
        L_0x003e:
            boolean r1 = r2 instanceof android.text.TextPaint
            if (r1 == 0) goto L_0x004b
        L_0x0042:
            r4 = r2
            android.text.TextPaint r4 = (android.text.TextPaint) r4
            goto L_0x004b
        L_0x0046:
            boolean r1 = r2 instanceof android.text.TextPaint
            if (r1 == 0) goto L_0x004b
            goto L_0x0042
        L_0x004b:
            if (r4 == 0) goto L_0x007b
            int r1 = r4.bgColor
            if (r1 == 0) goto L_0x007b
            short r1 = r0.f3138c
            float r1 = (float) r1
            float r8 = r18 + r1
            r1 = r19
            float r7 = (float) r1
            r1 = r21
            float r9 = (float) r1
            int r1 = r4.getColor()
            android.graphics.Paint$Style r3 = r4.getStyle()
            int r5 = r4.bgColor
            r4.setColor(r5)
            android.graphics.Paint$Style r5 = android.graphics.Paint.Style.FILL
            r4.setStyle(r5)
            r5 = r14
            r6 = r18
            r10 = r4
            r5.drawRect(r6, r7, r8, r9, r10)
            r4.setStyle(r3)
            r4.setColor(r1)
        L_0x007b:
            androidx.emoji2.text.j r1 = androidx.emoji2.text.j.a()
            r1.getClass()
            r1 = r20
            float r10 = (float) r1
            if (r4 == 0) goto L_0x0088
            r2 = r4
        L_0x0088:
            androidx.emoji2.text.u r1 = r0.f3137b
            C0.i r3 = r1.f3134b
            java.lang.Object r4 = r3.g
            android.graphics.Typeface r4 = (android.graphics.Typeface) r4
            android.graphics.Typeface r12 = r2.getTypeface()
            r2.setTypeface(r4)
            int r1 = r1.f3133a
            int r7 = r1 * 2
            r8 = 2
            java.lang.Object r1 = r3.f138d
            r6 = r1
            char[] r6 = (char[]) r6
            r5 = r14
            r9 = r18
            r11 = r2
            r5.drawText(r6, r7, r8, r9, r10, r11)
            r2.setTypeface(r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.v.draw(android.graphics.Canvas, java.lang.CharSequence, int, int, float, int, int, int, android.graphics.Paint):void");
    }

    public final int getSize(Paint paint, CharSequence charSequence, int i2, int i3, Paint.FontMetricsInt fontMetricsInt) {
        short s2;
        Paint.FontMetricsInt fontMetricsInt2 = this.f3136a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float abs = ((float) Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent)) * 1.0f;
        u uVar = this.f3137b;
        a c3 = uVar.c();
        int a3 = c3.a(14);
        short s3 = 0;
        if (a3 != 0) {
            s2 = ((ByteBuffer) c3.f1780d).getShort(a3 + c3.f1777a);
        } else {
            s2 = 0;
        }
        this.f3139d = abs / ((float) s2);
        a c4 = uVar.c();
        int a4 = c4.a(14);
        if (a4 != 0) {
            ((ByteBuffer) c4.f1780d).getShort(a4 + c4.f1777a);
        }
        a c5 = uVar.c();
        int a5 = c5.a(12);
        if (a5 != 0) {
            s3 = ((ByteBuffer) c5.f1780d).getShort(a5 + c5.f1777a);
        }
        short s4 = (short) ((int) (((float) s3) * this.f3139d));
        this.f3138c = s4;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s4;
    }
}
