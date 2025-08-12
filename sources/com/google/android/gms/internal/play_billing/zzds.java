package com.google.android.gms.internal.play_billing;

import A.a;
import com.google.android.gms.internal.play_billing.zzdr;
import com.google.android.gms.internal.play_billing.zzds;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public abstract class zzds<MessageType extends zzds<MessageType, BuilderType>, BuilderType extends zzdr<MessageType, BuilderType>> implements zzgl {
    protected int zza = 0;

    public static void zzg(Iterable iterable, List list) {
        byte[] bArr = zzfo.zzb;
        int size = ((Collection) iterable).size();
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(list.size() + size);
        } else if (list instanceof zzgt) {
            ((zzgt) list).zzf(list.size() + size);
        }
        int size2 = list.size();
        List list2 = (List) iterable;
        int size3 = list2.size();
        int i2 = 0;
        while (i2 < size3) {
            Object obj = list2.get(i2);
            if (obj == null) {
                String p2 = a.p("Element at index ", list.size() - size2, " is null.");
                int size4 = list.size();
                while (true) {
                    size4--;
                    if (size4 >= size2) {
                        list.remove(size4);
                    } else {
                        throw new NullPointerException(p2);
                    }
                }
            } else {
                list.add(obj);
                i2++;
            }
        }
    }

    public final byte[] zzM() {
        try {
            int zzj = zzj();
            byte[] bArr = new byte[zzj];
            int i2 = zzep.zzb;
            zzem zzem = new zzem(bArr, 0, zzj);
            zzL(zzem);
            zzem.zzE();
            return bArr;
        } catch (IOException e2) {
            throw new RuntimeException(a.s("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
        }
    }

    public int zze(zzgv zzgv) {
        throw null;
    }

    public final zzei zzf() {
        try {
            int zzj = zzj();
            zzei zzei = zzei.zzb;
            byte[] bArr = new byte[zzj];
            int i2 = zzep.zzb;
            zzem zzem = new zzem(bArr, 0, zzj);
            zzL(zzem);
            return zzee.zza(zzem, bArr);
        } catch (IOException e2) {
            throw new RuntimeException(a.s("Serializing ", getClass().getName(), " to a ByteString threw an IOException (should never happen)."), e2);
        }
    }
}
