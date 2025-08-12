package com.android.billingclient.api;

import android.content.BroadcastReceiver;

final class zzr extends BroadcastReceiver {
    /* JADX WARNING: Removed duplicated region for block: B:17:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x005b  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0119  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onReceive(android.content.Context r10, android.content.Intent r11) {
        /*
            r9 = this;
            java.lang.String r10 = r11.getAction()
            int r0 = r10.hashCode()
            r1 = -1484087650(0xffffffffa78a9e9e, float:-3.8474667E-15)
            r2 = 1
            r3 = 0
            r4 = 2
            if (r0 == r1) goto L_0x002f
            r1 = -337612916(0xffffffffebe06f8c, float:-5.426523E26)
            if (r0 == r1) goto L_0x0025
            r1 = 345207161(0x14937179, float:1.4887964E-26)
            if (r0 == r1) goto L_0x001b
            goto L_0x0039
        L_0x001b:
            java.lang.String r0 = "com.android.vending.billing.ALTERNATIVE_BILLING"
            boolean r10 = r10.equals(r0)
            if (r10 == 0) goto L_0x0039
            r10 = r4
            goto L_0x003a
        L_0x0025:
            java.lang.String r0 = "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED"
            boolean r10 = r10.equals(r0)
            if (r10 == 0) goto L_0x0039
            r10 = r2
            goto L_0x003a
        L_0x002f:
            java.lang.String r0 = "com.android.vending.billing.PURCHASES_UPDATED"
            boolean r10 = r10.equals(r0)
            if (r10 == 0) goto L_0x0039
            r10 = r3
            goto L_0x003a
        L_0x0039:
            r10 = -1
        L_0x003a:
            if (r10 == 0) goto L_0x0049
            if (r10 == r2) goto L_0x0046
            if (r10 == r4) goto L_0x0043
            com.google.android.gms.internal.play_billing.zzil r10 = com.google.android.gms.internal.play_billing.zzil.BROADCAST_ACTION_UNSPECIFIED
            goto L_0x004b
        L_0x0043:
            com.google.android.gms.internal.play_billing.zzil r10 = com.google.android.gms.internal.play_billing.zzil.ALTERNATIVE_BILLING_ACTION
            goto L_0x004b
        L_0x0046:
            com.google.android.gms.internal.play_billing.zzil r10 = com.google.android.gms.internal.play_billing.zzil.LOCAL_PURCHASES_UPDATED_ACTION
            goto L_0x004b
        L_0x0049:
            com.google.android.gms.internal.play_billing.zzil r10 = com.google.android.gms.internal.play_billing.zzil.PURCHASES_UPDATED_ACTION
        L_0x004b:
            com.google.android.gms.internal.play_billing.zzil r0 = com.google.android.gms.internal.play_billing.zzil.LOCAL_PURCHASES_UPDATED_ACTION
            boolean r1 = r10.equals(r0)
            if (r1 != 0) goto L_0x005b
            com.google.android.gms.internal.play_billing.zzil r1 = com.google.android.gms.internal.play_billing.zzil.ALTERNATIVE_BILLING_ACTION
            boolean r1 = r10.equals(r1)
            if (r1 == 0) goto L_0x005d
        L_0x005b:
            r2 = r4
            goto L_0x0067
        L_0x005d:
            com.google.android.gms.internal.play_billing.zzil r1 = com.google.android.gms.internal.play_billing.zzil.PURCHASES_UPDATED_ACTION
            boolean r1 = r10.equals(r1)
            if (r1 == 0) goto L_0x0067
            r2 = 32
        L_0x0067:
            android.os.Bundle r1 = r11.getExtras()
            r5 = 0
            java.lang.String r6 = "BillingBroadcastManager"
            if (r1 == 0) goto L_0x0119
            if (r2 != r4) goto L_0x00c8
            int r2 = com.google.android.gms.internal.play_billing.zzc.zza
            com.android.billingclient.api.BillingResult$Builder r2 = com.android.billingclient.api.BillingResult.a()
            android.os.Bundle r4 = r11.getExtras()
            int r4 = com.google.android.gms.internal.play_billing.zzc.zzb(r4, r6)
            r2.f4115a = r4
            android.os.Bundle r4 = r11.getExtras()
            if (r4 != 0) goto L_0x008f
            java.lang.String r4 = "Unexpected null bundle received!"
        L_0x008a:
            com.google.android.gms.internal.play_billing.zzc.zzn(r6, r4)
        L_0x008d:
            r4 = r3
            goto L_0x00b7
        L_0x008f:
            java.lang.String r7 = "SUB_RESPONSE_CODE"
            java.lang.Object r4 = r4.get(r7)
            if (r4 != 0) goto L_0x009d
            java.lang.String r4 = "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK"
            com.google.android.gms.internal.play_billing.zzc.zzm(r6, r4)
            goto L_0x008d
        L_0x009d:
            boolean r7 = r4 instanceof java.lang.Integer
            if (r7 == 0) goto L_0x00a8
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            goto L_0x00b7
        L_0x00a8:
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getName()
            java.lang.String r7 = "Unexpected type for bundle sub response code: "
            java.lang.String r4 = r7.concat(r4)
            goto L_0x008a
        L_0x00b7:
            r2.f4116b = r4
            android.os.Bundle r11 = r11.getExtras()
            java.lang.String r11 = com.google.android.gms.internal.play_billing.zzc.zzj(r11, r6)
            r2.f4117c = r11
            com.android.billingclient.api.BillingResult r11 = r2.a()
            goto L_0x00cc
        L_0x00c8:
            com.android.billingclient.api.BillingResult r11 = com.google.android.gms.internal.play_billing.zzc.zzh(r11, r6)
        L_0x00cc:
            java.lang.String r2 = "billingClientTransactionId"
            r7 = 0
            r1.getLong(r2, r7)
            java.lang.String r2 = "wasServiceAutoReconnected"
            r1.getBoolean(r2, r3)
            com.google.android.gms.internal.play_billing.zzil r2 = com.google.android.gms.internal.play_billing.zzil.PURCHASES_UPDATED_ACTION
            boolean r2 = r10.equals(r2)
            java.lang.String r3 = "Failed parsing Api failure."
            java.lang.String r4 = "FAILURE_LOGGING_PAYLOAD"
            if (r2 != 0) goto L_0x0105
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto L_0x00eb
            goto L_0x0105
        L_0x00eb:
            com.google.android.gms.internal.play_billing.zzil r0 = com.google.android.gms.internal.play_billing.zzil.ALTERNATIVE_BILLING_ACTION
            boolean r10 = r10.equals(r0)
            if (r10 == 0) goto L_0x0104
            int r10 = r11.f4112a
            if (r10 == 0) goto L_0x0103
            byte[] r10 = r1.getByteArray(r4)     // Catch:{ all -> 0x00ff }
            r10.getClass()
            throw r5     // Catch:{ all -> 0x00ff }
        L_0x00ff:
            com.google.android.gms.internal.play_billing.zzc.zzn(r6, r3)
            throw r5
        L_0x0103:
            throw r5
        L_0x0104:
            return
        L_0x0105:
            com.google.android.gms.internal.play_billing.zzc.zzl(r1)
            int r10 = r11.f4112a
            if (r10 != 0) goto L_0x010d
            throw r5
        L_0x010d:
            byte[] r10 = r1.getByteArray(r4)     // Catch:{ all -> 0x0115 }
            r10.getClass()
            throw r5     // Catch:{ all -> 0x0115 }
        L_0x0115:
            com.google.android.gms.internal.play_billing.zzc.zzn(r6, r3)
            throw r5
        L_0x0119:
            java.lang.String r10 = "Bundle is null."
            com.google.android.gms.internal.play_billing.zzc.zzn(r6, r10)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.billingclient.api.zzr.onReceive(android.content.Context, android.content.Intent):void");
    }
}
