package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;
import p.C0379f;

public final class B implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: c  reason: collision with root package name */
    public C0284y f3783c;

    /* renamed from: d  reason: collision with root package name */
    public ViewGroup f3784d;

    public final boolean onPreDraw() {
        ViewGroup viewGroup = this.f3784d;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        ArrayList arrayList = C.f3787c;
        ViewGroup viewGroup2 = this.f3784d;
        if (!arrayList.remove(viewGroup2)) {
            return true;
        }
        C0379f b3 = C.b();
        ArrayList arrayList2 = (ArrayList) b3.get(viewGroup2);
        ArrayList arrayList3 = null;
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
            b3.put(viewGroup2, arrayList2);
        } else if (arrayList2.size() > 0) {
            arrayList3 = new ArrayList(arrayList2);
        }
        C0284y yVar = this.f3783c;
        arrayList2.add(yVar);
        yVar.addListener(new A(this, b3));
        yVar.captureValues(viewGroup2, false);
        if (arrayList3 != null) {
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                ((C0284y) it.next()).resume(viewGroup2);
            }
        }
        yVar.playTransition(viewGroup2);
        return true;
    }

    public final void onViewAttachedToWindow(View view) {
    }

    public final void onViewDetachedFromWindow(View view) {
        ViewGroup viewGroup = this.f3784d;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        ArrayList arrayList = C.f3787c;
        ViewGroup viewGroup2 = this.f3784d;
        arrayList.remove(viewGroup2);
        ArrayList arrayList2 = (ArrayList) C.b().get(viewGroup2);
        if (arrayList2 != null && arrayList2.size() > 0) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((C0284y) it.next()).resume(viewGroup2);
            }
        }
        this.f3783c.clearValues(true);
    }
}
