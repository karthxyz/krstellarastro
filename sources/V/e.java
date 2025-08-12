package V;

import T1.g;
import android.text.Editable;
import android.text.method.KeyListener;
import android.view.KeyEvent;
import android.view.View;

public final class e implements KeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final KeyListener f1801a;

    /* renamed from: b  reason: collision with root package name */
    public final g f1802b;

    public e(KeyListener keyListener) {
        g gVar = new g(4);
        this.f1801a = keyListener;
        this.f1802b = gVar;
    }

    public final void clearMetaKeyState(View view, Editable editable, int i2) {
        this.f1801a.clearMetaKeyState(view, editable, i2);
    }

    public final int getInputType() {
        return this.f1801a.getInputType();
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARNING: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onKeyDown(android.view.View r4, android.text.Editable r5, int r6, android.view.KeyEvent r7) {
        /*
            r3 = this;
            T1.g r0 = r3.f1802b
            r0.getClass()
            r0 = 67
            r1 = 1
            r2 = 0
            if (r6 == r0) goto L_0x0015
            r0 = 112(0x70, float:1.57E-43)
            if (r6 == r0) goto L_0x0010
            goto L_0x001f
        L_0x0010:
            boolean r0 = C0.m.z(r5, r7, r1)
            goto L_0x0019
        L_0x0015:
            boolean r0 = C0.m.z(r5, r7, r2)
        L_0x0019:
            if (r0 == 0) goto L_0x001f
            android.text.method.MetaKeyKeyListener.adjustMetaAfterKeypress(r5)
            goto L_0x0029
        L_0x001f:
            android.text.method.KeyListener r0 = r3.f1801a
            boolean r4 = r0.onKeyDown(r4, r5, r6, r7)
            if (r4 == 0) goto L_0x0028
            goto L_0x0029
        L_0x0028:
            r1 = r2
        L_0x0029:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: V.e.onKeyDown(android.view.View, android.text.Editable, int, android.view.KeyEvent):boolean");
    }

    public final boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f1801a.onKeyOther(view, editable, keyEvent);
    }

    public final boolean onKeyUp(View view, Editable editable, int i2, KeyEvent keyEvent) {
        return this.f1801a.onKeyUp(view, editable, i2, keyEvent);
    }
}
