package com.google.android.material.badge;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.badge.BadgeState;
import com.google.android.material.internal.TextDrawableHelper;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.resources.TextAppearance;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.Locale;

public class BadgeDrawable extends Drawable implements TextDrawableHelper.TextDrawableDelegate {
    public static final int BADGE_CONTENT_NOT_TRUNCATED = -2;
    static final int BADGE_RADIUS_NOT_SPECIFIED = -1;
    @Deprecated
    public static final int BOTTOM_END = 8388693;
    @Deprecated
    public static final int BOTTOM_START = 8388691;
    static final String DEFAULT_EXCEED_MAX_BADGE_NUMBER_SUFFIX = "+";
    static final String DEFAULT_EXCEED_MAX_BADGE_TEXT_SUFFIX = "…";
    private static final int DEFAULT_STYLE = R.style.Widget_MaterialComponents_Badge;
    private static final int DEFAULT_THEME_ATTR = R.attr.badgeStyle;
    private static final float FONT_SCALE_THRESHOLD = 0.3f;
    static final int OFFSET_ALIGNMENT_MODE_EDGE = 0;
    static final int OFFSET_ALIGNMENT_MODE_LEGACY = 1;
    private static final String TAG = "Badge";
    public static final int TOP_END = 8388661;
    public static final int TOP_START = 8388659;
    private WeakReference<View> anchorViewRef;
    private final Rect badgeBounds = new Rect();
    private float badgeCenterX;
    private float badgeCenterY;
    private final WeakReference<Context> contextRef;
    private float cornerRadius;
    private WeakReference<FrameLayout> customBadgeParentRef;
    private float halfBadgeHeight;
    private float halfBadgeWidth;
    private int maxBadgeNumber;
    private final MaterialShapeDrawable shapeDrawable;
    private final BadgeState state;
    private final TextDrawableHelper textDrawableHelper;

    @Retention(RetentionPolicy.SOURCE)
    public @interface BadgeGravity {
    }

    private BadgeDrawable(Context context, int i2, int i3, int i4, BadgeState.State state2) {
        this.contextRef = new WeakReference<>(context);
        ThemeEnforcement.checkMaterialTheme(context);
        TextDrawableHelper textDrawableHelper2 = new TextDrawableHelper(this);
        this.textDrawableHelper = textDrawableHelper2;
        textDrawableHelper2.getTextPaint().setTextAlign(Paint.Align.CENTER);
        BadgeState badgeState = new BadgeState(context, i2, i3, i4, state2);
        this.state = badgeState;
        this.shapeDrawable = new MaterialShapeDrawable(ShapeAppearanceModel.builder(context, hasBadgeContent() ? badgeState.getBadgeWithTextShapeAppearanceResId() : badgeState.getBadgeShapeAppearanceResId(), hasBadgeContent() ? badgeState.getBadgeWithTextShapeAppearanceOverlayResId() : badgeState.getBadgeShapeAppearanceOverlayResId()).build());
        restoreState();
    }

    private void autoAdjustWithinGrandparentBounds(View view) {
        float f2;
        float f3;
        View customBadgeParent = getCustomBadgeParent();
        if (customBadgeParent == null) {
            if (view.getParent() instanceof View) {
                float y2 = view.getY();
                f3 = view.getX();
                float f4 = y2;
                customBadgeParent = (View) view.getParent();
                f2 = f4;
            } else {
                return;
            }
        } else if (!isAnchorViewWrappedInCompatParent()) {
            f2 = 0.0f;
            f3 = 0.0f;
        } else if (customBadgeParent.getParent() instanceof View) {
            f2 = customBadgeParent.getY();
            f3 = customBadgeParent.getX();
            customBadgeParent = (View) customBadgeParent.getParent();
        } else {
            return;
        }
        float topCutOff = getTopCutOff(customBadgeParent, f2);
        float leftCutOff = getLeftCutOff(customBadgeParent, f3);
        float bottomCutOff = getBottomCutOff(customBadgeParent, f2);
        float rightCutoff = getRightCutoff(customBadgeParent, f3);
        if (topCutOff < 0.0f) {
            this.badgeCenterY = Math.abs(topCutOff) + this.badgeCenterY;
        }
        if (leftCutOff < 0.0f) {
            this.badgeCenterX = Math.abs(leftCutOff) + this.badgeCenterX;
        }
        if (bottomCutOff > 0.0f) {
            this.badgeCenterY -= Math.abs(bottomCutOff);
        }
        if (rightCutoff > 0.0f) {
            this.badgeCenterX -= Math.abs(rightCutoff);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00c3, code lost:
        if (r7.getLayoutDirection() == 0) goto L_0x00c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00ce, code lost:
        r6 = (((float) r6.left) - r5.halfBadgeWidth) + ((float) r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00df, code lost:
        if (r7.getLayoutDirection() == 0) goto L_0x00ce;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void calculateCenterAndBounds(android.graphics.Rect r6, android.view.View r7) {
        /*
            r5 = this;
            boolean r0 = r5.hasBadgeContent()
            if (r0 == 0) goto L_0x000b
            com.google.android.material.badge.BadgeState r0 = r5.state
            float r0 = r0.badgeWithTextRadius
            goto L_0x000f
        L_0x000b:
            com.google.android.material.badge.BadgeState r0 = r5.state
            float r0 = r0.badgeRadius
        L_0x000f:
            r5.cornerRadius = r0
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r2 = 1073741824(0x40000000, float:2.0)
            if (r1 == 0) goto L_0x001e
            r5.halfBadgeWidth = r0
        L_0x001b:
            r5.halfBadgeHeight = r0
            goto L_0x004d
        L_0x001e:
            boolean r0 = r5.hasBadgeContent()
            if (r0 == 0) goto L_0x002a
            com.google.android.material.badge.BadgeState r0 = r5.state
            float r0 = r0.badgeWithTextWidth
        L_0x0028:
            float r0 = r0 / r2
            goto L_0x002f
        L_0x002a:
            com.google.android.material.badge.BadgeState r0 = r5.state
            float r0 = r0.badgeWidth
            goto L_0x0028
        L_0x002f:
            int r0 = java.lang.Math.round(r0)
            float r0 = (float) r0
            r5.halfBadgeWidth = r0
            boolean r0 = r5.hasBadgeContent()
            if (r0 == 0) goto L_0x0042
            com.google.android.material.badge.BadgeState r0 = r5.state
            float r0 = r0.badgeWithTextHeight
        L_0x0040:
            float r0 = r0 / r2
            goto L_0x0047
        L_0x0042:
            com.google.android.material.badge.BadgeState r0 = r5.state
            float r0 = r0.badgeHeight
            goto L_0x0040
        L_0x0047:
            int r0 = java.lang.Math.round(r0)
            float r0 = (float) r0
            goto L_0x001b
        L_0x004d:
            boolean r0 = r5.hasBadgeContent()
            if (r0 == 0) goto L_0x008d
            java.lang.String r0 = r5.getBadgeContent()
            float r1 = r5.halfBadgeWidth
            com.google.android.material.internal.TextDrawableHelper r3 = r5.textDrawableHelper
            float r3 = r3.getTextWidth(r0)
            float r3 = r3 / r2
            com.google.android.material.badge.BadgeState r4 = r5.state
            int r4 = r4.getBadgeHorizontalPadding()
            float r4 = (float) r4
            float r3 = r3 + r4
            float r1 = java.lang.Math.max(r1, r3)
            r5.halfBadgeWidth = r1
            float r1 = r5.halfBadgeHeight
            com.google.android.material.internal.TextDrawableHelper r3 = r5.textDrawableHelper
            float r0 = r3.getTextHeight(r0)
            float r0 = r0 / r2
            com.google.android.material.badge.BadgeState r2 = r5.state
            int r2 = r2.getBadgeVerticalPadding()
            float r2 = (float) r2
            float r0 = r0 + r2
            float r0 = java.lang.Math.max(r1, r0)
            r5.halfBadgeHeight = r0
            float r1 = r5.halfBadgeWidth
            float r0 = java.lang.Math.max(r1, r0)
            r5.halfBadgeWidth = r0
        L_0x008d:
            int r0 = r5.getTotalVerticalOffsetForState()
            com.google.android.material.badge.BadgeState r1 = r5.state
            int r1 = r1.getBadgeGravity()
            r2 = 8388691(0x800053, float:1.175506E-38)
            if (r1 == r2) goto L_0x00a8
            r3 = 8388693(0x800055, float:1.1755063E-38)
            if (r1 == r3) goto L_0x00a8
            int r1 = r6.top
            int r1 = r1 + r0
        L_0x00a4:
            float r0 = (float) r1
            r5.badgeCenterY = r0
            goto L_0x00ac
        L_0x00a8:
            int r1 = r6.bottom
            int r1 = r1 - r0
            goto L_0x00a4
        L_0x00ac:
            int r0 = r5.getTotalHorizontalOffsetForState()
            com.google.android.material.badge.BadgeState r1 = r5.state
            int r1 = r1.getBadgeGravity()
            r3 = 8388659(0x800033, float:1.1755015E-38)
            if (r1 == r3) goto L_0x00d9
            if (r1 == r2) goto L_0x00d9
            java.util.WeakHashMap r1 = androidx.core.view.C0144b0.f2916a
            int r1 = r7.getLayoutDirection()
            if (r1 != 0) goto L_0x00ce
        L_0x00c5:
            int r6 = r6.right
            float r6 = (float) r6
            float r1 = r5.halfBadgeWidth
            float r6 = r6 + r1
            float r0 = (float) r0
            float r6 = r6 - r0
            goto L_0x00d6
        L_0x00ce:
            int r6 = r6.left
            float r6 = (float) r6
            float r1 = r5.halfBadgeWidth
            float r6 = r6 - r1
            float r0 = (float) r0
            float r6 = r6 + r0
        L_0x00d6:
            r5.badgeCenterX = r6
            goto L_0x00e2
        L_0x00d9:
            java.util.WeakHashMap r1 = androidx.core.view.C0144b0.f2916a
            int r1 = r7.getLayoutDirection()
            if (r1 != 0) goto L_0x00c5
            goto L_0x00ce
        L_0x00e2:
            com.google.android.material.badge.BadgeState r6 = r5.state
            boolean r6 = r6.isAutoAdjustedToGrandparentBounds()
            if (r6 == 0) goto L_0x00ed
            r5.autoAdjustWithinGrandparentBounds(r7)
        L_0x00ed:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.badge.BadgeDrawable.calculateCenterAndBounds(android.graphics.Rect, android.view.View):void");
    }

    public static BadgeDrawable create(Context context) {
        return new BadgeDrawable(context, 0, DEFAULT_THEME_ATTR, DEFAULT_STYLE, (BadgeState.State) null);
    }

    public static BadgeDrawable createFromResource(Context context, int i2) {
        return new BadgeDrawable(context, i2, DEFAULT_THEME_ATTR, DEFAULT_STYLE, (BadgeState.State) null);
    }

    public static BadgeDrawable createFromSavedState(Context context, BadgeState.State state2) {
        return new BadgeDrawable(context, 0, DEFAULT_THEME_ATTR, DEFAULT_STYLE, state2);
    }

    private void drawBadgeContent(Canvas canvas) {
        String badgeContent = getBadgeContent();
        if (badgeContent != null) {
            Rect rect = new Rect();
            this.textDrawableHelper.getTextPaint().getTextBounds(badgeContent, 0, badgeContent.length(), rect);
            float exactCenterY = this.badgeCenterY - rect.exactCenterY();
            canvas.drawText(badgeContent, this.badgeCenterX, (float) (rect.bottom <= 0 ? (int) exactCenterY : Math.round(exactCenterY)), this.textDrawableHelper.getTextPaint());
        }
    }

    private String getBadgeContent() {
        if (hasText()) {
            return getTextBadgeText();
        }
        if (hasNumber()) {
            return getNumberBadgeText();
        }
        return null;
    }

    private float getBottomCutOff(View view, float f2) {
        if (view.getParent() instanceof View) {
            return ((this.badgeCenterY + this.halfBadgeHeight) - (((float) ((View) view.getParent()).getHeight()) - view.getY())) + f2;
        }
        return 0.0f;
    }

    private CharSequence getEmptyContentDescription() {
        return this.state.getContentDescriptionNumberless();
    }

    private float getLeftCutOff(View view, float f2) {
        return view.getX() + (this.badgeCenterX - this.halfBadgeWidth) + f2;
    }

    private String getNumberBadgeText() {
        if (this.maxBadgeNumber == -2 || getNumber() <= this.maxBadgeNumber) {
            return NumberFormat.getInstance(this.state.getNumberLocale()).format((long) getNumber());
        }
        Context context = this.contextRef.get();
        if (context == null) {
            return "";
        }
        return String.format(this.state.getNumberLocale(), context.getString(R.string.mtrl_exceed_max_badge_number_suffix), new Object[]{Integer.valueOf(this.maxBadgeNumber), DEFAULT_EXCEED_MAX_BADGE_NUMBER_SUFFIX});
    }

    private String getNumberContentDescription() {
        Context context;
        if (this.state.getContentDescriptionQuantityStrings() == 0 || (context = this.contextRef.get()) == null) {
            return null;
        }
        if (this.maxBadgeNumber == -2 || getNumber() <= this.maxBadgeNumber) {
            return context.getResources().getQuantityString(this.state.getContentDescriptionQuantityStrings(), getNumber(), new Object[]{Integer.valueOf(getNumber())});
        }
        return context.getString(this.state.getContentDescriptionExceedsMaxBadgeNumberStringResource(), new Object[]{Integer.valueOf(this.maxBadgeNumber)});
    }

    private float getRightCutoff(View view, float f2) {
        if (view.getParent() instanceof View) {
            return ((this.badgeCenterX + this.halfBadgeWidth) - (((float) ((View) view.getParent()).getWidth()) - view.getX())) + f2;
        }
        return 0.0f;
    }

    private String getTextBadgeText() {
        String text = getText();
        int maxCharacterCount = getMaxCharacterCount();
        if (maxCharacterCount == -2 || text == null || text.length() <= maxCharacterCount) {
            return text;
        }
        Context context = this.contextRef.get();
        if (context == null) {
            return "";
        }
        String substring = text.substring(0, maxCharacterCount - 1);
        return String.format(context.getString(R.string.m3_exceed_max_badge_text_suffix), new Object[]{substring, DEFAULT_EXCEED_MAX_BADGE_TEXT_SUFFIX});
    }

    private CharSequence getTextContentDescription() {
        CharSequence contentDescriptionForText = this.state.getContentDescriptionForText();
        return contentDescriptionForText != null ? contentDescriptionForText : getText();
    }

    private float getTopCutOff(View view, float f2) {
        return view.getY() + (this.badgeCenterY - this.halfBadgeHeight) + f2;
    }

    private int getTotalHorizontalOffsetForState() {
        int horizontalOffsetWithText = hasBadgeContent() ? this.state.getHorizontalOffsetWithText() : this.state.getHorizontalOffsetWithoutText();
        if (this.state.offsetAlignmentMode == 1) {
            horizontalOffsetWithText += hasBadgeContent() ? this.state.horizontalInsetWithText : this.state.horizontalInset;
        }
        return this.state.getAdditionalHorizontalOffset() + horizontalOffsetWithText;
    }

    private int getTotalVerticalOffsetForState() {
        int verticalOffsetWithoutText = this.state.getVerticalOffsetWithoutText();
        if (hasBadgeContent()) {
            verticalOffsetWithoutText = this.state.getVerticalOffsetWithText();
            Context context = this.contextRef.get();
            if (context != null) {
                verticalOffsetWithoutText = AnimationUtils.lerp(verticalOffsetWithoutText, verticalOffsetWithoutText - this.state.getLargeFontVerticalOffsetAdjustment(), AnimationUtils.lerp(0.0f, 1.0f, FONT_SCALE_THRESHOLD, 1.0f, MaterialResources.getFontScale(context) - 1.0f));
            }
        }
        if (this.state.offsetAlignmentMode == 0) {
            verticalOffsetWithoutText -= Math.round(this.halfBadgeHeight);
        }
        return this.state.getAdditionalVerticalOffset() + verticalOffsetWithoutText;
    }

    private boolean hasBadgeContent() {
        return hasText() || hasNumber();
    }

    private boolean isAnchorViewWrappedInCompatParent() {
        FrameLayout customBadgeParent = getCustomBadgeParent();
        return customBadgeParent != null && customBadgeParent.getId() == R.id.mtrl_anchor_parent;
    }

    private void onAlphaUpdated() {
        this.textDrawableHelper.getTextPaint().setAlpha(getAlpha());
        invalidateSelf();
    }

    private void onBackgroundColorUpdated() {
        ColorStateList valueOf = ColorStateList.valueOf(this.state.getBackgroundColor());
        if (this.shapeDrawable.getFillColor() != valueOf) {
            this.shapeDrawable.setFillColor(valueOf);
            invalidateSelf();
        }
    }

    private void onBadgeContentUpdated() {
        this.textDrawableHelper.setTextSizeDirty(true);
        onBadgeShapeAppearanceUpdated();
        updateCenterAndBounds();
        invalidateSelf();
    }

    private void onBadgeGravityUpdated() {
        WeakReference<View> weakReference = this.anchorViewRef;
        if (weakReference != null && weakReference.get() != null) {
            View view = this.anchorViewRef.get();
            WeakReference<FrameLayout> weakReference2 = this.customBadgeParentRef;
            updateBadgeCoordinates(view, weakReference2 != null ? weakReference2.get() : null);
        }
    }

    private void onBadgeShapeAppearanceUpdated() {
        Context context = this.contextRef.get();
        if (context != null) {
            this.shapeDrawable.setShapeAppearanceModel(ShapeAppearanceModel.builder(context, hasBadgeContent() ? this.state.getBadgeWithTextShapeAppearanceResId() : this.state.getBadgeShapeAppearanceResId(), hasBadgeContent() ? this.state.getBadgeWithTextShapeAppearanceOverlayResId() : this.state.getBadgeShapeAppearanceOverlayResId()).build());
            invalidateSelf();
        }
    }

    private void onBadgeTextAppearanceUpdated() {
        TextAppearance textAppearance;
        Context context = this.contextRef.get();
        if (context != null && this.textDrawableHelper.getTextAppearance() != (textAppearance = new TextAppearance(context, this.state.getTextAppearanceResId()))) {
            this.textDrawableHelper.setTextAppearance(textAppearance, context);
            onBadgeTextColorUpdated();
            updateCenterAndBounds();
            invalidateSelf();
        }
    }

    private void onBadgeTextColorUpdated() {
        this.textDrawableHelper.getTextPaint().setColor(this.state.getBadgeTextColor());
        invalidateSelf();
    }

    private void onMaxBadgeLengthUpdated() {
        updateMaxBadgeNumber();
        this.textDrawableHelper.setTextSizeDirty(true);
        updateCenterAndBounds();
        invalidateSelf();
    }

    private void onNumberUpdated() {
        if (!hasText()) {
            onBadgeContentUpdated();
        }
    }

    private void onTextUpdated() {
        onBadgeContentUpdated();
    }

    private void onVisibilityUpdated() {
        boolean isVisible = this.state.isVisible();
        setVisible(isVisible, false);
        if (BadgeUtils.USE_COMPAT_PARENT && getCustomBadgeParent() != null && !isVisible) {
            ((ViewGroup) getCustomBadgeParent().getParent()).invalidate();
        }
    }

    private void restoreState() {
        onBadgeShapeAppearanceUpdated();
        onBadgeTextAppearanceUpdated();
        onMaxBadgeLengthUpdated();
        onBadgeContentUpdated();
        onAlphaUpdated();
        onBackgroundColorUpdated();
        onBadgeTextColorUpdated();
        onBadgeGravityUpdated();
        updateCenterAndBounds();
        onVisibilityUpdated();
    }

    private void tryWrapAnchorInCompatParent(final View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup == null || viewGroup.getId() != R.id.mtrl_anchor_parent) {
            WeakReference<FrameLayout> weakReference = this.customBadgeParentRef;
            if (weakReference == null || weakReference.get() != viewGroup) {
                updateAnchorParentToNotClip(view);
                final FrameLayout frameLayout = new FrameLayout(view.getContext());
                frameLayout.setId(R.id.mtrl_anchor_parent);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                frameLayout.setLayoutParams(view.getLayoutParams());
                frameLayout.setMinimumWidth(view.getWidth());
                frameLayout.setMinimumHeight(view.getHeight());
                int indexOfChild = viewGroup.indexOfChild(view);
                viewGroup.removeViewAt(indexOfChild);
                view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                frameLayout.addView(view);
                viewGroup.addView(frameLayout, indexOfChild);
                this.customBadgeParentRef = new WeakReference<>(frameLayout);
                frameLayout.post(new Runnable() {
                    public void run() {
                        BadgeDrawable.this.updateBadgeCoordinates(view, frameLayout);
                    }
                });
            }
        }
    }

    private static void updateAnchorParentToNotClip(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }

    private void updateCenterAndBounds() {
        Context context = this.contextRef.get();
        WeakReference<View> weakReference = this.anchorViewRef;
        ViewGroup viewGroup = null;
        View view = weakReference != null ? weakReference.get() : null;
        if (context != null && view != null) {
            Rect rect = new Rect();
            rect.set(this.badgeBounds);
            Rect rect2 = new Rect();
            view.getDrawingRect(rect2);
            WeakReference<FrameLayout> weakReference2 = this.customBadgeParentRef;
            if (weakReference2 != null) {
                viewGroup = weakReference2.get();
            }
            if (viewGroup != null || BadgeUtils.USE_COMPAT_PARENT) {
                if (viewGroup == null) {
                    viewGroup = (ViewGroup) view.getParent();
                }
                viewGroup.offsetDescendantRectToMyCoords(view, rect2);
            }
            calculateCenterAndBounds(rect2, view);
            BadgeUtils.updateBadgeBounds(this.badgeBounds, this.badgeCenterX, this.badgeCenterY, this.halfBadgeWidth, this.halfBadgeHeight);
            float f2 = this.cornerRadius;
            if (f2 != -1.0f) {
                this.shapeDrawable.setCornerSize(f2);
            }
            if (!rect.equals(this.badgeBounds)) {
                this.shapeDrawable.setBounds(this.badgeBounds);
            }
        }
    }

    private void updateMaxBadgeNumber() {
        this.maxBadgeNumber = getMaxCharacterCount() != -2 ? ((int) Math.pow(10.0d, ((double) getMaxCharacterCount()) - 1.0d)) - 1 : getMaxNumber();
    }

    public void clearNumber() {
        if (this.state.hasNumber()) {
            this.state.clearNumber();
            onNumberUpdated();
        }
    }

    public void clearText() {
        if (this.state.hasText()) {
            this.state.clearText();
            onTextUpdated();
        }
    }

    public void draw(Canvas canvas) {
        if (!getBounds().isEmpty() && getAlpha() != 0 && isVisible()) {
            this.shapeDrawable.draw(canvas);
            if (hasBadgeContent()) {
                drawBadgeContent(canvas);
            }
        }
    }

    public int getAdditionalHorizontalOffset() {
        return this.state.getAdditionalHorizontalOffset();
    }

    public int getAdditionalVerticalOffset() {
        return this.state.getAdditionalVerticalOffset();
    }

    public int getAlpha() {
        return this.state.getAlpha();
    }

    public int getBackgroundColor() {
        return this.shapeDrawable.getFillColor().getDefaultColor();
    }

    public int getBadgeGravity() {
        return this.state.getBadgeGravity();
    }

    public Locale getBadgeNumberLocale() {
        return this.state.getNumberLocale();
    }

    public int getBadgeTextColor() {
        return this.textDrawableHelper.getTextPaint().getColor();
    }

    public CharSequence getContentDescription() {
        if (!isVisible()) {
            return null;
        }
        return hasText() ? getTextContentDescription() : hasNumber() ? getNumberContentDescription() : getEmptyContentDescription();
    }

    public FrameLayout getCustomBadgeParent() {
        WeakReference<FrameLayout> weakReference = this.customBadgeParentRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public int getHorizontalOffset() {
        return this.state.getHorizontalOffsetWithoutText();
    }

    public int getHorizontalOffsetWithText() {
        return this.state.getHorizontalOffsetWithText();
    }

    public int getHorizontalOffsetWithoutText() {
        return this.state.getHorizontalOffsetWithoutText();
    }

    public int getHorizontalPadding() {
        return this.state.getBadgeHorizontalPadding();
    }

    public int getIntrinsicHeight() {
        return this.badgeBounds.height();
    }

    public int getIntrinsicWidth() {
        return this.badgeBounds.width();
    }

    public int getLargeFontVerticalOffsetAdjustment() {
        return this.state.getLargeFontVerticalOffsetAdjustment();
    }

    public int getMaxCharacterCount() {
        return this.state.getMaxCharacterCount();
    }

    public int getMaxNumber() {
        return this.state.getMaxNumber();
    }

    public int getNumber() {
        if (this.state.hasNumber()) {
            return this.state.getNumber();
        }
        return 0;
    }

    public int getOpacity() {
        return -3;
    }

    public BadgeState.State getSavedState() {
        return this.state.getOverridingState();
    }

    public String getText() {
        return this.state.getText();
    }

    public int getVerticalOffset() {
        return this.state.getVerticalOffsetWithoutText();
    }

    public int getVerticalOffsetWithText() {
        return this.state.getVerticalOffsetWithText();
    }

    public int getVerticalOffsetWithoutText() {
        return this.state.getVerticalOffsetWithoutText();
    }

    public int getVerticalPadding() {
        return this.state.getBadgeVerticalPadding();
    }

    public boolean hasNumber() {
        return !this.state.hasText() && this.state.hasNumber();
    }

    public boolean hasText() {
        return this.state.hasText();
    }

    public boolean isStateful() {
        return false;
    }

    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    public void onTextSizeChange() {
        invalidateSelf();
    }

    public void setAdditionalHorizontalOffset(int i2) {
        this.state.setAdditionalHorizontalOffset(i2);
        updateCenterAndBounds();
    }

    public void setAdditionalVerticalOffset(int i2) {
        this.state.setAdditionalVerticalOffset(i2);
        updateCenterAndBounds();
    }

    public void setAlpha(int i2) {
        this.state.setAlpha(i2);
        onAlphaUpdated();
    }

    public void setAutoAdjustToWithinGrandparentBounds(boolean z2) {
        if (this.state.isAutoAdjustedToGrandparentBounds() != z2) {
            this.state.setAutoAdjustToGrandparentBounds(z2);
            WeakReference<View> weakReference = this.anchorViewRef;
            if (weakReference != null && weakReference.get() != null) {
                autoAdjustWithinGrandparentBounds(this.anchorViewRef.get());
            }
        }
    }

    public void setBackgroundColor(int i2) {
        this.state.setBackgroundColor(i2);
        onBackgroundColorUpdated();
    }

    public void setBadgeGravity(int i2) {
        if (i2 == 8388691 || i2 == 8388693) {
            Log.w(TAG, "Bottom badge gravities are deprecated; please use a top gravity instead.");
        }
        if (this.state.getBadgeGravity() != i2) {
            this.state.setBadgeGravity(i2);
            onBadgeGravityUpdated();
        }
    }

    public void setBadgeNumberLocale(Locale locale) {
        if (!locale.equals(this.state.getNumberLocale())) {
            this.state.setNumberLocale(locale);
            invalidateSelf();
        }
    }

    public void setBadgeTextColor(int i2) {
        if (this.textDrawableHelper.getTextPaint().getColor() != i2) {
            this.state.setBadgeTextColor(i2);
            onBadgeTextColorUpdated();
        }
    }

    public void setBadgeWithTextShapeAppearance(int i2) {
        this.state.setBadgeWithTextShapeAppearanceResId(i2);
        onBadgeShapeAppearanceUpdated();
    }

    public void setBadgeWithTextShapeAppearanceOverlay(int i2) {
        this.state.setBadgeWithTextShapeAppearanceOverlayResId(i2);
        onBadgeShapeAppearanceUpdated();
    }

    public void setBadgeWithoutTextShapeAppearance(int i2) {
        this.state.setBadgeShapeAppearanceResId(i2);
        onBadgeShapeAppearanceUpdated();
    }

    public void setBadgeWithoutTextShapeAppearanceOverlay(int i2) {
        this.state.setBadgeShapeAppearanceOverlayResId(i2);
        onBadgeShapeAppearanceUpdated();
    }

    public void setColorFilter(ColorFilter colorFilter) {
    }

    public void setContentDescriptionExceedsMaxBadgeNumberStringResource(int i2) {
        this.state.setContentDescriptionExceedsMaxBadgeNumberStringResource(i2);
    }

    public void setContentDescriptionForText(CharSequence charSequence) {
        this.state.setContentDescriptionForText(charSequence);
    }

    public void setContentDescriptionNumberless(CharSequence charSequence) {
        this.state.setContentDescriptionNumberless(charSequence);
    }

    public void setContentDescriptionQuantityStringsResource(int i2) {
        this.state.setContentDescriptionQuantityStringsResource(i2);
    }

    public void setHorizontalOffset(int i2) {
        setHorizontalOffsetWithoutText(i2);
        setHorizontalOffsetWithText(i2);
    }

    public void setHorizontalOffsetWithText(int i2) {
        this.state.setHorizontalOffsetWithText(i2);
        updateCenterAndBounds();
    }

    public void setHorizontalOffsetWithoutText(int i2) {
        this.state.setHorizontalOffsetWithoutText(i2);
        updateCenterAndBounds();
    }

    public void setHorizontalPadding(int i2) {
        if (i2 != this.state.getBadgeHorizontalPadding()) {
            this.state.setBadgeHorizontalPadding(i2);
            updateCenterAndBounds();
        }
    }

    public void setLargeFontVerticalOffsetAdjustment(int i2) {
        this.state.setLargeFontVerticalOffsetAdjustment(i2);
        updateCenterAndBounds();
    }

    public void setMaxCharacterCount(int i2) {
        if (this.state.getMaxCharacterCount() != i2) {
            this.state.setMaxCharacterCount(i2);
            onMaxBadgeLengthUpdated();
        }
    }

    public void setMaxNumber(int i2) {
        if (this.state.getMaxNumber() != i2) {
            this.state.setMaxNumber(i2);
            onMaxBadgeLengthUpdated();
        }
    }

    public void setNumber(int i2) {
        int max = Math.max(0, i2);
        if (this.state.getNumber() != max) {
            this.state.setNumber(max);
            onNumberUpdated();
        }
    }

    public void setText(String str) {
        if (!TextUtils.equals(this.state.getText(), str)) {
            this.state.setText(str);
            onTextUpdated();
        }
    }

    public void setTextAppearance(int i2) {
        this.state.setTextAppearanceResId(i2);
        onBadgeTextAppearanceUpdated();
    }

    public void setVerticalOffset(int i2) {
        setVerticalOffsetWithoutText(i2);
        setVerticalOffsetWithText(i2);
    }

    public void setVerticalOffsetWithText(int i2) {
        this.state.setVerticalOffsetWithText(i2);
        updateCenterAndBounds();
    }

    public void setVerticalOffsetWithoutText(int i2) {
        this.state.setVerticalOffsetWithoutText(i2);
        updateCenterAndBounds();
    }

    public void setVerticalPadding(int i2) {
        if (i2 != this.state.getBadgeVerticalPadding()) {
            this.state.setBadgeVerticalPadding(i2);
            updateCenterAndBounds();
        }
    }

    public void setVisible(boolean z2) {
        this.state.setVisible(z2);
        onVisibilityUpdated();
    }

    public void updateBadgeCoordinates(View view) {
        updateBadgeCoordinates(view, (FrameLayout) null);
    }

    @Deprecated
    public void updateBadgeCoordinates(View view, ViewGroup viewGroup) {
        if (viewGroup instanceof FrameLayout) {
            updateBadgeCoordinates(view, (FrameLayout) viewGroup);
            return;
        }
        throw new IllegalArgumentException("customBadgeParent must be a FrameLayout");
    }

    public void updateBadgeCoordinates(View view, FrameLayout frameLayout) {
        this.anchorViewRef = new WeakReference<>(view);
        boolean z2 = BadgeUtils.USE_COMPAT_PARENT;
        if (!z2 || frameLayout != null) {
            this.customBadgeParentRef = new WeakReference<>(frameLayout);
        } else {
            tryWrapAnchorInCompatParent(view);
        }
        if (!z2) {
            updateAnchorParentToNotClip(view);
        }
        updateCenterAndBounds();
        invalidateSelf();
    }
}
