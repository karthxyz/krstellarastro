package androidx.activity.result;

import A.a;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.C0220n;
import androidx.lifecycle.C0221o;
import androidx.lifecycle.C0225t;
import androidx.lifecycle.C0227v;
import androidx.lifecycle.r;
import com.google.android.gms.drive.ExecutionOptions;
import d.C0304a;
import g1.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public abstract class g {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f1981a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f1982b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f1983c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    public ArrayList f1984d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public final transient HashMap f1985e = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    public final HashMap f1986f = new HashMap();
    public final Bundle g = new Bundle();

    public final boolean a(int i2, int i3, Intent intent) {
        b bVar;
        String str = (String) this.f1981a.get(Integer.valueOf(i2));
        if (str == null) {
            return false;
        }
        e eVar = (e) this.f1985e.get(str);
        if (eVar == null || (bVar = eVar.f1977a) == null || !this.f1984d.contains(str)) {
            this.f1986f.remove(str);
            this.g.putParcelable(str, new a(i3, intent));
            return true;
        }
        bVar.a(eVar.f1978b.c(i3, intent));
        this.f1984d.remove(str);
        return true;
    }

    public abstract void b(int i2, C0304a aVar, Object obj);

    public final d c(String str, C0225t tVar, C0304a aVar, b bVar) {
        C0221o lifecycle = tVar.getLifecycle();
        C0227v vVar = (C0227v) lifecycle;
        if (vVar.f3475c.compareTo(C0220n.g) < 0) {
            e(str);
            HashMap hashMap = this.f1983c;
            f fVar = (f) hashMap.get(str);
            if (fVar == null) {
                fVar = new f(lifecycle);
            }
            ActivityResultRegistry$1 activityResultRegistry$1 = new ActivityResultRegistry$1(this, str, bVar, aVar);
            fVar.f1979a.a(activityResultRegistry$1);
            fVar.f1980b.add(activityResultRegistry$1);
            hashMap.put(str, fVar);
            return new d(this, str, aVar, 0);
        }
        throw new IllegalStateException("LifecycleOwner " + tVar + " is attempting to register while current state is " + vVar.f3475c + ". LifecycleOwners must call register before they are STARTED.");
    }

    public final d d(String str, C0304a aVar, b bVar) {
        e(str);
        this.f1985e.put(str, new e(aVar, bVar));
        HashMap hashMap = this.f1986f;
        if (hashMap.containsKey(str)) {
            Object obj = hashMap.get(str);
            hashMap.remove(str);
            bVar.a(obj);
        }
        Bundle bundle = this.g;
        a aVar2 = (a) bundle.getParcelable(str);
        if (aVar2 != null) {
            bundle.remove(str);
            bVar.a(aVar.c(aVar2.f1971c, aVar2.f1972d));
        }
        return new d(this, str, aVar, 1);
    }

    public final void e(String str) {
        HashMap hashMap = this.f1982b;
        if (((Integer) hashMap.get(str)) == null) {
            e.f5002c.getClass();
            int b3 = e.f5003d.b();
            while (true) {
                int i2 = b3 + ExecutionOptions.MAX_TRACKING_TAG_STRING_LENGTH;
                HashMap hashMap2 = this.f1981a;
                if (hashMap2.containsKey(Integer.valueOf(i2))) {
                    e.f5002c.getClass();
                    b3 = e.f5003d.b();
                } else {
                    hashMap2.put(Integer.valueOf(i2), str);
                    hashMap.put(str, Integer.valueOf(i2));
                    return;
                }
            }
        }
    }

    public final void f(String str) {
        Integer num;
        if (!this.f1984d.contains(str) && (num = (Integer) this.f1982b.remove(str)) != null) {
            this.f1981a.remove(num);
        }
        this.f1985e.remove(str);
        HashMap hashMap = this.f1986f;
        if (hashMap.containsKey(str)) {
            StringBuilder t2 = a.t("Dropping pending result for request ", str, ": ");
            t2.append(hashMap.get(str));
            Log.w("ActivityResultRegistry", t2.toString());
            hashMap.remove(str);
        }
        Bundle bundle = this.g;
        if (bundle.containsKey(str)) {
            StringBuilder t3 = a.t("Dropping pending result for request ", str, ": ");
            t3.append(bundle.getParcelable(str));
            Log.w("ActivityResultRegistry", t3.toString());
            bundle.remove(str);
        }
        HashMap hashMap2 = this.f1983c;
        f fVar = (f) hashMap2.get(str);
        if (fVar != null) {
            ArrayList arrayList = fVar.f1980b;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                fVar.f1979a.b((r) it.next());
            }
            arrayList.clear();
            hashMap2.remove(str);
        }
    }
}
