package z;

import android.app.NotificationManager;

/* renamed from: z.A  reason: case insensitive filesystem */
public abstract class C0482A {
    public static boolean a(NotificationManager notificationManager) {
        return notificationManager.areNotificationsEnabled();
    }

    public static int b(NotificationManager notificationManager) {
        return notificationManager.getImportance();
    }
}
