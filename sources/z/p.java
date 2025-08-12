package z;

import D.e;
import android.app.PendingIntent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.InvocationTargetException;

public final class p {

    /* renamed from: a  reason: collision with root package name */
    public final Bundle f5960a;

    /* renamed from: b  reason: collision with root package name */
    public IconCompat f5961b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f5962c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f5963d;

    /* renamed from: e  reason: collision with root package name */
    public final int f5964e;

    /* renamed from: f  reason: collision with root package name */
    public final CharSequence f5965f;
    public final PendingIntent g;

    public p(int i2, String str, PendingIntent pendingIntent) {
        IconCompat iconCompat;
        StringBuilder sb;
        int intValue;
        if (i2 == 0) {
            iconCompat = null;
        } else {
            iconCompat = IconCompat.b(i2);
        }
        Bundle bundle = new Bundle();
        this.f5963d = true;
        this.f5961b = iconCompat;
        if (iconCompat != null) {
            int i3 = iconCompat.f2854a;
            if (i3 == -1) {
                int i4 = Build.VERSION.SDK_INT;
                Object obj = iconCompat.f2855b;
                if (i4 >= 28) {
                    intValue = e.c(obj);
                } else {
                    try {
                        intValue = ((Integer) obj.getClass().getMethod("getType", (Class[]) null).invoke(obj, (Object[]) null)).intValue();
                    } catch (IllegalAccessException e2) {
                        e = e2;
                        sb = new StringBuilder("Unable to get icon type ");
                        sb.append(obj);
                        Log.e("IconCompat", sb.toString(), e);
                        this.f5965f = r.b(str);
                        this.g = pendingIntent;
                        this.f5960a = bundle;
                        this.f5962c = true;
                        this.f5963d = true;
                    } catch (InvocationTargetException e3) {
                        e = e3;
                        sb = new StringBuilder("Unable to get icon type ");
                        sb.append(obj);
                        Log.e("IconCompat", sb.toString(), e);
                        this.f5965f = r.b(str);
                        this.g = pendingIntent;
                        this.f5960a = bundle;
                        this.f5962c = true;
                        this.f5963d = true;
                    } catch (NoSuchMethodException e4) {
                        e = e4;
                        sb = new StringBuilder("Unable to get icon type ");
                        sb.append(obj);
                        Log.e("IconCompat", sb.toString(), e);
                        this.f5965f = r.b(str);
                        this.g = pendingIntent;
                        this.f5960a = bundle;
                        this.f5962c = true;
                        this.f5963d = true;
                    }
                }
                i3 = intValue;
            }
            if (i3 == 2) {
                this.f5964e = iconCompat.c();
            }
        }
        this.f5965f = r.b(str);
        this.g = pendingIntent;
        this.f5960a = bundle;
        this.f5962c = true;
        this.f5963d = true;
    }
}
