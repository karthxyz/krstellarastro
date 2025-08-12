package com.guruvashishta.brahmaved;

import C0.m;
import H0.G;
import H0.H;
import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.gms.auth.GoogleAuthException;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.api.client.googleapis.extensions.android.accounts.GoogleAccountManager;
import com.google.api.client.googleapis.extensions.android.gms.auth.GoogleAccountCredential;
import f.C0325n;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

public class Upload2GoogleDrive extends C0325n implements View.OnClickListener {

    /* renamed from: d  reason: collision with root package name */
    public String f4537d;

    /* renamed from: f  reason: collision with root package name */
    public H f4538f;
    public m g;

    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == 2 && i3 == 0) {
            Toast.makeText(this, "Without Permission, cannot use Google Drive Sync. So please provide the permission", 1).show();
        } else if (i2 == 2 && i3 != -1) {
            Intent newChooseAccountIntent = AccountManager.newChooseAccountIntent((Account) null, (ArrayList) null, new String[]{"com.google"}, false, (String) null, (String) null, (String[]) null, (Bundle) null);
            Log.d("BrahmaVed", "Requesting permission");
            startActivityForResult(newChooseAccountIntent, 0);
            Toast.makeText(this, "Something went wrong, please try again later", 1).show();
        } else if (i2 == 0 && i3 == -1) {
            String stringExtra = intent.getStringExtra("authAccount");
            this.f4537d = stringExtra;
            this.g.U0("GoogleAccountName", stringExtra);
            ((TextView) findViewById(R.id.emailID)).setText(this.f4537d);
            this.f4538f = new H(this, this.f4537d);
        } else if (i2 == 0) {
            Log.d("BrahmaVed", "Account Information could not be retrieved resultCode = " + i3);
        } else if (i2 == 10 && i3 == -1) {
            Log.d("BrahmaVed", "Generating Token again");
            try {
                ((GoogleAccountCredential) this.f4538f.f441e).getToken();
            } catch (GoogleAuthException | IOException e2) {
                e2.printStackTrace();
            }
        }
    }

    public void onClick(View view) {
        boolean z2;
        String str;
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            str = "Internet is required for the operation, please connect to Wifi or Mobile Data and try again";
        } else {
            ((TextView) findViewById(R.id.internetStatus)).setText("Online");
            try {
                Account accountByName = new GoogleAccountManager((Context) this).getAccountByName(this.f4537d);
                switch (view.getId()) {
                    case R.id.download /*2131296757*/:
                        if (accountByName != null) {
                            H h2 = this.f4538f;
                            h2.getClass();
                            new G(h2, 1).execute(new Account[]{accountByName});
                            return;
                        }
                        return;
                    case R.id.upload /*2131297935*/:
                        if (accountByName != null) {
                            H h3 = this.f4538f;
                            h3.getClass();
                            new G(h3, 0).execute(new Account[]{accountByName});
                            return;
                        }
                        return;
                    case R.id.uploadmodified /*2131297936*/:
                        if (accountByName != null) {
                            H h4 = this.f4538f;
                            h4.getClass();
                            new G(h4, 6).execute(new Account[]{accountByName});
                            return;
                        }
                        return;
                    default:
                        return;
                }
            } catch (NullPointerException unused) {
                str = "You dont have an gmail account or your email ID could not be retrieved. So cannot upload or download. Please configure gmail account on the phone and retry";
            }
        }
        Toast.makeText(this, str, 1).show();
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().addFlags(UserVerificationMethods.USER_VERIFY_PATTERN);
        setContentView((int) R.layout.signin);
        findViewById(R.id.upload).setOnClickListener(this);
        findViewById(R.id.uploadmodified).setOnClickListener(this);
        findViewById(R.id.download).setOnClickListener(this);
        TextView textView = (TextView) findViewById(R.id.internetStatus);
        textView.setText("Offline");
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            textView.setText("Online");
        }
        m mVar = new m((Context) this);
        this.g = mVar;
        String m02 = mVar.m0("GoogleAccountName");
        this.f4537d = m02;
        if (m02 == null || m02.isEmpty()) {
            Intent newChooseAccountIntent = AccountManager.newChooseAccountIntent((Account) null, (ArrayList) null, new String[]{"com.google"}, false, (String) null, (String) null, (String[]) null, (Bundle) null);
            Log.d("BrahmaVed", "Requesting permission");
            startActivityForResult(newChooseAccountIntent, 0);
        }
        ((TextView) findViewById(R.id.emailID)).setText(this.f4537d);
        this.f4538f = new H(this, this.f4537d);
        try {
            new GoogleAccountManager((Context) this).getAccountByName(this.f4537d);
            Log.d("BrahmaVed", "Getting mcredential");
            this.f4538f.f441e = GoogleAccountCredential.usingOAuth2(this, Collections.singleton("https://www.googleapis.com/auth/drive.file"));
            Log.d("BrahmaVed", String.valueOf((GoogleAccountCredential) this.f4538f.f441e));
            ((GoogleAccountCredential) this.f4538f.f441e).setSelectedAccountName(this.f4537d);
        } catch (NullPointerException unused) {
            Toast.makeText(this, "You dont have an gmail account or your email ID could not be retrieved. So cannot upload or download. Please configure gmail account on the phone and retry", 1).show();
        }
    }

    public final void onDestroy() {
        if (this.g.Q("screenON")) {
            getWindow().addFlags(UserVerificationMethods.USER_VERIFY_PATTERN);
        } else {
            getWindow().clearFlags(UserVerificationMethods.USER_VERIFY_PATTERN);
        }
        super.onDestroy();
    }
}
