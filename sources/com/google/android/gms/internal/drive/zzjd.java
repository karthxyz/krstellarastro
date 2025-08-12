package com.google.android.gms.internal.drive;

import java.util.NoSuchElementException;

final class zzjd extends zzjf {
    private final int limit;
    private int position = 0;
    private final /* synthetic */ zzjc zznu;

    public zzjd(zzjc zzjc) {
        this.zznu = zzjc;
        this.limit = zzjc.size();
    }

    public final boolean hasNext() {
        return this.position < this.limit;
    }

    public final byte nextByte() {
        int i2 = this.position;
        if (i2 < this.limit) {
            this.position = i2 + 1;
            return this.zznu.zzt(i2);
        }
        throw new NoSuchElementException();
    }
}
