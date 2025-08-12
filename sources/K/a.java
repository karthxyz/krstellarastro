package K;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

public final class a extends ClickableSpan {

    /* renamed from: a  reason: collision with root package name */
    public final int f1666a;

    /* renamed from: b  reason: collision with root package name */
    public final l f1667b;

    /* renamed from: c  reason: collision with root package name */
    public final int f1668c;

    public a(int i2, l lVar, int i3) {
        this.f1666a = i2;
        this.f1667b = lVar;
        this.f1668c = i3;
    }

    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f1666a);
        this.f1667b.f1686a.performAction(this.f1668c, bundle);
    }
}
