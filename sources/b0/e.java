package B0;

import android.app.Notification;
import android.app.Service;

public abstract class e {
    public static void a(Service service, int i2, Notification notification, int i3) {
        service.startForeground(i2, notification, i3);
    }
}
