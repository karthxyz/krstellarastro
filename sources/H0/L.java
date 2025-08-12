package H0;

import android.view.View;

public final class L implements View.OnClickListener {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f495c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f496d;

    public /* synthetic */ L(Object obj, int i2) {
        this.f495c = i2;
        this.f496d = obj;
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x0077  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x007a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onClick(android.view.View r4) {
        /*
            r3 = this;
            int r0 = r3.f495c
            switch(r0) {
                case 0: goto L_0x0092;
                case 1: goto L_0x0083;
                case 2: goto L_0x0056;
                case 3: goto L_0x003f;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.Object r0 = r3.f496d
            f.i r0 = (f.C0320i) r0
            android.widget.Button r1 = r0.f4861o
            if (r4 != r1) goto L_0x0016
            android.os.Message r1 = r0.f4863q
            if (r1 == 0) goto L_0x0016
        L_0x0011:
            android.os.Message r4 = android.os.Message.obtain(r1)
            goto L_0x002d
        L_0x0016:
            android.widget.Button r1 = r0.f4865s
            if (r4 != r1) goto L_0x001f
            android.os.Message r1 = r0.f4867u
            if (r1 == 0) goto L_0x001f
            goto L_0x0011
        L_0x001f:
            android.widget.Button r1 = r0.f4869w
            if (r4 != r1) goto L_0x002c
            android.os.Message r4 = r0.f4871y
            if (r4 == 0) goto L_0x002c
            android.os.Message r4 = android.os.Message.obtain(r4)
            goto L_0x002d
        L_0x002c:
            r4 = 0
        L_0x002d:
            if (r4 == 0) goto L_0x0032
            r4.sendToTarget()
        L_0x0032:
            f.g r4 = r0.f4847P
            r1 = 1
            f.F r0 = r0.f4850b
            android.os.Message r4 = r4.obtainMessage(r1, r0)
            r4.sendToTarget()
            return
        L_0x003f:
            java.lang.Object r4 = r3.f496d
            H0.q r4 = (H0.C0048q) r4
            java.lang.Object r4 = r4.f1028e
            com.guruvashishta.brahmaved.UserList r4 = (com.guruvashishta.brahmaved.UserList) r4
            android.app.Application r4 = r4.getApplication()
            java.lang.String r0 = "Clicked on Send Mail"
            r1 = 0
            android.widget.Toast r4 = android.widget.Toast.makeText(r4, r0, r1)
            r4.show()
            return
        L_0x0056:
            java.lang.Object r4 = r3.f496d
            com.guruvashishta.brahmaved.TimePicker r4 = (com.guruvashishta.brahmaved.TimePicker) r4
            r4.requestFocus()
            boolean r0 = r4.f4523i
            r1 = 12
            int r2 = r4.f4520c
            if (r0 == 0) goto L_0x006b
            if (r2 >= r1) goto L_0x006f
            int r2 = r2 + r1
        L_0x0068:
            r4.f4520c = r2
            goto L_0x006f
        L_0x006b:
            if (r2 < r1) goto L_0x006f
            int r2 = r2 - r1
            goto L_0x0068
        L_0x006f:
            r0 = r0 ^ 1
            r4.f4523i = r0
            android.widget.Button r1 = r4.f4527q
            if (r0 == 0) goto L_0x007a
            java.lang.String r0 = r4.f4528r
            goto L_0x007c
        L_0x007a:
            java.lang.String r0 = r4.f4529s
        L_0x007c:
            r1.setText(r0)
            r4.b()
            return
        L_0x0083:
            android.content.Intent r4 = new android.content.Intent
            java.lang.Class<com.guruvashishta.brahmaved.StarReference> r0 = com.guruvashishta.brahmaved.StarReference.class
            java.lang.Object r1 = r3.f496d
            com.guruvashishta.brahmaved.MMStarDetails r1 = (com.guruvashishta.brahmaved.MMStarDetails) r1
            r4.<init>(r1, r0)
            r1.startActivity(r4)
            return
        L_0x0092:
            java.lang.Object r4 = r3.f496d
            com.guruvashishta.brahmaved.Locked r4 = (com.guruvashishta.brahmaved.Locked) r4
            int r0 = r4.g
            int r0 = r0 + 1
            r4.g = r0
            r1 = 24
            if (r0 != r1) goto L_0x00ad
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<com.guruvashishta.brahmaved.choice> r1 = com.guruvashishta.brahmaved.choice.class
            r0.<init>(r4, r1)
            r4.startActivity(r0)
            r4.finish()
        L_0x00ad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.L.onClick(android.view.View):void");
    }
}
