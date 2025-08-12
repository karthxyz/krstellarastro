package H0;

import android.widget.ExpandableListView;
import com.guruvashishta.brahmaved.StaticDeclaration;

/* renamed from: H0.l  reason: case insensitive filesystem */
public final class C0033l implements ExpandableListView.OnGroupExpandListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f949a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int[] f950b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ExpandableListView f951c;

    public /* synthetic */ C0033l(int[] iArr, ExpandableListView expandableListView, int i2) {
        this.f949a = i2;
        this.f950b = iArr;
        this.f951c = expandableListView;
    }

    public final void onGroupExpand(int i2) {
        switch (this.f949a) {
            case 0:
                StaticDeclaration.f4497d[2] = i2;
                int[] iArr = this.f950b;
                int i3 = iArr[0];
                if (!(i3 == -1 || i2 == i3)) {
                    ((C0027j) this.f951c).collapseGroup(i3);
                }
                iArr[0] = i2;
                return;
            case 1:
                StaticDeclaration.f4497d[1] = i2;
                int[] iArr2 = this.f950b;
                int i4 = iArr2[0];
                if (!(i4 == -1 || i2 == i4)) {
                    ((C0027j) this.f951c).collapseGroup(i4);
                }
                iArr2[0] = i2;
                return;
            case 2:
                StaticDeclaration.f4497d[3] = i2;
                int[] iArr3 = this.f950b;
                int i5 = iArr3[0];
                if (!(i5 == -1 || i2 == i5)) {
                    ((C0027j) this.f951c).collapseGroup(i5);
                }
                iArr3[0] = i2;
                return;
            default:
                StaticDeclaration.f4497d[0] = i2;
                int[] iArr4 = this.f950b;
                int i6 = iArr4[0];
                if (!(i6 == -1 || i2 == i6)) {
                    this.f951c.collapseGroup(i6);
                }
                iArr4[0] = i2;
                return;
        }
    }
}
