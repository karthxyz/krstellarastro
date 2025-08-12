package androidx.transition;

public final class F extends z {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3788a;

    /* renamed from: b  reason: collision with root package name */
    public C0284y f3789b;

    public /* synthetic */ F() {
        this.f3788a = 1;
    }

    public void onTransitionCancel(C0284y yVar) {
        switch (this.f3788a) {
            case 0:
                G g = (G) this.f3789b;
                g.f3790c.remove(yVar);
                if (!g.hasAnimators()) {
                    g.notifyListeners(C0283x.f3866e, false);
                    g.mEnded = true;
                    g.notifyListeners(C0283x.f3865b, false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    public void onTransitionEnd(C0284y yVar) {
        switch (this.f3788a) {
            case 1:
                G g = (G) this.f3789b;
                int i2 = g.f3792f - 1;
                g.f3792f = i2;
                if (i2 == 0) {
                    g.g = false;
                    g.end();
                }
                yVar.removeListener(this);
                return;
            case 2:
                this.f3789b.runAnimators();
                yVar.removeListener(this);
                return;
            default:
                return;
        }
    }

    public void onTransitionStart(C0284y yVar) {
        switch (this.f3788a) {
            case 1:
                G g = (G) this.f3789b;
                if (!g.g) {
                    g.start();
                    g.g = true;
                    return;
                }
                return;
            default:
                return;
        }
    }

    public /* synthetic */ F(C0284y yVar, int i2) {
        this.f3788a = i2;
        this.f3789b = yVar;
    }
}
