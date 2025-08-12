package com.google.android.material.search;

import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class k implements View.OnTouchListener {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SearchView f4251c;

    public /* synthetic */ k(SearchView searchView) {
        this.f4251c = searchView;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f4251c.lambda$setUpContentOnTouchListener$3(view, motionEvent);
    }
}
