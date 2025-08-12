package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import androidx.core.view.C0166m0;
import androidx.transition.C0284y;
import androidx.vectordrawable.graphics.drawable.c;
import androidx.vectordrawable.graphics.drawable.h;
import java.util.ArrayList;

/* renamed from: androidx.appcompat.widget.d  reason: case insensitive filesystem */
public final class C0094d extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2410a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f2411b;

    public C0094d(C0166m0 m0Var, View view) {
        this.f2410a = 1;
        this.f2411b = m0Var;
    }

    public void onAnimationCancel(Animator animator) {
        switch (this.f2410a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f2411b;
                actionBarOverlayLayout.f2220E = null;
                actionBarOverlayLayout.f2233r = false;
                return;
            case 1:
                ((C0166m0) this.f2411b).onAnimationCancel();
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    public final void onAnimationEnd(Animator animator) {
        switch (this.f2410a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f2411b;
                actionBarOverlayLayout.f2220E = null;
                actionBarOverlayLayout.f2233r = false;
                return;
            case 1:
                ((C0166m0) this.f2411b).onAnimationEnd();
                return;
            case 2:
                ((C0284y) this.f2411b).end();
                animator.removeListener(this);
                return;
            default:
                h hVar = (h) this.f2411b;
                ArrayList arrayList = new ArrayList(hVar.f3890i);
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((c) arrayList.get(i2)).onAnimationEnd(hVar);
                }
                return;
        }
    }

    public void onAnimationStart(Animator animator) {
        switch (this.f2410a) {
            case 1:
                ((C0166m0) this.f2411b).a();
                return;
            case 3:
                h hVar = (h) this.f2411b;
                ArrayList arrayList = new ArrayList(hVar.f3890i);
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((c) arrayList.get(i2)).onAnimationStart(hVar);
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public /* synthetic */ C0094d(Object obj, int i2) {
        this.f2410a = i2;
        this.f2411b = obj;
    }
}
