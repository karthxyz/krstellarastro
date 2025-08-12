package b0;

import C0.m;
import androidx.lifecycle.A;
import androidx.lifecycle.C0225t;
import androidx.lifecycle.X;
import androidx.lifecycle.Y;
import c0.C0301e;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.common.math.a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p.C0385l;

/* renamed from: b0.f  reason: case insensitive filesystem */
public final class C0294f extends C0290b {

    /* renamed from: a  reason: collision with root package name */
    public final C0225t f4099a;

    /* renamed from: b  reason: collision with root package name */
    public final C0293e f4100b;

    public C0294f(C0225t tVar, Y y2) {
        this.f4099a = tVar;
        m mVar = new m(y2, (X) C0293e.f4096f);
        Class<C0293e> cls = C0293e.class;
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            this.f4100b = (C0293e) mVar.K("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName), cls);
            return;
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public final void b(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        boolean z2;
        C0293e eVar = this.f4100b;
        if (eVar.f4097d.f5285f > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String str2 = str + "    ";
            int i2 = 0;
            while (true) {
                C0385l lVar = eVar.f4097d;
                if (i2 < lVar.f5285f) {
                    C0291c cVar = (C0291c) lVar.f5284d[i2];
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(eVar.f4097d.f5283c[i2]);
                    printWriter.print(": ");
                    printWriter.println(cVar.toString());
                    printWriter.print(str2);
                    printWriter.print("mId=");
                    printWriter.print(cVar.f4088l);
                    printWriter.print(" mArgs=");
                    printWriter.println(cVar.f4089m);
                    printWriter.print(str2);
                    printWriter.print("mLoader=");
                    printWriter.println(cVar.n);
                    cVar.n.dump(a.g(str2, "  "), fileDescriptor, printWriter, strArr);
                    if (cVar.f4091p != null) {
                        printWriter.print(str2);
                        printWriter.print("mCallbacks=");
                        printWriter.println(cVar.f4091p);
                        C0292d dVar = cVar.f4091p;
                        dVar.getClass();
                        printWriter.print(str2 + "  ");
                        printWriter.print("mDeliveredData=");
                        printWriter.println(dVar.f4095f);
                    }
                    printWriter.print(str2);
                    printWriter.print("mData=");
                    C0301e eVar2 = cVar.n;
                    Object obj = cVar.f3397e;
                    if (obj == A.f3392k) {
                        obj = null;
                    }
                    printWriter.println(eVar2.dataToString(obj));
                    printWriter.print(str2);
                    printWriter.print("mStarted=");
                    if (cVar.f3395c > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    printWriter.println(z2);
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(UserVerificationMethods.USER_VERIFY_PATTERN);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Class<?> cls = this.f4099a.getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append("}}");
        return sb.toString();
    }
}
