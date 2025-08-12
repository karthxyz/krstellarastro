package androidx.recyclerview.widget;

import H0.C0064v1;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: androidx.recyclerview.widget.y  reason: case insensitive filesystem */
public final class C0259y implements Parcelable {
    public static final Parcelable.Creator<C0259y> CREATOR = new C0064v1(15);

    /* renamed from: c  reason: collision with root package name */
    public int f3769c;

    /* renamed from: d  reason: collision with root package name */
    public int f3770d;

    /* renamed from: f  reason: collision with root package name */
    public boolean f3771f;

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f3769c);
        parcel.writeInt(this.f3770d);
        parcel.writeInt(this.f3771f ? 1 : 0);
    }
}
