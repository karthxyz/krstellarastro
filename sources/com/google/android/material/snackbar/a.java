package com.google.android.material.snackbar;

import android.view.View;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Snackbar f4269c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f4270d;

    public /* synthetic */ a(Snackbar snackbar, View.OnClickListener onClickListener) {
        this.f4269c = snackbar;
        this.f4270d = onClickListener;
    }

    public final void onClick(View view) {
        this.f4269c.lambda$setAction$0(this.f4270d, view);
    }
}
