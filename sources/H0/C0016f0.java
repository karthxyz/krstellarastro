package H0;

import P.a;
import U0.p;
import android.database.sqlite.SQLiteException;
import android.os.Environment;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import androidx.core.view.C0144b0;
import androidx.customview.widget.h;
import androidx.lifecycle.A;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.adapter.d;
import com.guruvashishta.brahmaved.PeriodicBackup;
import f1.g;
import g0.l;
import g0.m;
import h.C0336e;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import l0.c;
import m.b;

/* renamed from: H0.f0  reason: case insensitive filesystem */
public final class C0016f0 implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f844c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f845d;

    public /* synthetic */ C0016f0(Object obj, int i2) {
        this.f844c = i2;
        this.f845d = obj;
    }

    private final void b() {
        Set set;
        c m2;
        ReentrantReadWriteLock.ReadLock readLock = ((m) this.f845d).f4959a.f4060i.readLock();
        g.d(readLock, "readWriteLock.readLock()");
        readLock.lock();
        try {
            if (!((m) this.f845d).b()) {
                readLock.unlock();
                ((m) this.f845d).getClass();
            } else if (!((m) this.f845d).f4964f.compareAndSet(true, false)) {
                readLock.unlock();
                ((m) this.f845d).getClass();
            } else if (((m) this.f845d).f4959a.h().m().l()) {
                readLock.unlock();
                ((m) this.f845d).getClass();
            } else {
                m2 = ((m) this.f845d).f4959a.h().m();
                m2.b();
                set = a();
                m2.s();
                m2.f();
                readLock.unlock();
                ((m) this.f845d).getClass();
                if (!set.isEmpty()) {
                    m mVar = (m) this.f845d;
                    synchronized (mVar.f4967j) {
                        Iterator it = mVar.f4967j.iterator();
                        while (true) {
                            b bVar = (b) it;
                            if (bVar.hasNext()) {
                                ((l) ((Map.Entry) bVar.next()).getValue()).a(set);
                            }
                        }
                    }
                }
            }
        } catch (IllegalStateException e2) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e2);
            set = p.f1789c;
        } catch (SQLiteException e3) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e3);
            set = p.f1789c;
        } catch (Throwable th) {
            readLock.unlock();
            ((m) this.f845d).getClass();
            throw th;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0068, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0069, code lost:
        C0.f.l(r0, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x006c, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public V0.h a() {
        /*
            r4 = this;
            java.lang.Object r0 = r4.f845d
            g0.m r0 = (g0.m) r0
            V0.h r1 = new V0.h
            r1.<init>()
            androidx.work.impl.WorkDatabase r0 = r0.f4959a
            J0.a r2 = new J0.a
            java.lang.String r3 = "SELECT * FROM room_table_modification_log WHERE invalidated = 1;"
            r2.<init>(r3)
            r3 = 0
            android.database.Cursor r0 = r0.m(r2, r3)
        L_0x0017:
            boolean r2 = r0.moveToNext()     // Catch:{ all -> 0x002a }
            if (r2 == 0) goto L_0x002c
            r2 = 0
            int r2 = r0.getInt(r2)     // Catch:{ all -> 0x002a }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x002a }
            r1.add(r2)     // Catch:{ all -> 0x002a }
            goto L_0x0017
        L_0x002a:
            r1 = move-exception
            goto L_0x0067
        L_0x002c:
            C0.f.l(r0, r3)
            C0.f.f(r1)
            V0.e r0 = r1.f1839c
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L_0x0066
            java.lang.Object r0 = r4.f845d
            g0.m r0 = (g0.m) r0
            l0.j r0 = r0.f4965h
            java.lang.String r2 = "Required value was null."
            if (r0 == 0) goto L_0x005c
            java.lang.Object r0 = r4.f845d
            g0.m r0 = (g0.m) r0
            l0.j r0 = r0.f4965h
            if (r0 == 0) goto L_0x0052
            r0.b()
            goto L_0x0066
        L_0x0052:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        L_0x005c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        L_0x0066:
            return r1
        L_0x0067:
            throw r1     // Catch:{ all -> 0x0068 }
        L_0x0068:
            r2 = move-exception
            C0.f.l(r0, r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.C0016f0.a():V0.h");
    }

    public final void run() {
        Object obj;
        switch (this.f844c) {
            case 0:
                PeriodicBackup periodicBackup = (PeriodicBackup) this.f845d;
                try {
                    ArrayList W2 = periodicBackup.f4490e.W();
                    File file = new File(periodicBackup.f4491f.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "Brahmaved");
                    File file2 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "Brahmaved Horoscopes");
                    if (!file2.exists() && !file2.mkdirs()) {
                        Log.d("DC", "Copy Directory Not Created");
                        return;
                    } else if (W2 != null && W2.size() > 0) {
                        Iterator it = W2.iterator();
                        while (it.hasNext()) {
                            String str = (String) it.next();
                            C0.m mVar = periodicBackup.f4490e;
                            StringBuilder sb = new StringBuilder();
                            sb.append(file);
                            String str2 = File.separator;
                            sb.append(str2);
                            sb.append(str);
                            mVar.getClass();
                            C0.m.h(sb.toString(), file2 + str2 + str, (InputStream) null);
                        }
                        return;
                    } else {
                        return;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            case 1:
                P.g gVar = (P.g) this.f845d;
                if (gVar.f1756w) {
                    boolean z2 = gVar.f1754u;
                    a aVar = gVar.f1743c;
                    if (z2) {
                        gVar.f1754u = false;
                        aVar.getClass();
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        aVar.f1738e = currentAnimationTimeMillis;
                        aVar.g = -1;
                        aVar.f1739f = currentAnimationTimeMillis;
                        aVar.f1740h = 0.5f;
                    }
                    if ((aVar.g <= 0 || AnimationUtils.currentAnimationTimeMillis() <= aVar.g + ((long) aVar.f1741i)) && gVar.e()) {
                        boolean z3 = gVar.f1755v;
                        View view = gVar.f1745f;
                        if (z3) {
                            gVar.f1755v = false;
                            long uptimeMillis = SystemClock.uptimeMillis();
                            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                            view.onTouchEvent(obtain);
                            obtain.recycle();
                        }
                        if (aVar.f1739f != 0) {
                            long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                            float a3 = aVar.a(currentAnimationTimeMillis2);
                            aVar.f1739f = currentAnimationTimeMillis2;
                            gVar.f1758y.scrollListBy((int) (((float) (currentAnimationTimeMillis2 - aVar.f1739f)) * ((a3 * 4.0f) + (-4.0f * a3 * a3)) * aVar.f1737d));
                            WeakHashMap weakHashMap = C0144b0.f2916a;
                            view.postOnAnimation(this);
                            return;
                        }
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    gVar.f1756w = false;
                    return;
                }
                return;
            case 2:
                try {
                    C0016f0.super.onBackPressed();
                    return;
                } catch (IllegalStateException e3) {
                    if (!TextUtils.equals(e3.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e3;
                    }
                    return;
                } catch (NullPointerException e4) {
                    if (!TextUtils.equals(e4.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e4;
                    }
                    return;
                }
            case 3:
                ((h) this.f845d).n(0);
                return;
            case 4:
                synchronized (((A) this.f845d).f3393a) {
                    obj = ((A) this.f845d).f3398f;
                    ((A) this.f845d).f3398f = A.f3392k;
                }
                ((A) this.f845d).i(obj);
                return;
            case 5:
                d dVar = (d) this.f845d;
                dVar.f4022h = false;
                dVar.d();
                return;
            case 6:
                b();
                return;
            case 7:
                C0336e eVar = (C0336e) this.f845d;
                eVar.a(true);
                eVar.invalidateSelf();
                return;
            default:
                ViewPager viewPager = (ViewPager) this.f845d;
                viewPager.setScrollState(0);
                viewPager.p();
                return;
        }
    }
}
