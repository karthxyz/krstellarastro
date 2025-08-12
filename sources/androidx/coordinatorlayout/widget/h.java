package androidx.coordinatorlayout.widget;

import R.b;
import R.c;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;

public final class h extends c {
    public static final Parcelable.Creator<h> CREATOR = new b(2);

    /* renamed from: c  reason: collision with root package name */
    public SparseArray f2834c;

    public h(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int readInt = parcel.readInt();
        int[] iArr = new int[readInt];
        parcel.readIntArray(iArr);
        Parcelable[] readParcelableArray = parcel.readParcelableArray(classLoader);
        this.f2834c = new SparseArray(readInt);
        for (int i2 = 0; i2 < readInt; i2++) {
            this.f2834c.append(iArr[i2], readParcelableArray[i2]);
        }
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
        SparseArray sparseArray = this.f2834c;
        int size = sparseArray != null ? sparseArray.size() : 0;
        parcel.writeInt(size);
        int[] iArr = new int[size];
        Parcelable[] parcelableArr = new Parcelable[size];
        for (int i3 = 0; i3 < size; i3++) {
            iArr[i3] = this.f2834c.keyAt(i3);
            parcelableArr[i3] = (Parcelable) this.f2834c.valueAt(i3);
        }
        parcel.writeIntArray(iArr);
        parcel.writeParcelableArray(parcelableArr, i2);
    }
}
