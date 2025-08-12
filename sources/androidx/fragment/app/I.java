package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;

public abstract class I extends G {

    /* renamed from: c  reason: collision with root package name */
    public final Activity f3158c;

    /* renamed from: d  reason: collision with root package name */
    public final Context f3159d;

    /* renamed from: f  reason: collision with root package name */
    public final Handler f3160f;
    public final Y g = new X();

    /* JADX WARNING: type inference failed for: r1v0, types: [androidx.fragment.app.X, androidx.fragment.app.Y] */
    public I(E e2) {
        Handler handler = new Handler();
        this.f3158c = e2;
        this.f3159d = e2;
        this.f3160f = handler;
    }
}
