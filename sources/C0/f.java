package C0;

import V0.e;
import V0.h;
import W0.i;
import X0.b;
import Y0.a;
import Z0.c;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import android.os.Trace;
import android.util.Base64;
import android.util.Log;
import android.view.MotionEvent;
import e1.p;
import f1.g;
import java.io.Closeable;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import k0.d;
import m1.r;
import o0.C0373a;
import t0.C0406b;
import z.j;
import z.k;

public abstract class f {

    /* renamed from: a  reason: collision with root package name */
    public static long f129a;

    /* renamed from: b  reason: collision with root package name */
    public static Method f130b;

    /* renamed from: c  reason: collision with root package name */
    public static Method f131c;

    /* renamed from: d  reason: collision with root package name */
    public static Method f132d;

    public static int C(Context context, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(16973825, new int[]{i2});
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    public static String D(String str) {
        if (str.length() <= 127) {
            return str;
        }
        return str.substring(0, 127);
    }

    public static final ExecutorService a(boolean z2) {
        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new C0406b(z2));
        g.d(newFixedThreadPool, "newFixedThreadPool(\n    …)),\n        factory\n    )");
        return newFixedThreadPool;
    }

    public static void b(Throwable th, Throwable th2) {
        g.e(th, "<this>");
        g.e(th2, "exception");
        if (th != th2) {
            c.f1876a.a(th, th2);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0033, code lost:
        if (r10.right <= r12.left) goto L_0x0043;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x003a, code lost:
        if (r10.top >= r12.bottom) goto L_0x0043;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0041, code lost:
        if (r10.left >= r12.right) goto L_0x0043;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0026, code lost:
        if (r10.bottom <= r12.top) goto L_0x0043;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean c(int r9, android.graphics.Rect r10, android.graphics.Rect r11, android.graphics.Rect r12) {
        /*
            boolean r0 = d(r9, r10, r11)
            boolean r1 = d(r9, r10, r12)
            r2 = 0
            if (r1 != 0) goto L_0x0078
            if (r0 != 0) goto L_0x000f
            goto L_0x0078
        L_0x000f:
            java.lang.String r0 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            r1 = 130(0x82, float:1.82E-43)
            r3 = 33
            r4 = 66
            r5 = 17
            r6 = 1
            if (r9 == r5) goto L_0x003d
            if (r9 == r3) goto L_0x0036
            if (r9 == r4) goto L_0x002f
            if (r9 != r1) goto L_0x0029
            int r7 = r10.bottom
            int r8 = r12.top
            if (r7 > r8) goto L_0x0077
            goto L_0x0043
        L_0x0029:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r0)
            throw r9
        L_0x002f:
            int r7 = r10.right
            int r8 = r12.left
            if (r7 > r8) goto L_0x0077
            goto L_0x0043
        L_0x0036:
            int r7 = r10.top
            int r8 = r12.bottom
            if (r7 < r8) goto L_0x0077
            goto L_0x0043
        L_0x003d:
            int r7 = r10.left
            int r8 = r12.right
            if (r7 < r8) goto L_0x0077
        L_0x0043:
            if (r9 == r5) goto L_0x0077
            if (r9 != r4) goto L_0x0048
            goto L_0x0077
        L_0x0048:
            int r11 = v(r9, r10, r11)
            if (r9 == r5) goto L_0x006a
            if (r9 == r3) goto L_0x0065
            if (r9 == r4) goto L_0x0060
            if (r9 != r1) goto L_0x005a
            int r9 = r12.bottom
            int r10 = r10.bottom
        L_0x0058:
            int r9 = r9 - r10
            goto L_0x006f
        L_0x005a:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r0)
            throw r9
        L_0x0060:
            int r9 = r12.right
            int r10 = r10.right
            goto L_0x0058
        L_0x0065:
            int r9 = r10.top
            int r10 = r12.top
            goto L_0x0058
        L_0x006a:
            int r9 = r10.left
            int r10 = r12.left
            goto L_0x0058
        L_0x006f:
            int r9 = java.lang.Math.max(r6, r9)
            if (r11 >= r9) goto L_0x0076
            r2 = r6
        L_0x0076:
            return r2
        L_0x0077:
            return r6
        L_0x0078:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.f.c(int, android.graphics.Rect, android.graphics.Rect, android.graphics.Rect):boolean");
    }

    public static boolean d(int i2, Rect rect, Rect rect2) {
        if (i2 != 17) {
            if (i2 != 33) {
                if (i2 != 66) {
                    if (i2 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            if (rect2.right < rect.left || rect2.left > rect.right) {
                return false;
            }
            return true;
        }
        if (rect2.bottom < rect.top || rect2.top > rect.bottom) {
            return false;
        }
        return true;
    }

    public static void e(d dVar, Object[] objArr) {
        long j2;
        int byteValue;
        double doubleValue;
        if (objArr != null) {
            int length = objArr.length;
            int i2 = 0;
            while (i2 < length) {
                byte[] bArr = objArr[i2];
                i2++;
                if (bArr == null) {
                    dVar.h(i2);
                } else if (bArr instanceof byte[]) {
                    dVar.k(i2, bArr);
                } else {
                    if (bArr instanceof Float) {
                        doubleValue = (double) ((Number) bArr).floatValue();
                    } else if (bArr instanceof Double) {
                        doubleValue = ((Number) bArr).doubleValue();
                    } else {
                        if (bArr instanceof Long) {
                            j2 = ((Number) bArr).longValue();
                        } else {
                            if (bArr instanceof Integer) {
                                byteValue = ((Number) bArr).intValue();
                            } else if (bArr instanceof Short) {
                                byteValue = ((Number) bArr).shortValue();
                            } else if (bArr instanceof Byte) {
                                byteValue = ((Number) bArr).byteValue();
                            } else if (bArr instanceof String) {
                                dVar.c(i2, (String) bArr);
                            } else if (!(bArr instanceof Boolean)) {
                                throw new IllegalArgumentException("Cannot bind " + bArr + " at index " + i2 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                            } else if (((Boolean) bArr).booleanValue()) {
                                j2 = 1;
                            } else {
                                j2 = 0;
                            }
                            j2 = (long) byteValue;
                        }
                        dVar.i(i2, j2);
                    }
                    dVar.d(doubleValue, i2);
                }
            }
        }
    }

    public static h f(h hVar) {
        e eVar = hVar.f1839c;
        eVar.b();
        eVar.f1835t = true;
        return hVar;
    }

    public static int k(Context context, String str) {
        int i2;
        int myPid = Process.myPid();
        int myUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, myPid, myUid) == -1) {
            return -1;
        }
        String d2 = j.d(str);
        if (d2 != null) {
            if (packageName == null) {
                String[] packagesForUid = context.getPackageManager().getPackagesForUid(myUid);
                if (packagesForUid == null || packagesForUid.length <= 0) {
                    return -1;
                }
                packageName = packagesForUid[0];
            }
            int myUid2 = Process.myUid();
            String packageName2 = context.getPackageName();
            Class cls = AppOpsManager.class;
            if (myUid2 != myUid || !Objects.equals(packageName2, packageName)) {
                i2 = j.c((AppOpsManager) j.a(context, cls), d2, packageName);
            } else if (Build.VERSION.SDK_INT >= 29) {
                AppOpsManager c3 = k.c(context);
                i2 = k.a(c3, d2, Binder.getCallingUid(), packageName);
                if (i2 == 0) {
                    i2 = k.a(c3, d2, myUid, k.b(context));
                }
            } else {
                i2 = j.c((AppOpsManager) j.a(context, cls), d2, packageName);
            }
            if (i2 != 0) {
                return -2;
            }
        }
        return 0;
    }

    public static final void l(Closeable closeable, Throwable th) {
        if (closeable == null) {
            return;
        }
        if (th == null) {
            closeable.close();
            return;
        }
        try {
            closeable.close();
        } catch (Throwable th2) {
            b(th, th2);
        }
    }

    public static void m(v1.e eVar) {
        InputStream content;
        if (eVar != null && eVar.isStreaming() && (content = eVar.getContent()) != null) {
            content.close();
        }
    }

    public static W0.d n(W0.d dVar, p pVar, Object obj) {
        g.e(dVar, "completion");
        if (pVar instanceof a) {
            return ((a) pVar).k(dVar, obj);
        }
        i g = dVar.g();
        if (g == W0.j.f1848c) {
            return new b(dVar, pVar, obj);
        }
        return new X0.c(dVar, g, pVar, obj);
    }

    public static String o(String str) {
        Charset charset = StandardCharsets.UTF_8;
        byte[] bytes = str.getBytes(charset);
        IvParameterSpec ivParameterSpec = new IvParameterSpec("BrMavTwo46DDQ1vy".getBytes());
        SecretKeySpec secretKeySpec = new SecretKeySpec("Brahmaved123_APPSLicense".getBytes(), "AES");
        Cipher instance = Cipher.getInstance("AES/CBC/PKCS5Padding");
        instance.init(1, secretKeySpec, ivParameterSpec);
        String str2 = "";
        for (char valueOf : new String(Base64.encode(instance.doFinal(bytes), 2), charset).toCharArray()) {
            StringBuilder b3 = s.f.b(str2);
            b3.append(String.format("%02x", new Object[]{Integer.valueOf(valueOf)}));
            str2 = b3.toString();
        }
        return str2;
    }

    public static final j p(o oVar) {
        g.e(oVar, "<this>");
        return new j(oVar.f151a, oVar.f168t);
    }

    public static void q(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    public static W0.d r(W0.d dVar) {
        Y0.c cVar;
        W0.d dVar2;
        g.e(dVar, "<this>");
        if (dVar instanceof Y0.c) {
            cVar = (Y0.c) dVar;
        } else {
            cVar = null;
        }
        if (cVar == null) {
            return dVar;
        }
        W0.d dVar3 = cVar.f1872f;
        if (dVar3 != null) {
            return dVar3;
        }
        W0.f fVar = (W0.f) cVar.g().e(W0.e.f1847c);
        if (fVar != null) {
            dVar2 = new r1.h((r) fVar, cVar);
        } else {
            dVar2 = cVar;
        }
        cVar.f1872f = dVar2;
        return dVar2;
    }

    public static boolean s(int i2, Rect rect, Rect rect2) {
        if (i2 == 17) {
            int i3 = rect.right;
            int i4 = rect2.right;
            if ((i3 > i4 || rect.left >= i4) && rect.left > rect2.left) {
                return true;
            }
            return false;
        } else if (i2 == 33) {
            int i5 = rect.bottom;
            int i6 = rect2.bottom;
            if ((i5 > i6 || rect.top >= i6) && rect.top > rect2.top) {
                return true;
            }
            return false;
        } else if (i2 == 66) {
            int i7 = rect.left;
            int i8 = rect2.left;
            if ((i7 < i8 || rect.right <= i8) && rect.right < rect2.right) {
                return true;
            }
            return false;
        } else if (i2 == 130) {
            int i9 = rect.top;
            int i10 = rect2.top;
            if ((i9 < i10 || rect.bottom <= i10) && rect.bottom < rect2.bottom) {
                return true;
            }
            return false;
        } else {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
    }

    public static boolean t() {
        if (Build.VERSION.SDK_INT >= 29) {
            return C0373a.c();
        }
        Class<Trace> cls = Trace.class;
        try {
            if (f130b == null) {
                f129a = cls.getField("TRACE_TAG_APP").getLong((Object) null);
                f130b = cls.getMethod("isTagEnabled", new Class[]{Long.TYPE});
            }
            return ((Boolean) f130b.invoke((Object) null, new Object[]{Long.valueOf(f129a)})).booleanValue();
        } catch (Exception e2) {
            q("isTagEnabled", e2);
            return false;
        }
    }

    public static boolean u(MotionEvent motionEvent, int i2) {
        if ((motionEvent.getSource() & i2) == i2) {
            return true;
        }
        return false;
    }

    public static int v(int i2, Rect rect, Rect rect2) {
        int i3;
        int i4;
        if (i2 == 17) {
            i3 = rect.left;
            i4 = rect2.right;
        } else if (i2 == 33) {
            i3 = rect.top;
            i4 = rect2.bottom;
        } else if (i2 == 66) {
            i3 = rect2.left;
            i4 = rect.right;
        } else if (i2 == 130) {
            i3 = rect2.top;
            i4 = rect.bottom;
        } else {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        return Math.max(0, i3 - i4);
    }

    public static int w(int i2, Rect rect, Rect rect2) {
        int height;
        int i3;
        int height2;
        if (i2 != 17) {
            if (i2 != 33) {
                if (i2 != 66) {
                    if (i2 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            height = (rect.width() / 2) + rect.left;
            i3 = rect2.left;
            height2 = rect2.width();
            return Math.abs(height - ((height2 / 2) + i3));
        }
        height = (rect.height() / 2) + rect.top;
        i3 = rect2.top;
        height2 = rect2.height();
        return Math.abs(height - ((height2 / 2) + i3));
    }

    public abstract void A();

    public abstract void B();

    public boolean g() {
        return false;
    }

    public abstract boolean h(r.h hVar, r.d dVar, r.d dVar2);

    public abstract boolean i(r.h hVar, Object obj, Object obj2);

    public abstract boolean j(r.h hVar, r.g gVar, r.g gVar2);

    public abstract void x(r.g gVar, r.g gVar2);

    public abstract void y(r.g gVar, Thread thread);

    public void z() {
    }
}
