package J0;

import M0.d;
import java.util.Arrays;

public final class e implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1658a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1659b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f1660c;

    public /* synthetic */ e(int i2, Object obj, Object obj2) {
        this.f1658a = i2;
        this.f1659b = obj;
        this.f1660c = obj2;
    }

    public final g a(a aVar, d dVar, int i2, int i3) {
        e eVar;
        Object obj = this.f1660c;
        Object obj2 = this.f1659b;
        switch (this.f1658a) {
            case 0:
                Object[] objArr = (Object[]) obj2;
                int hashCode = objArr[0].hashCode();
                if (hashCode != i2) {
                    return f.c(new e(1, aVar, dVar), i2, this, hashCode, i3);
                }
                int i4 = 0;
                while (true) {
                    if (i4 >= objArr.length) {
                        i4 = -1;
                    } else if (objArr[i4] != aVar) {
                        i4++;
                    }
                }
                Object[] objArr2 = (Object[]) obj;
                if (i4 != -1) {
                    Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
                    Object[] copyOf2 = Arrays.copyOf(objArr2, objArr.length);
                    copyOf[i4] = aVar;
                    copyOf2[i4] = dVar;
                    return new e(0, copyOf, copyOf2);
                }
                Object[] copyOf3 = Arrays.copyOf(objArr, objArr.length + 1);
                Object[] copyOf4 = Arrays.copyOf(objArr2, objArr.length + 1);
                copyOf3[objArr.length] = aVar;
                copyOf4[objArr.length] = dVar;
                return new e(0, copyOf3, copyOf4);
            default:
                int hashCode2 = obj2.hashCode();
                if (hashCode2 != i2) {
                    return f.c(new e(1, aVar, dVar), i2, this, hashCode2, i3);
                }
                if (obj2 != aVar) {
                    eVar = new e(0, new Object[]{obj2, aVar}, new Object[]{obj, dVar});
                }
                return eVar;
        }
    }

    public final Object b(a aVar, int i2, int i3) {
        switch (this.f1658a) {
            case 0:
                int i4 = 0;
                while (true) {
                    Object[] objArr = (Object[]) this.f1659b;
                    if (i4 >= objArr.length) {
                        return null;
                    }
                    if (objArr[i4] == aVar) {
                        return ((Object[]) this.f1660c)[i4];
                    }
                    i4++;
                }
            default:
                if (this.f1659b == aVar) {
                    return this.f1660c;
                }
                return null;
        }
    }

    public final int size() {
        switch (this.f1658a) {
            case 0:
                return ((Object[]) this.f1660c).length;
            default:
                return 1;
        }
    }

    public final String toString() {
        int i2 = 0;
        Object obj = this.f1660c;
        Object obj2 = this.f1659b;
        switch (this.f1658a) {
            case 0:
                StringBuilder sb = new StringBuilder("CollisionLeaf(");
                while (true) {
                    Object[] objArr = (Object[]) obj;
                    if (i2 < objArr.length) {
                        sb.append("(key=");
                        sb.append(((Object[]) obj2)[i2]);
                        sb.append(" value=");
                        sb.append(objArr[i2]);
                        sb.append(") ");
                        i2++;
                    } else {
                        sb.append(")");
                        return sb.toString();
                    }
                }
            default:
                return String.format("Leaf(key=%s value=%s)", new Object[]{obj2, obj});
        }
    }
}
