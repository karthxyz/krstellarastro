package androidx.vectordrawable.graphics.drawable;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
import p.C0379f;

public final class n extends o {

    /* renamed from: a  reason: collision with root package name */
    public final Matrix f3904a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f3905b;

    /* renamed from: c  reason: collision with root package name */
    public float f3906c;

    /* renamed from: d  reason: collision with root package name */
    public float f3907d;

    /* renamed from: e  reason: collision with root package name */
    public float f3908e;

    /* renamed from: f  reason: collision with root package name */
    public float f3909f;
    public float g;

    /* renamed from: h  reason: collision with root package name */
    public float f3910h;

    /* renamed from: i  reason: collision with root package name */
    public float f3911i;

    /* renamed from: j  reason: collision with root package name */
    public final Matrix f3912j;

    /* renamed from: k  reason: collision with root package name */
    public final int f3913k;

    /* renamed from: l  reason: collision with root package name */
    public String f3914l;

    public n() {
        this.f3904a = new Matrix();
        this.f3905b = new ArrayList();
        this.f3906c = 0.0f;
        this.f3907d = 0.0f;
        this.f3908e = 0.0f;
        this.f3909f = 1.0f;
        this.g = 1.0f;
        this.f3910h = 0.0f;
        this.f3911i = 0.0f;
        this.f3912j = new Matrix();
        this.f3914l = null;
    }

    public final boolean a() {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f3905b;
            if (i2 >= arrayList.size()) {
                return false;
            }
            if (((o) arrayList.get(i2)).a()) {
                return true;
            }
            i2++;
        }
    }

    public final boolean b(int[] iArr) {
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            ArrayList arrayList = this.f3905b;
            if (i2 >= arrayList.size()) {
                return z2;
            }
            z2 |= ((o) arrayList.get(i2)).b(iArr);
            i2++;
        }
    }

    public final void c() {
        Matrix matrix = this.f3912j;
        matrix.reset();
        matrix.postTranslate(-this.f3907d, -this.f3908e);
        matrix.postScale(this.f3909f, this.g);
        matrix.postRotate(this.f3906c, 0.0f, 0.0f);
        matrix.postTranslate(this.f3910h + this.f3907d, this.f3911i + this.f3908e);
    }

    public String getGroupName() {
        return this.f3914l;
    }

    public Matrix getLocalMatrix() {
        return this.f3912j;
    }

    public float getPivotX() {
        return this.f3907d;
    }

    public float getPivotY() {
        return this.f3908e;
    }

    public float getRotation() {
        return this.f3906c;
    }

    public float getScaleX() {
        return this.f3909f;
    }

    public float getScaleY() {
        return this.g;
    }

    public float getTranslateX() {
        return this.f3910h;
    }

    public float getTranslateY() {
        return this.f3911i;
    }

    public void setPivotX(float f2) {
        if (f2 != this.f3907d) {
            this.f3907d = f2;
            c();
        }
    }

    public void setPivotY(float f2) {
        if (f2 != this.f3908e) {
            this.f3908e = f2;
            c();
        }
    }

    public void setRotation(float f2) {
        if (f2 != this.f3906c) {
            this.f3906c = f2;
            c();
        }
    }

    public void setScaleX(float f2) {
        if (f2 != this.f3909f) {
            this.f3909f = f2;
            c();
        }
    }

    public void setScaleY(float f2) {
        if (f2 != this.g) {
            this.g = f2;
            c();
        }
    }

    public void setTranslateX(float f2) {
        if (f2 != this.f3910h) {
            this.f3910h = f2;
            c();
        }
    }

    public void setTranslateY(float f2) {
        if (f2 != this.f3911i) {
            this.f3911i = f2;
            c();
        }
    }

    /* JADX WARNING: type inference failed for: r4v6, types: [androidx.vectordrawable.graphics.drawable.p, androidx.vectordrawable.graphics.drawable.m] */
    public n(n nVar, C0379f fVar) {
        p pVar;
        this.f3904a = new Matrix();
        this.f3905b = new ArrayList();
        this.f3906c = 0.0f;
        this.f3907d = 0.0f;
        this.f3908e = 0.0f;
        this.f3909f = 1.0f;
        this.g = 1.0f;
        this.f3910h = 0.0f;
        this.f3911i = 0.0f;
        Matrix matrix = new Matrix();
        this.f3912j = matrix;
        this.f3914l = null;
        this.f3906c = nVar.f3906c;
        this.f3907d = nVar.f3907d;
        this.f3908e = nVar.f3908e;
        this.f3909f = nVar.f3909f;
        this.g = nVar.g;
        this.f3910h = nVar.f3910h;
        this.f3911i = nVar.f3911i;
        String str = nVar.f3914l;
        this.f3914l = str;
        this.f3913k = nVar.f3913k;
        if (str != null) {
            fVar.put(str, this);
        }
        matrix.set(nVar.f3912j);
        ArrayList arrayList = nVar.f3905b;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = arrayList.get(i2);
            if (obj instanceof n) {
                this.f3905b.add(new n((n) obj, fVar));
            } else {
                if (obj instanceof m) {
                    m mVar = (m) obj;
                    ? pVar2 = new p(mVar);
                    pVar2.f3896f = 0.0f;
                    pVar2.f3897h = 1.0f;
                    pVar2.f3898i = 1.0f;
                    pVar2.f3899j = 0.0f;
                    pVar2.f3900k = 1.0f;
                    pVar2.f3901l = 0.0f;
                    pVar2.f3902m = Paint.Cap.BUTT;
                    pVar2.n = Paint.Join.MITER;
                    pVar2.f3903o = 4.0f;
                    pVar2.f3895e = mVar.f3895e;
                    pVar2.f3896f = mVar.f3896f;
                    pVar2.f3897h = mVar.f3897h;
                    pVar2.g = mVar.g;
                    pVar2.f3917c = mVar.f3917c;
                    pVar2.f3898i = mVar.f3898i;
                    pVar2.f3899j = mVar.f3899j;
                    pVar2.f3900k = mVar.f3900k;
                    pVar2.f3901l = mVar.f3901l;
                    pVar2.f3902m = mVar.f3902m;
                    pVar2.n = mVar.n;
                    pVar2.f3903o = mVar.f3903o;
                    pVar = pVar2;
                } else if (obj instanceof l) {
                    pVar = new p((l) obj);
                } else {
                    throw new IllegalStateException("Unknown object in the tree!");
                }
                this.f3905b.add(pVar);
                String str2 = pVar.f3916b;
                if (str2 != null) {
                    fVar.put(str2, pVar);
                }
            }
        }
    }
}
