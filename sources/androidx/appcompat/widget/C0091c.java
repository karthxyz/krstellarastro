package androidx.appcompat.widget;

import android.view.View;
import k.C0355b;

/* renamed from: androidx.appcompat.widget.c  reason: case insensitive filesystem */
public final class C0091c implements View.OnClickListener {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f2399c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f2400d;

    public /* synthetic */ C0091c(Object obj, int i2) {
        this.f2399c = i2;
        this.f2400d = obj;
    }

    public final void onClick(View view) {
        switch (this.f2399c) {
            case 0:
                ((C0355b) this.f2400d).a();
                return;
            default:
                ((Toolbar) this.f2400d).collapseActionView();
                return;
        }
    }
}
