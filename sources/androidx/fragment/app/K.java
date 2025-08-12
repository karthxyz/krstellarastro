package androidx.fragment.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;

public final class K implements LayoutInflater.Factory2 {

    /* renamed from: c  reason: collision with root package name */
    public final X f3163c;

    public K(X x2) {
        this.f3163c = x2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:49:0x0149  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0157  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0176  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View onCreateView(android.view.View r11, java.lang.String r12, android.content.Context r13, android.util.AttributeSet r14) {
        /*
            r10 = this;
            java.lang.Class<androidx.fragment.app.FragmentContainerView> r0 = androidx.fragment.app.FragmentContainerView.class
            java.lang.String r0 = r0.getName()
            boolean r0 = r0.equals(r12)
            androidx.fragment.app.X r1 = r10.f3163c
            if (r0 == 0) goto L_0x0014
            androidx.fragment.app.FragmentContainerView r11 = new androidx.fragment.app.FragmentContainerView
            r11.<init>(r13, r14, r1)
            return r11
        L_0x0014:
            java.lang.String r0 = "fragment"
            boolean r12 = r0.equals(r12)
            r0 = 0
            if (r12 != 0) goto L_0x001e
            return r0
        L_0x001e:
            java.lang.String r12 = "class"
            java.lang.String r12 = r14.getAttributeValue(r0, r12)
            int[] r2 = W.a.f1840a
            android.content.res.TypedArray r2 = r13.obtainStyledAttributes(r14, r2)
            r3 = 0
            if (r12 != 0) goto L_0x0031
            java.lang.String r12 = r2.getString(r3)
        L_0x0031:
            r4 = 1
            r5 = -1
            int r6 = r2.getResourceId(r4, r5)
            r7 = 2
            java.lang.String r8 = r2.getString(r7)
            r2.recycle()
            if (r12 == 0) goto L_0x01c0
            java.lang.ClassLoader r2 = r13.getClassLoader()
            java.lang.Class r2 = androidx.fragment.app.Q.a(r2, r12)     // Catch:{ ClassNotFoundException -> 0x01c0 }
            java.lang.Class<androidx.fragment.app.Fragment> r9 = androidx.fragment.app.Fragment.class
            boolean r2 = r9.isAssignableFrom(r2)     // Catch:{ ClassNotFoundException -> 0x01c0 }
            if (r2 != 0) goto L_0x0053
            goto L_0x01c0
        L_0x0053:
            if (r11 == 0) goto L_0x0059
            int r3 = r11.getId()
        L_0x0059:
            if (r3 != r5) goto L_0x007e
            if (r6 != r5) goto L_0x007e
            if (r8 == 0) goto L_0x0060
            goto L_0x007e
        L_0x0060:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r14 = r14.getPositionDescription()
            r13.append(r14)
            java.lang.String r14 = ": Must specify unique android:id, android:tag, or have a parent with an id for "
            r13.append(r14)
            r13.append(r12)
            java.lang.String r12 = r13.toString()
            r11.<init>(r12)
            throw r11
        L_0x007e:
            if (r6 == r5) goto L_0x0085
            androidx.fragment.app.Fragment r2 = r1.A(r6)
            goto L_0x0086
        L_0x0085:
            r2 = r0
        L_0x0086:
            if (r2 != 0) goto L_0x008e
            if (r8 == 0) goto L_0x008e
            androidx.fragment.app.Fragment r2 = r1.B(r8)
        L_0x008e:
            if (r2 != 0) goto L_0x0096
            if (r3 == r5) goto L_0x0096
            androidx.fragment.app.Fragment r2 = r1.A(r3)
        L_0x0096:
            java.lang.String r5 = "Fragment "
            java.lang.String r9 = "FragmentManager"
            if (r2 != 0) goto L_0x00ef
            androidx.fragment.app.Q r2 = r1.E()
            r13.getClassLoader()
            androidx.fragment.app.X r13 = r2.f3176a
            androidx.fragment.app.I r13 = r13.f3215u
            android.content.Context r13 = r13.f3159d
            androidx.fragment.app.Fragment r2 = androidx.fragment.app.Fragment.instantiate(r13, r12, r0)
            r2.mFromLayout = r4
            if (r6 == 0) goto L_0x00b3
            r13 = r6
            goto L_0x00b4
        L_0x00b3:
            r13 = r3
        L_0x00b4:
            r2.mFragmentId = r13
            r2.mContainerId = r3
            r2.mTag = r8
            r2.mInLayout = r4
            r2.mFragmentManager = r1
            androidx.fragment.app.I r13 = r1.f3215u
            r2.mHost = r13
            android.content.Context r13 = r13.f3159d
            android.os.Bundle r0 = r2.mSavedFragmentState
            r2.onInflate((android.content.Context) r13, (android.util.AttributeSet) r14, (android.os.Bundle) r0)
            androidx.fragment.app.e0 r13 = r1.a(r2)
            boolean r14 = android.util.Log.isLoggable(r9, r7)
            if (r14 == 0) goto L_0x0119
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>(r5)
            r14.append(r2)
            java.lang.String r0 = " has been inflated via the <fragment> tag: id=0x"
        L_0x00dd:
            r14.append(r0)
            java.lang.String r0 = java.lang.Integer.toHexString(r6)
            r14.append(r0)
            java.lang.String r14 = r14.toString()
            android.util.Log.v(r9, r14)
            goto L_0x0119
        L_0x00ef:
            boolean r13 = r2.mInLayout
            if (r13 != 0) goto L_0x0182
            r2.mInLayout = r4
            r2.mFragmentManager = r1
            androidx.fragment.app.I r13 = r1.f3215u
            r2.mHost = r13
            android.content.Context r13 = r13.f3159d
            android.os.Bundle r0 = r2.mSavedFragmentState
            r2.onInflate((android.content.Context) r13, (android.util.AttributeSet) r14, (android.os.Bundle) r0)
            androidx.fragment.app.e0 r13 = r1.f(r2)
            boolean r14 = android.util.Log.isLoggable(r9, r7)
            if (r14 == 0) goto L_0x0119
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r0 = "Retained Fragment "
            r14.<init>(r0)
            r14.append(r2)
            java.lang.String r0 = " has been re-attached via the <fragment> tag: id=0x"
            goto L_0x00dd
        L_0x0119:
            android.view.ViewGroup r11 = (android.view.ViewGroup) r11
            X.c r14 = X.d.f1856a
            X.a r14 = new X.a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Attempting to use <fragment> tag to add fragment "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r1 = " to container "
            r0.append(r1)
            r0.append(r11)
            java.lang.String r0 = r0.toString()
            r14.<init>(r2, r0)
            X.d.b(r14)
            X.c r14 = X.d.a(r2)
            r14.getClass()
            X.b r14 = X.b.f1850d
            boolean r0 = r14 instanceof java.lang.Void
            if (r0 != 0) goto L_0x0149
            goto L_0x014b
        L_0x0149:
            java.lang.Void r14 = (java.lang.Void) r14
        L_0x014b:
            r2.mContainer = r11
            r13.j()
            r13.i()
            android.view.View r11 = r2.mView
            if (r11 == 0) goto L_0x0176
            if (r6 == 0) goto L_0x015c
            r11.setId(r6)
        L_0x015c:
            android.view.View r11 = r2.mView
            java.lang.Object r11 = r11.getTag()
            if (r11 != 0) goto L_0x0169
            android.view.View r11 = r2.mView
            r11.setTag(r8)
        L_0x0169:
            android.view.View r11 = r2.mView
            androidx.fragment.app.J r12 = new androidx.fragment.app.J
            r12.<init>(r10, r13)
            r11.addOnAttachStateChangeListener(r12)
            android.view.View r11 = r2.mView
            return r11
        L_0x0176:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r13 = " did not create a view."
            java.lang.String r12 = A.a.s(r5, r12, r13)
            r11.<init>(r12)
            throw r11
        L_0x0182:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r14 = r14.getPositionDescription()
            r13.append(r14)
            java.lang.String r14 = ": Duplicate id 0x"
            r13.append(r14)
            java.lang.String r14 = java.lang.Integer.toHexString(r6)
            r13.append(r14)
            java.lang.String r14 = ", tag "
            r13.append(r14)
            r13.append(r8)
            java.lang.String r14 = ", or parent id 0x"
            r13.append(r14)
            java.lang.String r14 = java.lang.Integer.toHexString(r3)
            r13.append(r14)
            java.lang.String r14 = " with another fragment for "
            r13.append(r14)
            r13.append(r12)
            java.lang.String r12 = r13.toString()
            r11.<init>(r12)
            throw r11
        L_0x01c0:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.K.onCreateView(android.view.View, java.lang.String, android.content.Context, android.util.AttributeSet):android.view.View");
    }

    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView((View) null, str, context, attributeSet);
    }
}
