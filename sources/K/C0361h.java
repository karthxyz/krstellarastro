package k;

import A.a;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.q;
import androidx.appcompat.view.menu.r;
import androidx.appcompat.view.menu.v;
import androidx.core.view.C0173q;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* renamed from: k.h  reason: case insensitive filesystem */
public final class C0361h {

    /* renamed from: A  reason: collision with root package name */
    public CharSequence f5136A;

    /* renamed from: B  reason: collision with root package name */
    public CharSequence f5137B;

    /* renamed from: C  reason: collision with root package name */
    public ColorStateList f5138C = null;

    /* renamed from: D  reason: collision with root package name */
    public PorterDuff.Mode f5139D = null;

    /* renamed from: E  reason: collision with root package name */
    public final /* synthetic */ C0362i f5140E;

    /* renamed from: a  reason: collision with root package name */
    public final Menu f5141a;

    /* renamed from: b  reason: collision with root package name */
    public int f5142b;

    /* renamed from: c  reason: collision with root package name */
    public int f5143c;

    /* renamed from: d  reason: collision with root package name */
    public int f5144d;

    /* renamed from: e  reason: collision with root package name */
    public int f5145e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f5146f;
    public boolean g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f5147h;

    /* renamed from: i  reason: collision with root package name */
    public int f5148i;

    /* renamed from: j  reason: collision with root package name */
    public int f5149j;

    /* renamed from: k  reason: collision with root package name */
    public CharSequence f5150k;

    /* renamed from: l  reason: collision with root package name */
    public CharSequence f5151l;

    /* renamed from: m  reason: collision with root package name */
    public int f5152m;
    public char n;

    /* renamed from: o  reason: collision with root package name */
    public int f5153o;

    /* renamed from: p  reason: collision with root package name */
    public char f5154p;

    /* renamed from: q  reason: collision with root package name */
    public int f5155q;

    /* renamed from: r  reason: collision with root package name */
    public int f5156r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f5157s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f5158t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f5159u;

    /* renamed from: v  reason: collision with root package name */
    public int f5160v;

    /* renamed from: w  reason: collision with root package name */
    public int f5161w;

    /* renamed from: x  reason: collision with root package name */
    public String f5162x;

    /* renamed from: y  reason: collision with root package name */
    public String f5163y;

    /* renamed from: z  reason: collision with root package name */
    public r f5164z;

    public C0361h(C0362i iVar, Menu menu) {
        this.f5140E = iVar;
        this.f5141a = menu;
        this.f5142b = 0;
        this.f5143c = 0;
        this.f5144d = 0;
        this.f5145e = 0;
        this.f5146f = true;
        this.g = true;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.f5140E.f5169c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e2) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e2);
            return null;
        }
    }

    /* JADX WARNING: type inference failed for: r0v33, types: [android.view.MenuItem$OnMenuItemClickListener, k.g, java.lang.Object] */
    public final void b(MenuItem menuItem) {
        boolean z2;
        MenuItem enabled = menuItem.setChecked(this.f5157s).setVisible(this.f5158t).setEnabled(this.f5159u);
        boolean z3 = false;
        if (this.f5156r >= 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        enabled.setCheckable(z2).setTitleCondensed(this.f5151l).setIcon(this.f5152m);
        int i2 = this.f5160v;
        if (i2 >= 0) {
            menuItem.setShowAsAction(i2);
        }
        String str = this.f5163y;
        C0362i iVar = this.f5140E;
        if (str != null) {
            if (!iVar.f5169c.isRestricted()) {
                if (iVar.f5170d == null) {
                    iVar.f5170d = C0362i.a(iVar.f5169c);
                }
                Object obj = iVar.f5170d;
                String str2 = this.f5163y;
                ? obj2 = new Object();
                obj2.f5134a = obj;
                Class<?> cls = obj.getClass();
                try {
                    obj2.f5135b = cls.getMethod(str2, C0360g.f5133c);
                    menuItem.setOnMenuItemClickListener(obj2);
                } catch (Exception e2) {
                    StringBuilder t2 = a.t("Couldn't resolve menu item onClick handler ", str2, " in class ");
                    t2.append(cls.getName());
                    InflateException inflateException = new InflateException(t2.toString());
                    inflateException.initCause(e2);
                    throw inflateException;
                }
            } else {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
        }
        if (this.f5156r >= 2) {
            if (menuItem instanceof q) {
                ((q) menuItem).g(true);
            } else if (menuItem instanceof v) {
                v vVar = (v) menuItem;
                try {
                    Method method = vVar.f2161d;
                    E.a aVar = vVar.f2160c;
                    if (method == null) {
                        vVar.f2161d = aVar.getClass().getDeclaredMethod("setExclusiveCheckable", new Class[]{Boolean.TYPE});
                    }
                    vVar.f2161d.invoke(aVar, new Object[]{Boolean.TRUE});
                } catch (Exception e3) {
                    Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e3);
                }
            }
        }
        String str3 = this.f5162x;
        if (str3 != null) {
            menuItem.setActionView((View) a(str3, C0362i.f5165e, iVar.f5167a));
            z3 = true;
        }
        int i3 = this.f5161w;
        if (i3 > 0) {
            if (!z3) {
                menuItem.setActionView(i3);
            } else {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            }
        }
        r rVar = this.f5164z;
        if (rVar != null) {
            if (menuItem instanceof E.a) {
                ((E.a) menuItem).b(rVar);
            } else {
                Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.f5136A;
        boolean z4 = menuItem instanceof E.a;
        if (z4) {
            ((E.a) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            C0173q.h(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.f5137B;
        if (z4) {
            ((E.a) menuItem).setTooltipText(charSequence2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            C0173q.m(menuItem, charSequence2);
        }
        char c3 = this.n;
        int i4 = this.f5153o;
        if (z4) {
            ((E.a) menuItem).setAlphabeticShortcut(c3, i4);
        } else if (Build.VERSION.SDK_INT >= 26) {
            C0173q.g(menuItem, c3, i4);
        }
        char c4 = this.f5154p;
        int i5 = this.f5155q;
        if (z4) {
            ((E.a) menuItem).setNumericShortcut(c4, i5);
        } else if (Build.VERSION.SDK_INT >= 26) {
            C0173q.k(menuItem, c4, i5);
        }
        PorterDuff.Mode mode = this.f5139D;
        if (mode != null) {
            if (z4) {
                ((E.a) menuItem).setIconTintMode(mode);
            } else if (Build.VERSION.SDK_INT >= 26) {
                C0173q.j(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.f5138C;
        if (colorStateList == null) {
            return;
        }
        if (z4) {
            ((E.a) menuItem).setIconTintList(colorStateList);
        } else if (Build.VERSION.SDK_INT >= 26) {
            C0173q.i(menuItem, colorStateList);
        }
    }
}
