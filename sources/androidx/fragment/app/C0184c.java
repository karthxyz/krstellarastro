package androidx.fragment.app;

import H0.C0064v1;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* renamed from: androidx.fragment.app.c  reason: case insensitive filesystem */
public final class C0184c implements Parcelable {
    public static final Parcelable.Creator<C0184c> CREATOR = new C0064v1(11);

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f3250c;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f3251d;

    public C0184c(Parcel parcel) {
        this.f3250c = parcel.createStringArrayList();
        this.f3251d = parcel.createTypedArrayList(C0183b.CREATOR);
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeStringList(this.f3250c);
        parcel.writeTypedList(this.f3251d);
    }
}
