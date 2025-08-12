package H0;

import C0.m;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import android.widget.Toast;
import com.guruvashishta.brahmaved.Locked;
import com.guruvashishta.brahmaved.UserList;
import com.guruvashishta.brahmaved.choice;
import java.util.ArrayList;

public final class D1 implements DialogInterface.OnClickListener {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f385c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f386d;

    public /* synthetic */ D1(int i2, View.OnClickListener onClickListener) {
        this.f385c = i2;
        this.f386d = onClickListener;
    }

    public final void onClick(DialogInterface dialogInterface, int i2) {
        switch (this.f385c) {
            case 0:
                dialogInterface.cancel();
                Toast.makeText(((UserList) ((C1) this.f386d).f371f.f1028e).getApplicationContext(), "you choose not to delete", 0).show();
                return;
            case 1:
                C1 c1 = (C1) this.f386d;
                C0048q qVar = c1.f371f;
                m mVar = ((UserList) qVar.f1028e).f4541f;
                String str = ((B1) ((ArrayList) qVar.f1027d).get(c1.f370d)).f353b;
                C0048q qVar2 = c1.f371f;
                mVar.A(str, ((z1) qVar2.f1026c).f1225h.isChecked());
                ((UserList) qVar2.f1028e).recreate();
                return;
            default:
                Locked locked = (Locked) this.f386d;
                locked.startActivity(new Intent(locked, choice.class));
                locked.finish();
                return;
        }
    }
}
