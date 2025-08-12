package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import com.guruvashishta.brahmaved.R;

public final class L extends RatingBar {

    /* renamed from: c  reason: collision with root package name */
    public final J f2306c;

    public L(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.ratingBarStyle);
        i1.a(this, getContext());
        J j2 = new J(this);
        this.f2306c = j2;
        j2.a(attributeSet, R.attr.ratingBarStyle);
    }

    public final synchronized void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        Bitmap bitmap = this.f2306c.f2305b;
        if (bitmap != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmap.getWidth() * getNumStars(), i2, 0), getMeasuredHeight());
        }
    }
}
