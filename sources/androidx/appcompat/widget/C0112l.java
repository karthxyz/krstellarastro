package androidx.appcompat.widget;

import D.a;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v4.media.session.b;
import android.util.AttributeSet;
import androidx.appcompat.view.menu.C0079b;
import com.guruvashishta.brahmaved.R;

/* renamed from: androidx.appcompat.widget.l  reason: case insensitive filesystem */
public final class C0112l extends G implements C0118o {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0116n f2447c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0112l(C0116n nVar, Context context) {
        super(context, (AttributeSet) null, R.attr.actionOverflowButtonStyle);
        this.f2447c = nVar;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        b.C(this, getContentDescription());
        setOnTouchListener(new C0079b(this, this));
    }

    public final boolean a() {
        return false;
    }

    public final boolean b() {
        return false;
    }

    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.f2447c.d();
        return true;
    }

    public final boolean setFrame(int i2, int i3, int i4, int i5) {
        boolean frame = super.setFrame(i2, i3, i4, i5);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (!(drawable == null || background == null)) {
            int width = getWidth();
            int height = getHeight();
            int max = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            a.f(background, paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
        }
        return frame;
    }
}
