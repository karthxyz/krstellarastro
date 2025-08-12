package Y1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class l implements Iterator {

    /* renamed from: c  reason: collision with root package name */
    public int f6148c = 0;

    /* renamed from: d  reason: collision with root package name */
    public m f6149d = null;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f6150f;
    public final /* synthetic */ n g;

    public l(n nVar, int i2) {
        this.g = nVar;
        this.f6150f = i2;
    }

    public final boolean hasNext() {
        if (this.f6149d != null) {
            return true;
        }
        while (true) {
            int i2 = this.f6148c;
            n nVar = this.g;
            if (i2 >= nVar.f6162a.size()) {
                return false;
            }
            ArrayList arrayList = nVar.f6162a;
            int i3 = this.f6148c;
            this.f6148c = i3 + 1;
            m mVar = (m) arrayList.get(i3);
            if (mVar != null && mVar.g == this.f6150f) {
                this.f6149d = mVar;
                return true;
            }
        }
    }

    public final Object next() {
        if (this.f6149d != null || hasNext()) {
            m mVar = this.f6149d;
            this.f6149d = null;
            return mVar;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
