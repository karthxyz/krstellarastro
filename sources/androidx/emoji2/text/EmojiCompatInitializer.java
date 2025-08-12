package androidx.emoji2.text;

import C.j;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.C0211e;
import androidx.lifecycle.C0221o;
import androidx.lifecycle.C0225t;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import n0.C0371a;
import n0.b;

public class EmojiCompatInitializer implements b {
    public final /* bridge */ /* synthetic */ Object a(Context context) {
        b(context);
        return Boolean.TRUE;
    }

    public final void b(Context context) {
        q qVar = new q(new j(context));
        qVar.f3124b = 1;
        if (j.f3097k == null) {
            synchronized (j.f3096j) {
                try {
                    if (j.f3097k == null) {
                        j.f3097k = new j(qVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        c(context);
    }

    public final void c(Context context) {
        Object obj;
        C0371a c3 = C0371a.c(context);
        Class<ProcessLifecycleInitializer> cls = ProcessLifecycleInitializer.class;
        c3.getClass();
        synchronized (C0371a.f5255e) {
            try {
                obj = c3.f5256a.get(cls);
                if (obj == null) {
                    obj = c3.b(cls, new HashSet());
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        final C0221o lifecycle = ((C0225t) obj).getLifecycle();
        lifecycle.a(new C0211e() {
            /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, java.lang.Runnable] */
            public final void onResume() {
                Handler handler;
                EmojiCompatInitializer.this.getClass();
                if (Build.VERSION.SDK_INT >= 28) {
                    handler = b.a(Looper.getMainLooper());
                } else {
                    handler = new Handler(Looper.getMainLooper());
                }
                handler.postDelayed(new Object(), 500);
                lifecycle.b(this);
            }
        });
    }

    public final List dependencies() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }
}
