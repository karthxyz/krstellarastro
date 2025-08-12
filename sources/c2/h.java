package c2;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

public abstract class h implements Cloneable, Serializable {
    public static Object b(Object obj, Object obj2) {
        if (obj == null) {
            if (!(obj2 instanceof List) && obj2 != null) {
                return obj2;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(obj2);
            return arrayList;
        } else if (obj instanceof List) {
            ((List) obj).add(obj2);
            return obj;
        } else {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(obj);
            arrayList2.add(obj2);
            return arrayList2;
        }
    }

    public static Object[] h(Object[] objArr, Object obj, Class<?> cls) {
        if (objArr == null) {
            if (cls == null && obj != null) {
                cls = obj.getClass();
            }
            Object[] objArr2 = (Object[]) Array.newInstance(cls, 1);
            objArr2[0] = obj;
            return objArr2;
        }
        Object[] objArr3 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), Array.getLength(objArr) + 1);
        System.arraycopy(objArr, 0, objArr3, 0, objArr.length);
        objArr3[objArr.length] = obj;
        return objArr3;
    }

    public static Object r(Object obj, int i2) {
        if (obj == null) {
            throw new IndexOutOfBoundsException();
        } else if (obj instanceof List) {
            return ((List) obj).get(i2);
        } else {
            if (i2 == 0) {
                return obj;
            }
            throw new IndexOutOfBoundsException();
        }
    }

    public static int s(Object obj) {
        if (obj == null) {
            return 0;
        }
        if (obj instanceof List) {
            return ((List) obj).size();
        }
        return 1;
    }
}
