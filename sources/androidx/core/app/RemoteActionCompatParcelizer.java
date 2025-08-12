package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import p0.C0386a;
import p0.b;

public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(C0386a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        Object obj = remoteActionCompat.f2841a;
        boolean z2 = true;
        if (aVar.e(1)) {
            obj = aVar.h();
        }
        remoteActionCompat.f2841a = (IconCompat) obj;
        CharSequence charSequence = remoteActionCompat.f2842b;
        if (aVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).f5290e);
        }
        remoteActionCompat.f2842b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f2843c;
        if (aVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).f5290e);
        }
        remoteActionCompat.f2843c = charSequence2;
        remoteActionCompat.f2844d = (PendingIntent) aVar.g(remoteActionCompat.f2844d, 4);
        boolean z3 = remoteActionCompat.f2845e;
        if (aVar.e(5)) {
            if (((b) aVar).f5290e.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        remoteActionCompat.f2845e = z3;
        boolean z4 = remoteActionCompat.f2846f;
        if (aVar.e(6)) {
            if (((b) aVar).f5290e.readInt() == 0) {
                z2 = false;
            }
            z4 = z2;
        }
        remoteActionCompat.f2846f = z4;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, C0386a aVar) {
        aVar.getClass();
        IconCompat iconCompat = remoteActionCompat.f2841a;
        aVar.i(1);
        aVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.f2842b;
        aVar.i(2);
        Parcel parcel = ((b) aVar).f5290e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f2843c;
        aVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        aVar.k(remoteActionCompat.f2844d, 4);
        boolean z2 = remoteActionCompat.f2845e;
        aVar.i(5);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = remoteActionCompat.f2846f;
        aVar.i(6);
        parcel.writeInt(z3 ? 1 : 0);
    }
}
