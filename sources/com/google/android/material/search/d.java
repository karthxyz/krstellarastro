package com.google.android.material.search;

import android.view.View;
import com.google.android.material.appbar.AppBarLayout;

public final /* synthetic */ class d implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SearchBarAnimationHelper f4237c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ SearchBar f4238d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ View f4239f;
    public final /* synthetic */ AppBarLayout g;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ boolean f4240i;

    public /* synthetic */ d(SearchBarAnimationHelper searchBarAnimationHelper, SearchBar searchBar, View view, AppBarLayout appBarLayout, boolean z2) {
        this.f4237c = searchBarAnimationHelper;
        this.f4238d = searchBar;
        this.f4239f = view;
        this.g = appBarLayout;
        this.f4240i = z2;
    }

    public final void run() {
        this.f4237c.lambda$startExpandAnimation$0(this.f4238d, this.f4239f, this.g, this.f4240i);
    }
}
