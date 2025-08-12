package com.guruvashishta.brahmaved;

import C.j;
import C0.f;
import C0.m;
import H0.C0000a;
import H0.D1;
import H0.L;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Base64;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.view.C0144b0;
import androidx.core.view.M0;
import androidx.core.view.O;
import androidx.core.view.O0;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import f.C0321j;
import f.C0325n;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.util.WeakHashMap;

public class Locked extends C0325n implements View.OnClickListener {

    /* renamed from: i  reason: collision with root package name */
    public static final /* synthetic */ int f4400i = 0;

    /* renamed from: d  reason: collision with root package name */
    public m f4401d;

    /* renamed from: f  reason: collision with root package name */
    public Button f4402f;
    public int g;

    public void onClick(View view) {
        if (view.getId() == R.id.code) {
            ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Copied Text", this.f4402f.getText().toString()));
            Toast.makeText(this, "Key copied to clipboard, Now send it to BrahmaVed Pradeep by Pasting on Whatsapp and sending", 0).show();
            Intent intent = new Intent("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.TEXT", this.f4402f.getText().toString());
            intent.setType("text/plain");
            startActivity(Intent.createChooser(intent, "Send the Key to BrahmaVed on Whatsapp"));
        } else if (this.f4401d.p(((EditText) findViewById(R.id.unlock_code)).getText().toString())) {
            C0321j jVar = new C0321j(this);
            jVar.setMessage((CharSequence) "Disclaimer: If unlock code is lost or installed app on a new phone or any other reason, full payment has to be made to get new unlock code. This is to ensure no misuse and save developer right. Hence request to keep the unlock code safe");
            jVar.setPositiveButton((CharSequence) "I have Read the disclaimer", (DialogInterface.OnClickListener) new D1(2, this));
            jVar.show();
        } else {
            Toast.makeText(this, "Unlock Code does not match. Please retry", 1).show();
        }
    }

    public final void onCreate(Bundle bundle) {
        O0 o02;
        String str;
        String str2;
        super.onCreate(bundle);
        setContentView((int) R.layout.locked_screen);
        C0000a aVar = new C0000a(4);
        WeakHashMap weakHashMap = C0144b0.f2916a;
        O.u((ScrollView) findViewById(R.id.parent), aVar);
        Window window = getWindow();
        j jVar = new j(getWindow().getDecorView());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            O0 o03 = new O0(window.getInsetsController(), jVar);
            o03.f2908r = window;
            o02 = o03;
        } else if (i2 >= 26) {
            o02 = new M0(window, jVar);
        } else {
            o02 = new M0(window, jVar);
        }
        o02.D(7);
        o02.A(true);
        this.g = 0;
        m mVar = new m((Context) this);
        this.f4401d = mVar;
        if (mVar.Q("screenON")) {
            getWindow().addFlags(UserVerificationMethods.USER_VERIFY_PATTERN);
        } else {
            getWindow().clearFlags(UserVerificationMethods.USER_VERIFY_PATTERN);
        }
        Button button = (Button) findViewById(R.id.code);
        this.f4402f = button;
        m mVar2 = this.f4401d;
        String m02 = mVar2.m0("uuid");
        if (m02.isEmpty()) {
            m02 = Settings.Secure.getString(((Context) mVar2.f146c).getContentResolver(), "android_id");
            mVar2.U0("uuid", m02);
        }
        try {
            str = f.o(m02);
        } catch (Exception e2) {
            e2.printStackTrace();
            str = "";
        }
        String str3 = null;
        try {
            KeyStore instance = KeyStore.getInstance("AndroidKeyStore");
            instance.load((KeyStore.LoadStoreParameter) null);
            PublicKey publicKey = instance.getCertificate("BrahmaVed").getPublicKey();
            str2 = Base64.encodeToString(str.getBytes(), 0) + "." + Base64.encodeToString(publicKey.getEncoded(), 2);
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e3) {
            e3.printStackTrace();
            str2 = null;
        }
        if (str2 != null) {
            str3 = "1.0.0::BrahmaVed:".concat(str2);
        }
        button.setText(str3);
        this.f4402f.setOnClickListener(this);
        ((Button) findViewById(R.id.unlock)).setOnClickListener(this);
        ((TextView) findViewById(R.id.key)).setOnClickListener(new L(this, 0));
    }
}
