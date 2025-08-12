package androidx.appcompat.view.menu;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;
import k.C0356c;

public final class s extends FrameLayout implements C0356c {

    /* renamed from: c  reason: collision with root package name */
    public final CollapsibleActionView f2155c;

    public s(View view) {
        super(view.getContext());
        this.f2155c = (CollapsibleActionView) view;
        addView(view);
    }
}
