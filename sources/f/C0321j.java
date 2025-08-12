package f;

import android.content.Context;
import android.content.DialogInterface;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;

/* renamed from: f.j  reason: case insensitive filesystem */
public class C0321j {

    /* renamed from: P  reason: collision with root package name */
    private final C0317f f4873P;
    private final int mTheme;

    public C0321j(Context context) {
        this(context, C0322k.d(context, 0));
    }

    /* JADX WARNING: type inference failed for: r14v0, types: [android.widget.ListAdapter] */
    /* JADX WARNING: type inference failed for: r14v4 */
    /* JADX WARNING: type inference failed for: r14v5 */
    /* JADX WARNING: type inference failed for: r14v6 */
    /* JADX WARNING: type inference failed for: r4v33, types: [f.c] */
    /* JADX WARNING: type inference failed for: r4v34, types: [f.b] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x012a  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0131  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0135  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public f.C0322k create() {
        /*
            r20 = this;
            r0 = r20
            f.k r1 = new f.k
            f.f r2 = r0.f4873P
            android.content.Context r2 = r2.f4808a
            int r3 = r0.mTheme
            r1.<init>(r2, r3)
            f.f r2 = r0.f4873P
            android.view.View r3 = r2.f4813f
            r10 = 0
            r11 = 0
            f.i r12 = r1.f4874c
            if (r3 == 0) goto L_0x001a
            r12.f4838G = r3
            goto L_0x0059
        L_0x001a:
            java.lang.CharSequence r3 = r2.f4812e
            if (r3 == 0) goto L_0x0027
            r12.f4853e = r3
            android.widget.TextView r4 = r12.f4837E
            if (r4 == 0) goto L_0x0027
            r4.setText(r3)
        L_0x0027:
            android.graphics.drawable.Drawable r3 = r2.f4811d
            if (r3 == 0) goto L_0x003b
            r12.f4835C = r3
            r12.f4834B = r11
            android.widget.ImageView r4 = r12.f4836D
            if (r4 == 0) goto L_0x003b
            r4.setVisibility(r11)
            android.widget.ImageView r4 = r12.f4836D
            r4.setImageDrawable(r3)
        L_0x003b:
            int r3 = r2.f4810c
            if (r3 == 0) goto L_0x0059
            r12.f4835C = r10
            r12.f4834B = r3
            android.widget.ImageView r4 = r12.f4836D
            if (r4 == 0) goto L_0x0059
            if (r3 == 0) goto L_0x0054
            r4.setVisibility(r11)
            android.widget.ImageView r3 = r12.f4836D
            int r4 = r12.f4834B
            r3.setImageResource(r4)
            goto L_0x0059
        L_0x0054:
            r3 = 8
            r4.setVisibility(r3)
        L_0x0059:
            java.lang.CharSequence r3 = r2.g
            if (r3 == 0) goto L_0x0066
            r12.f4854f = r3
            android.widget.TextView r4 = r12.F
            if (r4 == 0) goto L_0x0066
            r4.setText(r3)
        L_0x0066:
            java.lang.CharSequence r3 = r2.f4814h
            if (r3 != 0) goto L_0x006e
            android.graphics.drawable.Drawable r4 = r2.f4815i
            if (r4 == 0) goto L_0x0076
        L_0x006e:
            android.content.DialogInterface$OnClickListener r4 = r2.f4816j
            android.graphics.drawable.Drawable r5 = r2.f4815i
            r6 = -1
            r12.c(r6, r3, r4, r5)
        L_0x0076:
            java.lang.CharSequence r3 = r2.f4817k
            if (r3 != 0) goto L_0x007e
            android.graphics.drawable.Drawable r4 = r2.f4818l
            if (r4 == 0) goto L_0x0086
        L_0x007e:
            android.content.DialogInterface$OnClickListener r4 = r2.f4819m
            android.graphics.drawable.Drawable r5 = r2.f4818l
            r6 = -2
            r12.c(r6, r3, r4, r5)
        L_0x0086:
            java.lang.CharSequence r3 = r2.n
            if (r3 != 0) goto L_0x008e
            android.graphics.drawable.Drawable r4 = r2.f4820o
            if (r4 == 0) goto L_0x0096
        L_0x008e:
            android.content.DialogInterface$OnClickListener r4 = r2.f4821p
            android.graphics.drawable.Drawable r5 = r2.f4820o
            r6 = -3
            r12.c(r6, r3, r4, r5)
        L_0x0096:
            java.lang.CharSequence[] r3 = r2.f4826u
            r13 = 1
            if (r3 != 0) goto L_0x00a3
            android.database.Cursor r3 = r2.f4804J
            if (r3 != 0) goto L_0x00a3
            android.widget.ListAdapter r3 = r2.f4827v
            if (r3 == 0) goto L_0x013f
        L_0x00a3:
            int r3 = r12.f4842K
            android.view.LayoutInflater r4 = r2.f4809b
            android.view.View r3 = r4.inflate(r3, r10)
            androidx.appcompat.app.AlertController$RecycleListView r3 = (androidx.appcompat.app.AlertController$RecycleListView) r3
            boolean r4 = r2.F
            if (r4 == 0) goto L_0x00d2
            android.database.Cursor r4 = r2.f4804J
            if (r4 != 0) goto L_0x00c4
            f.b r14 = new f.b
            java.lang.CharSequence[] r8 = r2.f4826u
            int r7 = r12.f4843L
            android.content.Context r6 = r2.f4808a
            r4 = r14
            r5 = r2
            r9 = r3
            r4.<init>(r5, r6, r7, r8, r9)
            goto L_0x0109
        L_0x00c4:
            f.c r14 = new f.c
            android.database.Cursor r7 = r2.f4804J
            android.content.Context r6 = r2.f4808a
            r4 = r14
            r5 = r2
            r8 = r3
            r9 = r12
            r4.<init>(r5, r6, r7, r8, r9)
            goto L_0x0109
        L_0x00d2:
            boolean r4 = r2.f4801G
            if (r4 == 0) goto L_0x00d9
            int r4 = r12.f4844M
            goto L_0x00db
        L_0x00d9:
            int r4 = r12.f4845N
        L_0x00db:
            android.database.Cursor r5 = r2.f4804J
            r6 = 16908308(0x1020014, float:2.3877285E-38)
            if (r5 == 0) goto L_0x00fb
            android.widget.SimpleCursorAdapter r5 = new android.widget.SimpleCursorAdapter
            android.database.Cursor r7 = r2.f4804J
            java.lang.String r8 = r2.f4805K
            java.lang.String[] r18 = new java.lang.String[]{r8}
            int[] r19 = new int[]{r6}
            android.content.Context r15 = r2.f4808a
            r14 = r5
            r16 = r4
            r17 = r7
            r14.<init>(r15, r16, r17, r18, r19)
            goto L_0x0109
        L_0x00fb:
            android.widget.ListAdapter r14 = r2.f4827v
            if (r14 == 0) goto L_0x0100
            goto L_0x0109
        L_0x0100:
            f.h r14 = new f.h
            java.lang.CharSequence[] r5 = r2.f4826u
            android.content.Context r7 = r2.f4808a
            r14.<init>(r7, r4, r6, r5)
        L_0x0109:
            r12.f4839H = r14
            int r4 = r2.f4802H
            r12.f4840I = r4
            android.content.DialogInterface$OnClickListener r4 = r2.f4828w
            if (r4 == 0) goto L_0x011c
            f.d r4 = new f.d
            r4.<init>(r2, r12)
        L_0x0118:
            r3.setOnItemClickListener(r4)
            goto L_0x0126
        L_0x011c:
            android.content.DialogInterface$OnMultiChoiceClickListener r4 = r2.f4803I
            if (r4 == 0) goto L_0x0126
            f.e r4 = new f.e
            r4.<init>(r2, r3, r12)
            goto L_0x0118
        L_0x0126:
            android.widget.AdapterView$OnItemSelectedListener r4 = r2.f4807M
            if (r4 == 0) goto L_0x012d
            r3.setOnItemSelectedListener(r4)
        L_0x012d:
            boolean r4 = r2.f4801G
            if (r4 == 0) goto L_0x0135
            r3.setChoiceMode(r13)
            goto L_0x013d
        L_0x0135:
            boolean r4 = r2.F
            if (r4 == 0) goto L_0x013d
            r4 = 2
            r3.setChoiceMode(r4)
        L_0x013d:
            r12.g = r3
        L_0x013f:
            android.view.View r3 = r2.f4830y
            if (r3 == 0) goto L_0x0165
            boolean r4 = r2.f4799D
            if (r4 == 0) goto L_0x015e
            int r4 = r2.f4831z
            int r5 = r2.f4796A
            int r6 = r2.f4797B
            int r2 = r2.f4798C
            r12.f4855h = r3
            r12.f4856i = r11
            r12.n = r13
            r12.f4857j = r4
            r12.f4858k = r5
            r12.f4859l = r6
            r12.f4860m = r2
            goto L_0x016f
        L_0x015e:
            r12.f4855h = r3
            r12.f4856i = r11
            r12.n = r11
            goto L_0x016f
        L_0x0165:
            int r2 = r2.f4829x
            if (r2 == 0) goto L_0x016f
            r12.f4855h = r10
            r12.f4856i = r2
            r12.n = r11
        L_0x016f:
            f.f r2 = r0.f4873P
            boolean r2 = r2.f4822q
            r1.setCancelable(r2)
            f.f r2 = r0.f4873P
            boolean r2 = r2.f4822q
            if (r2 == 0) goto L_0x017f
            r1.setCanceledOnTouchOutside(r13)
        L_0x017f:
            f.f r2 = r0.f4873P
            android.content.DialogInterface$OnCancelListener r2 = r2.f4823r
            r1.setOnCancelListener(r2)
            f.f r2 = r0.f4873P
            android.content.DialogInterface$OnDismissListener r2 = r2.f4824s
            r1.setOnDismissListener(r2)
            f.f r2 = r0.f4873P
            android.content.DialogInterface$OnKeyListener r2 = r2.f4825t
            if (r2 == 0) goto L_0x0196
            r1.setOnKeyListener(r2)
        L_0x0196:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: f.C0321j.create():f.k");
    }

    public Context getContext() {
        return this.f4873P.f4808a;
    }

    public C0321j setAdapter(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
        C0317f fVar = this.f4873P;
        fVar.f4827v = listAdapter;
        fVar.f4828w = onClickListener;
        return this;
    }

    public C0321j setCancelable(boolean z2) {
        this.f4873P.f4822q = z2;
        return this;
    }

    public C0321j setCursor(Cursor cursor, DialogInterface.OnClickListener onClickListener, String str) {
        C0317f fVar = this.f4873P;
        fVar.f4804J = cursor;
        fVar.f4805K = str;
        fVar.f4828w = onClickListener;
        return this;
    }

    public C0321j setCustomTitle(View view) {
        this.f4873P.f4813f = view;
        return this;
    }

    public C0321j setIcon(int i2) {
        this.f4873P.f4810c = i2;
        return this;
    }

    public C0321j setIconAttribute(int i2) {
        TypedValue typedValue = new TypedValue();
        this.f4873P.f4808a.getTheme().resolveAttribute(i2, typedValue, true);
        this.f4873P.f4810c = typedValue.resourceId;
        return this;
    }

    @Deprecated
    public C0321j setInverseBackgroundForced(boolean z2) {
        this.f4873P.getClass();
        return this;
    }

    public C0321j setItems(int i2, DialogInterface.OnClickListener onClickListener) {
        C0317f fVar = this.f4873P;
        fVar.f4826u = fVar.f4808a.getResources().getTextArray(i2);
        this.f4873P.f4828w = onClickListener;
        return this;
    }

    public C0321j setMessage(int i2) {
        C0317f fVar = this.f4873P;
        fVar.g = fVar.f4808a.getText(i2);
        return this;
    }

    public C0321j setMultiChoiceItems(int i2, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        C0317f fVar = this.f4873P;
        fVar.f4826u = fVar.f4808a.getResources().getTextArray(i2);
        C0317f fVar2 = this.f4873P;
        fVar2.f4803I = onMultiChoiceClickListener;
        fVar2.f4800E = zArr;
        fVar2.F = true;
        return this;
    }

    public C0321j setNegativeButton(int i2, DialogInterface.OnClickListener onClickListener) {
        C0317f fVar = this.f4873P;
        fVar.f4817k = fVar.f4808a.getText(i2);
        this.f4873P.f4819m = onClickListener;
        return this;
    }

    public C0321j setNegativeButtonIcon(Drawable drawable) {
        this.f4873P.f4818l = drawable;
        return this;
    }

    public C0321j setNeutralButton(int i2, DialogInterface.OnClickListener onClickListener) {
        C0317f fVar = this.f4873P;
        fVar.n = fVar.f4808a.getText(i2);
        this.f4873P.f4821p = onClickListener;
        return this;
    }

    public C0321j setNeutralButtonIcon(Drawable drawable) {
        this.f4873P.f4820o = drawable;
        return this;
    }

    public C0321j setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        this.f4873P.f4823r = onCancelListener;
        return this;
    }

    public C0321j setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.f4873P.f4824s = onDismissListener;
        return this;
    }

    public C0321j setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f4873P.f4807M = onItemSelectedListener;
        return this;
    }

    public C0321j setOnKeyListener(DialogInterface.OnKeyListener onKeyListener) {
        this.f4873P.f4825t = onKeyListener;
        return this;
    }

    public C0321j setPositiveButton(int i2, DialogInterface.OnClickListener onClickListener) {
        C0317f fVar = this.f4873P;
        fVar.f4814h = fVar.f4808a.getText(i2);
        this.f4873P.f4816j = onClickListener;
        return this;
    }

    public C0321j setPositiveButtonIcon(Drawable drawable) {
        this.f4873P.f4815i = drawable;
        return this;
    }

    public C0321j setRecycleOnMeasureEnabled(boolean z2) {
        this.f4873P.getClass();
        return this;
    }

    public C0321j setSingleChoiceItems(int i2, int i3, DialogInterface.OnClickListener onClickListener) {
        C0317f fVar = this.f4873P;
        fVar.f4826u = fVar.f4808a.getResources().getTextArray(i2);
        C0317f fVar2 = this.f4873P;
        fVar2.f4828w = onClickListener;
        fVar2.f4802H = i3;
        fVar2.f4801G = true;
        return this;
    }

    public C0321j setTitle(int i2) {
        C0317f fVar = this.f4873P;
        fVar.f4812e = fVar.f4808a.getText(i2);
        return this;
    }

    public C0321j setView(int i2) {
        C0317f fVar = this.f4873P;
        fVar.f4830y = null;
        fVar.f4829x = i2;
        fVar.f4799D = false;
        return this;
    }

    public C0322k show() {
        C0322k create = create();
        create.show();
        return create;
    }

    public C0321j(Context context, int i2) {
        this.f4873P = new C0317f(new ContextThemeWrapper(context, C0322k.d(context, i2)));
        this.mTheme = i2;
    }

    public C0321j setIcon(Drawable drawable) {
        this.f4873P.f4811d = drawable;
        return this;
    }

    public C0321j setItems(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
        C0317f fVar = this.f4873P;
        fVar.f4826u = charSequenceArr;
        fVar.f4828w = onClickListener;
        return this;
    }

    public C0321j setMessage(CharSequence charSequence) {
        this.f4873P.g = charSequence;
        return this;
    }

    public C0321j setMultiChoiceItems(Cursor cursor, String str, String str2, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        C0317f fVar = this.f4873P;
        fVar.f4804J = cursor;
        fVar.f4803I = onMultiChoiceClickListener;
        fVar.f4806L = str;
        fVar.f4805K = str2;
        fVar.F = true;
        return this;
    }

    public C0321j setNegativeButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        C0317f fVar = this.f4873P;
        fVar.f4817k = charSequence;
        fVar.f4819m = onClickListener;
        return this;
    }

    public C0321j setNeutralButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        C0317f fVar = this.f4873P;
        fVar.n = charSequence;
        fVar.f4821p = onClickListener;
        return this;
    }

    public C0321j setPositiveButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        C0317f fVar = this.f4873P;
        fVar.f4814h = charSequence;
        fVar.f4816j = onClickListener;
        return this;
    }

    public C0321j setSingleChoiceItems(Cursor cursor, int i2, String str, DialogInterface.OnClickListener onClickListener) {
        C0317f fVar = this.f4873P;
        fVar.f4804J = cursor;
        fVar.f4828w = onClickListener;
        fVar.f4802H = i2;
        fVar.f4805K = str;
        fVar.f4801G = true;
        return this;
    }

    public C0321j setTitle(CharSequence charSequence) {
        this.f4873P.f4812e = charSequence;
        return this;
    }

    public C0321j setView(View view) {
        C0317f fVar = this.f4873P;
        fVar.f4830y = view;
        fVar.f4829x = 0;
        fVar.f4799D = false;
        return this;
    }

    public C0321j setMultiChoiceItems(CharSequence[] charSequenceArr, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        C0317f fVar = this.f4873P;
        fVar.f4826u = charSequenceArr;
        fVar.f4803I = onMultiChoiceClickListener;
        fVar.f4800E = zArr;
        fVar.F = true;
        return this;
    }

    public C0321j setSingleChoiceItems(ListAdapter listAdapter, int i2, DialogInterface.OnClickListener onClickListener) {
        C0317f fVar = this.f4873P;
        fVar.f4827v = listAdapter;
        fVar.f4828w = onClickListener;
        fVar.f4802H = i2;
        fVar.f4801G = true;
        return this;
    }

    @Deprecated
    public C0321j setView(View view, int i2, int i3, int i4, int i5) {
        C0317f fVar = this.f4873P;
        fVar.f4830y = view;
        fVar.f4829x = 0;
        fVar.f4799D = true;
        fVar.f4831z = i2;
        fVar.f4796A = i3;
        fVar.f4797B = i4;
        fVar.f4798C = i5;
        return this;
    }

    public C0321j setSingleChoiceItems(CharSequence[] charSequenceArr, int i2, DialogInterface.OnClickListener onClickListener) {
        C0317f fVar = this.f4873P;
        fVar.f4826u = charSequenceArr;
        fVar.f4828w = onClickListener;
        fVar.f4802H = i2;
        fVar.f4801G = true;
        return this;
    }
}
