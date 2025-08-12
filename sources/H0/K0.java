package H0;

import android.widget.RadioGroup;
import com.guruvashishta.brahmaved.R;

public final class K0 implements RadioGroup.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ L0 f492a;

    public K0(L0 l02) {
        this.f492a = l02;
    }

    public final void onCheckedChanged(RadioGroup radioGroup, int i2) {
        boolean z2;
        L0 l02 = this.f492a;
        if (i2 == R.id.bhavaBased) {
            z2 = true;
        } else {
            z2 = false;
        }
        l02.f(z2);
    }
}
