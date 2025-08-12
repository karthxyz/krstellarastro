package androidx.recyclerview.widget;

import android.view.View;
import com.google.android.gms.common.api.Api;
import java.util.List;

/* renamed from: androidx.recyclerview.widget.x  reason: case insensitive filesystem */
public final class C0258x {

    /* renamed from: a  reason: collision with root package name */
    public boolean f3752a;

    /* renamed from: b  reason: collision with root package name */
    public int f3753b;

    /* renamed from: c  reason: collision with root package name */
    public int f3754c;

    /* renamed from: d  reason: collision with root package name */
    public int f3755d;

    /* renamed from: e  reason: collision with root package name */
    public int f3756e;

    /* renamed from: f  reason: collision with root package name */
    public int f3757f;
    public int g;

    /* renamed from: h  reason: collision with root package name */
    public int f3758h;

    /* renamed from: i  reason: collision with root package name */
    public int f3759i;

    /* renamed from: j  reason: collision with root package name */
    public int f3760j;

    /* renamed from: k  reason: collision with root package name */
    public List f3761k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f3762l;

    public final void a(View view) {
        int layoutPosition;
        int layoutPosition2;
        int size = this.f3761k.size();
        View view2 = null;
        int i2 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        for (int i3 = 0; i3 < size; i3++) {
            View view3 = ((o0) this.f3761k.get(i3)).itemView;
            W w2 = (W) view3.getLayoutParams();
            if (view3 != view && !w2.f3560a.isRemoved() && (layoutPosition2 = (w2.f3560a.getLayoutPosition() - this.f3755d) * this.f3756e) >= 0 && layoutPosition2 < i2) {
                view2 = view3;
                if (layoutPosition2 == 0) {
                    break;
                }
                i2 = layoutPosition2;
            }
        }
        if (view2 == null) {
            layoutPosition = -1;
        } else {
            layoutPosition = ((W) view2.getLayoutParams()).f3560a.getLayoutPosition();
        }
        this.f3755d = layoutPosition;
    }

    public final View b(C0239d0 d0Var) {
        List list = this.f3761k;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                View view = ((o0) this.f3761k.get(i2)).itemView;
                W w2 = (W) view.getLayoutParams();
                if (!w2.f3560a.isRemoved() && this.f3755d == w2.f3560a.getLayoutPosition()) {
                    a(view);
                    return view;
                }
            }
            return null;
        }
        View view2 = d0Var.l(this.f3755d, Long.MAX_VALUE).itemView;
        this.f3755d += this.f3756e;
        return view2;
    }
}
