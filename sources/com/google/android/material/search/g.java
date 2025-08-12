package com.google.android.material.search;

public final /* synthetic */ class g implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f4245c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ SearchView f4246d;

    public /* synthetic */ g(SearchView searchView, int i2) {
        this.f4245c = i2;
        this.f4246d = searchView;
    }

    public final void run() {
        switch (this.f4245c) {
            case 0:
                this.f4246d.lambda$clearFocusAndHideKeyboard$9();
                return;
            case 1:
                this.f4246d.lambda$requestFocusAndShowKeyboard$8();
                return;
            case 2:
                this.f4246d.show();
                return;
            default:
                this.f4246d.requestFocusAndShowKeyboardIfNeeded();
                return;
        }
    }
}
