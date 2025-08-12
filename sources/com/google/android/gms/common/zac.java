package com.google.android.gms.common;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import androidx.activity.result.c;
import androidx.activity.result.i;
import f1.g;

final class zac implements DialogInterface.OnClickListener {
    final /* synthetic */ Activity zaa;
    final /* synthetic */ int zab;
    final /* synthetic */ c zac;
    final /* synthetic */ GoogleApiAvailability zad;

    public zac(GoogleApiAvailability googleApiAvailability, Activity activity, int i2, c cVar) {
        this.zad = googleApiAvailability;
        this.zaa = activity;
        this.zab = i2;
        this.zac = cVar;
    }

    public final void onClick(DialogInterface dialogInterface, int i2) {
        dialogInterface.dismiss();
        PendingIntent errorResolutionPendingIntent = this.zad.getErrorResolutionPendingIntent(this.zaa, this.zab, 0);
        if (errorResolutionPendingIntent != null) {
            IntentSender intentSender = errorResolutionPendingIntent.getIntentSender();
            g.e(intentSender, "intentSender");
            this.zac.a(new i(intentSender, (Intent) null, 0, 0));
        }
    }
}
