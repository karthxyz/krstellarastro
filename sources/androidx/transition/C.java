package androidx.transition;

import android.view.ViewGroup;
import com.google.common.math.a;
import com.guruvashishta.brahmaved.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p.C0379f;
import p.C0384k;

public abstract class C {

    /* renamed from: a  reason: collision with root package name */
    public static final C0261a f3785a = new C0261a();

    /* renamed from: b  reason: collision with root package name */
    public static final ThreadLocal f3786b = new ThreadLocal();

    /* renamed from: c  reason: collision with root package name */
    public static final ArrayList f3787c = new ArrayList();

    /* JADX WARNING: type inference failed for: r0v5, types: [androidx.transition.B, android.view.ViewTreeObserver$OnPreDrawListener, java.lang.Object, android.view.View$OnAttachStateChangeListener] */
    public static void a(ViewGroup viewGroup, C0284y yVar) {
        ArrayList arrayList = f3787c;
        if (!arrayList.contains(viewGroup) && viewGroup.isLaidOut()) {
            arrayList.add(viewGroup);
            if (yVar == null) {
                yVar = f3785a;
            }
            C0284y clone = yVar.clone();
            ArrayList arrayList2 = (ArrayList) b().get(viewGroup);
            if (arrayList2 != null && arrayList2.size() > 0) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((C0284y) it.next()).pause(viewGroup);
                }
            }
            if (clone != null) {
                clone.captureValues(viewGroup, true);
            }
            a.n(viewGroup.getTag(R.id.transition_current_scene));
            viewGroup.setTag(R.id.transition_current_scene, (Object) null);
            if (clone != null) {
                ? obj = new Object();
                obj.f3783c = clone;
                obj.f3784d = viewGroup;
                viewGroup.addOnAttachStateChangeListener(obj);
                viewGroup.getViewTreeObserver().addOnPreDrawListener(obj);
            }
        }
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [p.f, java.lang.Object, p.k] */
    public static C0379f b() {
        C0379f fVar;
        ThreadLocal threadLocal = f3786b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (fVar = (C0379f) weakReference.get()) != null) {
            return fVar;
        }
        ? kVar = new C0384k();
        threadLocal.set(new WeakReference(kVar));
        return kVar;
    }
}
