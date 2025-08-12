package com.google.android.material.badge;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.google.android.material.R;
import com.google.android.material.drawable.DrawableUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import java.util.Locale;

public final class BadgeState {
    private static final String BADGE_RESOURCE_TAG = "badge";
    final float badgeHeight;
    final float badgeRadius;
    final float badgeWidth;
    final float badgeWithTextHeight;
    final float badgeWithTextRadius;
    final float badgeWithTextWidth;
    private final State currentState;
    final int horizontalInset;
    final int horizontalInsetWithText;
    int offsetAlignmentMode;
    private final State overridingState;

    public static final class State implements Parcelable {
        private static final int BADGE_NUMBER_NONE = -1;
        public static final Parcelable.Creator<State> CREATOR = new Parcelable.Creator<State>() {
            public State createFromParcel(Parcel parcel) {
                return new State(parcel);
            }

            public State[] newArray(int i2) {
                return new State[i2];
            }
        };
        private static final int NOT_SET = -2;
        /* access modifiers changed from: private */
        public Integer additionalHorizontalOffset;
        /* access modifiers changed from: private */
        public Integer additionalVerticalOffset;
        /* access modifiers changed from: private */
        public int alpha = 255;
        /* access modifiers changed from: private */
        public Boolean autoAdjustToWithinGrandparentBounds;
        /* access modifiers changed from: private */
        public Integer backgroundColor;
        /* access modifiers changed from: private */
        public Integer badgeGravity;
        /* access modifiers changed from: private */
        public Integer badgeHorizontalPadding;
        /* access modifiers changed from: private */
        public int badgeResId;
        /* access modifiers changed from: private */
        public Integer badgeShapeAppearanceOverlayResId;
        /* access modifiers changed from: private */
        public Integer badgeShapeAppearanceResId;
        /* access modifiers changed from: private */
        public Integer badgeTextAppearanceResId;
        /* access modifiers changed from: private */
        public Integer badgeTextColor;
        /* access modifiers changed from: private */
        public Integer badgeVerticalPadding;
        /* access modifiers changed from: private */
        public Integer badgeWithTextShapeAppearanceOverlayResId;
        /* access modifiers changed from: private */
        public Integer badgeWithTextShapeAppearanceResId;
        /* access modifiers changed from: private */
        public int contentDescriptionExceedsMaxBadgeNumberRes;
        /* access modifiers changed from: private */
        public CharSequence contentDescriptionForText;
        /* access modifiers changed from: private */
        public CharSequence contentDescriptionNumberless;
        /* access modifiers changed from: private */
        public int contentDescriptionQuantityStrings;
        /* access modifiers changed from: private */
        public Integer horizontalOffsetWithText;
        /* access modifiers changed from: private */
        public Integer horizontalOffsetWithoutText;
        /* access modifiers changed from: private */
        public Boolean isVisible = Boolean.TRUE;
        /* access modifiers changed from: private */
        public Integer largeFontVerticalOffsetAdjustment;
        /* access modifiers changed from: private */
        public int maxCharacterCount = -2;
        /* access modifiers changed from: private */
        public int maxNumber = -2;
        /* access modifiers changed from: private */
        public int number = -2;
        /* access modifiers changed from: private */
        public Locale numberLocale;
        /* access modifiers changed from: private */
        public String text;
        /* access modifiers changed from: private */
        public Integer verticalOffsetWithText;
        /* access modifiers changed from: private */
        public Integer verticalOffsetWithoutText;

        public State() {
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeInt(this.badgeResId);
            parcel.writeSerializable(this.backgroundColor);
            parcel.writeSerializable(this.badgeTextColor);
            parcel.writeSerializable(this.badgeTextAppearanceResId);
            parcel.writeSerializable(this.badgeShapeAppearanceResId);
            parcel.writeSerializable(this.badgeShapeAppearanceOverlayResId);
            parcel.writeSerializable(this.badgeWithTextShapeAppearanceResId);
            parcel.writeSerializable(this.badgeWithTextShapeAppearanceOverlayResId);
            parcel.writeInt(this.alpha);
            parcel.writeString(this.text);
            parcel.writeInt(this.number);
            parcel.writeInt(this.maxCharacterCount);
            parcel.writeInt(this.maxNumber);
            CharSequence charSequence = this.contentDescriptionForText;
            String str = null;
            parcel.writeString(charSequence != null ? charSequence.toString() : null);
            CharSequence charSequence2 = this.contentDescriptionNumberless;
            if (charSequence2 != null) {
                str = charSequence2.toString();
            }
            parcel.writeString(str);
            parcel.writeInt(this.contentDescriptionQuantityStrings);
            parcel.writeSerializable(this.badgeGravity);
            parcel.writeSerializable(this.badgeHorizontalPadding);
            parcel.writeSerializable(this.badgeVerticalPadding);
            parcel.writeSerializable(this.horizontalOffsetWithoutText);
            parcel.writeSerializable(this.verticalOffsetWithoutText);
            parcel.writeSerializable(this.horizontalOffsetWithText);
            parcel.writeSerializable(this.verticalOffsetWithText);
            parcel.writeSerializable(this.largeFontVerticalOffsetAdjustment);
            parcel.writeSerializable(this.additionalHorizontalOffset);
            parcel.writeSerializable(this.additionalVerticalOffset);
            parcel.writeSerializable(this.isVisible);
            parcel.writeSerializable(this.numberLocale);
            parcel.writeSerializable(this.autoAdjustToWithinGrandparentBounds);
        }

        public State(Parcel parcel) {
            this.badgeResId = parcel.readInt();
            this.backgroundColor = (Integer) parcel.readSerializable();
            this.badgeTextColor = (Integer) parcel.readSerializable();
            this.badgeTextAppearanceResId = (Integer) parcel.readSerializable();
            this.badgeShapeAppearanceResId = (Integer) parcel.readSerializable();
            this.badgeShapeAppearanceOverlayResId = (Integer) parcel.readSerializable();
            this.badgeWithTextShapeAppearanceResId = (Integer) parcel.readSerializable();
            this.badgeWithTextShapeAppearanceOverlayResId = (Integer) parcel.readSerializable();
            this.alpha = parcel.readInt();
            this.text = parcel.readString();
            this.number = parcel.readInt();
            this.maxCharacterCount = parcel.readInt();
            this.maxNumber = parcel.readInt();
            this.contentDescriptionForText = parcel.readString();
            this.contentDescriptionNumberless = parcel.readString();
            this.contentDescriptionQuantityStrings = parcel.readInt();
            this.badgeGravity = (Integer) parcel.readSerializable();
            this.badgeHorizontalPadding = (Integer) parcel.readSerializable();
            this.badgeVerticalPadding = (Integer) parcel.readSerializable();
            this.horizontalOffsetWithoutText = (Integer) parcel.readSerializable();
            this.verticalOffsetWithoutText = (Integer) parcel.readSerializable();
            this.horizontalOffsetWithText = (Integer) parcel.readSerializable();
            this.verticalOffsetWithText = (Integer) parcel.readSerializable();
            this.largeFontVerticalOffsetAdjustment = (Integer) parcel.readSerializable();
            this.additionalHorizontalOffset = (Integer) parcel.readSerializable();
            this.additionalVerticalOffset = (Integer) parcel.readSerializable();
            this.isVisible = (Boolean) parcel.readSerializable();
            this.numberLocale = (Locale) parcel.readSerializable();
            this.autoAdjustToWithinGrandparentBounds = (Boolean) parcel.readSerializable();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x02b9  */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x02c0  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x02d5  */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x02e4  */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x02f9  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x0308  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x031d  */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x0324  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x0339  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x033b  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x0350  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x0352  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x0367  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x036e  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x0386  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x039d  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x00c0  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00c8  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00e2  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00e9  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00f6  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00f9  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0106  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0109  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x012f  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0136  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0143  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x014a  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0157  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0160  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0175  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x017c  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0191  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x019a  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x01af  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x01b6  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x01cb  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x01d2  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x01e7  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x01f0  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0205  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x020d  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x023a  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0244  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0259  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0266  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x027b  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0288  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x029d  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x02a4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public BadgeState(android.content.Context r7, int r8, int r9, int r10, com.google.android.material.badge.BadgeState.State r11) {
        /*
            r6 = this;
            r6.<init>()
            com.google.android.material.badge.BadgeState$State r0 = new com.google.android.material.badge.BadgeState$State
            r0.<init>()
            r6.currentState = r0
            if (r11 != 0) goto L_0x0011
            com.google.android.material.badge.BadgeState$State r11 = new com.google.android.material.badge.BadgeState$State
            r11.<init>()
        L_0x0011:
            if (r8 == 0) goto L_0x0016
            int unused = r11.badgeResId = r8
        L_0x0016:
            int r8 = r11.badgeResId
            android.content.res.TypedArray r8 = r6.generateTypedArray(r7, r8, r9, r10)
            android.content.res.Resources r9 = r7.getResources()
            int r10 = com.google.android.material.R.styleable.Badge_badgeRadius
            r1 = -1
            int r10 = r8.getDimensionPixelSize(r10, r1)
            float r10 = (float) r10
            r6.badgeRadius = r10
            android.content.res.Resources r10 = r7.getResources()
            int r2 = com.google.android.material.R.dimen.mtrl_badge_horizontal_edge_offset
            int r10 = r10.getDimensionPixelSize(r2)
            r6.horizontalInset = r10
            android.content.res.Resources r10 = r7.getResources()
            int r2 = com.google.android.material.R.dimen.mtrl_badge_text_horizontal_edge_offset
            int r10 = r10.getDimensionPixelSize(r2)
            r6.horizontalInsetWithText = r10
            int r10 = com.google.android.material.R.styleable.Badge_badgeWithTextRadius
            int r10 = r8.getDimensionPixelSize(r10, r1)
            float r10 = (float) r10
            r6.badgeWithTextRadius = r10
            int r10 = com.google.android.material.R.styleable.Badge_badgeWidth
            int r2 = com.google.android.material.R.dimen.m3_badge_size
            float r3 = r9.getDimension(r2)
            float r10 = r8.getDimension(r10, r3)
            r6.badgeWidth = r10
            int r10 = com.google.android.material.R.styleable.Badge_badgeWithTextWidth
            int r3 = com.google.android.material.R.dimen.m3_badge_with_text_size
            float r4 = r9.getDimension(r3)
            float r10 = r8.getDimension(r10, r4)
            r6.badgeWithTextWidth = r10
            int r10 = com.google.android.material.R.styleable.Badge_badgeHeight
            float r2 = r9.getDimension(r2)
            float r10 = r8.getDimension(r10, r2)
            r6.badgeHeight = r10
            int r10 = com.google.android.material.R.styleable.Badge_badgeWithTextHeight
            float r2 = r9.getDimension(r3)
            float r10 = r8.getDimension(r10, r2)
            r6.badgeWithTextHeight = r10
            int r10 = com.google.android.material.R.styleable.Badge_offsetAlignmentMode
            r2 = 1
            int r10 = r8.getInt(r10, r2)
            r6.offsetAlignmentMode = r10
            int r10 = r11.alpha
            r3 = -2
            if (r10 != r3) goto L_0x0094
            r10 = 255(0xff, float:3.57E-43)
            goto L_0x0098
        L_0x0094:
            int r10 = r11.alpha
        L_0x0098:
            int unused = r0.alpha = r10
            int r10 = r11.number
            r4 = 0
            if (r10 == r3) goto L_0x00aa
            int r10 = r11.number
        L_0x00a6:
            int unused = r0.number = r10
            goto L_0x00ba
        L_0x00aa:
            int r10 = com.google.android.material.R.styleable.Badge_number
            boolean r5 = r8.hasValue(r10)
            if (r5 == 0) goto L_0x00b7
            int r10 = r8.getInt(r10, r4)
            goto L_0x00a6
        L_0x00b7:
            int unused = r0.number = r1
        L_0x00ba:
            java.lang.String r10 = r11.text
            if (r10 == 0) goto L_0x00c8
            java.lang.String r10 = r11.text
        L_0x00c4:
            java.lang.String unused = r0.text = r10
            goto L_0x00d5
        L_0x00c8:
            int r10 = com.google.android.material.R.styleable.Badge_badgeText
            boolean r1 = r8.hasValue(r10)
            if (r1 == 0) goto L_0x00d5
            java.lang.String r10 = r8.getString(r10)
            goto L_0x00c4
        L_0x00d5:
            java.lang.CharSequence r10 = r11.contentDescriptionForText
            java.lang.CharSequence unused = r0.contentDescriptionForText = r10
            java.lang.CharSequence r10 = r11.contentDescriptionNumberless
            if (r10 != 0) goto L_0x00e9
            int r10 = com.google.android.material.R.string.mtrl_badge_numberless_content_description
            java.lang.String r10 = r7.getString(r10)
            goto L_0x00ed
        L_0x00e9:
            java.lang.CharSequence r10 = r11.contentDescriptionNumberless
        L_0x00ed:
            java.lang.CharSequence unused = r0.contentDescriptionNumberless = r10
            int r10 = r11.contentDescriptionQuantityStrings
            if (r10 != 0) goto L_0x00f9
            int r10 = com.google.android.material.R.plurals.mtrl_badge_content_description
            goto L_0x00fd
        L_0x00f9:
            int r10 = r11.contentDescriptionQuantityStrings
        L_0x00fd:
            int unused = r0.contentDescriptionQuantityStrings = r10
            int r10 = r11.contentDescriptionExceedsMaxBadgeNumberRes
            if (r10 != 0) goto L_0x0109
            int r10 = com.google.android.material.R.string.mtrl_exceed_max_badge_number_content_description
            goto L_0x010d
        L_0x0109:
            int r10 = r11.contentDescriptionExceedsMaxBadgeNumberRes
        L_0x010d:
            int unused = r0.contentDescriptionExceedsMaxBadgeNumberRes = r10
            java.lang.Boolean r10 = r11.isVisible
            if (r10 == 0) goto L_0x0122
            java.lang.Boolean r10 = r11.isVisible
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L_0x0121
            goto L_0x0122
        L_0x0121:
            r2 = r4
        L_0x0122:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r2)
            java.lang.Boolean unused = r0.isVisible = r10
            int r10 = r11.maxCharacterCount
            if (r10 != r3) goto L_0x0136
            int r10 = com.google.android.material.R.styleable.Badge_maxCharacterCount
            int r10 = r8.getInt(r10, r3)
            goto L_0x013a
        L_0x0136:
            int r10 = r11.maxCharacterCount
        L_0x013a:
            int unused = r0.maxCharacterCount = r10
            int r10 = r11.maxNumber
            if (r10 != r3) goto L_0x014a
            int r10 = com.google.android.material.R.styleable.Badge_maxNumber
            int r10 = r8.getInt(r10, r3)
            goto L_0x014e
        L_0x014a:
            int r10 = r11.maxNumber
        L_0x014e:
            int unused = r0.maxNumber = r10
            java.lang.Integer r10 = r11.badgeShapeAppearanceResId
            if (r10 != 0) goto L_0x0160
            int r10 = com.google.android.material.R.styleable.Badge_badgeShapeAppearance
            int r1 = com.google.android.material.R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full
            int r10 = r8.getResourceId(r10, r1)
            goto L_0x0168
        L_0x0160:
            java.lang.Integer r10 = r11.badgeShapeAppearanceResId
            int r10 = r10.intValue()
        L_0x0168:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Integer unused = r0.badgeShapeAppearanceResId = r10
            java.lang.Integer r10 = r11.badgeShapeAppearanceOverlayResId
            if (r10 != 0) goto L_0x017c
            int r10 = com.google.android.material.R.styleable.Badge_badgeShapeAppearanceOverlay
            int r10 = r8.getResourceId(r10, r4)
            goto L_0x0184
        L_0x017c:
            java.lang.Integer r10 = r11.badgeShapeAppearanceOverlayResId
            int r10 = r10.intValue()
        L_0x0184:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Integer unused = r0.badgeShapeAppearanceOverlayResId = r10
            java.lang.Integer r10 = r11.badgeWithTextShapeAppearanceResId
            if (r10 != 0) goto L_0x019a
            int r10 = com.google.android.material.R.styleable.Badge_badgeWithTextShapeAppearance
            int r1 = com.google.android.material.R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full
            int r10 = r8.getResourceId(r10, r1)
            goto L_0x01a2
        L_0x019a:
            java.lang.Integer r10 = r11.badgeWithTextShapeAppearanceResId
            int r10 = r10.intValue()
        L_0x01a2:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Integer unused = r0.badgeWithTextShapeAppearanceResId = r10
            java.lang.Integer r10 = r11.badgeWithTextShapeAppearanceOverlayResId
            if (r10 != 0) goto L_0x01b6
            int r10 = com.google.android.material.R.styleable.Badge_badgeWithTextShapeAppearanceOverlay
            int r10 = r8.getResourceId(r10, r4)
            goto L_0x01be
        L_0x01b6:
            java.lang.Integer r10 = r11.badgeWithTextShapeAppearanceOverlayResId
            int r10 = r10.intValue()
        L_0x01be:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Integer unused = r0.badgeWithTextShapeAppearanceOverlayResId = r10
            java.lang.Integer r10 = r11.backgroundColor
            if (r10 != 0) goto L_0x01d2
            int r10 = com.google.android.material.R.styleable.Badge_backgroundColor
            int r10 = readColorFromAttributes(r7, r8, r10)
            goto L_0x01da
        L_0x01d2:
            java.lang.Integer r10 = r11.backgroundColor
            int r10 = r10.intValue()
        L_0x01da:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Integer unused = r0.backgroundColor = r10
            java.lang.Integer r10 = r11.badgeTextAppearanceResId
            if (r10 != 0) goto L_0x01f0
            int r10 = com.google.android.material.R.styleable.Badge_badgeTextAppearance
            int r1 = com.google.android.material.R.style.TextAppearance_MaterialComponents_Badge
            int r10 = r8.getResourceId(r10, r1)
            goto L_0x01f8
        L_0x01f0:
            java.lang.Integer r10 = r11.badgeTextAppearanceResId
            int r10 = r10.intValue()
        L_0x01f8:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Integer unused = r0.badgeTextAppearanceResId = r10
            java.lang.Integer r10 = r11.badgeTextColor
            if (r10 == 0) goto L_0x020d
            java.lang.Integer r7 = r11.badgeTextColor
        L_0x0209:
            java.lang.Integer unused = r0.badgeTextColor = r7
            goto L_0x0234
        L_0x020d:
            int r10 = com.google.android.material.R.styleable.Badge_badgeTextColor
            boolean r1 = r8.hasValue(r10)
            if (r1 == 0) goto L_0x021e
            int r7 = readColorFromAttributes(r7, r8, r10)
        L_0x0219:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            goto L_0x0209
        L_0x021e:
            com.google.android.material.resources.TextAppearance r10 = new com.google.android.material.resources.TextAppearance
            java.lang.Integer r1 = r0.badgeTextAppearanceResId
            int r1 = r1.intValue()
            r10.<init>(r7, r1)
            android.content.res.ColorStateList r7 = r10.getTextColor()
            int r7 = r7.getDefaultColor()
            goto L_0x0219
        L_0x0234:
            java.lang.Integer r7 = r11.badgeGravity
            if (r7 != 0) goto L_0x0244
            int r7 = com.google.android.material.R.styleable.Badge_badgeGravity
            r10 = 8388661(0x800035, float:1.1755018E-38)
            int r7 = r8.getInt(r7, r10)
            goto L_0x024c
        L_0x0244:
            java.lang.Integer r7 = r11.badgeGravity
            int r7 = r7.intValue()
        L_0x024c:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Integer unused = r0.badgeGravity = r7
            java.lang.Integer r7 = r11.badgeHorizontalPadding
            if (r7 != 0) goto L_0x0266
            int r7 = com.google.android.material.R.styleable.Badge_badgeWidePadding
            int r10 = com.google.android.material.R.dimen.mtrl_badge_long_text_horizontal_padding
            int r10 = r9.getDimensionPixelSize(r10)
            int r7 = r8.getDimensionPixelSize(r7, r10)
            goto L_0x026e
        L_0x0266:
            java.lang.Integer r7 = r11.badgeHorizontalPadding
            int r7 = r7.intValue()
        L_0x026e:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Integer unused = r0.badgeHorizontalPadding = r7
            java.lang.Integer r7 = r11.badgeVerticalPadding
            if (r7 != 0) goto L_0x0288
            int r7 = com.google.android.material.R.styleable.Badge_badgeVerticalPadding
            int r10 = com.google.android.material.R.dimen.m3_badge_with_text_vertical_padding
            int r9 = r9.getDimensionPixelSize(r10)
            int r7 = r8.getDimensionPixelSize(r7, r9)
            goto L_0x0290
        L_0x0288:
            java.lang.Integer r7 = r11.badgeVerticalPadding
            int r7 = r7.intValue()
        L_0x0290:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Integer unused = r0.badgeVerticalPadding = r7
            java.lang.Integer r7 = r11.horizontalOffsetWithoutText
            if (r7 != 0) goto L_0x02a4
            int r7 = com.google.android.material.R.styleable.Badge_horizontalOffset
            int r7 = r8.getDimensionPixelOffset(r7, r4)
            goto L_0x02ac
        L_0x02a4:
            java.lang.Integer r7 = r11.horizontalOffsetWithoutText
            int r7 = r7.intValue()
        L_0x02ac:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Integer unused = r0.horizontalOffsetWithoutText = r7
            java.lang.Integer r7 = r11.verticalOffsetWithoutText
            if (r7 != 0) goto L_0x02c0
            int r7 = com.google.android.material.R.styleable.Badge_verticalOffset
            int r7 = r8.getDimensionPixelOffset(r7, r4)
            goto L_0x02c8
        L_0x02c0:
            java.lang.Integer r7 = r11.verticalOffsetWithoutText
            int r7 = r7.intValue()
        L_0x02c8:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Integer unused = r0.verticalOffsetWithoutText = r7
            java.lang.Integer r7 = r11.horizontalOffsetWithText
            if (r7 != 0) goto L_0x02e4
            int r7 = com.google.android.material.R.styleable.Badge_horizontalOffsetWithText
            java.lang.Integer r9 = r0.horizontalOffsetWithoutText
            int r9 = r9.intValue()
            int r7 = r8.getDimensionPixelOffset(r7, r9)
            goto L_0x02ec
        L_0x02e4:
            java.lang.Integer r7 = r11.horizontalOffsetWithText
            int r7 = r7.intValue()
        L_0x02ec:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Integer unused = r0.horizontalOffsetWithText = r7
            java.lang.Integer r7 = r11.verticalOffsetWithText
            if (r7 != 0) goto L_0x0308
            int r7 = com.google.android.material.R.styleable.Badge_verticalOffsetWithText
            java.lang.Integer r9 = r0.verticalOffsetWithoutText
            int r9 = r9.intValue()
            int r7 = r8.getDimensionPixelOffset(r7, r9)
            goto L_0x0310
        L_0x0308:
            java.lang.Integer r7 = r11.verticalOffsetWithText
            int r7 = r7.intValue()
        L_0x0310:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Integer unused = r0.verticalOffsetWithText = r7
            java.lang.Integer r7 = r11.largeFontVerticalOffsetAdjustment
            if (r7 != 0) goto L_0x0324
            int r7 = com.google.android.material.R.styleable.Badge_largeFontVerticalOffsetAdjustment
            int r7 = r8.getDimensionPixelOffset(r7, r4)
            goto L_0x032c
        L_0x0324:
            java.lang.Integer r7 = r11.largeFontVerticalOffsetAdjustment
            int r7 = r7.intValue()
        L_0x032c:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Integer unused = r0.largeFontVerticalOffsetAdjustment = r7
            java.lang.Integer r7 = r11.additionalHorizontalOffset
            if (r7 != 0) goto L_0x033b
            r7 = r4
            goto L_0x0343
        L_0x033b:
            java.lang.Integer r7 = r11.additionalHorizontalOffset
            int r7 = r7.intValue()
        L_0x0343:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Integer unused = r0.additionalHorizontalOffset = r7
            java.lang.Integer r7 = r11.additionalVerticalOffset
            if (r7 != 0) goto L_0x0352
            r7 = r4
            goto L_0x035a
        L_0x0352:
            java.lang.Integer r7 = r11.additionalVerticalOffset
            int r7 = r7.intValue()
        L_0x035a:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Integer unused = r0.additionalVerticalOffset = r7
            java.lang.Boolean r7 = r11.autoAdjustToWithinGrandparentBounds
            if (r7 != 0) goto L_0x036e
            int r7 = com.google.android.material.R.styleable.Badge_autoAdjustToWithinGrandparentBounds
            boolean r7 = r8.getBoolean(r7, r4)
            goto L_0x0376
        L_0x036e:
            java.lang.Boolean r7 = r11.autoAdjustToWithinGrandparentBounds
            boolean r7 = r7.booleanValue()
        L_0x0376:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            java.lang.Boolean unused = r0.autoAdjustToWithinGrandparentBounds = r7
            r8.recycle()
            java.util.Locale r7 = r11.numberLocale
            if (r7 != 0) goto L_0x039d
            int r7 = android.os.Build.VERSION.SDK_INT
            r8 = 24
            if (r7 < r8) goto L_0x0395
            java.util.Locale$Category r7 = java.util.Locale.Category.FORMAT
            java.util.Locale r7 = java.util.Locale.getDefault(r7)
            goto L_0x0399
        L_0x0395:
            java.util.Locale r7 = java.util.Locale.getDefault()
        L_0x0399:
            java.util.Locale unused = r0.numberLocale = r7
            goto L_0x03a2
        L_0x039d:
            java.util.Locale r7 = r11.numberLocale
            goto L_0x0399
        L_0x03a2:
            r6.overridingState = r11
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.badge.BadgeState.<init>(android.content.Context, int, int, int, com.google.android.material.badge.BadgeState$State):void");
    }

    private TypedArray generateTypedArray(Context context, int i2, int i3, int i4) {
        AttributeSet attributeSet;
        int i5;
        if (i2 != 0) {
            AttributeSet parseDrawableXml = DrawableUtils.parseDrawableXml(context, i2, BADGE_RESOURCE_TAG);
            i5 = parseDrawableXml.getStyleAttribute();
            attributeSet = parseDrawableXml;
        } else {
            attributeSet = null;
            i5 = 0;
        }
        return ThemeEnforcement.obtainStyledAttributes(context, attributeSet, R.styleable.Badge, i3, i5 == 0 ? i4 : i5, new int[0]);
    }

    private static int readColorFromAttributes(Context context, TypedArray typedArray, int i2) {
        return MaterialResources.getColorStateList(context, typedArray, i2).getDefaultColor();
    }

    public void clearNumber() {
        setNumber(-1);
    }

    public void clearText() {
        setText((String) null);
    }

    public int getAdditionalHorizontalOffset() {
        return this.currentState.additionalHorizontalOffset.intValue();
    }

    public int getAdditionalVerticalOffset() {
        return this.currentState.additionalVerticalOffset.intValue();
    }

    public int getAlpha() {
        return this.currentState.alpha;
    }

    public int getBackgroundColor() {
        return this.currentState.backgroundColor.intValue();
    }

    public int getBadgeGravity() {
        return this.currentState.badgeGravity.intValue();
    }

    public int getBadgeHorizontalPadding() {
        return this.currentState.badgeHorizontalPadding.intValue();
    }

    public int getBadgeShapeAppearanceOverlayResId() {
        return this.currentState.badgeShapeAppearanceOverlayResId.intValue();
    }

    public int getBadgeShapeAppearanceResId() {
        return this.currentState.badgeShapeAppearanceResId.intValue();
    }

    public int getBadgeTextColor() {
        return this.currentState.badgeTextColor.intValue();
    }

    public int getBadgeVerticalPadding() {
        return this.currentState.badgeVerticalPadding.intValue();
    }

    public int getBadgeWithTextShapeAppearanceOverlayResId() {
        return this.currentState.badgeWithTextShapeAppearanceOverlayResId.intValue();
    }

    public int getBadgeWithTextShapeAppearanceResId() {
        return this.currentState.badgeWithTextShapeAppearanceResId.intValue();
    }

    public int getContentDescriptionExceedsMaxBadgeNumberStringResource() {
        return this.currentState.contentDescriptionExceedsMaxBadgeNumberRes;
    }

    public CharSequence getContentDescriptionForText() {
        return this.currentState.contentDescriptionForText;
    }

    public CharSequence getContentDescriptionNumberless() {
        return this.currentState.contentDescriptionNumberless;
    }

    public int getContentDescriptionQuantityStrings() {
        return this.currentState.contentDescriptionQuantityStrings;
    }

    public int getHorizontalOffsetWithText() {
        return this.currentState.horizontalOffsetWithText.intValue();
    }

    public int getHorizontalOffsetWithoutText() {
        return this.currentState.horizontalOffsetWithoutText.intValue();
    }

    public int getLargeFontVerticalOffsetAdjustment() {
        return this.currentState.largeFontVerticalOffsetAdjustment.intValue();
    }

    public int getMaxCharacterCount() {
        return this.currentState.maxCharacterCount;
    }

    public int getMaxNumber() {
        return this.currentState.maxNumber;
    }

    public int getNumber() {
        return this.currentState.number;
    }

    public Locale getNumberLocale() {
        return this.currentState.numberLocale;
    }

    public State getOverridingState() {
        return this.overridingState;
    }

    public String getText() {
        return this.currentState.text;
    }

    public int getTextAppearanceResId() {
        return this.currentState.badgeTextAppearanceResId.intValue();
    }

    public int getVerticalOffsetWithText() {
        return this.currentState.verticalOffsetWithText.intValue();
    }

    public int getVerticalOffsetWithoutText() {
        return this.currentState.verticalOffsetWithoutText.intValue();
    }

    public boolean hasNumber() {
        return this.currentState.number != -1;
    }

    public boolean hasText() {
        return this.currentState.text != null;
    }

    public boolean isAutoAdjustedToGrandparentBounds() {
        return this.currentState.autoAdjustToWithinGrandparentBounds.booleanValue();
    }

    public boolean isVisible() {
        return this.currentState.isVisible.booleanValue();
    }

    public void setAdditionalHorizontalOffset(int i2) {
        Integer unused = this.overridingState.additionalHorizontalOffset = Integer.valueOf(i2);
        Integer unused2 = this.currentState.additionalHorizontalOffset = Integer.valueOf(i2);
    }

    public void setAdditionalVerticalOffset(int i2) {
        Integer unused = this.overridingState.additionalVerticalOffset = Integer.valueOf(i2);
        Integer unused2 = this.currentState.additionalVerticalOffset = Integer.valueOf(i2);
    }

    public void setAlpha(int i2) {
        int unused = this.overridingState.alpha = i2;
        int unused2 = this.currentState.alpha = i2;
    }

    public void setAutoAdjustToGrandparentBounds(boolean z2) {
        Boolean unused = this.overridingState.autoAdjustToWithinGrandparentBounds = Boolean.valueOf(z2);
        Boolean unused2 = this.currentState.autoAdjustToWithinGrandparentBounds = Boolean.valueOf(z2);
    }

    public void setBackgroundColor(int i2) {
        Integer unused = this.overridingState.backgroundColor = Integer.valueOf(i2);
        Integer unused2 = this.currentState.backgroundColor = Integer.valueOf(i2);
    }

    public void setBadgeGravity(int i2) {
        Integer unused = this.overridingState.badgeGravity = Integer.valueOf(i2);
        Integer unused2 = this.currentState.badgeGravity = Integer.valueOf(i2);
    }

    public void setBadgeHorizontalPadding(int i2) {
        Integer unused = this.overridingState.badgeHorizontalPadding = Integer.valueOf(i2);
        Integer unused2 = this.currentState.badgeHorizontalPadding = Integer.valueOf(i2);
    }

    public void setBadgeShapeAppearanceOverlayResId(int i2) {
        Integer unused = this.overridingState.badgeShapeAppearanceOverlayResId = Integer.valueOf(i2);
        Integer unused2 = this.currentState.badgeShapeAppearanceOverlayResId = Integer.valueOf(i2);
    }

    public void setBadgeShapeAppearanceResId(int i2) {
        Integer unused = this.overridingState.badgeShapeAppearanceResId = Integer.valueOf(i2);
        Integer unused2 = this.currentState.badgeShapeAppearanceResId = Integer.valueOf(i2);
    }

    public void setBadgeTextColor(int i2) {
        Integer unused = this.overridingState.badgeTextColor = Integer.valueOf(i2);
        Integer unused2 = this.currentState.badgeTextColor = Integer.valueOf(i2);
    }

    public void setBadgeVerticalPadding(int i2) {
        Integer unused = this.overridingState.badgeVerticalPadding = Integer.valueOf(i2);
        Integer unused2 = this.currentState.badgeVerticalPadding = Integer.valueOf(i2);
    }

    public void setBadgeWithTextShapeAppearanceOverlayResId(int i2) {
        Integer unused = this.overridingState.badgeWithTextShapeAppearanceOverlayResId = Integer.valueOf(i2);
        Integer unused2 = this.currentState.badgeWithTextShapeAppearanceOverlayResId = Integer.valueOf(i2);
    }

    public void setBadgeWithTextShapeAppearanceResId(int i2) {
        Integer unused = this.overridingState.badgeWithTextShapeAppearanceResId = Integer.valueOf(i2);
        Integer unused2 = this.currentState.badgeWithTextShapeAppearanceResId = Integer.valueOf(i2);
    }

    public void setContentDescriptionExceedsMaxBadgeNumberStringResource(int i2) {
        int unused = this.overridingState.contentDescriptionExceedsMaxBadgeNumberRes = i2;
        int unused2 = this.currentState.contentDescriptionExceedsMaxBadgeNumberRes = i2;
    }

    public void setContentDescriptionForText(CharSequence charSequence) {
        CharSequence unused = this.overridingState.contentDescriptionForText = charSequence;
        CharSequence unused2 = this.currentState.contentDescriptionForText = charSequence;
    }

    public void setContentDescriptionNumberless(CharSequence charSequence) {
        CharSequence unused = this.overridingState.contentDescriptionNumberless = charSequence;
        CharSequence unused2 = this.currentState.contentDescriptionNumberless = charSequence;
    }

    public void setContentDescriptionQuantityStringsResource(int i2) {
        int unused = this.overridingState.contentDescriptionQuantityStrings = i2;
        int unused2 = this.currentState.contentDescriptionQuantityStrings = i2;
    }

    public void setHorizontalOffsetWithText(int i2) {
        Integer unused = this.overridingState.horizontalOffsetWithText = Integer.valueOf(i2);
        Integer unused2 = this.currentState.horizontalOffsetWithText = Integer.valueOf(i2);
    }

    public void setHorizontalOffsetWithoutText(int i2) {
        Integer unused = this.overridingState.horizontalOffsetWithoutText = Integer.valueOf(i2);
        Integer unused2 = this.currentState.horizontalOffsetWithoutText = Integer.valueOf(i2);
    }

    public void setLargeFontVerticalOffsetAdjustment(int i2) {
        Integer unused = this.overridingState.largeFontVerticalOffsetAdjustment = Integer.valueOf(i2);
        Integer unused2 = this.currentState.largeFontVerticalOffsetAdjustment = Integer.valueOf(i2);
    }

    public void setMaxCharacterCount(int i2) {
        int unused = this.overridingState.maxCharacterCount = i2;
        int unused2 = this.currentState.maxCharacterCount = i2;
    }

    public void setMaxNumber(int i2) {
        int unused = this.overridingState.maxNumber = i2;
        int unused2 = this.currentState.maxNumber = i2;
    }

    public void setNumber(int i2) {
        int unused = this.overridingState.number = i2;
        int unused2 = this.currentState.number = i2;
    }

    public void setNumberLocale(Locale locale) {
        Locale unused = this.overridingState.numberLocale = locale;
        Locale unused2 = this.currentState.numberLocale = locale;
    }

    public void setText(String str) {
        String unused = this.overridingState.text = str;
        String unused2 = this.currentState.text = str;
    }

    public void setTextAppearanceResId(int i2) {
        Integer unused = this.overridingState.badgeTextAppearanceResId = Integer.valueOf(i2);
        Integer unused2 = this.currentState.badgeTextAppearanceResId = Integer.valueOf(i2);
    }

    public void setVerticalOffsetWithText(int i2) {
        Integer unused = this.overridingState.verticalOffsetWithText = Integer.valueOf(i2);
        Integer unused2 = this.currentState.verticalOffsetWithText = Integer.valueOf(i2);
    }

    public void setVerticalOffsetWithoutText(int i2) {
        Integer unused = this.overridingState.verticalOffsetWithoutText = Integer.valueOf(i2);
        Integer unused2 = this.currentState.verticalOffsetWithoutText = Integer.valueOf(i2);
    }

    public void setVisible(boolean z2) {
        Boolean unused = this.overridingState.isVisible = Boolean.valueOf(z2);
        Boolean unused2 = this.currentState.isVisible = Boolean.valueOf(z2);
    }
}
