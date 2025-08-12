package androidx.viewpager2.adapter;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import s0.i;

public final class a extends i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4007a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4008b;

    public a() {
        this.f4007a = 1;
        this.f4008b = new ArrayList(3);
    }

    public final void onPageScrollStateChanged(int i2) {
        switch (this.f4007a) {
            case 0:
                ((c) this.f4008b).b(false);
                return;
            default:
                try {
                    Iterator it = ((ArrayList) this.f4008b).iterator();
                    while (it.hasNext()) {
                        ((i) it.next()).onPageScrollStateChanged(i2);
                    }
                    return;
                } catch (ConcurrentModificationException e2) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e2);
                }
        }
    }

    public void onPageScrolled(int i2, float f2, int i3) {
        switch (this.f4007a) {
            case 1:
                try {
                    Iterator it = ((ArrayList) this.f4008b).iterator();
                    while (it.hasNext()) {
                        ((i) it.next()).onPageScrolled(i2, f2, i3);
                    }
                    return;
                } catch (ConcurrentModificationException e2) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e2);
                }
            default:
                return;
        }
    }

    public final void onPageSelected(int i2) {
        switch (this.f4007a) {
            case 0:
                ((c) this.f4008b).b(false);
                return;
            default:
                try {
                    Iterator it = ((ArrayList) this.f4008b).iterator();
                    while (it.hasNext()) {
                        ((i) it.next()).onPageSelected(i2);
                    }
                    return;
                } catch (ConcurrentModificationException e2) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e2);
                }
        }
    }

    public a(c cVar) {
        this.f4007a = 0;
        this.f4008b = cVar;
    }
}
