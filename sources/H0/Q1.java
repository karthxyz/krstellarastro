package H0;

import android.content.DialogInterface;
import android.widget.Toast;
import com.guruvashishta.brahmaved.searchPlace;

public final class Q1 implements DialogInterface.OnClickListener {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f569c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ searchPlace f570d;

    public /* synthetic */ Q1(searchPlace searchplace, int i2) {
        this.f569c = i2;
        this.f570d = searchplace;
    }

    public final void onClick(DialogInterface dialogInterface, int i2) {
        switch (this.f569c) {
            case 0:
                dialogInterface.cancel();
                Toast.makeText(this.f570d, "Location delete cancelled", 0).show();
                return;
            default:
                searchPlace searchplace = this.f570d;
                C0015f.f842d.delete("globalplaces", "id=?", new String[]{searchplace.f4562s});
                Toast.makeText(searchplace, "Location Deleted", 0).show();
                dialogInterface.dismiss();
                return;
        }
    }
}
