package androidx.activity.result;

import H0.C0064v1;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0064v1(6);

    /* renamed from: c  reason: collision with root package name */
    public final int f1971c;

    /* renamed from: d  reason: collision with root package name */
    public final Intent f1972d;

    public a(int i2, Intent intent) {
        this.f1971c = i2;
        this.f1972d = intent;
    }

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ActivityResult{resultCode=");
        int i2 = this.f1971c;
        if (i2 == -1) {
            str = "RESULT_OK";
        } else if (i2 != 0) {
            str = String.valueOf(i2);
        } else {
            str = "RESULT_CANCELED";
        }
        sb.append(str);
        sb.append(", data=");
        sb.append(this.f1972d);
        sb.append('}');
        return sb.toString();
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f1971c);
        Intent intent = this.f1972d;
        parcel.writeInt(intent == null ? 0 : 1);
        if (intent != null) {
            intent.writeToParcel(parcel, i2);
        }
    }

    public a(Parcel parcel) {
        this.f1971c = parcel.readInt();
        this.f1972d = parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel);
    }
}
