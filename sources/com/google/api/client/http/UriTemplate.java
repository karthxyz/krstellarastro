package com.google.api.client.http;

import com.fasterxml.jackson.core.JsonPointer;
import com.google.api.client.util.Data;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.escape.CharEscapers;
import com.google.common.math.a;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class UriTemplate {
    private static final String COMPOSITE_NON_EXPLODE_JOINER = ",";
    static final Map<Character, CompositeOutput> COMPOSITE_PREFIXES = new HashMap();

    public enum CompositeOutput {
        PLUS('+', "", UriTemplate.COMPOSITE_NON_EXPLODE_JOINER, false, true),
        HASH('#', "#", UriTemplate.COMPOSITE_NON_EXPLODE_JOINER, false, true),
        DOT('.', ".", ".", false, false),
        FORWARD_SLASH(Character.valueOf(JsonPointer.SEPARATOR), "/", "/", false, false),
        SEMI_COLON(';', ";", ";", true, false),
        QUERY('?', "?", "&", true, false),
        AMP('&', "&", "&", true, false),
        SIMPLE((String) null, "", UriTemplate.COMPOSITE_NON_EXPLODE_JOINER, false, false);
        
        private final String explodeJoiner;
        private final String outputPrefix;
        private final Character propertyPrefix;
        private final boolean requiresVarAssignment;
        private final boolean reservedExpansion;

        private CompositeOutput(Character ch, String str, String str2, boolean z2, boolean z3) {
            this.propertyPrefix = ch;
            this.outputPrefix = (String) Preconditions.checkNotNull(str);
            this.explodeJoiner = (String) Preconditions.checkNotNull(str2);
            this.requiresVarAssignment = z2;
            this.reservedExpansion = z3;
            if (ch != null) {
                UriTemplate.COMPOSITE_PREFIXES.put(ch, this);
            }
        }

        public String getEncodedValue(String str) {
            return this.reservedExpansion ? CharEscapers.escapeUriPathWithoutReserved(str) : CharEscapers.escapeUri(str);
        }

        public String getExplodeJoiner() {
            return this.explodeJoiner;
        }

        public String getOutputPrefix() {
            return this.outputPrefix;
        }

        public boolean getReservedExpansion() {
            return this.reservedExpansion;
        }

        public int getVarNameStartIndex() {
            return this.propertyPrefix == null ? 0 : 1;
        }

        public boolean requiresVarAssignment() {
            return this.requiresVarAssignment;
        }
    }

    static {
        CompositeOutput.values();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00c5, code lost:
        if (r9 != null) goto L_0x00c7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String expand(java.lang.String r12, java.lang.Object r13, boolean r14) {
        /*
            java.util.Map r13 = getMap(r13)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r1 = r12.length()
            r2 = 0
            r3 = r2
        L_0x000f:
            if (r3 >= r1) goto L_0x00f1
            r4 = 123(0x7b, float:1.72E-43)
            int r4 = r12.indexOf(r4, r3)
            r5 = -1
            if (r4 != r5) goto L_0x0028
            if (r3 != 0) goto L_0x001f
            if (r14 != 0) goto L_0x001f
            return r12
        L_0x001f:
            java.lang.String r12 = r12.substring(r3)
            r0.append(r12)
            goto L_0x00f1
        L_0x0028:
            java.lang.String r3 = r12.substring(r3, r4)
            r0.append(r3)
            int r3 = r4 + 2
            r5 = 125(0x7d, float:1.75E-43)
            int r3 = r12.indexOf(r5, r3)
            int r5 = r3 + 1
            int r4 = r4 + 1
            java.lang.String r3 = r12.substring(r4, r3)
            com.google.api.client.http.UriTemplate$CompositeOutput r4 = getCompositeOutput(r3)
            r6 = 44
            com.google.common.base.Splitter r6 = com.google.common.base.Splitter.on((char) r6)
            java.util.List r3 = r6.splitToList(r3)
            java.util.ListIterator r3 = r3.listIterator()
            r6 = 1
            r7 = r6
        L_0x0053:
            boolean r8 = r3.hasNext()
            if (r8 == 0) goto L_0x00ee
            java.lang.Object r8 = r3.next()
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r9 = "*"
            boolean r9 = r8.endsWith(r9)
            int r10 = r3.nextIndex()
            if (r10 != r6) goto L_0x0070
            int r10 = r4.getVarNameStartIndex()
            goto L_0x0071
        L_0x0070:
            r10 = r2
        L_0x0071:
            int r11 = r8.length()
            if (r9 == 0) goto L_0x0079
            int r11 = r11 + -1
        L_0x0079:
            java.lang.String r8 = r8.substring(r10, r11)
            java.lang.Object r10 = r13.remove(r8)
            if (r10 != 0) goto L_0x0084
            goto L_0x0053
        L_0x0084:
            if (r7 != 0) goto L_0x008e
            java.lang.String r11 = r4.getExplodeJoiner()
            r0.append(r11)
            goto L_0x0096
        L_0x008e:
            java.lang.String r7 = r4.getOutputPrefix()
            r0.append(r7)
            r7 = r2
        L_0x0096:
            boolean r11 = r10 instanceof java.util.Iterator
            if (r11 == 0) goto L_0x00a1
            java.util.Iterator r10 = (java.util.Iterator) r10
        L_0x009c:
            java.lang.String r8 = getListPropertyValue(r8, r10, r9, r4)
            goto L_0x00e9
        L_0x00a1:
            boolean r11 = r10 instanceof java.lang.Iterable
            if (r11 != 0) goto L_0x00e0
            java.lang.Class r11 = r10.getClass()
            boolean r11 = r11.isArray()
            if (r11 == 0) goto L_0x00b0
            goto L_0x00e0
        L_0x00b0:
            java.lang.Class r11 = r10.getClass()
            boolean r11 = r11.isEnum()
            if (r11 == 0) goto L_0x00cc
            r9 = r10
            java.lang.Enum r9 = (java.lang.Enum) r9
            com.google.api.client.util.FieldInfo r9 = com.google.api.client.util.FieldInfo.of((java.lang.Enum<?>) r9)
            java.lang.String r9 = r9.getName()
            if (r9 == 0) goto L_0x00db
        L_0x00c7:
            java.lang.String r8 = getSimpleValue(r8, r9, r4)
            goto L_0x00e9
        L_0x00cc:
            boolean r11 = com.google.api.client.util.Data.isValueOfPrimitiveType(r10)
            if (r11 != 0) goto L_0x00db
            java.util.Map r10 = getMap(r10)
            java.lang.String r8 = getMapPropertyValue(r8, r10, r9, r4)
            goto L_0x00e9
        L_0x00db:
            java.lang.String r9 = r10.toString()
            goto L_0x00c7
        L_0x00e0:
            java.lang.Iterable r10 = com.google.api.client.util.Types.iterableOf(r10)
            java.util.Iterator r10 = r10.iterator()
            goto L_0x009c
        L_0x00e9:
            r0.append(r8)
            goto L_0x0053
        L_0x00ee:
            r3 = r5
            goto L_0x000f
        L_0x00f1:
            if (r14 == 0) goto L_0x00fa
            java.util.Set r12 = r13.entrySet()
            com.google.api.client.http.GenericUrl.addQueryParams(r12, r0)
        L_0x00fa:
            java.lang.String r12 = r0.toString()
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.api.client.http.UriTemplate.expand(java.lang.String, java.lang.Object, boolean):java.lang.String");
    }

    public static CompositeOutput getCompositeOutput(String str) {
        CompositeOutput compositeOutput = COMPOSITE_PREFIXES.get(Character.valueOf(str.charAt(0)));
        return compositeOutput == null ? CompositeOutput.SIMPLE : compositeOutput;
    }

    private static String getListPropertyValue(String str, Iterator<?> it, boolean z2, CompositeOutput compositeOutput) {
        String str2;
        if (!it.hasNext()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        if (z2) {
            str2 = compositeOutput.getExplodeJoiner();
        } else {
            if (compositeOutput.requiresVarAssignment()) {
                sb.append(CharEscapers.escapeUriPath(str));
                sb.append("=");
            }
            str2 = COMPOSITE_NON_EXPLODE_JOINER;
        }
        while (it.hasNext()) {
            if (z2 && compositeOutput.requiresVarAssignment()) {
                sb.append(CharEscapers.escapeUriPath(str));
                sb.append("=");
            }
            sb.append(compositeOutput.getEncodedValue(it.next().toString()));
            if (it.hasNext()) {
                sb.append(str2);
            }
        }
        return sb.toString();
    }

    private static Map<String, Object> getMap(Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry next : Data.mapOf(obj).entrySet()) {
            Object value = next.getValue();
            if (value != null && !Data.isNull(value)) {
                linkedHashMap.put(next.getKey(), value);
            }
        }
        return linkedHashMap;
    }

    private static String getMapPropertyValue(String str, Map<String, Object> map, boolean z2, CompositeOutput compositeOutput) {
        String str2;
        if (map.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        String str3 = "=";
        if (z2) {
            str2 = compositeOutput.getExplodeJoiner();
        } else {
            if (compositeOutput.requiresVarAssignment()) {
                sb.append(CharEscapers.escapeUriPath(str));
                sb.append(str3);
            }
            str3 = COMPOSITE_NON_EXPLODE_JOINER;
            str2 = str3;
        }
        Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry next = it.next();
            String encodedValue = compositeOutput.getEncodedValue((String) next.getKey());
            String encodedValue2 = compositeOutput.getEncodedValue(next.getValue().toString());
            sb.append(encodedValue);
            sb.append(str3);
            sb.append(encodedValue2);
            if (it.hasNext()) {
                sb.append(str2);
            }
        }
        return sb.toString();
    }

    private static String getSimpleValue(String str, String str2, CompositeOutput compositeOutput) {
        if (compositeOutput.requiresVarAssignment()) {
            return a.h(str, "=", compositeOutput.getEncodedValue(str2));
        }
        return compositeOutput.getEncodedValue(str2);
    }

    public static String expand(String str, String str2, Object obj, boolean z2) {
        if (str2.startsWith("/")) {
            GenericUrl genericUrl = new GenericUrl(str);
            genericUrl.setRawPath((String) null);
            str2 = genericUrl.build() + str2;
        } else if (!str2.startsWith("http://") && !str2.startsWith("https://")) {
            str2 = a.g(str, str2);
        }
        return expand(str2, obj, z2);
    }
}
