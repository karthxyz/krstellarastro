package A0;

import C0.i;
import C0.m;
import C0.s;
import H0.C0003b;
import H0.C0019g0;
import H0.C0041n1;
import H0.C0065w;
import H0.H;
import H0.M1;
import H0.N1;
import H0.P1;
import I0.l;
import I0.r;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Build;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import android.widget.TextView;
import com.google.android.gms.drive.ExecutionOptions;
import com.guruvashishta.brahmaved.R;
import f1.g;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public final class o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f23a;

    /* renamed from: b  reason: collision with root package name */
    public Object f24b;

    /* renamed from: c  reason: collision with root package name */
    public Object f25c;

    /* renamed from: d  reason: collision with root package name */
    public Object f26d;

    /* renamed from: e  reason: collision with root package name */
    public Object f27e;

    /* renamed from: f  reason: collision with root package name */
    public Object f28f;

    public /* synthetic */ o() {
        this.f23a = 4;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: A0.o} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r2v0 */
    /* JADX WARNING: type inference failed for: r2v4 */
    /* JADX WARNING: type inference failed for: r2v6 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x009c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String j(java.lang.Class r6) {
        /*
            java.lang.String r0 = "org.apache.http.client"
            java.lang.ClassLoader r6 = r6.getClassLoader()
            java.lang.String r1 = "/version.properties"
            if (r6 == 0) goto L_0x000b
            goto L_0x0013
        L_0x000b:
            java.lang.Thread r6 = java.lang.Thread.currentThread()
            java.lang.ClassLoader r6 = r6.getContextClassLoader()
        L_0x0013:
            r2 = 0
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0042 }
            r3.<init>()     // Catch:{ IOException -> 0x0042 }
            r4 = 46
            r5 = 47
            java.lang.String r0 = r0.replace(r4, r5)     // Catch:{ IOException -> 0x0042 }
            r3.append(r0)     // Catch:{ IOException -> 0x0042 }
            r3.append(r1)     // Catch:{ IOException -> 0x0042 }
            java.lang.String r0 = r3.toString()     // Catch:{ IOException -> 0x0042 }
            java.io.InputStream r0 = r6.getResourceAsStream(r0)     // Catch:{ IOException -> 0x0042 }
            if (r0 == 0) goto L_0x0042
            java.util.Properties r1 = new java.util.Properties     // Catch:{ all -> 0x003d }
            r1.<init>()     // Catch:{ all -> 0x003d }
            r1.load(r0)     // Catch:{ all -> 0x003d }
            r0.close()     // Catch:{ IOException -> 0x0043 }
            goto L_0x0043
        L_0x003d:
            r1 = move-exception
            r0.close()     // Catch:{ IOException -> 0x0042 }
            throw r1     // Catch:{ IOException -> 0x0042 }
        L_0x0042:
            r1 = r2
        L_0x0043:
            if (r1 == 0) goto L_0x0095
            java.lang.String r0 = "info.module"
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            r3 = 1
            if (r0 == 0) goto L_0x0057
            int r4 = r0.length()
            if (r4 >= r3) goto L_0x0057
            r0 = r2
        L_0x0057:
            java.lang.String r4 = "info.release"
            java.lang.Object r4 = r1.get(r4)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto L_0x0070
            int r5 = r4.length()
            if (r5 < r3) goto L_0x006f
            java.lang.String r5 = "${pom.version}"
            boolean r5 = r4.equals(r5)
            if (r5 == 0) goto L_0x0070
        L_0x006f:
            r4 = r2
        L_0x0070:
            java.lang.String r5 = "info.timestamp"
            java.lang.Object r1 = r1.get(r5)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L_0x0089
            int r5 = r1.length()
            if (r5 < r3) goto L_0x0088
            java.lang.String r3 = "${mvn.timestamp}"
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L_0x0089
        L_0x0088:
            r1 = r2
        L_0x0089:
            if (r6 == 0) goto L_0x008f
            java.lang.String r2 = r6.toString()
        L_0x008f:
            A0.o r6 = new A0.o
            r6.<init>((java.lang.String) r0, (java.lang.String) r4, (java.lang.String) r1, (java.lang.String) r2)
            r2 = r6
        L_0x0095:
            if (r2 == 0) goto L_0x009c
            java.lang.Object r6 = r2.f26d
            java.lang.String r6 = (java.lang.String) r6
            goto L_0x009e
        L_0x009c:
            java.lang.String r6 = "UNAVAILABLE"
        L_0x009e:
            java.lang.String r0 = "java.version"
            java.lang.String r0 = java.lang.System.getProperty(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Apache-HttpClient/"
            r1.<init>(r2)
            r1.append(r6)
            java.lang.String r6 = " (Java/"
            r1.append(r6)
            r1.append(r0)
            java.lang.String r6 = ")"
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: A0.o.j(java.lang.Class):java.lang.String");
    }

    public void a(View view) {
        ((TableLayout) view.findViewById(R.id.natalTable)).setVisibility(0);
        ((TableLayout) view.findViewById(R.id.otherNatalTable)).setVisibility(0);
        TextView textView = (TextView) view.findViewById(R.id.dashaSeq);
        ((P1) this.f27e).getClass();
        throw null;
    }

    public void b() {
        double d2;
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        int[] iArr = {0, 1, 4, 2, 5, 3, 6, 11};
        m mVar = (m) this.f28f;
        boolean Q2 = mVar.Q("NODES");
        int d02 = mVar.d0("ayanamsa");
        N1 n12 = (N1) this.f27e;
        if (d02 == 300 || mVar.d0("ayanamsa") == 304) {
            l lVar = n12.f542h;
            int i3 = lVar.f1314e;
            int i4 = lVar.f1313d;
            int i5 = lVar.f1312c;
            double d3 = lVar.f1315f;
            ((m) this.f28f).getClass();
            d2 = m.F(i3, i4, i5, d3);
            mVar.T0(false);
        } else if (mVar.d0("ayanamsa") == 301) {
            mVar.T0(false);
            l lVar2 = n12.f542h;
            d2 = ((m) this.f28f).C(lVar2.f1314e, lVar2.f1313d, lVar2.f1312c, lVar2.f1315f);
        } else if (mVar.d0("ayanamsa") == 302) {
            mVar.T0(false);
            l lVar3 = n12.f542h;
            d2 = ((m) this.f28f).B(lVar3.f1314e, lVar3.f1313d, lVar3.f1312c, lVar3.f1315f);
        } else if (mVar.d0("ayanamsa") == 303) {
            mVar.T0(false);
            l lVar4 = n12.f542h;
            d2 = ((m) this.f28f).D(lVar4.f1314e, lVar4.f1313d, lVar4.f1312c, lVar4.f1315f);
        } else {
            d2 = 0.0d;
        }
        int i6 = 0;
        while (i6 < 8) {
            int i7 = iArr[i6];
            if (i7 == 11 && !Q2) {
                i7 = 10;
            }
            double[] l2 = l(i7, n12.f542h);
            boolean[] zArr = n12.g;
            if (l2[3] < 0.0d) {
                z4 = true;
            } else {
                z4 = false;
            }
            zArr[i6] = z4;
            if (iArr[i6] != 11 || Q2) {
                i2 = 1;
            } else {
                i2 = 1;
                zArr[i6] = true;
            }
            n12.f538c[i6] = m.I0(l2[0] - d2, 360);
            n12.f539d[i6] = l2[i2];
            n12.f540e[i6] = l2[3];
            i6 += i2;
        }
        double[] dArr = n12.f538c;
        C0003b bVar = (C0003b) this.f25c;
        Objects.requireNonNull(bVar);
        dArr[8] = m.I0(n12.f538c[7] + 180.0d, 360);
        double[] dArr2 = n12.f539d;
        dArr2[8] = dArr2[7];
        double[] dArr3 = n12.f540e;
        dArr3[8] = dArr3[7];
        boolean[] zArr2 = n12.g;
        zArr2[8] = zArr2[7];
        double f2 = f(0, n12.f542h);
        n12.f537b = f2;
        n12.f538c[9] = f2;
        f(2, n12.f542h);
        for (int i8 = 1; i8 < 7; i8++) {
            boolean z5 = n12.g[i8];
            boolean[] zArr3 = n12.f541f;
            if (z5) {
                double[] dArr4 = n12.f538c;
                if (Math.abs(dArr4[0] - dArr4[i8]) <= ((double) bVar.f718b[i8])) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zArr3[i8] = z3;
            } else {
                double[] dArr5 = n12.f538c;
                if (Math.abs(dArr5[0] - dArr5[i8]) <= ((double) bVar.f717a[i8])) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zArr3[i8] = z2;
            }
        }
    }

    public void c(View view) {
        int i2;
        Context context = (Context) this.f24b;
        C0019g0 g0Var = new C0019g0(context);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.chart);
        linearLayout.removeAllViews();
        m mVar = (m) this.f26d;
        int d02 = mVar.d0("CHART_STYLE");
        C0003b bVar = (C0003b) this.f25c;
        if (d02 == 1 || d02 == 2) {
            i2 = (int) (((float) bVar.f732r) * 1.75f);
        } else {
            i2 = 0;
        }
        l lVar = (l) this.f28f;
        double d2 = lVar.f1315f;
        int i3 = (int) d2;
        double d3 = (d2 - ((double) i3)) * 60.0d;
        int i4 = (int) d3;
        int i5 = lVar.f1314e;
        int i6 = lVar.f1313d;
        int i7 = lVar.f1312c;
        P1 p12 = (P1) this.f27e;
        LinearLayout linearLayout2 = linearLayout;
        m mVar2 = mVar;
        C0019g0 g0Var2 = g0Var;
        o oVar = new o((Context) this.f24b, i5, i6, i7, i3, i4, (int) ((d3 - ((double) i4)) * 60.0d), p12.f561a, p12.f562b, p12.f563c, p12.f564d);
        oVar.b();
        oVar.k();
        Context context2 = context;
        s sVar = new s(context2);
        boolean z2 = p12.f565e;
        Objects.requireNonNull(bVar);
        if (!z2) {
            N1 n12 = (N1) oVar.f27e;
            String[] g = g0Var2.g(0, n12.g, n12.f541f, n12.f536a, n12.f538c);
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            Canvas canvas = new Canvas(Bitmap.createBitmap(10, 10, config));
            C0065w wVar = new C0065w(context2);
            int i8 = p12.f566f;
            int[][] iArr = bVar.f739y;
            wVar.q(g, (int) (((N1) oVar.f27e).f538c[9] / 30.0d), iArr[i8], 0, context2.getResources().getStringArray(R.array.divisions)[0]);
            wVar.draw(canvas);
            LinearLayout linearLayout3 = linearLayout2;
            linearLayout3.addView(wVar, mVar2.k0(), mVar2.k0() + i2);
            double[] dArr = ((N1) oVar.f27e).f538c;
            Objects.requireNonNull((C0003b) this.f25c);
            Context context3 = (Context) this.f24b;
            C0041n1 n1Var = new C0041n1(context3);
            View inflate = ((LayoutInflater) context3.getSystemService("layout_inflater")).inflate(R.layout.chart_table_holder, (ViewGroup) null);
            int[][] iArr2 = iArr;
            int[] iArr3 = new int[2];
            iArr3[1] = 1;
            iArr3[0] = dArr.length + 1;
            Class<String> cls = String.class;
            n1Var.f1000o = (String[][]) Array.newInstance(cls, iArr3);
            int i9 = 0;
            while (true) {
                String[][] strArr = n1Var.f1000o;
                if (i9 >= strArr.length) {
                    break;
                }
                strArr[i9][0] = context3.getResources().getStringArray(R.array.planetTable)[i9];
                i9++;
            }
            n1Var.f988a = new int[]{(int) context3.getResources().getDimension(R.dimen.dp80)};
            m mVar3 = (m) this.f26d;
            int[] iArr4 = new int[2];
            iArr4[1] = 8;
            iArr4[0] = dArr.length + 1;
            String[][] strArr2 = (String[][]) Array.newInstance(cls, iArr4);
            n1Var.f1001p = strArr2;
            strArr2[0][1] = context3.getResources().getString(R.string.star);
            n1Var.f1001p[0][2] = context3.getResources().getString(R.string.onlypada);
            n1Var.f1001p[0][3] = context3.getResources().getString(R.string.pushkaraBhaga);
            n1Var.f1001p[0][4] = context3.getResources().getString(R.string.mrityuBhaga);
            n1Var.f1001p[0][5] = context3.getResources().getString(R.string.sl);
            n1Var.f1001p[0][6] = context3.getResources().getString(R.string.subl);
            n1Var.f1001p[0][7] = context3.getResources().getString(R.string.ssl);
            n1Var.f1001p[0][0] = context3.getResources().getString(R.string.Longitude);
            s sVar2 = new s(context3);
            double z3 = sVar2.z(dArr[9], 0);
            String[] strArr3 = n1Var.f1001p[1];
            mVar3.getClass();
            strArr3[0] = m.w0(z3);
            o oVar2 = oVar;
            n1Var.f1001p[1][1] = context3.getResources().getStringArray(R.array.stars)[m.e0(z3)];
            n1Var.f1001p[1][2] = context3.getResources().getStringArray(R.array.padas)[m.g0(z3)];
            n1Var.f1001p[1][3] = m.u0(mVar3.U(z3));
            n1Var.f1001p[1][4] = m.u0(mVar3.T(z3));
            n1Var.f1001p[1][5] = context3.getResources().getStringArray(R.array.planets)[mVar3.n0(z3, 0)];
            P1 p13 = p12;
            n1Var.f1001p[1][6] = context3.getResources().getStringArray(R.array.planets)[mVar3.n0(z3, 1)];
            n1Var.f1001p[1][7] = context3.getResources().getStringArray(R.array.planets)[mVar3.n0(z3, 2)];
            int i10 = 2;
            while (i10 < n1Var.f1001p.length) {
                if (i10 - 2 == 9) {
                    i10++;
                }
                double z4 = sVar2.z(dArr[i10 - 2], 0);
                n1Var.f1001p[i10][0] = m.w0(z4);
                n1Var.f1001p[i10][1] = context3.getResources().getStringArray(R.array.stars)[m.e0(z4)];
                n1Var.f1001p[i10][2] = context3.getResources().getStringArray(R.array.padas)[m.g0(z4)];
                n1Var.f1001p[i10][3] = m.u0(mVar3.U(z4));
                n1Var.f1001p[i10][4] = m.u0(mVar3.T(z4));
                n1Var.f1001p[i10][5] = context3.getResources().getStringArray(R.array.planets)[mVar3.n0(z4, 0)];
                n1Var.f1001p[i10][6] = context3.getResources().getStringArray(R.array.planets)[mVar3.n0(z4, 1)];
                n1Var.f1001p[i10][7] = context3.getResources().getStringArray(R.array.planets)[mVar3.n0(z4, 2)];
                i10++;
            }
            n1Var.g = new int[]{((int) context3.getResources().getDimension(R.dimen.dp120)) + ((int) context3.getResources().getDimension(R.dimen.dp10)), ((int) context3.getResources().getDimension(R.dimen.dp120)) + ((int) context3.getResources().getDimension(R.dimen.dp20)), (int) context3.getResources().getDimension(R.dimen.dp60), ((int) context3.getResources().getDimension(R.dimen.dp120)) + ((int) context3.getResources().getDimension(R.dimen.dp10)), ((int) context3.getResources().getDimension(R.dimen.dp120)) + ((int) context3.getResources().getDimension(R.dimen.dp10)), (int) context3.getResources().getDimension(R.dimen.dp80), (int) context3.getResources().getDimension(R.dimen.dp80), (int) context3.getResources().getDimension(R.dimen.dp80)};
            n1Var.f1011z = R.id.table;
            n1Var.f1010y = R.id.freeze;
            linearLayout3.addView(mVar3.r(inflate, n1Var));
            o oVar3 = oVar2;
            N1 n13 = (N1) oVar3.f27e;
            String[] g2 = g0Var2.g(5, n13.g, n13.f541f, n13.f536a, n13.f538c);
            Canvas canvas2 = new Canvas(Bitmap.createBitmap(10, 10, config));
            C0065w wVar2 = new C0065w(context2);
            wVar2.q(g2, (int) (sVar.z(((N1) oVar3.f27e).f538c[9], 5) / 30.0d), iArr2[p13.f566f], 0, context2.getResources().getStringArray(R.array.divisions)[5]);
            wVar2.draw(canvas2);
            linearLayout3.addView(wVar2, mVar2.k0(), mVar2.k0() + i2);
            return;
        }
        throw null;
    }

    public double[] d() {
        double d2;
        m mVar = (m) this.f28f;
        int d02 = mVar.d0("ayanamsa");
        N1 n12 = (N1) this.f27e;
        if (d02 == 300 || mVar.d0("ayanamsa") == 304) {
            l lVar = n12.f542h;
            int i2 = lVar.f1314e;
            int i3 = lVar.f1313d;
            int i4 = lVar.f1312c;
            double d3 = lVar.f1315f;
            ((m) this.f28f).getClass();
            d2 = m.F(i2, i3, i4, d3);
            mVar.T0(false);
        } else if (mVar.d0("ayanamsa") == 301) {
            mVar.T0(false);
            l lVar2 = n12.f542h;
            d2 = ((m) this.f28f).C(lVar2.f1314e, lVar2.f1313d, lVar2.f1312c, lVar2.f1315f);
        } else if (mVar.d0("ayanamsa") == 302) {
            mVar.T0(false);
            l lVar3 = n12.f542h;
            d2 = ((m) this.f28f).B(lVar3.f1314e, lVar3.f1313d, lVar3.f1312c, lVar3.f1315f);
        } else if (mVar.d0("ayanamsa") == 303) {
            mVar.T0(false);
            l lVar4 = n12.f542h;
            d2 = ((m) this.f28f).D(lVar4.f1314e, lVar4.f1313d, lVar4.f1312c, lVar4.f1315f);
        } else {
            d2 = 0.0d;
        }
        int d03 = mVar.d0("EPHEMERIS");
        int i5 = 131072 | d03;
        if (mVar.Q("SIDEREAL")) {
            i5 = d03 | 196608;
        }
        double[] dArr = new double[13];
        double d4 = n12.f542h.f1310a;
        M1 m12 = (M1) this.f26d;
        M1 m13 = m12;
        n12.f543i.t((m12.f519h / 24.0d) + d4, i5, m12.g, m12.f518f, 80, dArr, new double[10]);
        for (int i6 = 1; i6 <= 12; i6++) {
            double I02 = m.I0(dArr[i6] - d2, 360);
            dArr[i6] = I02;
            if (m13.f516d == 87) {
                dArr[i6] = m.I0(I02 + 15.0d, 360);
            }
        }
        return Arrays.copyOfRange(dArr, 1, 13);
    }

    public double[] e() {
        double d2;
        m mVar = (m) this.f28f;
        int d02 = mVar.d0("ayanamsa");
        N1 n12 = (N1) this.f27e;
        if (d02 == 300 || mVar.d0("ayanamsa") == 304) {
            l lVar = n12.f542h;
            int i2 = lVar.f1314e;
            int i3 = lVar.f1313d;
            int i4 = lVar.f1312c;
            double d3 = lVar.f1315f;
            ((m) this.f28f).getClass();
            d2 = m.F(i2, i3, i4, d3);
            mVar.T0(false);
        } else if (mVar.d0("ayanamsa") == 301) {
            mVar.T0(false);
            l lVar2 = n12.f542h;
            d2 = ((m) this.f28f).C(lVar2.f1314e, lVar2.f1313d, lVar2.f1312c, lVar2.f1315f);
        } else if (mVar.d0("ayanamsa") == 302) {
            mVar.T0(false);
            l lVar3 = n12.f542h;
            d2 = ((m) this.f28f).B(lVar3.f1314e, lVar3.f1313d, lVar3.f1312c, lVar3.f1315f);
        } else if (mVar.d0("ayanamsa") == 303) {
            mVar.T0(false);
            l lVar4 = n12.f542h;
            d2 = ((m) this.f28f).D(lVar4.f1314e, lVar4.f1313d, lVar4.f1312c, lVar4.f1315f);
        } else {
            d2 = 0.0d;
        }
        double[] dArr = new double[12];
        int d03 = mVar.d0("EPHEMERIS");
        if (mVar.Q("SIDEREAL")) {
            d03 |= ExecutionOptions.MAX_TRACKING_TAG_STRING_LENGTH;
        }
        double[] dArr2 = new double[13];
        double d4 = n12.f542h.f1310a;
        M1 m12 = (M1) this.f26d;
        double[] dArr3 = dArr;
        M1 m13 = m12;
        n12.f543i.t((m12.f519h / 24.0d) + d4, d03, m12.g, m12.f518f, m12.f516d, dArr2, new double[10]);
        for (int i5 = 1; i5 <= 12; i5++) {
            dArr2[i5] = m.I0(dArr2[i5] - d2, 360);
        }
        int i6 = m13.f516d;
        if (i6 == 69) {
            double[] dArr4 = dArr3;
            int i7 = 0;
            if (m13.f517e) {
                while (i7 < 12) {
                    int i8 = i7 + 1;
                    dArr4[i7] = m.H0(dArr2[i8] + 30.0d, 360.0d);
                    i7 = i8;
                }
                return dArr4;
            }
            while (i7 < 12) {
                int i9 = i7 + 1;
                dArr4[i7] = m.H0(dArr2[i9] + 15.0d, 360.0d);
                i7 = i9;
            }
            return dArr4;
        } else if (i6 == 87) {
            double[] dArr5 = dArr3;
            int i10 = 0;
            while (i10 < 12) {
                int i11 = i10 + 1;
                dArr5[i10] = m.H0(dArr2[i11] + 30.0d, 360.0d);
                i10 = i11;
            }
            return dArr5;
        } else if (i6 == 79) {
            double[] dArr6 = dArr3;
            double I02 = m.I0(dArr2[1] - dArr2[10], 360) / 6.0d;
            dArr6[9] = m.I0(dArr2[10] + I02, 360);
            dArr6[10] = m.I0(dArr2[11] + I02, 360);
            dArr6[11] = m.I0(dArr2[12] + I02, 360);
            dArr6[3] = m.I0(dArr6[9] + 180.0d, 360);
            dArr6[4] = m.I0(dArr6[10] + 180.0d, 360);
            dArr6[5] = m.I0(dArr6[11] + 180.0d, 360);
            double I03 = m.I0(dArr2[4] - dArr2[1], 360) / 6.0d;
            dArr6[0] = m.I0(dArr2[1] + I03, 360);
            dArr6[1] = m.I0(dArr2[2] + I03, 360);
            dArr6[2] = m.I0(dArr2[3] + I03, 360);
            dArr6[6] = m.I0(dArr6[0] + 180.0d, 360);
            dArr6[7] = m.I0(dArr6[1] + 180.0d, 360);
            dArr6[8] = m.I0(dArr6[2] + 180.0d, 360);
            return dArr6;
        } else if (i6 != 80) {
            return dArr3;
        } else {
            double[] dArr7 = dArr3;
            System.arraycopy(dArr2, 2, dArr7, 0, 11);
            dArr7[11] = dArr2[1];
            return dArr7;
        }
    }

    public double f(int i2, l lVar) {
        double d2;
        m mVar = (m) this.f28f;
        int d02 = mVar.d0("ayanamsa");
        N1 n12 = (N1) this.f27e;
        if (d02 == 300 || mVar.d0("ayanamsa") == 304) {
            l lVar2 = n12.f542h;
            int i3 = lVar2.f1314e;
            int i4 = lVar2.f1313d;
            int i5 = lVar2.f1312c;
            double d3 = lVar2.f1315f;
            ((m) this.f28f).getClass();
            d2 = m.F(i3, i4, i5, d3);
            mVar.T0(false);
        } else if (mVar.d0("ayanamsa") == 301) {
            mVar.T0(false);
            l lVar3 = n12.f542h;
            d2 = ((m) this.f28f).C(lVar3.f1314e, lVar3.f1313d, lVar3.f1312c, lVar3.f1315f);
        } else if (mVar.d0("ayanamsa") == 302) {
            mVar.T0(false);
            l lVar4 = n12.f542h;
            d2 = ((m) this.f28f).B(lVar4.f1314e, lVar4.f1313d, lVar4.f1312c, lVar4.f1315f);
        } else if (mVar.d0("ayanamsa") == 303) {
            mVar.T0(false);
            l lVar5 = n12.f542h;
            d2 = ((m) this.f28f).D(lVar5.f1314e, lVar5.f1313d, lVar5.f1312c, lVar5.f1315f);
        } else {
            d2 = 0.0d;
        }
        int d03 = mVar.d0("EPHEMERIS");
        if (mVar.Q("SIDEREAL")) {
            d03 |= ExecutionOptions.MAX_TRACKING_TAG_STRING_LENGTH;
        }
        double[] dArr = new double[10];
        double d4 = lVar.f1310a;
        M1 m12 = (M1) this.f26d;
        r rVar = n12.f543i;
        double d5 = m12.g;
        double d6 = m12.f518f;
        int i6 = m12.f516d;
        rVar.t((m12.f519h / 24.0d) + d4, d03, d5, d6, i6, new double[13], dArr);
        return m.I0(dArr[i2] - d2, 360);
    }

    /* JADX WARNING: Removed duplicated region for block: B:247:0x0fcc  */
    /* JADX WARNING: Removed duplicated region for block: B:249:0x0fd4  */
    /* JADX WARNING: Removed duplicated region for block: B:251:0x0fdc  */
    /* JADX WARNING: Removed duplicated region for block: B:259:0x0fff  */
    /* JADX WARNING: Removed duplicated region for block: B:262:0x1078  */
    /* JADX WARNING: Removed duplicated region for block: B:266:0x109e  */
    /* JADX WARNING: Removed duplicated region for block: B:271:0x10b3  */
    /* JADX WARNING: Removed duplicated region for block: B:272:0x10b9  */
    /* JADX WARNING: Removed duplicated region for block: B:276:0x10cd  */
    /* JADX WARNING: Removed duplicated region for block: B:282:0x1104 A[LOOP:9: B:281:0x1102->B:282:0x1104, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:285:0x1134  */
    /* JADX WARNING: Removed duplicated region for block: B:289:0x115a  */
    /* JADX WARNING: Removed duplicated region for block: B:294:0x116f  */
    /* JADX WARNING: Removed duplicated region for block: B:295:0x1175  */
    /* JADX WARNING: Removed duplicated region for block: B:299:0x1189  */
    /* JADX WARNING: Removed duplicated region for block: B:305:0x11bf A[LOOP:11: B:304:0x11bd->B:305:0x11bf, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:308:0x11ed  */
    /* JADX WARNING: Removed duplicated region for block: B:312:0x1213  */
    /* JADX WARNING: Removed duplicated region for block: B:317:0x1228  */
    /* JADX WARNING: Removed duplicated region for block: B:318:0x122e  */
    /* JADX WARNING: Removed duplicated region for block: B:322:0x1242  */
    /* JADX WARNING: Removed duplicated region for block: B:330:0x127c A[LOOP:13: B:329:0x127a->B:330:0x127c, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.View g() {
        /*
            r137 = this;
            r0 = r137
            r13 = 8
            java.lang.Object r1 = r0.f24b
            android.content.Context r1 = (android.content.Context) r1
            java.lang.String r4 = "layout_inflater"
            java.lang.Object r4 = r1.getSystemService(r4)
            android.view.LayoutInflater r4 = (android.view.LayoutInflater) r4
            r2 = 2131492992(0x7f0c0080, float:1.8609452E38)
            r6 = 0
            android.view.View r2 = r4.inflate(r2, r6)
            java.lang.Object r4 = r0.f27e
            H0.P1 r4 = (H0.P1) r4
            boolean r4 = r4.f565e
            if (r4 != 0) goto L_0x12ac
            r4 = 2131297255(0x7f0903e7, float:1.821245E38)
            android.view.View r4 = r2.findViewById(r4)
            android.widget.TableLayout r4 = (android.widget.TableLayout) r4
            r6 = 2131297317(0x7f090425, float:1.8212576E38)
            android.view.View r6 = r2.findViewById(r6)
            android.widget.TableLayout r6 = (android.widget.TableLayout) r6
            r4.setVisibility(r13)
            r6.setVisibility(r13)
            r4 = 2131296296(0x7f090028, float:1.8210505E38)
            android.view.View r4 = r2.findViewById(r4)
            android.widget.TextView r4 = (android.widget.TextView) r4
            r6 = 2131296273(0x7f090011, float:1.8210458E38)
            android.view.View r6 = r2.findViewById(r6)
            android.widget.TextView r6 = (android.widget.TextView) r6
            r7 = 2131296310(0x7f090036, float:1.8210533E38)
            android.view.View r7 = r2.findViewById(r7)
            android.widget.TextView r7 = (android.widget.TextView) r7
            r12 = 2131296312(0x7f090038, float:1.8210537E38)
            android.view.View r12 = r2.findViewById(r12)
            android.widget.TextView r12 = (android.widget.TextView) r12
            r8 = 2131296311(0x7f090037, float:1.8210535E38)
            android.view.View r8 = r2.findViewById(r8)
            android.widget.TextView r8 = (android.widget.TextView) r8
            r11 = 2131296300(0x7f09002c, float:1.8210513E38)
            android.view.View r11 = r2.findViewById(r11)
            android.widget.TextView r11 = (android.widget.TextView) r11
            r10 = 2131296301(0x7f09002d, float:1.8210515E38)
            android.view.View r10 = r2.findViewById(r10)
            android.widget.TextView r10 = (android.widget.TextView) r10
            r3 = 2131296307(0x7f090033, float:1.8210527E38)
            android.view.View r3 = r2.findViewById(r3)
            android.widget.TextView r3 = (android.widget.TextView) r3
            r9 = 2131296284(0x7f09001c, float:1.821048E38)
            android.view.View r9 = r2.findViewById(r9)
            android.widget.TextView r9 = (android.widget.TextView) r9
            r15 = 2131296285(0x7f09001d, float:1.8210482E38)
            android.view.View r15 = r2.findViewById(r15)
            android.widget.TextView r15 = (android.widget.TextView) r15
            r13 = 2131296264(0x7f090008, float:1.821044E38)
            android.view.View r13 = r2.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r14 = 2131296282(0x7f09001a, float:1.8210476E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r5 = 2131297233(0x7f0903d1, float:1.8212405E38)
            android.view.View r5 = r2.findViewById(r5)
            android.widget.TextView r5 = (android.widget.TextView) r5
            r28 = r5
            r5 = 2131297234(0x7f0903d2, float:1.8212407E38)
            android.view.View r5 = r2.findViewById(r5)
            android.widget.TextView r5 = (android.widget.TextView) r5
            r29 = r5
            r5 = 2131297235(0x7f0903d3, float:1.821241E38)
            android.view.View r5 = r2.findViewById(r5)
            android.widget.TextView r5 = (android.widget.TextView) r5
            r30 = r5
            r5 = 2131297231(0x7f0903cf, float:1.8212401E38)
            android.view.View r5 = r2.findViewById(r5)
            android.widget.TextView r5 = (android.widget.TextView) r5
            r31 = r5
            r5 = 2131297236(0x7f0903d4, float:1.8212411E38)
            android.view.View r5 = r2.findViewById(r5)
            android.widget.TextView r5 = (android.widget.TextView) r5
            r32 = r5
            r5 = 2131297230(0x7f0903ce, float:1.82124E38)
            android.view.View r5 = r2.findViewById(r5)
            android.widget.TextView r5 = (android.widget.TextView) r5
            r33 = r5
            r5 = 2131297244(0x7f0903dc, float:1.8212427E38)
            android.view.View r5 = r2.findViewById(r5)
            android.widget.TextView r5 = (android.widget.TextView) r5
            r34 = r5
            r5 = 2131297242(0x7f0903da, float:1.8212423E38)
            android.view.View r5 = r2.findViewById(r5)
            android.widget.TextView r5 = (android.widget.TextView) r5
            r35 = r5
            r5 = 2131297241(0x7f0903d9, float:1.8212421E38)
            android.view.View r5 = r2.findViewById(r5)
            android.widget.TextView r5 = (android.widget.TextView) r5
            r36 = r5
            r5 = 2131297361(0x7f090451, float:1.8212665E38)
            android.view.View r5 = r2.findViewById(r5)
            android.widget.TextView r5 = (android.widget.TextView) r5
            r37 = r5
            r5 = 2131297362(0x7f090452, float:1.8212667E38)
            android.view.View r5 = r2.findViewById(r5)
            android.widget.TextView r5 = (android.widget.TextView) r5
            r38 = r5
            r5 = 2131296401(0x7f090091, float:1.8210718E38)
            android.view.View r5 = r2.findViewById(r5)
            android.widget.TextView r5 = (android.widget.TextView) r5
            r39 = r5
            r5 = 2131297957(0x7f0906a5, float:1.8213874E38)
            android.view.View r5 = r2.findViewById(r5)
            android.widget.TextView r5 = (android.widget.TextView) r5
            r40 = r5
            r5 = 2131296890(0x7f09027a, float:1.821171E38)
            android.view.View r5 = r2.findViewById(r5)
            android.widget.TextView r5 = (android.widget.TextView) r5
            r41 = r5
            r5 = 2131297924(0x7f090684, float:1.8213807E38)
            android.view.View r5 = r2.findViewById(r5)
            android.widget.TextView r5 = (android.widget.TextView) r5
            r42 = r5
            r5 = 2131297035(0x7f09030b, float:1.8212004E38)
            android.view.View r5 = r2.findViewById(r5)
            android.widget.TextView r5 = (android.widget.TextView) r5
            r43 = r14
            r14 = 2131297177(0x7f090399, float:1.8212292E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r44 = r14
            r14 = 2131296993(0x7f0902e1, float:1.8211918E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r45 = r14
            r14 = 2131297229(0x7f0903cd, float:1.8212397E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r46 = r14
            r14 = 2131297240(0x7f0903d8, float:1.821242E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r47 = r14
            r14 = 2131296506(0x7f0900fa, float:1.821093E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r48 = r14
            r14 = 2131297733(0x7f0905c5, float:1.821342E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r49 = r14
            r14 = 2131297735(0x7f0905c7, float:1.8213423E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r50 = r14
            r14 = 2131297737(0x7f0905c9, float:1.8213427E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r51 = r14
            r14 = 2131297739(0x7f0905cb, float:1.8213431E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r52 = r14
            r14 = 2131297734(0x7f0905c6, float:1.8213421E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r53 = r14
            r14 = 2131297042(0x7f090312, float:1.8212018E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r54 = r14
            r14 = 2131297038(0x7f09030e, float:1.821201E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r55 = r14
            r14 = 2131297037(0x7f09030d, float:1.8212008E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r56 = r14
            r14 = 2131297036(0x7f09030c, float:1.8212006E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r57 = r14
            r14 = 2131297041(0x7f090311, float:1.8212016E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r58 = r14
            r14 = 2131297363(0x7f090453, float:1.8212669E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r59 = r14
            r14 = 2131296473(0x7f0900d9, float:1.8210864E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r60 = r14
            r14 = 2131296297(0x7f090029, float:1.8210507E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r61 = r14
            r14 = 2131296298(0x7f09002a, float:1.8210509E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r62 = r14
            r14 = 2131296977(0x7f0902d1, float:1.8211886E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r63 = r14
            r14 = 2131297237(0x7f0903d5, float:1.8212413E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r64 = r14
            r14 = 2131297750(0x7f0905d6, float:1.8213454E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r65 = r14
            r14 = 2131297248(0x7f0903e0, float:1.8212436E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r66 = r14
            r14 = 2131297182(0x7f09039e, float:1.8212302E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r67 = r14
            r14 = 2131297269(0x7f0903f5, float:1.8212478E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r68 = r14
            r14 = 2131297740(0x7f0905cc, float:1.8213433E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r69 = r14
            r14 = 2131297736(0x7f0905c8, float:1.8213425E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r70 = r14
            r14 = 2131297466(0x7f0904ba, float:1.8212878E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r71 = r14
            r14 = 2131296976(0x7f0902d0, float:1.8211884E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r72 = r14
            r14 = 2131297970(0x7f0906b2, float:1.82139E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r73 = r14
            r14 = 2131297645(0x7f09056d, float:1.821324E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r74 = r14
            r14 = 2131297193(0x7f0903a9, float:1.8212324E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r75 = r14
            r14 = 2131297141(0x7f090375, float:1.8212219E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r76 = r14
            r14 = 2131297171(0x7f090393, float:1.821228E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r77 = r14
            r14 = 2131297026(0x7f090302, float:1.8211985E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r78 = r14
            r14 = 2131297945(0x7f090699, float:1.821385E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r79 = r14
            r14 = 2131297522(0x7f0904f2, float:1.8212991E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r80 = r14
            r14 = 2131297465(0x7f0904b9, float:1.8212876E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r81 = r14
            r14 = 2131296771(0x7f090203, float:1.8211468E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r82 = r14
            r14 = 2131297868(0x7f09064c, float:1.8213693E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r83 = r14
            r14 = 2131297475(0x7f0904c3, float:1.8212896E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r84 = r14
            r14 = 2131297576(0x7f090528, float:1.82131E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r85 = r14
            r14 = 2131297025(0x7f090301, float:1.8211983E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r86 = r14
            r14 = 2131296402(0x7f090092, float:1.821072E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r87 = r14
            r14 = 2131297040(0x7f090310, float:1.8212014E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r88 = r14
            r14 = 2131297135(0x7f09036f, float:1.8212206E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r89 = r14
            r14 = 2131297134(0x7f09036e, float:1.8212204E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r90 = r14
            r14 = 2131297738(0x7f0905ca, float:1.821343E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r91 = r14
            r14 = 2131297133(0x7f09036d, float:1.8212202E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r92 = r14
            r14 = 2131297201(0x7f0903b1, float:1.821234E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r93 = r14
            r14 = 2131296323(0x7f090043, float:1.821056E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r94 = r14
            r14 = 2131297741(0x7f0905cd, float:1.8213435E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r95 = r14
            r14 = 2131297744(0x7f0905d0, float:1.8213442E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r96 = r14
            r14 = 2131297747(0x7f0905d3, float:1.8213448E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r97 = r14
            r14 = 2131297168(0x7f090390, float:1.8212273E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r98 = r14
            r14 = 2131296772(0x7f090204, float:1.821147E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r99 = r14
            r14 = 2131297869(0x7f09064d, float:1.8213695E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r100 = r14
            r14 = 2131297264(0x7f0903f0, float:1.8212468E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r101 = r14
            r14 = 2131297760(0x7f0905e0, float:1.8213474E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r102 = r14
            r14 = 2131297762(0x7f0905e2, float:1.8213478E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r103 = r14
            r14 = 2131297203(0x7f0903b3, float:1.8212344E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r104 = r14
            r14 = 2131297294(0x7f09040e, float:1.8212529E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r105 = r14
            r14 = 2131297761(0x7f0905e1, float:1.8213476E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r106 = r14
            r14 = 2131297763(0x7f0905e3, float:1.821348E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r107 = r14
            r14 = 2131297742(0x7f0905ce, float:1.8213438E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r108 = r14
            r14 = 2131297743(0x7f0905cf, float:1.821344E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r109 = r14
            r14 = 2131297745(0x7f0905d1, float:1.8213444E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r110 = r14
            r14 = 2131297746(0x7f0905d2, float:1.8213446E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r111 = r14
            r14 = 2131297748(0x7f0905d4, float:1.821345E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r112 = r14
            r14 = 2131297749(0x7f0905d5, float:1.8213452E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r113 = r14
            r14 = 2131296302(0x7f09002e, float:1.8210517E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r114 = r14
            r14 = 2131296303(0x7f09002f, float:1.8210519E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r115 = r14
            r14 = 2131296304(0x7f090030, float:1.821052E38)
            android.view.View r14 = r2.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r127 = r2
            H0.H r2 = new H0.H
            r128 = r14
            java.lang.Object r14 = r0.f27e
            H0.P1 r14 = (H0.P1) r14
            r130 = r9
            r129 = r10
            double r9 = r14.f561a
            r132 = r11
            r131 = r12
            double r11 = r14.f562b
            r133 = r7
            r134 = r8
            double r7 = r14.f563c
            r135 = r13
            double r13 = r14.f564d
            r136 = r5
            java.lang.Object r5 = r0.f24b
            r117 = r5
            android.content.Context r117 = (android.content.Context) r117
            java.lang.Object r5 = r0.f28f
            r118 = r5
            I0.l r118 = (I0.l) r118
            r116 = r2
            r119 = r9
            r121 = r11
            r123 = r7
            r125 = r13
            r116.<init>(r117, r118, r119, r121, r123, r125)
            int r5 = r2.k()
            android.content.res.Resources r7 = r1.getResources()
            r8 = 2130903171(0x7f030083, float:1.7413152E38)
            java.lang.String[] r7 = r7.getStringArray(r8)
            r7 = r7[r5]
            r4.setText(r7)
            r7 = 2131099657(0x7f060009, float:1.7811673E38)
            r9 = 2131099664(0x7f060010, float:1.7811688E38)
            r10 = -65536(0xffffffffffff0000, float:NaN)
            r11 = 1
            if (r5 == r11) goto L_0x050c
            r11 = 2
            if (r5 == r11) goto L_0x050c
            r11 = 8
            if (r5 != r11) goto L_0x04d7
            goto L_0x050c
        L_0x04d7:
            r11 = 5
            if (r5 == r11) goto L_0x0503
            r11 = 10
            if (r5 == r11) goto L_0x0503
            r11 = 15
            if (r5 == r11) goto L_0x0503
            r11 = 17
            if (r5 == r11) goto L_0x0503
            r11 = 18
            if (r5 == r11) goto L_0x0503
            r11 = 19
            if (r5 == r11) goto L_0x0503
            r11 = 23
            if (r5 == r11) goto L_0x0503
            r11 = 24
            if (r5 != r11) goto L_0x04f7
            goto L_0x0503
        L_0x04f7:
            android.content.res.Resources r11 = r1.getResources()
            int r11 = r11.getColor(r7)
        L_0x04ff:
            r4.setBackgroundColor(r11)
            goto L_0x050f
        L_0x0503:
            android.content.res.Resources r11 = r1.getResources()
            int r11 = r11.getColor(r9)
            goto L_0x04ff
        L_0x050c:
            r4.setBackgroundColor(r10)
        L_0x050f:
            double r11 = r2.u0()
            java.lang.Object r4 = r0.f26d
            C0.m r4 = (C0.m) r4
            java.lang.String r11 = r4.k(r11)
            r6.setText(r11)
            int r6 = r2.e0()
            android.content.res.Resources r11 = r1.getResources()
            r12 = 2130903061(0x7f030015, float:1.741293E38)
            java.lang.String[] r11 = r11.getStringArray(r12)
            r11 = r11[r6]
            r13 = r133
            java.lang.String[] r11 = A.a.D(r13, r11, r1, r12)
            int r12 = r2.f0()
            r11 = r11[r12]
            r12 = r131
            r12.setText(r11)
            r11 = 16
            if (r6 == r11) goto L_0x0571
            r11 = 26
            if (r6 != r11) goto L_0x0549
            goto L_0x0571
        L_0x0549:
            if (r6 == 0) goto L_0x0568
            r11 = 5
            if (r6 == r11) goto L_0x0568
            r11 = 8
            if (r6 == r11) goto L_0x0568
            r11 = 9
            if (r6 == r11) goto L_0x0568
            r11 = 12
            if (r6 == r11) goto L_0x0568
            r11 = 14
            if (r6 == r11) goto L_0x0568
            r11 = 18
            if (r6 != r11) goto L_0x0563
            goto L_0x0568
        L_0x0563:
            r6 = 0
        L_0x0564:
            r13.setBackgroundColor(r6)
            goto L_0x0574
        L_0x0568:
            android.content.res.Resources r6 = r1.getResources()
            int r6 = r6.getColor(r9)
            goto L_0x0564
        L_0x0571:
            r13.setBackgroundColor(r10)
        L_0x0574:
            double r11 = r2.y0()
            java.lang.String r6 = r4.k(r11)
            r11 = r134
            r11.setText(r6)
            int r6 = r2.T()
            java.lang.Object r11 = r0.f27e
            H0.P1 r11 = (H0.P1) r11
            r11.f566f = r6
            android.content.res.Resources r11 = r1.getResources()
            r12 = 2130903179(0x7f03008b, float:1.7413169E38)
            java.lang.String[] r11 = r11.getStringArray(r12)
            int r13 = r2.T()
            r11 = r11[r13]
            r13 = r132
            r13.setText(r11)
            r11 = 15
            int r14 = r6 % 15
            r11 = 11
            r12 = 13
            r7 = 7
            r8 = 3
            if (r14 == r8) goto L_0x05c0
            r8 = 5
            if (r14 == r8) goto L_0x05c0
            if (r14 == r7) goto L_0x05c0
            r8 = 8
            if (r14 == r8) goto L_0x05c0
            if (r14 == r11) goto L_0x05c0
            if (r14 != r12) goto L_0x05bb
            goto L_0x05c0
        L_0x05bb:
            r8 = 0
            r13.setBackgroundColor(r8)
            goto L_0x05c3
        L_0x05c0:
            r13.setBackgroundColor(r10)
        L_0x05c3:
            double r13 = r2.w0()
            java.lang.String r8 = r4.k(r13)
            r13 = r129
            r13.setText(r8)
            int r8 = r2.c0()
            android.content.res.Resources r13 = r1.getResources()
            r14 = 2130903064(0x7f030018, float:1.7412935E38)
            java.lang.String[] r13 = r13.getStringArray(r14)
            r13 = r13[r8]
            r3.setText(r13)
            r13 = 6
            if (r8 != 0) goto L_0x05f3
            android.content.res.Resources r14 = r1.getResources()
            int r9 = r14.getColor(r9)
        L_0x05ef:
            r3.setBackgroundColor(r9)
            goto L_0x0607
        L_0x05f3:
            r9 = 2
            if (r8 == r9) goto L_0x05fb
            if (r8 != r13) goto L_0x05f9
            goto L_0x05fb
        L_0x05f9:
            r9 = 0
            goto L_0x05ef
        L_0x05fb:
            android.content.res.Resources r9 = r1.getResources()
            r14 = 2131099663(0x7f06000f, float:1.7811686E38)
            int r9 = r9.getColor(r14)
            goto L_0x05ef
        L_0x0607:
            int r3 = r2.p()
            android.content.res.Resources r9 = r1.getResources()
            r14 = 2130903104(0x7f030040, float:1.7413017E38)
            java.lang.String[] r9 = r9.getStringArray(r14)
            r9 = r9[r3]
            r14 = r130
            r14.setText(r9)
            if (r3 < r13) goto L_0x0624
            r14.setBackgroundColor(r10)
        L_0x0622:
            r9 = r8
            goto L_0x0629
        L_0x0624:
            r3 = 0
            r14.setBackgroundColor(r3)
            goto L_0x0622
        L_0x0629:
            double r7 = r2.s0()
            java.lang.String r7 = r4.k(r7)
            r15.setText(r7)
            android.content.res.Resources r7 = r1.getResources()
            r8 = 2130903164(0x7f03007c, float:1.7413138E38)
            java.lang.String[] r7 = r7.getStringArray(r8)
            int r14 = r2.j()
            r7 = r7[r14]
            r14 = r135
            r14.setText(r7)
            double r14 = r2.p0()
            java.lang.String r7 = r4.k(r14)
            r14 = r136
            r14.setText(r7)
            android.content.res.Resources r7 = r1.getResources()
            r14 = 2130903151(0x7f03006f, float:1.7413112E38)
            java.lang.String[] r7 = r7.getStringArray(r14)
            int r15 = r2.n()
            r7 = r7[r15]
            r15 = r43
            java.lang.String[] r7 = A.a.D(r15, r7, r1, r8)
            int r15 = r2.d()
            r7 = r7[r15]
            r15 = r44
            r15.setText(r7)
            double r22 = r2.m()
            java.lang.String r7 = C0.m.v0(r22)
            r15 = r45
            r15.setText(r7)
            int r7 = r2.C()
            android.content.res.Resources r15 = r1.getResources()
            r3 = 2130903127(0x7f030057, float:1.7413063E38)
            java.lang.String[] r3 = r15.getStringArray(r3)
            r3 = r3[r7]
            r15 = r28
            r15.setText(r3)
            if (r7 == 0) goto L_0x06ce
            r3 = 1
            if (r7 == r3) goto L_0x06ce
            r3 = 3
            if (r7 == r3) goto L_0x06ce
            r3 = 9
            if (r7 == r3) goto L_0x06ce
            r3 = 10
            if (r7 == r3) goto L_0x06ce
            if (r7 == r11) goto L_0x06ce
            if (r7 == r12) goto L_0x06ce
            r3 = 14
            if (r7 == r3) goto L_0x06ce
            r3 = 15
            if (r7 == r3) goto L_0x06ce
            r3 = 16
            if (r7 == r3) goto L_0x06ce
            r3 = 17
            if (r7 == r3) goto L_0x06ce
            r3 = 20
            if (r7 == r3) goto L_0x06ce
            r3 = 21
            if (r7 != r3) goto L_0x06c9
            goto L_0x06ce
        L_0x06c9:
            r3 = 0
            r15.setBackgroundColor(r3)
            goto L_0x06d1
        L_0x06ce:
            r15.setBackgroundColor(r10)
        L_0x06d1:
            android.content.res.Resources r3 = r1.getResources()
            r11 = 2130903128(0x7f030058, float:1.7413065E38)
            java.lang.String[] r3 = r3.getStringArray(r11)
            int r11 = r2.C()
            r3 = r3[r11]
            r11 = 2130903129(0x7f030059, float:1.7413067E38)
            r15 = r29
            java.lang.String[] r3 = A.a.D(r15, r3, r1, r11)
            int r11 = r2.C()
            r3 = r3[r11]
            r11 = 2130903131(0x7f03005b, float:1.7413071E38)
            r15 = r32
            java.lang.String[] r3 = A.a.D(r15, r3, r1, r11)
            int r11 = r2.C()
            r3 = r3[r11]
            r11 = 2130903131(0x7f03005b, float:1.7413071E38)
            r15 = r30
            java.lang.String[] r3 = A.a.D(r15, r3, r1, r11)
            int r11 = r2.C()
            r3 = r3[r11]
            r11 = r31
            java.lang.String[] r3 = A.a.D(r11, r3, r1, r14)
            int r11 = r2.C()
            int r15 = r2.c0()
            int r11 = r2.D(r11, r15)
            r3 = r3[r11]
            r11 = r33
            r11.setText(r3)
            r3 = r9
            double r8 = r2.q0()
            java.lang.String r8 = r4.k(r8)
            r9 = r46
            r9.setText(r8)
            int r8 = r2.E()
            r9 = 30
            int r8 = C0.m.J0(r8, r9)
            r9 = 27
            if (r8 < r9) goto L_0x0766
            android.content.res.Resources r15 = r1.getResources()
            r11 = 2130903137(0x7f030061, float:1.7413083E38)
            java.lang.String[] r11 = r15.getStringArray(r11)
            int r15 = r8 + -27
            r11 = r11[r15]
            r13 = 2130903137(0x7f030061, float:1.7413083E38)
            r14 = r34
            java.lang.String[] r11 = A.a.D(r14, r11, r1, r13)
            r11 = r11[r15]
            r13 = r35
            r13.setText(r11)
        L_0x0763:
            r10 = 30
            goto L_0x078d
        L_0x0766:
            r14 = r34
            r13 = r35
            android.content.res.Resources r11 = r1.getResources()
            r15 = 2130903171(0x7f030083, float:1.7413152E38)
            java.lang.String[] r11 = r11.getStringArray(r15)
            r20 = 15
            int r10 = r8 + 15
            int r20 = C0.m.J0(r10, r9)
            r11 = r11[r20]
            java.lang.String[] r11 = A.a.D(r14, r11, r1, r15)
            int r10 = C0.m.J0(r10, r9)
            r10 = r11[r10]
            r13.setText(r10)
            goto L_0x0763
        L_0x078d:
            int r11 = r8 % 30
            if (r11 == 0) goto L_0x07b9
            r10 = 2
            if (r11 == r10) goto L_0x07b9
            r10 = 3
            if (r11 == r10) goto L_0x07b9
            r10 = 9
            if (r11 == r10) goto L_0x07b9
            r10 = 10
            if (r11 == r10) goto L_0x07b9
            if (r11 == r12) goto L_0x07b9
            r10 = 14
            if (r11 == r10) goto L_0x07b9
            r10 = 17
            if (r11 == r10) goto L_0x07b9
            r10 = 20
            if (r11 == r10) goto L_0x07b9
            r10 = 21
            if (r11 == r10) goto L_0x07b9
            r10 = 22
            if (r11 == r10) goto L_0x07b9
            r10 = 23
            if (r11 != r10) goto L_0x07bc
        L_0x07b9:
            r10 = -65536(0xffffffffffff0000, float:NaN)
            goto L_0x07bd
        L_0x07bc:
            r10 = 0
        L_0x07bd:
            r14.setBackgroundColor(r10)
            double r10 = r2.r0()
            java.lang.String r10 = r4.k(r10)
            r14 = r47
            r14.setText(r10)
            android.content.res.Resources r10 = r1.getResources()
            r11 = 2130903151(0x7f03006f, float:1.7413112E38)
            java.lang.String[] r10 = r10.getStringArray(r11)
            int r11 = r2.E()
            int r12 = r2.c0()
            int r11 = r2.F(r11, r12)
            r10 = r10[r11]
            r11 = 2130903177(0x7f030089, float:1.7413165E38)
            r12 = r36
            java.lang.String[] r10 = A.a.D(r12, r10, r1, r11)
            java.lang.Object r11 = r0.f28f
            I0.l r11 = (I0.l) r11
            double r11 = r11.f1315f
            double[] r11 = r2.i(r11)
            r12 = 0
            r13 = r11[r12]
            int r11 = (int) r13
            int r11 = java.lang.Math.abs(r11)
            r10 = r10[r11]
            r11 = 2130903178(0x7f03008a, float:1.7413167E38)
            r12 = r37
            java.lang.String[] r10 = A.a.D(r12, r10, r1, r11)
            java.lang.Object r11 = r0.f28f
            I0.l r11 = (I0.l) r11
            double r11 = r11.f1315f
            double[] r11 = r2.i(r11)
            r12 = 0
            r13 = r11[r12]
            int r11 = (int) r13
            int r11 = java.lang.Math.abs(r11)
            r10 = r10[r11]
            r11 = r38
            r11.setText(r10)
            java.lang.Object r10 = r0.f28f
            I0.l r10 = (I0.l) r10
            double r10 = r10.f1315f
            double[] r10 = r2.i(r10)
            r11 = 1
            r12 = r10[r11]
            java.lang.String r10 = r4.k(r12)
            r14 = r48
            r14.setText(r10)
            r10 = 0
            double[] r12 = r2.J(r5, r10)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r14 = r12[r10]
            java.lang.String r9 = " to\n"
            A.a.v(r4, r14, r13, r9)
            r14 = r12[r11]
            java.lang.String r12 = r4.k(r14)
            r13.append(r12)
            java.lang.String r12 = r13.toString()
            r13 = r39
            r13.setText(r12)
            double[] r12 = r2.J(r5, r11)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r14 = r12[r10]
            A.a.v(r4, r14, r13, r9)
            r14 = r12[r11]
            java.lang.String r11 = r4.k(r14)
            r13.append(r11)
            java.lang.String r11 = r13.toString()
            r12 = r40
            r12.setText(r11)
            r11 = 2
            double[] r12 = r2.J(r5, r11)
            r13 = r12[r10]
            r17 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            int r11 = (r13 > r17 ? 1 : (r13 == r17 ? 0 : -1))
            if (r11 == 0) goto L_0x08ae
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r13 = r12[r10]
            A.a.v(r4, r13, r11, r9)
            r13 = 1
            r14 = r12[r13]
            java.lang.String r12 = r4.k(r14)
            r11.append(r12)
            java.lang.String r11 = r11.toString()
            r12 = r41
            r12.setText(r11)
            r11 = -65536(0xffffffffffff0000, float:NaN)
            r12.setBackgroundColor(r11)
            goto L_0x08b7
        L_0x08ae:
            r12 = r41
            r13 = 1
            r11 = 2131886662(0x7f120246, float:1.940791E38)
            A.a.w(r1, r11, r12, r10)
        L_0x08b7:
            double r11 = r2.g0(r10)
            double r14 = r2.g0(r13)
            int r10 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r10 == 0) goto L_0x08e1
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            A.a.v(r4, r11, r10, r9)
            java.lang.String r11 = r4.k(r14)
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            r11 = r42
            r11.setText(r10)
            r10 = -65536(0xffffffffffff0000, float:NaN)
            r11.setBackgroundColor(r10)
            goto L_0x08ea
        L_0x08e1:
            r11 = r42
            r10 = 2131886672(0x7f120250, float:1.940793E38)
            r12 = 0
            A.a.w(r1, r10, r11, r12)
        L_0x08ea:
            android.content.res.Resources r10 = r1.getResources()
            r11 = 2130903180(0x7f03008c, float:1.741317E38)
            java.lang.String[] r10 = r10.getStringArray(r11)
            int r11 = H0.H.U(r6)
            r10 = r10[r11]
            r11 = 2130903182(0x7f03008e, float:1.7413175E38)
            r14 = r49
            java.lang.String[] r10 = A.a.D(r14, r10, r1, r11)
            int r11 = H0.H.V(r6)
            r10 = r10[r11]
            r11 = 2130903185(0x7f030091, float:1.741318E38)
            r14 = r50
            java.lang.String[] r10 = A.a.D(r14, r10, r1, r11)
            r10 = r10[r6]
            r14 = r52
            r14.setText(r10)
            java.lang.String r10 = "ThithLordBySanjaRath"
            boolean r10 = r4.Q(r10)
            if (r10 == 0) goto L_0x0935
            android.content.res.Resources r10 = r1.getResources()
            r11 = 2130903184(0x7f030090, float:1.7413179E38)
            java.lang.String[] r10 = r10.getStringArray(r11)
            r10 = r10[r6]
            r14 = r51
        L_0x0931:
            r14.setText(r10)
            goto L_0x0945
        L_0x0935:
            r14 = r51
            android.content.res.Resources r10 = r1.getResources()
            r11 = 2130903183(0x7f03008f, float:1.7413177E38)
            java.lang.String[] r10 = r10.getStringArray(r11)
            r10 = r10[r6]
            goto L_0x0931
        L_0x0945:
            android.content.res.Resources r10 = r1.getResources()
            r11 = 2130903181(0x7f03008d, float:1.7413173E38)
            java.lang.String[] r10 = r10.getStringArray(r11)
            r10 = r10[r6]
            r14 = r53
            r14.setText(r10)
            double[] r10 = r2.t()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r12 = 0
            r13 = r10[r12]
            A.a.v(r4, r13, r11, r9)
            r13 = 1
            r14 = r10[r13]
            java.lang.String r10 = r4.k(r14)
            r11.append(r10)
            java.lang.String r10 = r11.toString()
            r14 = r54
            r14.setText(r10)
            double[] r10 = r2.N()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r14 = r10[r12]
            A.a.v(r4, r14, r11, r9)
            r14 = r10[r13]
            java.lang.String r10 = r4.k(r14)
            r11.append(r10)
            java.lang.String r10 = r11.toString()
            r14 = r55
            r14.setText(r10)
            double[] r10 = r2.M()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r14 = r10[r12]
            A.a.v(r4, r14, r11, r9)
            r14 = r10[r13]
            java.lang.String r12 = "\n       "
            A.a.v(r4, r14, r11, r12)
            r12 = 2
            r13 = r10[r12]
            java.lang.String r12 = " to\n       "
            A.a.v(r4, r13, r11, r12)
            r12 = 3
            r13 = r10[r12]
            java.lang.String r10 = r4.k(r13)
            r11.append(r10)
            java.lang.String r10 = r11.toString()
            r14 = r56
            r14.setText(r10)
            double[] r10 = r2.s()
            r11 = 0
            r12 = r10[r11]
            r14 = 1
            r17 = r10[r14]
            int r12 = (r12 > r17 ? 1 : (r12 == r17 ? 0 : -1))
            if (r12 == 0) goto L_0x09fb
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r13 = r7
            r15 = r8
            r7 = r10[r11]
            A.a.v(r4, r7, r12, r9)
            r7 = r10[r14]
            java.lang.String r7 = r4.k(r7)
            r12.append(r7)
            java.lang.String r7 = r12.toString()
            r14 = r58
            r14.setText(r7)
            r7 = -65536(0xffffffffffff0000, float:NaN)
            r14.setBackgroundColor(r7)
            goto L_0x0a05
        L_0x09fb:
            r13 = r7
            r15 = r8
            r14 = r58
            r7 = 2131886658(0x7f120242, float:1.9407901E38)
            A.a.w(r1, r7, r14, r11)
        L_0x0a05:
            double[] r7 = r2.q()
            r17 = r7[r11]
            r8 = 1
            r27 = r7[r8]
            int r10 = (r17 > r27 ? 1 : (r17 == r27 ? 0 : -1))
            if (r10 == 0) goto L_0x0a35
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r12 = r15
            r14 = r7[r11]
            A.a.v(r4, r14, r10, r9)
            r14 = r7[r8]
            java.lang.String r7 = r4.k(r14)
            r10.append(r7)
            java.lang.String r7 = r10.toString()
            r14 = r57
            r14.setText(r7)
            r7 = -65536(0xffffffffffff0000, float:NaN)
            r14.setBackgroundColor(r7)
            goto L_0x0a3e
        L_0x0a35:
            r12 = r15
            r14 = r57
            r7 = 2131886658(0x7f120242, float:1.9407901E38)
            A.a.w(r1, r7, r14, r11)
        L_0x0a3e:
            double r7 = r2.R()
            java.lang.String r7 = C0.m.v0(r7)
            r14 = r61
            r14.setText(r7)
            double r7 = r2.S()
            java.lang.String r7 = C0.m.v0(r7)
            r14 = r62
            r14.setText(r7)
            android.content.res.Resources r7 = r1.getResources()
            r8 = 2130903146(0x7f03006a, float:1.7413102E38)
            java.lang.String[] r7 = r7.getStringArray(r8)
            int r8 = r2.L(r6, r5)
            r7 = r7[r8]
            r8 = 2130903051(0x7f03000b, float:1.741291E38)
            r14 = r59
            java.lang.String[] r7 = A.a.D(r14, r7, r1, r8)
            int r8 = r2.h()
            r7 = r7[r8]
            r8 = 2130903139(0x7f030063, float:1.7413088E38)
            r14 = r60
            java.lang.String[] r7 = A.a.D(r14, r7, r1, r8)
            int r8 = H0.H.G(r5)
            r7 = r7[r8]
            r8 = 2130903142(0x7f030066, float:1.7413094E38)
            r14 = r63
            java.lang.String[] r7 = A.a.D(r14, r7, r1, r8)
            int r8 = H0.H.H(r5)
            r7 = r7[r8]
            r14 = r64
            r14.setText(r7)
            int[] r7 = r2.a0(r6)
            int r8 = r7.length
            java.lang.String r10 = ""
            r14 = r10
            r11 = 0
        L_0x0aa4:
            java.lang.String r15 = " "
            if (r11 >= r8) goto L_0x0ac9
            r18 = r7[r11]
            java.lang.StringBuilder r14 = s.f.c(r14, r15)
            android.content.res.Resources r15 = r1.getResources()
            r19 = r7
            r7 = 2130903186(0x7f030092, float:1.7413183E38)
            java.lang.String[] r7 = r15.getStringArray(r7)
            r7 = r7[r18]
            r14.append(r7)
            java.lang.String r14 = r14.toString()
            r7 = 1
            int r11 = r11 + r7
            r7 = r19
            goto L_0x0aa4
        L_0x0ac9:
            java.lang.String r7 = r14.trim()
            java.lang.String r8 = ", "
            java.lang.String r7 = r7.replaceAll(r15, r8)
            r14 = r65
            r14.setText(r7)
            int[] r5 = r2.I(r5)
            int r7 = r5.length
            r14 = r10
            r18 = r12
            r11 = 0
        L_0x0ae1:
            r12 = 2130903143(0x7f030067, float:1.7413096E38)
            if (r11 >= r7) goto L_0x0b04
            r19 = r5[r11]
            java.lang.StringBuilder r14 = s.f.c(r14, r15)
            r21 = r5
            android.content.res.Resources r5 = r1.getResources()
            java.lang.String[] r5 = r5.getStringArray(r12)
            r5 = r5[r19]
            r14.append(r5)
            java.lang.String r14 = r14.toString()
            r5 = 1
            int r11 = r11 + r5
            r5 = r21
            goto L_0x0ae1
        L_0x0b04:
            java.lang.String r5 = r14.trim()
            java.lang.String r5 = r5.replaceAll(r15, r8)
            r14 = r66
            r14.setText(r5)
            r5 = 30
            int[] r5 = new int[r5]
            r5 = {5, 8, 16, 9, 22, 19, 20, 3, -1, 17, 15, 18, 23, 11, 10, 5, 24, 25, 26, 0, 1, 2, 3, 4, 6, 7, 21, 12, 13, 14} // fill-array
            r7 = 8
            r14 = r67
            if (r13 != r7) goto L_0x0b28
            r14.setText(r10)
            r19 = r3
        L_0x0b23:
            r3 = r18
            r7 = 27
            goto L_0x0b66
        L_0x0b28:
            r7 = r5[r13]
            int[] r7 = r2.I(r7)
            int r11 = r7.length
            r19 = r3
            r3 = r10
            r12 = 0
        L_0x0b33:
            if (r12 >= r11) goto L_0x0b5a
            r21 = r7[r12]
            java.lang.StringBuilder r3 = s.f.c(r3, r15)
            r24 = r7
            android.content.res.Resources r7 = r1.getResources()
            r25 = r11
            r11 = 2130903143(0x7f030067, float:1.7413096E38)
            java.lang.String[] r7 = r7.getStringArray(r11)
            r7 = r7[r21]
            r3.append(r7)
            java.lang.String r3 = r3.toString()
            r7 = 1
            int r12 = r12 + r7
            r7 = r24
            r11 = r25
            goto L_0x0b33
        L_0x0b5a:
            java.lang.String r3 = r3.trim()
            java.lang.String r3 = r3.replaceAll(r15, r8)
            r14.setText(r3)
            goto L_0x0b23
        L_0x0b66:
            if (r3 >= r7) goto L_0x0ba5
            int[] r7 = r2.I(r3)
            int r11 = r7.length
            r14 = r10
            r12 = 0
        L_0x0b6f:
            if (r12 >= r11) goto L_0x0b96
            r18 = r7[r12]
            java.lang.StringBuilder r14 = s.f.c(r14, r15)
            r21 = r7
            android.content.res.Resources r7 = r1.getResources()
            r24 = r11
            r11 = 2130903143(0x7f030067, float:1.7413096E38)
            java.lang.String[] r7 = r7.getStringArray(r11)
            r7 = r7[r18]
            r14.append(r7)
            java.lang.String r14 = r14.toString()
            r7 = 1
            int r12 = r12 + r7
            r7 = r21
            r11 = r24
            goto L_0x0b6f
        L_0x0b96:
            r7 = 1
            java.lang.String r11 = r14.trim()
            java.lang.String r11 = r11.replaceAll(r15, r8)
            r14 = r68
            r14.setText(r11)
            goto L_0x0bab
        L_0x0ba5:
            r14 = r68
            r7 = 1
            r14.setText(r10)
        L_0x0bab:
            double[] r11 = r2.Z()
            r12 = 0
            r17 = r11[r12]
            r27 = r11[r7]
            int r14 = (r17 > r27 ? 1 : (r17 == r27 ? 0 : -1))
            if (r14 == 0) goto L_0x0bde
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r18 = r5
            r16 = r6
            r5 = r11[r12]
            A.a.v(r4, r5, r14, r9)
            r5 = r11[r7]
            java.lang.String r5 = r4.k(r5)
            r14.append(r5)
            java.lang.String r5 = r14.toString()
            r14 = r69
            r14.setText(r5)
            r5 = -65536(0xffffffffffff0000, float:NaN)
            r14.setBackgroundColor(r5)
            goto L_0x0bea
        L_0x0bde:
            r18 = r5
            r16 = r6
            r14 = r69
            r5 = 2131886661(0x7f120245, float:1.9407907E38)
            A.a.w(r1, r5, r14, r12)
        L_0x0bea:
            double[] r5 = r2.W()
            r6 = r5[r12]
            r11 = 1
            r27 = r5[r11]
            int r6 = (r6 > r27 ? 1 : (r6 == r27 ? 0 : -1))
            if (r6 == 0) goto L_0x0c1a
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r14 = r8
            r7 = r5[r12]
            A.a.v(r4, r7, r6, r9)
            r7 = r5[r11]
            java.lang.String r5 = r4.k(r7)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r6 = r70
            r6.setText(r5)
            r5 = -65536(0xffffffffffff0000, float:NaN)
            r6.setBackgroundColor(r5)
            goto L_0x0c23
        L_0x0c1a:
            r14 = r8
            r6 = r70
            r5 = 2131886660(0x7f120244, float:1.9407905E38)
            A.a.w(r1, r5, r6, r12)
        L_0x0c23:
            double[] r5 = r2.O()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r7 = r5[r12]
            java.lang.String r7 = C0.m.v0(r7)
            r6.append(r7)
            java.lang.String r7 = "\t to \t"
            r6.append(r7)
            r8 = 1
            r11 = r5[r8]
            java.lang.String r5 = C0.m.v0(r11)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r6 = r71
            r6.setText(r5)
            double[] r5 = r2.l()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r8 = 0
            r11 = r5[r8]
            java.lang.String r8 = C0.m.v0(r11)
            r6.append(r8)
            r6.append(r7)
            r8 = 1
            r11 = r5[r8]
            java.lang.String r5 = C0.m.v0(r11)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r6 = r72
            r6.setText(r5)
            double[] r5 = r2.d0()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r8 = 0
            r11 = r5[r8]
            java.lang.String r8 = C0.m.v0(r11)
            r6.append(r8)
            r6.append(r7)
            r8 = 1
            r11 = r5[r8]
            java.lang.String r5 = C0.m.v0(r11)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r6 = r73
            r6.setText(r5)
            java.lang.Object r5 = r0.f25c
            H0.b r5 = (H0.C0003b) r5
            java.util.Objects.requireNonNull(r5)
            r5 = 0
            double r11 = r2.v(r5)
            r28 = 4633641066610819072(0x404e000000000000, double:60.0)
            double r11 = r11 * r28
            r30 = 4650248090236747776(0x4089000000000000, double:800.0)
            double r11 = r11 / r30
            int r6 = (int) r11
            int r6 = r2.u(r6, r5)
            android.content.res.Resources r5 = r1.getResources()
            r8 = 2130903171(0x7f030083, float:1.7413152E38)
            java.lang.String[] r5 = r5.getStringArray(r8)
            r5 = r5[r6]
            r6 = r74
            r6.setText(r5)
            r5 = 1
            double r11 = r2.v(r5)
            double r11 = r11 * r28
            double r11 = r11 / r30
            int r6 = (int) r11
            int r6 = r2.u(r6, r5)
            android.content.res.Resources r5 = r1.getResources()
            java.lang.String[] r5 = r5.getStringArray(r8)
            r5 = r5[r6]
            r6 = r75
            r6.setText(r5)
            r5 = 2
            double r11 = r2.v(r5)
            double r11 = r11 * r28
            double r11 = r11 / r30
            int r6 = (int) r11
            int r6 = r2.u(r6, r5)
            android.content.res.Resources r5 = r1.getResources()
            java.lang.String[] r5 = r5.getStringArray(r8)
            r5 = r5[r6]
            r6 = r76
            r6.setText(r5)
            r5 = 3
            double r11 = r2.v(r5)
            double r11 = r11 * r28
            double r11 = r11 / r30
            int r6 = (int) r11
            int r6 = r2.u(r6, r5)
            android.content.res.Resources r5 = r1.getResources()
            java.lang.String[] r5 = r5.getStringArray(r8)
            r5 = r5[r6]
            r6 = r77
            r6.setText(r5)
            r5 = 4
            double r11 = r2.v(r5)
            double r11 = r11 * r28
            double r11 = r11 / r30
            int r6 = (int) r11
            int r5 = r2.u(r6, r5)
            android.content.res.Resources r6 = r1.getResources()
            java.lang.String[] r6 = r6.getStringArray(r8)
            r5 = r6[r5]
            r6 = r78
            r6.setText(r5)
            r5 = 5
            double r11 = r2.v(r5)
            double r11 = r11 * r28
            double r11 = r11 / r30
            int r6 = (int) r11
            int r5 = r2.u(r6, r5)
            android.content.res.Resources r6 = r1.getResources()
            java.lang.String[] r6 = r6.getStringArray(r8)
            r5 = r6[r5]
            r6 = r79
            r6.setText(r5)
            r5 = 6
            double r11 = r2.v(r5)
            double r11 = r11 * r28
            double r11 = r11 / r30
            int r6 = (int) r11
            int r6 = r2.u(r6, r5)
            android.content.res.Resources r5 = r1.getResources()
            java.lang.String[] r5 = r5.getStringArray(r8)
            r5 = r5[r6]
            r6 = r80
            r6.setText(r5)
            r5 = 7
            double r11 = r2.v(r5)
            double r11 = r11 * r28
            double r11 = r11 / r30
            int r6 = (int) r11
            int r5 = r2.u(r6, r5)
            android.content.res.Resources r6 = r1.getResources()
            java.lang.String[] r6 = r6.getStringArray(r8)
            r5 = r6[r5]
            r6 = r81
            r6.setText(r5)
            boolean r5 = r2.i0()
            r6 = 2131886984(0x7f120388, float:1.9408562E38)
            r8 = 2131886656(0x7f120240, float:1.9407897E38)
            if (r5 == 0) goto L_0x0daa
            r5 = r82
            r11 = -65536(0xffffffffffff0000, float:NaN)
            A.a.w(r1, r6, r5, r11)
            r12 = 0
            goto L_0x0db2
        L_0x0daa:
            r5 = r82
            r11 = -65536(0xffffffffffff0000, float:NaN)
            r12 = 0
            A.a.w(r1, r8, r5, r12)
        L_0x0db2:
            boolean r5 = r2.n0()
            if (r5 == 0) goto L_0x0dbe
            r5 = r83
            A.a.w(r1, r6, r5, r11)
            goto L_0x0dc3
        L_0x0dbe:
            r5 = r83
            A.a.w(r1, r8, r5, r12)
        L_0x0dc3:
            boolean r5 = r2.l0()
            if (r5 == 0) goto L_0x0de5
            android.content.res.Resources r5 = r1.getResources()
            java.lang.String r5 = r5.getString(r6)
            r11 = r84
            r11.setText(r5)
            android.content.res.Resources r5 = r1.getResources()
            r6 = 2131099657(0x7f060009, float:1.7811673E38)
            int r5 = r5.getColor(r6)
            r11.setBackgroundColor(r5)
            goto L_0x0dea
        L_0x0de5:
            r11 = r84
            A.a.w(r1, r8, r11, r12)
        L_0x0dea:
            android.content.res.Resources r5 = r1.getResources()
            r6 = 2130903047(0x7f030007, float:1.74129E38)
            java.lang.String[] r5 = r5.getStringArray(r6)
            int r6 = r2.f()
            r5 = r5[r6]
            r6 = r87
            r6.setText(r5)
            boolean r5 = r2.m0()
            if (r5 == 0) goto L_0x0e17
            android.content.res.Resources r5 = r1.getResources()
            r6 = 2131886984(0x7f120388, float:1.9408562E38)
            java.lang.String r5 = r5.getString(r6)
            r11 = r85
        L_0x0e13:
            r11.setText(r5)
            goto L_0x0e25
        L_0x0e17:
            r11 = r85
            r6 = 2131886984(0x7f120388, float:1.9408562E38)
            android.content.res.Resources r5 = r1.getResources()
            java.lang.String r5 = r5.getString(r8)
            goto L_0x0e13
        L_0x0e25:
            boolean r5 = r2.k0()
            if (r5 == 0) goto L_0x0e39
            android.content.res.Resources r5 = r1.getResources()
            java.lang.String r5 = r5.getString(r6)
            r6 = r86
        L_0x0e35:
            r6.setText(r5)
            goto L_0x0e44
        L_0x0e39:
            r6 = r86
            android.content.res.Resources r5 = r1.getResources()
            java.lang.String r5 = r5.getString(r8)
            goto L_0x0e35
        L_0x0e44:
            double[] r5 = r2.r()
            r8 = r10
            r12 = r8
            r21 = r12
            r6 = 0
        L_0x0e4d:
            r11 = 6
            if (r6 >= r11) goto L_0x0e97
            r22 = r5[r6]
            r25 = 0
            int r22 = (r22 > r25 ? 1 : (r22 == r25 ? 0 : -1))
            if (r22 <= 0) goto L_0x0e83
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r12)
            r11.append(r8)
            r11.append(r10)
            r22 = r14
            r8 = r15
            r14 = r5[r6]
            A.a.v(r4, r14, r11, r9)
            r11.append(r10)
            r10 = 1
            int r12 = r6 + 1
            r14 = r5[r12]
            java.lang.String r10 = r4.k(r14)
            r11.append(r10)
            java.lang.String r12 = r11.toString()
        L_0x0e81:
            r10 = 2
            goto L_0x0e87
        L_0x0e83:
            r22 = r14
            r8 = r15
            goto L_0x0e81
        L_0x0e87:
            if (r6 != r10) goto L_0x0e8c
            java.lang.String r11 = "\t\t\t\t\t\t\t\t"
            goto L_0x0e8e
        L_0x0e8c:
            java.lang.String r11 = "\t\t\t\t"
        L_0x0e8e:
            int r6 = r6 + r10
            java.lang.String r10 = "\n"
            r15 = r8
            r8 = r10
            r10 = r11
            r14 = r22
            goto L_0x0e4d
        L_0x0e97:
            r22 = r14
            r8 = r15
            r14 = r88
            r14.setText(r12)
            double[] r5 = r2.B()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r10 = 0
            r11 = r5[r10]
            A.a.v(r4, r11, r6, r9)
            r9 = 1
            r11 = r5[r9]
            java.lang.String r4 = r4.k(r11)
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            r14 = r93
            r14.setText(r4)
            double[] r4 = r2.e()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r11 = r4[r10]
            java.lang.String r6 = C0.m.v0(r11)
            r5.append(r6)
            r5.append(r7)
            r6 = 1
            r9 = r4[r6]
            java.lang.String r4 = C0.m.v0(r9)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r14 = r94
            r14.setText(r4)
            int[] r4 = r2.z()
            r6 = r21
            r7 = r6
            r5 = 0
        L_0x0ef1:
            int r9 = r4.length
            if (r5 >= r9) goto L_0x0f17
            r9 = r4[r5]
            if (r9 < 0) goto L_0x0f12
            java.lang.StringBuilder r6 = s.f.c(r6, r7)
            android.content.res.Resources r7 = r1.getResources()
            r9 = 2130903179(0x7f03008b, float:1.7413169E38)
            java.lang.String[] r7 = r7.getStringArray(r9)
            r9 = r4[r5]
            r7 = r7[r9]
            r6.append(r7)
            java.lang.String r6 = r6.toString()
        L_0x0f12:
            r7 = 1
            int r5 = r5 + r7
            r7 = r22
            goto L_0x0ef1
        L_0x0f17:
            r14 = r89
            r14.setText(r6)
            int[] r4 = r2.y()
            r6 = r21
            r7 = r6
            r5 = 0
        L_0x0f24:
            int r9 = r4.length
            if (r5 >= r9) goto L_0x0f4a
            r9 = r4[r5]
            if (r9 < 0) goto L_0x0f45
            java.lang.StringBuilder r6 = s.f.c(r6, r7)
            android.content.res.Resources r7 = r1.getResources()
            r9 = 2130903171(0x7f030083, float:1.7413152E38)
            java.lang.String[] r7 = r7.getStringArray(r9)
            r9 = r4[r5]
            r7 = r7[r9]
            r6.append(r7)
            java.lang.String r6 = r6.toString()
        L_0x0f45:
            r7 = 1
            int r5 = r5 + r7
            r7 = r22
            goto L_0x0f24
        L_0x0f4a:
            r14 = r90
            r14.setText(r6)
            r4 = r16
            int[] r5 = r2.Y(r4)
            r7 = r21
            r9 = r7
            r6 = 0
        L_0x0f59:
            int r10 = r5.length
            if (r6 >= r10) goto L_0x0f7f
            r10 = r5[r6]
            if (r10 < 0) goto L_0x0f7a
            java.lang.StringBuilder r7 = s.f.c(r7, r9)
            android.content.res.Resources r9 = r1.getResources()
            r10 = 2130903171(0x7f030083, float:1.7413152E38)
            java.lang.String[] r9 = r9.getStringArray(r10)
            r10 = r5[r6]
            r9 = r9[r10]
            r7.append(r9)
            java.lang.String r7 = r7.toString()
        L_0x0f7a:
            r9 = 1
            int r6 = r6 + r9
            r9 = r22
            goto L_0x0f59
        L_0x0f7f:
            r14 = r91
            r6 = 2130903164(0x7f03007c, float:1.7413138E38)
            java.lang.String[] r5 = A.a.D(r14, r7, r1, r6)
            int r6 = r2.x()
            r5 = r5[r6]
            r14 = r92
            r14.setText(r5)
            r5 = 8
            if (r13 == r5) goto L_0x0fba
            r6 = r18[r13]
            r7 = r19
            boolean r6 = H0.H.j0(r4, r7, r6)
            r14 = r98
            if (r6 == 0) goto L_0x0fb0
            r6 = -65536(0xffffffffffff0000, float:NaN)
            r9 = 2131886984(0x7f120388, float:1.9408562E38)
            A.a.w(r1, r9, r14, r6)
            r10 = 2131886656(0x7f120240, float:1.9407897E38)
            r11 = 0
            goto L_0x0fc2
        L_0x0fb0:
            r6 = -65536(0xffffffffffff0000, float:NaN)
            r9 = 2131886984(0x7f120388, float:1.9408562E38)
            r10 = 2131886656(0x7f120240, float:1.9407897E38)
            r11 = 0
            goto L_0x0fbf
        L_0x0fba:
            r7 = r19
            r14 = r98
            goto L_0x0fb0
        L_0x0fbf:
            A.a.w(r1, r10, r14, r11)
        L_0x0fc2:
            if (r13 == r5) goto L_0x0fd4
            r5 = r18[r13]
            boolean r5 = r2.o0(r4, r7, r5)
            if (r5 == 0) goto L_0x0fd4
            r14 = r104
            A.a.w(r1, r9, r14, r6)
        L_0x0fd1:
            r5 = 27
            goto L_0x0fda
        L_0x0fd4:
            r14 = r104
            A.a.w(r1, r10, r14, r11)
            goto L_0x0fd1
        L_0x0fda:
            if (r3 >= r5) goto L_0x0fff
            boolean r5 = H0.H.j0(r4, r7, r3)
            if (r5 == 0) goto L_0x0fe8
            r14 = r101
            A.a.w(r1, r9, r14, r6)
            goto L_0x0fed
        L_0x0fe8:
            r14 = r101
            A.a.w(r1, r10, r14, r11)
        L_0x0fed:
            boolean r3 = r2.o0(r4, r7, r3)
            if (r3 == 0) goto L_0x0ff9
            r3 = r105
            A.a.w(r1, r9, r3, r6)
            goto L_0x101f
        L_0x0ff9:
            r3 = r105
            A.a.w(r1, r10, r3, r11)
            goto L_0x101f
        L_0x0fff:
            r14 = r101
            r3 = r105
            android.content.res.Resources r4 = r1.getResources()
            java.lang.String r4 = r4.getString(r10)
            r14.setText(r4)
            r14.setBackgroundColor(r11)
            android.content.res.Resources r4 = r1.getResources()
            java.lang.String r4 = r4.getString(r10)
            r3.setText(r4)
            r3.setBackgroundColor(r11)
        L_0x101f:
            android.content.res.Resources r3 = r1.getResources()
            r4 = 2130903179(0x7f03008b, float:1.7413169E38)
            java.lang.String[] r3 = r3.getStringArray(r4)
            r5 = 1
            int r6 = r2.X(r5)
            r3 = r3[r6]
            r14 = r95
            java.lang.String[] r3 = A.a.D(r14, r3, r1, r4)
            int r6 = r2.X(r5)
            r3 = r3[r6]
            r14 = r114
            java.lang.String[] r3 = A.a.D(r14, r3, r1, r4)
            r5 = 2
            int r6 = r2.X(r5)
            r3 = r3[r6]
            r14 = r96
            java.lang.String[] r3 = A.a.D(r14, r3, r1, r4)
            int r6 = r2.X(r5)
            r3 = r3[r6]
            r14 = r115
            java.lang.String[] r3 = A.a.D(r14, r3, r1, r4)
            r5 = 3
            int r6 = r2.X(r5)
            r3 = r3[r6]
            r14 = r97
            java.lang.String[] r3 = A.a.D(r14, r3, r1, r4)
            int r4 = r2.X(r5)
            r3 = r3[r4]
            r14 = r128
            r14.setText(r3)
            r3 = 8
            if (r13 == r3) goto L_0x109e
            r4 = 1
            int r5 = r2.X(r4)
            r6 = r18[r13]
            boolean r5 = H0.H.j0(r5, r7, r6)
            r14 = r99
            if (r5 == 0) goto L_0x1094
            r5 = -65536(0xffffffffffff0000, float:NaN)
            r6 = 2131886984(0x7f120388, float:1.9408562E38)
            A.a.w(r1, r6, r14, r5)
            r9 = 2131886656(0x7f120240, float:1.9407897E38)
            r10 = 0
            goto L_0x10a5
        L_0x1094:
            r5 = -65536(0xffffffffffff0000, float:NaN)
            r6 = 2131886984(0x7f120388, float:1.9408562E38)
            r9 = 2131886656(0x7f120240, float:1.9407897E38)
            r10 = 0
            goto L_0x10a2
        L_0x109e:
            r14 = r99
            r4 = 1
            goto L_0x1094
        L_0x10a2:
            A.a.w(r1, r9, r14, r10)
        L_0x10a5:
            if (r13 == r3) goto L_0x10b9
            int r3 = r2.X(r4)
            r11 = r18[r13]
            boolean r3 = r2.o0(r3, r7, r11)
            if (r3 == 0) goto L_0x10b9
            r14 = r100
            A.a.w(r1, r6, r14, r5)
            goto L_0x10be
        L_0x10b9:
            r14 = r100
            A.a.w(r1, r9, r14, r10)
        L_0x10be:
            int r3 = r2.X(r4)
            int[] r3 = r2.Y(r3)
            r5 = r21
            r6 = r5
            r4 = 0
        L_0x10ca:
            int r9 = r3.length
            if (r4 >= r9) goto L_0x10f0
            r9 = r3[r4]
            if (r9 < 0) goto L_0x10eb
            java.lang.StringBuilder r5 = s.f.c(r5, r6)
            android.content.res.Resources r6 = r1.getResources()
            r9 = 2130903171(0x7f030083, float:1.7413152E38)
            java.lang.String[] r6 = r6.getStringArray(r9)
            r9 = r3[r4]
            r6 = r6[r9]
            r5.append(r6)
            java.lang.String r5 = r5.toString()
        L_0x10eb:
            r6 = 1
            int r4 = r4 + r6
            r6 = r22
            goto L_0x10ca
        L_0x10f0:
            r14 = r108
            r6 = 1
            r14.setText(r5)
            int r3 = r2.X(r6)
            int[] r3 = r2.a0(r3)
            int r4 = r3.length
            r6 = r21
            r5 = 0
        L_0x1102:
            if (r5 >= r4) goto L_0x1121
            r9 = r3[r5]
            java.lang.StringBuilder r6 = s.f.c(r6, r8)
            android.content.res.Resources r10 = r1.getResources()
            r11 = 2130903186(0x7f030092, float:1.7413183E38)
            java.lang.String[] r10 = r10.getStringArray(r11)
            r9 = r10[r9]
            r6.append(r9)
            java.lang.String r6 = r6.toString()
            r9 = 1
            int r5 = r5 + r9
            goto L_0x1102
        L_0x1121:
            java.lang.String r3 = r6.trim()
            r4 = r22
            java.lang.String r3 = r3.replaceAll(r8, r4)
            r14 = r109
            r14.setText(r3)
            r3 = 8
            if (r13 == r3) goto L_0x115a
            r5 = 2
            int r6 = r2.X(r5)
            r9 = r18[r13]
            boolean r6 = H0.H.j0(r6, r7, r9)
            r14 = r102
            if (r6 == 0) goto L_0x1150
            r6 = -65536(0xffffffffffff0000, float:NaN)
            r9 = 2131886984(0x7f120388, float:1.9408562E38)
            A.a.w(r1, r9, r14, r6)
            r10 = 2131886656(0x7f120240, float:1.9407897E38)
            r11 = 0
            goto L_0x1161
        L_0x1150:
            r6 = -65536(0xffffffffffff0000, float:NaN)
            r9 = 2131886984(0x7f120388, float:1.9408562E38)
            r10 = 2131886656(0x7f120240, float:1.9407897E38)
            r11 = 0
            goto L_0x115e
        L_0x115a:
            r14 = r102
            r5 = 2
            goto L_0x1150
        L_0x115e:
            A.a.w(r1, r10, r14, r11)
        L_0x1161:
            if (r13 == r3) goto L_0x1175
            int r3 = r2.X(r5)
            r12 = r18[r13]
            boolean r3 = r2.o0(r3, r7, r12)
            if (r3 == 0) goto L_0x1175
            r14 = r106
            A.a.w(r1, r9, r14, r6)
            goto L_0x117a
        L_0x1175:
            r14 = r106
            A.a.w(r1, r10, r14, r11)
        L_0x117a:
            int r3 = r2.X(r5)
            int[] r3 = r2.Y(r3)
            r5 = r21
            r9 = r5
            r6 = 0
        L_0x1186:
            int r10 = r3.length
            if (r6 >= r10) goto L_0x11ab
            r10 = r3[r6]
            if (r10 < 0) goto L_0x11a7
            java.lang.StringBuilder r5 = s.f.c(r5, r9)
            android.content.res.Resources r9 = r1.getResources()
            r10 = 2130903171(0x7f030083, float:1.7413152E38)
            java.lang.String[] r9 = r9.getStringArray(r10)
            r10 = r3[r6]
            r9 = r9[r10]
            r5.append(r9)
            java.lang.String r5 = r5.toString()
        L_0x11a7:
            r9 = 1
            int r6 = r6 + r9
            r9 = r4
            goto L_0x1186
        L_0x11ab:
            r14 = r110
            r14.setText(r5)
            r3 = 2
            int r3 = r2.X(r3)
            int[] r3 = r2.a0(r3)
            int r5 = r3.length
            r9 = r21
            r6 = 0
        L_0x11bd:
            if (r6 >= r5) goto L_0x11dc
            r10 = r3[r6]
            java.lang.StringBuilder r9 = s.f.c(r9, r8)
            android.content.res.Resources r11 = r1.getResources()
            r12 = 2130903186(0x7f030092, float:1.7413183E38)
            java.lang.String[] r11 = r11.getStringArray(r12)
            r10 = r11[r10]
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            r10 = 1
            int r6 = r6 + r10
            goto L_0x11bd
        L_0x11dc:
            java.lang.String r3 = r9.trim()
            java.lang.String r3 = r3.replaceAll(r8, r4)
            r14 = r111
            r14.setText(r3)
            r3 = 8
            if (r13 == r3) goto L_0x1213
            r5 = 3
            int r6 = r2.X(r5)
            r9 = r18[r13]
            boolean r6 = H0.H.j0(r6, r7, r9)
            r14 = r103
            if (r6 == 0) goto L_0x1209
            r6 = -65536(0xffffffffffff0000, float:NaN)
            r9 = 2131886984(0x7f120388, float:1.9408562E38)
            A.a.w(r1, r9, r14, r6)
            r10 = 0
            r11 = 2131886656(0x7f120240, float:1.9407897E38)
            goto L_0x121a
        L_0x1209:
            r6 = -65536(0xffffffffffff0000, float:NaN)
            r9 = 2131886984(0x7f120388, float:1.9408562E38)
            r10 = 0
            r11 = 2131886656(0x7f120240, float:1.9407897E38)
            goto L_0x1217
        L_0x1213:
            r14 = r103
            r5 = 3
            goto L_0x1209
        L_0x1217:
            A.a.w(r1, r11, r14, r10)
        L_0x121a:
            if (r13 == r3) goto L_0x122e
            int r3 = r2.X(r5)
            r12 = r18[r13]
            boolean r3 = r2.o0(r3, r7, r12)
            if (r3 == 0) goto L_0x122e
            r14 = r107
            A.a.w(r1, r9, r14, r6)
            goto L_0x1233
        L_0x122e:
            r14 = r107
            A.a.w(r1, r11, r14, r10)
        L_0x1233:
            int r3 = r2.X(r5)
            int[] r3 = r2.Y(r3)
            r6 = r10
            r5 = r21
            r7 = r5
        L_0x123f:
            int r9 = r3.length
            if (r6 >= r9) goto L_0x1269
            r9 = r3[r6]
            if (r9 < 0) goto L_0x1262
            java.lang.StringBuilder r5 = s.f.c(r5, r7)
            android.content.res.Resources r7 = r1.getResources()
            r9 = 2130903171(0x7f030083, float:1.7413152E38)
            java.lang.String[] r7 = r7.getStringArray(r9)
            r11 = r3[r6]
            r7 = r7[r11]
            r5.append(r7)
            java.lang.String r5 = r5.toString()
        L_0x1260:
            r7 = 1
            goto L_0x1266
        L_0x1262:
            r9 = 2130903171(0x7f030083, float:1.7413152E38)
            goto L_0x1260
        L_0x1266:
            int r6 = r6 + r7
            r7 = r4
            goto L_0x123f
        L_0x1269:
            r14 = r112
            r14.setText(r5)
            r3 = 3
            int r3 = r2.X(r3)
            int[] r2 = r2.a0(r3)
            int r3 = r2.length
            r5 = r21
        L_0x127a:
            if (r10 >= r3) goto L_0x1299
            r6 = r2[r10]
            java.lang.StringBuilder r5 = s.f.c(r5, r8)
            android.content.res.Resources r7 = r1.getResources()
            r9 = 2130903186(0x7f030092, float:1.7413183E38)
            java.lang.String[] r7 = r7.getStringArray(r9)
            r6 = r7[r6]
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r6 = 1
            int r10 = r10 + r6
            goto L_0x127a
        L_0x1299:
            java.lang.String r1 = r5.trim()
            java.lang.String r1 = r1.replaceAll(r8, r4)
            r14 = r113
            r14.setText(r1)
            r1 = r127
            r0.c(r1)
            return r1
        L_0x12ac:
            r1 = r2
            r0.a(r1)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: A0.o.g():android.view.View");
    }

    public double h(int i2, float f2) {
        int i3;
        C0003b bVar = (C0003b) this.f25c;
        int i4 = bVar.f737w;
        if (i2 > i4) {
            i3 = 18;
        } else if (i2 == i4) {
            i3 = 15;
        } else {
            bVar.getClass();
            if (i2 == 0) {
                i3 = 10;
            } else if (i2 == bVar.f738x) {
                i3 = 7;
            } else {
                i3 = 5;
            }
        }
        return ((double) (f2 * ((float) i3))) / 20.0d;
    }

    public int i(double d2) {
        double[] e2 = e();
        double d3 = d2 - e2[11];
        ((m) this.f28f).getClass();
        double I02 = m.I0(d3, 360);
        for (int i2 = 0; i2 < 12; i2++) {
            if (m.I0(e2[i2] - e2[11], 360) > I02) {
                return i2;
            }
        }
        return 11;
    }

    public void k() {
        double d2;
        int[] iArr = {26, 22, 18, 14, 10, 6, 2};
        int[] iArr2 = {10, 6, 2, 26, 22, 18, 14};
        N1 n12 = (N1) this.f27e;
        l lVar = n12.f542h;
        double d3 = lVar.f1315f;
        M1 m12 = (M1) this.f26d;
        double d4 = d3;
        N1 n13 = n12;
        M1 m13 = m12;
        H h2 = new H((Context) this.f24b, lVar, m12.f518f, m12.g, m12.f519h, m12.f520i);
        double R2 = h2.R();
        double S = h2.S();
        if (d4 < R2 || d4 >= S) {
            d2 = (((((double) iArr2[h2.c0()]) * (((h2.K() + 24.0d) - S) / 12.0d)) * 24.0d) / 60.0d) + S;
        } else {
            d2 = ((((double) (iArr[h2.c0()] * 24)) * ((S - R2) / 12.0d)) / 60.0d) + R2;
        }
        l lVar2 = new l(m13.f515c, m13.f514b, m13.f513a, 0.0d);
        if (d2 > 24.0d) {
            ((m) this.f28f).getClass();
            lVar2.i(m.I0(d2, 24));
            lVar2.j(lVar2.f1310a + 1.0d);
        } else {
            lVar2.i(d2);
        }
        n13.f536a = f(0, lVar2);
    }

    public double[] l(int i2, l lVar) {
        int i3;
        double[] dArr = new double[6];
        StringBuffer stringBuffer = new StringBuffer();
        m mVar = (m) this.f28f;
        int d02 = mVar.d0("EPHEMERIS");
        int i4 = d02 | 256;
        if (mVar.Q("SIDEREAL")) {
            i3 = 65792 | d02;
        } else {
            i3 = i4;
        }
        double d2 = (((M1) this.f26d).f519h / 24.0d) + lVar.f1310a;
        r rVar = ((N1) this.f27e).f543i;
        rVar.getClass();
        l.m(i3);
        rVar.p(l.b(d2) + d2, i2, i3, dArr, stringBuffer);
        return dArr;
    }

    public String toString() {
        switch (this.f23a) {
            case 1:
                StringBuilder sb = new StringBuilder();
                sb.append("FontRequest {mProviderAuthority: " + ((String) this.f24b) + ", mProviderPackage: " + ((String) this.f25c) + ", mQuery: " + ((String) this.f26d) + ", mCertificates:");
                int i2 = 0;
                while (true) {
                    List list = (List) this.f27e;
                    if (i2 < list.size()) {
                        sb.append(" [");
                        List list2 = (List) list.get(i2);
                        for (int i3 = 0; i3 < list2.size(); i3++) {
                            sb.append(" \"");
                            sb.append(Base64.encodeToString((byte[]) list2.get(i3), 0));
                            sb.append("\"");
                        }
                        sb.append(" ]");
                        i2++;
                    } else {
                        sb.append("}mCertificatesArray: 0");
                        return sb.toString();
                    }
                }
            case 5:
                String str = (String) this.f24b;
                String str2 = (String) this.f25c;
                int length = str2.length() + str.length() + 20;
                String str3 = (String) this.f26d;
                int length2 = str3.length() + length;
                String str4 = (String) this.f27e;
                int length3 = str4.length() + length2;
                String str5 = (String) this.f28f;
                StringBuilder sb2 = new StringBuilder(str5.length() + length3);
                sb2.append("VersionInfo(");
                sb2.append(str);
                sb2.append(':');
                sb2.append(str2);
                if (!"UNAVAILABLE".equals(str3)) {
                    sb2.append(':');
                    sb2.append(str3);
                }
                if (!"UNAVAILABLE".equals(str4)) {
                    sb2.append(':');
                    sb2.append(str4);
                }
                sb2.append(')');
                if (!"UNAVAILABLE".equals(str5)) {
                    sb2.append('@');
                    sb2.append(str5);
                }
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARNING: type inference failed for: r5v1, types: [H0.M1, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r6v0, types: [H0.N1, java.lang.Object] */
    public o(Context context, int i2, int i3, int i4, int i5, int i6, int i7, double d2, double d3, double d4, double d5) {
        r rVar;
        int i8;
        double d6;
        double d7;
        double D2;
        r rVar2;
        l lVar;
        Context context2 = context;
        this.f23a = 2;
        this.f25c = new C0003b(context2);
        ? obj = new Object();
        obj.f517e = false;
        this.f26d = obj;
        ? obj2 = new Object();
        obj2.f541f = new boolean[]{false, false, false, false, false, false, false};
        obj2.g = new boolean[]{false, false, false, false, false, false, false, true, true};
        this.f27e = obj2;
        m mVar = new m(context2);
        this.f28f = mVar;
        this.f24b = context2;
        obj.f513a = i2;
        int i9 = i3;
        obj.f514b = i9;
        int i10 = i4;
        obj.f515c = i10;
        obj2.f538c = new double[10];
        obj2.f539d = new double[9];
        obj2.f540e = new double[9];
        l lVar2 = new l(i10, i9, i2, (((double) i7) / 3600.0d) + (((double) i6) / 60.0d) + ((double) i5));
        obj2.f542h = lVar2;
        obj2.f543i = mVar.q0(lVar2);
        obj.f518f = d2;
        obj.g = d3;
        obj.f519h = d4;
        obj.f520i = d5;
        obj.f516d = mVar.d0("paddati");
        int d02 = mVar.d0("ayanamsa");
        float b02 = mVar.b0("customAyanaValue");
        mVar.T0(true);
        if (d02 == 300) {
            mVar.T0(false);
            l lVar3 = obj2.f542h;
            D2 = m.F(lVar3.f1314e, lVar3.f1313d, lVar3.f1312c, lVar3.f1315f);
            rVar2 = obj2.f543i;
            lVar = obj2.f542h;
        } else if (d02 == 301) {
            mVar.T0(false);
            l lVar4 = obj2.f542h;
            D2 = mVar.C(lVar4.f1314e, lVar4.f1313d, lVar4.f1312c, lVar4.f1315f);
            rVar2 = obj2.f543i;
            lVar = obj2.f542h;
        } else if (d02 == 302) {
            mVar.T0(false);
            l lVar5 = obj2.f542h;
            D2 = mVar.B(lVar5.f1314e, lVar5.f1313d, lVar5.f1312c, lVar5.f1315f);
            rVar2 = obj2.f543i;
            lVar = obj2.f542h;
        } else if (d02 == 303) {
            mVar.T0(false);
            l lVar6 = obj2.f542h;
            D2 = mVar.D(lVar6.f1314e, lVar6.f1313d, lVar6.f1312c, lVar6.f1315f);
            rVar2 = obj2.f543i;
            lVar = obj2.f542h;
        } else {
            if (d02 == 255) {
                mVar.T0(false);
                rVar = obj2.f543i;
                i8 = 255;
                d6 = obj2.f542h.f1310a;
                d7 = 0.0d;
            } else if (b02 != 0.0f) {
                obj2.f543i.v(d02, 0.0d, 0.0d);
                double r2 = obj2.f543i.r(obj2.f542h.f1310a);
                rVar = obj2.f543i;
                i8 = 511;
                d6 = obj2.f542h.f1310a;
                d7 = r2 + ((double) b02);
            } else {
                obj2.f543i.v(d02, 0.0d, 0.0d);
                return;
            }
            rVar.v(i8, d6, d7);
        }
        rVar = rVar2;
        i8 = 255;
        d6 = lVar.f1310a;
        d7 = D2;
        rVar.v(i8, d6, d7);
    }

    public o(Context context, i iVar) {
        this.f23a = 0;
        Context applicationContext = context.getApplicationContext();
        g.d(applicationContext, "context.applicationContext");
        g.e(iVar, "taskExecutor");
        a aVar = new a(applicationContext, iVar, 0);
        Context applicationContext2 = context.getApplicationContext();
        g.d(applicationContext2, "context.applicationContext");
        g.e(iVar, "taskExecutor");
        a aVar2 = new a(applicationContext2, iVar, 1);
        Context applicationContext3 = context.getApplicationContext();
        g.d(applicationContext3, "context.applicationContext");
        String str = l.f21a;
        g.e(iVar, "taskExecutor");
        Object kVar = Build.VERSION.SDK_INT >= 24 ? new k(applicationContext3, iVar) : new m(applicationContext3, iVar);
        Context applicationContext4 = context.getApplicationContext();
        g.d(applicationContext4, "context.applicationContext");
        g.e(iVar, "taskExecutor");
        a aVar3 = new a(applicationContext4, iVar, 2);
        g.e(iVar, "taskExecutor");
        this.f24b = context;
        this.f25c = aVar;
        this.f28f = aVar2;
        this.f26d = kVar;
        this.f27e = aVar3;
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [java.lang.Object, H0.P1] */
    public o(Context context, l lVar, double d2, double d3, double d4, double d5) {
        this.f23a = 3;
        this.f24b = context;
        this.f28f = lVar;
        m mVar = new m(context);
        this.f26d = mVar;
        this.f25c = new C0003b(context);
        ? obj = new Object();
        this.f27e = obj;
        obj.f561a = d2;
        obj.f562b = d3;
        obj.f563c = d4;
        obj.f564d = d5;
        obj.f565e = false;
        mVar.k0();
    }

    public o(String str, String str2, String str3, String str4) {
        this.f23a = 5;
        this.f24b = "org.apache.http.client";
        this.f25c = str == null ? "UNAVAILABLE" : str;
        this.f26d = str2 == null ? "UNAVAILABLE" : str2;
        this.f27e = str3 == null ? "UNAVAILABLE" : str3;
        this.f28f = str4 == null ? "UNAVAILABLE" : str4;
    }

    public o(String str, String str2, String str3, List list) {
        this.f23a = 1;
        str.getClass();
        this.f24b = str;
        str2.getClass();
        this.f25c = str2;
        this.f26d = str3;
        list.getClass();
        this.f27e = list;
        this.f28f = str + "-" + str2 + "-" + str3;
    }
}
