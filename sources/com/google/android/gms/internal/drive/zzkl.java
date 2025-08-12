package com.google.android.gms.internal.drive;

import com.google.android.gms.common.api.Api;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

final class zzkl extends zziw<Integer> implements zzkp<Integer>, zzmc, RandomAccess {
    private static final zzkl zzsl;
    private int size;
    private int[] zzsm;

    static {
        zzkl zzkl = new zzkl(new int[0], 0);
        zzsl = zzkl;
        zzkl.zzbp();
    }

    public zzkl() {
        this(new int[10], 0);
    }

    private final void zzo(int i2, int i3) {
        int i4;
        zzbq();
        if (i2 < 0 || i2 > (i4 = this.size)) {
            throw new IndexOutOfBoundsException(zzq(i2));
        }
        int[] iArr = this.zzsm;
        if (i4 < iArr.length) {
            System.arraycopy(iArr, i2, iArr, i2 + 1, i4 - i2);
        } else {
            int[] iArr2 = new int[(((i4 * 3) / 2) + 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            System.arraycopy(this.zzsm, i2, iArr2, i2 + 1, this.size - i2);
            this.zzsm = iArr2;
        }
        this.zzsm[i2] = i3;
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
        zzo(i2, ((Integer) obj).intValue());
    }

    public final boolean addAll(Collection<? extends Integer> collection) {
        zzbq();
        zzkm.checkNotNull(collection);
        if (!(collection instanceof zzkl)) {
            return super.addAll(collection);
        }
        zzkl zzkl = (zzkl) collection;
        int i2 = zzkl.size;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.size;
        if (Api.BaseClientBuilder.API_PRIORITY_OTHER - i3 >= i2) {
            int i4 = i3 + i2;
            int[] iArr = this.zzsm;
            if (i4 > iArr.length) {
                this.zzsm = Arrays.copyOf(iArr, i4);
            }
            System.arraycopy(zzkl.zzsm, 0, this.zzsm, this.size, zzkl.size);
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
        if (!(obj instanceof zzkl)) {
            return super.equals(obj);
        }
        zzkl zzkl = (zzkl) obj;
        if (this.size != zzkl.size) {
            return false;
        }
        int[] iArr = zzkl.zzsm;
        for (int i2 = 0; i2 < this.size; i2++) {
            if (this.zzsm[i2] != iArr[i2]) {
                return false;
            }
        }
        return true;
    }

    public final /* synthetic */ Object get(int i2) {
        return Integer.valueOf(getInt(i2));
    }

    public final int getInt(int i2) {
        zzp(i2);
        return this.zzsm[i2];
    }

    public final int hashCode() {
        int i2 = 1;
        for (int i3 = 0; i3 < this.size; i3++) {
            i2 = (i2 * 31) + this.zzsm[i3];
        }
        return i2;
    }

    public final /* synthetic */ Object remove(int i2) {
        zzbq();
        zzp(i2);
        int[] iArr = this.zzsm;
        int i3 = iArr[i2];
        int i4 = this.size;
        if (i2 < i4 - 1) {
            System.arraycopy(iArr, i2 + 1, iArr, i2, (i4 - i2) - 1);
        }
        this.size--;
        this.modCount++;
        return Integer.valueOf(i3);
    }

    public final void removeRange(int i2, int i3) {
        zzbq();
        if (i3 >= i2) {
            int[] iArr = this.zzsm;
            System.arraycopy(iArr, i3, iArr, i2, this.size - i3);
            this.size -= i3 - i2;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public final /* synthetic */ Object set(int i2, Object obj) {
        int intValue = ((Integer) obj).intValue();
        zzbq();
        zzp(i2);
        int[] iArr = this.zzsm;
        int i3 = iArr[i2];
        iArr[i2] = intValue;
        return Integer.valueOf(i3);
    }

    public final int size() {
        return this.size;
    }

    public final void zzam(int i2) {
        zzo(this.size, i2);
    }

    public final /* synthetic */ zzkp zzr(int i2) {
        if (i2 >= this.size) {
            return new zzkl(Arrays.copyOf(this.zzsm, i2), this.size);
        }
        throw new IllegalArgumentException();
    }

    private zzkl(int[] iArr, int i2) {
        this.zzsm = iArr;
        this.size = i2;
    }

    public final boolean remove(Object obj) {
        zzbq();
        for (int i2 = 0; i2 < this.size; i2++) {
            if (obj.equals(Integer.valueOf(this.zzsm[i2]))) {
                int[] iArr = this.zzsm;
                System.arraycopy(iArr, i2 + 1, iArr, i2, (this.size - i2) - 1);
                this.size--;
                this.modCount++;
                return true;
            }
        }
        return false;
    }
}
