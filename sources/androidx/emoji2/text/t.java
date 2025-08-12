package androidx.emoji2.text;

import a.C0073a;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import java.lang.reflect.Array;
import java.util.ArrayList;

public final class t extends SpannableStringBuilder {

    /* renamed from: c  reason: collision with root package name */
    public final Class f3130c;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f3131d = new ArrayList();

    public t(Class cls, CharSequence charSequence) {
        super(charSequence);
        C0073a.g(cls, "watcherClass cannot be null");
        this.f3130c = cls;
    }

    public final void a() {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f3131d;
            if (i2 < arrayList.size()) {
                ((s) arrayList.get(i2)).f3129d.incrementAndGet();
                i2++;
            } else {
                return;
            }
        }
    }

    public final Editable append(char c3) {
        super.append(c3);
        return this;
    }

    public final void b() {
        e();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f3131d;
            if (i2 < arrayList.size()) {
                ((s) arrayList.get(i2)).onTextChanged(this, 0, length(), length());
                i2++;
            } else {
                return;
            }
        }
    }

    public final s c(Object obj) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f3131d;
            if (i2 >= arrayList.size()) {
                return null;
            }
            s sVar = (s) arrayList.get(i2);
            if (sVar.f3128c == obj) {
                return sVar;
            }
            i2++;
        }
    }

    public final boolean d(Object obj) {
        if (obj == null || this.f3130c != obj.getClass()) {
            return false;
        }
        return true;
    }

    public final Editable delete(int i2, int i3) {
        super.delete(i2, i3);
        return this;
    }

    public final void e() {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f3131d;
            if (i2 < arrayList.size()) {
                ((s) arrayList.get(i2)).f3129d.decrementAndGet();
                i2++;
            } else {
                return;
            }
        }
    }

    public final int getSpanEnd(Object obj) {
        s c3;
        if (d(obj) && (c3 = c(obj)) != null) {
            obj = c3;
        }
        return super.getSpanEnd(obj);
    }

    public final int getSpanFlags(Object obj) {
        s c3;
        if (d(obj) && (c3 = c(obj)) != null) {
            obj = c3;
        }
        return super.getSpanFlags(obj);
    }

    public final int getSpanStart(Object obj) {
        s c3;
        if (d(obj) && (c3 = c(obj)) != null) {
            obj = c3;
        }
        return super.getSpanStart(obj);
    }

    public final Object[] getSpans(int i2, int i3, Class cls) {
        if (this.f3130c != cls) {
            return super.getSpans(i2, i3, cls);
        }
        s[] sVarArr = (s[]) super.getSpans(i2, i3, s.class);
        Object[] objArr = (Object[]) Array.newInstance(cls, sVarArr.length);
        for (int i4 = 0; i4 < sVarArr.length; i4++) {
            objArr[i4] = sVarArr[i4].f3128c;
        }
        return objArr;
    }

    public final Editable insert(int i2, CharSequence charSequence) {
        super.insert(i2, charSequence);
        return this;
    }

    public final int nextSpanTransition(int i2, int i3, Class<s> cls) {
        if (cls == null || this.f3130c == cls) {
            cls = s.class;
        }
        return super.nextSpanTransition(i2, i3, cls);
    }

    public final void removeSpan(Object obj) {
        s sVar;
        if (d(obj)) {
            sVar = c(obj);
            if (sVar != null) {
                obj = sVar;
            }
        } else {
            sVar = null;
        }
        super.removeSpan(obj);
        if (sVar != null) {
            this.f3131d.remove(sVar);
        }
    }

    public final void setSpan(Object obj, int i2, int i3, int i4) {
        if (d(obj)) {
            s sVar = new s(obj);
            this.f3131d.add(sVar);
            obj = sVar;
        }
        super.setSpan(obj, i2, i3, i4);
    }

    public final CharSequence subSequence(int i2, int i3) {
        return new t(this.f3130c, this, i2, i3);
    }

    public t(Class cls, CharSequence charSequence, int i2, int i3) {
        super(charSequence, i2, i3);
        C0073a.g(cls, "watcherClass cannot be null");
        this.f3130c = cls;
    }

    public final Editable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    /* renamed from: delete  reason: collision with other method in class */
    public final SpannableStringBuilder m9delete(int i2, int i3) {
        super.delete(i2, i3);
        return this;
    }

    public final Editable insert(int i2, CharSequence charSequence, int i3, int i4) {
        super.insert(i2, charSequence, i3, i4);
        return this;
    }

    public final Editable append(CharSequence charSequence, int i2, int i3) {
        super.append(charSequence, i2, i3);
        return this;
    }

    /* renamed from: insert  reason: collision with other method in class */
    public final SpannableStringBuilder m10insert(int i2, CharSequence charSequence) {
        super.insert(i2, charSequence);
        return this;
    }

    public final SpannableStringBuilder replace(int i2, int i3, CharSequence charSequence) {
        a();
        super.replace(i2, i3, charSequence);
        e();
        return this;
    }

    /* renamed from: append  reason: collision with other method in class */
    public final SpannableStringBuilder m3append(char c3) {
        super.append(c3);
        return this;
    }

    /* renamed from: insert  reason: collision with other method in class */
    public final SpannableStringBuilder m11insert(int i2, CharSequence charSequence, int i3, int i4) {
        super.insert(i2, charSequence, i3, i4);
        return this;
    }

    public final SpannableStringBuilder replace(int i2, int i3, CharSequence charSequence, int i4, int i5) {
        a();
        super.replace(i2, i3, charSequence, i4, i5);
        e();
        return this;
    }

    /* renamed from: append  reason: collision with other method in class */
    public final SpannableStringBuilder m4append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    /* renamed from: append  reason: collision with other method in class */
    public final SpannableStringBuilder m5append(CharSequence charSequence, int i2, int i3) {
        super.append(charSequence, i2, i3);
        return this;
    }

    public final SpannableStringBuilder append(CharSequence charSequence, Object obj, int i2) {
        super.append(charSequence, obj, i2);
        return this;
    }

    /* renamed from: append  reason: collision with other method in class */
    public final Appendable m6append(char c3) {
        super.append(c3);
        return this;
    }

    /* renamed from: append  reason: collision with other method in class */
    public final Appendable m7append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    /* renamed from: append  reason: collision with other method in class */
    public final Appendable m8append(CharSequence charSequence, int i2, int i3) {
        super.append(charSequence, i2, i3);
        return this;
    }
}
