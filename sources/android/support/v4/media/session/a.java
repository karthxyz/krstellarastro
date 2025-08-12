package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;

public final class a implements Parcelable.Creator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1917a;

    public /* synthetic */ a(int i2) {
        this.f1917a = i2;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v5, types: [android.support.v4.media.session.ParcelableVolumeInfo, java.lang.Object] */
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f1917a) {
            case 0:
                ? obj = new Object();
                obj.f1897c = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
                return obj;
            case 1:
                return new MediaSessionCompat$QueueItem(parcel);
            case 2:
                return new MediaSessionCompat$Token(parcel.readParcelable((ClassLoader) null));
            case 3:
                ? obj2 = new Object();
                obj2.f1900c = parcel.readInt();
                obj2.f1902f = parcel.readInt();
                obj2.g = parcel.readInt();
                obj2.f1903i = parcel.readInt();
                obj2.f1901d = parcel.readInt();
                return obj2;
            default:
                return new PlaybackStateCompat(parcel);
        }
    }

    public final Object[] newArray(int i2) {
        switch (this.f1917a) {
            case 0:
                return new MediaSessionCompat$ResultReceiverWrapper[i2];
            case 1:
                return new MediaSessionCompat$QueueItem[i2];
            case 2:
                return new MediaSessionCompat$Token[i2];
            case 3:
                return new ParcelableVolumeInfo[i2];
            default:
                return new PlaybackStateCompat[i2];
        }
    }
}
