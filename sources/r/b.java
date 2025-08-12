package R;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.appcompat.widget.t1;
import androidx.coordinatorlayout.widget.h;
import androidx.fragment.app.C0206z;
import androidx.recyclerview.widget.g0;
import s0.n;

public final class b implements Parcelable.ClassLoaderCreator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1768a;

    public /* synthetic */ b(int i2) {
        this.f1768a = i2;
    }

    /* JADX WARNING: type inference failed for: r0v9, types: [android.view.View$BaseSavedState, s0.n, java.lang.Object] */
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f1768a) {
            case 0:
                if (parcel.readParcelable((ClassLoader) null) == null) {
                    return c.EMPTY_STATE;
                }
                throw new IllegalStateException("superState must be null");
            case 1:
                return new t1(parcel, (ClassLoader) null);
            case 2:
                return new h(parcel, (ClassLoader) null);
            case 3:
                return new C0206z(parcel, (ClassLoader) null);
            case 4:
                return new g0(parcel, (ClassLoader) null);
            case 5:
                return new q0.h(parcel, (ClassLoader) null);
            default:
                if (Build.VERSION.SDK_INT >= 24) {
                    return new n(parcel, (ClassLoader) null);
                }
                ? baseSavedState = new View.BaseSavedState(parcel);
                baseSavedState.f5417c = parcel.readInt();
                baseSavedState.f5418d = parcel.readInt();
                baseSavedState.f5419f = parcel.readParcelable((ClassLoader) null);
                return baseSavedState;
        }
    }

    public final Object[] newArray(int i2) {
        switch (this.f1768a) {
            case 0:
                return new c[i2];
            case 1:
                return new t1[i2];
            case 2:
                return new h[i2];
            case 3:
                return new C0206z[i2];
            case 4:
                return new g0[i2];
            case 5:
                return new q0.h[i2];
            default:
                return new n[i2];
        }
    }

    /* JADX WARNING: type inference failed for: r0v7, types: [android.view.View$BaseSavedState, s0.n, java.lang.Object] */
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f1768a) {
            case 0:
                if (parcel.readParcelable(classLoader) == null) {
                    return c.EMPTY_STATE;
                }
                throw new IllegalStateException("superState must be null");
            case 1:
                return new t1(parcel, classLoader);
            case 2:
                return new h(parcel, classLoader);
            case 3:
                return new C0206z(parcel, classLoader);
            case 4:
                return new g0(parcel, classLoader);
            case 5:
                return new q0.h(parcel, classLoader);
            default:
                if (Build.VERSION.SDK_INT >= 24) {
                    return new n(parcel, classLoader);
                }
                ? baseSavedState = new View.BaseSavedState(parcel);
                baseSavedState.f5417c = parcel.readInt();
                baseSavedState.f5418d = parcel.readInt();
                baseSavedState.f5419f = parcel.readParcelable((ClassLoader) null);
                return baseSavedState;
        }
    }
}
