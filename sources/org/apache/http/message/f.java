package org.apache.http.message;

import android.support.v4.media.session.b;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import t0.C0402G;
import v1.c;
import v1.d;

public final class f implements d {

    /* renamed from: c  reason: collision with root package name */
    public final List f6517c;

    /* renamed from: d  reason: collision with root package name */
    public int f6518d = a(-1);

    /* renamed from: f  reason: collision with root package name */
    public int f6519f = -1;
    public final String g;

    public f(ArrayList arrayList, String str) {
        b.v(arrayList, "Header list");
        this.f6517c = arrayList;
        this.g = str;
    }

    public final int a(int i2) {
        if (i2 < -1) {
            return -1;
        }
        List list = this.f6517c;
        int size = list.size() - 1;
        boolean z2 = false;
        while (!z2 && i2 < size) {
            i2++;
            String str = this.g;
            if (str == null) {
                z2 = true;
            } else {
                z2 = str.equalsIgnoreCase(((c) list.get(i2)).getName());
            }
        }
        if (z2) {
            return i2;
        }
        return -1;
    }

    public final c b() {
        int i2 = this.f6518d;
        if (i2 >= 0) {
            this.f6519f = i2;
            this.f6518d = a(i2);
            return (c) this.f6517c.get(i2);
        }
        throw new NoSuchElementException("Iteration already finished.");
    }

    public final boolean hasNext() {
        return this.f6518d >= 0;
    }

    public final Object next() {
        return b();
    }

    public final void remove() {
        C0402G.b("No header to remove", this.f6519f >= 0);
        this.f6517c.remove(this.f6519f);
        this.f6519f = -1;
        this.f6518d--;
    }
}
