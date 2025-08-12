package androidx.constraintlayout.widget;

import java.util.Arrays;

public final class k {

    /* renamed from: a  reason: collision with root package name */
    public int[] f2691a;

    /* renamed from: b  reason: collision with root package name */
    public int[] f2692b;

    /* renamed from: c  reason: collision with root package name */
    public int f2693c;

    /* renamed from: d  reason: collision with root package name */
    public int[] f2694d;

    /* renamed from: e  reason: collision with root package name */
    public float[] f2695e;

    /* renamed from: f  reason: collision with root package name */
    public int f2696f;
    public int[] g;

    /* renamed from: h  reason: collision with root package name */
    public String[] f2697h;

    /* renamed from: i  reason: collision with root package name */
    public int f2698i;

    /* renamed from: j  reason: collision with root package name */
    public int[] f2699j;

    /* renamed from: k  reason: collision with root package name */
    public boolean[] f2700k;

    /* renamed from: l  reason: collision with root package name */
    public int f2701l;

    public final void a(int i2, float f2) {
        int i3 = this.f2696f;
        int[] iArr = this.f2694d;
        if (i3 >= iArr.length) {
            this.f2694d = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f2695e;
            this.f2695e = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f2694d;
        int i4 = this.f2696f;
        iArr2[i4] = i2;
        float[] fArr2 = this.f2695e;
        this.f2696f = i4 + 1;
        fArr2[i4] = f2;
    }

    public final void b(int i2, int i3) {
        int i4 = this.f2693c;
        int[] iArr = this.f2691a;
        if (i4 >= iArr.length) {
            this.f2691a = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.f2692b;
            this.f2692b = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f2691a;
        int i5 = this.f2693c;
        iArr3[i5] = i2;
        int[] iArr4 = this.f2692b;
        this.f2693c = i5 + 1;
        iArr4[i5] = i3;
    }

    public final void c(int i2, String str) {
        int i3 = this.f2698i;
        int[] iArr = this.g;
        if (i3 >= iArr.length) {
            this.g = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f2697h;
            this.f2697h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.g;
        int i4 = this.f2698i;
        iArr2[i4] = i2;
        String[] strArr2 = this.f2697h;
        this.f2698i = i4 + 1;
        strArr2[i4] = str;
    }

    public final void d(int i2, boolean z2) {
        int i3 = this.f2701l;
        int[] iArr = this.f2699j;
        if (i3 >= iArr.length) {
            this.f2699j = Arrays.copyOf(iArr, iArr.length * 2);
            boolean[] zArr = this.f2700k;
            this.f2700k = Arrays.copyOf(zArr, zArr.length * 2);
        }
        int[] iArr2 = this.f2699j;
        int i4 = this.f2701l;
        iArr2[i4] = i2;
        boolean[] zArr2 = this.f2700k;
        this.f2701l = i4 + 1;
        zArr2[i4] = z2;
    }
}
