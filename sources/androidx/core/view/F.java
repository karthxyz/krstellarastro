package androidx.core.view;

import U0.g;
import U0.l;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import k1.h;

public final class F implements Iterator {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f2883c;

    /* renamed from: d  reason: collision with root package name */
    public Iterator f2884d;

    /* renamed from: f  reason: collision with root package name */
    public final Object f2885f;

    public F(C0156h0 h0Var) {
        this.f2883c = 0;
        this.f2885f = new ArrayList();
        this.f2884d = h0Var;
    }

    public final boolean hasNext() {
        switch (this.f2883c) {
            case 0:
                return this.f2884d.hasNext();
            default:
                return this.f2884d.hasNext();
        }
    }

    public final Object next() {
        ViewGroup viewGroup;
        switch (this.f2883c) {
            case 0:
                Object next = this.f2884d.next();
                View view = (View) next;
                C0156h0 h0Var = null;
                if (view instanceof ViewGroup) {
                    viewGroup = (ViewGroup) view;
                } else {
                    viewGroup = null;
                }
                if (viewGroup != null) {
                    h0Var = new C0156h0(viewGroup, 0);
                }
                ArrayList arrayList = (ArrayList) this.f2885f;
                if (h0Var == null || !h0Var.hasNext()) {
                    while (!this.f2884d.hasNext() && (!arrayList.isEmpty())) {
                        if (!arrayList.isEmpty()) {
                            this.f2884d = (Iterator) arrayList.get(g.H(arrayList));
                            l.L(arrayList);
                        } else {
                            throw new NoSuchElementException("List is empty.");
                        }
                    }
                } else {
                    arrayList.add(this.f2884d);
                    this.f2884d = h0Var;
                }
                return next;
            default:
                return ((h) this.f2885f).f5189b.f(this.f2884d.next());
        }
    }

    public final void remove() {
        switch (this.f2883c) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public F(h hVar) {
        this.f2883c = 1;
        this.f2885f = hVar;
        this.f2884d = hVar.f5188a.iterator();
    }
}
