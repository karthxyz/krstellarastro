package H0;

import android.content.Context;
import android.view.View;
import android.widget.ExpandableListView;
import com.google.common.primitives.Ints;
import com.guruvashishta.brahmaved.R;

/* renamed from: H0.j  reason: case insensitive filesystem */
public final class C0027j extends ExpandableListView {

    /* renamed from: c  reason: collision with root package name */
    public final Context f900c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ r f901d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0027j(r rVar, Context context) {
        super(context);
        this.f901d = rVar;
        this.f900c = context;
    }

    public final void onMeasure(int i2, int i3) {
        int i4;
        int makeMeasureSpec;
        float dimension;
        float dimension2;
        boolean z2 = this.f901d.f1046b;
        Context context = this.f900c;
        int size = View.MeasureSpec.getSize(i2);
        if (z2) {
            i4 = Ints.MAX_POWER_OF_TWO;
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, Ints.MAX_POWER_OF_TWO);
            dimension = context.getResources().getDimension(R.dimen.dp400) * 4.0f;
            dimension2 = context.getResources().getDimension(R.dimen.dp90) * 6.0f;
        } else {
            i4 = Integer.MIN_VALUE;
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
            dimension = context.getResources().getDimension(R.dimen.dp400) * 3.0f;
            dimension2 = context.getResources().getDimension(R.dimen.dp90) * 3.0f;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec((int) (dimension2 + dimension), i4));
    }
}
