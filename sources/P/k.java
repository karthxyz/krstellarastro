package P;

import H0.C0064v1;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.google.common.math.a;

public final class k extends View.BaseSavedState {
    public static final Parcelable.Creator<k> CREATOR = new C0064v1(1);

    /* renamed from: c  reason: collision with root package name */
    public int f1759c;

    public final String toString() {
        StringBuilder sb = new StringBuilder("HorizontalScrollView.SavedState{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" scrollPosition=");
        return a.i(sb, this.f1759c, "}");
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
        parcel.writeInt(this.f1759c);
    }
}
