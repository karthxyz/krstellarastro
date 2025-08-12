package androidx.appcompat.widget;

import B0.a;
import C0.i;
import C0.o;
import C0.s;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.work.impl.WorkDatabase;
import com.guruvashishta.brahmaved.R;
import f1.g;
import java.util.ArrayList;
import t0.C0405a;

public final class A1 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2180a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f2181b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f2182c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f2183d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f2184e;

    /* renamed from: f  reason: collision with root package name */
    public final Object f2185f;
    public final Object g;

    public A1(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f2183d = layoutParams;
        this.f2184e = new Rect();
        this.f2185f = new int[2];
        this.g = new int[2];
        this.f2180a = context;
        View inflate = LayoutInflater.from(context).inflate(R.layout.abc_tooltip, (ViewGroup) null);
        this.f2181b = inflate;
        this.f2182c = (TextView) inflate.findViewById(R.id.message);
        layoutParams.setTitle(A1.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = com.google.android.material.R.style.Animation_AppCompat_Tooltip;
        layoutParams.flags = 24;
    }

    public A1(Context context, C0405a aVar, i iVar, a aVar2, WorkDatabase workDatabase, o oVar, ArrayList arrayList) {
        g.e(context, "context");
        g.e(aVar, "configuration");
        g.e(iVar, "workTaskExecutor");
        g.e(aVar2, "foregroundProcessor");
        g.e(workDatabase, "workDatabase");
        this.f2181b = aVar;
        this.f2182c = iVar;
        this.f2183d = aVar2;
        this.f2184e = workDatabase;
        this.f2185f = oVar;
        this.g = arrayList;
        Context applicationContext = context.getApplicationContext();
        g.d(applicationContext, "context.applicationContext");
        this.f2180a = applicationContext;
        new s(6);
    }
}
