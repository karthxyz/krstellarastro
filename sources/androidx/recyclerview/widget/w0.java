package androidx.recyclerview.widget;

import H0.C0064v1;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

public final class w0 implements Parcelable {
    public static final Parcelable.Creator<w0> CREATOR = new C0064v1(17);

    /* renamed from: c  reason: collision with root package name */
    public int f3743c;

    /* renamed from: d  reason: collision with root package name */
    public int f3744d;

    /* renamed from: f  reason: collision with root package name */
    public int f3745f;
    public int[] g;

    /* renamed from: i  reason: collision with root package name */
    public int f3746i;

    /* renamed from: j  reason: collision with root package name */
    public int[] f3747j;

    /* renamed from: o  reason: collision with root package name */
    public List f3748o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f3749p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f3750q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f3751r;

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f3743c);
        parcel.writeInt(this.f3744d);
        parcel.writeInt(this.f3745f);
        if (this.f3745f > 0) {
            parcel.writeIntArray(this.g);
        }
        parcel.writeInt(this.f3746i);
        if (this.f3746i > 0) {
            parcel.writeIntArray(this.f3747j);
        }
        parcel.writeInt(this.f3749p ? 1 : 0);
        parcel.writeInt(this.f3750q ? 1 : 0);
        parcel.writeInt(this.f3751r ? 1 : 0);
        parcel.writeList(this.f3748o);
    }
}
