package androidx.fragment.app;

import G.d;
import android.util.Log;
import android.view.View;
import androidx.activity.result.g;
import androidx.activity.result.h;
import androidx.lifecycle.C;
import androidx.lifecycle.C0225t;

/* renamed from: androidx.fragment.app.v  reason: case insensitive filesystem */
public final class C0202v implements C, d {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f3367c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f3368d;

    public /* synthetic */ C0202v(Object obj, int i2) {
        this.f3367c = i2;
        this.f3368d = obj;
    }

    public void a() {
        ((t0) this.f3368d).a();
    }

    public void b(Object obj) {
        if (((C0225t) obj) != null) {
            C0198q qVar = (C0198q) this.f3368d;
            if (qVar.mShowsDialog) {
                View requireView = qVar.requireView();
                if (requireView.getParent() != null) {
                    throw new IllegalStateException("DialogFragment can not be attached to a container view");
                } else if (qVar.mDialog != null) {
                    if (Log.isLoggable("FragmentManager", 3)) {
                        Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + qVar.mDialog);
                    }
                    qVar.mDialog.setContentView(requireView);
                }
            }
        }
    }

    public Object c() {
        switch (this.f3367c) {
            case 0:
                Fragment fragment = (Fragment) this.f3368d;
                I i2 = fragment.mHost;
                if (i2 instanceof h) {
                    return ((h) i2).getActivityResultRegistry();
                }
                return fragment.requireActivity().getActivityResultRegistry();
            default:
                return (g) this.f3368d;
        }
    }
}
