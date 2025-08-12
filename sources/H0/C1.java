package H0;

import android.content.DialogInterface;
import android.content.Intent;
import android.view.ContextThemeWrapper;
import android.view.View;
import com.guruvashishta.brahmaved.R;
import com.guruvashishta.brahmaved.UserList;
import com.guruvashishta.brahmaved.updateUserDetails;
import f.C0321j;
import java.util.ArrayList;

public final class C1 implements View.OnClickListener {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f369c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f370d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C0048q f371f;

    public /* synthetic */ C1(C0048q qVar, int i2, int i3) {
        this.f369c = i3;
        this.f371f = qVar;
        this.f370d = i2;
    }

    public final void onClick(View view) {
        String str;
        switch (this.f369c) {
            case 0:
                Intent intent = new Intent();
                C0048q qVar = this.f371f;
                int i2 = this.f370d;
                intent.putExtra("name", ((B1) ((ArrayList) qVar.f1027d).get(i2)).f352a);
                intent.putExtra("gender", ((B1) ((ArrayList) qVar.f1027d).get(i2)).f354c);
                intent.putExtra("day", ((B1) ((ArrayList) qVar.f1027d).get(i2)).f356e);
                intent.putExtra("month", ((B1) ((ArrayList) qVar.f1027d).get(i2)).f357f);
                intent.putExtra("year", ((B1) ((ArrayList) qVar.f1027d).get(i2)).g);
                intent.putExtra("hour", ((B1) ((ArrayList) qVar.f1027d).get(i2)).f358h);
                intent.putExtra("minute", ((B1) ((ArrayList) qVar.f1027d).get(i2)).f359i);
                intent.putExtra("second", ((B1) ((ArrayList) qVar.f1027d).get(i2)).f360j);
                intent.putExtra("placeofbirth", ((B1) ((ArrayList) qVar.f1027d).get(i2)).f355d);
                intent.putExtra("longitude", ((B1) ((ArrayList) qVar.f1027d).get(i2)).f362l);
                intent.putExtra("latitude", ((B1) ((ArrayList) qVar.f1027d).get(i2)).f363m);
                intent.putExtra("timezone", ((B1) ((ArrayList) qVar.f1027d).get(i2)).n);
                intent.putExtra("dst", ((B1) ((ArrayList) qVar.f1027d).get(i2)).f364o);
                intent.putExtra("filename", ((B1) ((ArrayList) qVar.f1027d).get(i2)).f353b);
                intent.putExtra("prashna", ((B1) ((ArrayList) qVar.f1027d).get(i2)).f361k);
                ((UserList) qVar.f1028e).setResult(-1, intent);
                ((UserList) qVar.f1028e).finish();
                return;
            case 1:
                C0048q qVar2 = this.f371f;
                Intent intent2 = new Intent((UserList) qVar2.f1028e, updateUserDetails.class);
                int i3 = this.f370d;
                intent2.putExtra("name", ((B1) ((ArrayList) qVar2.f1027d).get(i3)).f352a);
                intent2.putExtra("gender", ((B1) ((ArrayList) qVar2.f1027d).get(i3)).f354c);
                intent2.putExtra("day", ((B1) ((ArrayList) qVar2.f1027d).get(i3)).f356e);
                intent2.putExtra("month", ((B1) ((ArrayList) qVar2.f1027d).get(i3)).f357f);
                intent2.putExtra("year", ((B1) ((ArrayList) qVar2.f1027d).get(i3)).g);
                intent2.putExtra("hour", ((B1) ((ArrayList) qVar2.f1027d).get(i3)).f358h);
                intent2.putExtra("minute", ((B1) ((ArrayList) qVar2.f1027d).get(i3)).f359i);
                intent2.putExtra("second", ((B1) ((ArrayList) qVar2.f1027d).get(i3)).f360j);
                intent2.putExtra("place", ((B1) ((ArrayList) qVar2.f1027d).get(i3)).f355d);
                intent2.putExtra("longitude", ((B1) ((ArrayList) qVar2.f1027d).get(i3)).f362l);
                intent2.putExtra("latitude", ((B1) ((ArrayList) qVar2.f1027d).get(i3)).f363m);
                intent2.putExtra("timezone", ((B1) ((ArrayList) qVar2.f1027d).get(i3)).n);
                intent2.putExtra("dst", ((B1) ((ArrayList) qVar2.f1027d).get(i3)).f364o);
                intent2.putExtra("filename", ((B1) ((ArrayList) qVar2.f1027d).get(i3)).f353b);
                ((UserList) qVar2.f1028e).g = ((B1) ((ArrayList) qVar2.f1027d).get(i3)).f353b;
                ((UserList) qVar2.f1028e).startActivityForResult(intent2, 0);
                return;
            default:
                C0048q qVar3 = this.f371f;
                C0321j jVar = new C0321j(new ContextThemeWrapper((UserList) qVar3.f1028e, R.style.AppTheme));
                if (((z1) qVar3.f1026c).f1225h.isChecked()) {
                    str = "Are you sure want to Delete file both on phone and google drive ? ";
                } else {
                    str = "Are you sure want to Delete file on phone ?";
                }
                jVar.setMessage((CharSequence) str);
                jVar.setCancelable(false);
                jVar.setPositiveButton((CharSequence) "Yes", (DialogInterface.OnClickListener) new D1(1, this));
                jVar.setNegativeButton((CharSequence) "No", (DialogInterface.OnClickListener) new D1(0, this));
                jVar.setTitle((CharSequence) "Delete Request Confirmation");
                jVar.show();
                return;
        }
    }
}
