package com.google.android.gms.internal.drive;

import android.os.Bundle;
import android.util.SparseArray;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.util.GmsVersion;
import com.google.android.gms.drive.metadata.CustomPropertyKey;
import com.google.android.gms.drive.metadata.internal.AppVisibleCustomProperties;
import com.google.android.gms.drive.metadata.internal.zzc;
import com.google.android.gms.drive.metadata.internal.zzg;
import com.google.android.gms.drive.metadata.internal.zzm;
import java.util.Arrays;
import p.C0381h;

public class zzid extends zzm<AppVisibleCustomProperties> {
    public static final zzg zzlc = new zzie();

    public zzid(int i2) {
        super("customProperties", Arrays.asList(new String[]{"hasCustomProperties", "sqlId"}), Arrays.asList(new String[]{"customPropertiesExtra", "customPropertiesExtraHolder"}), GmsVersion.VERSION_LONGHORN);
    }

    private static AppVisibleCustomProperties zzf(DataHolder dataHolder, int i2, int i3) {
        DataHolder dataHolder2 = dataHolder;
        Bundle metadata = dataHolder.getMetadata();
        SparseArray sparseParcelableArray = metadata.getSparseParcelableArray("customPropertiesExtra");
        if (sparseParcelableArray == null) {
            if (metadata.getParcelable("customPropertiesExtraHolder") != null) {
                synchronized (dataHolder) {
                    DataHolder dataHolder3 = (DataHolder) dataHolder.getMetadata().getParcelable("customPropertiesExtraHolder");
                    if (dataHolder3 != null) {
                        try {
                            Bundle metadata2 = dataHolder3.getMetadata();
                            String string = metadata2.getString("entryIdColumn");
                            String string2 = metadata2.getString("keyColumn");
                            String string3 = metadata2.getString("visibilityColumn");
                            String string4 = metadata2.getString("valueColumn");
                            C0381h hVar = new C0381h();
                            for (int i4 = 0; i4 < dataHolder3.getCount(); i4++) {
                                int windowIndex = dataHolder3.getWindowIndex(i4);
                                long j2 = dataHolder3.getLong(string, i4, windowIndex);
                                String string5 = dataHolder3.getString(string2, i4, windowIndex);
                                int integer = dataHolder3.getInteger(string3, i4, windowIndex);
                                zzc zzc = new zzc(new CustomPropertyKey(string5, integer), dataHolder3.getString(string4, i4, windowIndex));
                                AppVisibleCustomProperties.zza zza = (AppVisibleCustomProperties.zza) hVar.r(j2);
                                if (zza == null) {
                                    zza = new AppVisibleCustomProperties.zza();
                                    hVar.v(j2, zza);
                                }
                                zza.zza(zzc);
                            }
                            SparseArray sparseArray = new SparseArray();
                            for (int i5 = 0; i5 < dataHolder.getCount(); i5++) {
                                AppVisibleCustomProperties.zza zza2 = (AppVisibleCustomProperties.zza) hVar.r(dataHolder2.getLong("sqlId", i5, dataHolder2.getWindowIndex(i5)));
                                if (zza2 != null) {
                                    sparseArray.append(i5, zza2.zzbb());
                                }
                            }
                            dataHolder.getMetadata().putSparseParcelableArray("customPropertiesExtra", sparseArray);
                            dataHolder3.close();
                            dataHolder.getMetadata().remove("customPropertiesExtraHolder");
                        } finally {
                            dataHolder3.close();
                            dataHolder.getMetadata().remove("customPropertiesExtraHolder");
                        }
                    }
                }
                sparseParcelableArray = metadata.getSparseParcelableArray("customPropertiesExtra");
            }
            if (sparseParcelableArray == null) {
                return AppVisibleCustomProperties.zzjb;
            }
        }
        return (AppVisibleCustomProperties) sparseParcelableArray.get(i2, AppVisibleCustomProperties.zzjb);
    }

    public final /* synthetic */ Object zzc(DataHolder dataHolder, int i2, int i3) {
        return zzf(dataHolder, i2, i3);
    }

    /* access modifiers changed from: private */
    public static void zzc(DataHolder dataHolder) {
        Bundle metadata = dataHolder.getMetadata();
        if (metadata != null) {
            synchronized (dataHolder) {
                try {
                    DataHolder dataHolder2 = (DataHolder) metadata.getParcelable("customPropertiesExtraHolder");
                    if (dataHolder2 != null) {
                        dataHolder2.close();
                        metadata.remove("customPropertiesExtraHolder");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
