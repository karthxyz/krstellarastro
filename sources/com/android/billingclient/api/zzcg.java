package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzhv;
import com.google.android.gms.internal.play_billing.zzhx;
import com.google.android.gms.internal.play_billing.zzic;
import com.google.android.gms.internal.play_billing.zzie;
import com.google.android.gms.internal.play_billing.zzig;
import com.google.android.gms.internal.play_billing.zzil;

public final /* synthetic */ class zzcg {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f4132a = 0;

    static {
        int i2 = zzch.f4133a;
    }

    public static zzhx a(zzie zzie, int i2, BillingResult billingResult, String str, zzil zzil) {
        try {
            zzic zzc = zzig.zzc();
            zzc.zzo(billingResult.f4112a);
            zzc.zzl(billingResult.f4114c);
            int i3 = billingResult.f4113b;
            if (i3 != 0) {
                zzc.zzm(i3);
            }
            if (zzie != null) {
                zzc.zzn(zzie);
            }
            if (str != null) {
                zzc.zza(str);
            }
            zzhv zzc2 = zzhx.zzc();
            zzc2.zzl(zzc);
            zzc2.zzp(i2);
            if (!zzil.equals(zzil.BROADCAST_ACTION_UNSPECIFIED)) {
                zzc2.zza(zzil);
            }
            return (zzhx) zzc2.zze();
        } catch (Throwable th) {
            zzc.zzo("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }
}
