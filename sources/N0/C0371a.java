package n0;

import C0.f;
import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import com.guruvashishta.brahmaved.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: n0.a  reason: case insensitive filesystem */
public final class C0371a {

    /* renamed from: d  reason: collision with root package name */
    public static volatile C0371a f5254d;

    /* renamed from: e  reason: collision with root package name */
    public static final Object f5255e = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f5256a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final HashSet f5257b = new HashSet();

    /* renamed from: c  reason: collision with root package name */
    public final Context f5258c;

    public C0371a(Context context) {
        this.f5258c = context.getApplicationContext();
    }

    public static C0371a c(Context context) {
        if (f5254d == null) {
            synchronized (f5255e) {
                try {
                    if (f5254d == null) {
                        f5254d = new C0371a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f5254d;
    }

    public final void a(Bundle bundle) {
        HashSet hashSet;
        String string = this.f5258c.getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    hashSet = this.f5257b;
                    if (!hasNext) {
                        break;
                    }
                    String next = it.next();
                    if (string.equals(bundle.getString(next, (String) null))) {
                        Class<?> cls = Class.forName(next);
                        if (b.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    b((Class) it2.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    public final Object b(Class cls, HashSet hashSet) {
        Object obj;
        if (f.t()) {
            try {
                Trace.beginSection(f.D(cls.getSimpleName()));
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (!hashSet.contains(cls)) {
            HashMap hashMap = this.f5256a;
            if (!hashMap.containsKey(cls)) {
                hashSet.add(cls);
                b bVar = (b) cls.getDeclaredConstructor((Class[]) null).newInstance((Object[]) null);
                List<Class> dependencies = bVar.dependencies();
                if (!dependencies.isEmpty()) {
                    for (Class cls2 : dependencies) {
                        if (!hashMap.containsKey(cls2)) {
                            b(cls2, hashSet);
                        }
                    }
                }
                obj = bVar.a(this.f5258c);
                hashSet.remove(cls);
                hashMap.put(cls, obj);
            } else {
                obj = hashMap.get(cls);
            }
            Trace.endSection();
            return obj;
        }
        String name = cls.getName();
        throw new IllegalStateException("Cannot initialize " + name + ". Cycle detected.");
    }
}
