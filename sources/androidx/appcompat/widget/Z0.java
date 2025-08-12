package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import androidx.vectordrawable.graphics.drawable.h;
import androidx.vectordrawable.graphics.drawable.t;
import h.C0336e;
import i.C0340a;

public final class Z0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2377a;

    public /* synthetic */ Z0(int i2) {
        this.f2377a = i2;
    }

    public final Drawable a(Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
        switch (this.f2377a) {
            case 0:
                String classAttribute = attributeSet.getClassAttribute();
                if (classAttribute == null) {
                    return null;
                }
                try {
                    Drawable drawable = (Drawable) Z0.class.getClassLoader().loadClass(classAttribute).asSubclass(Drawable.class).getDeclaredConstructor((Class[]) null).newInstance((Object[]) null);
                    C0340a.c(drawable, context.getResources(), xmlResourceParser, attributeSet, theme);
                    return drawable;
                } catch (Exception e2) {
                    Log.e("DrawableDelegate", "Exception while inflating <drawable>", e2);
                    return null;
                }
            case 1:
                try {
                    return C0336e.c(context, context.getResources(), xmlResourceParser, attributeSet, theme);
                } catch (Exception e3) {
                    Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e3);
                    return null;
                }
            case 2:
                try {
                    Resources resources = context.getResources();
                    h hVar = new h(context);
                    hVar.inflate(resources, xmlResourceParser, attributeSet, theme);
                    return hVar;
                } catch (Exception e4) {
                    Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e4);
                    return null;
                }
            default:
                try {
                    Resources resources2 = context.getResources();
                    t tVar = new t();
                    tVar.inflate(resources2, xmlResourceParser, attributeSet, theme);
                    return tVar;
                } catch (Exception e5) {
                    Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e5);
                    return null;
                }
        }
    }
}
