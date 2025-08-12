package androidx.appcompat.widget;

import P.g;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.google.common.primitives.Ints;
import com.guruvashishta.brahmaved.R;
import h.C0337f;
import java.lang.reflect.InvocationTargetException;

public class F0 extends ListView {

    /* renamed from: c  reason: collision with root package name */
    public final Rect f2279c = new Rect();

    /* renamed from: d  reason: collision with root package name */
    public int f2280d = 0;

    /* renamed from: f  reason: collision with root package name */
    public int f2281f = 0;
    public int g = 0;

    /* renamed from: i  reason: collision with root package name */
    public int f2282i = 0;

    /* renamed from: j  reason: collision with root package name */
    public int f2283j;

    /* renamed from: o  reason: collision with root package name */
    public C0 f2284o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f2285p;

    /* renamed from: q  reason: collision with root package name */
    public final boolean f2286q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f2287r;

    /* renamed from: s  reason: collision with root package name */
    public g f2288s;

    /* renamed from: t  reason: collision with root package name */
    public E0 f2289t;

    public F0(Context context, boolean z2) {
        super(context, (AttributeSet) null, R.attr.dropDownListViewStyle);
        this.f2286q = z2;
        setCacheColorHint(0);
    }

    public final int a(int i2, int i3) {
        int i4;
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        int i5 = listPaddingTop + listPaddingBottom;
        if (adapter == null) {
            return i5;
        }
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i6 = 0;
        View view = null;
        for (int i7 = 0; i7 < count; i7++) {
            int itemViewType = adapter.getItemViewType(i7);
            if (itemViewType != i6) {
                view = null;
                i6 = itemViewType;
            }
            view = adapter.getView(i7, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i8 = layoutParams.height;
            if (i8 > 0) {
                i4 = View.MeasureSpec.makeMeasureSpec(i8, Ints.MAX_POWER_OF_TWO);
            } else {
                i4 = View.MeasureSpec.makeMeasureSpec(0, 0);
            }
            view.measure(i2, i4);
            view.forceLayout();
            if (i7 > 0) {
                i5 += dividerHeight;
            }
            i5 += view.getMeasuredHeight();
            if (i5 >= i3) {
                return i3;
            }
        }
        return i5;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0022  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0160  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0165  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x017a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b(android.view.MotionEvent r17, int r18) {
        /*
            r16 = this;
            r1 = r16
            r2 = r17
            int r3 = r17.getActionMasked()
            r4 = 1
            r5 = 0
            if (r3 == r4) goto L_0x001a
            r0 = 2
            if (r3 == r0) goto L_0x0018
            r0 = 3
            if (r3 == r0) goto L_0x0015
            r0 = r4
            goto L_0x0146
        L_0x0015:
            r0 = r5
            goto L_0x0146
        L_0x0018:
            r0 = r4
            goto L_0x001b
        L_0x001a:
            r0 = r5
        L_0x001b:
            int r6 = r17.findPointerIndex(r18)
            if (r6 >= 0) goto L_0x0022
            goto L_0x0015
        L_0x0022:
            float r7 = r2.getX(r6)
            int r7 = (int) r7
            float r6 = r2.getY(r6)
            int r6 = (int) r6
            int r8 = r1.pointToPosition(r7, r6)
            r9 = -1
            if (r8 != r9) goto L_0x0036
            r5 = r4
            goto L_0x0146
        L_0x0036:
            int r0 = r16.getFirstVisiblePosition()
            int r0 = r8 - r0
            android.view.View r10 = r1.getChildAt(r0)
            float r7 = (float) r7
            float r6 = (float) r6
            r1.f2287r = r4
            int r0 = android.os.Build.VERSION.SDK_INT
            androidx.appcompat.widget.C0140z0.a(r1, r7, r6)
            boolean r11 = r16.isPressed()
            if (r11 != 0) goto L_0x0052
            r1.setPressed(r4)
        L_0x0052:
            r16.layoutChildren()
            int r11 = r1.f2283j
            if (r11 == r9) goto L_0x006f
            int r12 = r16.getFirstVisiblePosition()
            int r11 = r11 - r12
            android.view.View r11 = r1.getChildAt(r11)
            if (r11 == 0) goto L_0x006f
            if (r11 == r10) goto L_0x006f
            boolean r12 = r11.isPressed()
            if (r12 == 0) goto L_0x006f
            r11.setPressed(r5)
        L_0x006f:
            r1.f2283j = r8
            int r11 = r10.getLeft()
            float r11 = (float) r11
            float r11 = r7 - r11
            int r12 = r10.getTop()
            float r12 = (float) r12
            float r12 = r6 - r12
            androidx.appcompat.widget.C0140z0.a(r10, r11, r12)
            boolean r11 = r10.isPressed()
            if (r11 != 0) goto L_0x008b
            r10.setPressed(r4)
        L_0x008b:
            android.graphics.drawable.Drawable r11 = r16.getSelector()
            if (r11 == 0) goto L_0x0095
            if (r8 == r9) goto L_0x0095
            r12 = r4
            goto L_0x0096
        L_0x0095:
            r12 = r5
        L_0x0096:
            if (r12 == 0) goto L_0x009b
            r11.setVisible(r5, r5)
        L_0x009b:
            int r13 = r10.getLeft()
            int r14 = r10.getTop()
            int r15 = r10.getRight()
            int r5 = r10.getBottom()
            android.graphics.Rect r9 = r1.f2279c
            r9.set(r13, r14, r15, r5)
            int r5 = r9.left
            int r13 = r1.f2280d
            int r5 = r5 - r13
            r9.left = r5
            int r5 = r9.top
            int r13 = r1.f2281f
            int r5 = r5 - r13
            r9.top = r5
            int r5 = r9.right
            int r13 = r1.g
            int r5 = r5 + r13
            r9.right = r5
            int r5 = r9.bottom
            int r13 = r1.f2282i
            int r5 = r5 + r13
            r9.bottom = r5
            r5 = 33
            if (r0 < r5) goto L_0x00d5
            boolean r0 = androidx.appcompat.widget.B0.a(r16)
            goto L_0x00e4
        L_0x00d5:
            java.lang.reflect.Field r0 = androidx.appcompat.widget.D0.f2270a
            if (r0 == 0) goto L_0x00e3
            boolean r0 = r0.getBoolean(r1)     // Catch:{ IllegalAccessException -> 0x00de }
            goto L_0x00e4
        L_0x00de:
            r0 = move-exception
            r13 = r0
            r13.printStackTrace()
        L_0x00e3:
            r0 = 0
        L_0x00e4:
            boolean r13 = r10.isEnabled()
            if (r13 == r0) goto L_0x010a
            r0 = r0 ^ r4
            int r13 = android.os.Build.VERSION.SDK_INT
            if (r13 < r5) goto L_0x00f4
            androidx.appcompat.widget.B0.b(r1, r0)
        L_0x00f2:
            r5 = -1
            goto L_0x0105
        L_0x00f4:
            java.lang.reflect.Field r5 = androidx.appcompat.widget.D0.f2270a
            if (r5 == 0) goto L_0x00f2
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch:{ IllegalAccessException -> 0x0100 }
            r5.set(r1, r0)     // Catch:{ IllegalAccessException -> 0x0100 }
            goto L_0x00f2
        L_0x0100:
            r0 = move-exception
            r0.printStackTrace()
            goto L_0x00f2
        L_0x0105:
            if (r8 == r5) goto L_0x010a
            r16.refreshDrawableState()
        L_0x010a:
            if (r12 == 0) goto L_0x0125
            float r0 = r9.exactCenterX()
            float r5 = r9.exactCenterY()
            int r9 = r16.getVisibility()
            if (r9 != 0) goto L_0x011d
            r9 = r4
        L_0x011b:
            r12 = 0
            goto L_0x011f
        L_0x011d:
            r9 = 0
            goto L_0x011b
        L_0x011f:
            r11.setVisible(r9, r12)
            D.a.e(r11, r0, r5)
        L_0x0125:
            android.graphics.drawable.Drawable r0 = r16.getSelector()
            if (r0 == 0) goto L_0x0131
            r5 = -1
            if (r8 == r5) goto L_0x0131
            D.a.e(r0, r7, r6)
        L_0x0131:
            androidx.appcompat.widget.C0 r0 = r1.f2284o
            if (r0 == 0) goto L_0x0138
            r5 = 0
            r0.f2260c = r5
        L_0x0138:
            r16.refreshDrawableState()
            if (r3 != r4) goto L_0x0144
            long r5 = r1.getItemIdAtPosition(r8)
            r1.performItemClick(r10, r8, r5)
        L_0x0144:
            r0 = r4
            r5 = 0
        L_0x0146:
            if (r0 == 0) goto L_0x014a
            if (r5 == 0) goto L_0x0163
        L_0x014a:
            r3 = 0
            r1.f2287r = r3
            r1.setPressed(r3)
            r16.drawableStateChanged()
            int r5 = r1.f2283j
            int r6 = r16.getFirstVisiblePosition()
            int r5 = r5 - r6
            android.view.View r5 = r1.getChildAt(r5)
            if (r5 == 0) goto L_0x0163
            r5.setPressed(r3)
        L_0x0163:
            if (r0 == 0) goto L_0x017a
            P.g r3 = r1.f2288s
            if (r3 != 0) goto L_0x0170
            P.g r3 = new P.g
            r3.<init>(r1)
            r1.f2288s = r3
        L_0x0170:
            P.g r3 = r1.f2288s
            boolean r5 = r3.f1757x
            r3.f1757x = r4
            r3.onTouch(r1, r2)
            goto L_0x0188
        L_0x017a:
            P.g r2 = r1.f2288s
            if (r2 == 0) goto L_0x0188
            boolean r3 = r2.f1757x
            if (r3 == 0) goto L_0x0185
            r2.d()
        L_0x0185:
            r3 = 0
            r2.f1757x = r3
        L_0x0188:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.F0.b(android.view.MotionEvent, int):boolean");
    }

    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f2279c;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    public final void drawableStateChanged() {
        if (this.f2289t == null) {
            super.drawableStateChanged();
            C0 c02 = this.f2284o;
            if (c02 != null) {
                c02.f2260c = true;
            }
            Drawable selector = getSelector();
            if (selector != null && this.f2287r && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
    }

    public final boolean hasFocus() {
        return this.f2286q || super.hasFocus();
    }

    public final boolean hasWindowFocus() {
        return this.f2286q || super.hasWindowFocus();
    }

    public final boolean isFocused() {
        return this.f2286q || super.isFocused();
    }

    public final boolean isInTouchMode() {
        return (this.f2286q && this.f2285p) || super.isInTouchMode();
    }

    public final void onDetachedFromWindow() {
        this.f2289t = null;
        super.onDetachedFromWindow();
    }

    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f2289t == null) {
            E0 e02 = new E0(0, this);
            this.f2289t = e02;
            post(e02);
        }
        boolean onHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (!(pointToPosition == -1 || pointToPosition == getSelectedItemPosition())) {
                View childAt = getChildAt(pointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    requestFocus();
                    if (i2 < 30 || !A0.f2179d) {
                        setSelectionFromTop(pointToPosition, childAt.getTop() - getTop());
                    } else {
                        try {
                            A0.f2176a.invoke(this, new Object[]{Integer.valueOf(pointToPosition), childAt, Boolean.FALSE, -1, -1});
                            A0.f2177b.invoke(this, new Object[]{Integer.valueOf(pointToPosition)});
                            A0.f2178c.invoke(this, new Object[]{Integer.valueOf(pointToPosition)});
                        } catch (IllegalAccessException | InvocationTargetException e2) {
                            e2.printStackTrace();
                        }
                    }
                }
                Drawable selector = getSelector();
                if (selector != null && this.f2287r && isPressed()) {
                    selector.setState(getDrawableState());
                }
            }
        } else {
            setSelection(-1);
        }
        return onHoverEvent;
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f2283j = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        E0 e02 = this.f2289t;
        if (e02 != null) {
            F0 f02 = (F0) e02.f2272d;
            f02.f2289t = null;
            f02.removeCallbacks(e02);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z2) {
        this.f2285p = z2;
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [h.f, androidx.appcompat.widget.C0] */
    public void setSelector(Drawable drawable) {
        C0 c02;
        if (drawable != null) {
            ? fVar = new C0337f(drawable);
            fVar.f2260c = true;
            c02 = fVar;
        } else {
            c02 = null;
        }
        this.f2284o = c02;
        super.setSelector(c02);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f2280d = rect.left;
        this.f2281f = rect.top;
        this.g = rect.right;
        this.f2282i = rect.bottom;
    }
}
