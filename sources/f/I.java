package f;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.B;
import androidx.appcompat.widget.C0086a0;
import androidx.appcompat.widget.C0115m0;
import androidx.appcompat.widget.C0125s;
import androidx.appcompat.widget.C0126s0;
import androidx.appcompat.widget.C0129u;
import androidx.appcompat.widget.C0131v;
import androidx.appcompat.widget.C0133w;
import androidx.appcompat.widget.E;
import androidx.appcompat.widget.G;
import androidx.appcompat.widget.H;
import androidx.appcompat.widget.K;
import androidx.appcompat.widget.L;
import androidx.appcompat.widget.N;
import com.guruvashishta.brahmaved.R;
import java.lang.reflect.Constructor;
import p.C0384k;

public class I {
    private static final String LOG_TAG = "AppCompatViewInflater";
    private static final int[] sAccessibilityHeading = {16844160};
    private static final int[] sAccessibilityPaneTitle = {16844156};
    private static final String[] sClassPrefixList = {"android.widget.", "android.view.", "android.webkit."};
    private static final C0384k sConstructorMap = new C0384k();
    private static final Class<?>[] sConstructorSignature = {Context.class, AttributeSet.class};
    private static final int[] sOnClickAttrs = {16843375};
    private static final int[] sScreenReaderFocusable = {16844148};
    private final Object[] mConstructorArgs = new Object[2];

    public final View a(Context context, String str, String str2) {
        String str3;
        C0384k kVar = sConstructorMap;
        Constructor<? extends U> constructor = (Constructor) kVar.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    str3 = str2.concat(str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                str3 = str;
            }
            constructor = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(sConstructorSignature);
            kVar.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.mConstructorArgs);
    }

    public final void b(View view, String str) {
        if (view == null) {
            throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
        }
    }

    public C0125s createAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        return new C0125s(context, attributeSet, R.attr.autoCompleteTextViewStyle);
    }

    public C0129u createButton(Context context, AttributeSet attributeSet) {
        return new C0129u(context, attributeSet, R.attr.buttonStyle);
    }

    public C0131v createCheckBox(Context context, AttributeSet attributeSet) {
        return new C0131v(context, attributeSet, R.attr.checkboxStyle);
    }

    public C0133w createCheckedTextView(Context context, AttributeSet attributeSet) {
        return new C0133w(context, attributeSet);
    }

    public B createEditText(Context context, AttributeSet attributeSet) {
        return new B(context, attributeSet, R.attr.editTextStyle);
    }

    public E createImageButton(Context context, AttributeSet attributeSet) {
        return new E(context, attributeSet, R.attr.imageButtonStyle);
    }

    public G createImageView(Context context, AttributeSet attributeSet) {
        return new G(context, attributeSet, 0);
    }

    public H createMultiAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        return new H(context, attributeSet);
    }

    public K createRadioButton(Context context, AttributeSet attributeSet) {
        return new K(context, attributeSet, R.attr.radioButtonStyle);
    }

    public L createRatingBar(Context context, AttributeSet attributeSet) {
        return new L(context, attributeSet);
    }

    public N createSeekBar(Context context, AttributeSet attributeSet) {
        return new N(context, attributeSet);
    }

    public C0086a0 createSpinner(Context context, AttributeSet attributeSet) {
        return new C0086a0(context, attributeSet);
    }

    public C0115m0 createTextView(Context context, AttributeSet attributeSet) {
        return new C0115m0(context, attributeSet);
    }

    public C0126s0 createToggleButton(Context context, AttributeSet attributeSet) {
        return new C0126s0(context, attributeSet);
    }

    public View createView(Context context, String str, AttributeSet attributeSet) {
        return null;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00d5, code lost:
        if (r0.equals("ImageButton") == false) goto L_0x005d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View createView(android.view.View r17, java.lang.String r18, android.content.Context r19, android.util.AttributeSet r20, boolean r21, boolean r22, boolean r23, boolean r24) {
        /*
            r16 = this;
            r1 = r16
            r0 = r18
            r2 = r20
            r3 = 1
            if (r21 == 0) goto L_0x0010
            if (r17 == 0) goto L_0x0010
            android.content.Context r4 = r17.getContext()
            goto L_0x0012
        L_0x0010:
            r4 = r19
        L_0x0012:
            r5 = 4
            r12 = 0
            if (r22 != 0) goto L_0x0018
            if (r23 == 0) goto L_0x004d
        L_0x0018:
            int[] r6 = e.C0310a.f4630z
            android.content.res.TypedArray r6 = r4.obtainStyledAttributes(r2, r6, r12, r12)
            if (r22 == 0) goto L_0x0025
            int r7 = r6.getResourceId(r12, r12)
            goto L_0x0026
        L_0x0025:
            r7 = r12
        L_0x0026:
            if (r23 == 0) goto L_0x0037
            if (r7 != 0) goto L_0x0037
            int r7 = r6.getResourceId(r5, r12)
            if (r7 == 0) goto L_0x0037
            java.lang.String r8 = "AppCompatViewInflater"
            java.lang.String r9 = "app:theme is now deprecated. Please move to using android:theme instead."
            android.util.Log.i(r8, r9)
        L_0x0037:
            r6.recycle()
            if (r7 == 0) goto L_0x004d
            boolean r6 = r4 instanceof k.C0357d
            if (r6 == 0) goto L_0x0047
            r6 = r4
            k.d r6 = (k.C0357d) r6
            int r6 = r6.f5121a
            if (r6 == r7) goto L_0x004d
        L_0x0047:
            k.d r6 = new k.d
            r6.<init>(r4, r7)
            r4 = r6
        L_0x004d:
            if (r24 == 0) goto L_0x0052
            androidx.appcompat.widget.j1.a(r4)
        L_0x0052:
            r18.getClass()
            int r6 = r18.hashCode()
            r7 = -1
            switch(r6) {
                case -1946472170: goto L_0x00fc;
                case -1455429095: goto L_0x00f0;
                case -1346021293: goto L_0x00e4;
                case -938935918: goto L_0x00d8;
                case -937446323: goto L_0x00cf;
                case -658531749: goto L_0x00c4;
                case -339785223: goto L_0x00b9;
                case 776382189: goto L_0x00ae;
                case 799298502: goto L_0x00a1;
                case 1125864064: goto L_0x0094;
                case 1413872058: goto L_0x0087;
                case 1601505219: goto L_0x007a;
                case 1666676343: goto L_0x006d;
                case 2001146706: goto L_0x0060;
                default: goto L_0x005d;
            }
        L_0x005d:
            r5 = r7
            goto L_0x0107
        L_0x0060:
            java.lang.String r5 = "Button"
            boolean r5 = r0.equals(r5)
            if (r5 != 0) goto L_0x0069
            goto L_0x005d
        L_0x0069:
            r5 = 13
            goto L_0x0107
        L_0x006d:
            java.lang.String r5 = "EditText"
            boolean r5 = r0.equals(r5)
            if (r5 != 0) goto L_0x0076
            goto L_0x005d
        L_0x0076:
            r5 = 12
            goto L_0x0107
        L_0x007a:
            java.lang.String r5 = "CheckBox"
            boolean r5 = r0.equals(r5)
            if (r5 != 0) goto L_0x0083
            goto L_0x005d
        L_0x0083:
            r5 = 11
            goto L_0x0107
        L_0x0087:
            java.lang.String r5 = "AutoCompleteTextView"
            boolean r5 = r0.equals(r5)
            if (r5 != 0) goto L_0x0090
            goto L_0x005d
        L_0x0090:
            r5 = 10
            goto L_0x0107
        L_0x0094:
            java.lang.String r5 = "ImageView"
            boolean r5 = r0.equals(r5)
            if (r5 != 0) goto L_0x009d
            goto L_0x005d
        L_0x009d:
            r5 = 9
            goto L_0x0107
        L_0x00a1:
            java.lang.String r5 = "ToggleButton"
            boolean r5 = r0.equals(r5)
            if (r5 != 0) goto L_0x00aa
            goto L_0x005d
        L_0x00aa:
            r5 = 8
            goto L_0x0107
        L_0x00ae:
            java.lang.String r5 = "RadioButton"
            boolean r5 = r0.equals(r5)
            if (r5 != 0) goto L_0x00b7
            goto L_0x005d
        L_0x00b7:
            r5 = 7
            goto L_0x0107
        L_0x00b9:
            java.lang.String r5 = "Spinner"
            boolean r5 = r0.equals(r5)
            if (r5 != 0) goto L_0x00c2
            goto L_0x005d
        L_0x00c2:
            r5 = 6
            goto L_0x0107
        L_0x00c4:
            java.lang.String r5 = "SeekBar"
            boolean r5 = r0.equals(r5)
            if (r5 != 0) goto L_0x00cd
            goto L_0x005d
        L_0x00cd:
            r5 = 5
            goto L_0x0107
        L_0x00cf:
            java.lang.String r6 = "ImageButton"
            boolean r6 = r0.equals(r6)
            if (r6 != 0) goto L_0x0107
            goto L_0x005d
        L_0x00d8:
            java.lang.String r5 = "TextView"
            boolean r5 = r0.equals(r5)
            if (r5 != 0) goto L_0x00e2
            goto L_0x005d
        L_0x00e2:
            r5 = 3
            goto L_0x0107
        L_0x00e4:
            java.lang.String r5 = "MultiAutoCompleteTextView"
            boolean r5 = r0.equals(r5)
            if (r5 != 0) goto L_0x00ee
            goto L_0x005d
        L_0x00ee:
            r5 = 2
            goto L_0x0107
        L_0x00f0:
            java.lang.String r5 = "CheckedTextView"
            boolean r5 = r0.equals(r5)
            if (r5 != 0) goto L_0x00fa
            goto L_0x005d
        L_0x00fa:
            r5 = r3
            goto L_0x0107
        L_0x00fc:
            java.lang.String r5 = "RatingBar"
            boolean r5 = r0.equals(r5)
            if (r5 != 0) goto L_0x0106
            goto L_0x005d
        L_0x0106:
            r5 = r12
        L_0x0107:
            switch(r5) {
                case 0: goto L_0x0153;
                case 1: goto L_0x014e;
                case 2: goto L_0x0149;
                case 3: goto L_0x0144;
                case 4: goto L_0x013f;
                case 5: goto L_0x013a;
                case 6: goto L_0x0135;
                case 7: goto L_0x0130;
                case 8: goto L_0x012b;
                case 9: goto L_0x0126;
                case 10: goto L_0x0121;
                case 11: goto L_0x011c;
                case 12: goto L_0x0117;
                case 13: goto L_0x010f;
                default: goto L_0x010a;
            }
        L_0x010a:
            android.view.View r5 = r1.createView(r4, r0, r2)
            goto L_0x0158
        L_0x010f:
            androidx.appcompat.widget.u r5 = r1.createButton(r4, r2)
        L_0x0113:
            r1.b(r5, r0)
            goto L_0x0158
        L_0x0117:
            androidx.appcompat.widget.B r5 = r1.createEditText(r4, r2)
            goto L_0x0113
        L_0x011c:
            androidx.appcompat.widget.v r5 = r1.createCheckBox(r4, r2)
            goto L_0x0113
        L_0x0121:
            androidx.appcompat.widget.s r5 = r1.createAutoCompleteTextView(r4, r2)
            goto L_0x0113
        L_0x0126:
            androidx.appcompat.widget.G r5 = r1.createImageView(r4, r2)
            goto L_0x0113
        L_0x012b:
            androidx.appcompat.widget.s0 r5 = r1.createToggleButton(r4, r2)
            goto L_0x0113
        L_0x0130:
            androidx.appcompat.widget.K r5 = r1.createRadioButton(r4, r2)
            goto L_0x0113
        L_0x0135:
            androidx.appcompat.widget.a0 r5 = r1.createSpinner(r4, r2)
            goto L_0x0113
        L_0x013a:
            androidx.appcompat.widget.N r5 = r1.createSeekBar(r4, r2)
            goto L_0x0113
        L_0x013f:
            androidx.appcompat.widget.E r5 = r1.createImageButton(r4, r2)
            goto L_0x0113
        L_0x0144:
            androidx.appcompat.widget.m0 r5 = r1.createTextView(r4, r2)
            goto L_0x0113
        L_0x0149:
            androidx.appcompat.widget.H r5 = r1.createMultiAutoCompleteTextView(r4, r2)
            goto L_0x0113
        L_0x014e:
            androidx.appcompat.widget.w r5 = r1.createCheckedTextView(r4, r2)
            goto L_0x0113
        L_0x0153:
            androidx.appcompat.widget.L r5 = r1.createRatingBar(r4, r2)
            goto L_0x0113
        L_0x0158:
            if (r5 != 0) goto L_0x01b7
            r6 = r19
            if (r6 == r4) goto L_0x01b7
            java.lang.String r5 = "view"
            boolean r5 = r0.equals(r5)
            r6 = 0
            if (r5 == 0) goto L_0x016d
            java.lang.String r0 = "class"
            java.lang.String r0 = r2.getAttributeValue(r6, r0)
        L_0x016d:
            java.lang.Object[] r5 = r1.mConstructorArgs     // Catch:{ Exception -> 0x01b0, all -> 0x0193 }
            r5[r12] = r4     // Catch:{ Exception -> 0x01b0, all -> 0x0193 }
            r5[r3] = r2     // Catch:{ Exception -> 0x01b0, all -> 0x0193 }
            r5 = 46
            int r5 = r0.indexOf(r5)     // Catch:{ Exception -> 0x01b0, all -> 0x0193 }
            if (r7 != r5) goto L_0x019d
            r5 = r12
        L_0x017c:
            java.lang.String[] r7 = sClassPrefixList     // Catch:{ Exception -> 0x01b0, all -> 0x0193 }
            int r8 = r7.length     // Catch:{ Exception -> 0x01b0, all -> 0x0193 }
            if (r5 >= r8) goto L_0x0195
            r7 = r7[r5]     // Catch:{ Exception -> 0x01b0, all -> 0x0193 }
            android.view.View r7 = r1.a(r4, r0, r7)     // Catch:{ Exception -> 0x01b0, all -> 0x0193 }
            if (r7 == 0) goto L_0x0191
            java.lang.Object[] r0 = r1.mConstructorArgs
            r0[r12] = r6
            r0[r3] = r6
            r5 = r7
            goto L_0x01b7
        L_0x0191:
            int r5 = r5 + r3
            goto L_0x017c
        L_0x0193:
            r0 = move-exception
            goto L_0x01a9
        L_0x0195:
            java.lang.Object[] r0 = r1.mConstructorArgs
            r0[r12] = r6
            r0[r3] = r6
        L_0x019b:
            r5 = r6
            goto L_0x01b7
        L_0x019d:
            android.view.View r0 = r1.a(r4, r0, r6)     // Catch:{ Exception -> 0x01b0, all -> 0x0193 }
            java.lang.Object[] r5 = r1.mConstructorArgs
            r5[r12] = r6
            r5[r3] = r6
            r5 = r0
            goto L_0x01b7
        L_0x01a9:
            java.lang.Object[] r2 = r1.mConstructorArgs
            r2[r12] = r6
            r2[r3] = r6
            throw r0
        L_0x01b0:
            java.lang.Object[] r0 = r1.mConstructorArgs
            r0[r12] = r6
            r0[r3] = r6
            goto L_0x019b
        L_0x01b7:
            if (r5 == 0) goto L_0x0259
            android.content.Context r0 = r5.getContext()
            boolean r3 = r0 instanceof android.content.ContextWrapper
            if (r3 == 0) goto L_0x01df
            boolean r3 = r5.hasOnClickListeners()
            if (r3 != 0) goto L_0x01c8
            goto L_0x01df
        L_0x01c8:
            int[] r3 = sOnClickAttrs
            android.content.res.TypedArray r0 = r0.obtainStyledAttributes(r2, r3)
            java.lang.String r3 = r0.getString(r12)
            if (r3 == 0) goto L_0x01dc
            f.H r6 = new f.H
            r6.<init>(r5, r3)
            r5.setOnClickListener(r6)
        L_0x01dc:
            r0.recycle()
        L_0x01df:
            int r0 = android.os.Build.VERSION.SDK_INT
            r3 = 28
            if (r0 <= r3) goto L_0x01e7
            goto L_0x0259
        L_0x01e7:
            int[] r0 = sAccessibilityHeading
            android.content.res.TypedArray r0 = r4.obtainStyledAttributes(r2, r0)
            boolean r6 = r0.hasValue(r12)
            java.lang.Class<java.lang.Boolean> r13 = java.lang.Boolean.class
            if (r6 == 0) goto L_0x020f
            boolean r14 = r0.getBoolean(r12, r12)
            java.util.WeakHashMap r6 = androidx.core.view.C0144b0.f2916a
            androidx.core.view.K r15 = new androidx.core.view.K
            r7 = 2131297666(0x7f090582, float:1.8213283E38)
            r11 = 3
            r6 = r15
            r8 = r13
            r9 = r12
            r10 = r3
            r6.<init>(r7, r8, r9, r10, r11)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r14)
            r15.e(r5, r6)
        L_0x020f:
            r0.recycle()
            int[] r0 = sAccessibilityPaneTitle
            android.content.res.TypedArray r0 = r4.obtainStyledAttributes(r2, r0)
            boolean r6 = r0.hasValue(r12)
            if (r6 == 0) goto L_0x0225
            java.lang.String r6 = r0.getString(r12)
            androidx.core.view.C0144b0.p(r5, r6)
        L_0x0225:
            r0.recycle()
            int[] r0 = sScreenReaderFocusable
            android.content.res.TypedArray r0 = r4.obtainStyledAttributes(r2, r0)
            boolean r2 = r0.hasValue(r12)
            if (r2 == 0) goto L_0x0256
            boolean r2 = r0.getBoolean(r12, r12)
            java.util.WeakHashMap r4 = androidx.core.view.C0144b0.f2916a
            androidx.core.view.K r4 = new androidx.core.view.K
            r6 = 2131297671(0x7f090587, float:1.8213294E38)
            r7 = 0
            r17 = r4
            r18 = r6
            r19 = r13
            r20 = r12
            r21 = r3
            r22 = r7
            r17.<init>(r18, r19, r20, r21, r22)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r4.e(r5, r2)
        L_0x0256:
            r0.recycle()
        L_0x0259:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: f.I.createView(android.view.View, java.lang.String, android.content.Context, android.util.AttributeSet, boolean, boolean, boolean, boolean):android.view.View");
    }
}
