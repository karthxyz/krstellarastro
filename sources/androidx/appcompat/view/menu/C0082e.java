package androidx.appcompat.view.menu;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: androidx.appcompat.view.menu.e  reason: case insensitive filesystem */
public final class C0082e implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f2073c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ w f2074d;

    public /* synthetic */ C0082e(w wVar, int i2) {
        this.f2073c = i2;
        this.f2074d = wVar;
    }

    public final void onGlobalLayout() {
        switch (this.f2073c) {
            case 0:
                i iVar = (i) this.f2074d;
                if (iVar.a()) {
                    ArrayList arrayList = iVar.f2098q;
                    if (arrayList.size() > 0 && !((h) arrayList.get(0)).f2081a.f2332G) {
                        View view = iVar.f2105x;
                        if (view == null || !view.isShown()) {
                            iVar.dismiss();
                            return;
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((h) it.next()).f2081a.show();
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                F f2 = (F) this.f2074d;
                if (f2.a() && !f2.f2029q.f2332G) {
                    View view2 = f2.f2034v;
                    if (view2 == null || !view2.isShown()) {
                        f2.dismiss();
                        return;
                    } else {
                        f2.f2029q.show();
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
