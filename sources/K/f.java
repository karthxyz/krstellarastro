package K;

import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.gms.drive.ExecutionOptions;
import com.google.android.gms.drive.MetadataChangeSet;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.api.client.googleapis.media.MediaHttpUploader;

public final class f {

    /* renamed from: e  reason: collision with root package name */
    public static final f f1670e = new f(16, (String) null);

    /* renamed from: f  reason: collision with root package name */
    public static final f f1671f = new f(4096, (String) null);
    public static final f g = new f(8192, (String) null);

    /* renamed from: h  reason: collision with root package name */
    public static final f f1672h = new f((int) MediaHttpUploader.MINIMUM_CHUNK_SIZE, (String) null);

    /* renamed from: i  reason: collision with root package name */
    public static final f f1673i = new f(524288, (String) null);

    /* renamed from: j  reason: collision with root package name */
    public static final f f1674j = new f(1048576, (String) null);

    /* renamed from: k  reason: collision with root package name */
    public static final f f1675k = new f(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, 16908343, (String) null, (x) null, t.class);

    /* renamed from: l  reason: collision with root package name */
    public static final f f1676l = new f(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, 16908344, (String) null, (x) null, (Class) null);

    /* renamed from: m  reason: collision with root package name */
    public static final f f1677m = new f(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, 16908346, (String) null, (x) null, (Class) null);
    public static final f n;

    /* renamed from: o  reason: collision with root package name */
    public static final f f1678o;

    /* renamed from: a  reason: collision with root package name */
    public final Object f1679a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1680b;

    /* renamed from: c  reason: collision with root package name */
    public final Class f1681c;

    /* renamed from: d  reason: collision with root package name */
    public final x f1682d;

    static {
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction2;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction3;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction4;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction5;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction6;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction7;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction8;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction9;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction10;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction11;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction12;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction13;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction14;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction15 = null;
        new f(1, (String) null);
        new f(2, (String) null);
        new f(4, (String) null);
        new f(8, (String) null);
        new f(32, (String) null);
        new f(64, (String) null);
        new f((int) UserVerificationMethods.USER_VERIFY_PATTERN, (String) null);
        Class<q> cls = q.class;
        new f((Class) cls, 256);
        new f((Class) cls, (int) UserVerificationMethods.USER_VERIFY_NONE);
        Class<r> cls2 = r.class;
        new f((Class) cls2, (int) UserVerificationMethods.USER_VERIFY_ALL);
        new f((Class) cls2, 2048);
        new f(16384, (String) null);
        new f(32768, (String) null);
        new f((int) ExecutionOptions.MAX_TRACKING_TAG_STRING_LENGTH, (String) null);
        new f(v.class, (int) MetadataChangeSet.INDEXABLE_TEXT_SIZE_LIMIT_BYTES);
        new f(w.class, 2097152);
        int i2 = Build.VERSION.SDK_INT;
        new f(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, 16908342, (String) null, (x) null, (Class) null);
        new f(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, 16908345, (String) null, (x) null, (Class) null);
        new f(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, 16908347, (String) null, (x) null, (Class) null);
        if (i2 >= 29) {
            accessibilityAction = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP;
        } else {
            accessibilityAction = null;
        }
        new f(accessibilityAction, 16908358, (String) null, (x) null, (Class) null);
        if (i2 >= 29) {
            accessibilityAction2 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN;
        } else {
            accessibilityAction2 = null;
        }
        new f(accessibilityAction2, 16908359, (String) null, (x) null, (Class) null);
        if (i2 >= 29) {
            accessibilityAction3 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT;
        } else {
            accessibilityAction3 = null;
        }
        new f(accessibilityAction3, 16908360, (String) null, (x) null, (Class) null);
        if (i2 >= 29) {
            accessibilityAction4 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT;
        } else {
            accessibilityAction4 = null;
        }
        new f(accessibilityAction4, 16908361, (String) null, (x) null, (Class) null);
        new f(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, 16908348, (String) null, (x) null, (Class) null);
        if (i2 >= 24) {
            accessibilityAction5 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS;
        } else {
            accessibilityAction5 = null;
        }
        n = new f(accessibilityAction5, 16908349, (String) null, (x) null, u.class);
        if (i2 >= 26) {
            accessibilityAction6 = AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW;
        } else {
            accessibilityAction6 = null;
        }
        new f(accessibilityAction6, 16908354, (String) null, (x) null, s.class);
        if (i2 >= 28) {
            accessibilityAction7 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP;
        } else {
            accessibilityAction7 = null;
        }
        new f(accessibilityAction7, 16908356, (String) null, (x) null, (Class) null);
        if (i2 >= 28) {
            accessibilityAction8 = AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP;
        } else {
            accessibilityAction8 = null;
        }
        new f(accessibilityAction8, 16908357, (String) null, (x) null, (Class) null);
        if (i2 >= 30) {
            accessibilityAction9 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD;
        } else {
            accessibilityAction9 = null;
        }
        new f(accessibilityAction9, 16908362, (String) null, (x) null, (Class) null);
        if (i2 >= 30) {
            accessibilityAction10 = AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER;
        } else {
            accessibilityAction10 = null;
        }
        new f(accessibilityAction10, 16908372, (String) null, (x) null, (Class) null);
        if (i2 >= 32) {
            accessibilityAction11 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START;
        } else {
            accessibilityAction11 = null;
        }
        new f(accessibilityAction11, 16908373, (String) null, (x) null, (Class) null);
        if (i2 >= 32) {
            accessibilityAction12 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP;
        } else {
            accessibilityAction12 = null;
        }
        new f(accessibilityAction12, 16908374, (String) null, (x) null, (Class) null);
        if (i2 >= 32) {
            accessibilityAction13 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL;
        } else {
            accessibilityAction13 = null;
        }
        new f(accessibilityAction13, 16908375, (String) null, (x) null, (Class) null);
        if (i2 >= 33) {
            accessibilityAction14 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS;
        } else {
            accessibilityAction14 = null;
        }
        new f(accessibilityAction14, 16908376, (String) null, (x) null, (Class) null);
        if (i2 >= 34) {
            accessibilityAction15 = i.a();
        }
        f1678o = new f(accessibilityAction15, 16908382, (String) null, (x) null, (Class) null);
    }

    public f(int i2, String str) {
        this((Object) null, i2, str, (x) null, (Class) null);
    }

    public final int a() {
        return ((AccessibilityNodeInfo.AccessibilityAction) this.f1679a).getId();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof f)) {
            return false;
        }
        Object obj2 = ((f) obj).f1679a;
        Object obj3 = this.f1679a;
        if (obj3 == null) {
            if (obj2 != null) {
                return false;
            }
            return true;
        } else if (!obj3.equals(obj2)) {
            return false;
        } else {
            return true;
        }
    }

    public final int hashCode() {
        Object obj = this.f1679a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
        String d2 = l.d(this.f1680b);
        if (d2.equals("ACTION_UNKNOWN")) {
            Object obj = this.f1679a;
            if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                d2 = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
            }
        }
        sb.append(d2);
        return sb.toString();
    }

    public f(Class cls, int i2) {
        this((Object) null, i2, (String) null, (x) null, cls);
    }

    public f(Object obj, int i2, String str, x xVar, Class cls) {
        this.f1680b = i2;
        this.f1682d = xVar;
        this.f1679a = obj == null ? new AccessibilityNodeInfo.AccessibilityAction(i2, str) : obj;
        this.f1681c = cls;
    }
}
