package com.google.android.gms.internal.drive;

import com.google.android.gms.common.api.Api;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

final class zzja extends zziw<Boolean> implements zzkp<Boolean>, zzmc, RandomAccess {
    private static final zzja zzno;
    private int size;
    private boolean[] zznp;

    static {
        zzja zzja = new zzja(new boolean[0], 0);
        zzno = zzja;
        zzja.zzbp();
    }

    public zzja() {
        this(new boolean[10], 0);
    }

    private final void zza(int i2, boolean z2) {
        int i3;
        zzbq();
        if (i2 < 0 || i2 > (i3 = this.size)) {
            throw new IndexOutOfBoundsException(zzq(i2));
        }
        boolean[] zArr = this.zznp;
        if (i3 < zArr.length) {
            System.arraycopy(zArr, i2, zArr, i2 + 1, i3 - i2);
        } else {
            boolean[] zArr2 = new boolean[(((i3 * 3) / 2) + 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i2);
            System.arraycopy(this.zznp, i2, zArr2, i2 + 1, this.size - i2);
            this.zznp = zArr2;
        }
        this.zznp[i2] = z2;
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
        zza(i2, ((Boolean) obj).booleanValue());
    }

    public final boolean addAll(Collection<? extends Boolean> collection) {
        zzbq();
        zzkm.checkNotNull(collection);
        if (!(collection instanceof zzja)) {
            return super.addAll(collection);
        }
        zzja zzja = (zzja) collection;
        int i2 = zzja.size;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.size;
        if (Api.BaseClientBuilder.API_PRIORITY_OTHER - i3 >= i2) {
            int i4 = i3 + i2;
            boolean[] zArr = this.zznp;
            if (i4 > zArr.length) {
                this.zznp = Arrays.copyOf(zArr, i4);
            }
            System.arraycopy(zzja.zznp, 0, this.zznp, this.size, zzja.size);
            this.size = i4;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    public final void addBoolean(boolean z2) {
        zza(this.size, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzja)) {
            return super.equals(obj);
        }
        zzja zzja = (zzja) obj;
        if (this.size != zzja.size) {
            return false;
        }
        boolean[] zArr = zzja.zznp;
        for (int i2 = 0; i2 < this.size; i2++) {
            if (this.zznp[i2] != zArr[i2]) {
                return false;
            }
        }
        return true;
    }

    public final /* synthetic */ Object get(int i2) {
        zzp(i2);
        return Boolean.valueOf(this.zznp[i2]);
    }

    public final int hashCode() {
        int i2 = 1;
        for (int i3 = 0; i3 < this.size; i3++) {
            i2 = (i2 * 31) + zzkm.zze(this.zznp[i3]);
        }
        return i2;
    }

    public final /* synthetic */ Object remove(int i2) {
        zzbq();
        zzp(i2);
        boolean[] zArr = this.zznp;
        boolean z2 = zArr[i2];
        int i3 = this.size;
        if (i2 < i3 - 1) {
            System.arraycopy(zArr, i2 + 1, zArr, i2, (i3 - i2) - 1);
        }
        this.size--;
        this.modCount++;
        return Boolean.valueOf(z2);
    }

    public final void removeRange(int i2, int i3) {
        zzbq();
        if (i3 >= i2) {
            boolean[] zArr = this.zznp;
            System.arraycopy(zArr, i3, zArr, i2, this.size - i3);
            this.size -= i3 - i2;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public final /* synthetic */ Object set(int i2, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        zzbq();
        zzp(i2);
        boolean[] zArr = this.zznp;
        boolean z2 = zArr[i2];
        zArr[i2] = booleanValue;
        return Boolean.valueOf(z2);
    }

    public final int size() {
        return this.size;
    }

    public final /* synthetic */ zzkp zzr(int i2) {
        if (i2 >= this.size) {
            return new zzja(Arrays.copyOf(this.zznp, i2), this.size);
        }
        throw new IllegalArgumentException();
    }

    private zzja(boolean[] zArr, int i2) {
        this.zznp = zArr;
        this.size = i2;
    }

    public final boolean remove(Object obj) {
        zzbq();
        for (int i2 = 0; i2 < this.size; i2++) {
            if (obj.equals(Boolean.valueOf(this.zznp[i2]))) {
                boolean[] zArr = this.zznp;
                System.arraycopy(zArr, i2 + 1, zArr, i2, (this.size - i2) - 1);
                this.size--;
                this.modCount++;
                return true;
            }
        }
        return false;
    }
}
