package com.google.android.gms.drive;

import com.google.android.gms.common.internal.Objects;

public class TransferPreferencesBuilder {
    public static final TransferPreferences DEFAULT_PREFERENCES = new zza(1, true, 256);
    private int zzbl;
    private boolean zzbm;
    private int zzbn;

    public static class zza implements TransferPreferences {
        private final int zzbl;
        private final boolean zzbm;
        private final int zzbn;

        public zza(int i2, boolean z2, int i3) {
            this.zzbl = i2;
            this.zzbm = z2;
            this.zzbn = i3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && zza.class == obj.getClass()) {
                zza zza = (zza) obj;
                return zza.zzbl == this.zzbl && zza.zzbm == this.zzbm && zza.zzbn == this.zzbn;
            }
        }

        public final int getBatteryUsagePreference() {
            return this.zzbn;
        }

        public final int getNetworkPreference() {
            return this.zzbl;
        }

        public final int hashCode() {
            return Objects.hashCode(Integer.valueOf(this.zzbl), Boolean.valueOf(this.zzbm), Integer.valueOf(this.zzbn));
        }

        public final boolean isRoamingAllowed() {
            return this.zzbm;
        }

        public final String toString() {
            int i2 = this.zzbl;
            boolean z2 = this.zzbm;
            int i3 = this.zzbn;
            return "NetworkPreference: " + i2 + ", IsRoamingAllowed " + z2 + ", BatteryUsagePreference " + i3;
        }
    }

    public TransferPreferencesBuilder() {
        this(DEFAULT_PREFERENCES);
    }

    public TransferPreferences build() {
        return new zza(this.zzbl, this.zzbm, this.zzbn);
    }

    public TransferPreferencesBuilder setBatteryUsagePreference(int i2) {
        this.zzbn = i2;
        return this;
    }

    public TransferPreferencesBuilder setIsRoamingAllowed(boolean z2) {
        this.zzbm = z2;
        return this;
    }

    public TransferPreferencesBuilder setNetworkPreference(int i2) {
        this.zzbl = i2;
        return this;
    }

    public TransferPreferencesBuilder(FileUploadPreferences fileUploadPreferences) {
        this.zzbl = fileUploadPreferences.getNetworkTypePreference();
        this.zzbm = fileUploadPreferences.isRoamingAllowed();
        this.zzbn = fileUploadPreferences.getBatteryUsagePreference();
    }

    public TransferPreferencesBuilder(TransferPreferences transferPreferences) {
        this.zzbl = transferPreferences.getNetworkPreference();
        this.zzbm = transferPreferences.isRoamingAllowed();
        this.zzbn = transferPreferences.getBatteryUsagePreference();
    }
}
