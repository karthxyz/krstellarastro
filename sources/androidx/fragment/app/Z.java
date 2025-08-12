package androidx.fragment.app;

import H0.C0064v1;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

public final class Z implements Parcelable {
    public static final Parcelable.Creator<Z> CREATOR = new C0064v1(13);

    /* renamed from: c  reason: collision with root package name */
    public ArrayList f3221c;

    /* renamed from: d  reason: collision with root package name */
    public ArrayList f3222d;

    /* renamed from: f  reason: collision with root package name */
    public C0183b[] f3223f;
    public int g;

    /* renamed from: i  reason: collision with root package name */
    public String f3224i;

    /* renamed from: j  reason: collision with root package name */
    public ArrayList f3225j;

    /* renamed from: o  reason: collision with root package name */
    public ArrayList f3226o;

    /* renamed from: p  reason: collision with root package name */
    public ArrayList f3227p;

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeStringList(this.f3221c);
        parcel.writeStringList(this.f3222d);
        parcel.writeTypedArray(this.f3223f, i2);
        parcel.writeInt(this.g);
        parcel.writeString(this.f3224i);
        parcel.writeStringList(this.f3225j);
        parcel.writeTypedList(this.f3226o);
        parcel.writeTypedList(this.f3227p);
    }
}
