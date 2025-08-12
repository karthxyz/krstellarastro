package androidx.activity.result;

import d.C0304a;
import java.util.HashMap;

public final class d extends c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1973a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f1974b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0304a f1975c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ g f1976d;

    public /* synthetic */ d(g gVar, String str, C0304a aVar, int i2) {
        this.f1973a = i2;
        this.f1976d = gVar;
        this.f1974b = str;
        this.f1975c = aVar;
    }

    public final void a(Object obj) {
        switch (this.f1973a) {
            case 0:
                g gVar = this.f1976d;
                HashMap hashMap = gVar.f1982b;
                String str = this.f1974b;
                Integer num = (Integer) hashMap.get(str);
                C0304a aVar = this.f1975c;
                if (num != null) {
                    gVar.f1984d.add(str);
                    try {
                        gVar.b(num.intValue(), aVar, obj);
                        return;
                    } catch (Exception e2) {
                        gVar.f1984d.remove(str);
                        throw e2;
                    }
                } else {
                    throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + aVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                }
            default:
                g gVar2 = this.f1976d;
                HashMap hashMap2 = gVar2.f1982b;
                String str2 = this.f1974b;
                Integer num2 = (Integer) hashMap2.get(str2);
                C0304a aVar2 = this.f1975c;
                if (num2 != null) {
                    gVar2.f1984d.add(str2);
                    try {
                        gVar2.b(num2.intValue(), aVar2, obj);
                        return;
                    } catch (Exception e3) {
                        gVar2.f1984d.remove(str2);
                        throw e3;
                    }
                } else {
                    throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + aVar2 + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                }
        }
    }

    public void b() {
        this.f1976d.f(this.f1974b);
    }
}
