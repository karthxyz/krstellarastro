package androidx.core.view;

import M.a;
import android.view.View;
import android.view.autofill.AutofillId;
import com.guruvashishta.brahmaved.R;
import java.util.Objects;
import p.C0384k;

public abstract class U {
    /* JADX WARNING: type inference failed for: r0v1, types: [android.view.View$OnUnhandledKeyEventListener, java.lang.Object] */
    public static void a(View view, Z z2) {
        C0384k kVar = (C0384k) view.getTag(R.id.tag_unhandled_key_listeners);
        if (kVar == null) {
            kVar = new C0384k();
            view.setTag(R.id.tag_unhandled_key_listeners, kVar);
        }
        Objects.requireNonNull(z2);
        ? obj = new Object();
        kVar.put(z2, obj);
        view.addOnUnhandledKeyEventListener(obj);
    }

    public static CharSequence b(View view) {
        return view.getAccessibilityPaneTitle();
    }

    public static boolean c(View view) {
        return view.isAccessibilityHeading();
    }

    public static boolean d(View view) {
        return view.isScreenReaderFocusable();
    }

    public static void e(View view, Z z2) {
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
        C0384k kVar = (C0384k) view.getTag(R.id.tag_unhandled_key_listeners);
        if (kVar != null && (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) kVar.get(z2)) != null) {
            view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }
    }

    public static <T> T f(View view, int i2) {
        return view.requireViewById(i2);
    }

    public static void g(View view, boolean z2) {
        view.setAccessibilityHeading(z2);
    }

    public static void h(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    public static void i(View view, a aVar) {
        view.setAutofillId((AutofillId) null);
    }

    public static void j(View view, boolean z2) {
        view.setScreenReaderFocusable(z2);
    }
}
