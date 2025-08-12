package h;

import C0.f;
import D.a;
import D.b;
import H0.C0016f0;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.vectordrawable.graphics.drawable.d;

/* renamed from: h.e  reason: case insensitive filesystem */
public final class C0336e extends Drawable implements Drawable.Callback {

    /* renamed from: B  reason: collision with root package name */
    public static final /* synthetic */ int f5044B = 0;

    /* renamed from: A  reason: collision with root package name */
    public boolean f5045A;

    /* renamed from: c  reason: collision with root package name */
    public C0333b f5046c;

    /* renamed from: d  reason: collision with root package name */
    public Rect f5047d;

    /* renamed from: f  reason: collision with root package name */
    public Drawable f5048f;
    public Drawable g;

    /* renamed from: i  reason: collision with root package name */
    public int f5049i = 255;

    /* renamed from: j  reason: collision with root package name */
    public boolean f5050j;

    /* renamed from: o  reason: collision with root package name */
    public int f5051o = -1;

    /* renamed from: p  reason: collision with root package name */
    public boolean f5052p;

    /* renamed from: q  reason: collision with root package name */
    public C0016f0 f5053q;

    /* renamed from: r  reason: collision with root package name */
    public long f5054r;

    /* renamed from: s  reason: collision with root package name */
    public long f5055s;

    /* renamed from: t  reason: collision with root package name */
    public d f5056t;

    /* renamed from: u  reason: collision with root package name */
    public C0333b f5057u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f5058v;

    /* renamed from: w  reason: collision with root package name */
    public C0333b f5059w;

    /* renamed from: x  reason: collision with root package name */
    public f f5060x;

    /* renamed from: y  reason: collision with root package name */
    public int f5061y = -1;

    /* renamed from: z  reason: collision with root package name */
    public int f5062z = -1;

    public C0336e(C0333b bVar, Resources resources) {
        i(new C0333b(bVar, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:93:0x0276, code lost:
        return r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static h.C0336e c(android.content.Context r20, android.content.res.Resources r21, android.content.res.XmlResourceParser r22, android.util.AttributeSet r23, android.content.res.Resources.Theme r24) {
        /*
            r0 = r20
            r1 = r21
            r2 = r22
            r3 = r23
            r4 = r24
            java.lang.String r5 = r22.getName()
            java.lang.String r6 = "animated-selector"
            boolean r6 = r5.equals(r6)
            if (r6 == 0) goto L_0x0277
            h.e r5 = new h.e
            r6 = 0
            r5.<init>(r6, r6)
            int[] r7 = i.C0341b.f5076a
            android.content.res.TypedArray r7 = B.b.f(r1, r4, r3, r7)
            r8 = 1
            boolean r9 = r7.getBoolean(r8, r8)
            r5.setVisible(r9, r8)
            h.b r9 = r5.f5059w
            int r10 = r9.f5018d
            int r11 = i.C0340a.b(r7)
            r10 = r10 | r11
            r9.f5018d = r10
            boolean r10 = r9.f5022i
            r11 = 2
            boolean r10 = r7.getBoolean(r11, r10)
            r9.f5022i = r10
            boolean r10 = r9.f5025l
            r12 = 3
            boolean r10 = r7.getBoolean(r12, r10)
            r9.f5025l = r10
            int r10 = r9.f5037y
            r13 = 4
            int r10 = r7.getInt(r13, r10)
            r9.f5037y = r10
            r10 = 5
            int r14 = r9.f5038z
            int r10 = r7.getInt(r10, r14)
            r9.f5038z = r10
            boolean r9 = r9.f5035w
            r10 = 0
            boolean r9 = r7.getBoolean(r10, r9)
            r5.setDither(r9)
            h.b r9 = r5.f5046c
            if (r1 == 0) goto L_0x007e
            r9.f5016b = r1
            android.util.DisplayMetrics r14 = r21.getDisplayMetrics()
            int r14 = r14.densityDpi
            if (r14 != 0) goto L_0x0073
            r14 = 160(0xa0, float:2.24E-43)
        L_0x0073:
            int r15 = r9.f5017c
            r9.f5017c = r14
            if (r15 == r14) goto L_0x0081
            r9.f5026m = r10
            r9.f5023j = r10
            goto L_0x0081
        L_0x007e:
            r9.getClass()
        L_0x0081:
            r7.recycle()
            int r7 = r22.getDepth()
            int r7 = r7 + r8
        L_0x0089:
            int r9 = r22.next()
            if (r9 == r8) goto L_0x026f
            int r14 = r22.getDepth()
            if (r14 >= r7) goto L_0x0097
            if (r9 == r12) goto L_0x026f
        L_0x0097:
            if (r9 == r11) goto L_0x009a
            goto L_0x0089
        L_0x009a:
            if (r14 <= r7) goto L_0x009d
            goto L_0x0089
        L_0x009d:
            java.lang.String r9 = r22.getName()
            java.lang.String r14 = "item"
            boolean r9 = r9.equals(r14)
            r14 = -1
            if (r9 == 0) goto L_0x016e
            int[] r9 = i.C0341b.f5077b
            android.content.res.TypedArray r9 = B.b.f(r1, r4, r3, r9)
            int r15 = r9.getResourceId(r10, r10)
            int r14 = r9.getResourceId(r8, r14)
            if (r14 <= 0) goto L_0x00c3
            androidx.appcompat.widget.a1 r6 = androidx.appcompat.widget.C0087a1.d()
            android.graphics.drawable.Drawable r6 = r6.f(r0, r14)
            goto L_0x00c4
        L_0x00c3:
            r6 = 0
        L_0x00c4:
            r9.recycle()
            int r9 = r23.getAttributeCount()
            int[] r14 = new int[r9]
            r8 = r10
            r12 = r8
        L_0x00cf:
            if (r12 >= r9) goto L_0x00f3
            int r11 = r3.getAttributeNameResource(r12)
            if (r11 == 0) goto L_0x00ee
            r13 = 16842960(0x10100d0, float:2.369414E-38)
            if (r11 == r13) goto L_0x00ee
            r13 = 16843161(0x1010199, float:2.3694704E-38)
            if (r11 == r13) goto L_0x00ee
            int r13 = r8 + 1
            boolean r16 = r3.getAttributeBooleanValue(r12, r10)
            if (r16 == 0) goto L_0x00ea
            goto L_0x00eb
        L_0x00ea:
            int r11 = -r11
        L_0x00eb:
            r14[r8] = r11
            r8 = r13
        L_0x00ee:
            int r12 = r12 + 1
            r11 = 2
            r13 = 4
            goto L_0x00cf
        L_0x00f3:
            int[] r8 = android.util.StateSet.trimStateSet(r14, r8)
            java.lang.String r9 = ": <item> tag requires a 'drawable' attribute or child tag defining a drawable"
            if (r6 != 0) goto L_0x0139
        L_0x00fb:
            int r6 = r22.next()
            r11 = 4
            if (r6 != r11) goto L_0x0103
            goto L_0x00fb
        L_0x0103:
            r11 = 2
            if (r6 != r11) goto L_0x0120
            java.lang.String r6 = r22.getName()
            java.lang.String r11 = "vector"
            boolean r6 = r6.equals(r11)
            if (r6 == 0) goto L_0x011b
            androidx.vectordrawable.graphics.drawable.t r6 = new androidx.vectordrawable.graphics.drawable.t
            r6.<init>()
            r6.inflate(r1, r2, r3, r4)
            goto L_0x0139
        L_0x011b:
            android.graphics.drawable.Drawable r6 = i.C0340a.a(r21, r22, r23, r24)
            goto L_0x0139
        L_0x0120:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r22.getPositionDescription()
            r1.append(r2)
            r1.append(r9)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0139:
            if (r6 == 0) goto L_0x0155
            h.b r9 = r5.f5059w
            int r6 = r9.a(r6)
            int[][] r11 = r9.f5012H
            r11[r6] = r8
            p.l r8 = r9.f5014J
            java.lang.Integer r9 = java.lang.Integer.valueOf(r15)
            r8.s(r6, r9)
        L_0x014e:
            r6 = 0
            r8 = 1
        L_0x0150:
            r11 = 2
            r12 = 3
            r13 = 4
            goto L_0x0089
        L_0x0155:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r22.getPositionDescription()
            r1.append(r2)
            r1.append(r9)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x016e:
            java.lang.String r6 = r22.getName()
            java.lang.String r8 = "transition"
            boolean r6 = r6.equals(r8)
            if (r6 == 0) goto L_0x0267
            int[] r6 = i.C0341b.f5078c
            android.content.res.TypedArray r6 = B.b.f(r1, r4, r3, r6)
            r8 = 2
            int r9 = r6.getResourceId(r8, r14)
            r8 = 1
            int r11 = r6.getResourceId(r8, r14)
            int r12 = r6.getResourceId(r10, r14)
            if (r12 <= 0) goto L_0x019a
            androidx.appcompat.widget.a1 r13 = androidx.appcompat.widget.C0087a1.d()
            android.graphics.drawable.Drawable r12 = r13.f(r0, r12)
        L_0x0198:
            r13 = 3
            goto L_0x019c
        L_0x019a:
            r12 = 0
            goto L_0x0198
        L_0x019c:
            boolean r15 = r6.getBoolean(r13, r10)
            r6.recycle()
            java.lang.String r6 = ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable"
            if (r12 != 0) goto L_0x01e6
        L_0x01a7:
            int r12 = r22.next()
            r8 = 4
            if (r12 != r8) goto L_0x01b0
            r8 = 1
            goto L_0x01a7
        L_0x01b0:
            r8 = 2
            if (r12 != r8) goto L_0x01cd
            java.lang.String r12 = r22.getName()
            java.lang.String r8 = "animated-vector"
            boolean r8 = r12.equals(r8)
            if (r8 == 0) goto L_0x01c8
            androidx.vectordrawable.graphics.drawable.h r12 = new androidx.vectordrawable.graphics.drawable.h
            r12.<init>(r0)
            r12.inflate(r1, r2, r3, r4)
            goto L_0x01e6
        L_0x01c8:
            android.graphics.drawable.Drawable r12 = i.C0340a.a(r21, r22, r23, r24)
            goto L_0x01e6
        L_0x01cd:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r22.getPositionDescription()
            r1.append(r2)
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x01e6:
            if (r12 == 0) goto L_0x024e
            if (r9 == r14) goto L_0x0233
            if (r11 == r14) goto L_0x0233
            h.b r6 = r5.f5059w
            int r8 = r6.a(r12)
            long r13 = (long) r9
            r9 = 32
            long r16 = r13 << r9
            long r11 = (long) r11
            long r9 = r16 | r11
            if (r15 == 0) goto L_0x0202
            r16 = 8589934592(0x200000000, double:4.243991582E-314)
            goto L_0x0204
        L_0x0202:
            r16 = 0
        L_0x0204:
            p.h r0 = r6.f5013I
            long r1 = (long) r8
            long r18 = r1 | r16
            java.lang.Long r8 = java.lang.Long.valueOf(r18)
            r0.b(r8, r9)
            if (r15 == 0) goto L_0x0228
            r0 = 32
            long r8 = r11 << r0
            long r8 = r8 | r13
            p.h r0 = r6.f5013I
            r10 = 4294967296(0x100000000, double:2.121995791E-314)
            long r1 = r1 | r10
            long r1 = r1 | r16
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r0.b(r1, r8)
        L_0x0228:
            r0 = r20
            r1 = r21
            r2 = r22
            r6 = 0
            r8 = 1
            r10 = 0
            goto L_0x0150
        L_0x0233:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r22.getPositionDescription()
            r1.append(r2)
            java.lang.String r2 = ": <transition> tag requires 'fromId' & 'toId' attributes"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x024e:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r22.getPositionDescription()
            r1.append(r2)
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0267:
            r0 = r20
            r1 = r21
            r2 = r22
            goto L_0x014e
        L_0x026f:
            int[] r0 = r5.getState()
            r5.onStateChange(r0)
            return r5
        L_0x0277:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r22.getPositionDescription()
            r1.append(r2)
            java.lang.String r2 = ": invalid animated-selector tag "
            r1.append(r2)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: h.C0336e.c(android.content.Context, android.content.res.Resources, android.content.res.XmlResourceParser, android.util.AttributeSet, android.content.res.Resources$Theme):h.e");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0062 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:24:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(boolean r14) {
        /*
            r13 = this;
            r0 = 1
            r13.f5050j = r0
            long r1 = android.os.SystemClock.uptimeMillis()
            android.graphics.drawable.Drawable r3 = r13.f5048f
            r4 = 255(0xff, double:1.26E-321)
            r6 = 0
            r8 = 0
            if (r3 == 0) goto L_0x001f
            long r9 = r13.f5054r
            int r11 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r11 == 0) goto L_0x0036
            int r11 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r11 > 0) goto L_0x0022
            int r9 = r13.f5049i
            r3.setAlpha(r9)
        L_0x001f:
            r13.f5054r = r6
            goto L_0x0036
        L_0x0022:
            long r9 = r9 - r1
            long r9 = r9 * r4
            int r9 = (int) r9
            h.b r10 = r13.f5046c
            int r10 = r10.f5037y
            int r9 = r9 / r10
            int r9 = 255 - r9
            int r10 = r13.f5049i
            int r9 = r9 * r10
            int r9 = r9 / 255
            r3.setAlpha(r9)
            r3 = r0
            goto L_0x0037
        L_0x0036:
            r3 = r8
        L_0x0037:
            android.graphics.drawable.Drawable r9 = r13.g
            if (r9 == 0) goto L_0x004b
            long r10 = r13.f5055s
            int r12 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r12 == 0) goto L_0x005f
            int r12 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r12 > 0) goto L_0x004e
            r9.setVisible(r8, r8)
            r0 = 0
            r13.g = r0
        L_0x004b:
            r13.f5055s = r6
            goto L_0x005f
        L_0x004e:
            long r10 = r10 - r1
            long r10 = r10 * r4
            int r3 = (int) r10
            h.b r4 = r13.f5046c
            int r4 = r4.f5038z
            int r3 = r3 / r4
            int r4 = r13.f5049i
            int r3 = r3 * r4
            int r3 = r3 / 255
            r9.setAlpha(r3)
            goto L_0x0060
        L_0x005f:
            r0 = r3
        L_0x0060:
            if (r14 == 0) goto L_0x006c
            if (r0 == 0) goto L_0x006c
            H0.f0 r14 = r13.f5053q
            r3 = 16
            long r1 = r1 + r3
            r13.scheduleSelf(r14, r1)
        L_0x006c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: h.C0336e.a(boolean):void");
    }

    public final void applyTheme(Resources.Theme theme) {
        b(theme);
        onStateChange(getState());
    }

    public final void b(Resources.Theme theme) {
        C0333b bVar = this.f5046c;
        if (theme != null) {
            bVar.c();
            int i2 = bVar.f5021h;
            Drawable[] drawableArr = bVar.g;
            for (int i3 = 0; i3 < i2; i3++) {
                Drawable drawable = drawableArr[i3];
                if (drawable != null && a.b(drawable)) {
                    a.a(drawableArr[i3], theme);
                    bVar.f5019e |= drawableArr[i3].getChangingConfigurations();
                }
            }
            Resources resources = theme.getResources();
            if (resources != null) {
                bVar.f5016b = resources;
                int i4 = resources.getDisplayMetrics().densityDpi;
                if (i4 == 0) {
                    i4 = 160;
                }
                int i5 = bVar.f5017c;
                bVar.f5017c = i4;
                if (i5 != i4) {
                    bVar.f5026m = false;
                    bVar.f5023j = false;
                    return;
                }
                return;
            }
            return;
        }
        bVar.getClass();
    }

    public final boolean canApplyTheme() {
        return this.f5046c.canApplyTheme();
    }

    public final void d(Drawable drawable) {
        if (this.f5056t == null) {
            this.f5056t = new d();
        }
        d dVar = this.f5056t;
        dVar.f3881d = drawable.getCallback();
        drawable.setCallback(dVar);
        try {
            if (this.f5046c.f5037y <= 0 && this.f5050j) {
                drawable.setAlpha(this.f5049i);
            }
            C0333b bVar = this.f5046c;
            if (bVar.f5008C) {
                drawable.setColorFilter(bVar.f5007B);
            } else {
                if (bVar.F) {
                    a.h(drawable, bVar.f5009D);
                }
                C0333b bVar2 = this.f5046c;
                if (bVar2.f5011G) {
                    a.i(drawable, bVar2.f5010E);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f5046c.f5035w);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            b.b(drawable, b.a(this));
            drawable.setAutoMirrored(this.f5046c.f5006A);
            Rect rect = this.f5047d;
            if (rect != null) {
                a.f(drawable, rect.left, rect.top, rect.right, rect.bottom);
            }
            d dVar2 = this.f5056t;
            dVar2.f3881d = null;
            drawable.setCallback((Drawable.Callback) dVar2.f3881d);
        } catch (Throwable th) {
            d dVar3 = this.f5056t;
            dVar3.f3881d = null;
            drawable.setCallback((Drawable.Callback) dVar3.f3881d);
            throw th;
        }
    }

    public final void draw(Canvas canvas) {
        Drawable drawable = this.f5048f;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.g;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    public final void e() {
        boolean z2;
        Drawable drawable = this.g;
        boolean z3 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.g = null;
            z2 = true;
        } else {
            z2 = false;
        }
        Drawable drawable2 = this.f5048f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f5050j) {
                this.f5048f.setAlpha(this.f5049i);
            }
        }
        if (this.f5055s != 0) {
            this.f5055s = 0;
        } else {
            z3 = z2;
        }
        if (this.f5054r != 0) {
            this.f5054r = 0;
        } else if (!z3) {
            return;
        }
        invalidateSelf();
    }

    public final Drawable f() {
        if (!this.f5052p && super.mutate() == this) {
            C0333b bVar = new C0333b(this.f5059w, this, (Resources) null);
            bVar.f5013I = bVar.f5013I.clone();
            bVar.f5014J = bVar.f5014J.clone();
            i(bVar);
            this.f5052p = true;
        }
        return this;
    }

    public final Drawable g() {
        if (!this.f5058v) {
            f();
            C0333b bVar = this.f5057u;
            bVar.f5013I = bVar.f5013I.clone();
            bVar.f5014J = bVar.f5014J.clone();
            this.f5058v = true;
        }
        return this;
    }

    public final int getAlpha() {
        return this.f5049i;
    }

    public final int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f5046c.getChangingConfigurations();
    }

    public final Drawable.ConstantState getConstantState() {
        C0333b bVar = this.f5046c;
        if (!bVar.f5033u) {
            bVar.c();
            bVar.f5033u = true;
            int i2 = bVar.f5021h;
            Drawable[] drawableArr = bVar.g;
            for (int i3 = 0; i3 < i2; i3++) {
                if (drawableArr[i3].getConstantState() == null) {
                    bVar.f5034v = false;
                    return null;
                }
            }
            bVar.f5034v = true;
        } else if (!bVar.f5034v) {
            return null;
        }
        this.f5046c.f5018d = getChangingConfigurations();
        return this.f5046c;
    }

    public final Drawable getCurrent() {
        return this.f5048f;
    }

    public final void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f5047d;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    public final int getIntrinsicHeight() {
        C0333b bVar = this.f5046c;
        if (bVar.f5025l) {
            if (!bVar.f5026m) {
                bVar.b();
            }
            return bVar.f5027o;
        }
        Drawable drawable = this.f5048f;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    public final int getIntrinsicWidth() {
        C0333b bVar = this.f5046c;
        if (bVar.f5025l) {
            if (!bVar.f5026m) {
                bVar.b();
            }
            return bVar.n;
        }
        Drawable drawable = this.f5048f;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    public final int getMinimumHeight() {
        C0333b bVar = this.f5046c;
        if (bVar.f5025l) {
            if (!bVar.f5026m) {
                bVar.b();
            }
            return bVar.f5029q;
        }
        Drawable drawable = this.f5048f;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    public final int getMinimumWidth() {
        C0333b bVar = this.f5046c;
        if (bVar.f5025l) {
            if (!bVar.f5026m) {
                bVar.b();
            }
            return bVar.f5028p;
        }
        Drawable drawable = this.f5048f;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    public final int getOpacity() {
        Drawable drawable = this.f5048f;
        int i2 = -2;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        C0333b bVar = this.f5046c;
        if (bVar.f5030r) {
            return bVar.f5031s;
        }
        bVar.c();
        int i3 = bVar.f5021h;
        Drawable[] drawableArr = bVar.g;
        if (i3 > 0) {
            i2 = drawableArr[0].getOpacity();
        }
        for (int i4 = 1; i4 < i3; i4++) {
            i2 = Drawable.resolveOpacity(i2, drawableArr[i4].getOpacity());
        }
        bVar.f5031s = i2;
        bVar.f5030r = true;
        return i2;
    }

    public final void getOutline(Outline outline) {
        Drawable drawable = this.f5048f;
        if (drawable != null) {
            drawable.getOutline(outline);
        }
    }

    public final boolean getPadding(Rect rect) {
        C0333b bVar = this.f5046c;
        boolean z2 = false;
        Rect rect2 = null;
        if (!bVar.f5022i) {
            Rect rect3 = bVar.f5024k;
            if (rect3 != null || bVar.f5023j) {
                rect2 = rect3;
            } else {
                bVar.c();
                Rect rect4 = new Rect();
                int i2 = bVar.f5021h;
                Drawable[] drawableArr = bVar.g;
                for (int i3 = 0; i3 < i2; i3++) {
                    if (drawableArr[i3].getPadding(rect4)) {
                        if (rect2 == null) {
                            rect2 = new Rect(0, 0, 0, 0);
                        }
                        int i4 = rect4.left;
                        if (i4 > rect2.left) {
                            rect2.left = i4;
                        }
                        int i5 = rect4.top;
                        if (i5 > rect2.top) {
                            rect2.top = i5;
                        }
                        int i6 = rect4.right;
                        if (i6 > rect2.right) {
                            rect2.right = i6;
                        }
                        int i7 = rect4.bottom;
                        if (i7 > rect2.bottom) {
                            rect2.bottom = i7;
                        }
                    }
                }
                bVar.f5023j = true;
                bVar.f5024k = rect2;
            }
        }
        if (rect2 != null) {
            rect.set(rect2);
            if ((rect2.left | rect2.top | rect2.bottom | rect2.right) != 0) {
                z2 = true;
            }
        } else {
            Drawable drawable = this.f5048f;
            if (drawable != null) {
                z2 = drawable.getPadding(rect);
            } else {
                z2 = super.getPadding(rect);
            }
        }
        if (this.f5046c.f5006A && b.a(this) == 1) {
            int i8 = rect.left;
            rect.left = rect.right;
            rect.right = i8;
        }
        return z2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0074  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean h(int r10) {
        /*
            r9 = this;
            int r0 = r9.f5051o
            r1 = 0
            if (r10 != r0) goto L_0x0006
            return r1
        L_0x0006:
            long r2 = android.os.SystemClock.uptimeMillis()
            h.b r0 = r9.f5046c
            int r0 = r0.f5038z
            r4 = 0
            r5 = 0
            if (r0 <= 0) goto L_0x002e
            android.graphics.drawable.Drawable r0 = r9.g
            if (r0 == 0) goto L_0x001a
            r0.setVisible(r1, r1)
        L_0x001a:
            android.graphics.drawable.Drawable r0 = r9.f5048f
            if (r0 == 0) goto L_0x0029
            r9.g = r0
            h.b r0 = r9.f5046c
            int r0 = r0.f5038z
            long r0 = (long) r0
            long r0 = r0 + r2
            r9.f5055s = r0
            goto L_0x0035
        L_0x0029:
            r9.g = r4
            r9.f5055s = r5
            goto L_0x0035
        L_0x002e:
            android.graphics.drawable.Drawable r0 = r9.f5048f
            if (r0 == 0) goto L_0x0035
            r0.setVisible(r1, r1)
        L_0x0035:
            if (r10 < 0) goto L_0x0055
            h.b r0 = r9.f5046c
            int r1 = r0.f5021h
            if (r10 >= r1) goto L_0x0055
            android.graphics.drawable.Drawable r0 = r0.d(r10)
            r9.f5048f = r0
            r9.f5051o = r10
            if (r0 == 0) goto L_0x005a
            h.b r10 = r9.f5046c
            int r10 = r10.f5037y
            if (r10 <= 0) goto L_0x0051
            long r7 = (long) r10
            long r2 = r2 + r7
            r9.f5054r = r2
        L_0x0051:
            r9.d(r0)
            goto L_0x005a
        L_0x0055:
            r9.f5048f = r4
            r10 = -1
            r9.f5051o = r10
        L_0x005a:
            long r0 = r9.f5054r
            int r10 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            r0 = 1
            if (r10 != 0) goto L_0x0067
            long r1 = r9.f5055s
            int r10 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r10 == 0) goto L_0x007a
        L_0x0067:
            H0.f0 r10 = r9.f5053q
            if (r10 != 0) goto L_0x0074
            H0.f0 r10 = new H0.f0
            r1 = 7
            r10.<init>(r9, r1)
            r9.f5053q = r10
            goto L_0x0077
        L_0x0074:
            r9.unscheduleSelf(r10)
        L_0x0077:
            r9.a(r0)
        L_0x007a:
            r9.invalidateSelf()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: h.C0336e.h(int):boolean");
    }

    public final void i(C0333b bVar) {
        this.f5046c = bVar;
        int i2 = this.f5051o;
        if (i2 >= 0) {
            Drawable d2 = bVar.d(i2);
            this.f5048f = d2;
            if (d2 != null) {
                d(d2);
            }
        }
        this.g = null;
        this.f5057u = bVar;
        this.f5059w = bVar;
    }

    public final void invalidateDrawable(Drawable drawable) {
        C0333b bVar = this.f5046c;
        if (bVar != null) {
            bVar.f5030r = false;
            bVar.f5032t = false;
        }
        if (drawable == this.f5048f && getCallback() != null) {
            getCallback().invalidateDrawable(this);
        }
    }

    public final boolean isAutoMirrored() {
        return this.f5046c.f5006A;
    }

    public final boolean isStateful() {
        return true;
    }

    public final boolean j(boolean z2, boolean z3) {
        boolean visible = super.setVisible(z2, z3);
        Drawable drawable = this.g;
        if (drawable != null) {
            drawable.setVisible(z2, z3);
        }
        Drawable drawable2 = this.f5048f;
        if (drawable2 != null) {
            drawable2.setVisible(z2, z3);
        }
        return visible;
    }

    public final void jumpToCurrentState() {
        e();
        f fVar = this.f5060x;
        if (fVar != null) {
            fVar.B();
            this.f5060x = null;
            h(this.f5061y);
            this.f5061y = -1;
            this.f5062z = -1;
        }
    }

    public final Drawable mutate() {
        if (!this.f5045A) {
            g();
            C0333b bVar = this.f5059w;
            bVar.f5013I = bVar.f5013I.clone();
            bVar.f5014J = bVar.f5014J.clone();
            this.f5045A = true;
        }
        return this;
    }

    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.g;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f5048f;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    public final boolean onLayoutDirectionChanged(int i2) {
        C0333b bVar = this.f5046c;
        int i3 = this.f5051o;
        int i4 = bVar.f5021h;
        Drawable[] drawableArr = bVar.g;
        boolean z2 = false;
        for (int i5 = 0; i5 < i4; i5++) {
            Drawable drawable = drawableArr[i5];
            if (drawable != null) {
                boolean b3 = b.b(drawable, i2);
                if (i5 == i3) {
                    z2 = b3;
                }
            }
        }
        bVar.f5036x = i2;
        return z2;
    }

    public final boolean onLevelChange(int i2) {
        Drawable drawable = this.g;
        if (drawable != null) {
            return drawable.setLevel(i2);
        }
        Drawable drawable2 = this.f5048f;
        if (drawable2 != null) {
            return drawable2.setLevel(i2);
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00d1, code lost:
        if (h(r1) != false) goto L_0x00d3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onStateChange(int[] r15) {
        /*
            r14 = this;
            h.b r0 = r14.f5059w
            int r1 = r0.f(r15)
            if (r1 < 0) goto L_0x0009
            goto L_0x000f
        L_0x0009:
            int[] r1 = android.util.StateSet.WILD_CARD
            int r1 = r0.f(r1)
        L_0x000f:
            int r0 = r14.f5051o
            r2 = 0
            if (r1 == r0) goto L_0x00d4
            C0.f r3 = r14.f5060x
            r4 = 1
            if (r3 == 0) goto L_0x0039
            int r0 = r14.f5061y
            if (r1 != r0) goto L_0x001f
            goto L_0x00d3
        L_0x001f:
            int r0 = r14.f5062z
            if (r1 != r0) goto L_0x0034
            boolean r0 = r3.g()
            if (r0 == 0) goto L_0x0034
            r3.z()
            int r0 = r14.f5062z
            r14.f5061y = r0
            r14.f5062z = r1
            goto L_0x00d3
        L_0x0034:
            int r0 = r14.f5061y
            r3.B()
        L_0x0039:
            r3 = 0
            r14.f5060x = r3
            r3 = -1
            r14.f5062z = r3
            r14.f5061y = r3
            h.b r3 = r14.f5059w
            int r5 = r3.e(r0)
            int r6 = r3.e(r1)
            if (r6 == 0) goto L_0x00cd
            if (r5 != 0) goto L_0x0051
            goto L_0x00cd
        L_0x0051:
            long r7 = (long) r5
            r5 = 32
            long r7 = r7 << r5
            long r5 = (long) r6
            long r5 = r5 | r7
            p.h r7 = r3.f5013I
            java.lang.Object r7 = r7.s(r5)
            java.lang.Long r7 = (java.lang.Long) r7
            long r7 = r7.longValue()
            int r7 = (int) r7
            if (r7 >= 0) goto L_0x0067
            goto L_0x00cd
        L_0x0067:
            p.h r8 = r3.f5013I
            java.lang.Object r8 = r8.s(r5)
            java.lang.Long r8 = (java.lang.Long) r8
            long r8 = r8.longValue()
            r10 = 8589934592(0x200000000, double:4.243991582E-314)
            long r8 = r8 & r10
            r10 = 0
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L_0x0081
            r8 = r4
            goto L_0x0082
        L_0x0081:
            r8 = r2
        L_0x0082:
            r14.h(r7)
            android.graphics.drawable.Drawable r7 = r14.f5048f
            boolean r9 = r7 instanceof android.graphics.drawable.AnimationDrawable
            if (r9 == 0) goto L_0x00aa
            p.h r3 = r3.f5013I
            java.lang.Object r3 = r3.s(r5)
            java.lang.Long r3 = (java.lang.Long) r3
            long r5 = r3.longValue()
            r12 = 4294967296(0x100000000, double:2.121995791E-314)
            long r5 = r5 & r12
            int r3 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r3 == 0) goto L_0x00a2
            r2 = r4
        L_0x00a2:
            h.c r3 = new h.c
            android.graphics.drawable.AnimationDrawable r7 = (android.graphics.drawable.AnimationDrawable) r7
            r3.<init>(r7, r2, r8)
            goto L_0x00c3
        L_0x00aa:
            boolean r3 = r7 instanceof androidx.vectordrawable.graphics.drawable.h
            if (r3 == 0) goto L_0x00b7
            h.a r3 = new h.a
            androidx.vectordrawable.graphics.drawable.h r7 = (androidx.vectordrawable.graphics.drawable.h) r7
            r2 = 1
            r3.<init>(r7, r2)
            goto L_0x00c3
        L_0x00b7:
            boolean r3 = r7 instanceof android.graphics.drawable.Animatable
            if (r3 == 0) goto L_0x00cd
            h.a r3 = new h.a
            android.graphics.drawable.Animatable r7 = (android.graphics.drawable.Animatable) r7
            r2 = 0
            r3.<init>(r7, r2)
        L_0x00c3:
            r3.A()
            r14.f5060x = r3
            r14.f5062z = r0
            r14.f5061y = r1
            goto L_0x00d3
        L_0x00cd:
            boolean r0 = r14.h(r1)
            if (r0 == 0) goto L_0x00d4
        L_0x00d3:
            r2 = r4
        L_0x00d4:
            android.graphics.drawable.Drawable r0 = r14.f5048f
            if (r0 == 0) goto L_0x00dd
            boolean r15 = r0.setState(r15)
            r2 = r2 | r15
        L_0x00dd:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: h.C0336e.onStateChange(int[]):boolean");
    }

    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j2) {
        if (drawable == this.f5048f && getCallback() != null) {
            getCallback().scheduleDrawable(this, runnable, j2);
        }
    }

    public final void setAlpha(int i2) {
        if (!this.f5050j || this.f5049i != i2) {
            this.f5050j = true;
            this.f5049i = i2;
            Drawable drawable = this.f5048f;
            if (drawable == null) {
                return;
            }
            if (this.f5054r == 0) {
                drawable.setAlpha(i2);
            } else {
                a(false);
            }
        }
    }

    public final void setAutoMirrored(boolean z2) {
        C0333b bVar = this.f5046c;
        if (bVar.f5006A != z2) {
            bVar.f5006A = z2;
            Drawable drawable = this.f5048f;
            if (drawable != null) {
                drawable.setAutoMirrored(z2);
            }
        }
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        C0333b bVar = this.f5046c;
        bVar.f5008C = true;
        if (bVar.f5007B != colorFilter) {
            bVar.f5007B = colorFilter;
            Drawable drawable = this.f5048f;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    public final void setDither(boolean z2) {
        C0333b bVar = this.f5046c;
        if (bVar.f5035w != z2) {
            bVar.f5035w = z2;
            Drawable drawable = this.f5048f;
            if (drawable != null) {
                drawable.setDither(z2);
            }
        }
    }

    public final void setHotspot(float f2, float f3) {
        Drawable drawable = this.f5048f;
        if (drawable != null) {
            a.e(drawable, f2, f3);
        }
    }

    public final void setHotspotBounds(int i2, int i3, int i4, int i5) {
        Rect rect = this.f5047d;
        if (rect == null) {
            this.f5047d = new Rect(i2, i3, i4, i5);
        } else {
            rect.set(i2, i3, i4, i5);
        }
        Drawable drawable = this.f5048f;
        if (drawable != null) {
            a.f(drawable, i2, i3, i4, i5);
        }
    }

    public final void setTint(int i2) {
        setTintList(ColorStateList.valueOf(i2));
    }

    public final void setTintList(ColorStateList colorStateList) {
        C0333b bVar = this.f5046c;
        bVar.F = true;
        if (bVar.f5009D != colorStateList) {
            bVar.f5009D = colorStateList;
            android.support.v4.media.session.b.A(this.f5048f, colorStateList);
        }
    }

    public final void setTintMode(PorterDuff.Mode mode) {
        C0333b bVar = this.f5046c;
        bVar.f5011G = true;
        if (bVar.f5010E != mode) {
            bVar.f5010E = mode;
            android.support.v4.media.session.b.B(this.f5048f, mode);
        }
    }

    public final boolean setVisible(boolean z2, boolean z3) {
        boolean j2 = j(z2, z3);
        f fVar = this.f5060x;
        if (fVar != null && (j2 || z3)) {
            if (z2) {
                fVar.A();
            } else {
                jumpToCurrentState();
            }
        }
        return j2;
    }

    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable == this.f5048f && getCallback() != null) {
            getCallback().unscheduleDrawable(this, runnable);
        }
    }
}
