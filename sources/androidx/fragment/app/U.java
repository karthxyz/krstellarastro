package androidx.fragment.app;

import H0.C0064v1;
import android.os.Parcel;
import android.os.Parcelable;

public final class U implements Parcelable {
    public static final Parcelable.Creator<U> CREATOR = new C0064v1(12);

    /* renamed from: c  reason: collision with root package name */
    public String f3179c;

    /* renamed from: d  reason: collision with root package name */
    public int f3180d;

    public U(String str, int i2) {
        this.f3179c = str;
        this.f3180d = i2;
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f3179c);
        parcel.writeInt(this.f3180d);
    }
}
