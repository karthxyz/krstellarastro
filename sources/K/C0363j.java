package k;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.v1;
import androidx.core.view.C0164l0;
import androidx.core.view.C0166m0;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: k.j  reason: case insensitive filesystem */
public final class C0363j {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f5171a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public long f5172b = -1;

    /* renamed from: c  reason: collision with root package name */
    public Interpolator f5173c;

    /* renamed from: d  reason: collision with root package name */
    public C0166m0 f5174d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f5175e;

    /* renamed from: f  reason: collision with root package name */
    public final v1 f5176f = new v1(this);

    public final void a() {
        if (this.f5175e) {
            Iterator it = this.f5171a.iterator();
            while (it.hasNext()) {
                ((C0164l0) it.next()).b();
            }
            this.f5175e = false;
        }
    }

    public final void b() {
        View view;
        if (!this.f5175e) {
            Iterator it = this.f5171a.iterator();
            while (it.hasNext()) {
                C0164l0 l0Var = (C0164l0) it.next();
                long j2 = this.f5172b;
                if (j2 >= 0) {
                    l0Var.c(j2);
                }
                Interpolator interpolator = this.f5173c;
                if (!(interpolator == null || (view = (View) l0Var.f2947a.get()) == null)) {
                    view.animate().setInterpolator(interpolator);
                }
                if (this.f5174d != null) {
                    l0Var.d(this.f5176f);
                }
                View view2 = (View) l0Var.f2947a.get();
                if (view2 != null) {
                    view2.animate().start();
                }
            }
            this.f5175e = true;
        }
    }
}
