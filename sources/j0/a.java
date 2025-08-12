package J0;

import android.text.TextUtils;
import androidx.emoji2.text.n;
import androidx.emoji2.text.u;
import com.google.android.gms.actions.SearchIntents;
import f1.g;
import java.util.logging.Logger;
import k0.d;
import k0.e;

public final class a implements n, e {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f1651c;

    /* renamed from: d  reason: collision with root package name */
    public final String f1652d;

    public a() {
        this.f1651c = 0;
        Logger logger = d.f1654c;
        this.f1652d = "opencensus-trace-span-key";
    }

    public boolean b(CharSequence charSequence, int i2, int i3, u uVar) {
        if (!TextUtils.equals(charSequence.subSequence(i2, i3), this.f1652d)) {
            return true;
        }
        uVar.f3135c = (uVar.f3135c & 3) | 4;
        return false;
    }

    public String e() {
        return this.f1652d;
    }

    public String toString() {
        switch (this.f1651c) {
            case 0:
                return this.f1652d;
            case 3:
                return "<" + this.f1652d + '>';
            default:
                return super.toString();
        }
    }

    public a(String str) {
        this.f1651c = 2;
        g.e(str, SearchIntents.EXTRA_QUERY);
        this.f1652d = str;
    }

    public /* synthetic */ a(String str, int i2) {
        this.f1651c = i2;
        this.f1652d = str;
    }

    public void a(d dVar) {
    }

    public Object getResult() {
        return this;
    }
}
