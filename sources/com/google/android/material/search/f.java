package com.google.android.material.search;

import android.view.View;

public final /* synthetic */ class f implements View.OnClickListener {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f4243c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ SearchView f4244d;

    public /* synthetic */ f(SearchView searchView, int i2) {
        this.f4243c = i2;
        this.f4244d = searchView;
    }

    public final void onClick(View view) {
        switch (this.f4243c) {
            case 0:
                this.f4244d.lambda$setUpBackButton$1(view);
                return;
            case 1:
                this.f4244d.lambda$setUpClearButton$2(view);
                return;
            default:
                this.f4244d.lambda$setupWithSearchBar$7(view);
                return;
        }
    }
}
