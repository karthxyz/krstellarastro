package androidx.core.view;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.google.common.math.a;
import com.guruvashishta.brahmaved.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* renamed from: androidx.core.view.a0  reason: case insensitive filesystem */
public final class C0142a0 {

    /* renamed from: d  reason: collision with root package name */
    public static final ArrayList f2912d = new ArrayList();

    /* renamed from: a  reason: collision with root package name */
    public WeakHashMap f2913a;

    /* renamed from: b  reason: collision with root package name */
    public SparseArray f2914b;

    /* renamed from: c  reason: collision with root package name */
    public WeakReference f2915c;

    public final View a(View view) {
        int size;
        WeakHashMap weakHashMap = this.f2913a;
        if (weakHashMap != null && weakHashMap.containsKey(view)) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View a3 = a(viewGroup.getChildAt(childCount));
                    if (a3 != null) {
                        return a3;
                    }
                }
            }
            ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
            if (arrayList != null && arrayList.size() - 1 >= 0) {
                a.n(arrayList.get(size));
                throw null;
            }
        }
        return null;
    }
}
