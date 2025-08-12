package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.widget.m1;

public final class ExpandedMenuView extends ListView implements n, C, AdapterView.OnItemClickListener {

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f2018d = {16842964, 16843049};

    /* renamed from: c  reason: collision with root package name */
    public o f2019c;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        m1 f2 = m1.f(context, attributeSet, f2018d, 16842868, 0);
        TypedArray typedArray = f2.f2451b;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(f2.b(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(f2.b(1));
        }
        f2.g();
    }

    public final boolean a(q qVar) {
        return this.f2019c.performItemAction(qVar, 0);
    }

    public int getWindowAnimations() {
        return 0;
    }

    public final void initialize(o oVar) {
        this.f2019c = oVar;
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    public final void onItemClick(AdapterView adapterView, View view, int i2, long j2) {
        a((q) getAdapter().getItem(i2));
    }
}
