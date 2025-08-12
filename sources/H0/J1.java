package H0;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import com.guruvashishta.brahmaved.Tabs;
import com.guruvashishta.brahmaved.choice;

public final class J1 implements DialogInterface.OnClickListener {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Bundle f489c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ choice f490d;

    public J1(choice choice, Bundle bundle) {
        this.f490d = choice;
        this.f489c = bundle;
    }

    public final void onClick(DialogInterface dialogInterface, int i2) {
        dialogInterface.cancel();
        choice choice = this.f490d;
        Intent intent = new Intent(choice, Tabs.class);
        intent.putExtras(this.f489c);
        choice.startActivity(intent);
    }
}
