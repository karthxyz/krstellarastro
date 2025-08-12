package com.guruvashishta.brahmaved;

import C0.m;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import f.C0325n;

public class StarOrHoroscope extends C0325n implements View.OnClickListener {
    public void onClick(View view) {
        Intent intent;
        String str;
        int id = view.getId();
        Class<MMHoroGetDetails> cls = MMHoroGetDetails.class;
        if (id == R.id.horo) {
            intent = new Intent(this, cls);
            str = "StandardMM";
        } else if (id == R.id.star) {
            intent = new Intent(this, MMStarDetails.class);
            startActivity(intent);
            finish();
        } else if (id == R.id.stellar) {
            intent = new Intent(this, cls);
            str = "Stellar";
        } else {
            return;
        }
        intent.putExtra("name", str);
        startActivity(intent);
        finish();
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView((int) R.layout.starorhoroscope);
        ((Button) findViewById(R.id.star)).setOnClickListener(this);
        ((Button) findViewById(R.id.horo)).setOnClickListener(this);
        findViewById(R.id.stellar).setOnClickListener(this);
        if (new m((Context) this).Q("screenON")) {
            getWindow().addFlags(UserVerificationMethods.USER_VERIFY_PATTERN);
        } else {
            getWindow().clearFlags(UserVerificationMethods.USER_VERIFY_PATTERN);
        }
    }
}
