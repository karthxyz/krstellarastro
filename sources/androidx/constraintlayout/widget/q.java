package androidx.constraintlayout.widget;

import A.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;

public final class q {

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f2797d = {0, 4, 8};

    /* renamed from: e  reason: collision with root package name */
    public static final SparseIntArray f2798e;

    /* renamed from: f  reason: collision with root package name */
    public static final SparseIntArray f2799f;

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f2800a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final boolean f2801b = true;

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f2802c = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f2798e = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f2799f = sparseIntArray2;
        sparseIntArray.append(82, 25);
        sparseIntArray.append(83, 26);
        sparseIntArray.append(85, 29);
        sparseIntArray.append(86, 30);
        sparseIntArray.append(92, 36);
        sparseIntArray.append(91, 35);
        sparseIntArray.append(63, 4);
        sparseIntArray.append(62, 3);
        sparseIntArray.append(58, 1);
        sparseIntArray.append(60, 91);
        sparseIntArray.append(59, 92);
        sparseIntArray.append(101, 6);
        sparseIntArray.append(102, 7);
        sparseIntArray.append(70, 17);
        sparseIntArray.append(71, 18);
        sparseIntArray.append(72, 19);
        sparseIntArray.append(54, 99);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(87, 32);
        sparseIntArray.append(88, 33);
        sparseIntArray.append(69, 10);
        sparseIntArray.append(68, 9);
        sparseIntArray.append(106, 13);
        sparseIntArray.append(109, 16);
        sparseIntArray.append(107, 14);
        sparseIntArray.append(104, 11);
        sparseIntArray.append(108, 15);
        sparseIntArray.append(105, 12);
        sparseIntArray.append(95, 40);
        sparseIntArray.append(80, 39);
        sparseIntArray.append(79, 41);
        sparseIntArray.append(94, 42);
        sparseIntArray.append(78, 20);
        sparseIntArray.append(93, 37);
        sparseIntArray.append(67, 5);
        sparseIntArray.append(81, 87);
        sparseIntArray.append(90, 87);
        sparseIntArray.append(84, 87);
        sparseIntArray.append(61, 87);
        sparseIntArray.append(57, 87);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(96, 95);
        sparseIntArray.append(73, 96);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(97, 54);
        sparseIntArray.append(74, 55);
        sparseIntArray.append(98, 56);
        sparseIntArray.append(75, 57);
        sparseIntArray.append(99, 58);
        sparseIntArray.append(76, 59);
        sparseIntArray.append(64, 61);
        sparseIntArray.append(66, 62);
        sparseIntArray.append(65, 63);
        sparseIntArray.append(28, 64);
        sparseIntArray.append(121, 65);
        sparseIntArray.append(35, 66);
        sparseIntArray.append(122, 67);
        sparseIntArray.append(113, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(112, 68);
        sparseIntArray.append(100, 69);
        sparseIntArray.append(77, 70);
        sparseIntArray.append(111, 97);
        sparseIntArray.append(32, 71);
        sparseIntArray.append(30, 72);
        sparseIntArray.append(31, 73);
        sparseIntArray.append(33, 74);
        sparseIntArray.append(29, 75);
        sparseIntArray.append(114, 76);
        sparseIntArray.append(89, 77);
        sparseIntArray.append(123, 78);
        sparseIntArray.append(56, 80);
        sparseIntArray.append(55, 81);
        sparseIntArray.append(116, 82);
        sparseIntArray.append(120, 83);
        sparseIntArray.append(119, 84);
        sparseIntArray.append(118, 85);
        sparseIntArray.append(117, 86);
        sparseIntArray2.append(85, 6);
        sparseIntArray2.append(85, 7);
        sparseIntArray2.append(0, 27);
        sparseIntArray2.append(89, 13);
        sparseIntArray2.append(92, 16);
        sparseIntArray2.append(90, 14);
        sparseIntArray2.append(87, 11);
        sparseIntArray2.append(91, 15);
        sparseIntArray2.append(88, 12);
        sparseIntArray2.append(78, 40);
        sparseIntArray2.append(71, 39);
        sparseIntArray2.append(70, 41);
        sparseIntArray2.append(77, 42);
        sparseIntArray2.append(69, 20);
        sparseIntArray2.append(76, 37);
        sparseIntArray2.append(60, 5);
        sparseIntArray2.append(72, 87);
        sparseIntArray2.append(75, 87);
        sparseIntArray2.append(73, 87);
        sparseIntArray2.append(57, 87);
        sparseIntArray2.append(56, 87);
        sparseIntArray2.append(5, 24);
        sparseIntArray2.append(7, 28);
        sparseIntArray2.append(23, 31);
        sparseIntArray2.append(24, 8);
        sparseIntArray2.append(6, 34);
        sparseIntArray2.append(8, 2);
        sparseIntArray2.append(3, 23);
        sparseIntArray2.append(4, 21);
        sparseIntArray2.append(79, 95);
        sparseIntArray2.append(64, 96);
        sparseIntArray2.append(2, 22);
        sparseIntArray2.append(13, 43);
        sparseIntArray2.append(26, 44);
        sparseIntArray2.append(21, 45);
        sparseIntArray2.append(22, 46);
        sparseIntArray2.append(20, 60);
        sparseIntArray2.append(18, 47);
        sparseIntArray2.append(19, 48);
        sparseIntArray2.append(14, 49);
        sparseIntArray2.append(15, 50);
        sparseIntArray2.append(16, 51);
        sparseIntArray2.append(17, 52);
        sparseIntArray2.append(25, 53);
        sparseIntArray2.append(80, 54);
        sparseIntArray2.append(65, 55);
        sparseIntArray2.append(81, 56);
        sparseIntArray2.append(66, 57);
        sparseIntArray2.append(82, 58);
        sparseIntArray2.append(67, 59);
        sparseIntArray2.append(59, 62);
        sparseIntArray2.append(58, 63);
        sparseIntArray2.append(28, 64);
        sparseIntArray2.append(105, 65);
        sparseIntArray2.append(34, 66);
        sparseIntArray2.append(106, 67);
        sparseIntArray2.append(96, 79);
        sparseIntArray2.append(1, 38);
        sparseIntArray2.append(97, 98);
        sparseIntArray2.append(95, 68);
        sparseIntArray2.append(83, 69);
        sparseIntArray2.append(68, 70);
        sparseIntArray2.append(32, 71);
        sparseIntArray2.append(30, 72);
        sparseIntArray2.append(31, 73);
        sparseIntArray2.append(33, 74);
        sparseIntArray2.append(29, 75);
        sparseIntArray2.append(98, 76);
        sparseIntArray2.append(74, 77);
        sparseIntArray2.append(107, 78);
        sparseIntArray2.append(55, 80);
        sparseIntArray2.append(54, 81);
        sparseIntArray2.append(100, 82);
        sparseIntArray2.append(104, 83);
        sparseIntArray2.append(103, 84);
        sparseIntArray2.append(102, 85);
        sparseIntArray2.append(101, 86);
        sparseIntArray2.append(94, 97);
    }

    public static int[] c(a aVar, String str) {
        int i2;
        Object designInformation;
        String[] split = str.split(",");
        Context context = aVar.getContext();
        int[] iArr = new int[split.length];
        int i3 = 0;
        int i4 = 0;
        while (i3 < split.length) {
            String trim = split[i3].trim();
            try {
                i2 = t.class.getField(trim).getInt((Object) null);
            } catch (Exception unused) {
                i2 = 0;
            }
            if (i2 == 0) {
                i2 = context.getResources().getIdentifier(trim, "id", context.getPackageName());
            }
            if (i2 == 0 && aVar.isInEditMode() && (aVar.getParent() instanceof ConstraintLayout) && (designInformation = ((ConstraintLayout) aVar.getParent()).getDesignInformation(0, trim)) != null && (designInformation instanceof Integer)) {
                i2 = ((Integer) designInformation).intValue();
            }
            iArr[i4] = i2;
            i3++;
            i4++;
        }
        if (i4 != split.length) {
            return Arrays.copyOf(iArr, i4);
        }
        return iArr;
    }

    /* JADX WARNING: type inference failed for: r3v121, types: [java.lang.Object, androidx.constraintlayout.widget.k] */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x04cc, code lost:
        r10 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x04dc, code lost:
        r5 = r5 + r10;
        r10 = r19;
        r15 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0095, code lost:
        r10.append(java.lang.Integer.toHexString(r12));
        r10.append("   ");
        r10.append(r4.get(r12));
        android.util.Log.w(r0, r10.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x0537, code lost:
        android.util.Log.w(r0, r3);
        r15 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x053a, code lost:
        r10 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x053d, code lost:
        r18 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x053f, code lost:
        r0 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x00ad, code lost:
        r10 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x00bb, code lost:
        r3.d(r12, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:170:0x06cc, code lost:
        r18 = r0;
        r15 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:171:0x06ce, code lost:
        r0 = 1;
        r15 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:245:0x0c03, code lost:
        r12 = r12 + r0;
        r3 = r24;
        r20 = r15;
        r21 = r10;
        r10 = r0;
        r0 = r18;
        r18 = r21;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0177, code lost:
        r3.a(r12, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x01d3, code lost:
        r3.c(r10, r2.getString(r12));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0222, code lost:
        r3.a(r15, r2.getFloat(r12, r10));
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static androidx.constraintlayout.widget.l d(android.content.Context r22, android.util.AttributeSet r23, boolean r24) {
        /*
            androidx.constraintlayout.widget.l r1 = new androidx.constraintlayout.widget.l
            r1.<init>()
            if (r24 == 0) goto L_0x000e
            int[] r2 = androidx.constraintlayout.widget.u.f2806c
        L_0x0009:
            r3 = r22
            r4 = r23
            goto L_0x0011
        L_0x000e:
            int[] r2 = androidx.constraintlayout.widget.u.f2804a
            goto L_0x0009
        L_0x0011:
            android.content.res.TypedArray r2 = r3.obtainStyledAttributes(r4, r2)
            int[] r3 = f2797d
            android.util.SparseIntArray r4 = f2798e
            java.lang.String[] r5 = t.C0395a.f5420a
            androidx.constraintlayout.widget.o r6 = r1.f2703b
            androidx.constraintlayout.widget.p r7 = r1.f2706e
            androidx.constraintlayout.widget.n r8 = r1.f2704c
            androidx.constraintlayout.widget.m r9 = r1.f2705d
            java.lang.String r12 = "CURRENTLY UNSUPPORTED"
            java.lang.String r13 = "/"
            java.lang.String r14 = "unused attribute 0x"
            java.lang.String r15 = "Unknown attribute 0x"
            java.lang.String r11 = "   "
            java.lang.String r0 = "ConstraintSet"
            if (r24 == 0) goto L_0x04e3
            int r10 = r2.getIndexCount()
            r16 = r3
            androidx.constraintlayout.widget.k r3 = new androidx.constraintlayout.widget.k
            r3.<init>()
            r17 = r5
            r5 = 10
            r18 = r12
            int[] r12 = new int[r5]
            r3.f2691a = r12
            int[] r12 = new int[r5]
            r3.f2692b = r12
            r12 = 0
            r3.f2693c = r12
            int[] r12 = new int[r5]
            r3.f2694d = r12
            float[] r5 = new float[r5]
            r3.f2695e = r5
            r5 = 0
            r3.f2696f = r5
            r12 = 5
            int[] r5 = new int[r12]
            r3.g = r5
            java.lang.String[] r5 = new java.lang.String[r12]
            r3.f2697h = r5
            r5 = 0
            r3.f2698i = r5
            r12 = 4
            int[] r5 = new int[r12]
            r3.f2699j = r5
            boolean[] r5 = new boolean[r12]
            r3.f2700k = r5
            r5 = 0
            r3.f2701l = r5
            r8.getClass()
            r9.getClass()
            r6.getClass()
            r7.getClass()
            r5 = 0
        L_0x007d:
            if (r5 >= r10) goto L_0x0c18
            int r12 = r2.getIndex(r5)
            r19 = r10
            android.util.SparseIntArray r10 = f2799f
            int r10 = r10.get(r12)
            switch(r10) {
                case 2: goto L_0x04ce;
                case 3: goto L_0x008e;
                case 4: goto L_0x008e;
                case 5: goto L_0x04c2;
                case 6: goto L_0x04b7;
                case 7: goto L_0x04ac;
                case 8: goto L_0x04a0;
                case 9: goto L_0x008e;
                case 10: goto L_0x008e;
                case 11: goto L_0x0494;
                case 12: goto L_0x0488;
                case 13: goto L_0x047c;
                case 14: goto L_0x0470;
                case 15: goto L_0x0464;
                case 16: goto L_0x0458;
                case 17: goto L_0x044c;
                case 18: goto L_0x0440;
                case 19: goto L_0x0434;
                case 20: goto L_0x0428;
                case 21: goto L_0x041c;
                case 22: goto L_0x040e;
                case 23: goto L_0x0402;
                case 24: goto L_0x03f6;
                case 25: goto L_0x008e;
                case 26: goto L_0x008e;
                case 27: goto L_0x03ea;
                case 28: goto L_0x03de;
                case 29: goto L_0x008e;
                case 30: goto L_0x008e;
                case 31: goto L_0x03d2;
                case 32: goto L_0x008e;
                case 33: goto L_0x008e;
                case 34: goto L_0x03c6;
                case 35: goto L_0x008e;
                case 36: goto L_0x008e;
                case 37: goto L_0x03ba;
                case 38: goto L_0x03ac;
                case 39: goto L_0x03a0;
                case 40: goto L_0x0394;
                case 41: goto L_0x0388;
                case 42: goto L_0x037c;
                case 43: goto L_0x0370;
                case 44: goto L_0x035d;
                case 45: goto L_0x0351;
                case 46: goto L_0x0345;
                case 47: goto L_0x0339;
                case 48: goto L_0x032d;
                case 49: goto L_0x0321;
                case 50: goto L_0x0315;
                case 51: goto L_0x0309;
                case 52: goto L_0x02fd;
                case 53: goto L_0x02f1;
                case 54: goto L_0x02e5;
                case 55: goto L_0x02d9;
                case 56: goto L_0x02cd;
                case 57: goto L_0x02c1;
                case 58: goto L_0x02b5;
                case 59: goto L_0x02a9;
                case 60: goto L_0x029d;
                case 61: goto L_0x008e;
                case 62: goto L_0x0291;
                case 63: goto L_0x0285;
                case 64: goto L_0x0279;
                case 65: goto L_0x0258;
                case 66: goto L_0x024a;
                case 67: goto L_0x023e;
                case 68: goto L_0x0232;
                case 69: goto L_0x022b;
                case 70: goto L_0x021a;
                case 71: goto L_0x0211;
                case 72: goto L_0x0205;
                case 73: goto L_0x01f9;
                case 74: goto L_0x01f4;
                case 75: goto L_0x01e8;
                case 76: goto L_0x01dc;
                case 77: goto L_0x01cf;
                case 78: goto L_0x01c3;
                case 79: goto L_0x01b8;
                case 80: goto L_0x01ac;
                case 81: goto L_0x01a0;
                case 82: goto L_0x0194;
                case 83: goto L_0x0188;
                case 84: goto L_0x017c;
                case 85: goto L_0x016d;
                case 86: goto L_0x0113;
                case 87: goto L_0x010b;
                case 88: goto L_0x008e;
                case 89: goto L_0x008e;
                case 90: goto L_0x008e;
                case 91: goto L_0x008e;
                case 92: goto L_0x008e;
                case 93: goto L_0x0100;
                case 94: goto L_0x00f5;
                case 95: goto L_0x00ee;
                case 96: goto L_0x00e7;
                case 97: goto L_0x00d9;
                case 98: goto L_0x00bf;
                case 99: goto L_0x00b1;
                default: goto L_0x008e;
            }
        L_0x008e:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r15)
            r20 = r15
        L_0x0095:
            java.lang.String r15 = java.lang.Integer.toHexString(r12)
            r10.append(r15)
            r10.append(r11)
            int r12 = r4.get(r12)
            r10.append(r12)
            java.lang.String r10 = r10.toString()
            android.util.Log.w(r0, r10)
        L_0x00ad:
            r10 = 1
        L_0x00ae:
            r15 = 5
            goto L_0x04dc
        L_0x00b1:
            r20 = r15
            boolean r10 = r9.g
            boolean r10 = r2.getBoolean(r12, r10)
            r12 = 99
        L_0x00bb:
            r3.d(r12, r10)
            goto L_0x00ad
        L_0x00bf:
            r20 = r15
            int r10 = w.C0459a.f5857c
            android.util.TypedValue r10 = r2.peekValue(r12)
            int r10 = r10.type
            r15 = 3
            if (r10 != r15) goto L_0x00d0
            r2.getString(r12)
            goto L_0x00ad
        L_0x00d0:
            int r10 = r1.f2702a
            int r10 = r2.getResourceId(r12, r10)
            r1.f2702a = r10
            goto L_0x00ad
        L_0x00d9:
            r20 = r15
            int r10 = r9.f2760o0
            int r10 = r2.getInt(r12, r10)
            r12 = 97
        L_0x00e3:
            r3.b(r12, r10)
            goto L_0x00ad
        L_0x00e7:
            r20 = r15
            r10 = 1
            g(r3, r2, r12, r10)
            goto L_0x00ae
        L_0x00ee:
            r20 = r15
            r10 = 0
            g(r3, r2, r12, r10)
            goto L_0x00ad
        L_0x00f5:
            r20 = r15
            int r10 = r9.S
            int r10 = r2.getDimensionPixelSize(r12, r10)
            r12 = 94
            goto L_0x00e3
        L_0x0100:
            r20 = r15
            int r10 = r9.f2719L
            int r10 = r2.getDimensionPixelSize(r12, r10)
            r12 = 93
            goto L_0x00e3
        L_0x010b:
            r20 = r15
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r14)
            goto L_0x0095
        L_0x0113:
            r20 = r15
            android.util.TypedValue r10 = r2.peekValue(r12)
            int r10 = r10.type
            r15 = 1
            if (r10 != r15) goto L_0x0132
            r15 = -1
            int r10 = r2.getResourceId(r12, r15)
            r8.f2780i = r10
            r12 = 89
            r3.b(r12, r10)
            int r10 = r8.f2780i
            if (r10 == r15) goto L_0x00ad
            r10 = -2
            r12 = 88
            goto L_0x00e3
        L_0x0132:
            r15 = 3
            if (r10 != r15) goto L_0x0164
            java.lang.String r10 = r2.getString(r12)
            r8.f2779h = r10
            r15 = 90
            r3.c(r15, r10)
            java.lang.String r10 = r8.f2779h
            int r10 = r10.indexOf(r13)
            if (r10 <= 0) goto L_0x015c
            r10 = -1
            int r12 = r2.getResourceId(r12, r10)
            r8.f2780i = r12
            r15 = 89
            r3.b(r15, r12)
            r12 = -2
            r15 = 88
            r3.b(r15, r12)
            goto L_0x00ad
        L_0x015c:
            r10 = -1
            r15 = 88
        L_0x015f:
            r3.b(r15, r10)
            goto L_0x00ad
        L_0x0164:
            r15 = 88
            int r10 = r8.f2780i
            int r10 = r2.getInteger(r12, r10)
            goto L_0x015f
        L_0x016d:
            r20 = r15
            float r10 = r8.f2778f
            float r10 = r2.getFloat(r12, r10)
            r12 = 85
        L_0x0177:
            r3.a(r12, r10)
            goto L_0x00ad
        L_0x017c:
            r20 = r15
            int r10 = r8.g
            int r10 = r2.getInteger(r12, r10)
            r12 = 84
            goto L_0x00e3
        L_0x0188:
            r20 = r15
            int r10 = r7.f2791h
            int r10 = f(r2, r12, r10)
            r12 = 83
            goto L_0x00e3
        L_0x0194:
            r20 = r15
            int r10 = r8.f2774b
            int r10 = r2.getInteger(r12, r10)
            r12 = 82
            goto L_0x00e3
        L_0x01a0:
            r20 = r15
            boolean r10 = r9.f2757m0
            boolean r10 = r2.getBoolean(r12, r10)
            r12 = 81
            goto L_0x00bb
        L_0x01ac:
            r20 = r15
            boolean r10 = r9.f2755l0
            boolean r10 = r2.getBoolean(r12, r10)
            r12 = 80
            goto L_0x00bb
        L_0x01b8:
            r20 = r15
            float r10 = r8.f2776d
            float r10 = r2.getFloat(r12, r10)
            r12 = 79
            goto L_0x0177
        L_0x01c3:
            r20 = r15
            int r10 = r6.f2782b
            int r10 = r2.getInt(r12, r10)
            r12 = 78
            goto L_0x00e3
        L_0x01cf:
            r20 = r15
            r10 = 77
        L_0x01d3:
            java.lang.String r12 = r2.getString(r12)
            r3.c(r10, r12)
            goto L_0x00ad
        L_0x01dc:
            r20 = r15
            int r10 = r8.f2775c
            int r10 = r2.getInt(r12, r10)
            r12 = 76
            goto L_0x00e3
        L_0x01e8:
            r20 = r15
            boolean r10 = r9.f2758n0
            boolean r10 = r2.getBoolean(r12, r10)
            r12 = 75
            goto L_0x00bb
        L_0x01f4:
            r20 = r15
            r10 = 74
            goto L_0x01d3
        L_0x01f9:
            r20 = r15
            int r10 = r9.f2745g0
            int r10 = r2.getDimensionPixelSize(r12, r10)
            r12 = 73
            goto L_0x00e3
        L_0x0205:
            r20 = r15
            int r10 = r9.f2744f0
            int r10 = r2.getInt(r12, r10)
            r12 = 72
            goto L_0x00e3
        L_0x0211:
            r20 = r15
            r10 = r18
            android.util.Log.e(r0, r10)
            goto L_0x00ad
        L_0x021a:
            r20 = r15
            r10 = r18
            r15 = 70
            r10 = 1065353216(0x3f800000, float:1.0)
        L_0x0222:
            float r12 = r2.getFloat(r12, r10)
            r3.a(r15, r12)
            goto L_0x00ad
        L_0x022b:
            r20 = r15
            r10 = 1065353216(0x3f800000, float:1.0)
            r15 = 69
            goto L_0x0222
        L_0x0232:
            r20 = r15
            float r10 = r6.f2784d
            float r10 = r2.getFloat(r12, r10)
            r12 = 68
            goto L_0x0177
        L_0x023e:
            r20 = r15
            float r10 = r8.f2777e
            float r10 = r2.getFloat(r12, r10)
            r12 = 67
            goto L_0x0177
        L_0x024a:
            r20 = r15
            r10 = 66
            r15 = 0
            int r12 = r2.getInt(r12, r15)
            r3.b(r10, r12)
            goto L_0x00ad
        L_0x0258:
            r20 = r15
            r15 = 0
            android.util.TypedValue r10 = r2.peekValue(r12)
            int r10 = r10.type
            r15 = 3
            if (r10 != r15) goto L_0x026f
            java.lang.String r10 = r2.getString(r12)
            r15 = 65
        L_0x026a:
            r3.c(r15, r10)
            goto L_0x00ad
        L_0x026f:
            r10 = 0
            r15 = 65
            int r12 = r2.getInteger(r12, r10)
            r10 = r17[r12]
            goto L_0x026a
        L_0x0279:
            r20 = r15
            int r10 = r8.f2773a
            int r10 = f(r2, r12, r10)
            r12 = 64
            goto L_0x00e3
        L_0x0285:
            r20 = r15
            float r10 = r9.f2710B
            float r10 = r2.getFloat(r12, r10)
            r12 = 63
            goto L_0x0177
        L_0x0291:
            r20 = r15
            int r10 = r9.f2709A
            int r10 = r2.getDimensionPixelSize(r12, r10)
            r12 = 62
            goto L_0x00e3
        L_0x029d:
            r20 = r15
            float r10 = r7.f2785a
            float r10 = r2.getFloat(r12, r10)
            r12 = 60
            goto L_0x0177
        L_0x02a9:
            r20 = r15
            int r10 = r9.f2738c0
            int r10 = r2.getDimensionPixelSize(r12, r10)
            r12 = 59
            goto L_0x00e3
        L_0x02b5:
            r20 = r15
            int r10 = r9.f2736b0
            int r10 = r2.getDimensionPixelSize(r12, r10)
            r12 = 58
            goto L_0x00e3
        L_0x02c1:
            r20 = r15
            int r10 = r9.f2734a0
            int r10 = r2.getDimensionPixelSize(r12, r10)
            r12 = 57
            goto L_0x00e3
        L_0x02cd:
            r20 = r15
            int r10 = r9.f2732Z
            int r10 = r2.getDimensionPixelSize(r12, r10)
            r12 = 56
            goto L_0x00e3
        L_0x02d9:
            r20 = r15
            int r10 = r9.f2731Y
            int r10 = r2.getInt(r12, r10)
            r12 = 55
            goto L_0x00e3
        L_0x02e5:
            r20 = r15
            int r10 = r9.f2730X
            int r10 = r2.getInt(r12, r10)
            r12 = 54
            goto L_0x00e3
        L_0x02f1:
            r20 = r15
            float r10 = r7.f2794k
            float r10 = r2.getDimension(r12, r10)
            r12 = 53
            goto L_0x0177
        L_0x02fd:
            r20 = r15
            float r10 = r7.f2793j
            float r10 = r2.getDimension(r12, r10)
            r12 = 52
            goto L_0x0177
        L_0x0309:
            r20 = r15
            float r10 = r7.f2792i
            float r10 = r2.getDimension(r12, r10)
            r12 = 51
            goto L_0x0177
        L_0x0315:
            r20 = r15
            float r10 = r7.g
            float r10 = r2.getDimension(r12, r10)
            r12 = 50
            goto L_0x0177
        L_0x0321:
            r20 = r15
            float r10 = r7.f2790f
            float r10 = r2.getDimension(r12, r10)
            r12 = 49
            goto L_0x0177
        L_0x032d:
            r20 = r15
            float r10 = r7.f2789e
            float r10 = r2.getFloat(r12, r10)
            r12 = 48
            goto L_0x0177
        L_0x0339:
            r20 = r15
            float r10 = r7.f2788d
            float r10 = r2.getFloat(r12, r10)
            r12 = 47
            goto L_0x0177
        L_0x0345:
            r20 = r15
            float r10 = r7.f2787c
            float r10 = r2.getFloat(r12, r10)
            r12 = 46
            goto L_0x0177
        L_0x0351:
            r20 = r15
            float r10 = r7.f2786b
            float r10 = r2.getFloat(r12, r10)
            r12 = 45
            goto L_0x0177
        L_0x035d:
            r20 = r15
            r10 = 44
            r15 = 1
            r3.d(r10, r15)
            float r15 = r7.f2796m
            float r12 = r2.getDimension(r12, r15)
            r3.a(r10, r12)
            goto L_0x00ad
        L_0x0370:
            r20 = r15
            float r10 = r6.f2783c
            float r10 = r2.getFloat(r12, r10)
            r12 = 43
            goto L_0x0177
        L_0x037c:
            r20 = r15
            int r10 = r9.f2729W
            int r10 = r2.getInt(r12, r10)
            r12 = 42
            goto L_0x00e3
        L_0x0388:
            r20 = r15
            int r10 = r9.f2728V
            int r10 = r2.getInt(r12, r10)
            r12 = 41
            goto L_0x00e3
        L_0x0394:
            r20 = r15
            float r10 = r9.f2726T
            float r10 = r2.getFloat(r12, r10)
            r12 = 40
            goto L_0x0177
        L_0x03a0:
            r20 = r15
            float r10 = r9.f2727U
            float r10 = r2.getFloat(r12, r10)
            r12 = 39
            goto L_0x0177
        L_0x03ac:
            r20 = r15
            int r10 = r1.f2702a
            int r10 = r2.getResourceId(r12, r10)
            r1.f2702a = r10
            r12 = 38
            goto L_0x00e3
        L_0x03ba:
            r20 = r15
            float r10 = r9.f2769x
            float r10 = r2.getFloat(r12, r10)
            r12 = 37
            goto L_0x0177
        L_0x03c6:
            r20 = r15
            int r10 = r9.f2715H
            int r10 = r2.getDimensionPixelSize(r12, r10)
            r12 = 34
            goto L_0x00e3
        L_0x03d2:
            r20 = r15
            int r10 = r9.f2718K
            int r10 = r2.getDimensionPixelSize(r12, r10)
            r12 = 31
            goto L_0x00e3
        L_0x03de:
            r20 = r15
            int r10 = r9.f2714G
            int r10 = r2.getDimensionPixelSize(r12, r10)
            r12 = 28
            goto L_0x00e3
        L_0x03ea:
            r20 = r15
            int r10 = r9.f2713E
            int r10 = r2.getInt(r12, r10)
            r12 = 27
            goto L_0x00e3
        L_0x03f6:
            r20 = r15
            int r10 = r9.F
            int r10 = r2.getDimensionPixelSize(r12, r10)
            r12 = 24
            goto L_0x00e3
        L_0x0402:
            r20 = r15
            int r10 = r9.f2735b
            int r10 = r2.getLayoutDimension(r12, r10)
            r12 = 23
            goto L_0x00e3
        L_0x040e:
            r20 = r15
            int r10 = r6.f2781a
            int r10 = r2.getInt(r12, r10)
            r10 = r16[r10]
            r12 = 22
            goto L_0x00e3
        L_0x041c:
            r20 = r15
            int r10 = r9.f2737c
            int r10 = r2.getLayoutDimension(r12, r10)
            r12 = 21
            goto L_0x00e3
        L_0x0428:
            r20 = r15
            float r10 = r9.f2768w
            float r10 = r2.getFloat(r12, r10)
            r12 = 20
            goto L_0x0177
        L_0x0434:
            r20 = r15
            float r10 = r9.f2743f
            float r10 = r2.getFloat(r12, r10)
            r12 = 19
            goto L_0x0177
        L_0x0440:
            r20 = r15
            int r10 = r9.f2741e
            int r10 = r2.getDimensionPixelOffset(r12, r10)
            r12 = 18
            goto L_0x00e3
        L_0x044c:
            r20 = r15
            int r10 = r9.f2739d
            int r10 = r2.getDimensionPixelOffset(r12, r10)
            r12 = 17
            goto L_0x00e3
        L_0x0458:
            r20 = r15
            int r10 = r9.f2721N
            int r10 = r2.getDimensionPixelSize(r12, r10)
            r12 = 16
            goto L_0x00e3
        L_0x0464:
            r20 = r15
            int r10 = r9.f2725R
            int r10 = r2.getDimensionPixelSize(r12, r10)
            r12 = 15
            goto L_0x00e3
        L_0x0470:
            r20 = r15
            int r10 = r9.f2722O
            int r10 = r2.getDimensionPixelSize(r12, r10)
            r12 = 14
            goto L_0x00e3
        L_0x047c:
            r20 = r15
            int r10 = r9.f2720M
            int r10 = r2.getDimensionPixelSize(r12, r10)
            r12 = 13
            goto L_0x00e3
        L_0x0488:
            r20 = r15
            int r10 = r9.f2724Q
            int r10 = r2.getDimensionPixelSize(r12, r10)
            r12 = 12
            goto L_0x00e3
        L_0x0494:
            r20 = r15
            int r10 = r9.f2723P
            int r10 = r2.getDimensionPixelSize(r12, r10)
            r12 = 11
            goto L_0x00e3
        L_0x04a0:
            r20 = r15
            int r10 = r9.f2717J
            int r10 = r2.getDimensionPixelSize(r12, r10)
            r12 = 8
            goto L_0x00e3
        L_0x04ac:
            r20 = r15
            int r10 = r9.f2712D
            int r10 = r2.getDimensionPixelOffset(r12, r10)
            r12 = 7
            goto L_0x00e3
        L_0x04b7:
            r20 = r15
            int r10 = r9.f2711C
            int r10 = r2.getDimensionPixelOffset(r12, r10)
            r12 = 6
            goto L_0x00e3
        L_0x04c2:
            r20 = r15
            java.lang.String r10 = r2.getString(r12)
            r15 = 5
            r3.c(r15, r10)
        L_0x04cc:
            r10 = 1
            goto L_0x04dc
        L_0x04ce:
            r20 = r15
            r15 = 5
            int r10 = r9.f2716I
            int r10 = r2.getDimensionPixelSize(r12, r10)
            r12 = 2
            r3.b(r12, r10)
            goto L_0x04cc
        L_0x04dc:
            int r5 = r5 + r10
            r10 = r19
            r15 = r20
            goto L_0x007d
        L_0x04e3:
            r16 = r3
            r17 = r5
            r18 = r12
            r20 = r15
            r10 = 1
            int r3 = r2.getIndexCount()
            r12 = 0
        L_0x04f1:
            if (r12 >= r3) goto L_0x0c11
            int r5 = r2.getIndex(r12)
            if (r5 == r10) goto L_0x050e
            r10 = 23
            r15 = 24
            if (r10 == r5) goto L_0x0512
            if (r15 == r5) goto L_0x0512
            r8.getClass()
            r9.getClass()
            r6.getClass()
            r7.getClass()
            goto L_0x0512
        L_0x050e:
            r10 = 23
            r15 = 24
        L_0x0512:
            int r19 = r4.get(r5)
            switch(r19) {
                case 1: goto L_0x0bf0;
                case 2: goto L_0x0bdd;
                case 3: goto L_0x0bca;
                case 4: goto L_0x0bb7;
                case 5: goto L_0x0ba6;
                case 6: goto L_0x0b93;
                case 7: goto L_0x0b80;
                case 8: goto L_0x0b6d;
                case 9: goto L_0x0b5a;
                case 10: goto L_0x0b47;
                case 11: goto L_0x0b34;
                case 12: goto L_0x0b21;
                case 13: goto L_0x0b0e;
                case 14: goto L_0x0afb;
                case 15: goto L_0x0ae8;
                case 16: goto L_0x0ad5;
                case 17: goto L_0x0ac2;
                case 18: goto L_0x0aaf;
                case 19: goto L_0x0a9c;
                case 20: goto L_0x0a89;
                case 21: goto L_0x0a76;
                case 22: goto L_0x0a61;
                case 23: goto L_0x0a4e;
                case 24: goto L_0x0a3b;
                case 25: goto L_0x0a28;
                case 26: goto L_0x0a15;
                case 27: goto L_0x0a02;
                case 28: goto L_0x09ef;
                case 29: goto L_0x09dc;
                case 30: goto L_0x09c9;
                case 31: goto L_0x09b6;
                case 32: goto L_0x09a3;
                case 33: goto L_0x0990;
                case 34: goto L_0x097d;
                case 35: goto L_0x096a;
                case 36: goto L_0x0957;
                case 37: goto L_0x0944;
                case 38: goto L_0x0931;
                case 39: goto L_0x091e;
                case 40: goto L_0x090b;
                case 41: goto L_0x08f8;
                case 42: goto L_0x08e5;
                case 43: goto L_0x08d2;
                case 44: goto L_0x08bc;
                case 45: goto L_0x08a9;
                case 46: goto L_0x0896;
                case 47: goto L_0x0883;
                case 48: goto L_0x0870;
                case 49: goto L_0x085d;
                case 50: goto L_0x084a;
                case 51: goto L_0x0837;
                case 52: goto L_0x0824;
                case 53: goto L_0x0811;
                case 54: goto L_0x07fe;
                case 55: goto L_0x07eb;
                case 56: goto L_0x07d8;
                case 57: goto L_0x07c5;
                case 58: goto L_0x07b2;
                case 59: goto L_0x079f;
                case 60: goto L_0x078c;
                case 61: goto L_0x0779;
                case 62: goto L_0x0766;
                case 63: goto L_0x0753;
                case 64: goto L_0x0740;
                case 65: goto L_0x071c;
                case 66: goto L_0x070d;
                case 67: goto L_0x06fe;
                case 68: goto L_0x06ef;
                case 69: goto L_0x06e0;
                case 70: goto L_0x06d1;
                case 71: goto L_0x06c2;
                case 72: goto L_0x06b3;
                case 73: goto L_0x06a4;
                case 74: goto L_0x0697;
                case 75: goto L_0x0688;
                case 76: goto L_0x0679;
                case 77: goto L_0x066c;
                case 78: goto L_0x065d;
                case 79: goto L_0x064e;
                case 80: goto L_0x063f;
                case 81: goto L_0x0630;
                case 82: goto L_0x0621;
                case 83: goto L_0x0612;
                case 84: goto L_0x0603;
                case 85: goto L_0x05f4;
                case 86: goto L_0x05be;
                case 87: goto L_0x059e;
                case 88: goto L_0x0519;
                case 89: goto L_0x0519;
                case 90: goto L_0x0519;
                case 91: goto L_0x0591;
                case 92: goto L_0x0584;
                case 93: goto L_0x0577;
                case 94: goto L_0x056a;
                case 95: goto L_0x055f;
                case 96: goto L_0x054f;
                case 97: goto L_0x0542;
                default: goto L_0x0519;
            }
        L_0x0519:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r15 = r20
            r10.<init>(r15)
            r24 = r3
            java.lang.String r3 = java.lang.Integer.toHexString(r5)
            r10.append(r3)
            r10.append(r11)
            int r3 = r4.get(r5)
            r10.append(r3)
            java.lang.String r3 = r10.toString()
        L_0x0537:
            android.util.Log.w(r0, r3)
        L_0x053a:
            r10 = r18
            r3 = 0
        L_0x053d:
            r18 = r0
        L_0x053f:
            r0 = 1
            goto L_0x0c03
        L_0x0542:
            r24 = r3
            r15 = r20
            int r3 = r9.f2760o0
            int r3 = r2.getInt(r5, r3)
            r9.f2760o0 = r3
            goto L_0x053a
        L_0x054f:
            r24 = r3
            r15 = r20
            r3 = 1
            g(r9, r2, r5, r3)
            r10 = r18
            r18 = r0
            r0 = r3
        L_0x055c:
            r3 = 0
            goto L_0x0c03
        L_0x055f:
            r24 = r3
            r15 = r20
            r3 = 0
            g(r9, r2, r5, r3)
            r10 = r18
            goto L_0x053d
        L_0x056a:
            r24 = r3
            r15 = r20
            int r3 = r9.S
            int r3 = r2.getDimensionPixelSize(r5, r3)
            r9.S = r3
            goto L_0x053a
        L_0x0577:
            r24 = r3
            r15 = r20
            int r3 = r9.f2719L
            int r3 = r2.getDimensionPixelSize(r5, r3)
            r9.f2719L = r3
            goto L_0x053a
        L_0x0584:
            r24 = r3
            r15 = r20
            int r3 = r9.f2763r
            int r3 = f(r2, r5, r3)
            r9.f2763r = r3
            goto L_0x053a
        L_0x0591:
            r24 = r3
            r15 = r20
            int r3 = r9.f2762q
            int r3 = f(r2, r5, r3)
            r9.f2762q = r3
            goto L_0x053a
        L_0x059e:
            r24 = r3
            r15 = r20
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r14)
            java.lang.String r10 = java.lang.Integer.toHexString(r5)
            r3.append(r10)
            r3.append(r11)
            int r5 = r4.get(r5)
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            goto L_0x0537
        L_0x05be:
            r24 = r3
            r15 = r20
            android.util.TypedValue r3 = r2.peekValue(r5)
            int r3 = r3.type
            r10 = 1
            if (r3 != r10) goto L_0x05d4
            r10 = -1
            int r3 = r2.getResourceId(r5, r10)
            r8.f2780i = r3
            goto L_0x053a
        L_0x05d4:
            r10 = 3
            if (r3 != r10) goto L_0x05ec
            java.lang.String r3 = r2.getString(r5)
            r8.f2779h = r3
            int r3 = r3.indexOf(r13)
            if (r3 <= 0) goto L_0x053a
            r3 = -1
            int r5 = r2.getResourceId(r5, r3)
            r8.f2780i = r5
            goto L_0x053a
        L_0x05ec:
            r3 = -1
            int r10 = r8.f2780i
            r2.getInteger(r5, r10)
            goto L_0x053a
        L_0x05f4:
            r24 = r3
            r15 = r20
            r3 = -1
            float r10 = r8.f2778f
            float r5 = r2.getFloat(r5, r10)
            r8.f2778f = r5
            goto L_0x053a
        L_0x0603:
            r24 = r3
            r15 = r20
            r3 = -1
            int r10 = r8.g
            int r5 = r2.getInteger(r5, r10)
            r8.g = r5
            goto L_0x053a
        L_0x0612:
            r24 = r3
            r15 = r20
            r3 = -1
            int r10 = r7.f2791h
            int r5 = f(r2, r5, r10)
            r7.f2791h = r5
            goto L_0x053a
        L_0x0621:
            r24 = r3
            r15 = r20
            r3 = -1
            int r10 = r8.f2774b
            int r5 = r2.getInteger(r5, r10)
            r8.f2774b = r5
            goto L_0x053a
        L_0x0630:
            r24 = r3
            r15 = r20
            r3 = -1
            boolean r10 = r9.f2757m0
            boolean r5 = r2.getBoolean(r5, r10)
            r9.f2757m0 = r5
            goto L_0x053a
        L_0x063f:
            r24 = r3
            r15 = r20
            r3 = -1
            boolean r10 = r9.f2755l0
            boolean r5 = r2.getBoolean(r5, r10)
            r9.f2755l0 = r5
            goto L_0x053a
        L_0x064e:
            r24 = r3
            r15 = r20
            r3 = -1
            float r10 = r8.f2776d
            float r5 = r2.getFloat(r5, r10)
            r8.f2776d = r5
            goto L_0x053a
        L_0x065d:
            r24 = r3
            r15 = r20
            r3 = -1
            int r10 = r6.f2782b
            int r5 = r2.getInt(r5, r10)
            r6.f2782b = r5
            goto L_0x053a
        L_0x066c:
            r24 = r3
            r15 = r20
            r3 = -1
            java.lang.String r5 = r2.getString(r5)
            r9.f2753k0 = r5
            goto L_0x053a
        L_0x0679:
            r24 = r3
            r15 = r20
            r3 = -1
            int r10 = r8.f2775c
            int r5 = r2.getInt(r5, r10)
            r8.f2775c = r5
            goto L_0x053a
        L_0x0688:
            r24 = r3
            r15 = r20
            r3 = -1
            boolean r10 = r9.f2758n0
            boolean r5 = r2.getBoolean(r5, r10)
            r9.f2758n0 = r5
            goto L_0x053a
        L_0x0697:
            r24 = r3
            r15 = r20
            r3 = -1
            java.lang.String r5 = r2.getString(r5)
            r9.f2751j0 = r5
            goto L_0x053a
        L_0x06a4:
            r24 = r3
            r15 = r20
            r3 = -1
            int r10 = r9.f2745g0
            int r5 = r2.getDimensionPixelSize(r5, r10)
            r9.f2745g0 = r5
            goto L_0x053a
        L_0x06b3:
            r24 = r3
            r15 = r20
            r3 = -1
            int r10 = r9.f2744f0
            int r5 = r2.getInt(r5, r10)
            r9.f2744f0 = r5
            goto L_0x053a
        L_0x06c2:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = -1
            android.util.Log.e(r0, r10)
        L_0x06cc:
            r18 = r0
        L_0x06ce:
            r0 = 1
            goto L_0x055c
        L_0x06d1:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 1065353216(0x3f800000, float:1.0)
            float r5 = r2.getFloat(r5, r3)
            r9.f2742e0 = r5
            goto L_0x06cc
        L_0x06e0:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 1065353216(0x3f800000, float:1.0)
            float r5 = r2.getFloat(r5, r3)
            r9.f2740d0 = r5
            goto L_0x06cc
        L_0x06ef:
            r24 = r3
            r10 = r18
            r15 = r20
            float r3 = r6.f2784d
            float r3 = r2.getFloat(r5, r3)
            r6.f2784d = r3
            goto L_0x06cc
        L_0x06fe:
            r24 = r3
            r10 = r18
            r15 = r20
            float r3 = r8.f2777e
            float r3 = r2.getFloat(r5, r3)
            r8.f2777e = r3
            goto L_0x06cc
        L_0x070d:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r2.getInt(r5, r3)
            r8.getClass()
            goto L_0x053d
        L_0x071c:
            r24 = r3
            r10 = r18
            r15 = r20
            android.util.TypedValue r3 = r2.peekValue(r5)
            int r3 = r3.type
            r18 = r0
            r0 = 3
            if (r3 != r0) goto L_0x0734
            r2.getString(r5)
            r8.getClass()
            goto L_0x06ce
        L_0x0734:
            r3 = 0
            int r5 = r2.getInteger(r5, r3)
            r5 = r17[r5]
            r8.getClass()
            goto L_0x053f
        L_0x0740:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r8.f2773a
            int r0 = f(r2, r5, r0)
            r8.f2773a = r0
            goto L_0x053f
        L_0x0753:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            float r0 = r9.f2710B
            float r0 = r2.getFloat(r5, r0)
            r9.f2710B = r0
            goto L_0x053f
        L_0x0766:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2709A
            int r0 = r2.getDimensionPixelSize(r5, r0)
            r9.f2709A = r0
            goto L_0x053f
        L_0x0779:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2771z
            int r0 = f(r2, r5, r0)
            r9.f2771z = r0
            goto L_0x053f
        L_0x078c:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            float r0 = r7.f2785a
            float r0 = r2.getFloat(r5, r0)
            r7.f2785a = r0
            goto L_0x053f
        L_0x079f:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2738c0
            int r0 = r2.getDimensionPixelSize(r5, r0)
            r9.f2738c0 = r0
            goto L_0x053f
        L_0x07b2:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2736b0
            int r0 = r2.getDimensionPixelSize(r5, r0)
            r9.f2736b0 = r0
            goto L_0x053f
        L_0x07c5:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2734a0
            int r0 = r2.getDimensionPixelSize(r5, r0)
            r9.f2734a0 = r0
            goto L_0x053f
        L_0x07d8:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2732Z
            int r0 = r2.getDimensionPixelSize(r5, r0)
            r9.f2732Z = r0
            goto L_0x053f
        L_0x07eb:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2731Y
            int r0 = r2.getInt(r5, r0)
            r9.f2731Y = r0
            goto L_0x053f
        L_0x07fe:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2730X
            int r0 = r2.getInt(r5, r0)
            r9.f2730X = r0
            goto L_0x053f
        L_0x0811:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            float r0 = r7.f2794k
            float r0 = r2.getDimension(r5, r0)
            r7.f2794k = r0
            goto L_0x053f
        L_0x0824:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            float r0 = r7.f2793j
            float r0 = r2.getDimension(r5, r0)
            r7.f2793j = r0
            goto L_0x053f
        L_0x0837:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            float r0 = r7.f2792i
            float r0 = r2.getDimension(r5, r0)
            r7.f2792i = r0
            goto L_0x053f
        L_0x084a:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            float r0 = r7.g
            float r0 = r2.getDimension(r5, r0)
            r7.g = r0
            goto L_0x053f
        L_0x085d:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            float r0 = r7.f2790f
            float r0 = r2.getDimension(r5, r0)
            r7.f2790f = r0
            goto L_0x053f
        L_0x0870:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            float r0 = r7.f2789e
            float r0 = r2.getFloat(r5, r0)
            r7.f2789e = r0
            goto L_0x053f
        L_0x0883:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            float r0 = r7.f2788d
            float r0 = r2.getFloat(r5, r0)
            r7.f2788d = r0
            goto L_0x053f
        L_0x0896:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            float r0 = r7.f2787c
            float r0 = r2.getFloat(r5, r0)
            r7.f2787c = r0
            goto L_0x053f
        L_0x08a9:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            float r0 = r7.f2786b
            float r0 = r2.getFloat(r5, r0)
            r7.f2786b = r0
            goto L_0x053f
        L_0x08bc:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            r0 = 1
            r7.f2795l = r0
            float r0 = r7.f2796m
            float r0 = r2.getDimension(r5, r0)
            r7.f2796m = r0
            goto L_0x053f
        L_0x08d2:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            float r0 = r6.f2783c
            float r0 = r2.getFloat(r5, r0)
            r6.f2783c = r0
            goto L_0x053f
        L_0x08e5:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2729W
            int r0 = r2.getInt(r5, r0)
            r9.f2729W = r0
            goto L_0x053f
        L_0x08f8:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2728V
            int r0 = r2.getInt(r5, r0)
            r9.f2728V = r0
            goto L_0x053f
        L_0x090b:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            float r0 = r9.f2726T
            float r0 = r2.getFloat(r5, r0)
            r9.f2726T = r0
            goto L_0x053f
        L_0x091e:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            float r0 = r9.f2727U
            float r0 = r2.getFloat(r5, r0)
            r9.f2727U = r0
            goto L_0x053f
        L_0x0931:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r1.f2702a
            int r0 = r2.getResourceId(r5, r0)
            r1.f2702a = r0
            goto L_0x053f
        L_0x0944:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            float r0 = r9.f2769x
            float r0 = r2.getFloat(r5, r0)
            r9.f2769x = r0
            goto L_0x053f
        L_0x0957:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2754l
            int r0 = f(r2, r5, r0)
            r9.f2754l = r0
            goto L_0x053f
        L_0x096a:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2756m
            int r0 = f(r2, r5, r0)
            r9.f2756m = r0
            goto L_0x053f
        L_0x097d:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2715H
            int r0 = r2.getDimensionPixelSize(r5, r0)
            r9.f2715H = r0
            goto L_0x053f
        L_0x0990:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2765t
            int r0 = f(r2, r5, r0)
            r9.f2765t = r0
            goto L_0x053f
        L_0x09a3:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2764s
            int r0 = f(r2, r5, r0)
            r9.f2764s = r0
            goto L_0x053f
        L_0x09b6:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2718K
            int r0 = r2.getDimensionPixelSize(r5, r0)
            r9.f2718K = r0
            goto L_0x053f
        L_0x09c9:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2752k
            int r0 = f(r2, r5, r0)
            r9.f2752k = r0
            goto L_0x053f
        L_0x09dc:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2750j
            int r0 = f(r2, r5, r0)
            r9.f2750j = r0
            goto L_0x053f
        L_0x09ef:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2714G
            int r0 = r2.getDimensionPixelSize(r5, r0)
            r9.f2714G = r0
            goto L_0x053f
        L_0x0a02:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2713E
            int r0 = r2.getInt(r5, r0)
            r9.f2713E = r0
            goto L_0x053f
        L_0x0a15:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2748i
            int r0 = f(r2, r5, r0)
            r9.f2748i = r0
            goto L_0x053f
        L_0x0a28:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2746h
            int r0 = f(r2, r5, r0)
            r9.f2746h = r0
            goto L_0x053f
        L_0x0a3b:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.F
            int r0 = r2.getDimensionPixelSize(r5, r0)
            r9.F = r0
            goto L_0x053f
        L_0x0a4e:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2735b
            int r0 = r2.getLayoutDimension(r5, r0)
            r9.f2735b = r0
            goto L_0x053f
        L_0x0a61:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r6.f2781a
            int r0 = r2.getInt(r5, r0)
            r0 = r16[r0]
            r6.f2781a = r0
            goto L_0x053f
        L_0x0a76:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2737c
            int r0 = r2.getLayoutDimension(r5, r0)
            r9.f2737c = r0
            goto L_0x053f
        L_0x0a89:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            float r0 = r9.f2768w
            float r0 = r2.getFloat(r5, r0)
            r9.f2768w = r0
            goto L_0x053f
        L_0x0a9c:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            float r0 = r9.f2743f
            float r0 = r2.getFloat(r5, r0)
            r9.f2743f = r0
            goto L_0x053f
        L_0x0aaf:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2741e
            int r0 = r2.getDimensionPixelOffset(r5, r0)
            r9.f2741e = r0
            goto L_0x053f
        L_0x0ac2:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2739d
            int r0 = r2.getDimensionPixelOffset(r5, r0)
            r9.f2739d = r0
            goto L_0x053f
        L_0x0ad5:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2721N
            int r0 = r2.getDimensionPixelSize(r5, r0)
            r9.f2721N = r0
            goto L_0x053f
        L_0x0ae8:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2725R
            int r0 = r2.getDimensionPixelSize(r5, r0)
            r9.f2725R = r0
            goto L_0x053f
        L_0x0afb:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2722O
            int r0 = r2.getDimensionPixelSize(r5, r0)
            r9.f2722O = r0
            goto L_0x053f
        L_0x0b0e:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2720M
            int r0 = r2.getDimensionPixelSize(r5, r0)
            r9.f2720M = r0
            goto L_0x053f
        L_0x0b21:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2724Q
            int r0 = r2.getDimensionPixelSize(r5, r0)
            r9.f2724Q = r0
            goto L_0x053f
        L_0x0b34:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2723P
            int r0 = r2.getDimensionPixelSize(r5, r0)
            r9.f2723P = r0
            goto L_0x053f
        L_0x0b47:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2766u
            int r0 = f(r2, r5, r0)
            r9.f2766u = r0
            goto L_0x053f
        L_0x0b5a:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2767v
            int r0 = f(r2, r5, r0)
            r9.f2767v = r0
            goto L_0x053f
        L_0x0b6d:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2717J
            int r0 = r2.getDimensionPixelSize(r5, r0)
            r9.f2717J = r0
            goto L_0x053f
        L_0x0b80:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2712D
            int r0 = r2.getDimensionPixelOffset(r5, r0)
            r9.f2712D = r0
            goto L_0x053f
        L_0x0b93:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2711C
            int r0 = r2.getDimensionPixelOffset(r5, r0)
            r9.f2711C = r0
            goto L_0x053f
        L_0x0ba6:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            java.lang.String r0 = r2.getString(r5)
            r9.f2770y = r0
            goto L_0x053f
        L_0x0bb7:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.n
            int r0 = f(r2, r5, r0)
            r9.n = r0
            goto L_0x053f
        L_0x0bca:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2759o
            int r0 = f(r2, r5, r0)
            r9.f2759o = r0
            goto L_0x053f
        L_0x0bdd:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2716I
            int r0 = r2.getDimensionPixelSize(r5, r0)
            r9.f2716I = r0
            goto L_0x053f
        L_0x0bf0:
            r24 = r3
            r10 = r18
            r15 = r20
            r3 = 0
            r18 = r0
            int r0 = r9.f2761p
            int r0 = f(r2, r5, r0)
            r9.f2761p = r0
            goto L_0x053f
        L_0x0c03:
            int r12 = r12 + r0
            r3 = r24
            r20 = r15
            r21 = r10
            r10 = r0
            r0 = r18
            r18 = r21
            goto L_0x04f1
        L_0x0c11:
            java.lang.String r0 = r9.f2751j0
            if (r0 == 0) goto L_0x0c18
            r0 = 0
            r9.f2749i0 = r0
        L_0x0c18:
            r2.recycle()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.q.d(android.content.Context, android.util.AttributeSet, boolean):androidx.constraintlayout.widget.l");
    }

    public static int f(TypedArray typedArray, int i2, int i3) {
        int resourceId = typedArray.getResourceId(i2, i3);
        return resourceId == -1 ? typedArray.getInt(i2, -1) : resourceId;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0043  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void g(java.lang.Object r7, android.content.res.TypedArray r8, int r9, int r10) {
        /*
            if (r7 != 0) goto L_0x0003
            return
        L_0x0003:
            android.util.TypedValue r0 = r8.peekValue(r9)
            int r0 = r0.type
            r1 = 3
            r2 = 23
            r3 = 21
            r4 = 1
            r5 = 5
            r6 = 0
            if (r0 == r1) goto L_0x006d
            if (r0 == r5) goto L_0x002c
            int r8 = r8.getInt(r9, r6)
            r9 = -4
            r0 = -2
            if (r8 == r9) goto L_0x002a
            r9 = -3
            if (r8 == r9) goto L_0x0025
            if (r8 == r0) goto L_0x0027
            r9 = -1
            if (r8 == r9) goto L_0x0027
        L_0x0025:
            r4 = r6
            goto L_0x0031
        L_0x0027:
            r4 = r6
            r6 = r8
            goto L_0x0031
        L_0x002a:
            r6 = r0
            goto L_0x0031
        L_0x002c:
            int r8 = r8.getDimensionPixelSize(r9, r6)
            goto L_0x0027
        L_0x0031:
            boolean r8 = r7 instanceof androidx.constraintlayout.widget.e
            if (r8 == 0) goto L_0x0043
            androidx.constraintlayout.widget.e r7 = (androidx.constraintlayout.widget.e) r7
            if (r10 != 0) goto L_0x003e
            r7.width = r6
            r7.f2625W = r4
            goto L_0x006c
        L_0x003e:
            r7.height = r6
            r7.f2626X = r4
            goto L_0x006c
        L_0x0043:
            boolean r8 = r7 instanceof androidx.constraintlayout.widget.m
            if (r8 == 0) goto L_0x0055
            androidx.constraintlayout.widget.m r7 = (androidx.constraintlayout.widget.m) r7
            if (r10 != 0) goto L_0x0050
            r7.f2735b = r6
            r7.f2755l0 = r4
            goto L_0x006c
        L_0x0050:
            r7.f2737c = r6
            r7.f2757m0 = r4
            goto L_0x006c
        L_0x0055:
            boolean r8 = r7 instanceof androidx.constraintlayout.widget.k
            if (r8 == 0) goto L_0x006c
            androidx.constraintlayout.widget.k r7 = (androidx.constraintlayout.widget.k) r7
            if (r10 != 0) goto L_0x0066
            r7.b(r2, r6)
            r8 = 80
        L_0x0062:
            r7.d(r8, r4)
            goto L_0x006c
        L_0x0066:
            r7.b(r3, r6)
            r8 = 81
            goto L_0x0062
        L_0x006c:
            return
        L_0x006d:
            java.lang.String r8 = r8.getString(r9)
            if (r8 != 0) goto L_0x0075
            goto L_0x0170
        L_0x0075:
            r9 = 61
            int r9 = r8.indexOf(r9)
            int r0 = r8.length()
            if (r9 <= 0) goto L_0x0170
            int r0 = r0 - r4
            if (r9 >= r0) goto L_0x0170
            java.lang.String r0 = r8.substring(r6, r9)
            int r9 = r9 + r4
            java.lang.String r8 = r8.substring(r9)
            int r9 = r8.length()
            if (r9 <= 0) goto L_0x0170
            java.lang.String r9 = r0.trim()
            java.lang.String r8 = r8.trim()
            java.lang.String r0 = "ratio"
            boolean r0 = r0.equalsIgnoreCase(r9)
            if (r0 == 0) goto L_0x00ca
            boolean r9 = r7 instanceof androidx.constraintlayout.widget.e
            if (r9 == 0) goto L_0x00b5
            androidx.constraintlayout.widget.e r7 = (androidx.constraintlayout.widget.e) r7
            if (r10 != 0) goto L_0x00ae
            r7.width = r6
            goto L_0x00b0
        L_0x00ae:
            r7.height = r6
        L_0x00b0:
            h(r7, r8)
            goto L_0x0170
        L_0x00b5:
            boolean r9 = r7 instanceof androidx.constraintlayout.widget.m
            if (r9 == 0) goto L_0x00bf
            androidx.constraintlayout.widget.m r7 = (androidx.constraintlayout.widget.m) r7
            r7.f2770y = r8
            goto L_0x0170
        L_0x00bf:
            boolean r9 = r7 instanceof androidx.constraintlayout.widget.k
            if (r9 == 0) goto L_0x0170
            androidx.constraintlayout.widget.k r7 = (androidx.constraintlayout.widget.k) r7
            r7.c(r5, r8)
            goto L_0x0170
        L_0x00ca:
            java.lang.String r0 = "weight"
            boolean r0 = r0.equalsIgnoreCase(r9)
            if (r0 == 0) goto L_0x0115
            float r8 = java.lang.Float.parseFloat(r8)     // Catch:{ NumberFormatException -> 0x0170 }
            boolean r9 = r7 instanceof androidx.constraintlayout.widget.e     // Catch:{ NumberFormatException -> 0x0170 }
            if (r9 == 0) goto L_0x00ea
            androidx.constraintlayout.widget.e r7 = (androidx.constraintlayout.widget.e) r7     // Catch:{ NumberFormatException -> 0x0170 }
            if (r10 != 0) goto L_0x00e4
            r7.width = r6     // Catch:{ NumberFormatException -> 0x0170 }
            r7.f2611H = r8     // Catch:{ NumberFormatException -> 0x0170 }
            goto L_0x0170
        L_0x00e4:
            r7.height = r6     // Catch:{ NumberFormatException -> 0x0170 }
            r7.f2612I = r8     // Catch:{ NumberFormatException -> 0x0170 }
            goto L_0x0170
        L_0x00ea:
            boolean r9 = r7 instanceof androidx.constraintlayout.widget.m     // Catch:{ NumberFormatException -> 0x0170 }
            if (r9 == 0) goto L_0x00fe
            androidx.constraintlayout.widget.m r7 = (androidx.constraintlayout.widget.m) r7     // Catch:{ NumberFormatException -> 0x0170 }
            if (r10 != 0) goto L_0x00f8
            r7.f2735b = r6     // Catch:{ NumberFormatException -> 0x0170 }
            r7.f2727U = r8     // Catch:{ NumberFormatException -> 0x0170 }
            goto L_0x0170
        L_0x00f8:
            r7.f2737c = r6     // Catch:{ NumberFormatException -> 0x0170 }
            r7.f2726T = r8     // Catch:{ NumberFormatException -> 0x0170 }
            goto L_0x0170
        L_0x00fe:
            boolean r9 = r7 instanceof androidx.constraintlayout.widget.k     // Catch:{ NumberFormatException -> 0x0170 }
            if (r9 == 0) goto L_0x0170
            androidx.constraintlayout.widget.k r7 = (androidx.constraintlayout.widget.k) r7     // Catch:{ NumberFormatException -> 0x0170 }
            if (r10 != 0) goto L_0x010f
            r7.b(r2, r6)     // Catch:{ NumberFormatException -> 0x0170 }
            r9 = 39
        L_0x010b:
            r7.a(r9, r8)     // Catch:{ NumberFormatException -> 0x0170 }
            goto L_0x0170
        L_0x010f:
            r7.b(r3, r6)     // Catch:{ NumberFormatException -> 0x0170 }
            r9 = 40
            goto L_0x010b
        L_0x0115:
            java.lang.String r0 = "parent"
            boolean r9 = r0.equalsIgnoreCase(r9)
            if (r9 == 0) goto L_0x0170
            float r8 = java.lang.Float.parseFloat(r8)     // Catch:{ NumberFormatException -> 0x0170 }
            r9 = 1065353216(0x3f800000, float:1.0)
            float r8 = java.lang.Math.min(r9, r8)     // Catch:{ NumberFormatException -> 0x0170 }
            r9 = 0
            float r8 = java.lang.Math.max(r9, r8)     // Catch:{ NumberFormatException -> 0x0170 }
            boolean r9 = r7 instanceof androidx.constraintlayout.widget.e     // Catch:{ NumberFormatException -> 0x0170 }
            r0 = 2
            if (r9 == 0) goto L_0x0143
            androidx.constraintlayout.widget.e r7 = (androidx.constraintlayout.widget.e) r7     // Catch:{ NumberFormatException -> 0x0170 }
            if (r10 != 0) goto L_0x013c
            r7.width = r6     // Catch:{ NumberFormatException -> 0x0170 }
            r7.f2621R = r8     // Catch:{ NumberFormatException -> 0x0170 }
            r7.f2615L = r0     // Catch:{ NumberFormatException -> 0x0170 }
            goto L_0x0170
        L_0x013c:
            r7.height = r6     // Catch:{ NumberFormatException -> 0x0170 }
            r7.S = r8     // Catch:{ NumberFormatException -> 0x0170 }
            r7.f2616M = r0     // Catch:{ NumberFormatException -> 0x0170 }
            goto L_0x0170
        L_0x0143:
            boolean r9 = r7 instanceof androidx.constraintlayout.widget.m     // Catch:{ NumberFormatException -> 0x0170 }
            if (r9 == 0) goto L_0x0159
            androidx.constraintlayout.widget.m r7 = (androidx.constraintlayout.widget.m) r7     // Catch:{ NumberFormatException -> 0x0170 }
            if (r10 != 0) goto L_0x0152
            r7.f2735b = r6     // Catch:{ NumberFormatException -> 0x0170 }
            r7.f2740d0 = r8     // Catch:{ NumberFormatException -> 0x0170 }
            r7.f2730X = r0     // Catch:{ NumberFormatException -> 0x0170 }
            goto L_0x0170
        L_0x0152:
            r7.f2737c = r6     // Catch:{ NumberFormatException -> 0x0170 }
            r7.f2742e0 = r8     // Catch:{ NumberFormatException -> 0x0170 }
            r7.f2731Y = r0     // Catch:{ NumberFormatException -> 0x0170 }
            goto L_0x0170
        L_0x0159:
            boolean r8 = r7 instanceof androidx.constraintlayout.widget.k     // Catch:{ NumberFormatException -> 0x0170 }
            if (r8 == 0) goto L_0x0170
            androidx.constraintlayout.widget.k r7 = (androidx.constraintlayout.widget.k) r7     // Catch:{ NumberFormatException -> 0x0170 }
            if (r10 != 0) goto L_0x016a
            r7.b(r2, r6)     // Catch:{ NumberFormatException -> 0x0170 }
            r8 = 54
        L_0x0166:
            r7.b(r8, r0)     // Catch:{ NumberFormatException -> 0x0170 }
            goto L_0x0170
        L_0x016a:
            r7.b(r3, r6)     // Catch:{ NumberFormatException -> 0x0170 }
            r8 = 55
            goto L_0x0166
        L_0x0170:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.q.g(java.lang.Object, android.content.res.TypedArray, int, int):void");
    }

    public static void h(e eVar, String str) {
        if (str != null) {
            int length = str.length();
            int indexOf = str.indexOf(44);
            char c3 = 65535;
            int i2 = 0;
            if (indexOf > 0 && indexOf < length - 1) {
                String substring = str.substring(0, indexOf);
                if (substring.equalsIgnoreCase("W")) {
                    c3 = 0;
                } else if (substring.equalsIgnoreCase("H")) {
                    c3 = 1;
                }
                i2 = indexOf + 1;
            }
            int indexOf2 = str.indexOf(58);
            if (indexOf2 < 0 || indexOf2 >= length - 1) {
                String substring2 = str.substring(i2);
                if (substring2.length() > 0) {
                    Float.parseFloat(substring2);
                }
            } else {
                String substring3 = str.substring(i2, indexOf2);
                String substring4 = str.substring(indexOf2 + 1);
                if (substring3.length() > 0 && substring4.length() > 0) {
                    try {
                        float parseFloat = Float.parseFloat(substring3);
                        float parseFloat2 = Float.parseFloat(substring4);
                        if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                            if (c3 == 1) {
                                Math.abs(parseFloat2 / parseFloat);
                            } else {
                                Math.abs(parseFloat / parseFloat2);
                            }
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
        eVar.f2610G = str;
    }

    /* JADX WARNING: type inference failed for: r5v3, types: [androidx.constraintlayout.widget.c, androidx.constraintlayout.widget.a, android.view.View] */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0108, code lost:
        r20 = r6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(androidx.constraintlayout.widget.ConstraintLayout r22) {
        /*
            r21 = this;
            r1 = r21
            r2 = r22
            r3 = 1
            int r4 = r22.getChildCount()
            java.util.HashSet r5 = new java.util.HashSet
            java.util.HashMap r6 = r1.f2802c
            java.util.Set r0 = r6.keySet()
            r5.<init>(r0)
            r8 = 0
        L_0x0015:
            if (r8 >= r4) goto L_0x0350
            android.view.View r9 = r2.getChildAt(r8)
            int r0 = r9.getId()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r0)
            boolean r10 = r6.containsKey(r10)
            java.lang.String r11 = "ConstraintSet"
            if (r10 != 0) goto L_0x0057
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r10 = "id unknown "
            r0.<init>(r10)
            android.content.Context r10 = r9.getContext()     // Catch:{ Exception -> 0x0043 }
            android.content.res.Resources r10 = r10.getResources()     // Catch:{ Exception -> 0x0043 }
            int r9 = r9.getId()     // Catch:{ Exception -> 0x0043 }
            java.lang.String r9 = r10.getResourceEntryName(r9)     // Catch:{ Exception -> 0x0043 }
            goto L_0x0045
        L_0x0043:
            java.lang.String r9 = "UNKNOWN"
        L_0x0045:
            r0.append(r9)
            java.lang.String r0 = r0.toString()
            android.util.Log.w(r11, r0)
        L_0x004f:
            r1 = r3
            r19 = r4
            r20 = r6
            r6 = 0
            goto L_0x0344
        L_0x0057:
            boolean r10 = r1.f2801b
            r12 = -1
            if (r10 == 0) goto L_0x0067
            if (r0 == r12) goto L_0x005f
            goto L_0x0067
        L_0x005f:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r2 = "All children of ConstraintLayout must have ids to use ConstraintSet"
            r0.<init>(r2)
            throw r0
        L_0x0067:
            if (r0 != r12) goto L_0x006a
        L_0x0069:
            goto L_0x004f
        L_0x006a:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r0)
            boolean r10 = r6.containsKey(r10)
            if (r10 == 0) goto L_0x032d
            java.lang.Integer r10 = java.lang.Integer.valueOf(r0)
            r5.remove(r10)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r0)
            java.lang.Object r10 = r6.get(r10)
            androidx.constraintlayout.widget.l r10 = (androidx.constraintlayout.widget.l) r10
            if (r10 != 0) goto L_0x0088
            goto L_0x0069
        L_0x0088:
            boolean r11 = r9 instanceof androidx.constraintlayout.widget.a
            if (r11 == 0) goto L_0x00ba
            androidx.constraintlayout.widget.m r11 = r10.f2705d
            r11.f2747h0 = r3
            r13 = r9
            androidx.constraintlayout.widget.a r13 = (androidx.constraintlayout.widget.a) r13
            r13.setId(r0)
            int r0 = r11.f2744f0
            r13.setType(r0)
            int r0 = r11.f2745g0
            r13.setMargin(r0)
            boolean r0 = r11.f2758n0
            r13.setAllowsGoneWidget(r0)
            int[] r0 = r11.f2749i0
            if (r0 == 0) goto L_0x00ad
            r13.setReferencedIds(r0)
            goto L_0x00ba
        L_0x00ad:
            java.lang.String r0 = r11.f2751j0
            if (r0 == 0) goto L_0x00ba
            int[] r0 = c(r13, r0)
            r11.f2749i0 = r0
            r13.setReferencedIds(r0)
        L_0x00ba:
            android.view.ViewGroup$LayoutParams r0 = r9.getLayoutParams()
            r11 = r0
            androidx.constraintlayout.widget.e r11 = (androidx.constraintlayout.widget.e) r11
            r11.a()
            r10.a(r11)
            java.util.HashMap r13 = r10.f2707f
            java.lang.String r14 = "\" not found on "
            java.lang.String r15 = " Custom Attribute \""
            java.lang.String r12 = "TransitionLayout"
            java.lang.Class r7 = r9.getClass()
            java.util.Set r0 = r13.keySet()
            java.util.Iterator r17 = r0.iterator()
        L_0x00db:
            boolean r0 = r17.hasNext()
            if (r0 == 0) goto L_0x0272
            java.lang.Object r0 = r17.next()
            r3 = r0
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r0 = r13.get(r3)
            androidx.constraintlayout.widget.b r0 = (androidx.constraintlayout.widget.b) r0
            boolean r1 = r0.f2592a
            if (r1 != 0) goto L_0x00fb
            java.lang.String r1 = "set"
            java.lang.String r1 = A.a.r(r1, r3)
        L_0x00f8:
            r18 = r13
            goto L_0x00fd
        L_0x00fb:
            r1 = r3
            goto L_0x00f8
        L_0x00fd:
            int r13 = r0.f2593b     // Catch:{ NoSuchMethodException -> 0x0234, IllegalAccessException -> 0x022f, InvocationTargetException -> 0x022a }
            int r13 = s.f.d(r13)     // Catch:{ NoSuchMethodException -> 0x0234, IllegalAccessException -> 0x022f, InvocationTargetException -> 0x022a }
            switch(r13) {
                case 0: goto L_0x0205;
                case 1: goto L_0x01e5;
                case 2: goto L_0x01c5;
                case 3: goto L_0x01a0;
                case 4: goto L_0x0185;
                case 5: goto L_0x0166;
                case 6: goto L_0x013b;
                case 7: goto L_0x010d;
                default: goto L_0x0106;
            }
        L_0x0106:
            r19 = r4
        L_0x0108:
            r20 = r6
        L_0x010a:
            r6 = 0
            goto L_0x0265
        L_0x010d:
            r19 = r4
            r13 = 1
            java.lang.Class[] r4 = new java.lang.Class[r13]     // Catch:{ NoSuchMethodException -> 0x0135, IllegalAccessException -> 0x0131, InvocationTargetException -> 0x012b }
            java.lang.Class r13 = java.lang.Integer.TYPE     // Catch:{ NoSuchMethodException -> 0x0135, IllegalAccessException -> 0x0131, InvocationTargetException -> 0x012b }
            r16 = 0
            r4[r16] = r13     // Catch:{ NoSuchMethodException -> 0x0135, IllegalAccessException -> 0x0131, InvocationTargetException -> 0x012b }
            java.lang.reflect.Method r4 = r7.getMethod(r1, r4)     // Catch:{ NoSuchMethodException -> 0x0135, IllegalAccessException -> 0x0131, InvocationTargetException -> 0x012b }
            int r0 = r0.f2594c     // Catch:{ NoSuchMethodException -> 0x0135, IllegalAccessException -> 0x0131, InvocationTargetException -> 0x012b }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ NoSuchMethodException -> 0x0135, IllegalAccessException -> 0x0131, InvocationTargetException -> 0x012b }
            r13 = 1
            java.lang.Object[] r2 = new java.lang.Object[r13]     // Catch:{ NoSuchMethodException -> 0x0135, IllegalAccessException -> 0x0131, InvocationTargetException -> 0x012b }
            r2[r16] = r0     // Catch:{ NoSuchMethodException -> 0x0135, IllegalAccessException -> 0x0131, InvocationTargetException -> 0x012b }
            r4.invoke(r9, r2)     // Catch:{ NoSuchMethodException -> 0x0135, IllegalAccessException -> 0x0131, InvocationTargetException -> 0x012b }
            goto L_0x0108
        L_0x012b:
            r0 = move-exception
        L_0x012c:
            r20 = r6
        L_0x012e:
            r6 = 0
            goto L_0x0239
        L_0x0131:
            r0 = move-exception
        L_0x0132:
            r20 = r6
            goto L_0x012e
        L_0x0135:
            r0 = move-exception
        L_0x0136:
            r20 = r6
        L_0x0138:
            r6 = 0
            goto L_0x024c
        L_0x013b:
            r19 = r4
            r2 = 1
            java.lang.Class[] r4 = new java.lang.Class[r2]     // Catch:{ NoSuchMethodException -> 0x0164, IllegalAccessException -> 0x0162, InvocationTargetException -> 0x0160 }
            java.lang.Class r2 = java.lang.Float.TYPE     // Catch:{ NoSuchMethodException -> 0x0164, IllegalAccessException -> 0x0162, InvocationTargetException -> 0x0160 }
            r13 = 0
            r4[r13] = r2     // Catch:{ NoSuchMethodException -> 0x0164, IllegalAccessException -> 0x0162, InvocationTargetException -> 0x0160 }
            java.lang.reflect.Method r2 = r7.getMethod(r1, r4)     // Catch:{ NoSuchMethodException -> 0x0135, IllegalAccessException -> 0x0131, InvocationTargetException -> 0x012b }
            float r0 = r0.f2595d     // Catch:{ NoSuchMethodException -> 0x0135, IllegalAccessException -> 0x0131, InvocationTargetException -> 0x012b }
            java.lang.Float r0 = java.lang.Float.valueOf(r0)     // Catch:{ NoSuchMethodException -> 0x0135, IllegalAccessException -> 0x0131, InvocationTargetException -> 0x012b }
            r20 = r6
            r4 = 1
            java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            r6[r13] = r0     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            r2.invoke(r9, r6)     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            goto L_0x010a
        L_0x015a:
            r0 = move-exception
            goto L_0x012e
        L_0x015c:
            r0 = move-exception
            goto L_0x012e
        L_0x015e:
            r0 = move-exception
            goto L_0x0138
        L_0x0160:
            r0 = move-exception
            goto L_0x012c
        L_0x0162:
            r0 = move-exception
            goto L_0x0132
        L_0x0164:
            r0 = move-exception
            goto L_0x0136
        L_0x0166:
            r19 = r4
            r20 = r6
            r2 = 1
            java.lang.Class[] r4 = new java.lang.Class[r2]     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            java.lang.Class r2 = java.lang.Boolean.TYPE     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            r6 = 0
            r4[r6] = r2     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            java.lang.reflect.Method r2 = r7.getMethod(r1, r4)     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            boolean r0 = r0.f2597f     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            r4 = 1
            java.lang.Object[] r13 = new java.lang.Object[r4]     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            r13[r6] = r0     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            r2.invoke(r9, r13)     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            goto L_0x010a
        L_0x0185:
            r19 = r4
            r20 = r6
            r2 = 1
            java.lang.Class[] r4 = new java.lang.Class[r2]     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            java.lang.Class<java.lang.CharSequence> r6 = java.lang.CharSequence.class
            r13 = 0
            r4[r13] = r6     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            java.lang.reflect.Method r4 = r7.getMethod(r1, r4)     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            java.lang.String r0 = r0.f2596e     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            java.lang.Object[] r6 = new java.lang.Object[r2]     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            r6[r13] = r0     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            r4.invoke(r9, r6)     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            goto L_0x010a
        L_0x01a0:
            r19 = r4
            r20 = r6
            r2 = 1
            java.lang.Class[] r4 = new java.lang.Class[r2]     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            java.lang.Class<android.graphics.drawable.Drawable> r2 = android.graphics.drawable.Drawable.class
            r6 = 0
            r4[r6] = r2     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            java.lang.reflect.Method r2 = r7.getMethod(r1, r4)     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            android.graphics.drawable.ColorDrawable r4 = new android.graphics.drawable.ColorDrawable     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            r4.<init>()     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            int r0 = r0.g     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            r4.setColor(r0)     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            r6 = 1
            java.lang.Object[] r0 = new java.lang.Object[r6]     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            r6 = 0
            r0[r6] = r4     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            r2.invoke(r9, r0)     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            goto L_0x010a
        L_0x01c5:
            r19 = r4
            r20 = r6
            r2 = 1
            java.lang.Class[] r4 = new java.lang.Class[r2]     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            r6 = 0
            r4[r6] = r2     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            java.lang.reflect.Method r2 = r7.getMethod(r1, r4)     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            int r0 = r0.g     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            r4 = 1
            java.lang.Object[] r13 = new java.lang.Object[r4]     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            r13[r6] = r0     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            r2.invoke(r9, r13)     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            goto L_0x010a
        L_0x01e5:
            r19 = r4
            r20 = r6
            r2 = 1
            java.lang.Class[] r4 = new java.lang.Class[r2]     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            java.lang.Class r2 = java.lang.Float.TYPE     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            r6 = 0
            r4[r6] = r2     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            java.lang.reflect.Method r2 = r7.getMethod(r1, r4)     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            float r0 = r0.f2595d     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            java.lang.Float r0 = java.lang.Float.valueOf(r0)     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            r4 = 1
            java.lang.Object[] r13 = new java.lang.Object[r4]     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            r13[r6] = r0     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            r2.invoke(r9, r13)     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            goto L_0x010a
        L_0x0205:
            r19 = r4
            r20 = r6
            r2 = 1
            java.lang.Class[] r4 = new java.lang.Class[r2]     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ NoSuchMethodException -> 0x015e, IllegalAccessException -> 0x015c, InvocationTargetException -> 0x015a }
            r6 = 0
            r4[r6] = r2     // Catch:{ NoSuchMethodException -> 0x0228, IllegalAccessException -> 0x0226, InvocationTargetException -> 0x0224 }
            java.lang.reflect.Method r2 = r7.getMethod(r1, r4)     // Catch:{ NoSuchMethodException -> 0x0228, IllegalAccessException -> 0x0226, InvocationTargetException -> 0x0224 }
            int r0 = r0.f2594c     // Catch:{ NoSuchMethodException -> 0x0228, IllegalAccessException -> 0x0226, InvocationTargetException -> 0x0224 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ NoSuchMethodException -> 0x0228, IllegalAccessException -> 0x0226, InvocationTargetException -> 0x0224 }
            r4 = 1
            java.lang.Object[] r13 = new java.lang.Object[r4]     // Catch:{ NoSuchMethodException -> 0x0228, IllegalAccessException -> 0x0226, InvocationTargetException -> 0x0224 }
            r13[r6] = r0     // Catch:{ NoSuchMethodException -> 0x0228, IllegalAccessException -> 0x0226, InvocationTargetException -> 0x0224 }
            r2.invoke(r9, r13)     // Catch:{ NoSuchMethodException -> 0x0228, IllegalAccessException -> 0x0226, InvocationTargetException -> 0x0224 }
            goto L_0x0265
        L_0x0224:
            r0 = move-exception
            goto L_0x0239
        L_0x0226:
            r0 = move-exception
            goto L_0x0239
        L_0x0228:
            r0 = move-exception
            goto L_0x024c
        L_0x022a:
            r0 = move-exception
            r19 = r4
            goto L_0x012c
        L_0x022f:
            r0 = move-exception
            r19 = r4
            goto L_0x0132
        L_0x0234:
            r0 = move-exception
            r19 = r4
            goto L_0x0136
        L_0x0239:
            java.lang.StringBuilder r1 = A.a.t(r15, r3, r14)
            java.lang.String r2 = r7.getName()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
        L_0x0248:
            android.util.Log.e(r12, r1, r0)
            goto L_0x0265
        L_0x024c:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r7.getName()
            r2.append(r3)
            java.lang.String r3 = " must have a method "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            goto L_0x0248
        L_0x0265:
            r1 = r21
            r2 = r22
            r13 = r18
            r4 = r19
            r6 = r20
            r3 = 1
            goto L_0x00db
        L_0x0272:
            r19 = r4
            r20 = r6
            r6 = 0
            r9.setLayoutParams(r11)
            androidx.constraintlayout.widget.o r0 = r10.f2703b
            int r1 = r0.f2782b
            if (r1 != 0) goto L_0x0285
            int r1 = r0.f2781a
            r9.setVisibility(r1)
        L_0x0285:
            float r0 = r0.f2783c
            r9.setAlpha(r0)
            androidx.constraintlayout.widget.p r0 = r10.f2706e
            float r1 = r0.f2785a
            r9.setRotation(r1)
            float r1 = r0.f2786b
            r9.setRotationX(r1)
            float r1 = r0.f2787c
            r9.setRotationY(r1)
            float r1 = r0.f2788d
            r9.setScaleX(r1)
            float r1 = r0.f2789e
            r9.setScaleY(r1)
            int r1 = r0.f2791h
            r2 = -1
            if (r1 == r2) goto L_0x02f9
            android.view.ViewParent r1 = r9.getParent()
            android.view.View r1 = (android.view.View) r1
            int r2 = r0.f2791h
            android.view.View r1 = r1.findViewById(r2)
            if (r1 == 0) goto L_0x0313
            int r2 = r1.getTop()
            int r3 = r1.getBottom()
            int r3 = r3 + r2
            float r2 = (float) r3
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r3
            int r4 = r1.getLeft()
            int r1 = r1.getRight()
            int r1 = r1 + r4
            float r1 = (float) r1
            float r1 = r1 / r3
            int r3 = r9.getRight()
            int r4 = r9.getLeft()
            int r3 = r3 - r4
            if (r3 <= 0) goto L_0x0313
            int r3 = r9.getBottom()
            int r4 = r9.getTop()
            int r3 = r3 - r4
            if (r3 <= 0) goto L_0x0313
            int r3 = r9.getLeft()
            float r3 = (float) r3
            float r1 = r1 - r3
            int r3 = r9.getTop()
            float r3 = (float) r3
            float r2 = r2 - r3
            r9.setPivotX(r1)
            r9.setPivotY(r2)
            goto L_0x0313
        L_0x02f9:
            float r1 = r0.f2790f
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0306
            float r1 = r0.f2790f
            r9.setPivotX(r1)
        L_0x0306:
            float r1 = r0.g
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0313
            float r1 = r0.g
            r9.setPivotY(r1)
        L_0x0313:
            float r1 = r0.f2792i
            r9.setTranslationX(r1)
            float r1 = r0.f2793j
            r9.setTranslationY(r1)
            float r1 = r0.f2794k
            r9.setTranslationZ(r1)
            boolean r1 = r0.f2795l
            if (r1 == 0) goto L_0x032b
            float r0 = r0.f2796m
            r9.setElevation(r0)
        L_0x032b:
            r1 = 1
            goto L_0x0344
        L_0x032d:
            r19 = r4
            r20 = r6
            r6 = 0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "WARNING NO CONSTRAINTS for view "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            android.util.Log.v(r11, r0)
            goto L_0x032b
        L_0x0344:
            int r8 = r8 + r1
            r2 = r22
            r3 = r1
            r4 = r19
            r6 = r20
            r1 = r21
            goto L_0x0015
        L_0x0350:
            r19 = r4
            r20 = r6
            r6 = 0
            java.util.Iterator r0 = r5.iterator()
        L_0x0359:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x03f2
            java.lang.Object r1 = r0.next()
            java.lang.Integer r1 = (java.lang.Integer) r1
            r2 = r20
            java.lang.Object r3 = r2.get(r1)
            androidx.constraintlayout.widget.l r3 = (androidx.constraintlayout.widget.l) r3
            if (r3 != 0) goto L_0x0372
        L_0x036f:
            r20 = r2
            goto L_0x0359
        L_0x0372:
            androidx.constraintlayout.widget.m r4 = r3.f2705d
            int r5 = r4.f2747h0
            r7 = 1
            if (r5 != r7) goto L_0x03d0
            androidx.constraintlayout.widget.a r5 = new androidx.constraintlayout.widget.a
            android.content.Context r7 = r22.getContext()
            r5.<init>(r7)
            r8 = 32
            int[] r8 = new int[r8]
            r5.f2598c = r8
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            r5.f2603o = r8
            r5.f2600f = r7
            r7 = 0
            r5.g(r7)
            r7 = 8
            r5.setVisibility(r7)
            int r7 = r1.intValue()
            r5.setId(r7)
            int[] r7 = r4.f2749i0
            if (r7 == 0) goto L_0x03a9
            r5.setReferencedIds(r7)
            goto L_0x03b6
        L_0x03a9:
            java.lang.String r7 = r4.f2751j0
            if (r7 == 0) goto L_0x03b6
            int[] r7 = c(r5, r7)
            r4.f2749i0 = r7
            r5.setReferencedIds(r7)
        L_0x03b6:
            int r7 = r4.f2744f0
            r5.setType(r7)
            int r7 = r4.f2745g0
            r5.setMargin(r7)
            androidx.constraintlayout.widget.e r7 = r22.generateDefaultLayoutParams()
            r5.i()
            r3.a(r7)
            r8 = r22
            r8.addView(r5, r7)
            goto L_0x03d2
        L_0x03d0:
            r8 = r22
        L_0x03d2:
            boolean r4 = r4.f2733a
            if (r4 == 0) goto L_0x036f
            androidx.constraintlayout.widget.s r4 = new androidx.constraintlayout.widget.s
            android.content.Context r5 = r22.getContext()
            r4.<init>(r5)
            int r1 = r1.intValue()
            r4.setId(r1)
            androidx.constraintlayout.widget.e r1 = r22.generateDefaultLayoutParams()
            r3.a(r1)
            r8.addView(r4, r1)
            goto L_0x036f
        L_0x03f2:
            r8 = r22
            r7 = r6
            r1 = r19
        L_0x03f7:
            if (r7 >= r1) goto L_0x0409
            android.view.View r0 = r8.getChildAt(r7)
            boolean r2 = r0 instanceof androidx.constraintlayout.widget.c
            if (r2 == 0) goto L_0x0406
            androidx.constraintlayout.widget.c r0 = (androidx.constraintlayout.widget.c) r0
            r0.e(r8)
        L_0x0406:
            r2 = 1
            int r7 = r7 + r2
            goto L_0x03f7
        L_0x0409:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.q.a(androidx.constraintlayout.widget.ConstraintLayout):void");
    }

    public final void b(ConstraintLayout constraintLayout) {
        HashMap hashMap;
        int i2;
        String str;
        b bVar;
        q qVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap hashMap2 = qVar.f2802c;
        hashMap2.clear();
        int i3 = 0;
        while (i3 < childCount) {
            View childAt = constraintLayout.getChildAt(i3);
            e eVar = (e) childAt.getLayoutParams();
            int id = childAt.getId();
            if (!qVar.f2801b || id != -1) {
                if (!hashMap2.containsKey(Integer.valueOf(id))) {
                    hashMap2.put(Integer.valueOf(id), new l());
                }
                l lVar = (l) hashMap2.get(Integer.valueOf(id));
                if (lVar == null) {
                    i2 = childCount;
                    hashMap = hashMap2;
                } else {
                    HashMap hashMap3 = qVar.f2800a;
                    HashMap hashMap4 = new HashMap();
                    Class<?> cls = childAt.getClass();
                    for (String str2 : hashMap3.keySet()) {
                        b bVar2 = (b) hashMap3.get(str2);
                        int i4 = childCount;
                        try {
                            if (str2.equals("BackgroundColor")) {
                                hashMap = hashMap2;
                                try {
                                    bVar = new b(bVar2, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor()));
                                } catch (NoSuchMethodException e2) {
                                    e = e2;
                                    str = cls.getName() + " must have a method " + str2;
                                    Log.e("TransitionLayout", str, e);
                                    childCount = i4;
                                    hashMap2 = hashMap;
                                } catch (IllegalAccessException e3) {
                                    e = e3;
                                    StringBuilder t2 = a.t(" Custom Attribute \"", str2, "\" not found on ");
                                    t2.append(cls.getName());
                                    str = t2.toString();
                                    Log.e("TransitionLayout", str, e);
                                    childCount = i4;
                                    hashMap2 = hashMap;
                                } catch (InvocationTargetException e4) {
                                    e = e4;
                                    StringBuilder t22 = a.t(" Custom Attribute \"", str2, "\" not found on ");
                                    t22.append(cls.getName());
                                    str = t22.toString();
                                    Log.e("TransitionLayout", str, e);
                                    childCount = i4;
                                    hashMap2 = hashMap;
                                }
                            } else {
                                hashMap = hashMap2;
                                bVar = new b(bVar2, cls.getMethod("getMap" + str2, (Class[]) null).invoke(childAt, (Object[]) null));
                            }
                            hashMap4.put(str2, bVar);
                        } catch (NoSuchMethodException e5) {
                            e = e5;
                            hashMap = hashMap2;
                            str = cls.getName() + " must have a method " + str2;
                            Log.e("TransitionLayout", str, e);
                            childCount = i4;
                            hashMap2 = hashMap;
                        } catch (IllegalAccessException e6) {
                            e = e6;
                            hashMap = hashMap2;
                            StringBuilder t222 = a.t(" Custom Attribute \"", str2, "\" not found on ");
                            t222.append(cls.getName());
                            str = t222.toString();
                            Log.e("TransitionLayout", str, e);
                            childCount = i4;
                            hashMap2 = hashMap;
                        } catch (InvocationTargetException e7) {
                            e = e7;
                            hashMap = hashMap2;
                            StringBuilder t2222 = a.t(" Custom Attribute \"", str2, "\" not found on ");
                            t2222.append(cls.getName());
                            str = t2222.toString();
                            Log.e("TransitionLayout", str, e);
                            childCount = i4;
                            hashMap2 = hashMap;
                        }
                        childCount = i4;
                        hashMap2 = hashMap;
                    }
                    i2 = childCount;
                    hashMap = hashMap2;
                    lVar.f2707f = hashMap4;
                    lVar.f2702a = id;
                    int i5 = eVar.f2637e;
                    m mVar = lVar.f2705d;
                    mVar.f2746h = i5;
                    mVar.f2748i = eVar.f2639f;
                    mVar.f2750j = eVar.g;
                    mVar.f2752k = eVar.f2642h;
                    mVar.f2754l = eVar.f2644i;
                    mVar.f2756m = eVar.f2646j;
                    mVar.n = eVar.f2648k;
                    mVar.f2759o = eVar.f2650l;
                    mVar.f2761p = eVar.f2652m;
                    mVar.f2762q = eVar.n;
                    mVar.f2763r = eVar.f2655o;
                    mVar.f2764s = eVar.f2661s;
                    mVar.f2765t = eVar.f2662t;
                    mVar.f2766u = eVar.f2663u;
                    mVar.f2767v = eVar.f2664v;
                    mVar.f2768w = eVar.f2609E;
                    mVar.f2769x = eVar.F;
                    mVar.f2770y = eVar.f2610G;
                    mVar.f2771z = eVar.f2657p;
                    mVar.f2709A = eVar.f2659q;
                    mVar.f2710B = eVar.f2660r;
                    mVar.f2711C = eVar.f2622T;
                    mVar.f2712D = eVar.f2623U;
                    mVar.f2713E = eVar.f2624V;
                    mVar.f2743f = eVar.f2633c;
                    mVar.f2739d = eVar.f2629a;
                    mVar.f2741e = eVar.f2631b;
                    mVar.f2735b = eVar.width;
                    mVar.f2737c = eVar.height;
                    mVar.F = eVar.leftMargin;
                    mVar.f2714G = eVar.rightMargin;
                    mVar.f2715H = eVar.topMargin;
                    mVar.f2716I = eVar.bottomMargin;
                    mVar.f2719L = eVar.f2608D;
                    mVar.f2726T = eVar.f2612I;
                    mVar.f2727U = eVar.f2611H;
                    mVar.f2729W = eVar.f2614K;
                    mVar.f2728V = eVar.f2613J;
                    mVar.f2755l0 = eVar.f2625W;
                    mVar.f2757m0 = eVar.f2626X;
                    mVar.f2730X = eVar.f2615L;
                    mVar.f2731Y = eVar.f2616M;
                    mVar.f2732Z = eVar.f2619P;
                    mVar.f2734a0 = eVar.f2620Q;
                    mVar.f2736b0 = eVar.f2617N;
                    mVar.f2738c0 = eVar.f2618O;
                    mVar.f2740d0 = eVar.f2621R;
                    mVar.f2742e0 = eVar.S;
                    mVar.f2753k0 = eVar.f2627Y;
                    mVar.f2721N = eVar.f2666x;
                    mVar.f2723P = eVar.f2668z;
                    mVar.f2720M = eVar.f2665w;
                    mVar.f2722O = eVar.f2667y;
                    mVar.f2725R = eVar.f2605A;
                    mVar.f2724Q = eVar.f2606B;
                    mVar.S = eVar.f2607C;
                    mVar.f2760o0 = eVar.f2628Z;
                    mVar.f2717J = eVar.getMarginEnd();
                    mVar.f2718K = eVar.getMarginStart();
                    int visibility = childAt.getVisibility();
                    o oVar = lVar.f2703b;
                    oVar.f2781a = visibility;
                    oVar.f2783c = childAt.getAlpha();
                    float rotation = childAt.getRotation();
                    p pVar = lVar.f2706e;
                    pVar.f2785a = rotation;
                    pVar.f2786b = childAt.getRotationX();
                    pVar.f2787c = childAt.getRotationY();
                    pVar.f2788d = childAt.getScaleX();
                    pVar.f2789e = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (!(((double) pivotX) == 0.0d && ((double) pivotY) == 0.0d)) {
                        pVar.f2790f = pivotX;
                        pVar.g = pivotY;
                    }
                    pVar.f2792i = childAt.getTranslationX();
                    pVar.f2793j = childAt.getTranslationY();
                    pVar.f2794k = childAt.getTranslationZ();
                    if (pVar.f2795l) {
                        pVar.f2796m = childAt.getElevation();
                    }
                    if (childAt instanceof a) {
                        a aVar = (a) childAt;
                        mVar.f2758n0 = aVar.getAllowsGoneWidget();
                        mVar.f2749i0 = aVar.getReferencedIds();
                        mVar.f2744f0 = aVar.getType();
                        mVar.f2745g0 = aVar.getMargin();
                    }
                }
                i3++;
                qVar = this;
                childCount = i2;
                hashMap2 = hashMap;
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
    }

    public final void e(Context context, int i2) {
        StringBuilder sb;
        XmlResourceParser xml = context.getResources().getXml(i2);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    l d2 = d(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        d2.f2705d.f2733a = true;
                    }
                    this.f2802c.put(Integer.valueOf(d2.f2702a), d2);
                }
            }
        } catch (XmlPullParserException e2) {
            e = e2;
            sb = new StringBuilder("Error parsing resource: ");
            sb.append(i2);
            Log.e("ConstraintSet", sb.toString(), e);
        } catch (IOException e3) {
            e = e3;
            sb = new StringBuilder("Error parsing resource: ");
            sb.append(i2);
            Log.e("ConstraintSet", sb.toString(), e);
        }
    }
}
