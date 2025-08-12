package androidx.transition;

import android.view.View;
import java.util.ArrayList;

/* renamed from: androidx.transition.j  reason: case insensitive filesystem */
public final class C0270j implements C0282w {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f3843a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f3844b;

    public C0270j(View view, ArrayList arrayList) {
        this.f3843a = view;
        this.f3844b = arrayList;
    }

    public final void onTransitionCancel(C0284y yVar) {
    }

    public final void onTransitionEnd(C0284y yVar) {
        yVar.removeListener(this);
        this.f3843a.setVisibility(8);
        ArrayList arrayList = this.f3844b;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((View) arrayList.get(i2)).setVisibility(0);
        }
    }

    public final void onTransitionPause(C0284y yVar) {
    }

    public final void onTransitionResume(C0284y yVar) {
    }

    public final void onTransitionStart(C0284y yVar) {
        yVar.removeListener(this);
        yVar.addListener(this);
    }

    public final void onTransitionEnd(C0284y yVar, boolean z2) {
        onTransitionEnd(yVar);
    }

    public final void onTransitionStart(C0284y yVar, boolean z2) {
        onTransitionStart(yVar);
    }
}
