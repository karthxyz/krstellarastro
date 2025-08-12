package android.support.v4.media;

import H0.C0064v1;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
public class MediaBrowserCompat$MediaItem implements Parcelable {
    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new C0064v1(2);

    /* renamed from: c  reason: collision with root package name */
    public final int f1882c;

    /* renamed from: d  reason: collision with root package name */
    public final MediaDescriptionCompat f1883d;

    public MediaBrowserCompat$MediaItem(Parcel parcel) {
        this.f1882c = parcel.readInt();
        this.f1883d = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
    }

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "MediaItem{mFlags=" + this.f1882c + ", mDescription=" + this.f1883d + '}';
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f1882c);
        this.f1883d.writeToParcel(parcel, i2);
    }
}
