package f;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;

/* renamed from: f.g  reason: case insensitive filesystem */
public final class C0318g extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public WeakReference f4832a;

    public final void handleMessage(Message message) {
        int i2 = message.what;
        if (i2 == -3 || i2 == -2 || i2 == -1) {
            ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.f4832a.get(), message.what);
        } else if (i2 == 1) {
            ((DialogInterface) message.obj).dismiss();
        }
    }
}
