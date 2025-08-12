package H0;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.ViewGroup;
import androidx.fragment.app.C0182a;
import androidx.fragment.app.C0206z;
import androidx.fragment.app.Fragment;
import com.guruvashishta.brahmaved.MuhurthaTab;
import java.util.ArrayList;
import q0.C0388a;

public final class X extends C0388a {

    /* renamed from: b  reason: collision with root package name */
    public final androidx.fragment.app.X f641b;

    /* renamed from: c  reason: collision with root package name */
    public C0182a f642c = null;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f643d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public final ArrayList f644e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    public Fragment f645f = null;
    public boolean g;

    /* renamed from: h  reason: collision with root package name */
    public final int f646h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ MuhurthaTab f647i;

    public X(MuhurthaTab muhurthaTab, androidx.fragment.app.X x2, int i2) {
        this.f647i = muhurthaTab;
        this.f641b = x2;
        this.f646h = i2;
    }

    public final void a(Fragment fragment, int i2) {
        ArrayList arrayList;
        C0206z zVar;
        C0182a aVar = this.f642c;
        androidx.fragment.app.X x2 = this.f641b;
        if (aVar == null) {
            x2.getClass();
            this.f642c = new C0182a(x2);
        }
        while (true) {
            arrayList = this.f643d;
            if (arrayList.size() > i2) {
                break;
            }
            arrayList.add((Object) null);
        }
        if (fragment.isAdded()) {
            zVar = x2.V(fragment);
        } else {
            zVar = null;
        }
        arrayList.set(i2, zVar);
        this.f644e.set(i2, (Object) null);
        this.f642c.h(fragment);
        if (fragment.equals(this.f645f)) {
            this.f645f = null;
        }
    }

    /* JADX INFO: finally extract failed */
    public final void b() {
        C0182a aVar = this.f642c;
        if (aVar != null) {
            if (!this.g) {
                try {
                    this.g = true;
                    if (!aVar.g) {
                        aVar.f3228p.y(aVar, true);
                        this.g = false;
                    } else {
                        throw new IllegalStateException("This transaction is already being added to the back stack");
                    }
                } catch (Throwable th) {
                    this.g = false;
                    throw th;
                }
            }
            this.f642c = null;
        }
    }

    public final void c(Parcelable parcelable, ClassLoader classLoader) {
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            Parcelable[] parcelableArray = bundle.getParcelableArray("states");
            ArrayList arrayList = this.f643d;
            arrayList.clear();
            ArrayList arrayList2 = this.f644e;
            arrayList2.clear();
            if (parcelableArray != null) {
                for (Parcelable parcelable2 : parcelableArray) {
                    arrayList.add((C0206z) parcelable2);
                }
            }
            for (String str : bundle.keySet()) {
                if (str.startsWith("f")) {
                    int parseInt = Integer.parseInt(str.substring(1));
                    Fragment C2 = this.f641b.C(bundle, str);
                    if (C2 != null) {
                        while (arrayList2.size() <= parseInt) {
                            arrayList2.add((Object) null);
                        }
                        C2.setMenuVisibility(false);
                        arrayList2.set(parseInt, C2);
                    } else {
                        Log.w("FragmentStatePagerAdapt", "Bad fragment at key ".concat(str));
                    }
                }
            }
        }
    }

    public final void e(ViewGroup viewGroup) {
        if (viewGroup.getId() == -1) {
            throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
        }
    }

    public final Bundle f() {
        Bundle bundle = new Bundle();
        MuhurthaTab muhurthaTab = this.f647i;
        bundle.putInt("day", muhurthaTab.f4483i.f670a);
        bundle.putInt("month", muhurthaTab.f4483i.f671b);
        bundle.putInt("year", muhurthaTab.f4483i.f672c);
        bundle.putInt("hour", muhurthaTab.f4483i.f673d);
        bundle.putInt("minute", muhurthaTab.f4483i.f674e);
        muhurthaTab.f4483i.getClass();
        bundle.putInt("second", 0);
        bundle.putDouble("placeLongitude", muhurthaTab.f4483i.f675f);
        bundle.putDouble("placeLatitude", muhurthaTab.f4483i.g);
        bundle.putDouble("timezone", muhurthaTab.f4483i.f676h);
        bundle.putDouble("dst", muhurthaTab.f4483i.f677i);
        return bundle;
    }
}
