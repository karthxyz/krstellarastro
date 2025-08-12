package androidx.fragment.app;

import android.util.Log;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.Writer;

public final class r0 extends Writer {

    /* renamed from: c  reason: collision with root package name */
    public final String f3351c = "FragmentManager";

    /* renamed from: d  reason: collision with root package name */
    public final StringBuilder f3352d = new StringBuilder(UserVerificationMethods.USER_VERIFY_PATTERN);

    public final void a() {
        StringBuilder sb = this.f3352d;
        if (sb.length() > 0) {
            Log.d(this.f3351c, sb.toString());
            sb.delete(0, sb.length());
        }
    }

    public final void close() {
        a();
    }

    public final void flush() {
        a();
    }

    public final void write(char[] cArr, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            char c3 = cArr[i2 + i4];
            if (c3 == 10) {
                a();
            } else {
                this.f3352d.append(c3);
            }
        }
    }
}
