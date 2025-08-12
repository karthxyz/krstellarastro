package androidx.appcompat.widget;

import B.o;
import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import androidx.activity.h;
import java.lang.ref.WeakReference;

/* renamed from: androidx.appcompat.widget.d0  reason: case insensitive filesystem */
public final class C0095d0 extends o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2412a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f2413b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ WeakReference f2414c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0107i0 f2415d;

    public C0095d0(C0107i0 i0Var, int i2, int i3, WeakReference weakReference) {
        this.f2415d = i0Var;
        this.f2412a = i2;
        this.f2413b = i3;
        this.f2414c = weakReference;
    }

    public final void onFontRetrievalFailed(int i2) {
    }

    public final void onFontRetrieved(Typeface typeface) {
        int i2;
        boolean z2;
        if (Build.VERSION.SDK_INT >= 28 && (i2 = this.f2412a) != -1) {
            if ((this.f2413b & 2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            typeface = C0105h0.a(typeface, i2, z2);
        }
        C0107i0 i0Var = this.f2415d;
        if (i0Var.f2431m) {
            i0Var.f2430l = typeface;
            TextView textView = (TextView) this.f2414c.get();
            if (textView != null) {
                boolean isAttachedToWindow = textView.isAttachedToWindow();
                int i3 = i0Var.f2428j;
                if (isAttachedToWindow) {
                    textView.post(new h(i3, (Object) textView, (Object) typeface, 2));
                } else {
                    textView.setTypeface(typeface, i3);
                }
            }
        }
    }
}
