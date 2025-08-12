package t0;

import D0.o;
import K1.C0512d;
import U.c;
import W0.g;
import W0.h;
import W0.i;
import W0.j;
import X0.a;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import android.support.v4.media.session.b;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.activity.e;
import androidx.appcompat.widget.C0087a1;
import androidx.lifecycle.A;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.guruvashishta.brahmaved.R;
import e1.l;
import e1.p;
import f1.n;
import j0.C0353f;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;
import m1.C0533m;
import m1.C0541v;
import m1.N;
import m1.O;
import r1.t;
import u0.C0443q;
import u0.u;

/* renamed from: t0.G  reason: case insensitive filesystem */
public abstract class C0402G {

    /* renamed from: c  reason: collision with root package name */
    public static boolean f5434c = false;

    /* renamed from: d  reason: collision with root package name */
    public static Method f5435d = null;

    /* renamed from: f  reason: collision with root package name */
    public static boolean f5436f = false;
    public static Field g = null;

    /* renamed from: i  reason: collision with root package name */
    public static boolean f5437i = true;

    /* renamed from: j  reason: collision with root package name */
    public static Field f5438j;

    /* renamed from: o  reason: collision with root package name */
    public static boolean f5439o;

    public static final Object E(t tVar, t tVar2, p pVar) {
        Object obj;
        Object L2;
        O o2;
        N n;
        try {
            n.a(2, pVar);
            obj = pVar.e(tVar2, tVar);
        } catch (Throwable th) {
            obj = new C0533m(th, false);
        }
        a aVar = a.f1858c;
        if (obj == aVar || (L2 = tVar.L(obj)) == C0541v.f6447e) {
            return aVar;
        }
        if (!(L2 instanceof C0533m)) {
            if (L2 instanceof O) {
                o2 = (O) L2;
            } else {
                o2 = null;
            }
            if (o2 == null || (n = o2.f6387a) == null) {
                return L2;
            }
            return n;
        }
        throw ((C0533m) L2).f6430a;
    }

    public static void a(StringBuilder sb, Object obj, l lVar) {
        CharSequence valueOf;
        if (lVar != null) {
            obj = lVar.f(obj);
        } else if (obj != null && !(obj instanceof CharSequence)) {
            if (obj instanceof Character) {
                sb.append(((Character) obj).charValue());
                return;
            }
            valueOf = String.valueOf(obj);
            sb.append(valueOf);
        }
        valueOf = (CharSequence) obj;
        sb.append(valueOf);
    }

    public static void b(String str, boolean z2) {
        if (!z2) {
            throw new IllegalStateException(str);
        }
    }

    public static void d(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static float e(float f2, float f3, float f4) {
        if (f2 < f3) {
            return f3;
        }
        if (f2 > f4) {
            return f4;
        }
        return f2;
    }

    public static int f(int i2, int i3, int i4) {
        if (i2 < i3) {
            return i3;
        }
        if (i2 > i4) {
            return i4;
        }
        return i2;
    }

    public static void g(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static boolean h(File file, Resources resources, int i2) {
        InputStream inputStream;
        try {
            inputStream = resources.openRawResource(i2);
            try {
                boolean i3 = i(file, inputStream);
                g(inputStream);
                return i3;
            } catch (Throwable th) {
                th = th;
                g(inputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
            g(inputStream);
            throw th;
        }
    }

    public static boolean i(File file, InputStream inputStream) {
        StrictMode.ThreadPolicy allowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file, false);
            try {
                byte[] bArr = new byte[UserVerificationMethods.USER_VERIFY_ALL];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read != -1) {
                        fileOutputStream2.write(bArr, 0, read);
                    } else {
                        g(fileOutputStream2);
                        StrictMode.setThreadPolicy(allowThreadDiskWrites);
                        return true;
                    }
                }
            } catch (IOException e2) {
                e = e2;
                fileOutputStream = fileOutputStream2;
                try {
                    Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
                    g(fileOutputStream);
                    StrictMode.setThreadPolicy(allowThreadDiskWrites);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    g(fileOutputStream);
                    StrictMode.setThreadPolicy(allowThreadDiskWrites);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
                g(fileOutputStream);
                StrictMode.setThreadPolicy(allowThreadDiskWrites);
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
            Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
            g(fileOutputStream);
            StrictMode.setThreadPolicy(allowThreadDiskWrites);
            return false;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v2, resolved type: java.lang.ref.WeakReference} */
    /* JADX WARNING: type inference failed for: r1v5, types: [androidx.core.view.a0, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean j(android.view.View r5, android.view.KeyEvent r6) {
        /*
            java.util.WeakHashMap r0 = androidx.core.view.C0144b0.f2916a
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            r2 = 0
            if (r0 < r1) goto L_0x000b
            goto L_0x009b
        L_0x000b:
            java.util.ArrayList r0 = androidx.core.view.C0142a0.f2912d
            r0 = 2131297674(0x7f09058a, float:1.82133E38)
            java.lang.Object r1 = r5.getTag(r0)
            androidx.core.view.a0 r1 = (androidx.core.view.C0142a0) r1
            r3 = 0
            if (r1 != 0) goto L_0x0027
            androidx.core.view.a0 r1 = new androidx.core.view.a0
            r1.<init>()
            r1.f2913a = r3
            r1.f2914b = r3
            r1.f2915c = r3
            r5.setTag(r0, r1)
        L_0x0027:
            java.lang.ref.WeakReference r5 = r1.f2915c
            if (r5 == 0) goto L_0x0032
            java.lang.Object r5 = r5.get()
            if (r5 != r6) goto L_0x0032
            goto L_0x009b
        L_0x0032:
            java.lang.ref.WeakReference r5 = new java.lang.ref.WeakReference
            r5.<init>(r6)
            r1.f2915c = r5
            android.util.SparseArray r5 = r1.f2914b
            if (r5 != 0) goto L_0x0044
            android.util.SparseArray r5 = new android.util.SparseArray
            r5.<init>()
            r1.f2914b = r5
        L_0x0044:
            android.util.SparseArray r5 = r1.f2914b
            int r0 = r6.getAction()
            r1 = 1
            if (r0 != r1) goto L_0x0061
            int r0 = r6.getKeyCode()
            int r0 = r5.indexOfKey(r0)
            if (r0 < 0) goto L_0x0061
            java.lang.Object r4 = r5.valueAt(r0)
            java.lang.ref.WeakReference r4 = (java.lang.ref.WeakReference) r4
            r5.removeAt(r0)
            goto L_0x0062
        L_0x0061:
            r4 = r3
        L_0x0062:
            if (r4 != 0) goto L_0x006f
            int r6 = r6.getKeyCode()
            java.lang.Object r5 = r5.get(r6)
            r4 = r5
            java.lang.ref.WeakReference r4 = (java.lang.ref.WeakReference) r4
        L_0x006f:
            if (r4 == 0) goto L_0x009b
            java.lang.Object r5 = r4.get()
            android.view.View r5 = (android.view.View) r5
            if (r5 == 0) goto L_0x009a
            boolean r6 = r5.isAttachedToWindow()
            if (r6 == 0) goto L_0x009a
            r6 = 2131297675(0x7f09058b, float:1.8213302E38)
            java.lang.Object r5 = r5.getTag(r6)
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            if (r5 == 0) goto L_0x009a
            int r6 = r5.size()
            int r6 = r6 - r1
            if (r6 >= 0) goto L_0x0092
            goto L_0x009a
        L_0x0092:
            java.lang.Object r5 = r5.get(r6)
            com.google.common.math.a.n(r5)
            throw r3
        L_0x009a:
            r2 = r1
        L_0x009b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: t0.C0402G.j(android.view.View, android.view.KeyEvent):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:54:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean k(androidx.core.view.C0161k r7, android.view.View r8, android.view.Window.Callback r9, android.view.KeyEvent r10) {
        /*
            r0 = 1
            r1 = 0
            if (r7 != 0) goto L_0x0005
            return r1
        L_0x0005:
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 28
            if (r2 < r3) goto L_0x0010
            boolean r7 = r7.superDispatchKeyEvent(r10)
            return r7
        L_0x0010:
            boolean r2 = r9 instanceof android.app.Activity
            r3 = 0
            if (r2 == 0) goto L_0x0081
            android.app.Activity r9 = (android.app.Activity) r9
            r9.onUserInteraction()
            android.view.Window r7 = r9.getWindow()
            r8 = 8
            boolean r8 = r7.hasFeature(r8)
            if (r8 == 0) goto L_0x0064
            android.app.ActionBar r8 = r9.getActionBar()
            int r2 = r10.getKeyCode()
            r4 = 82
            if (r2 != r4) goto L_0x0064
            if (r8 == 0) goto L_0x0064
            boolean r2 = f5434c
            if (r2 != 0) goto L_0x004c
            java.lang.Class r2 = r8.getClass()     // Catch:{ NoSuchMethodException -> 0x004a }
            java.lang.String r4 = "onMenuKeyEvent"
            java.lang.Class[] r5 = new java.lang.Class[r0]     // Catch:{ NoSuchMethodException -> 0x004a }
            java.lang.Class<android.view.KeyEvent> r6 = android.view.KeyEvent.class
            r5[r1] = r6     // Catch:{ NoSuchMethodException -> 0x004a }
            java.lang.reflect.Method r2 = r2.getMethod(r4, r5)     // Catch:{ NoSuchMethodException -> 0x004a }
            f5435d = r2     // Catch:{ NoSuchMethodException -> 0x004a }
        L_0x004a:
            f5434c = r0
        L_0x004c:
            java.lang.reflect.Method r2 = f5435d
            if (r2 == 0) goto L_0x0064
            java.lang.Object[] r4 = new java.lang.Object[r0]     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x0064 }
            r4[r1] = r10     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x0064 }
            java.lang.Object r8 = r2.invoke(r8, r4)     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x0064 }
            if (r8 != 0) goto L_0x005b
            goto L_0x0064
        L_0x005b:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x0064 }
            boolean r8 = r8.booleanValue()     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x0064 }
            if (r8 == 0) goto L_0x0064
            goto L_0x0080
        L_0x0064:
            boolean r8 = r7.superDispatchKeyEvent(r10)
            if (r8 == 0) goto L_0x006b
            goto L_0x0080
        L_0x006b:
            android.view.View r7 = r7.getDecorView()
            boolean r8 = androidx.core.view.C0144b0.c(r7, r10)
            if (r8 == 0) goto L_0x0076
            goto L_0x0080
        L_0x0076:
            if (r7 == 0) goto L_0x007c
            android.view.KeyEvent$DispatcherState r3 = r7.getKeyDispatcherState()
        L_0x007c:
            boolean r0 = r10.dispatch(r9, r3, r9)
        L_0x0080:
            return r0
        L_0x0081:
            boolean r2 = r9 instanceof android.app.Dialog
            if (r2 == 0) goto L_0x00d4
            android.app.Dialog r9 = (android.app.Dialog) r9
            boolean r7 = f5436f
            if (r7 != 0) goto L_0x009a
            java.lang.Class<android.app.Dialog> r7 = android.app.Dialog.class
            java.lang.String r8 = "mOnKeyListener"
            java.lang.reflect.Field r7 = r7.getDeclaredField(r8)     // Catch:{ NoSuchFieldException -> 0x0098 }
            g = r7     // Catch:{ NoSuchFieldException -> 0x0098 }
            r7.setAccessible(r0)     // Catch:{ NoSuchFieldException -> 0x0098 }
        L_0x0098:
            f5436f = r0
        L_0x009a:
            java.lang.reflect.Field r7 = g
            if (r7 == 0) goto L_0x00a5
            java.lang.Object r7 = r7.get(r9)     // Catch:{ IllegalAccessException -> 0x00a5 }
            android.content.DialogInterface$OnKeyListener r7 = (android.content.DialogInterface.OnKeyListener) r7     // Catch:{ IllegalAccessException -> 0x00a5 }
            goto L_0x00a6
        L_0x00a5:
            r7 = r3
        L_0x00a6:
            if (r7 == 0) goto L_0x00b3
            int r8 = r10.getKeyCode()
            boolean r7 = r7.onKey(r9, r8, r10)
            if (r7 == 0) goto L_0x00b3
            goto L_0x00d3
        L_0x00b3:
            android.view.Window r7 = r9.getWindow()
            boolean r8 = r7.superDispatchKeyEvent(r10)
            if (r8 == 0) goto L_0x00be
            goto L_0x00d3
        L_0x00be:
            android.view.View r7 = r7.getDecorView()
            boolean r8 = androidx.core.view.C0144b0.c(r7, r10)
            if (r8 == 0) goto L_0x00c9
            goto L_0x00d3
        L_0x00c9:
            if (r7 == 0) goto L_0x00cf
            android.view.KeyEvent$DispatcherState r3 = r7.getKeyDispatcherState()
        L_0x00cf:
            boolean r0 = r10.dispatch(r9, r3, r9)
        L_0x00d3:
            return r0
        L_0x00d4:
            if (r8 == 0) goto L_0x00dc
            boolean r8 = androidx.core.view.C0144b0.c(r8, r10)
            if (r8 != 0) goto L_0x00e4
        L_0x00dc:
            boolean r7 = r7.superDispatchKeyEvent(r10)
            if (r7 == 0) goto L_0x00e3
            goto L_0x00e4
        L_0x00e3:
            r0 = r1
        L_0x00e4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: t0.C0402G.k(androidx.core.view.k, android.view.View, android.view.Window$Callback, android.view.KeyEvent):boolean");
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [Y0.c] */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x008d, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x008e, code lost:
        if (r9 != false) goto L_0x0090;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0092, code lost:
        if ((r7 instanceof java.util.concurrent.CancellationException) != false) goto L_0x0094;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0094, code lost:
        r3 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0097, code lost:
        if (r3 == null) goto L_0x0099;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0099, code lost:
        r3 = new java.util.concurrent.CancellationException("Channel was consumed, consumer had failed");
        r3.initCause(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00a3, code lost:
        r8.a(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00a6, code lost:
        throw r10;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0062 A[Catch:{ all -> 0x008d }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0063 A[Catch:{ all -> 0x008d }] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x006f A[Catch:{ all -> 0x008d }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object l(p1.h r7, o1.C0553h r8, boolean r9, W0.d r10) {
        /*
            boolean r0 = r10 instanceof p1.i
            if (r0 == 0) goto L_0x0013
            r0 = r10
            p1.i r0 = (p1.i) r0
            int r1 = r0.f6551q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f6551q = r1
            goto L_0x0018
        L_0x0013:
            p1.i r0 = new p1.i
            r0.<init>(r10)
        L_0x0018:
            java.lang.Object r10 = r0.f6550p
            X0.a r1 = X0.a.f1858c
            int r2 = r0.f6551q
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x004b
            if (r2 == r5) goto L_0x003f
            if (r2 != r4) goto L_0x0037
            boolean r9 = r0.f6549o
            o1.a r7 = r0.f6548j
            o1.s r8 = r0.f6547i
            p1.h r2 = r0.g
            K1.C0512d.G(r10)     // Catch:{ all -> 0x0035 }
        L_0x0032:
            r10 = r7
            r7 = r2
            goto L_0x0052
        L_0x0035:
            r7 = move-exception
            goto L_0x008c
        L_0x0037:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x003f:
            boolean r9 = r0.f6549o
            o1.a r7 = r0.f6548j
            o1.s r8 = r0.f6547i
            p1.h r2 = r0.g
            K1.C0512d.G(r10)     // Catch:{ all -> 0x0035 }
            goto L_0x0067
        L_0x004b:
            K1.C0512d.G(r10)
            o1.a r10 = r8.iterator()     // Catch:{ all -> 0x0035 }
        L_0x0052:
            r0.g = r7     // Catch:{ all -> 0x0035 }
            r0.f6547i = r8     // Catch:{ all -> 0x0035 }
            r0.f6548j = r10     // Catch:{ all -> 0x0035 }
            r0.f6549o = r9     // Catch:{ all -> 0x0035 }
            r0.f6551q = r5     // Catch:{ all -> 0x0035 }
            java.lang.Object r2 = r10.b(r0)     // Catch:{ all -> 0x0035 }
            if (r2 != r1) goto L_0x0063
            return r1
        L_0x0063:
            r6 = r2
            r2 = r7
            r7 = r10
            r10 = r6
        L_0x0067:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch:{ all -> 0x0035 }
            boolean r10 = r10.booleanValue()     // Catch:{ all -> 0x0035 }
            if (r10 == 0) goto L_0x0084
            java.lang.Object r10 = r7.c()     // Catch:{ all -> 0x0035 }
            r0.g = r2     // Catch:{ all -> 0x0035 }
            r0.f6547i = r8     // Catch:{ all -> 0x0035 }
            r0.f6548j = r7     // Catch:{ all -> 0x0035 }
            r0.f6549o = r9     // Catch:{ all -> 0x0035 }
            r0.f6551q = r4     // Catch:{ all -> 0x0035 }
            java.lang.Object r10 = r2.b(r10, r0)     // Catch:{ all -> 0x0035 }
            if (r10 != r1) goto L_0x0032
            return r1
        L_0x0084:
            if (r9 == 0) goto L_0x0089
            r8.a(r3)
        L_0x0089:
            T0.i r7 = T0.i.f1776a
            return r7
        L_0x008c:
            throw r7     // Catch:{ all -> 0x008d }
        L_0x008d:
            r10 = move-exception
            if (r9 == 0) goto L_0x00a6
            boolean r9 = r7 instanceof java.util.concurrent.CancellationException
            if (r9 == 0) goto L_0x0097
            r3 = r7
            java.util.concurrent.CancellationException r3 = (java.util.concurrent.CancellationException) r3
        L_0x0097:
            if (r3 != 0) goto L_0x00a3
            java.util.concurrent.CancellationException r3 = new java.util.concurrent.CancellationException
            java.lang.String r9 = "Channel was consumed, consumer had failed"
            r3.<init>(r9)
            r3.initCause(r7)
        L_0x00a3:
            r8.a(r3)
        L_0x00a6:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: t0.C0402G.l(p1.h, o1.h, boolean, W0.d):java.lang.Object");
    }

    public static g n(g gVar, h hVar) {
        f1.g.e(hVar, "key");
        if (f1.g.a(gVar.getKey(), hVar)) {
            return gVar;
        }
        return null;
    }

    public static Drawable o(Context context, int i2) {
        return C0087a1.d().f(context, i2);
    }

    public static File p(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        int i2 = 0;
        while (i2 < 100) {
            File file = new File(cacheDir, str + i2);
            try {
                if (file.createNewFile()) {
                    return file;
                }
                i2++;
            } catch (IOException unused) {
            }
        }
        return null;
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [androidx.lifecycle.B, androidx.lifecycle.A] */
    public static final C0398C t(k kVar, String str, o oVar, e1.a aVar) {
        f1.g.e(kVar, "tracer");
        f1.g.e(str, "label");
        f1.g.e(oVar, "executor");
        ? a3 = new A(0);
        return new C0398C(a3, C0512d.q(new C0399D(oVar, kVar, str, aVar, a3)));
    }

    public static i u(g gVar, h hVar) {
        f1.g.e(hVar, "key");
        if (f1.g.a(gVar.getKey(), hVar)) {
            return j.f1848c;
        }
        return gVar;
    }

    public static MappedByteBuffer v(Context context, Uri uri) {
        ParcelFileDescriptor openFileDescriptor;
        FileInputStream fileInputStream;
        try {
            openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", (CancellationSignal) null);
            if (openFileDescriptor == null) {
                if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                }
                return null;
            }
            fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
            FileChannel channel = fileInputStream.getChannel();
            MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0, channel.size());
            fileInputStream.close();
            openFileDescriptor.close();
            return map;
            throw th;
            throw th;
        } catch (IOException unused) {
            return null;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
    }

    public static i w(g gVar, i iVar) {
        f1.g.e(iVar, "context");
        return b.w(gVar, iVar);
    }

    /* JADX WARNING: type inference failed for: r0v14, types: [U.b, U.c] */
    public static U.b x(MappedByteBuffer mappedByteBuffer) {
        long j2;
        ByteBuffer duplicate = mappedByteBuffer.duplicate();
        duplicate.order(ByteOrder.BIG_ENDIAN);
        duplicate.position(duplicate.position() + 4);
        int i2 = duplicate.getShort() & 65535;
        if (i2 <= 100) {
            duplicate.position(duplicate.position() + 6);
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    j2 = -1;
                    break;
                }
                int i4 = duplicate.getInt();
                duplicate.position(duplicate.position() + 4);
                j2 = ((long) duplicate.getInt()) & 4294967295L;
                duplicate.position(duplicate.position() + 4);
                if (1835365473 == i4) {
                    break;
                }
                i3++;
            }
            if (j2 != -1) {
                duplicate.position(duplicate.position() + ((int) (j2 - ((long) duplicate.position()))));
                duplicate.position(duplicate.position() + 12);
                long j3 = ((long) duplicate.getInt()) & 4294967295L;
                for (int i5 = 0; ((long) i5) < j3; i5++) {
                    int i6 = duplicate.getInt();
                    long j4 = ((long) duplicate.getInt()) & 4294967295L;
                    duplicate.getInt();
                    if (1164798569 == i6 || 1701669481 == i6) {
                        duplicate.position((int) (j4 + j2));
                        ? cVar = new c();
                        duplicate.order(ByteOrder.LITTLE_ENDIAN);
                        int position = duplicate.position() + duplicate.getInt(duplicate.position());
                        cVar.f1780d = duplicate;
                        cVar.f1777a = position;
                        int i7 = position - duplicate.getInt(position);
                        cVar.f1778b = i7;
                        cVar.f1779c = ((ByteBuffer) cVar.f1780d).getShort(i7);
                        return cVar;
                    }
                }
            }
            throw new IOException("Cannot read metadata.");
        }
        throw new IOException("Cannot read metadata.");
    }

    public static final void y(View view, C0353f fVar) {
        f1.g.e(view, "<this>");
        view.setTag(R.id.view_tree_saved_state_registry_owner, fVar);
    }

    public abstract void A(boolean z2);

    public void B(View view, float f2) {
        if (f5437i) {
            try {
                androidx.transition.N.b(view, f2);
                return;
            } catch (NoSuchMethodError unused) {
                f5437i = false;
            }
        }
        view.setAlpha(f2);
    }

    public void C(View view, int i2) {
        if (!f5439o) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f5438j = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsApi19", "fetchViewFlagsField: ");
            }
            f5439o = true;
        }
        Field field = f5438j;
        if (field != null) {
            try {
                f5438j.setInt(view, i2 | (field.getInt(view) & -13));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public abstract void D(int i2);

    public void m(C0403H h2) {
        f1.g.e(h2, "request");
        List s2 = b.s(h2);
        u uVar = (u) this;
        if (!s2.isEmpty()) {
            C0443q qVar = new C0443q(uVar, s2);
            if (!qVar.f5755i) {
                t(uVar.f5765q.f5457m, "EnqueueRunnable_KEEP", (o) uVar.f5767s.f137c, new e(qVar, 1));
                return;
            }
            x e2 = x.e();
            e2.h(C0443q.f5751j, "Already enqueued work ids (" + TextUtils.join(", ", qVar.g) + ")");
            return;
        }
        throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
    }

    public float q(View view) {
        if (f5437i) {
            try {
                return androidx.transition.N.a(view);
            } catch (NoSuchMethodError unused) {
                f5437i = false;
            }
        }
        return view.getAlpha();
    }

    public abstract void r();

    public abstract boolean s();

    public void z(boolean z2) {
    }
}
