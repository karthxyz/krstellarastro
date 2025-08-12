package s0;

import R.b;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

public final class n extends View.BaseSavedState {
    public static final Parcelable.Creator<n> CREATOR = new b(6);

    /* renamed from: c  reason: collision with root package name */
    public int f5417c;

    /* renamed from: d  reason: collision with root package name */
    public int f5418d;

    /* renamed from: f  reason: collision with root package name */
    public Parcelable f5419f;

    public n(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f5417c = parcel.readInt();
        this.f5418d = parcel.readInt();
        this.f5419f = parcel.readParcelable(classLoader);
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
        parcel.writeInt(this.f5417c);
        parcel.writeInt(this.f5418d);
        parcel.writeParcelable(this.f5419f, i2);
    }
}
