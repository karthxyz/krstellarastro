package androidx.fragment.app;

import H0.C0064v1;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* renamed from: androidx.fragment.app.b  reason: case insensitive filesystem */
public final class C0183b implements Parcelable {
    public static final Parcelable.Creator<C0183b> CREATOR = new C0064v1(10);

    /* renamed from: c  reason: collision with root package name */
    public final int[] f3237c;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f3238d;

    /* renamed from: f  reason: collision with root package name */
    public final int[] f3239f;
    public final int[] g;

    /* renamed from: i  reason: collision with root package name */
    public final int f3240i;

    /* renamed from: j  reason: collision with root package name */
    public final String f3241j;

    /* renamed from: o  reason: collision with root package name */
    public final int f3242o;

    /* renamed from: p  reason: collision with root package name */
    public final int f3243p;

    /* renamed from: q  reason: collision with root package name */
    public final CharSequence f3244q;

    /* renamed from: r  reason: collision with root package name */
    public final int f3245r;

    /* renamed from: s  reason: collision with root package name */
    public final CharSequence f3246s;

    /* renamed from: t  reason: collision with root package name */
    public final ArrayList f3247t;

    /* renamed from: u  reason: collision with root package name */
    public final ArrayList f3248u;

    /* renamed from: v  reason: collision with root package name */
    public final boolean f3249v;

    public C0183b(Parcel parcel) {
        this.f3237c = parcel.createIntArray();
        this.f3238d = parcel.createStringArrayList();
        this.f3239f = parcel.createIntArray();
        this.g = parcel.createIntArray();
        this.f3240i = parcel.readInt();
        this.f3241j = parcel.readString();
        this.f3242o = parcel.readInt();
        this.f3243p = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f3244q = (CharSequence) creator.createFromParcel(parcel);
        this.f3245r = parcel.readInt();
        this.f3246s = (CharSequence) creator.createFromParcel(parcel);
        this.f3247t = parcel.createStringArrayList();
        this.f3248u = parcel.createStringArrayList();
        this.f3249v = parcel.readInt() != 0;
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeIntArray(this.f3237c);
        parcel.writeStringList(this.f3238d);
        parcel.writeIntArray(this.f3239f);
        parcel.writeIntArray(this.g);
        parcel.writeInt(this.f3240i);
        parcel.writeString(this.f3241j);
        parcel.writeInt(this.f3242o);
        parcel.writeInt(this.f3243p);
        TextUtils.writeToParcel(this.f3244q, parcel, 0);
        parcel.writeInt(this.f3245r);
        TextUtils.writeToParcel(this.f3246s, parcel, 0);
        parcel.writeStringList(this.f3247t);
        parcel.writeStringList(this.f3248u);
        parcel.writeInt(this.f3249v ? 1 : 0);
    }

    public C0183b(C0182a aVar) {
        int size = aVar.f3297a.size();
        this.f3237c = new int[(size * 6)];
        if (aVar.g) {
            this.f3238d = new ArrayList(size);
            this.f3239f = new int[size];
            this.g = new int[size];
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                g0 g0Var = (g0) aVar.f3297a.get(i3);
                int i4 = i2 + 1;
                this.f3237c[i2] = g0Var.f3285a;
                ArrayList arrayList = this.f3238d;
                Fragment fragment = g0Var.f3286b;
                arrayList.add(fragment != null ? fragment.mWho : null);
                int[] iArr = this.f3237c;
                iArr[i4] = g0Var.f3287c;
                iArr[i2 + 2] = g0Var.f3288d;
                iArr[i2 + 3] = g0Var.f3289e;
                int i5 = i2 + 5;
                iArr[i2 + 4] = g0Var.f3290f;
                i2 += 6;
                iArr[i5] = g0Var.g;
                this.f3239f[i3] = g0Var.f3291h.ordinal();
                this.g[i3] = g0Var.f3292i.ordinal();
            }
            this.f3240i = aVar.f3302f;
            this.f3241j = aVar.f3303h;
            this.f3242o = aVar.f3230r;
            this.f3243p = aVar.f3304i;
            this.f3244q = aVar.f3305j;
            this.f3245r = aVar.f3306k;
            this.f3246s = aVar.f3307l;
            this.f3247t = aVar.f3308m;
            this.f3248u = aVar.n;
            this.f3249v = aVar.f3309o;
            return;
        }
        throw new IllegalStateException("Not on back stack");
    }
}
