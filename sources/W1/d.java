package W1;

import java.util.HashMap;

public final class d extends g {

    /* renamed from: u  reason: collision with root package name */
    public final int f6069u;

    /* renamed from: v  reason: collision with root package name */
    public HashMap f6070v = null;

    public d(String str, int i2) {
        super(str);
        this.f6069u = i2;
    }

    public final void D(d dVar, String str) {
        if (this.f6070v == null) {
            this.f6070v = new HashMap();
        }
        this.f6070v.put(str, dVar);
    }
}
