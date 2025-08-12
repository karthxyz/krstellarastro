package com.android.billingclient.api;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.android.billingclient.api.BillingResult;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.internal.play_billing.zzie;
import com.google.android.gms.internal.play_billing.zzil;

@UsedByReflection("PlatformActivityProxy")
@zzq
public class ProxyBillingActivity extends Activity {

    /* renamed from: c  reason: collision with root package name */
    public ResultReceiver f4118c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f4119d;

    /* renamed from: f  reason: collision with root package name */
    public boolean f4120f;
    public int g;

    /* renamed from: i  reason: collision with root package name */
    public long f4121i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f4122j;

    public final Intent a(zzie zzie, long j2) {
        Intent b3 = b();
        b3.putExtra("RESPONSE_CODE", 6);
        b3.putExtra("DEBUG_MESSAGE", "An internal error occurred.");
        BillingResult.Builder a3 = BillingResult.a();
        a3.f4115a = 6;
        a3.f4117c = "An internal error occurred.";
        BillingResult a4 = a3.a();
        int i2 = zzcg.f4132a;
        b3.putExtra("FAILURE_LOGGING_PAYLOAD", zzcg.a(zzie, 2, a4, (String) null, zzil.BROADCAST_ACTION_UNSPECIFIED).zzM());
        b3.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
        b3.putExtra("billingClientTransactionId", j2);
        b3.putExtra("wasServiceAutoReconnected", this.f4122j);
        return b3;
    }

    public final Intent b() {
        Intent intent = new Intent("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intent.setPackage(getApplicationContext().getPackageName());
        return intent;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0049, code lost:
        if (r0 != 0) goto L_0x004b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00f8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onActivityResult(int r7, int r8, android.content.Intent r9) {
        /*
            r6 = this;
            super.onActivityResult(r7, r8, r9)
            r0 = 100
            r1 = 110(0x6e, float:1.54E-43)
            java.lang.String r2 = "ProxyBillingActivity"
            if (r7 == r0) goto L_0x003f
            if (r7 != r1) goto L_0x000e
            goto L_0x003f
        L_0x000e:
            r8 = 101(0x65, float:1.42E-43)
            if (r7 != r8) goto L_0x0027
            int r7 = com.google.android.gms.internal.play_billing.zzc.zza(r9, r2)
            android.os.ResultReceiver r8 = r6.f4118c
            if (r8 == 0) goto L_0x0101
            if (r9 != 0) goto L_0x001e
            r9 = 0
            goto L_0x0022
        L_0x001e:
            android.os.Bundle r9 = r9.getExtras()
        L_0x0022:
            r8.send(r7, r9)
            goto L_0x0101
        L_0x0027:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Got onActivityResult with wrong requestCode: "
            r8.<init>(r9)
            r8.append(r7)
            java.lang.String r7 = "; skipping..."
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            com.google.android.gms.internal.play_billing.zzc.zzn(r2, r7)
            goto L_0x0101
        L_0x003f:
            com.android.billingclient.api.BillingResult r0 = com.google.android.gms.internal.play_billing.zzc.zzh(r9, r2)
            int r0 = r0.f4112a
            r3 = -1
            if (r8 != r3) goto L_0x004b
            r8 = r3
            if (r0 == 0) goto L_0x0064
        L_0x004b:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Activity finished with resultCode "
            r4.<init>(r5)
            r4.append(r8)
            java.lang.String r5 = " and billing's responseCode: "
            r4.append(r5)
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            com.google.android.gms.internal.play_billing.zzc.zzn(r2, r0)
        L_0x0064:
            if (r9 == 0) goto L_0x00c1
            android.os.Bundle r8 = r9.getExtras()
            if (r8 == 0) goto L_0x00b3
            android.os.Bundle r8 = r9.getExtras()
            java.lang.String r0 = "ALTERNATIVE_BILLING_USER_CHOICE_DATA"
            java.lang.String r8 = r8.getString(r0)
            java.lang.String r2 = "LAUNCH_BILLING_FLOW"
            java.lang.String r3 = "INTENT_SOURCE"
            if (r8 == 0) goto L_0x0095
            android.content.Intent r9 = new android.content.Intent
            java.lang.String r4 = "com.android.vending.billing.ALTERNATIVE_BILLING"
            r9.<init>(r4)
            android.content.Context r4 = r6.getApplicationContext()
            java.lang.String r4 = r4.getPackageName()
            r9.setPackage(r4)
            r9.putExtra(r0, r8)
            r9.putExtra(r3, r2)
            goto L_0x00a4
        L_0x0095:
            android.content.Intent r8 = r6.b()
            android.os.Bundle r9 = r9.getExtras()
            r8.putExtras(r9)
            r8.putExtra(r3, r2)
            r9 = r8
        L_0x00a4:
            long r2 = r6.f4121i
            java.lang.String r8 = "billingClientTransactionId"
            r9.putExtra(r8, r2)
            boolean r8 = r6.f4122j
            java.lang.String r0 = "wasServiceAutoReconnected"
            r9.putExtra(r0, r8)
            goto L_0x00f6
        L_0x00b3:
            java.lang.String r8 = "Got null bundle!"
            com.google.android.gms.internal.play_billing.zzc.zzn(r2, r8)
            com.google.android.gms.internal.play_billing.zzie r8 = com.google.android.gms.internal.play_billing.zzie.NULL_BUNDLE_IN_ACTIVITY_RESULT
        L_0x00ba:
            long r2 = r6.f4121i
            android.content.Intent r9 = r6.a(r8, r2)
            goto L_0x00f6
        L_0x00c1:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "Got null data with resultCode "
            r9.<init>(r0)
            r9.append(r8)
            java.lang.String r0 = "!"
            r9.append(r0)
            java.lang.String r9 = r9.toString()
            com.google.android.gms.internal.play_billing.zzc.zzn(r2, r9)
            if (r8 == r3) goto L_0x00f3
            if (r8 == 0) goto L_0x00f0
            r9 = 3
            if (r8 == r9) goto L_0x00ed
            r9 = 4
            if (r8 == r9) goto L_0x00ea
            r9 = 5
            if (r8 == r9) goto L_0x00e7
            com.google.android.gms.internal.play_billing.zzie r8 = com.google.android.gms.internal.play_billing.zzie.NULL_DATA_WITH_OTHER_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT
            goto L_0x00ba
        L_0x00e7:
            com.google.android.gms.internal.play_billing.zzie r8 = com.google.android.gms.internal.play_billing.zzie.NULL_DATA_WITH_ON_CREATE_RUNTIME_EXCEPTION_RESULT_CODE
            goto L_0x00ba
        L_0x00ea:
            com.google.android.gms.internal.play_billing.zzie r8 = com.google.android.gms.internal.play_billing.zzie.NULL_DATA_WITH_PLAY_CANCELED_WITHOUT_COMPLETE_ACTION_RESULT_CODE
            goto L_0x00ba
        L_0x00ed:
            com.google.android.gms.internal.play_billing.zzie r8 = com.google.android.gms.internal.play_billing.zzie.NULL_DATA_WITH_PLAY_CANCELED_RESULT_CODE
            goto L_0x00ba
        L_0x00f0:
            com.google.android.gms.internal.play_billing.zzie r8 = com.google.android.gms.internal.play_billing.zzie.NULL_DATA_WITH_CANCELLED_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT
            goto L_0x00ba
        L_0x00f3:
            com.google.android.gms.internal.play_billing.zzie r8 = com.google.android.gms.internal.play_billing.zzie.NULL_DATA_WITH_OK_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT
            goto L_0x00ba
        L_0x00f6:
            if (r7 != r1) goto L_0x00fe
            java.lang.String r7 = "IS_FIRST_PARTY_PURCHASE"
            r8 = 1
            r9.putExtra(r7, r8)
        L_0x00fe:
            r6.sendBroadcast(r9)
        L_0x0101:
            r7 = 0
            r6.f4119d = r7
            r6.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.billingclient.api.ProxyBillingActivity.onActivityResult(int, int, android.content.Intent):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x007c  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0092  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onCreate(android.os.Bundle r13) {
        /*
            r12 = this;
            super.onCreate(r13)
            r1 = 100
            java.lang.String r2 = "in_app_message_result_receiver"
            java.lang.String r3 = "IS_FLOW_FROM_FIRST_PARTY_CLIENT"
            java.lang.String r8 = "ProxyBillingActivity"
            java.lang.String r4 = "wasServiceAutoReconnected"
            java.lang.String r5 = "billingClientTransactionId"
            r9 = 0
            if (r13 != 0) goto L_0x00d9
            java.lang.String r0 = "Launching Play Store billing flow"
            com.google.android.gms.internal.play_billing.zzc.zzm(r8, r0)
            r12.g = r1
            android.content.Intent r0 = r12.getIntent()
            java.lang.String r1 = "BUY_INTENT"
            boolean r0 = r0.hasExtra(r1)
            r10 = 0
            r11 = 1
            if (r0 == 0) goto L_0x004a
            android.content.Intent r0 = r12.getIntent()
            android.os.Parcelable r0 = r0.getParcelableExtra(r1)
            android.app.PendingIntent r0 = (android.app.PendingIntent) r0
            android.content.Intent r1 = r12.getIntent()
            boolean r1 = r1.hasExtra(r3)
            if (r1 == 0) goto L_0x0072
            android.content.Intent r1 = r12.getIntent()
            boolean r1 = r1.getBooleanExtra(r3, r9)
            if (r1 == 0) goto L_0x0072
            r12.f4120f = r11
            r1 = 110(0x6e, float:1.54E-43)
            goto L_0x006e
        L_0x004a:
            android.content.Intent r0 = r12.getIntent()
            java.lang.String r1 = "IN_APP_MESSAGE_INTENT"
            boolean r0 = r0.hasExtra(r1)
            if (r0 == 0) goto L_0x0071
            android.content.Intent r0 = r12.getIntent()
            android.os.Parcelable r0 = r0.getParcelableExtra(r1)
            android.app.PendingIntent r0 = (android.app.PendingIntent) r0
            android.content.Intent r1 = r12.getIntent()
            android.os.Parcelable r1 = r1.getParcelableExtra(r2)
            android.os.ResultReceiver r1 = (android.os.ResultReceiver) r1
            r12.f4118c = r1
            r1 = 101(0x65, float:1.42E-43)
        L_0x006e:
            r12.g = r1
            goto L_0x0072
        L_0x0071:
            r0 = r10
        L_0x0072:
            android.content.Intent r1 = r12.getIntent()
            boolean r1 = r1.hasExtra(r5)
            if (r1 == 0) goto L_0x0088
            android.content.Intent r1 = r12.getIntent()
            r2 = 0
            long r1 = r1.getLongExtra(r5, r2)
            r12.f4121i = r1
        L_0x0088:
            android.content.Intent r1 = r12.getIntent()
            boolean r1 = r1.hasExtra(r4)
            if (r1 == 0) goto L_0x009c
            android.content.Intent r1 = r12.getIntent()
            boolean r1 = r1.getBooleanExtra(r4, r9)
            r12.f4122j = r1
        L_0x009c:
            r12.f4119d = r11     // Catch:{ SendIntentException -> 0x00b1 }
            android.content.IntentSender r2 = r0.getIntentSender()     // Catch:{ SendIntentException -> 0x00b1 }
            int r3 = r12.g     // Catch:{ SendIntentException -> 0x00b1 }
            android.content.Intent r4 = new android.content.Intent     // Catch:{ SendIntentException -> 0x00b1 }
            r4.<init>()     // Catch:{ SendIntentException -> 0x00b1 }
            r6 = 0
            r7 = 0
            r5 = 0
            r1 = r12
            r1.startIntentSenderForResult(r2, r3, r4, r5, r6, r7)     // Catch:{ SendIntentException -> 0x00b1 }
            return
        L_0x00b1:
            r0 = move-exception
            java.lang.String r1 = "Got exception while trying to start a purchase flow."
            com.google.android.gms.internal.play_billing.zzc.zzo(r8, r1, r0)
            android.os.ResultReceiver r0 = r12.f4118c
            if (r0 == 0) goto L_0x00bf
            r0.send(r9, r10)
            goto L_0x00d3
        L_0x00bf:
            com.google.android.gms.internal.play_billing.zzie r0 = com.google.android.gms.internal.play_billing.zzie.INTENT_SENDER_EXCEPTION
            long r1 = r12.f4121i
            android.content.Intent r0 = r12.a(r0, r1)
            boolean r1 = r12.f4120f
            if (r1 == 0) goto L_0x00d0
            java.lang.String r1 = "IS_FIRST_PARTY_PURCHASE"
            r0.putExtra(r1, r11)
        L_0x00d0:
            r12.sendBroadcast(r0)
        L_0x00d3:
            r12.f4119d = r9
            r12.finish()
            return
        L_0x00d9:
            java.lang.String r6 = "Launching Play Store billing flow from savedInstanceState"
            com.google.android.gms.internal.play_billing.zzc.zzm(r8, r6)
            java.lang.String r6 = "send_cancelled_broadcast_if_finished"
            boolean r6 = r13.getBoolean(r6, r9)
            r12.f4119d = r6
            boolean r6 = r13.containsKey(r2)
            if (r6 == 0) goto L_0x00f4
            android.os.Parcelable r2 = r13.getParcelable(r2)
            android.os.ResultReceiver r2 = (android.os.ResultReceiver) r2
            r12.f4118c = r2
        L_0x00f4:
            boolean r2 = r13.getBoolean(r3, r9)
            r12.f4120f = r2
            java.lang.String r2 = "activity_code"
            int r1 = r13.getInt(r2, r1)
            r12.g = r1
            boolean r1 = r13.containsKey(r5)
            if (r1 == 0) goto L_0x010e
            long r1 = r13.getLong(r5)
            r12.f4121i = r1
        L_0x010e:
            boolean r1 = r13.containsKey(r4)
            if (r1 == 0) goto L_0x011a
            boolean r0 = r13.getBoolean(r4)
            r12.f4122j = r0
        L_0x011a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.billingclient.api.ProxyBillingActivity.onCreate(android.os.Bundle):void");
    }

    public final void onDestroy() {
        super.onDestroy();
        if (isFinishing() && this.f4119d) {
            Intent b3 = b();
            b3.putExtra("RESPONSE_CODE", 1);
            b3.putExtra("DEBUG_MESSAGE", "Billing dialog closed.");
            if (this.f4120f) {
                b3.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            int i2 = this.g;
            if (i2 == 110 || i2 == 100) {
                b3.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                b3.putExtra("billingClientTransactionId", this.f4121i);
            }
            sendBroadcast(b3);
        }
    }

    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.f4118c;
        if (resultReceiver != null) {
            bundle.putParcelable("in_app_message_result_receiver", resultReceiver);
        }
        bundle.putBoolean("send_cancelled_broadcast_if_finished", this.f4119d);
        bundle.putBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", this.f4120f);
        bundle.putInt("activity_code", this.g);
        bundle.putLong("billingClientTransactionId", this.f4121i);
        bundle.putBoolean("wasServiceAutoReconnected", this.f4122j);
    }
}
