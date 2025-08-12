package androidx.emoji2.text;

import U.a;
import java.nio.ByteBuffer;
import java.util.Arrays;

public final class o {

    /* renamed from: a  reason: collision with root package name */
    public int f3108a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final r f3109b;

    /* renamed from: c  reason: collision with root package name */
    public r f3110c;

    /* renamed from: d  reason: collision with root package name */
    public r f3111d;

    /* renamed from: e  reason: collision with root package name */
    public int f3112e;

    /* renamed from: f  reason: collision with root package name */
    public int f3113f;
    public final boolean g;

    /* renamed from: h  reason: collision with root package name */
    public final int[] f3114h;

    public o(r rVar, boolean z2, int[] iArr) {
        this.f3109b = rVar;
        this.f3110c = rVar;
        this.g = z2;
        this.f3114h = iArr;
    }

    public final void a() {
        this.f3108a = 1;
        this.f3110c = this.f3109b;
        this.f3113f = 0;
    }

    public final boolean b() {
        int[] iArr;
        a c3 = this.f3110c.f3127b.c();
        int a3 = c3.a(6);
        if ((a3 != 0 && ((ByteBuffer) c3.f1780d).get(a3 + c3.f1777a) != 0) || this.f3112e == 65039) {
            return true;
        }
        if (!this.g || ((iArr = this.f3114h) != null && Arrays.binarySearch(iArr, this.f3110c.f3127b.a(0)) >= 0)) {
            return false;
        }
        return true;
    }
}
