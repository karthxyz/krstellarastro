package V0;

import f1.g;
import java.util.Map;

public final class d implements Map.Entry {

    /* renamed from: c  reason: collision with root package name */
    public final e f1823c;

    /* renamed from: d  reason: collision with root package name */
    public final int f1824d;

    public d(e eVar, int i2) {
        g.e(eVar, "map");
        this.f1823c = eVar;
        this.f1824d = i2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (!g.a(entry.getKey(), getKey()) || !g.a(entry.getValue(), getValue())) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final Object getKey() {
        return this.f1823c.f1825c[this.f1824d];
    }

    public final Object getValue() {
        Object[] objArr = this.f1823c.f1826d;
        g.b(objArr);
        return objArr[this.f1824d];
    }

    public final int hashCode() {
        int i2;
        Object key = getKey();
        int i3 = 0;
        if (key != null) {
            i2 = key.hashCode();
        } else {
            i2 = 0;
        }
        Object value = getValue();
        if (value != null) {
            i3 = value.hashCode();
        }
        return i2 ^ i3;
    }

    public final Object setValue(Object obj) {
        e eVar = this.f1823c;
        eVar.b();
        Object[] objArr = eVar.f1826d;
        if (objArr == null) {
            int length = eVar.f1825c.length;
            if (length >= 0) {
                objArr = new Object[length];
                eVar.f1826d = objArr;
            } else {
                throw new IllegalArgumentException("capacity must be non-negative.".toString());
            }
        }
        int i2 = this.f1824d;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
