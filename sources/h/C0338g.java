package h;

import D.b;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.google.common.math.a;
import com.guruvashishta.brahmaved.R;
import e.C0310a;

/* renamed from: h.g  reason: case insensitive filesystem */
public final class C0338g extends Drawable {

    /* renamed from: l  reason: collision with root package name */
    public static final float f5063l = ((float) Math.toRadians(45.0d));

    /* renamed from: a  reason: collision with root package name */
    public final Paint f5064a;

    /* renamed from: b  reason: collision with root package name */
    public final float f5065b;

    /* renamed from: c  reason: collision with root package name */
    public final float f5066c;

    /* renamed from: d  reason: collision with root package name */
    public final float f5067d;

    /* renamed from: e  reason: collision with root package name */
    public final float f5068e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f5069f;
    public final Path g = new Path();

    /* renamed from: h  reason: collision with root package name */
    public final int f5070h;

    /* renamed from: i  reason: collision with root package name */
    public float f5071i;

    /* renamed from: j  reason: collision with root package name */
    public final float f5072j;

    /* renamed from: k  reason: collision with root package name */
    public final int f5073k = 2;

    public C0338g(Context context) {
        Paint paint = new Paint();
        this.f5064a = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes((AttributeSet) null, C0310a.n, R.attr.drawerArrowStyle, com.google.android.material.R.style.Base_Widget_AppCompat_DrawerArrowToggle);
        int color = obtainStyledAttributes.getColor(3, 0);
        if (color != paint.getColor()) {
            paint.setColor(color);
            invalidateSelf();
        }
        float dimension = obtainStyledAttributes.getDimension(7, 0.0f);
        if (paint.getStrokeWidth() != dimension) {
            paint.setStrokeWidth(dimension);
            this.f5072j = (float) (Math.cos((double) f5063l) * ((double) (dimension / 2.0f)));
            invalidateSelf();
        }
        boolean z2 = obtainStyledAttributes.getBoolean(6, true);
        if (this.f5069f != z2) {
            this.f5069f = z2;
            invalidateSelf();
        }
        float round = (float) Math.round(obtainStyledAttributes.getDimension(5, 0.0f));
        if (round != this.f5068e) {
            this.f5068e = round;
            invalidateSelf();
        }
        this.f5070h = obtainStyledAttributes.getDimensionPixelSize(4, 0);
        this.f5066c = (float) Math.round(obtainStyledAttributes.getDimension(2, 0.0f));
        this.f5065b = (float) Math.round(obtainStyledAttributes.getDimension(0, 0.0f));
        this.f5067d = obtainStyledAttributes.getDimension(1, 0.0f);
        obtainStyledAttributes.recycle();
    }

    public static float a(float f2, float f3, float f4) {
        return a.e(f3, f2, f4, f2);
    }

    public final void draw(Canvas canvas) {
        float f2;
        float f3;
        int i2;
        Canvas canvas2 = canvas;
        Rect bounds = getBounds();
        boolean z2 = false;
        int i3 = this.f5073k;
        if (i3 != 0 && (i3 == 1 || (i3 == 3 ? b.a(this) == 0 : b.a(this) == 1))) {
            z2 = true;
        }
        float f4 = this.f5065b;
        float sqrt = (float) Math.sqrt((double) (f4 * f4 * 2.0f));
        float f5 = this.f5071i;
        float f6 = this.f5066c;
        float a3 = a(f6, sqrt, f5);
        float a4 = a(f6, this.f5067d, this.f5071i);
        float round = (float) Math.round(a(0.0f, this.f5072j, this.f5071i));
        float a5 = a(0.0f, f5063l, this.f5071i);
        if (z2) {
            f2 = 0.0f;
        } else {
            f2 = -180.0f;
        }
        if (z2) {
            f3 = 180.0f;
        } else {
            f3 = 0.0f;
        }
        float a6 = a(f2, f3, this.f5071i);
        double d2 = (double) a3;
        double d3 = (double) a5;
        float f7 = a6;
        float round2 = (float) Math.round(Math.cos(d3) * d2);
        float round3 = (float) Math.round(Math.sin(d3) * d2);
        Path path = this.g;
        path.rewind();
        float f8 = this.f5068e;
        Paint paint = this.f5064a;
        float a7 = a(paint.getStrokeWidth() + f8, -this.f5072j, this.f5071i);
        float f9 = (-a4) / 2.0f;
        path.moveTo(f9 + round, 0.0f);
        path.rLineTo(a4 - (round * 2.0f), 0.0f);
        path.moveTo(f9, a7);
        path.rLineTo(round2, round3);
        path.moveTo(f9, -a7);
        path.rLineTo(round2, -round3);
        path.close();
        canvas.save();
        float strokeWidth = paint.getStrokeWidth();
        float height = ((float) bounds.height()) - (3.0f * strokeWidth);
        float f10 = this.f5068e;
        canvas2.translate((float) bounds.centerX(), (strokeWidth * 1.5f) + f10 + ((float) ((((int) (height - (2.0f * f10))) / 4) * 2)));
        if (this.f5069f) {
            if (z2) {
                i2 = -1;
            } else {
                i2 = 1;
            }
            canvas2.rotate(f7 * ((float) i2));
        } else if (z2) {
            canvas2.rotate(180.0f);
        }
        canvas2.drawPath(path, paint);
        canvas.restore();
    }

    public final int getIntrinsicHeight() {
        return this.f5070h;
    }

    public final int getIntrinsicWidth() {
        return this.f5070h;
    }

    public final int getOpacity() {
        return -3;
    }

    public final void setAlpha(int i2) {
        Paint paint = this.f5064a;
        if (i2 != paint.getAlpha()) {
            paint.setAlpha(i2);
            invalidateSelf();
        }
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        this.f5064a.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
