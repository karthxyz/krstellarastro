package androidx.fragment.app;

import android.content.DialogInterface;

/* renamed from: androidx.fragment.app.n  reason: case insensitive filesystem */
public final class C0195n implements DialogInterface.OnCancelListener {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0198q f3339c;

    public C0195n(C0198q qVar) {
        this.f3339c = qVar;
    }

    public final void onCancel(DialogInterface dialogInterface) {
        C0198q qVar = this.f3339c;
        if (qVar.mDialog != null) {
            qVar.onCancel(qVar.mDialog);
        }
    }
}
