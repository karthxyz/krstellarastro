package com.guruvashishta.brahmaved;

import C0.m;
import H0.C0015f;
import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import d0.C0305a;
import java.io.File;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import java.util.HashSet;

public class StaticDeclaration extends Application {

    /* renamed from: c  reason: collision with root package name */
    public static boolean f4496c = false;

    /* renamed from: d  reason: collision with root package name */
    public static int[] f4497d = {-1, -1, -1, -1};

    public final void attachBaseContext(Context context) {
        ApplicationInfo applicationInfo;
        super.attachBaseContext(context);
        HashSet hashSet = C0305a.f4595a;
        Log.i("MultiDex", "Installing application");
        if (C0305a.f4596b) {
            Log.i("MultiDex", "VM has multidex support, MultiDex support library is disabled.");
            return;
        }
        try {
            applicationInfo = getApplicationInfo();
        } catch (RuntimeException e2) {
            try {
                Log.w("MultiDex", "Failure while trying to obtain ApplicationInfo from Context. Must be running in test mode. Skip patching.", e2);
                applicationInfo = null;
            } catch (Exception e3) {
                Log.e("MultiDex", "MultiDex installation failure", e3);
                throw new RuntimeException("MultiDex installation failed (" + e3.getMessage() + ").");
            }
        }
        if (applicationInfo == null) {
            Log.i("MultiDex", "No ApplicationInfo available, i.e. running on a test Context: MultiDex support library is disabled.");
            return;
        }
        C0305a.b(this, new File(applicationInfo.sourceDir), new File(applicationInfo.dataDir));
        Log.i("MultiDex", "install done");
    }

    public final void onCreate() {
        super.onCreate();
        m mVar = new m(getApplicationContext());
        try {
            KeyStore instance = KeyStore.getInstance("AndroidKeyStore");
            instance.load((KeyStore.LoadStoreParameter) null);
            PrivateKey n = mVar.n();
            Certificate m2 = mVar.m();
            if (!instance.containsAlias("BrahmaVed")) {
                instance.setKeyEntry("BrahmaVed", n, (char[]) null, new Certificate[]{m2});
            }
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException | InvalidKeySpecException e2) {
            e2.printStackTrace();
        }
        mVar.t();
        new C0015f(getApplicationContext());
    }
}
