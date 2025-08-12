package androidx.lifecycle;

import A.a;
import f1.g;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import l1.k;

/* renamed from: androidx.lifecycle.x  reason: case insensitive filesystem */
public abstract class C0229x {

    /* renamed from: a  reason: collision with root package name */
    public static final HashMap f3481a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public static final HashMap f3482b = new HashMap();

    public static void a(Constructor constructor, Object obj) {
        try {
            Object newInstance = constructor.newInstance(new Object[]{obj});
            g.d(newInstance, "{\n            constructo…tance(`object`)\n        }");
            a.x(newInstance);
            throw null;
        } catch (IllegalAccessException e2) {
            throw new RuntimeException(e2);
        } catch (InstantiationException e3) {
            throw new RuntimeException(e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(e4);
        }
    }

    public static final String b(String str) {
        StringBuilder sb = new StringBuilder();
        int J2 = k.J(str, ".", 0, false);
        if (J2 >= 0) {
            int length = str.length();
            if (length >= 0) {
                StringBuilder sb2 = new StringBuilder(length);
                int i2 = 0;
                do {
                    sb2.append(str, i2, J2);
                    sb2.append("_");
                    i2 = J2 + 1;
                    if (J2 >= str.length() || (J2 = k.J(str, ".", i2, false)) <= 0) {
                        sb2.append(str, i2, str.length());
                        str = sb2.toString();
                        g.d(str, "stringBuilder.append(this, i, length).toString()");
                    }
                    sb2.append(str, i2, J2);
                    sb2.append("_");
                    i2 = J2 + 1;
                    break;
                } while ((J2 = k.J(str, ".", i2, false)) <= 0);
                sb2.append(str, i2, str.length());
                str = sb2.toString();
                g.d(str, "stringBuilder.append(this, i, length).toString()");
            } else {
                throw new OutOfMemoryError();
            }
        }
        return com.google.common.math.a.j(sb, str, "_LifecycleAdapter");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00ac, code lost:
        if (r8.booleanValue() != false) goto L_0x0136;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int c(java.lang.Class r13) {
        /*
            r0 = 0
            r1 = 1
            java.util.HashMap r2 = f3481a
            java.lang.Object r3 = r2.get(r13)
            java.lang.Integer r3 = (java.lang.Integer) r3
            if (r3 == 0) goto L_0x0011
            int r13 = r3.intValue()
            return r13
        L_0x0011:
            java.lang.String r3 = r13.getCanonicalName()
            if (r3 != 0) goto L_0x0019
            goto L_0x0136
        L_0x0019:
            r3 = 0
            java.lang.Package r4 = r13.getPackage()     // Catch:{ ClassNotFoundException -> 0x008c, NoSuchMethodException -> 0x0029 }
            java.lang.String r5 = r13.getCanonicalName()     // Catch:{ ClassNotFoundException -> 0x008c, NoSuchMethodException -> 0x0029 }
            if (r4 == 0) goto L_0x002b
            java.lang.String r4 = r4.getName()     // Catch:{ ClassNotFoundException -> 0x008c, NoSuchMethodException -> 0x0029 }
            goto L_0x002d
        L_0x0029:
            r13 = move-exception
            goto L_0x0086
        L_0x002b:
            java.lang.String r4 = ""
        L_0x002d:
            java.lang.String r6 = "fullPackage"
            f1.g.d(r4, r6)     // Catch:{ ClassNotFoundException -> 0x008c, NoSuchMethodException -> 0x0029 }
            int r6 = r4.length()     // Catch:{ ClassNotFoundException -> 0x008c, NoSuchMethodException -> 0x0029 }
            if (r6 != 0) goto L_0x0039
            goto L_0x004c
        L_0x0039:
            java.lang.String r6 = "name"
            f1.g.d(r5, r6)     // Catch:{ ClassNotFoundException -> 0x008c, NoSuchMethodException -> 0x0029 }
            int r6 = r4.length()     // Catch:{ ClassNotFoundException -> 0x008c, NoSuchMethodException -> 0x0029 }
            int r6 = r6 + r1
            java.lang.String r5 = r5.substring(r6)     // Catch:{ ClassNotFoundException -> 0x008c, NoSuchMethodException -> 0x0029 }
            java.lang.String r6 = "this as java.lang.String).substring(startIndex)"
            f1.g.d(r5, r6)     // Catch:{ ClassNotFoundException -> 0x008c, NoSuchMethodException -> 0x0029 }
        L_0x004c:
            java.lang.String r6 = "if (fullPackage.isEmpty(…g(fullPackage.length + 1)"
            f1.g.d(r5, r6)     // Catch:{ ClassNotFoundException -> 0x008c, NoSuchMethodException -> 0x0029 }
            java.lang.String r5 = b(r5)     // Catch:{ ClassNotFoundException -> 0x008c, NoSuchMethodException -> 0x0029 }
            int r6 = r4.length()     // Catch:{ ClassNotFoundException -> 0x008c, NoSuchMethodException -> 0x0029 }
            if (r6 != 0) goto L_0x005c
            goto L_0x0070
        L_0x005c:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ ClassNotFoundException -> 0x008c, NoSuchMethodException -> 0x0029 }
            r6.<init>()     // Catch:{ ClassNotFoundException -> 0x008c, NoSuchMethodException -> 0x0029 }
            r6.append(r4)     // Catch:{ ClassNotFoundException -> 0x008c, NoSuchMethodException -> 0x0029 }
            r4 = 46
            r6.append(r4)     // Catch:{ ClassNotFoundException -> 0x008c, NoSuchMethodException -> 0x0029 }
            r6.append(r5)     // Catch:{ ClassNotFoundException -> 0x008c, NoSuchMethodException -> 0x0029 }
            java.lang.String r5 = r6.toString()     // Catch:{ ClassNotFoundException -> 0x008c, NoSuchMethodException -> 0x0029 }
        L_0x0070:
            java.lang.Class r4 = java.lang.Class.forName(r5)     // Catch:{ ClassNotFoundException -> 0x008c, NoSuchMethodException -> 0x0029 }
            java.lang.Class[] r5 = new java.lang.Class[r1]     // Catch:{ ClassNotFoundException -> 0x008c, NoSuchMethodException -> 0x0029 }
            r5[r0] = r13     // Catch:{ ClassNotFoundException -> 0x008c, NoSuchMethodException -> 0x0029 }
            java.lang.reflect.Constructor r4 = r4.getDeclaredConstructor(r5)     // Catch:{ ClassNotFoundException -> 0x008c, NoSuchMethodException -> 0x0029 }
            boolean r5 = r4.isAccessible()     // Catch:{ ClassNotFoundException -> 0x008c, NoSuchMethodException -> 0x0029 }
            if (r5 != 0) goto L_0x008d
            r4.setAccessible(r1)     // Catch:{ ClassNotFoundException -> 0x008c, NoSuchMethodException -> 0x0029 }
            goto L_0x008d
        L_0x0086:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r13)
            throw r0
        L_0x008c:
            r4 = r3
        L_0x008d:
            java.util.HashMap r5 = f3482b
            r6 = 2
            if (r4 == 0) goto L_0x009c
            java.util.List r0 = android.support.v4.media.session.b.s(r4)
            r5.put(r13, r0)
        L_0x0099:
            r1 = r6
            goto L_0x0136
        L_0x009c:
            androidx.lifecycle.d r4 = androidx.lifecycle.C0210d.f3460c
            java.util.HashMap r7 = r4.f3462b
            java.lang.Object r8 = r7.get(r13)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            if (r8 == 0) goto L_0x00b0
            boolean r4 = r8.booleanValue()
            if (r4 == 0) goto L_0x00d0
            goto L_0x0136
        L_0x00b0:
            java.lang.reflect.Method[] r8 = r13.getDeclaredMethods()     // Catch:{ NoClassDefFoundError -> 0x013e }
            int r9 = r8.length
            r10 = r0
        L_0x00b6:
            if (r10 >= r9) goto L_0x00cb
            r11 = r8[r10]
            java.lang.Class<androidx.lifecycle.D> r12 = androidx.lifecycle.D.class
            java.lang.annotation.Annotation r11 = r11.getAnnotation(r12)
            androidx.lifecycle.D r11 = (androidx.lifecycle.D) r11
            if (r11 == 0) goto L_0x00c9
            r4.a(r13, r8)
            goto L_0x0136
        L_0x00c9:
            int r10 = r10 + r1
            goto L_0x00b6
        L_0x00cb:
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            r7.put(r13, r4)
        L_0x00d0:
            java.lang.Class r4 = r13.getSuperclass()
            java.lang.Class<androidx.lifecycle.s> r7 = androidx.lifecycle.C0224s.class
            if (r4 == 0) goto L_0x00f8
            boolean r8 = r7.isAssignableFrom(r4)
            if (r8 == 0) goto L_0x00f8
            java.lang.String r3 = "superclass"
            f1.g.d(r4, r3)
            int r3 = c(r4)
            if (r3 != r1) goto L_0x00ea
            goto L_0x0136
        L_0x00ea:
            java.util.ArrayList r3 = new java.util.ArrayList
            java.lang.Object r4 = r5.get(r4)
            f1.g.b(r4)
            java.util.Collection r4 = (java.util.Collection) r4
            r3.<init>(r4)
        L_0x00f8:
            java.lang.Class[] r4 = r13.getInterfaces()
            java.lang.String r8 = "klass.interfaces"
            f1.g.d(r4, r8)
            int r8 = r4.length
        L_0x0102:
            if (r0 >= r8) goto L_0x012f
            r9 = r4[r0]
            if (r9 == 0) goto L_0x012d
            boolean r10 = r7.isAssignableFrom(r9)
            if (r10 == 0) goto L_0x012d
            java.lang.String r10 = "intrface"
            f1.g.d(r9, r10)
            int r10 = c(r9)
            if (r10 != r1) goto L_0x011a
            goto L_0x0136
        L_0x011a:
            if (r3 != 0) goto L_0x0121
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L_0x0121:
            java.lang.Object r9 = r5.get(r9)
            f1.g.b(r9)
            java.util.Collection r9 = (java.util.Collection) r9
            r3.addAll(r9)
        L_0x012d:
            int r0 = r0 + r1
            goto L_0x0102
        L_0x012f:
            if (r3 == 0) goto L_0x0136
            r5.put(r13, r3)
            goto L_0x0099
        L_0x0136:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r2.put(r13, r0)
            return r1
        L_0x013e:
            r13 = move-exception
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor."
            r0.<init>(r1, r13)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.C0229x.c(java.lang.Class):int");
    }
}
