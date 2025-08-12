package l1;

import e1.p;
import f1.g;
import java.util.Iterator;

public final class b implements k1.b {

    /* renamed from: a  reason: collision with root package name */
    public final CharSequence f5228a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5229b;

    /* renamed from: c  reason: collision with root package name */
    public final int f5230c;

    /* renamed from: d  reason: collision with root package name */
    public final p f5231d;

    public b(CharSequence charSequence, int i2, int i3, i iVar) {
        g.e(charSequence, "input");
        this.f5228a = charSequence;
        this.f5229b = i2;
        this.f5230c = i3;
        this.f5231d = iVar;
    }

    public final Iterator iterator() {
        return new a(this);
    }
}
