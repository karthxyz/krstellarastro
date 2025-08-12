package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.lifecycle.b  reason: case insensitive filesystem */
public final class C0208b {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f3456a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final Map f3457b;

    public C0208b(HashMap hashMap) {
        this.f3457b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            C0219m mVar = (C0219m) entry.getValue();
            List list = (List) this.f3456a.get(mVar);
            if (list == null) {
                list = new ArrayList();
                this.f3456a.put(mVar, list);
            }
            list.add((C0209c) entry.getKey());
        }
    }

    public static void a(List list, C0225t tVar, C0219m mVar, Object obj) {
        if (list != null) {
            int size = list.size() - 1;
            while (size >= 0) {
                C0209c cVar = (C0209c) list.get(size);
                cVar.getClass();
                try {
                    int i2 = cVar.f3458a;
                    Method method = cVar.f3459b;
                    if (i2 == 0) {
                        method.invoke(obj, (Object[]) null);
                    } else if (i2 == 1) {
                        method.invoke(obj, new Object[]{tVar});
                    } else if (i2 == 2) {
                        method.invoke(obj, new Object[]{tVar, mVar});
                    }
                    size--;
                } catch (InvocationTargetException e2) {
                    throw new RuntimeException("Failed to call observer method", e2.getCause());
                } catch (IllegalAccessException e3) {
                    throw new RuntimeException(e3);
                }
            }
        }
    }
}
