package H0;

import android.view.View;
import com.guruvashishta.brahmaved.StellarMatchingDetails;

/* renamed from: H0.h0  reason: case insensitive filesystem */
public final class C0022h0 implements View.OnClickListener {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f867c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ StellarMatchingDetails f868d;

    public /* synthetic */ C0022h0(StellarMatchingDetails stellarMatchingDetails, int i2) {
        this.f867c = i2;
        this.f868d = stellarMatchingDetails;
    }

    public final void onClick(View view) {
        switch (this.f867c) {
            case 0:
                StellarMatchingDetails stellarMatchingDetails = this.f868d;
                StellarMatchingDetails.f(stellarMatchingDetails, stellarMatchingDetails.f4500f);
                return;
            default:
                StellarMatchingDetails stellarMatchingDetails2 = this.f868d;
                StellarMatchingDetails.f(stellarMatchingDetails2, stellarMatchingDetails2.g);
                return;
        }
    }
}
