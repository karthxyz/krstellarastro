package androidx.vectordrawable.graphics.drawable;

import B.b;
import a.C0073a;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f3869a = {16842755, 16843041, 16843093, 16843097, 16843551, 16843754, 16843771, 16843778, 16843779};

    /* renamed from: b  reason: collision with root package name */
    public static final int[] f3870b = {16842755, 16843189, 16843190, 16843556, 16843557, 16843558, 16843866, 16843867};

    /* renamed from: c  reason: collision with root package name */
    public static final int[] f3871c = {16842755, 16843780, 16843781, 16843782, 16843783, 16843784, 16843785, 16843786, 16843787, 16843788, 16843789, 16843979, 16843980, 16844062};

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f3872d = {16842755, 16843781, 16844062};

    /* renamed from: e  reason: collision with root package name */
    public static final int[] f3873e = {16843161};

    /* renamed from: f  reason: collision with root package name */
    public static final int[] f3874f = {16842755, 16843213};
    public static final int[] g = {16843073, 16843160, 16843198, 16843199, 16843200, 16843486, 16843487, 16843488};

    /* renamed from: h  reason: collision with root package name */
    public static final int[] f3875h = {16843490};

    /* renamed from: i  reason: collision with root package name */
    public static final int[] f3876i = {16843486, 16843487, 16843488, 16843489};

    /* renamed from: j  reason: collision with root package name */
    public static final int[] f3877j = {16842788, 16843073, 16843488, 16843992};

    /* renamed from: k  reason: collision with root package name */
    public static final int[] f3878k = {16843489, 16843781, 16843892, 16843893};

    public static Animator a(Context context, Resources resources, Resources.Theme theme, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, AnimatorSet animatorSet, int i2) {
        PropertyValuesHolder[] propertyValuesHolderArr;
        AttributeSet attributeSet2;
        String str;
        int i3;
        int i4;
        int i5;
        int i6;
        PropertyValuesHolder propertyValuesHolder;
        int size;
        int i7;
        String str2;
        int i8;
        Keyframe keyframe;
        Resources resources2 = resources;
        Resources.Theme theme2 = theme;
        XmlResourceParser xmlResourceParser2 = xmlResourceParser;
        AnimatorSet animatorSet2 = animatorSet;
        int depth = xmlResourceParser.getDepth();
        ValueAnimator valueAnimator = null;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlResourceParser.next();
            int i9 = 0;
            int i10 = 3;
            if (next == 3 && xmlResourceParser.getDepth() <= depth) {
                break;
            }
            int i11 = 1;
            if (next == 1) {
                break;
            }
            int i12 = 2;
            if (next == 2) {
                String name = xmlResourceParser.getName();
                if (name.equals("objectAnimator")) {
                    ObjectAnimator objectAnimator = new ObjectAnimator();
                    d(context, resources, theme, attributeSet, objectAnimator, xmlResourceParser);
                    valueAnimator = objectAnimator;
                } else if (name.equals("animator")) {
                    valueAnimator = d(context, resources, theme, attributeSet, (ObjectAnimator) null, xmlResourceParser);
                } else if (name.equals("set")) {
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    TypedArray f2 = b.f(resources2, theme2, attributeSet, f3875h);
                    a(context, resources, theme, xmlResourceParser, attributeSet, animatorSet3, !b.c(xmlResourceParser2, "ordering") ? 0 : f2.getInt(0, 0));
                    f2.recycle();
                    valueAnimator = animatorSet3;
                } else {
                    String str3 = "propertyValuesHolder";
                    if (name.equals(str3)) {
                        AttributeSet asAttributeSet = Xml.asAttributeSet(xmlResourceParser);
                        ArrayList arrayList2 = null;
                        while (true) {
                            int eventType = xmlResourceParser.getEventType();
                            if (eventType == i10 || eventType == i11) {
                                int i13 = i11;
                                int i14 = i9;
                            } else if (eventType != i12) {
                                xmlResourceParser.next();
                            } else {
                                if (xmlResourceParser.getName().equals(str3)) {
                                    TypedArray f3 = b.f(resources2, theme2, asAttributeSet, f3876i);
                                    String b3 = b.b(f3, xmlResourceParser2, "propertyName", i10);
                                    int i15 = !b.c(xmlResourceParser2, "valueType") ? 4 : f3.getInt(i12, 4);
                                    int i16 = i15;
                                    ArrayList arrayList3 = null;
                                    while (true) {
                                        int next2 = xmlResourceParser.next();
                                        attributeSet2 = asAttributeSet;
                                        if (next2 == i10 || next2 == 1) {
                                            int i17 = i16;
                                            str = str3;
                                            Context context2 = context;
                                        } else {
                                            if (xmlResourceParser.getName().equals("keyframe")) {
                                                int[] iArr = f3877j;
                                                i8 = i16;
                                                str2 = str3;
                                                if (i8 == 4) {
                                                    TypedArray f4 = b.f(resources2, theme2, Xml.asAttributeSet(xmlResourceParser), iArr);
                                                    TypedValue peekValue = !b.c(xmlResourceParser2, "value") ? null : f4.peekValue(0);
                                                    int i18 = (peekValue == null || !c(peekValue.type)) ? 0 : 3;
                                                    f4.recycle();
                                                    i8 = i18;
                                                }
                                                TypedArray f5 = b.f(resources2, theme2, Xml.asAttributeSet(xmlResourceParser), iArr);
                                                float f6 = -1.0f;
                                                if (b.c(xmlResourceParser2, "fraction")) {
                                                    f6 = f5.getFloat(3, -1.0f);
                                                }
                                                TypedValue peekValue2 = !b.c(xmlResourceParser2, "value") ? null : f5.peekValue(0);
                                                boolean z2 = peekValue2 != null;
                                                int i19 = i8 == 4 ? (!z2 || !c(peekValue2.type)) ? 0 : 3 : i8;
                                                if (!z2) {
                                                    keyframe = i19 == 0 ? Keyframe.ofFloat(f6) : Keyframe.ofInt(f6);
                                                } else if (i19 == 0) {
                                                    keyframe = Keyframe.ofFloat(f6, !b.c(xmlResourceParser2, "value") ? 0.0f : f5.getFloat(0, 0.0f));
                                                } else if (i19 == 1 || i19 == 3) {
                                                    keyframe = Keyframe.ofInt(f6, !b.c(xmlResourceParser2, "value") ? 0 : f5.getInt(0, 0));
                                                } else {
                                                    keyframe = null;
                                                }
                                                int resourceId = !b.c(xmlResourceParser2, "interpolator") ? 0 : f5.getResourceId(1, 0);
                                                Context context3 = context;
                                                if (resourceId > 0) {
                                                    keyframe.setInterpolator(e(context3, resourceId));
                                                }
                                                f5.recycle();
                                                if (keyframe != null) {
                                                    if (arrayList3 == null) {
                                                        arrayList3 = new ArrayList();
                                                    }
                                                    arrayList3.add(keyframe);
                                                }
                                                xmlResourceParser.next();
                                            } else {
                                                i8 = i16;
                                                str2 = str3;
                                                Context context4 = context;
                                            }
                                            resources2 = resources;
                                            theme2 = theme;
                                            str3 = str2;
                                            asAttributeSet = attributeSet2;
                                            i16 = i8;
                                            i10 = 3;
                                        }
                                    }
                                    int i172 = i16;
                                    str = str3;
                                    Context context22 = context;
                                    if (arrayList3 == null || (size = arrayList3.size()) <= 0) {
                                        i5 = 3;
                                        i3 = 2;
                                        propertyValuesHolder = null;
                                    } else {
                                        Keyframe keyframe2 = (Keyframe) arrayList3.get(0);
                                        Keyframe keyframe3 = (Keyframe) arrayList3.get(size - 1);
                                        float fraction = keyframe3.getFraction();
                                        if (fraction < 1.0f) {
                                            if (fraction < 0.0f) {
                                                keyframe3.setFraction(1.0f);
                                            } else {
                                                arrayList3.add(arrayList3.size(), keyframe3.getType() == Float.TYPE ? Keyframe.ofFloat(1.0f) : keyframe3.getType() == Integer.TYPE ? Keyframe.ofInt(1.0f) : Keyframe.ofObject(1.0f));
                                                size++;
                                            }
                                        }
                                        float fraction2 = keyframe2.getFraction();
                                        if (fraction2 != 0.0f) {
                                            if (fraction2 < 0.0f) {
                                                keyframe2.setFraction(0.0f);
                                            } else {
                                                arrayList3.add(0, keyframe2.getType() == Float.TYPE ? Keyframe.ofFloat(0.0f) : keyframe2.getType() == Integer.TYPE ? Keyframe.ofInt(0.0f) : Keyframe.ofObject(0.0f));
                                                size++;
                                            }
                                        }
                                        Keyframe[] keyframeArr = new Keyframe[size];
                                        arrayList3.toArray(keyframeArr);
                                        int i20 = 0;
                                        while (i20 < size) {
                                            Keyframe keyframe4 = keyframeArr[i20];
                                            if (keyframe4.getFraction() < 0.0f) {
                                                if (i20 == 0) {
                                                    keyframe4.setFraction(0.0f);
                                                } else {
                                                    int i21 = size - 1;
                                                    if (i20 == i21) {
                                                        keyframe4.setFraction(1.0f);
                                                        i7 = size;
                                                    } else {
                                                        int i22 = i20 + 1;
                                                        int i23 = i20;
                                                        while (true) {
                                                            if (i22 >= i21) {
                                                                break;
                                                            } else if (keyframeArr[i22].getFraction() >= 0.0f) {
                                                                break;
                                                            } else {
                                                                i23 = i22;
                                                                i22++;
                                                            }
                                                        }
                                                        float fraction3 = (keyframeArr[i23 + 1].getFraction() - keyframeArr[i20 - 1].getFraction()) / ((float) ((i23 - i20) + 2));
                                                        int i24 = i20;
                                                        while (i24 <= i23) {
                                                            keyframeArr[i24].setFraction(keyframeArr[i24 - 1].getFraction() + fraction3);
                                                            i24++;
                                                            size = size;
                                                        }
                                                        i7 = size;
                                                    }
                                                    i20++;
                                                    size = i7;
                                                }
                                            }
                                            i7 = size;
                                            i20++;
                                            size = i7;
                                        }
                                        i3 = 2;
                                        propertyValuesHolder = PropertyValuesHolder.ofKeyframe(b3, keyframeArr);
                                        i5 = 3;
                                        if (i172 == 3) {
                                            propertyValuesHolder.setEvaluator(j.f3893a);
                                        }
                                    }
                                    i6 = 0;
                                    i4 = 1;
                                    if (propertyValuesHolder == null) {
                                        propertyValuesHolder = b(f3, i15, 0, 1, b3);
                                    }
                                    if (propertyValuesHolder != null) {
                                        if (arrayList2 == null) {
                                            arrayList2 = new ArrayList();
                                        }
                                        arrayList2.add(propertyValuesHolder);
                                    }
                                    f3.recycle();
                                } else {
                                    attributeSet2 = asAttributeSet;
                                    i3 = i12;
                                    str = str3;
                                    i4 = i11;
                                    i5 = i10;
                                    i6 = i9;
                                }
                                xmlResourceParser.next();
                                resources2 = resources;
                                theme2 = theme;
                                xmlResourceParser2 = xmlResourceParser;
                                i9 = i6;
                                i10 = i5;
                                i11 = i4;
                                i12 = i3;
                                str3 = str;
                                asAttributeSet = attributeSet2;
                            }
                        }
                        int i132 = i11;
                        int i142 = i9;
                        if (arrayList2 != null) {
                            int size2 = arrayList2.size();
                            propertyValuesHolderArr = new PropertyValuesHolder[size2];
                            for (int i25 = i142; i25 < size2; i25++) {
                                propertyValuesHolderArr[i25] = (PropertyValuesHolder) arrayList2.get(i25);
                            }
                        } else {
                            propertyValuesHolderArr = null;
                        }
                        if (propertyValuesHolderArr != null && (valueAnimator instanceof ValueAnimator)) {
                            valueAnimator.setValues(propertyValuesHolderArr);
                        }
                        i9 = i132;
                    } else {
                        throw new RuntimeException("Unknown animator name: " + xmlResourceParser.getName());
                    }
                }
                if (animatorSet2 != null && i9 == 0) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(valueAnimator);
                }
                resources2 = resources;
                theme2 = theme;
                xmlResourceParser2 = xmlResourceParser;
            }
        }
        if (!(animatorSet2 == null || arrayList == null)) {
            Animator[] animatorArr = new Animator[arrayList.size()];
            Iterator it = arrayList.iterator();
            int i26 = 0;
            while (it.hasNext()) {
                animatorArr[i26] = (Animator) it.next();
                i26++;
            }
            if (i2 == 0) {
                animatorSet2.playTogether(animatorArr);
            } else {
                animatorSet2.playSequentially(animatorArr);
            }
        }
        return valueAnimator;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v27, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v31, resolved type: java.lang.Object[]} */
    /* JADX WARNING: type inference failed for: r11v26, types: [android.animation.TypeEvaluator, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v2, types: [android.animation.TypeEvaluator, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.animation.PropertyValuesHolder b(android.content.res.TypedArray r11, int r12, int r13, int r14, java.lang.String r15) {
        /*
            r0 = 2
            android.util.TypedValue r1 = r11.peekValue(r13)
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x000b
            r4 = r2
            goto L_0x000c
        L_0x000b:
            r4 = r3
        L_0x000c:
            if (r4 == 0) goto L_0x0011
            int r1 = r1.type
            goto L_0x0012
        L_0x0011:
            r1 = r3
        L_0x0012:
            android.util.TypedValue r5 = r11.peekValue(r14)
            if (r5 == 0) goto L_0x001a
            r6 = r2
            goto L_0x001b
        L_0x001a:
            r6 = r3
        L_0x001b:
            if (r6 == 0) goto L_0x0020
            int r5 = r5.type
            goto L_0x0021
        L_0x0020:
            r5 = r3
        L_0x0021:
            r7 = 4
            r8 = 3
            if (r12 != r7) goto L_0x0038
            if (r4 == 0) goto L_0x002d
            boolean r12 = c(r1)
            if (r12 != 0) goto L_0x0035
        L_0x002d:
            if (r6 == 0) goto L_0x0037
            boolean r12 = c(r5)
            if (r12 == 0) goto L_0x0037
        L_0x0035:
            r12 = r8
            goto L_0x0038
        L_0x0037:
            r12 = r3
        L_0x0038:
            if (r12 != 0) goto L_0x003c
            r7 = r2
            goto L_0x003d
        L_0x003c:
            r7 = r3
        L_0x003d:
            r9 = 0
            if (r12 != r0) goto L_0x00a6
            java.lang.String r12 = r11.getString(r13)
            java.lang.String r11 = r11.getString(r14)
            C.i[] r13 = a.C0073a.j(r12)
            C.i[] r14 = a.C0073a.j(r11)
            if (r13 != 0) goto L_0x0054
            if (r14 == 0) goto L_0x0160
        L_0x0054:
            if (r13 == 0) goto L_0x0095
            androidx.vectordrawable.graphics.drawable.i r1 = new androidx.vectordrawable.graphics.drawable.i
            r1.<init>()
            if (r14 == 0) goto L_0x008c
            boolean r4 = a.C0073a.d(r13, r14)
            if (r4 == 0) goto L_0x0070
            java.lang.Object[] r11 = new java.lang.Object[r0]
            r11[r3] = r13
            r11[r2] = r14
            android.animation.PropertyValuesHolder r11 = android.animation.PropertyValuesHolder.ofObject(r15, r1, r11)
        L_0x006d:
            r9 = r11
            goto L_0x0160
        L_0x0070:
            android.view.InflateException r13 = new android.view.InflateException
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r15 = " Can't morph from "
            r14.<init>(r15)
            r14.append(r12)
            java.lang.String r12 = " to "
            r14.append(r12)
            r14.append(r11)
            java.lang.String r11 = r14.toString()
            r13.<init>(r11)
            throw r13
        L_0x008c:
            java.lang.Object[] r11 = new java.lang.Object[r2]
            r11[r3] = r13
            android.animation.PropertyValuesHolder r11 = android.animation.PropertyValuesHolder.ofObject(r15, r1, r11)
            goto L_0x006d
        L_0x0095:
            if (r14 == 0) goto L_0x0160
            androidx.vectordrawable.graphics.drawable.i r11 = new androidx.vectordrawable.graphics.drawable.i
            r11.<init>()
            java.lang.Object[] r12 = new java.lang.Object[r2]
            r12[r3] = r14
            android.animation.PropertyValuesHolder r9 = android.animation.PropertyValuesHolder.ofObject(r15, r11, r12)
            goto L_0x0160
        L_0x00a6:
            if (r12 != r8) goto L_0x00ab
            androidx.vectordrawable.graphics.drawable.j r12 = androidx.vectordrawable.graphics.drawable.j.f3893a
            goto L_0x00ac
        L_0x00ab:
            r12 = r9
        L_0x00ac:
            r8 = 5
            r10 = 0
            if (r7 == 0) goto L_0x00f4
            if (r4 == 0) goto L_0x00e0
            if (r1 != r8) goto L_0x00b9
            float r13 = r11.getDimension(r13, r10)
            goto L_0x00bd
        L_0x00b9:
            float r13 = r11.getFloat(r13, r10)
        L_0x00bd:
            if (r6 == 0) goto L_0x00d7
            if (r5 != r8) goto L_0x00c6
            float r11 = r11.getDimension(r14, r10)
            goto L_0x00ca
        L_0x00c6:
            float r11 = r11.getFloat(r14, r10)
        L_0x00ca:
            float[] r14 = new float[r0]
            r14[r3] = r13
            r14[r2] = r11
            android.animation.PropertyValuesHolder r11 = android.animation.PropertyValuesHolder.ofFloat(r15, r14)
        L_0x00d4:
            r9 = r11
            goto L_0x0159
        L_0x00d7:
            float[] r11 = new float[r2]
            r11[r3] = r13
            android.animation.PropertyValuesHolder r11 = android.animation.PropertyValuesHolder.ofFloat(r15, r11)
            goto L_0x00d4
        L_0x00e0:
            if (r5 != r8) goto L_0x00e7
            float r11 = r11.getDimension(r14, r10)
            goto L_0x00eb
        L_0x00e7:
            float r11 = r11.getFloat(r14, r10)
        L_0x00eb:
            float[] r13 = new float[r2]
            r13[r3] = r11
            android.animation.PropertyValuesHolder r11 = android.animation.PropertyValuesHolder.ofFloat(r15, r13)
            goto L_0x00d4
        L_0x00f4:
            if (r4 == 0) goto L_0x0138
            if (r1 != r8) goto L_0x00fe
            float r13 = r11.getDimension(r13, r10)
            int r13 = (int) r13
            goto L_0x010d
        L_0x00fe:
            boolean r0 = c(r1)
            if (r0 == 0) goto L_0x0109
            int r13 = r11.getColor(r13, r3)
            goto L_0x010d
        L_0x0109:
            int r13 = r11.getInt(r13, r3)
        L_0x010d:
            if (r6 == 0) goto L_0x012f
            if (r5 != r8) goto L_0x0117
            float r11 = r11.getDimension(r14, r10)
            int r11 = (int) r11
            goto L_0x0126
        L_0x0117:
            boolean r0 = c(r5)
            if (r0 == 0) goto L_0x0122
            int r11 = r11.getColor(r14, r3)
            goto L_0x0126
        L_0x0122:
            int r11 = r11.getInt(r14, r3)
        L_0x0126:
            int[] r11 = new int[]{r13, r11}
            android.animation.PropertyValuesHolder r9 = android.animation.PropertyValuesHolder.ofInt(r15, r11)
            goto L_0x0159
        L_0x012f:
            int[] r11 = new int[]{r13}
            android.animation.PropertyValuesHolder r9 = android.animation.PropertyValuesHolder.ofInt(r15, r11)
            goto L_0x0159
        L_0x0138:
            if (r6 == 0) goto L_0x0159
            if (r5 != r8) goto L_0x0142
            float r11 = r11.getDimension(r14, r10)
            int r11 = (int) r11
            goto L_0x0151
        L_0x0142:
            boolean r13 = c(r5)
            if (r13 == 0) goto L_0x014d
            int r11 = r11.getColor(r14, r3)
            goto L_0x0151
        L_0x014d:
            int r11 = r11.getInt(r14, r3)
        L_0x0151:
            int[] r11 = new int[]{r11}
            android.animation.PropertyValuesHolder r9 = android.animation.PropertyValuesHolder.ofInt(r15, r11)
        L_0x0159:
            if (r9 == 0) goto L_0x0160
            if (r12 == 0) goto L_0x0160
            r9.setEvaluator(r12)
        L_0x0160:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.vectordrawable.graphics.drawable.a.b(android.content.res.TypedArray, int, int, int, java.lang.String):android.animation.PropertyValuesHolder");
    }

    public static boolean c(int i2) {
        if (i2 < 28 || i2 > 31) {
            return false;
        }
        return true;
    }

    public static ValueAnimator d(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ObjectAnimator objectAnimator, XmlResourceParser xmlResourceParser) {
        ValueAnimator valueAnimator;
        int i2;
        int i3;
        int i4;
        int i5;
        ValueAnimator valueAnimator2;
        TypedArray typedArray;
        TypedArray typedArray2;
        ValueAnimator valueAnimator3;
        PropertyValuesHolder propertyValuesHolder;
        PropertyValuesHolder propertyValuesHolder2;
        boolean z2;
        int i6;
        boolean z3;
        int i7;
        Resources resources2 = resources;
        Resources.Theme theme2 = theme;
        AttributeSet attributeSet2 = attributeSet;
        XmlResourceParser xmlResourceParser2 = xmlResourceParser;
        int i8 = 0;
        TypedArray f2 = b.f(resources2, theme2, attributeSet2, g);
        TypedArray f3 = b.f(resources2, theme2, attributeSet2, f3878k);
        if (objectAnimator == null) {
            valueAnimator = new ValueAnimator();
        } else {
            valueAnimator = objectAnimator;
        }
        int i9 = 300;
        if (b.c(xmlResourceParser2, "duration")) {
            i9 = f2.getInt(1, 300);
        }
        long j2 = (long) i9;
        if (!b.c(xmlResourceParser2, "startOffset")) {
            i2 = 0;
        } else {
            i2 = f2.getInt(2, 0);
        }
        long j3 = (long) i2;
        if (!b.c(xmlResourceParser2, "valueType")) {
            i3 = 4;
        } else {
            i3 = f2.getInt(7, 4);
        }
        if (b.c(xmlResourceParser2, "valueFrom") && b.c(xmlResourceParser2, "valueTo")) {
            if (i3 == 4) {
                TypedValue peekValue = f2.peekValue(5);
                if (peekValue != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    i6 = peekValue.type;
                } else {
                    i6 = 0;
                }
                TypedValue peekValue2 = f2.peekValue(6);
                if (peekValue2 != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    i7 = peekValue2.type;
                } else {
                    i7 = 0;
                }
                if ((!z2 || !c(i6)) && (!z3 || !c(i7))) {
                    i3 = 0;
                } else {
                    i3 = 3;
                }
            }
            PropertyValuesHolder b3 = b(f2, i3, 5, 6, "");
            if (b3 != null) {
                valueAnimator.setValues(new PropertyValuesHolder[]{b3});
            }
        }
        valueAnimator.setDuration(j2);
        valueAnimator.setStartDelay(j3);
        if (!b.c(xmlResourceParser2, "repeatCount")) {
            i4 = 0;
        } else {
            i4 = f2.getInt(3, 0);
        }
        valueAnimator.setRepeatCount(i4);
        if (!b.c(xmlResourceParser2, "repeatMode")) {
            i5 = 1;
        } else {
            i5 = f2.getInt(4, 1);
        }
        valueAnimator.setRepeatMode(i5);
        if (f3 != null) {
            ObjectAnimator objectAnimator2 = (ObjectAnimator) valueAnimator;
            String b4 = b.b(f3, xmlResourceParser2, "pathData", 1);
            if (b4 != null) {
                String b5 = b.b(f3, xmlResourceParser2, "propertyXName", 2);
                String b6 = b.b(f3, xmlResourceParser2, "propertyYName", 3);
                if (b5 == null && b6 == null) {
                    throw new InflateException(f3.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
                }
                Path k2 = C0073a.k(b4);
                PathMeasure pathMeasure = new PathMeasure(k2, false);
                ArrayList arrayList = new ArrayList();
                arrayList.add(Float.valueOf(0.0f));
                float f4 = 0.0f;
                while (true) {
                    f4 += pathMeasure.getLength();
                    arrayList.add(Float.valueOf(f4));
                    if (!pathMeasure.nextContour()) {
                        break;
                    }
                    valueAnimator = valueAnimator;
                }
                PathMeasure pathMeasure2 = new PathMeasure(k2, false);
                int min = Math.min(100, ((int) (f4 / 0.5f)) + 1);
                float[] fArr = new float[min];
                float[] fArr2 = new float[min];
                float[] fArr3 = new float[2];
                float f5 = f4 / ((float) (min - 1));
                valueAnimator2 = valueAnimator;
                typedArray = f2;
                int i10 = 0;
                int i11 = 0;
                float f6 = 0.0f;
                while (true) {
                    propertyValuesHolder = null;
                    if (i11 >= min) {
                        break;
                    }
                    int i12 = min;
                    pathMeasure2.getPosTan(f6 - ((Float) arrayList.get(i10)).floatValue(), fArr3, (float[]) null);
                    fArr[i11] = fArr3[0];
                    fArr2[i11] = fArr3[1];
                    f6 += f5;
                    int i13 = i10 + 1;
                    if (i13 < arrayList.size() && f6 > ((Float) arrayList.get(i13)).floatValue()) {
                        pathMeasure2.nextContour();
                        i10 = i13;
                    }
                    i11++;
                    min = i12;
                }
                if (b5 != null) {
                    propertyValuesHolder2 = PropertyValuesHolder.ofFloat(b5, fArr);
                } else {
                    propertyValuesHolder2 = null;
                }
                if (b6 != null) {
                    propertyValuesHolder = PropertyValuesHolder.ofFloat(b6, fArr2);
                }
                if (propertyValuesHolder2 == null) {
                    i8 = 0;
                    objectAnimator2.setValues(new PropertyValuesHolder[]{propertyValuesHolder});
                } else {
                    i8 = 0;
                    if (propertyValuesHolder == null) {
                        objectAnimator2.setValues(new PropertyValuesHolder[]{propertyValuesHolder2});
                    } else {
                        objectAnimator2.setValues(new PropertyValuesHolder[]{propertyValuesHolder2, propertyValuesHolder});
                    }
                }
            } else {
                valueAnimator2 = valueAnimator;
                typedArray = f2;
                objectAnimator2.setPropertyName(b.b(f3, xmlResourceParser2, "propertyName", 0));
            }
        } else {
            valueAnimator2 = valueAnimator;
            typedArray = f2;
        }
        if (!b.c(xmlResourceParser2, "interpolator")) {
            typedArray2 = typedArray;
        } else {
            typedArray2 = typedArray;
            i8 = typedArray2.getResourceId(i8, i8);
        }
        if (i8 > 0) {
            valueAnimator3 = valueAnimator2;
            valueAnimator3.setInterpolator(e(context, i8));
        } else {
            valueAnimator3 = valueAnimator2;
        }
        typedArray2.recycle();
        if (f3 != null) {
            f3.recycle();
        }
        return valueAnimator3;
    }

    public static Interpolator e(Context context, int i2) {
        Interpolator loadInterpolator = AnimationUtils.loadInterpolator(context, i2);
        if (loadInterpolator != null) {
            return loadInterpolator;
        }
        throw new NullPointerException("Failed to parse interpolator, no start tag found");
    }
}
