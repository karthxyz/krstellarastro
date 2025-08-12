package p0;

import android.os.Parcel;
import android.util.SparseIntArray;
import com.google.common.math.a;
import p.C0379f;
import p.C0384k;

public final class b extends C0386a {

    /* renamed from: d  reason: collision with root package name */
    public final SparseIntArray f5289d;

    /* renamed from: e  reason: collision with root package name */
    public final Parcel f5290e;

    /* renamed from: f  reason: collision with root package name */
    public final int f5291f;
    public final int g;

    /* renamed from: h  reason: collision with root package name */
    public final String f5292h;

    /* renamed from: i  reason: collision with root package name */
    public int f5293i;

    /* renamed from: j  reason: collision with root package name */
    public int f5294j;

    /* renamed from: k  reason: collision with root package name */
    public int f5295k;

    /* JADX WARNING: type inference failed for: r5v0, types: [p.f, p.k] */
    /* JADX WARNING: type inference failed for: r6v0, types: [p.f, p.k] */
    /* JADX WARNING: type inference failed for: r7v0, types: [p.f, p.k] */
    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C0384k(), new C0384k(), new C0384k());
    }

    public final b a() {
        Parcel parcel = this.f5290e;
        int dataPosition = parcel.dataPosition();
        int i2 = this.f5294j;
        if (i2 == this.f5291f) {
            i2 = this.g;
        }
        return new b(parcel, dataPosition, i2, a.j(new StringBuilder(), this.f5292h, "  "), this.f5286a, this.f5287b, this.f5288c);
    }

    public final boolean e(int i2) {
        while (this.f5294j < this.g) {
            int i3 = this.f5295k;
            if (i3 == i2) {
                return true;
            }
            if (String.valueOf(i3).compareTo(String.valueOf(i2)) > 0) {
                return false;
            }
            int i4 = this.f5294j;
            Parcel parcel = this.f5290e;
            parcel.setDataPosition(i4);
            int readInt = parcel.readInt();
            this.f5295k = parcel.readInt();
            this.f5294j += readInt;
        }
        if (this.f5295k == i2) {
            return true;
        }
        return false;
    }

    public final void i(int i2) {
        int i3 = this.f5293i;
        SparseIntArray sparseIntArray = this.f5289d;
        Parcel parcel = this.f5290e;
        if (i3 >= 0) {
            int i4 = sparseIntArray.get(i3);
            int dataPosition = parcel.dataPosition();
            parcel.setDataPosition(i4);
            parcel.writeInt(dataPosition - i4);
            parcel.setDataPosition(dataPosition);
        }
        this.f5293i = i2;
        sparseIntArray.put(i2, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i2);
    }

    public b(Parcel parcel, int i2, int i3, String str, C0379f fVar, C0379f fVar2, C0379f fVar3) {
        super(fVar, fVar2, fVar3);
        this.f5289d = new SparseIntArray();
        this.f5293i = -1;
        this.f5295k = -1;
        this.f5290e = parcel;
        this.f5291f = i2;
        this.g = i3;
        this.f5294j = i2;
        this.f5292h = str;
    }
}
