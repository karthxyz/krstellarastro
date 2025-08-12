package H;

import A0.o;
import android.content.Context;
import java.util.concurrent.Callable;

public final class e implements Callable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f305c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f306d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Context f307f;
    public final /* synthetic */ o g;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ int f308i;

    public /* synthetic */ e(String str, Context context, o oVar, int i2, int i3) {
        this.f305c = i3;
        this.f306d = str;
        this.f307f = context;
        this.g = oVar;
        this.f308i = i2;
    }

    public final Object call() {
        switch (this.f305c) {
            case 0:
                return h.a(this.f306d, this.f307f, this.g, this.f308i);
            default:
                try {
                    return h.a(this.f306d, this.f307f, this.g, this.f308i);
                } catch (Throwable unused) {
                    return new g(-3);
                }
        }
    }
}
