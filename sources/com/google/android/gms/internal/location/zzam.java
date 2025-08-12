package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.location.Location;
import android.os.IInterface;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.location.ActivityTransitionRequest;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.SleepSegmentRequest;
import com.google.android.gms.location.zzbq;

public interface zzam extends IInterface {
    void zzd(GeofencingRequest geofencingRequest, PendingIntent pendingIntent, zzak zzak);

    void zze(PendingIntent pendingIntent, zzak zzak, String str);

    void zzf(String[] strArr, zzak zzak, String str);

    void zzg(zzbq zzbq, zzak zzak);

    void zzh(long j2, boolean z2, PendingIntent pendingIntent);

    void zzi(ActivityTransitionRequest activityTransitionRequest, PendingIntent pendingIntent, IStatusCallback iStatusCallback);

    void zzj(PendingIntent pendingIntent, IStatusCallback iStatusCallback);

    void zzk(PendingIntent pendingIntent);

    void zzl(PendingIntent pendingIntent, IStatusCallback iStatusCallback);

    @Deprecated
    Location zzm();

    Location zzn(String str);

    void zzo(zzbc zzbc);

    void zzp(boolean z2);

    void zzq(Location location);

    void zzr(zzai zzai);

    LocationAvailability zzs(String str);

    void zzt(LocationSettingsRequest locationSettingsRequest, zzao zzao, String str);

    void zzu(zzl zzl);

    void zzv(PendingIntent pendingIntent, SleepSegmentRequest sleepSegmentRequest, IStatusCallback iStatusCallback);
}
