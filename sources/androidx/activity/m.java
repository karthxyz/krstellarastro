package androidx.activity;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;

public final class m implements l, ViewTreeObserver.OnDrawListener, Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final long f1955c = (SystemClock.uptimeMillis() + 10000);

    /* renamed from: d  reason: collision with root package name */
    public Runnable f1956d;

    /* renamed from: f  reason: collision with root package name */
    public boolean f1957f = false;
    public final /* synthetic */ ComponentActivity g;

    public m(ComponentActivity componentActivity) {
        this.g = componentActivity;
    }

    public final void execute(Runnable runnable) {
        this.f1956d = runnable;
        View decorView = this.g.getWindow().getDecorView();
        if (!this.f1957f) {
            decorView.postOnAnimation(new d(this, 1));
        } else if (Looper.myLooper() == Looper.getMainLooper()) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    public final void g(View view) {
        if (!this.f1957f) {
            this.f1957f = true;
            view.getViewTreeObserver().addOnDrawListener(this);
        }
    }

    public final void onDraw() {
        boolean z2;
        Runnable runnable = this.f1956d;
        if (runnable != null) {
            runnable.run();
            this.f1956d = null;
            o oVar = this.g.mFullyDrawnReporter;
            synchronized (oVar.f1959b) {
                z2 = oVar.f1960c;
            }
            if (!z2) {
                return;
            }
        } else if (SystemClock.uptimeMillis() <= this.f1955c) {
            return;
        }
        this.f1957f = false;
        this.g.getWindow().getDecorView().post(this);
    }

    public final void run() {
        this.g.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
