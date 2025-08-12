package androidx.fragment.app;

import R.b;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: androidx.fragment.app.z  reason: case insensitive filesystem */
public final class C0206z implements Parcelable {
    public static final Parcelable.Creator<C0206z> CREATOR = new b(3);

    /* renamed from: c  reason: collision with root package name */
    public final Bundle f3391c;

    public C0206z(Bundle bundle) {
        this.f3391c = bundle;
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeBundle(this.f3391c);
    }

    public C0206z(Parcel parcel, ClassLoader classLoader) {
        Bundle readBundle = parcel.readBundle();
        this.f3391c = readBundle;
        if (classLoader != null && readBundle != null) {
            readBundle.setClassLoader(classLoader);
        }
    }
}
