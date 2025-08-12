package f;

import android.content.Context;
import android.content.DialogInterface;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.guruvashishta.brahmaved.R;

/* renamed from: f.k  reason: case insensitive filesystem */
public final class C0322k extends F implements DialogInterface {

    /* renamed from: c  reason: collision with root package name */
    public final C0320i f4874c = new C0320i(getContext(), this, getWindow());

    public C0322k(Context context, int i2) {
        super(context, d(context, i2));
    }

    public static int d(Context context, int i2) {
        if (((i2 >>> 24) & 255) >= 1) {
            return i2;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x02b8  */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x02ba  */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x02cc  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x02ed  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x0300  */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x0326  */
    /* JADX WARNING: Removed duplicated region for block: B:153:0x035c  */
    /* JADX WARNING: Removed duplicated region for block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0210  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x021a  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x022f  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x02a4  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x02a6  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x02af  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x02b1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onCreate(android.os.Bundle r19) {
        /*
            r18 = this;
            super.onCreate(r19)
            r2 = r18
            f.i r3 = r2.f4874c
            f.F r4 = r3.f4850b
            int r5 = r3.f4841J
            r4.setContentView((int) r5)
            android.view.Window r4 = r3.f4851c
            r5 = 2131297367(0x7f090457, float:1.8212677E38)
            android.view.View r5 = r4.findViewById(r5)
            r6 = 2131297767(0x7f0905e7, float:1.8213488E38)
            android.view.View r7 = r5.findViewById(r6)
            r8 = 2131296697(0x7f0901b9, float:1.8211318E38)
            android.view.View r9 = r5.findViewById(r8)
            r10 = 2131296562(0x7f090132, float:1.8211044E38)
            android.view.View r11 = r5.findViewById(r10)
            r12 = 2131296710(0x7f0901c6, float:1.8211344E38)
            android.view.View r5 = r5.findViewById(r12)
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            android.view.View r12 = r3.f4855h
            android.content.Context r13 = r3.f4849a
            r15 = 0
            if (r12 == 0) goto L_0x003d
            goto L_0x004d
        L_0x003d:
            int r12 = r3.f4856i
            if (r12 == 0) goto L_0x004c
            android.view.LayoutInflater r12 = android.view.LayoutInflater.from(r13)
            int r0 = r3.f4856i
            android.view.View r12 = r12.inflate(r0, r5, r15)
            goto L_0x004d
        L_0x004c:
            r12 = 0
        L_0x004d:
            if (r12 == 0) goto L_0x0052
            r16 = 1
            goto L_0x0054
        L_0x0052:
            r16 = r15
        L_0x0054:
            if (r16 == 0) goto L_0x005c
            boolean r17 = f.C0320i.a(r12)
            if (r17 != 0) goto L_0x0061
        L_0x005c:
            r0 = 131072(0x20000, float:1.83671E-40)
            r4.setFlags(r0, r0)
        L_0x0061:
            r0 = -1
            r1 = 8
            if (r16 == 0) goto L_0x0094
            r14 = 2131296709(0x7f0901c5, float:1.8211342E38)
            android.view.View r14 = r4.findViewById(r14)
            android.widget.FrameLayout r14 = (android.widget.FrameLayout) r14
            android.view.ViewGroup$LayoutParams r15 = new android.view.ViewGroup$LayoutParams
            r15.<init>(r0, r0)
            r14.addView(r12, r15)
            boolean r12 = r3.n
            if (r12 == 0) goto L_0x0086
            int r12 = r3.f4857j
            int r15 = r3.f4858k
            int r0 = r3.f4859l
            int r10 = r3.f4860m
            r14.setPadding(r12, r15, r0, r10)
        L_0x0086:
            androidx.appcompat.app.AlertController$RecycleListView r0 = r3.g
            if (r0 == 0) goto L_0x0097
            android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
            androidx.appcompat.widget.J0 r0 = (androidx.appcompat.widget.J0) r0
            r10 = 0
            r0.weight = r10
            goto L_0x0097
        L_0x0094:
            r5.setVisibility(r1)
        L_0x0097:
            android.view.View r0 = r5.findViewById(r6)
            android.view.View r6 = r5.findViewById(r8)
            r8 = 2131296562(0x7f090132, float:1.8211044E38)
            android.view.View r8 = r5.findViewById(r8)
            android.view.ViewGroup r0 = f.C0320i.b(r0, r7)
            android.view.ViewGroup r6 = f.C0320i.b(r6, r9)
            android.view.ViewGroup r7 = f.C0320i.b(r8, r11)
            r8 = 2131297539(0x7f090503, float:1.8213026E38)
            android.view.View r8 = r4.findViewById(r8)
            androidx.core.widget.NestedScrollView r8 = (androidx.core.widget.NestedScrollView) r8
            r3.f4833A = r8
            r9 = 0
            r8.setFocusable(r9)
            androidx.core.widget.NestedScrollView r8 = r3.f4833A
            r8.setNestedScrollingEnabled(r9)
            r8 = 16908299(0x102000b, float:2.387726E-38)
            android.view.View r8 = r6.findViewById(r8)
            android.widget.TextView r8 = (android.widget.TextView) r8
            r3.F = r8
            if (r8 != 0) goto L_0x00d4
            goto L_0x010a
        L_0x00d4:
            java.lang.CharSequence r9 = r3.f4854f
            if (r9 == 0) goto L_0x00dc
            r8.setText(r9)
            goto L_0x010a
        L_0x00dc:
            r8.setVisibility(r1)
            androidx.core.widget.NestedScrollView r8 = r3.f4833A
            android.widget.TextView r9 = r3.F
            r8.removeView(r9)
            androidx.appcompat.app.AlertController$RecycleListView r8 = r3.g
            if (r8 == 0) goto L_0x0107
            androidx.core.widget.NestedScrollView r8 = r3.f4833A
            android.view.ViewParent r8 = r8.getParent()
            android.view.ViewGroup r8 = (android.view.ViewGroup) r8
            androidx.core.widget.NestedScrollView r9 = r3.f4833A
            int r9 = r8.indexOfChild(r9)
            r8.removeViewAt(r9)
            androidx.appcompat.app.AlertController$RecycleListView r10 = r3.g
            android.view.ViewGroup$LayoutParams r11 = new android.view.ViewGroup$LayoutParams
            r12 = -1
            r11.<init>(r12, r12)
            r8.addView(r10, r9, r11)
            goto L_0x010a
        L_0x0107:
            r6.setVisibility(r1)
        L_0x010a:
            r8 = 16908313(0x1020019, float:2.38773E-38)
            android.view.View r8 = r7.findViewById(r8)
            android.widget.Button r8 = (android.widget.Button) r8
            r3.f4861o = r8
            H0.L r9 = r3.f4848Q
            r8.setOnClickListener(r9)
            java.lang.CharSequence r8 = r3.f4862p
            boolean r8 = android.text.TextUtils.isEmpty(r8)
            int r10 = r3.f4852d
            if (r8 == 0) goto L_0x012f
            android.graphics.drawable.Drawable r8 = r3.f4864r
            if (r8 != 0) goto L_0x012f
            android.widget.Button r8 = r3.f4861o
            r8.setVisibility(r1)
            r8 = 0
            goto L_0x014c
        L_0x012f:
            android.widget.Button r8 = r3.f4861o
            java.lang.CharSequence r11 = r3.f4862p
            r8.setText(r11)
            android.graphics.drawable.Drawable r8 = r3.f4864r
            r11 = 0
            if (r8 == 0) goto L_0x0146
            r8.setBounds(r11, r11, r10, r10)
            android.widget.Button r8 = r3.f4861o
            android.graphics.drawable.Drawable r12 = r3.f4864r
            r14 = 0
            r8.setCompoundDrawables(r12, r14, r14, r14)
        L_0x0146:
            android.widget.Button r8 = r3.f4861o
            r8.setVisibility(r11)
            r8 = 1
        L_0x014c:
            r11 = 16908314(0x102001a, float:2.3877302E-38)
            android.view.View r11 = r7.findViewById(r11)
            android.widget.Button r11 = (android.widget.Button) r11
            r3.f4865s = r11
            r11.setOnClickListener(r9)
            java.lang.CharSequence r11 = r3.f4866t
            boolean r11 = android.text.TextUtils.isEmpty(r11)
            if (r11 == 0) goto L_0x016c
            android.graphics.drawable.Drawable r11 = r3.f4868v
            if (r11 != 0) goto L_0x016c
            android.widget.Button r11 = r3.f4865s
            r11.setVisibility(r1)
            goto L_0x018a
        L_0x016c:
            android.widget.Button r11 = r3.f4865s
            java.lang.CharSequence r12 = r3.f4866t
            r11.setText(r12)
            android.graphics.drawable.Drawable r11 = r3.f4868v
            r12 = 0
            if (r11 == 0) goto L_0x0183
            r11.setBounds(r12, r12, r10, r10)
            android.widget.Button r11 = r3.f4865s
            android.graphics.drawable.Drawable r14 = r3.f4868v
            r15 = 0
            r11.setCompoundDrawables(r14, r15, r15, r15)
        L_0x0183:
            android.widget.Button r11 = r3.f4865s
            r11.setVisibility(r12)
            r11 = 2
            r8 = r8 | r11
        L_0x018a:
            r11 = 16908315(0x102001b, float:2.3877305E-38)
            android.view.View r11 = r7.findViewById(r11)
            android.widget.Button r11 = (android.widget.Button) r11
            r3.f4869w = r11
            r11.setOnClickListener(r9)
            java.lang.CharSequence r9 = r3.f4870x
            boolean r9 = android.text.TextUtils.isEmpty(r9)
            if (r9 == 0) goto L_0x01ab
            android.graphics.drawable.Drawable r9 = r3.f4872z
            if (r9 != 0) goto L_0x01ab
            android.widget.Button r9 = r3.f4869w
            r9.setVisibility(r1)
            r12 = 0
            goto L_0x01cb
        L_0x01ab:
            android.widget.Button r9 = r3.f4869w
            java.lang.CharSequence r11 = r3.f4870x
            r9.setText(r11)
            android.graphics.drawable.Drawable r9 = r3.f4872z
            r11 = 0
            if (r9 == 0) goto L_0x01c3
            r9.setBounds(r11, r11, r10, r10)
            android.widget.Button r9 = r3.f4869w
            android.graphics.drawable.Drawable r10 = r3.f4872z
            r12 = 0
            r9.setCompoundDrawables(r10, r12, r12, r12)
            goto L_0x01c4
        L_0x01c3:
            r12 = 0
        L_0x01c4:
            android.widget.Button r9 = r3.f4869w
            r9.setVisibility(r11)
            r9 = 4
            r8 = r8 | r9
        L_0x01cb:
            android.util.TypedValue r9 = new android.util.TypedValue
            r9.<init>()
            android.content.res.Resources$Theme r10 = r13.getTheme()
            r11 = 2130968618(0x7f04002a, float:1.7545895E38)
            r13 = 1
            r10.resolveAttribute(r11, r9, r13)
            int r9 = r9.data
            if (r9 == 0) goto L_0x01f2
            r9 = 1056964608(0x3f000000, float:0.5)
            if (r8 != r13) goto L_0x01f4
            android.widget.Button r10 = r3.f4861o
            android.view.ViewGroup$LayoutParams r11 = r10.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r11 = (android.widget.LinearLayout.LayoutParams) r11
            r11.gravity = r13
            r11.weight = r9
            r10.setLayoutParams(r11)
        L_0x01f2:
            r10 = 2
            goto L_0x020d
        L_0x01f4:
            r10 = 2
            if (r8 != r10) goto L_0x0207
            android.widget.Button r11 = r3.f4865s
        L_0x01f9:
            android.view.ViewGroup$LayoutParams r14 = r11.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r14 = (android.widget.LinearLayout.LayoutParams) r14
            r14.gravity = r13
            r14.weight = r9
            r11.setLayoutParams(r14)
            goto L_0x020d
        L_0x0207:
            r11 = 4
            if (r8 != r11) goto L_0x020d
            android.widget.Button r11 = r3.f4869w
            goto L_0x01f9
        L_0x020d:
            if (r8 == 0) goto L_0x0210
            goto L_0x0213
        L_0x0210:
            r7.setVisibility(r1)
        L_0x0213:
            android.view.View r8 = r3.f4838G
            r9 = 2131297758(0x7f0905de, float:1.821347E38)
            if (r8 == 0) goto L_0x022f
            android.view.ViewGroup$LayoutParams r8 = new android.view.ViewGroup$LayoutParams
            r11 = -2
            r13 = -1
            r8.<init>(r13, r11)
            android.view.View r11 = r3.f4838G
            r13 = 0
            r0.addView(r11, r13, r8)
            android.view.View r8 = r4.findViewById(r9)
            r8.setVisibility(r1)
            goto L_0x029e
        L_0x022f:
            r8 = 16908294(0x1020006, float:2.3877246E-38)
            android.view.View r8 = r4.findViewById(r8)
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            r3.f4836D = r8
            java.lang.CharSequence r8 = r3.f4853e
            boolean r8 = android.text.TextUtils.isEmpty(r8)
            r11 = 1
            r8 = r8 ^ r11
            if (r8 == 0) goto L_0x028f
            boolean r8 = r3.f4846O
            if (r8 == 0) goto L_0x028f
            r8 = 2131296395(0x7f09008b, float:1.8210705E38)
            android.view.View r8 = r4.findViewById(r8)
            android.widget.TextView r8 = (android.widget.TextView) r8
            r3.f4837E = r8
            java.lang.CharSequence r9 = r3.f4853e
            r8.setText(r9)
            int r8 = r3.f4834B
            if (r8 == 0) goto L_0x0262
            android.widget.ImageView r9 = r3.f4836D
            r9.setImageResource(r8)
            goto L_0x029e
        L_0x0262:
            android.graphics.drawable.Drawable r8 = r3.f4835C
            if (r8 == 0) goto L_0x026c
            android.widget.ImageView r9 = r3.f4836D
            r9.setImageDrawable(r8)
            goto L_0x029e
        L_0x026c:
            android.widget.TextView r8 = r3.f4837E
            android.widget.ImageView r9 = r3.f4836D
            int r9 = r9.getPaddingLeft()
            android.widget.ImageView r11 = r3.f4836D
            int r11 = r11.getPaddingTop()
            android.widget.ImageView r13 = r3.f4836D
            int r13 = r13.getPaddingRight()
            android.widget.ImageView r14 = r3.f4836D
            int r14 = r14.getPaddingBottom()
            r8.setPadding(r9, r11, r13, r14)
            android.widget.ImageView r8 = r3.f4836D
            r8.setVisibility(r1)
            goto L_0x029e
        L_0x028f:
            android.view.View r8 = r4.findViewById(r9)
            r8.setVisibility(r1)
            android.widget.ImageView r8 = r3.f4836D
            r8.setVisibility(r1)
            r0.setVisibility(r1)
        L_0x029e:
            int r5 = r5.getVisibility()
            if (r5 == r1) goto L_0x02a6
            r9 = 1
            goto L_0x02a7
        L_0x02a6:
            r9 = 0
        L_0x02a7:
            if (r0 == 0) goto L_0x02b1
            int r5 = r0.getVisibility()
            if (r5 == r1) goto L_0x02b1
            r5 = 1
            goto L_0x02b2
        L_0x02b1:
            r5 = 0
        L_0x02b2:
            int r7 = r7.getVisibility()
            if (r7 == r1) goto L_0x02ba
            r1 = 1
            goto L_0x02bb
        L_0x02ba:
            r1 = 0
        L_0x02bb:
            if (r1 != 0) goto L_0x02ca
            r7 = 2131297685(0x7f090595, float:1.8213322E38)
            android.view.View r7 = r6.findViewById(r7)
            if (r7 == 0) goto L_0x02ca
            r8 = 0
            r7.setVisibility(r8)
        L_0x02ca:
            if (r5 == 0) goto L_0x02ed
            androidx.core.widget.NestedScrollView r7 = r3.f4833A
            if (r7 == 0) goto L_0x02d4
            r8 = 1
            r7.setClipToPadding(r8)
        L_0x02d4:
            java.lang.CharSequence r7 = r3.f4854f
            if (r7 != 0) goto L_0x02df
            androidx.appcompat.app.AlertController$RecycleListView r7 = r3.g
            if (r7 == 0) goto L_0x02dd
            goto L_0x02df
        L_0x02dd:
            r14 = r12
            goto L_0x02e6
        L_0x02df:
            r7 = 2131297757(0x7f0905dd, float:1.8213468E38)
            android.view.View r14 = r0.findViewById(r7)
        L_0x02e6:
            r0 = 0
            if (r14 == 0) goto L_0x02fa
            r14.setVisibility(r0)
            goto L_0x02fa
        L_0x02ed:
            r0 = 0
            r7 = 2131297686(0x7f090596, float:1.8213324E38)
            android.view.View r7 = r6.findViewById(r7)
            if (r7 == 0) goto L_0x02fa
            r7.setVisibility(r0)
        L_0x02fa:
            androidx.appcompat.app.AlertController$RecycleListView r7 = r3.g
            boolean r8 = r7 instanceof androidx.appcompat.app.AlertController$RecycleListView
            if (r8 == 0) goto L_0x0324
            r7.getClass()
            if (r1 == 0) goto L_0x0307
            if (r5 != 0) goto L_0x0324
        L_0x0307:
            int r8 = r7.getPaddingLeft()
            if (r5 == 0) goto L_0x0312
            int r11 = r7.getPaddingTop()
            goto L_0x0314
        L_0x0312:
            int r11 = r7.f2005c
        L_0x0314:
            int r12 = r7.getPaddingRight()
            if (r1 == 0) goto L_0x031f
            int r13 = r7.getPaddingBottom()
            goto L_0x0321
        L_0x031f:
            int r13 = r7.f2006d
        L_0x0321:
            r7.setPadding(r8, r11, r12, r13)
        L_0x0324:
            if (r9 != 0) goto L_0x0354
            androidx.appcompat.app.AlertController$RecycleListView r7 = r3.g
            if (r7 == 0) goto L_0x032b
            goto L_0x032d
        L_0x032b:
            androidx.core.widget.NestedScrollView r7 = r3.f4833A
        L_0x032d:
            if (r7 == 0) goto L_0x0354
            if (r1 == 0) goto L_0x0333
            r1 = r10
            goto L_0x0334
        L_0x0333:
            r1 = r0
        L_0x0334:
            r0 = r5 | r1
            r1 = 2131297538(0x7f090502, float:1.8213024E38)
            android.view.View r1 = r4.findViewById(r1)
            r5 = 2131297537(0x7f090501, float:1.8213022E38)
            android.view.View r4 = r4.findViewById(r5)
            java.util.WeakHashMap r5 = androidx.core.view.C0144b0.f2916a
            r5 = 3
            androidx.core.view.P.d(r7, r0, r5)
            if (r1 == 0) goto L_0x034f
            r6.removeView(r1)
        L_0x034f:
            if (r4 == 0) goto L_0x0354
            r6.removeView(r4)
        L_0x0354:
            androidx.appcompat.app.AlertController$RecycleListView r0 = r3.g
            if (r0 == 0) goto L_0x036b
            android.widget.ListAdapter r1 = r3.f4839H
            if (r1 == 0) goto L_0x036b
            r0.setAdapter(r1)
            int r1 = r3.f4840I
            r3 = -1
            if (r1 <= r3) goto L_0x036b
            r3 = 1
            r0.setItemChecked(r1, r3)
            r0.setSelection(r1)
        L_0x036b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f.C0322k.onCreate(android.os.Bundle):void");
    }

    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f4874c.f4833A;
        if (nestedScrollView == null || !nestedScrollView.d(keyEvent)) {
            return super.onKeyDown(i2, keyEvent);
        }
        return true;
    }

    public final boolean onKeyUp(int i2, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f4874c.f4833A;
        if (nestedScrollView == null || !nestedScrollView.d(keyEvent)) {
            return super.onKeyUp(i2, keyEvent);
        }
        return true;
    }

    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        C0320i iVar = this.f4874c;
        iVar.f4853e = charSequence;
        TextView textView = iVar.f4837E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
