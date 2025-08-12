package a;

import C.i;
import C0.f;
import K1.C0512d;
import P.q;
import W0.d;
import android.database.Cursor;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Build;
import android.os.CancellationSignal;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.core.view.C0168n0;
import androidx.work.impl.WorkDatabase;
import com.google.common.math.a;
import com.google.common.util.concurrent.ListenableFuture;
import e1.p;
import f1.c;
import f1.g;
import g0.r;
import j1.b;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import l1.j;
import m1.C0526f;
import r.h;
import r.l;
import r.m;
import r.o;

/* renamed from: a.a  reason: case insensitive filesystem */
public abstract class C0073a {
    public static void A(TextView textView, int i2) {
        int i3;
        f(i2);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        if (textView.getIncludeFontPadding()) {
            i3 = fontMetricsInt.bottom;
        } else {
            i3 = fontMetricsInt.descent;
        }
        if (i2 > Math.abs(i3)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i2 - i3);
        }
    }

    public static void B(TextView textView, int i2) {
        f(i2);
        int fontMetricsInt = textView.getPaint().getFontMetricsInt((Paint.FontMetricsInt) null);
        if (i2 != fontMetricsInt) {
            textView.setLineSpacing((float) (i2 - fontMetricsInt), 1.0f);
        }
    }

    public static ActionMode.Callback C(ActionMode.Callback callback) {
        if (!(callback instanceof q) || Build.VERSION.SDK_INT < 26) {
            return callback;
        }
        return ((q) callback).f1760a;
    }

    public static ActionMode.Callback D(ActionMode.Callback callback, TextView textView) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 26 || i2 > 27 || (callback instanceof q) || callback == null) {
            return callback;
        }
        return new q(callback, textView);
    }

    public static ArrayList a(Object obj, ArrayList arrayList) {
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (!arrayList.contains(obj)) {
            arrayList.add(obj);
        }
        return arrayList;
    }

    public static final Object b(ListenableFuture listenableFuture, d dVar) {
        try {
            if (listenableFuture.isDone()) {
                return h.e(listenableFuture);
            }
            C0526f fVar = new C0526f(1, f.r(dVar));
            listenableFuture.addListener(new o(listenableFuture, fVar, 0), m.f5342c);
            fVar.t(new j(listenableFuture, 2));
            return fVar.q();
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause != null) {
                throw cause;
            }
            NullPointerException nullPointerException = new NullPointerException();
            g.g(nullPointerException, g.class.getName());
            throw nullPointerException;
        }
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [Y0.c] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object c(o1.q r4, e1.a r5, W0.d r6) {
        /*
            boolean r0 = r6 instanceof o1.o
            if (r0 == 0) goto L_0x0013
            r0 = r6
            o1.o r0 = (o1.o) r0
            int r1 = r0.f6506j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f6506j = r1
            goto L_0x0018
        L_0x0013:
            o1.o r0 = new o1.o
            r0.<init>(r6)
        L_0x0018:
            java.lang.Object r6 = r0.f6505i
            X0.a r1 = X0.a.f1858c
            int r2 = r0.f6506j
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            e1.a r5 = r0.g
            K1.C0512d.G(r6)     // Catch:{ all -> 0x0029 }
            goto L_0x0068
        L_0x0029:
            r4 = move-exception
            goto L_0x006e
        L_0x002b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0033:
            K1.C0512d.G(r6)
            W0.i r6 = r0.f1871d
            f1.g.b(r6)
            m1.s r2 = m1.C0538s.f6442d
            W0.g r6 = r6.e(r2)
            if (r6 != r4) goto L_0x0072
            r0.getClass()     // Catch:{ all -> 0x0029 }
            r0.g = r5     // Catch:{ all -> 0x0029 }
            r0.f6506j = r3     // Catch:{ all -> 0x0029 }
            m1.f r6 = new m1.f     // Catch:{ all -> 0x0029 }
            W0.d r0 = C0.f.r(r0)     // Catch:{ all -> 0x0029 }
            r6.<init>(r3, r0)     // Catch:{ all -> 0x0029 }
            r6.r()     // Catch:{ all -> 0x0029 }
            l1.j r0 = new l1.j     // Catch:{ all -> 0x0029 }
            r2 = 1
            r0.<init>(r6, r2)     // Catch:{ all -> 0x0029 }
            o1.p r4 = (o1.p) r4     // Catch:{ all -> 0x0029 }
            r4.p(r0)     // Catch:{ all -> 0x0029 }
            java.lang.Object r4 = r6.q()     // Catch:{ all -> 0x0029 }
            if (r4 != r1) goto L_0x0068
            return r1
        L_0x0068:
            r5.a()
            T0.i r4 = T0.i.f1776a
            return r4
        L_0x006e:
            r5.a()
            throw r4
        L_0x0072:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "awaitClose() can only be invoked from the producer context"
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: a.C0073a.c(o1.q, e1.a, W0.d):java.lang.Object");
    }

    public static boolean d(i[] iVarArr, i[] iVarArr2) {
        if (iVarArr == null || iVarArr2 == null || iVarArr.length != iVarArr2.length) {
            return false;
        }
        for (int i2 = 0; i2 < iVarArr.length; i2++) {
            i iVar = iVarArr[i2];
            char c3 = iVar.f98a;
            i iVar2 = iVarArr2[i2];
            if (c3 != iVar2.f98a || iVar.f99b.length != iVar2.f99b.length) {
                return false;
            }
        }
        return true;
    }

    public static void e(String str, boolean z2) {
        if (!z2) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void f(int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException();
        }
    }

    public static void g(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static Object h(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Cloneable) {
            try {
                try {
                    return obj.getClass().getMethod("clone", (Class[]) null).invoke(obj, (Object[]) null);
                } catch (InvocationTargetException e2) {
                    Throwable cause = e2.getCause();
                    if (cause instanceof CloneNotSupportedException) {
                        throw ((CloneNotSupportedException) cause);
                    }
                    throw new Error("Unexpected exception", cause);
                } catch (IllegalAccessException e3) {
                    throw new IllegalAccessError(e3.getMessage());
                }
            } catch (NoSuchMethodException e4) {
                throw new NoSuchMethodError(e4.getMessage());
            }
        } else {
            throw new CloneNotSupportedException();
        }
    }

    public static float[] i(float[] fArr, int i2) {
        if (i2 >= 0) {
            int length = fArr.length;
            if (length >= 0) {
                int min = Math.min(i2, length);
                float[] fArr2 = new float[i2];
                System.arraycopy(fArr, 0, fArr2, 0, min);
                return fArr2;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
        throw new IllegalArgumentException();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0083, code lost:
        r13 = 0;
        r15 = 1;
        r16 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x008d, code lost:
        r13 = 0;
     */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0096 A[Catch:{ NumberFormatException -> 0x00aa }, LOOP:3: B:22:0x0068->B:41:0x0096, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00d7 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0095 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static C.i[] j(java.lang.String r17) {
        /*
            r0 = r17
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 0
            r5 = r2
            r4 = 1
        L_0x000a:
            int r6 = r17.length()
            if (r4 >= r6) goto L_0x00de
        L_0x0010:
            int r6 = r17.length()
            r7 = 69
            r8 = 101(0x65, float:1.42E-43)
            if (r4 >= r6) goto L_0x0034
            char r6 = r0.charAt(r4)
            int r9 = r6 + -65
            int r10 = r6 + -90
            int r10 = r10 * r9
            if (r10 <= 0) goto L_0x002c
            int r9 = r6 + -97
            int r10 = r6 + -122
            int r10 = r10 * r9
            if (r10 > 0) goto L_0x0031
        L_0x002c:
            if (r6 == r8) goto L_0x0031
            if (r6 == r7) goto L_0x0031
            goto L_0x0034
        L_0x0031:
            int r4 = r4 + 1
            goto L_0x0010
        L_0x0034:
            java.lang.String r5 = r0.substring(r5, r4)
            java.lang.String r5 = r5.trim()
            boolean r6 = r5.isEmpty()
            if (r6 != 0) goto L_0x00d7
            char r6 = r5.charAt(r2)
            r9 = 122(0x7a, float:1.71E-43)
            if (r6 == r9) goto L_0x00c9
            char r6 = r5.charAt(r2)
            r9 = 90
            if (r6 != r9) goto L_0x0054
            goto L_0x00c9
        L_0x0054:
            int r6 = r5.length()     // Catch:{ NumberFormatException -> 0x00aa }
            float[] r6 = new float[r6]     // Catch:{ NumberFormatException -> 0x00aa }
            int r9 = r5.length()     // Catch:{ NumberFormatException -> 0x00aa }
            r11 = r2
            r10 = 1
        L_0x0060:
            if (r10 >= r9) goto L_0x00b4
            r13 = r2
            r14 = r13
            r15 = r14
            r16 = r15
            r12 = r10
        L_0x0068:
            int r3 = r5.length()     // Catch:{ NumberFormatException -> 0x00aa }
            if (r12 >= r3) goto L_0x009a
            char r3 = r5.charAt(r12)     // Catch:{ NumberFormatException -> 0x00aa }
            r2 = 32
            if (r3 == r2) goto L_0x0091
            if (r3 == r7) goto L_0x008f
            if (r3 == r8) goto L_0x008f
            switch(r3) {
                case 44: goto L_0x0091;
                case 45: goto L_0x0088;
                case 46: goto L_0x007e;
                default: goto L_0x007d;
            }     // Catch:{ NumberFormatException -> 0x00aa }
        L_0x007d:
            goto L_0x008d
        L_0x007e:
            if (r14 != 0) goto L_0x0083
            r13 = 0
            r14 = 1
            goto L_0x0093
        L_0x0083:
            r13 = 0
            r15 = 1
            r16 = 1
            goto L_0x0093
        L_0x0088:
            if (r12 == r10) goto L_0x008d
            if (r13 != 0) goto L_0x008d
            goto L_0x0083
        L_0x008d:
            r13 = 0
            goto L_0x0093
        L_0x008f:
            r13 = 1
            goto L_0x0093
        L_0x0091:
            r13 = 0
            r15 = 1
        L_0x0093:
            if (r15 == 0) goto L_0x0096
            goto L_0x009a
        L_0x0096:
            int r12 = r12 + 1
            r2 = 0
            goto L_0x0068
        L_0x009a:
            if (r10 >= r12) goto L_0x00ac
            int r2 = r11 + 1
            java.lang.String r3 = r5.substring(r10, r12)     // Catch:{ NumberFormatException -> 0x00aa }
            float r3 = java.lang.Float.parseFloat(r3)     // Catch:{ NumberFormatException -> 0x00aa }
            r6[r11] = r3     // Catch:{ NumberFormatException -> 0x00aa }
            r11 = r2
            goto L_0x00ac
        L_0x00aa:
            r0 = move-exception
            goto L_0x00bb
        L_0x00ac:
            if (r16 == 0) goto L_0x00b1
            r10 = r12
        L_0x00af:
            r2 = 0
            goto L_0x0060
        L_0x00b1:
            int r10 = r12 + 1
            goto L_0x00af
        L_0x00b4:
            float[] r2 = i(r6, r11)     // Catch:{ NumberFormatException -> 0x00aa }
            r3 = r2
            r2 = 0
            goto L_0x00cb
        L_0x00bb:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "error in parsing \""
            java.lang.String r3 = "\""
            java.lang.String r2 = A.a.s(r2, r5, r3)
            r1.<init>(r2, r0)
            throw r1
        L_0x00c9:
            float[] r3 = new float[r2]
        L_0x00cb:
            char r5 = r5.charAt(r2)
            C.i r2 = new C.i
            r2.<init>(r5, r3)
            r1.add(r2)
        L_0x00d7:
            int r2 = r4 + 1
            r5 = r4
            r4 = r2
            r2 = 0
            goto L_0x000a
        L_0x00de:
            int r4 = r4 - r5
            r2 = 1
            if (r4 != r2) goto L_0x00f8
            int r2 = r17.length()
            if (r5 >= r2) goto L_0x00f8
            char r0 = r0.charAt(r5)
            r2 = 0
            float[] r3 = new float[r2]
            C.i r4 = new C.i
            r4.<init>(r0, r3)
            r1.add(r4)
            goto L_0x00f9
        L_0x00f8:
            r2 = 0
        L_0x00f9:
            C.i[] r0 = new C.i[r2]
            java.lang.Object[] r0 = r1.toArray(r0)
            C.i[] r0 = (C.i[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: a.C0073a.j(java.lang.String):C.i[]");
    }

    public static Path k(String str) {
        Path path = new Path();
        try {
            r(j(str), path);
            return path;
        } catch (RuntimeException e2) {
            throw new RuntimeException("Error in parsing ".concat(str), e2);
        }
    }

    /* JADX WARNING: type inference failed for: r12v0, types: [C0.i, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x014d  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0181  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0192  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x01ac  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final u0.u l(android.content.Context r31, t0.C0405a r32) {
        /*
            r7 = r31
            r8 = r32
            r0 = 22
            r9 = 2
            r10 = 1
            r11 = 0
            java.lang.String r2 = "context"
            f1.g.e(r7, r2)
            C0.i r12 = new C0.i
            java.util.concurrent.ExecutorService r3 = r8.f5448c
            r12.<init>()
            android.os.Handler r4 = new android.os.Handler
            android.os.Looper r5 = android.os.Looper.getMainLooper()
            r4.<init>(r5)
            r12.f139f = r4
            E0.a r4 = new E0.a
            r4.<init>(r12, r11)
            r12.g = r4
            D0.o r4 = new D0.o
            r4.<init>(r3, r11)
            r12.f137c = r4
            m1.r r3 = m1.C0541v.g(r4)
            r12.f138d = r3
            android.content.Context r3 = r31.getApplicationContext()
            java.lang.String r4 = "context.applicationContext"
            f1.g.d(r3, r4)
            java.lang.Object r5 = r12.f137c
            D0.o r5 = (D0.o) r5
            java.lang.String r6 = "workTaskExecutor.serialTaskExecutor"
            f1.g.d(r5, r6)
            android.content.res.Resources r6 = r31.getResources()
            r13 = 2131034118(0x7f050006, float:1.7678745E38)
            boolean r6 = r6.getBoolean(r13)
            t0.k r13 = r8.f5449d
            java.lang.String r14 = "clock"
            f1.g.e(r13, r14)
            r14 = 0
            if (r6 == 0) goto L_0x0063
            g0.p r6 = new g0.p
            r6.<init>(r3, r14)
            r6.f4981j = r10
            goto L_0x007b
        L_0x0063:
            java.lang.String r6 = "androidx.work.workdb"
            boolean r15 = l1.k.M(r6)
            r15 = r15 ^ r10
            if (r15 == 0) goto L_0x0531
            g0.p r15 = new g0.p
            r15.<init>(r3, r6)
            O.d r6 = new O.d
            r1 = 8
            r6.<init>(r3, r1)
            r15.f4980i = r6
            r6 = r15
        L_0x007b:
            r6.g = r5
            u0.a r1 = new u0.a
            r1.<init>(r13)
            java.util.ArrayList r5 = r6.f4976d
            r5.add(r1)
            h0.a[] r1 = new h0.C0339a[r10]
            u0.c r13 = u0.C0429c.f5712h
            r1[r11] = r13
            r6.a(r1)
            u0.g r1 = new u0.g
            r13 = 3
            r1.<init>(r3, r9, r13)
            h0.a[] r15 = new h0.C0339a[r10]
            r15[r11] = r1
            r6.a(r15)
            h0.a[] r1 = new h0.C0339a[r10]
            u0.c r15 = u0.C0429c.f5713i
            r1[r11] = r15
            r6.a(r1)
            h0.a[] r1 = new h0.C0339a[r10]
            u0.c r15 = u0.C0429c.f5714j
            r1[r11] = r15
            r6.a(r1)
            u0.g r1 = new u0.g
            r15 = 5
            r9 = 6
            r1.<init>(r3, r15, r9)
            h0.a[] r9 = new h0.C0339a[r10]
            r9[r11] = r1
            r6.a(r9)
            h0.a[] r1 = new h0.C0339a[r10]
            u0.c r9 = u0.C0429c.f5715k
            r1[r11] = r9
            r6.a(r1)
            h0.a[] r1 = new h0.C0339a[r10]
            u0.c r9 = u0.C0429c.f5716l
            r1[r11] = r9
            r6.a(r1)
            h0.a[] r1 = new h0.C0339a[r10]
            u0.c r9 = u0.C0429c.f5717m
            r1[r11] = r9
            r6.a(r1)
            u0.g r1 = new u0.g
            r1.<init>(r3)
            h0.a[] r9 = new h0.C0339a[r10]
            r9[r11] = r1
            r6.a(r9)
            u0.g r1 = new u0.g
            r9 = 10
            r15 = 11
            r1.<init>(r3, r9, r15)
            h0.a[] r9 = new h0.C0339a[r10]
            r9[r11] = r1
            r6.a(r9)
            h0.a[] r1 = new h0.C0339a[r10]
            u0.c r9 = u0.C0429c.f5709d
            r1[r11] = r9
            r6.a(r1)
            h0.a[] r1 = new h0.C0339a[r10]
            u0.c r9 = u0.C0429c.f5710e
            r1[r11] = r9
            r6.a(r1)
            h0.a[] r1 = new h0.C0339a[r10]
            u0.c r9 = u0.C0429c.f5711f
            r1[r11] = r9
            r6.a(r1)
            h0.a[] r1 = new h0.C0339a[r10]
            u0.c r9 = u0.C0429c.g
            r1[r11] = r9
            r6.a(r1)
            u0.g r1 = new u0.g
            r9 = 21
            r1.<init>(r3, r9, r0)
            h0.a[] r3 = new h0.C0339a[r10]
            r3[r11] = r1
            r6.a(r3)
            r6.f4983l = r11
            r6.f4984m = r10
            java.util.concurrent.Executor r1 = r6.g
            if (r1 != 0) goto L_0x0139
            java.util.concurrent.Executor r3 = r6.f4979h
            if (r3 != 0) goto L_0x0139
            e0.d r1 = l.C0368a.f5191c
            r6.f4979h = r1
        L_0x0136:
            r6.g = r1
            goto L_0x0147
        L_0x0139:
            if (r1 == 0) goto L_0x0142
            java.util.concurrent.Executor r3 = r6.f4979h
            if (r3 != 0) goto L_0x0142
            r6.f4979h = r1
            goto L_0x0147
        L_0x0142:
            if (r1 != 0) goto L_0x0147
            java.util.concurrent.Executor r1 = r6.f4979h
            goto L_0x0136
        L_0x0147:
            java.util.HashSet r1 = r6.f4987q
            java.util.LinkedHashSet r3 = r6.f4986p
            if (r1 == 0) goto L_0x017d
            java.util.Iterator r1 = r1.iterator()
        L_0x0151:
            boolean r9 = r1.hasNext()
            if (r9 == 0) goto L_0x017d
            java.lang.Object r9 = r1.next()
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r9)
            boolean r15 = r3.contains(r15)
            r15 = r15 ^ r10
            if (r15 == 0) goto L_0x016d
            goto L_0x0151
        L_0x016d:
            java.lang.String r0 = "Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: "
            java.lang.String r0 = A.a.n(r9, r0)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L_0x017d:
            k0.b r1 = r6.f4980i
            if (r1 != 0) goto L_0x0186
            T1.g r1 = new T1.g
            r1.<init>(r0)
        L_0x0186:
            r19 = r1
            long r0 = r6.n
            r16 = 0
            int r0 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
            java.lang.String r1 = "Required value was null."
            if (r0 <= 0) goto L_0x01ac
            java.lang.String r0 = r6.f4975c
            if (r0 == 0) goto L_0x01a0
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x01a0:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Cannot create auto-closing database for an in-memory database."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x01ac:
            g0.e r0 = new g0.e
            boolean r9 = r6.f4981j
            int r15 = r6.f4982k
            if (r15 == 0) goto L_0x052f
            android.content.Context r13 = r6.f4973a
            f1.g.e(r13, r2)
            if (r15 == r10) goto L_0x01be
            r23 = r15
            goto L_0x01d9
        L_0x01be:
            java.lang.String r2 = "activity"
            java.lang.Object r2 = r13.getSystemService(r2)
            boolean r15 = r2 instanceof android.app.ActivityManager
            if (r15 == 0) goto L_0x01cb
            android.app.ActivityManager r2 = (android.app.ActivityManager) r2
            goto L_0x01cc
        L_0x01cb:
            r2 = r14
        L_0x01cc:
            if (r2 == 0) goto L_0x01d7
            boolean r2 = r2.isLowRamDevice()
            if (r2 != 0) goto L_0x01d7
            r23 = 3
            goto L_0x01d9
        L_0x01d7:
            r23 = 2
        L_0x01d9:
            java.util.concurrent.Executor r2 = r6.g
            if (r2 == 0) goto L_0x0525
            java.util.concurrent.Executor r15 = r6.f4979h
            if (r15 == 0) goto L_0x051b
            boolean r1 = r6.f4983l
            boolean r11 = r6.f4984m
            java.util.ArrayList r14 = r6.f4977e
            java.util.ArrayList r10 = r6.f4978f
            java.lang.String r7 = r6.f4975c
            g0.q r8 = r6.f4985o
            r16 = r0
            r17 = r13
            r18 = r7
            r20 = r8
            r21 = r5
            r22 = r9
            r24 = r2
            r25 = r15
            r26 = r1
            r27 = r11
            r28 = r3
            r29 = r14
            r30 = r10
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            java.lang.String r1 = "klass"
            java.lang.Class r2 = r6.f4974b
            f1.g.e(r2, r1)
            java.lang.Package r1 = r2.getPackage()
            f1.g.b(r1)
            java.lang.String r1 = r1.getName()
            java.lang.String r3 = r2.getCanonicalName()
            f1.g.b(r3)
            java.lang.String r5 = "fullPackage"
            f1.g.d(r1, r5)
            int r5 = r1.length()
            if (r5 != 0) goto L_0x022f
            goto L_0x023e
        L_0x022f:
            int r5 = r1.length()
            r6 = 1
            int r5 = r5 + r6
            java.lang.String r3 = r3.substring(r5)
            java.lang.String r5 = "this as java.lang.String).substring(startIndex)"
            f1.g.d(r3, r5)
        L_0x023e:
            r5 = 95
            r6 = 46
            java.lang.String r3 = r3.replace(r6, r5)
            java.lang.String r5 = "this as java.lang.String…replace(oldChar, newChar)"
            f1.g.d(r3, r5)
            java.lang.String r5 = "_Impl"
            java.lang.String r3 = r3.concat(r5)
            int r5 = r1.length()     // Catch:{ ClassNotFoundException -> 0x04f6, IllegalAccessException -> 0x04de, InstantiationException -> 0x04c6 }
            if (r5 != 0) goto L_0x0259
            r1 = r3
            goto L_0x026b
        L_0x0259:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ ClassNotFoundException -> 0x04f6, IllegalAccessException -> 0x04de, InstantiationException -> 0x04c6 }
            r5.<init>()     // Catch:{ ClassNotFoundException -> 0x04f6, IllegalAccessException -> 0x04de, InstantiationException -> 0x04c6 }
            r5.append(r1)     // Catch:{ ClassNotFoundException -> 0x04f6, IllegalAccessException -> 0x04de, InstantiationException -> 0x04c6 }
            r5.append(r6)     // Catch:{ ClassNotFoundException -> 0x04f6, IllegalAccessException -> 0x04de, InstantiationException -> 0x04c6 }
            r5.append(r3)     // Catch:{ ClassNotFoundException -> 0x04f6, IllegalAccessException -> 0x04de, InstantiationException -> 0x04c6 }
            java.lang.String r1 = r5.toString()     // Catch:{ ClassNotFoundException -> 0x04f6, IllegalAccessException -> 0x04de, InstantiationException -> 0x04c6 }
        L_0x026b:
            java.lang.ClassLoader r5 = r2.getClassLoader()     // Catch:{ ClassNotFoundException -> 0x04f6, IllegalAccessException -> 0x04de, InstantiationException -> 0x04c6 }
            r6 = 1
            java.lang.Class r1 = java.lang.Class.forName(r1, r6, r5)     // Catch:{ ClassNotFoundException -> 0x04f6, IllegalAccessException -> 0x04de, InstantiationException -> 0x04c6 }
            java.lang.String r5 = "null cannot be cast to non-null type java.lang.Class<T of androidx.room.Room.getGeneratedImplementation>"
            f1.g.c(r1, r5)     // Catch:{ ClassNotFoundException -> 0x04f6, IllegalAccessException -> 0x04de, InstantiationException -> 0x04c6 }
            r5 = 0
            java.lang.reflect.Constructor r1 = r1.getDeclaredConstructor(r5)     // Catch:{ ClassNotFoundException -> 0x04f6, IllegalAccessException -> 0x04de, InstantiationException -> 0x04c6 }
            java.lang.Object r1 = r1.newInstance(r5)     // Catch:{ ClassNotFoundException -> 0x04f6, IllegalAccessException -> 0x04de, InstantiationException -> 0x04c6 }
            r7 = r1
            androidx.work.impl.WorkDatabase r7 = (androidx.work.impl.WorkDatabase) r7
            r7.getClass()
            k0.c r1 = r7.e(r0)
            r7.f4056d = r1
            java.util.Set r1 = r7.i()
            java.util.BitSet r2 = new java.util.BitSet
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L_0x029b:
            boolean r3 = r1.hasNext()
            java.util.LinkedHashMap r5 = r7.f4059h
            java.util.List r6 = r0.n
            if (r3 == 0) goto L_0x02f9
            java.lang.Object r3 = r1.next()
            java.lang.Class r3 = (java.lang.Class) r3
            int r8 = r6.size()
            r9 = -1
            int r8 = r8 + r9
            if (r8 < 0) goto L_0x02cd
        L_0x02b3:
            int r10 = r8 + -1
            java.lang.Object r9 = r6.get(r8)
            java.lang.Class r9 = r9.getClass()
            boolean r9 = r3.isAssignableFrom(r9)
            if (r9 == 0) goto L_0x02c7
            r2.set(r8)
            goto L_0x02ce
        L_0x02c7:
            if (r10 >= 0) goto L_0x02ca
            goto L_0x02cd
        L_0x02ca:
            r8 = r10
            r9 = -1
            goto L_0x02b3
        L_0x02cd:
            r8 = -1
        L_0x02ce:
            if (r8 < 0) goto L_0x02d8
            java.lang.Object r6 = r6.get(r8)
            r5.put(r3, r6)
            goto L_0x029b
        L_0x02d8:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "A required auto migration spec ("
            r0.<init>(r1)
            java.lang.String r1 = r3.getCanonicalName()
            r0.append(r1)
            java.lang.String r1 = ") is missing in the database configuration."
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L_0x02f9:
            int r1 = r6.size()
            r3 = -1
            int r1 = r1 + r3
            if (r1 < 0) goto L_0x031b
        L_0x0301:
            int r6 = r1 + -1
            boolean r1 = r2.get(r1)
            if (r1 == 0) goto L_0x030f
            if (r6 >= 0) goto L_0x030c
            goto L_0x031b
        L_0x030c:
            r1 = r6
            r3 = -1
            goto L_0x0301
        L_0x030f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x031b:
            java.util.List r1 = r7.g(r5)
            java.util.Iterator r1 = r1.iterator()
        L_0x0323:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0363
            java.lang.Object r2 = r1.next()
            h0.a r2 = (h0.C0339a) r2
            int r3 = r2.f5074a
            g0.q r5 = r0.f4939d
            java.util.LinkedHashMap r6 = r5.f4988c
            java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
            boolean r8 = r6.containsKey(r8)
            if (r8 == 0) goto L_0x0359
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r3 = r6.get(r3)
            java.util.Map r3 = (java.util.Map) r3
            if (r3 != 0) goto L_0x034d
            U0.o r3 = U0.o.f1788c
        L_0x034d:
            int r6 = r2.f5075b
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            boolean r3 = r3.containsKey(r6)
            if (r3 != 0) goto L_0x0323
        L_0x0359:
            r3 = 1
            h0.a[] r6 = new h0.C0339a[r3]
            r3 = 0
            r6[r3] = r2
            r5.e(r6)
            goto L_0x0323
        L_0x0363:
            k0.c r1 = r7.h()
            java.lang.Class<g0.s> r2 = g0.s.class
            java.lang.Object r1 = androidx.work.impl.WorkDatabase.q(r2, r1)
            g0.s r1 = (g0.s) r1
            k0.c r1 = r7.h()
            java.lang.Class<g0.a> r2 = g0.C0330a.class
            java.lang.Object r1 = androidx.work.impl.WorkDatabase.q(r2, r1)
            g0.a r1 = (g0.C0330a) r1
            int r1 = r0.g
            r2 = 3
            if (r1 != r2) goto L_0x0382
            r1 = 1
            goto L_0x0383
        L_0x0382:
            r1 = 0
        L_0x0383:
            k0.c r2 = r7.h()
            r2.setWriteAheadLoggingEnabled(r1)
            java.util.List r1 = r0.f4940e
            r7.g = r1
            java.util.concurrent.Executor r1 = r0.f4942h
            r7.f4054b = r1
            D0.o r1 = new D0.o
            java.util.concurrent.Executor r2 = r0.f4943i
            r3 = 2
            r1.<init>(r2, r3)
            r7.f4055c = r1
            boolean r1 = r0.f4941f
            r7.f4058f = r1
            java.util.Map r1 = r7.j()
            java.util.BitSet r2 = new java.util.BitSet
            r2.<init>()
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x03b1:
            boolean r3 = r1.hasNext()
            java.util.List r5 = r0.f4947m
            if (r3 == 0) goto L_0x0433
            java.lang.Object r3 = r1.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r6 = r3.getKey()
            java.lang.Class r6 = (java.lang.Class) r6
            java.lang.Object r3 = r3.getValue()
            java.util.List r3 = (java.util.List) r3
            java.util.Iterator r3 = r3.iterator()
        L_0x03cf:
            boolean r8 = r3.hasNext()
            if (r8 == 0) goto L_0x03b1
            java.lang.Object r8 = r3.next()
            java.lang.Class r8 = (java.lang.Class) r8
            int r9 = r5.size()
            r10 = -1
            int r9 = r9 + r10
            if (r9 < 0) goto L_0x03fd
        L_0x03e3:
            int r11 = r9 + -1
            java.lang.Object r10 = r5.get(r9)
            java.lang.Class r10 = r10.getClass()
            boolean r10 = r8.isAssignableFrom(r10)
            if (r10 == 0) goto L_0x03f7
            r2.set(r9)
            goto L_0x03fe
        L_0x03f7:
            if (r11 >= 0) goto L_0x03fa
            goto L_0x03fd
        L_0x03fa:
            r9 = r11
            r10 = -1
            goto L_0x03e3
        L_0x03fd:
            r9 = -1
        L_0x03fe:
            if (r9 < 0) goto L_0x040a
            java.util.LinkedHashMap r10 = r7.f4063l
            java.lang.Object r9 = r5.get(r9)
            r10.put(r8, r9)
            goto L_0x03cf
        L_0x040a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "A required type converter ("
            r0.<init>(r1)
            r0.append(r8)
            java.lang.String r1 = ") for "
            r0.append(r1)
            java.lang.String r1 = r6.getCanonicalName()
            r0.append(r1)
            java.lang.String r1 = " is missing in the database configuration."
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L_0x0433:
            int r0 = r5.size()
            r1 = -1
            int r0 = r0 + r1
            if (r0 < 0) goto L_0x0465
        L_0x043b:
            int r3 = r0 + -1
            boolean r6 = r2.get(r0)
            if (r6 == 0) goto L_0x0448
            if (r3 >= 0) goto L_0x0446
            goto L_0x0465
        L_0x0446:
            r0 = r3
            goto L_0x043b
        L_0x0448:
            java.lang.Object r0 = r5.get(r0)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unexpected type converter "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder."
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L_0x0465:
            A0.o r8 = new A0.o
            android.content.Context r0 = r31.getApplicationContext()
            f1.g.d(r0, r4)
            r8.<init>(r0, r12)
            u0.f r9 = new u0.f
            android.content.Context r0 = r31.getApplicationContext()
            r10 = r32
            r9.<init>(r0, r10, r12, r7)
            java.lang.String r0 = u0.C0436j.f5741a
            x0.d r11 = new x0.d
            r13 = r31
            r11.<init>(r13, r7, r10)
            java.lang.Class<androidx.work.impl.background.systemjob.SystemJobService> r0 = androidx.work.impl.background.systemjob.SystemJobService.class
            r1 = 1
            D0.m.a(r13, r0, r1)
            t0.x r0 = t0.x.e()
            java.lang.String r1 = u0.C0436j.f5741a
            java.lang.String r2 = "Created SystemJobScheduler and enabled SystemJobService"
            r0.a(r1, r2)
            v0.c r14 = new v0.c
            C0.e r5 = new C0.e
            r5.<init>((u0.C0432f) r9, (C0.i) r12)
            r0 = r14
            r1 = r31
            r2 = r32
            r3 = r8
            r4 = r9
            r6 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r0 = 2
            u0.h[] r0 = new u0.C0434h[r0]
            r1 = 0
            r0[r1] = r11
            r1 = 1
            r0[r1] = r14
            java.util.List r5 = U0.g.I(r0)
            u0.u r11 = new u0.u
            android.content.Context r1 = r31.getApplicationContext()
            r0 = r11
            r2 = r32
            r3 = r12
            r4 = r7
            r6 = r9
            r7 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r11
        L_0x04c6:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Failed to create an instance of "
            r1.<init>(r3)
            java.lang.String r2 = r2.getCanonicalName()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x04de:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Cannot access the constructor "
            r1.<init>(r3)
            java.lang.String r2 = r2.getCanonicalName()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x04f6:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "Cannot find implementation for "
            r1.<init>(r4)
            java.lang.String r2 = r2.getCanonicalName()
            r1.append(r2)
            java.lang.String r2 = ". "
            r1.append(r2)
            r1.append(r3)
            java.lang.String r2 = " does not exist"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x051b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0525:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x052f:
            r0 = r14
            throw r0
        L_0x0531:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: a.C0073a.l(android.content.Context, t0.a):u0.u");
    }

    public static i[] m(i[] iVarArr) {
        i[] iVarArr2 = new i[iVarArr.length];
        for (int i2 = 0; i2 < iVarArr.length; i2++) {
            iVarArr2[i2] = new i(iVarArr[i2]);
        }
        return iVarArr2;
    }

    public static final Class n(b bVar) {
        g.e(bVar, "<this>");
        Class a3 = ((c) bVar).a();
        if (!a3.isPrimitive()) {
            return a3;
        }
        String name = a3.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (!name.equals("double")) {
                    return a3;
                }
                return Double.class;
            case 104431:
                if (!name.equals("int")) {
                    return a3;
                }
                return Integer.class;
            case 3039496:
                if (!name.equals("byte")) {
                    return a3;
                }
                return Byte.class;
            case 3052374:
                if (!name.equals("char")) {
                    return a3;
                }
                return Character.class;
            case 3327612:
                if (!name.equals("long")) {
                    return a3;
                }
                return Long.class;
            case 3625364:
                if (!name.equals("void")) {
                    return a3;
                }
                return Void.class;
            case 64711720:
                if (!name.equals("boolean")) {
                    return a3;
                }
                return Boolean.class;
            case 97526364:
                if (!name.equals("float")) {
                    return a3;
                }
                return Float.class;
            case 109413500:
                if (!name.equals("short")) {
                    return a3;
                }
                return Short.class;
            default:
                return a3;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0054, code lost:
        if (r7 != 2) goto L_0x002b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0068, code lost:
        if (r5 != false) goto L_0x006a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x006a, code lost:
        r7 = android.text.TextDirectionHeuristics.FIRSTSTRONG_RTL;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x006d, code lost:
        r7 = android.text.TextDirectionHeuristics.FIRSTSTRONG_LTR;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static I.g o(android.widget.TextView r7) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L_0x0010
            I.g r0 = new I.g
            android.text.PrecomputedText$Params r7 = P.o.c(r7)
            r0.<init>(r7)
            return r0
        L_0x0010:
            android.text.TextPaint r2 = new android.text.TextPaint
            android.text.TextPaint r3 = r7.getPaint()
            r2.<init>(r3)
            android.text.TextDirectionHeuristic r3 = android.text.TextDirectionHeuristics.FIRSTSTRONG_LTR
            int r3 = P.m.a(r7)
            int r4 = P.m.d(r7)
            android.text.method.TransformationMethod r5 = r7.getTransformationMethod()
            boolean r5 = r5 instanceof android.text.method.PasswordTransformationMethod
            if (r5 == 0) goto L_0x002e
        L_0x002b:
            android.text.TextDirectionHeuristic r7 = android.text.TextDirectionHeuristics.LTR
            goto L_0x0075
        L_0x002e:
            r5 = 1
            r6 = 0
            if (r0 < r1) goto L_0x0059
            int r0 = r7.getInputType()
            r0 = r0 & 15
            r1 = 3
            if (r0 != r1) goto L_0x0059
            java.util.Locale r7 = r7.getTextLocale()
            android.icu.text.DecimalFormatSymbols r7 = P.n.a(r7)
            java.lang.String[] r7 = P.o.b(r7)
            r7 = r7[r6]
            int r7 = r7.codePointAt(r6)
            byte r7 = java.lang.Character.getDirectionality(r7)
            if (r7 == r5) goto L_0x0056
            r0 = 2
            if (r7 != r0) goto L_0x002b
        L_0x0056:
            android.text.TextDirectionHeuristic r7 = android.text.TextDirectionHeuristics.RTL
            goto L_0x0075
        L_0x0059:
            int r0 = r7.getLayoutDirection()
            if (r0 != r5) goto L_0x0060
            goto L_0x0061
        L_0x0060:
            r5 = r6
        L_0x0061:
            int r7 = r7.getTextDirection()
            switch(r7) {
                case 2: goto L_0x0073;
                case 3: goto L_0x002b;
                case 4: goto L_0x0056;
                case 5: goto L_0x0070;
                case 6: goto L_0x006d;
                case 7: goto L_0x006a;
                default: goto L_0x0068;
            }
        L_0x0068:
            if (r5 == 0) goto L_0x006d
        L_0x006a:
            android.text.TextDirectionHeuristic r7 = android.text.TextDirectionHeuristics.FIRSTSTRONG_RTL
            goto L_0x0075
        L_0x006d:
            android.text.TextDirectionHeuristic r7 = android.text.TextDirectionHeuristics.FIRSTSTRONG_LTR
            goto L_0x0075
        L_0x0070:
            android.text.TextDirectionHeuristic r7 = android.text.TextDirectionHeuristics.LOCALE
            goto L_0x0075
        L_0x0073:
            android.text.TextDirectionHeuristic r7 = android.text.TextDirectionHeuristics.ANYRTL_LTR
        L_0x0075:
            I.g r0 = new I.g
            r0.<init>(r2, r7, r3, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: a.C0073a.o(android.widget.TextView):I.g");
    }

    public static boolean p(CharSequence charSequence) {
        if (charSequence == null) {
            return true;
        }
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            if (!Character.isWhitespace(charSequence.charAt(i2))) {
                return false;
            }
        }
        return true;
    }

    public static l q(W0.i iVar, p pVar) {
        g.e(iVar, "context");
        a.l(1, "start");
        return C0512d.q(new com.google.android.datatransport.runtime.scheduling.jobscheduling.c(iVar, 1, pVar));
    }

    public static void r(i[] iVarArr, Path path) {
        int i2;
        int i3;
        int i4;
        char c3;
        int i5;
        i iVar;
        int i6;
        char c4;
        int i7;
        int i8;
        i iVar2;
        boolean z2;
        boolean z3;
        float f2;
        float f3;
        int i9;
        char c5;
        int i10;
        int i11;
        float f4;
        float f5;
        boolean z4;
        boolean z5;
        int i12;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        i[] iVarArr2 = iVarArr;
        Path path2 = path;
        int i13 = 6;
        float[] fArr = new float[6];
        int length = iVarArr2.length;
        int i14 = 0;
        char c6 = 'm';
        while (i14 < length) {
            i iVar3 = iVarArr2[i14];
            char c7 = iVar3.f98a;
            float f16 = fArr[0];
            float f17 = fArr[1];
            float f18 = fArr[2];
            float f19 = fArr[3];
            float f20 = fArr[4];
            float f21 = fArr[5];
            switch (c7) {
                case 'A':
                case 'a':
                    i2 = 7;
                    break;
                case 'C':
                case 'c':
                    i2 = i13;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i2 = 1;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i2 = 4;
                    break;
                case 'Z':
                case 'z':
                    path.close();
                    path2.moveTo(f20, f21);
                    f16 = f20;
                    f18 = f16;
                    f17 = f21;
                    f19 = f17;
                    break;
            }
            i2 = 2;
            float f22 = f20;
            float f23 = f21;
            float f24 = f16;
            float f25 = f17;
            int i15 = 0;
            while (true) {
                float[] fArr2 = iVar3.f99b;
                if (i15 < fArr2.length) {
                    if (c7 != 'A') {
                        if (c7 != 'C') {
                            if (c7 == 'H') {
                                float[] fArr3 = fArr2;
                                i3 = i15;
                                c3 = c7;
                                i4 = i14;
                                i5 = length;
                                iVar = iVar3;
                                path2.lineTo(fArr3[i3], f25);
                                f24 = fArr3[i3];
                            } else if (c7 == 'Q') {
                                float[] fArr4 = fArr2;
                                i9 = i15;
                                c5 = c7;
                                i10 = i14;
                                i11 = length;
                                iVar = iVar3;
                                int i16 = i9 + 1;
                                int i17 = i9 + 2;
                                int i18 = i9 + 3;
                                path2.quadTo(fArr4[i9], fArr4[i16], fArr4[i17], fArr4[i18]);
                                f4 = fArr4[i9];
                                f5 = fArr4[i16];
                                f24 = fArr4[i17];
                                f25 = fArr4[i18];
                            } else if (c7 == 'V') {
                                float[] fArr5 = fArr2;
                                i3 = i15;
                                c3 = c7;
                                i4 = i14;
                                i5 = length;
                                iVar = iVar3;
                                path2.lineTo(f24, fArr5[i3]);
                                f25 = fArr5[i3];
                            } else if (c7 != 'a') {
                                if (c7 != 'c') {
                                    if (c7 == 'h') {
                                        float[] fArr6 = fArr2;
                                        i3 = i15;
                                        float f26 = f25;
                                        path2.rLineTo(fArr6[i3], 0.0f);
                                        f24 += fArr6[i3];
                                    } else if (c7 == 'q') {
                                        float[] fArr7 = fArr2;
                                        i3 = i15;
                                        float f27 = f25;
                                        float f28 = f24;
                                        int i19 = i3 + 1;
                                        int i20 = i3 + 2;
                                        int i21 = i3 + 3;
                                        path2.rQuadTo(fArr7[i3], fArr7[i19], fArr7[i20], fArr7[i21]);
                                        float f29 = f28 + fArr7[i3];
                                        float f30 = f28 + fArr7[i20];
                                        f25 = f27 + fArr7[i21];
                                        f19 = fArr7[i19] + f27;
                                        f18 = f29;
                                        c3 = c7;
                                        i4 = i14;
                                        i5 = length;
                                        f24 = f30;
                                    } else if (c7 == 'v') {
                                        float[] fArr8 = fArr2;
                                        i3 = i15;
                                        float f31 = f24;
                                        path2.rLineTo(0.0f, fArr8[i3]);
                                        f25 += fArr8[i3];
                                    } else if (c7 != 'L') {
                                        if (c7 == 'M') {
                                            float[] fArr9 = fArr2;
                                            i3 = i15;
                                            f24 = fArr9[i3];
                                            f25 = fArr9[i3 + 1];
                                            if (i3 > 0) {
                                                path2.lineTo(f24, f25);
                                            } else {
                                                path2.moveTo(f24, f25);
                                            }
                                        } else if (c7 != 'S') {
                                            if (c7 == 'T') {
                                                float[] fArr10 = fArr2;
                                                i12 = i15;
                                                float f32 = f25;
                                                float f33 = f24;
                                                if (c6 == 'q' || c6 == 't' || c6 == 'Q' || c6 == 'T') {
                                                    f6 = (f33 * 2.0f) - f18;
                                                    f7 = (f32 * 2.0f) - f19;
                                                } else {
                                                    f6 = f33;
                                                    f7 = f32;
                                                }
                                                int i22 = i12 + 1;
                                                path2.quadTo(f6, f7, fArr10[i12], fArr10[i22]);
                                                f8 = fArr10[i12];
                                                f9 = fArr10[i22];
                                            } else if (c7 == 'l') {
                                                float[] fArr11 = fArr2;
                                                i3 = i15;
                                                int i23 = i3 + 1;
                                                path2.rLineTo(fArr11[i3], fArr11[i23]);
                                                f24 += fArr11[i3];
                                                f25 += fArr11[i23];
                                            } else if (c7 == 'm') {
                                                float[] fArr12 = fArr2;
                                                i3 = i15;
                                                float f34 = fArr12[i3];
                                                f24 += f34;
                                                float f35 = fArr12[i3 + 1];
                                                f25 += f35;
                                                if (i3 > 0) {
                                                    path2.rLineTo(f34, f35);
                                                } else {
                                                    path2.rMoveTo(f34, f35);
                                                }
                                            } else if (c7 == 's') {
                                                if (c6 == 'c' || c6 == 's' || c6 == 'C' || c6 == 'S') {
                                                    float f36 = f24 - f18;
                                                    f13 = f25 - f19;
                                                    f12 = f36;
                                                } else {
                                                    f13 = 0.0f;
                                                    f12 = 0.0f;
                                                }
                                                float f37 = fArr2[i15];
                                                int i24 = i15 + 1;
                                                int i25 = i15 + 2;
                                                int i26 = i15 + 3;
                                                float[] fArr13 = fArr2;
                                                i12 = i15;
                                                float f38 = f13;
                                                float f39 = f37;
                                                float f40 = fArr2[i24];
                                                float f41 = f25;
                                                float f42 = f24;
                                                path.rCubicTo(f12, f38, f39, f40, fArr2[i25], fArr2[i26]);
                                                f6 = f42 + fArr13[i12];
                                                f7 = f41 + fArr13[i24];
                                                f8 = f42 + fArr13[i25];
                                                f9 = fArr13[i26] + f41;
                                            } else if (c7 != 't') {
                                                i3 = i15;
                                            } else {
                                                if (c6 == 'q' || c6 == 't' || c6 == 'Q' || c6 == 'T') {
                                                    f14 = f24 - f18;
                                                    f15 = f25 - f19;
                                                } else {
                                                    f15 = 0;
                                                    f14 = 0;
                                                }
                                                int i27 = i15 + 1;
                                                path2.rQuadTo(f14, f15, fArr2[i15], fArr2[i27]);
                                                float f43 = f14 + f24;
                                                float f44 = f15 + f25;
                                                f24 += fArr2[i15];
                                                f25 += fArr2[i27];
                                                f19 = f44;
                                                i3 = i15;
                                                c3 = c7;
                                                i4 = i14;
                                                i5 = length;
                                                f18 = f43;
                                            }
                                            f19 = f7;
                                            f18 = f6;
                                            c3 = c7;
                                            i4 = i14;
                                            i5 = length;
                                            f24 = f8;
                                            f25 = f9;
                                        } else {
                                            float[] fArr14 = fArr2;
                                            i3 = i15;
                                            float f45 = f25;
                                            float f46 = f24;
                                            if (c6 == 'c' || c6 == 's' || c6 == 'C' || c6 == 'S') {
                                                f10 = (f45 * 2.0f) - f19;
                                                f11 = (f46 * 2.0f) - f18;
                                            } else {
                                                f11 = f46;
                                                f10 = f45;
                                            }
                                            int i28 = i3 + 1;
                                            int i29 = i3 + 2;
                                            int i30 = i3 + 3;
                                            path.cubicTo(f11, f10, fArr14[i3], fArr14[i28], fArr14[i29], fArr14[i30]);
                                            float f47 = fArr14[i3];
                                            float f48 = fArr14[i28];
                                            f24 = fArr14[i29];
                                            f25 = fArr14[i30];
                                            f19 = f48;
                                            f18 = f47;
                                        }
                                        f23 = f25;
                                        f22 = f24;
                                    } else {
                                        float[] fArr15 = fArr2;
                                        i3 = i15;
                                        int i31 = i3 + 1;
                                        path2.lineTo(fArr15[i3], fArr15[i31]);
                                        f24 = fArr15[i3];
                                        f25 = fArr15[i31];
                                    }
                                    c3 = c7;
                                    i4 = i14;
                                    i5 = length;
                                } else {
                                    float[] fArr16 = fArr2;
                                    i12 = i15;
                                    float f49 = f25;
                                    float f50 = f24;
                                    int i32 = i12 + 2;
                                    int i33 = i12 + 3;
                                    int i34 = i12 + 4;
                                    int i35 = i12 + 5;
                                    path.rCubicTo(fArr16[i12], fArr16[i12 + 1], fArr16[i32], fArr16[i33], fArr16[i34], fArr16[i35]);
                                    f6 = f50 + fArr16[i32];
                                    f7 = f49 + fArr16[i33];
                                    f8 = f50 + fArr16[i34];
                                    f9 = fArr16[i35] + f49;
                                    f19 = f7;
                                    f18 = f6;
                                    c3 = c7;
                                    i4 = i14;
                                    i5 = length;
                                    f24 = f8;
                                    f25 = f9;
                                }
                                iVar = iVar3;
                            } else {
                                float[] fArr17 = fArr2;
                                i6 = i15;
                                float f51 = f25;
                                float f52 = f24;
                                int i36 = i6 + 5;
                                float f53 = fArr17[i36] + f52;
                                int i37 = i6 + 6;
                                float f54 = fArr17[i37] + f51;
                                float f55 = fArr17[i6];
                                float f56 = fArr17[i6 + 1];
                                float f57 = fArr17[i6 + 2];
                                if (fArr17[i6 + 3] != 0.0f) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (fArr17[i6 + 4] != 0.0f) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                c4 = c7;
                                float f58 = f57;
                                i8 = length;
                                iVar2 = iVar3;
                                i7 = i14;
                                i.a(path, f52, f51, f53, f54, f55, f56, f58, z4, z5);
                                f2 = f52 + fArr17[i36];
                                f3 = f51 + fArr17[i37];
                            }
                            i15 = i3 + i2;
                            i[] iVarArr3 = iVarArr;
                            iVar3 = iVar;
                            length = i5;
                            c6 = c3;
                            c7 = c6;
                            i14 = i4;
                        } else {
                            float[] fArr18 = fArr2;
                            i9 = i15;
                            c5 = c7;
                            i10 = i14;
                            i11 = length;
                            iVar = iVar3;
                            int i38 = i9 + 2;
                            int i39 = i9 + 3;
                            int i40 = i9 + 4;
                            int i41 = i9 + 5;
                            path.cubicTo(fArr18[i9], fArr18[i9 + 1], fArr18[i38], fArr18[i39], fArr18[i40], fArr18[i41]);
                            f24 = fArr18[i40];
                            f25 = fArr18[i41];
                            f4 = fArr18[i38];
                            f5 = fArr18[i39];
                        }
                        f18 = f4;
                        f19 = f5;
                        i15 = i3 + i2;
                        i[] iVarArr32 = iVarArr;
                        iVar3 = iVar;
                        length = i5;
                        c6 = c3;
                        c7 = c6;
                        i14 = i4;
                    } else {
                        float[] fArr19 = fArr2;
                        i6 = i15;
                        float f59 = f25;
                        float f60 = f24;
                        c4 = c7;
                        i7 = i14;
                        i8 = length;
                        iVar2 = iVar3;
                        int i42 = i6 + 5;
                        float f61 = fArr19[i42];
                        int i43 = i6 + 6;
                        float f62 = fArr19[i43];
                        float f63 = fArr19[i6];
                        float f64 = fArr19[i6 + 1];
                        float f65 = fArr19[i6 + 2];
                        if (fArr19[i6 + 3] != 0.0f) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (fArr19[i6 + 4] != 0.0f) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        i.a(path, f60, f59, f61, f62, f63, f64, f65, z2, z3);
                        f2 = fArr19[i42];
                        f3 = fArr19[i43];
                    }
                    f19 = f25;
                    f18 = f24;
                    i15 = i3 + i2;
                    i[] iVarArr322 = iVarArr;
                    iVar3 = iVar;
                    length = i5;
                    c6 = c3;
                    c7 = c6;
                    i14 = i4;
                } else {
                    fArr[0] = f24;
                    fArr[1] = f25;
                    fArr[2] = f18;
                    fArr[3] = f19;
                    fArr[4] = f22;
                    fArr[5] = f23;
                    c6 = iVar3.f98a;
                    i14++;
                    iVarArr2 = iVarArr;
                    length = length;
                    i13 = 6;
                }
            }
        }
    }

    public static void s(InputConnection inputConnection, EditorInfo editorInfo, View view) {
        if (inputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            }
        }
    }

    public static final Cursor v(WorkDatabase workDatabase, r rVar) {
        g.e(workDatabase, "db");
        g.e(rVar, "sqLiteQuery");
        return workDatabase.m(rVar, (CancellationSignal) null);
    }

    public static ArrayList w(Object obj, ArrayList arrayList) {
        if (arrayList == null) {
            return arrayList;
        }
        arrayList.remove(obj);
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public static final void x(Object[] objArr, int i2, int i3) {
        g.e(objArr, "<this>");
        while (i2 < i3) {
            objArr[i2] = null;
            i2++;
        }
    }

    public static void y(Window window, boolean z2) {
        int i2;
        if (Build.VERSION.SDK_INT >= 30) {
            C0168n0.a(window, z2);
            return;
        }
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        if (z2) {
            i2 = systemUiVisibility & -1793;
        } else {
            i2 = systemUiVisibility | 1792;
        }
        decorView.setSystemUiVisibility(i2);
    }

    public static void z(TextView textView, int i2) {
        int i3;
        f(i2);
        if (Build.VERSION.SDK_INT >= 28) {
            P.o.d(textView, i2);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        if (textView.getIncludeFontPadding()) {
            i3 = fontMetricsInt.top;
        } else {
            i3 = fontMetricsInt.ascent;
        }
        if (i2 > Math.abs(i3)) {
            textView.setPadding(textView.getPaddingLeft(), i2 + i3, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public abstract void t(Throwable th);

    public abstract void u(C0.i iVar);
}
