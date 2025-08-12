package androidx.appcompat.widget;

/* renamed from: androidx.appcompat.widget.c1  reason: case insensitive filesystem */
public final class C0093c1 {

    /* renamed from: a  reason: collision with root package name */
    public int f2403a;

    /* renamed from: b  reason: collision with root package name */
    public int f2404b;

    /* renamed from: c  reason: collision with root package name */
    public int f2405c;

    /* renamed from: d  reason: collision with root package name */
    public int f2406d;

    /* renamed from: e  reason: collision with root package name */
    public int f2407e;

    /* renamed from: f  reason: collision with root package name */
    public int f2408f;
    public boolean g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f2409h;

    public final void a(int i2, int i3) {
        this.f2405c = i2;
        this.f2406d = i3;
        this.f2409h = true;
        if (this.g) {
            if (i3 != Integer.MIN_VALUE) {
                this.f2403a = i3;
            }
            if (i2 != Integer.MIN_VALUE) {
                this.f2404b = i2;
                return;
            }
            return;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f2403a = i2;
        }
        if (i3 != Integer.MIN_VALUE) {
            this.f2404b = i3;
        }
    }
}
