package H0;

import C0.m;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;

/* renamed from: H0.e  reason: case insensitive filesystem */
public final class C0012e extends View {

    /* renamed from: c  reason: collision with root package name */
    public final C0003b f827c;

    /* renamed from: d  reason: collision with root package name */
    public final C0009d[] f828d;

    /* renamed from: f  reason: collision with root package name */
    public final m f829f;
    public double g;

    /* renamed from: i  reason: collision with root package name */
    public String f830i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f831j = false;

    /* renamed from: o  reason: collision with root package name */
    public Canvas f832o;

    /* renamed from: p  reason: collision with root package name */
    public final m f833p;

    public C0012e(Context context, int i2) {
        super(context);
        this.f827c = new C0003b(context);
        this.f833p = new m(context);
        this.f829f = new m(1);
        this.f828d = new C0009d[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            this.f828d[i3] = new Object();
        }
        Paint paint = new Paint();
        m mVar = this.f829f;
        mVar.f145b = paint;
        paint.setStyle(Paint.Style.STROKE);
        C0003b bVar = this.f827c;
        int i4 = bVar.g;
        this.f833p.getClass();
        ((Paint) mVar.f145b).setStrokeWidth((float) i4);
        ((Paint) mVar.f145b).setColor(-16777216);
        ((Paint) mVar.f145b).setAntiAlias(true);
        Paint paint2 = new Paint();
        mVar.f146c = paint2;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        TextPaint textPaint = new TextPaint();
        mVar.f147d = textPaint;
        textPaint.setTextSize((float) bVar.f724i);
        ((TextPaint) mVar.f147d).setStyle(style);
        ((TextPaint) mVar.f147d).setAntiAlias(true);
        ((TextPaint) mVar.f147d).setColor(bVar.f734t);
    }

    public final void a(String str, float f2, float f3, double d2, TextPaint textPaint) {
        if (d2 > 0.0d) {
            this.f833p.getClass();
            String f4 = f(str, d2, textPaint);
            this.f832o.drawText(f4, f2 + ((float) ((d2 / 2.0d) - ((double) (((float) m.s0(str, textPaint)) / 2.0f)))), f3, textPaint);
        }
    }

    public final void b(String str, float f2, float f3, double d2, TextPaint textPaint) {
        C0003b bVar = this.f827c;
        int i2 = bVar.f722f;
        this.f833p.getClass();
        double d3 = d2 - ((double) i2);
        if (d3 > 0.0d) {
            this.f832o.drawText(f(str, d3, textPaint), f2 + ((float) bVar.f722f), f3, textPaint);
        }
    }

    public final double c(TextPaint textPaint) {
        C0009d[] dVarArr = this.f828d;
        String str = dVarArr[0].f811a;
        this.f833p.getClass();
        int s02 = m.s0(str, textPaint);
        for (int i2 = 1; i2 < dVarArr.length; i2++) {
            int s03 = m.s0(dVarArr[i2].f811a, textPaint);
            if (s03 > s02) {
                s02 = s03;
            }
        }
        return (double) (s02 + this.f827c.f722f);
    }

    public final double d() {
        double d2 = 0.0d;
        int i2 = 0;
        while (true) {
            C0009d[] dVarArr = this.f828d;
            if (i2 >= dVarArr.length) {
                break;
            }
            double d3 = dVarArr[i2].f815e;
            if (d2 < d3) {
                d2 = d3;
            }
            i2++;
        }
        boolean z2 = this.f831j;
        m mVar = this.f829f;
        C0003b bVar = this.f827c;
        m mVar2 = this.f833p;
        if (z2) {
            int i3 = bVar.f722f;
            mVar2.getClass();
            return c((TextPaint) mVar.f147d) + d2 + ((double) i3);
        }
        mVar2.getClass();
        return d2 + ((double) (m.r0("ABC", (TextPaint) mVar.f147d) * 2)) + ((double) bVar.f722f);
    }

    public final void e(String str, double d2, int i2) {
        this.g = d2;
        this.f830i = str;
        this.f831j = false;
        if (i2 != -1) {
            ((TextPaint) this.f829f.f147d).setTextSize((float) i2);
        }
    }

    public final String f(String str, double d2, TextPaint textPaint) {
        while (true) {
            this.f833p.getClass();
            if (((double) m.s0(str, textPaint)) <= d2 - ((double) (this.f827c.f722f * 2))) {
                return str;
            }
            str = str.substring(0, str.length() - 1);
        }
    }

    public final void onDraw(Canvas canvas) {
        int i2;
        boolean z2;
        super.onDraw(canvas);
        this.f832o = canvas;
        boolean z3 = this.f831j;
        m mVar = this.f829f;
        C0009d[] dVarArr = this.f828d;
        m mVar2 = this.f833p;
        C0003b bVar = this.f827c;
        if (z3) {
            double d2 = d();
            double d3 = this.g;
            int i3 = bVar.n;
            mVar2.getClass();
            double d4 = (d3 - ((double) i3)) - ((double) bVar.f730p);
            int r02 = m.r0(dVarArr[0].f812b, (TextPaint) mVar.f147d);
            int i4 = bVar.f722f;
            float f2 = (float) ((i4 * 2) + r02);
            int i5 = 0;
            float f3 = (float) bVar.f729o;
            while (true) {
                int length = dVarArr.length;
                int i6 = bVar.n;
                if (i5 < length) {
                    float f4 = (float) i6;
                    double d5 = d4 - d2;
                    double d6 = d2;
                    float f5 = f2;
                    int i7 = i5;
                    C0003b bVar2 = bVar;
                    int i8 = i4;
                    b(dVarArr[i5].f812b, f4, f3, d5, (TextPaint) mVar.f147d);
                    float f6 = (float) (((double) f4) + d5);
                    double d7 = d4;
                    float f7 = f3 + f5;
                    Rect rect = new Rect((int) f6, (int) f3, (int) (((double) f6) + dVarArr[i7].f815e), (int) f7);
                    ((Paint) mVar.f146c).setColor(dVarArr[i7].f817h);
                    this.f832o.drawRect(rect, (Paint) mVar.f146c);
                    this.f832o.drawRect(rect, (Paint) mVar.f145b);
                    C0009d dVar = dVarArr[i7];
                    String str = dVar.f814d;
                    if (str != null) {
                        float f8 = f6 + ((float) i8);
                        b(str, f8, f3, dVar.f815e / 2.0d, (TextPaint) mVar.f147d);
                        f6 = f8;
                    }
                    C0009d dVar2 = dVarArr[i7];
                    String str2 = dVar2.f813c;
                    if (str2 != null) {
                        double d8 = dVar2.f815e;
                        double d9 = d8 / 2.0d;
                        float f9 = f6 + ((float) ((d8 - ((double) i8)) - d9));
                        b(str2, f9, f3, d9, (TextPaint) mVar.f147d);
                        f6 = f9;
                    }
                    C0009d dVar3 = dVarArr[i7];
                    b(dVar3.f811a, (float) (dVar3.f815e + ((double) i8) + ((double) f6)), f3, c((TextPaint) mVar.f147d), (TextPaint) mVar.f147d);
                    i5 = i7 + 1;
                    i4 = i8;
                    f3 = f7;
                    f2 = f5;
                    d4 = d7;
                    d2 = d6;
                    bVar = bVar2;
                } else {
                    a(this.f830i, (float) i6, f3, d4, (TextPaint) mVar.f147d);
                    return;
                }
            }
        } else {
            C0003b bVar3 = bVar;
            double d10 = this.g;
            int i9 = bVar.n;
            mVar2.getClass();
            double length2 = ((d10 - ((double) i9)) - ((double) bVar.f730p)) / ((double) dVarArr.length);
            double d11 = d();
            int i10 = bVar.f722f;
            double r03 = (d11 - ((double) i10)) - ((double) ((float) m.r0(dVarArr[0].f812b, (TextPaint) mVar.f147d)));
            float f10 = 0.0f;
            int i11 = 0;
            while (true) {
                int length3 = dVarArr.length;
                int i12 = bVar.n;
                if (i11 < length3) {
                    C0009d dVar4 = dVarArr[i11];
                    double d12 = length2;
                    float f11 = (float) ((int) ((((double) bVar.f729o) + r03) - dVar4.f815e));
                    float f12 = (float) ((((double) i11) * d12) + ((double) i12));
                    String str3 = dVar4.f811a;
                    if (str3 == null || str3.isEmpty()) {
                        i2 = i11;
                    } else {
                        boolean isFakeBoldText = ((TextPaint) mVar.f147d).isFakeBoldText();
                        ((TextPaint) mVar.f147d).setFakeBoldText(true);
                        i2 = i11;
                        a(dVarArr[i11].f811a, f12, f11, d12, (TextPaint) mVar.f147d);
                        f11 += (float) (i10 * 5);
                        ((TextPaint) mVar.f147d).setFakeBoldText(isFakeBoldText);
                    }
                    Rect rect2 = new Rect((int) f12, (int) f11, (int) (((double) f12) + d12), (int) (((float) ((int) dVarArr[i2].f815e)) + f11));
                    ((Paint) mVar.f146c).setColor(dVarArr[i2].f817h);
                    this.f832o.drawRect(rect2, (Paint) mVar.f146c);
                    this.f832o.drawRect(rect2, (Paint) mVar.f145b);
                    String str4 = dVarArr[i2].f813c;
                    if (str4 == null || str4.isEmpty()) {
                        z2 = false;
                    } else {
                        ((TextPaint) mVar.f147d).setColor(dVarArr[i2].f816f);
                        z2 = false;
                        a(dVarArr[i2].f813c, f12, ((float) m.r0(dVarArr[0].f812b, (TextPaint) mVar.f147d)) + f11 + ((float) (i10 * 5)), d12, (TextPaint) mVar.f147d);
                        ((TextPaint) mVar.f147d).setColor(dVarArr[i2].g);
                    }
                    String str5 = dVarArr[i2].f814d;
                    if (str5 != null && !str5.isEmpty()) {
                        ((TextPaint) mVar.f147d).setColor(dVarArr[i2].f816f);
                        C0009d dVar5 = dVarArr[i2];
                        a(dVar5.f814d, f12, (((float) ((int) dVar5.f815e)) + f11) - ((float) i10), d12, (TextPaint) mVar.f147d);
                        ((TextPaint) mVar.f147d).setColor(dVarArr[i2].g);
                    }
                    float r04 = f11 + ((float) (i10 * 2)) + ((float) ((int) dVarArr[i2].f815e)) + ((float) m.r0("Jupiter", (TextPaint) mVar.f147d));
                    a(dVarArr[i2].f812b, f12, r04, d12, (TextPaint) mVar.f147d);
                    i11 = i2 + 1;
                    f10 = r04;
                    boolean z4 = z2;
                    length2 = d12;
                } else {
                    TextPaint textPaint = new TextPaint();
                    textPaint.setStyle(((TextPaint) mVar.f147d).getStyle());
                    textPaint.setColor(((TextPaint) mVar.f147d).getColor());
                    textPaint.setTextSize((float) bVar.f732r);
                    textPaint.setFakeBoldText(true);
                    textPaint.setTypeface(Typeface.SERIF);
                    float r05 = f10 + ((float) (i10 * 3)) + ((float) m.r0(this.f830i, textPaint));
                    a(this.f830i, (float) i12, r05, this.g, textPaint);
                    return;
                }
            }
        }
    }
}
