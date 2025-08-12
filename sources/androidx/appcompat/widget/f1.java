package androidx.appcompat.widget;

import android.util.Property;

public final class f1 extends Property {
    public final Object get(Object obj) {
        return Float.valueOf(((h1) obj).mThumbPosition);
    }

    public final void set(Object obj, Object obj2) {
        ((h1) obj).setThumbPosition(((Float) obj2).floatValue());
    }
}
