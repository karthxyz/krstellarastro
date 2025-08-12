package k;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import com.google.android.material.R;

/* renamed from: k.d  reason: case insensitive filesystem */
public final class C0357d extends ContextWrapper {

    /* renamed from: f  reason: collision with root package name */
    public static Configuration f5120f;

    /* renamed from: a  reason: collision with root package name */
    public int f5121a;

    /* renamed from: b  reason: collision with root package name */
    public Resources.Theme f5122b;

    /* renamed from: c  reason: collision with root package name */
    public LayoutInflater f5123c;

    /* renamed from: d  reason: collision with root package name */
    public Configuration f5124d;

    /* renamed from: e  reason: collision with root package name */
    public Resources f5125e;

    public C0357d(Context context, int i2) {
        super(context);
        this.f5121a = i2;
    }

    public final void a(Configuration configuration) {
        if (this.f5125e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        } else if (this.f5124d == null) {
            this.f5124d = new Configuration(configuration);
        } else {
            throw new IllegalStateException("Override configuration has already been set");
        }
    }

    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public final void b() {
        if (this.f5122b == null) {
            this.f5122b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f5122b.setTo(theme);
            }
        }
        this.f5122b.applyStyle(this.f5121a, true);
    }

    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0022, code lost:
        if (r0.equals(f5120f) != false) goto L_0x0032;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.content.res.Resources getResources() {
        /*
            r3 = this;
            android.content.res.Resources r0 = r3.f5125e
            if (r0 != 0) goto L_0x0037
            android.content.res.Configuration r0 = r3.f5124d
            if (r0 == 0) goto L_0x0032
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 26
            if (r1 < r2) goto L_0x0025
            android.content.res.Configuration r1 = f5120f
            if (r1 != 0) goto L_0x001c
            android.content.res.Configuration r1 = new android.content.res.Configuration
            r1.<init>()
            r2 = 0
            r1.fontScale = r2
            f5120f = r1
        L_0x001c:
            android.content.res.Configuration r1 = f5120f
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            goto L_0x0032
        L_0x0025:
            android.content.res.Configuration r0 = r3.f5124d
            android.content.Context r0 = r3.createConfigurationContext(r0)
            android.content.res.Resources r0 = r0.getResources()
        L_0x002f:
            r3.f5125e = r0
            goto L_0x0037
        L_0x0032:
            android.content.res.Resources r0 = super.getResources()
            goto L_0x002f
        L_0x0037:
            android.content.res.Resources r0 = r3.f5125e
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: k.C0357d.getResources():android.content.res.Resources");
    }

    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f5123c == null) {
            this.f5123c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f5123c;
    }

    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.f5122b;
        if (theme != null) {
            return theme;
        }
        if (this.f5121a == 0) {
            this.f5121a = R.style.Theme_AppCompat_Light;
        }
        b();
        return this.f5122b;
    }

    public final void setTheme(int i2) {
        if (this.f5121a != i2) {
            this.f5121a = i2;
            b();
        }
    }
}
