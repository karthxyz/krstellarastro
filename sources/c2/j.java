package c2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class j extends HashMap implements Cloneable {
    public final void b(Object obj, String str) {
        Object obj2 = super.get(str);
        Object b3 = h.b(obj2, obj);
        if (obj2 != b3) {
            super.put(str, b3);
        }
    }

    public final Object clone() {
        j jVar = (j) super.clone();
        for (Map.Entry entry : jVar.entrySet()) {
            Object value = entry.getValue();
            if (value == null) {
                value = null;
            } else if (value instanceof List) {
                value = new ArrayList((List) value);
            }
            entry.setValue(value);
        }
        return jVar;
    }

    public final Object get(Object obj) {
        Object obj2 = super.get(obj);
        int s2 = h.s(obj2);
        if (s2 == 0) {
            return null;
        }
        if (s2 == 1) {
            return h.r(obj2, 0);
        }
        if (obj2 == null) {
            return null;
        }
        if (obj2 instanceof List) {
            return (List) obj2;
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(obj2);
        return arrayList;
    }

    public final Object h(Object obj) {
        Object obj2 = super.get(obj);
        if (h.s(obj2) == 0) {
            return null;
        }
        return h.r(obj2, 0);
    }

    public final Object put(Object obj, Object obj2) {
        return super.put(obj, h.b((Object) null, obj2));
    }

    public final void putAll(Map map) {
        boolean z2 = map instanceof j;
        for (Map.Entry entry : map.entrySet()) {
            if (z2) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value == null) {
                    value = null;
                } else if (value instanceof List) {
                    value = new ArrayList((List) value);
                }
                super.put(key, value);
            } else {
                put(entry.getKey(), entry.getValue());
            }
        }
    }
}
