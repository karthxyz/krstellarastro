package com.google.android.gms.internal.play_billing;

import A.a;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.internal.play_billing.zzfe;
import com.google.android.gms.internal.play_billing.zzfi;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public abstract class zzfi<MessageType extends zzfi<MessageType, BuilderType>, BuilderType extends zzfe<MessageType, BuilderType>> extends zzds<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    protected zzhi zzc = zzhi.zzc();
    private int zzd = -1;

    /* access modifiers changed from: private */
    public static final boolean zzA(zzfi zzfi, boolean z2) {
        byte byteValue = ((Byte) zzfi.zzb(1, (Object) null, (Object) null)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean zzk = zzgs.zza().zzb(zzfi.getClass()).zzk(zzfi);
        if (z2) {
            zzfi.zzb(2, true != zzk ? null : zzfi, (Object) null);
        }
        return zzk;
    }

    private final int zzc(zzgv zzgv) {
        return zzgs.zza().zzb(getClass()).zza(this);
    }

    private static zzfi zzd(zzfi zzfi, byte[] bArr, int i2, int i3, zzeu zzeu) {
        if (i3 == 0) {
            return zzfi;
        }
        zzfi zzo = zzfi.zzo();
        try {
            zzgv zzb2 = zzgs.zza().zzb(zzo.getClass());
            zzb2.zzh(zzo, bArr, 0, i3, new zzdw(zzeu));
            zzb2.zzf(zzo);
            return zzo;
        } catch (zzfq e2) {
            throw e2;
        } catch (zzhg e3) {
            throw e3.zza();
        } catch (IOException e4) {
            if (e4.getCause() instanceof zzfq) {
                throw ((zzfq) e4.getCause());
            }
            throw new zzfq(e4);
        } catch (IndexOutOfBoundsException unused) {
            throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public static zzfi zzn(Class cls) {
        Map map = zzb;
        zzfi zzfi = (zzfi) map.get(cls);
        if (zzfi == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzfi = (zzfi) map.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (zzfi == null) {
            zzfi = (zzfi) ((zzfi) zzho.zze(cls)).zzb(6, (Object) null, (Object) null);
            if (zzfi != null) {
                map.put(cls, zzfi);
            } else {
                throw new IllegalStateException();
            }
        }
        return zzfi;
    }

    public static zzfi zzp(zzfi zzfi, byte[] bArr, zzeu zzeu) {
        zzfi zzd2 = zzd(zzfi, bArr, 0, bArr.length, zzeu);
        if (zzd2 == null || zzA(zzd2, true)) {
            return zzd2;
        }
        throw new zzhg(zzd2).zza();
    }

    public static zzfm zzq() {
        return zzfj.zzf();
    }

    public static zzfn zzr() {
        return zzgt.zze();
    }

    public static Object zzs(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e2);
        } catch (InvocationTargetException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            } else if (cause instanceof Error) {
                throw ((Error) cause);
            } else {
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
        }
    }

    public static Object zzt(zzgl zzgl, String str, Object[] objArr) {
        return new zzgu(zzgl, str, objArr);
    }

    public static void zzw(Class cls, zzfi zzfi) {
        zzfi.zzv();
        zzb.put(cls, zzfi);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzgs.zza().zzb(getClass()).zzj(this, (zzfi) obj);
    }

    public final int hashCode() {
        if (zzz()) {
            return zzi();
        }
        int i2 = this.zza;
        if (i2 != 0) {
            return i2;
        }
        int zzi = zzi();
        this.zza = zzi;
        return zzi;
    }

    public final String toString() {
        return zzgn.zza(this, super.toString());
    }

    public final /* synthetic */ zzgk zzK() {
        return (zzfe) zzb(5, (Object) null, (Object) null);
    }

    public final void zzL(zzep zzep) {
        zzgs.zza().zzb(getClass()).zzi(this, zzeq.zza(zzep));
    }

    public abstract Object zzb(int i2, Object obj, Object obj2);

    public final int zze(zzgv zzgv) {
        if (zzz()) {
            int zza = zzgv.zza(this);
            if (zza >= 0) {
                return zza;
            }
            throw new IllegalStateException(a.n(zza, "serialized size must be non-negative, was "));
        }
        int i2 = this.zzd & Api.BaseClientBuilder.API_PRIORITY_OTHER;
        if (i2 != Integer.MAX_VALUE) {
            return i2;
        }
        int zza2 = zzgv.zza(this);
        if (zza2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | zza2;
            return zza2;
        }
        throw new IllegalStateException(a.n(zza2, "serialized size must be non-negative, was "));
    }

    public final /* synthetic */ zzgl zzh() {
        return (zzfi) zzb(6, (Object) null, (Object) null);
    }

    public final int zzi() {
        return zzgs.zza().zzb(getClass()).zzb(this);
    }

    public final int zzj() {
        int i2;
        if (zzz()) {
            i2 = zzc((zzgv) null);
            if (i2 < 0) {
                throw new IllegalStateException(a.n(i2, "serialized size must be non-negative, was "));
            }
        } else {
            i2 = this.zzd & Api.BaseClientBuilder.API_PRIORITY_OTHER;
            if (i2 == Integer.MAX_VALUE) {
                i2 = zzc((zzgv) null);
                if (i2 >= 0) {
                    this.zzd = (this.zzd & Integer.MIN_VALUE) | i2;
                } else {
                    throw new IllegalStateException(a.n(i2, "serialized size must be non-negative, was "));
                }
            }
        }
        return i2;
    }

    public final boolean zzk() {
        return zzA(this, true);
    }

    public final zzfe zzl() {
        return (zzfe) zzb(5, (Object) null, (Object) null);
    }

    public final zzfe zzm() {
        zzfe zzfe = (zzfe) zzb(5, (Object) null, (Object) null);
        zzfe.zzd(this);
        return zzfe;
    }

    public final zzfi zzo() {
        return (zzfi) zzb(4, (Object) null, (Object) null);
    }

    public final void zzu() {
        zzgs.zza().zzb(getClass()).zzf(this);
        zzv();
    }

    public final void zzv() {
        this.zzd &= Api.BaseClientBuilder.API_PRIORITY_OTHER;
    }

    public final void zzx(int i2) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Api.BaseClientBuilder.API_PRIORITY_OTHER;
    }

    public final boolean zzz() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }
}
