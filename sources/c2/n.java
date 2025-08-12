package c2;

import java.io.Externalizable;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public final class n extends AbstractMap implements Externalizable {

    /* renamed from: c  reason: collision with root package name */
    public final int f6349c = 17;

    /* renamed from: d  reason: collision with root package name */
    public l f6350d = new Object();

    /* renamed from: f  reason: collision with root package name */
    public boolean f6351f = false;
    public m g = null;

    /* renamed from: i  reason: collision with root package name */
    public Object f6352i = null;

    /* renamed from: j  reason: collision with root package name */
    public final HashSet f6353j;

    /* renamed from: o  reason: collision with root package name */
    public final Set f6354o;

    /* JADX WARNING: type inference failed for: r0v1, types: [c2.l, java.lang.Object] */
    public n() {
        HashSet hashSet = new HashSet(3);
        this.f6353j = hashSet;
        this.f6354o = Collections.unmodifiableSet(hashSet);
    }

    public final Object a(String str) {
        if (str == null) {
            return this.f6352i;
        }
        Map.Entry b3 = b(str.length(), str);
        if (b3 == null) {
            return null;
        }
        return b3.getValue();
    }

    public final Map.Entry b(int i2, String str) {
        if (str == null) {
            return this.g;
        }
        l lVar = this.f6350d;
        int i3 = 0;
        int i4 = -1;
        while (i3 < i2) {
            char charAt = str.charAt(i3);
            if (i4 == -1) {
                l[] lVarArr = lVar.g;
                if (lVarArr == null) {
                    lVar = null;
                } else {
                    lVar = lVarArr[charAt % this.f6349c];
                }
                i4 = 0;
            }
            while (lVar != null) {
                char[] cArr = lVar.f6343c;
                if (cArr[i4] == charAt || (this.f6351f && lVar.f6344d[i4] == charAt)) {
                    i4++;
                    if (i4 == cArr.length) {
                        i4 = -1;
                    }
                    i3++;
                } else if (i4 > 0) {
                    return null;
                } else {
                    lVar = lVar.f6345f;
                }
            }
            return null;
        }
        if (i4 > 0) {
            return null;
        }
        if (lVar == null || lVar.f6346i != null) {
            return lVar;
        }
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: c2.l[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: c2.l} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v4, resolved type: c2.l} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v5, resolved type: c2.l} */
    /* JADX WARNING: type inference failed for: r4v5, types: [c2.l, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object c(java.lang.String r18, java.lang.Object r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            java.util.HashSet r3 = r0.f6353j
            if (r1 != 0) goto L_0x001d
            java.lang.Object r1 = r0.f6352i
            r0.f6352i = r2
            c2.m r2 = r0.g
            if (r2 != 0) goto L_0x001c
            c2.m r2 = new c2.m
            r2.<init>(r0)
            r0.g = r2
            r3.add(r2)
        L_0x001c:
            return r1
        L_0x001d:
            c2.l r4 = r0.f6350d
            r5 = -1
            r9 = r5
            r8 = 0
            r10 = 0
            r11 = 0
        L_0x0024:
            int r12 = r18.length()
            if (r8 >= r12) goto L_0x00e0
            char r12 = r1.charAt(r8)
            int r13 = r0.f6349c
            if (r9 != r5) goto L_0x0040
            c2.l[] r9 = r4.g
            if (r9 != 0) goto L_0x0038
            r9 = 0
            goto L_0x003c
        L_0x0038:
            int r10 = r12 % r13
            r9 = r9[r10]
        L_0x003c:
            r11 = r4
            r4 = r9
            r9 = 0
            r10 = 0
        L_0x0040:
            if (r4 == 0) goto L_0x006e
            char[] r14 = r4.f6343c
            char r15 = r14[r9]
            if (r15 == r12) goto L_0x0064
            boolean r15 = r0.f6351f
            if (r15 == 0) goto L_0x0053
            char[] r15 = r4.f6344d
            char r15 = r15[r9]
            if (r15 != r12) goto L_0x0053
            goto L_0x0064
        L_0x0053:
            if (r9 != 0) goto L_0x005d
            c2.l r10 = r4.f6345f
            r16 = r10
            r10 = r4
            r4 = r16
            goto L_0x0040
        L_0x005d:
            r4.a(r0, r9)
            int r8 = r8 + -1
            r9 = r5
            goto L_0x006b
        L_0x0064:
            int r9 = r9 + 1
            int r10 = r14.length
            if (r9 != r10) goto L_0x006a
            r9 = r5
        L_0x006a:
            r10 = 0
        L_0x006b:
            int r8 = r8 + 1
            goto L_0x0024
        L_0x006e:
            c2.l r4 = new c2.l
            boolean r5 = r0.f6351f
            r4.<init>()
            int r14 = r18.length()
            int r14 = r14 - r8
            char[] r15 = new char[r14]
            r4.f6343c = r15
            char[] r15 = new char[r14]
            r4.f6344d = r15
            r15 = 0
        L_0x0083:
            if (r15 >= r14) goto L_0x00ad
            int r6 = r8 + r15
            char r6 = r1.charAt(r6)
            char[] r7 = r4.f6343c
            r7[r15] = r6
            if (r5 == 0) goto L_0x00aa
            boolean r7 = java.lang.Character.isUpperCase(r6)
            if (r7 == 0) goto L_0x009c
            char r6 = java.lang.Character.toLowerCase(r6)
            goto L_0x00a6
        L_0x009c:
            boolean r7 = java.lang.Character.isLowerCase(r6)
            if (r7 == 0) goto L_0x00a6
            char r6 = java.lang.Character.toUpperCase(r6)
        L_0x00a6:
            char[] r7 = r4.f6344d
            r7[r15] = r6
        L_0x00aa:
            int r15 = r15 + 1
            goto L_0x0083
        L_0x00ad:
            if (r10 == 0) goto L_0x00b2
            r10.f6345f = r4
            goto L_0x00e0
        L_0x00b2:
            if (r11 == 0) goto L_0x00de
            c2.l[] r5 = r11.g
            if (r5 != 0) goto L_0x00bc
            c2.l[] r5 = new c2.l[r13]
            r11.g = r5
        L_0x00bc:
            c2.l[] r5 = r11.g
            int r12 = r12 % r13
            r5[r12] = r4
            char[] r6 = r4.f6344d
            r7 = 0
            char r6 = r6[r7]
            int r6 = r6 % r13
            char[] r8 = r4.f6343c
            char r7 = r8[r7]
            int r7 = r7 % r13
            if (r7 == r6) goto L_0x00e0
            r7 = r5[r6]
            if (r7 != 0) goto L_0x00d5
            r5[r6] = r4
            goto L_0x00e0
        L_0x00d5:
            c2.l r5 = r7.f6345f
            if (r5 == 0) goto L_0x00db
            r7 = r5
            goto L_0x00d5
        L_0x00db:
            r7.f6345f = r4
            goto L_0x00e0
        L_0x00de:
            r0.f6350d = r4
        L_0x00e0:
            if (r4 == 0) goto L_0x00f1
            if (r9 <= 0) goto L_0x00e7
            r4.a(r0, r9)
        L_0x00e7:
            java.lang.Object r5 = r4.f6347j
            r4.f6346i = r1
            r4.f6347j = r2
            r3.add(r4)
            return r5
        L_0x00f1:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: c2.n.c(java.lang.String, java.lang.Object):java.lang.Object");
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [c2.l, java.lang.Object] */
    public final void clear() {
        this.f6350d = new Object();
        this.g = null;
        this.f6352i = null;
        this.f6353j.clear();
    }

    public final boolean containsKey(Object obj) {
        if (obj != null) {
            if (b(obj.toString().length(), obj.toString()) != null) {
                return true;
            }
            return false;
        } else if (this.g != null) {
            return true;
        } else {
            return false;
        }
    }

    public final Object d(String str) {
        HashSet hashSet = this.f6353j;
        if (str == null) {
            Object obj = this.f6352i;
            m mVar = this.g;
            if (mVar != null) {
                hashSet.remove(mVar);
                this.g = null;
                this.f6352i = null;
            }
            return obj;
        }
        l lVar = this.f6350d;
        int i2 = 0;
        int i3 = -1;
        while (i2 < str.length()) {
            char charAt = str.charAt(i2);
            if (i3 == -1) {
                l[] lVarArr = lVar.g;
                if (lVarArr == null) {
                    lVar = null;
                } else {
                    lVar = lVarArr[charAt % this.f6349c];
                }
                i3 = 0;
            }
            while (lVar != null) {
                char[] cArr = lVar.f6343c;
                if (cArr[i3] == charAt || (this.f6351f && lVar.f6344d[i3] == charAt)) {
                    i3++;
                    if (i3 == cArr.length) {
                        i3 = -1;
                    }
                    i2++;
                } else if (i3 > 0) {
                    return null;
                } else {
                    lVar = lVar.f6345f;
                }
            }
            return null;
        }
        if (i3 > 0) {
            return null;
        }
        if (lVar != null && lVar.f6346i == null) {
            return null;
        }
        Object obj2 = lVar.f6347j;
        hashSet.remove(lVar);
        lVar.f6347j = null;
        lVar.f6346i = null;
        return obj2;
    }

    public final Set entrySet() {
        return this.f6354o;
    }

    public final Object get(Object obj) {
        String obj2;
        if (obj == null) {
            return this.f6352i;
        }
        if (obj instanceof String) {
            obj2 = (String) obj;
        } else {
            obj2 = obj.toString();
        }
        return a(obj2);
    }

    public final boolean isEmpty() {
        return this.f6353j.isEmpty();
    }

    public final Object put(Object obj, Object obj2) {
        String obj3;
        if (obj == null) {
            obj3 = null;
        } else {
            obj3 = obj.toString();
        }
        return c(obj3, obj2);
    }

    public final void readExternal(ObjectInput objectInput) {
        boolean readBoolean = objectInput.readBoolean();
        HashMap hashMap = (HashMap) objectInput.readObject();
        if (this.f6350d.g == null) {
            this.f6351f = readBoolean;
            putAll(hashMap);
            return;
        }
        throw new IllegalStateException("Must be set before first put");
    }

    public final Object remove(Object obj) {
        String obj2;
        if (obj == null) {
            obj2 = null;
        } else {
            obj2 = obj.toString();
        }
        return d(obj2);
    }

    public final int size() {
        return this.f6353j.size();
    }

    public final void writeExternal(ObjectOutput objectOutput) {
        HashMap hashMap = new HashMap(this);
        objectOutput.writeBoolean(this.f6351f);
        objectOutput.writeObject(hashMap);
    }
}
