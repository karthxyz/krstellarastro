package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialType;
import com.google.android.gms.internal.fido.zzau;
import com.google.android.gms.internal.fido.zzh;
import java.util.Arrays;
import java.util.List;

@SafeParcelable.Class(creator = "PublicKeyCredentialDescriptorCreator")
@SafeParcelable.Reserved({1})
public class PublicKeyCredentialDescriptor extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PublicKeyCredentialDescriptor> CREATOR = new zzam();
    private static final zzau zza = zzau.zzi(zzh.zza, zzh.zzb);
    @SafeParcelable.Field(getter = "getTypeAsString", id = 2, type = "java.lang.String")
    private final PublicKeyCredentialType zzb;
    @SafeParcelable.Field(getter = "getId", id = 3)
    private final byte[] zzc;
    @SafeParcelable.Field(getter = "getTransports", id = 4)
    private final List zzd;

    public static class UnsupportedPubKeyCredDescriptorException extends Exception {
        public UnsupportedPubKeyCredDescriptorException(String str) {
            super(str);
        }

        public UnsupportedPubKeyCredDescriptorException(String str, Throwable th) {
            super(str, th);
        }
    }

    @SafeParcelable.Constructor
    public PublicKeyCredentialDescriptor(@SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) byte[] bArr, @SafeParcelable.Param(id = 4) List<Transport> list) {
        Preconditions.checkNotNull(str);
        try {
            this.zzb = PublicKeyCredentialType.fromString(str);
            this.zzc = (byte[]) Preconditions.checkNotNull(bArr);
            this.zzd = list;
        } catch (PublicKeyCredentialType.UnsupportedPublicKeyCredTypeException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002b, code lost:
        r3 = r5.zzd;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialDescriptor
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialDescriptor r5 = (com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialDescriptor) r5
            com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialType r0 = r4.zzb
            com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialType r2 = r5.zzb
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0013
            return r1
        L_0x0013:
            byte[] r0 = r4.zzc
            byte[] r2 = r5.zzc
            boolean r0 = java.util.Arrays.equals(r0, r2)
            if (r0 != 0) goto L_0x001e
            return r1
        L_0x001e:
            java.util.List r0 = r4.zzd
            r2 = 1
            if (r0 != 0) goto L_0x0029
            java.util.List r3 = r5.zzd
            if (r3 == 0) goto L_0x0028
            goto L_0x0029
        L_0x0028:
            return r2
        L_0x0029:
            if (r0 == 0) goto L_0x0041
            java.util.List r3 = r5.zzd
            if (r3 != 0) goto L_0x0030
            goto L_0x0041
        L_0x0030:
            boolean r0 = r0.containsAll(r3)
            if (r0 == 0) goto L_0x0041
            java.util.List r5 = r5.zzd
            java.util.List r0 = r4.zzd
            boolean r5 = r5.containsAll(r0)
            if (r5 == 0) goto L_0x0041
            return r2
        L_0x0041:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialDescriptor.equals(java.lang.Object):boolean");
    }

    public byte[] getId() {
        return this.zzc;
    }

    public List<Transport> getTransports() {
        return this.zzd;
    }

    public PublicKeyCredentialType getType() {
        return this.zzb;
    }

    public String getTypeAsString() {
        return this.zzb.toString();
    }

    public int hashCode() {
        return Objects.hashCode(this.zzb, Integer.valueOf(Arrays.hashCode(this.zzc)), this.zzd);
    }

    public void writeToParcel(Parcel parcel, int i2) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, getTypeAsString(), false);
        SafeParcelWriter.writeByteArray(parcel, 3, getId(), false);
        SafeParcelWriter.writeTypedList(parcel, 4, getTransports(), false);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }
}
