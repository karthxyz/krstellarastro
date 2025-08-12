package androidx.coordinatorlayout.widget;

import J.d;
import java.util.ArrayList;
import java.util.HashSet;
import p.C0384k;

public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final d f2835a = new d(10);

    /* renamed from: b  reason: collision with root package name */
    public final C0384k f2836b = new C0384k(0);

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f2837c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public final HashSet f2838d = new HashSet();

    public final void a(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (!arrayList.contains(obj)) {
            if (!hashSet.contains(obj)) {
                hashSet.add(obj);
                ArrayList arrayList2 = (ArrayList) this.f2836b.get(obj);
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        a(arrayList2.get(i2), arrayList, hashSet);
                    }
                }
                hashSet.remove(obj);
                arrayList.add(obj);
                return;
            }
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
    }
}
