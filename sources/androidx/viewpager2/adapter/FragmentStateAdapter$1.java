package androidx.viewpager2.adapter;

import android.widget.FrameLayout;
import androidx.core.view.C0144b0;
import androidx.lifecycle.C0219m;
import androidx.lifecycle.C0225t;
import androidx.lifecycle.r;
import java.util.WeakHashMap;

class FragmentStateAdapter$1 implements r {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ e f4002c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ d f4003d;

    public FragmentStateAdapter$1(d dVar, e eVar) {
        this.f4003d = dVar;
        this.f4002c = eVar;
    }

    public final void a(C0225t tVar, C0219m mVar) {
        d dVar = this.f4003d;
        if (!dVar.f4017b.K()) {
            tVar.getLifecycle().b(this);
            e eVar = this.f4002c;
            WeakHashMap weakHashMap = C0144b0.f2916a;
            if (((FrameLayout) eVar.itemView).isAttachedToWindow()) {
                dVar.f(eVar);
            }
        }
    }
}
