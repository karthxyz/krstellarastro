package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: androidx.core.view.h0  reason: case insensitive filesystem */
public final class C0156h0 implements Iterator {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f2938c;

    /* renamed from: d  reason: collision with root package name */
    public int f2939d;

    /* renamed from: f  reason: collision with root package name */
    public final Object f2940f;

    public /* synthetic */ C0156h0(Object obj, int i2) {
        this.f2938c = i2;
        this.f2940f = obj;
    }

    public final boolean hasNext() {
        switch (this.f2938c) {
            case 0:
                if (this.f2939d < ((ViewGroup) this.f2940f).getChildCount()) {
                    return true;
                }
                return false;
            default:
                if (this.f2939d < ((Object[]) this.f2940f).length) {
                    return true;
                }
                return false;
        }
    }

    public final Object next() {
        switch (this.f2938c) {
            case 0:
                int i2 = this.f2939d;
                this.f2939d = i2 + 1;
                View childAt = ((ViewGroup) this.f2940f).getChildAt(i2);
                if (childAt != null) {
                    return childAt;
                }
                throw new IndexOutOfBoundsException();
            default:
                try {
                    int i3 = this.f2939d;
                    this.f2939d = i3 + 1;
                    return ((Object[]) this.f2940f)[i3];
                } catch (ArrayIndexOutOfBoundsException e2) {
                    this.f2939d--;
                    throw new NoSuchElementException(e2.getMessage());
                }
        }
    }

    public final void remove() {
        switch (this.f2938c) {
            case 0:
                int i2 = this.f2939d - 1;
                this.f2939d = i2;
                ((ViewGroup) this.f2940f).removeViewAt(i2);
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
