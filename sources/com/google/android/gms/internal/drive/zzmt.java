package com.google.android.gms.internal.drive;

final class zzmt {
    public static String zzc(zzjc zzjc) {
        String str;
        zzmu zzmu = new zzmu(zzjc);
        StringBuilder sb = new StringBuilder(zzmu.size());
        for (int i2 = 0; i2 < zzmu.size(); i2++) {
            int zzs = zzmu.zzs(i2);
            if (zzs == 34) {
                str = "\\\"";
            } else if (zzs == 39) {
                str = "\\'";
            } else if (zzs != 92) {
                switch (zzs) {
                    case 7:
                        str = "\\a";
                        break;
                    case 8:
                        str = "\\b";
                        break;
                    case 9:
                        str = "\\t";
                        break;
                    case 10:
                        str = "\\n";
                        break;
                    case 11:
                        str = "\\v";
                        break;
                    case 12:
                        str = "\\f";
                        break;
                    case 13:
                        str = "\\r";
                        break;
                    default:
                        if (zzs < 32 || zzs > 126) {
                            sb.append('\\');
                            sb.append((char) (((zzs >>> 6) & 3) + 48));
                            sb.append((char) (((zzs >>> 3) & 7) + 48));
                            zzs = (zzs & 7) + 48;
                        }
                        sb.append((char) zzs);
                        continue;
                }
            } else {
                str = "\\\\";
            }
            sb.append(str);
        }
        return sb.toString();
    }
}
