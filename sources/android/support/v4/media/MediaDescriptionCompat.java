package android.support.v4.media;

import H0.C0064v1;
import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new C0064v1(3);

    /* renamed from: c  reason: collision with root package name */
    public final String f1884c;

    /* renamed from: d  reason: collision with root package name */
    public final CharSequence f1885d;

    /* renamed from: f  reason: collision with root package name */
    public final CharSequence f1886f;
    public final CharSequence g;

    /* renamed from: i  reason: collision with root package name */
    public final Bitmap f1887i;

    /* renamed from: j  reason: collision with root package name */
    public final Uri f1888j;

    /* renamed from: o  reason: collision with root package name */
    public final Bundle f1889o;

    /* renamed from: p  reason: collision with root package name */
    public final Uri f1890p;

    /* renamed from: q  reason: collision with root package name */
    public MediaDescription f1891q;

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f1884c = str;
        this.f1885d = charSequence;
        this.f1886f = charSequence2;
        this.g = charSequence3;
        this.f1887i = bitmap;
        this.f1888j = uri;
        this.f1889o = bundle;
        this.f1890p = uri2;
    }

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return this.f1885d + ", " + this.f1886f + ", " + this.g;
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        MediaDescription mediaDescription = this.f1891q;
        if (mediaDescription == null) {
            MediaDescription.Builder b3 = a.b();
            a.n(b3, this.f1884c);
            a.p(b3, this.f1885d);
            a.o(b3, this.f1886f);
            a.j(b3, this.g);
            a.l(b3, this.f1887i);
            a.m(b3, this.f1888j);
            a.k(b3, this.f1889o);
            b.b(b3, this.f1890p);
            mediaDescription = a.a(b3);
            this.f1891q = mediaDescription;
        }
        mediaDescription.writeToParcel(parcel, i2);
    }
}
