package S1;

import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class b extends a implements Serializable, Cloneable {

    /* renamed from: c  reason: collision with root package name */
    public final ConcurrentHashMap f6053c = new ConcurrentHashMap();

    public c b(Object obj, String str) {
        if (str == null) {
            return this;
        }
        ConcurrentHashMap concurrentHashMap = this.f6053c;
        if (obj != null) {
            concurrentHashMap.put(str, obj);
        } else {
            concurrentHashMap.remove(str);
        }
        return this;
    }

    public Object clone() {
        b bVar = (b) super.clone();
        for (Map.Entry entry : this.f6053c.entrySet()) {
            bVar.b(entry.getValue(), (String) entry.getKey());
        }
        return bVar;
    }

    public Object h(String str) {
        return this.f6053c.get(str);
    }

    public final String toString() {
        return "[parameters=" + this.f6053c + "]";
    }
}
