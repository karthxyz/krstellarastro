package O;

import C.j;
import K.p;
import K.x;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import androidx.core.view.C0144b0;
import androidx.core.view.C0147d;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer;
import com.google.android.datatransport.runtime.scheduling.persistence.ClientHealthMetricsStore;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.material.bottomsheet.BottomSheetDragHandleView;
import com.google.android.material.canvas.CanvasCompat;
import com.google.android.material.carousel.MaskableFrameLayout;
import com.google.android.material.navigation.NavigationView;
import f1.g;
import k0.C0367a;
import k0.b;
import k0.c;
import l0.h;

public final /* synthetic */ class d implements SynchronizationGuard.CriticalSection, x, CanvasCompat.CanvasOperation, b {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f1729c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f1730d;

    public /* synthetic */ d(Object obj, int i2) {
        this.f1729c = i2;
        this.f1730d = obj;
    }

    public boolean a(j jVar, int i2, Bundle bundle) {
        j jVar2;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 25 && (i2 & 1) != 0) {
            try {
                ((h) jVar.f101d).d();
                Parcelable parcelable = (Parcelable) ((h) jVar.f101d).b();
                if (bundle == null) {
                    bundle = new Bundle();
                } else {
                    bundle = new Bundle(bundle);
                }
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e2) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e2);
                return false;
            }
        }
        ClipDescription a3 = ((h) jVar.f101d).a();
        h hVar = (h) jVar.f101d;
        ClipData clipData = new ClipData(a3, new ClipData.Item(hVar.c()));
        if (i3 >= 31) {
            jVar2 = new j(clipData, 2);
        } else {
            C0147d dVar = new C0147d();
            dVar.f2923d = clipData;
            dVar.f2924f = 2;
            jVar2 = dVar;
        }
        jVar2.l(hVar.e());
        jVar2.setExtras(bundle);
        if (C0144b0.k((View) this.f1730d, jVar2.build()) == null) {
            return true;
        }
        return false;
    }

    public c b(C0367a aVar) {
        Context context = (Context) this.f1730d;
        g.e(context, "context");
        B.d dVar = aVar.f5179c;
        g.e(dVar, "callback");
        String str = aVar.f5178b;
        if (str != null && str.length() != 0) {
            return new h(context, str, dVar, true, true);
        }
        throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.".toString());
    }

    public Object execute() {
        switch (this.f1729c) {
            case 1:
                return Integer.valueOf(((EventStore) this.f1730d).cleanUp());
            case 2:
                return ((ClientHealthMetricsStore) this.f1730d).loadClientMetrics();
            case 3:
                return ((Uploader) this.f1730d).lambda$logAndUpdateState$6();
            default:
                return ((WorkInitializer) this.f1730d).lambda$ensureContextsScheduled$0();
        }
    }

    public boolean perform(View view, p pVar) {
        return ((BottomSheetDragHandleView) this.f1730d).lambda$onBottomSheetStateChanged$0(view, (p) null);
    }

    public void run(Canvas canvas) {
        switch (this.f1729c) {
            case 6:
                ((MaskableFrameLayout) this.f1730d).lambda$dispatchDraw$1(canvas);
                return;
            default:
                ((NavigationView) this.f1730d).lambda$dispatchDraw$0(canvas);
                return;
        }
    }
}
