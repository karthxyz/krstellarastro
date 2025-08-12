package H0;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

public final class w1 extends View.BaseSavedState {
    public static final Parcelable.Creator<w1> CREATOR = new C0064v1(0);

    /* renamed from: c  reason: collision with root package name */
    public final int f1164c;

    /* renamed from: d  reason: collision with root package name */
    public final int f1165d;

    public w1(Parcel parcel) {
        super(parcel);
        this.f1164c = parcel.readInt();
        this.f1165d = parcel.readInt();
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
        parcel.writeInt(this.f1164c);
        parcel.writeInt(this.f1165d);
    }

    public w1(Parcelable parcelable, int i2, int i3) {
        super(parcelable);
        this.f1164c = i2;
        this.f1165d = i3;
    }
}
