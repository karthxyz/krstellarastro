package com.google.android.material.navigation;

import A.i;
import O.d;
import R.c;
import T.a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.activity.b;
import androidx.appcompat.view.menu.q;
import androidx.appcompat.widget.m1;
import androidx.core.view.L0;
import com.google.android.material.R;
import com.google.android.material.internal.NavigationMenu;
import com.google.android.material.internal.NavigationMenuPresenter;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import com.google.android.material.motion.MaterialBackHandler;
import com.google.android.material.motion.MaterialBackOrchestrator;
import com.google.android.material.motion.MaterialSideContainerBackHelper;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.ShapeableDelegate;
import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import k.C0362i;

public class NavigationView extends ScrimInsetsFrameLayout implements MaterialBackHandler {
    private static final int[] CHECKED_STATE_SET = {16842912};
    private static final int DEF_STYLE_RES = R.style.Widget_Design_NavigationView;
    private static final int[] DISABLED_STATE_SET = {-16842910};
    private static final int PRESENTER_NAVIGATION_VIEW_ID = 1;
    private final a backDrawerListener;
    /* access modifiers changed from: private */
    public final MaterialBackOrchestrator backOrchestrator;
    private boolean bottomInsetScrimEnabled;
    private int drawerLayoutCornerSize;
    private final boolean drawerLayoutCornerSizeBackAnimationEnabled;
    private final int drawerLayoutCornerSizeBackAnimationMax;
    OnNavigationItemSelectedListener listener;
    private final int maxWidth;
    private final NavigationMenu menu;
    private MenuInflater menuInflater;
    private ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;
    /* access modifiers changed from: private */
    public final NavigationMenuPresenter presenter;
    private final ShapeableDelegate shapeableDelegate;
    private final MaterialSideContainerBackHelper sideContainerBackHelper;
    /* access modifiers changed from: private */
    public final int[] tmpLocation;
    private boolean topInsetScrimEnabled;

    public interface OnNavigationItemSelectedListener {
        boolean onNavigationItemSelected(MenuItem menuItem);
    }

    public static class SavedState extends c {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() {
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
            }

            public SavedState[] newArray(int i2) {
                return new SavedState[i2];
            }

            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }
        };
        public Bundle menuState;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.menuState = parcel.readBundle(classLoader);
        }

        public void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeBundle(this.menuState);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public NavigationView(Context context) {
        this(context, (AttributeSet) null);
    }

    private ColorStateList createDefaultColorStateList(int i2) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i2, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateList = i.getColorStateList(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(com.guruvashishta.brahmaved.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i3 = typedValue.data;
        int defaultColor = colorStateList.getDefaultColor();
        int[] iArr = DISABLED_STATE_SET;
        return new ColorStateList(new int[][]{iArr, CHECKED_STATE_SET, FrameLayout.EMPTY_STATE_SET}, new int[]{colorStateList.getColorForState(iArr, defaultColor), i3, defaultColor});
    }

    private Drawable createDefaultItemBackground(m1 m1Var) {
        return createDefaultItemDrawable(m1Var, MaterialResources.getColorStateList(getContext(), m1Var, R.styleable.NavigationView_itemShapeFillColor));
    }

    private Drawable createDefaultItemDrawable(m1 m1Var, ColorStateList colorStateList) {
        int resourceId = m1Var.f2451b.getResourceId(R.styleable.NavigationView_itemShapeAppearance, 0);
        int i2 = R.styleable.NavigationView_itemShapeAppearanceOverlay;
        TypedArray typedArray = m1Var.f2451b;
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(ShapeAppearanceModel.builder(getContext(), resourceId, typedArray.getResourceId(i2, 0)).build());
        materialShapeDrawable.setFillColor(colorStateList);
        return new InsetDrawable(materialShapeDrawable, typedArray.getDimensionPixelSize(R.styleable.NavigationView_itemShapeInsetStart, 0), typedArray.getDimensionPixelSize(R.styleable.NavigationView_itemShapeInsetTop, 0), typedArray.getDimensionPixelSize(R.styleable.NavigationView_itemShapeInsetEnd, 0), typedArray.getDimensionPixelSize(R.styleable.NavigationView_itemShapeInsetBottom, 0));
    }

    private MenuInflater getMenuInflater() {
        if (this.menuInflater == null) {
            this.menuInflater = new C0362i(getContext());
        }
        return this.menuInflater;
    }

    private boolean hasShapeAppearance(m1 m1Var) {
        if (!m1Var.f2451b.hasValue(R.styleable.NavigationView_itemShapeAppearance)) {
            if (m1Var.f2451b.hasValue(R.styleable.NavigationView_itemShapeAppearanceOverlay)) {
                return true;
            }
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$dispatchDraw$0(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    /* access modifiers changed from: private */
    public void maybeClearCornerSizeAnimationForDrawerLayout() {
        if (this.drawerLayoutCornerSizeBackAnimationEnabled && this.drawerLayoutCornerSize != 0) {
            this.drawerLayoutCornerSize = 0;
            maybeUpdateCornerSizeForDrawerLayout(getWidth(), getHeight());
        }
    }

    private void maybeUpdateCornerSizeForDrawerLayout(int i2, int i3) {
        getParent();
    }

    @CanIgnoreReturnValue
    private Pair<T.c, Object> requireDrawerLayoutParent() {
        getParent();
        getLayoutParams();
        throw new IllegalStateException("NavigationView back progress requires the direct parent view to be a DrawerLayout.");
    }

    private void setupInsetScrimsListener() {
        this.onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() {
            /* JADX WARNING: Removed duplicated region for block: B:18:0x0061  */
            /* JADX WARNING: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public void onGlobalLayout() {
                /*
                    r6 = this;
                    com.google.android.material.navigation.NavigationView r0 = com.google.android.material.navigation.NavigationView.this
                    int[] r1 = r0.tmpLocation
                    r0.getLocationOnScreen(r1)
                    com.google.android.material.navigation.NavigationView r0 = com.google.android.material.navigation.NavigationView.this
                    int[] r0 = r0.tmpLocation
                    r1 = 1
                    r0 = r0[r1]
                    r2 = 0
                    if (r0 != 0) goto L_0x0017
                    r0 = r1
                    goto L_0x0018
                L_0x0017:
                    r0 = r2
                L_0x0018:
                    com.google.android.material.navigation.NavigationView r3 = com.google.android.material.navigation.NavigationView.this
                    com.google.android.material.internal.NavigationMenuPresenter r3 = r3.presenter
                    r3.setBehindStatusBar(r0)
                    com.google.android.material.navigation.NavigationView r3 = com.google.android.material.navigation.NavigationView.this
                    if (r0 == 0) goto L_0x002d
                    boolean r0 = r3.isTopInsetScrimEnabled()
                    if (r0 == 0) goto L_0x002d
                    r0 = r1
                    goto L_0x002e
                L_0x002d:
                    r0 = r2
                L_0x002e:
                    r3.setDrawTopInsetForeground(r0)
                    com.google.android.material.navigation.NavigationView r0 = com.google.android.material.navigation.NavigationView.this
                    int[] r0 = r0.tmpLocation
                    r0 = r0[r2]
                    if (r0 == 0) goto L_0x004f
                    com.google.android.material.navigation.NavigationView r0 = com.google.android.material.navigation.NavigationView.this
                    int[] r0 = r0.tmpLocation
                    r0 = r0[r2]
                    com.google.android.material.navigation.NavigationView r3 = com.google.android.material.navigation.NavigationView.this
                    int r3 = r3.getWidth()
                    int r3 = r3 + r0
                    if (r3 != 0) goto L_0x004d
                    goto L_0x004f
                L_0x004d:
                    r0 = r2
                    goto L_0x0050
                L_0x004f:
                    r0 = r1
                L_0x0050:
                    com.google.android.material.navigation.NavigationView r3 = com.google.android.material.navigation.NavigationView.this
                    r3.setDrawLeftInsetForeground(r0)
                    com.google.android.material.navigation.NavigationView r0 = com.google.android.material.navigation.NavigationView.this
                    android.content.Context r0 = r0.getContext()
                    android.app.Activity r0 = com.google.android.material.internal.ContextUtils.getActivity(r0)
                    if (r0 == 0) goto L_0x00ca
                    android.graphics.Rect r3 = com.google.android.material.internal.WindowUtils.getCurrentWindowBounds(r0)
                    int r4 = r3.height()
                    com.google.android.material.navigation.NavigationView r5 = com.google.android.material.navigation.NavigationView.this
                    int r5 = r5.getHeight()
                    int r4 = r4 - r5
                    com.google.android.material.navigation.NavigationView r5 = com.google.android.material.navigation.NavigationView.this
                    int[] r5 = r5.tmpLocation
                    r5 = r5[r1]
                    if (r4 != r5) goto L_0x007c
                    r4 = r1
                    goto L_0x007d
                L_0x007c:
                    r4 = r2
                L_0x007d:
                    android.view.Window r0 = r0.getWindow()
                    int r0 = r0.getNavigationBarColor()
                    int r0 = android.graphics.Color.alpha(r0)
                    if (r0 == 0) goto L_0x008d
                    r0 = r1
                    goto L_0x008e
                L_0x008d:
                    r0 = r2
                L_0x008e:
                    com.google.android.material.navigation.NavigationView r5 = com.google.android.material.navigation.NavigationView.this
                    if (r4 == 0) goto L_0x009c
                    if (r0 == 0) goto L_0x009c
                    boolean r0 = r5.isBottomInsetScrimEnabled()
                    if (r0 == 0) goto L_0x009c
                    r0 = r1
                    goto L_0x009d
                L_0x009c:
                    r0 = r2
                L_0x009d:
                    r5.setDrawBottomInsetForeground(r0)
                    int r0 = r3.width()
                    com.google.android.material.navigation.NavigationView r4 = com.google.android.material.navigation.NavigationView.this
                    int[] r4 = r4.tmpLocation
                    r4 = r4[r2]
                    if (r0 == r4) goto L_0x00c5
                    int r0 = r3.width()
                    com.google.android.material.navigation.NavigationView r3 = com.google.android.material.navigation.NavigationView.this
                    int r3 = r3.getWidth()
                    int r0 = r0 - r3
                    com.google.android.material.navigation.NavigationView r3 = com.google.android.material.navigation.NavigationView.this
                    int[] r3 = r3.tmpLocation
                    r3 = r3[r2]
                    if (r0 != r3) goto L_0x00c4
                    goto L_0x00c5
                L_0x00c4:
                    r1 = r2
                L_0x00c5:
                    com.google.android.material.navigation.NavigationView r0 = com.google.android.material.navigation.NavigationView.this
                    r0.setDrawRightInsetForeground(r1)
                L_0x00ca:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.navigation.NavigationView.AnonymousClass3.onGlobalLayout():void");
            }
        };
        getViewTreeObserver().addOnGlobalLayoutListener(this.onGlobalLayoutListener);
    }

    public void addHeaderView(View view) {
        this.presenter.addHeaderView(view);
    }

    public void cancelBackProgress() {
        requireDrawerLayoutParent();
        this.sideContainerBackHelper.cancelBackProgress();
        maybeClearCornerSizeAnimationForDrawerLayout();
    }

    public void dispatchDraw(Canvas canvas) {
        this.shapeableDelegate.maybeClip(canvas, new d(this, 7));
    }

    public MaterialSideContainerBackHelper getBackHelper() {
        return this.sideContainerBackHelper;
    }

    public MenuItem getCheckedItem() {
        return this.presenter.getCheckedItem();
    }

    public int getDividerInsetEnd() {
        return this.presenter.getDividerInsetEnd();
    }

    public int getDividerInsetStart() {
        return this.presenter.getDividerInsetStart();
    }

    public int getHeaderCount() {
        return this.presenter.getHeaderCount();
    }

    public View getHeaderView(int i2) {
        return this.presenter.getHeaderView(i2);
    }

    public Drawable getItemBackground() {
        return this.presenter.getItemBackground();
    }

    public int getItemHorizontalPadding() {
        return this.presenter.getItemHorizontalPadding();
    }

    public int getItemIconPadding() {
        return this.presenter.getItemIconPadding();
    }

    public ColorStateList getItemIconTintList() {
        return this.presenter.getItemTintList();
    }

    public int getItemMaxLines() {
        return this.presenter.getItemMaxLines();
    }

    public ColorStateList getItemTextColor() {
        return this.presenter.getItemTextColor();
    }

    public int getItemVerticalPadding() {
        return this.presenter.getItemVerticalPadding();
    }

    public Menu getMenu() {
        return this.menu;
    }

    public int getSubheaderInsetEnd() {
        return this.presenter.getSubheaderInsetEnd();
    }

    public int getSubheaderInsetStart() {
        return this.presenter.getSubheaderInsetStart();
    }

    public void handleBackInvoked() {
        Pair<T.c, Object> requireDrawerLayoutParent = requireDrawerLayoutParent();
        com.google.common.math.a.n(requireDrawerLayoutParent.first);
        if (this.sideContainerBackHelper.onHandleBackInvoked() == null || Build.VERSION.SDK_INT < 34) {
            throw null;
        }
        com.google.common.math.a.n(requireDrawerLayoutParent.second);
        throw null;
    }

    public View inflateHeaderView(int i2) {
        return this.presenter.inflateHeaderView(i2);
    }

    public void inflateMenu(int i2) {
        this.presenter.setUpdateSuspended(true);
        getMenuInflater().inflate(i2, this.menu);
        this.presenter.setUpdateSuspended(false);
        this.presenter.updateMenuView(false);
    }

    public boolean isBottomInsetScrimEnabled() {
        return this.bottomInsetScrimEnabled;
    }

    public boolean isTopInsetScrimEnabled() {
        return this.topInsetScrimEnabled;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        MaterialShapeUtils.setParentAbsoluteElevation(this);
        getParent();
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.onGlobalLayoutListener);
        getParent();
    }

    public void onInsetsChanged(L0 l02) {
        this.presenter.dispatchApplyWindowInsets(l02);
    }

    public void onMeasure(int i2, int i3) {
        int min;
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                min = this.maxWidth;
            }
            super.onMeasure(i2, i3);
        }
        min = Math.min(View.MeasureSpec.getSize(i2), this.maxWidth);
        i2 = View.MeasureSpec.makeMeasureSpec(min, Ints.MAX_POWER_OF_TWO);
        super.onMeasure(i2, i3);
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.menu.restorePresenterStates(savedState.menuState);
    }

    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.menuState = bundle;
        this.menu.savePresenterStates(bundle);
        return savedState;
    }

    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        maybeUpdateCornerSizeForDrawerLayout(i2, i3);
    }

    public void removeHeaderView(View view) {
        this.presenter.removeHeaderView(view);
    }

    public void setBottomInsetScrimEnabled(boolean z2) {
        this.bottomInsetScrimEnabled = z2;
    }

    public void setCheckedItem(int i2) {
        MenuItem findItem = this.menu.findItem(i2);
        if (findItem != null) {
            this.presenter.setCheckedItem((q) findItem);
        }
    }

    public void setDividerInsetEnd(int i2) {
        this.presenter.setDividerInsetEnd(i2);
    }

    public void setDividerInsetStart(int i2) {
        this.presenter.setDividerInsetStart(i2);
    }

    public void setElevation(float f2) {
        super.setElevation(f2);
        MaterialShapeUtils.setElevation(this, f2);
    }

    public void setForceCompatClippingEnabled(boolean z2) {
        this.shapeableDelegate.setForceCompatClippingEnabled(this, z2);
    }

    public void setItemBackground(Drawable drawable) {
        this.presenter.setItemBackground(drawable);
    }

    public void setItemBackgroundResource(int i2) {
        setItemBackground(i.getDrawable(getContext(), i2));
    }

    public void setItemHorizontalPadding(int i2) {
        this.presenter.setItemHorizontalPadding(i2);
    }

    public void setItemHorizontalPaddingResource(int i2) {
        this.presenter.setItemHorizontalPadding(getResources().getDimensionPixelSize(i2));
    }

    public void setItemIconPadding(int i2) {
        this.presenter.setItemIconPadding(i2);
    }

    public void setItemIconPaddingResource(int i2) {
        this.presenter.setItemIconPadding(getResources().getDimensionPixelSize(i2));
    }

    public void setItemIconSize(int i2) {
        this.presenter.setItemIconSize(i2);
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.presenter.setItemIconTintList(colorStateList);
    }

    public void setItemMaxLines(int i2) {
        this.presenter.setItemMaxLines(i2);
    }

    public void setItemTextAppearance(int i2) {
        this.presenter.setItemTextAppearance(i2);
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z2) {
        this.presenter.setItemTextAppearanceActiveBoldEnabled(z2);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.presenter.setItemTextColor(colorStateList);
    }

    public void setItemVerticalPadding(int i2) {
        this.presenter.setItemVerticalPadding(i2);
    }

    public void setItemVerticalPaddingResource(int i2) {
        this.presenter.setItemVerticalPadding(getResources().getDimensionPixelSize(i2));
    }

    public void setNavigationItemSelectedListener(OnNavigationItemSelectedListener onNavigationItemSelectedListener) {
        this.listener = onNavigationItemSelectedListener;
    }

    public void setOverScrollMode(int i2) {
        super.setOverScrollMode(i2);
        NavigationMenuPresenter navigationMenuPresenter = this.presenter;
        if (navigationMenuPresenter != null) {
            navigationMenuPresenter.setOverScrollMode(i2);
        }
    }

    public void setSubheaderInsetEnd(int i2) {
        this.presenter.setSubheaderInsetEnd(i2);
    }

    public void setSubheaderInsetStart(int i2) {
        this.presenter.setSubheaderInsetStart(i2);
    }

    public void setTopInsetScrimEnabled(boolean z2) {
        this.topInsetScrimEnabled = z2;
    }

    public void startBackProgress(b bVar) {
        requireDrawerLayoutParent();
        this.sideContainerBackHelper.startBackProgress(bVar);
    }

    public void updateBackProgress(b bVar) {
        com.google.common.math.a.n(requireDrawerLayoutParent().second);
        throw null;
    }

    public NavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.navigationViewStyle);
    }

    public void setCheckedItem(MenuItem menuItem) {
        MenuItem findItem = this.menu.findItem(menuItem.getItemId());
        if (findItem != null) {
            this.presenter.setCheckedItem((q) findItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public NavigationView(android.content.Context r18, android.util.AttributeSet r19, int r20) {
        /*
            r17 = this;
            r0 = r17
            r7 = r19
            r8 = r20
            int r9 = DEF_STYLE_RES
            r1 = r18
            android.content.Context r1 = com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(r1, r7, r8, r9)
            r0.<init>(r1, r7, r8)
            com.google.android.material.internal.NavigationMenuPresenter r10 = new com.google.android.material.internal.NavigationMenuPresenter
            r10.<init>()
            r0.presenter = r10
            r1 = 2
            int[] r1 = new int[r1]
            r0.tmpLocation = r1
            r11 = 1
            r0.topInsetScrimEnabled = r11
            r0.bottomInsetScrimEnabled = r11
            r12 = 0
            r0.drawerLayoutCornerSize = r12
            com.google.android.material.shape.ShapeableDelegate r1 = com.google.android.material.shape.ShapeableDelegate.create(r17)
            r0.shapeableDelegate = r1
            com.google.android.material.motion.MaterialSideContainerBackHelper r1 = new com.google.android.material.motion.MaterialSideContainerBackHelper
            r1.<init>(r0)
            r0.sideContainerBackHelper = r1
            com.google.android.material.motion.MaterialBackOrchestrator r1 = new com.google.android.material.motion.MaterialBackOrchestrator
            r1.<init>(r0)
            r0.backOrchestrator = r1
            com.google.android.material.navigation.NavigationView$1 r1 = new com.google.android.material.navigation.NavigationView$1
            r1.<init>()
            r0.backDrawerListener = r1
            android.content.Context r13 = r17.getContext()
            com.google.android.material.internal.NavigationMenu r14 = new com.google.android.material.internal.NavigationMenu
            r14.<init>(r13)
            r0.menu = r14
            int[] r3 = com.google.android.material.R.styleable.NavigationView
            int[] r6 = new int[r12]
            r1 = r13
            r2 = r19
            r4 = r20
            r5 = r9
            androidx.appcompat.widget.m1 r1 = com.google.android.material.internal.ThemeEnforcement.obtainTintedStyledAttributes(r1, r2, r3, r4, r5, r6)
            int r2 = com.google.android.material.R.styleable.NavigationView_android_background
            android.content.res.TypedArray r3 = r1.f2451b
            boolean r3 = r3.hasValue(r2)
            if (r3 == 0) goto L_0x006c
            android.graphics.drawable.Drawable r2 = r1.b(r2)
            java.util.WeakHashMap r3 = androidx.core.view.C0144b0.f2916a
            r0.setBackground(r2)
        L_0x006c:
            int r2 = com.google.android.material.R.styleable.NavigationView_drawerLayoutCornerSize
            android.content.res.TypedArray r3 = r1.f2451b
            int r2 = r3.getDimensionPixelSize(r2, r12)
            r0.drawerLayoutCornerSize = r2
            if (r2 != 0) goto L_0x007a
            r2 = r11
            goto L_0x007b
        L_0x007a:
            r2 = r12
        L_0x007b:
            r0.drawerLayoutCornerSizeBackAnimationEnabled = r2
            android.content.res.Resources r2 = r17.getResources()
            int r4 = com.google.android.material.R.dimen.m3_navigation_drawer_layout_corner_size
            int r2 = r2.getDimensionPixelSize(r4)
            r0.drawerLayoutCornerSizeBackAnimationMax = r2
            android.graphics.drawable.Drawable r2 = r17.getBackground()
            android.content.res.ColorStateList r4 = com.google.android.material.drawable.DrawableUtils.getColorStateListOrNull(r2)
            if (r2 == 0) goto L_0x0095
            if (r4 == 0) goto L_0x00af
        L_0x0095:
            com.google.android.material.shape.ShapeAppearanceModel$Builder r2 = com.google.android.material.shape.ShapeAppearanceModel.builder((android.content.Context) r13, (android.util.AttributeSet) r7, (int) r8, (int) r9)
            com.google.android.material.shape.ShapeAppearanceModel r2 = r2.build()
            com.google.android.material.shape.MaterialShapeDrawable r5 = new com.google.android.material.shape.MaterialShapeDrawable
            r5.<init>((com.google.android.material.shape.ShapeAppearanceModel) r2)
            if (r4 == 0) goto L_0x00a7
            r5.setFillColor(r4)
        L_0x00a7:
            r5.initializeElevationOverlay(r13)
            java.util.WeakHashMap r2 = androidx.core.view.C0144b0.f2916a
            r0.setBackground(r5)
        L_0x00af:
            int r2 = com.google.android.material.R.styleable.NavigationView_elevation
            boolean r4 = r3.hasValue(r2)
            if (r4 == 0) goto L_0x00bf
            int r2 = r3.getDimensionPixelSize(r2, r12)
            float r2 = (float) r2
            r0.setElevation(r2)
        L_0x00bf:
            int r2 = com.google.android.material.R.styleable.NavigationView_android_fitsSystemWindows
            boolean r2 = r3.getBoolean(r2, r12)
            r0.setFitsSystemWindows(r2)
            int r2 = com.google.android.material.R.styleable.NavigationView_android_maxWidth
            int r2 = r3.getDimensionPixelSize(r2, r12)
            r0.maxWidth = r2
            int r2 = com.google.android.material.R.styleable.NavigationView_subheaderColor
            boolean r4 = r3.hasValue(r2)
            r5 = 0
            if (r4 == 0) goto L_0x00de
            android.content.res.ColorStateList r2 = r1.a(r2)
            goto L_0x00df
        L_0x00de:
            r2 = r5
        L_0x00df:
            int r4 = com.google.android.material.R.styleable.NavigationView_subheaderTextAppearance
            boolean r6 = r3.hasValue(r4)
            if (r6 == 0) goto L_0x00ec
            int r4 = r3.getResourceId(r4, r12)
            goto L_0x00ed
        L_0x00ec:
            r4 = r12
        L_0x00ed:
            r6 = 16842808(0x1010038, float:2.3693715E-38)
            if (r4 != 0) goto L_0x00f8
            if (r2 != 0) goto L_0x00f8
            android.content.res.ColorStateList r2 = r0.createDefaultColorStateList(r6)
        L_0x00f8:
            int r7 = com.google.android.material.R.styleable.NavigationView_itemIconTint
            boolean r8 = r3.hasValue(r7)
            if (r8 == 0) goto L_0x0105
            android.content.res.ColorStateList r6 = r1.a(r7)
            goto L_0x0109
        L_0x0105:
            android.content.res.ColorStateList r6 = r0.createDefaultColorStateList(r6)
        L_0x0109:
            int r7 = com.google.android.material.R.styleable.NavigationView_itemTextAppearance
            boolean r8 = r3.hasValue(r7)
            if (r8 == 0) goto L_0x0116
            int r7 = r3.getResourceId(r7, r12)
            goto L_0x0117
        L_0x0116:
            r7 = r12
        L_0x0117:
            int r8 = com.google.android.material.R.styleable.NavigationView_itemTextAppearanceActiveBoldEnabled
            boolean r8 = r3.getBoolean(r8, r11)
            int r9 = com.google.android.material.R.styleable.NavigationView_itemIconSize
            boolean r15 = r3.hasValue(r9)
            if (r15 == 0) goto L_0x012c
            int r9 = r3.getDimensionPixelSize(r9, r12)
            r0.setItemIconSize(r9)
        L_0x012c:
            int r9 = com.google.android.material.R.styleable.NavigationView_itemTextColor
            boolean r15 = r3.hasValue(r9)
            if (r15 == 0) goto L_0x0139
            android.content.res.ColorStateList r9 = r1.a(r9)
            goto L_0x013a
        L_0x0139:
            r9 = r5
        L_0x013a:
            if (r7 != 0) goto L_0x0145
            if (r9 != 0) goto L_0x0145
            r9 = 16842806(0x1010036, float:2.369371E-38)
            android.content.res.ColorStateList r9 = r0.createDefaultColorStateList(r9)
        L_0x0145:
            int r15 = com.google.android.material.R.styleable.NavigationView_itemBackground
            android.graphics.drawable.Drawable r15 = r1.b(r15)
            if (r15 != 0) goto L_0x0176
            boolean r16 = r0.hasShapeAppearance(r1)
            if (r16 == 0) goto L_0x0176
            android.graphics.drawable.Drawable r15 = r0.createDefaultItemBackground(r1)
            int r11 = com.google.android.material.R.styleable.NavigationView_itemRippleColor
            android.content.res.ColorStateList r11 = com.google.android.material.resources.MaterialResources.getColorStateList((android.content.Context) r13, (androidx.appcompat.widget.m1) r1, (int) r11)
            if (r11 == 0) goto L_0x0172
            android.graphics.drawable.Drawable r12 = r0.createDefaultItemDrawable(r1, r5)
            r19 = r15
            android.graphics.drawable.RippleDrawable r15 = new android.graphics.drawable.RippleDrawable
            android.content.res.ColorStateList r11 = com.google.android.material.ripple.RippleUtils.sanitizeRippleDrawableColor(r11)
            r15.<init>(r11, r5, r12)
            r10.setItemForeground(r15)
            goto L_0x0174
        L_0x0172:
            r19 = r15
        L_0x0174:
            r15 = r19
        L_0x0176:
            int r5 = com.google.android.material.R.styleable.NavigationView_itemHorizontalPadding
            boolean r11 = r3.hasValue(r5)
            if (r11 == 0) goto L_0x0187
            r11 = 0
            int r5 = r3.getDimensionPixelSize(r5, r11)
            r0.setItemHorizontalPadding(r5)
            goto L_0x0188
        L_0x0187:
            r11 = 0
        L_0x0188:
            int r5 = com.google.android.material.R.styleable.NavigationView_itemVerticalPadding
            boolean r12 = r3.hasValue(r5)
            if (r12 == 0) goto L_0x0197
            int r5 = r3.getDimensionPixelSize(r5, r11)
            r0.setItemVerticalPadding(r5)
        L_0x0197:
            int r5 = com.google.android.material.R.styleable.NavigationView_dividerInsetStart
            int r5 = r3.getDimensionPixelSize(r5, r11)
            r0.setDividerInsetStart(r5)
            int r5 = com.google.android.material.R.styleable.NavigationView_dividerInsetEnd
            int r5 = r3.getDimensionPixelSize(r5, r11)
            r0.setDividerInsetEnd(r5)
            int r5 = com.google.android.material.R.styleable.NavigationView_subheaderInsetStart
            int r5 = r3.getDimensionPixelSize(r5, r11)
            r0.setSubheaderInsetStart(r5)
            int r5 = com.google.android.material.R.styleable.NavigationView_subheaderInsetEnd
            int r5 = r3.getDimensionPixelSize(r5, r11)
            r0.setSubheaderInsetEnd(r5)
            int r5 = com.google.android.material.R.styleable.NavigationView_topInsetScrimEnabled
            boolean r11 = r0.topInsetScrimEnabled
            boolean r5 = r3.getBoolean(r5, r11)
            r0.setTopInsetScrimEnabled(r5)
            int r5 = com.google.android.material.R.styleable.NavigationView_bottomInsetScrimEnabled
            boolean r11 = r0.bottomInsetScrimEnabled
            boolean r5 = r3.getBoolean(r5, r11)
            r0.setBottomInsetScrimEnabled(r5)
            int r5 = com.google.android.material.R.styleable.NavigationView_itemIconPadding
            r11 = 0
            int r5 = r3.getDimensionPixelSize(r5, r11)
            int r11 = com.google.android.material.R.styleable.NavigationView_itemMaxLines
            r12 = 1
            int r11 = r3.getInt(r11, r12)
            r0.setItemMaxLines(r11)
            com.google.android.material.navigation.NavigationView$2 r11 = new com.google.android.material.navigation.NavigationView$2
            r11.<init>()
            r14.setCallback(r11)
            r10.setId(r12)
            r10.initForMenu(r13, r14)
            if (r4 == 0) goto L_0x01f5
            r10.setSubheaderTextAppearance(r4)
        L_0x01f5:
            r10.setSubheaderColor(r2)
            r10.setItemIconTintList(r6)
            int r2 = r17.getOverScrollMode()
            r10.setOverScrollMode(r2)
            if (r7 == 0) goto L_0x0207
            r10.setItemTextAppearance(r7)
        L_0x0207:
            r10.setItemTextAppearanceActiveBoldEnabled(r8)
            r10.setItemTextColor(r9)
            r10.setItemBackground(r15)
            r10.setItemIconPadding(r5)
            r14.addMenuPresenter(r10)
            androidx.appcompat.view.menu.C r2 = r10.getMenuView(r0)
            android.view.View r2 = (android.view.View) r2
            r0.addView(r2)
            int r2 = com.google.android.material.R.styleable.NavigationView_menu
            boolean r4 = r3.hasValue(r2)
            if (r4 == 0) goto L_0x0230
            r4 = 0
            int r2 = r3.getResourceId(r2, r4)
            r0.inflateMenu(r2)
            goto L_0x0231
        L_0x0230:
            r4 = 0
        L_0x0231:
            int r2 = com.google.android.material.R.styleable.NavigationView_headerLayout
            boolean r5 = r3.hasValue(r2)
            if (r5 == 0) goto L_0x0240
            int r2 = r3.getResourceId(r2, r4)
            r0.inflateHeaderView(r2)
        L_0x0240:
            r1.g()
            r17.setupInsetScrimsListener()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.navigation.NavigationView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
