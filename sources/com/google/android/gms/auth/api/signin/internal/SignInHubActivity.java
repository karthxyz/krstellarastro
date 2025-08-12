package com.google.android.gms.auth.api.signin.internal;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import androidx.fragment.app.E;
import androidx.lifecycle.C0225t;
import b0.C0290b;
import b0.C0291c;
import b0.C0292d;
import b0.C0293e;
import b0.C0294f;
import c0.C0301e;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInApi;
import com.google.android.gms.auth.api.signin.GoogleSignInStatusCodes;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import java.lang.reflect.Modifier;
import p.C0385l;

@KeepName
public class SignInHubActivity extends E {
    private static boolean zba = false;
    private boolean zbb = false;
    private SignInConfiguration zbc;
    private boolean zbd;
    /* access modifiers changed from: private */
    public int zbe;
    /* access modifiers changed from: private */
    public Intent zbf;

    private final void zbc() {
        C0290b supportLoaderManager = getSupportLoaderManager();
        zbv zbv = new zbv(this, (zbw) null);
        C0294f fVar = (C0294f) supportLoaderManager;
        C0293e eVar = fVar.f4100b;
        if (eVar.f4098e) {
            throw new IllegalStateException("Called while creating a loader");
        } else if (Looper.getMainLooper() == Looper.myLooper()) {
            C0385l lVar = eVar.f4097d;
            C0291c cVar = (C0291c) lVar.r(0);
            C0225t tVar = fVar.f4099a;
            if (cVar == null) {
                try {
                    eVar.f4098e = true;
                    C0301e onCreateLoader = zbv.onCreateLoader(0, (Bundle) null);
                    if (onCreateLoader != null) {
                        if (onCreateLoader.getClass().isMemberClass()) {
                            if (!Modifier.isStatic(onCreateLoader.getClass().getModifiers())) {
                                throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + onCreateLoader);
                            }
                        }
                        C0291c cVar2 = new C0291c(onCreateLoader);
                        lVar.s(0, cVar2);
                        eVar.f4098e = false;
                        C0292d dVar = new C0292d(cVar2.n, zbv);
                        cVar2.d(tVar, dVar);
                        C0292d dVar2 = cVar2.f4091p;
                        if (dVar2 != null) {
                            cVar2.h(dVar2);
                        }
                        cVar2.f4090o = tVar;
                        cVar2.f4091p = dVar;
                    } else {
                        throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
                    }
                } catch (Throwable th) {
                    eVar.f4098e = false;
                    throw th;
                }
            } else {
                C0292d dVar3 = new C0292d(cVar.n, zbv);
                cVar.d(tVar, dVar3);
                C0292d dVar4 = cVar.f4091p;
                if (dVar4 != null) {
                    cVar.h(dVar4);
                }
                cVar.f4090o = tVar;
                cVar.f4091p = dVar3;
            }
            zba = false;
        } else {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
    }

    private final void zbd(int i2) {
        Status status = new Status(i2);
        Intent intent = new Intent();
        intent.putExtra("googleSignInStatus", status);
        setResult(0, intent);
        finish();
        zba = false;
    }

    private final void zbe(String str) {
        Intent intent = new Intent(str);
        intent.setPackage(str.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") ? "com.google.android.gms" : getPackageName());
        intent.putExtra("config", this.zbc);
        try {
            startActivityForResult(intent, 40962);
        } catch (ActivityNotFoundException unused) {
            this.zbb = true;
            Log.w("AuthSignInClient", "Could not launch sign in Intent. Google Play Service is probably being updated...");
            zbd(17);
        }
    }

    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return true;
    }

    public final void onActivityResult(int i2, int i3, Intent intent) {
        if (!this.zbb) {
            setResult(0);
            if (i2 == 40962) {
                if (intent != null) {
                    SignInAccount signInAccount = (SignInAccount) intent.getParcelableExtra(GoogleSignInApi.EXTRA_SIGN_IN_ACCOUNT);
                    if (signInAccount != null && signInAccount.zba() != null) {
                        GoogleSignInAccount zba2 = signInAccount.zba();
                        if (zba2 == null) {
                            Log.e("AuthSignInClient", "Google account is null");
                            zbd(GoogleSignInStatusCodes.SIGN_IN_FAILED);
                            return;
                        }
                        zbn.zbc(this).zbe(this.zbc.zba(), zba2);
                        intent.removeExtra(GoogleSignInApi.EXTRA_SIGN_IN_ACCOUNT);
                        intent.putExtra("googleSignInAccount", zba2);
                        this.zbd = true;
                        this.zbe = i3;
                        this.zbf = intent;
                        zbc();
                        return;
                    } else if (intent.hasExtra("errorCode")) {
                        int intExtra = intent.getIntExtra("errorCode", 8);
                        if (intExtra == 13) {
                            intExtra = GoogleSignInStatusCodes.SIGN_IN_CANCELLED;
                        }
                        zbd(intExtra);
                        return;
                    }
                }
                zbd(8);
            }
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        String action = intent.getAction();
        if (action == null) {
            Log.e("AuthSignInClient", "Null action");
            zbd(GoogleSignInStatusCodes.SIGN_IN_FAILED);
        } else if (action.equals("com.google.android.gms.auth.NO_IMPL")) {
            Log.e("AuthSignInClient", "Action not implemented");
            zbd(GoogleSignInStatusCodes.SIGN_IN_FAILED);
        } else if (action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") || action.equals("com.google.android.gms.auth.APPAUTH_SIGN_IN")) {
            Bundle bundleExtra = intent.getBundleExtra("config");
            if (bundleExtra == null) {
                Log.e("AuthSignInClient", "Activity started with no configuration.");
                setResult(0);
                finish();
                return;
            }
            SignInConfiguration signInConfiguration = (SignInConfiguration) bundleExtra.getParcelable("config");
            if (signInConfiguration == null) {
                Log.e("AuthSignInClient", "Activity started with invalid configuration.");
                setResult(0);
                finish();
                return;
            }
            this.zbc = signInConfiguration;
            if (bundle != null) {
                boolean z2 = bundle.getBoolean("signingInGoogleApiClients");
                this.zbd = z2;
                if (z2) {
                    this.zbe = bundle.getInt("signInResultCode");
                    Intent intent2 = (Intent) bundle.getParcelable("signInResultData");
                    if (intent2 == null) {
                        Log.e("AuthSignInClient", "Sign in result data cannot be null");
                        setResult(0);
                        finish();
                        return;
                    }
                    this.zbf = intent2;
                    zbc();
                }
            } else if (zba) {
                setResult(0);
                zbd(GoogleSignInStatusCodes.SIGN_IN_CURRENTLY_IN_PROGRESS);
            } else {
                zba = true;
                zbe(action);
            }
        } else {
            Log.e("AuthSignInClient", "Unknown action: ".concat(String.valueOf(intent.getAction())));
            finish();
        }
    }

    public final void onDestroy() {
        super.onDestroy();
        zba = false;
    }

    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("signingInGoogleApiClients", this.zbd);
        if (this.zbd) {
            bundle.putInt("signInResultCode", this.zbe);
            bundle.putParcelable("signInResultData", this.zbf);
        }
    }
}
