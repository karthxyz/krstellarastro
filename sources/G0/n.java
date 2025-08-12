package g0;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.MultiInstanceInvalidationService;
import f1.g;

public final class n extends Binder implements i {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ MultiInstanceInvalidationService f4971d;

    public n(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f4971d = multiInstanceInvalidationService;
        attachInterface(this, i.f4950c);
    }

    public final void b(int i2, String[] strArr) {
        g.e(strArr, "tables");
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f4971d;
        synchronized (multiInstanceInvalidationService.f3779f) {
            String str = (String) multiInstanceInvalidationService.f3778d.get(Integer.valueOf(i2));
            if (str == null) {
                Log.w("ROOM", "Remote invalidation client ID not registered");
                return;
            }
            int beginBroadcast = multiInstanceInvalidationService.f3779f.beginBroadcast();
            int i3 = 0;
            while (i3 < beginBroadcast) {
                try {
                    Object broadcastCookie = multiInstanceInvalidationService.f3779f.getBroadcastCookie(i3);
                    g.c(broadcastCookie, "null cannot be cast to non-null type kotlin.Int");
                    Integer num = (Integer) broadcastCookie;
                    int intValue = num.intValue();
                    String str2 = (String) multiInstanceInvalidationService.f3778d.get(num);
                    if (i2 != intValue && g.a(str, str2)) {
                        try {
                            ((h) multiInstanceInvalidationService.f3779f.getBroadcastItem(i3)).a(strArr);
                        } catch (RemoteException e2) {
                            Log.w("ROOM", "Error invoking a remote callback", e2);
                        }
                    }
                    i3++;
                } catch (Throwable th) {
                    multiInstanceInvalidationService.f3779f.finishBroadcast();
                    throw th;
                }
            }
            multiInstanceInvalidationService.f3779f.finishBroadcast();
        }
    }

    public final int c(h hVar, String str) {
        g.e(hVar, "callback");
        int i2 = 0;
        if (str == null) {
            return 0;
        }
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f4971d;
        synchronized (multiInstanceInvalidationService.f3779f) {
            try {
                int i3 = multiInstanceInvalidationService.f3777c + 1;
                multiInstanceInvalidationService.f3777c = i3;
                if (multiInstanceInvalidationService.f3779f.register(hVar, Integer.valueOf(i3))) {
                    multiInstanceInvalidationService.f3778d.put(Integer.valueOf(i3), str);
                    i2 = i3;
                } else {
                    multiInstanceInvalidationService.f3777c--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i2;
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [java.lang.Object, g0.g] */
    /* JADX WARNING: type inference failed for: r0v8, types: [java.lang.Object, g0.g] */
    public final boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
        String str = i.f4950c;
        if (i2 >= 1 && i2 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i2 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        h hVar = null;
        if (i2 == 1) {
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                Object queryLocalInterface = readStrongBinder.queryLocalInterface(h.f4949b);
                if (queryLocalInterface == null || !(queryLocalInterface instanceof h)) {
                    ? obj = new Object();
                    obj.f4948d = readStrongBinder;
                    hVar = obj;
                } else {
                    hVar = (h) queryLocalInterface;
                }
            }
            int c3 = c(hVar, parcel.readString());
            parcel2.writeNoException();
            parcel2.writeInt(c3);
        } else if (i2 == 2) {
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                Object queryLocalInterface2 = readStrongBinder2.queryLocalInterface(h.f4949b);
                if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof h)) {
                    ? obj2 = new Object();
                    obj2.f4948d = readStrongBinder2;
                    hVar = obj2;
                } else {
                    hVar = (h) queryLocalInterface2;
                }
            }
            int readInt = parcel.readInt();
            g.e(hVar, "callback");
            MultiInstanceInvalidationService multiInstanceInvalidationService = this.f4971d;
            synchronized (multiInstanceInvalidationService.f3779f) {
                multiInstanceInvalidationService.f3779f.unregister(hVar);
                String str2 = (String) multiInstanceInvalidationService.f3778d.remove(Integer.valueOf(readInt));
            }
            parcel2.writeNoException();
        } else if (i2 != 3) {
            return super.onTransact(i2, parcel, parcel2, i3);
        } else {
            b(parcel.readInt(), parcel.createStringArray());
        }
        return true;
    }

    public final IBinder asBinder() {
        return this;
    }
}
