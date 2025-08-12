package com.google.android.material.checkbox;

import D.a;
import I.f;
import P.b;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.appcompat.widget.C0094d;
import androidx.appcompat.widget.C0131v;
import androidx.appcompat.widget.m1;
import androidx.vectordrawable.graphics.drawable.c;
import androidx.vectordrawable.graphics.drawable.g;
import androidx.vectordrawable.graphics.drawable.h;
import com.google.android.material.R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.drawable.DrawableUtils;
import com.google.android.material.internal.ViewUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import t0.C0402G;

public class MaterialCheckBox extends C0131v {
    private static final int[][] CHECKBOX_STATES;
    private static final int DEF_STYLE_RES = R.style.Widget_MaterialComponents_CompoundButton_CheckBox;
    private static final int[] ERROR_STATE_SET;
    @SuppressLint({"DiscouragedApi"})
    private static final int FRAMEWORK_BUTTON_DRAWABLE_RES_ID = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    private static final int[] INDETERMINATE_STATE_SET = {R.attr.state_indeterminate};
    public static final int STATE_CHECKED = 1;
    public static final int STATE_INDETERMINATE = 2;
    public static final int STATE_UNCHECKED = 0;
    private boolean broadcasting;
    private Drawable buttonDrawable;
    private Drawable buttonIconDrawable;
    ColorStateList buttonIconTintList;
    private PorterDuff.Mode buttonIconTintMode;
    ColorStateList buttonTintList;
    private boolean centerIfNoTextEnabled;
    private int checkedState;
    /* access modifiers changed from: private */
    public int[] currentStateChecked;
    private CharSequence customStateDescription;
    private CharSequence errorAccessibilityLabel;
    private boolean errorShown;
    private ColorStateList materialThemeColorsTintList;
    private CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
    private final LinkedHashSet<OnCheckedStateChangedListener> onCheckedStateChangedListeners;
    private final LinkedHashSet<OnErrorChangedListener> onErrorChangedListeners;
    private final h transitionToUnchecked;
    private final c transitionToUncheckedCallback;
    private boolean useMaterialThemeColors;
    private boolean usingMaterialButtonDrawable;

    @Retention(RetentionPolicy.SOURCE)
    public @interface CheckedState {
    }

    public interface OnCheckedStateChangedListener {
        void onCheckedStateChangedListener(MaterialCheckBox materialCheckBox, int i2);
    }

    public interface OnErrorChangedListener {
        void onErrorChanged(MaterialCheckBox materialCheckBox, boolean z2);
    }

    static {
        int i2 = R.attr.state_error;
        ERROR_STATE_SET = new int[]{i2};
        CHECKBOX_STATES = new int[][]{new int[]{16842910, i2}, new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};
    }

    public MaterialCheckBox(Context context) {
        this(context, (AttributeSet) null);
    }

    private String getButtonStateDescription() {
        Resources resources;
        int i2;
        int i3 = this.checkedState;
        if (i3 == 1) {
            resources = getResources();
            i2 = R.string.mtrl_checkbox_state_description_checked;
        } else if (i3 == 0) {
            resources = getResources();
            i2 = R.string.mtrl_checkbox_state_description_unchecked;
        } else {
            resources = getResources();
            i2 = R.string.mtrl_checkbox_state_description_indeterminate;
        }
        return resources.getString(i2);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.materialThemeColorsTintList == null) {
            int[][] iArr = CHECKBOX_STATES;
            int[] iArr2 = new int[iArr.length];
            int color = MaterialColors.getColor(this, R.attr.colorControlActivated);
            int color2 = MaterialColors.getColor(this, R.attr.colorError);
            int color3 = MaterialColors.getColor(this, R.attr.colorSurface);
            int color4 = MaterialColors.getColor(this, R.attr.colorOnSurface);
            iArr2[0] = MaterialColors.layer(color3, color2, 1.0f);
            iArr2[1] = MaterialColors.layer(color3, color, 1.0f);
            iArr2[2] = MaterialColors.layer(color3, color4, 0.54f);
            iArr2[3] = MaterialColors.layer(color3, color4, 0.38f);
            iArr2[4] = MaterialColors.layer(color3, color4, 0.38f);
            this.materialThemeColorsTintList = new ColorStateList(iArr, iArr2);
        }
        return this.materialThemeColorsTintList;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.buttonTintList;
        return colorStateList != null ? colorStateList : super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    private boolean isButtonDrawableLegacy(m1 m1Var) {
        int resourceId = m1Var.f2451b.getResourceId(R.styleable.MaterialCheckBox_android_button, 0);
        int resourceId2 = m1Var.f2451b.getResourceId(R.styleable.MaterialCheckBox_buttonCompat, 0);
        if (resourceId == FRAMEWORK_BUTTON_DRAWABLE_RES_ID && resourceId2 == 0) {
            return true;
        }
        return false;
    }

    private /* synthetic */ void lambda$new$0() {
        this.buttonIconDrawable.jumpToCurrentState();
    }

    private void refreshButtonDrawable() {
        this.buttonDrawable = DrawableUtils.createTintableMutatedDrawableIfNeeded(this.buttonDrawable, this.buttonTintList, b.b(this));
        this.buttonIconDrawable = DrawableUtils.createTintableMutatedDrawableIfNeeded(this.buttonIconDrawable, this.buttonIconTintList, this.buttonIconTintMode);
        setUpDefaultButtonDrawableAnimationIfNeeded();
        updateButtonTints();
        super.setButtonDrawable(DrawableUtils.compositeTwoLayeredDrawable(this.buttonDrawable, this.buttonIconDrawable));
        refreshDrawableState();
    }

    private void setDefaultStateDescription() {
        if (Build.VERSION.SDK_INT >= 30 && this.customStateDescription == null) {
            super.setStateDescription(getButtonStateDescription());
        }
    }

    private void setUpDefaultButtonDrawableAnimationIfNeeded() {
        h hVar;
        C0094d dVar;
        if (this.usingMaterialButtonDrawable) {
            h hVar2 = this.transitionToUnchecked;
            if (hVar2 != null) {
                c cVar = this.transitionToUncheckedCallback;
                if (cVar != null) {
                    Drawable drawable = hVar2.f3894c;
                    if (drawable != null) {
                        g.c((AnimatedVectorDrawable) drawable, cVar.getPlatformCallback());
                    }
                    ArrayList arrayList = hVar2.f3890i;
                    if (arrayList != null) {
                        arrayList.remove(cVar);
                        if (hVar2.f3890i.size() == 0 && (dVar = hVar2.g) != null) {
                            hVar2.f3888d.f3883b.removeListener(dVar);
                            hVar2.g = null;
                        }
                    }
                }
                h hVar3 = this.transitionToUnchecked;
                c cVar2 = this.transitionToUncheckedCallback;
                if (cVar2 == null) {
                    hVar3.getClass();
                } else {
                    Drawable drawable2 = hVar3.f3894c;
                    if (drawable2 != null) {
                        g.b((AnimatedVectorDrawable) drawable2, cVar2.getPlatformCallback());
                    } else {
                        if (hVar3.f3890i == null) {
                            hVar3.f3890i = new ArrayList();
                        }
                        if (!hVar3.f3890i.contains(cVar2)) {
                            hVar3.f3890i.add(cVar2);
                            if (hVar3.g == null) {
                                hVar3.g = new C0094d((Object) hVar3, 3);
                            }
                            hVar3.f3888d.f3883b.addListener(hVar3.g);
                        }
                    }
                }
            }
            if (Build.VERSION.SDK_INT >= 24) {
                Drawable drawable3 = this.buttonDrawable;
                if ((drawable3 instanceof AnimatedStateListDrawable) && (hVar = this.transitionToUnchecked) != null) {
                    int i2 = R.id.checked;
                    int i3 = R.id.unchecked;
                    ((AnimatedStateListDrawable) drawable3).addTransition(i2, i3, hVar, false);
                    ((AnimatedStateListDrawable) this.buttonDrawable).addTransition(R.id.indeterminate, i3, this.transitionToUnchecked, false);
                }
            }
        }
    }

    private void updateButtonTints() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable = this.buttonDrawable;
        if (!(drawable == null || (colorStateList2 = this.buttonTintList) == null)) {
            a.h(drawable, colorStateList2);
        }
        Drawable drawable2 = this.buttonIconDrawable;
        if (drawable2 != null && (colorStateList = this.buttonIconTintList) != null) {
            a.h(drawable2, colorStateList);
        }
    }

    private void updateIconTintIfNeeded() {
    }

    public void addOnCheckedStateChangedListener(OnCheckedStateChangedListener onCheckedStateChangedListener) {
        this.onCheckedStateChangedListeners.add(onCheckedStateChangedListener);
    }

    public void addOnErrorChangedListener(OnErrorChangedListener onErrorChangedListener) {
        this.onErrorChangedListeners.add(onErrorChangedListener);
    }

    public void clearOnCheckedStateChangedListeners() {
        this.onCheckedStateChangedListeners.clear();
    }

    public void clearOnErrorChangedListeners() {
        this.onErrorChangedListeners.clear();
    }

    public Drawable getButtonDrawable() {
        return this.buttonDrawable;
    }

    public Drawable getButtonIconDrawable() {
        return this.buttonIconDrawable;
    }

    public ColorStateList getButtonIconTintList() {
        return this.buttonIconTintList;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.buttonIconTintMode;
    }

    public ColorStateList getButtonTintList() {
        return this.buttonTintList;
    }

    public int getCheckedState() {
        return this.checkedState;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.errorAccessibilityLabel;
    }

    public boolean isCenterIfNoTextEnabled() {
        return this.centerIfNoTextEnabled;
    }

    public boolean isChecked() {
        return this.checkedState == 1;
    }

    public boolean isErrorShown() {
        return this.errorShown;
    }

    public boolean isUseMaterialThemeColors() {
        return this.useMaterialThemeColors;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.useMaterialThemeColors && this.buttonTintList == null && this.buttonIconTintList == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public int[] onCreateDrawableState(int i2) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i2 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(onCreateDrawableState, INDETERMINATE_STATE_SET);
        }
        if (isErrorShown()) {
            View.mergeDrawableStates(onCreateDrawableState, ERROR_STATE_SET);
        }
        this.currentStateChecked = DrawableUtils.getCheckedState(onCreateDrawableState);
        updateIconTintIfNeeded();
        return onCreateDrawableState;
    }

    public void onDraw(Canvas canvas) {
        Drawable a3;
        int i2;
        if (!this.centerIfNoTextEnabled || !TextUtils.isEmpty(getText()) || (a3 = P.c.a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        if (ViewUtils.isLayoutRtl(this)) {
            i2 = -1;
        } else {
            i2 = 1;
        }
        int width = ((getWidth() - a3.getIntrinsicWidth()) / 2) * i2;
        int save = canvas.save();
        canvas.translate((float) width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(save);
        if (getBackground() != null) {
            Rect bounds = a3.getBounds();
            a.f(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && isErrorShown()) {
            accessibilityNodeInfo.setText(accessibilityNodeInfo.getText() + ", " + this.errorAccessibilityLabel);
        }
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCheckedState(savedState.checkedState);
    }

    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.checkedState = getCheckedState();
        return savedState;
    }

    public void removeOnCheckedStateChangedListener(OnCheckedStateChangedListener onCheckedStateChangedListener) {
        this.onCheckedStateChangedListeners.remove(onCheckedStateChangedListener);
    }

    public void removeOnErrorChangedListener(OnErrorChangedListener onErrorChangedListener) {
        this.onErrorChangedListeners.remove(onErrorChangedListener);
    }

    public void setButtonDrawable(int i2) {
        setButtonDrawable(C0402G.o(getContext(), i2));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.buttonIconDrawable = drawable;
        refreshButtonDrawable();
    }

    public void setButtonIconDrawableResource(int i2) {
        setButtonIconDrawable(C0402G.o(getContext(), i2));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.buttonIconTintList != colorStateList) {
            this.buttonIconTintList = colorStateList;
            refreshButtonDrawable();
        }
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.buttonIconTintMode != mode) {
            this.buttonIconTintMode = mode;
            refreshButtonDrawable();
        }
    }

    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.buttonTintList != colorStateList) {
            this.buttonTintList = colorStateList;
            refreshButtonDrawable();
        }
    }

    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        refreshButtonDrawable();
    }

    public void setCenterIfNoTextEnabled(boolean z2) {
        this.centerIfNoTextEnabled = z2;
    }

    public void setChecked(boolean z2) {
        setCheckedState(z2 ? 1 : 0);
    }

    public void setCheckedState(int i2) {
        AutofillManager f2;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener2;
        if (this.checkedState != i2) {
            this.checkedState = i2;
            super.setChecked(i2 == 1);
            refreshDrawableState();
            setDefaultStateDescription();
            if (!this.broadcasting) {
                this.broadcasting = true;
                LinkedHashSet<OnCheckedStateChangedListener> linkedHashSet = this.onCheckedStateChangedListeners;
                if (linkedHashSet != null) {
                    Iterator<OnCheckedStateChangedListener> it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        it.next().onCheckedStateChangedListener(this, this.checkedState);
                    }
                }
                if (!(this.checkedState == 2 || (onCheckedChangeListener2 = this.onCheckedChangeListener) == null)) {
                    onCheckedChangeListener2.onCheckedChanged(this, isChecked());
                }
                if (Build.VERSION.SDK_INT >= 26 && (f2 = f.f(getContext().getSystemService(f.h()))) != null) {
                    f2.notifyValueChanged(this);
                }
                this.broadcasting = false;
            }
        }
    }

    public void setEnabled(boolean z2) {
        super.setEnabled(z2);
        updateIconTintIfNeeded();
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.errorAccessibilityLabel = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i2) {
        setErrorAccessibilityLabel(i2 != 0 ? getResources().getText(i2) : null);
    }

    public void setErrorShown(boolean z2) {
        if (this.errorShown != z2) {
            this.errorShown = z2;
            refreshDrawableState();
            Iterator<OnErrorChangedListener> it = this.onErrorChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().onErrorChanged(this, this.errorShown);
            }
        }
    }

    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener2) {
        this.onCheckedChangeListener = onCheckedChangeListener2;
    }

    public void setStateDescription(CharSequence charSequence) {
        this.customStateDescription = charSequence;
        if (charSequence == null) {
            setDefaultStateDescription();
        } else {
            super.setStateDescription(charSequence);
        }
    }

    public void setUseMaterialThemeColors(boolean z2) {
        ColorStateList colorStateList;
        this.useMaterialThemeColors = z2;
        if (z2) {
            colorStateList = getMaterialThemeColorsTintList();
        } else {
            colorStateList = null;
        }
        b.c(this, colorStateList);
    }

    public void toggle() {
        setChecked(!isChecked());
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() {
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            public SavedState[] newArray(int i2) {
                return new SavedState[i2];
            }
        };
        int checkedState;

        private SavedState(Parcel parcel) {
            super(parcel);
            this.checkedState = ((Integer) parcel.readValue(getClass().getClassLoader())).intValue();
        }

        private String getCheckedStateString() {
            int i2 = this.checkedState;
            return i2 != 1 ? i2 != 2 ? "unchecked" : "indeterminate" : "checked";
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("MaterialCheckBox.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" CheckedState=");
            return com.google.common.math.a.j(sb, getCheckedStateString(), "}");
        }

        public void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeValue(Integer.valueOf(this.checkedState));
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public MaterialCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkboxStyle);
    }

    public void setButtonDrawable(Drawable drawable) {
        this.buttonDrawable = drawable;
        this.usingMaterialButtonDrawable = false;
        refreshButtonDrawable();
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x006c A[Catch:{ XmlPullParserException -> 0x0080, IOException -> 0x007e }] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0082 A[Catch:{ XmlPullParserException -> 0x0080, IOException -> 0x007e }] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00e2  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x012b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MaterialCheckBox(android.content.Context r14, android.util.AttributeSet r15, int r16) {
        /*
            r13 = this;
            r1 = r13
            r3 = r15
            r5 = r16
            int r0 = DEF_STYLE_RES
            r2 = r14
            android.content.Context r0 = com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(r14, r15, r5, r0)
            r13.<init>(r0, r15, r5)
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r1.onErrorChangedListeners = r0
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r1.onCheckedStateChangedListeners = r0
            android.content.Context r0 = r13.getContext()
            int r2 = com.google.android.material.R.drawable.mtrl_checkbox_button_checked_unchecked
            java.lang.String r4 = "parser error"
            java.lang.String r6 = "AnimatedVDCompat"
            int r7 = android.os.Build.VERSION.SDK_INT
            r8 = 24
            r9 = 1
            r10 = 0
            if (r7 < r8) goto L_0x0052
            androidx.vectordrawable.graphics.drawable.h r4 = new androidx.vectordrawable.graphics.drawable.h
            r4.<init>(r0)
            android.content.res.Resources r6 = r0.getResources()
            android.content.res.Resources$Theme r0 = r0.getTheme()
            java.lang.ThreadLocal r7 = B.q.f64a
            android.graphics.drawable.Drawable r0 = B.j.a(r6, r2, r0)
            androidx.vectordrawable.graphics.drawable.d r2 = r4.f3891j
            r0.setCallback(r2)
            androidx.vectordrawable.graphics.drawable.f r2 = new androidx.vectordrawable.graphics.drawable.f
            android.graphics.drawable.Drawable$ConstantState r6 = r0.getConstantState()
            r2.<init>(r6)
            r4.f3894c = r0
            goto L_0x008e
        L_0x0052:
            int r7 = androidx.vectordrawable.graphics.drawable.h.f3887o
            android.content.res.Resources r7 = r0.getResources()
            android.content.res.XmlResourceParser r2 = r7.getXml(r2)     // Catch:{ XmlPullParserException -> 0x0080, IOException -> 0x007e }
            android.util.AttributeSet r7 = android.util.Xml.asAttributeSet(r2)     // Catch:{ XmlPullParserException -> 0x0080, IOException -> 0x007e }
        L_0x0060:
            int r8 = r2.next()     // Catch:{ XmlPullParserException -> 0x0080, IOException -> 0x007e }
            r11 = 2
            if (r8 == r11) goto L_0x006a
            if (r8 == r9) goto L_0x006a
            goto L_0x0060
        L_0x006a:
            if (r8 != r11) goto L_0x0082
            android.content.res.Resources r8 = r0.getResources()     // Catch:{ XmlPullParserException -> 0x0080, IOException -> 0x007e }
            android.content.res.Resources$Theme r11 = r0.getTheme()     // Catch:{ XmlPullParserException -> 0x0080, IOException -> 0x007e }
            androidx.vectordrawable.graphics.drawable.h r12 = new androidx.vectordrawable.graphics.drawable.h     // Catch:{ XmlPullParserException -> 0x0080, IOException -> 0x007e }
            r12.<init>(r0)     // Catch:{ XmlPullParserException -> 0x0080, IOException -> 0x007e }
            r12.inflate(r8, r2, r7, r11)     // Catch:{ XmlPullParserException -> 0x0080, IOException -> 0x007e }
            r4 = r12
            goto L_0x008e
        L_0x007e:
            r0 = move-exception
            goto L_0x008a
        L_0x0080:
            r0 = move-exception
            goto L_0x008a
        L_0x0082:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException     // Catch:{ XmlPullParserException -> 0x0080, IOException -> 0x007e }
            java.lang.String r2 = "No start tag found"
            r0.<init>(r2)     // Catch:{ XmlPullParserException -> 0x0080, IOException -> 0x007e }
            throw r0     // Catch:{ XmlPullParserException -> 0x0080, IOException -> 0x007e }
        L_0x008a:
            android.util.Log.e(r6, r4, r0)
            r4 = r10
        L_0x008e:
            r1.transitionToUnchecked = r4
            com.google.android.material.checkbox.MaterialCheckBox$1 r0 = new com.google.android.material.checkbox.MaterialCheckBox$1
            r0.<init>()
            r1.transitionToUncheckedCallback = r0
            android.content.Context r0 = r13.getContext()
            android.graphics.drawable.Drawable r2 = P.c.a(r13)
            r1.buttonDrawable = r2
            android.content.res.ColorStateList r2 = r13.getSuperButtonTintList()
            r1.buttonTintList = r2
            r13.setSupportButtonTintList(r10)
            int[] r4 = com.google.android.material.R.styleable.MaterialCheckBox
            int r6 = DEF_STYLE_RES
            r8 = 0
            int[] r7 = new int[r8]
            r2 = r0
            r3 = r15
            r5 = r16
            androidx.appcompat.widget.m1 r2 = com.google.android.material.internal.ThemeEnforcement.obtainTintedStyledAttributes(r2, r3, r4, r5, r6, r7)
            int r3 = com.google.android.material.R.styleable.MaterialCheckBox_buttonIcon
            android.graphics.drawable.Drawable r3 = r2.b(r3)
            r1.buttonIconDrawable = r3
            android.graphics.drawable.Drawable r3 = r1.buttonDrawable
            if (r3 == 0) goto L_0x00ea
            boolean r3 = com.google.android.material.internal.ThemeEnforcement.isMaterial3Theme(r0)
            if (r3 == 0) goto L_0x00ea
            boolean r3 = r13.isButtonDrawableLegacy(r2)
            if (r3 == 0) goto L_0x00ea
            super.setButtonDrawable((android.graphics.drawable.Drawable) r10)
            int r3 = com.google.android.material.R.drawable.mtrl_checkbox_button
            android.graphics.drawable.Drawable r3 = t0.C0402G.o(r0, r3)
            r1.buttonDrawable = r3
            r1.usingMaterialButtonDrawable = r9
            android.graphics.drawable.Drawable r3 = r1.buttonIconDrawable
            if (r3 != 0) goto L_0x00ea
            int r3 = com.google.android.material.R.drawable.mtrl_checkbox_button_icon
            android.graphics.drawable.Drawable r3 = t0.C0402G.o(r0, r3)
            r1.buttonIconDrawable = r3
        L_0x00ea:
            int r3 = com.google.android.material.R.styleable.MaterialCheckBox_buttonIconTint
            android.content.res.ColorStateList r0 = com.google.android.material.resources.MaterialResources.getColorStateList((android.content.Context) r0, (androidx.appcompat.widget.m1) r2, (int) r3)
            r1.buttonIconTintList = r0
            int r0 = com.google.android.material.R.styleable.MaterialCheckBox_buttonIconTintMode
            r3 = -1
            android.content.res.TypedArray r4 = r2.f2451b
            int r0 = r4.getInt(r0, r3)
            android.graphics.PorterDuff$Mode r3 = android.graphics.PorterDuff.Mode.SRC_IN
            android.graphics.PorterDuff$Mode r0 = com.google.android.material.internal.ViewUtils.parseTintMode(r0, r3)
            r1.buttonIconTintMode = r0
            int r0 = com.google.android.material.R.styleable.MaterialCheckBox_useMaterialThemeColors
            boolean r0 = r4.getBoolean(r0, r8)
            r1.useMaterialThemeColors = r0
            int r0 = com.google.android.material.R.styleable.MaterialCheckBox_centerIfNoTextEnabled
            boolean r0 = r4.getBoolean(r0, r9)
            r1.centerIfNoTextEnabled = r0
            int r0 = com.google.android.material.R.styleable.MaterialCheckBox_errorShown
            boolean r0 = r4.getBoolean(r0, r8)
            r1.errorShown = r0
            int r0 = com.google.android.material.R.styleable.MaterialCheckBox_errorAccessibilityLabel
            java.lang.CharSequence r0 = r4.getText(r0)
            r1.errorAccessibilityLabel = r0
            int r0 = com.google.android.material.R.styleable.MaterialCheckBox_checkedState
            boolean r3 = r4.hasValue(r0)
            if (r3 == 0) goto L_0x0132
            int r0 = r4.getInt(r0, r8)
            r13.setCheckedState(r0)
        L_0x0132:
            r2.g()
            r13.refreshButtonDrawable()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.checkbox.MaterialCheckBox.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
