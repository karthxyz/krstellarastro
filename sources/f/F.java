package f;

import D0.o;
import K1.C0512d;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.n;
import androidx.core.view.C0161k;
import androidx.lifecycle.N;
import f1.g;
import k.C0354a;
import k.C0355b;
import k.C0363j;
import t0.C0402G;

public class F extends n implements C0326o {
    private s mDelegate;
    private final C0161k mKeyDispatcher;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public F(android.content.Context r5, int r6) {
        /*
            r4 = this;
            r0 = 1
            r1 = 2130968957(0x7f04017d, float:1.7546582E38)
            if (r6 != 0) goto L_0x0015
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            android.content.res.Resources$Theme r3 = r5.getTheme()
            r3.resolveAttribute(r1, r2, r0)
            int r2 = r2.resourceId
            goto L_0x0016
        L_0x0015:
            r2 = r6
        L_0x0016:
            r4.<init>(r5, r2)
            f.E r2 = new f.E
            r2.<init>(r4)
            r4.mKeyDispatcher = r2
            f.s r2 = r4.getDelegate()
            if (r6 != 0) goto L_0x0034
            android.util.TypedValue r6 = new android.util.TypedValue
            r6.<init>()
            android.content.res.Resources$Theme r5 = r5.getTheme()
            r5.resolveAttribute(r1, r6, r0)
            int r6 = r6.resourceId
        L_0x0034:
            r5 = r2
            f.D r5 = (f.D) r5
            r5.f4719b0 = r6
            r2.f()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f.F.<init>(android.content.Context, int):void");
    }

    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        D d2 = (D) getDelegate();
        d2.y();
        ((ViewGroup) d2.f4701I.findViewById(16908290)).addView(view, layoutParams);
        d2.f4736u.a(d2.f4735t.getCallback());
    }

    public final void c() {
        N.h(getWindow().getDecorView(), this);
        C0402G.y(getWindow().getDecorView(), this);
        C0512d.C(getWindow().getDecorView(), this);
    }

    public void dismiss() {
        super.dismiss();
        getDelegate().g();
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return C0402G.k(this.mKeyDispatcher, getWindow().getDecorView(), this, keyEvent);
    }

    public <T extends View> T findViewById(int i2) {
        D d2 = (D) getDelegate();
        d2.y();
        return d2.f4735t.findViewById(i2);
    }

    public s getDelegate() {
        if (this.mDelegate == null) {
            o oVar = s.f4879c;
            this.mDelegate = new D(getContext(), getWindow(), this, this);
        }
        return this.mDelegate;
    }

    public C0312a getSupportActionBar() {
        D d2 = (D) getDelegate();
        d2.D();
        return d2.f4738w;
    }

    public void invalidateOptionsMenu() {
        getDelegate().d();
    }

    public void onCreate(Bundle bundle) {
        getDelegate().c();
        super.onCreate(bundle);
        getDelegate().f();
    }

    public void onStop() {
        super.onStop();
        D d2 = (D) getDelegate();
        d2.D();
        Q q2 = d2.f4738w;
        if (q2 != null) {
            q2.f4779t = false;
            C0363j jVar = q2.f4778s;
            if (jVar != null) {
                jVar.a();
            }
        }
    }

    public C0355b onWindowStartingSupportActionMode(C0354a aVar) {
        return null;
    }

    public void setContentView(int i2) {
        c();
        getDelegate().k(i2);
    }

    public void setTitle(int i2) {
        super.setTitle(i2);
        getDelegate().n(getContext().getString(i2));
    }

    public boolean superDispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean supportRequestWindowFeature(int i2) {
        return getDelegate().i(i2);
    }

    public void setContentView(View view) {
        c();
        getDelegate().l(view);
    }

    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        getDelegate().n(charSequence);
    }

    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        c();
        getDelegate().m(view, layoutParams);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public F(Context context, boolean z2, DialogInterface.OnCancelListener onCancelListener) {
        super(context, 0);
        g.e(context, "context");
        this.mKeyDispatcher = new E(this);
        setCancelable(z2);
        setOnCancelListener(onCancelListener);
    }

    public void onSupportActionModeFinished(C0355b bVar) {
    }

    public void onSupportActionModeStarted(C0355b bVar) {
    }
}
