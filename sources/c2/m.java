package c2;

import java.util.Map;

public final class m implements Map.Entry {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ n f6348c;

    public m(n nVar) {
        this.f6348c = nVar;
    }

    public final Object getKey() {
        return null;
    }

    public final Object getValue() {
        return this.f6348c.f6352i;
    }

    public final Object setValue(Object obj) {
        n nVar = this.f6348c;
        Object obj2 = nVar.f6352i;
        nVar.f6352i = obj;
        return obj2;
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer("[:null=");
        stringBuffer.append(this.f6348c.f6352i);
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}
