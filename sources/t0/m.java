package t0;

import android.app.Notification;

public final class m {

    /* renamed from: a  reason: collision with root package name */
    public final int f5484a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5485b;

    /* renamed from: c  reason: collision with root package name */
    public final Notification f5486c;

    public m(int i2, Notification notification, int i3) {
        this.f5484a = i2;
        this.f5486c = notification;
        this.f5485b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        if (this.f5484a == mVar.f5484a && this.f5485b == mVar.f5485b) {
            return this.f5486c.equals(mVar.f5486c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5486c.hashCode() + (((this.f5484a * 31) + this.f5485b) * 31);
    }

    public final String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f5484a + ", mForegroundServiceType=" + this.f5485b + ", mNotification=" + this.f5486c + '}';
    }
}
