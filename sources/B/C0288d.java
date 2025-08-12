package b;

import H0.C0064v1;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: b.d  reason: case insensitive filesystem */
public class C0288d implements Parcelable {
    public static final Parcelable.Creator<C0288d> CREATOR = new C0064v1(18);

    /* renamed from: c  reason: collision with root package name */
    public C0286b f4087c;

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        synchronized (this) {
            try {
                if (this.f4087c == null) {
                    this.f4087c = new C0287c(this);
                }
                parcel.writeStrongBinder(this.f4087c.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(int i2, Bundle bundle) {
    }
}
