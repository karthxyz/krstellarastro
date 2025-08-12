package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import android.util.Xml;
import java.util.HashMap;
import s.f;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    public boolean f2592a = false;

    /* renamed from: b  reason: collision with root package name */
    public int f2593b;

    /* renamed from: c  reason: collision with root package name */
    public int f2594c;

    /* renamed from: d  reason: collision with root package name */
    public float f2595d;

    /* renamed from: e  reason: collision with root package name */
    public String f2596e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f2597f;
    public int g;

    public b(b bVar, Object obj) {
        bVar.getClass();
        this.f2593b = bVar.f2593b;
        b(obj);
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [androidx.constraintlayout.widget.b, java.lang.Object] */
    public static void a(Context context, XmlResourceParser xmlResourceParser, HashMap hashMap) {
        int resourceId;
        float dimension;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), u.f2807d);
        int indexCount = obtainStyledAttributes.getIndexCount();
        String str = null;
        int i2 = 0;
        boolean z2 = false;
        Object obj = null;
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = obtainStyledAttributes.getIndex(i3);
            int i4 = 1;
            if (index == 0) {
                str = obtainStyledAttributes.getString(index);
                if (str != null && str.length() > 0) {
                    str = Character.toUpperCase(str.charAt(0)) + str.substring(1);
                }
            } else if (index == 10) {
                str = obtainStyledAttributes.getString(index);
                z2 = true;
            } else if (index == 1) {
                obj = Boolean.valueOf(obtainStyledAttributes.getBoolean(index, false));
                i2 = 6;
            } else {
                int i5 = 3;
                if (index != 3) {
                    i5 = 4;
                    if (index != 2) {
                        if (index == 7) {
                            dimension = TypedValue.applyDimension(1, obtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics());
                        } else if (index == 4) {
                            dimension = obtainStyledAttributes.getDimension(index, 0.0f);
                        } else {
                            i5 = 5;
                            if (index == 5) {
                                obj = Float.valueOf(obtainStyledAttributes.getFloat(index, Float.NaN));
                                i2 = 2;
                            } else {
                                if (index == 6) {
                                    resourceId = obtainStyledAttributes.getInteger(index, -1);
                                } else if (index == 9) {
                                    obj = obtainStyledAttributes.getString(index);
                                    i2 = i5;
                                } else {
                                    i4 = 8;
                                    if (index == 8) {
                                        resourceId = obtainStyledAttributes.getResourceId(index, -1);
                                        if (resourceId == -1) {
                                            resourceId = obtainStyledAttributes.getInt(index, -1);
                                        }
                                    }
                                }
                                obj = Integer.valueOf(resourceId);
                                i2 = i4;
                            }
                        }
                        obj = Float.valueOf(dimension);
                        i2 = 7;
                    }
                }
                obj = Integer.valueOf(obtainStyledAttributes.getColor(index, 0));
                i2 = i5;
            }
        }
        if (!(str == null || obj == null)) {
            ? obj2 = new Object();
            obj2.f2593b = i2;
            obj2.f2592a = z2;
            obj2.b(obj);
            hashMap.put(str, obj2);
        }
        obtainStyledAttributes.recycle();
    }

    public final void b(Object obj) {
        switch (f.d(this.f2593b)) {
            case 0:
            case 7:
                this.f2594c = ((Integer) obj).intValue();
                return;
            case 1:
            case 6:
                this.f2595d = ((Float) obj).floatValue();
                return;
            case 2:
            case 3:
                this.g = ((Integer) obj).intValue();
                return;
            case 4:
                this.f2596e = (String) obj;
                return;
            case 5:
                this.f2597f = ((Boolean) obj).booleanValue();
                return;
            default:
                return;
        }
    }
}
