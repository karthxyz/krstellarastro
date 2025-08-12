package com.android.billingclient.api;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.activity.ComponentActivity;
import androidx.activity.result.c;
import androidx.activity.result.i;
import androidx.fragment.app.T;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.internal.play_billing.zzc;
import f1.g;

@UsedByReflection("PlatformActivityProxy")
public class ProxyBillingActivityV2 extends ComponentActivity {

    /* renamed from: c  reason: collision with root package name */
    public c f4123c;

    /* renamed from: d  reason: collision with root package name */
    public c f4124d;

    /* renamed from: f  reason: collision with root package name */
    public c f4125f;
    public ResultReceiver g;

    /* renamed from: i  reason: collision with root package name */
    public ResultReceiver f4126i;

    /* renamed from: j  reason: collision with root package name */
    public ResultReceiver f4127j;

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f4123c = registerForActivityResult(new T(3), new zzct(this));
        this.f4124d = registerForActivityResult(new T(3), new zzcu(this));
        this.f4125f = registerForActivityResult(new T(3), new zzcv(this));
        if (bundle == null) {
            zzc.zzm("ProxyBillingActivityV2", "Launching Play Store billing dialog");
            if (getIntent().hasExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT")) {
                PendingIntent pendingIntent = (PendingIntent) getIntent().getParcelableExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
                this.g = (ResultReceiver) getIntent().getParcelableExtra("alternative_billing_only_dialog_result_receiver");
                c cVar = this.f4123c;
                g.e(pendingIntent, BaseGmsClient.KEY_PENDING_INTENT);
                IntentSender intentSender = pendingIntent.getIntentSender();
                g.d(intentSender, "pendingIntent.intentSender");
                cVar.a(new i(intentSender, (Intent) null, 0, 0));
            } else if (getIntent().hasExtra("external_payment_dialog_pending_intent")) {
                PendingIntent pendingIntent2 = (PendingIntent) getIntent().getParcelableExtra("external_payment_dialog_pending_intent");
                this.f4126i = (ResultReceiver) getIntent().getParcelableExtra("external_payment_dialog_result_receiver");
                c cVar2 = this.f4124d;
                g.e(pendingIntent2, BaseGmsClient.KEY_PENDING_INTENT);
                IntentSender intentSender2 = pendingIntent2.getIntentSender();
                g.d(intentSender2, "pendingIntent.intentSender");
                cVar2.a(new i(intentSender2, (Intent) null, 0, 0));
            } else if (getIntent().hasExtra("external_offer_flow_pending_intent")) {
                PendingIntent pendingIntent3 = (PendingIntent) getIntent().getParcelableExtra("external_offer_flow_pending_intent");
                this.f4127j = (ResultReceiver) getIntent().getParcelableExtra("external_offer_flow_result_receiver");
                c cVar3 = this.f4125f;
                g.e(pendingIntent3, BaseGmsClient.KEY_PENDING_INTENT);
                IntentSender intentSender3 = pendingIntent3.getIntentSender();
                g.d(intentSender3, "pendingIntent.intentSender");
                cVar3.a(new i(intentSender3, (Intent) null, 0, 0));
            }
        } else {
            if (bundle.containsKey("alternative_billing_only_dialog_result_receiver")) {
                this.g = (ResultReceiver) bundle.getParcelable("alternative_billing_only_dialog_result_receiver");
            }
            if (bundle.containsKey("external_payment_dialog_result_receiver")) {
                this.f4126i = (ResultReceiver) bundle.getParcelable("external_payment_dialog_result_receiver");
            }
            if (bundle.containsKey("external_offer_flow_result_receiver")) {
                this.f4127j = (ResultReceiver) bundle.getParcelable("external_offer_flow_result_receiver");
            }
        }
    }

    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.g;
        if (resultReceiver != null) {
            bundle.putParcelable("alternative_billing_only_dialog_result_receiver", resultReceiver);
        }
        ResultReceiver resultReceiver2 = this.f4126i;
        if (resultReceiver2 != null) {
            bundle.putParcelable("external_payment_dialog_result_receiver", resultReceiver2);
        }
        ResultReceiver resultReceiver3 = this.f4127j;
        if (resultReceiver3 != null) {
            bundle.putParcelable("external_offer_flow_result_receiver", resultReceiver3);
        }
    }
}
