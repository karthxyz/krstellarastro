package P;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public int f1734a;

    /* renamed from: b  reason: collision with root package name */
    public int f1735b;

    /* renamed from: c  reason: collision with root package name */
    public float f1736c;

    /* renamed from: d  reason: collision with root package name */
    public float f1737d;

    /* renamed from: e  reason: collision with root package name */
    public long f1738e;

    /* renamed from: f  reason: collision with root package name */
    public long f1739f;
    public long g;

    /* renamed from: h  reason: collision with root package name */
    public float f1740h;

    /* renamed from: i  reason: collision with root package name */
    public int f1741i;

    public final float a(long j2) {
        long j3 = this.f1738e;
        if (j2 < j3) {
            return 0.0f;
        }
        long j4 = this.g;
        if (j4 < 0 || j2 < j4) {
            return g.b(((float) (j2 - j3)) / ((float) this.f1734a), 0.0f, 1.0f) * 0.5f;
        }
        float f2 = this.f1740h;
        return (g.b(((float) (j2 - j4)) / ((float) this.f1741i), 0.0f, 1.0f) * f2) + (1.0f - f2);
    }
}
