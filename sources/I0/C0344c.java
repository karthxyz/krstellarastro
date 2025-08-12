package i0;

import f1.g;

/* renamed from: i0.c  reason: case insensitive filesystem */
public final class C0344c implements Comparable {

    /* renamed from: c  reason: collision with root package name */
    public final int f5090c;

    /* renamed from: d  reason: collision with root package name */
    public final int f5091d;

    /* renamed from: f  reason: collision with root package name */
    public final String f5092f;
    public final String g;

    public C0344c(String str, int i2, int i3, String str2) {
        this.f5090c = i2;
        this.f5091d = i3;
        this.f5092f = str;
        this.g = str2;
    }

    public final int compareTo(Object obj) {
        C0344c cVar = (C0344c) obj;
        g.e(cVar, "other");
        int i2 = this.f5090c - cVar.f5090c;
        if (i2 == 0) {
            return this.f5091d - cVar.f5091d;
        }
        return i2;
    }
}
