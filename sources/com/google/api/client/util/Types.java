package com.google.api.client.util;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

public class Types {
    private Types() {
    }

    private static Type getActualParameterAtPosition(Type type, Class<?> cls, int i2) {
        ParameterizedType superParameterizedType = getSuperParameterizedType(type, cls);
        if (superParameterizedType == null) {
            return null;
        }
        Type type2 = superParameterizedType.getActualTypeArguments()[i2];
        if (type2 instanceof TypeVariable) {
            Type resolveTypeVariable = resolveTypeVariable(Arrays.asList(new Type[]{type}), (TypeVariable) type2);
            if (resolveTypeVariable != null) {
                return resolveTypeVariable;
            }
        }
        return type2;
    }

    public static Type getArrayComponentType(Type type) {
        return type instanceof GenericArrayType ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
    }

    public static Type getBound(WildcardType wildcardType) {
        Type[] lowerBounds = wildcardType.getLowerBounds();
        return lowerBounds.length != 0 ? lowerBounds[0] : wildcardType.getUpperBounds()[0];
    }

    public static Type getIterableParameter(Type type) {
        return getActualParameterAtPosition(type, Iterable.class, 0);
    }

    public static Type getMapValueParameter(Type type) {
        return getActualParameterAtPosition(type, Map.class, 1);
    }

    public static Class<?> getRawArrayComponentType(List<Type> list, Type type) {
        if (type instanceof TypeVariable) {
            type = resolveTypeVariable(list, (TypeVariable) type);
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance(getRawArrayComponentType(list, getArrayComponentType(type)), 0).getClass();
        }
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return getRawClass((ParameterizedType) type);
        }
        Preconditions.checkArgument(type == null, "wildcard type is not supported: %s", type);
        return Object.class;
    }

    public static Class<?> getRawClass(ParameterizedType parameterizedType) {
        return (Class) parameterizedType.getRawType();
    }

    public static ParameterizedType getSuperParameterizedType(Type type, Class<?> cls) {
        Class<?> cls2;
        if (!(type instanceof Class) && !(type instanceof ParameterizedType)) {
            return null;
        }
        while (type != null && type != Object.class) {
            if (type instanceof Class) {
                cls2 = (Class) type;
            } else {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                Class<?> rawClass = getRawClass(parameterizedType);
                if (rawClass == cls) {
                    return parameterizedType;
                }
                if (cls.isInterface()) {
                    for (Type type2 : rawClass.getGenericInterfaces()) {
                        if (cls.isAssignableFrom(type2 instanceof Class ? (Class) type2 : getRawClass((ParameterizedType) type2))) {
                            type = type2;
                            break;
                        }
                    }
                }
                cls2 = rawClass;
            }
            type = cls2.getGenericSuperclass();
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0081  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.IllegalArgumentException handleExceptionForNewInstance(java.lang.Exception r4, java.lang.Class<?> r5) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "unable to create new instance of class "
            r0.<init>(r1)
            java.lang.String r1 = r5.getName()
            r0.append(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            boolean r2 = r5.isArray()
            if (r2 == 0) goto L_0x001f
            java.lang.String r5 = "because it is an array"
        L_0x001b:
            r1.add(r5)
            goto L_0x0076
        L_0x001f:
            boolean r2 = r5.isPrimitive()
            if (r2 == 0) goto L_0x0028
            java.lang.String r5 = "because it is primitive"
            goto L_0x001b
        L_0x0028:
            java.lang.Class<java.lang.Void> r2 = java.lang.Void.class
            if (r5 != r2) goto L_0x002f
            java.lang.String r5 = "because it is void"
            goto L_0x001b
        L_0x002f:
            int r2 = r5.getModifiers()
            boolean r2 = java.lang.reflect.Modifier.isInterface(r2)
            if (r2 == 0) goto L_0x003f
            java.lang.String r2 = "because it is an interface"
        L_0x003b:
            r1.add(r2)
            goto L_0x004c
        L_0x003f:
            int r2 = r5.getModifiers()
            boolean r2 = java.lang.reflect.Modifier.isAbstract(r2)
            if (r2 == 0) goto L_0x004c
            java.lang.String r2 = "because it is abstract"
            goto L_0x003b
        L_0x004c:
            java.lang.Class r2 = r5.getEnclosingClass()
            if (r2 == 0) goto L_0x0061
            int r2 = r5.getModifiers()
            boolean r2 = java.lang.reflect.Modifier.isStatic(r2)
            if (r2 != 0) goto L_0x0061
            java.lang.String r2 = "because it is not static"
            r1.add(r2)
        L_0x0061:
            int r2 = r5.getModifiers()
            boolean r2 = java.lang.reflect.Modifier.isPublic(r2)
            if (r2 != 0) goto L_0x006e
            java.lang.String r5 = "possibly because it is not public"
            goto L_0x001b
        L_0x006e:
            r2 = 0
            r5.getConstructor(r2)     // Catch:{ NoSuchMethodException -> 0x0073 }
            goto L_0x0076
        L_0x0073:
            java.lang.String r5 = "because it has no accessible default constructor"
            goto L_0x001b
        L_0x0076:
            java.util.Iterator r5 = r1.iterator()
            r1 = 0
        L_0x007b:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L_0x0099
            java.lang.Object r2 = r5.next()
            java.lang.String r2 = (java.lang.String) r2
            if (r1 == 0) goto L_0x008f
            java.lang.String r3 = " and"
            r0.append(r3)
            goto L_0x0090
        L_0x008f:
            r1 = 1
        L_0x0090:
            java.lang.String r3 = " "
            r0.append(r3)
            r0.append(r2)
            goto L_0x007b
        L_0x0099:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r5.<init>(r0, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.api.client.util.Types.handleExceptionForNewInstance(java.lang.Exception, java.lang.Class):java.lang.IllegalArgumentException");
    }

    public static boolean isArray(Type type) {
        return (type instanceof GenericArrayType) || ((type instanceof Class) && ((Class) type).isArray());
    }

    public static boolean isAssignableToOrFrom(Class<?> cls, Class<?> cls2) {
        return cls.isAssignableFrom(cls2) || cls2.isAssignableFrom(cls);
    }

    public static <T> Iterable<T> iterableOf(final Object obj) {
        if (obj instanceof Iterable) {
            return (Iterable) obj;
        }
        Class<?> cls = obj.getClass();
        Preconditions.checkArgument(cls.isArray(), "not an array or Iterable: %s", cls);
        return !cls.getComponentType().isPrimitive() ? Arrays.asList((Object[]) obj) : new Iterable<T>() {
            public Iterator<T> iterator() {
                return new Iterator<T>() {
                    int index = 0;
                    final int length;

                    {
                        this.length = Array.getLength(obj);
                    }

                    public boolean hasNext() {
                        return this.index < this.length;
                    }

                    public T next() {
                        if (hasNext()) {
                            Object obj = obj;
                            int i2 = this.index;
                            this.index = i2 + 1;
                            return Array.get(obj, i2);
                        }
                        throw new NoSuchElementException();
                    }

                    public void remove() {
                        throw new UnsupportedOperationException();
                    }
                };
            }
        };
    }

    public static <T> T newInstance(Class<T> cls) {
        try {
            return cls.newInstance();
        } catch (IllegalAccessException e2) {
            throw handleExceptionForNewInstance(e2, cls);
        } catch (InstantiationException e3) {
            throw handleExceptionForNewInstance(e3, cls);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0044, code lost:
        r5 = resolveTypeVariable(r5, (java.lang.reflect.TypeVariable) r6);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.reflect.Type resolveTypeVariable(java.util.List<java.lang.reflect.Type> r5, java.lang.reflect.TypeVariable<?> r6) {
        /*
            java.lang.reflect.GenericDeclaration r0 = r6.getGenericDeclaration()
            boolean r1 = r0 instanceof java.lang.Class
            r2 = 0
            if (r1 == 0) goto L_0x004f
            r1 = r0
            java.lang.Class r1 = (java.lang.Class) r1
            int r3 = r5.size()
            r4 = r2
        L_0x0011:
            if (r4 != 0) goto L_0x0022
            int r3 = r3 + -1
            if (r3 < 0) goto L_0x0022
            java.lang.Object r4 = r5.get(r3)
            java.lang.reflect.Type r4 = (java.lang.reflect.Type) r4
            java.lang.reflect.ParameterizedType r4 = getSuperParameterizedType(r4, r1)
            goto L_0x0011
        L_0x0022:
            if (r4 == 0) goto L_0x004f
            java.lang.Class r0 = (java.lang.Class) r0
            java.lang.reflect.TypeVariable[] r0 = r0.getTypeParameters()
            r1 = 0
        L_0x002b:
            int r2 = r0.length
            if (r1 >= r2) goto L_0x003a
            r2 = r0[r1]
            boolean r2 = r2.equals(r6)
            if (r2 == 0) goto L_0x0037
            goto L_0x003a
        L_0x0037:
            int r1 = r1 + 1
            goto L_0x002b
        L_0x003a:
            java.lang.reflect.Type[] r6 = r4.getActualTypeArguments()
            r6 = r6[r1]
            boolean r0 = r6 instanceof java.lang.reflect.TypeVariable
            if (r0 == 0) goto L_0x004e
            r0 = r6
            java.lang.reflect.TypeVariable r0 = (java.lang.reflect.TypeVariable) r0
            java.lang.reflect.Type r5 = resolveTypeVariable(r5, r0)
            if (r5 == 0) goto L_0x004e
            return r5
        L_0x004e:
            return r6
        L_0x004f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.api.client.util.Types.resolveTypeVariable(java.util.List, java.lang.reflect.TypeVariable):java.lang.reflect.Type");
    }

    public static Object toArray(Collection<?> collection, Class<?> cls) {
        if (!cls.isPrimitive()) {
            return collection.toArray((Object[]) Array.newInstance(cls, collection.size()));
        }
        Object newInstance = Array.newInstance(cls, collection.size());
        int i2 = 0;
        for (Object obj : collection) {
            Array.set(newInstance, i2, obj);
            i2++;
        }
        return newInstance;
    }
}
