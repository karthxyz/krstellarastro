package H0;

import android.os.Bundle;
import androidx.fragment.app.E;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.d;
import com.guruvashishta.brahmaved.MainPanchangaHolder;

public final class T extends d {

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ MainPanchangaHolder f592j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public T(MainPanchangaHolder mainPanchangaHolder, E e2) {
        super(e2);
        this.f592j = mainPanchangaHolder;
    }

    public final Fragment c(int i2) {
        Bundle bundle = new Bundle();
        MainPanchangaHolder mainPanchangaHolder = this.f592j;
        bundle.putInt("day", mainPanchangaHolder.f4469o.f575a);
        bundle.putInt("month", mainPanchangaHolder.f4469o.f576b);
        bundle.putInt("year", mainPanchangaHolder.f4469o.f577c);
        bundle.putDouble("hour", mainPanchangaHolder.f4469o.f581h);
        if (i2 == 1) {
            C0043o0 o0Var = new C0043o0();
            o0Var.setArguments(bundle);
            mainPanchangaHolder.f4466f[1] = o0Var;
            return o0Var;
        } else if (i2 != 2) {
            C0037m0 m0Var = new C0037m0();
            m0Var.setArguments(bundle);
            mainPanchangaHolder.f4466f[0] = m0Var;
            return m0Var;
        } else {
            C0060u0 u0Var = new C0060u0();
            u0Var.setArguments(bundle);
            mainPanchangaHolder.f4466f[2] = u0Var;
            return u0Var;
        }
    }

    public final int getItemCount() {
        return 3;
    }
}
