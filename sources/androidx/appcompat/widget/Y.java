package androidx.appcompat.widget;

import H0.C0064v1;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

public final class Y extends View.BaseSavedState {
    public static final Parcelable.Creator<Y> CREATOR = new C0064v1(9);

    /* renamed from: c  reason: collision with root package name */
    public boolean f2376c;

    public final void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
        parcel.writeByte(this.f2376c ? (byte) 1 : 0);
    }
}
