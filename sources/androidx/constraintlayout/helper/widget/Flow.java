package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.u;
import androidx.constraintlayout.widget.w;
import java.util.ArrayList;
import java.util.HashMap;
import u.d;
import u.g;
import u.i;

public class Flow extends w {

    /* renamed from: r  reason: collision with root package name */
    public g f2588r;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2598c = new int[32];
        this.f2603o = new HashMap();
        this.f2600f = context;
        g(attributeSet);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [u.i, u.g] */
    /* JADX WARNING: type inference failed for: r2v0, types: [java.lang.Object, v.b] */
    public final void g(AttributeSet attributeSet) {
        super.g(attributeSet);
        ? iVar = new i();
        iVar.f5662s0 = 0;
        iVar.f5663t0 = 0;
        iVar.f5664u0 = 0;
        iVar.f5665v0 = 0;
        iVar.f5666w0 = 0;
        iVar.f5667x0 = 0;
        iVar.f5668y0 = false;
        iVar.f5669z0 = 0;
        iVar.f5635A0 = 0;
        iVar.f5636B0 = new Object();
        iVar.f5637C0 = null;
        iVar.f5638D0 = -1;
        iVar.f5639E0 = -1;
        iVar.f5640F0 = -1;
        iVar.f5641G0 = -1;
        iVar.f5642H0 = -1;
        iVar.f5643I0 = -1;
        iVar.f5644J0 = 0.5f;
        iVar.f5645K0 = 0.5f;
        iVar.L0 = 0.5f;
        iVar.f5646M0 = 0.5f;
        iVar.f5647N0 = 0.5f;
        iVar.f5648O0 = 0.5f;
        iVar.f5649P0 = 0;
        iVar.f5650Q0 = 0;
        iVar.f5651R0 = 2;
        iVar.f5652S0 = 2;
        iVar.f5653T0 = 0;
        iVar.f5654U0 = -1;
        iVar.f5655V0 = 0;
        iVar.f5656W0 = new ArrayList();
        iVar.f5657X0 = null;
        iVar.f5658Y0 = null;
        iVar.f5659Z0 = null;
        iVar.f5661b1 = 0;
        this.f2588r = iVar;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, u.f2805b);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 0) {
                    this.f2588r.f5655V0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 1) {
                    g gVar = this.f2588r;
                    int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                    gVar.f5662s0 = dimensionPixelSize;
                    gVar.f5663t0 = dimensionPixelSize;
                    gVar.f5664u0 = dimensionPixelSize;
                    gVar.f5665v0 = dimensionPixelSize;
                } else if (index == 18) {
                    g gVar2 = this.f2588r;
                    int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                    gVar2.f5664u0 = dimensionPixelSize2;
                    gVar2.f5666w0 = dimensionPixelSize2;
                    gVar2.f5667x0 = dimensionPixelSize2;
                } else if (index == 19) {
                    this.f2588r.f5665v0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 2) {
                    this.f2588r.f5666w0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    this.f2588r.f5662s0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 4) {
                    this.f2588r.f5667x0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    this.f2588r.f5663t0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 54) {
                    this.f2588r.f5653T0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 44) {
                    this.f2588r.f5638D0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 53) {
                    this.f2588r.f5639E0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 38) {
                    this.f2588r.f5640F0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 46) {
                    this.f2588r.f5642H0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 40) {
                    this.f2588r.f5641G0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 48) {
                    this.f2588r.f5643I0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 42) {
                    this.f2588r.f5644J0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 37) {
                    this.f2588r.L0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 45) {
                    this.f2588r.f5647N0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 39) {
                    this.f2588r.f5646M0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 47) {
                    this.f2588r.f5648O0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 51) {
                    this.f2588r.f5645K0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 41) {
                    this.f2588r.f5651R0 = obtainStyledAttributes.getInt(index, 2);
                } else if (index == 50) {
                    this.f2588r.f5652S0 = obtainStyledAttributes.getInt(index, 2);
                } else if (index == 43) {
                    this.f2588r.f5649P0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 52) {
                    this.f2588r.f5650Q0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 49) {
                    this.f2588r.f5654U0 = obtainStyledAttributes.getInt(index, -1);
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.g = this.f2588r;
        i();
    }

    public final void h(d dVar, boolean z2) {
        g gVar = this.f2588r;
        int i2 = gVar.f5664u0;
        if (i2 <= 0 && gVar.f5665v0 <= 0) {
            return;
        }
        if (z2) {
            gVar.f5666w0 = gVar.f5665v0;
            gVar.f5667x0 = i2;
            return;
        }
        gVar.f5666w0 = i2;
        gVar.f5667x0 = gVar.f5665v0;
    }

    public final void j(g gVar, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (gVar != null) {
            gVar.V(mode, size, mode2, size2);
            setMeasuredDimension(gVar.f5669z0, gVar.f5635A0);
            return;
        }
        setMeasuredDimension(0, 0);
    }

    public final void onMeasure(int i2, int i3) {
        j(this.f2588r, i2, i3);
    }

    public void setFirstHorizontalBias(float f2) {
        this.f2588r.L0 = f2;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i2) {
        this.f2588r.f5640F0 = i2;
        requestLayout();
    }

    public void setFirstVerticalBias(float f2) {
        this.f2588r.f5646M0 = f2;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i2) {
        this.f2588r.f5641G0 = i2;
        requestLayout();
    }

    public void setHorizontalAlign(int i2) {
        this.f2588r.f5651R0 = i2;
        requestLayout();
    }

    public void setHorizontalBias(float f2) {
        this.f2588r.f5644J0 = f2;
        requestLayout();
    }

    public void setHorizontalGap(int i2) {
        this.f2588r.f5649P0 = i2;
        requestLayout();
    }

    public void setHorizontalStyle(int i2) {
        this.f2588r.f5638D0 = i2;
        requestLayout();
    }

    public void setLastHorizontalBias(float f2) {
        this.f2588r.f5647N0 = f2;
        requestLayout();
    }

    public void setLastHorizontalStyle(int i2) {
        this.f2588r.f5642H0 = i2;
        requestLayout();
    }

    public void setLastVerticalBias(float f2) {
        this.f2588r.f5648O0 = f2;
        requestLayout();
    }

    public void setLastVerticalStyle(int i2) {
        this.f2588r.f5643I0 = i2;
        requestLayout();
    }

    public void setMaxElementsWrap(int i2) {
        this.f2588r.f5654U0 = i2;
        requestLayout();
    }

    public void setOrientation(int i2) {
        this.f2588r.f5655V0 = i2;
        requestLayout();
    }

    public void setPadding(int i2) {
        g gVar = this.f2588r;
        gVar.f5662s0 = i2;
        gVar.f5663t0 = i2;
        gVar.f5664u0 = i2;
        gVar.f5665v0 = i2;
        requestLayout();
    }

    public void setPaddingBottom(int i2) {
        this.f2588r.f5663t0 = i2;
        requestLayout();
    }

    public void setPaddingLeft(int i2) {
        this.f2588r.f5666w0 = i2;
        requestLayout();
    }

    public void setPaddingRight(int i2) {
        this.f2588r.f5667x0 = i2;
        requestLayout();
    }

    public void setPaddingTop(int i2) {
        this.f2588r.f5662s0 = i2;
        requestLayout();
    }

    public void setVerticalAlign(int i2) {
        this.f2588r.f5652S0 = i2;
        requestLayout();
    }

    public void setVerticalBias(float f2) {
        this.f2588r.f5645K0 = f2;
        requestLayout();
    }

    public void setVerticalGap(int i2) {
        this.f2588r.f5650Q0 = i2;
        requestLayout();
    }

    public void setVerticalStyle(int i2) {
        this.f2588r.f5639E0 = i2;
        requestLayout();
    }

    public void setWrapMode(int i2) {
        this.f2588r.f5653T0 = i2;
        requestLayout();
    }
}
