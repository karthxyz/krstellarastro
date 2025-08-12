package H0;

import C.f;
import android.text.Editable;
import android.view.View;
import androidx.core.view.C0179x;
import androidx.core.view.L0;
import androidx.transition.C0282w;
import androidx.transition.C0283x;
import androidx.transition.C0284y;
import com.google.android.material.carousel.MaskableFrameLayout;
import com.google.android.material.shape.CornerSize;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.textfield.TextInputLayout;
import com.guruvashishta.brahmaved.About;
import com.guruvashishta.brahmaved.AddNewLocation;
import com.guruvashishta.brahmaved.GeneralRPM;
import com.guruvashishta.brahmaved.GetDetails;
import com.guruvashishta.brahmaved.Locked;
import com.guruvashishta.brahmaved.MMHoroGetDetails;
import com.guruvashishta.brahmaved.MMStarDetails;
import com.guruvashishta.brahmaved.MainPanchangaHolder;
import com.guruvashishta.brahmaved.MatchMakingDetails;
import com.guruvashishta.brahmaved.MuhurthaTab;
import com.guruvashishta.brahmaved.Privacy;
import com.guruvashishta.brahmaved.SearchedMuhurtha;
import com.guruvashishta.brahmaved.StarReference;
import com.guruvashishta.brahmaved.StellarMatchingDetails;
import com.guruvashishta.brahmaved.Tabs;
import com.guruvashishta.brahmaved.TransitData;
import com.guruvashishta.brahmaved.UserList;
import com.guruvashishta.brahmaved.choice;
import com.guruvashishta.brahmaved.preferences;
import com.guruvashishta.brahmaved.searchPlace;
import com.guruvashishta.brahmaved.updateUserDetails;

/* renamed from: H0.a  reason: case insensitive filesystem */
public final /* synthetic */ class C0000a implements C0179x, C0283x, ShapeAppearanceModel.CornerSizeUnaryOperator, TextInputLayout.LengthCounter {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f696c;

    public /* synthetic */ C0000a(int i2) {
        this.f696c = i2;
    }

    public void a(C0282w wVar, C0284y yVar, boolean z2) {
        switch (this.f696c) {
            case 22:
                wVar.onTransitionStart(yVar, z2);
                return;
            case 23:
                wVar.onTransitionEnd(yVar, z2);
                return;
            case 24:
                wVar.onTransitionCancel(yVar);
                return;
            case 25:
                wVar.onTransitionPause(yVar);
                return;
            default:
                wVar.onTransitionResume(yVar);
                return;
        }
    }

    public CornerSize apply(CornerSize cornerSize) {
        return MaskableFrameLayout.lambda$setShapeAppearanceModel$0(cornerSize);
    }

    public int countLength(Editable editable) {
        return TextInputLayout.lambda$new$0(editable);
    }

    public L0 onApplyWindowInsets(View view, L0 l02) {
        switch (this.f696c) {
            case 0:
                int i2 = About.f4337d;
                f f2 = l02.f2900a.f(7);
                view.setPadding(view.getPaddingLeft(), f2.f94b, view.getPaddingRight(), f2.f96d);
                return L0.f2899b;
            case 1:
                int i3 = AddNewLocation.f4338v;
                f f3 = l02.f2900a.f(7);
                view.setPadding(view.getPaddingLeft(), f3.f94b, view.getPaddingRight(), f3.f96d);
                return L0.f2899b;
            case 2:
                int i4 = GeneralRPM.f4350r;
                f f4 = l02.f2900a.f(7);
                view.setPadding(view.getPaddingLeft(), f4.f94b, view.getPaddingRight(), f4.f96d);
                return L0.f2899b;
            case 3:
                int i5 = GetDetails.f4358b0;
                f f5 = l02.f2900a.f(7);
                view.setPadding(view.getPaddingLeft(), f5.f94b, view.getPaddingRight(), f5.f96d);
                return L0.f2899b;
            case 4:
                int i6 = Locked.f4400i;
                f f6 = l02.f2900a.f(7);
                view.setPadding(view.getPaddingLeft(), f6.f94b, view.getPaddingRight(), f6.f96d);
                return L0.f2899b;
            case 5:
                int i7 = MMHoroGetDetails.f4403p0;
                f f7 = l02.f2900a.f(7);
                view.setPadding(view.getPaddingLeft(), f7.f94b, view.getPaddingRight(), f7.f96d);
                return L0.f2899b;
            case 6:
                int i8 = MMStarDetails.f4459o;
                f f8 = l02.f2900a.f(7);
                view.setPadding(view.getPaddingLeft(), f8.f94b, view.getPaddingRight(), f8.f96d);
                return L0.f2899b;
            case 7:
                int i9 = MainPanchangaHolder.f4464q;
                f f9 = l02.f2900a.f(7);
                view.setPadding(view.getPaddingLeft(), f9.f94b, view.getPaddingRight(), f9.f96d);
                return L0.f2899b;
            case 8:
                int i10 = MatchMakingDetails.f4474p;
                f f10 = l02.f2900a.f(7);
                view.setPadding(view.getPaddingLeft(), f10.f94b, view.getPaddingRight(), f10.f96d);
                return L0.f2899b;
            case 9:
                int i11 = MuhurthaTab.f4480t;
                f f11 = l02.f2900a.f(7);
                view.setPadding(view.getPaddingLeft(), f11.f94b, view.getPaddingRight(), f11.f96d);
                return L0.f2899b;
            case 10:
                int i12 = Privacy.f4492d;
                f f12 = l02.f2900a.f(7);
                view.setPadding(view.getPaddingLeft(), f12.f94b, view.getPaddingRight(), f12.f96d);
                return L0.f2899b;
            case 11:
                int i13 = SearchedMuhurtha.f4493d;
                f f13 = l02.f2900a.f(7);
                view.setPadding(view.getPaddingLeft(), f13.f94b, view.getPaddingRight(), f13.f96d);
                return L0.f2899b;
            case 12:
                int i14 = StarReference.f4494f;
                f f14 = l02.f2900a.f(7);
                view.setPadding(view.getPaddingLeft(), f14.f94b, view.getPaddingRight(), f14.f96d);
                return L0.f2899b;
            case 13:
                int i15 = StellarMatchingDetails.f4498q;
                f f15 = l02.f2900a.f(7);
                view.setPadding(view.getPaddingLeft(), f15.f94b, view.getPaddingRight(), f15.f96d);
                return L0.f2899b;
            case 14:
                int i16 = Tabs.f4505w;
                f f16 = l02.f2900a.f(7);
                view.setPadding(view.getPaddingLeft(), f16.f94b, view.getPaddingRight(), f16.f96d);
                return L0.f2899b;
            case 15:
                int i17 = TransitData.f4531p;
                f f17 = l02.f2900a.f(7);
                view.setPadding(view.getPaddingLeft(), f17.f94b, view.getPaddingRight(), f17.f96d);
                return L0.f2899b;
            case 16:
                int i18 = UserList.f4539i;
                f f18 = l02.f2900a.f(7);
                view.setPadding(view.getPaddingLeft(), f18.f94b, view.getPaddingRight(), f18.f96d);
                return L0.f2899b;
            case 17:
                int i19 = choice.f4542r;
                f f19 = l02.f2900a.f(7);
                view.setPadding(view.getPaddingLeft(), f19.f94b, view.getPaddingRight(), f19.f96d);
                return L0.f2899b;
            case 18:
                int i20 = preferences.f4550i;
                f f20 = l02.f2900a.f(7);
                view.setPadding(view.getPaddingLeft(), f20.f94b, view.getPaddingRight(), f20.f96d);
                return L0.f2899b;
            case 19:
                int i21 = searchPlace.f4553t;
                f f21 = l02.f2900a.f(7);
                view.setPadding(view.getPaddingLeft(), f21.f94b, view.getPaddingRight(), f21.f96d);
                return L0.f2899b;
            default:
                int i22 = updateUserDetails.f4563Q;
                f f22 = l02.f2900a.f(7);
                view.setPadding(view.getPaddingLeft(), f22.f94b, view.getPaddingRight(), f22.f96d);
                return L0.f2899b;
        }
    }
}
