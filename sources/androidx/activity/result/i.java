package androidx.activity.result;

import H0.C0064v1;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import f1.g;

public final class i implements Parcelable {
    public static final Parcelable.Creator<i> CREATOR = new C0064v1(7);

    /* renamed from: c  reason: collision with root package name */
    public final IntentSender f1987c;

    /* renamed from: d  reason: collision with root package name */
    public final Intent f1988d;

    /* renamed from: f  reason: collision with root package name */
    public final int f1989f;
    public final int g;

    public i(IntentSender intentSender, Intent intent, int i2, int i3) {
        g.e(intentSender, "intentSender");
        this.f1987c = intentSender;
        this.f1988d = intent;
        this.f1989f = i2;
        this.g = i3;
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        g.e(parcel, "dest");
        parcel.writeParcelable(this.f1987c, i2);
        parcel.writeParcelable(this.f1988d, i2);
        parcel.writeInt(this.f1989f);
        parcel.writeInt(this.g);
    }
}
