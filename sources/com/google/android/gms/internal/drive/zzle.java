package com.google.android.gms.internal.drive;

import com.google.android.gms.common.api.Api;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

final class zzle extends zziw<Long> implements zzkp<Long>, zzmc, RandomAccess {
    private static final zzle zztp;
    private int size;
    private long[] zztq;

    static {
        zzle zzle = new zzle(new long[0], 0);
        zztp = zzle;
        zzle.zzbp();
    }

    public zzle() {
        this(new long[10], 0);
    }

    private final void zzk(int i2, long j2) {
        int i3;
        zzbq();
        if (i2 < 0 || i2 > (i3 = this.size)) {
            throw new IndexOutOfBoundsException(zzq(i2));
        }
        long[] jArr = this.zztq;
        if (i3 < jArr.length) {
            System.arraycopy(jArr, i2, jArr, i2 + 1, i3 - i2);
        } else {
            long[] jArr2 = new long[(((i3 * 3) / 2) + 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i2);
            System.arraycopy(this.zztq, i2, jArr2, i2 + 1, this.size - i2);
            this.zztq = jArr2;
        }
        this.zztq[i2] = j2;
        this.size++;
        this.modCount++;
    }

    private final void zzp(int i2) {
        if (i2 < 0 || i2 >= this.size) {
            throw new IndexOutOfBoundsException(zzq(i2));
        }
    }

    private final String zzq(int i2) {
        int i3 = this.size;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i2);
        sb.append(", Size:");
        sb.append(i3);
        return sb.toString();
    }

    public final /* synthetic */ void add(int i2, Object obj) {
        zzk(i2, ((Long) obj).longValue());
    }

    public final boolean addAll(Collection<? extends Long> collection) {
        zzbq();
        zzkm.checkNotNull(collection);
        if (!(collection instanceof zzle)) {
            return super.addAll(collection);
        }
        zzle zzle = (zzle) collection;
        int i2 = zzle.size;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.size;
        if (Api.BaseClientBuilder.API_PRIORITY_OTHER - i3 >= i2) {
            int i4 = i3 + i2;
            long[] jArr = this.zztq;
            if (i4 > jArr.length) {
                this.zztq = Arrays.copyOf(jArr, i4);
            }
            System.arraycopy(zzle.zztq, 0, this.zztq, this.size, zzle.size);
            this.size = i4;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzle)) {
            return super.equals(obj);
        }
        zzle zzle = (zzle) obj;
        if (this.size != zzle.size) {
            return false;
        }
        long[] jArr = zzle.zztq;
        for (int i2 = 0; i2 < this.size; i2++) {
            if (this.zztq[i2] != jArr[i2]) {
                return false;
            }
        }
        return true;
    }

    public final /* synthetic */ Object get(int i2) {
        return Long.valueOf(getLong(i2));
    }

    public final long getLong(int i2) {
        zzp(i2);
        return this.zztq[i2];
    }

    public final int hashCode() {
        int i2 = 1;
        for (int i3 = 0; i3 < this.size; i3++) {
            i2 = (i2 * 31) + zzkm.zzu(this.zztq[i3]);
        }
        return i2;
    }

    public final /* synthetic */ Object remove(int i2) {
        zzbq();
        zzp(i2);
        long[] jArr = this.zztq;
        long j2 = jArr[i2];
        int i3 = this.size;
        if (i2 < i3 - 1) {
            System.arraycopy(jArr, i2 + 1, jArr, i2, (i3 - i2) - 1);
        }
        this.size--;
        this.modCount++;
        return Long.valueOf(j2);
    }

    public final void removeRange(int i2, int i3) {
        zzbq();
        if (i3 >= i2) {
            long[] jArr = this.zztq;
            System.arraycopy(jArr, i3, jArr, i2, this.size - i3);
            this.size -= i3 - i2;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public final /* synthetic */ Object set(int i2, Object obj) {
        long longValue = ((Long) obj).longValue();
        zzbq();
        zzp(i2);
        long[] jArr = this.zztq;
        long j2 = jArr[i2];
        jArr[i2] = longValue;
        return Long.valueOf(j2);
    }

    public final int size() {
        return this.size;
    }

    public final /* synthetic */ zzkp zzr(int i2) {
        if (i2 >= this.size) {
            return new zzle(Arrays.copyOf(this.zztq, i2), this.size);
        }
        throw new IllegalArgumentException();
    }

    public final void zzv(long j2) {
        zzk(this.size, j2);
    }

    private zzle(long[] jArr, int i2) {
        this.zztq = jArr;
        this.size = i2;
    }

    public final boolean remove(Object obj) {
        zzbq();
        for (int i2 = 0; i2 < this.size; i2++) {
            if (obj.equals(Long.valueOf(this.zztq[i2]))) {
                long[] jArr = this.zztq;
                System.arraycopy(jArr, i2 + 1, jArr, i2, (this.size - i2) - 1);
                this.size--;
                this.modCount++;
                return true;
            }
        }
        return false;
    }
}
