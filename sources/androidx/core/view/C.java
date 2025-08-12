package androidx.core.view;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.google.android.material.internal.ViewUtils;

public final /* synthetic */ class C implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f2867c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ View f2868d;

    public /* synthetic */ C(int i2, View view) {
        this.f2867c = i2;
        this.f2868d = view;
    }

    public final void run() {
        switch (this.f2867c) {
            case 0:
                View view = this.f2868d;
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                return;
            case 1:
                this.f2868d.requestLayout();
                return;
            default:
                ViewUtils.requestFocusAndShowKeyboard(this.f2868d, false);
                return;
        }
    }
}
