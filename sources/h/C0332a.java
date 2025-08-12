package h;

import C0.f;
import android.graphics.drawable.Animatable;
import androidx.vectordrawable.graphics.drawable.h;

/* renamed from: h.a  reason: case insensitive filesystem */
public final class C0332a extends f {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f5004e;

    /* renamed from: f  reason: collision with root package name */
    public final Animatable f5005f;

    public /* synthetic */ C0332a(Animatable animatable, int i2) {
        this.f5004e = i2;
        this.f5005f = animatable;
    }

    public final void A() {
        switch (this.f5004e) {
            case 0:
                this.f5005f.start();
                return;
            default:
                ((h) this.f5005f).start();
                return;
        }
    }

    public final void B() {
        switch (this.f5004e) {
            case 0:
                this.f5005f.stop();
                return;
            default:
                ((h) this.f5005f).stop();
                return;
        }
    }
}
