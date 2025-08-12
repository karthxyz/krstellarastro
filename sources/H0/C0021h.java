package H0;

import android.widget.ExpandableListView;
import com.guruvashishta.brahmaved.StaticDeclaration;

/* renamed from: H0.h  reason: case insensitive filesystem */
public final class C0021h implements ExpandableListView.OnGroupCollapseListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f866a;

    public /* synthetic */ C0021h(int i2) {
        this.f866a = i2;
    }

    public final void onGroupCollapse(int i2) {
        switch (this.f866a) {
            case 0:
                int[] iArr = StaticDeclaration.f4497d;
                iArr[0] = -1;
                iArr[1] = -1;
                iArr[2] = -1;
                iArr[3] = -1;
                return;
            case 1:
                int[] iArr2 = StaticDeclaration.f4497d;
                iArr2[2] = -1;
                iArr2[3] = -1;
                return;
            case 2:
                int[] iArr3 = StaticDeclaration.f4497d;
                iArr3[1] = -1;
                iArr3[2] = -1;
                iArr3[3] = -1;
                return;
            default:
                StaticDeclaration.f4497d[3] = -1;
                return;
        }
    }
}
