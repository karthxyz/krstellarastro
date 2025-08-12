package androidx.fragment.app;

import android.content.DialogInterface;

/* renamed from: androidx.fragment.app.o  reason: case insensitive filesystem */
public final class C0196o implements DialogInterface.OnDismissListener {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0198q f3340c;

    public C0196o(C0198q qVar) {
        this.f3340c = qVar;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        C0198q qVar = this.f3340c;
        if (qVar.mDialog != null) {
            qVar.onDismiss(qVar.mDialog);
        }
    }
}
