package O;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

public final class g implements h {

    /* renamed from: a  reason: collision with root package name */
    public final InputContentInfo f1733a;

    public g(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f1733a = new InputContentInfo(uri, clipDescription, uri2);
    }

    public final ClipDescription a() {
        return this.f1733a.getDescription();
    }

    public final Object b() {
        return this.f1733a;
    }

    public final Uri c() {
        return this.f1733a.getContentUri();
    }

    public final void d() {
        this.f1733a.requestPermission();
    }

    public final Uri e() {
        return this.f1733a.getLinkUri();
    }

    public g(Object obj) {
        this.f1733a = (InputContentInfo) obj;
    }
}
