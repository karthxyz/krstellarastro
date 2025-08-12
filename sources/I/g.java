package I;

import D0.i;
import android.os.Build;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import java.util.Objects;

public final class g {

    /* renamed from: a  reason: collision with root package name */
    public final TextPaint f1238a;

    /* renamed from: b  reason: collision with root package name */
    public final TextDirectionHeuristic f1239b;

    /* renamed from: c  reason: collision with root package name */
    public final int f1240c;

    /* renamed from: d  reason: collision with root package name */
    public final int f1241d;

    public g(PrecomputedText.Params params) {
        this.f1238a = params.getTextPaint();
        this.f1239b = params.getTextDirection();
        this.f1240c = params.getBreakStrategy();
        this.f1241d = params.getHyphenationFrequency();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0082, code lost:
        if (r3.getTextLocales().equals(r5.getTextLocales()) == false) goto L_0x00af;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0091, code lost:
        if (r3.getTextLocale().equals(r5.getTextLocale()) == false) goto L_0x00af;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r8) {
        /*
            r7 = this;
            r0 = 1
            if (r8 != r7) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r8 instanceof I.g
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            I.g r8 = (I.g) r8
            int r1 = android.os.Build.VERSION.SDK_INT
            int r3 = r8.f1240c
            int r4 = r7.f1240c
            if (r4 == r3) goto L_0x0016
            goto L_0x00af
        L_0x0016:
            int r3 = r7.f1241d
            int r4 = r8.f1241d
            if (r3 == r4) goto L_0x001e
            goto L_0x00af
        L_0x001e:
            android.text.TextPaint r3 = r7.f1238a
            float r4 = r3.getTextSize()
            android.text.TextPaint r5 = r8.f1238a
            float r6 = r5.getTextSize()
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 == 0) goto L_0x0030
            goto L_0x00af
        L_0x0030:
            float r4 = r3.getTextScaleX()
            float r6 = r5.getTextScaleX()
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 == 0) goto L_0x003e
            goto L_0x00af
        L_0x003e:
            float r4 = r3.getTextSkewX()
            float r6 = r5.getTextSkewX()
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 == 0) goto L_0x004b
            goto L_0x00af
        L_0x004b:
            float r4 = r3.getLetterSpacing()
            float r6 = r5.getLetterSpacing()
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 == 0) goto L_0x0058
            goto L_0x00af
        L_0x0058:
            java.lang.String r4 = r3.getFontFeatureSettings()
            java.lang.String r6 = r5.getFontFeatureSettings()
            boolean r4 = android.text.TextUtils.equals(r4, r6)
            if (r4 != 0) goto L_0x0067
            goto L_0x00af
        L_0x0067:
            int r4 = r3.getFlags()
            int r6 = r5.getFlags()
            if (r4 == r6) goto L_0x0072
            goto L_0x00af
        L_0x0072:
            r4 = 24
            if (r1 < r4) goto L_0x0085
            android.os.LocaleList r1 = r3.getTextLocales()
            android.os.LocaleList r4 = r5.getTextLocales()
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L_0x0094
            goto L_0x00af
        L_0x0085:
            java.util.Locale r1 = r3.getTextLocale()
            java.util.Locale r4 = r5.getTextLocale()
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L_0x0094
            goto L_0x00af
        L_0x0094:
            android.graphics.Typeface r1 = r3.getTypeface()
            if (r1 != 0) goto L_0x00a1
            android.graphics.Typeface r1 = r5.getTypeface()
            if (r1 == 0) goto L_0x00b0
            goto L_0x00af
        L_0x00a1:
            android.graphics.Typeface r1 = r3.getTypeface()
            android.graphics.Typeface r3 = r5.getTypeface()
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L_0x00b0
        L_0x00af:
            return r2
        L_0x00b0:
            android.text.TextDirectionHeuristic r1 = r7.f1239b
            android.text.TextDirectionHeuristic r8 = r8.f1239b
            if (r1 != r8) goto L_0x00b7
            goto L_0x00b8
        L_0x00b7:
            r0 = r2
        L_0x00b8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: I.g.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        TextDirectionHeuristic textDirectionHeuristic = this.f1239b;
        int i2 = Build.VERSION.SDK_INT;
        int i3 = this.f1241d;
        int i4 = this.f1240c;
        TextPaint textPaint = this.f1238a;
        if (i2 >= 24) {
            return Objects.hash(new Object[]{Float.valueOf(textPaint.getTextSize()), Float.valueOf(textPaint.getTextScaleX()), Float.valueOf(textPaint.getTextSkewX()), Float.valueOf(textPaint.getLetterSpacing()), Integer.valueOf(textPaint.getFlags()), textPaint.getTextLocales(), textPaint.getTypeface(), Boolean.valueOf(textPaint.isElegantTextHeight()), textDirectionHeuristic, Integer.valueOf(i4), Integer.valueOf(i3)});
        }
        return Objects.hash(new Object[]{Float.valueOf(textPaint.getTextSize()), Float.valueOf(textPaint.getTextScaleX()), Float.valueOf(textPaint.getTextSkewX()), Float.valueOf(textPaint.getLetterSpacing()), Integer.valueOf(textPaint.getFlags()), textPaint.getTextLocale(), textPaint.getTypeface(), Boolean.valueOf(textPaint.isElegantTextHeight()), textDirectionHeuristic, Integer.valueOf(i4), Integer.valueOf(i3)});
    }

    public final String toString() {
        StringBuilder sb;
        Object textLocale;
        StringBuilder sb2 = new StringBuilder("{");
        StringBuilder sb3 = new StringBuilder("textSize=");
        TextPaint textPaint = this.f1238a;
        sb3.append(textPaint.getTextSize());
        sb2.append(sb3.toString());
        sb2.append(", textScaleX=" + textPaint.getTextScaleX());
        sb2.append(", textSkewX=" + textPaint.getTextSkewX());
        int i2 = Build.VERSION.SDK_INT;
        sb2.append(", letterSpacing=" + textPaint.getLetterSpacing());
        sb2.append(", elegantTextHeight=" + textPaint.isElegantTextHeight());
        if (i2 >= 24) {
            sb = new StringBuilder(", textLocale=");
            textLocale = textPaint.getTextLocales();
        } else {
            sb = new StringBuilder(", textLocale=");
            textLocale = textPaint.getTextLocale();
        }
        sb.append(textLocale);
        sb2.append(sb.toString());
        sb2.append(", typeface=" + textPaint.getTypeface());
        if (i2 >= 26) {
            sb2.append(", variationSettings=" + textPaint.getFontVariationSettings());
        }
        sb2.append(", textDir=" + this.f1239b);
        sb2.append(", breakStrategy=" + this.f1240c);
        sb2.append(", hyphenationFrequency=" + this.f1241d);
        sb2.append("}");
        return sb2.toString();
    }

    public g(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i2, int i3) {
        if (Build.VERSION.SDK_INT >= 29) {
            i.h(textPaint).setBreakStrategy(i2).setHyphenationFrequency(i3).setTextDirection(textDirectionHeuristic).build();
        }
        this.f1238a = textPaint;
        this.f1239b = textDirectionHeuristic;
        this.f1240c = i2;
        this.f1241d = i3;
    }
}
