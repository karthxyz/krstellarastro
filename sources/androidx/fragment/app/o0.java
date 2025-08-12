package androidx.fragment.app;

import android.view.View;
import androidx.core.view.C0144b0;
import androidx.core.view.O;
import java.util.ArrayList;
import java.util.WeakHashMap;

public final class o0 implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f3341c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ArrayList f3342d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ ArrayList f3343f;
    public final /* synthetic */ ArrayList g;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ ArrayList f3344i;

    public o0(int i2, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.f3341c = i2;
        this.f3342d = arrayList;
        this.f3343f = arrayList2;
        this.g = arrayList3;
        this.f3344i = arrayList4;
    }

    public final void run() {
        for (int i2 = 0; i2 < this.f3341c; i2++) {
            WeakHashMap weakHashMap = C0144b0.f2916a;
            O.v((View) this.f3342d.get(i2), (String) this.f3343f.get(i2));
            O.v((View) this.g.get(i2), (String) this.f3344i.get(i2));
        }
    }
}
