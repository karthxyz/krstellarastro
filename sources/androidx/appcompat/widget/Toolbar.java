package androidx.appcompat.widget;

import R.c;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.support.v4.media.session.b;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.o;
import androidx.appcompat.view.menu.q;
import androidx.appcompat.view.menu.z;
import androidx.core.view.C0144b0;
import androidx.core.view.C0163l;
import androidx.core.view.C0171p;
import androidx.core.view.r;
import androidx.fragment.app.P;
import androidx.lifecycle.C0220n;
import androidx.lifecycle.C0225t;
import com.google.common.primitives.Ints;
import com.guruvashishta.brahmaved.R;
import e.C0310a;
import java.util.ArrayList;
import java.util.Iterator;
import k.C0362i;
import t0.C0402G;

public class Toolbar extends ViewGroup implements C0163l {
    private static final String TAG = "Toolbar";
    private z mActionMenuPresenterCallback;
    private OnBackInvokedCallback mBackInvokedCallback;
    private boolean mBackInvokedCallbackEnabled;
    private OnBackInvokedDispatcher mBackInvokedDispatcher;
    int mButtonGravity;
    ImageButton mCollapseButtonView;
    private CharSequence mCollapseDescription;
    private Drawable mCollapseIcon;
    private boolean mCollapsible;
    private int mContentInsetEndWithActions;
    private int mContentInsetStartWithNavigation;
    private C0093c1 mContentInsets;
    private boolean mEatingHover;
    private boolean mEatingTouch;
    View mExpandedActionView;
    private q1 mExpandedMenuPresenter;
    private int mGravity;
    private final ArrayList<View> mHiddenViews;
    private ImageView mLogoView;
    private int mMaxButtonHeight;
    m mMenuBuilderCallback;
    final C0171p mMenuHostHelper;
    ActionMenuView mMenuView;
    private final r mMenuViewItemClickListener;
    private ImageButton mNavButtonView;
    s1 mOnMenuItemClickListener;
    private C0116n mOuterActionMenuPresenter;
    private Context mPopupContext;
    private int mPopupTheme;
    private ArrayList<MenuItem> mProvidedMenuItems;
    private final Runnable mShowOverflowMenuRunnable;
    private CharSequence mSubtitleText;
    private int mSubtitleTextAppearance;
    private ColorStateList mSubtitleTextColor;
    private TextView mSubtitleTextView;
    private final int[] mTempMargins;
    private final ArrayList<View> mTempViews;
    private int mTitleMarginBottom;
    private int mTitleMarginEnd;
    private int mTitleMarginStart;
    private int mTitleMarginTop;
    private CharSequence mTitleText;
    private int mTitleTextAppearance;
    private ColorStateList mTitleTextColor;
    private TextView mTitleTextView;
    private w1 mWrapper;

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i2 = 0; i2 < menu.size(); i2++) {
            arrayList.add(menu.getItem(i2));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new C0362i(getContext());
    }

    public static int h(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int i(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(int i2, ArrayList arrayList) {
        boolean z2;
        if (getLayoutDirection() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i2, getLayoutDirection());
        arrayList.clear();
        if (z2) {
            for (int i3 = childCount - 1; i3 >= 0; i3--) {
                View childAt = getChildAt(i3);
                r1 r1Var = (r1) childAt.getLayoutParams();
                if (r1Var.f2502b == 0 && o(childAt)) {
                    int i4 = r1Var.f2501a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i4, layoutDirection) & 7;
                    if (!(absoluteGravity2 == 1 || absoluteGravity2 == 3 || absoluteGravity2 == 5)) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt2 = getChildAt(i5);
            r1 r1Var2 = (r1) childAt2.getLayoutParams();
            if (r1Var2.f2502b == 0 && o(childAt2)) {
                int i6 = r1Var2.f2501a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i6, layoutDirection2) & 7;
                if (!(absoluteGravity3 == 1 || absoluteGravity3 == 3 || absoluteGravity3 == 5)) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public void addChildrenForExpandedActionView() {
        for (int size = this.mHiddenViews.size() - 1; size >= 0; size--) {
            addView(this.mHiddenViews.get(size));
        }
        this.mHiddenViews.clear();
    }

    public void addMenuProvider(r rVar) {
        C0171p pVar = this.mMenuHostHelper;
        pVar.f2958b.add(rVar);
        pVar.f2957a.run();
    }

    public final void b(View view, boolean z2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        r1 generateDefaultLayoutParams = layoutParams == null ? generateDefaultLayoutParams() : !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (r1) layoutParams;
        generateDefaultLayoutParams.f2502b = 1;
        if (!z2 || this.mExpandedActionView == null) {
            addView(view, generateDefaultLayoutParams);
            return;
        }
        view.setLayoutParams(generateDefaultLayoutParams);
        this.mHiddenViews.add(view);
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [androidx.appcompat.widget.c1, java.lang.Object] */
    public final void c() {
        if (this.mContentInsets == null) {
            ? obj = new Object();
            obj.f2403a = 0;
            obj.f2404b = 0;
            obj.f2405c = Integer.MIN_VALUE;
            obj.f2406d = Integer.MIN_VALUE;
            obj.f2407e = 0;
            obj.f2408f = 0;
            obj.g = false;
            obj.f2409h = false;
            this.mContentInsets = obj;
        }
    }

    public boolean canShowOverflowMenu() {
        ActionMenuView actionMenuView;
        if (getVisibility() != 0 || (actionMenuView = this.mMenuView) == null || !actionMenuView.g) {
            return false;
        }
        return true;
    }

    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof r1);
    }

    public void collapseActionView() {
        q1 q1Var = this.mExpandedMenuPresenter;
        q qVar = q1Var == null ? null : q1Var.f2487d;
        if (qVar != null) {
            qVar.collapseActionView();
        }
    }

    public final void d() {
        e();
        ActionMenuView actionMenuView = this.mMenuView;
        if (actionMenuView.f2242c == null) {
            o oVar = (o) actionMenuView.getMenu();
            if (this.mExpandedMenuPresenter == null) {
                this.mExpandedMenuPresenter = new q1(this);
            }
            this.mMenuView.setExpandedActionViewsExclusive(true);
            oVar.addMenuPresenter(this.mExpandedMenuPresenter, this.mPopupContext);
            updateBackInvokedCallbackState();
        }
    }

    public void dismissPopupMenus() {
        C0116n nVar;
        ActionMenuView actionMenuView = this.mMenuView;
        if (actionMenuView != null && (nVar = actionMenuView.f2245i) != null) {
            nVar.b();
            C0106i iVar = nVar.f2455C;
            if (iVar != null && iVar.b()) {
                iVar.f2172j.dismiss();
            }
        }
    }

    public final void e() {
        if (this.mMenuView == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), (AttributeSet) null);
            this.mMenuView = actionMenuView;
            actionMenuView.setPopupTheme(this.mPopupTheme);
            this.mMenuView.setOnMenuItemClickListener(this.mMenuViewItemClickListener);
            ActionMenuView actionMenuView2 = this.mMenuView;
            z zVar = this.mActionMenuPresenterCallback;
            o1 o1Var = new o1(this);
            actionMenuView2.f2246j = zVar;
            actionMenuView2.f2247o = o1Var;
            r1 generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.f2501a = (this.mButtonGravity & 112) | 8388613;
            this.mMenuView.setLayoutParams(generateDefaultLayoutParams);
            b(this.mMenuView, false);
        }
    }

    public void ensureCollapseButtonView() {
        if (this.mCollapseButtonView == null) {
            E e2 = new E(getContext(), (AttributeSet) null, R.attr.toolbarNavigationButtonStyle);
            this.mCollapseButtonView = e2;
            e2.setImageDrawable(this.mCollapseIcon);
            this.mCollapseButtonView.setContentDescription(this.mCollapseDescription);
            r1 generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.f2501a = (this.mButtonGravity & 112) | 8388611;
            generateDefaultLayoutParams.f2502b = 2;
            this.mCollapseButtonView.setLayoutParams(generateDefaultLayoutParams);
            this.mCollapseButtonView.setOnClickListener(new C0091c(this, 1));
        }
    }

    public final void f() {
        if (this.mNavButtonView == null) {
            this.mNavButtonView = new E(getContext(), (AttributeSet) null, R.attr.toolbarNavigationButtonStyle);
            r1 generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.f2501a = (this.mButtonGravity & 112) | 8388611;
            this.mNavButtonView.setLayoutParams(generateDefaultLayoutParams);
        }
    }

    public final int g(int i2, View view) {
        int i3;
        r1 r1Var = (r1) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        if (i2 > 0) {
            i3 = (measuredHeight - i2) / 2;
        } else {
            i3 = 0;
        }
        int i4 = r1Var.f2501a & 112;
        if (!(i4 == 16 || i4 == 48 || i4 == 80)) {
            i4 = this.mGravity & 112;
        }
        if (i4 == 48) {
            return getPaddingTop() - i3;
        }
        if (i4 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - r1Var.bottomMargin) - i3;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i5 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i6 = r1Var.topMargin;
        if (i5 < i6) {
            i5 = i6;
        } else {
            int i7 = (((height - paddingBottom) - measuredHeight) - i5) - paddingTop;
            int i8 = r1Var.bottomMargin;
            if (i7 < i8) {
                i5 = Math.max(0, i5 - (i8 - i7));
            }
        }
        return paddingTop + i5;
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.mCollapseButtonView;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.mCollapseButtonView;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        C0093c1 c1Var = this.mContentInsets;
        if (c1Var == null) {
            return 0;
        }
        if (c1Var.g) {
            return c1Var.f2403a;
        }
        return c1Var.f2404b;
    }

    public int getContentInsetEndWithActions() {
        int i2 = this.mContentInsetEndWithActions;
        return i2 != Integer.MIN_VALUE ? i2 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        C0093c1 c1Var = this.mContentInsets;
        if (c1Var != null) {
            return c1Var.f2403a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        C0093c1 c1Var = this.mContentInsets;
        if (c1Var != null) {
            return c1Var.f2404b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        C0093c1 c1Var = this.mContentInsets;
        if (c1Var == null) {
            return 0;
        }
        if (c1Var.g) {
            return c1Var.f2404b;
        }
        return c1Var.f2403a;
    }

    public int getContentInsetStartWithNavigation() {
        int i2 = this.mContentInsetStartWithNavigation;
        return i2 != Integer.MIN_VALUE ? i2 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        o oVar;
        ActionMenuView actionMenuView = this.mMenuView;
        if (actionMenuView == null || (oVar = actionMenuView.f2242c) == null || !oVar.hasVisibleItems()) {
            return getContentInsetEnd();
        }
        return Math.max(getContentInsetEnd(), Math.max(this.mContentInsetEndWithActions, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.mContentInsetStartWithNavigation, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.mLogoView;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.mLogoView;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        d();
        return this.mMenuView.getMenu();
    }

    public View getNavButtonView() {
        return this.mNavButtonView;
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.mNavButtonView;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.mNavButtonView;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public C0116n getOuterActionMenuPresenter() {
        return this.mOuterActionMenuPresenter;
    }

    public Drawable getOverflowIcon() {
        d();
        return this.mMenuView.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.mPopupContext;
    }

    public int getPopupTheme() {
        return this.mPopupTheme;
    }

    public CharSequence getSubtitle() {
        return this.mSubtitleText;
    }

    public final TextView getSubtitleTextView() {
        return this.mSubtitleTextView;
    }

    public CharSequence getTitle() {
        return this.mTitleText;
    }

    public int getTitleMarginBottom() {
        return this.mTitleMarginBottom;
    }

    public int getTitleMarginEnd() {
        return this.mTitleMarginEnd;
    }

    public int getTitleMarginStart() {
        return this.mTitleMarginStart;
    }

    public int getTitleMarginTop() {
        return this.mTitleMarginTop;
    }

    public final TextView getTitleTextView() {
        return this.mTitleTextView;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, androidx.appcompat.widget.w1] */
    public C0132v0 getWrapper() {
        boolean z2;
        Drawable drawable;
        if (this.mWrapper == null) {
            ? obj = new Object();
            obj.n = 0;
            obj.f2529a = this;
            obj.f2535h = getTitle();
            obj.f2536i = getSubtitle();
            if (obj.f2535h != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            obj.g = z2;
            obj.f2534f = getNavigationIcon();
            String str = null;
            m1 f2 = m1.f(getContext(), (AttributeSet) null, C0310a.f4607a, R.attr.actionBarStyle, 0);
            obj.f2541o = f2.b(15);
            TypedArray typedArray = f2.f2451b;
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                obj.g = true;
                obj.f2535h = text;
                if ((obj.f2530b & 8) != 0) {
                    Toolbar toolbar = obj.f2529a;
                    toolbar.setTitle(text);
                    if (obj.g) {
                        C0144b0.p(toolbar.getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                obj.f2536i = text2;
                if ((obj.f2530b & 8) != 0) {
                    setSubtitle(text2);
                }
            }
            Drawable b3 = f2.b(20);
            if (b3 != null) {
                obj.f2533e = b3;
                obj.c();
            }
            Drawable b4 = f2.b(17);
            if (b4 != null) {
                obj.f2532d = b4;
                obj.c();
            }
            if (obj.f2534f == null && (drawable = obj.f2541o) != null) {
                obj.f2534f = drawable;
                int i2 = obj.f2530b & 4;
                Toolbar toolbar2 = obj.f2529a;
                if (i2 != 0) {
                    toolbar2.setNavigationIcon(drawable);
                } else {
                    toolbar2.setNavigationIcon((Drawable) null);
                }
            }
            obj.a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View inflate = LayoutInflater.from(getContext()).inflate(resourceId, this, false);
                View view = obj.f2531c;
                if (!(view == null || (obj.f2530b & 16) == 0)) {
                    removeView(view);
                }
                obj.f2531c = inflate;
                if (!(inflate == null || (obj.f2530b & 16) == 0)) {
                    addView(inflate);
                }
                obj.a(obj.f2530b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = layoutDimension;
                setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                setContentInsetsRelative(Math.max(dimensionPixelOffset, 0), Math.max(dimensionPixelOffset2, 0));
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                setTitleTextAppearance(getContext(), resourceId2);
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                setSubtitleTextAppearance(getContext(), resourceId3);
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                setPopupTheme(resourceId4);
            }
            f2.g();
            if (R.string.abc_action_bar_up_description != obj.n) {
                obj.n = R.string.abc_action_bar_up_description;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i3 = obj.n;
                    if (i3 != 0) {
                        str = getContext().getString(i3);
                    }
                    obj.f2537j = str;
                    obj.b();
                }
            }
            obj.f2537j = getNavigationContentDescription();
            setNavigationOnClickListener(new u1(obj));
            this.mWrapper = obj;
        }
        return this.mWrapper;
    }

    public boolean hasExpandedActionView() {
        q1 q1Var = this.mExpandedMenuPresenter;
        return (q1Var == null || q1Var.f2487d == null) ? false : true;
    }

    public boolean hideOverflowMenu() {
        C0116n nVar;
        ActionMenuView actionMenuView = this.mMenuView;
        if (actionMenuView == null || (nVar = actionMenuView.f2245i) == null || !nVar.b()) {
            return false;
        }
        return true;
    }

    public void inflateMenu(int i2) {
        getMenuInflater().inflate(i2, getMenu());
    }

    public void invalidateMenu() {
        Iterator<MenuItem> it = this.mProvidedMenuItems.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(it.next().getItemId());
        }
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        C0171p pVar = this.mMenuHostHelper;
        MenuInflater menuInflater = getMenuInflater();
        Iterator it2 = pVar.f2958b.iterator();
        while (it2.hasNext()) {
            ((P) ((r) it2.next())).f3174a.j(menu, menuInflater);
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.mProvidedMenuItems = currentMenuItems2;
    }

    public boolean isBackInvokedCallbackEnabled() {
        return this.mBackInvokedCallbackEnabled;
    }

    public boolean isOverflowMenuShowPending() {
        C0116n nVar;
        ActionMenuView actionMenuView = this.mMenuView;
        if (actionMenuView == null || (nVar = actionMenuView.f2245i) == null || (nVar.f2456D == null && !nVar.c())) {
            return false;
        }
        return true;
    }

    public boolean isOverflowMenuShowing() {
        C0116n nVar;
        ActionMenuView actionMenuView = this.mMenuView;
        if (actionMenuView == null || (nVar = actionMenuView.f2245i) == null || !nVar.c()) {
            return false;
        }
        return true;
    }

    public boolean isTitleTruncated() {
        Layout layout;
        TextView textView = this.mTitleTextView;
        if (textView == null || (layout = textView.getLayout()) == null) {
            return false;
        }
        int lineCount = layout.getLineCount();
        for (int i2 = 0; i2 < lineCount; i2++) {
            if (layout.getEllipsisCount(i2) > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean j(View view) {
        return view.getParent() == this || this.mHiddenViews.contains(view);
    }

    public final int k(View view, int i2, int i3, int[] iArr) {
        r1 r1Var = (r1) view.getLayoutParams();
        int i4 = r1Var.leftMargin - iArr[0];
        int max = Math.max(0, i4) + i2;
        iArr[0] = Math.max(0, -i4);
        int g = g(i3, view);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, g, max + measuredWidth, view.getMeasuredHeight() + g);
        return measuredWidth + r1Var.rightMargin + max;
    }

    public final int l(View view, int i2, int i3, int[] iArr) {
        r1 r1Var = (r1) view.getLayoutParams();
        int i4 = r1Var.rightMargin - iArr[1];
        int max = i2 - Math.max(0, i4);
        iArr[1] = Math.max(0, -i4);
        int g = g(i3, view);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, g, max, view.getMeasuredHeight() + g);
        return max - (measuredWidth + r1Var.leftMargin);
    }

    public final int m(View view, int i2, int i3, int i4, int i5, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i6 = marginLayoutParams.leftMargin - iArr[0];
        int i7 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i7) + Math.max(0, i6);
        iArr[0] = Math.max(0, -i6);
        iArr[1] = Math.max(0, -i7);
        view.measure(ViewGroup.getChildMeasureSpec(i2, getPaddingRight() + getPaddingLeft() + max + i3, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i4, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i5, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    public final void n(View view, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i3, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i4, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i5 >= 0) {
            if (mode != 0) {
                i5 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i5);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, Ints.MAX_POWER_OF_TWO);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean o(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        updateBackInvokedCallbackState();
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.mShowOverflowMenuRunnable);
        updateBackInvokedCallbackState();
    }

    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.mEatingHover = false;
        }
        if (!this.mEatingHover) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.mEatingHover = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.mEatingHover = false;
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:108:0x028f A[LOOP:0: B:107:0x028d->B:108:0x028f, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x02b1 A[LOOP:1: B:110:0x02af->B:111:0x02b1, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x02d7 A[LOOP:2: B:113:0x02d5->B:114:0x02d7, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x0318  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x0328 A[LOOP:3: B:121:0x0326->B:122:0x0328, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00f7  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00fc  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0114  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0123  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0126  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x012a  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x012d  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0160  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0198  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x01a7  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0217  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            r18 = this;
            r0 = r18
            int r1 = r18.getLayoutDirection()
            r2 = 0
            r3 = 1
            if (r1 != r3) goto L_0x000c
            r1 = r3
            goto L_0x000d
        L_0x000c:
            r1 = r2
        L_0x000d:
            int r4 = r18.getWidth()
            int r5 = r18.getHeight()
            int r6 = r18.getPaddingLeft()
            int r7 = r18.getPaddingRight()
            int r8 = r18.getPaddingTop()
            int r9 = r18.getPaddingBottom()
            int r10 = r4 - r7
            int[] r11 = r0.mTempMargins
            r11[r3] = r2
            r11[r2] = r2
            java.util.WeakHashMap r12 = androidx.core.view.C0144b0.f2916a
            int r12 = r18.getMinimumHeight()
            if (r12 < 0) goto L_0x003c
            int r13 = r23 - r21
            int r12 = java.lang.Math.min(r12, r13)
            goto L_0x003d
        L_0x003c:
            r12 = r2
        L_0x003d:
            android.widget.ImageButton r13 = r0.mNavButtonView
            boolean r13 = r0.o(r13)
            if (r13 == 0) goto L_0x0056
            android.widget.ImageButton r13 = r0.mNavButtonView
            if (r1 == 0) goto L_0x0050
            int r13 = r0.l(r13, r10, r12, r11)
            r14 = r13
            r13 = r6
            goto L_0x0058
        L_0x0050:
            int r13 = r0.k(r13, r6, r12, r11)
        L_0x0054:
            r14 = r10
            goto L_0x0058
        L_0x0056:
            r13 = r6
            goto L_0x0054
        L_0x0058:
            android.widget.ImageButton r15 = r0.mCollapseButtonView
            boolean r15 = r0.o(r15)
            if (r15 == 0) goto L_0x006d
            android.widget.ImageButton r15 = r0.mCollapseButtonView
            if (r1 == 0) goto L_0x0069
            int r14 = r0.l(r15, r14, r12, r11)
            goto L_0x006d
        L_0x0069:
            int r13 = r0.k(r15, r13, r12, r11)
        L_0x006d:
            androidx.appcompat.widget.ActionMenuView r15 = r0.mMenuView
            boolean r15 = r0.o(r15)
            if (r15 == 0) goto L_0x0082
            androidx.appcompat.widget.ActionMenuView r15 = r0.mMenuView
            if (r1 == 0) goto L_0x007e
            int r13 = r0.k(r15, r13, r12, r11)
            goto L_0x0082
        L_0x007e:
            int r14 = r0.l(r15, r14, r12, r11)
        L_0x0082:
            int r15 = r18.getCurrentContentInsetLeft()
            int r16 = r18.getCurrentContentInsetRight()
            int r3 = r15 - r13
            int r3 = java.lang.Math.max(r2, r3)
            r11[r2] = r3
            int r3 = r10 - r14
            int r3 = r16 - r3
            int r3 = java.lang.Math.max(r2, r3)
            r17 = 1
            r11[r17] = r3
            int r3 = java.lang.Math.max(r13, r15)
            int r10 = r10 - r16
            int r10 = java.lang.Math.min(r14, r10)
            android.view.View r13 = r0.mExpandedActionView
            boolean r13 = r0.o(r13)
            if (r13 == 0) goto L_0x00bd
            android.view.View r13 = r0.mExpandedActionView
            if (r1 == 0) goto L_0x00b9
            int r10 = r0.l(r13, r10, r12, r11)
            goto L_0x00bd
        L_0x00b9:
            int r3 = r0.k(r13, r3, r12, r11)
        L_0x00bd:
            android.widget.ImageView r13 = r0.mLogoView
            boolean r13 = r0.o(r13)
            if (r13 == 0) goto L_0x00d2
            android.widget.ImageView r13 = r0.mLogoView
            if (r1 == 0) goto L_0x00ce
            int r10 = r0.l(r13, r10, r12, r11)
            goto L_0x00d2
        L_0x00ce:
            int r3 = r0.k(r13, r3, r12, r11)
        L_0x00d2:
            android.widget.TextView r13 = r0.mTitleTextView
            boolean r13 = r0.o(r13)
            android.widget.TextView r14 = r0.mSubtitleTextView
            boolean r14 = r0.o(r14)
            if (r13 == 0) goto L_0x00f7
            android.widget.TextView r15 = r0.mTitleTextView
            android.view.ViewGroup$LayoutParams r15 = r15.getLayoutParams()
            androidx.appcompat.widget.r1 r15 = (androidx.appcompat.widget.r1) r15
            int r2 = r15.topMargin
            r22 = r7
            android.widget.TextView r7 = r0.mTitleTextView
            int r7 = r7.getMeasuredHeight()
            int r7 = r7 + r2
            int r2 = r15.bottomMargin
            int r2 = r2 + r7
            goto L_0x00fa
        L_0x00f7:
            r22 = r7
            r2 = 0
        L_0x00fa:
            if (r14 == 0) goto L_0x0114
            android.widget.TextView r7 = r0.mSubtitleTextView
            android.view.ViewGroup$LayoutParams r7 = r7.getLayoutParams()
            androidx.appcompat.widget.r1 r7 = (androidx.appcompat.widget.r1) r7
            int r15 = r7.topMargin
            r16 = r4
            android.widget.TextView r4 = r0.mSubtitleTextView
            int r4 = r4.getMeasuredHeight()
            int r4 = r4 + r15
            int r7 = r7.bottomMargin
            int r4 = r4 + r7
            int r2 = r2 + r4
            goto L_0x0116
        L_0x0114:
            r16 = r4
        L_0x0116:
            if (r13 != 0) goto L_0x0121
            if (r14 == 0) goto L_0x011b
            goto L_0x0121
        L_0x011b:
            r17 = r6
            r21 = r12
            goto L_0x0280
        L_0x0121:
            if (r13 == 0) goto L_0x0126
            android.widget.TextView r4 = r0.mTitleTextView
            goto L_0x0128
        L_0x0126:
            android.widget.TextView r4 = r0.mSubtitleTextView
        L_0x0128:
            if (r14 == 0) goto L_0x012d
            android.widget.TextView r7 = r0.mSubtitleTextView
            goto L_0x012f
        L_0x012d:
            android.widget.TextView r7 = r0.mTitleTextView
        L_0x012f:
            android.view.ViewGroup$LayoutParams r4 = r4.getLayoutParams()
            androidx.appcompat.widget.r1 r4 = (androidx.appcompat.widget.r1) r4
            android.view.ViewGroup$LayoutParams r7 = r7.getLayoutParams()
            androidx.appcompat.widget.r1 r7 = (androidx.appcompat.widget.r1) r7
            if (r13 == 0) goto L_0x0145
            android.widget.TextView r15 = r0.mTitleTextView
            int r15 = r15.getMeasuredWidth()
            if (r15 > 0) goto L_0x014f
        L_0x0145:
            if (r14 == 0) goto L_0x0153
            android.widget.TextView r15 = r0.mSubtitleTextView
            int r15 = r15.getMeasuredWidth()
            if (r15 <= 0) goto L_0x0153
        L_0x014f:
            r17 = r6
            r15 = 1
            goto L_0x0156
        L_0x0153:
            r17 = r6
            r15 = 0
        L_0x0156:
            int r6 = r0.mGravity
            r6 = r6 & 112(0x70, float:1.57E-43)
            r21 = r12
            r12 = 48
            if (r6 == r12) goto L_0x0198
            r12 = 80
            if (r6 == r12) goto L_0x018c
            int r6 = r5 - r8
            int r6 = r6 - r9
            int r6 = r6 - r2
            int r6 = r6 / 2
            int r12 = r4.topMargin
            r23 = r3
            int r3 = r0.mTitleMarginTop
            int r12 = r12 + r3
            if (r6 >= r12) goto L_0x0175
            r6 = r12
            goto L_0x018a
        L_0x0175:
            int r5 = r5 - r9
            int r5 = r5 - r2
            int r5 = r5 - r6
            int r5 = r5 - r8
            int r2 = r4.bottomMargin
            int r3 = r0.mTitleMarginBottom
            int r2 = r2 + r3
            if (r5 >= r2) goto L_0x018a
            int r2 = r7.bottomMargin
            int r2 = r2 + r3
            int r2 = r2 - r5
            int r6 = r6 - r2
            r2 = 0
            int r6 = java.lang.Math.max(r2, r6)
        L_0x018a:
            int r8 = r8 + r6
            goto L_0x01a5
        L_0x018c:
            r23 = r3
            int r5 = r5 - r9
            int r3 = r7.bottomMargin
            int r5 = r5 - r3
            int r3 = r0.mTitleMarginBottom
            int r5 = r5 - r3
            int r8 = r5 - r2
            goto L_0x01a5
        L_0x0198:
            r23 = r3
            int r2 = r18.getPaddingTop()
            int r3 = r4.topMargin
            int r2 = r2 + r3
            int r3 = r0.mTitleMarginTop
            int r8 = r2 + r3
        L_0x01a5:
            if (r1 == 0) goto L_0x0217
            if (r15 == 0) goto L_0x01ad
            int r1 = r0.mTitleMarginStart
        L_0x01ab:
            r2 = 1
            goto L_0x01af
        L_0x01ad:
            r1 = 0
            goto L_0x01ab
        L_0x01af:
            r3 = r11[r2]
            int r1 = r1 - r3
            r3 = 0
            int r4 = java.lang.Math.max(r3, r1)
            int r10 = r10 - r4
            int r1 = -r1
            int r1 = java.lang.Math.max(r3, r1)
            r11[r2] = r1
            if (r13 == 0) goto L_0x01e5
            android.widget.TextView r1 = r0.mTitleTextView
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            androidx.appcompat.widget.r1 r1 = (androidx.appcompat.widget.r1) r1
            android.widget.TextView r2 = r0.mTitleTextView
            int r2 = r2.getMeasuredWidth()
            int r2 = r10 - r2
            android.widget.TextView r3 = r0.mTitleTextView
            int r3 = r3.getMeasuredHeight()
            int r3 = r3 + r8
            android.widget.TextView r4 = r0.mTitleTextView
            r4.layout(r2, r8, r10, r3)
            int r4 = r0.mTitleMarginEnd
            int r2 = r2 - r4
            int r1 = r1.bottomMargin
            int r8 = r3 + r1
            goto L_0x01e6
        L_0x01e5:
            r2 = r10
        L_0x01e6:
            if (r14 == 0) goto L_0x020c
            android.widget.TextView r1 = r0.mSubtitleTextView
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            androidx.appcompat.widget.r1 r1 = (androidx.appcompat.widget.r1) r1
            int r1 = r1.topMargin
            int r8 = r8 + r1
            android.widget.TextView r1 = r0.mSubtitleTextView
            int r1 = r1.getMeasuredWidth()
            int r1 = r10 - r1
            android.widget.TextView r3 = r0.mSubtitleTextView
            int r3 = r3.getMeasuredHeight()
            int r3 = r3 + r8
            android.widget.TextView r4 = r0.mSubtitleTextView
            r4.layout(r1, r8, r10, r3)
            int r1 = r0.mTitleMarginEnd
            int r1 = r10 - r1
            goto L_0x020d
        L_0x020c:
            r1 = r10
        L_0x020d:
            if (r15 == 0) goto L_0x0214
            int r1 = java.lang.Math.min(r2, r1)
            r10 = r1
        L_0x0214:
            r3 = r23
            goto L_0x0280
        L_0x0217:
            if (r15 == 0) goto L_0x021d
            int r1 = r0.mTitleMarginStart
        L_0x021b:
            r2 = 0
            goto L_0x021f
        L_0x021d:
            r1 = 0
            goto L_0x021b
        L_0x021f:
            r3 = r11[r2]
            int r1 = r1 - r3
            int r3 = java.lang.Math.max(r2, r1)
            int r3 = r3 + r23
            int r1 = -r1
            int r1 = java.lang.Math.max(r2, r1)
            r11[r2] = r1
            if (r13 == 0) goto L_0x0254
            android.widget.TextView r1 = r0.mTitleTextView
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            androidx.appcompat.widget.r1 r1 = (androidx.appcompat.widget.r1) r1
            android.widget.TextView r2 = r0.mTitleTextView
            int r2 = r2.getMeasuredWidth()
            int r2 = r2 + r3
            android.widget.TextView r4 = r0.mTitleTextView
            int r4 = r4.getMeasuredHeight()
            int r4 = r4 + r8
            android.widget.TextView r5 = r0.mTitleTextView
            r5.layout(r3, r8, r2, r4)
            int r5 = r0.mTitleMarginEnd
            int r2 = r2 + r5
            int r1 = r1.bottomMargin
            int r8 = r4 + r1
            goto L_0x0255
        L_0x0254:
            r2 = r3
        L_0x0255:
            if (r14 == 0) goto L_0x0279
            android.widget.TextView r1 = r0.mSubtitleTextView
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            androidx.appcompat.widget.r1 r1 = (androidx.appcompat.widget.r1) r1
            int r1 = r1.topMargin
            int r8 = r8 + r1
            android.widget.TextView r1 = r0.mSubtitleTextView
            int r1 = r1.getMeasuredWidth()
            int r1 = r1 + r3
            android.widget.TextView r4 = r0.mSubtitleTextView
            int r4 = r4.getMeasuredHeight()
            int r4 = r4 + r8
            android.widget.TextView r5 = r0.mSubtitleTextView
            r5.layout(r3, r8, r1, r4)
            int r4 = r0.mTitleMarginEnd
            int r1 = r1 + r4
            goto L_0x027a
        L_0x0279:
            r1 = r3
        L_0x027a:
            if (r15 == 0) goto L_0x0280
            int r3 = java.lang.Math.max(r2, r1)
        L_0x0280:
            java.util.ArrayList<android.view.View> r1 = r0.mTempViews
            r2 = 3
            r0.a(r2, r1)
            java.util.ArrayList<android.view.View> r1 = r0.mTempViews
            int r1 = r1.size()
            r2 = 0
        L_0x028d:
            if (r2 >= r1) goto L_0x02a0
            java.util.ArrayList<android.view.View> r4 = r0.mTempViews
            java.lang.Object r4 = r4.get(r2)
            android.view.View r4 = (android.view.View) r4
            r12 = r21
            int r3 = r0.k(r4, r3, r12, r11)
            r4 = 1
            int r2 = r2 + r4
            goto L_0x028d
        L_0x02a0:
            r12 = r21
            java.util.ArrayList<android.view.View> r1 = r0.mTempViews
            r2 = 5
            r0.a(r2, r1)
            java.util.ArrayList<android.view.View> r1 = r0.mTempViews
            int r1 = r1.size()
            r2 = 0
        L_0x02af:
            if (r2 >= r1) goto L_0x02c0
            java.util.ArrayList<android.view.View> r4 = r0.mTempViews
            java.lang.Object r4 = r4.get(r2)
            android.view.View r4 = (android.view.View) r4
            int r10 = r0.l(r4, r10, r12, r11)
            r4 = 1
            int r2 = r2 + r4
            goto L_0x02af
        L_0x02c0:
            r4 = 1
            java.util.ArrayList<android.view.View> r1 = r0.mTempViews
            r0.a(r4, r1)
            java.util.ArrayList<android.view.View> r1 = r0.mTempViews
            r2 = 0
            r5 = r11[r2]
            r2 = r11[r4]
            int r4 = r1.size()
            r6 = r2
            r7 = r5
            r2 = 0
            r5 = 0
        L_0x02d5:
            if (r2 >= r4) goto L_0x0308
            java.lang.Object r8 = r1.get(r2)
            android.view.View r8 = (android.view.View) r8
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            androidx.appcompat.widget.r1 r9 = (androidx.appcompat.widget.r1) r9
            int r13 = r9.leftMargin
            int r13 = r13 - r7
            int r7 = r9.rightMargin
            int r7 = r7 - r6
            r6 = 0
            int r9 = java.lang.Math.max(r6, r13)
            int r14 = java.lang.Math.max(r6, r7)
            int r13 = -r13
            int r13 = java.lang.Math.max(r6, r13)
            int r7 = -r7
            int r7 = java.lang.Math.max(r6, r7)
            int r8 = r8.getMeasuredWidth()
            int r8 = r8 + r9
            int r8 = r8 + r14
            int r5 = r5 + r8
            r8 = 1
            int r2 = r2 + r8
            r6 = r7
            r7 = r13
            goto L_0x02d5
        L_0x0308:
            r6 = 0
            int r4 = r16 - r17
            int r4 = r4 - r22
            int r4 = r4 / 2
            int r4 = r4 + r17
            int r1 = r5 / 2
            int r4 = r4 - r1
            int r5 = r5 + r4
            if (r4 >= r3) goto L_0x0318
            goto L_0x031f
        L_0x0318:
            if (r5 <= r10) goto L_0x031e
            int r5 = r5 - r10
            int r3 = r4 - r5
            goto L_0x031f
        L_0x031e:
            r3 = r4
        L_0x031f:
            java.util.ArrayList<android.view.View> r1 = r0.mTempViews
            int r1 = r1.size()
            r2 = r6
        L_0x0326:
            if (r2 >= r1) goto L_0x0337
            java.util.ArrayList<android.view.View> r4 = r0.mTempViews
            java.lang.Object r4 = r4.get(r2)
            android.view.View r4 = (android.view.View) r4
            int r3 = r0.k(r4, r3, r12, r11)
            r4 = 1
            int r2 = r2 + r4
            goto L_0x0326
        L_0x0337:
            java.util.ArrayList<android.view.View> r1 = r0.mTempViews
            r1.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    public void onMeasure(int i2, int i3) {
        char c3;
        char c4;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int[] iArr = this.mTempMargins;
        boolean z2 = E1.f2273a;
        int i11 = 0;
        if (getLayoutDirection() == 1) {
            c4 = 1;
            c3 = 0;
        } else {
            c3 = 1;
            c4 = 0;
        }
        if (o(this.mNavButtonView)) {
            n(this.mNavButtonView, i2, 0, i3, this.mMaxButtonHeight);
            i6 = h(this.mNavButtonView) + this.mNavButtonView.getMeasuredWidth();
            i5 = Math.max(0, i(this.mNavButtonView) + this.mNavButtonView.getMeasuredHeight());
            i4 = View.combineMeasuredStates(0, this.mNavButtonView.getMeasuredState());
        } else {
            i6 = 0;
            i5 = 0;
            i4 = 0;
        }
        if (o(this.mCollapseButtonView)) {
            n(this.mCollapseButtonView, i2, 0, i3, this.mMaxButtonHeight);
            i6 = h(this.mCollapseButtonView) + this.mCollapseButtonView.getMeasuredWidth();
            i5 = Math.max(i5, i(this.mCollapseButtonView) + this.mCollapseButtonView.getMeasuredHeight());
            i4 = View.combineMeasuredStates(i4, this.mCollapseButtonView.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = Math.max(currentContentInsetStart, i6);
        iArr[c4] = Math.max(0, currentContentInsetStart - i6);
        if (o(this.mMenuView)) {
            n(this.mMenuView, i2, max, i3, this.mMaxButtonHeight);
            i7 = h(this.mMenuView) + this.mMenuView.getMeasuredWidth();
            i5 = Math.max(i5, i(this.mMenuView) + this.mMenuView.getMeasuredHeight());
            i4 = View.combineMeasuredStates(i4, this.mMenuView.getMeasuredState());
        } else {
            i7 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max2 = max + Math.max(currentContentInsetEnd, i7);
        iArr[c3] = Math.max(0, currentContentInsetEnd - i7);
        if (o(this.mExpandedActionView)) {
            max2 += m(this.mExpandedActionView, i2, max2, i3, 0, iArr);
            i5 = Math.max(i5, i(this.mExpandedActionView) + this.mExpandedActionView.getMeasuredHeight());
            i4 = View.combineMeasuredStates(i4, this.mExpandedActionView.getMeasuredState());
        }
        if (o(this.mLogoView)) {
            max2 += m(this.mLogoView, i2, max2, i3, 0, iArr);
            i5 = Math.max(i5, i(this.mLogoView) + this.mLogoView.getMeasuredHeight());
            i4 = View.combineMeasuredStates(i4, this.mLogoView.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (((r1) childAt.getLayoutParams()).f2502b == 0 && o(childAt)) {
                View view = childAt;
                max2 += m(childAt, i2, max2, i3, 0, iArr);
                i5 = Math.max(i5, i(view) + view.getMeasuredHeight());
                i4 = View.combineMeasuredStates(i4, view.getMeasuredState());
            }
        }
        int i13 = this.mTitleMarginTop + this.mTitleMarginBottom;
        int i14 = this.mTitleMarginStart + this.mTitleMarginEnd;
        if (o(this.mTitleTextView)) {
            m(this.mTitleTextView, i2, max2 + i14, i3, i13, iArr);
            int h2 = h(this.mTitleTextView) + this.mTitleTextView.getMeasuredWidth();
            i8 = i(this.mTitleTextView) + this.mTitleTextView.getMeasuredHeight();
            i10 = View.combineMeasuredStates(i4, this.mTitleTextView.getMeasuredState());
            i9 = h2;
        } else {
            i8 = 0;
            i10 = i4;
            i9 = 0;
        }
        if (o(this.mSubtitleTextView)) {
            i9 = Math.max(i9, m(this.mSubtitleTextView, i2, max2 + i14, i3, i8 + i13, iArr));
            i8 = i(this.mSubtitleTextView) + this.mSubtitleTextView.getMeasuredHeight() + i8;
            i10 = View.combineMeasuredStates(i10, this.mSubtitleTextView.getMeasuredState());
        } else {
            int i15 = i10;
        }
        int max3 = Math.max(i5, i8);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + max3;
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight + max2 + i9, getSuggestedMinimumWidth()), i2, -16777216 & i10);
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i3, i10 << 16);
        if (this.mCollapsible) {
            int childCount2 = getChildCount();
            int i16 = 0;
            while (true) {
                if (i16 >= childCount2) {
                    break;
                }
                View childAt2 = getChildAt(i16);
                if (o(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                    break;
                }
                i16++;
            }
        }
        i11 = resolveSizeAndState2;
        setMeasuredDimension(resolveSizeAndState, i11);
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        o oVar;
        MenuItem findItem;
        if (!(parcelable instanceof t1)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        t1 t1Var = (t1) parcelable;
        super.onRestoreInstanceState(t1Var.getSuperState());
        ActionMenuView actionMenuView = this.mMenuView;
        if (actionMenuView != null) {
            oVar = actionMenuView.f2242c;
        } else {
            oVar = null;
        }
        int i2 = t1Var.f2512c;
        if (!(i2 == 0 || this.mExpandedMenuPresenter == null || oVar == null || (findItem = oVar.findItem(i2)) == null)) {
            findItem.expandActionView();
        }
        if (t1Var.f2513d) {
            removeCallbacks(this.mShowOverflowMenuRunnable);
            post(this.mShowOverflowMenuRunnable);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0027, code lost:
        if (r1 != Integer.MIN_VALUE) goto L_0x002c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x003a, code lost:
        if (r1 != Integer.MIN_VALUE) goto L_0x002c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onRtlPropertiesChanged(int r3) {
        /*
            r2 = this;
            super.onRtlPropertiesChanged(r3)
            r2.c()
            androidx.appcompat.widget.c1 r0 = r2.mContentInsets
            r1 = 1
            if (r3 != r1) goto L_0x000c
            goto L_0x000d
        L_0x000c:
            r1 = 0
        L_0x000d:
            boolean r3 = r0.g
            if (r1 != r3) goto L_0x0012
            goto L_0x0045
        L_0x0012:
            r0.g = r1
            boolean r3 = r0.f2409h
            if (r3 == 0) goto L_0x003d
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 == 0) goto L_0x002f
            int r1 = r0.f2406d
            if (r1 == r3) goto L_0x0021
            goto L_0x0023
        L_0x0021:
            int r1 = r0.f2407e
        L_0x0023:
            r0.f2403a = r1
            int r1 = r0.f2405c
            if (r1 == r3) goto L_0x002a
            goto L_0x002c
        L_0x002a:
            int r1 = r0.f2408f
        L_0x002c:
            r0.f2404b = r1
            goto L_0x0045
        L_0x002f:
            int r1 = r0.f2405c
            if (r1 == r3) goto L_0x0034
            goto L_0x0036
        L_0x0034:
            int r1 = r0.f2407e
        L_0x0036:
            r0.f2403a = r1
            int r1 = r0.f2406d
            if (r1 == r3) goto L_0x002a
            goto L_0x002c
        L_0x003d:
            int r3 = r0.f2407e
            r0.f2403a = r3
            int r3 = r0.f2408f
            r0.f2404b = r3
        L_0x0045:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onRtlPropertiesChanged(int):void");
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.os.Parcelable, R.c, androidx.appcompat.widget.t1] */
    public Parcelable onSaveInstanceState() {
        q qVar;
        ? cVar = new c(super.onSaveInstanceState());
        q1 q1Var = this.mExpandedMenuPresenter;
        if (!(q1Var == null || (qVar = q1Var.f2487d) == null)) {
            cVar.f2512c = qVar.f2128a;
        }
        cVar.f2513d = isOverflowMenuShowing();
        return cVar;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.mEatingTouch = false;
        }
        if (!this.mEatingTouch) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.mEatingTouch = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.mEatingTouch = false;
        }
        return true;
    }

    public void removeChildrenForExpandedActionView() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (!(((r1) childAt.getLayoutParams()).f2502b == 2 || childAt == this.mMenuView)) {
                removeViewAt(childCount);
                this.mHiddenViews.add(childAt);
            }
        }
    }

    public void removeMenuProvider(r rVar) {
        this.mMenuHostHelper.d(rVar);
    }

    public void setBackInvokedCallbackEnabled(boolean z2) {
        if (this.mBackInvokedCallbackEnabled != z2) {
            this.mBackInvokedCallbackEnabled = z2;
            updateBackInvokedCallbackState();
        }
    }

    public void setCollapseContentDescription(int i2) {
        setCollapseContentDescription(i2 != 0 ? getContext().getText(i2) : null);
    }

    public void setCollapseIcon(int i2) {
        setCollapseIcon(C0402G.o(getContext(), i2));
    }

    public void setCollapsible(boolean z2) {
        this.mCollapsible = z2;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i2) {
        if (i2 < 0) {
            i2 = Integer.MIN_VALUE;
        }
        if (i2 != this.mContentInsetEndWithActions) {
            this.mContentInsetEndWithActions = i2;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i2) {
        if (i2 < 0) {
            i2 = Integer.MIN_VALUE;
        }
        if (i2 != this.mContentInsetStartWithNavigation) {
            this.mContentInsetStartWithNavigation = i2;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetsAbsolute(int i2, int i3) {
        c();
        C0093c1 c1Var = this.mContentInsets;
        c1Var.f2409h = false;
        if (i2 != Integer.MIN_VALUE) {
            c1Var.f2407e = i2;
            c1Var.f2403a = i2;
        }
        if (i3 != Integer.MIN_VALUE) {
            c1Var.f2408f = i3;
            c1Var.f2404b = i3;
        }
    }

    public void setContentInsetsRelative(int i2, int i3) {
        c();
        this.mContentInsets.a(i2, i3);
    }

    public void setLogo(int i2) {
        setLogo(C0402G.o(getContext(), i2));
    }

    public void setLogoDescription(int i2) {
        setLogoDescription(getContext().getText(i2));
    }

    public void setMenu(o oVar, C0116n nVar) {
        if (oVar != null || this.mMenuView != null) {
            e();
            o oVar2 = this.mMenuView.f2242c;
            if (oVar2 != oVar) {
                if (oVar2 != null) {
                    oVar2.removeMenuPresenter(this.mOuterActionMenuPresenter);
                    oVar2.removeMenuPresenter(this.mExpandedMenuPresenter);
                }
                if (this.mExpandedMenuPresenter == null) {
                    this.mExpandedMenuPresenter = new q1(this);
                }
                nVar.f2475z = true;
                if (oVar != null) {
                    oVar.addMenuPresenter(nVar, this.mPopupContext);
                    oVar.addMenuPresenter(this.mExpandedMenuPresenter, this.mPopupContext);
                } else {
                    nVar.initForMenu(this.mPopupContext, (o) null);
                    this.mExpandedMenuPresenter.initForMenu(this.mPopupContext, (o) null);
                    nVar.updateMenuView(true);
                    this.mExpandedMenuPresenter.updateMenuView(true);
                }
                this.mMenuView.setPopupTheme(this.mPopupTheme);
                this.mMenuView.setPresenter(nVar);
                this.mOuterActionMenuPresenter = nVar;
                updateBackInvokedCallbackState();
            }
        }
    }

    public void setMenuCallbacks(z zVar, m mVar) {
        this.mActionMenuPresenterCallback = zVar;
        this.mMenuBuilderCallback = mVar;
        ActionMenuView actionMenuView = this.mMenuView;
        if (actionMenuView != null) {
            actionMenuView.f2246j = zVar;
            actionMenuView.f2247o = mVar;
        }
    }

    public void setNavigationContentDescription(int i2) {
        setNavigationContentDescription(i2 != 0 ? getContext().getText(i2) : null);
    }

    public void setNavigationIcon(int i2) {
        setNavigationIcon(C0402G.o(getContext(), i2));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        f();
        this.mNavButtonView.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(s1 s1Var) {
    }

    public void setOverflowIcon(Drawable drawable) {
        d();
        this.mMenuView.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i2) {
        if (this.mPopupTheme != i2) {
            this.mPopupTheme = i2;
            if (i2 == 0) {
                this.mPopupContext = getContext();
            } else {
                this.mPopupContext = new ContextThemeWrapper(getContext(), i2);
            }
        }
    }

    public void setSubtitle(int i2) {
        setSubtitle(getContext().getText(i2));
    }

    public void setSubtitleTextAppearance(Context context, int i2) {
        this.mSubtitleTextAppearance = i2;
        TextView textView = this.mSubtitleTextView;
        if (textView != null) {
            textView.setTextAppearance(context, i2);
        }
    }

    public void setSubtitleTextColor(int i2) {
        setSubtitleTextColor(ColorStateList.valueOf(i2));
    }

    public void setTitle(int i2) {
        setTitle(getContext().getText(i2));
    }

    public void setTitleMargin(int i2, int i3, int i4, int i5) {
        this.mTitleMarginStart = i2;
        this.mTitleMarginTop = i3;
        this.mTitleMarginEnd = i4;
        this.mTitleMarginBottom = i5;
        requestLayout();
    }

    public void setTitleMarginBottom(int i2) {
        this.mTitleMarginBottom = i2;
        requestLayout();
    }

    public void setTitleMarginEnd(int i2) {
        this.mTitleMarginEnd = i2;
        requestLayout();
    }

    public void setTitleMarginStart(int i2) {
        this.mTitleMarginStart = i2;
        requestLayout();
    }

    public void setTitleMarginTop(int i2) {
        this.mTitleMarginTop = i2;
        requestLayout();
    }

    public void setTitleTextAppearance(Context context, int i2) {
        this.mTitleTextAppearance = i2;
        TextView textView = this.mTitleTextView;
        if (textView != null) {
            textView.setTextAppearance(context, i2);
        }
    }

    public void setTitleTextColor(int i2) {
        setTitleTextColor(ColorStateList.valueOf(i2));
    }

    public boolean showOverflowMenu() {
        C0116n nVar;
        ActionMenuView actionMenuView = this.mMenuView;
        if (actionMenuView == null || (nVar = actionMenuView.f2245i) == null || !nVar.d()) {
            return false;
        }
        return true;
    }

    public void updateBackInvokedCallbackState() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher a3 = p1.a(this);
            boolean z2 = hasExpandedActionView() && a3 != null && isAttachedToWindow() && this.mBackInvokedCallbackEnabled;
            if (z2 && this.mBackInvokedDispatcher == null) {
                if (this.mBackInvokedCallback == null) {
                    this.mBackInvokedCallback = p1.b(new n1(this, 0));
                }
                p1.c(a3, this.mBackInvokedCallback);
            } else if (!z2 && (onBackInvokedDispatcher = this.mBackInvokedDispatcher) != null) {
                p1.d(onBackInvokedDispatcher, this.mBackInvokedCallback);
                a3 = null;
            } else {
                return;
            }
            this.mBackInvokedDispatcher = a3;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.mGravity = 8388627;
        this.mTempViews = new ArrayList<>();
        this.mHiddenViews = new ArrayList<>();
        this.mTempMargins = new int[2];
        this.mMenuHostHelper = new C0171p(new n1(this, 1));
        this.mProvidedMenuItems = new ArrayList<>();
        this.mMenuViewItemClickListener = new o1(this);
        this.mShowOverflowMenuRunnable = new E0(2, this);
        Context context2 = getContext();
        int[] iArr = C0310a.f4629y;
        m1 f2 = m1.f(context2, attributeSet, iArr, i2, 0);
        C0144b0.n(this, context, iArr, attributeSet, f2.f2451b, i2);
        TypedArray typedArray = f2.f2451b;
        this.mTitleTextAppearance = typedArray.getResourceId(28, 0);
        this.mSubtitleTextAppearance = typedArray.getResourceId(19, 0);
        this.mGravity = typedArray.getInteger(0, this.mGravity);
        this.mButtonGravity = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.mTitleMarginBottom = dimensionPixelOffset;
        this.mTitleMarginTop = dimensionPixelOffset;
        this.mTitleMarginEnd = dimensionPixelOffset;
        this.mTitleMarginStart = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.mTitleMarginStart = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.mTitleMarginEnd = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.mTitleMarginTop = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.mTitleMarginBottom = dimensionPixelOffset5;
        }
        this.mMaxButtonHeight = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        c();
        C0093c1 c1Var = this.mContentInsets;
        c1Var.f2409h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            c1Var.f2407e = dimensionPixelSize;
            c1Var.f2403a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            c1Var.f2408f = dimensionPixelSize2;
            c1Var.f2404b = dimensionPixelSize2;
        }
        if (!(dimensionPixelOffset6 == Integer.MIN_VALUE && dimensionPixelOffset7 == Integer.MIN_VALUE)) {
            c1Var.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.mContentInsetStartWithNavigation = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.mContentInsetEndWithActions = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.mCollapseIcon = f2.b(4);
        this.mCollapseDescription = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.mPopupContext = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable b3 = f2.b(16);
        if (b3 != null) {
            setNavigationIcon(b3);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable b4 = f2.b(11);
        if (b4 != null) {
            setLogo(b4);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(f2.a(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(f2.a(20));
        }
        if (typedArray.hasValue(14)) {
            inflateMenu(typedArray.getResourceId(14, 0));
        }
        f2.g();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.ViewGroup$MarginLayoutParams, androidx.appcompat.widget.r1] */
    public r1 generateDefaultLayoutParams() {
        ? marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.f2502b = 0;
        marginLayoutParams.f2501a = 8388627;
        return marginLayoutParams;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            ensureCollapseButtonView();
        }
        ImageButton imageButton = this.mCollapseButtonView;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            ensureCollapseButtonView();
            this.mCollapseButtonView.setImageDrawable(drawable);
            return;
        }
        ImageButton imageButton = this.mCollapseButtonView;
        if (imageButton != null) {
            imageButton.setImageDrawable(this.mCollapseIcon);
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.mLogoView == null) {
                this.mLogoView = new G(getContext(), (AttributeSet) null, 0);
            }
            if (!j(this.mLogoView)) {
                b(this.mLogoView, true);
            }
        } else {
            ImageView imageView = this.mLogoView;
            if (imageView != null && j(imageView)) {
                removeView(this.mLogoView);
                this.mHiddenViews.remove(this.mLogoView);
            }
        }
        ImageView imageView2 = this.mLogoView;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.mLogoView == null) {
            this.mLogoView = new G(getContext(), (AttributeSet) null, 0);
        }
        ImageView imageView = this.mLogoView;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            f();
        }
        ImageButton imageButton = this.mNavButtonView;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            b.C(this.mNavButtonView, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            f();
            if (!j(this.mNavButtonView)) {
                b(this.mNavButtonView, true);
            }
        } else {
            ImageButton imageButton = this.mNavButtonView;
            if (imageButton != null && j(imageButton)) {
                removeView(this.mNavButtonView);
                this.mHiddenViews.remove(this.mNavButtonView);
            }
        }
        ImageButton imageButton2 = this.mNavButtonView;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.mSubtitleTextView == null) {
                Context context = getContext();
                C0115m0 m0Var = new C0115m0(context, (AttributeSet) null);
                this.mSubtitleTextView = m0Var;
                m0Var.setSingleLine();
                this.mSubtitleTextView.setEllipsize(TextUtils.TruncateAt.END);
                int i2 = this.mSubtitleTextAppearance;
                if (i2 != 0) {
                    this.mSubtitleTextView.setTextAppearance(context, i2);
                }
                ColorStateList colorStateList = this.mSubtitleTextColor;
                if (colorStateList != null) {
                    this.mSubtitleTextView.setTextColor(colorStateList);
                }
            }
            if (!j(this.mSubtitleTextView)) {
                b(this.mSubtitleTextView, true);
            }
        } else {
            TextView textView = this.mSubtitleTextView;
            if (textView != null && j(textView)) {
                removeView(this.mSubtitleTextView);
                this.mHiddenViews.remove(this.mSubtitleTextView);
            }
        }
        TextView textView2 = this.mSubtitleTextView;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.mSubtitleText = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.mSubtitleTextColor = colorStateList;
        TextView textView = this.mSubtitleTextView;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.mTitleTextView == null) {
                Context context = getContext();
                C0115m0 m0Var = new C0115m0(context, (AttributeSet) null);
                this.mTitleTextView = m0Var;
                m0Var.setSingleLine();
                this.mTitleTextView.setEllipsize(TextUtils.TruncateAt.END);
                int i2 = this.mTitleTextAppearance;
                if (i2 != 0) {
                    this.mTitleTextView.setTextAppearance(context, i2);
                }
                ColorStateList colorStateList = this.mTitleTextColor;
                if (colorStateList != null) {
                    this.mTitleTextView.setTextColor(colorStateList);
                }
            }
            if (!j(this.mTitleTextView)) {
                b(this.mTitleTextView, true);
            }
        } else {
            TextView textView = this.mTitleTextView;
            if (textView != null && j(textView)) {
                removeView(this.mTitleTextView);
                this.mHiddenViews.remove(this.mTitleTextView);
            }
        }
        TextView textView2 = this.mTitleTextView;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.mTitleText = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.mTitleTextColor = colorStateList;
        TextView textView = this.mTitleTextView;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void addMenuProvider(r rVar, C0225t tVar) {
        this.mMenuHostHelper.a(rVar, tVar);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.ViewGroup$MarginLayoutParams, androidx.appcompat.widget.r1] */
    public r1 generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ? marginLayoutParams = new ViewGroup.MarginLayoutParams(context, attributeSet);
        marginLayoutParams.f2501a = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0310a.f4608b);
        marginLayoutParams.f2501a = obtainStyledAttributes.getInt(0, 0);
        obtainStyledAttributes.recycle();
        marginLayoutParams.f2502b = 0;
        return marginLayoutParams;
    }

    @SuppressLint({"LambdaLast"})
    public void addMenuProvider(r rVar, C0225t tVar, C0220n nVar) {
        this.mMenuHostHelper.b(rVar, tVar, nVar);
    }

    public r1 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        boolean z2 = layoutParams instanceof r1;
        if (z2) {
            r1 r1Var = (r1) layoutParams;
            r1 r1Var2 = new r1(r1Var);
            r1Var2.f2502b = 0;
            r1Var2.f2502b = r1Var.f2502b;
            return r1Var2;
        } else if (z2) {
            r1 r1Var3 = new r1((r1) layoutParams);
            r1Var3.f2502b = 0;
            return r1Var3;
        } else if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            r1 r1Var4 = new r1((ViewGroup.LayoutParams) marginLayoutParams);
            r1Var4.f2502b = 0;
            r1Var4.leftMargin = marginLayoutParams.leftMargin;
            r1Var4.topMargin = marginLayoutParams.topMargin;
            r1Var4.rightMargin = marginLayoutParams.rightMargin;
            r1Var4.bottomMargin = marginLayoutParams.bottomMargin;
            return r1Var4;
        } else {
            r1 r1Var5 = new r1(layoutParams);
            r1Var5.f2502b = 0;
            return r1Var5;
        }
    }
}
