package androidx.emoji2.text;

import android.text.TextPaint;

public final class d implements g {

    /* renamed from: b  reason: collision with root package name */
    public static final ThreadLocal f3090b = new ThreadLocal();

    /* renamed from: a  reason: collision with root package name */
    public final TextPaint f3091a;

    public d() {
        TextPaint textPaint = new TextPaint();
        this.f3091a = textPaint;
        textPaint.setTextSize(10.0f);
    }
}
