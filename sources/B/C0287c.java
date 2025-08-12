package b;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: b.c  reason: case insensitive filesystem */
public final class C0287c extends Binder implements C0286b {

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ int f4085e = 0;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0288d f4086d;

    public C0287c(C0288d dVar) {
        this.f4086d = dVar;
        attachInterface(this, C0286b.f4084a);
    }

    public final boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
        Object obj;
        String str = C0286b.f4084a;
        if (i2 >= 1 && i2 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i2 == 1598968902) {
            parcel2.writeString(str);
            return true;
        } else if (i2 != 1) {
            return super.onTransact(i2, parcel, parcel2, i3);
        } else {
            int readInt = parcel.readInt();
            Parcelable.Creator creator = Bundle.CREATOR;
            if (parcel.readInt() != 0) {
                obj = creator.createFromParcel(parcel);
            } else {
                obj = null;
            }
            C0288d dVar = this.f4086d;
            dVar.getClass();
            dVar.a(readInt, (Bundle) obj);
            return true;
        }
    }

    public final IBinder asBinder() {
        return this;
    }
}
