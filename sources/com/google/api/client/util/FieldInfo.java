package com.google.api.client.util;

import com.google.common.base.Ascii;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import java.util.WeakHashMap;

public class FieldInfo {
    private static final Map<Field, FieldInfo> CACHE = new WeakHashMap();
    private final Field field;
    private final boolean isPrimitive;
    private final String name;
    private final Method[] setters;

    public FieldInfo(Field field2, String str) {
        this.field = field2;
        this.name = str == null ? null : str.intern();
        this.isPrimitive = Data.isPrimitive(getType());
        this.setters = settersMethodForField(field2);
    }

    public static Object getFieldValue(Field field2, Object obj) {
        try {
            return field2.get(obj);
        } catch (IllegalAccessException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public static FieldInfo of(Enum<?> enumR) {
        try {
            FieldInfo of = of(enumR.getClass().getField(enumR.name()));
            Preconditions.checkArgument(of != null, "enum constant missing @Value or @NullValue annotation: %s", enumR);
            return of;
        } catch (NoSuchFieldException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static void setFieldValue(Field field2, Object obj, Object obj2) {
        if (Modifier.isFinal(field2.getModifiers())) {
            Object fieldValue = getFieldValue(field2, obj);
            if (obj2 == null) {
                if (fieldValue == null) {
                    return;
                }
            } else if (obj2.equals(fieldValue)) {
                return;
            }
            throw new IllegalArgumentException("expected final value <" + fieldValue + "> but was <" + obj2 + "> on " + field2.getName() + " field in " + obj.getClass().getName());
        }
        try {
            field2.set(obj, obj2);
        } catch (SecurityException e2) {
            throw new IllegalArgumentException(e2);
        } catch (IllegalAccessException e3) {
            throw new IllegalArgumentException(e3);
        }
    }

    private Method[] settersMethodForField(Field field2) {
        ArrayList arrayList = new ArrayList();
        for (Method method : field2.getDeclaringClass().getDeclaredMethods()) {
            if (Ascii.toLowerCase(method.getName()).equals("set" + Ascii.toLowerCase(field2.getName())) && method.getParameterTypes().length == 1) {
                arrayList.add(method);
            }
        }
        return (Method[]) arrayList.toArray(new Method[0]);
    }

    public <T extends Enum<T>> T enumValue() {
        return Enum.valueOf(this.field.getDeclaringClass(), this.field.getName());
    }

    public ClassInfo getClassInfo() {
        return ClassInfo.of(this.field.getDeclaringClass());
    }

    public Field getField() {
        return this.field;
    }

    public Type getGenericType() {
        return this.field.getGenericType();
    }

    public String getName() {
        return this.name;
    }

    public Class<?> getType() {
        return this.field.getType();
    }

    public Object getValue(Object obj) {
        return getFieldValue(this.field, obj);
    }

    public boolean isFinal() {
        return Modifier.isFinal(this.field.getModifiers());
    }

    public boolean isPrimitive() {
        return this.isPrimitive;
    }

    public void setValue(Object obj, Object obj2) {
        Method[] methodArr = this.setters;
        if (methodArr.length > 0) {
            int length = methodArr.length;
            int i2 = 0;
            while (i2 < length) {
                Method method = methodArr[i2];
                if (obj2 == null || method.getParameterTypes()[0].isAssignableFrom(obj2.getClass())) {
                    try {
                        method.invoke(obj, new Object[]{obj2});
                        return;
                    } catch (IllegalAccessException | InvocationTargetException unused) {
                        continue;
                    }
                } else {
                    i2++;
                }
            }
        }
        setFieldValue(this.field, obj, obj2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0069, code lost:
        return r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.api.client.util.FieldInfo of(java.lang.reflect.Field r5) {
        /*
            r0 = 0
            if (r5 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.util.Map<java.lang.reflect.Field, com.google.api.client.util.FieldInfo> r1 = CACHE
            monitor-enter(r1)
            java.lang.Object r2 = r1.get(r5)     // Catch:{ all -> 0x0020 }
            com.google.api.client.util.FieldInfo r2 = (com.google.api.client.util.FieldInfo) r2     // Catch:{ all -> 0x0020 }
            boolean r3 = r5.isEnumConstant()     // Catch:{ all -> 0x0020 }
            if (r2 != 0) goto L_0x0068
            if (r3 != 0) goto L_0x0022
            int r4 = r5.getModifiers()     // Catch:{ all -> 0x0020 }
            boolean r4 = java.lang.reflect.Modifier.isStatic(r4)     // Catch:{ all -> 0x0020 }
            if (r4 != 0) goto L_0x0068
            goto L_0x0022
        L_0x0020:
            r5 = move-exception
            goto L_0x006a
        L_0x0022:
            if (r3 == 0) goto L_0x0040
            java.lang.Class<com.google.api.client.util.Value> r2 = com.google.api.client.util.Value.class
            java.lang.annotation.Annotation r2 = r5.getAnnotation(r2)     // Catch:{ all -> 0x0020 }
            com.google.api.client.util.Value r2 = (com.google.api.client.util.Value) r2     // Catch:{ all -> 0x0020 }
            if (r2 == 0) goto L_0x0033
            java.lang.String r0 = r2.value()     // Catch:{ all -> 0x0020 }
            goto L_0x0054
        L_0x0033:
            java.lang.Class<com.google.api.client.util.NullValue> r2 = com.google.api.client.util.NullValue.class
            java.lang.annotation.Annotation r2 = r5.getAnnotation(r2)     // Catch:{ all -> 0x0020 }
            com.google.api.client.util.NullValue r2 = (com.google.api.client.util.NullValue) r2     // Catch:{ all -> 0x0020 }
            if (r2 == 0) goto L_0x003e
            goto L_0x0054
        L_0x003e:
            monitor-exit(r1)     // Catch:{ all -> 0x0020 }
            return r0
        L_0x0040:
            java.lang.Class<com.google.api.client.util.Key> r2 = com.google.api.client.util.Key.class
            java.lang.annotation.Annotation r2 = r5.getAnnotation(r2)     // Catch:{ all -> 0x0020 }
            com.google.api.client.util.Key r2 = (com.google.api.client.util.Key) r2     // Catch:{ all -> 0x0020 }
            if (r2 != 0) goto L_0x004c
            monitor-exit(r1)     // Catch:{ all -> 0x0020 }
            return r0
        L_0x004c:
            java.lang.String r0 = r2.value()     // Catch:{ all -> 0x0020 }
            r2 = 1
            r5.setAccessible(r2)     // Catch:{ all -> 0x0020 }
        L_0x0054:
            java.lang.String r2 = "##default"
            boolean r2 = r2.equals(r0)     // Catch:{ all -> 0x0020 }
            if (r2 == 0) goto L_0x0060
            java.lang.String r0 = r5.getName()     // Catch:{ all -> 0x0020 }
        L_0x0060:
            com.google.api.client.util.FieldInfo r2 = new com.google.api.client.util.FieldInfo     // Catch:{ all -> 0x0020 }
            r2.<init>(r5, r0)     // Catch:{ all -> 0x0020 }
            r1.put(r5, r2)     // Catch:{ all -> 0x0020 }
        L_0x0068:
            monitor-exit(r1)     // Catch:{ all -> 0x0020 }
            return r2
        L_0x006a:
            monitor-exit(r1)     // Catch:{ all -> 0x0020 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.api.client.util.FieldInfo.of(java.lang.reflect.Field):com.google.api.client.util.FieldInfo");
    }
}
