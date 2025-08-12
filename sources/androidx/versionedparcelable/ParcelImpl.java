package androidx.versionedparcelable;

import H0.C0064v1;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import p0.b;
import p0.c;

@SuppressLint({"BanParcelableUsage"})
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new C0064v1(19);

    /* renamed from: c  reason: collision with root package name */
    public final c f3953c;

    public ParcelImpl(Parcel parcel) {
        this.f3953c = new b(parcel).h();
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        new b(parcel).l(this.f3953c);
    }
}
