package s0;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

public final class m extends RecyclerView {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ViewPager2 f5416c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public m(ViewPager2 viewPager2, Context context) {
        super(context, (AttributeSet) null);
        this.f5416c = viewPager2;
    }

    public final CharSequence getAccessibilityClassName() {
        this.f5416c.f4026B.getClass();
        return super.getAccessibilityClassName();
    }

    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        ViewPager2 viewPager2 = this.f5416c;
        accessibilityEvent.setFromIndex(viewPager2.g);
        accessibilityEvent.setToIndex(viewPager2.g);
        accessibilityEvent.setSource((ViewPager2) viewPager2.f4026B.g);
        accessibilityEvent.setClassName("androidx.viewpager.widget.ViewPager");
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f5416c.f4043z || !super.onInterceptTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f5416c.f4043z || !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }
}
