package g0;

import C0.j;
import U0.f;
import android.util.Log;
import f1.g;
import h0.C0339a;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import u0.C0437k;
import u0.C0439m;

public final class q implements C0439m {

    /* renamed from: c  reason: collision with root package name */
    public final LinkedHashMap f4988c;

    public q(int i2) {
        switch (i2) {
            case 1:
                this.f4988c = new LinkedHashMap();
                return;
            default:
                this.f4988c = new LinkedHashMap();
                return;
        }
    }

    public boolean a(j jVar) {
        return this.f4988c.containsKey(jVar);
    }

    public C0437k b(j jVar) {
        g.e(jVar, "id");
        return (C0437k) this.f4988c.remove(jVar);
    }

    public List c(String str) {
        g.e(str, "workSpecId");
        LinkedHashMap linkedHashMap = this.f4988c;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (g.a(((j) entry.getKey()).f140a, str)) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        for (j remove : linkedHashMap2.keySet()) {
            linkedHashMap.remove(remove);
        }
        return f.Q(linkedHashMap2.values());
    }

    public C0437k d(j jVar) {
        LinkedHashMap linkedHashMap = this.f4988c;
        Object obj = linkedHashMap.get(jVar);
        if (obj == null) {
            obj = new C0437k(jVar);
            linkedHashMap.put(jVar, obj);
        }
        return (C0437k) obj;
    }

    public void e(C0339a... aVarArr) {
        g.e(aVarArr, "migrations");
        for (C0339a aVar : aVarArr) {
            int i2 = aVar.f5074a;
            LinkedHashMap linkedHashMap = this.f4988c;
            Integer valueOf = Integer.valueOf(i2);
            Object obj = linkedHashMap.get(valueOf);
            if (obj == null) {
                obj = new TreeMap();
                linkedHashMap.put(valueOf, obj);
            }
            TreeMap treeMap = (TreeMap) obj;
            int i3 = aVar.f5075b;
            if (treeMap.containsKey(Integer.valueOf(i3))) {
                Log.w("ROOM", "Overriding migration " + treeMap.get(Integer.valueOf(i3)) + " with " + aVar);
            }
            treeMap.put(Integer.valueOf(i3), aVar);
        }
    }
}
