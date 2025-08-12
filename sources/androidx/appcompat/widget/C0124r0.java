package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: androidx.appcompat.widget.r0  reason: case insensitive filesystem */
public final class C0124r0 {

    /* renamed from: l  reason: collision with root package name */
    public static final RectF f2489l = new RectF();

    /* renamed from: m  reason: collision with root package name */
    public static final ConcurrentHashMap f2490m = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with root package name */
    public int f2491a = 0;

    /* renamed from: b  reason: collision with root package name */
    public boolean f2492b = false;

    /* renamed from: c  reason: collision with root package name */
    public float f2493c = -1.0f;

    /* renamed from: d  reason: collision with root package name */
    public float f2494d = -1.0f;

    /* renamed from: e  reason: collision with root package name */
    public float f2495e = -1.0f;

    /* renamed from: f  reason: collision with root package name */
    public int[] f2496f = new int[0];
    public boolean g = false;

    /* renamed from: h  reason: collision with root package name */
    public TextPaint f2497h;

    /* renamed from: i  reason: collision with root package name */
    public final TextView f2498i;

    /* renamed from: j  reason: collision with root package name */
    public final Context f2499j;

    /* renamed from: k  reason: collision with root package name */
    public final C0119o0 f2500k;

    public C0124r0(TextView textView) {
        this.f2498i = textView;
        this.f2499j = textView.getContext();
        this.f2500k = Build.VERSION.SDK_INT >= 29 ? new C0121p0() : new C0119o0();
    }

    public static int[] b(int[] iArr) {
        if (r0 == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i2 : iArr) {
            if (i2 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i2)) < 0) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        if (r0 == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i3 = 0; i3 < size; i3++) {
            iArr2[i3] = ((Integer) arrayList.get(i3)).intValue();
        }
        return iArr2;
    }

    public static Method d(String str) {
        try {
            ConcurrentHashMap concurrentHashMap = f2490m;
            Method method = (Method) concurrentHashMap.get(str);
            if (method == null && (method = TextView.class.getDeclaredMethod(str, (Class[]) null)) != null) {
                method.setAccessible(true);
                concurrentHashMap.put(str, method);
            }
            return method;
        } catch (Exception e2) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e2);
            return null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000c, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000f, code lost:
        android.util.Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + r3 + "() method", r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:?, code lost:
        return r4;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object e(java.lang.Object r2, java.lang.String r3, java.lang.Object r4) {
        /*
            java.lang.reflect.Method r0 = d(r3)     // Catch:{ Exception -> 0x000c, all -> 0x000a }
            r1 = 0
            java.lang.Object r4 = r0.invoke(r2, r1)     // Catch:{ Exception -> 0x000c, all -> 0x000a }
            goto L_0x0027
        L_0x000a:
            r2 = move-exception
            goto L_0x000e
        L_0x000c:
            r2 = move-exception
            goto L_0x000f
        L_0x000e:
            throw r2
        L_0x000f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Failed to invoke TextView#"
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = "() method"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.String r0 = "ACTVAutoSizeHelper"
            android.util.Log.w(r0, r3, r2)
        L_0x0027:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0124r0.e(java.lang.Object, java.lang.String, java.lang.Object):java.lang.Object");
    }

    public final void a() {
        if (f()) {
            if (this.f2492b) {
                if (this.f2498i.getMeasuredHeight() > 0 && this.f2498i.getMeasuredWidth() > 0) {
                    int measuredWidth = this.f2500k.b(this.f2498i) ? 1048576 : (this.f2498i.getMeasuredWidth() - this.f2498i.getTotalPaddingLeft()) - this.f2498i.getTotalPaddingRight();
                    int height = (this.f2498i.getHeight() - this.f2498i.getCompoundPaddingBottom()) - this.f2498i.getCompoundPaddingTop();
                    if (measuredWidth > 0 && height > 0) {
                        RectF rectF = f2489l;
                        synchronized (rectF) {
                            try {
                                rectF.setEmpty();
                                rectF.right = (float) measuredWidth;
                                rectF.bottom = (float) height;
                                float c3 = (float) c(rectF);
                                if (c3 != this.f2498i.getTextSize()) {
                                    g(0, c3);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f2492b = true;
        }
    }

    public final int c(RectF rectF) {
        CharSequence transformation;
        RectF rectF2 = rectF;
        int length = this.f2496f.length;
        if (length != 0) {
            int i2 = length - 1;
            int i3 = 0;
            int i4 = 1;
            while (i4 <= i2) {
                int i5 = (i4 + i2) / 2;
                int i6 = this.f2496f[i5];
                TextView textView = this.f2498i;
                CharSequence text = textView.getText();
                TransformationMethod transformationMethod = textView.getTransformationMethod();
                if (!(transformationMethod == null || (transformation = transformationMethod.getTransformation(text, textView)) == null)) {
                    text = transformation;
                }
                int maxLines = textView.getMaxLines();
                TextPaint textPaint = this.f2497h;
                if (textPaint == null) {
                    this.f2497h = new TextPaint();
                } else {
                    textPaint.reset();
                }
                this.f2497h.set(textView.getPaint());
                this.f2497h.setTextSize((float) i6);
                StaticLayout a3 = C0117n0.a(text, (Layout.Alignment) e(textView, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF2.right), maxLines, this.f2498i, this.f2497h, this.f2500k);
                if ((maxLines == -1 || (a3.getLineCount() <= maxLines && a3.getLineEnd(a3.getLineCount() - 1) == text.length())) && ((float) a3.getHeight()) <= rectF2.bottom) {
                    int i7 = i5 + 1;
                    i3 = i4;
                    i4 = i7;
                } else {
                    i3 = i5 - 1;
                    i2 = i3;
                }
            }
            return this.f2496f[i3];
        }
        throw new IllegalStateException("No available text sizes to choose from.");
    }

    public final boolean f() {
        return j() && this.f2491a != 0;
    }

    public final void g(int i2, float f2) {
        Resources resources;
        Context context = this.f2499j;
        if (context == null) {
            resources = Resources.getSystem();
        } else {
            resources = context.getResources();
        }
        float applyDimension = TypedValue.applyDimension(i2, f2, resources.getDisplayMetrics());
        TextView textView = this.f2498i;
        if (applyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(applyDimension);
            boolean isInLayout = textView.isInLayout();
            if (textView.getLayout() != null) {
                this.f2492b = false;
                try {
                    Method d2 = d("nullLayouts");
                    if (d2 != null) {
                        d2.invoke(textView, (Object[]) null);
                    }
                } catch (Exception e2) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e2);
                }
                if (!isInLayout) {
                    textView.requestLayout();
                } else {
                    textView.forceLayout();
                }
                textView.invalidate();
            }
        }
    }

    public final boolean h() {
        if (!j() || this.f2491a != 1) {
            this.f2492b = false;
        } else {
            if (!this.g || this.f2496f.length == 0) {
                int floor = ((int) Math.floor((double) ((this.f2495e - this.f2494d) / this.f2493c))) + 1;
                int[] iArr = new int[floor];
                for (int i2 = 0; i2 < floor; i2++) {
                    iArr[i2] = Math.round((((float) i2) * this.f2493c) + this.f2494d);
                }
                this.f2496f = b(iArr);
            }
            this.f2492b = true;
        }
        return this.f2492b;
    }

    public final boolean i() {
        int[] iArr = this.f2496f;
        int length = iArr.length;
        boolean z2 = length > 0;
        this.g = z2;
        if (z2) {
            this.f2491a = 1;
            this.f2494d = (float) iArr[0];
            this.f2495e = (float) iArr[length - 1];
            this.f2493c = -1.0f;
        }
        return z2;
    }

    public final boolean j() {
        return !(this.f2498i instanceof B);
    }

    public final void k(float f2, float f3, float f4) {
        if (f2 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f2 + "px) is less or equal to (0px)");
        } else if (f3 <= f2) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f3 + "px) is less or equal to minimum auto-size text size (" + f2 + "px)");
        } else if (f4 > 0.0f) {
            this.f2491a = 1;
            this.f2494d = f2;
            this.f2495e = f3;
            this.f2493c = f4;
            this.g = false;
        } else {
            throw new IllegalArgumentException("The auto-size step granularity (" + f4 + "px) is less or equal to (0px)");
        }
    }
}
