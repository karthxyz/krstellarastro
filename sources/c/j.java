package C;

import C0.m;
import D0.b;
import H0.C0002a1;
import H0.C0020g1;
import H0.C0063v0;
import H0.C0066w0;
import H0.C0070y0;
import H0.C0072z0;
import H0.X0;
import H0.Y0;
import H0.Z;
import H0.Z0;
import I0.l;
import I0.r;
import I0.v;
import N0.a;
import a.C0073a;
import a0.C0076c;
import a0.C0077d;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.ContentInfo;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.view.menu.o;
import androidx.appcompat.widget.T0;
import androidx.core.view.C;
import androidx.core.view.C0145c;
import androidx.core.view.C0149e;
import androidx.core.view.C0151f;
import androidx.core.view.C0155h;
import androidx.core.widget.NestedScrollView;
import androidx.emoji2.text.i;
import androidx.lifecycle.U;
import androidx.lifecycle.X;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.guruvashishta.brahmaved.GeneralRPM;
import com.guruvashishta.brahmaved.R;
import com.guruvashishta.brahmaved.Tabs;
import com.guruvashishta.brahmaved.choice;
import e0.e;
import f1.g;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class j implements Z, C0155h, X, T0, C0145c, C0149e, i, e {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f100c;

    /* renamed from: d  reason: collision with root package name */
    public Object f101d;

    public j(int i2) {
        this.f100c = i2;
        switch (i2) {
            case 28:
                this.f101d = new HashMap();
                return;
            default:
                this.f101d = new a();
                return;
        }
    }

    public static void r(List list) {
        Iterator it = list.iterator();
        if (it.hasNext()) {
            com.google.common.math.a.n(it.next());
            throw null;
        }
    }

    public U a(Class cls) {
        throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
    }

    public ClipData b() {
        return ((ContentInfo) this.f101d).getClip();
    }

    public C0151f build() {
        return new C0151f(new j(((ContentInfo.Builder) this.f101d).build()));
    }

    public void c(o oVar, MenuItem menuItem) {
        ((androidx.appcompat.view.menu.i) this.f101d).f2096o.removeCallbacksAndMessages(oVar);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: androidx.appcompat.view.menu.h} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d(androidx.appcompat.view.menu.o r8, androidx.appcompat.view.menu.q r9) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.f101d
            androidx.appcompat.view.menu.i r0 = (androidx.appcompat.view.menu.i) r0
            android.os.Handler r1 = r0.f2096o
            r2 = 0
            r1.removeCallbacksAndMessages(r2)
            java.util.ArrayList r1 = r0.f2098q
            int r3 = r1.size()
            r4 = 0
        L_0x0011:
            r5 = -1
            if (r4 >= r3) goto L_0x0022
            java.lang.Object r6 = r1.get(r4)
            androidx.appcompat.view.menu.h r6 = (androidx.appcompat.view.menu.h) r6
            androidx.appcompat.view.menu.o r6 = r6.f2082b
            if (r8 != r6) goto L_0x001f
            goto L_0x0023
        L_0x001f:
            int r4 = r4 + 1
            goto L_0x0011
        L_0x0022:
            r4 = r5
        L_0x0023:
            if (r4 != r5) goto L_0x0026
            return
        L_0x0026:
            int r4 = r4 + 1
            int r3 = r1.size()
            if (r4 >= r3) goto L_0x0035
            java.lang.Object r1 = r1.get(r4)
            r2 = r1
            androidx.appcompat.view.menu.h r2 = (androidx.appcompat.view.menu.h) r2
        L_0x0035:
            androidx.appcompat.view.menu.g r1 = new androidx.appcompat.view.menu.g
            r1.<init>((C.j) r7, (androidx.appcompat.view.menu.h) r2, (androidx.appcompat.view.menu.q) r9, (androidx.appcompat.view.menu.o) r8)
            long r2 = android.os.SystemClock.uptimeMillis()
            r4 = 200(0xc8, double:9.9E-322)
            long r2 = r2 + r4
            android.os.Handler r9 = r0.f2096o
            r9.postAtTime(r1, r8, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: C.j.d(androidx.appcompat.view.menu.o, androidx.appcompat.view.menu.q):void");
    }

    public void e(int i2, int i3, int i4) {
        switch (this.f100c) {
            case 1:
                GeneralRPM generalRPM = (GeneralRPM) this.f101d;
                StringBuilder sb = new StringBuilder();
                Locale locale = Locale.US;
                A.a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i2)}, sb, ":");
                A.a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i3)}, sb, ":");
                sb.append(String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i4)}));
                ((Button) generalRPM.findViewById(R.id.transittime)).setText(sb.toString());
                generalRPM.f();
                return;
            case 2:
                C0066w0 w0Var = (C0066w0) this.f101d;
                Button button = w0Var.f1162o;
                StringBuilder sb2 = new StringBuilder();
                Locale locale2 = Locale.US;
                A.a.z(locale2, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i2)}, sb2, ":");
                A.a.z(locale2, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i3)}, sb2, ":");
                sb2.append(String.format(locale2, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i4)}));
                button.setText(sb2.toString());
                C0063v0 v0Var = w0Var.f1159f;
                v0Var.f1133e = i2;
                v0Var.f1134f = i3;
                v0Var.g = i4;
                w0Var.k();
                return;
            case 3:
                C0072z0 z0Var = (C0072z0) this.f101d;
                Button button2 = z0Var.f1216j;
                StringBuilder sb3 = new StringBuilder();
                Locale locale3 = Locale.US;
                A.a.z(locale3, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i2)}, sb3, ":");
                A.a.z(locale3, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i3)}, sb3, ":");
                sb3.append(String.format(locale3, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i4)}));
                button2.setText(sb3.toString());
                C0070y0 y0Var = z0Var.f1214f;
                y0Var.f1192e = i2;
                y0Var.f1193f = i3;
                y0Var.g = i4;
                z0Var.j();
                return;
            case 4:
                Y0 y02 = (Y0) this.f101d;
                Button button3 = y02.f685q;
                StringBuilder sb4 = new StringBuilder();
                Locale locale4 = Locale.US;
                A.a.z(locale4, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i2)}, sb4, ":");
                A.a.z(locale4, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i3)}, sb4, ":");
                sb4.append(String.format(locale4, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i4)}));
                button3.setText(sb4.toString());
                X0 x02 = y02.f680f;
                x02.f652e = i2;
                x02.f653f = i3;
                x02.g = i4;
                y02.j();
                return;
            case 5:
                Z0 z02 = (Z0) this.f101d;
                Button button4 = z02.f694r;
                StringBuilder sb5 = new StringBuilder();
                Locale locale5 = Locale.US;
                A.a.z(locale5, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i2)}, sb5, ":");
                A.a.z(locale5, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i3)}, sb5, ":");
                sb5.append(String.format(locale5, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i4)}));
                button4.setText(sb5.toString());
                X0 x03 = z02.f690j;
                x03.f652e = i2;
                x03.f653f = i3;
                x03.g = i4;
                z02.j();
                return;
            case 6:
                C0002a1 a1Var = (C0002a1) this.f101d;
                Button button5 = a1Var.f707r;
                StringBuilder sb6 = new StringBuilder();
                Locale locale6 = Locale.US;
                A.a.z(locale6, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i2)}, sb6, ":");
                A.a.z(locale6, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i3)}, sb6, ":");
                sb6.append(String.format(locale6, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i4)}));
                button5.setText(sb6.toString());
                X0 x04 = a1Var.f703j;
                x04.f652e = i2;
                x04.f653f = i3;
                x04.g = i4;
                a1Var.j();
                return;
            case 7:
                Tabs tabs = (Tabs) this.f101d;
                StringBuilder sb7 = new StringBuilder();
                Locale locale7 = Locale.US;
                A.a.z(locale7, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i2)}, sb7, ":");
                A.a.z(locale7, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i3)}, sb7, ":");
                sb7.append(String.format(locale7, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i4)}));
                ((Button) tabs.findViewById(R.id.transittime)).setText(sb7.toString());
                tabs.f();
                return;
            default:
                choice choice = (choice) this.f101d;
                Button button6 = choice.f4547o;
                StringBuilder sb8 = new StringBuilder();
                Locale locale8 = Locale.US;
                A.a.z(locale8, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i2)}, sb8, ":");
                A.a.z(locale8, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i3)}, sb8, ":");
                sb8.append(String.format(locale8, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i4)}));
                button6.setText(sb8.toString());
                C0020g1 g1Var = choice.f4548p;
                g1Var.f863d = i2;
                g1Var.f864e = i3;
                g1Var.f865f = i4;
                choice.g();
                return;
        }
    }

    public boolean f(float f2) {
        if (f2 == 0.0f) {
            return false;
        }
        p();
        ((NestedScrollView) this.f101d).e((int) f2);
        return true;
    }

    public void g(C0073a aVar) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15, TimeUnit.SECONDS, new LinkedBlockingDeque(), new androidx.emoji2.text.a("EmojiCompatInitializer"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new b(this, 1, aVar, threadPoolExecutor));
    }

    public int h() {
        return ((ContentInfo) this.f101d).getFlags();
    }

    public void i() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    public ContentInfo j() {
        return (ContentInfo) this.f101d;
    }

    public void k(int i2, Object obj) {
        String str;
        switch (i2) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
            default:
                str = "";
                break;
        }
        if (i2 == 6 || i2 == 7 || i2 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.f101d).setResultCode(i2);
    }

    public void l(Uri uri) {
        ((ContentInfo.Builder) this.f101d).setLinkUri(uri);
    }

    public int m() {
        return ((ContentInfo) this.f101d).getSource();
    }

    public U n(Class cls, C0076c cVar) {
        U u2 = null;
        for (C0077d dVar : (C0077d[]) this.f101d) {
            if (g.a(dVar.f1879a, cls)) {
                Object f2 = dVar.f1880b.f(cVar);
                if (f2 instanceof U) {
                    u2 = (U) f2;
                } else {
                    u2 = null;
                }
            }
        }
        if (u2 != null) {
            return u2;
        }
        throw new IllegalArgumentException("No initializer set for given class ".concat(cls.getName()));
    }

    public float o() {
        return -((NestedScrollView) this.f101d).getVerticalScrollFactorCompat();
    }

    public void p() {
        ((NestedScrollView) this.f101d).g.abortAnimation();
    }

    public void q(int i2) {
        ((ContentInfo.Builder) this.f101d).setFlags(i2);
    }

    public Object s() {
        return ((HashMap) this.f101d).get("org.mortbay.jetty.Request.maxFormContentSize");
    }

    public void setExtras(Bundle bundle) {
        ((ContentInfo.Builder) this.f101d).setExtras(bundle);
    }

    public double t(int i2, double d2, double d3) {
        m mVar = (m) this.f101d;
        int d02 = mVar.d0("EPHEMERIS");
        int i3 = 1179664 | d02;
        if (mVar.Q("SIDEREAL")) {
            i3 = 1245200 | d02;
        }
        l lVar = new l();
        lVar.j(d3);
        r q02 = mVar.q0(lVar);
        return q02.j(new v(q02, i2, i3, d2), d3, false);
    }

    public String toString() {
        switch (this.f100c) {
            case 20:
                return "ContentInfoCompat{" + ((ContentInfo) this.f101d) + "}";
            case 28:
                return ((HashMap) this.f101d).toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x004f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public double u(double r15, double r17, int r19, boolean r20) {
        /*
            r14 = this;
            r0 = r17
            r2 = r14
            java.lang.Object r3 = r2.f101d
            C0.m r3 = (C0.m) r3
            java.lang.String r4 = "NODES"
            boolean r4 = r3.Q(r4)
            r5 = 10
            r6 = 11
            if (r4 != 0) goto L_0x0019
            r4 = r19
            if (r4 != r6) goto L_0x001b
            r9 = r5
            goto L_0x001c
        L_0x0019:
            r4 = r19
        L_0x001b:
            r9 = r4
        L_0x001c:
            java.lang.String r4 = "EPHEMERIS"
            int r4 = r3.d0(r4)
            r7 = 131088(0x20010, float:1.83693E-40)
            r7 = r7 | r4
            if (r9 == r6) goto L_0x002d
            if (r9 != r5) goto L_0x002b
            goto L_0x002d
        L_0x002b:
            r5 = 0
            goto L_0x002e
        L_0x002d:
            r5 = -1
        L_0x002e:
            I0.l r6 = new I0.l
            r6.<init>(r0)
            double r10 = (double) r5
            r12 = 4660134898793709568(0x40ac200000000000, double:3600.0)
            double r10 = r10 / r12
            double r10 = r10 + r15
            r5 = 360(0x168, float:5.04E-43)
            double r11 = C0.m.I0(r10, r5)
            java.lang.String r5 = "SIDEREAL"
            boolean r5 = r3.Q(r5)
            if (r5 == 0) goto L_0x004f
            r5 = 196624(0x30010, float:2.75529E-40)
            r4 = r4 | r5
            r10 = r4
            goto L_0x0050
        L_0x004f:
            r10 = r7
        L_0x0050:
            I0.r r3 = r3.q0(r6)
            I0.v r4 = new I0.v
            r7 = r4
            r8 = r3
            r7.<init>(r8, r9, r10, r11)
            r5 = r20
            double r0 = r3.j(r4, r0, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: C.j.u(double, double, int, boolean):double");
    }

    public double v(int i2, double d2, double d3) {
        m mVar = (m) this.f101d;
        int d02 = mVar.d0("EPHEMERIS");
        int i3 = 1179664 | d02;
        if (mVar.Q("SIDEREAL")) {
            i3 = 1245200 | d02;
        }
        l lVar = new l();
        lVar.j(d3);
        r q02 = mVar.q0(lVar);
        return q02.j(new v(q02, i2, i3, d2), d3, false);
    }

    public void w() {
        View view = (View) this.f101d;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public void x() {
        View view;
        View view2 = (View) this.f101d;
        if (view2 != null) {
            if (view2.isInEditMode() || view2.onCheckIsTextEditor()) {
                view2.requestFocus();
                view = view2;
            } else {
                view = view2.getRootView().findFocus();
            }
            if (view == null) {
                view = view2.getRootView().findViewById(16908290);
            }
            if (view != null && view.hasWindowFocus()) {
                view.post(new C(0, view));
            }
        }
    }

    public /* synthetic */ j(int i2, boolean z2) {
        this.f100c = i2;
    }

    public j(ClipData clipData, int i2) {
        this.f100c = 19;
        this.f101d = D0.j.f(clipData, i2);
    }

    public j(Context context) {
        this.f100c = 25;
        this.f101d = context.getApplicationContext();
    }

    public j(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f100c = 12;
        this.f101d = Build.VERSION.SDK_INT >= 25 ? new O.g(uri, clipDescription, uri2) : new m((Object) uri, 4, (Object) clipDescription, (Object) uri2);
    }

    public j(ContentInfo contentInfo) {
        this.f100c = 20;
        contentInfo.getClass();
        this.f101d = D0.j.h(contentInfo);
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [androidx.core.view.E, C.j] */
    public j(View view) {
        j jVar;
        this.f100c = 23;
        if (Build.VERSION.SDK_INT >= 30) {
            ? jVar2 = new j((Object) view, 22);
            jVar2.f2881f = view;
            jVar = jVar2;
        } else {
            jVar = new j((Object) view, 22);
        }
        this.f101d = jVar;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, androidx.core.view.E, C.j] */
    public j(WindowInsetsController windowInsetsController) {
        this.f100c = 23;
        ? jVar = new j((Object) null, 22);
        jVar.g = windowInsetsController;
        this.f101d = jVar;
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, C0.s] */
    /* JADX WARNING: type inference failed for: r3v1, types: [android.text.Editable$Factory, V.a] */
    /* JADX WARNING: Can't wrap try/catch for region: R(6:7|8|9|10|11|12) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003c */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public j(android.widget.EditText r7) {
        /*
            r6 = this;
            r0 = 14
            r6.f100c = r0
            r0 = 0
            r6.<init>()
            java.lang.String r1 = "editText cannot be null"
            a.C0073a.g(r7, r1)
            C0.s r1 = new C0.s
            r1.<init>()
            r1.f189a = r7
            V.i r2 = new V.i
            r2.<init>(r7)
            r1.f190b = r2
            r7.addTextChangedListener(r2)
            V.a r2 = V.a.f1793b
            if (r2 != 0) goto L_0x0045
            java.lang.Object r2 = V.a.f1792a
            monitor-enter(r2)
            V.a r3 = V.a.f1793b     // Catch:{ all -> 0x003f }
            if (r3 != 0) goto L_0x0041
            V.a r3 = new V.a     // Catch:{ all -> 0x003f }
            r3.<init>()     // Catch:{ all -> 0x003f }
            java.lang.String r4 = "android.text.DynamicLayout$ChangeWatcher"
            java.lang.Class<V.a> r5 = V.a.class
            java.lang.ClassLoader r5 = r5.getClassLoader()     // Catch:{ all -> 0x003c }
            java.lang.Class r0 = java.lang.Class.forName(r4, r0, r5)     // Catch:{ all -> 0x003c }
            V.a.f1794c = r0     // Catch:{ all -> 0x003c }
        L_0x003c:
            V.a.f1793b = r3     // Catch:{ all -> 0x003f }
            goto L_0x0041
        L_0x003f:
            r7 = move-exception
            goto L_0x0043
        L_0x0041:
            monitor-exit(r2)     // Catch:{ all -> 0x003f }
            goto L_0x0045
        L_0x0043:
            monitor-exit(r2)     // Catch:{ all -> 0x003f }
            throw r7
        L_0x0045:
            V.a r0 = V.a.f1793b
            r7.setEditableFactory(r0)
            r6.f101d = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: C.j.<init>(android.widget.EditText):void");
    }

    public j(TextView textView) {
        this.f100c = 15;
        C0073a.g(textView, "textView cannot be null");
        this.f101d = new V.g(textView);
    }

    public /* synthetic */ j(Object obj, int i2) {
        this.f100c = i2;
        this.f101d = obj;
    }

    public j(C0077d[] dVarArr) {
        this.f100c = 16;
        g.e(dVarArr, "initializers");
        this.f101d = dVarArr;
    }
}
