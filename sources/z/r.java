package z;

import C0.m;
import C0.s;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;

public final class r {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5966a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f5967b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f5968c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f5969d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public CharSequence f5970e;

    /* renamed from: f  reason: collision with root package name */
    public CharSequence f5971f;
    public PendingIntent g;

    /* renamed from: h  reason: collision with root package name */
    public int f5972h;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f5973i = true;

    /* renamed from: j  reason: collision with root package name */
    public s f5974j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f5975k = false;

    /* renamed from: l  reason: collision with root package name */
    public Bundle f5976l;

    /* renamed from: m  reason: collision with root package name */
    public int f5977m = 0;
    public String n;

    /* renamed from: o  reason: collision with root package name */
    public final boolean f5978o;

    /* renamed from: p  reason: collision with root package name */
    public final Notification f5979p;

    /* renamed from: q  reason: collision with root package name */
    public final ArrayList f5980q;

    public r(Context context) {
        Notification notification = new Notification();
        this.f5979p = notification;
        this.f5966a = context;
        this.n = null;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f5972h = 0;
        this.f5980q = new ArrayList();
        this.f5978o = true;
    }

    public static CharSequence b(CharSequence charSequence) {
        if (charSequence != null && charSequence.length() > 5120) {
            return charSequence.subSequence(0, 5120);
        }
        return charSequence;
    }

    public final Notification a() {
        Bundle bundle;
        m mVar = new m(this);
        r rVar = (r) mVar.f146c;
        s sVar = rVar.f5974j;
        Notification.Builder builder = (Notification.Builder) mVar.f145b;
        if (sVar != null) {
            new Notification.BigTextStyle(builder).setBigContentTitle((CharSequence) null).bigText((CharSequence) sVar.f190b);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 26 && i2 < 24) {
            builder.setExtras((Bundle) mVar.f147d);
        }
        Notification build = builder.build();
        if (sVar != null) {
            rVar.f5974j.getClass();
        }
        if (!(sVar == null || (bundle = build.extras) == null)) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", "androidx.core.app.NotificationCompat$BigTextStyle");
        }
        return build;
    }

    public final void c(s sVar) {
        if (this.f5974j != sVar) {
            this.f5974j = sVar;
            if (((r) sVar.f189a) != this) {
                sVar.f189a = this;
                c(sVar);
            }
        }
    }
}
