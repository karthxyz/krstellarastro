package com.google.android.material.progressindicator;

import C0.m;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import androidx.dynamicanimation.animation.a;
import androidx.dynamicanimation.animation.b;
import androidx.dynamicanimation.animation.e;
import androidx.dynamicanimation.animation.g;
import androidx.dynamicanimation.animation.h;
import androidx.dynamicanimation.animation.i;
import androidx.vectordrawable.graphics.drawable.c;
import com.google.android.material.progressindicator.BaseProgressIndicatorSpec;
import com.google.android.material.progressindicator.DrawingDelegate;
import java.util.ArrayList;
import t0.C0402G;

public final class DeterminateDrawable<S extends BaseProgressIndicatorSpec> extends DrawableWithAnimatedVisibilityChange {
    static final float GAP_RAMP_DOWN_THRESHOLD = 0.01f;
    private static final g INDICATOR_LENGTH_IN_LEVEL = new g("indicatorLevel") {
        public float getValue(DeterminateDrawable<?> determinateDrawable) {
            return determinateDrawable.getIndicatorFraction() * 10000.0f;
        }

        public void setValue(DeterminateDrawable<?> determinateDrawable, float f2) {
            determinateDrawable.setIndicatorFraction(f2 / 10000.0f);
        }
    };
    private static final int MAX_DRAWABLE_LEVEL = 10000;
    private static final float SPRING_FORCE_STIFFNESS = 50.0f;
    private final DrawingDelegate.ActiveIndicator activeIndicator;
    private DrawingDelegate<S> drawingDelegate;
    private boolean skipAnimationOnLevelChange = false;
    private final h springAnimation;
    private final i springForce;

    public DeterminateDrawable(Context context, BaseProgressIndicatorSpec baseProgressIndicatorSpec, DrawingDelegate<S> drawingDelegate2) {
        super(context, baseProgressIndicatorSpec);
        setDrawingDelegate(drawingDelegate2);
        this.activeIndicator = new DrawingDelegate.ActiveIndicator();
        i iVar = new i();
        this.springForce = iVar;
        iVar.f3079b = (double) 1.0f;
        iVar.f3080c = false;
        iVar.f3078a = Math.sqrt((double) SPRING_FORCE_STIFFNESS);
        iVar.f3080c = false;
        h hVar = new h(this, INDICATOR_LENGTH_IN_LEVEL);
        this.springAnimation = hVar;
        hVar.f3075k = iVar;
        setGrowFraction(1.0f);
    }

    public static DeterminateDrawable<CircularProgressIndicatorSpec> createCircularDrawable(Context context, CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        return createCircularDrawable(context, circularProgressIndicatorSpec, new CircularDrawingDelegate(circularProgressIndicatorSpec));
    }

    public static DeterminateDrawable<LinearProgressIndicatorSpec> createLinearDrawable(Context context, LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        return createLinearDrawable(context, linearProgressIndicatorSpec, new LinearDrawingDelegate(linearProgressIndicatorSpec));
    }

    /* access modifiers changed from: private */
    public float getIndicatorFraction() {
        return this.activeIndicator.endFraction;
    }

    /* access modifiers changed from: private */
    public void setIndicatorFraction(float f2) {
        this.activeIndicator.endFraction = f2;
        invalidateSelf();
    }

    public void addSpringAnimationEndListener(e eVar) {
        ArrayList arrayList = this.springAnimation.f3073i;
        if (!arrayList.contains(eVar)) {
            arrayList.add(eVar);
        }
    }

    public /* bridge */ /* synthetic */ void clearAnimationCallbacks() {
        super.clearAnimationCallbacks();
    }

    public void draw(Canvas canvas) {
        DrawingDelegate<S> drawingDelegate2;
        Paint paint;
        int i2;
        int alpha;
        int i3;
        float f2;
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            this.drawingDelegate.validateSpecAndAdjustCanvas(canvas, getBounds(), getGrowFraction(), isShowing(), isHiding());
            this.paint.setStyle(Paint.Style.FILL);
            this.paint.setAntiAlias(true);
            DrawingDelegate.ActiveIndicator activeIndicator2 = this.activeIndicator;
            BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.baseSpec;
            activeIndicator2.color = baseProgressIndicatorSpec.indicatorColors[0];
            int i4 = baseProgressIndicatorSpec.indicatorTrackGapSize;
            if (i4 > 0) {
                if (!(this.drawingDelegate instanceof LinearDrawingDelegate)) {
                    i4 = (int) ((C0402G.e(getIndicatorFraction(), 0.0f, GAP_RAMP_DOWN_THRESHOLD) * ((float) i4)) / GAP_RAMP_DOWN_THRESHOLD);
                }
                i3 = i4;
                drawingDelegate2 = this.drawingDelegate;
                paint = this.paint;
                f2 = getIndicatorFraction();
                i2 = this.baseSpec.trackColor;
                alpha = getAlpha();
            } else {
                drawingDelegate2 = this.drawingDelegate;
                paint = this.paint;
                i2 = baseProgressIndicatorSpec.trackColor;
                alpha = getAlpha();
                i3 = 0;
                f2 = 0.0f;
            }
            drawingDelegate2.fillTrack(canvas, paint, f2, 1.0f, i2, alpha, i3);
            this.drawingDelegate.fillIndicator(canvas, this.paint, this.activeIndicator, getAlpha());
            this.drawingDelegate.drawStopIndicator(canvas, this.paint, this.baseSpec.indicatorColors[0], getAlpha());
            canvas.restore();
        }
    }

    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    public DrawingDelegate<S> getDrawingDelegate() {
        return this.drawingDelegate;
    }

    public int getIntrinsicHeight() {
        return this.drawingDelegate.getPreferredHeight();
    }

    public int getIntrinsicWidth() {
        return this.drawingDelegate.getPreferredWidth();
    }

    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    public /* bridge */ /* synthetic */ boolean hideNow() {
        return super.hideNow();
    }

    public /* bridge */ /* synthetic */ boolean isHiding() {
        return super.isHiding();
    }

    public /* bridge */ /* synthetic */ boolean isRunning() {
        return super.isRunning();
    }

    public /* bridge */ /* synthetic */ boolean isShowing() {
        return super.isShowing();
    }

    public void jumpToCurrentState() {
        this.springAnimation.b();
        setIndicatorFraction(((float) getLevel()) / 10000.0f);
    }

    public boolean onLevelChange(int i2) {
        if (this.skipAnimationOnLevelChange) {
            this.springAnimation.b();
            setIndicatorFraction(((float) i2) / 10000.0f);
        } else {
            h hVar = this.springAnimation;
            hVar.f3067b = getIndicatorFraction() * 10000.0f;
            hVar.f3068c = true;
            h hVar2 = this.springAnimation;
            float f2 = (float) i2;
            if (hVar2.f3071f) {
                hVar2.f3076l = f2;
            } else {
                if (hVar2.f3075k == null) {
                    hVar2.f3075k = new i(f2);
                }
                i iVar = hVar2.f3075k;
                double d2 = (double) f2;
                iVar.f3085i = d2;
                double d3 = (double) ((float) d2);
                if (d3 > ((double) Float.MAX_VALUE)) {
                    throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
                } else if (d3 >= ((double) -3.4028235E38f)) {
                    double abs = Math.abs((double) (hVar2.f3072h * 0.75f));
                    iVar.f3081d = abs;
                    iVar.f3082e = abs * 62.5d;
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        boolean z2 = hVar2.f3071f;
                        if (!z2 && !z2) {
                            hVar2.f3071f = true;
                            if (!hVar2.f3068c) {
                                hVar2.f3067b = hVar2.f3070e.getValue(hVar2.f3069d);
                            }
                            float f3 = hVar2.f3067b;
                            if (f3 > Float.MAX_VALUE || f3 < -3.4028235E38f) {
                                throw new IllegalArgumentException("Starting value need to be in between min value and max value");
                            }
                            ThreadLocal threadLocal = b.f3051f;
                            if (threadLocal.get() == null) {
                                threadLocal.set(new b());
                            }
                            b bVar = (b) threadLocal.get();
                            ArrayList arrayList = bVar.f3053b;
                            if (arrayList.size() == 0) {
                                if (bVar.f3055d == null) {
                                    bVar.f3055d = new m(bVar.f3054c);
                                }
                                m mVar = bVar.f3055d;
                                ((Choreographer) mVar.f146c).postFrameCallback((a) mVar.f147d);
                            }
                            if (!arrayList.contains(hVar2)) {
                                arrayList.add(hVar2);
                            }
                        }
                    } else {
                        throw new AndroidRuntimeException("Animations may only be started on the main thread");
                    }
                } else {
                    throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
                }
            }
        }
        return true;
    }

    public /* bridge */ /* synthetic */ void registerAnimationCallback(c cVar) {
        super.registerAnimationCallback(cVar);
    }

    public void removeSpringAnimationEndListener(e eVar) {
        ArrayList arrayList = this.springAnimation.f3073i;
        int indexOf = arrayList.indexOf(eVar);
        if (indexOf >= 0) {
            arrayList.set(indexOf, (Object) null);
        }
    }

    public /* bridge */ /* synthetic */ void setAlpha(int i2) {
        super.setAlpha(i2);
    }

    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    public void setDrawingDelegate(DrawingDelegate<S> drawingDelegate2) {
        this.drawingDelegate = drawingDelegate2;
    }

    public void setLevelByFraction(float f2) {
        setLevel((int) (f2 * 10000.0f));
    }

    public /* bridge */ /* synthetic */ boolean setVisible(boolean z2, boolean z3) {
        return super.setVisible(z2, z3);
    }

    public boolean setVisibleInternal(boolean z2, boolean z3, boolean z4) {
        boolean visibleInternal = super.setVisibleInternal(z2, z3, z4);
        float systemAnimatorDurationScale = this.animatorDurationScaleProvider.getSystemAnimatorDurationScale(this.context.getContentResolver());
        if (systemAnimatorDurationScale == 0.0f) {
            this.skipAnimationOnLevelChange = true;
        } else {
            this.skipAnimationOnLevelChange = false;
            i iVar = this.springForce;
            float f2 = SPRING_FORCE_STIFFNESS / systemAnimatorDurationScale;
            iVar.getClass();
            if (f2 > 0.0f) {
                iVar.f3078a = Math.sqrt((double) f2);
                iVar.f3080c = false;
            } else {
                throw new IllegalArgumentException("Spring stiffness constant must be positive.");
            }
        }
        return visibleInternal;
    }

    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }

    public /* bridge */ /* synthetic */ boolean unregisterAnimationCallback(c cVar) {
        return super.unregisterAnimationCallback(cVar);
    }

    public static DeterminateDrawable<CircularProgressIndicatorSpec> createCircularDrawable(Context context, CircularProgressIndicatorSpec circularProgressIndicatorSpec, CircularDrawingDelegate circularDrawingDelegate) {
        return new DeterminateDrawable<>(context, circularProgressIndicatorSpec, circularDrawingDelegate);
    }

    public static DeterminateDrawable<LinearProgressIndicatorSpec> createLinearDrawable(Context context, LinearProgressIndicatorSpec linearProgressIndicatorSpec, LinearDrawingDelegate linearDrawingDelegate) {
        return new DeterminateDrawable<>(context, linearProgressIndicatorSpec, linearDrawingDelegate);
    }

    public /* bridge */ /* synthetic */ boolean setVisible(boolean z2, boolean z3, boolean z4) {
        return super.setVisible(z2, z3, z4);
    }
}
