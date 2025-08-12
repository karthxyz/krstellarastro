package com.google.android.material.search;

import android.view.View;
import androidx.core.view.C0179x;
import androidx.core.view.L0;
import com.google.android.material.internal.ViewUtils;

public final /* synthetic */ class i implements ViewUtils.OnApplyWindowInsetsListener, C0179x {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SearchView f4250c;

    public /* synthetic */ i(SearchView searchView) {
        this.f4250c = searchView;
    }

    public L0 onApplyWindowInsets(View view, L0 l02) {
        return this.f4250c.lambda$setUpStatusBarSpacerInsetListener$5(view, l02);
    }

    public L0 onApplyWindowInsets(View view, L0 l02, ViewUtils.RelativePadding relativePadding) {
        return this.f4250c.lambda$setUpToolbarInsetListener$4(view, l02, relativePadding);
    }
}
