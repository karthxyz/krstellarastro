package androidx.appcompat.widget;

import H0.C0064v1;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: androidx.appcompat.widget.m  reason: case insensitive filesystem */
public final class C0114m implements Parcelable {
    public static final Parcelable.Creator<C0114m> CREATOR = new C0064v1(8);

    /* renamed from: c  reason: collision with root package name */
    public int f2449c;

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f2449c);
    }
}
