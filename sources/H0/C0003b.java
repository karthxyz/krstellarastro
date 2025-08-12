package H0;

import android.content.Context;
import android.graphics.Color;
import com.guruvashishta.brahmaved.R;

/* renamed from: H0.b  reason: case insensitive filesystem */
public final class C0003b {

    /* renamed from: A  reason: collision with root package name */
    public final int[] f709A;

    /* renamed from: B  reason: collision with root package name */
    public final int[] f710B;

    /* renamed from: C  reason: collision with root package name */
    public final String[][] f711C;

    /* renamed from: D  reason: collision with root package name */
    public final String[][] f712D;

    /* renamed from: E  reason: collision with root package name */
    public final int[] f713E;
    public final int[] F;

    /* renamed from: G  reason: collision with root package name */
    public final double[] f714G;

    /* renamed from: H  reason: collision with root package name */
    public final int[] f715H;

    /* renamed from: I  reason: collision with root package name */
    public final double[] f716I;

    /* renamed from: a  reason: collision with root package name */
    public final int[] f717a = {0, 12, 17, 14, 11, 8, 16};

    /* renamed from: b  reason: collision with root package name */
    public final int[] f718b = {0, 0, 8, 12, 11, 8, 16};

    /* renamed from: c  reason: collision with root package name */
    public final int[] f719c = {2, 5, 3, 1, 0, 3, 5, 2, 4, 6, 6, 4};

    /* renamed from: d  reason: collision with root package name */
    public final int[] f720d = {0, 1, 9, 5, 3, 11, 6, 1, 7};

    /* renamed from: e  reason: collision with root package name */
    public final int[] f721e = {4, 1, 0, 5, 8, 6, 10};

    /* renamed from: f  reason: collision with root package name */
    public final int f722f;
    public final int g;

    /* renamed from: h  reason: collision with root package name */
    public final int f723h;

    /* renamed from: i  reason: collision with root package name */
    public final int f724i;

    /* renamed from: j  reason: collision with root package name */
    public final int f725j;

    /* renamed from: k  reason: collision with root package name */
    public final int f726k;

    /* renamed from: l  reason: collision with root package name */
    public final int f727l;

    /* renamed from: m  reason: collision with root package name */
    public final int f728m;
    public final int n;

    /* renamed from: o  reason: collision with root package name */
    public final int f729o;

    /* renamed from: p  reason: collision with root package name */
    public final int f730p;

    /* renamed from: q  reason: collision with root package name */
    public final int f731q;

    /* renamed from: r  reason: collision with root package name */
    public final int f732r;

    /* renamed from: s  reason: collision with root package name */
    public final int[] f733s = {0, 1, 4, 2, 5, 3, 6, 11};

    /* renamed from: t  reason: collision with root package name */
    public final int f734t = Color.parseColor("#000044");

    /* renamed from: u  reason: collision with root package name */
    public final int f735u = Color.parseColor("#FFA500");

    /* renamed from: v  reason: collision with root package name */
    public final int f736v;

    /* renamed from: w  reason: collision with root package name */
    public final int f737w;

    /* renamed from: x  reason: collision with root package name */
    public final int f738x;

    /* renamed from: y  reason: collision with root package name */
    public final int[][] f739y;

    /* renamed from: z  reason: collision with root package name */
    public final int[][] f740z;

    public C0003b(Context context) {
        Color.parseColor("#660000");
        Color.parseColor("#006600");
        this.f736v = Color.parseColor("#cdbe70");
        this.f737w = 1;
        this.f738x = -1;
        this.f739y = new int[][]{new int[]{6, 9}, new int[]{8, 11}, new int[]{4, 9}, new int[]{1, 10}, new int[]{2, 5}, new int[]{0, 4}, new int[]{3, 8}, new int[]{2, 5}, new int[]{4, 7}, new int[]{4, 7}, new int[]{8, 11}, new int[]{6, 9}, new int[]{1, 4}, new int[]{2, 5, 8, 11}, new int[]{-5, -5}, new int[]{6, 9}, new int[]{8, 11}, new int[]{4, 9}, new int[]{1, 10}, new int[]{2, 5}, new int[]{0, 4}, new int[]{3, 8}, new int[]{2, 5}, new int[]{4, 7}, new int[]{4, 7}, new int[]{8, 11}, new int[]{6, 9}, new int[]{1, 4}, new int[]{2, 5, 8, 11}, new int[]{-5, -5}};
        this.f740z = new int[][]{new int[]{0, 1, 1, 0, 1, -1, -1, -1, -1}, new int[]{1, 0, 0, 1, 0, 0, 0, -1, -1}, new int[]{1, 1, 0, -1, 1, 0, 0, -1, 1}, new int[]{1, -1, 0, 0, 0, 1, 0, 0, 0}, new int[]{1, 1, 1, -1, 0, -1, 0, 1, 0}, new int[]{-1, -1, 0, 1, 0, 0, 1, 1, 1}, new int[]{-1, -1, -1, 1, 0, 1, 0, 1, -1}, new int[]{-1, -1, -1, 0, 0, 1, 1, 0, -1}, new int[]{-1, -1, 1, 0, 0, 1, -1, -1, 0}};
        this.f709A = new int[]{8, 25, 22, 22, 21, 1, 4, 23, 18, 20, 20, 10};
        this.f710B = new int[]{21, 14, 18, 8, 19, 9, 24, 11, 23, 14, 19, 9};
        this.f711C = new String[][]{new String[]{"110100111110", "001001000110", "110100111110", "001011001111", "000011001010", "000001100001", "110100111110", " ", " ", "001101000111"}, new String[]{"001001110110", "101001101110", "011011000110", "101110110110", "110100110110", "001110101110", "001011000010", " ", " ", "001001000110"}, new String[]{"001011000110", "001001000010", "110100110110", "001011000010", "000001000111", "000001010011", "100100111110", " ", " ", "101001000110"}, new String[]{"000011001011", "010101010110", "110100111110", "101011001111", "000001010011", "111110011010", "110100111110", " ", " ", "110101010110"}, new String[]{"111100111110", "010010101010", "110100110110", "110111001110", "111100110110", "010011001110", "001011000001", " ", " ", "110111101110"}, new String[]{"000000010011", "111110011011", "001101001011", "001011001010", "000010011110", "111110011110", "001110011110", " ", " ", "111110011010"}, new String[]{"110100110110", "001001000010", "001011000111", "000001011111", "000011000011", "000001000011", "001011000010", " ", " ", "101101000110"}, new String[]{"111010110100", "101010111100", "011010000001", "010100110001", "101101010000", "000001100011", "001010100111", " ", " ", "001110001001"}, new String[]{" ", " ", " ", " ", " ", " ", " ", " ", " ", " "}, new String[]{"001101000111", "001001000111", "101001000110", "110101010110", "110111101110", "111110011000", "101101000110", " ", " ", "001001000110"}};
        this.f712D = new String[][]{new String[]{"110100111110", "001001000110", "110100111110", "001011001111", "000011001010", "000001100001", "110100111110", " ", " ", "001101000111"}, new String[]{"001001110110", "101001100110", "011011001110", "101110110110", "100100110111", "001110101110", "001011000010", " ", " ", "001001000110"}, new String[]{"001011000110", "001001000010", "110100110110", "001011000010", "000001000111", "000001010011", "100100111110", " ", " ", "101001000110"}, new String[]{"000011001011", "010101010110", "110100111110", "101011001111", "000001010011", "111110011010", "110100111110", " ", " ", "110101010110"}, new String[]{"111100111110", "010010101010", "110100110110", "110111001110", "111100110110", "010011001110", "001011000001", " ", " ", "110111101110"}, new String[]{"000000010011", "111110011011", "001011001011", "001011001010", "000010011110", "111110011110", "001110011110", " ", " ", "111110011010"}, new String[]{"110100110110", "001001000010", "001011000111", "000001011111", "000011000011", "000001000011", "001011000010", " ", " ", "101101000110"}, new String[]{"111010110100", "101010111100", "011010000001", "010100110001", "101101010000", "000001100011", "001010100111", " ", " ", "001110001001"}, new String[]{" ", " ", " ", " ", " ", " ", " ", " ", " ", " "}, new String[]{"001101000111", "001001000111", "101001000110", "110101010110", "110111101110", "111110011000", "101101000110", " ", " ", "001001000110"}};
        this.f713E = new int[]{8, 5, 0, 1, 2, 7, 4, 6, 3};
        this.F = new int[]{6, 10, 7, 17, 16, 20, 19, 18, 7};
        this.f714G = new double[]{6.5d, 6.0d, 5.0d, 7.0d, 6.5d, 5.5d, 5.0d};
        this.f715H = new int[]{3, 9, 3, 6, 6, 9, 0};
        this.f716I = new double[]{60.0d, 51.42d, 17.14d, 25.71d, 34.28d, 42.85d, 8.57d};
        this.f722f = (int) context.getResources().getDimension(R.dimen.sp1);
        this.g = (int) context.getResources().getDimension(R.dimen.dp2);
        this.f724i = (int) context.getResources().getDimension(R.dimen.sp10);
        this.f723h = (int) context.getResources().getDimension(R.dimen.sp12);
        this.f725j = (int) context.getResources().getDimension(R.dimen.dp5);
        this.f726k = (int) context.getResources().getDimension(R.dimen.dp30);
        this.f727l = (int) context.getResources().getDimension(R.dimen.dp110);
        this.n = (int) context.getResources().getDimension(R.dimen.dp5);
        this.f729o = (int) context.getResources().getDimension(R.dimen.dp5);
        this.f730p = (int) context.getResources().getDimension(R.dimen.dp5);
        this.f731q = (int) context.getResources().getDimension(R.dimen.dp5);
        this.f732r = (int) context.getResources().getDimension(R.dimen.dp20);
        this.f728m = (int) context.getResources().getDimension(R.dimen.sp14);
        context.getResources().getDimension(R.dimen.dp10);
    }
}
