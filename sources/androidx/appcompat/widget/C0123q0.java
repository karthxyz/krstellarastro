package androidx.appcompat.widget;

import android.text.StaticLayout;
import android.widget.TextView;

/* renamed from: androidx.appcompat.widget.q0  reason: case insensitive filesystem */
public abstract class C0123q0 {
    public abstract void a(StaticLayout.Builder builder, TextView textView);

    public boolean b(TextView textView) {
        return ((Boolean) C0124r0.e(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
    }
}
