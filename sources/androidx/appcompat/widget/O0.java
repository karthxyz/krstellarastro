package androidx.appcompat.widget;

public final class O0 implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f2314c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ S0 f2315d;

    public /* synthetic */ O0(S0 s02, int i2) {
        this.f2314c = i2;
        this.f2315d = s02;
    }

    public final void run() {
        switch (this.f2314c) {
            case 0:
                F0 f02 = this.f2315d.f2336f;
                if (f02 != null) {
                    f02.setListSelectionHidden(true);
                    f02.requestLayout();
                    return;
                }
                return;
            default:
                S0 s02 = this.f2315d;
                F0 f03 = s02.f2336f;
                if (f03 != null && f03.isAttachedToWindow() && s02.f2336f.getCount() > s02.f2336f.getChildCount() && s02.f2336f.getChildCount() <= s02.f2345u) {
                    s02.f2333H.setInputMethodMode(2);
                    s02.show();
                    return;
                }
                return;
        }
    }
}
