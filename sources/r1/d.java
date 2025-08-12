package R1;

import B1.C0492a;
import L1.C0513a;

public class d extends e {

    /* renamed from: c  reason: collision with root package name */
    public static final String[] f6049c = {"EEE, dd MMM yyyy HH:mm:ss zzz", "EEE, dd-MMM-yy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy", "EEE, dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MMM-yyyy HH-mm-ss z", "EEE, dd MMM yy HH:mm:ss z", "EEE dd-MMM-yyyy HH:mm:ss z", "EEE dd MMM yyyy HH:mm:ss z", "EEE dd-MMM-yyyy HH-mm-ss z", "EEE dd-MMM-yy HH:mm:ss z", "EEE dd MMM yy HH:mm:ss z", "EEE,dd-MMM-yy HH:mm:ss z", "EEE,dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MM-yyyy HH:mm:ss z"};

    /* renamed from: d  reason: collision with root package name */
    public static final String[] f6050d = {"EEE, dd MMM yyyy HH:mm:ss zzz", "EEE, dd-MMM-yy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy"};

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f6051b = 0;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public d(int r11, java.lang.String[] r12) {
        /*
            r10 = this;
            r0 = 3
            r1 = 16
            r2 = 4
            r3 = 2
            r4 = 0
            r10.f6051b = r4
            R1.b r5 = new R1.b
            r5.<init>((int) r2)
            B1.a r6 = new B1.a
            r7 = 15
            r6.<init>((int) r7, (boolean) r4)
            if (r11 != r3) goto L_0x001c
            R1.c r11 = new R1.c
            r11.<init>((int) r1, (boolean) r4)
            goto L_0x0021
        L_0x001c:
            B1.a r11 = new B1.a
            r11.<init>((int) r1, (boolean) r4)
        L_0x0021:
            R1.b r1 = new R1.b
            r1.<init>((int) r3)
            R1.b r7 = new R1.b
            r7.<init>((int) r0)
            R1.b r8 = new R1.b
            r8.<init>((int) r4)
            R1.b r9 = new R1.b
            if (r12 == 0) goto L_0x003b
            java.lang.Object r12 = r12.clone()
            java.lang.String[] r12 = (java.lang.String[]) r12
            goto L_0x003d
        L_0x003b:
            java.lang.String[] r12 = f6049c
        L_0x003d:
            r9.<init>((java.lang.String[]) r12)
            r12 = 7
            L1.a[] r12 = new L1.C0513a[r12]
            r12[r4] = r5
            r4 = 1
            r12[r4] = r6
            r12[r3] = r11
            r12[r0] = r1
            r12[r2] = r7
            r11 = 5
            r12[r11] = r8
            r11 = 6
            r12[r11] = r9
            r10.<init>(r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: R1.d.<init>(int, java.lang.String[]):void");
    }

    public String toString() {
        switch (this.f6051b) {
            case 0:
                return "compatibility";
            case 1:
                return "rfc2109";
            default:
                return "netscape";
        }
    }

    public d(boolean z2, C0513a[] aVarArr) {
        super(aVarArr);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(boolean z2, String[] strArr) {
        super(new b(5), new C0492a(16, false), new C0492a(22, false), new b(2), new b(3), new b(0), new b(strArr != null ? (String[]) strArr.clone() : f6050d));
    }

    public /* synthetic */ d(C0513a[] aVarArr) {
        super(aVarArr);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(String[] strArr) {
        super(new C0492a(16, false), new C0492a(15, false), new b(3), new b(0), new b(strArr != null ? (String[]) strArr.clone() : new String[]{"EEE, dd-MMM-yy HH:mm:ss z"}));
    }
}
