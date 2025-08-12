package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;
import java.util.HashMap;
import u.d;
import u.i;

public abstract class c extends View {

    /* renamed from: c  reason: collision with root package name */
    public int[] f2598c;

    /* renamed from: d  reason: collision with root package name */
    public int f2599d;

    /* renamed from: f  reason: collision with root package name */
    public Context f2600f;
    public i g;

    /* renamed from: i  reason: collision with root package name */
    public String f2601i;

    /* renamed from: j  reason: collision with root package name */
    public String f2602j;

    /* renamed from: o  reason: collision with root package name */
    public HashMap f2603o;

    public final void a(String str) {
        Context context;
        ConstraintLayout constraintLayout;
        if (str != null && str.length() != 0 && (context = this.f2600f) != null) {
            String trim = str.trim();
            if (getParent() instanceof ConstraintLayout) {
                constraintLayout = (ConstraintLayout) getParent();
            } else {
                constraintLayout = null;
            }
            int i2 = 0;
            if (isInEditMode() && constraintLayout != null) {
                Object designInformation = constraintLayout.getDesignInformation(0, trim);
                if (designInformation instanceof Integer) {
                    i2 = ((Integer) designInformation).intValue();
                }
            }
            if (i2 == 0 && constraintLayout != null) {
                i2 = f(constraintLayout, trim);
            }
            if (i2 == 0) {
                try {
                    i2 = t.class.getField(trim).getInt((Object) null);
                } catch (Exception unused) {
                }
            }
            if (i2 == 0) {
                i2 = context.getResources().getIdentifier(trim, "id", context.getPackageName());
            }
            if (i2 != 0) {
                this.f2603o.put(Integer.valueOf(i2), trim);
                b(i2);
                return;
            }
            Log.w("ConstraintHelper", "Could not find id of \"" + trim + "\"");
        }
    }

    public final void b(int i2) {
        if (i2 != getId()) {
            int i3 = this.f2599d + 1;
            int[] iArr = this.f2598c;
            if (i3 > iArr.length) {
                this.f2598c = Arrays.copyOf(iArr, iArr.length * 2);
            }
            int[] iArr2 = this.f2598c;
            int i4 = this.f2599d;
            iArr2[i4] = i2;
            this.f2599d = i4 + 1;
        }
    }

    public final void c(String str) {
        if (str != null && str.length() != 0 && this.f2600f != null) {
            String trim = str.trim();
            ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
            if (constraintLayout == null) {
                Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
                return;
            }
            int childCount = constraintLayout.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = constraintLayout.getChildAt(i2);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if ((layoutParams instanceof e) && trim.equals(((e) layoutParams).f2627Y)) {
                    if (childAt.getId() == -1) {
                        Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                    } else {
                        b(childAt.getId());
                    }
                }
            }
        }
    }

    public final void d(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i2 = 0; i2 < this.f2599d; i2++) {
            View viewById = constraintLayout.getViewById(this.f2598c[i2]);
            if (viewById != null) {
                viewById.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                }
            }
        }
    }

    public void e(ConstraintLayout constraintLayout) {
    }

    public final int f(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String str2;
        if (str == null || constraintLayout == null || (resources = this.f2600f.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = constraintLayout.getChildAt(i2);
            if (childAt.getId() != -1) {
                try {
                    str2 = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    str2 = null;
                }
                if (str.equals(str2)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    public void g(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, u.f2805b);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 35) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f2601i = string;
                    setIds(string);
                } else if (index == 36) {
                    String string2 = obtainStyledAttributes.getString(index);
                    this.f2602j = string2;
                    setReferenceTags(string2);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f2598c, this.f2599d);
    }

    public abstract void h(d dVar, boolean z2);

    public final void i() {
        if (this.g != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams instanceof e) {
                ((e) layoutParams).f2658p0 = this.g;
            }
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f2601i;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f2602j;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    public final void onDraw(Canvas canvas) {
    }

    public void onMeasure(int i2, int i3) {
        setMeasuredDimension(0, 0);
    }

    public void setIds(String str) {
        this.f2601i = str;
        if (str != null) {
            int i2 = 0;
            this.f2599d = 0;
            while (true) {
                int indexOf = str.indexOf(44, i2);
                if (indexOf == -1) {
                    a(str.substring(i2));
                    return;
                } else {
                    a(str.substring(i2, indexOf));
                    i2 = indexOf + 1;
                }
            }
        }
    }

    public void setReferenceTags(String str) {
        this.f2602j = str;
        if (str != null) {
            int i2 = 0;
            this.f2599d = 0;
            while (true) {
                int indexOf = str.indexOf(44, i2);
                if (indexOf == -1) {
                    c(str.substring(i2));
                    return;
                } else {
                    c(str.substring(i2, indexOf));
                    i2 = indexOf + 1;
                }
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f2601i = null;
        this.f2599d = 0;
        for (int b3 : iArr) {
            b(b3);
        }
    }

    public final void setTag(int i2, Object obj) {
        super.setTag(i2, obj);
        if (obj == null && this.f2601i == null) {
            b(i2);
        }
    }
}
