package androidx.core.view;

import K.f;
import K.l;
import K.o;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeProvider;
import com.guruvashishta.brahmaved.R;
import java.util.Collections;
import java.util.List;

/* renamed from: androidx.core.view.b  reason: case insensitive filesystem */
public class C0143b {
    private static final View.AccessibilityDelegate DEFAULT_DELEGATE = new View.AccessibilityDelegate();
    private final View.AccessibilityDelegate mBridge;
    private final View.AccessibilityDelegate mOriginalDelegate;

    public C0143b() {
        this(DEFAULT_DELEGATE);
    }

    public static List<f> getActionList(View view) {
        List<f> list = (List) view.getTag(R.id.tag_accessibility_actions);
        return list == null ? Collections.emptyList() : list;
    }

    public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        return this.mOriginalDelegate.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public o getAccessibilityNodeProvider(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.mOriginalDelegate.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new o(accessibilityNodeProvider);
        }
        return null;
    }

    public View.AccessibilityDelegate getBridge() {
        return this.mBridge;
    }

    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.mOriginalDelegate.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void onInitializeAccessibilityNodeInfo(View view, l lVar) {
        this.mOriginalDelegate.onInitializeAccessibilityNodeInfo(view, lVar.f1686a);
    }

    public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.mOriginalDelegate.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.mOriginalDelegate.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* JADX WARNING: type inference failed for: r9v10, types: [java.lang.Object[]] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean performAccessibilityAction(android.view.View r7, int r8, android.os.Bundle r9) {
        /*
            r6 = this;
            java.util.List r0 = getActionList(r7)
            r1 = 0
            r2 = r1
        L_0x0006:
            int r3 = r0.size()
            r4 = 0
            if (r2 >= r3) goto L_0x0046
            java.lang.Object r3 = r0.get(r2)
            K.f r3 = (K.f) r3
            int r5 = r3.a()
            if (r5 != r8) goto L_0x0043
            K.x r0 = r3.f1682d
            if (r0 == 0) goto L_0x0046
            java.lang.Class r2 = r3.f1681c
            if (r2 != 0) goto L_0x0022
            goto L_0x003e
        L_0x0022:
            java.lang.reflect.Constructor r3 = r2.getDeclaredConstructor(r4)     // Catch:{ Exception -> 0x002e }
            java.lang.Object r3 = r3.newInstance(r4)     // Catch:{ Exception -> 0x002e }
            com.google.common.math.a.n(r3)     // Catch:{ Exception -> 0x002e }
            throw r4     // Catch:{ Exception -> 0x002e }
        L_0x002e:
            r3 = move-exception
            java.lang.String r2 = r2.getName()
            java.lang.String r5 = "Failed to execute command with argument class ViewCommandArgument: "
            java.lang.String r2 = r5.concat(r2)
            java.lang.String r5 = "A11yActionCompat"
            android.util.Log.e(r5, r2, r3)
        L_0x003e:
            boolean r0 = r0.perform(r7, r4)
            goto L_0x0047
        L_0x0043:
            int r2 = r2 + 1
            goto L_0x0006
        L_0x0046:
            r0 = r1
        L_0x0047:
            if (r0 != 0) goto L_0x004f
            android.view.View$AccessibilityDelegate r0 = r6.mOriginalDelegate
            boolean r0 = r0.performAccessibilityAction(r7, r8, r9)
        L_0x004f:
            if (r0 != 0) goto L_0x00ad
            r2 = 2131296328(0x7f090048, float:1.821057E38)
            if (r8 != r2) goto L_0x00ad
            if (r9 == 0) goto L_0x00ad
            java.lang.String r8 = "ACCESSIBILITY_CLICKABLE_SPAN_ID"
            r0 = -1
            int r8 = r9.getInt(r8, r0)
            r9 = 2131297665(0x7f090581, float:1.8213281E38)
            java.lang.Object r9 = r7.getTag(r9)
            android.util.SparseArray r9 = (android.util.SparseArray) r9
            if (r9 == 0) goto L_0x00ac
            java.lang.Object r8 = r9.get(r8)
            java.lang.ref.WeakReference r8 = (java.lang.ref.WeakReference) r8
            if (r8 == 0) goto L_0x00ac
            java.lang.Object r8 = r8.get()
            android.text.style.ClickableSpan r8 = (android.text.style.ClickableSpan) r8
            if (r8 == 0) goto L_0x00ac
            android.view.accessibility.AccessibilityNodeInfo r9 = r7.createAccessibilityNodeInfo()
            java.lang.CharSequence r9 = r9.getText()
            boolean r0 = r9 instanceof android.text.Spanned
            if (r0 == 0) goto L_0x0096
            r0 = r9
            android.text.Spanned r0 = (android.text.Spanned) r0
            int r9 = r9.length()
            java.lang.Class<android.text.style.ClickableSpan> r2 = android.text.style.ClickableSpan.class
            java.lang.Object[] r9 = r0.getSpans(r1, r9, r2)
            r4 = r9
            android.text.style.ClickableSpan[] r4 = (android.text.style.ClickableSpan[]) r4
        L_0x0096:
            r9 = r1
        L_0x0097:
            if (r4 == 0) goto L_0x00ac
            int r0 = r4.length
            if (r9 >= r0) goto L_0x00ac
            r0 = r4[r9]
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L_0x00a9
            r8.onClick(r7)
            r1 = 1
            goto L_0x00ac
        L_0x00a9:
            int r9 = r9 + 1
            goto L_0x0097
        L_0x00ac:
            r0 = r1
        L_0x00ad:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.C0143b.performAccessibilityAction(android.view.View, int, android.os.Bundle):boolean");
    }

    public void sendAccessibilityEvent(View view, int i2) {
        this.mOriginalDelegate.sendAccessibilityEvent(view, i2);
    }

    public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
        this.mOriginalDelegate.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public C0143b(View.AccessibilityDelegate accessibilityDelegate) {
        this.mOriginalDelegate = accessibilityDelegate;
        this.mBridge = new C0141a(this);
    }
}
