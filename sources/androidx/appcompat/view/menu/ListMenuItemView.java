package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.widget.m1;
import com.guruvashishta.brahmaved.R;
import e.C0310a;

public class ListMenuItemView extends LinearLayout implements B, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: c  reason: collision with root package name */
    public q f2039c;

    /* renamed from: d  reason: collision with root package name */
    public ImageView f2040d;

    /* renamed from: f  reason: collision with root package name */
    public RadioButton f2041f;
    public TextView g;

    /* renamed from: i  reason: collision with root package name */
    public CheckBox f2042i;

    /* renamed from: j  reason: collision with root package name */
    public TextView f2043j;

    /* renamed from: o  reason: collision with root package name */
    public ImageView f2044o;

    /* renamed from: p  reason: collision with root package name */
    public ImageView f2045p;

    /* renamed from: q  reason: collision with root package name */
    public LinearLayout f2046q;

    /* renamed from: r  reason: collision with root package name */
    public final Drawable f2047r;

    /* renamed from: s  reason: collision with root package name */
    public final int f2048s;

    /* renamed from: t  reason: collision with root package name */
    public final Context f2049t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f2050u;

    /* renamed from: v  reason: collision with root package name */
    public final Drawable f2051v;

    /* renamed from: w  reason: collision with root package name */
    public final boolean f2052w;

    /* renamed from: x  reason: collision with root package name */
    public LayoutInflater f2053x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f2054y;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m1 f2 = m1.f(getContext(), attributeSet, C0310a.f4623s, R.attr.listMenuViewStyle, 0);
        this.f2047r = f2.b(5);
        TypedArray typedArray = f2.f2451b;
        this.f2048s = typedArray.getResourceId(1, -1);
        this.f2050u = typedArray.getBoolean(7, false);
        this.f2049t = context;
        this.f2051v = f2.b(8);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes((AttributeSet) null, new int[]{16843049}, R.attr.dropDownListViewStyle, 0);
        this.f2052w = obtainStyledAttributes.hasValue(0);
        f2.g();
        obtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f2053x == null) {
            this.f2053x = LayoutInflater.from(getContext());
        }
        return this.f2053x;
    }

    private void setSubMenuArrowVisible(boolean z2) {
        ImageView imageView = this.f2044o;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
    }

    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f2045p;
        if (imageView != null && imageView.getVisibility() == 0) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f2045p.getLayoutParams();
            rect.top = this.f2045p.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
        }
    }

    public q getItemData() {
        return this.f2039c;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0056, code lost:
        if (r11 != 0) goto L_0x005a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0117  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void initialize(androidx.appcompat.view.menu.q r10, int r11) {
        /*
            r9 = this;
            r9.f2039c = r10
            boolean r11 = r10.isVisible()
            r0 = 8
            r1 = 0
            if (r11 == 0) goto L_0x000d
            r11 = r1
            goto L_0x000e
        L_0x000d:
            r11 = r0
        L_0x000e:
            r9.setVisibility(r11)
            java.lang.CharSequence r11 = r10.f2132e
            r9.setTitle(r11)
            boolean r11 = r10.isCheckable()
            r9.setCheckable(r11)
            androidx.appcompat.view.menu.o r11 = r10.n
            boolean r11 = r11.isShortcutsVisible()
            r2 = 1
            if (r11 == 0) goto L_0x0037
            androidx.appcompat.view.menu.o r11 = r10.n
            boolean r11 = r11.isQwertyMode()
            if (r11 == 0) goto L_0x0031
            char r11 = r10.f2136j
            goto L_0x0033
        L_0x0031:
            char r11 = r10.f2134h
        L_0x0033:
            if (r11 == 0) goto L_0x0037
            r11 = r2
            goto L_0x0038
        L_0x0037:
            r11 = r1
        L_0x0038:
            androidx.appcompat.view.menu.o r3 = r10.n
            r3.isQwertyMode()
            if (r11 == 0) goto L_0x0059
            androidx.appcompat.view.menu.q r11 = r9.f2039c
            androidx.appcompat.view.menu.o r3 = r11.n
            boolean r3 = r3.isShortcutsVisible()
            if (r3 == 0) goto L_0x0059
            androidx.appcompat.view.menu.o r3 = r11.n
            boolean r3 = r3.isQwertyMode()
            if (r3 == 0) goto L_0x0054
            char r11 = r11.f2136j
            goto L_0x0056
        L_0x0054:
            char r11 = r11.f2134h
        L_0x0056:
            if (r11 == 0) goto L_0x0059
            goto L_0x005a
        L_0x0059:
            r1 = r0
        L_0x005a:
            if (r1 != 0) goto L_0x010f
            android.widget.TextView r11 = r9.f2043j
            androidx.appcompat.view.menu.q r3 = r9.f2039c
            androidx.appcompat.view.menu.o r4 = r3.n
            boolean r4 = r4.isQwertyMode()
            if (r4 == 0) goto L_0x006b
            char r4 = r3.f2136j
            goto L_0x006d
        L_0x006b:
            char r4 = r3.f2134h
        L_0x006d:
            if (r4 != 0) goto L_0x0073
            java.lang.String r0 = ""
            goto L_0x010c
        L_0x0073:
            androidx.appcompat.view.menu.o r5 = r3.n
            android.content.Context r6 = r5.getContext()
            android.content.res.Resources r6 = r6.getResources()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            android.content.Context r8 = r5.getContext()
            android.view.ViewConfiguration r8 = android.view.ViewConfiguration.get(r8)
            boolean r8 = r8.hasPermanentMenuKey()
            if (r8 == 0) goto L_0x009a
            r8 = 2131886114(0x7f120022, float:1.9406798E38)
            java.lang.String r8 = r6.getString(r8)
            r7.append(r8)
        L_0x009a:
            boolean r5 = r5.isQwertyMode()
            if (r5 == 0) goto L_0x00a3
            int r3 = r3.f2137k
            goto L_0x00a5
        L_0x00a3:
            int r3 = r3.f2135i
        L_0x00a5:
            r5 = 2131886110(0x7f12001e, float:1.940679E38)
            java.lang.String r5 = r6.getString(r5)
            r8 = 65536(0x10000, float:9.18355E-41)
            androidx.appcompat.view.menu.q.c(r3, r8, r5, r7)
            r5 = 2131886106(0x7f12001a, float:1.9406781E38)
            java.lang.String r5 = r6.getString(r5)
            r8 = 4096(0x1000, float:5.74E-42)
            androidx.appcompat.view.menu.q.c(r3, r8, r5, r7)
            r5 = 2131886105(0x7f120019, float:1.940678E38)
            java.lang.String r5 = r6.getString(r5)
            r8 = 2
            androidx.appcompat.view.menu.q.c(r3, r8, r5, r7)
            r5 = 2131886111(0x7f12001f, float:1.9406792E38)
            java.lang.String r5 = r6.getString(r5)
            androidx.appcompat.view.menu.q.c(r3, r2, r5, r7)
            r2 = 2131886113(0x7f120021, float:1.9406796E38)
            java.lang.String r2 = r6.getString(r2)
            r5 = 4
            androidx.appcompat.view.menu.q.c(r3, r5, r2, r7)
            r2 = 2131886109(0x7f12001d, float:1.9406788E38)
            java.lang.String r2 = r6.getString(r2)
            androidx.appcompat.view.menu.q.c(r3, r0, r2, r7)
            if (r4 == r0) goto L_0x0104
            r0 = 10
            if (r4 == r0) goto L_0x0100
            r0 = 32
            if (r4 == r0) goto L_0x00f5
            r7.append(r4)
            goto L_0x0108
        L_0x00f5:
            r0 = 2131886112(0x7f120020, float:1.9406794E38)
        L_0x00f8:
            java.lang.String r0 = r6.getString(r0)
            r7.append(r0)
            goto L_0x0108
        L_0x0100:
            r0 = 2131886108(0x7f12001c, float:1.9406786E38)
            goto L_0x00f8
        L_0x0104:
            r0 = 2131886107(0x7f12001b, float:1.9406784E38)
            goto L_0x00f8
        L_0x0108:
            java.lang.String r0 = r7.toString()
        L_0x010c:
            r11.setText(r0)
        L_0x010f:
            android.widget.TextView r11 = r9.f2043j
            int r11 = r11.getVisibility()
            if (r11 == r1) goto L_0x011c
            android.widget.TextView r11 = r9.f2043j
            r11.setVisibility(r1)
        L_0x011c:
            android.graphics.drawable.Drawable r11 = r10.getIcon()
            r9.setIcon(r11)
            boolean r11 = r10.isEnabled()
            r9.setEnabled(r11)
            boolean r11 = r10.hasSubMenu()
            r9.setSubMenuArrowVisible(r11)
            java.lang.CharSequence r10 = r10.f2142q
            r9.setContentDescription(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.ListMenuItemView.initialize(androidx.appcompat.view.menu.q, int):void");
    }

    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f2047r);
        TextView textView = (TextView) findViewById(R.id.title);
        this.g = textView;
        int i2 = this.f2048s;
        if (i2 != -1) {
            textView.setTextAppearance(this.f2049t, i2);
        }
        this.f2043j = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f2044o = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f2051v);
        }
        this.f2045p = (ImageView) findViewById(R.id.group_divider);
        this.f2046q = (LinearLayout) findViewById(R.id.content);
    }

    public final void onMeasure(int i2, int i3) {
        if (this.f2040d != null && this.f2050u) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f2040d.getLayoutParams();
            int i4 = layoutParams.height;
            if (i4 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i4;
            }
        }
        super.onMeasure(i2, i3);
    }

    public void setCheckable(boolean z2) {
        View view;
        CompoundButton compoundButton;
        if (z2 || this.f2041f != null || this.f2042i != null) {
            if ((this.f2039c.f2149x & 4) != 0) {
                if (this.f2041f == null) {
                    RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, this, false);
                    this.f2041f = radioButton;
                    LinearLayout linearLayout = this.f2046q;
                    if (linearLayout != null) {
                        linearLayout.addView(radioButton, -1);
                    } else {
                        addView(radioButton, -1);
                    }
                }
                compoundButton = this.f2041f;
                view = this.f2042i;
            } else {
                if (this.f2042i == null) {
                    CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, this, false);
                    this.f2042i = checkBox;
                    LinearLayout linearLayout2 = this.f2046q;
                    if (linearLayout2 != null) {
                        linearLayout2.addView(checkBox, -1);
                    } else {
                        addView(checkBox, -1);
                    }
                }
                compoundButton = this.f2042i;
                view = this.f2041f;
            }
            if (z2) {
                compoundButton.setChecked(this.f2039c.isChecked());
                if (compoundButton.getVisibility() != 0) {
                    compoundButton.setVisibility(0);
                }
                if (view != null && view.getVisibility() != 8) {
                    view.setVisibility(8);
                    return;
                }
                return;
            }
            CheckBox checkBox2 = this.f2042i;
            if (checkBox2 != null) {
                checkBox2.setVisibility(8);
            }
            RadioButton radioButton2 = this.f2041f;
            if (radioButton2 != null) {
                radioButton2.setVisibility(8);
            }
        }
    }

    public void setChecked(boolean z2) {
        CompoundButton compoundButton;
        if ((this.f2039c.f2149x & 4) != 0) {
            if (this.f2041f == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, this, false);
                this.f2041f = radioButton;
                LinearLayout linearLayout = this.f2046q;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f2041f;
        } else {
            if (this.f2042i == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, this, false);
                this.f2042i = checkBox;
                LinearLayout linearLayout2 = this.f2046q;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f2042i;
        }
        compoundButton.setChecked(z2);
    }

    public void setForceShowIcon(boolean z2) {
        this.f2054y = z2;
        this.f2050u = z2;
    }

    public void setGroupDividerEnabled(boolean z2) {
        ImageView imageView = this.f2045p;
        if (imageView != null) {
            imageView.setVisibility((this.f2052w || !z2) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z2;
        if (this.f2039c.n.getOptionalIconsVisible() || this.f2054y) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 || this.f2050u) {
            ImageView imageView = this.f2040d;
            if (imageView != null || drawable != null || this.f2050u) {
                if (imageView == null) {
                    ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, this, false);
                    this.f2040d = imageView2;
                    LinearLayout linearLayout = this.f2046q;
                    if (linearLayout != null) {
                        linearLayout.addView(imageView2, 0);
                    } else {
                        addView(imageView2, 0);
                    }
                }
                if (drawable != null || this.f2050u) {
                    ImageView imageView3 = this.f2040d;
                    if (!z2) {
                        drawable = null;
                    }
                    imageView3.setImageDrawable(drawable);
                    if (this.f2040d.getVisibility() != 0) {
                        this.f2040d.setVisibility(0);
                        return;
                    }
                    return;
                }
                this.f2040d.setVisibility(8);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        int i2;
        TextView textView;
        if (charSequence != null) {
            this.g.setText(charSequence);
            if (this.g.getVisibility() != 0) {
                textView = this.g;
                i2 = 0;
            } else {
                return;
            }
        } else {
            i2 = 8;
            if (this.g.getVisibility() != 8) {
                textView = this.g;
            } else {
                return;
            }
        }
        textView.setVisibility(i2);
    }
}
