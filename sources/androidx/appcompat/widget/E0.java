package androidx.appcompat.widget;

import android.view.View;
import android.view.inputmethod.InputMethodManager;

public final class E0 implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f2271c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ View f2272d;

    public /* synthetic */ E0(int i2, View view) {
        this.f2271c = i2;
        this.f2272d = view;
    }

    public final void run() {
        switch (this.f2271c) {
            case 0:
                F0 f02 = (F0) this.f2272d;
                f02.f2289t = null;
                f02.drawableStateChanged();
                return;
            case 1:
                SearchView$SearchAutoComplete searchView$SearchAutoComplete = (SearchView$SearchAutoComplete) this.f2272d;
                if (searchView$SearchAutoComplete.f2352d) {
                    ((InputMethodManager) searchView$SearchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchView$SearchAutoComplete, 0);
                    searchView$SearchAutoComplete.f2352d = false;
                    return;
                }
                return;
            default:
                ((Toolbar) this.f2272d).showOverflowMenu();
                return;
        }
    }
}
