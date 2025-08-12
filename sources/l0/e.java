package l0;

import B.d;
import android.database.DatabaseErrorHandler;

public final /* synthetic */ class e implements DatabaseErrorHandler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f5204a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d f5205b;

    public /* synthetic */ e(d dVar, d dVar2) {
        this.f5204a = dVar;
        this.f5205b = dVar2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x004e, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x004f, code lost:
        if (r2 != null) goto L_0x0051;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0051, code lost:
        r1 = r2.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0059, code lost:
        if (r1.hasNext() != false) goto L_0x005b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x005b, code lost:
        r2 = ((android.util.Pair) r1.next()).second;
        f1.g.d(r2, "p.second");
        B.d.c((java.lang.String) r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x006c, code lost:
        r0 = r1.getPath();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0070, code lost:
        if (r0 != null) goto L_0x0072;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0072, code lost:
        B.d.c(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0075, code lost:
        throw r4;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:8:0x004a */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x004e A[ExcHandler: all (r4v2 'th' java.lang.Throwable A[CUSTOM_DECLARE]), PHI: r2 
      PHI: (r2v5 java.util.List<android.util.Pair<java.lang.String, java.lang.String>>) = (r2v4 java.util.List<android.util.Pair<java.lang.String, java.lang.String>>), (r2v11 java.util.List<android.util.Pair<java.lang.String, java.lang.String>>), (r2v11 java.util.List<android.util.Pair<java.lang.String, java.lang.String>>) binds: [B:6:0x0046, B:8:0x004a, B:9:?] A[DONT_GENERATE, DONT_INLINE], Splitter:B:6:0x0046] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0093  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onCorruption(android.database.sqlite.SQLiteDatabase r4) {
        /*
            r3 = this;
            java.lang.String r0 = "$callback"
            B.d r1 = r3.f5204a
            f1.g.e(r1, r0)
            l0.d r0 = r3.f5205b
            java.lang.String r1 = "$dbRef"
            f1.g.e(r0, r1)
            int r1 = l0.g.f5208p
            java.lang.String r1 = "dbObj"
            f1.g.d(r4, r1)
            l0.c r4 = android.support.v4.media.session.b.q(r0, r4)
            java.lang.String r0 = "p.second"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Corruption reported by sqlite on database: "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r2 = ".path"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "SupportSQLite"
            android.util.Log.e(r2, r1)
            android.database.sqlite.SQLiteDatabase r1 = r4.f5202c
            boolean r2 = r1.isOpen()
            if (r2 != 0) goto L_0x0045
            java.lang.String r4 = r1.getPath()
            if (r4 == 0) goto L_0x009a
        L_0x0041:
            B.d.c(r4)
            goto L_0x009a
        L_0x0045:
            r2 = 0
            java.util.List r2 = r1.getAttachedDbs()     // Catch:{ SQLiteException -> 0x004a, all -> 0x004e }
        L_0x004a:
            r4.close()     // Catch:{ IOException -> 0x0076, all -> 0x004e }
            goto L_0x0076
        L_0x004e:
            r4 = move-exception
            if (r2 == 0) goto L_0x006c
            java.util.Iterator r1 = r2.iterator()
        L_0x0055:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0075
            java.lang.Object r2 = r1.next()
            android.util.Pair r2 = (android.util.Pair) r2
            java.lang.Object r2 = r2.second
            f1.g.d(r2, r0)
            java.lang.String r2 = (java.lang.String) r2
            B.d.c(r2)
            goto L_0x0055
        L_0x006c:
            java.lang.String r0 = r1.getPath()
            if (r0 == 0) goto L_0x0075
            B.d.c(r0)
        L_0x0075:
            throw r4
        L_0x0076:
            if (r2 == 0) goto L_0x0093
            java.util.Iterator r4 = r2.iterator()
        L_0x007c:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L_0x009a
            java.lang.Object r1 = r4.next()
            android.util.Pair r1 = (android.util.Pair) r1
            java.lang.Object r1 = r1.second
            f1.g.d(r1, r0)
            java.lang.String r1 = (java.lang.String) r1
            B.d.c(r1)
            goto L_0x007c
        L_0x0093:
            java.lang.String r4 = r1.getPath()
            if (r4 == 0) goto L_0x009a
            goto L_0x0041
        L_0x009a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l0.e.onCorruption(android.database.sqlite.SQLiteDatabase):void");
    }
}
