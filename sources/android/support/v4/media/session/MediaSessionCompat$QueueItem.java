package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaDescriptionCompat;

@SuppressLint({"BanParcelableUsage"})
public final class MediaSessionCompat$QueueItem implements Parcelable {
    public static final Parcelable.Creator<MediaSessionCompat$QueueItem> CREATOR = new a(1);

    /* renamed from: c  reason: collision with root package name */
    public final MediaDescriptionCompat f1895c;

    /* renamed from: d  reason: collision with root package name */
    public final long f1896d;

    public MediaSessionCompat$QueueItem(Parcel parcel) {
        this.f1895c = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
        this.f1896d = parcel.readLong();
    }

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "MediaSession.QueueItem {Description=" + this.f1895c + ", Id=" + this.f1896d + " }";
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        this.f1895c.writeToParcel(parcel, i2);
        parcel.writeLong(this.f1896d);
    }
}
