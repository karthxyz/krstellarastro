package androidx.appcompat.widget;

import R.b;
import R.c;
import android.os.Parcel;
import android.os.Parcelable;

public final class t1 extends c {
    public static final Parcelable.Creator<t1> CREATOR = new b(1);

    /* renamed from: c  reason: collision with root package name */
    public int f2512c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f2513d;

    public t1(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f2512c = parcel.readInt();
        this.f2513d = parcel.readInt() != 0;
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
        parcel.writeInt(this.f2512c);
        parcel.writeInt(this.f2513d ? 1 : 0);
    }
}
