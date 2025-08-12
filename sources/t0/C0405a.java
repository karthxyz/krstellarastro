package t0;

import C0.f;
import android.os.Build;
import com.google.android.gms.common.api.Api;
import f.O;
import java.util.concurrent.ExecutorService;
import m1.C;
import t1.C0570d;

/* renamed from: t0.a  reason: case insensitive filesystem */
public final class C0405a {

    /* renamed from: a  reason: collision with root package name */
    public final ExecutorService f5446a = f.a(false);

    /* renamed from: b  reason: collision with root package name */
    public final C0570d f5447b = C.f6373a;

    /* renamed from: c  reason: collision with root package name */
    public final ExecutorService f5448c = f.a(true);

    /* renamed from: d  reason: collision with root package name */
    public final k f5449d = new Object();

    /* renamed from: e  reason: collision with root package name */
    public final k f5450e = k.f5480a;

    /* renamed from: f  reason: collision with root package name */
    public final k f5451f = k.f5481b;
    public final O g = new O();

    /* renamed from: h  reason: collision with root package name */
    public final int f5452h = 4;

    /* renamed from: i  reason: collision with root package name */
    public final int f5453i = Api.BaseClientBuilder.API_PRIORITY_OTHER;

    /* renamed from: j  reason: collision with root package name */
    public final int f5454j;

    /* renamed from: k  reason: collision with root package name */
    public final int f5455k;

    /* renamed from: l  reason: collision with root package name */
    public final boolean f5456l;

    /* renamed from: m  reason: collision with root package name */
    public final k f5457m;

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, t0.k] */
    /* JADX WARNING: type inference failed for: r3v5, types: [java.lang.Object, t0.k] */
    public C0405a(k kVar) {
        int i2;
        if (Build.VERSION.SDK_INT == 23) {
            i2 = 10;
        } else {
            i2 = 20;
        }
        this.f5455k = i2;
        this.f5454j = 8;
        this.f5456l = true;
        this.f5457m = new Object();
    }
}
