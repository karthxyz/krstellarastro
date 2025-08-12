package T1;

import W0.h;
import a0.C0076c;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.text.Spannable;
import android.util.Log;
import androidx.appcompat.view.menu.o;
import androidx.appcompat.view.menu.z;
import androidx.customview.widget.c;
import androidx.customview.widget.d;
import androidx.fragment.app.a0;
import androidx.lifecycle.U;
import androidx.lifecycle.X;
import b0.C0293e;
import e0.e;
import k0.C0367a;
import k0.b;
import org.mortbay.jetty.handler.a;
import v1.j;

public class g implements j, z, c, d, X, e, h, b {

    /* renamed from: d  reason: collision with root package name */
    public static g f6055d;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f6056c;

    public /* synthetic */ g(int i2) {
        this.f6056c = i2;
    }

    public static void d(Object obj, String str, Object obj2) {
        if (a2.b.e()) {
            StringBuffer stringBuffer = new StringBuffer("Container ");
            stringBuffer.append(obj);
            stringBuffer.append(" + ");
            stringBuffer.append(obj2);
            stringBuffer.append(" as ");
            stringBuffer.append(str);
            a2.b.b(stringBuffer.toString());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0049, code lost:
        if (java.lang.Character.isHighSurrogate(r5) != false) goto L_0x004c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0079, code lost:
        if (r11 != false) goto L_0x0070;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0086, code lost:
        if (java.lang.Character.isLowSurrogate(r5) != false) goto L_0x0089;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean f(android.view.inputmethod.InputConnection r7, android.text.Editable r8, int r9, int r10, boolean r11) {
        /*
            r0 = 0
            if (r8 == 0) goto L_0x00f3
            if (r7 != 0) goto L_0x0007
            goto L_0x00f3
        L_0x0007:
            if (r9 < 0) goto L_0x00f3
            if (r10 >= 0) goto L_0x000d
            goto L_0x00f3
        L_0x000d:
            int r1 = android.text.Selection.getSelectionStart(r8)
            int r2 = android.text.Selection.getSelectionEnd(r8)
            r3 = -1
            if (r1 == r3) goto L_0x00f3
            if (r2 == r3) goto L_0x00f3
            if (r1 == r2) goto L_0x001e
            goto L_0x00f3
        L_0x001e:
            r4 = 1
            if (r11 == 0) goto L_0x00a9
            int r9 = java.lang.Math.max(r9, r0)
            int r11 = r8.length()
            if (r1 < 0) goto L_0x0030
            if (r11 >= r1) goto L_0x002e
            goto L_0x0030
        L_0x002e:
            if (r9 >= 0) goto L_0x0032
        L_0x0030:
            r1 = r3
            goto L_0x0061
        L_0x0032:
            r11 = r0
        L_0x0033:
            if (r9 != 0) goto L_0x0036
            goto L_0x0061
        L_0x0036:
            int r1 = r1 + -1
            if (r1 >= 0) goto L_0x003f
            if (r11 == 0) goto L_0x003d
            goto L_0x0030
        L_0x003d:
            r1 = r0
            goto L_0x0061
        L_0x003f:
            char r5 = r8.charAt(r1)
            if (r11 == 0) goto L_0x004f
            boolean r11 = java.lang.Character.isHighSurrogate(r5)
            if (r11 != 0) goto L_0x004c
            goto L_0x0030
        L_0x004c:
            int r9 = r9 + -1
            goto L_0x0032
        L_0x004f:
            boolean r6 = java.lang.Character.isSurrogate(r5)
            if (r6 != 0) goto L_0x0058
            int r9 = r9 + -1
            goto L_0x0033
        L_0x0058:
            boolean r11 = java.lang.Character.isHighSurrogate(r5)
            if (r11 == 0) goto L_0x005f
            goto L_0x0030
        L_0x005f:
            r11 = r4
            goto L_0x0033
        L_0x0061:
            int r9 = java.lang.Math.max(r10, r0)
            int r10 = r8.length()
            if (r2 < 0) goto L_0x0070
            if (r10 >= r2) goto L_0x006e
            goto L_0x0070
        L_0x006e:
            if (r9 >= 0) goto L_0x0072
        L_0x0070:
            r10 = r3
            goto L_0x00a4
        L_0x0072:
            r11 = r0
        L_0x0073:
            if (r9 != 0) goto L_0x0077
            r10 = r2
            goto L_0x00a4
        L_0x0077:
            if (r2 < r10) goto L_0x007c
            if (r11 == 0) goto L_0x00a4
            goto L_0x0070
        L_0x007c:
            char r5 = r8.charAt(r2)
            if (r11 == 0) goto L_0x008e
            boolean r11 = java.lang.Character.isLowSurrogate(r5)
            if (r11 != 0) goto L_0x0089
            goto L_0x0070
        L_0x0089:
            int r9 = r9 + -1
            int r2 = r2 + 1
            goto L_0x0072
        L_0x008e:
            boolean r6 = java.lang.Character.isSurrogate(r5)
            if (r6 != 0) goto L_0x0099
            int r9 = r9 + -1
            int r2 = r2 + 1
            goto L_0x0073
        L_0x0099:
            boolean r11 = java.lang.Character.isLowSurrogate(r5)
            if (r11 == 0) goto L_0x00a0
            goto L_0x0070
        L_0x00a0:
            int r2 = r2 + 1
            r11 = r4
            goto L_0x0073
        L_0x00a4:
            if (r1 == r3) goto L_0x00f3
            if (r10 != r3) goto L_0x00b7
            goto L_0x00f3
        L_0x00a9:
            int r1 = r1 - r9
            int r1 = java.lang.Math.max(r1, r0)
            int r2 = r2 + r10
            int r9 = r8.length()
            int r10 = java.lang.Math.min(r2, r9)
        L_0x00b7:
            java.lang.Class<androidx.emoji2.text.v> r9 = androidx.emoji2.text.v.class
            java.lang.Object[] r9 = r8.getSpans(r1, r10, r9)
            androidx.emoji2.text.v[] r9 = (androidx.emoji2.text.v[]) r9
            if (r9 == 0) goto L_0x00f3
            int r11 = r9.length
            if (r11 <= 0) goto L_0x00f3
            int r11 = r9.length
            r2 = r0
        L_0x00c6:
            if (r2 >= r11) goto L_0x00dd
            r3 = r9[r2]
            int r5 = r8.getSpanStart(r3)
            int r3 = r8.getSpanEnd(r3)
            int r1 = java.lang.Math.min(r5, r1)
            int r10 = java.lang.Math.max(r3, r10)
            int r2 = r2 + 1
            goto L_0x00c6
        L_0x00dd:
            int r9 = java.lang.Math.max(r1, r0)
            int r11 = r8.length()
            int r10 = java.lang.Math.min(r10, r11)
            r7.beginBatchEdit()
            r8.delete(r9, r10)
            r7.endBatchEdit()
            r0 = r4
        L_0x00f3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: T1.g.f(android.view.inputmethod.InputConnection, android.text.Editable, int, int, boolean):boolean");
    }

    public static void l(Object obj, String str, Object obj2) {
        if (a2.b.e()) {
            StringBuffer stringBuffer = new StringBuffer("Container ");
            stringBuffer.append(obj);
            stringBuffer.append(" - ");
            stringBuffer.append(obj2);
            stringBuffer.append(" as ");
            stringBuffer.append(str);
            a2.b.b(stringBuffer.toString());
        }
    }

    public U a(Class cls) {
        switch (this.f6056c) {
            case 14:
                return new a0(true);
            default:
                return new C0293e();
        }
    }

    public k0.c b(C0367a aVar) {
        return new l0.h(aVar.f5177a, aVar.f5178b, aVar.f5179c, aVar.f5180d, aVar.f5181e);
    }

    public boolean c(o oVar) {
        return false;
    }

    public Signature[] e(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    public boolean g(Spannable spannable) {
        return false;
    }

    public void i() {
        switch (this.f6056c) {
            case 17:
                return;
            default:
                Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
                return;
        }
    }

    public void k(int i2, Object obj) {
        String str;
        switch (this.f6056c) {
            case 17:
                return;
            default:
                switch (i2) {
                    case 1:
                        str = "RESULT_INSTALL_SUCCESS";
                        break;
                    case 2:
                        str = "RESULT_ALREADY_INSTALLED";
                        break;
                    case 3:
                        str = "RESULT_UNSUPPORTED_ART_VERSION";
                        break;
                    case 4:
                        str = "RESULT_NOT_WRITABLE";
                        break;
                    case 5:
                        str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                        break;
                    case 6:
                        str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                        break;
                    case 7:
                        str = "RESULT_IO_EXCEPTION";
                        break;
                    case 8:
                        str = "RESULT_PARSE_EXCEPTION";
                        break;
                    case 10:
                        str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                        break;
                    case 11:
                        str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                        break;
                    default:
                        str = "";
                        break;
                }
                if (i2 == 6 || i2 == 7 || i2 == 8) {
                    Log.e("ProfileInstaller", str, (Throwable) obj);
                    return;
                } else {
                    Log.d("ProfileInstaller", str);
                    return;
                }
        }
    }

    public synchronized void m(Object obj, a aVar, Object obj2) {
        if (aVar != null) {
            try {
                if (!aVar.equals(obj2)) {
                    l(obj, "handler", aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj2 != null && !obj2.equals(aVar)) {
            d(obj, "handler", obj2);
        }
    }

    public U n(Class cls, C0076c cVar) {
        switch (this.f6056c) {
            case 14:
                return a(cls);
            default:
                return a(cls);
        }
    }

    public synchronized void o(Object obj, Object[] objArr, Object[] objArr2, String str) {
        Object[] objArr3 = null;
        if (objArr2 != null) {
            try {
                Object[] objArr4 = new Object[objArr2.length];
                int length = objArr2.length;
                while (true) {
                    int i2 = length - 1;
                    if (length <= 0) {
                        break;
                    }
                    if (objArr != null) {
                        int length2 = objArr.length;
                        boolean z2 = true;
                        while (true) {
                            int i3 = length2 - 1;
                            if (length2 <= 0) {
                                break;
                            }
                            Object obj2 = objArr2[i2];
                            if (obj2 != null && obj2.equals(objArr[i3])) {
                                objArr[i3] = null;
                                z2 = false;
                            }
                            length2 = i3;
                        }
                        if (!z2) {
                            length = i2;
                        }
                    }
                    objArr4[i2] = objArr2[i2];
                    length = i2;
                }
                objArr3 = objArr4;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (objArr != null) {
            int length3 = objArr.length;
            while (true) {
                int i4 = length3 - 1;
                if (length3 <= 0) {
                    break;
                }
                Object obj3 = objArr[i4];
                if (obj3 != null) {
                    l(obj, str, obj3);
                }
                length3 = i4;
            }
        }
        if (objArr3 != null) {
            for (Object obj4 : objArr3) {
                if (obj4 != null) {
                    d(obj, str, obj4);
                }
            }
        }
    }

    private final void h() {
    }

    private final void j(int i2, Object obj) {
    }

    public void onCloseMenu(o oVar, boolean z2) {
    }
}
