package H0;

import A.a;
import C0.m;
import I0.l;
import android.content.ContentValues;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.guruvashishta.brahmaved.R;
import java.lang.reflect.Array;
import java.util.Arrays;

/* renamed from: H0.u0  reason: case insensitive filesystem */
public class C0060u0 extends Fragment {
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2 = getArguments().getInt("day");
        int i3 = getArguments().getInt("month");
        int i4 = getArguments().getInt("year");
        double d2 = getArguments().getDouble("hour");
        ContentValues S = new m(getContext()).S();
        H h2 = new H(getContext(), new l(i4, i3, i2, d2), S.getAsDouble("longitude").doubleValue(), S.getAsDouble("latitude").doubleValue(), a.f(S, "gmt", -1.0d), S.getAsDouble("dst").doubleValue());
        View inflate = layoutInflater.inflate(R.layout.chart_table_holder, (ViewGroup) null);
        char c3 = 0;
        int i5 = 1;
        int[] iArr = {0, 5, 3, 1, 6, 4, 2};
        l lVar = new l();
        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.table);
        lVar.j(lVar.f1310a + (S.getAsDouble("gmt").doubleValue() / 24.0d));
        double d3 = lVar.f1315f;
        int i6 = 25;
        int[] iArr2 = new int[25];
        Arrays.fill(iArr2, 0);
        int[] iArr3 = new int[2];
        iArr3[1] = 4;
        iArr3[0] = 25;
        String[][] strArr = (String[][]) Array.newInstance(String.class, iArr3);
        int i7 = new int[]{0, 3, 6, 2, 5, 1, 4}[h2.c0()];
        strArr[0][0] = getResources().getString(R.string.slno);
        strArr[0][1] = getResources().getString(R.string.name);
        strArr[0][2] = getResources().getString(R.string.startTime);
        strArr[0][3] = getResources().getString(R.string.time);
        double K2 = ((h2.K() + 24.0d) - h2.R()) / 24.0d;
        double R2 = h2.R();
        if (d3 < R2) {
            d3 += 24.0d;
        }
        int i8 = 1;
        double d4 = R2 + K2;
        double d5 = R2;
        while (i8 < i6) {
            strArr[i8][c3] = String.valueOf(i8);
            strArr[i8][i5] = getResources().getStringArray(R.array.planets)[iArr[m.J0((i7 + i8) - i5, 7)]];
            double d6 = d5;
            strArr[i8][2] = m.v0(m.I0(d6, 24));
            int i9 = i7;
            double d7 = d4;
            strArr[i8][3] = m.v0(m.I0(d7, 24));
            if (d3 > d6 && d3 < d7) {
                iArr2[i8] = getResources().getColor(R.color.DARKPINK, (Resources.Theme) null);
            }
            d4 = d7 + K2;
            i8++;
            i5 = 1;
            d5 = d7;
            i7 = i9;
            i6 = 25;
            c3 = 0;
        }
        int dimension = (int) getResources().getDimension(R.dimen.dp30);
        int dimension2 = ((int) getResources().getDimension(R.dimen.dp110)) + ((int) getResources().getDimension(R.dimen.dp110)) + ((int) getResources().getDimension(R.dimen.dp110));
        C0003b bVar = new C0003b(getContext());
        C0071z zVar = new C0071z(getContext());
        zVar.b(new int[]{(int) getResources().getDimension(R.dimen.dp80), (int) getResources().getDimension(R.dimen.dp80), (int) getResources().getDimension(R.dimen.dp80), (int) getResources().getDimension(R.dimen.dp80)}, new int[]{dimension}, new boolean[]{true}, strArr);
        zVar.c(-16777216, bVar.g, new int[]{bVar.f735u}, new int[]{0}, new int[][]{new int[]{bVar.f734t}}, new int[]{bVar.f723h}, iArr2);
        zVar.draw(new Canvas(Bitmap.createBitmap(10, 10, Bitmap.Config.ARGB_8888)));
        linearLayout.removeAllViews();
        linearLayout.addView(zVar, dimension2, dimension * 26);
        return inflate;
    }
}
