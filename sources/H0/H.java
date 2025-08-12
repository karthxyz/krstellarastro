package H0;

import A.a;
import A.i;
import A0.o;
import C.d;
import C0.m;
import I0.b;
import I0.l;
import I0.r;
import I0.u;
import I0.w;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import androidx.appcompat.widget.C0087a1;
import androidx.appcompat.widget.C0139z;
import androidx.appcompat.widget.i1;
import com.google.android.gms.drive.MetadataChangeSet;
import com.google.android.material.R;
import com.google.api.client.http.HttpStatusCodes;
import java.util.Objects;

public final class H {

    /* renamed from: a  reason: collision with root package name */
    public final Object f437a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f438b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f439c;

    /* renamed from: d  reason: collision with root package name */
    public Object f440d;

    /* renamed from: e  reason: collision with root package name */
    public Object f441e;

    /* renamed from: f  reason: collision with root package name */
    public Object f442f;

    public H() {
        this.f437a = new int[]{R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};
        this.f439c = new int[]{R.drawable.abc_ic_commit_search_api_mtrl_alpha, com.guruvashishta.brahmaved.R.drawable.abc_seekbar_tick_mark_material, com.guruvashishta.brahmaved.R.drawable.abc_ic_menu_share_mtrl_alpha, com.guruvashishta.brahmaved.R.drawable.abc_ic_menu_copy_mtrl_am_alpha, com.guruvashishta.brahmaved.R.drawable.abc_ic_menu_cut_mtrl_alpha, com.guruvashishta.brahmaved.R.drawable.abc_ic_menu_selectall_mtrl_alpha, com.guruvashishta.brahmaved.R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
        this.f440d = new int[]{R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, com.guruvashishta.brahmaved.R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl, R.drawable.abc_text_select_handle_middle_mtrl, R.drawable.abc_text_select_handle_right_mtrl};
        this.f438b = new int[]{R.drawable.abc_popup_background_mtrl_mult, com.guruvashishta.brahmaved.R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};
        this.f441e = new int[]{com.guruvashishta.brahmaved.R.drawable.abc_tab_indicator_material, com.guruvashishta.brahmaved.R.drawable.abc_textfield_search_material};
        this.f442f = new int[]{com.guruvashishta.brahmaved.R.drawable.abc_btn_check_material, com.guruvashishta.brahmaved.R.drawable.abc_btn_radio_material, com.guruvashishta.brahmaved.R.drawable.abc_btn_check_material_anim, com.guruvashishta.brahmaved.R.drawable.abc_btn_radio_material_anim};
    }

    public static void A0(Drawable drawable, int i2, PorterDuff.Mode mode) {
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = C0139z.f2559b;
        }
        mutate.setColorFilter(C0139z.c(i2, mode));
    }

    public static int G(int i2) {
        return new int[]{2, 3, 6, 1, 4, 5, 0, 2, 5, 3, 3, 1, 2, 4, 0, 6, 4, 5, 5, 5, 1, 0, 0, 0, 3, 1, 4}[i2];
    }

    public static int H(int i2) {
        return new int[]{2, 1, 1, 0, 2, 0, 2, 0, 1, 1, 1, 0, 2, 2, 2, 1, 2, 2, 1, 1, 0, 0, 0, 0, 1, 0, 2}[i2];
    }

    public static LayerDrawable P(C0087a1 a1Var, Context context, int i2) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i2);
        Drawable f2 = a1Var.f(context, com.guruvashishta.brahmaved.R.drawable.abc_star_black_48dp);
        Drawable f3 = a1Var.f(context, com.guruvashishta.brahmaved.R.drawable.abc_star_half_black_48dp);
        if ((f2 instanceof BitmapDrawable) && f2.getIntrinsicWidth() == dimensionPixelSize && f2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable2 = (BitmapDrawable) f2;
            bitmapDrawable = new BitmapDrawable(bitmapDrawable2.getBitmap());
        } else {
            Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            f2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            f2.draw(canvas);
            bitmapDrawable2 = new BitmapDrawable(createBitmap);
            bitmapDrawable = new BitmapDrawable(createBitmap);
        }
        bitmapDrawable.setTileModeX(Shader.TileMode.REPEAT);
        if ((f3 instanceof BitmapDrawable) && f3.getIntrinsicWidth() == dimensionPixelSize && f3.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) f3;
        } else {
            Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap2);
            f3.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            f3.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(createBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable2, bitmapDrawable3, bitmapDrawable});
        layerDrawable.setId(0, 16908288);
        layerDrawable.setId(1, 16908303);
        layerDrawable.setId(2, 16908301);
        return layerDrawable;
    }

    public static int U(int i2) {
        return i2 % 5;
    }

    public static int V(int i2) {
        if (i2 < 5 || i2 > 24) {
            return 0;
        }
        if (i2 < 10 || i2 > 19) {
            return 1;
        }
        return 2;
    }

    public static boolean b(int i2, int[] iArr) {
        for (int i3 : iArr) {
            if (i3 == i2) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList c(Context context, int i2) {
        int c3 = i1.c(context, com.guruvashishta.brahmaved.R.attr.colorControlHighlight);
        int b3 = i1.b(context, com.guruvashishta.brahmaved.R.attr.colorButtonNormal);
        int c4 = d.c(c3, i2);
        int c5 = d.c(c3, i2);
        return new ColorStateList(new int[][]{i1.f2433b, i1.f2435d, i1.f2434c, i1.f2437f}, new int[]{b3, c4, c5, i2});
    }

    public static boolean j0(int i2, int i3, int i4) {
        int i5 = new int[]{8, 5, 0, 1, 2, 7, 4, 6, 3}[i4 % 9];
        if (i2 != 1) {
            return false;
        }
        if ((i3 == 0 || i3 == 2 || i3 == 6) && i5 == 2) {
            return true;
        }
        return false;
    }

    public double A(double d2, boolean z2) {
        C0010d0 d0Var = (C0010d0) this.f439c;
        return ((m) this.f437a).a1(d2, (d0Var.f821d / 24.0d) + d0Var.g.f1310a, 1, z2) - (d0Var.f821d / 24.0d);
    }

    public double[] B() {
        int i2;
        int j2 = j();
        double d2 = (double) ((j2 * 30) + new int[]{8, 25, 22, 22, 21, 1, 4, 23, 18, 20, 20, 10}[j2]);
        m mVar = (m) this.f437a;
        if (mVar.Q("SIDEREAL")) {
            i2 = 196608;
        } else {
            i2 = MetadataChangeSet.INDEXABLE_TEXT_SIZE_LIMIT_BYTES;
        }
        int i3 = i2;
        C0010d0 d0Var = (C0010d0) this.f439c;
        double d3 = ((d0Var.f821d / 24.0d) + d0Var.g.f1310a) - 0.125d;
        double d4 = d3;
        C0010d0 d0Var2 = d0Var;
        u uVar = r6;
        u uVar2 = new u(d0Var.f823f, mVar.d0("paddati"), d0Var.f819b, d0Var.f820c, i3, d2);
        double d5 = d4;
        u uVar3 = new u(d0Var2.f823f, mVar.d0("paddati"), d0Var2.f819b, d0Var2.f820c, i3, d2 + 1.0d);
        return new double[]{d0Var2.f823f.j(uVar, d5, false) - (d0Var2.f821d / 24.0d), d0Var2.f823f.j(uVar3, d5, false) - (d0Var2.f821d / 24.0d)};
    }

    public int C() {
        double d2 = ((C0010d0) this.f439c).f818a;
        if (d2 < R()) {
            d2 += 24.0d;
        }
        return (int) ((d2 - R()) / (((K() + 24.0d) - R()) / 30.0d));
    }

    public int D(int i2, int i3) {
        int i4 = new int[]{0, 2, 4, 6, 1, 3, 5}[i3] + i2;
        ((m) this.f437a).getClass();
        return new int[]{0, 4, 1, 5, 2, 6, 3}[m.J0(i4, 7)];
    }

    public int E() {
        double d2 = ((C0010d0) this.f439c).g.f1315f;
        if (d2 < R()) {
            d2 += 24.0d;
        }
        return (int) ((d2 - R()) / (((K() + 24.0d) - R()) / 60.0d));
    }

    public int F(int i2, int i3) {
        int i4 = new int[]{0, 4, 1, 5, 2, 6, 3}[i3] + i2;
        ((m) this.f437a).getClass();
        return new int[]{0, 2, 4, 6, 1, 3, 5}[m.J0(i4, 7)];
    }

    public int[] I(int i2) {
        int[][] iArr = {new int[0], new int[0], new int[0], new int[0], new int[]{1}, new int[]{1}, new int[0]};
        int[][] iArr2 = {new int[]{3}, new int[0], new int[0], new int[0], new int[0], new int[0], new int[0]};
        int[][] iArr3 = {new int[]{1}, new int[0], new int[0], new int[0], new int[]{2}, new int[0], new int[0]};
        int[][] iArr4 = {new int[0], new int[]{2}, new int[0], new int[0], new int[0], new int[0], new int[0]};
        int[][] iArr5 = {new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[]{1}};
        int[][] iArr6 = {new int[0], new int[]{3}, new int[0], new int[0], new int[0], new int[0], new int[0]};
        int[][] iArr7 = {new int[0], new int[0], new int[0], new int[0], new int[0], new int[]{2}, new int[0]};
        int[][] iArr8 = {new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[0]};
        int[][] iArr9 = {new int[]{1}, new int[0], new int[]{2}, new int[0], new int[0], new int[0], new int[0]};
        int[][] iArr10 = {new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[0]};
        int[][][] iArr11 = {new int[][]{new int[0], new int[0], new int[]{0, 1}, new int[0], new int[]{1}, new int[]{1}, new int[0]}, new int[][]{new int[]{2}, new int[0], new int[0], new int[0], new int[0], new int[0], new int[0]}, new int[][]{new int[0], new int[0], new int[]{1}, new int[]{1}, new int[]{3}, new int[0], new int[0]}, new int[][]{new int[0], new int[]{1}, new int[0], new int[]{1}, new int[0], new int[]{3}, new int[]{0, 1}}, new int[][]{new int[0], new int[]{0, 1}, new int[0], new int[]{1}, new int[0], new int[0], new int[0]}, new int[][]{new int[0], new int[0], new int[]{3}, new int[0], new int[0], new int[0], new int[0]}, iArr, new int[][]{new int[]{1}, new int[]{1}, new int[0], new int[0], new int[]{0, 1}, new int[0], new int[0]}, new int[][]{new int[]{1}, new int[0], new int[]{1}, new int[0], new int[0], new int[0], new int[0]}, iArr2, iArr8, iArr3, new int[][]{new int[]{0, 1}, new int[0], new int[0], new int[]{1}, new int[0], new int[0], new int[]{3}}, iArr4, iArr5, iArr6, new int[][]{new int[0], new int[]{1}, new int[0], new int[]{0, 1}, new int[]{1}, new int[]{1}, new int[0]}, iArr7, new int[][]{new int[]{1}, new int[0], new int[0], new int[]{3}, new int[0], new int[0], new int[0]}, iArr10, iArr9, new int[][]{new int[0], new int[]{1}, new int[0], new int[0], new int[0], new int[]{1}, new int[]{1}}, new int[][]{new int[0], new int[0], new int[0], new int[]{2}, new int[0], new int[0], new int[0]}, new int[][]{new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[0]}, new int[][]{new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[0]}, new int[][]{new int[]{1}, new int[0], new int[]{1}, new int[0], new int[0], new int[0], new int[0]}, new int[][]{new int[0], new int[0], new int[0], new int[0], new int[]{1}, new int[]{0, 1}, new int[]{2}}};
        return iArr11[i2][c0()];
    }

    public double[] J(int i2, int i3) {
        double d2;
        double d3 = ((double) new int[][]{new int[]{33600, 40000, 0}, new int[]{86400, 67200, -1}, new int[]{139200, 120000, -1}, new int[]{185600, 176000, -1}, new int[]{222400, 203200, -1}, new int[]{268000, 256800, -1}, new int[]{331200, 312000, -1}, new int[]{371200, 352000, -1}, new int[]{428800, 409600, 429120}, new int[]{475200, 456000, 432000}, new int[]{515200, 496000, -1}, new int[]{561600, 542400, -1}, new int[]{612000, 592800, -1}, new int[]{659200, 640000, -1}, new int[]{702400, 683200, -1}, new int[]{750400, 731200, -1}, new int[]{795200, 776000, -1}, new int[]{846400, 827200, 861120}, new int[]{899200, 908800, 864000}, new int[]{950400, 931200, -1}, new int[]{995200, 976000, -1}, new int[]{1035200, 1016000, -1}, new int[]{1083200, 1064000, -1}, new int[]{1137600, 1118400, -1}, new int[]{1184000, 1164800, -1}, new int[]{1238400, 1219200, -1}, new int[]{1291200, 1272000, 1293120}}[i2][i3]) / 3600.0d;
        if (3600.0d * d3 == -1.0d) {
            return new double[]{-1.0d, -1.0d};
        }
        double[] dArr = new double[2];
        if (v(1) > d3) {
            dArr[0] = A(d3, true);
        } else {
            dArr[0] = A(d3, false);
        }
        if (i3 != 2) {
            d2 = 0.8888888888888888d;
        } else {
            d2 = 0.8d;
        }
        double d4 = d3 + d2;
        if (v(1) > d4) {
            dArr[1] = A(d4, true);
        } else {
            dArr[1] = A(d4, false);
        }
        return dArr;
    }

    public double K() {
        C0013e0 e0Var = (C0013e0) this.f440d;
        if (e0Var.f835b == -1.0d) {
            Q();
        }
        return e0Var.f837d;
    }

    public int L(int i2, int i3) {
        ((m) this.f437a).getClass();
        return (((((m.J0(i2, 15) + 1) + (c0() + 1)) + (j() + 1)) + i3) + 1) % 9;
    }

    public double[] M() {
        int i2;
        int[][] iArr = {new int[]{1200, 1600}, new int[]{HttpStatusCodes.STATUS_CODE_BAD_REQUEST, 800}, new int[]{1000, 1400}, new int[]{0, HttpStatusCodes.STATUS_CODE_BAD_REQUEST}};
        int j2 = j();
        m mVar = (m) this.f437a;
        if (mVar.Q("SIDEREAL")) {
            i2 = 196608;
        } else {
            i2 = MetadataChangeSet.INDEXABLE_TEXT_SIZE_LIMIT_BYTES;
        }
        double d2 = (double) (j2 * 30);
        int i3 = j2 % 4;
        double d3 = (((double) iArr[i3][0]) / 60.0d) + d2;
        C0010d0 d0Var = (C0010d0) this.f439c;
        double d4 = ((d0Var.f821d / 24.0d) + d0Var.g.f1310a) - 0.125d;
        r rVar = d0Var.f823f;
        int d02 = mVar.d0("paddati");
        int[][] iArr2 = iArr;
        u uVar = r10;
        double d5 = d2;
        double d6 = d0Var.f819b;
        C0010d0 d0Var2 = d0Var;
        int i4 = i2;
        u uVar2 = new u(rVar, d02, d6, d0Var.f820c, i4, d3);
        double d7 = d3 + 3.3333333333333335d;
        m mVar2 = mVar;
        String str = "paddati";
        double j3 = d0Var2.f823f.j(uVar, d4, false) - (d0Var2.f821d / 24.0d);
        double j4 = d0Var2.f823f.j(new u(d0Var2.f823f, mVar2.d0(str), d0Var2.f819b, d0Var2.f820c, i4, d7), d4, false) - (d0Var2.f821d / 24.0d);
        double d8 = (((double) iArr2[i3][1]) / 60.0d) + d5;
        String str2 = str;
        return new double[]{j3, j4, d0Var2.f823f.j(new u(d0Var2.f823f, mVar2.d0(str2), d0Var2.f819b, d0Var2.f820c, i4, d8), d4, false) - (d0Var2.f821d / 24.0d), d0Var2.f823f.j(new u(d0Var2.f823f, mVar2.d0(str2), d0Var2.f819b, d0Var2.f820c, i4, d8 + 3.3333333333333335d), d4, false) - (d0Var2.f821d / 24.0d)};
    }

    public double[] N() {
        int i2;
        int j2 = j();
        double d2 = (double) ((j2 * 30) + new int[]{21, 14, 18, 8, 19, 9, 24, 11, 23, 14, 19, 9}[j2]);
        m mVar = (m) this.f437a;
        if (mVar.Q("SIDEREAL")) {
            i2 = 196608;
        } else {
            i2 = MetadataChangeSet.INDEXABLE_TEXT_SIZE_LIMIT_BYTES;
        }
        int i3 = i2;
        C0010d0 d0Var = (C0010d0) this.f439c;
        double d3 = ((d0Var.f821d / 24.0d) + d0Var.g.f1310a) - 0.125d;
        double d4 = d2;
        double d5 = d3;
        C0010d0 d0Var2 = d0Var;
        u uVar = r5;
        u uVar2 = new u(d0Var.f823f, mVar.d0("paddati"), d0Var.f819b, d0Var.f820c, i3, d4);
        return new double[]{d0Var2.f823f.j(uVar, d5, false) - (d0Var2.f821d / 24.0d), d0Var2.f823f.j(new u(d0Var2.f823f, mVar.d0("paddati"), d0Var2.f819b, d0Var2.f820c, i3, d4 + 1.0d), d5, false) - (d0Var2.f821d / 24.0d)};
    }

    public double[] O() {
        int c02 = c0();
        double S = (S() - R()) / 8.0d;
        double R2 = R() + (((double) new int[]{7, 1, 6, 4, 5, 3, 2}[c02]) * S);
        return new double[]{R2, S + R2};
    }

    public void Q() {
        C0013e0 e0Var;
        StringBuffer stringBuffer = new StringBuffer();
        b bVar = new b();
        C0010d0 d0Var = (C0010d0) this.f439c;
        l lVar = d0Var.g;
        C0010d0 d0Var2 = d0Var;
        l lVar2 = new l(lVar.f1312c, lVar.f1313d, lVar.f1314e, 0.0d);
        l lVar3 = lVar2;
        d0Var2.f823f.u(lVar2.f1310a + (d0Var2.f821d / 24.0d), 1, new double[]{d0Var2.f819b, d0Var2.f820c, 0.0d}, bVar, stringBuffer);
        C0013e0 e0Var2 = (C0013e0) this.f440d;
        e0Var2.f839f = ((int) (lVar3.f1310a - 5.5d)) % 7;
        double d2 = bVar.f1251a - (d0Var2.f821d / 24.0d);
        if (d2 > d0Var2.g.f1310a) {
            l lVar4 = d0Var2.g;
            int i2 = lVar4.f1312c;
            lVar3 = new l(i2, lVar4.f1313d, lVar4.f1314e - 1, 0.0d);
            r rVar = d0Var2.f823f;
            double d3 = lVar3.f1310a + (d0Var2.f821d / 24.0d);
            StringBuffer stringBuffer2 = stringBuffer;
            double[] dArr = {d0Var2.f819b, d0Var2.f820c, 0.0d};
            e0Var = e0Var2;
            rVar.u(d3, 1, dArr, bVar, stringBuffer2);
            double d4 = bVar.f1251a - (d0Var2.f821d / 24.0d);
            bVar.f1251a = d4;
            lVar3.j(d4);
            e0Var.f835b = lVar3.f1315f;
            ((m) this.f437a).getClass();
            e0Var.f839f = m.J0(e0Var.f839f - 1, 7);
            l lVar5 = d0Var2.g;
            int i3 = lVar5.f1312c;
            lVar3.h(i3, lVar5.f1313d, lVar5.f1314e - 1, 0.0d);
            d0Var2.f823f.u(lVar3.f1310a + (d0Var2.f821d / 24.0d), 2, new double[]{d0Var2.f819b, d0Var2.f820c, 0.0d}, bVar, stringBuffer2);
            double d5 = bVar.f1251a - (d0Var2.f821d / 24.0d);
            bVar.f1251a = d5;
            lVar3.j(d5);
            e0Var.f836c = lVar3.f1315f;
            l lVar6 = d0Var2.g;
            lVar3.h(lVar6.f1312c, lVar6.f1313d, lVar6.f1314e, 0.0d);
            d0Var2.f823f.u(lVar3.f1310a + (d0Var2.f821d / 24.0d), 1, new double[]{d0Var2.f819b, d0Var2.f820c, 0.0d}, bVar, stringBuffer2);
            double d6 = bVar.f1251a - (d0Var2.f821d / 24.0d);
            bVar.f1251a = d6;
            lVar3.j(d6);
        } else {
            e0Var = e0Var2;
            StringBuffer stringBuffer3 = stringBuffer;
            bVar.f1251a = d2;
            lVar3.j(d2);
            e0Var.f835b = lVar3.f1315f;
            l lVar7 = d0Var2.g;
            lVar3.h(lVar7.f1312c, lVar7.f1313d, lVar7.f1314e, 0.0d);
            d0Var2.f823f.u(lVar3.f1310a + (d0Var2.f821d / 24.0d), 2, new double[]{d0Var2.f819b, d0Var2.f820c, 0.0d}, bVar, stringBuffer3);
            double d7 = bVar.f1251a - (d0Var2.f821d / 24.0d);
            bVar.f1251a = d7;
            lVar3.j(d7);
            e0Var.f836c = lVar3.f1315f;
            l lVar8 = d0Var2.g;
            lVar3.h(lVar8.f1312c, lVar8.f1313d, lVar8.f1314e + 1, 0.0d);
            d0Var2.f823f.u(lVar3.f1310a + (d0Var2.f821d / 24.0d), 1, new double[]{d0Var2.f819b, d0Var2.f820c, 0.0d}, bVar, stringBuffer3);
            double d8 = bVar.f1251a - (d0Var2.f821d / 24.0d);
            bVar.f1251a = d8;
            lVar3.j(d8);
        }
        e0Var.f837d = lVar3.f1315f;
    }

    public double R() {
        C0013e0 e0Var = (C0013e0) this.f440d;
        if (e0Var.f835b == -1.0d) {
            Q();
        }
        return e0Var.f835b;
    }

    public double S() {
        C0013e0 e0Var = (C0013e0) this.f440d;
        if (e0Var.f835b == -1.0d) {
            Q();
        }
        return e0Var.f836c;
    }

    public int T() {
        double v2 = v(1) - v(0);
        ((m) this.f437a).getClass();
        return (int) (m.I0(v2, 360) / 12.0d);
    }

    public double[] W() {
        int T2 = T() % 5;
        if (T2 != 0 && T2 != 4) {
            return new double[]{-1.0d, -1.0d};
        }
        double T3 = ((double) T()) * 12.0d;
        C0010d0 d0Var = (C0010d0) this.f439c;
        double b12 = ((m) this.f437a).b1(true, T3, (d0Var.f821d / 24.0d) + d0Var.g.f1310a) - (d0Var.f821d / 24.0d);
        double x02 = x0(1);
        double d2 = ((x02 - b12) * 0.8d) / 1440.0d;
        if (T2 == 0) {
            return new double[]{b12, d2 + b12};
        }
        return new double[]{x02 - d2, x02};
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0057, code lost:
        if (r0 <= 14.0d) goto L_0x0059;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x006e, code lost:
        if (r0 <= 14.0d) goto L_0x0059;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int X(int r13) {
        /*
            r12 = this;
            r0 = 1
            double r1 = r12.v(r0)
            r3 = 0
            double r4 = r12.v(r3)
            double r1 = r1 - r4
            java.lang.Object r4 = r12.f437a
            C0.m r4 = (C0.m) r4
            r4.getClass()
            r4 = 360(0x168, float:5.04E-43)
            double r1 = C0.m.I0(r1, r4)
            r4 = 4622945017495814144(0x4028000000000000, double:12.0)
            double r1 = r1 / r4
            if (r13 != 0) goto L_0x001f
            int r13 = (int) r1
            return r13
        L_0x001f:
            r4 = 4624070917402656768(0x402c000000000000, double:14.0)
            r6 = 14
            r7 = 4636737291354636288(0x4059000000000000, double:100.0)
            r9 = 15
            if (r13 != r0) goto L_0x0042
            int r13 = (int) r1
            double r10 = (double) r13
            double r1 = r1 - r10
            double r1 = r1 * r7
            r7 = 4619192017810091730(0x401aaaaaaae3eed2, double:6.66666667)
            double r1 = r1 / r7
            if (r13 <= r6) goto L_0x003a
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 > 0) goto L_0x003a
            r3 = r9
        L_0x003a:
            int r0 = (int) r1
        L_0x003b:
            int r13 = r13 + r0
            int r13 = C0.m.J0(r13, r9)
            int r13 = r13 + r3
            return r13
        L_0x0042:
            r0 = 2
            if (r13 != r0) goto L_0x005c
            int r13 = (int) r1
            double r10 = (double) r13
            double r1 = r1 - r10
            double r1 = r1 * r7
            r7 = 4610184818566609737(0x3ffaaaaaab8fbb49, double:1.66666667)
            double r1 = r1 / r7
            double r0 = C0.m.I0(r1, r9)
            if (r13 <= r6) goto L_0x005a
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 > 0) goto L_0x005a
        L_0x0059:
            r3 = r9
        L_0x005a:
            int r0 = (int) r0
            goto L_0x003b
        L_0x005c:
            int r13 = (int) r1
            double r10 = (double) r13
            double r1 = r1 - r10
            double r1 = r1 * r7
            r7 = 4605681218925728443(0x3feaaaaaaac192bb, double:0.8333333335)
            double r1 = r1 / r7
            double r0 = C0.m.I0(r1, r9)
            if (r13 <= r6) goto L_0x005a
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 > 0) goto L_0x005a
            goto L_0x0059
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.H.X(int):int");
    }

    public int[] Y(int i2) {
        int[][] iArr = {new int[]{20, -1, -1}, new int[]{16, -1, -1}, new int[]{11, 20, 25}, new int[]{-1, -1, -1}, new int[]{9, -1, -1}, new int[]{3, -1, -1}, new int[]{12, 18, -1}, new int[]{24, -1, -1}, new int[]{2, -1, -1}, new int[]{-1, -1, -1}, new int[]{3, -1, -1}, new int[]{8, -1, -1}, new int[]{13, 14, -1}, new int[]{-1, -1, -1}, new int[]{-1, -1, -1}};
        ((m) this.f437a).getClass();
        return iArr[m.J0(i2, 15)];
    }

    public double[] Z() {
        int T2 = T();
        double d2 = ((double) T2) * 12.0d;
        Object obj = this.f437a;
        ((m) obj).getClass();
        int J02 = m.J0(T2, 15);
        C0010d0 d0Var = (C0010d0) this.f439c;
        m mVar = (m) obj;
        double b12 = mVar.b1(true, d2, (d0Var.f821d / 24.0d) + d0Var.g.f1310a) - (d0Var.f821d / 24.0d);
        double x02 = x0(1) - b12;
        double d3 = (((((double) (new int[]{15, 5, 8, 7, 7, 11, 4, 8, 7, 10, 3, 13, 14, 7, 8}[J02] * 24)) / 60.0d) * x02) / 1440.0d) + b12;
        return new double[]{d3, ((x02 * 1.6d) / 1440.0d) + d3};
    }

    public void a() {
        C0010d0 d0Var = (C0010d0) this.f439c;
        l lVar = d0Var.g;
        double d2 = lVar.f1315f;
        int i2 = (int) d2;
        double d3 = (d2 - ((double) i2)) * 60.0d;
        int i3 = (int) d3;
        int i4 = lVar.f1314e;
        int i5 = lVar.f1313d;
        int i6 = lVar.f1312c;
        double d4 = d0Var.f819b;
        double d5 = d0Var.f820c;
        double d6 = d4;
        double d7 = d0Var.f821d;
        double d8 = d0Var.f822e;
        o oVar = new o((Context) this.f438b, i4, i5, i6, i2, i3, (int) ((d3 - ((double) i3)) * 60.0d), d6, d5, d7, d8);
        this.f442f = oVar;
        oVar.b();
        double[] dArr = ((N1) ((o) this.f442f).f27e).f538c;
        double d9 = dArr[0];
        C0013e0 e0Var = (C0013e0) this.f440d;
        e0Var.f834a = d9;
        double d10 = dArr[1];
        e0Var.getClass();
        double[] dArr2 = ((N1) ((o) this.f442f).f27e).f538c;
        Objects.requireNonNull((C0003b) this.f441e);
        e0Var.f838e = (int) (dArr2[9] / 30.0d);
        k();
        e0Var.getClass();
        Q();
        j();
    }

    public int[] a0(int i2) {
        int[][][] iArr = {new int[][]{new int[]{1}, new int[0], new int[0], new int[]{5}, new int[0], new int[]{1}, new int[]{3}, new int[0], new int[0], new int[0], new int[]{1}, new int[]{2, 4, 6}, new int[0], new int[0], new int[0]}, new int[][]{new int[0], new int[]{1}, new int[0], new int[0], new int[0], new int[]{5, 6}, new int[]{1}, new int[0], new int[0], new int[0], new int[]{2, 4}, new int[]{1}, new int[0], new int[0], new int[0]}, new int[][]{new int[]{1}, new int[0], new int[]{0}, new int[0], new int[]{4}, new int[]{1}, new int[]{5, 6}, new int[]{0}, new int[0], new int[]{2}, new int[]{1}, new int[0], new int[]{0}, new int[0], new int[0]}, new int[][]{new int[]{3}, new int[]{0, 5}, new int[]{1, 4}, new int[0], new int[0], new int[0], new int[]{0}, new int[]{1, 6}, new int[]{2}, new int[0], new int[0], new int[]{0}, new int[]{1}, new int[0], new int[0]}, new int[][]{new int[0], new int[0], new int[0], new int[]{1}, new int[]{0}, new int[]{4}, new int[0], new int[]{2, 5}, new int[]{1, 6}, new int[]{0}, new int[0], new int[0], new int[0], new int[]{1}, new int[]{0}}, new int[][]{new int[]{0}, new int[]{1}, new int[0], new int[0], new int[0], new int[]{0}, new int[]{1, 2}, new int[]{4}, new int[]{5}, new int[]{6}, new int[]{0}, new int[]{1}, new int[0], new int[0], new int[0]}, new int[][]{new int[0], new int[0], new int[0], new int[]{0}, new int[]{1}, new int[]{2}, new int[]{5}, new int[0], new int[]{0, 4}, new int[]{1}, new int[]{6}, new int[0], new int[0], new int[]{0}, new int[]{1}}};
        int c02 = c0();
        ((m) this.f437a).getClass();
        return iArr[c02][m.J0(i2, 15)];
    }

    public ColorStateList b0(Context context, int i2) {
        if (i2 == com.guruvashishta.brahmaved.R.drawable.abc_edit_text_material) {
            return i.getColorStateList(context, com.guruvashishta.brahmaved.R.color.abc_tint_edittext);
        }
        if (i2 == 2131230826) {
            return i.getColorStateList(context, com.guruvashishta.brahmaved.R.color.abc_tint_switch_track);
        }
        if (i2 == com.guruvashishta.brahmaved.R.drawable.abc_switch_thumb_material) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList d2 = i1.d(context, com.guruvashishta.brahmaved.R.attr.colorSwitchThumbNormal);
            if (d2 == null || !d2.isStateful()) {
                iArr[0] = i1.f2433b;
                iArr2[0] = i1.b(context, com.guruvashishta.brahmaved.R.attr.colorSwitchThumbNormal);
                iArr[1] = i1.f2436e;
                iArr2[1] = i1.c(context, com.guruvashishta.brahmaved.R.attr.colorControlActivated);
                iArr[2] = i1.f2437f;
                iArr2[2] = i1.c(context, com.guruvashishta.brahmaved.R.attr.colorSwitchThumbNormal);
            } else {
                int[] iArr3 = i1.f2433b;
                iArr[0] = iArr3;
                iArr2[0] = d2.getColorForState(iArr3, 0);
                iArr[1] = i1.f2436e;
                iArr2[1] = i1.c(context, com.guruvashishta.brahmaved.R.attr.colorControlActivated);
                iArr[2] = i1.f2437f;
                iArr2[2] = d2.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        } else if (i2 == com.guruvashishta.brahmaved.R.drawable.abc_btn_default_mtrl_shape) {
            return c(context, i1.c(context, com.guruvashishta.brahmaved.R.attr.colorButtonNormal));
        } else {
            if (i2 == com.guruvashishta.brahmaved.R.drawable.abc_btn_borderless_material) {
                return c(context, 0);
            }
            if (i2 == com.guruvashishta.brahmaved.R.drawable.abc_btn_colored_material) {
                return c(context, i1.c(context, com.guruvashishta.brahmaved.R.attr.colorAccent));
            }
            if (i2 == 2131230821 || i2 == com.guruvashishta.brahmaved.R.drawable.abc_spinner_textfield_background_material) {
                return i.getColorStateList(context, com.guruvashishta.brahmaved.R.color.abc_tint_spinner);
            }
            if (b(i2, (int[]) this.f439c)) {
                return i1.d(context, com.guruvashishta.brahmaved.R.attr.colorControlNormal);
            }
            if (b(i2, (int[]) this.f441e)) {
                return i.getColorStateList(context, com.guruvashishta.brahmaved.R.color.abc_tint_default);
            }
            if (b(i2, (int[]) this.f442f)) {
                return i.getColorStateList(context, com.guruvashishta.brahmaved.R.color.abc_tint_btn_checkable);
            }
            if (i2 == com.guruvashishta.brahmaved.R.drawable.abc_seekbar_thumb_material) {
                return i.getColorStateList(context, com.guruvashishta.brahmaved.R.color.abc_tint_seek_thumb);
            }
            return null;
        }
    }

    public int c0() {
        C0013e0 e0Var = (C0013e0) this.f440d;
        if (e0Var.f839f == -1) {
            Q();
        }
        return e0Var.f839f;
    }

    public int d() {
        int i2;
        int i3;
        double d2 = ((C0010d0) this.f439c).g.f1315f;
        int[] iArr = {0, 3, 6, 2, 5, 1, 4};
        int[] iArr2 = {0, 5, 3, 1, 6, 4, 2};
        double R2 = R();
        double S = S();
        int c02 = c0();
        float K2 = (float) (((K() + 24.0d) - R2) / 24.0d);
        int i4 = (d2 > R2 ? 1 : (d2 == R2 ? 0 : -1));
        m mVar = (m) this.f437a;
        if (i4 <= 0 || d2 >= S) {
            if (d2 < S) {
                d2 += 24.0d;
            }
            i2 = (int) ((d2 - S) / ((double) K2));
            mVar.getClass();
            i3 = m.J0(iArr[c02] + 12 + i2, 7);
        } else {
            i2 = (int) ((d2 - R2) / ((double) K2));
            i3 = a.j(iArr[c02], i2, mVar, 7);
        }
        return a.j((int) (v(iArr2[i3]) / 30.0d), (int) ((d2 - (((double) (((float) i2) * K2)) + R2)) / (((double) K2) / 12.0d)), mVar, 12);
    }

    public double[] d0() {
        int c02 = c0();
        double S = (S() - R()) / 8.0d;
        double R2 = R() + (((double) new int[]{4, 3, 2, 1, 0, 6, 5}[c02]) * S);
        return new double[]{R2, S + R2};
    }

    public double[] e() {
        double S = S() - R();
        double d2 = (48.0d * S) / 12.0d;
        double R2 = ((S / 2.0d) + R()) - ((d2 / 2.0d) / 60.0d);
        return new double[]{R2, (d2 / 60.0d) + R2};
    }

    public int e0() {
        double v2 = v(1);
        ((m) this.f437a).getClass();
        return (int) m.I0(((v(0) + v2) * 60.0d) / 800.0d, 27);
    }

    public int f() {
        int k2 = k();
        if (k2 == 20 || k2 == 21) {
            if (v(1) * 3600.0d >= 972400.0d && v(1) * 3600.0d < 1011200.0d) {
                k2 = 21;
            } else if (v(1) * 3600.0d >= 1011200.0d) {
                k2 = 22;
            }
        } else if (k2 > 21) {
            k2++;
        }
        int i2 = new int[]{0, 24, 20, 16, 12, 8, 4}[c0()] + k2;
        ((m) this.f437a).getClass();
        return m.J0(i2, 28);
    }

    public int f0() {
        double v2 = v(1);
        ((m) this.f437a).getClass();
        double I02 = m.I0(((v(0) + v2) * 60.0d) / 800.0d, 27);
        int i2 = (int) I02;
        return m.J0(i2 + ((int) (((I02 - ((double) i2)) * 100.0d) / 3.7037037037037037d)), 27);
    }

    public double g() {
        if (((C0013e0) this.f440d).f834a == -1.0d) {
            a();
        }
        m mVar = (m) this.f437a;
        int d02 = mVar.d0("ayanamsa");
        C0010d0 d0Var = (C0010d0) this.f439c;
        if (d02 == 300 || mVar.d0("ayanamsa") == 304) {
            l lVar = d0Var.g;
            int i2 = lVar.f1314e;
            int i3 = lVar.f1313d;
            int i4 = lVar.f1312c;
            double d2 = lVar.f1315f;
            ((m) this.f437a).getClass();
            return m.F(i2, i3, i4, d2);
        } else if (mVar.d0("ayanamsa") == 301) {
            l lVar2 = d0Var.g;
            return ((m) this.f437a).C(lVar2.f1314e, lVar2.f1313d, lVar2.f1312c, lVar2.f1315f);
        } else if (mVar.d0("ayanamsa") == 302) {
            l lVar3 = d0Var.g;
            return ((m) this.f437a).B(lVar3.f1314e, lVar3.f1313d, lVar3.f1312c, lVar3.f1315f);
        } else if (mVar.d0("ayanamsa") == 303) {
            l lVar4 = d0Var.g;
            return ((m) this.f437a).D(lVar4.f1314e, lVar4.f1313d, lVar4.f1312c, lVar4.f1315f);
        } else {
            o oVar = (o) this.f442f;
            N1 n12 = (N1) oVar.f27e;
            double d3 = (((M1) oVar.f26d).f519h / 24.0d) + n12.f542h.f1310a;
            r rVar = n12.f543i;
            rVar.getClass();
            return rVar.r(l.b(d3) + d3);
        }
    }

    public double g0(boolean z2) {
        int e02 = e0();
        double h02 = h0((((double) (e02 * 800)) / 60.0d) + 48.18919d, true);
        if (!z2) {
            return h02;
        }
        if (e02 == 16 || e02 == 26) {
            return h0((((double) ((e02 + 1) * 800)) / 60.0d) + 48.18919d, false);
        }
        return (((double) new int[]{72, 0, 0, 0, 0, 144, 0, 0, 120, 144, 0, 96, 216, 0, 72, 0, -1, 0, 720, 0, 0, 0, 0, 0, 0, 0, -1}[e02]) / 1440.0d) + h02;
    }

    public int h() {
        if ((((int) v(0)) + 6) % 9 == 5) {
            return 4;
        }
        if ((((int) v(0)) + 3) % 9 == 5) {
            return 1;
        }
        if ((((int) v(0)) + 1) % 9 == 5) {
            return 2;
        }
        if ((((int) v(0)) + 8) % 9 == 5) {
            return 3;
        }
        if ((((int) v(0)) + 4) % 9 == 5) {
            return 0;
        }
        return 5;
    }

    public double h0(double d2, boolean z2) {
        int d02 = ((m) this.f437a).d0("EPHEMERIS") | 2228224;
        C0010d0 d0Var = (C0010d0) this.f439c;
        double d3 = (d0Var.f821d / 24.0d) + d0Var.g.f1310a;
        return d0Var.f823f.j(new w(d0Var.f823f, 1, 0, d02, d2), d3, z2) - (d0Var.f821d / 24.0d);
    }

    public double[] i(double d2) {
        double d3;
        int i2;
        int[] iArr = {0, 4, 0, 3, 2, 4, 1};
        int[] iArr2 = {18, 24, 30, 6, 12};
        double[] dArr = new double[4];
        int c02 = c0();
        int i3 = iArr[c02];
        double R2 = R();
        if (d2 < R2) {
            d3 = d2 + 24.0d;
        } else {
            d3 = d2;
        }
        double K2 = ((K() + 24.0d) - R2) / 24.0d;
        double d4 = 1.5d * K2;
        int i4 = (int) ((d3 - R2) / d4);
        int i5 = i4 % 2;
        C0010d0 d0Var = (C0010d0) this.f439c;
        m mVar = (m) this.f437a;
        if (i5 != 0) {
            int j2 = a.j(iArr[c02], 4, mVar, 5);
            double d5 = (((double) i4) * d4) + R2;
            int i6 = 5;
            while (true) {
                if (i6 <= 0) {
                    i2 = 0;
                    break;
                }
                int i7 = j2 + i6;
                double d6 = ((((double) iArr2[m.J0(i7, 5)]) * K2) / 60.0d) + d5;
                if (d3 <= d6) {
                    double J02 = (double) m.J0(i7, 5);
                    dArr[0] = J02;
                    l lVar = d0Var.g;
                    dArr[1] = ((d6 - lVar.f1315f) / 24.0d) + lVar.f1310a;
                    j2 = (int) J02;
                    i2 = 0;
                    dArr[0] = J02 * -1.0d;
                    break;
                }
                i6--;
                d5 = d6;
            }
            double d7 = ((((double) iArr2[j2]) * K2) / 120.0d) + d5;
            if (d3 >= d7) {
                int J03 = m.J0(j2 + 1, 5);
                int i8 = i2;
                while (true) {
                    if (i8 >= 5) {
                        break;
                    }
                    int i9 = J03 + i8;
                    d7 += (((double) iArr2[m.J0(i9, 5)]) * K2) / 360.0d;
                    if (d3 <= d7) {
                        dArr[2] = (double) m.J0(i9, 5);
                        l lVar2 = d0Var.g;
                        dArr[3] = ((d7 - lVar2.f1315f) / 24.0d) + lVar2.f1310a;
                        break;
                    }
                    i8++;
                }
            } else {
                int i10 = 5;
                while (true) {
                    if (i10 <= 0) {
                        break;
                    }
                    int i11 = j2 + i10;
                    d5 += (((double) iArr2[m.J0(i11, 5)]) * K2) / 360.0d;
                    if (d3 <= d5) {
                        double J04 = (double) m.J0(i11, 5);
                        dArr[2] = J04;
                        l lVar3 = d0Var.g;
                        dArr[3] = ((d5 - lVar3.f1315f) / 24.0d) + lVar3.f1310a;
                        dArr[2] = J04 * -1.0d;
                        break;
                    }
                    i10--;
                }
            }
        } else {
            double d8 = (((double) i4) * d4) + R2;
            int i12 = 0;
            while (true) {
                if (i12 >= 5) {
                    break;
                }
                int i13 = i3 + i12;
                mVar.getClass();
                double d9 = ((((double) iArr2[m.J0(i13, 5)]) * K2) / 60.0d) + d8;
                if (d3 <= d9) {
                    double J05 = (double) m.J0(i13, 5);
                    dArr[0] = J05;
                    l lVar4 = d0Var.g;
                    dArr[1] = ((d9 - lVar4.f1315f) / 24.0d) + lVar4.f1310a;
                    i3 = (int) J05;
                    break;
                }
                i12++;
                d8 = d9;
            }
            double d10 = ((((double) iArr2[i3]) * K2) / 120.0d) + d8;
            if (d3 >= d10) {
                int j3 = a.j(i3, 4, mVar, 5);
                int i14 = 5;
                while (true) {
                    if (i14 <= 0) {
                        break;
                    }
                    int i15 = j3 + i14;
                    d10 += (((double) iArr2[m.J0(i15, 5)]) * K2) / 360.0d;
                    if (d3 <= d10) {
                        double J06 = (double) m.J0(i15, 5);
                        dArr[2] = J06;
                        l lVar5 = d0Var.g;
                        dArr[3] = ((d10 - lVar5.f1315f) / 24.0d) + lVar5.f1310a;
                        dArr[2] = J06 * -1.0d;
                        break;
                    }
                    i14--;
                }
            } else {
                int i16 = 0;
                while (true) {
                    if (i16 >= 5) {
                        break;
                    }
                    int i17 = i3 + i16;
                    mVar.getClass();
                    d8 += (((double) iArr2[m.J0(i17, 5)]) * K2) / 360.0d;
                    if (d3 <= d8) {
                        dArr[2] = (double) m.J0(i17, 5);
                        l lVar6 = d0Var.g;
                        dArr[3] = ((d8 - lVar6.f1315f) / 24.0d) + lVar6.f1310a;
                        break;
                    }
                    i16++;
                }
            }
        }
        return dArr;
    }

    public boolean i0() {
        int T2 = T() % 5;
        int c02 = c0();
        int i2 = new int[]{8, 5, 0, 1, 2, 7, 4, 6, 3}[k() % 9];
        if (T2 != 1) {
            return false;
        }
        if ((c02 == 0 || c02 == 2 || c02 == 6) && i2 == 2) {
            return true;
        }
        return false;
    }

    public int j() {
        C0013e0 e0Var = (C0013e0) this.f440d;
        if (e0Var.f838e == -1) {
            a();
        }
        int f2 = (int) (((o) this.f442f).f(0, ((C0010d0) this.f439c).g) / 30.0d);
        e0Var.f838e = f2;
        return f2;
    }

    public int k() {
        return (int) ((v(1) * 60.0d) / 800.0d);
    }

    public boolean k0() {
        if (((C0013e0) this.f440d).f834a == -1.0d) {
            a();
        }
        boolean[] zArr = ((N1) ((o) this.f442f).f27e).f541f;
        Objects.requireNonNull((C0003b) this.f441e);
        return zArr[4];
    }

    public double[] l() {
        int c02 = c0();
        double S = (S() - R()) / 8.0d;
        double R2 = R() + (((double) new int[]{6, 5, 4, 3, 2, 1, 0}[c02]) * S);
        return new double[]{R2, S + R2};
    }

    public boolean l0() {
        int v2 = (int) ((v(1) * 60.0d) / 800.0d);
        ((m) this.f437a).getClass();
        int J02 = m.J0((v2 - ((int) ((v(0) * 60.0d) / 800.0d))) + 1, 27);
        if (J02 == 4 || J02 == 6 || J02 == 9 || J02 == 10 || J02 == 13 || J02 == 20) {
            return true;
        }
        return false;
    }

    public double m() {
        double d2 = ((C0010d0) this.f439c).g.f1315f;
        double R2 = R();
        float K2 = (float) (((K() + 24.0d) - R2) / 24.0d);
        if (d2 < R2) {
            d2 += 24.0d;
        }
        double d3 = R2 + ((double) (((float) (((int) ((d2 - R2) / ((double) K2))) + 1)) * K2));
        ((m) this.f437a).getClass();
        return m.I0(d3, 24);
    }

    public boolean m0() {
        if (((C0013e0) this.f440d).f834a == -1.0d) {
            a();
        }
        boolean[] zArr = ((N1) ((o) this.f442f).f27e).f541f;
        Objects.requireNonNull((C0003b) this.f441e);
        return zArr[5];
    }

    public int n() {
        double d2 = ((C0010d0) this.f439c).g.f1315f;
        int[] iArr = {0, 3, 6, 2, 5, 1, 4};
        int[] iArr2 = {0, 5, 3, 1, 6, 4, 2};
        double R2 = R();
        int c02 = c0();
        float K2 = (float) (((K() + 24.0d) - R2) / 24.0d);
        if (d2 < R2) {
            d2 += 24.0d;
        }
        int i2 = iArr[c02] + ((int) ((d2 - R2) / ((double) K2)));
        ((m) this.f437a).getClass();
        return iArr2[m.J0(i2, 7)];
    }

    public boolean n0() {
        int T2 = T() % 5;
        int c02 = c0();
        int i2 = new int[]{8, 5, 0, 1, 2, 7, 4, 6, 3}[k() % 9];
        if (T2 != 1) {
            return false;
        }
        if (c02 != 0 && c02 != 2 && c02 != 6) {
            return false;
        }
        Objects.requireNonNull((C0003b) this.f441e);
        if (i2 == 0 || i2 == 4) {
            return true;
        }
        return false;
    }

    public double o() {
        double d2 = ((C0010d0) this.f439c).g.f1315f * 2.5d;
        if (d2 < R() * 2.5d) {
            d2 += 60.0d;
        }
        return d2 - (R() * 2.5d);
    }

    public boolean o0(int i2, int i3, int i4) {
        int i5 = new int[]{8, 5, 0, 1, 2, 7, 4, 6, 3}[i4 % 9];
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0 && i3 != 2 && i3 != 6) {
            return false;
        }
        C0003b bVar = (C0003b) this.f441e;
        Objects.requireNonNull(bVar);
        if (i5 != 0) {
            Objects.requireNonNull(bVar);
            if (i5 != 4) {
                return false;
            }
        }
        return true;
    }

    public int p() {
        double v2 = v(1) - v(0);
        ((m) this.f437a).getClass();
        int I02 = (int) (m.I0(v2, 360) / 6.0d);
        if (I02 == 0) {
            return 10;
        }
        if (I02 >= 57) {
            return I02 - 50;
        }
        return m.J0(I02 - 1, 7);
    }

    public double p0() {
        int i2;
        int j2 = j();
        m mVar = (m) this.f437a;
        if (mVar.Q("SIDEREAL")) {
            i2 = 196608;
        } else {
            i2 = MetadataChangeSet.INDEXABLE_TEXT_SIZE_LIMIT_BYTES;
        }
        int i3 = i2;
        C0010d0 d0Var = (C0010d0) this.f439c;
        double d2 = (d0Var.f821d / 24.0d) + d0Var.g.f1310a;
        u uVar = r4;
        double d3 = d2;
        u uVar2 = new u(d0Var.f823f, mVar.d0("paddati"), d0Var.f819b, d0Var.f820c, i3, (double) (m.J0(j2 + 1, 12) * 30));
        return d0Var.f823f.j(uVar, d3, false) - (d0Var.f821d / 24.0d);
    }

    public double[] q() {
        double d2;
        int i2;
        double[] dArr = new double[2];
        double j2 = (double) j();
        if (j2 == 0.0d || j2 == 4.0d || j2 == 8.0d) {
            d2 = j2 * 30.0d;
        } else if (j2 != 3.0d && j2 != 7.0d && j2 != 11.0d) {
            return dArr;
        } else {
            d2 = (double) ((int) (((j2 + 1.0d) * 30.0d) - 0.4d));
        }
        m mVar = (m) this.f437a;
        if (mVar.Q("SIDEREAL")) {
            i2 = 196608;
        } else {
            i2 = MetadataChangeSet.INDEXABLE_TEXT_SIZE_LIMIT_BYTES;
        }
        int i3 = i2;
        C0010d0 d0Var = (C0010d0) this.f439c;
        double d3 = ((d0Var.f821d / 24.0d) + d0Var.g.f1310a) - 0.125d;
        r rVar = d0Var.f823f;
        int d02 = mVar.d0("paddati");
        double d4 = d0Var.f819b;
        double d5 = d3;
        u uVar = r7;
        m mVar2 = mVar;
        C0010d0 d0Var2 = d0Var;
        u uVar2 = new u(rVar, d02, d4, d0Var.f820c, i3, d2);
        dArr[0] = d0Var2.f823f.j(uVar, d5, false) - (d0Var2.f821d / 24.0d);
        m mVar3 = mVar2;
        dArr[1] = d0Var2.f823f.j(new u(d0Var2.f823f, mVar3.d0("paddati"), d0Var2.f819b, d0Var2.f820c, i3, d2 + 0.4d), d5, false) - (d0Var2.f821d / 24.0d);
        return dArr;
    }

    public double q0() {
        int C2 = C();
        C0010d0 d0Var = (C0010d0) this.f439c;
        return ((((((double) (C2 + 1)) * (((K() + 24.0d) - R()) / 30.0d)) + R()) - d0Var.g.f1315f) / 24.0d) + d0Var.g.f1310a;
    }

    public double[] r() {
        Object obj = this.f437a;
        double[] dArr = new double[6];
        int[][] iArr = {new int[]{1000, 1400, -1}, new int[]{600, -1, -1}, new int[]{HttpStatusCodes.STATUS_CODE_OK, 600, 1400}};
        int j2 = j();
        double d2 = (double) (j2 * 30);
        int i2 = j2 % 3;
        C0010d0 d0Var = (C0010d0) this.f439c;
        double d3 = d2;
        double d4 = ((d0Var.f821d / 24.0d) + d0Var.g.f1310a) - 0.125d;
        m mVar = (m) obj;
        int d02 = mVar.d0("paddati");
        double d5 = d0Var.f819b;
        double d6 = (((double) iArr[i2][0]) / 60.0d) + d2;
        double d7 = d4;
        dArr[0] = mVar.Z0(d6, d02, false, d7, d5, d0Var.f820c) - (d0Var.f821d / 24.0d);
        m mVar2 = (m) obj;
        m mVar3 = mVar2;
        dArr[1] = mVar3.Z0(d6 + 3.3333333333333335d, mVar2.d0("paddati"), false, d7, d0Var.f819b, d0Var.f820c) - (d0Var.f821d / 24.0d);
        int i3 = iArr[i2][1];
        if (i3 != -1) {
            double d8 = (((double) i3) / 60.0d) + d3;
            m mVar4 = (m) obj;
            String str = "paddati";
            int[][] iArr2 = iArr;
            int i4 = i2;
            double d9 = d4;
            dArr[2] = mVar4.Z0(d8, mVar4.d0("paddati"), false, d9, d0Var.f819b, d0Var.f820c) - (d0Var.f821d / 24.0d);
            m mVar5 = (m) obj;
            m mVar6 = mVar5;
            dArr[3] = mVar6.Z0(d8 + 3.3333333333333335d, mVar5.d0(str), false, d9, d0Var.f819b, d0Var.f820c) - (d0Var.f821d / 24.0d);
            int i5 = iArr2[i4][2];
            if (i5 != -1) {
                double d10 = (((double) i5) / 60.0d) + d3;
                m mVar7 = (m) obj;
                double d11 = d4;
                dArr[4] = mVar7.Z0(d10, mVar7.d0(str), false, d11, d0Var.f819b, d0Var.f820c) - (d0Var.f821d / 24.0d);
                m mVar8 = (m) obj;
                dArr[5] = mVar8.Z0(d10 + 3.3333333333333335d, mVar8.d0(str), false, d11, d0Var.f819b, d0Var.f820c) - (d0Var.f821d / 24.0d);
            } else {
                dArr[5] = -1.0d;
                dArr[4] = -1.0d;
            }
        } else {
            dArr[5] = -1.0d;
            dArr[4] = -1.0d;
            dArr[3] = -1.0d;
            dArr[2] = -1.0d;
        }
        return dArr;
    }

    public double r0() {
        int E2 = E();
        C0010d0 d0Var = (C0010d0) this.f439c;
        return ((((((double) (E2 + 1)) * (((K() + 24.0d) - R()) / 60.0d)) + R()) - d0Var.g.f1315f) / 24.0d) + d0Var.g.f1310a;
    }

    public double[] s() {
        double d2;
        int i2;
        int[] iArr = {0, 0, 1, 2, 1, 0, 1, 2, 0, 2, 1, 2};
        double j2 = (double) j();
        if (iArr[j()] == 0) {
            d2 = j2 * 30.0d;
        } else if (iArr[j()] == 1) {
            d2 = ((j2 * 30.0d) + 15.0d) - 0.1d;
        } else {
            d2 = ((j2 + 1.0d) * 30.0d) - 0.2d;
        }
        m mVar = (m) this.f437a;
        if (mVar.Q("SIDEREAL")) {
            i2 = 196608;
        } else {
            i2 = MetadataChangeSet.INDEXABLE_TEXT_SIZE_LIMIT_BYTES;
        }
        C0010d0 d0Var = (C0010d0) this.f439c;
        double d3 = ((d0Var.f821d / 24.0d) + d0Var.g.f1310a) - 0.125d;
        r rVar = d0Var.f823f;
        int d02 = mVar.d0("paddati");
        u uVar = r10;
        double d4 = d3;
        double d5 = d0Var.f819b;
        C0010d0 d0Var2 = d0Var;
        int i3 = i2;
        u uVar2 = new u(rVar, d02, d5, d0Var.f820c, i3, d2);
        double d6 = d4;
        return new double[]{d0Var2.f823f.j(uVar, d6, false) - (d0Var2.f821d / 24.0d), d0Var2.f823f.j(new u(d0Var2.f823f, mVar.d0("paddati"), d0Var2.f819b, d0Var2.f820c, i3, d2 + 0.2d), d6, false) - (d0Var2.f821d / 24.0d)};
    }

    public double s0() {
        double v2 = v(1) - v(0);
        ((m) this.f437a).getClass();
        double J02 = (double) (m.J0(((int) (m.I0(v2, 360) / 6.0d)) + 1, 60) * 6);
        C0010d0 d0Var = (C0010d0) this.f439c;
        return ((m) this.f437a).b1(false, J02, (d0Var.f821d / 24.0d) + d0Var.g.f1310a) - (d0Var.f821d / 24.0d);
    }

    public double[] t() {
        int i2;
        int i3;
        double d2;
        m mVar = (m) this.f437a;
        if (mVar.Q("SIDEREAL")) {
            i2 = 196608;
        } else {
            i2 = MetadataChangeSet.INDEXABLE_TEXT_SIZE_LIMIT_BYTES;
        }
        int j2 = j();
        int i4 = j2 % 3;
        if (i4 == 0) {
            i3 = j2 * 30;
        } else {
            if (i4 == 1) {
                d2 = ((double) (j2 * 30)) + 13.333333333333334d;
            } else {
                d2 = ((double) ((j2 + 1) * 30)) - 3.3333333333333335d;
            }
            i3 = (int) d2;
        }
        C0010d0 d0Var = (C0010d0) this.f439c;
        double d3 = (double) i3;
        int i5 = i2;
        C0010d0 d0Var2 = d0Var;
        u uVar = r5;
        u uVar2 = new u(d0Var.f823f, mVar.d0("paddati"), d0Var.f819b, d0Var.f820c, i5, d3);
        double d4 = ((d0Var.f821d / 24.0d) + d0Var.g.f1310a) - 0.125d;
        double j3 = d0Var2.f823f.j(uVar, d4, false) - (d0Var2.f821d / 24.0d);
        u uVar3 = new u(d0Var2.f823f, mVar.d0("paddati"), d0Var2.f819b, d0Var2.f820c, i5, (double) ((int) (d3 + 3.3333333333333335d)));
        return new double[]{j3, d0Var2.f823f.j(uVar3, d4, false) - (d0Var2.f821d / 24.0d)};
    }

    public double t0(int i2) {
        double v2 = v(1) - v(0);
        ((m) this.f437a).getClass();
        double J02 = (double) (m.J0(((int) (m.I0(v2, 360) / 6.0d)) + i2, 60) * 6);
        C0010d0 d0Var = (C0010d0) this.f439c;
        return ((m) this.f437a).b1(false, J02, (d0Var.f821d / 24.0d) + d0Var.g.f1310a) - (d0Var.f821d / 24.0d);
    }

    public int u(int i2, int i3) {
        int i4 = new int[]{11, -21, 2, -6, 5, -4, 7, -8, -8}[i3] + i2;
        ((m) this.f437a).getClass();
        return m.J0(i4, 27);
    }

    public double u0() {
        ((m) this.f437a).getClass();
        double J02 = ((double) (m.J0(k() + 1, 27) * 800)) / 60.0d;
        C0010d0 d0Var = (C0010d0) this.f439c;
        return ((m) this.f437a).a1(J02, (d0Var.f821d / 24.0d) + d0Var.g.f1310a, 1, false) - (d0Var.f821d / 24.0d);
    }

    public double v(int i2) {
        if (((C0013e0) this.f440d).f834a == -1.0d) {
            a();
        }
        return ((N1) ((o) this.f442f).f27e).f538c[i2];
    }

    public double v0(int i2) {
        int k2 = k() + i2;
        ((m) this.f437a).getClass();
        double J02 = ((double) (m.J0(k2, 27) * 800)) / 60.0d;
        C0010d0 d0Var = (C0010d0) this.f439c;
        return ((m) this.f437a).a1(J02, (d0Var.f821d / 24.0d) + d0Var.g.f1310a, 1, false) - (d0Var.f821d / 24.0d);
    }

    public int w() {
        C0010d0 d0Var = (C0010d0) this.f439c;
        double d2 = (d0Var.f821d / 24.0d) + d0Var.g.f1310a;
        l lVar = new l();
        lVar.j(((m) this.f437a).b1(true, 0.0d, d2) - (d0Var.f821d / 24.0d));
        ((m) this.f437a).getClass();
        return m.J0(((int) (((o) this.f442f).l(0, lVar)[0] / 30.0d)) + 1, 12);
    }

    public double w0() {
        ((m) this.f437a).getClass();
        double I02 = m.I0(((double) (T() + 1)) * 12.0d, 360);
        C0010d0 d0Var = (C0010d0) this.f439c;
        return ((m) this.f437a).b1(false, I02, (d0Var.f821d / 24.0d) + d0Var.g.f1310a) - (d0Var.f821d / 24.0d);
    }

    public int x() {
        return new int[]{10, 11, 1, 2, 0, 5, 7, 6, 8, 3, 9, 4}[w()];
    }

    public double x0(int i2) {
        ((m) this.f437a).getClass();
        double I02 = m.I0(((double) (T() + i2)) * 12.0d, 360);
        C0010d0 d0Var = (C0010d0) this.f439c;
        return ((m) this.f437a).b1(false, I02, (d0Var.f821d / 24.0d) + d0Var.g.f1310a) - (d0Var.f821d / 24.0d);
    }

    public int[] y() {
        return new int[][]{new int[]{0, 3}, new int[]{13, 14}, new int[]{7, 20}, new int[]{10, 22}, new int[]{20, 21}, new int[]{23, 26}, new int[]{24, -1}, new int[]{2, 9}, new int[]{13, 15}, new int[]{0, 5}, new int[]{18, 21}, new int[]{1, 17}}[w()];
    }

    public double y0() {
        ((m) this.f437a).d0("EPHEMERIS");
        C0010d0 d0Var = (C0010d0) this.f439c;
        double d2 = (d0Var.f821d / 24.0d) + d0Var.g.f1310a;
        return ((m) this.f437a).e1(((double) (m.J0(e0() + 1, 27) * 800)) / 60.0d, d2) - (d0Var.f821d / 24.0d);
    }

    public int[] z() {
        return new int[][]{new int[]{7, 8, 22, 23}, new int[]{11, 26, -1, -1}, new int[]{12, 28, -1, -1}, new int[]{6, 20, -1, -1}, new int[]{1, 2, 16, 17}, new int[]{0, 1, 15, 16}, new int[]{9, 10, 24, 25}, new int[]{13, 19, -1, -1}, new int[]{6, 7, 21, 22}, new int[]{3, 4, 18, 19}, new int[]{1, 19, -1, -1}, new int[]{2, 18, -1, -1}}[w()];
    }

    public double z0(int i2) {
        int d02 = ((m) this.f437a).d0("EPHEMERIS") | 2228224;
        double J02 = (((double) (m.J0(e0() + i2, 27) * 800)) / 60.0d) + (g() * 2.0d);
        C0010d0 d0Var = (C0010d0) this.f439c;
        double d2 = d0Var.g.f1310a + (d0Var.f821d / 24.0d);
        return d0Var.f823f.j(new w(d0Var.f823f, 1, 0, d02, J02), d2, false) - (d0Var.f821d / 24.0d);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, H0.e0] */
    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, H0.d0] */
    public H(Context context, l lVar, double d2, double d3, double d4, double d5) {
        ? obj = new Object();
        obj.f834a = -1.0d;
        obj.f835b = -1.0d;
        obj.f836c = -1.0d;
        obj.f837d = -1.0d;
        obj.f838e = -1;
        obj.f839f = -1;
        this.f440d = obj;
        ? obj2 = new Object();
        this.f439c = obj2;
        m mVar = new m(context);
        this.f437a = mVar;
        this.f441e = new C0003b(context);
        lVar.getClass();
        obj2.f818a = lVar.f1315f;
        obj2.f823f = mVar.q0(lVar);
        obj2.g = lVar;
        obj2.f819b = d2;
        obj2.f820c = d3;
        obj2.f821d = d4;
        obj2.f822e = d5;
        this.f438b = context;
    }

    public H(Context context, String str) {
        this.f439c = "";
        this.f437a = new m(context);
        this.f439c = str;
        this.f438b = context;
        Log.d("BrahmaVed", "CHOOSE_ACCOUNT");
    }
}
