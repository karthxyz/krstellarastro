package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

public class G extends ImageView {
    private final C0127t mBackgroundTintHelper;
    private boolean mHasLevel = false;
    private final F mImageHelper;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public G(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        j1.a(context);
        i1.a(this, getContext());
        C0127t tVar = new C0127t(this);
        this.mBackgroundTintHelper = tVar;
        tVar.d(attributeSet, i2);
        F f2 = new F(this);
        this.mImageHelper = f2;
        f2.b(attributeSet, i2);
    }

    public void drawableStateChanged() {
        super.drawableStateChanged();
        C0127t tVar = this.mBackgroundTintHelper;
        if (tVar != null) {
            tVar.a();
        }
        F f2 = this.mImageHelper;
        if (f2 != null) {
            f2.a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0127t tVar = this.mBackgroundTintHelper;
        if (tVar != null) {
            return tVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0127t tVar = this.mBackgroundTintHelper;
        if (tVar != null) {
            return tVar.c();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        k1 k1Var;
        F f2 = this.mImageHelper;
        if (f2 == null || (k1Var = f2.f2277b) == null) {
            return null;
        }
        return k1Var.f2443a;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        k1 k1Var;
        F f2 = this.mImageHelper;
        if (f2 == null || (k1Var = f2.f2277b) == null) {
            return null;
        }
        return k1Var.f2444b;
    }

    public boolean hasOverlappingRendering() {
        if (!(!(this.mImageHelper.f2276a.getBackground() instanceof RippleDrawable)) || !super.hasOverlappingRendering()) {
            return false;
        }
        return true;
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0127t tVar = this.mBackgroundTintHelper;
        if (tVar != null) {
            tVar.e();
        }
    }

    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        C0127t tVar = this.mBackgroundTintHelper;
        if (tVar != null) {
            tVar.f(i2);
        }
    }

    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        F f2 = this.mImageHelper;
        if (f2 != null) {
            f2.a();
        }
    }

    public void setImageDrawable(Drawable drawable) {
        F f2 = this.mImageHelper;
        if (!(f2 == null || drawable == null || this.mHasLevel)) {
            f2.f2278c = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        F f3 = this.mImageHelper;
        if (f3 != null) {
            f3.a();
            if (!this.mHasLevel) {
                F f4 = this.mImageHelper;
                ImageView imageView = f4.f2276a;
                if (imageView.getDrawable() != null) {
                    imageView.getDrawable().setLevel(f4.f2278c);
                }
            }
        }
    }

    public void setImageLevel(int i2) {
        super.setImageLevel(i2);
        this.mHasLevel = true;
    }

    public void setImageResource(int i2) {
        F f2 = this.mImageHelper;
        if (f2 != null) {
            f2.c(i2);
        }
    }

    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        F f2 = this.mImageHelper;
        if (f2 != null) {
            f2.a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0127t tVar = this.mBackgroundTintHelper;
        if (tVar != null) {
            tVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0127t tVar = this.mBackgroundTintHelper;
        if (tVar != null) {
            tVar.i(mode);
        }
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [java.lang.Object, androidx.appcompat.widget.k1] */
    public void setSupportImageTintList(ColorStateList colorStateList) {
        F f2 = this.mImageHelper;
        if (f2 != null) {
            if (f2.f2277b == null) {
                f2.f2277b = new Object();
            }
            k1 k1Var = f2.f2277b;
            k1Var.f2443a = colorStateList;
            k1Var.f2446d = true;
            f2.a();
        }
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [java.lang.Object, androidx.appcompat.widget.k1] */
    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        F f2 = this.mImageHelper;
        if (f2 != null) {
            if (f2.f2277b == null) {
                f2.f2277b = new Object();
            }
            k1 k1Var = f2.f2277b;
            k1Var.f2444b = mode;
            k1Var.f2445c = true;
            f2.a();
        }
    }
}
