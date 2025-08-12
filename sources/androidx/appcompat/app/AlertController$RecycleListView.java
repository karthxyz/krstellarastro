package androidx.appcompat.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ListView;
import e.C0310a;

public class AlertController$RecycleListView extends ListView {

    /* renamed from: c  reason: collision with root package name */
    public final int f2005c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2006d;

    public AlertController$RecycleListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0310a.f4625u);
        this.f2006d = obtainStyledAttributes.getDimensionPixelOffset(0, -1);
        this.f2005c = obtainStyledAttributes.getDimensionPixelOffset(1, -1);
    }
}
