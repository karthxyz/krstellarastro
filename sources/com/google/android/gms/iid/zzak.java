package com.google.android.gms.iid;

import A.a;
import A.i;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import p.C0384k;

public final class zzak {
    private SharedPreferences zzde;
    private final zzn zzdf;
    private final Map<String, zzo> zzdg;
    private Context zzl;

    public zzak(Context context) {
        this(context, new zzn());
    }

    private static String zzd(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(a.k(a.k(a.k(4, str), str2), str3));
        sb.append(str);
        sb.append("|T|");
        sb.append(str2);
        sb.append("|");
        sb.append(str3);
        return sb.toString();
    }

    private static String zze(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(a.k(a.k(a.k(14, str), str2), str3));
        sb.append(str);
        sb.append("|T-timestamp|");
        sb.append(str2);
        sb.append("|");
        sb.append(str3);
        return sb.toString();
    }

    public static String zzh(String str, String str2) {
        StringBuilder sb = new StringBuilder(a.k(a.k(3, str), str2));
        sb.append(str);
        sb.append("|S|");
        sb.append(str2);
        return sb.toString();
    }

    public final synchronized String get(String str) {
        return this.zzde.getString(str, (String) null);
    }

    public final boolean isEmpty() {
        return this.zzde.getAll().isEmpty();
    }

    public final synchronized String zzf(String str, String str2, String str3) {
        return this.zzde.getString(zzd(str, str2, str3), (String) null);
    }

    public final synchronized long zzg(String str, String str2, String str3) {
        return this.zzde.getLong(zze(str, str2, str3), -1);
    }

    public final synchronized void zzi(String str) {
        try {
            SharedPreferences.Editor edit = this.zzde.edit();
            for (String next : this.zzde.getAll().keySet()) {
                if (next.startsWith(str)) {
                    edit.remove(next);
                }
            }
            edit.commit();
        } finally {
        }
    }

    public final synchronized zzo zzj(String str) {
        zzo zzo;
        zzo zzo2 = this.zzdg.get(str);
        if (zzo2 != null) {
            return zzo2;
        }
        try {
            zzo = this.zzdf.zze(this.zzl, str);
        } catch (zzp unused) {
            Log.w("InstanceID/Store", "Stored data is corrupt, generating new identity");
            InstanceIDListenerService.zzd(this.zzl, this);
            zzo = this.zzdf.zzf(this.zzl, str);
        }
        this.zzdg.put(str, zzo);
        return zzo;
    }

    public final void zzk(String str) {
        synchronized (this) {
            this.zzdg.remove(str);
        }
        zzn.zzg(this.zzl, str);
        zzi(String.valueOf(str).concat("|"));
    }

    public final synchronized void zzz() {
        this.zzdg.clear();
        zzn.zzi(this.zzl);
        this.zzde.edit().clear().commit();
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [p.k, java.util.Map<java.lang.String, com.google.android.gms.iid.zzo>] */
    @VisibleForTesting
    private zzak(Context context, zzn zzn) {
        this.zzdg = new C0384k();
        this.zzl = context;
        this.zzde = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.zzdf = zzn;
        File file = new File(i.getNoBackupFilesDir(this.zzl), "com.google.android.gms.appid-no-backup");
        if (!file.exists()) {
            try {
                if (file.createNewFile() && !isEmpty()) {
                    Log.i("InstanceID/Store", "App restored, clearing state");
                    InstanceIDListenerService.zzd(this.zzl, this);
                }
            } catch (IOException e2) {
                if (Log.isLoggable("InstanceID/Store", 3)) {
                    String valueOf = String.valueOf(e2.getMessage());
                    Log.d("InstanceID/Store", valueOf.length() != 0 ? "Error creating file in no backup dir: ".concat(valueOf) : new String("Error creating file in no backup dir: "));
                }
            }
        }
    }

    public final synchronized void zzd(String str, String str2, String str3, String str4, String str5) {
        String zzd = zzd(str, str2, str3);
        String zze = zze(str, str2, str3);
        SharedPreferences.Editor edit = this.zzde.edit();
        edit.putString(zzd, str4);
        edit.putLong(zze, System.currentTimeMillis());
        edit.putString("appVersion", str5);
        edit.commit();
    }

    public final synchronized void zzh(String str, String str2, String str3) {
        SharedPreferences.Editor edit = this.zzde.edit();
        edit.remove(zzd(str, str2, str3));
        edit.remove(zze(str, str2, str3));
        edit.commit();
    }
}
