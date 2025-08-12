package com.google.android.gms.internal.drive;

import com.google.android.gms.common.api.Api;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

final class zzju extends zziw<Double> implements zzkp<Double>, zzmc, RandomAccess {
    private static final zzju zzoi;
    private int size;
    private double[] zzoj;

    static {
        zzju zzju = new zzju(new double[0], 0);
        zzoi = zzju;
        zzju.zzbp();
    }

    public zzju() {
        this(new double[10], 0);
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
        zzc(i2, ((Double) obj).doubleValue());
    }

    public final boolean addAll(Collection<? extends Double> collection) {
        zzbq();
        zzkm.checkNotNull(collection);
        if (!(collection instanceof zzju)) {
            return super.addAll(collection);
        }
        zzju zzju = (zzju) collection;
        int i2 = zzju.size;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.size;
        if (Api.BaseClientBuilder.API_PRIORITY_OTHER - i3 >= i2) {
            int i4 = i3 + i2;
            double[] dArr = this.zzoj;
            if (i4 > dArr.length) {
                this.zzoj = Arrays.copyOf(dArr, i4);
            }
            System.arraycopy(zzju.zzoj, 0, this.zzoj, this.size, zzju.size);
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
        if (!(obj instanceof zzju)) {
            return super.equals(obj);
        }
        zzju zzju = (zzju) obj;
        if (this.size != zzju.size) {
            return false;
        }
        double[] dArr = zzju.zzoj;
        for (int i2 = 0; i2 < this.size; i2++) {
            if (Double.doubleToLongBits(this.zzoj[i2]) != Double.doubleToLongBits(dArr[i2])) {
                return false;
            }
        }
        return true;
    }

    public final /* synthetic */ Object get(int i2) {
        zzp(i2);
        return Double.valueOf(this.zzoj[i2]);
    }

    public final int hashCode() {
        int i2 = 1;
        for (int i3 = 0; i3 < this.size; i3++) {
            i2 = (i2 * 31) + zzkm.zzu(Double.doubleToLongBits(this.zzoj[i3]));
        }
        return i2;
    }

    public final /* synthetic */ Object remove(int i2) {
        zzbq();
        zzp(i2);
        double[] dArr = this.zzoj;
        double d2 = dArr[i2];
        int i3 = this.size;
        if (i2 < i3 - 1) {
            System.arraycopy(dArr, i2 + 1, dArr, i2, (i3 - i2) - 1);
        }
        this.size--;
        this.modCount++;
        return Double.valueOf(d2);
    }

    public final void removeRange(int i2, int i3) {
        zzbq();
        if (i3 >= i2) {
            double[] dArr = this.zzoj;
            System.arraycopy(dArr, i3, dArr, i2, this.size - i3);
            this.size -= i3 - i2;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public final /* synthetic */ Object set(int i2, Object obj) {
        double doubleValue = ((Double) obj).doubleValue();
        zzbq();
        zzp(i2);
        double[] dArr = this.zzoj;
        double d2 = dArr[i2];
        dArr[i2] = doubleValue;
        return Double.valueOf(d2);
    }

    public final int size() {
        return this.size;
    }

    public final void zzc(double d2) {
        zzc(this.size, d2);
    }

    public final /* synthetic */ zzkp zzr(int i2) {
        if (i2 >= this.size) {
            return new zzju(Arrays.copyOf(this.zzoj, i2), this.size);
        }
        throw new IllegalArgumentException();
    }

    private zzju(double[] dArr, int i2) {
        this.zzoj = dArr;
        this.size = i2;
    }

    private final void zzc(int i2, double d2) {
        int i3;
        zzbq();
        if (i2 < 0 || i2 > (i3 = this.size)) {
            throw new IndexOutOfBoundsException(zzq(i2));
        }
        double[] dArr = this.zzoj;
        if (i3 < dArr.length) {
            System.arraycopy(dArr, i2, dArr, i2 + 1, i3 - i2);
        } else {
            double[] dArr2 = new double[(((i3 * 3) / 2) + 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i2);
            System.arraycopy(this.zzoj, i2, dArr2, i2 + 1, this.size - i2);
            this.zzoj = dArr2;
        }
        this.zzoj[i2] = d2;
        this.size++;
        this.modCount++;
    }

    public final boolean remove(Object obj) {
        zzbq();
        for (int i2 = 0; i2 < this.size; i2++) {
            if (obj.equals(Double.valueOf(this.zzoj[i2]))) {
                double[] dArr = this.zzoj;
                System.arraycopy(dArr, i2 + 1, dArr, i2, (this.size - i2) - 1);
                this.size--;
                this.modCount++;
                return true;
            }
        }
        return false;
    }
}
