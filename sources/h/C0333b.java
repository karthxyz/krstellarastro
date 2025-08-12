package h;

import D.a;
import D.b;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.StateSet;
import p.C0381h;
import p.C0382i;
import p.C0385l;
import q.C0387a;

/* renamed from: h.b  reason: case insensitive filesystem */
public final class C0333b extends Drawable.ConstantState {

    /* renamed from: A  reason: collision with root package name */
    public boolean f5006A;

    /* renamed from: B  reason: collision with root package name */
    public ColorFilter f5007B;

    /* renamed from: C  reason: collision with root package name */
    public boolean f5008C;

    /* renamed from: D  reason: collision with root package name */
    public ColorStateList f5009D;

    /* renamed from: E  reason: collision with root package name */
    public PorterDuff.Mode f5010E;
    public boolean F;

    /* renamed from: G  reason: collision with root package name */
    public boolean f5011G;

    /* renamed from: H  reason: collision with root package name */
    public int[][] f5012H;

    /* renamed from: I  reason: collision with root package name */
    public C0381h f5013I;

    /* renamed from: J  reason: collision with root package name */
    public C0385l f5014J;

    /* renamed from: a  reason: collision with root package name */
    public final C0336e f5015a;

    /* renamed from: b  reason: collision with root package name */
    public Resources f5016b;

    /* renamed from: c  reason: collision with root package name */
    public int f5017c;

    /* renamed from: d  reason: collision with root package name */
    public int f5018d;

    /* renamed from: e  reason: collision with root package name */
    public int f5019e;

    /* renamed from: f  reason: collision with root package name */
    public SparseArray f5020f;
    public Drawable[] g;

    /* renamed from: h  reason: collision with root package name */
    public int f5021h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f5022i = false;

    /* renamed from: j  reason: collision with root package name */
    public boolean f5023j;

    /* renamed from: k  reason: collision with root package name */
    public Rect f5024k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f5025l = false;

    /* renamed from: m  reason: collision with root package name */
    public boolean f5026m;
    public int n;

    /* renamed from: o  reason: collision with root package name */
    public int f5027o;

    /* renamed from: p  reason: collision with root package name */
    public int f5028p;

    /* renamed from: q  reason: collision with root package name */
    public int f5029q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f5030r;

    /* renamed from: s  reason: collision with root package name */
    public int f5031s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f5032t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f5033u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f5034v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f5035w = true;

    /* renamed from: x  reason: collision with root package name */
    public int f5036x;

    /* renamed from: y  reason: collision with root package name */
    public int f5037y = 0;

    /* renamed from: z  reason: collision with root package name */
    public int f5038z = 0;

    public C0333b(C0333b bVar, C0336e eVar, Resources resources) {
        Resources resources2;
        int i2;
        C0385l lVar;
        SparseArray sparseArray;
        this.f5015a = eVar;
        Rect rect = null;
        if (resources != null) {
            resources2 = resources;
        } else if (bVar != null) {
            resources2 = bVar.f5016b;
        } else {
            resources2 = null;
        }
        this.f5016b = resources2;
        if (bVar != null) {
            i2 = bVar.f5017c;
        } else {
            i2 = 0;
        }
        int i3 = C0336e.f5044B;
        i2 = resources != null ? resources.getDisplayMetrics().densityDpi : i2;
        i2 = i2 == 0 ? 160 : i2;
        this.f5017c = i2;
        if (bVar != null) {
            this.f5018d = bVar.f5018d;
            this.f5019e = bVar.f5019e;
            this.f5033u = true;
            this.f5034v = true;
            this.f5022i = bVar.f5022i;
            this.f5025l = bVar.f5025l;
            this.f5035w = bVar.f5035w;
            this.f5036x = bVar.f5036x;
            this.f5037y = bVar.f5037y;
            this.f5038z = bVar.f5038z;
            this.f5006A = bVar.f5006A;
            this.f5007B = bVar.f5007B;
            this.f5008C = bVar.f5008C;
            this.f5009D = bVar.f5009D;
            this.f5010E = bVar.f5010E;
            this.F = bVar.F;
            this.f5011G = bVar.f5011G;
            if (bVar.f5017c == i2) {
                if (bVar.f5023j) {
                    this.f5024k = bVar.f5024k != null ? new Rect(bVar.f5024k) : rect;
                    this.f5023j = true;
                }
                if (bVar.f5026m) {
                    this.n = bVar.n;
                    this.f5027o = bVar.f5027o;
                    this.f5028p = bVar.f5028p;
                    this.f5029q = bVar.f5029q;
                    this.f5026m = true;
                }
            }
            if (bVar.f5030r) {
                this.f5031s = bVar.f5031s;
                this.f5030r = true;
            }
            if (bVar.f5032t) {
                this.f5032t = true;
            }
            Drawable[] drawableArr = bVar.g;
            this.g = new Drawable[drawableArr.length];
            this.f5021h = bVar.f5021h;
            SparseArray sparseArray2 = bVar.f5020f;
            if (sparseArray2 != null) {
                sparseArray = sparseArray2.clone();
            } else {
                sparseArray = new SparseArray(this.f5021h);
            }
            this.f5020f = sparseArray;
            int i4 = this.f5021h;
            for (int i5 = 0; i5 < i4; i5++) {
                Drawable drawable = drawableArr[i5];
                if (drawable != null) {
                    Drawable.ConstantState constantState = drawable.getConstantState();
                    if (constantState != null) {
                        this.f5020f.put(i5, constantState);
                    } else {
                        this.g[i5] = drawableArr[i5];
                    }
                }
            }
        } else {
            this.g = new Drawable[10];
            this.f5021h = 0;
        }
        if (bVar != null) {
            this.f5012H = bVar.f5012H;
        } else {
            this.f5012H = new int[this.g.length][];
        }
        if (bVar != null) {
            this.f5013I = bVar.f5013I;
            lVar = bVar.f5014J;
        } else {
            this.f5013I = new C0381h();
            lVar = new C0385l();
        }
        this.f5014J = lVar;
    }

    public final int a(Drawable drawable) {
        int i2 = this.f5021h;
        if (i2 >= this.g.length) {
            int i3 = i2 + 10;
            Drawable[] drawableArr = new Drawable[i3];
            Drawable[] drawableArr2 = this.g;
            if (drawableArr2 != null) {
                System.arraycopy(drawableArr2, 0, drawableArr, 0, i2);
            }
            this.g = drawableArr;
            int[][] iArr = new int[i3][];
            System.arraycopy(this.f5012H, 0, iArr, 0, i2);
            this.f5012H = iArr;
        }
        drawable.mutate();
        drawable.setVisible(false, true);
        drawable.setCallback(this.f5015a);
        this.g[i2] = drawable;
        this.f5021h++;
        this.f5019e = drawable.getChangingConfigurations() | this.f5019e;
        this.f5030r = false;
        this.f5032t = false;
        this.f5024k = null;
        this.f5023j = false;
        this.f5026m = false;
        this.f5033u = false;
        return i2;
    }

    public final void b() {
        this.f5026m = true;
        c();
        int i2 = this.f5021h;
        Drawable[] drawableArr = this.g;
        this.f5027o = -1;
        this.n = -1;
        this.f5029q = 0;
        this.f5028p = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            Drawable drawable = drawableArr[i3];
            int intrinsicWidth = drawable.getIntrinsicWidth();
            if (intrinsicWidth > this.n) {
                this.n = intrinsicWidth;
            }
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicHeight > this.f5027o) {
                this.f5027o = intrinsicHeight;
            }
            int minimumWidth = drawable.getMinimumWidth();
            if (minimumWidth > this.f5028p) {
                this.f5028p = minimumWidth;
            }
            int minimumHeight = drawable.getMinimumHeight();
            if (minimumHeight > this.f5029q) {
                this.f5029q = minimumHeight;
            }
        }
    }

    public final void c() {
        SparseArray sparseArray = this.f5020f;
        if (sparseArray != null) {
            int size = sparseArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                int keyAt = this.f5020f.keyAt(i2);
                Drawable[] drawableArr = this.g;
                Drawable newDrawable = ((Drawable.ConstantState) this.f5020f.valueAt(i2)).newDrawable(this.f5016b);
                b.b(newDrawable, this.f5036x);
                Drawable mutate = newDrawable.mutate();
                mutate.setCallback(this.f5015a);
                drawableArr[keyAt] = mutate;
            }
            this.f5020f = null;
        }
    }

    public final boolean canApplyTheme() {
        int i2 = this.f5021h;
        Drawable[] drawableArr = this.g;
        for (int i3 = 0; i3 < i2; i3++) {
            Drawable drawable = drawableArr[i3];
            if (drawable == null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) this.f5020f.get(i3);
                if (constantState != null && constantState.canApplyTheme()) {
                    return true;
                }
            } else if (a.b(drawable)) {
                return true;
            }
        }
        return false;
    }

    public final Drawable d(int i2) {
        int indexOfKey;
        Drawable drawable = this.g[i2];
        if (drawable != null) {
            return drawable;
        }
        SparseArray sparseArray = this.f5020f;
        if (sparseArray == null || (indexOfKey = sparseArray.indexOfKey(i2)) < 0) {
            return null;
        }
        Drawable newDrawable = ((Drawable.ConstantState) this.f5020f.valueAt(indexOfKey)).newDrawable(this.f5016b);
        b.b(newDrawable, this.f5036x);
        Drawable mutate = newDrawable.mutate();
        mutate.setCallback(this.f5015a);
        this.g[i2] = mutate;
        this.f5020f.removeAt(indexOfKey);
        if (this.f5020f.size() == 0) {
            this.f5020f = null;
        }
        return mutate;
    }

    public final int e(int i2) {
        Object obj;
        if (i2 < 0) {
            return 0;
        }
        C0385l lVar = this.f5014J;
        int i3 = 0;
        int a3 = C0387a.a(lVar.f5285f, i2, lVar.f5283c);
        if (a3 >= 0 && (obj = lVar.f5284d[a3]) != C0382i.f5279b) {
            i3 = obj;
        }
        return i3.intValue();
    }

    public final int f(int[] iArr) {
        int[][] iArr2 = this.f5012H;
        int i2 = this.f5021h;
        for (int i3 = 0; i3 < i2; i3++) {
            if (StateSet.stateSetMatches(iArr2[i3], iArr)) {
                return i3;
            }
        }
        return -1;
    }

    public final int getChangingConfigurations() {
        return this.f5018d | this.f5019e;
    }

    public final Drawable newDrawable() {
        return new C0336e(this, (Resources) null);
    }

    public final Drawable newDrawable(Resources resources) {
        return new C0336e(this, resources);
    }
}
