package H;

import java.util.Comparator;

public final /* synthetic */ class b implements Comparator {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f301c;

    public /* synthetic */ b(int i2) {
        this.f301c = i2;
    }

    public final int compare(Object obj, Object obj2) {
        switch (this.f301c) {
            case 0:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i2 = 0; i2 < bArr.length; i2++) {
                    byte b3 = bArr[i2];
                    byte b4 = bArr2[i2];
                    if (b3 != b4) {
                        return b3 - b4;
                    }
                }
                return 0;
            default:
                return ((Double) obj).compareTo((Double) obj2);
        }
    }
}
