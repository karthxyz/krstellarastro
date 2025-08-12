package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import b0.C0289a;
import c0.C0301e;
import com.google.android.gms.common.api.GoogleApiClient;

final class zbv implements C0289a {
    final /* synthetic */ SignInHubActivity zba;

    public /* synthetic */ zbv(SignInHubActivity signInHubActivity, zbw zbw) {
        this.zba = signInHubActivity;
    }

    public final C0301e onCreateLoader(int i2, Bundle bundle) {
        return new zbc(this.zba, GoogleApiClient.getAllClients());
    }

    public final /* bridge */ /* synthetic */ void onLoadFinished(C0301e eVar, Object obj) {
        Void voidR = (Void) obj;
        SignInHubActivity signInHubActivity = this.zba;
        signInHubActivity.setResult(signInHubActivity.zbe, signInHubActivity.zbf);
        this.zba.finish();
    }

    public final void onLoaderReset(C0301e eVar) {
    }
}
