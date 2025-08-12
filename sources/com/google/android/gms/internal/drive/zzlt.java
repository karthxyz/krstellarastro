package com.google.android.gms.internal.drive;

import com.google.android.gms.internal.drive.zzkk;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import s.f;

final class zzlt {
    public static String zza(zzlq zzlq, String str) {
        StringBuilder c3 = f.c("# ", str);
        zza(zzlq, c3, 0);
        return c3.toString();
    }

    private static final String zzo(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (Character.isUpperCase(charAt)) {
                sb.append("_");
            }
            sb.append(Character.toLowerCase(charAt));
        }
        return sb.toString();
    }

    private static void zza(zzlq zzlq, StringBuilder sb, int i2) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        TreeSet treeSet = new TreeSet();
        for (Method method : zzlq.getClass().getDeclaredMethods()) {
            hashMap2.put(method.getName(), method);
            if (method.getParameterTypes().length == 0) {
                hashMap.put(method.getName(), method);
                if (method.getName().startsWith("get")) {
                    treeSet.add(method.getName());
                }
            }
        }
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            String str2 = "";
            String replaceFirst = str.replaceFirst("get", str2);
            if (replaceFirst.endsWith("List") && !replaceFirst.endsWith("OrBuilderList") && !replaceFirst.equals("List")) {
                String valueOf = String.valueOf(replaceFirst.substring(0, 1).toLowerCase());
                String valueOf2 = String.valueOf(replaceFirst.substring(1, replaceFirst.length() - 4));
                String concat = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
                Method method2 = (Method) hashMap.get(str);
                if (method2 != null && method2.getReturnType().equals(List.class)) {
                    zza(sb, i2, zzo(concat), zzkk.zza(method2, (Object) zzlq, new Object[0]));
                }
            }
            if (replaceFirst.endsWith("Map") && !replaceFirst.equals("Map")) {
                String valueOf3 = String.valueOf(replaceFirst.substring(0, 1).toLowerCase());
                String valueOf4 = String.valueOf(replaceFirst.substring(1, replaceFirst.length() - 3));
                String concat2 = valueOf4.length() != 0 ? valueOf3.concat(valueOf4) : new String(valueOf3);
                Method method3 = (Method) hashMap.get(str);
                if (method3 != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                    zza(sb, i2, zzo(concat2), zzkk.zza(method3, (Object) zzlq, new Object[0]));
                }
            }
            if (((Method) hashMap2.get(replaceFirst.length() != 0 ? "set".concat(replaceFirst) : new String("set"))) != null) {
                if (replaceFirst.endsWith("Bytes")) {
                    String valueOf5 = String.valueOf(replaceFirst.substring(0, replaceFirst.length() - 5));
                    if (hashMap.containsKey(valueOf5.length() != 0 ? "get".concat(valueOf5) : new String("get"))) {
                    }
                }
                String valueOf6 = String.valueOf(replaceFirst.substring(0, 1).toLowerCase());
                String valueOf7 = String.valueOf(replaceFirst.substring(1));
                String concat3 = valueOf7.length() != 0 ? valueOf6.concat(valueOf7) : new String(valueOf6);
                Method method4 = (Method) hashMap.get(replaceFirst.length() != 0 ? "get".concat(replaceFirst) : new String("get"));
                Method method5 = (Method) hashMap.get(replaceFirst.length() != 0 ? "has".concat(replaceFirst) : new String("has"));
                if (method4 != null) {
                    Object zza = zzkk.zza(method4, (Object) zzlq, new Object[0]);
                    if (method5 == null) {
                        if (zza instanceof Boolean) {
                            if (!((Boolean) zza).booleanValue()) {
                            }
                        } else if (zza instanceof Integer) {
                            if (((Integer) zza).intValue() == 0) {
                            }
                        } else if (zza instanceof Float) {
                            if (((Float) zza).floatValue() == 0.0f) {
                            }
                        } else if (!(zza instanceof Double)) {
                            Object obj = str2;
                            if (!(zza instanceof String)) {
                                if (zza instanceof zzjc) {
                                    obj = zzjc.zznq;
                                } else if (zza instanceof zzlq) {
                                    if (zza == ((zzlq) zza).zzda()) {
                                    }
                                } else if ((zza instanceof Enum) && ((Enum) zza).ordinal() == 0) {
                                }
                            }
                            if (zza.equals(obj)) {
                            }
                        } else if (((Double) zza).doubleValue() == 0.0d) {
                        }
                    } else if (!((Boolean) zzkk.zza(method5, (Object) zzlq, new Object[0])).booleanValue()) {
                    }
                    zza(sb, i2, zzo(concat3), zza);
                }
            }
        }
        if (zzlq instanceof zzkk.zzc) {
            Iterator<Map.Entry<Object, Object>> it2 = ((zzkk.zzc) zzlq).zzrw.iterator();
            if (it2.hasNext()) {
                it2.next().getKey();
                throw new NoSuchMethodError();
            }
        }
        zzmy zzmy = ((zzkk) zzlq).zzrq;
        if (zzmy != null) {
            zzmy.zza(sb, i2);
        }
    }

    public static final void zza(StringBuilder sb, int i2, String str, Object obj) {
        if (obj instanceof List) {
            for (Object zza : (List) obj) {
                zza(sb, i2, str, zza);
            }
        } else if (obj instanceof Map) {
            for (Map.Entry zza2 : ((Map) obj).entrySet()) {
                zza(sb, i2, str, zza2);
            }
        } else {
            sb.append(10);
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                sb.append(' ');
            }
            sb.append(str);
            if (obj instanceof String) {
                sb.append(": \"");
                sb.append(zzmt.zzc(zzjc.zzk((String) obj)));
                sb.append('\"');
            } else if (obj instanceof zzjc) {
                sb.append(": \"");
                sb.append(zzmt.zzc((zzjc) obj));
                sb.append('\"');
            } else if (obj instanceof zzkk) {
                sb.append(" {");
                zza((zzkk) obj, sb, i2 + 2);
                sb.append("\n");
                while (i3 < i2) {
                    sb.append(' ');
                    i3++;
                }
                sb.append("}");
            } else if (obj instanceof Map.Entry) {
                sb.append(" {");
                Map.Entry entry = (Map.Entry) obj;
                int i5 = i2 + 2;
                zza(sb, i5, "key", entry.getKey());
                zza(sb, i5, "value", entry.getValue());
                sb.append("\n");
                while (i3 < i2) {
                    sb.append(' ');
                    i3++;
                }
                sb.append("}");
            } else {
                sb.append(": ");
                sb.append(obj.toString());
            }
        }
    }
}
