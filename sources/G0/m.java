package g0;

import C0.s;
import H0.C0016f0;
import V0.h;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import com.google.api.client.http.HttpMethods;
import f1.g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import l0.c;
import l0.j;
import m.f;

public final class m {
    public static final String[] n = {"UPDATE", HttpMethods.DELETE, "INSERT"};

    /* renamed from: a  reason: collision with root package name */
    public final WorkDatabase f4959a;

    /* renamed from: b  reason: collision with root package name */
    public final Map f4960b;

    /* renamed from: c  reason: collision with root package name */
    public final Map f4961c;

    /* renamed from: d  reason: collision with root package name */
    public final LinkedHashMap f4962d;

    /* renamed from: e  reason: collision with root package name */
    public final String[] f4963e;

    /* renamed from: f  reason: collision with root package name */
    public final AtomicBoolean f4964f = new AtomicBoolean(false);
    public volatile boolean g;

    /* renamed from: h  reason: collision with root package name */
    public volatile j f4965h;

    /* renamed from: i  reason: collision with root package name */
    public final k f4966i;

    /* renamed from: j  reason: collision with root package name */
    public final f f4967j;

    /* renamed from: k  reason: collision with root package name */
    public final Object f4968k;

    /* renamed from: l  reason: collision with root package name */
    public final Object f4969l;

    /* renamed from: m  reason: collision with root package name */
    public final C0016f0 f4970m;

    public m(WorkDatabase workDatabase, HashMap hashMap, HashMap hashMap2, String... strArr) {
        String str;
        g.e(workDatabase, "database");
        this.f4959a = workDatabase;
        this.f4960b = hashMap;
        this.f4961c = hashMap2;
        this.f4966i = new k(strArr.length);
        g.d(Collections.newSetFromMap(new IdentityHashMap()), "newSetFromMap(IdentityHashMap())");
        this.f4967j = new f();
        this.f4968k = new Object();
        this.f4969l = new Object();
        this.f4962d = new LinkedHashMap();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            String str2 = strArr[i2];
            Locale locale = Locale.US;
            g.d(locale, "US");
            String lowerCase = str2.toLowerCase(locale);
            g.d(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            this.f4962d.put(lowerCase, Integer.valueOf(i2));
            String str3 = (String) this.f4960b.get(strArr[i2]);
            if (str3 != null) {
                str = str3.toLowerCase(locale);
                g.d(str, "this as java.lang.String).toLowerCase(locale)");
            } else {
                str = null;
            }
            if (str != null) {
                lowerCase = str;
            }
            strArr2[i2] = lowerCase;
        }
        this.f4963e = strArr2;
        for (Map.Entry entry : this.f4960b.entrySet()) {
            Locale locale2 = Locale.US;
            g.d(locale2, "US");
            String lowerCase2 = ((String) entry.getValue()).toLowerCase(locale2);
            g.d(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            if (this.f4962d.containsKey(lowerCase2)) {
                String lowerCase3 = ((String) entry.getKey()).toLowerCase(locale2);
                g.d(lowerCase3, "this as java.lang.String).toLowerCase(locale)");
                LinkedHashMap linkedHashMap = this.f4962d;
                g.e(linkedHashMap, "<this>");
                Object obj = linkedHashMap.get(lowerCase2);
                if (obj != null || linkedHashMap.containsKey(lowerCase2)) {
                    linkedHashMap.put(lowerCase3, obj);
                } else {
                    throw new NoSuchElementException("Key " + lowerCase2 + " is missing in the map.");
                }
            }
        }
        this.f4970m = new C0016f0(this, 6);
    }

    public final void a(s sVar) {
        Object obj;
        l lVar;
        WorkDatabase workDatabase;
        c cVar;
        g.e(sVar, "observer");
        String[] strArr = (String[]) sVar.f189a;
        h hVar = new h();
        int i2 = 0;
        for (String str : strArr) {
            Locale locale = Locale.US;
            g.d(locale, "US");
            String lowerCase = str.toLowerCase(locale);
            g.d(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            Map map = this.f4961c;
            if (map.containsKey(lowerCase)) {
                String lowerCase2 = str.toLowerCase(locale);
                g.d(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                Object obj2 = map.get(lowerCase2);
                g.b(obj2);
                hVar.addAll((Collection) obj2);
            } else {
                hVar.add(str);
            }
        }
        C0.f.f(hVar);
        String[] strArr2 = (String[]) hVar.toArray(new String[0]);
        ArrayList arrayList = new ArrayList(strArr2.length);
        int length = strArr2.length;
        while (i2 < length) {
            String str2 = strArr2[i2];
            LinkedHashMap linkedHashMap = this.f4962d;
            Locale locale2 = Locale.US;
            g.d(locale2, "US");
            String lowerCase3 = str2.toLowerCase(locale2);
            g.d(lowerCase3, "this as java.lang.String).toLowerCase(locale)");
            Integer num = (Integer) linkedHashMap.get(lowerCase3);
            if (num != null) {
                arrayList.add(num);
                i2++;
            } else {
                throw new IllegalArgumentException("There is no table with name ".concat(str2));
            }
        }
        int[] P2 = U0.f.P(arrayList);
        l lVar2 = new l(sVar, P2, strArr2);
        synchronized (this.f4967j) {
            f fVar = this.f4967j;
            m.c a3 = fVar.a(sVar);
            if (a3 != null) {
                obj = a3.f5241d;
            } else {
                m.c cVar2 = new m.c(sVar, lVar2);
                fVar.g++;
                m.c cVar3 = fVar.f5247d;
                if (cVar3 == null) {
                    fVar.f5246c = cVar2;
                } else {
                    cVar3.f5242f = cVar2;
                    cVar2.g = cVar3;
                }
                fVar.f5247d = cVar2;
                obj = null;
            }
            lVar = (l) obj;
        }
        if (lVar == null && this.f4966i.b(Arrays.copyOf(P2, P2.length)) && (cVar = workDatabase.f4053a) != null && cVar.n()) {
            e((workDatabase = this.f4959a).h().m());
        }
    }

    public final boolean b() {
        boolean z2;
        c cVar = this.f4959a.f4053a;
        if (cVar == null || !cVar.n()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            return false;
        }
        if (!this.g) {
            this.f4959a.h().m();
        }
        if (this.g) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0022, code lost:
        r3 = r2.f4959a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(C0.s r3) {
        /*
            r2 = this;
            java.lang.String r0 = "observer"
            f1.g.e(r3, r0)
            m.f r0 = r2.f4967j
            monitor-enter(r0)
            m.f r1 = r2.f4967j     // Catch:{ all -> 0x003b }
            java.lang.Object r3 = r1.b(r3)     // Catch:{ all -> 0x003b }
            g0.l r3 = (g0.l) r3     // Catch:{ all -> 0x003b }
            monitor-exit(r0)
            if (r3 == 0) goto L_0x003a
            g0.k r0 = r2.f4966i
            int[] r3 = r3.f4956b
            int r1 = r3.length
            int[] r3 = java.util.Arrays.copyOf(r3, r1)
            boolean r3 = r0.c(r3)
            if (r3 == 0) goto L_0x003a
            androidx.work.impl.WorkDatabase r3 = r2.f4959a
            l0.c r0 = r3.f4053a
            if (r0 == 0) goto L_0x003a
            boolean r0 = r0.n()
            r1 = 1
            if (r0 != r1) goto L_0x003a
            k0.c r3 = r3.h()
            l0.c r3 = r3.m()
            r2.e(r3)
        L_0x003a:
            return
        L_0x003b:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: g0.m.c(C0.s):void");
    }

    public final void d(c cVar, int i2) {
        cVar.g("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i2 + ", 0)");
        String str = this.f4963e[i2];
        String[] strArr = n;
        for (int i3 = 0; i3 < 3; i3++) {
            String str2 = strArr[i3];
            String str3 = "CREATE TEMP TRIGGER IF NOT EXISTS " + j.a(str, str2) + " AFTER " + str2 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + i2 + " AND invalidated = 0; END";
            g.d(str3, "StringBuilder().apply(builderAction).toString()");
            cVar.g(str3);
        }
    }

    public final void e(c cVar) {
        ReentrantReadWriteLock.ReadLock readLock;
        g.e(cVar, "database");
        if (!cVar.l()) {
            try {
                readLock = this.f4959a.f4060i.readLock();
                g.d(readLock, "readWriteLock.readLock()");
                readLock.lock();
                synchronized (this.f4968k) {
                    int[] a3 = this.f4966i.a();
                    if (a3 == null) {
                        readLock.unlock();
                        return;
                    }
                    if (cVar.o()) {
                        cVar.b();
                    } else {
                        cVar.a();
                    }
                    try {
                        int length = a3.length;
                        int i2 = 0;
                        int i3 = 0;
                        while (i2 < length) {
                            int i4 = a3[i2];
                            int i5 = i3 + 1;
                            if (i4 == 1) {
                                d(cVar, i3);
                            } else if (i4 == 2) {
                                String str = this.f4963e[i3];
                                String[] strArr = n;
                                for (int i6 = 0; i6 < 3; i6++) {
                                    String str2 = strArr[i6];
                                    String str3 = "DROP TRIGGER IF EXISTS " + j.a(str, str2);
                                    g.d(str3, "StringBuilder().apply(builderAction).toString()");
                                    cVar.g(str3);
                                }
                            }
                            i2++;
                            i3 = i5;
                        }
                        cVar.s();
                        cVar.f();
                        readLock.unlock();
                    } finally {
                        cVar.f();
                    }
                }
            } catch (SQLiteException | IllegalStateException e2) {
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e2);
            } catch (Throwable th) {
                readLock.unlock();
                throw th;
            }
        }
    }
}
