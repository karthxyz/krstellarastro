package g0;

import android.os.IBinder;
import android.os.Parcel;

public final class g implements h {

    /* renamed from: d  reason: collision with root package name */
    public IBinder f4948d;

    public final void a(String[] strArr) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(h.f4949b);
            obtain.writeStringArray(strArr);
            this.f4948d.transact(1, obtain, (Parcel) null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public final IBinder asBinder() {
        return this.f4948d;
    }
}
