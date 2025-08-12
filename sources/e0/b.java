package e0;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final Executor f4634a;

    /* renamed from: b  reason: collision with root package name */
    public final e f4635b;

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f4636c;

    /* renamed from: d  reason: collision with root package name */
    public final File f4637d;

    /* renamed from: e  reason: collision with root package name */
    public final String f4638e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f4639f = false;
    public c[] g;

    /* renamed from: h  reason: collision with root package name */
    public byte[] f4640h;

    public b(AssetManager assetManager, Executor executor, e eVar, String str, File file) {
        this.f4634a = executor;
        this.f4635b = eVar;
        this.f4638e = str;
        this.f4637d = file;
        int i2 = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i2 >= 24) {
            if (i2 < 31) {
                switch (i2) {
                    case 24:
                    case 25:
                        bArr = f.f4656h;
                        break;
                    case 26:
                        bArr = f.g;
                        break;
                    case 27:
                        bArr = f.f4655f;
                        break;
                    case 28:
                    case 29:
                    case 30:
                        bArr = f.f4654e;
                        break;
                }
            } else {
                bArr = f.f4653d;
            }
        }
        this.f4636c = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e2) {
            String message = e2.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f4635b.i();
            }
            return null;
        }
    }

    public final void b(int i2, Serializable serializable) {
        this.f4634a.execute(new C0311a(this, i2, serializable));
    }
}
