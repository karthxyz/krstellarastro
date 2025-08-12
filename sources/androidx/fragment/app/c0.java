package androidx.fragment.app;

import H0.C0064v1;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

public final class c0 implements Parcelable {
    public static final Parcelable.Creator<c0> CREATOR = new C0064v1(14);

    /* renamed from: c  reason: collision with root package name */
    public final String f3252c;

    /* renamed from: d  reason: collision with root package name */
    public final String f3253d;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f3254f;
    public final int g;

    /* renamed from: i  reason: collision with root package name */
    public final int f3255i;

    /* renamed from: j  reason: collision with root package name */
    public final String f3256j;

    /* renamed from: o  reason: collision with root package name */
    public final boolean f3257o;

    /* renamed from: p  reason: collision with root package name */
    public final boolean f3258p;

    /* renamed from: q  reason: collision with root package name */
    public final boolean f3259q;

    /* renamed from: r  reason: collision with root package name */
    public final Bundle f3260r;

    /* renamed from: s  reason: collision with root package name */
    public final boolean f3261s;

    /* renamed from: t  reason: collision with root package name */
    public final int f3262t;

    /* renamed from: u  reason: collision with root package name */
    public Bundle f3263u;

    public c0(Parcel parcel) {
        this.f3252c = parcel.readString();
        this.f3253d = parcel.readString();
        boolean z2 = false;
        this.f3254f = parcel.readInt() != 0;
        this.g = parcel.readInt();
        this.f3255i = parcel.readInt();
        this.f3256j = parcel.readString();
        this.f3257o = parcel.readInt() != 0;
        this.f3258p = parcel.readInt() != 0;
        this.f3259q = parcel.readInt() != 0;
        this.f3260r = parcel.readBundle();
        this.f3261s = parcel.readInt() != 0 ? true : z2;
        this.f3263u = parcel.readBundle();
        this.f3262t = parcel.readInt();
    }

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(UserVerificationMethods.USER_VERIFY_PATTERN);
        sb.append("FragmentState{");
        sb.append(this.f3252c);
        sb.append(" (");
        sb.append(this.f3253d);
        sb.append(")}:");
        if (this.f3254f) {
            sb.append(" fromLayout");
        }
        int i2 = this.f3255i;
        if (i2 != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i2));
        }
        String str = this.f3256j;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.f3257o) {
            sb.append(" retainInstance");
        }
        if (this.f3258p) {
            sb.append(" removing");
        }
        if (this.f3259q) {
            sb.append(" detached");
        }
        if (this.f3261s) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f3252c);
        parcel.writeString(this.f3253d);
        parcel.writeInt(this.f3254f ? 1 : 0);
        parcel.writeInt(this.g);
        parcel.writeInt(this.f3255i);
        parcel.writeString(this.f3256j);
        parcel.writeInt(this.f3257o ? 1 : 0);
        parcel.writeInt(this.f3258p ? 1 : 0);
        parcel.writeInt(this.f3259q ? 1 : 0);
        parcel.writeBundle(this.f3260r);
        parcel.writeInt(this.f3261s ? 1 : 0);
        parcel.writeBundle(this.f3263u);
        parcel.writeInt(this.f3262t);
    }

    public c0(Fragment fragment) {
        this.f3252c = fragment.getClass().getName();
        this.f3253d = fragment.mWho;
        this.f3254f = fragment.mFromLayout;
        this.g = fragment.mFragmentId;
        this.f3255i = fragment.mContainerId;
        this.f3256j = fragment.mTag;
        this.f3257o = fragment.mRetainInstance;
        this.f3258p = fragment.mRemoving;
        this.f3259q = fragment.mDetached;
        this.f3260r = fragment.mArguments;
        this.f3261s = fragment.mHidden;
        this.f3262t = fragment.mMaxState.ordinal();
    }
}
