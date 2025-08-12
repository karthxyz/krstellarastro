package androidx.emoji2.text;

import T1.g;
import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

public final class x implements Spannable {

    /* renamed from: c  reason: collision with root package name */
    public boolean f3141c = false;

    /* renamed from: d  reason: collision with root package name */
    public Spannable f3142d;

    public x(Spannable spannable) {
        this.f3142d = spannable;
    }

    public final void a() {
        g gVar;
        Spannable spannable = this.f3142d;
        if (!this.f3141c) {
            if (Build.VERSION.SDK_INT < 28) {
                gVar = new g(12);
            } else {
                gVar = new g(12);
            }
            if (gVar.g(spannable)) {
                this.f3142d = new SpannableString(spannable);
            }
        }
        this.f3141c = true;
    }

    public final char charAt(int i2) {
        return this.f3142d.charAt(i2);
    }

    public final IntStream chars() {
        return this.f3142d.chars();
    }

    public final IntStream codePoints() {
        return this.f3142d.codePoints();
    }

    public final int getSpanEnd(Object obj) {
        return this.f3142d.getSpanEnd(obj);
    }

    public final int getSpanFlags(Object obj) {
        return this.f3142d.getSpanFlags(obj);
    }

    public final int getSpanStart(Object obj) {
        return this.f3142d.getSpanStart(obj);
    }

    public final Object[] getSpans(int i2, int i3, Class cls) {
        return this.f3142d.getSpans(i2, i3, cls);
    }

    public final int length() {
        return this.f3142d.length();
    }

    public final int nextSpanTransition(int i2, int i3, Class cls) {
        return this.f3142d.nextSpanTransition(i2, i3, cls);
    }

    public final void removeSpan(Object obj) {
        a();
        this.f3142d.removeSpan(obj);
    }

    public final void setSpan(Object obj, int i2, int i3, int i4) {
        a();
        this.f3142d.setSpan(obj, i2, i3, i4);
    }

    public final CharSequence subSequence(int i2, int i3) {
        return this.f3142d.subSequence(i2, i3);
    }

    public final String toString() {
        return this.f3142d.toString();
    }
}
