package androidx.core.graphics.drawable;

import D.c;
import D.e;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.lang.reflect.InvocationTargetException;

public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k  reason: collision with root package name */
    public static final PorterDuff.Mode f2853k = PorterDuff.Mode.SRC_IN;

    /* renamed from: a  reason: collision with root package name */
    public int f2854a = -1;

    /* renamed from: b  reason: collision with root package name */
    public Object f2855b;

    /* renamed from: c  reason: collision with root package name */
    public byte[] f2856c = null;

    /* renamed from: d  reason: collision with root package name */
    public Parcelable f2857d = null;

    /* renamed from: e  reason: collision with root package name */
    public int f2858e = 0;

    /* renamed from: f  reason: collision with root package name */
    public int f2859f = 0;
    public ColorStateList g = null;

    /* renamed from: h  reason: collision with root package name */
    public PorterDuff.Mode f2860h = f2853k;

    /* renamed from: i  reason: collision with root package name */
    public String f2861i = null;

    /* renamed from: j  reason: collision with root package name */
    public String f2862j;

    public static Bitmap a(Bitmap bitmap, boolean z2) {
        int min = (int) (((float) Math.min(bitmap.getWidth(), bitmap.getHeight())) * 0.6666667f);
        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(3);
        float f2 = (float) min;
        float f3 = 0.5f * f2;
        float f4 = 0.9166667f * f3;
        if (z2) {
            float f5 = 0.010416667f * f2;
            paint.setColor(0);
            paint.setShadowLayer(f5, 0.0f, f2 * 0.020833334f, 1023410176);
            canvas.drawCircle(f3, f3, f4, paint);
            paint.setShadowLayer(f5, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f3, f3, f4, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate(((float) (-(bitmap.getWidth() - min))) / 2.0f, ((float) (-(bitmap.getHeight() - min))) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f3, f3, f4, paint);
        canvas.setBitmap((Bitmap) null);
        return createBitmap;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [androidx.core.graphics.drawable.IconCompat, androidx.versionedparcelable.CustomVersionedParcelable] */
    public static IconCompat b(int i2) {
        if (i2 != 0) {
            ? customVersionedParcelable = new CustomVersionedParcelable();
            customVersionedParcelable.f2856c = null;
            customVersionedParcelable.f2857d = null;
            customVersionedParcelable.f2859f = 0;
            customVersionedParcelable.g = null;
            customVersionedParcelable.f2860h = f2853k;
            customVersionedParcelable.f2861i = null;
            customVersionedParcelable.f2854a = 2;
            customVersionedParcelable.f2858e = i2;
            customVersionedParcelable.f2855b = "";
            customVersionedParcelable.f2862j = "";
            return customVersionedParcelable;
        }
        throw new IllegalArgumentException("Drawable resource ID must not be 0");
    }

    public final int c() {
        int i2 = this.f2854a;
        if (i2 == -1) {
            int i3 = Build.VERSION.SDK_INT;
            Object obj = this.f2855b;
            if (i3 >= 28) {
                return e.a(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", (Class[]) null).invoke(obj, (Object[]) null)).intValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e2) {
                Log.e("IconCompat", "Unable to get icon resource", e2);
                return 0;
            }
        } else if (i2 == 2) {
            return this.f2858e;
        } else {
            throw new IllegalStateException("called getResId() on " + this);
        }
    }

    public final Uri d() {
        int i2 = this.f2854a;
        if (i2 == -1) {
            return c.a(this.f2855b);
        }
        if (i2 == 4 || i2 == 6) {
            return Uri.parse((String) this.f2855b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String toString() {
        /*
            r4 = this;
            int r0 = r4.f2854a
            r1 = -1
            if (r0 != r1) goto L_0x000c
            java.lang.Object r0 = r4.f2855b
            java.lang.String r0 = java.lang.String.valueOf(r0)
            return r0
        L_0x000c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Icon(typ="
            r0.<init>(r1)
            int r1 = r4.f2854a
            switch(r1) {
                case 1: goto L_0x002a;
                case 2: goto L_0x0027;
                case 3: goto L_0x0024;
                case 4: goto L_0x0021;
                case 5: goto L_0x001e;
                case 6: goto L_0x001b;
                default: goto L_0x0018;
            }
        L_0x0018:
            java.lang.String r1 = "UNKNOWN"
            goto L_0x002c
        L_0x001b:
            java.lang.String r1 = "URI_MASKABLE"
            goto L_0x002c
        L_0x001e:
            java.lang.String r1 = "BITMAP_MASKABLE"
            goto L_0x002c
        L_0x0021:
            java.lang.String r1 = "URI"
            goto L_0x002c
        L_0x0024:
            java.lang.String r1 = "DATA"
            goto L_0x002c
        L_0x0027:
            java.lang.String r1 = "RESOURCE"
            goto L_0x002c
        L_0x002a:
            java.lang.String r1 = "BITMAP"
        L_0x002c:
            r0.append(r1)
            int r1 = r4.f2854a
            switch(r1) {
                case 1: goto L_0x0080;
                case 2: goto L_0x0059;
                case 3: goto L_0x0040;
                case 4: goto L_0x0035;
                case 5: goto L_0x0080;
                case 6: goto L_0x0035;
                default: goto L_0x0034;
            }
        L_0x0034:
            goto L_0x009e
        L_0x0035:
            java.lang.String r1 = " uri="
            r0.append(r1)
            java.lang.Object r1 = r4.f2855b
            r0.append(r1)
            goto L_0x009e
        L_0x0040:
            java.lang.String r1 = " len="
            r0.append(r1)
            int r1 = r4.f2858e
            r0.append(r1)
            int r1 = r4.f2859f
            if (r1 == 0) goto L_0x009e
            java.lang.String r1 = " off="
            r0.append(r1)
            int r1 = r4.f2859f
        L_0x0055:
            r0.append(r1)
            goto L_0x009e
        L_0x0059:
            java.lang.String r1 = " pkg="
            r0.append(r1)
            java.lang.String r1 = r4.f2862j
            r0.append(r1)
            java.lang.String r1 = " id="
            r0.append(r1)
            int r1 = r4.c()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 0
            r2[r3] = r1
            java.lang.String r1 = "0x%08x"
            java.lang.String r1 = java.lang.String.format(r1, r2)
            r0.append(r1)
            goto L_0x009e
        L_0x0080:
            java.lang.String r1 = " size="
            r0.append(r1)
            java.lang.Object r1 = r4.f2855b
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            int r1 = r1.getWidth()
            r0.append(r1)
            java.lang.String r1 = "x"
            r0.append(r1)
            java.lang.Object r1 = r4.f2855b
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            int r1 = r1.getHeight()
            goto L_0x0055
        L_0x009e:
            android.content.res.ColorStateList r1 = r4.g
            if (r1 == 0) goto L_0x00ac
            java.lang.String r1 = " tint="
            r0.append(r1)
            android.content.res.ColorStateList r1 = r4.g
            r0.append(r1)
        L_0x00ac:
            android.graphics.PorterDuff$Mode r1 = r4.f2860h
            android.graphics.PorterDuff$Mode r2 = f2853k
            if (r1 == r2) goto L_0x00bc
            java.lang.String r1 = " mode="
            r0.append(r1)
            android.graphics.PorterDuff$Mode r1 = r4.f2860h
            r0.append(r1)
        L_0x00bc:
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.drawable.IconCompat.toString():java.lang.String");
    }
}
