package com.google.android.gms.drive.query.internal;

import com.google.android.gms.drive.metadata.MetadataField;
import com.google.android.gms.drive.metadata.zzb;
import java.util.List;

public interface zzj<F> {
    <T> F zza(zzb<T> zzb, T t2);

    <T> F zza(zzx zzx, MetadataField<T> metadataField, T t2);

    F zza(zzx zzx, List<F> list);

    F zza(F f2);

    F zzbj();

    F zzbk();

    <T> F zzc(MetadataField<T> metadataField, T t2);

    F zze(MetadataField<?> metadataField);

    F zzi(String str);
}
