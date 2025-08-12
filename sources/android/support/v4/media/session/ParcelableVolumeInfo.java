package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new a(3);

    /* renamed from: c  reason: collision with root package name */
    public int f1900c;

    /* renamed from: d  reason: collision with root package name */
    public int f1901d;

    /* renamed from: f  reason: collision with root package name */
    public int f1902f;
    public int g;

    /* renamed from: i  reason: collision with root package name */
    public int f1903i;

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f1900c);
        parcel.writeInt(this.f1902f);
        parcel.writeInt(this.g);
        parcel.writeInt(this.f1903i);
        parcel.writeInt(this.f1901d);
    }
}
