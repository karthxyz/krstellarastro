package androidx.vectordrawable.graphics.drawable;

import D.a;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v4.media.session.b;
import android.util.AttributeSet;
import android.util.Xml;
import androidx.appcompat.widget.C0094d;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p.C0384k;

public final class h extends k implements Animatable {

    /* renamed from: o  reason: collision with root package name */
    public static final /* synthetic */ int f3887o = 0;

    /* renamed from: d  reason: collision with root package name */
    public final e f3888d;

    /* renamed from: f  reason: collision with root package name */
    public final Context f3889f;
    public C0094d g = null;

    /* renamed from: i  reason: collision with root package name */
    public ArrayList f3890i = null;

    /* renamed from: j  reason: collision with root package name */
    public final d f3891j = new d(this);

    /* JADX WARNING: type inference failed for: r2v1, types: [android.graphics.drawable.Drawable$ConstantState, androidx.vectordrawable.graphics.drawable.e] */
    public h(Context context) {
        this.f3889f = context;
        this.f3888d = new Drawable.ConstantState();
    }

    public final void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            a.a(drawable, theme);
        }
    }

    public final boolean canApplyTheme() {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            return a.b(drawable);
        }
        return false;
    }

    public final void draw(Canvas canvas) {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        e eVar = this.f3888d;
        eVar.f3882a.draw(canvas);
        if (eVar.f3883b.isStarted()) {
            invalidateSelf();
        }
    }

    public final int getAlpha() {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            return drawable.getAlpha();
        }
        return this.f3888d.f3882a.getAlpha();
    }

    public final int getChangingConfigurations() {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.f3888d.getClass();
        return changingConfigurations;
    }

    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            return a.c(drawable);
        }
        return this.f3888d.f3882a.getColorFilter();
    }

    public final Drawable.ConstantState getConstantState() {
        if (this.f3894c == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new f(this.f3894c.getConstantState());
    }

    public final int getIntrinsicHeight() {
        Drawable drawable = this.f3894c;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f3888d.f3882a.getIntrinsicHeight();
    }

    public final int getIntrinsicWidth() {
        Drawable drawable = this.f3894c;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f3888d.f3882a.getIntrinsicWidth();
    }

    public final int getOpacity() {
        Drawable drawable = this.f3894c;
        return drawable != null ? drawable.getOpacity() : this.f3888d.f3882a.getOpacity();
    }

    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        inflate(resources, xmlPullParser, attributeSet, (Resources.Theme) null);
    }

    public final boolean isAutoMirrored() {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            return drawable.isAutoMirrored();
        }
        return this.f3888d.f3882a.isAutoMirrored();
    }

    public final boolean isRunning() {
        Drawable drawable = this.f3894c;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f3888d.f3883b.isRunning();
    }

    public final boolean isStateful() {
        Drawable drawable = this.f3894c;
        return drawable != null ? drawable.isStateful() : this.f3888d.f3882a.isStateful();
    }

    public final Drawable mutate() {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f3888d.f3882a.setBounds(rect);
        }
    }

    public final boolean onLevelChange(int i2) {
        Drawable drawable = this.f3894c;
        return drawable != null ? drawable.setLevel(i2) : this.f3888d.f3882a.setLevel(i2);
    }

    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f3894c;
        return drawable != null ? drawable.setState(iArr) : this.f3888d.f3882a.setState(iArr);
    }

    public final void setAlpha(int i2) {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            drawable.setAlpha(i2);
        } else {
            this.f3888d.f3882a.setAlpha(i2);
        }
    }

    public final void setAutoMirrored(boolean z2) {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            drawable.setAutoMirrored(z2);
        } else {
            this.f3888d.f3882a.setAutoMirrored(z2);
        }
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f3888d.f3882a.setColorFilter(colorFilter);
        }
    }

    public final void setTint(int i2) {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            b.z(drawable, i2);
        } else {
            this.f3888d.f3882a.setTint(i2);
        }
    }

    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            b.A(drawable, colorStateList);
        } else {
            this.f3888d.f3882a.setTintList(colorStateList);
        }
    }

    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            b.B(drawable, mode);
        } else {
            this.f3888d.f3882a.setTintMode(mode);
        }
    }

    public final boolean setVisible(boolean z2, boolean z3) {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            return drawable.setVisible(z2, z3);
        }
        this.f3888d.f3882a.setVisible(z2, z3);
        return super.setVisible(z2, z3);
    }

    public final void start() {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
            return;
        }
        e eVar = this.f3888d;
        if (!eVar.f3883b.isStarted()) {
            eVar.f3883b.start();
            invalidateSelf();
        }
    }

    public final void stop() {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f3888d.f3883b.end();
        }
    }

    /* JADX WARNING: type inference failed for: r11v0, types: [android.graphics.drawable.Drawable$Callback, android.content.res.XmlResourceParser] */
    /* JADX WARNING: type inference failed for: r7v12, types: [p.f, p.k] */
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        e eVar;
        TypedArray obtainAttributes;
        Animator animator;
        Resources resources2 = resources;
        AttributeSet attributeSet2 = attributeSet;
        Resources.Theme theme2 = theme;
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            a.d(drawable, resources2, xmlPullParser, attributeSet2, theme2);
            return;
        }
        XmlPullParser xmlPullParser2 = xmlPullParser;
        int eventType = xmlPullParser.getEventType();
        int i2 = 1;
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            eVar = this.f3888d;
            if (eventType != i2 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    ? r11 = 0;
                    if ("animated-vector".equals(name)) {
                        obtainAttributes = B.b.f(resources2, theme2, attributeSet2, a.f3873e);
                        int resourceId = obtainAttributes.getResourceId(0, 0);
                        if (resourceId != 0) {
                            t a3 = t.a(resources2, resourceId, theme2);
                            if (a3 != null) {
                                a3.f3949j = false;
                                a3.setCallback(this.f3891j);
                                t tVar = eVar.f3882a;
                                if (tVar != null) {
                                    tVar.setCallback(r11);
                                }
                                eVar.f3882a = a3;
                            } else {
                                throw new NullPointerException("Failed to load drawable");
                            }
                        }
                    } else if ("target".equals(name)) {
                        obtainAttributes = resources2.obtainAttributes(attributeSet2, a.f3874f);
                        String string = obtainAttributes.getString(0);
                        int resourceId2 = obtainAttributes.getResourceId(i2, 0);
                        if (resourceId2 != 0) {
                            Context context = this.f3889f;
                            if (context != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    animator = AnimatorInflater.loadAnimator(context, resourceId2);
                                } else {
                                    Resources resources3 = context.getResources();
                                    Resources.Theme theme3 = context.getTheme();
                                    try {
                                        XmlResourceParser animation = resources3.getAnimation(resourceId2);
                                        Animator a4 = a.a(context, resources3, theme3, animation, Xml.asAttributeSet(animation), (AnimatorSet) null, 0);
                                        animation.close();
                                        animator = a4;
                                    } catch (XmlPullParserException e2) {
                                        Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(resourceId2));
                                        notFoundException.initCause(e2);
                                        throw notFoundException;
                                    } catch (IOException e3) {
                                        Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(resourceId2));
                                        notFoundException2.initCause(e3);
                                        throw notFoundException2;
                                    } catch (Throwable th) {
                                        if (r11 != 0) {
                                            r11.close();
                                        }
                                        throw th;
                                    }
                                }
                                animator.setTarget(eVar.f3882a.f3946d.f3934b.f3932o.get(string));
                                if (eVar.f3884c == null) {
                                    eVar.f3884c = new ArrayList();
                                    eVar.f3885d = new C0384k(0);
                                }
                                eVar.f3884c.add(animator);
                                eVar.f3885d.put(animator, string);
                            } else {
                                obtainAttributes.recycle();
                                throw new IllegalStateException("Context can't be null when inflating animators");
                            }
                        }
                    } else {
                        continue;
                    }
                    obtainAttributes.recycle();
                }
                eventType = xmlPullParser.next();
                i2 = 1;
            }
        }
        if (eVar.f3883b == null) {
            eVar.f3883b = new AnimatorSet();
        }
        eVar.f3883b.playTogether(eVar.f3884c);
    }
}
