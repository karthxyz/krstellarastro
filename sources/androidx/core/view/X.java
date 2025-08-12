package androidx.core.view;

import D0.j;
import android.view.ContentInfo;
import android.view.OnReceiveContentListener;
import android.view.View;
import java.util.Objects;

public abstract class X {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static C0151f b(View view, C0151f fVar) {
        ContentInfo j2 = fVar.f2927a.j();
        Objects.requireNonNull(j2);
        ContentInfo h2 = j.h(j2);
        ContentInfo performReceiveContent = view.performReceiveContent(h2);
        if (performReceiveContent == null) {
            return null;
        }
        if (performReceiveContent == h2) {
            return fVar;
        }
        return new C0151f(new C.j(performReceiveContent));
    }

    public static void c(View view, String[] strArr, C0180y yVar) {
        if (yVar == null) {
            view.setOnReceiveContentListener(strArr, (OnReceiveContentListener) null);
        } else {
            view.setOnReceiveContentListener(strArr, new Y(yVar));
        }
    }
}
