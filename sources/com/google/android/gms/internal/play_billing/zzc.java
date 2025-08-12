package com.google.android.gms.internal.play_billing;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.InAppMessageResult;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.QueryProductDetailsParams;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;

public final class zzc {
    public static final int zza = Runtime.getRuntime().availableProcessors();

    public static int zza(Intent intent, String str) {
        if (intent != null) {
            return zzp(intent.getExtras(), "ProxyBillingActivity");
        }
        zzn("ProxyBillingActivity", "Got null intent!");
        return 0;
    }

    public static int zzb(Bundle bundle, String str) {
        String concat;
        if (bundle == null) {
            concat = "Unexpected null bundle received!";
        } else {
            Object obj = bundle.get("RESPONSE_CODE");
            if (obj == null) {
                zzm(str, "getResponseCodeFromBundle() got null response code, assuming OK");
                return 0;
            } else if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            } else {
                concat = "Unexpected type for bundle response code: ".concat(obj.getClass().getName());
            }
        }
        zzn(str, concat);
        return 6;
    }

    public static Bundle zzc(Bundle bundle, String str, String str2, long j2) {
        bundle.putString("playBillingLibraryVersion", str);
        if (str2 != null) {
            bundle.putString("playBillingLibraryWrapperVersion", str2);
        }
        bundle.putLong("billingClientSessionId", j2);
        return bundle;
    }

    public static Bundle zzd(BillingResult billingResult, zzie zzie) {
        Bundle bundle = new Bundle();
        bundle.putInt("RESPONSE_CODE", billingResult.f4112a);
        bundle.putString("DEBUG_MESSAGE", billingResult.f4114c);
        bundle.putInt("LOG_REASON", zzie.zza());
        return bundle;
    }

    public static Bundle zze(BillingResult billingResult, zzie zzie, String str) {
        Bundle zzd = zzd(billingResult, zzie);
        if (str != null) {
            zzd.putString("ADDITIONAL_LOG_DETAILS", str);
        }
        return zzd;
    }

    public static Bundle zzf(String str, String str2, ArrayList arrayList, String str3, String str4, zza zza2, long j2) {
        Bundle bundle = new Bundle();
        zzc(bundle, str, str2, j2);
        bundle.putBoolean("enablePendingPurchases", true);
        bundle.putString("SKU_DETAILS_RESPONSE_FORMAT", "PRODUCT_DETAILS");
        bundle.putStringArrayList("PRODUCT_TYPES_TO_RETURN_MULTIPLE_OFFERS", new ArrayList(zzbt.zzm("subs", "inapp")));
        bundle.putStringArrayList("PRODUCT_TYPES_TO_RETURN_RENT_OFFERS", new ArrayList(zzbt.zzl("inapp")));
        bundle.putBoolean("SHOULD_RETURN_UNFETCHED_PRODUCTS", true);
        if (zza2.zza) {
            bundle.putBoolean("enablePendingPurchaseForSubscriptions", true);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        if (arrayList.size() <= 0) {
            if (!arrayList3.isEmpty()) {
                bundle.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList3);
            }
            if (!TextUtils.isEmpty((CharSequence) null)) {
                bundle.putString("accountName", (String) null);
            }
            return bundle;
        }
        arrayList2.add((Object) null);
        TextUtils.isEmpty((CharSequence) null);
        arrayList4.add((Object) null);
        TextUtils.isEmpty((CharSequence) null);
        ((QueryProductDetailsParams.Product) arrayList.get(0)).getClass();
        throw null;
    }

    public static Bundle zzg(String str, String str2, long j2) {
        Bundle bundle = new Bundle();
        zzc(bundle, str, str2, j2);
        return bundle;
    }

    public static BillingResult zzh(Intent intent, String str) {
        if (intent == null) {
            zzn("BillingHelper", "Got null intent!");
            BillingResult.Builder a3 = BillingResult.a();
            a3.f4115a = 6;
            a3.f4117c = "An internal error occurred.";
            return a3.a();
        }
        BillingResult.Builder a4 = BillingResult.a();
        a4.f4115a = zzb(intent.getExtras(), str);
        a4.f4117c = zzj(intent.getExtras(), str);
        return a4.a();
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [java.lang.Object, com.android.billingclient.api.InAppMessageResult] */
    /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, com.android.billingclient.api.InAppMessageResult] */
    public static InAppMessageResult zzi(Bundle bundle, String str) {
        if (bundle == null) {
            return new Object();
        }
        zzp(bundle, "BillingClient");
        bundle.getString("IN_APP_MESSAGE_PURCHASE_TOKEN");
        return new Object();
    }

    public static String zzj(Bundle bundle, String str) {
        if (bundle == null) {
            zzn(str, "Unexpected null bundle received!");
            return "";
        }
        Object obj = bundle.get("DEBUG_MESSAGE");
        if (obj == null) {
            zzm(str, "getDebugMessageFromBundle() got null response code, assuming OK");
            return "";
        } else if (obj instanceof String) {
            return (String) obj;
        } else {
            zzn(str, "Unexpected type for debug message: ".concat(obj.getClass().getName()));
            return "";
        }
    }

    public static String zzk(int i2) {
        return zzb.zza(i2).toString();
    }

    public static List zzl(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            Purchase zzq = zzq(bundle.getString("INAPP_PURCHASE_DATA"), bundle.getString("INAPP_DATA_SIGNATURE"));
            if (zzq == null) {
                zzm("BillingHelper", "Couldn't find single purchase data as well.");
                return null;
            }
            arrayList.add(zzq);
        } else {
            int size = stringArrayList.size();
            zzm("BillingHelper", "Found purchase list of " + size + " items");
            int i2 = 0;
            while (i2 < stringArrayList.size() && i2 < stringArrayList2.size()) {
                Purchase zzq2 = zzq(stringArrayList.get(i2), stringArrayList2.get(i2));
                if (zzq2 != null) {
                    arrayList.add(zzq2);
                }
                i2++;
            }
        }
        return arrayList;
    }

    public static void zzm(String str, String str2) {
        if (!Log.isLoggable(str, 2)) {
            return;
        }
        if (!str2.isEmpty()) {
            int i2 = 40000;
            while (!str2.isEmpty() && i2 > 0) {
                int min = Math.min(str2.length(), Math.min(4000, i2));
                Log.v(str, str2.substring(0, min));
                str2 = str2.substring(min);
                i2 -= min;
            }
            return;
        }
        Log.v(str, str2);
    }

    public static void zzn(String str, String str2) {
        if (Log.isLoggable(str, 5)) {
            Log.w(str, str2);
        }
    }

    public static void zzo(String str, String str2, Throwable th) {
        try {
            if (Log.isLoggable(str, 5)) {
                if (th == null) {
                    Log.w(str, str2);
                } else {
                    Log.w(str, str2, th);
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static int zzp(Bundle bundle, String str) {
        if (bundle != null) {
            return bundle.getInt("IN_APP_MESSAGE_RESPONSE_CODE", 0);
        }
        zzn(str, "Unexpected null bundle received!");
        return 0;
    }

    private static Purchase zzq(String str, String str2) {
        if (str == null || str2 == null) {
            zzm("BillingHelper", "Received a null purchase data.");
            return null;
        }
        try {
            return new Purchase(str, str2);
        } catch (JSONException e2) {
            zzn("BillingHelper", "Got JSONException while parsing purchase data: ".concat(e2.toString()));
            return null;
        }
    }
}
