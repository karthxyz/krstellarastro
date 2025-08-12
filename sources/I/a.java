package I;

public final class a {

    /* renamed from: e  reason: collision with root package name */
    public static final byte[] f1226e = new byte[1792];

    /* renamed from: a  reason: collision with root package name */
    public final CharSequence f1227a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1228b;

    /* renamed from: c  reason: collision with root package name */
    public int f1229c;

    /* renamed from: d  reason: collision with root package name */
    public char f1230d;

    static {
        for (int i2 = 0; i2 < 1792; i2++) {
            f1226e[i2] = Character.getDirectionality(i2);
        }
    }

    public a(CharSequence charSequence) {
        this.f1227a = charSequence;
        this.f1228b = charSequence.length();
    }

    public final byte a() {
        CharSequence charSequence = this.f1227a;
        char charAt = charSequence.charAt(this.f1229c - 1);
        this.f1230d = charAt;
        if (Character.isLowSurrogate(charAt)) {
            int codePointBefore = Character.codePointBefore(charSequence, this.f1229c);
            this.f1229c -= Character.charCount(codePointBefore);
            return Character.getDirectionality(codePointBefore);
        }
        this.f1229c--;
        char c3 = this.f1230d;
        if (c3 < 1792) {
            return f1226e[c3];
        }
        return Character.getDirectionality(c3);
    }
}
