package C0;

import W1.d;
import Y1.j;
import Y1.w;
import Y1.x;
import Y1.z;
import Z1.a;
import a.C0073a;
import a2.b;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Rect;
import android.net.Uri;
import android.view.View;
import androidx.core.view.C0144b0;
import androidx.core.view.C0179x;
import androidx.core.view.L0;
import androidx.recyclerview.widget.v0;
import androidx.viewpager.widget.ViewPager;
import androidx.work.impl.WorkDatabase;
import com.google.api.client.http.HttpStatusCodes;
import f1.g;
import g0.q;
import g0.r;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import u0.C0437k;
import u0.C0439m;

public final class c implements C0179x, C0439m {

    /* renamed from: c  reason: collision with root package name */
    public Object f122c;

    /* renamed from: d  reason: collision with root package name */
    public Object f123d;

    public c(Context context, Uri uri) {
        this.f122c = context;
        this.f123d = uri;
    }

    public boolean a(j jVar) {
        boolean a3;
        synchronized (this.f123d) {
            a3 = ((C0439m) this.f122c).a(jVar);
        }
        return a3;
    }

    public C0437k b(j jVar) {
        C0437k b3;
        g.e(jVar, "id");
        synchronized (this.f123d) {
            b3 = ((C0439m) this.f122c).b(jVar);
        }
        return b3;
    }

    public List c(String str) {
        List c3;
        g.e(str, "workSpecId");
        synchronized (this.f123d) {
            c3 = ((C0439m) this.f122c).c(str);
        }
        return c3;
    }

    public C0437k d(j jVar) {
        C0437k d2;
        synchronized (this.f123d) {
            d2 = ((C0439m) this.f122c).d(jVar);
        }
        return d2;
    }

    public void e() {
        int[] iArr = (int[]) this.f122c;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        this.f123d = null;
    }

    public void f() {
        j jVar = (j) this.f123d;
        a aVar = jVar.f6130f;
        if (jVar.f6145w) {
            jVar.f6145w = false;
            jVar.e();
        }
    }

    public void g(int i2) {
        int[] iArr = (int[]) this.f122c;
        if (iArr == null) {
            int[] iArr2 = new int[(Math.max(i2, 10) + 1)];
            this.f122c = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i2 >= iArr.length) {
            int length = iArr.length;
            while (length <= i2) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.f122c = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = (int[]) this.f122c;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    public ArrayList h(String str) {
        r b3 = r.b(1, "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
        b3.c(1, str);
        WorkDatabase workDatabase = (WorkDatabase) this.f122c;
        workDatabase.b();
        Cursor v2 = C0073a.v(workDatabase, b3);
        try {
            ArrayList arrayList = new ArrayList(v2.getCount());
            while (v2.moveToNext()) {
                arrayList.add(v2.getString(0));
            }
            return arrayList;
        } finally {
            v2.close();
            b3.release();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0078, code lost:
        if (((W1.a) r5.f6191c).s() < 2) goto L_0x007a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void i() {
        /*
            r8 = this;
            java.lang.Object r0 = r8.f123d
            Y1.j r0 = (Y1.j) r0
            Z1.a r1 = r0.f6130f
            int r1 = r0.f6126b
            r2 = 1
            int r1 = r1 + r2
            r0.f6126b = r1
            int r1 = r0.f6142t
            Y1.o r3 = r0.f6136m
            int r4 = r3.f6099a
            if (r4 != 0) goto L_0x00b5
            r3.f6101c = r1
            r4 = 10
            Y1.t r5 = r0.f6132i
            if (r1 == r4) goto L_0x0091
            r4 = 11
            if (r1 == r4) goto L_0x0022
            goto L_0x0095
        L_0x0022:
            boolean r1 = r0.f6143u
            r3.f6105h = r1
            Y1.D r1 = r0.g
            r1.getClass()
            boolean r1 = r0.f6144v
            Y1.n r4 = r0.n
            r6 = 0
            if (r1 != 0) goto L_0x0045
            r0 = 400(0x190, float:5.6E-43)
        L_0x0034:
            r3.h(r0, r6)
            W1.d r0 = Y1.q.f6182i
            W1.d r1 = Y1.p.g
            r4.d(r0, r1)
            r3.j(r4, r2)
            r3.a()
            return
        L_0x0045:
            int r1 = r0.f6141s
            java.lang.ThreadLocal r7 = Y1.j.f6124x
            r7 = -2
            if (r1 == r7) goto L_0x0095
            r7 = 6
            if (r1 != r7) goto L_0x008a
            W1.c r1 = r5.f6191c
            if (r1 != 0) goto L_0x005d
            int r1 = r5.g
            Z1.b r4 = r5.f6189a
            W1.c r1 = r4.k(r1)
            r5.f6191c = r1
        L_0x005d:
            W1.c r1 = r5.f6191c
            if (r1 == 0) goto L_0x007a
            W1.c r1 = r5.f6191c
            if (r1 != 0) goto L_0x006f
            int r1 = r5.g
            Z1.b r4 = r5.f6189a
            W1.c r1 = r4.k(r1)
            r5.f6191c = r1
        L_0x006f:
            W1.c r1 = r5.f6191c
            W1.a r1 = (W1.a) r1
            int r1 = r1.s()
            r4 = 2
            if (r1 >= r4) goto L_0x0095
        L_0x007a:
            r1 = 100
            r3.h(r1, r6)
            r3.j(r6, r2)
            r3.a()
            r1 = 0
            r3.m(r1)
            goto L_0x0095
        L_0x008a:
            r7 = 7
            if (r1 != r7) goto L_0x008e
            goto L_0x0095
        L_0x008e:
            r0 = 417(0x1a1, float:5.84E-43)
            goto L_0x0034
        L_0x0091:
            boolean r1 = r0.f6143u
            r3.f6105h = r1
        L_0x0095:
            java.lang.Object r1 = r8.f122c
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L_0x009f
            Y1.z r3 = r0.f6134k
            r3.f6242d = r1
        L_0x009f:
            long r3 = r5.f6204r
            r5 = 0
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 > 0) goto L_0x00b2
            r5 = -2
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L_0x00ae
            goto L_0x00b2
        L_0x00ae:
            r0.e()
            goto L_0x00b4
        L_0x00b2:
            r0.f6145w = r2
        L_0x00b4:
            return
        L_0x00b5:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "STATE!=START"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.c.i():void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x007f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int j(int r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f122c
            int[] r0 = (int[]) r0
            r1 = -1
            if (r0 != 0) goto L_0x0008
            return r1
        L_0x0008:
            int r0 = r0.length
            if (r6 < r0) goto L_0x000c
            return r1
        L_0x000c:
            java.lang.Object r0 = r5.f123d
            java.util.List r0 = (java.util.List) r0
            if (r0 != 0) goto L_0x0014
        L_0x0012:
            r0 = r1
            goto L_0x006f
        L_0x0014:
            r2 = 0
            if (r0 != 0) goto L_0x0018
            goto L_0x0033
        L_0x0018:
            int r0 = r0.size()
            int r0 = r0 + -1
        L_0x001e:
            if (r0 < 0) goto L_0x0033
            java.lang.Object r3 = r5.f123d
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r3 = r3.get(r0)
            androidx.recyclerview.widget.v0 r3 = (androidx.recyclerview.widget.v0) r3
            int r4 = r3.f3736c
            if (r4 != r6) goto L_0x0030
            r2 = r3
            goto L_0x0033
        L_0x0030:
            int r0 = r0 + -1
            goto L_0x001e
        L_0x0033:
            if (r2 == 0) goto L_0x003c
            java.lang.Object r0 = r5.f123d
            java.util.List r0 = (java.util.List) r0
            r0.remove(r2)
        L_0x003c:
            java.lang.Object r0 = r5.f123d
            java.util.List r0 = (java.util.List) r0
            int r0 = r0.size()
            r2 = 0
        L_0x0045:
            if (r2 >= r0) goto L_0x0059
            java.lang.Object r3 = r5.f123d
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r3 = r3.get(r2)
            androidx.recyclerview.widget.v0 r3 = (androidx.recyclerview.widget.v0) r3
            int r3 = r3.f3736c
            if (r3 < r6) goto L_0x0056
            goto L_0x005a
        L_0x0056:
            int r2 = r2 + 1
            goto L_0x0045
        L_0x0059:
            r2 = r1
        L_0x005a:
            if (r2 == r1) goto L_0x0012
            java.lang.Object r0 = r5.f123d
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r0 = r0.get(r2)
            androidx.recyclerview.widget.v0 r0 = (androidx.recyclerview.widget.v0) r0
            java.lang.Object r3 = r5.f123d
            java.util.List r3 = (java.util.List) r3
            r3.remove(r2)
            int r0 = r0.f3736c
        L_0x006f:
            if (r0 != r1) goto L_0x007f
            java.lang.Object r0 = r5.f122c
            int[] r0 = (int[]) r0
            int r2 = r0.length
            java.util.Arrays.fill(r0, r6, r2, r1)
            java.lang.Object r6 = r5.f122c
            int[] r6 = (int[]) r6
            int r6 = r6.length
            return r6
        L_0x007f:
            int r0 = r0 + 1
            java.lang.Object r2 = r5.f122c
            int[] r2 = (int[]) r2
            int r2 = r2.length
            int r0 = java.lang.Math.min(r0, r2)
            java.lang.Object r2 = r5.f122c
            int[] r2 = (int[]) r2
            java.util.Arrays.fill(r2, r6, r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.c.j(int):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0061, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0062, code lost:
        throw r0;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:8:0x003f, B:16:0x005d] */
    /* JADX WARNING: Removed duplicated region for block: B:21:? A[ExcHandler: Exception (unused java.lang.Exception), SYNTHETIC, Splitter:B:8:0x003f] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0.c[] k() {
        /*
            r11 = this;
            java.lang.Object r0 = r11.f122c
            android.content.Context r0 = (android.content.Context) r0
            android.content.ContentResolver r1 = r0.getContentResolver()
            java.lang.Object r2 = r11.f123d
            r7 = r2
            android.net.Uri r7 = (android.net.Uri) r7
            java.lang.String r2 = android.provider.DocumentsContract.getDocumentId(r7)
            android.net.Uri r2 = android.provider.DocumentsContract.buildChildDocumentsUriUsingTree(r7, r2)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r9 = 0
            r10 = 0
            java.lang.String r3 = "document_id"
            java.lang.String[] r3 = new java.lang.String[]{r3}     // Catch:{ Exception -> 0x003d }
            r6 = 0
            r4 = 0
            r5 = 0
            android.database.Cursor r10 = r1.query(r2, r3, r4, r5, r6)     // Catch:{ Exception -> 0x003d }
        L_0x0029:
            boolean r1 = r10.moveToNext()     // Catch:{ Exception -> 0x003d }
            if (r1 == 0) goto L_0x003f
            java.lang.String r1 = r10.getString(r9)     // Catch:{ Exception -> 0x003d }
            android.net.Uri r1 = android.provider.DocumentsContract.buildDocumentUriUsingTree(r7, r1)     // Catch:{ Exception -> 0x003d }
            r8.add(r1)     // Catch:{ Exception -> 0x003d }
            goto L_0x0029
        L_0x003b:
            r0 = move-exception
            goto L_0x0082
        L_0x003d:
            r1 = move-exception
            goto L_0x0045
        L_0x003f:
            r10.close()     // Catch:{ RuntimeException -> 0x0043, Exception -> 0x0063 }
            goto L_0x0063
        L_0x0043:
            r0 = move-exception
            throw r0
        L_0x0045:
            java.lang.String r2 = "DocumentFile"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x003b }
            r3.<init>()     // Catch:{ all -> 0x003b }
            java.lang.String r4 = "Failed query: "
            r3.append(r4)     // Catch:{ all -> 0x003b }
            r3.append(r1)     // Catch:{ all -> 0x003b }
            java.lang.String r1 = r3.toString()     // Catch:{ all -> 0x003b }
            android.util.Log.w(r2, r1)     // Catch:{ all -> 0x003b }
            if (r10 == 0) goto L_0x0063
            r10.close()     // Catch:{ RuntimeException -> 0x0061, Exception -> 0x0063 }
            goto L_0x0063
        L_0x0061:
            r0 = move-exception
            throw r0
        L_0x0063:
            int r1 = r8.size()
            android.net.Uri[] r1 = new android.net.Uri[r1]
            java.lang.Object[] r1 = r8.toArray(r1)
            android.net.Uri[] r1 = (android.net.Uri[]) r1
            int r2 = r1.length
            C0.c[] r2 = new C0.c[r2]
        L_0x0072:
            int r3 = r1.length
            if (r9 >= r3) goto L_0x0081
            C0.c r3 = new C0.c
            r4 = r1[r9]
            r3.<init>(r0, r4)
            r2[r9] = r3
            int r9 = r9 + 1
            goto L_0x0072
        L_0x0081:
            return r2
        L_0x0082:
            if (r10 == 0) goto L_0x008a
            r10.close()     // Catch:{ RuntimeException -> 0x0088, Exception -> 0x008a }
            goto L_0x008a
        L_0x0088:
            r0 = move-exception
            throw r0
        L_0x008a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.c.k():C0.c[]");
    }

    public void l() {
        j jVar = (j) this.f123d;
        if (jVar.f6145w) {
            jVar.f6145w = false;
            jVar.e();
        }
    }

    public void m(int i2, int i3) {
        int[] iArr = (int[]) this.f122c;
        if (iArr != null && i2 < iArr.length) {
            int i4 = i2 + i3;
            g(i4);
            int[] iArr2 = (int[]) this.f122c;
            System.arraycopy(iArr2, i2, iArr2, i4, (iArr2.length - i2) - i3);
            Arrays.fill((int[]) this.f122c, i2, i4, -1);
            List list = (List) this.f123d;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    v0 v0Var = (v0) ((List) this.f123d).get(size);
                    int i5 = v0Var.f3736c;
                    if (i5 >= i2) {
                        v0Var.f3736c = i5 + i3;
                    }
                }
            }
        }
    }

    public void n(int i2, int i3) {
        int[] iArr = (int[]) this.f122c;
        if (iArr != null && i2 < iArr.length) {
            int i4 = i2 + i3;
            g(i4);
            int[] iArr2 = (int[]) this.f122c;
            System.arraycopy(iArr2, i4, iArr2, i2, (iArr2.length - i2) - i3);
            int[] iArr3 = (int[]) this.f122c;
            Arrays.fill(iArr3, iArr3.length - i3, iArr3.length, -1);
            List list = (List) this.f123d;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    v0 v0Var = (v0) ((List) this.f123d).get(size);
                    int i5 = v0Var.f3736c;
                    if (i5 >= i2) {
                        if (i5 < i4) {
                            ((List) this.f123d).remove(size);
                        } else {
                            v0Var.f3736c = i5 - i3;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARNING: type inference failed for: r11v1, types: [java.lang.Throwable, java.io.IOException, Y1.k] */
    public void o(W1.c cVar, W1.c cVar2, W1.c cVar3) {
        j jVar = (j) this.f123d;
        boolean z2 = false;
        jVar.f6144v = false;
        w wVar = jVar.f6131h;
        ThreadLocal threadLocal = j.f6124x;
        jVar.f6141s = -2;
        jVar.f6145w = false;
        this.f122c = null;
        z zVar = jVar.f6134k;
        if (zVar.f6254r == 0) {
            zVar.f6254r = System.currentTimeMillis();
        }
        zVar.g = cVar.toString();
        try {
            wVar.h(cVar2.p(), ((W1.a) cVar2).f6062f, ((W1.a) cVar2).s());
            zVar.f6250m = wVar;
            if (cVar3 == null) {
                zVar.f6247j = "";
                jVar.f6142t = 9;
            } else {
                m mVar = x.f6223a;
                d dVar = (d) ((HashMap) mVar.f145b).get(cVar3);
                int h02 = mVar.h0(dVar);
                jVar.f6142t = h02;
                if (h02 <= 0) {
                    jVar.f6142t = 10;
                }
                zVar.f6247j = dVar.toString();
            }
            if (cVar == Y1.r.f6185b) {
                z2 = true;
            }
            jVar.f6143u = z2;
        } catch (Exception e2) {
            b.c(e2);
            ? iOException = new IOException();
            iOException.f6146c = HttpStatusCodes.STATUS_CODE_BAD_REQUEST;
            iOException.f6147d = null;
            iOException.initCause(e2);
            throw iOException;
        }
    }

    public L0 onApplyWindowInsets(View view, L0 l02) {
        L0 j2 = C0144b0.j(view, l02);
        if (j2.f2900a.m()) {
            return j2;
        }
        int b3 = j2.b();
        Rect rect = (Rect) this.f122c;
        rect.left = b3;
        rect.top = j2.d();
        rect.right = j2.c();
        rect.bottom = j2.a();
        ViewPager viewPager = (ViewPager) this.f123d;
        int childCount = viewPager.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            L0 b4 = C0144b0.b(viewPager.getChildAt(i2), j2);
            rect.left = Math.min(b4.b(), rect.left);
            rect.top = Math.min(b4.d(), rect.top);
            rect.right = Math.min(b4.c(), rect.right);
            rect.bottom = Math.min(b4.a(), rect.bottom);
        }
        return j2.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    public c(q qVar) {
        this.f122c = qVar;
        this.f123d = new Object();
    }
}
