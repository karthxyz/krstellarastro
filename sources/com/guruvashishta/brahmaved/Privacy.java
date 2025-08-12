package com.guruvashishta.brahmaved;

import H0.C0000a;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.LinearLayout;
import androidx.core.view.C0144b0;
import androidx.core.view.O;
import androidx.core.view.P0;
import f.C0325n;
import java.util.WeakHashMap;

public class Privacy extends C0325n {

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ int f4492d = 0;

    public final void onBackPressed() {
        super.onBackPressed();
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView((int) R.layout.privacy);
        C0000a aVar = new C0000a(10);
        WeakHashMap weakHashMap = C0144b0.f2916a;
        O.u((LinearLayout) findViewById(R.id.parent), aVar);
        P0 p02 = new P0(getWindow(), getWindow().getDecorView());
        p02.b(7);
        p02.a(true);
    }

    public final boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.back, menu);
        return super.onCreateOptionsMenu(menu);
    }

    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.action_back) {
            return true;
        }
        super.onBackPressed();
        return true;
    }
}
