package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

public final class zzak extends zzap implements zzam {
    public zzak(IBinder iBinder) {
        super(iBinder, "com.android.vending.billing.IInAppBillingService");
    }

    public final int zza(int i2, String str, String str2) {
        Parcel zzs = zzs();
        zzs.writeInt(3);
        zzs.writeString(str);
        zzs.writeString(str2);
        Parcel zzt = zzt(5, zzs);
        int readInt = zzt.readInt();
        zzt.recycle();
        return readInt;
    }

    public final int zzc(int i2, String str, String str2, Bundle bundle) {
        Parcel zzs = zzs();
        zzs.writeInt(i2);
        zzs.writeString(str);
        zzs.writeString(str2);
        zzar.zzc(zzs, bundle);
        Parcel zzt = zzt(10, zzs);
        int readInt = zzt.readInt();
        zzt.recycle();
        return readInt;
    }

    public final Bundle zzd(int i2, String str, String str2, Bundle bundle) {
        Parcel zzs = zzs();
        zzs.writeInt(9);
        zzs.writeString(str);
        zzs.writeString(str2);
        zzar.zzc(zzs, bundle);
        Parcel zzt = zzt(902, zzs);
        Bundle bundle2 = (Bundle) zzar.zza(zzt, Bundle.CREATOR);
        zzt.recycle();
        return bundle2;
    }

    public final Bundle zze(int i2, String str, String str2, Bundle bundle) {
        Parcel zzs = zzs();
        zzs.writeInt(9);
        zzs.writeString(str);
        zzs.writeString(str2);
        zzar.zzc(zzs, bundle);
        Parcel zzt = zzt(12, zzs);
        Bundle bundle2 = (Bundle) zzar.zza(zzt, Bundle.CREATOR);
        zzt.recycle();
        return bundle2;
    }

    public final Bundle zzf(int i2, String str, String str2, String str3, String str4) {
        Parcel zzs = zzs();
        zzs.writeInt(3);
        zzs.writeString(str);
        zzs.writeString(str2);
        zzs.writeString(str3);
        zzs.writeString((String) null);
        Parcel zzt = zzt(3, zzs);
        Bundle bundle = (Bundle) zzar.zza(zzt, Bundle.CREATOR);
        zzt.recycle();
        return bundle;
    }

    public final Bundle zzg(int i2, String str, String str2, String str3, String str4, Bundle bundle) {
        Parcel zzs = zzs();
        zzs.writeInt(i2);
        zzs.writeString(str);
        zzs.writeString(str2);
        zzs.writeString(str3);
        zzs.writeString((String) null);
        zzar.zzc(zzs, bundle);
        Parcel zzt = zzt(8, zzs);
        Bundle bundle2 = (Bundle) zzar.zza(zzt, Bundle.CREATOR);
        zzt.recycle();
        return bundle2;
    }

    public final Bundle zzh(int i2, String str, String str2, String str3) {
        Parcel zzs = zzs();
        zzs.writeInt(3);
        zzs.writeString(str);
        zzs.writeString(str2);
        zzs.writeString(str3);
        Parcel zzt = zzt(4, zzs);
        Bundle bundle = (Bundle) zzar.zza(zzt, Bundle.CREATOR);
        zzt.recycle();
        return bundle;
    }

    public final Bundle zzi(int i2, String str, String str2, String str3, Bundle bundle) {
        Parcel zzs = zzs();
        zzs.writeInt(i2);
        zzs.writeString(str);
        zzs.writeString(str2);
        zzs.writeString(str3);
        zzar.zzc(zzs, bundle);
        Parcel zzt = zzt(11, zzs);
        Bundle bundle2 = (Bundle) zzar.zza(zzt, Bundle.CREATOR);
        zzt.recycle();
        return bundle2;
    }

    public final Bundle zzj(int i2, String str, String str2, Bundle bundle, Bundle bundle2) {
        Parcel zzs = zzs();
        zzs.writeInt(i2);
        zzs.writeString(str);
        zzs.writeString(str2);
        zzar.zzc(zzs, bundle);
        zzar.zzc(zzs, bundle2);
        Parcel zzt = zzt(901, zzs);
        Bundle bundle3 = (Bundle) zzar.zza(zzt, Bundle.CREATOR);
        zzt.recycle();
        return bundle3;
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [com.google.android.gms.internal.play_billing.zzx, android.os.IBinder] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzk(int r2, java.lang.String r3, android.os.Bundle r4, com.google.android.gms.internal.play_billing.zzx r5) {
        /*
            r1 = this;
            android.os.Parcel r2 = r1.zzs()
            r0 = 21
            r2.writeInt(r0)
            r2.writeString(r3)
            com.google.android.gms.internal.play_billing.zzar.zzc(r2, r4)
            r2.writeStrongBinder(r5)
            r3 = 1501(0x5dd, float:2.103E-42)
            r1.zzv(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzak.zzk(int, java.lang.String, android.os.Bundle, com.google.android.gms.internal.play_billing.zzx):void");
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [com.google.android.gms.internal.play_billing.zzz, android.os.IBinder] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzl(int r2, java.lang.String r3, android.os.Bundle r4, com.google.android.gms.internal.play_billing.zzz r5) {
        /*
            r1 = this;
            android.os.Parcel r2 = r1.zzs()
            r0 = 22
            r2.writeInt(r0)
            r2.writeString(r3)
            com.google.android.gms.internal.play_billing.zzar.zzc(r2, r4)
            r2.writeStrongBinder(r5)
            r3 = 1801(0x709, float:2.524E-42)
            r1.zzv(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzak.zzl(int, java.lang.String, android.os.Bundle, com.google.android.gms.internal.play_billing.zzz):void");
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [com.google.android.gms.internal.play_billing.zzab, android.os.IBinder] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzm(int r2, java.lang.String r3, android.os.Bundle r4, com.google.android.gms.internal.play_billing.zzab r5) {
        /*
            r1 = this;
            android.os.Parcel r2 = r1.zzs()
            r0 = 21
            r2.writeInt(r0)
            r2.writeString(r3)
            com.google.android.gms.internal.play_billing.zzar.zzc(r2, r4)
            r2.writeStrongBinder(r5)
            r3 = 1601(0x641, float:2.243E-42)
            r1.zzv(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzak.zzm(int, java.lang.String, android.os.Bundle, com.google.android.gms.internal.play_billing.zzab):void");
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [com.google.android.gms.internal.play_billing.zzad, android.os.IBinder] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzn(int r2, java.lang.String r3, android.os.Bundle r4, com.google.android.gms.internal.play_billing.zzad r5) {
        /*
            r1 = this;
            android.os.Parcel r2 = r1.zzs()
            r0 = 18
            r2.writeInt(r0)
            r2.writeString(r3)
            com.google.android.gms.internal.play_billing.zzar.zzc(r2, r4)
            r2.writeStrongBinder(r5)
            r3 = 1301(0x515, float:1.823E-42)
            r1.zzu(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzak.zzn(int, java.lang.String, android.os.Bundle, com.google.android.gms.internal.play_billing.zzad):void");
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [com.google.android.gms.internal.play_billing.zzaf, android.os.IBinder] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzo(int r2, java.lang.String r3, android.os.Bundle r4, com.google.android.gms.internal.play_billing.zzaf r5) {
        /*
            r1 = this;
            android.os.Parcel r2 = r1.zzs()
            r0 = 22
            r2.writeInt(r0)
            r2.writeString(r3)
            com.google.android.gms.internal.play_billing.zzar.zzc(r2, r4)
            r2.writeStrongBinder(r5)
            r3 = 1901(0x76d, float:2.664E-42)
            r1.zzv(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzak.zzo(int, java.lang.String, android.os.Bundle, com.google.android.gms.internal.play_billing.zzaf):void");
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [com.google.android.gms.internal.play_billing.zzah, android.os.IBinder] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzp(int r2, java.lang.String r3, android.os.Bundle r4, com.google.android.gms.internal.play_billing.zzah r5) {
        /*
            r1 = this;
            android.os.Parcel r2 = r1.zzs()
            r0 = 21
            r2.writeInt(r0)
            r2.writeString(r3)
            com.google.android.gms.internal.play_billing.zzar.zzc(r2, r4)
            r2.writeStrongBinder(r5)
            r3 = 1401(0x579, float:1.963E-42)
            r1.zzv(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzak.zzp(int, java.lang.String, android.os.Bundle, com.google.android.gms.internal.play_billing.zzah):void");
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [com.google.android.gms.internal.play_billing.zzaj, android.os.IBinder] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzq(int r2, java.lang.String r3, android.os.Bundle r4, com.google.android.gms.internal.play_billing.zzaj r5) {
        /*
            r1 = this;
            android.os.Parcel r2 = r1.zzs()
            r0 = 24
            r2.writeInt(r0)
            r2.writeString(r3)
            com.google.android.gms.internal.play_billing.zzar.zzc(r2, r4)
            r2.writeStrongBinder(r5)
            r3 = 1701(0x6a5, float:2.384E-42)
            r1.zzv(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzak.zzq(int, java.lang.String, android.os.Bundle, com.google.android.gms.internal.play_billing.zzaj):void");
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [com.google.android.gms.internal.play_billing.zzao, android.os.IBinder] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzr(int r2, java.lang.String r3, android.os.Bundle r4, com.google.android.gms.internal.play_billing.zzao r5) {
        /*
            r1 = this;
            android.os.Parcel r2 = r1.zzs()
            r0 = 12
            r2.writeInt(r0)
            r2.writeString(r3)
            com.google.android.gms.internal.play_billing.zzar.zzc(r2, r4)
            r2.writeStrongBinder(r5)
            r3 = 1201(0x4b1, float:1.683E-42)
            r1.zzu(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzak.zzr(int, java.lang.String, android.os.Bundle, com.google.android.gms.internal.play_billing.zzao):void");
    }

    public final int zzw(int i2, String str, String str2) {
        Parcel zzs = zzs();
        zzs.writeInt(i2);
        zzs.writeString(str);
        zzs.writeString(str2);
        Parcel zzt = zzt(1, zzs);
        int readInt = zzt.readInt();
        zzt.recycle();
        return readInt;
    }
}
