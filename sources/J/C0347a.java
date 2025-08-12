package j;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import java.util.Locale;

/* renamed from: j.a  reason: case insensitive filesystem */
public final class C0347a implements TransformationMethod {

    /* renamed from: a  reason: collision with root package name */
    public Locale f5107a;

    public final CharSequence getTransformation(CharSequence charSequence, View view) {
        if (charSequence != null) {
            return charSequence.toString().toUpperCase(this.f5107a);
        }
        return null;
    }

    public final void onFocusChanged(View view, CharSequence charSequence, boolean z2, int i2, Rect rect) {
    }
}
