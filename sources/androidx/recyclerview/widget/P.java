package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;

public abstract class P {

    /* renamed from: a  reason: collision with root package name */
    public N f3528a;

    /* renamed from: b  reason: collision with root package name */
    public ArrayList f3529b;

    /* renamed from: c  reason: collision with root package name */
    public long f3530c;

    /* renamed from: d  reason: collision with root package name */
    public long f3531d;

    /* renamed from: e  reason: collision with root package name */
    public long f3532e;

    /* renamed from: f  reason: collision with root package name */
    public long f3533f;

    public static void b(o0 o0Var) {
        int i2 = o0Var.mFlags;
        if (!o0Var.isInvalid() && (i2 & 4) == 0) {
            o0Var.getOldPosition();
            o0Var.getAbsoluteAdapterPosition();
        }
    }

    public abstract boolean a(o0 o0Var, o0 o0Var2, O o2, O o3);

    public final void c(o0 o0Var) {
        N n = this.f3528a;
        if (n != null) {
            F f2 = (F) n;
            f2.getClass();
            o0Var.setIsRecyclable(true);
            if (o0Var.mShadowedHolder != null && o0Var.mShadowingHolder == null) {
                o0Var.mShadowedHolder = null;
            }
            o0Var.mShadowingHolder = null;
            if (!o0Var.shouldBeKeptAsChild()) {
                View view = o0Var.itemView;
                RecyclerView recyclerView = f2.f3512c;
                if (!recyclerView.removeAnimatingView(view) && o0Var.isTmpDetached()) {
                    recyclerView.removeDetachedView(o0Var.itemView, false);
                }
            }
        }
    }

    public abstract void d(o0 o0Var);

    public abstract void e();

    public abstract boolean f();
}
