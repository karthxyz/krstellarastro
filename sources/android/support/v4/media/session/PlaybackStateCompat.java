package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

@SuppressLint({"BanParcelableUsage"})
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a(4);

    /* renamed from: c  reason: collision with root package name */
    public final int f1904c;

    /* renamed from: d  reason: collision with root package name */
    public final long f1905d;

    /* renamed from: f  reason: collision with root package name */
    public final long f1906f;
    public final float g;

    /* renamed from: i  reason: collision with root package name */
    public final long f1907i;

    /* renamed from: j  reason: collision with root package name */
    public final int f1908j;

    /* renamed from: o  reason: collision with root package name */
    public final CharSequence f1909o;

    /* renamed from: p  reason: collision with root package name */
    public final long f1910p;

    /* renamed from: q  reason: collision with root package name */
    public final ArrayList f1911q;

    /* renamed from: r  reason: collision with root package name */
    public final long f1912r;

    /* renamed from: s  reason: collision with root package name */
    public final Bundle f1913s;

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new Object();

        /* renamed from: c  reason: collision with root package name */
        public final String f1914c;

        /* renamed from: d  reason: collision with root package name */
        public final CharSequence f1915d;

        /* renamed from: f  reason: collision with root package name */
        public final int f1916f;
        public final Bundle g;

        public CustomAction(Parcel parcel) {
            this.f1914c = parcel.readString();
            this.f1915d = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f1916f = parcel.readInt();
            this.g = parcel.readBundle(b.class.getClassLoader());
        }

        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + this.f1915d + ", mIcon=" + this.f1916f + ", mExtras=" + this.g;
        }

        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.writeString(this.f1914c);
            TextUtils.writeToParcel(this.f1915d, parcel, i2);
            parcel.writeInt(this.f1916f);
            parcel.writeBundle(this.g);
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f1904c = parcel.readInt();
        this.f1905d = parcel.readLong();
        this.g = parcel.readFloat();
        this.f1910p = parcel.readLong();
        this.f1906f = parcel.readLong();
        this.f1907i = parcel.readLong();
        this.f1909o = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f1911q = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f1912r = parcel.readLong();
        this.f1913s = parcel.readBundle(b.class.getClassLoader());
        this.f1908j = parcel.readInt();
    }

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "PlaybackState {state=" + this.f1904c + ", position=" + this.f1905d + ", buffered position=" + this.f1906f + ", speed=" + this.g + ", updated=" + this.f1910p + ", actions=" + this.f1907i + ", error code=" + this.f1908j + ", error message=" + this.f1909o + ", custom actions=" + this.f1911q + ", active item id=" + this.f1912r + "}";
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f1904c);
        parcel.writeLong(this.f1905d);
        parcel.writeFloat(this.g);
        parcel.writeLong(this.f1910p);
        parcel.writeLong(this.f1906f);
        parcel.writeLong(this.f1907i);
        TextUtils.writeToParcel(this.f1909o, parcel, i2);
        parcel.writeTypedList(this.f1911q);
        parcel.writeLong(this.f1912r);
        parcel.writeBundle(this.f1913s);
        parcel.writeInt(this.f1908j);
    }
}
