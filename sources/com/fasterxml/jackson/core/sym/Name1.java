package com.fasterxml.jackson.core.sym;

public final class Name1 extends Name {
    private static final Name1 EMPTY = new Name1("", 0, 0);

    /* renamed from: q  reason: collision with root package name */
    private final int f4138q;

    public Name1(String str, int i2, int i3) {
        super(str, i2);
        this.f4138q = i3;
    }

    public static Name1 getEmptyName() {
        return EMPTY;
    }

    public boolean equals(int i2) {
        return i2 == this.f4138q;
    }

    public boolean equals(int i2, int i3) {
        return i2 == this.f4138q && i3 == 0;
    }

    public boolean equals(int i2, int i3, int i4) {
        return false;
    }

    public boolean equals(int[] iArr, int i2) {
        return i2 == 1 && iArr[0] == this.f4138q;
    }
}
