package H;

import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.RemoteException;
import android.util.Log;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f302a;

    /* renamed from: b  reason: collision with root package name */
    public final ContentProviderClient f303b;

    public c(Context context, Uri uri, int i2) {
        this.f302a = i2;
        switch (i2) {
            case 1:
                this.f303b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
                return;
            default:
                this.f303b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
                return;
        }
    }

    public final void a() {
        switch (this.f302a) {
            case 0:
                ContentProviderClient contentProviderClient = this.f303b;
                if (contentProviderClient != null) {
                    contentProviderClient.release();
                    return;
                }
                return;
            default:
                ContentProviderClient contentProviderClient2 = this.f303b;
                if (contentProviderClient2 != null) {
                    contentProviderClient2.release();
                    return;
                }
                return;
        }
    }

    public final Cursor b(Uri uri, String[] strArr, String[] strArr2) {
        switch (this.f302a) {
            case 0:
                ContentProviderClient contentProviderClient = this.f303b;
                if (contentProviderClient == null) {
                    return null;
                }
                try {
                    return contentProviderClient.query(uri, strArr, "query = ?", strArr2, (String) null, (CancellationSignal) null);
                } catch (RemoteException e2) {
                    Log.w("FontsProvider", "Unable to query the content provider", e2);
                    return null;
                }
            default:
                ContentProviderClient contentProviderClient2 = this.f303b;
                if (contentProviderClient2 == null) {
                    return null;
                }
                try {
                    return contentProviderClient2.query(uri, strArr, "query = ?", strArr2, (String) null, (CancellationSignal) null);
                } catch (RemoteException e3) {
                    Log.w("FontsProvider", "Unable to query the content provider", e3);
                    return null;
                }
        }
    }
}
