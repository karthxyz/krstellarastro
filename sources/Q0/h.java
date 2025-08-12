package q0;

import R.b;
import R.c;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.math.a;

public final class h extends c {
    public static final Parcelable.Creator<h> CREATOR = new b(5);

    /* renamed from: c  reason: collision with root package name */
    public int f5310c;

    /* renamed from: d  reason: collision with root package name */
    public Parcelable f5311d;

    /* renamed from: f  reason: collision with root package name */
    public final ClassLoader f5312f;

    public h(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        classLoader = classLoader == null ? h.class.getClassLoader() : classLoader;
        this.f5310c = parcel.readInt();
        this.f5311d = parcel.readParcelable(classLoader);
        this.f5312f = classLoader;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentPager.SavedState{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" position=");
        return a.i(sb, this.f5310c, "}");
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
        parcel.writeInt(this.f5310c);
        parcel.writeParcelable(this.f5311d, i2);
    }
}
