package com.google.android.gms.internal.play_billing;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import s.f;

final class zzgn {
    private static final char[] zza;

    static {
        char[] cArr = new char[80];
        zza = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static String zza(zzgl zzgl, String str) {
        StringBuilder c3 = f.c("# ", str);
        zzd(zzgl, c3, 0);
        return c3.toString();
    }

    public static void zzb(StringBuilder sb, int i2, String str, Object obj) {
        if (obj instanceof List) {
            for (Object zzb : (List) obj) {
                zzb(sb, i2, str, zzb);
            }
        } else if (obj instanceof Map) {
            for (Map.Entry zzb2 : ((Map) obj).entrySet()) {
                zzb(sb, i2, str, zzb2);
            }
        } else {
            sb.append(10);
            zzc(i2, sb);
            if (!str.isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(Character.toLowerCase(str.charAt(0)));
                for (int i3 = 1; i3 < str.length(); i3++) {
                    char charAt = str.charAt(i3);
                    if (Character.isUpperCase(charAt)) {
                        sb2.append("_");
                    }
                    sb2.append(Character.toLowerCase(charAt));
                }
                str = sb2.toString();
            }
            sb.append(str);
            if (obj instanceof String) {
                sb.append(": \"");
                zzei zzei = zzei.zzb;
                sb.append(zzhf.zza(new zzeg(((String) obj).getBytes(zzfo.zza))));
                sb.append('\"');
            } else if (obj instanceof zzei) {
                sb.append(": \"");
                sb.append(zzhf.zza((zzei) obj));
                sb.append('\"');
            } else if (obj instanceof zzfi) {
                sb.append(" {");
                zzd((zzfi) obj, sb, i2 + 2);
                sb.append("\n");
                zzc(i2, sb);
                sb.append("}");
            } else if (obj instanceof Map.Entry) {
                int i4 = i2 + 2;
                sb.append(" {");
                Map.Entry entry = (Map.Entry) obj;
                zzb(sb, i4, "key", entry.getKey());
                zzb(sb, i4, "value", entry.getValue());
                sb.append("\n");
                zzc(i2, sb);
                sb.append("}");
            } else {
                sb.append(": ");
                sb.append(obj);
            }
        }
    }

    private static void zzc(int i2, StringBuilder sb) {
        while (i2 > 0) {
            int i3 = 80;
            if (i2 <= 80) {
                i3 = i2;
            }
            sb.append(zza, 0, i3);
            i2 -= i3;
        }
    }

    private static void zzd(zzgl zzgl, StringBuilder sb, int i2) {
        int i3;
        Object obj;
        Method method;
        String substring;
        Object zzs;
        Method method2;
        zzgl zzgl2 = zzgl;
        StringBuilder sb2 = sb;
        int i4 = i2;
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = zzgl.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i5 = 0;
        while (true) {
            i3 = 3;
            if (i5 >= length) {
                break;
            }
            Method method3 = declaredMethods[i5];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        hashMap.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i5++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String substring2 = ((String) entry.getKey()).substring(i3);
            if (substring2.endsWith("List") && !substring2.endsWith("OrBuilderList") && !substring2.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                substring = substring2.substring(0, substring2.length() - 4);
                zzs = zzfi.zzs(method2, zzgl2, new Object[0]);
            } else if (!substring2.endsWith("Map") || substring2.equals("Map") || (method = (Method) entry.getValue()) == null || !method.getReturnType().equals(Map.class) || method.isAnnotationPresent(Deprecated.class) || !Modifier.isPublic(method.getModifiers())) {
                if (hashSet.contains("set".concat(substring2)) && (!substring2.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(substring2.substring(0, substring2.length() - 5)))))) {
                    Method method4 = (Method) entry.getValue();
                    Method method5 = (Method) hashMap.get("has".concat(substring2));
                    if (method4 != null) {
                        Object zzs2 = zzfi.zzs(method4, zzgl2, new Object[0]);
                        if (method5 == null) {
                            if (zzs2 instanceof Boolean) {
                                if (!((Boolean) zzs2).booleanValue()) {
                                }
                            } else if (zzs2 instanceof Integer) {
                                if (((Integer) zzs2).intValue() == 0) {
                                }
                            } else if (zzs2 instanceof Float) {
                                if (Float.floatToRawIntBits(((Float) zzs2).floatValue()) == 0) {
                                }
                            } else if (!(zzs2 instanceof Double)) {
                                if (zzs2 instanceof String) {
                                    obj = "";
                                } else if (zzs2 instanceof zzei) {
                                    obj = zzei.zzb;
                                } else if (zzs2 instanceof zzgl) {
                                    if (zzs2 == ((zzgl) zzs2).zzh()) {
                                    }
                                } else if ((zzs2 instanceof Enum) && ((Enum) zzs2).ordinal() == 0) {
                                }
                                if (zzs2.equals(obj)) {
                                }
                            } else if (Double.doubleToRawLongBits(((Double) zzs2).doubleValue()) == 0) {
                            }
                        } else if (!((Boolean) zzfi.zzs(method5, zzgl2, new Object[0])).booleanValue()) {
                        }
                        zzb(sb2, i4, substring2, zzs2);
                    }
                }
                i3 = 3;
            } else {
                substring = substring2.substring(0, substring2.length() - 3);
                zzs = zzfi.zzs(method, zzgl2, new Object[0]);
            }
            zzb(sb2, i4, substring, zzs);
            i3 = 3;
        }
        if (zzgl2 instanceof zzff) {
            Iterator zzf = ((zzff) zzgl2).zzb.zzf();
            if (zzf.hasNext()) {
                zzfg zzfg = (zzfg) ((Map.Entry) zzf.next()).getKey();
                throw null;
            }
        }
        zzhi zzhi = ((zzfi) zzgl2).zzc;
        if (zzhi != null) {
            zzhi.zzi(sb2, i4);
        }
    }
}
