package androidx.lifecycle;

import a0.C0076c;
import android.app.Application;
import android.os.Bundle;
import f1.g;
import j0.C0351d;
import j0.C0353f;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;
import java.util.List;

public final class S implements X {

    /* renamed from: c  reason: collision with root package name */
    public final Application f3438c;

    /* renamed from: d  reason: collision with root package name */
    public final W f3439d;

    /* renamed from: f  reason: collision with root package name */
    public final Bundle f3440f;
    public final C0221o g;

    /* renamed from: i  reason: collision with root package name */
    public final C0351d f3441i;

    public S(Application application, C0353f fVar, Bundle bundle) {
        W w2;
        g.e(fVar, "owner");
        this.f3441i = fVar.getSavedStateRegistry();
        this.g = fVar.getLifecycle();
        this.f3440f = bundle;
        this.f3438c = application;
        if (application != null) {
            if (W.f3454i == null) {
                W.f3454i = new W(application);
            }
            w2 = W.f3454i;
            g.b(w2);
        } else {
            w2 = new W((Application) null);
        }
        this.f3439d = w2;
    }

    public final U a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return b(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: androidx.lifecycle.SavedStateHandleController} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v2, resolved type: androidx.lifecycle.SavedStateHandleController} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: androidx.lifecycle.SavedStateHandleController} */
    /* JADX WARNING: type inference failed for: r10v17, types: [androidx.lifecycle.V, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final androidx.lifecycle.U b(java.lang.String r10, java.lang.Class r11) {
        /*
            r9 = this;
            r0 = 1
            r1 = 0
            androidx.lifecycle.o r2 = r9.g
            if (r2 == 0) goto L_0x00b3
            java.lang.Class<androidx.lifecycle.a> r3 = androidx.lifecycle.C0207a.class
            boolean r3 = r3.isAssignableFrom(r11)
            if (r3 == 0) goto L_0x0019
            android.app.Application r4 = r9.f3438c
            if (r4 == 0) goto L_0x0019
            java.util.List r4 = androidx.lifecycle.T.f3446a
        L_0x0014:
            java.lang.reflect.Constructor r4 = androidx.lifecycle.T.a(r11, r4)
            goto L_0x001c
        L_0x0019:
            java.util.List r4 = androidx.lifecycle.T.f3447b
            goto L_0x0014
        L_0x001c:
            if (r4 != 0) goto L_0x003e
            android.app.Application r10 = r9.f3438c
            if (r10 == 0) goto L_0x0029
            androidx.lifecycle.W r10 = r9.f3439d
            androidx.lifecycle.U r10 = r10.a(r11)
            goto L_0x003d
        L_0x0029:
            androidx.lifecycle.V r10 = androidx.lifecycle.V.f3453f
            if (r10 != 0) goto L_0x0034
            androidx.lifecycle.V r10 = new androidx.lifecycle.V
            r10.<init>()
            androidx.lifecycle.V.f3453f = r10
        L_0x0034:
            androidx.lifecycle.V r10 = androidx.lifecycle.V.f3453f
            f1.g.b(r10)
            androidx.lifecycle.U r10 = r10.a(r11)
        L_0x003d:
            return r10
        L_0x003e:
            j0.d r5 = r9.f3441i
            f1.g.b(r5)
            android.os.Bundle r6 = r9.f3440f
            android.os.Bundle r7 = r5.a(r10)
            java.lang.Class[] r8 = androidx.lifecycle.L.f3415f
            androidx.lifecycle.L r6 = androidx.lifecycle.N.b(r7, r6)
            androidx.lifecycle.SavedStateHandleController r7 = new androidx.lifecycle.SavedStateHandleController
            r7.<init>(r10, r6)
            r7.b(r2, r5)
            r10 = r2
            androidx.lifecycle.v r10 = (androidx.lifecycle.C0227v) r10
            androidx.lifecycle.n r10 = r10.f3475c
            androidx.lifecycle.n r8 = androidx.lifecycle.C0220n.f3466d
            if (r10 == r8) goto L_0x0072
            androidx.lifecycle.n r8 = androidx.lifecycle.C0220n.g
            int r10 = r10.compareTo(r8)
            if (r10 < 0) goto L_0x0069
            goto L_0x0072
        L_0x0069:
            androidx.lifecycle.LegacySavedStateHandleController$tryToAddRecreator$1 r10 = new androidx.lifecycle.LegacySavedStateHandleController$tryToAddRecreator$1
            r10.<init>(r2, r5)
            r2.a(r10)
            goto L_0x0075
        L_0x0072:
            r5.e()
        L_0x0075:
            if (r3 == 0) goto L_0x0087
            android.app.Application r10 = r9.f3438c
            if (r10 == 0) goto L_0x0087
            r2 = 2
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r2[r1] = r10
            r2[r0] = r6
            androidx.lifecycle.U r10 = androidx.lifecycle.T.b(r11, r4, r2)
            goto L_0x008f
        L_0x0087:
            java.lang.Object[] r10 = new java.lang.Object[r0]
            r10[r1] = r6
            androidx.lifecycle.U r10 = androidx.lifecycle.T.b(r11, r4, r10)
        L_0x008f:
            java.lang.String r11 = "androidx.lifecycle.savedstate.vm.tag"
            java.util.HashMap r0 = r10.f3448a
            monitor-enter(r0)
            java.util.HashMap r1 = r10.f3448a     // Catch:{ all -> 0x00a2 }
            java.lang.Object r1 = r1.get(r11)     // Catch:{ all -> 0x00a2 }
            if (r1 != 0) goto L_0x00a4
            java.util.HashMap r2 = r10.f3448a     // Catch:{ all -> 0x00a2 }
            r2.put(r11, r7)     // Catch:{ all -> 0x00a2 }
            goto L_0x00a4
        L_0x00a2:
            r10 = move-exception
            goto L_0x00b1
        L_0x00a4:
            monitor-exit(r0)     // Catch:{ all -> 0x00a2 }
            if (r1 != 0) goto L_0x00a8
            goto L_0x00a9
        L_0x00a8:
            r7 = r1
        L_0x00a9:
            boolean r11 = r10.f3450c
            if (r11 == 0) goto L_0x00b0
            androidx.lifecycle.U.a(r7)
        L_0x00b0:
            return r10
        L_0x00b1:
            monitor-exit(r0)     // Catch:{ all -> 0x00a2 }
            throw r10
        L_0x00b3:
            java.lang.UnsupportedOperationException r10 = new java.lang.UnsupportedOperationException
            java.lang.String r11 = "SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras)."
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.S.b(java.lang.String, java.lang.Class):androidx.lifecycle.U");
    }

    public final U n(Class cls, C0076c cVar) {
        List list;
        V v2 = V.f3452d;
        LinkedHashMap linkedHashMap = cVar.f1878a;
        String str = (String) linkedHashMap.get(v2);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        } else if (linkedHashMap.get(N.f3426a) != null && linkedHashMap.get(N.f3427b) != null) {
            Application application = (Application) linkedHashMap.get(V.f3451c);
            boolean isAssignableFrom = C0207a.class.isAssignableFrom(cls);
            if (!isAssignableFrom || application == null) {
                list = T.f3447b;
            } else {
                list = T.f3446a;
            }
            Constructor a3 = T.a(cls, list);
            if (a3 == null) {
                return this.f3439d.n(cls, cVar);
            }
            if (!isAssignableFrom || application == null) {
                return T.b(cls, a3, N.c(cVar));
            }
            return T.b(cls, a3, application, N.c(cVar));
        } else if (this.g != null) {
            return b(str, cls);
        } else {
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
    }
}
