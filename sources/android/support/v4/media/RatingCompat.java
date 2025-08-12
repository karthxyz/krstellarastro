package android.support.v4.media;

import H0.C0064v1;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new C0064v1(5);

    /* renamed from: c  reason: collision with root package name */
    public final int f1893c;

    /* renamed from: d  reason: collision with root package name */
    public final float f1894d;

    public RatingCompat(int i2, float f2) {
        this.f1893c = i2;
        this.f1894d = f2;
    }

    public final int describeContents() {
        return this.f1893c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rating:style=");
        sb.append(this.f1893c);
        sb.append(" rating=");
        float f2 = this.f1894d;
        sb.append(f2 < 0.0f ? "unrated" : String.valueOf(f2));
        return sb.toString();
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f1893c);
        parcel.writeFloat(this.f1894d);
    }
}
