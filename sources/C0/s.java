package C0;

import H0.C0003b;
import K1.C0509a;
import T0.i;
import a.C0073a;
import android.content.Context;
import android.database.Cursor;
import android.support.v4.media.session.b;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.work.impl.WorkDatabase;
import f1.g;
import g0.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import o1.C0549d;
import o1.C0553h;

public final class s {

    /* renamed from: a  reason: collision with root package name */
    public Object f189a;

    /* renamed from: b  reason: collision with root package name */
    public Object f190b;

    public s(int i2) {
        switch (i2) {
            case 6:
                this.f189a = Collections.emptyList();
                this.f190b = Collections.emptyList();
                return;
            default:
                this.f189a = new SparseIntArray();
                this.f190b = new SparseIntArray();
                return;
        }
    }

    public static int C(int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            i4++;
            if (i4 == i3) {
                i5++;
                i4 = 0;
            } else if (i4 > i3) {
                i5++;
                i4 = 1;
            }
        }
        if (i4 + 1 > i3) {
            return i5 + 1;
        }
        return i5;
    }

    public double[] A(double[] dArr, int i2) {
        Objects.requireNonNull((C0003b) this.f189a);
        if (i2 == 0) {
            return dArr;
        }
        double[] dArr2 = new double[dArr.length];
        for (int i3 = 0; i3 < dArr.length; i3++) {
            double d2 = dArr[i3];
            int i4 = (int) (d2 / 30.0d);
            ((m) this.f190b).getClass();
            double I02 = m.I0(d2, 30);
            if (i2 == 1) {
                dArr2[i3] = g(I02, i4);
            } else if (i2 == 2) {
                dArr2[i3] = k(I02, i4);
            } else if (i2 == 3) {
                dArr2[i3] = m(I02, i4);
            } else if (i2 == 4) {
                dArr2[i3] = s(I02, i4);
            } else if (i2 == 5) {
                dArr2[i3] = v(I02, i4);
            } else if (i2 == 6) {
                dArr2[i3] = a(I02, i4);
            } else if (i2 == 7) {
                dArr2[i3] = d(I02, i4);
            } else if (i2 == 8) {
                dArr2[i3] = f(I02, i4);
            } else if (i2 == 9) {
                dArr2[i3] = h(I02, i4);
            } else if (i2 == 10) {
                dArr2[i3] = i(I02, i4);
            } else if (i2 == 11) {
                dArr2[i3] = j(I02, i4);
            } else if (i2 == 12) {
                dArr2[i3] = l(I02, i4);
            } else if (i2 == 13) {
                dArr2[i3] = n(I02, i4);
            } else if (i2 == 14) {
                dArr2[i3] = o(I02, i4);
            } else if (i2 == 15) {
                dArr2[i3] = r(I02, i4);
            } else if (i2 == 16) {
                dArr2[i3] = p(I02, i4);
            } else if (i2 == 17) {
                dArr2[i3] = q(I02, i4);
            } else if (i2 == 18) {
                dArr2[i3] = t(I02, i4);
            } else if (i2 == 19) {
                dArr2[i3] = c(I02, i4);
            } else if (i2 == 20) {
                dArr2[i3] = u(I02, i4);
            } else if (i2 == 21) {
                dArr2[i3] = b(I02, i4);
            } else if (i2 == 22) {
                dArr2[i3] = e(I02, i4);
            } else if (i2 == 23) {
                dArr2[i3] = w(I02, i4);
            }
        }
        return dArr2;
    }

    public int B(double d2) {
        C0003b bVar = (C0003b) this.f189a;
        Objects.requireNonNull(bVar);
        Objects.requireNonNull(bVar);
        Objects.requireNonNull(bVar);
        Objects.requireNonNull(bVar);
        Objects.requireNonNull(bVar);
        Objects.requireNonNull(bVar);
        int[] iArr = {0, 1, 2, 5, 7, 12};
        int i2 = 0;
        for (int i3 = 0; i3 < 6; i3++) {
            int z2 = (int) (z(d2, iArr[i3]) / 30.0d);
            Objects.requireNonNull(bVar);
            if (z2 != 1) {
                Objects.requireNonNull(bVar);
                if (z2 != 2) {
                    Objects.requireNonNull(bVar);
                    if (z2 != 3) {
                        Objects.requireNonNull(bVar);
                        if (z2 != 5) {
                            Objects.requireNonNull(bVar);
                            if (z2 != 6) {
                                Objects.requireNonNull(bVar);
                                if (z2 != 8) {
                                    Objects.requireNonNull(bVar);
                                    if (z2 != 11) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
            i2++;
        }
        return i2;
    }

    public ArrayList D(String str) {
        r b3 = r.b(1, "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
        b3.c(1, str);
        WorkDatabase workDatabase = (WorkDatabase) this.f189a;
        workDatabase.b();
        Cursor v2 = C0073a.v(workDatabase, b3);
        try {
            ArrayList arrayList = new ArrayList(v2.getCount());
            while (v2.moveToNext()) {
                arrayList.add(v2.getString(0));
            }
            return arrayList;
        } finally {
            v2.close();
            b3.release();
        }
    }

    public void E() {
        ((SparseIntArray) this.f189a).clear();
    }

    public void F(Set set) {
        ((C0553h) this.f190b).n(i.f1776a);
    }

    public double a(double d2, int i2) {
        ((m) this.f190b).getClass();
        return (m.I0(d2, 3) * 10.0d) + ((double) (m.J0((m.J0(i2, 2) * 8) + i2 + ((int) (d2 / 3.0d)), 12) * 30));
    }

    public double b(double d2, int i2) {
        double v2 = v(d2, i2);
        int i3 = (int) (v2 / 30.0d);
        ((m) this.f190b).getClass();
        return d(m.I0(v2, 30), i3);
    }

    public double c(double d2, int i2) {
        ((m) this.f190b).getClass();
        return (m.H0(d2, 2.727272727272727d) * 11.0d) + ((double) (m.J0(m.J0(0 - i2, 12) + ((int) (d2 / 2.727272727272727d)), 12) * 30));
    }

    public double d(double d2, int i2) {
        int i3 = i2 + ((int) (d2 / 2.5d));
        ((m) this.f190b).getClass();
        return (m.H0(d2, 2.5d) * 12.0d) + ((double) (m.J0(i3, 12) * 30));
    }

    public double e(double d2, int i2) {
        double d3 = d(d2, i2);
        int i3 = (int) (d3 / 30.0d);
        ((m) this.f190b).getClass();
        return d(m.I0(d3, 30), i3);
    }

    public double f(double d2, int i2) {
        ((m) this.f190b).getClass();
        return (m.H0(d2, 1.875d) * 16.0d) + ((double) (m.J0((m.J0(i2, 3) * 4) + ((int) (d2 / 1.875d)), 12) * 30));
    }

    public double g(double d2, int i2) {
        ((m) this.f190b).getClass();
        return (m.I0(d2, 15) * 2.0d) + ((double) (m.J0(4 - Math.abs(((int) (d2 / 15.0d)) - m.J0(i2, 2)), 12) * 30));
    }

    public double h(double d2, int i2) {
        ((m) this.f190b).getClass();
        return (m.H0(d2, 1.5d) * 20.0d) + ((double) (m.J0(m.J0(m.J0(i2, 3) * 8, 12) + ((int) (d2 / 1.5d)), 12) * 30));
    }

    public double i(double d2, int i2) {
        ((m) this.f190b).getClass();
        return (m.H0(d2, 1.25d) * 24.0d) + ((double) (m.J0((4 - m.J0(i2, 2)) + ((int) (d2 / 1.25d)), 12) * 30));
    }

    public double j(double d2, int i2) {
        ((m) this.f190b).getClass();
        return (m.H0(d2, 1.1111111111111112d) * 27.0d) + ((double) (m.J0((m.J0(i2, 4) * 3) + ((int) (d2 / 1.1111111111111112d)), 12) * 30));
    }

    public double k(double d2, int i2) {
        int i3 = (((int) (d2 / 10.0d)) * 4) + i2;
        ((m) this.f190b).getClass();
        return (m.I0(d2, 10) * 3.0d) + ((double) (m.J0(i3, 12) * 30));
    }

    public double l(double d2, int i2) {
        double d3 = d2;
        ((m) this.f190b).getClass();
        if (m.J0(i2, 2) == 0) {
            if (d3 < 5.0d) {
                return (m.I0(d3, 5) * 6.0d) + ((double) 0);
            } else if (d3 < 10.0d) {
                return (m.I0(d3, 5) * 6.0d) + ((double) 300);
            } else if (d3 < 18.0d) {
                return (m.I0(d3, 8) * 3.75d) + ((double) 240);
            } else if (d3 < 25.0d) {
                return (m.I0(d3, 7) * 4.285714285714286d) + ((double) 60);
            } else {
                return (m.I0(d3, 5) * 6.0d) + ((double) 180);
            }
        } else if (d3 < 5.0d) {
            return (m.I0(d3, 5) * 6.0d) + ((double) 30);
        } else if (d3 < 12.0d) {
            return (m.I0(d3, 7) * 4.285714285714286d) + ((double) 150);
        } else if (d3 < 20.0d) {
            return (m.I0(d3, 8) * 3.75d) + ((double) 330);
        } else if (d3 < 25.0d) {
            return (m.I0(d3, 5) * 6.0d) + ((double) 270);
        } else {
            return (m.I0(d3, 5) * 6.0d) + ((double) 210);
        }
    }

    public double m(double d2, int i2) {
        int i3 = (((int) (d2 / 7.5d)) * 3) + i2;
        ((m) this.f190b).getClass();
        return (m.H0(d2, 7.5d) * 4.0d) + ((double) (m.J0(i3, 12) * 30));
    }

    public double n(double d2, int i2) {
        ((m) this.f190b).getClass();
        return (m.H0(d2, 0.75d) * 40.0d) + ((double) (m.J0((m.J0(i2, 2) * 6) + ((int) (d2 / 0.75d)), 12) * 30));
    }

    public double o(double d2, int i2) {
        ((m) this.f190b).getClass();
        return (m.H0(d2, 0.6666666666666666d) * 45.0d) + ((double) (m.J0((m.J0(i2, 3) * 4) + ((int) (d2 / 0.6666666666666666d)), 12) * 30));
    }

    public double p(double d2, int i2) {
        int i3;
        int[] iArr = {0, 10, 8, 2, 6};
        int[] iArr2 = {1, 5, 11, 9, 7};
        int i4 = (int) (d2 / 6.0d);
        ((m) this.f190b).getClass();
        if (m.J0(i2, 2) == 0) {
            i3 = iArr[i4];
        } else {
            i3 = iArr2[i4];
        }
        return (m.H0(d2, 6.0d) * 5.0d) + ((double) (i3 * 30));
    }

    public double q(double d2, int i2) {
        ((m) this.f190b).getClass();
        return (m.H0(d2, 5.0d) * 6.0d) + ((double) (m.J0((m.J0(i2, 2) * 6) + ((int) (d2 / 5.0d)), 12) * 30));
    }

    public double r(double d2, int i2) {
        int i3 = i2 + ((int) (d2 / 0.5d));
        ((m) this.f190b).getClass();
        return (m.H0(d2, 0.5d) * 60.0d) + ((double) (m.J0(i3, 12) * 30));
    }

    public double s(double d2, int i2) {
        int i3 = ((int) (d2 / 4.285714285714286d)) + i2;
        ((m) this.f190b).getClass();
        return (m.H0(d2, 4.285714285714286d) * 7.0d) + ((double) (m.J0((m.J0(i2, 2) * 6) + i3, 12) * 30));
    }

    public double t(double d2, int i2) {
        int i3;
        ((m) this.f190b).getClass();
        if (m.J0(i2, 3) == 1) {
            i3 = 8;
        } else if (m.J0(i2, 3) == 2) {
            i3 = 4;
        } else {
            i3 = 0;
        }
        return (m.H0(d2, 3.75d) * 8.0d) + ((double) (m.J0(i3 + ((int) (d2 / 3.75d)), 12) * 30));
    }

    public double u(double d2, int i2) {
        double v2 = v(d2, i2);
        int i3 = (int) (v2 / 30.0d);
        ((m) this.f190b).getClass();
        return v(m.I0(v2, 30), i3);
    }

    public double v(double d2, int i2) {
        ((m) this.f190b).getClass();
        return (m.H0(d2, 3.3333333333333335d) * 9.0d) + ((double) (m.J0(m.J0(m.J0(i2, 3) * 8, 12) + i2 + ((int) (d2 / 3.3333333333333335d)), 12) * 30));
    }

    public double w(double d2, int i2) {
        ((m) this.f190b).getClass();
        int J02 = m.J0(i2, 3);
        int i3 = (int) (d2 / 0.2d);
        if (J02 != 0) {
            if (J02 == 1) {
                i3 = 149 - i3;
            } else {
                i3 = m.J0(i3 + 75, 150);
            }
        }
        if (J02 == 0) {
            int i4 = i3 * 30;
            return m.I0((m.H0(d2, 0.2d) * 150.0d) + ((double) (i4 + (i2 * 30))), 360);
        } else if (J02 == 1) {
            return m.I0(((double) (((i2 * 30) + 150) - ((149 - i3) * 30))) - (30.0d - (m.H0(d2, 0.2d) * 150.0d)), 360);
        } else {
            int i5 = i2 * 30;
            if (i3 >= 75) {
                int i6 = (i3 - 75) * 30;
                return m.I0((m.H0(d2, 0.2d) * 150.0d) + ((double) (i6 + i5 + 30)), 360);
            }
            int i7 = i3 * 30;
            return m.I0((m.H0(d2, 0.2d) * 150.0d) + ((double) (i7 + i5 + 300)), 360);
        }
    }

    public double[] x(double d2) {
        double d3 = d2;
        Objects.requireNonNull((C0003b) this.f189a);
        int i2 = (int) (d3 / 30.0d);
        ((m) this.f190b).getClass();
        double I02 = m.I0(d3, 30);
        return new double[]{d3, g(I02, i2), k(I02, i2), m(I02, i2), s(I02, i2), v(I02, i2), a(I02, i2), d(I02, i2), f(I02, i2), h(I02, i2), i(I02, i2), j(I02, i2), l(I02, i2), n(I02, i2), o(I02, i2), r(I02, i2), p(I02, i2), q(I02, i2), t(I02, i2), c(I02, i2), u(I02, i2), b(I02, i2), e(I02, i2)};
    }

    public int y(double d2, int i2) {
        double d3 = d2;
        int i3 = i2;
        int i4 = (int) (d3 / 30.0d);
        ((m) this.f190b).getClass();
        double I02 = m.I0(d3, 30);
        int i5 = (int) (I02 / (30.0d / ((double) new int[]{1, 2, 3, 4, 7, 9, 10, 12, 16, 20, 24, 27, 30, 40, 45, 60}[i3])));
        Objects.requireNonNull((C0003b) this.f189a);
        if (i3 == 1) {
            return m.J0((int) (z(d2, i2) / 30.0d), 2);
        }
        if (i3 == 2) {
            return m.J0((int) (z(d2, i2) / 30.0d), 3);
        }
        if (i3 == 3) {
            return i5;
        }
        if (i3 == 4) {
            if (i4 % 2 == 1) {
                return 6 - i5;
            }
            return i5;
        } else if (i3 == 5) {
            return m.J0((int) (z(d2, i2) / 30.0d), 3);
        } else {
            if (i3 == 6) {
                if (i4 % 2 == 1) {
                    return 9 - i5;
                }
                return i5;
            } else if (i3 == 7) {
                return m.J0(i5, 4);
            } else {
                if (i3 == 8) {
                    int J02 = m.J0(i5, 4);
                    if (i4 % 2 == 1) {
                        return 3 - J02;
                    }
                    return J02;
                } else if (i3 == 9) {
                    if (i4 % 2 == 1) {
                        return i5 + 20;
                    }
                    return i5;
                } else if (i3 == 10) {
                    int J03 = m.J0(i5, 12);
                    if (i4 % 2 == 1) {
                        return 11 - J03;
                    }
                    return J03;
                } else if (i3 == 11) {
                    return i5;
                } else {
                    if (i3 == 12) {
                        int i6 = (I02 > 5.0d ? 1 : (I02 == 5.0d ? 0 : -1));
                        if (i4 % 2 == 0) {
                            if (i6 < 0) {
                                return 0;
                            }
                            if (I02 < 10.0d) {
                                return 1;
                            }
                            if (I02 < 18.0d) {
                                return 2;
                            }
                            if (I02 < 25.0d) {
                                return 3;
                            }
                            return 4;
                        } else if (i6 < 0) {
                            return 4;
                        } else {
                            if (I02 < 12.0d) {
                                return 3;
                            }
                            if (I02 < 20.0d) {
                                return 2;
                            }
                            if (I02 < 25.0d) {
                                return 1;
                            }
                            return 0;
                        }
                    } else if (i3 == 13) {
                        return m.J0(i5, 12);
                    } else {
                        if (i3 == 14) {
                            int J04 = m.J0((int) (z(d2, i2) / 30.0d), 3);
                            return m.J0((J04 % 3) + J04, 3);
                        } else if (i3 != 15) {
                            return -1;
                        } else {
                            if (i4 % 2 == 1) {
                                return 59 - i5;
                            }
                            return i5;
                        }
                    }
                }
            }
        }
    }

    public double z(double d2, int i2) {
        Objects.requireNonNull((C0003b) this.f189a);
        if (i2 == 0) {
            return d2;
        }
        int i3 = (int) (d2 / 30.0d);
        ((m) this.f190b).getClass();
        double I02 = m.I0(d2, 30);
        if (i2 == 1) {
            return g(I02, i3);
        }
        if (i2 == 2) {
            return k(I02, i3);
        }
        if (i2 == 3) {
            return m(I02, i3);
        }
        if (i2 == 4) {
            return s(I02, i3);
        }
        if (i2 == 5) {
            return v(I02, i3);
        }
        if (i2 == 6) {
            return a(I02, i3);
        }
        if (i2 == 7) {
            return d(I02, i3);
        }
        if (i2 == 8) {
            return f(I02, i3);
        }
        if (i2 == 9) {
            return h(I02, i3);
        }
        if (i2 == 10) {
            return i(I02, i3);
        }
        if (i2 == 11) {
            return j(I02, i3);
        }
        if (i2 == 12) {
            return l(I02, i3);
        }
        if (i2 == 13) {
            return n(I02, i3);
        }
        if (i2 == 14) {
            return o(I02, i3);
        }
        if (i2 == 15) {
            return r(I02, i3);
        }
        if (i2 == 16) {
            return p(I02, i3);
        }
        if (i2 == 17) {
            return q(I02, i3);
        }
        if (i2 == 18) {
            return t(I02, i3);
        }
        if (i2 == 19) {
            return c(I02, i3);
        }
        if (i2 == 20) {
            return u(I02, i3);
        }
        if (i2 == 21) {
            return b(I02, i3);
        }
        if (i2 == 22) {
            return e(I02, i3);
        }
        if (i2 == 23) {
            return w(I02, i3);
        }
        Log.d("JJ", "divisionalCalculation: getDivLongitudeOfOne: none of the divisions matched");
        return -1.0d;
    }

    public s(Context context) {
        this.f189a = new C0003b(context);
        this.f190b = new m(context);
    }

    public s(List list) {
        C0509a aVar = C0509a.f6026c;
        b.v(list, "Domain suffix rules");
        this.f189a = new ConcurrentHashMap(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ConcurrentHashMap) this.f189a).put((String) it.next(), aVar);
        }
        this.f190b = new ConcurrentHashMap();
    }

    public s(String[] strArr, C0549d dVar) {
        this.f190b = dVar;
        g.e(strArr, "tables");
        this.f189a = strArr;
    }
}
