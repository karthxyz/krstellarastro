package androidx.recyclerview.widget;

import K.l;
import K.o;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.C0143b;
import java.util.WeakHashMap;

public final class p0 extends C0143b {

    /* renamed from: a  reason: collision with root package name */
    public final q0 f3696a;

    /* renamed from: b  reason: collision with root package name */
    public final WeakHashMap f3697b = new WeakHashMap();

    public p0(q0 q0Var) {
        this.f3696a = q0Var;
    }

    public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        C0143b bVar = (C0143b) this.f3697b.get(view);
        return bVar != null ? bVar.dispatchPopulateAccessibilityEvent(view, accessibilityEvent) : super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public final o getAccessibilityNodeProvider(View view) {
        C0143b bVar = (C0143b) this.f3697b.get(view);
        if (bVar != null) {
            return bVar.getAccessibilityNodeProvider(view);
        }
        return super.getAccessibilityNodeProvider(view);
    }

    public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        C0143b bVar = (C0143b) this.f3697b.get(view);
        if (bVar != null) {
            bVar.onInitializeAccessibilityEvent(view, accessibilityEvent);
        } else {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        }
    }

    public final void onInitializeAccessibilityNodeInfo(View view, l lVar) {
        q0 q0Var = this.f3696a;
        if (!q0Var.shouldIgnore() && q0Var.mRecyclerView.getLayoutManager() != null) {
            q0Var.mRecyclerView.getLayoutManager().onInitializeAccessibilityNodeInfoForItem(view, lVar);
            C0143b bVar = (C0143b) this.f3697b.get(view);
            if (bVar != null) {
                bVar.onInitializeAccessibilityNodeInfo(view, lVar);
                return;
            }
        }
        super.onInitializeAccessibilityNodeInfo(view, lVar);
    }

    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        C0143b bVar = (C0143b) this.f3697b.get(view);
        if (bVar != null) {
            bVar.onPopulateAccessibilityEvent(view, accessibilityEvent);
        } else {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        }
    }

    public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        C0143b bVar = (C0143b) this.f3697b.get(viewGroup);
        return bVar != null ? bVar.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent) : super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public final boolean performAccessibilityAction(View view, int i2, Bundle bundle) {
        q0 q0Var = this.f3696a;
        if (q0Var.shouldIgnore() || q0Var.mRecyclerView.getLayoutManager() == null) {
            return super.performAccessibilityAction(view, i2, bundle);
        }
        C0143b bVar = (C0143b) this.f3697b.get(view);
        if (bVar != null) {
            if (bVar.performAccessibilityAction(view, i2, bundle)) {
                return true;
            }
        } else if (super.performAccessibilityAction(view, i2, bundle)) {
            return true;
        }
        return q0Var.mRecyclerView.getLayoutManager().performAccessibilityActionForItem(view, i2, bundle);
    }

    public final void sendAccessibilityEvent(View view, int i2) {
        C0143b bVar = (C0143b) this.f3697b.get(view);
        if (bVar != null) {
            bVar.sendAccessibilityEvent(view, i2);
        } else {
            super.sendAccessibilityEvent(view, i2);
        }
    }

    public final void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
        C0143b bVar = (C0143b) this.f3697b.get(view);
        if (bVar != null) {
            bVar.sendAccessibilityEventUnchecked(view, accessibilityEvent);
        } else {
            super.sendAccessibilityEventUnchecked(view, accessibilityEvent);
        }
    }
}
