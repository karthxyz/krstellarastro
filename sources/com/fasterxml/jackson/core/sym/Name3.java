package com.fasterxml.jackson.core.sym;

public final class Name3 extends Name {

    /* renamed from: q1  reason: collision with root package name */
    private final int f4140q1;
    private final int q2;
    private final int q3;

    public Name3(String str, int i2, int i3, int i4, int i5) {
        super(str, i2);
        this.f4140q1 = i3;
        this.q2 = i4;
        this.q3 = i5;
    }

    public boolean equals(int i2) {
        return false;
    }

    public boolean equals(int i2, int i3) {
        return false;
    }

    public boolean equals(int i2, int i3, int i4) {
        return this.f4140q1 == i2 && this.q2 == i3 && this.q3 == i4;
    }

    public boolean equals(int[] iArr, int i2) {
        return i2 == 3 && iArr[0] == this.f4140q1 && iArr[1] == this.q2 && iArr[2] == this.q3;
    }
}
