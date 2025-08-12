package com.google.android.gms.internal.drive;

import com.google.android.gms.common.api.Api;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

final class zzkh extends zziw<Float> implements zzkp<Float>, zzmc, RandomAccess {
    private static final zzkh zzrm;
    private int size;
    private float[] zzrn;

    static {
        zzkh zzkh = new zzkh(new float[0], 0);
        zzrm = zzkh;
        zzkh.zzbp();
    }

    public zzkh() {
        this(new float[10], 0);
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
        zzc(i2, ((Float) obj).floatValue());
    }

    public final boolean addAll(Collection<? extends Float> collection) {
        zzbq();
        zzkm.checkNotNull(collection);
        if (!(collection instanceof zzkh)) {
            return super.addAll(collection);
        }
        zzkh zzkh = (zzkh) collection;
        int i2 = zzkh.size;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.size;
        if (Api.BaseClientBuilder.API_PRIORITY_OTHER - i3 >= i2) {
            int i4 = i3 + i2;
            float[] fArr = this.zzrn;
            if (i4 > fArr.length) {
                this.zzrn = Arrays.copyOf(fArr, i4);
            }
            System.arraycopy(zzkh.zzrn, 0, this.zzrn, this.size, zzkh.size);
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
        if (!(obj instanceof zzkh)) {
            return super.equals(obj);
        }
        zzkh zzkh = (zzkh) obj;
        if (this.size != zzkh.size) {
            return false;
        }
        float[] fArr = zzkh.zzrn;
        for (int i2 = 0; i2 < this.size; i2++) {
            if (Float.floatToIntBits(this.zzrn[i2]) != Float.floatToIntBits(fArr[i2])) {
                return false;
            }
        }
        return true;
    }

    public final /* synthetic */ Object get(int i2) {
        zzp(i2);
        return Float.valueOf(this.zzrn[i2]);
    }

    public final int hashCode() {
        int i2 = 1;
        for (int i3 = 0; i3 < this.size; i3++) {
            i2 = (i2 * 31) + Float.floatToIntBits(this.zzrn[i3]);
        }
        return i2;
    }

    public final /* synthetic */ Object remove(int i2) {
        zzbq();
        zzp(i2);
        float[] fArr = this.zzrn;
        float f2 = fArr[i2];
        int i3 = this.size;
        if (i2 < i3 - 1) {
            System.arraycopy(fArr, i2 + 1, fArr, i2, (i3 - i2) - 1);
        }
        this.size--;
        this.modCount++;
        return Float.valueOf(f2);
    }

    public final void removeRange(int i2, int i3) {
        zzbq();
        if (i3 >= i2) {
            float[] fArr = this.zzrn;
            System.arraycopy(fArr, i3, fArr, i2, this.size - i3);
            this.size -= i3 - i2;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public final /* synthetic */ Object set(int i2, Object obj) {
        float floatValue = ((Float) obj).floatValue();
        zzbq();
        zzp(i2);
        float[] fArr = this.zzrn;
        float f2 = fArr[i2];
        fArr[i2] = floatValue;
        return Float.valueOf(f2);
    }

    public final int size() {
        return this.size;
    }

    public final void zzc(float f2) {
        zzc(this.size, f2);
    }

    public final /* synthetic */ zzkp zzr(int i2) {
        if (i2 >= this.size) {
            return new zzkh(Arrays.copyOf(this.zzrn, i2), this.size);
        }
        throw new IllegalArgumentException();
    }

    private zzkh(float[] fArr, int i2) {
        this.zzrn = fArr;
        this.size = i2;
    }

    private final void zzc(int i2, float f2) {
        int i3;
        zzbq();
        if (i2 < 0 || i2 > (i3 = this.size)) {
            throw new IndexOutOfBoundsException(zzq(i2));
        }
        float[] fArr = this.zzrn;
        if (i3 < fArr.length) {
            System.arraycopy(fArr, i2, fArr, i2 + 1, i3 - i2);
        } else {
            float[] fArr2 = new float[(((i3 * 3) / 2) + 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i2);
            System.arraycopy(this.zzrn, i2, fArr2, i2 + 1, this.size - i2);
            this.zzrn = fArr2;
        }
        this.zzrn[i2] = f2;
        this.size++;
        this.modCount++;
    }

    public final boolean remove(Object obj) {
        zzbq();
        for (int i2 = 0; i2 < this.size; i2++) {
            if (obj.equals(Float.valueOf(this.zzrn[i2]))) {
                float[] fArr = this.zzrn;
                System.arraycopy(fArr, i2 + 1, fArr, i2, (this.size - i2) - 1);
                this.size--;
                this.modCount++;
                return true;
            }
        }
        return false;
    }
}
