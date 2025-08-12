package com.guruvashishta.brahmaved;

import B0.b;
import C0.m;
import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Handler;
import android.widget.TextView;
import f.C0325n;

public class Welcome extends C0325n {
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView((int) R.layout.welcome);
        getWindowManager().getDefaultDisplay().getSize(new Point());
        m mVar = new m((Context) this);
        mVar.t();
        ((TextView) findViewById(R.id.textView)).setText(getResources().getString(R.string.organization));
        new Handler().postDelayed(new b(4, this, mVar), 2000);
    }
}
