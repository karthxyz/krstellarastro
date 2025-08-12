package com.google.api.client.json;

import com.google.api.client.json.JsonPolymorphicTypeMap;
import com.google.api.client.util.Beta;
import com.google.api.client.util.ClassInfo;
import com.google.api.client.util.Data;
import com.google.api.client.util.FieldInfo;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.Sets;
import com.google.api.client.util.Types;
import java.io.Closeable;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public abstract class JsonParser implements Closeable {
    private static WeakHashMap<Class<?>, Field> cachedTypemapFields = new WeakHashMap<>();
    private static final Lock lock = new ReentrantLock();

    /* renamed from: com.google.api.client.json.JsonParser$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$api$client$json$JsonToken;

        /* JADX WARNING: Can't wrap try/catch for region: R(22:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|(3:21|22|24)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(24:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|24) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.google.api.client.json.JsonToken[] r0 = com.google.api.client.json.JsonToken.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$google$api$client$json$JsonToken = r0
                com.google.api.client.json.JsonToken r1 = com.google.api.client.json.JsonToken.START_OBJECT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$com$google$api$client$json$JsonToken     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.api.client.json.JsonToken r1 = com.google.api.client.json.JsonToken.START_ARRAY     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$com$google$api$client$json$JsonToken     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.api.client.json.JsonToken r1 = com.google.api.client.json.JsonToken.END_ARRAY     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = $SwitchMap$com$google$api$client$json$JsonToken     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.api.client.json.JsonToken r1 = com.google.api.client.json.JsonToken.FIELD_NAME     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = $SwitchMap$com$google$api$client$json$JsonToken     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.api.client.json.JsonToken r1 = com.google.api.client.json.JsonToken.END_OBJECT     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = $SwitchMap$com$google$api$client$json$JsonToken     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.api.client.json.JsonToken r1 = com.google.api.client.json.JsonToken.VALUE_TRUE     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = $SwitchMap$com$google$api$client$json$JsonToken     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.api.client.json.JsonToken r1 = com.google.api.client.json.JsonToken.VALUE_FALSE     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = $SwitchMap$com$google$api$client$json$JsonToken     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.google.api.client.json.JsonToken r1 = com.google.api.client.json.JsonToken.VALUE_NUMBER_FLOAT     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = $SwitchMap$com$google$api$client$json$JsonToken     // Catch:{ NoSuchFieldError -> 0x006c }
                com.google.api.client.json.JsonToken r1 = com.google.api.client.json.JsonToken.VALUE_NUMBER_INT     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = $SwitchMap$com$google$api$client$json$JsonToken     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.google.api.client.json.JsonToken r1 = com.google.api.client.json.JsonToken.VALUE_STRING     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = $SwitchMap$com$google$api$client$json$JsonToken     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.google.api.client.json.JsonToken r1 = com.google.api.client.json.JsonToken.VALUE_NULL     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.api.client.json.JsonParser.AnonymousClass1.<clinit>():void");
        }
    }

    private static Field getCachedTypemapFieldFor(Class<?> cls) {
        Field field = null;
        if (cls == null) {
            return null;
        }
        Lock lock2 = lock;
        lock2.lock();
        try {
            if (cachedTypemapFields.containsKey(cls)) {
                Field field2 = cachedTypemapFields.get(cls);
                lock2.unlock();
                return field2;
            }
            for (FieldInfo field3 : ClassInfo.of(cls).getFieldInfos()) {
                Field field4 = field3.getField();
                JsonPolymorphicTypeMap jsonPolymorphicTypeMap = (JsonPolymorphicTypeMap) field4.getAnnotation(JsonPolymorphicTypeMap.class);
                if (jsonPolymorphicTypeMap != null) {
                    Preconditions.checkArgument(field == null, "Class contains more than one field with @JsonPolymorphicTypeMap annotation: %s", cls);
                    Preconditions.checkArgument(Data.isPrimitive(field4.getType()), "Field which has the @JsonPolymorphicTypeMap, %s, is not a supported type: %s", cls, field4.getType());
                    JsonPolymorphicTypeMap.TypeDef[] typeDefinitions = jsonPolymorphicTypeMap.typeDefinitions();
                    HashSet newHashSet = Sets.newHashSet();
                    Preconditions.checkArgument(typeDefinitions.length > 0, "@JsonPolymorphicTypeMap must have at least one @TypeDef");
                    for (JsonPolymorphicTypeMap.TypeDef typeDef : typeDefinitions) {
                        Preconditions.checkArgument(newHashSet.add(typeDef.key()), "Class contains two @TypeDef annotations with identical key: %s", typeDef.key());
                    }
                    field = field4;
                }
            }
            cachedTypemapFields.put(cls, field);
            return field;
        } finally {
            lock.unlock();
        }
    }

    private void parseMap(Field field, Map<String, Object> map, Type type, ArrayList<Type> arrayList, CustomizeJsonParser customizeJsonParser) {
        JsonToken startParsingObjectOrArray = startParsingObjectOrArray();
        while (startParsingObjectOrArray == JsonToken.FIELD_NAME) {
            String text = getText();
            nextToken();
            if (customizeJsonParser == null || !customizeJsonParser.stopAt(map, text)) {
                map.put(text, parseValue(field, type, arrayList, map, customizeJsonParser, true));
                startParsingObjectOrArray = nextToken();
            } else {
                return;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:134:0x01ca A[Catch:{ IllegalArgumentException -> 0x005f }] */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x01cd A[Catch:{ IllegalArgumentException -> 0x005f }] */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x01fa A[Catch:{ IllegalArgumentException -> 0x005f }] */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x0201 A[Catch:{ IllegalArgumentException -> 0x005f }] */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x0206 A[Catch:{ IllegalArgumentException -> 0x005f }] */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x0229 A[Catch:{ IllegalArgumentException -> 0x005f }] */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x0232 A[Catch:{ IllegalArgumentException -> 0x005f }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0115 A[Catch:{ IllegalArgumentException -> 0x005f }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.Object parseValue(java.lang.reflect.Field r17, java.lang.reflect.Type r18, java.util.ArrayList<java.lang.reflect.Type> r19, java.lang.Object r20, com.google.api.client.json.CustomizeJsonParser r21, boolean r22) {
        /*
            r16 = this;
            r8 = r17
            r0 = r19
            r1 = r20
            r6 = r21
            r3 = 1
            java.lang.String r4 = "unexpected JSON node type: "
            java.lang.String r5 = "expected numeric type but got "
            r7 = r18
            java.lang.reflect.Type r7 = com.google.api.client.util.Data.resolveWildcardTypeOrTypeVariable(r0, r7)
            boolean r9 = r7 instanceof java.lang.Class
            r10 = 0
            if (r9 == 0) goto L_0x001c
            r9 = r7
            java.lang.Class r9 = (java.lang.Class) r9
            goto L_0x001d
        L_0x001c:
            r9 = r10
        L_0x001d:
            boolean r11 = r7 instanceof java.lang.reflect.ParameterizedType
            if (r11 == 0) goto L_0x0028
            r9 = r7
            java.lang.reflect.ParameterizedType r9 = (java.lang.reflect.ParameterizedType) r9
            java.lang.Class r9 = com.google.api.client.util.Types.getRawClass(r9)
        L_0x0028:
            java.lang.Class<java.lang.Void> r11 = java.lang.Void.class
            if (r9 != r11) goto L_0x0030
            r16.skipChildren()
            return r10
        L_0x0030:
            com.google.api.client.json.JsonToken r11 = r16.getCurrentToken()
            int[] r12 = com.google.api.client.json.JsonParser.AnonymousClass1.$SwitchMap$com$google$api$client$json$JsonToken     // Catch:{ IllegalArgumentException -> 0x005f }
            com.google.api.client.json.JsonToken r13 = r16.getCurrentToken()     // Catch:{ IllegalArgumentException -> 0x005f }
            int r13 = r13.ordinal()     // Catch:{ IllegalArgumentException -> 0x005f }
            r12 = r12[r13]     // Catch:{ IllegalArgumentException -> 0x005f }
            java.lang.Class<com.google.api.client.json.JsonString> r13 = com.google.api.client.json.JsonString.class
            java.lang.Class<java.lang.Double> r14 = java.lang.Double.class
            java.lang.Class<java.lang.Float> r15 = java.lang.Float.class
            java.lang.Class<java.util.Collection> r10 = java.util.Collection.class
            java.lang.Class<java.util.Map> r2 = java.util.Map.class
            switch(r12) {
                case 1: goto L_0x0233;
                case 2: goto L_0x01d0;
                case 3: goto L_0x01d0;
                case 4: goto L_0x0233;
                case 5: goto L_0x0233;
                case 6: goto L_0x01a8;
                case 7: goto L_0x01a8;
                case 8: goto L_0x0102;
                case 9: goto L_0x0102;
                case 10: goto L_0x00ac;
                case 11: goto L_0x0064;
                default: goto L_0x004d;
            }
        L_0x004d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x005f }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x005f }
            r1.<init>(r4)     // Catch:{ IllegalArgumentException -> 0x005f }
            r1.append(r11)     // Catch:{ IllegalArgumentException -> 0x005f }
            java.lang.String r1 = r1.toString()     // Catch:{ IllegalArgumentException -> 0x005f }
            r0.<init>(r1)     // Catch:{ IllegalArgumentException -> 0x005f }
            throw r0     // Catch:{ IllegalArgumentException -> 0x005f }
        L_0x005f:
            r0 = move-exception
            r9 = r16
            goto L_0x032f
        L_0x0064:
            if (r9 == 0) goto L_0x006e
            boolean r1 = r9.isPrimitive()     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r1 != 0) goto L_0x006d
            goto L_0x006e
        L_0x006d:
            r3 = 0
        L_0x006e:
            java.lang.String r1 = "primitive number field but found a JSON null"
            com.google.api.client.util.Preconditions.checkArgument(r3, r1)     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r9 == 0) goto L_0x00a3
            int r1 = r9.getModifiers()     // Catch:{ IllegalArgumentException -> 0x005f }
            r1 = r1 & 1536(0x600, float:2.152E-42)
            if (r1 == 0) goto L_0x00a3
            boolean r1 = com.google.api.client.util.Types.isAssignableToOrFrom(r9, r10)     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r1 == 0) goto L_0x0090
            java.util.Collection r0 = com.google.api.client.util.Data.newCollectionInstance(r7)     // Catch:{ IllegalArgumentException -> 0x005f }
            java.lang.Class r0 = r0.getClass()     // Catch:{ IllegalArgumentException -> 0x005f }
            java.lang.Object r0 = com.google.api.client.util.Data.nullOf(r0)     // Catch:{ IllegalArgumentException -> 0x005f }
            return r0
        L_0x0090:
            boolean r1 = com.google.api.client.util.Types.isAssignableToOrFrom(r9, r2)     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r1 == 0) goto L_0x00a3
            java.util.Map r0 = com.google.api.client.util.Data.newMapInstance(r9)     // Catch:{ IllegalArgumentException -> 0x005f }
            java.lang.Class r0 = r0.getClass()     // Catch:{ IllegalArgumentException -> 0x005f }
            java.lang.Object r0 = com.google.api.client.util.Data.nullOf(r0)     // Catch:{ IllegalArgumentException -> 0x005f }
            return r0
        L_0x00a3:
            java.lang.Class r0 = com.google.api.client.util.Types.getRawArrayComponentType(r0, r7)     // Catch:{ IllegalArgumentException -> 0x005f }
            java.lang.Object r0 = com.google.api.client.util.Data.nullOf(r0)     // Catch:{ IllegalArgumentException -> 0x005f }
            return r0
        L_0x00ac:
            java.lang.String r0 = r16.getText()     // Catch:{ IllegalArgumentException -> 0x005f }
            java.lang.String r0 = r0.trim()     // Catch:{ IllegalArgumentException -> 0x005f }
            java.util.Locale r1 = java.util.Locale.US     // Catch:{ IllegalArgumentException -> 0x005f }
            java.lang.String r0 = r0.toLowerCase(r1)     // Catch:{ IllegalArgumentException -> 0x005f }
            java.lang.Class r1 = java.lang.Float.TYPE     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r9 == r1) goto L_0x00c6
            if (r9 == r15) goto L_0x00c6
            java.lang.Class r1 = java.lang.Double.TYPE     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r9 == r1) goto L_0x00c6
            if (r9 != r14) goto L_0x00de
        L_0x00c6:
            java.lang.String r1 = "nan"
            boolean r1 = r0.equals(r1)     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r1 != 0) goto L_0x00f9
            java.lang.String r1 = "infinity"
            boolean r1 = r0.equals(r1)     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r1 != 0) goto L_0x00f9
            java.lang.String r1 = "-infinity"
            boolean r0 = r0.equals(r1)     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r0 != 0) goto L_0x00f9
        L_0x00de:
            if (r9 == 0) goto L_0x00f3
            java.lang.Class<java.lang.Number> r0 = java.lang.Number.class
            boolean r0 = r0.isAssignableFrom(r9)     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r0 == 0) goto L_0x00f3
            if (r8 == 0) goto L_0x00f1
            java.lang.annotation.Annotation r0 = r8.getAnnotation(r13)     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r0 == 0) goto L_0x00f1
            goto L_0x00f3
        L_0x00f1:
            r2 = 0
            goto L_0x00f4
        L_0x00f3:
            r2 = r3
        L_0x00f4:
            java.lang.String r0 = "number field formatted as a JSON string must use the @JsonString annotation"
            com.google.api.client.util.Preconditions.checkArgument(r2, r0)     // Catch:{ IllegalArgumentException -> 0x005f }
        L_0x00f9:
            java.lang.String r0 = r16.getText()     // Catch:{ IllegalArgumentException -> 0x005f }
            java.lang.Object r0 = com.google.api.client.util.Data.parsePrimitiveValue(r7, r0)     // Catch:{ IllegalArgumentException -> 0x005f }
            return r0
        L_0x0102:
            if (r8 == 0) goto L_0x010d
            java.lang.annotation.Annotation r0 = r8.getAnnotation(r13)     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r0 != 0) goto L_0x010b
            goto L_0x010d
        L_0x010b:
            r2 = 0
            goto L_0x010e
        L_0x010d:
            r2 = r3
        L_0x010e:
            java.lang.String r0 = "number type formatted as a JSON number cannot use @JsonString annotation"
            com.google.api.client.util.Preconditions.checkArgument(r2, r0)     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r9 == 0) goto L_0x01a3
            java.lang.Class<java.math.BigDecimal> r0 = java.math.BigDecimal.class
            boolean r0 = r9.isAssignableFrom(r0)     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r0 == 0) goto L_0x011f
            goto L_0x01a3
        L_0x011f:
            java.lang.Class<java.math.BigInteger> r0 = java.math.BigInteger.class
            if (r9 != r0) goto L_0x0128
            java.math.BigInteger r0 = r16.getBigIntegerValue()     // Catch:{ IllegalArgumentException -> 0x005f }
            return r0
        L_0x0128:
            if (r9 == r14) goto L_0x019a
            java.lang.Class r0 = java.lang.Double.TYPE     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r9 != r0) goto L_0x0130
            goto L_0x019a
        L_0x0130:
            java.lang.Class<java.lang.Long> r0 = java.lang.Long.class
            if (r9 == r0) goto L_0x0191
            java.lang.Class r0 = java.lang.Long.TYPE     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r9 != r0) goto L_0x0139
            goto L_0x0191
        L_0x0139:
            if (r9 == r15) goto L_0x0188
            java.lang.Class r0 = java.lang.Float.TYPE     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r9 != r0) goto L_0x0140
            goto L_0x0188
        L_0x0140:
            java.lang.Class<java.lang.Integer> r0 = java.lang.Integer.class
            if (r9 == r0) goto L_0x017f
            java.lang.Class r0 = java.lang.Integer.TYPE     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r9 != r0) goto L_0x0149
            goto L_0x017f
        L_0x0149:
            java.lang.Class<java.lang.Short> r0 = java.lang.Short.class
            if (r9 == r0) goto L_0x0176
            java.lang.Class r0 = java.lang.Short.TYPE     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r9 != r0) goto L_0x0152
            goto L_0x0176
        L_0x0152:
            java.lang.Class<java.lang.Byte> r0 = java.lang.Byte.class
            if (r9 == r0) goto L_0x016d
            java.lang.Class r0 = java.lang.Byte.TYPE     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r9 != r0) goto L_0x015b
            goto L_0x016d
        L_0x015b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x005f }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x005f }
            r1.<init>(r5)     // Catch:{ IllegalArgumentException -> 0x005f }
            r1.append(r7)     // Catch:{ IllegalArgumentException -> 0x005f }
            java.lang.String r1 = r1.toString()     // Catch:{ IllegalArgumentException -> 0x005f }
            r0.<init>(r1)     // Catch:{ IllegalArgumentException -> 0x005f }
            throw r0     // Catch:{ IllegalArgumentException -> 0x005f }
        L_0x016d:
            byte r0 = r16.getByteValue()     // Catch:{ IllegalArgumentException -> 0x005f }
            java.lang.Byte r0 = java.lang.Byte.valueOf(r0)     // Catch:{ IllegalArgumentException -> 0x005f }
            return r0
        L_0x0176:
            short r0 = r16.getShortValue()     // Catch:{ IllegalArgumentException -> 0x005f }
            java.lang.Short r0 = java.lang.Short.valueOf(r0)     // Catch:{ IllegalArgumentException -> 0x005f }
            return r0
        L_0x017f:
            int r0 = r16.getIntValue()     // Catch:{ IllegalArgumentException -> 0x005f }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ IllegalArgumentException -> 0x005f }
            return r0
        L_0x0188:
            float r0 = r16.getFloatValue()     // Catch:{ IllegalArgumentException -> 0x005f }
            java.lang.Float r0 = java.lang.Float.valueOf(r0)     // Catch:{ IllegalArgumentException -> 0x005f }
            return r0
        L_0x0191:
            long r0 = r16.getLongValue()     // Catch:{ IllegalArgumentException -> 0x005f }
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch:{ IllegalArgumentException -> 0x005f }
            return r0
        L_0x019a:
            double r0 = r16.getDoubleValue()     // Catch:{ IllegalArgumentException -> 0x005f }
            java.lang.Double r0 = java.lang.Double.valueOf(r0)     // Catch:{ IllegalArgumentException -> 0x005f }
            return r0
        L_0x01a3:
            java.math.BigDecimal r0 = r16.getDecimalValue()     // Catch:{ IllegalArgumentException -> 0x005f }
            return r0
        L_0x01a8:
            if (r7 == 0) goto L_0x01bb
            java.lang.Class r0 = java.lang.Boolean.TYPE     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r9 == r0) goto L_0x01bb
            if (r9 == 0) goto L_0x01b9
            java.lang.Class<java.lang.Boolean> r0 = java.lang.Boolean.class
            boolean r0 = r9.isAssignableFrom(r0)     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r0 == 0) goto L_0x01b9
            goto L_0x01bb
        L_0x01b9:
            r0 = 0
            goto L_0x01bc
        L_0x01bb:
            r0 = r3
        L_0x01bc:
            java.lang.String r1 = "expected type Boolean or boolean but got %s"
            java.lang.Object[] r2 = new java.lang.Object[r3]     // Catch:{ IllegalArgumentException -> 0x005f }
            r3 = 0
            r2[r3] = r7     // Catch:{ IllegalArgumentException -> 0x005f }
            com.google.api.client.util.Preconditions.checkArgument(r0, r1, r2)     // Catch:{ IllegalArgumentException -> 0x005f }
            com.google.api.client.json.JsonToken r0 = com.google.api.client.json.JsonToken.VALUE_TRUE     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r11 != r0) goto L_0x01cd
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch:{ IllegalArgumentException -> 0x005f }
            goto L_0x01cf
        L_0x01cd:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch:{ IllegalArgumentException -> 0x005f }
        L_0x01cf:
            return r0
        L_0x01d0:
            boolean r11 = com.google.api.client.util.Types.isArray(r7)     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r7 == 0) goto L_0x01e3
            if (r11 != 0) goto L_0x01e3
            if (r9 == 0) goto L_0x01e1
            boolean r2 = com.google.api.client.util.Types.isAssignableToOrFrom(r9, r10)     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r2 == 0) goto L_0x01e1
            goto L_0x01e3
        L_0x01e1:
            r2 = 0
            goto L_0x01e4
        L_0x01e3:
            r2 = r3
        L_0x01e4:
            java.lang.String r4 = "expected collection or array type but got %s"
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch:{ IllegalArgumentException -> 0x005f }
            r5 = 0
            r3[r5] = r7     // Catch:{ IllegalArgumentException -> 0x005f }
            com.google.api.client.util.Preconditions.checkArgument(r2, r4, r3)     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r6 == 0) goto L_0x01f7
            if (r8 == 0) goto L_0x01f7
            java.util.Collection r1 = r6.newInstanceForArray(r1, r8)     // Catch:{ IllegalArgumentException -> 0x005f }
            goto L_0x01f8
        L_0x01f7:
            r1 = 0
        L_0x01f8:
            if (r1 != 0) goto L_0x01fe
            java.util.Collection r1 = com.google.api.client.util.Data.newCollectionInstance(r7)     // Catch:{ IllegalArgumentException -> 0x005f }
        L_0x01fe:
            r10 = r1
            if (r11 == 0) goto L_0x0206
            java.lang.reflect.Type r1 = com.google.api.client.util.Types.getArrayComponentType(r7)     // Catch:{ IllegalArgumentException -> 0x005f }
            goto L_0x0216
        L_0x0206:
            if (r9 == 0) goto L_0x0215
            java.lang.Class<java.lang.Iterable> r1 = java.lang.Iterable.class
            boolean r1 = r1.isAssignableFrom(r9)     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r1 == 0) goto L_0x0215
            java.lang.reflect.Type r1 = com.google.api.client.util.Types.getIterableParameter(r7)     // Catch:{ IllegalArgumentException -> 0x005f }
            goto L_0x0216
        L_0x0215:
            r1 = 0
        L_0x0216:
            java.lang.reflect.Type r7 = com.google.api.client.util.Data.resolveWildcardTypeOrTypeVariable(r0, r1)     // Catch:{ IllegalArgumentException -> 0x005f }
            r1 = r16
            r2 = r17
            r3 = r10
            r4 = r7
            r5 = r19
            r6 = r21
            r1.parseArray(r2, r3, r4, r5, r6)     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r11 == 0) goto L_0x0232
            java.lang.Class r0 = com.google.api.client.util.Types.getRawArrayComponentType(r0, r7)     // Catch:{ IllegalArgumentException -> 0x005f }
            java.lang.Object r0 = com.google.api.client.util.Types.toArray(r10, r0)     // Catch:{ IllegalArgumentException -> 0x005f }
            return r0
        L_0x0232:
            return r10
        L_0x0233:
            boolean r4 = com.google.api.client.util.Types.isArray(r7)     // Catch:{ IllegalArgumentException -> 0x005f }
            r4 = r4 ^ r3
            java.lang.String r5 = "expected object or map type but got %s"
            java.lang.Object[] r10 = new java.lang.Object[r3]     // Catch:{ IllegalArgumentException -> 0x005f }
            r11 = 0
            r10[r11] = r7     // Catch:{ IllegalArgumentException -> 0x005f }
            com.google.api.client.util.Preconditions.checkArgument(r4, r5, r10)     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r22 == 0) goto L_0x0249
            java.lang.reflect.Field r4 = getCachedTypemapFieldFor(r9)     // Catch:{ IllegalArgumentException -> 0x005f }
            goto L_0x024a
        L_0x0249:
            r4 = 0
        L_0x024a:
            if (r9 == 0) goto L_0x0253
            if (r6 == 0) goto L_0x0253
            java.lang.Object r1 = r6.newInstanceForObject(r1, r9)     // Catch:{ IllegalArgumentException -> 0x005f }
            goto L_0x0254
        L_0x0253:
            r1 = 0
        L_0x0254:
            if (r9 == 0) goto L_0x025e
            boolean r5 = com.google.api.client.util.Types.isAssignableToOrFrom(r9, r2)     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r5 == 0) goto L_0x025e
            r5 = r3
            goto L_0x025f
        L_0x025e:
            r5 = r11
        L_0x025f:
            if (r4 == 0) goto L_0x0268
            com.google.api.client.json.GenericJson r1 = new com.google.api.client.json.GenericJson     // Catch:{ IllegalArgumentException -> 0x005f }
            r1.<init>()     // Catch:{ IllegalArgumentException -> 0x005f }
        L_0x0266:
            r10 = r1
            goto L_0x0279
        L_0x0268:
            if (r1 != 0) goto L_0x0266
            if (r5 != 0) goto L_0x0274
            if (r9 != 0) goto L_0x026f
            goto L_0x0274
        L_0x026f:
            java.lang.Object r1 = com.google.api.client.util.Types.newInstance(r9)     // Catch:{ IllegalArgumentException -> 0x005f }
            goto L_0x0266
        L_0x0274:
            java.util.Map r1 = com.google.api.client.util.Data.newMapInstance(r9)     // Catch:{ IllegalArgumentException -> 0x005f }
            goto L_0x0266
        L_0x0279:
            int r1 = r19.size()     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r7 == 0) goto L_0x0282
            r0.add(r7)     // Catch:{ IllegalArgumentException -> 0x005f }
        L_0x0282:
            if (r5 == 0) goto L_0x02ab
            java.lang.Class<com.google.api.client.util.GenericData> r5 = com.google.api.client.util.GenericData.class
            boolean r5 = r5.isAssignableFrom(r9)     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r5 != 0) goto L_0x02ab
            boolean r2 = r2.isAssignableFrom(r9)     // Catch:{ IllegalArgumentException -> 0x005f }
            if (r2 == 0) goto L_0x0298
            java.lang.reflect.Type r2 = com.google.api.client.util.Types.getMapValueParameter(r7)     // Catch:{ IllegalArgumentException -> 0x005f }
            r5 = r2
            goto L_0x0299
        L_0x0298:
            r5 = 0
        L_0x0299:
            if (r5 == 0) goto L_0x02ab
            r3 = r10
            java.util.Map r3 = (java.util.Map) r3     // Catch:{ IllegalArgumentException -> 0x005f }
            r1 = r16
            r2 = r17
            r4 = r5
            r5 = r19
            r6 = r21
            r1.parseMap(r2, r3, r4, r5, r6)     // Catch:{ IllegalArgumentException -> 0x005f }
            return r10
        L_0x02ab:
            r9 = r16
            r9.parse((java.util.ArrayList<java.lang.reflect.Type>) r0, (java.lang.Object) r10, (com.google.api.client.json.CustomizeJsonParser) r6)     // Catch:{ IllegalArgumentException -> 0x02b6 }
            if (r7 == 0) goto L_0x02b9
            r0.remove(r1)     // Catch:{ IllegalArgumentException -> 0x02b6 }
            goto L_0x02b9
        L_0x02b6:
            r0 = move-exception
            goto L_0x032f
        L_0x02b9:
            if (r4 != 0) goto L_0x02bc
            return r10
        L_0x02bc:
            r1 = r10
            com.google.api.client.json.GenericJson r1 = (com.google.api.client.json.GenericJson) r1     // Catch:{ IllegalArgumentException -> 0x02b6 }
            java.lang.String r2 = r4.getName()     // Catch:{ IllegalArgumentException -> 0x02b6 }
            java.lang.Object r1 = r1.get(r2)     // Catch:{ IllegalArgumentException -> 0x02b6 }
            if (r1 == 0) goto L_0x02cb
            r2 = r3
            goto L_0x02cc
        L_0x02cb:
            r2 = r11
        L_0x02cc:
            java.lang.String r5 = "No value specified for @JsonPolymorphicTypeMap field"
            com.google.api.client.util.Preconditions.checkArgument(r2, r5)     // Catch:{ IllegalArgumentException -> 0x02b6 }
            java.lang.String r1 = r1.toString()     // Catch:{ IllegalArgumentException -> 0x02b6 }
            java.lang.Class<com.google.api.client.json.JsonPolymorphicTypeMap> r2 = com.google.api.client.json.JsonPolymorphicTypeMap.class
            java.lang.annotation.Annotation r2 = r4.getAnnotation(r2)     // Catch:{ IllegalArgumentException -> 0x02b6 }
            com.google.api.client.json.JsonPolymorphicTypeMap r2 = (com.google.api.client.json.JsonPolymorphicTypeMap) r2     // Catch:{ IllegalArgumentException -> 0x02b6 }
            com.google.api.client.json.JsonPolymorphicTypeMap$TypeDef[] r2 = r2.typeDefinitions()     // Catch:{ IllegalArgumentException -> 0x02b6 }
            int r4 = r2.length     // Catch:{ IllegalArgumentException -> 0x02b6 }
            r5 = r11
        L_0x02e3:
            if (r5 >= r4) goto L_0x02f9
            r6 = r2[r5]     // Catch:{ IllegalArgumentException -> 0x02b6 }
            java.lang.String r7 = r6.key()     // Catch:{ IllegalArgumentException -> 0x02b6 }
            boolean r7 = r7.equals(r1)     // Catch:{ IllegalArgumentException -> 0x02b6 }
            if (r7 == 0) goto L_0x02f7
            java.lang.Class r2 = r6.ref()     // Catch:{ IllegalArgumentException -> 0x02b6 }
            r4 = r2
            goto L_0x02fa
        L_0x02f7:
            int r5 = r5 + r3
            goto L_0x02e3
        L_0x02f9:
            r4 = 0
        L_0x02fa:
            if (r4 == 0) goto L_0x02fe
            r2 = r3
            goto L_0x02ff
        L_0x02fe:
            r2 = r11
        L_0x02ff:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x02b6 }
            r3.<init>()     // Catch:{ IllegalArgumentException -> 0x02b6 }
            java.lang.String r5 = "No TypeDef annotation found with key: "
            r3.append(r5)     // Catch:{ IllegalArgumentException -> 0x02b6 }
            r3.append(r1)     // Catch:{ IllegalArgumentException -> 0x02b6 }
            java.lang.String r1 = r3.toString()     // Catch:{ IllegalArgumentException -> 0x02b6 }
            com.google.api.client.util.Preconditions.checkArgument(r2, r1)     // Catch:{ IllegalArgumentException -> 0x02b6 }
            com.google.api.client.json.JsonFactory r1 = r16.getFactory()     // Catch:{ IllegalArgumentException -> 0x02b6 }
            java.lang.String r2 = r1.toString(r10)     // Catch:{ IllegalArgumentException -> 0x02b6 }
            com.google.api.client.json.JsonParser r1 = r1.createJsonParser((java.lang.String) r2)     // Catch:{ IllegalArgumentException -> 0x02b6 }
            r1.startParsing()     // Catch:{ IllegalArgumentException -> 0x02b6 }
            r6 = 0
            r7 = 0
            r5 = 0
            r2 = r17
            r3 = r4
            r4 = r19
            java.lang.Object r0 = r1.parseValue(r2, r3, r4, r5, r6, r7)     // Catch:{ IllegalArgumentException -> 0x02b6 }
            return r0
        L_0x032f:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r16.getCurrentName()
            if (r2 == 0) goto L_0x0342
            java.lang.String r3 = "key "
            r1.append(r3)
            r1.append(r2)
        L_0x0342:
            if (r8 == 0) goto L_0x0353
            if (r2 == 0) goto L_0x034b
            java.lang.String r2 = ", "
            r1.append(r2)
        L_0x034b:
            java.lang.String r2 = "field "
            r1.append(r2)
            r1.append(r8)
        L_0x0353:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1, r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.api.client.json.JsonParser.parseValue(java.lang.reflect.Field, java.lang.reflect.Type, java.util.ArrayList, java.lang.Object, com.google.api.client.json.CustomizeJsonParser, boolean):java.lang.Object");
    }

    private JsonToken startParsing() {
        JsonToken currentToken = getCurrentToken();
        if (currentToken == null) {
            currentToken = nextToken();
        }
        Preconditions.checkArgument(currentToken != null, "no JSON input found");
        return currentToken;
    }

    private JsonToken startParsingObjectOrArray() {
        JsonToken startParsing = startParsing();
        int i2 = AnonymousClass1.$SwitchMap$com$google$api$client$json$JsonToken[startParsing.ordinal()];
        boolean z2 = true;
        if (i2 != 1) {
            return i2 != 2 ? startParsing : nextToken();
        }
        JsonToken nextToken = nextToken();
        if (!(nextToken == JsonToken.FIELD_NAME || nextToken == JsonToken.END_OBJECT)) {
            z2 = false;
        }
        Preconditions.checkArgument(z2, nextToken);
        return nextToken;
    }

    public abstract void close();

    public abstract BigInteger getBigIntegerValue();

    public abstract byte getByteValue();

    public abstract String getCurrentName();

    public abstract JsonToken getCurrentToken();

    public abstract BigDecimal getDecimalValue();

    public abstract double getDoubleValue();

    public abstract JsonFactory getFactory();

    public abstract float getFloatValue();

    public abstract int getIntValue();

    public abstract long getLongValue();

    public abstract short getShortValue();

    public abstract String getText();

    public abstract JsonToken nextToken();

    public final <T> T parse(Class<T> cls) {
        return parse(cls, (CustomizeJsonParser) null);
    }

    public final <T> T parseAndClose(Class<T> cls) {
        return parseAndClose(cls, (CustomizeJsonParser) null);
    }

    public final <T> Collection<T> parseArray(Class<?> cls, Class<T> cls2) {
        return parseArray(cls, cls2, (CustomizeJsonParser) null);
    }

    public final <T> Collection<T> parseArrayAndClose(Class<?> cls, Class<T> cls2) {
        return parseArrayAndClose(cls, cls2, (CustomizeJsonParser) null);
    }

    public abstract JsonParser skipChildren();

    public final String skipToKey(Set<String> set) {
        JsonToken startParsingObjectOrArray = startParsingObjectOrArray();
        while (startParsingObjectOrArray == JsonToken.FIELD_NAME) {
            String text = getText();
            nextToken();
            if (set.contains(text)) {
                return text;
            }
            skipChildren();
            startParsingObjectOrArray = nextToken();
        }
        return null;
    }

    @Beta
    public final <T> T parse(Class<T> cls, CustomizeJsonParser customizeJsonParser) {
        return parse((Type) cls, false, customizeJsonParser);
    }

    @Beta
    public final <T> T parseAndClose(Class<T> cls, CustomizeJsonParser customizeJsonParser) {
        try {
            return parse(cls, customizeJsonParser);
        } finally {
            close();
        }
    }

    @Beta
    public final <T> Collection<T> parseArray(Class<?> cls, Class<T> cls2, CustomizeJsonParser customizeJsonParser) {
        Collection<Object> newCollectionInstance = Data.newCollectionInstance(cls);
        parseArray(newCollectionInstance, cls2, customizeJsonParser);
        return newCollectionInstance;
    }

    @Beta
    public final <T> Collection<T> parseArrayAndClose(Class<?> cls, Class<T> cls2, CustomizeJsonParser customizeJsonParser) {
        try {
            return parseArray(cls, cls2, customizeJsonParser);
        } finally {
            close();
        }
    }

    public final void skipToKey(String str) {
        skipToKey((Set<String>) Collections.singleton(str));
    }

    private <T> void parseArray(Field field, Collection<T> collection, Type type, ArrayList<Type> arrayList, CustomizeJsonParser customizeJsonParser) {
        JsonToken startParsingObjectOrArray = startParsingObjectOrArray();
        while (startParsingObjectOrArray != JsonToken.END_ARRAY) {
            collection.add(parseValue(field, type, arrayList, collection, customizeJsonParser, true));
            startParsingObjectOrArray = nextToken();
        }
    }

    public Object parse(Type type, boolean z2) {
        return parse(type, z2, (CustomizeJsonParser) null);
    }

    public final void parseAndClose(Object obj) {
        parseAndClose(obj, (CustomizeJsonParser) null);
    }

    public final <T> void parseArrayAndClose(Collection<? super T> collection, Class<T> cls) {
        parseArrayAndClose(collection, cls, (CustomizeJsonParser) null);
    }

    @Beta
    public Object parse(Type type, boolean z2, CustomizeJsonParser customizeJsonParser) {
        try {
            if (!Void.class.equals(type)) {
                startParsing();
            }
            Object parseValue = parseValue((Field) null, type, new ArrayList(), (Object) null, customizeJsonParser, true);
            if (z2) {
                close();
            }
            return parseValue;
        } catch (Throwable th) {
            if (z2) {
                close();
            }
            throw th;
        }
    }

    @Beta
    public final void parseAndClose(Object obj, CustomizeJsonParser customizeJsonParser) {
        try {
            parse(obj, customizeJsonParser);
        } finally {
            close();
        }
    }

    public final <T> void parseArray(Collection<? super T> collection, Class<T> cls) {
        parseArray(collection, cls, (CustomizeJsonParser) null);
    }

    @Beta
    public final <T> void parseArrayAndClose(Collection<? super T> collection, Class<T> cls, CustomizeJsonParser customizeJsonParser) {
        try {
            parseArray(collection, cls, customizeJsonParser);
        } finally {
            close();
        }
    }

    public final void parse(Object obj) {
        parse(obj, (CustomizeJsonParser) null);
    }

    @Beta
    public final <T> void parseArray(Collection<? super T> collection, Class<T> cls, CustomizeJsonParser customizeJsonParser) {
        parseArray((Field) null, collection, cls, new ArrayList(), customizeJsonParser);
    }

    @Beta
    public final void parse(Object obj, CustomizeJsonParser customizeJsonParser) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(obj.getClass());
        parse((ArrayList<Type>) arrayList, obj, customizeJsonParser);
    }

    private void parse(ArrayList<Type> arrayList, Object obj, CustomizeJsonParser customizeJsonParser) {
        if (obj instanceof GenericJson) {
            ((GenericJson) obj).setFactory(getFactory());
        }
        JsonToken startParsingObjectOrArray = startParsingObjectOrArray();
        Class<?> cls = obj.getClass();
        ClassInfo of = ClassInfo.of(cls);
        boolean isAssignableFrom = GenericData.class.isAssignableFrom(cls);
        if (isAssignableFrom || !Map.class.isAssignableFrom(cls)) {
            while (startParsingObjectOrArray == JsonToken.FIELD_NAME) {
                String text = getText();
                nextToken();
                if (customizeJsonParser == null || !customizeJsonParser.stopAt(obj, text)) {
                    FieldInfo fieldInfo = of.getFieldInfo(text);
                    if (fieldInfo != null) {
                        if (!fieldInfo.isFinal() || fieldInfo.isPrimitive()) {
                            Field field = fieldInfo.getField();
                            int size = arrayList.size();
                            arrayList.add(field.getGenericType());
                            Object parseValue = parseValue(field, fieldInfo.getGenericType(), arrayList, obj, customizeJsonParser, true);
                            arrayList.remove(size);
                            fieldInfo.setValue(obj, parseValue);
                        } else {
                            throw new IllegalArgumentException("final array/object fields are not supported");
                        }
                    } else if (isAssignableFrom) {
                        ((GenericData) obj).set(text, parseValue((Field) null, (Type) null, arrayList, obj, customizeJsonParser, true));
                    } else {
                        if (customizeJsonParser != null) {
                            customizeJsonParser.handleUnrecognizedKey(obj, text);
                        }
                        skipChildren();
                    }
                    startParsingObjectOrArray = nextToken();
                } else {
                    return;
                }
            }
            return;
        }
        parseMap((Field) null, (Map) obj, Types.getMapValueParameter(cls), arrayList, customizeJsonParser);
    }
}
