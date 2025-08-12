package K1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: K1.c  reason: case insensitive filesystem */
public final class C0511c {

    /* renamed from: a  reason: collision with root package name */
    public final C0509a f6032a;

    /* renamed from: b  reason: collision with root package name */
    public final List f6033b;

    /* renamed from: c  reason: collision with root package name */
    public final List f6034c;

    public C0511c(C0509a aVar, ArrayList arrayList, ArrayList arrayList2) {
        this.f6032a = aVar;
        this.f6033b = Collections.unmodifiableList(arrayList);
        this.f6034c = Collections.unmodifiableList(arrayList2 == null ? Collections.emptyList() : arrayList2);
    }
}
