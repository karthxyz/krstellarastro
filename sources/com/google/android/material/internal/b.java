package com.google.android.material.internal;

import android.view.View;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f4231c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f4232d;

    public /* synthetic */ b(View view, boolean z2) {
        this.f4231c = view;
        this.f4232d = z2;
    }

    public final void run() {
        ViewUtils.showKeyboard(this.f4231c, this.f4232d);
    }
}
