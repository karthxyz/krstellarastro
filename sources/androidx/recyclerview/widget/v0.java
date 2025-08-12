package androidx.recyclerview.widget;

import H0.C0064v1;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class v0 implements Parcelable {
    public static final Parcelable.Creator<v0> CREATOR = new C0064v1(16);

    /* renamed from: c  reason: collision with root package name */
    public int f3736c;

    /* renamed from: d  reason: collision with root package name */
    public int f3737d;

    /* renamed from: f  reason: collision with root package name */
    public int[] f3738f;
    public boolean g;

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.f3736c + ", mGapDir=" + this.f3737d + ", mHasUnwantedGapAfter=" + this.g + ", mGapPerSpan=" + Arrays.toString(this.f3738f) + '}';
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f3736c);
        parcel.writeInt(this.f3737d);
        parcel.writeInt(this.g ? 1 : 0);
        int[] iArr = this.f3738f;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(iArr.length);
        parcel.writeIntArray(this.f3738f);
    }
}
