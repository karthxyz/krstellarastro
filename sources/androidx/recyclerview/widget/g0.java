package androidx.recyclerview.widget;

import R.b;
import R.c;
import android.os.Parcel;
import android.os.Parcelable;

public final class g0 extends c {
    public static final Parcelable.Creator<g0> CREATOR = new b(4);

    /* renamed from: c  reason: collision with root package name */
    public Parcelable f3610c;

    public g0(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f3610c = parcel.readParcelable(classLoader == null ? V.class.getClassLoader() : classLoader);
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
        parcel.writeParcelable(this.f3610c, 0);
    }
}
