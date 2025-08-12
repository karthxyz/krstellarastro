package C0;

import E.a;
import H0.C0003b;
import H0.G1;
import H0.H1;
import K.f;
import K1.C0512d;
import U.b;
import a.C0073a;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Typeface;
import android.util.Log;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.view.menu.D;
import androidx.appcompat.view.menu.o;
import androidx.appcompat.view.menu.v;
import androidx.core.view.C0144b0;
import androidx.emoji2.text.u;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import androidx.work.impl.WorkDatabase;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import f1.g;
import g0.r;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;
import k.C0354a;
import k.C0355b;
import k.C0359f;
import p.C0384k;
import s0.e;
import s0.j;

public final class i implements C0354a {

    /* renamed from: c  reason: collision with root package name */
    public Object f137c;

    /* renamed from: d  reason: collision with root package name */
    public Object f138d;

    /* renamed from: f  reason: collision with root package name */
    public Object f139f;
    public Object g;

    /* JADX WARNING: type inference failed for: r4v1, types: [java.lang.Object, H0.G1] */
    public i(Context context, boolean[] zArr, int[] iArr, String[] strArr, double[] dArr) {
        this.f137c = new C0003b(context);
        ? obj = new Object();
        this.f138d = obj;
        this.f139f = new Object();
        m mVar = new m(context);
        this.g = mVar;
        obj.f436e = mVar.Q("IS_VARAHAMIHIRA_ASHTAKAVARGA");
        double[] dArr2 = new double[dArr.length];
        obj.f433b = dArr2;
        System.arraycopy(dArr, 0, dArr2, 0, dArr.length);
        int[] iArr2 = new int[iArr.length];
        obj.f432a = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        String[] strArr2 = new String[strArr.length];
        obj.f434c = strArr2;
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        obj.f435d = new boolean[]{false, false, false, false, false, false, false, false};
        int[] iArr3 = {0, 0, 8, 12, 11, 8, 16};
        int[] iArr4 = {0, 12, 17, 14, 11, 8, 16};
        for (int i2 = 1; i2 < 7; i2++) {
            boolean z2 = zArr[i2];
            C0003b bVar = (C0003b) this.f137c;
            if (z2) {
                double[] dArr3 = obj.f433b;
                Objects.requireNonNull(bVar);
                if (Math.abs(dArr3[0] - obj.f433b[i2]) <= ((double) iArr3[i2])) {
                    obj.f435d[i2] = true;
                }
            } else {
                double[] dArr4 = obj.f433b;
                Objects.requireNonNull(bVar);
                if (Math.abs(dArr4[0] - obj.f433b[i2]) <= ((double) iArr4[i2])) {
                    obj.f435d[i2] = true;
                }
            }
        }
    }

    public static int[] i(String[] strArr) {
        int[] iArr = new int[strArr.length];
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (strArr[i2].trim().isEmpty()) {
                iArr[i2] = 0;
            } else {
                iArr[i2] = strArr[i2].trim().split(" ").length;
            }
        }
        return iArr;
    }

    public static void o(int[] iArr, int[] iArr2) {
        for (int i2 = 0; i2 < iArr.length; i2++) {
            iArr2[i2] = iArr2[i2] + iArr[i2];
        }
    }

    public boolean a(C0355b bVar, MenuItem menuItem) {
        return ((ActionMode.Callback) this.f137c).onActionItemClicked(g(bVar), new v((Context) this.f138d, (a) menuItem));
    }

    public void b(int i2) {
        int i3;
        int i4 = i2;
        C0003b bVar = (C0003b) this.f137c;
        Objects.requireNonNull(bVar);
        int i5 = 9;
        int i6 = 0;
        int i7 = 1;
        int i8 = 7;
        int[] iArr = {0, 1, 2, 3, 4, 5, 6, 9, 7};
        String[] strArr = new String[10];
        String[] strArr2 = new String[8];
        G1 g12 = (G1) this.f138d;
        System.arraycopy(g12.f434c, 0, strArr2, 0, 7);
        strArr2[7] = g12.f434c[9];
        if (g12.f436e) {
            String[][] strArr3 = bVar.f712D;
            System.arraycopy(strArr3[i4], 0, strArr, 0, strArr3.length);
        } else {
            String[][] strArr4 = bVar.f711C;
            System.arraycopy(strArr4[i4], 0, strArr, 0, strArr4.length);
        }
        String[] strArr5 = {"", "", "", "", "", "", "", "", "", "", "", ""};
        int i9 = 0;
        while (i9 < i5) {
            int i10 = iArr[i9];
            if (i10 != i8) {
                char[] charArray = strArr[i10].toCharArray();
                int length = charArray.length;
                int[] iArr2 = new int[length];
                int length2 = charArray.length;
                int i11 = i6;
                int i12 = i11;
                while (i11 < length2) {
                    iArr2[i12] = charArray[i11] - '0';
                    i11 += i7;
                    i12++;
                }
                int i13 = g12.f432a[iArr[i9]];
                int i14 = i6;
                while (i14 < length) {
                    if (iArr2[i14] == i7) {
                        int j2 = A.a.j(i13, i14, (m) this.g, 12);
                        if (strArr5[j2].equals("")) {
                            strArr5[j2] = strArr2[i9];
                        } else {
                            strArr5[j2] = strArr5[j2] + " " + strArr2[i9];
                            i3 = 1;
                            i14 += i3;
                            i7 = i3;
                        }
                    }
                    i3 = i7;
                    i14 += i3;
                    i7 = i3;
                }
            }
            int i15 = i7;
            i9 += i15;
            i7 = i15;
            i5 = 9;
            i6 = 0;
            i8 = 7;
        }
        int i16 = i7;
        H1 h12 = (H1) this.f139f;
        if (i4 == 0) {
            System.arraycopy(strArr5, 0, h12.f454a, 0, 12);
        } else if (i4 == i16) {
            System.arraycopy(strArr5, 0, h12.f455b, 0, 12);
        } else if (i4 == 2) {
            System.arraycopy(strArr5, 0, h12.f456c, 0, 12);
        } else if (i4 == 3) {
            System.arraycopy(strArr5, 0, h12.f457d, 0, 12);
        } else if (i4 == 4) {
            System.arraycopy(strArr5, 0, h12.f458e, 0, 12);
        } else if (i4 == 5) {
            System.arraycopy(strArr5, 0, h12.f459f, 0, 12);
        } else if (i4 == 6) {
            System.arraycopy(strArr5, 0, h12.g, 0, 12);
        } else if (i4 == 9) {
            System.arraycopy(strArr5, 0, h12.f460h, 0, 12);
        } else if (i4 == 7) {
            System.arraycopy(strArr5, 0, h12.f461i, 0, 12);
        }
    }

    public boolean c(C0355b bVar, o oVar) {
        C0359f g2 = g(bVar);
        C0384k kVar = (C0384k) this.g;
        Menu menu = (Menu) kVar.get(oVar);
        if (menu == null) {
            menu = new D((Context) this.f138d, oVar);
            kVar.put(oVar, menu);
        }
        return ((ActionMode.Callback) this.f137c).onPrepareActionMode(g2, menu);
    }

    public void d(Runnable runnable) {
        ((D0.o) this.f137c).execute(runnable);
    }

    public boolean e(C0355b bVar, o oVar) {
        C0359f g2 = g(bVar);
        C0384k kVar = (C0384k) this.g;
        Menu menu = (Menu) kVar.get(oVar);
        if (menu == null) {
            menu = new D((Context) this.f138d, oVar);
            kVar.put(oVar, menu);
        }
        return ((ActionMode.Callback) this.f137c).onCreateActionMode(g2, menu);
    }

    public void f(C0355b bVar) {
        ((ActionMode.Callback) this.f137c).onDestroyActionMode(g(bVar));
    }

    public C0359f g(C0355b bVar) {
        ArrayList arrayList = (ArrayList) this.f139f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0359f fVar = (C0359f) arrayList.get(i2);
            if (fVar != null && fVar.f5132b == bVar) {
                return fVar;
            }
        }
        C0359f fVar2 = new C0359f((Context) this.f138d, bVar);
        arrayList.add(fVar2);
        return fVar2;
    }

    public int[] h(int i2) {
        Objects.requireNonNull((C0003b) this.f137c);
        H1 h12 = (H1) this.f139f;
        if (i2 == 0) {
            j(0);
            return i(h12.f454a);
        } else if (i2 == 1) {
            j(1);
            return i(h12.f455b);
        } else if (i2 == 2) {
            j(2);
            return i(h12.f456c);
        } else if (i2 == 3) {
            j(3);
            return i(h12.f457d);
        } else if (i2 == 4) {
            j(4);
            return i(h12.f458e);
        } else if (i2 == 5) {
            j(5);
            return i(h12.f459f);
        } else if (i2 == 6) {
            j(6);
            return i(h12.g);
        } else if (i2 == 9) {
            j(9);
            return i(h12.f460h);
        } else if (i2 == 7) {
            j(7);
            return i(h12.f461i);
        } else {
            Log.d("JJ", "ashtakavargaCalculation: getBAV: " + i2 + " value did not match with any");
            return null;
        }
    }

    public String[] j(int i2) {
        Objects.requireNonNull((C0003b) this.f137c);
        H1 h12 = (H1) this.f139f;
        if (i2 == 0) {
            if (h12.f454a == null) {
                h12.f454a = new String[12];
                b(0);
            }
            return h12.f454a;
        } else if (i2 == 1) {
            if (h12.f455b == null) {
                h12.f455b = new String[12];
                b(1);
            }
            return h12.f455b;
        } else if (i2 == 2) {
            if (h12.f456c == null) {
                h12.f456c = new String[12];
                b(2);
            }
            return h12.f456c;
        } else if (i2 == 3) {
            if (h12.f457d == null) {
                h12.f457d = new String[12];
                b(3);
            }
            return h12.f457d;
        } else if (i2 == 4) {
            if (h12.f458e == null) {
                h12.f458e = new String[12];
                b(4);
            }
            return h12.f458e;
        } else if (i2 == 5) {
            if (h12.f459f == null) {
                h12.f459f = new String[12];
                b(5);
            }
            return h12.f459f;
        } else if (i2 == 6) {
            if (h12.g == null) {
                h12.g = new String[12];
                b(6);
            }
            return h12.g;
        } else if (i2 == 9) {
            if (h12.f460h == null) {
                h12.f460h = new String[12];
                b(9);
            }
            return h12.f460h;
        } else if (i2 == 7) {
            if (h12.f461i == null) {
                h12.f461i = new String[12];
                b(7);
            }
            return h12.f461i;
        } else {
            Log.d("JJ", "ashtakavargaCalculation: getPAV: " + i2 + " value did not match with any");
            return null;
        }
    }

    public int[] k() {
        H1 h12 = (H1) this.f139f;
        h12.f462j = new int[12];
        Objects.requireNonNull((C0003b) this.f137c);
        int[] h2 = h(0);
        o(h(1), h2);
        o(h(2), h2);
        o(h(3), h2);
        o(h(4), h2);
        o(h(5), h2);
        o(h(6), h2);
        System.arraycopy(h2, 0, h12.f462j, 0, h2.length);
        return h12.f462j;
    }

    public g l(j jVar) {
        g gVar;
        g.e(jVar, "id");
        r b3 = r.b(2, "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?");
        b3.c(1, jVar.f140a);
        b3.i(2, (long) jVar.f141b);
        WorkDatabase workDatabase = (WorkDatabase) this.f137c;
        workDatabase.b();
        Cursor v2 = C0073a.v(workDatabase, b3);
        try {
            int m2 = C0512d.m(v2, "work_spec_id");
            int m3 = C0512d.m(v2, "generation");
            int m4 = C0512d.m(v2, "system_id");
            if (v2.moveToFirst()) {
                gVar = new g(v2.getString(m2), v2.getInt(m3), v2.getInt(m4));
            } else {
                gVar = null;
            }
            return gVar;
        } finally {
            v2.close();
            b3.release();
        }
    }

    public void m(g gVar) {
        WorkDatabase workDatabase = (WorkDatabase) this.f137c;
        workDatabase.b();
        workDatabase.c();
        try {
            ((b) this.f138d).h(gVar);
            workDatabase.o();
        } finally {
            workDatabase.k();
        }
    }

    public void n(RecyclerView recyclerView) {
        WeakHashMap weakHashMap = C0144b0.f2916a;
        recyclerView.setImportantForAccessibility(2);
        this.f139f = new e(this, 1);
        ViewPager2 viewPager2 = (ViewPager2) this.g;
        if (viewPager2.getImportantForAccessibility() == 0) {
            viewPager2.setImportantForAccessibility(1);
        }
    }

    public void p() {
        int itemCount;
        int i2;
        int i3 = 16908360;
        ViewPager2 viewPager2 = (ViewPager2) this.g;
        C0144b0.l(16908360, viewPager2);
        boolean z2 = false;
        C0144b0.i(0, viewPager2);
        C0144b0.l(16908361, viewPager2);
        C0144b0.i(0, viewPager2);
        C0144b0.l(16908358, viewPager2);
        C0144b0.i(0, viewPager2);
        C0144b0.l(16908359, viewPager2);
        C0144b0.i(0, viewPager2);
        if (viewPager2.getAdapter() != null && (itemCount = viewPager2.getAdapter().getItemCount()) != 0 && viewPager2.f4043z) {
            int orientation = viewPager2.getOrientation();
            j jVar = (j) this.f138d;
            j jVar2 = (j) this.f137c;
            if (orientation == 0) {
                if (viewPager2.f4032o.getLayoutDirection() == 1) {
                    z2 = true;
                }
                if (z2) {
                    i2 = 16908360;
                } else {
                    i2 = 16908361;
                }
                if (z2) {
                    i3 = 16908361;
                }
                if (viewPager2.g < itemCount - 1) {
                    C0144b0.m(viewPager2, new f(i2, (String) null), (String) null, jVar2);
                }
                if (viewPager2.g > 0) {
                    C0144b0.m(viewPager2, new f(i3, (String) null), (String) null, jVar);
                    return;
                }
                return;
            }
            if (viewPager2.g < itemCount - 1) {
                C0144b0.m(viewPager2, new f(16908359, (String) null), (String) null, jVar2);
            }
            if (viewPager2.g > 0) {
                C0144b0.m(viewPager2, new f(16908358, (String) null), (String) null, jVar);
            }
        }
    }

    public i(Typeface typeface, b bVar) {
        int i2;
        int i3;
        this.g = typeface;
        this.f137c = bVar;
        this.f139f = new androidx.emoji2.text.r(UserVerificationMethods.USER_VERIFY_ALL);
        int a3 = bVar.a(6);
        if (a3 != 0) {
            int i4 = a3 + bVar.f1777a;
            i2 = ((ByteBuffer) bVar.f1780d).getInt(((ByteBuffer) bVar.f1780d).getInt(i4) + i4);
        } else {
            i2 = 0;
        }
        this.f138d = new char[(i2 * 2)];
        int a4 = bVar.a(6);
        if (a4 != 0) {
            int i5 = a4 + bVar.f1777a;
            i3 = ((ByteBuffer) bVar.f1780d).getInt(((ByteBuffer) bVar.f1780d).getInt(i5) + i5);
        } else {
            i3 = 0;
        }
        for (int i6 = 0; i6 < i3; i6++) {
            u uVar = new u(this, i6);
            U.a c3 = uVar.c();
            int a5 = c3.a(4);
            Character.toChars(a5 != 0 ? ((ByteBuffer) c3.f1780d).getInt(a5 + c3.f1777a) : 0, (char[]) this.f138d, i6 * 2);
            C0073a.e("invalid metadata codepoint length", uVar.b() > 0);
            ((androidx.emoji2.text.r) this.f139f).a(uVar, 0, uVar.b() - 1);
        }
    }
}
