package com.google.android.gms.drive.metadata;

import android.os.Bundle;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public abstract class zza<T> implements MetadataField<T> {
    private final String fieldName;
    private final Set<String> zziw;
    private final Set<String> zzix;
    private final int zziy;

    public zza(String str, int i2) {
        this.fieldName = (String) Preconditions.checkNotNull(str, "fieldName");
        this.zziw = Collections.singleton(str);
        this.zzix = Collections.emptySet();
        this.zziy = i2;
    }

    public final String getName() {
        return this.fieldName;
    }

    public String toString() {
        return this.fieldName;
    }

    public final T zza(Bundle bundle) {
        Preconditions.checkNotNull(bundle, "bundle");
        if (bundle.get(this.fieldName) != null) {
            return zzb(bundle);
        }
        return null;
    }

    public abstract void zza(Bundle bundle, T t2);

    public final Collection<String> zzaz() {
        return this.zziw;
    }

    public abstract T zzb(Bundle bundle);

    /* JADX WARNING: Removed duplicated region for block: B:3:0x000c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean zzb(com.google.android.gms.common.data.DataHolder r4, int r5, int r6) {
        /*
            r3 = this;
            java.util.Set<java.lang.String> r0 = r3.zziw
            java.util.Iterator r0 = r0.iterator()
        L_0x0006:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0026
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r2 = r4.isClosed()
            if (r2 != 0) goto L_0x0024
            boolean r2 = r4.hasColumn(r1)
            if (r2 == 0) goto L_0x0024
            boolean r1 = r4.hasNull(r1, r5, r6)
            if (r1 == 0) goto L_0x0006
        L_0x0024:
            r4 = 0
            return r4
        L_0x0026:
            r4 = 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.drive.metadata.zza.zzb(com.google.android.gms.common.data.DataHolder, int, int):boolean");
    }

    public abstract T zzc(DataHolder dataHolder, int i2, int i3);

    public zza(String str, Collection<String> collection, Collection<String> collection2, int i2) {
        this.fieldName = (String) Preconditions.checkNotNull(str, "fieldName");
        this.zziw = Collections.unmodifiableSet(new HashSet(collection));
        this.zzix = Collections.unmodifiableSet(new HashSet(collection2));
        this.zziy = i2;
    }

    public final T zza(DataHolder dataHolder, int i2, int i3) {
        if (zzb(dataHolder, i2, i3)) {
            return zzc(dataHolder, i2, i3);
        }
        return null;
    }

    public final void zza(DataHolder dataHolder, MetadataBundle metadataBundle, int i2, int i3) {
        Preconditions.checkNotNull(dataHolder, "dataHolder");
        Preconditions.checkNotNull(metadataBundle, "bundle");
        if (zzb(dataHolder, i2, i3)) {
            metadataBundle.zzb(this, zzc(dataHolder, i2, i3));
        }
    }

    public final void zza(T t2, Bundle bundle) {
        Preconditions.checkNotNull(bundle, "bundle");
        if (t2 == null) {
            bundle.putString(this.fieldName, (String) null);
        } else {
            zza(bundle, t2);
        }
    }
}
