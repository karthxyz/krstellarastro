package com.fasterxml.jackson.core.sym;

public final class Name2 extends Name {

    /* renamed from: q1  reason: collision with root package name */
    private final int f4139q1;
    private final int q2;

    public Name2(String str, int i2, int i3, int i4) {
        super(str, i2);
        this.f4139q1 = i3;
        this.q2 = i4;
    }

    public boolean equals(int i2) {
        return false;
    }

    public boolean equals(int i2, int i3) {
        return i2 == this.f4139q1 && i3 == this.q2;
    }

    public boolean equals(int i2, int i3, int i4) {
        return false;
    }

    public boolean equals(int[] iArr, int i2) {
        return i2 == 2 && iArr[0] == this.f4139q1 && iArr[1] == this.q2;
    }
}
