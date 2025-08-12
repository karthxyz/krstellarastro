package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.support.v4.media.session.b;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.C0115m0;
import androidx.appcompat.widget.C0118o;
import com.google.common.primitives.Ints;
import e.C0310a;

public class ActionMenuItemView extends C0115m0 implements B, View.OnClickListener, C0118o {

    /* renamed from: c  reason: collision with root package name */
    public q f2007c;

    /* renamed from: d  reason: collision with root package name */
    public CharSequence f2008d;

    /* renamed from: f  reason: collision with root package name */
    public Drawable f2009f;
    public n g;

    /* renamed from: i  reason: collision with root package name */
    public C0079b f2010i;

    /* renamed from: j  reason: collision with root package name */
    public C0080c f2011j;

    /* renamed from: o  reason: collision with root package name */
    public boolean f2012o = d();

    /* renamed from: p  reason: collision with root package name */
    public boolean f2013p;

    /* renamed from: q  reason: collision with root package name */
    public final int f2014q;

    /* renamed from: r  reason: collision with root package name */
    public int f2015r;

    /* renamed from: s  reason: collision with root package name */
    public final int f2016s;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0310a.f4609c, 0, 0);
        this.f2014q = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
        this.f2016s = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f2015r = -1;
        setSaveEnabled(false);
    }

    public final boolean a() {
        return !TextUtils.isEmpty(getText());
    }

    public final boolean b() {
        if (!(!TextUtils.isEmpty(getText())) || this.f2007c.getIcon() != null) {
            return false;
        }
        return true;
    }

    public final boolean d() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        return i2 >= 480 || (i2 >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    public final void e() {
        CharSequence charSequence;
        boolean z2 = true;
        boolean z3 = !TextUtils.isEmpty(this.f2008d);
        if (this.f2009f != null && ((this.f2007c.f2150y & 4) != 4 || (!this.f2012o && !this.f2013p))) {
            z2 = false;
        }
        boolean z4 = z3 & z2;
        CharSequence charSequence2 = null;
        if (z4) {
            charSequence = this.f2008d;
        } else {
            charSequence = null;
        }
        setText(charSequence);
        CharSequence charSequence3 = this.f2007c.f2142q;
        if (TextUtils.isEmpty(charSequence3)) {
            if (z4) {
                charSequence3 = null;
            } else {
                charSequence3 = this.f2007c.f2132e;
            }
        }
        setContentDescription(charSequence3);
        CharSequence charSequence4 = this.f2007c.f2143r;
        if (TextUtils.isEmpty(charSequence4)) {
            if (!z4) {
                charSequence2 = this.f2007c.f2132e;
            }
            b.C(this, charSequence2);
            return;
        }
        b.C(this, charSequence4);
    }

    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    public q getItemData() {
        return this.f2007c;
    }

    public final void initialize(q qVar, int i2) {
        int i3;
        this.f2007c = qVar;
        setIcon(qVar.getIcon());
        setTitle(qVar.getTitleCondensed());
        setId(qVar.f2128a);
        if (qVar.isVisible()) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        setVisibility(i3);
        setEnabled(qVar.isEnabled());
        if (qVar.hasSubMenu() && this.f2010i == null) {
            this.f2010i = new C0079b(this);
        }
    }

    public final void onClick(View view) {
        n nVar = this.g;
        if (nVar != null) {
            nVar.a(this.f2007c);
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f2012o = d();
        e();
    }

    public final void onMeasure(int i2, int i3) {
        int i4;
        int i5;
        boolean z2 = !TextUtils.isEmpty(getText());
        if (z2 && (i5 = this.f2015r) >= 0) {
            super.setPadding(i5, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i2, i3);
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int measuredWidth = getMeasuredWidth();
        int i6 = this.f2014q;
        if (mode == Integer.MIN_VALUE) {
            i4 = Math.min(size, i6);
        } else {
            i4 = i6;
        }
        if (mode != 1073741824 && i6 > 0 && measuredWidth < i4) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(i4, Ints.MAX_POWER_OF_TWO), i3);
        }
        if (!z2 && this.f2009f != null) {
            super.setPadding((getMeasuredWidth() - this.f2009f.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState((Parcelable) null);
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C0079b bVar;
        if (!this.f2007c.hasSubMenu() || (bVar = this.f2010i) == null || !bVar.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public void setCheckable(boolean z2) {
    }

    public void setChecked(boolean z2) {
    }

    public void setExpandedFormat(boolean z2) {
        if (this.f2013p != z2) {
            this.f2013p = z2;
            q qVar = this.f2007c;
            if (qVar != null) {
                qVar.n.onItemActionRequestChanged(qVar);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f2009f = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i2 = this.f2016s;
            if (intrinsicWidth > i2) {
                intrinsicHeight = (int) (((float) intrinsicHeight) * (((float) i2) / ((float) intrinsicWidth)));
                intrinsicWidth = i2;
            }
            if (intrinsicHeight > i2) {
                intrinsicWidth = (int) (((float) intrinsicWidth) * (((float) i2) / ((float) intrinsicHeight)));
            } else {
                i2 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i2);
        }
        setCompoundDrawables(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        e();
    }

    public void setItemInvoker(n nVar) {
        this.g = nVar;
    }

    public final void setPadding(int i2, int i3, int i4, int i5) {
        this.f2015r = i2;
        super.setPadding(i2, i3, i4, i5);
    }

    public void setPopupCallback(C0080c cVar) {
        this.f2011j = cVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.f2008d = charSequence;
        e();
    }
}
