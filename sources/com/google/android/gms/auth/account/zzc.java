package com.google.android.gms.auth.account;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.auth.zza;

public final class zzc extends zza implements zze {
    public zzc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.account.IWorkAccountService");
    }

    public final void zzd(zzb zzb, String str) {
        Parcel zza = zza();
        com.google.android.gms.internal.auth.zzc.zzd(zza, zzb);
        zza.writeString(str);
        zzc(2, zza);
    }

    public final void zze(zzb zzb, Account account) {
        Parcel zza = zza();
        com.google.android.gms.internal.auth.zzc.zzd(zza, zzb);
        com.google.android.gms.internal.auth.zzc.zzc(zza, account);
        zzc(3, zza);
    }

    public final void zzf(boolean z2) {
        Parcel zza = zza();
        int i2 = com.google.android.gms.internal.auth.zzc.zza;
        zza.writeInt(z2 ? 1 : 0);
        zzc(1, zza);
    }
}
