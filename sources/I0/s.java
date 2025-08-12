package I0;

import com.google.api.client.googleapis.media.MediaHttpUploader;
import com.google.common.math.a;
import java.lang.reflect.Array;
import java.util.StringTokenizer;
import s.f;

public final class s {

    /* renamed from: m  reason: collision with root package name */
    public static final double[][] f1459m = {new double[]{8134.017132d, 84028.206305d}, new double[]{5043.0520035d, 0.3624445d}, new double[]{-0.00710733d, -4.039E-5d}, new double[]{2.71E-7d, -1.1E-7d}};
    public static final double[][] n = {new double[]{409.9d, 396.15d, 537.22d, 402.9d, 417.15d, 288.92d, 4043.0d, 306.0d, 277.0d, 203.0d}, new double[]{-6908.287473d, -3198.706291d, 1453.674527d, -857.748557d, 1173.231614d, -156.981465d, 371.83655d, -216.61904d, 193.691479d, 11.891524d}, new double[]{753.87278d, -247.805823d, 379.471484d, -53.880558d, -90.109153d, -353.60019d, -63.115353d, -28.248187d, 17.703387d, 38.911307d}, new double[]{-2845.175469d, 449.844989d, -1255.915323d, 886.736783d, 418.887514d, 997.912441d, -240.97971d, 76.541307d, -36.788069d, -170.964086d}, new double[]{-1704.720302d, -862.308358d, 447.832178d, -889.571909d, 190.402846d, -56.564991d, -296.222622d, -75.859952d, 67.473503d, 3.014055d}};

    /* renamed from: o  reason: collision with root package name */
    public static final double[][] f1460o = {new double[]{5851.607687d, -1600.8863d}, new double[]{-0.1189d, 1.1689818d}, new double[]{-2.8913E-4d, -2.0E-7d}, new double[]{1.01E-7d, -4.37E-7d}};

    /* renamed from: p  reason: collision with root package name */
    public static final double[][] f1461p = {new double[]{708.15d, 2309.0d, 1620.0d, 492.2d, 1183.0d, 622.0d, 882.0d, 547.0d}, new double[]{-5486.751211d, -17.127623d, -617.517403d, 413.44294d, 78.614193d, -180.732815d, -87.676083d, 46.140315d}, new double[]{-684.66156d, 2446.28388d, 399.671049d, -356.652376d, -186.387003d, -316.80007d, 198.296701d, 101.135679d}, new double[]{667.66673d, -2354.886252d, -428.152441d, 376.202861d, 184.778874d, 335.321713d, -185.138669d, -120.97283d}, new double[]{-5523.863691d, -549.74745d, -310.998056d, 421.535876d, -36.776172d, -145.278396d, -34.74445d, 22.885731d}};

    /* renamed from: q  reason: collision with root package name */
    public static final double[][] f1462q = {new double[]{5453.282155d, -73750.93035d}, new double[]{0.4252841d, -0.7675452d}, new double[]{-3.7173E-4d, -1.8725E-4d}, new double[]{-1.52E-7d, 2.31E-7d}};

    /* renamed from: r  reason: collision with root package name */
    public static final double[][] f1463r = {new double[]{256.75d, 708.15d, 274.2d, 241.45d, 2309.0d, 492.2d, 396.1d, 288.9d, 231.1d, 1610.0d, 620.0d, 157.87d, 220.3d, 1200.0d}, new double[]{-819.940624d, -8444.676815d, 2600.009459d, 2755.17563d, -167.659835d, 871.855056d, 44.769698d, -512.313065d, -819.415595d, -538.071099d, -189.793622d, -402.922932d, 179.516345d, -9.814756d}, new double[]{75004.344875d, 624.033993d, 1251.136893d, -1102.212834d, -2660.66498d, 699.291817d, 153.16722d, -950.865637d, 499.754645d, -145.18821d, 558.116553d, -23.923029d, -165.405086d, 9.344131d}, new double[]{81491.287984d, 787.163481d, 1251.296102d, -1257.950837d, -2966.79973d, 639.744522d, 131.600209d, -445.040117d, 584.522874d, -89.756563d, 524.42963d, -13.549067d, -210.157124d, -44.919798d}, new double[]{1558.515853d, 7774.939698d, -2219.534038d, -2523.969396d, 247.850422d, -846.485643d, -1393.124055d, 368.526116d, 749.045012d, 444.704518d, 235.934465d, 374.049623d, -171.33018d, -22.899655d}};

    /* renamed from: s  reason: collision with root package name */
    public static final short[] f1464s = {0, 0, 0, 0, 2, 2062, 2, -895, 5, -2, 0, 2, 0, 1, 46, 0, -24, 0, 2, 0, -2, 0, 0, 11, 0, 0, 0, -2, 0, 2, 0, 2, -3, 0, 1, 0, 1, -1, 0, -1, 0, -3, 0, 0, 0, 0, -2, 2, -2, 1, -2, 0, 1, 0, 2, 0, -2, 0, 1, 1, 0, 0, 0, 0, 0, 2, -2, 2, -13187, -16, 5736, -31, 0, 1, 0, 0, 0, 1426, -34, 54, -1, 0, 1, 2, -2, 2, -517, 12, 224, -6, 0, -1, 2, -2, 2, 217, -5, -95, 3, 0, 0, 2, -2, 1, 129, 1, -70, 0, 2, 0, 0, -2, 0, 48, 0, 1, 0, 0, 0, 2, -2, 0, -22, 0, 0, 0, 0, 2, 0, 0, 0, 17, -1, 0, 0, 0, 1, 0, 0, 1, -15, 0, 9, 0, 0, 2, 2, -2, 2, -16, 1, 7, 0, 0, -1, 0, 0, 1, -12, 0, 6, 0, -2, 0, 0, 2, 1, -6, 0, 3, 0, 0, -1, 2, -2, 1, -5, 0, 3, 0, 2, 0, 0, -2, 1, 4, 0, -2, 0, 0, 1, 2, -2, 1, 4, 0, -2, 0, 1, 0, 0, -1, 0, -4, 0, 0, 0, 2, 1, 0, -2, 0, 1, 0, 0, 0, 0, 0, -2, 2, 1, 1, 0, 0, 0, 0, 1, -2, 2, 0, -1, 0, 0, 0, 0, 1, 0, 0, 2, 1, 0, 0, 0, -1, 0, 0, 1, 1, 1, 0, 0, 0, 0, 1, 2, -2, 0, -1, 0, 0, 0, 0, 0, 2, 0, 2, -2274, -2, 977, -5, 1, 0, 0, 0, 0, 712, 1, -7, 0, 0, 0, 2, 0, 1, -386, -4, 200, 0, 1, 0, 2, 0, 2, -301, 0, 129, -1, 1, 0, 0, -2, 0, -158, 0, -1, 0, -1, 0, 2, 0, 2, 123, 0, -53, 0, 0, 0, 0, 2, 0, 63, 0, -2, 0, 1, 0, 0, 0, 1, 63, 1, -33, 0, -1, 0, 0, 0, 1, -58, -1, 32, 0, -1, 0, 2, 2, 2, -59, 0, 26, 0, 1, 0, 2, 0, 1, -51, 0, 27, 0, 0, 0, 2, 2, 2, -38, 0, 16, 0, 2, 0, 0, 0, 0, 29, 0, -1, 0, 1, 0, 2, -2, 2, 29, 0, -12, 0, 2, 0, 2, 0, 2, -31, 0, 13, 0, 0, 0, 2, 0, 0, 26, 0, -1, 0, -1, 0, 2, 0, 1, 21, 0, -10, 0, -1, 0, 0, 2, 1, 16, 0, -8, 0, 1, 0, 0, -2, 1, -13, 0, 7, 0, -1, 0, 2, 2, 1, -10, 0, 5, 0, 1, 1, 0, -2, 0, -7, 0, 0, 0, 0, 1, 2, 0, 2, 7, 0, -3, 0, 0, -1, 2, 0, 2, -7, 0, 3, 0, 1, 0, 2, 2, 2, -8, 0, 3, 0, 1, 0, 0, 2, 0, 6, 0, 0, 0, 2, 0, 2, -2, 2, 6, 0, -3, 0, 0, 0, 0, 2, 1, -6, 0, 3, 0, 0, 0, 2, 2, 1, -7, 0, 3, 0, 1, 0, 2, -2, 1, 6, 0, -3, 0, 0, 0, 0, -2, 1, -5, 0, 3, 0, 1, -1, 0, 0, 0, 5, 0, 0, 0, 2, 0, 2, 0, 1, -5, 0, 3, 0, 0, 1, 0, -2, 0, -4, 0, 0, 0, 1, 0, -2, 0, 0, 4, 0, 0, 0, 0, 0, 0, 1, 0, -4, 0, 0, 0, 1, 1, 0, 0, 0, -3, 0, 0, 0, 1, 0, 2, 0, 0, 3, 0, 0, 0, 1, -1, 2, 0, 2, -3, 0, 1, 0, -1, -1, 2, 2, 2, -3, 0, 1, 0, -2, 0, 0, 0, 1, -2, 0, 1, 0, 3, 0, 2, 0, 2, -3, 0, 1, 0, 0, -1, 2, 2, 2, -3, 0, 1, 0, 1, 1, 2, 0, 2, 2, 0, -1, 0, -1, 0, 2, -2, 1, -2, 0, 1, 0, 2, 0, 0, 0, 1, 2, 0, -1, 0, 1, 0, 0, 0, 2, -2, 0, 1, 0, 3, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 2, 1, 2, 2, 0, -1, 0, -1, 0, 0, 0, 2, 1, 0, -1, 0, 1, 0, 0, -4, 0, -1, 0, 0, 0, -2, 0, 2, 2, 2, 1, 0, -1, 0, -1, 0, 2, 4, 2, -2, 0, 1, 0, 2, 0, 0, -4, 0, -1, 0, 0, 0, 1, 1, 2, -2, 2, 1, 0, -1, 0, 1, 0, 2, 2, 1, -1, 0, 1, 0, -2, 0, 2, 4, 2, -1, 0, 1, 0, -1, 0, 4, 0, 2, 1, 0, 0, 0, 1, -1, 0, -2, 0, 1, 0, 0, 0, 2, 0, 2, -2, 1, 1, 0, -1, 0, 2, 0, 2, 2, 2, -1, 0, 0, 0, 1, 0, 0, 2, 1, -1, 0, 0, 0, 0, 0, 4, -2, 2, 1, 0, 0, 0, 3, 0, 2, -2, 2, 1, 0, 0, 0, 1, 0, 2, -2, 0, -1, 0, 0, 0, 0, 1, 2, 0, 1, 1, 0, 0, 0, -1, -1, 0, 2, 1, 1, 0, 0, 0, 0, 0, -2, 0, 1, -1, 0, 0, 0, 0, 0, 2, -1, 2, -1, 0, 0, 0, 0, 1, 0, 2, 0, -1, 0, 0, 0, 1, 0, -2, -2, 0, -1, 0, 0, 0, 0, -1, 2, 0, 1, -1, 0, 0, 0, 1, 1, 0, -2, 1, -1, 0, 0, 0, 1, 0, -2, 2, 0, -1, 0, 0, 0, 2, 0, 0, 2, 0, 1, 0, 0, 0, 0, 0, 2, 4, 2, -1, 0, 0, 0, 0, 1, 0, 1, 0, 1, 0, 0, 0, 101, 0, 0, 0, 1, -725, 0, 213, 0, 101, 1, 0, 0, 0, 523, 0, 208, 0, 101, 0, 2, -2, 2, 102, 0, -41, 0, 101, 0, 2, 0, 2, -81, 0, 32, 0, 102, 0, 0, 0, 1, 417, 0, 224, 0, 102, 1, 0, 0, 0, 61, 0, -24, 0, 102, 0, 2, -2, 2, -118, 0, -47, 0, -99};

    /* renamed from: t  reason: collision with root package name */
    public static final int[] f1465t = {0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, -2, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, -2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, -2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 2, -2, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 2, -2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4, -4, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, -1, 1, 0, -8, 12, 0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 2, 0, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 2, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, -2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, -2, 2, -3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, -2, 2, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8, -13, 0, 0, 0, 0, 0, -1, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 0, -2, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, -2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 2, -2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, -2, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4, -2, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, -2, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, -2, 0, -3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, -2, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    /* renamed from: a  reason: collision with root package name */
    public final q f1466a;

    /* renamed from: b  reason: collision with root package name */
    public final double[] f1467b = {36.726d, 36.627d, 36.595d, 36.578d, 36.64d, 36.659d, 36.731d, 36.765d, 36.662d, 36.555d, 36.335d, 36.321d, 36.354d, 36.227d, 36.289d, 36.348d, 36.257d, 36.163d, 35.979d, 35.896d, 35.842d, 35.825d, 35.912d, 35.95d, 36.093d, 36.191d, 36.009d, 35.943d, 35.875d, 35.771d, 35.788d, 35.753d, 35.822d, 35.866d, 35.771d, 35.732d, 35.543d, 35.498d, 35.449d, 35.409d, 35.497d, 35.556d, 35.672d, 35.76d, 35.596d, 35.565d, 35.51d, 35.394d, 35.385d, 35.375d, 35.415d};

    /* renamed from: c  reason: collision with root package name */
    public final double[] f1468c = {-8.66E-10d, -4.759E-8d, 2.424E-7d, 1.3095E-5d, 1.7451E-4d, -0.0018055d, -0.235316d, 0.076d, 110.5407d, 50287.7d};

    /* renamed from: d  reason: collision with root package name */
    public final double[] f1469d = {6.6402E-16d, -2.69151E-15d, -1.547021E-12d, 7.521313E-12d, 1.9E-10d, -3.54E-9d, -1.8103E-7d, 1.26E-7d, 7.436169E-5d, -0.04207794833d, 3.052115282424d};

    /* renamed from: e  reason: collision with root package name */
    public final double[] f1470e = {1.2147E-16d, 7.3759E-17d, -8.26287E-14d, 2.50341E-13d, 2.4650839E-11d, -5.4000441E-11d, 1.32115526E-9d, -6.012E-7d, -1.62442E-5d, 0.00227850649d, 0.0d};

    /* renamed from: f  reason: collision with root package name */
    public final double[] f1471f = {-8.66E-10d, -4.759E-8d, 2.424E-7d, 1.3095E-5d, 1.7451E-4d, -0.0018055d, -0.235316d, 0.07732d, 111.2022d, 50288.2d};
    public final double[] g = {6.6402E-16d, -2.69151E-15d, -1.547021E-12d, 7.521313E-12d, 1.9E-10d, -3.54E-9d, -1.8103E-7d, 2.579E-8d, 7.4379679E-5d, -0.04207829d, 3.0521126906d};

    /* renamed from: h  reason: collision with root package name */
    public final double[] f1472h = {1.2147E-16d, 7.3759E-17d, -8.26287E-14d, 2.50341E-13d, 2.4650839E-11d, -5.4000441E-11d, 1.32115526E-9d, -5.99908E-7d, -1.624383E-5d, 0.002278492868d, 0.0d};

    /* renamed from: i  reason: collision with root package name */
    public final double[] f1473i = {-8.66E-10d, -4.759E-8d, 2.424E-7d, 1.3095E-5d, 1.7451E-4d, -0.0018055d, -0.235316d, 0.07732d, 111.1971d, 50290.966d};

    /* renamed from: j  reason: collision with root package name */
    public final double[] f1474j = {6.6402E-16d, -2.69151E-15d, -1.547021E-12d, 7.521313E-12d, 6.3190131E-10d, -3.48388152E-9d, -1.813065896E-7d, 2.75036225E-8d, 7.4394531426E-5d, -0.042078604317d, 3.052112654975d};

    /* renamed from: k  reason: collision with root package name */
    public final double[] f1475k = {1.2147E-16d, 7.3759E-17d, -8.26287E-14d, 2.50341E-13d, 2.4650839E-11d, -5.4000441E-11d, 1.32115526E-9d, -5.998737027E-7d, -1.6242797091E-5d, 0.002278495537d, 0.0d};

    /* renamed from: l  reason: collision with root package name */
    public final double[] f1476l = {2640.96d, -0.39d, 63.52d, -0.02d, 11.75d, 0.01d, 11.21d, 0.01d, -4.55d, 0.0d, 2.02d, 0.0d, 1.98d, 0.0d, -1.72d, 0.0d, -1.41d, -0.01d, -1.26d, -0.01d, -0.63d, 0.0d, -0.63d, 0.0d, 0.46d, 0.0d, 0.45d, 0.0d, 0.36d, 0.0d, -0.24d, -0.12d, 0.32d, 0.0d, 0.28d, 0.0d, 0.27d, 0.0d, 0.26d, 0.0d, -0.21d, 0.0d, 0.19d, 0.0d, 0.18d, 0.0d, -0.1d, 0.05d, 0.15d, 0.0d, -0.14d, 0.0d, 0.14d, 0.0d, -0.14d, 0.0d, 0.14d, 0.0d, 0.13d, 0.0d, -0.11d, 0.0d, 0.11d, 0.0d, 0.11d, 0.0d};

    public s(q qVar) {
        this.f1466a = qVar;
        if (qVar == null) {
            this.f1466a = new q();
        }
    }

    public static void A(double[] dArr, int i2, double[] dArr2, int i3) {
        int i4 = i2 + 1;
        double cos = Math.cos(dArr[i4]);
        int i5 = i2 + 2;
        double[] dArr3 = {Math.cos(dArr[i2]) * dArr[i5] * cos, Math.sin(dArr[i2]) * dArr[i5] * cos, Math.sin(dArr[i4]) * dArr[i5]};
        dArr2[i3] = dArr3[0];
        dArr2[i3 + 1] = dArr3[1];
        dArr2[i3 + 2] = dArr3[2];
    }

    public static void B(double[] dArr, double[] dArr2, int i2) {
        double[] dArr3 = dArr;
        double[] dArr4 = dArr2;
        int i3 = i2;
        double[] dArr5 = new double[6];
        if (dArr3[3] == 0.0d && dArr3[4] == 0.0d && dArr3[5] == 0.0d) {
            dArr4[i3 + 5] = 0.0d;
            dArr4[i3 + 4] = 0.0d;
            dArr4[i3 + 3] = 0.0d;
            A(dArr3, 0, dArr4, i3);
            return;
        }
        double cos = Math.cos(dArr3[0]);
        double sin = Math.sin(dArr3[0]);
        double cos2 = Math.cos(dArr3[1]);
        double sin2 = Math.sin(dArr3[1]);
        double d2 = dArr3[2];
        double d3 = d2 * cos2 * cos;
        dArr5[0] = d3;
        double d4 = d2 * cos2 * sin;
        dArr5[1] = d4;
        dArr5[2] = d2 * sin2;
        double d5 = dArr3[2];
        double sqrt = Math.sqrt((d4 * d4) + (d3 * d3));
        double d6 = dArr3[5];
        dArr5[5] = d6;
        double d7 = dArr3[4] * d5;
        dArr5[4] = d7;
        dArr4[i3 + 5] = (d7 * cos2) + (d6 * sin2);
        double d8 = (cos2 * dArr5[5]) - (sin2 * dArr5[4]);
        dArr5[3] = d8;
        double d9 = dArr3[3] * sqrt;
        dArr5[4] = d9;
        dArr4[i3 + 3] = (d8 * cos) - (d9 * sin);
        dArr4[i3 + 4] = (cos * dArr5[4]) + (sin * dArr5[3]);
        dArr4[i3] = dArr5[0];
        dArr4[i3 + 1] = dArr5[1];
        dArr4[i3 + 2] = dArr5[2];
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0051, code lost:
        return 0.0d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized double a(java.lang.String r5) {
        /*
            java.lang.Class<I0.s> r0 = I0.s.class
            monitor-enter(r0)
            java.lang.String r5 = r5.trim()     // Catch:{ all -> 0x0022 }
            r1 = 0
            r2 = r1
        L_0x0009:
            int r3 = r5.length()     // Catch:{ all -> 0x0022 }
            r4 = 46
            if (r2 >= r3) goto L_0x0027
            char r3 = r5.charAt(r2)     // Catch:{ all -> 0x0022 }
            boolean r3 = java.lang.Character.isDigit(r3)     // Catch:{ all -> 0x0022 }
            if (r3 != 0) goto L_0x0024
            char r3 = r5.charAt(r2)     // Catch:{ all -> 0x0022 }
            if (r3 != r4) goto L_0x0027
            goto L_0x0024
        L_0x0022:
            r5 = move-exception
            goto L_0x0054
        L_0x0024:
            int r2 = r2 + 1
            goto L_0x0009
        L_0x0027:
            java.lang.String r5 = r5.substring(r1, r2)     // Catch:{ all -> 0x0022 }
            java.lang.String r5 = r5.trim()     // Catch:{ all -> 0x0022 }
            int r1 = r5.length()     // Catch:{ all -> 0x0022 }
            if (r1 == 0) goto L_0x0050
            r1 = 32
            java.lang.String r1 = r5.replace(r4, r1)     // Catch:{ all -> 0x0022 }
            java.lang.String r1 = r1.trim()     // Catch:{ all -> 0x0022 }
            int r1 = r1.length()     // Catch:{ all -> 0x0022 }
            if (r1 != 0) goto L_0x0046
            goto L_0x0050
        L_0x0046:
            java.lang.Double r5 = java.lang.Double.valueOf(r5)     // Catch:{ all -> 0x0022 }
            double r1 = r5.doubleValue()     // Catch:{ all -> 0x0022 }
            monitor-exit(r0)
            return r1
        L_0x0050:
            monitor-exit(r0)
            r0 = 0
            return r0
        L_0x0054:
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.s.a(java.lang.String):double");
    }

    public static double b(double d2, int i2) {
        if (d2 <= 0.0d) {
            throw null;
        } else if (d2 >= ((double) (i2 - 1))) {
            throw null;
        } else {
            Math.floor(d2);
            throw null;
        }
    }

    public static void c(double[] dArr, int i2, double d2, int i3, int i4) {
        double d3;
        double d4;
        double d5;
        double d6;
        int i5 = i4;
        double[] dArr2 = new double[3];
        if (d2 != 2451545.0d) {
            double d7 = (d2 - 2451545.0d) / 36525.0d;
            if (i5 == 1) {
                d3 = ((((((0.017998d * d7) + 0.30188d) * d7) + 2306.2181d) * d7) * 0.0174532925199433d) / 3600.0d;
                d4 = ((((((0.018203d * d7) + 1.09468d) * d7) + 2306.2181d) * d7) * 0.0174532925199433d) / 3600.0d;
                d5 = ((-0.041833d * d7) - 0.42665d) * d7;
                d6 = 2004.3109d;
            } else if (i5 == 2) {
                d3 = (((((((((((-2.0E-7d * d7) - 3.27E-5d) * d7) + 0.0179663d) * d7) + 0.3019015d) * d7) + 2306.0809506d) * d7) + 2.5976176d) * 0.0174532925199433d) / 3600.0d;
                d4 = (((((((((((-3.0E-7d * d7) - 4.7E-5d) * d7) + 0.0182237d) * d7) + 1.094779d) * d7) + 2306.0803226d) * d7) - 2.5976176d) * 0.0174532925199433d) / 3600.0d;
                d5 = ((((((-1.0E-7d * d7) - 6.01E-5d) * d7) - 0.0418251d) * d7) - 0.4269353d) * d7;
                d6 = 2004.1917476d;
            } else if (i5 == 3) {
                d3 = (((((((((((-3.173E-7d * d7) - 5.971E-6d) * d7) + 0.01801828d) * d7) + 0.2988499d) * d7) + 2306.083227d) * d7) + 2.650545d) * 0.0174532925199433d) / 3600.0d;
                d4 = (((((((((((-2.904E-7d * d7) - 2.8596E-5d) * d7) + 0.01826837d) * d7) + 1.0927348d) * d7) + 2306.077181d) * d7) - 2.650545d) * 0.0174532925199433d) / 3600.0d;
                d5 = ((((((-1.1274E-7d * d7) - 7.089E-6d) * d7) - 0.04182264d) * d7) - 0.4294934d) * d7;
                d6 = 2004.191903d;
            } else if (i5 == 4) {
                d3 = (((((((((((((-1.3E-10d * d7) - 3.04E-7d) * d7) - 5.708E-6d) * d7) + 0.01801752d) * d7) + 0.3023262d) * d7) + 2306.080472d) * d7) + 2.72767d) * 0.0174532925199433d) / 3600.0d;
                d4 = (((((((((((((-5.0E-11d * d7) - 2.486E-7d) * d7) - 2.8276E-5d) * d7) + 0.01826676d) * d7) + 1.0956768d) * d7) + 2306.07607d) * d7) - 2.72767d) * 0.0174532925199433d) / 3600.0d;
                d5 = ((((((((((9.0E-12d * d7) + 3.6E-10d) * d7) - 1.127E-7d) * d7) - 7.291E-6d) * d7) - 0.04182364d) * d7) - 0.426698d) * d7;
                d6 = 2004.190936d;
            } else {
                return;
            }
            double d8 = (((d5 + d6) * d7) * 0.0174532925199433d) / 3600.0d;
            double sin = Math.sin(d8);
            double cos = Math.cos(d8);
            double sin2 = Math.sin(d3);
            double cos2 = Math.cos(d3);
            double sin3 = Math.sin(d4);
            double cos3 = Math.cos(d4);
            double d9 = cos2 * cos;
            double d10 = sin2 * cos;
            double d11 = (d9 * cos3) - (sin2 * sin3);
            if (i3 < 0) {
                int i6 = i2 + 1;
                int i7 = i2 + 2;
                dArr2[0] = ((d11 * dArr[i2]) - (((cos2 * sin3) + (d10 * cos3)) * dArr[i6])) - ((sin * cos3) * dArr[i7]);
                dArr2[1] = ((((sin2 * cos3) + (d9 * sin3)) * dArr[i2]) - (((d10 * sin3) - (cos3 * cos2)) * dArr[i6])) - ((sin3 * sin) * dArr[i7]);
                dArr2[2] = (cos * dArr[i7]) + (((cos2 * sin) * dArr[i2]) - ((sin2 * sin) * dArr[i6]));
            } else {
                double d12 = (sin2 * cos3) + (d9 * sin3);
                int i8 = i2 + 1;
                int i9 = i2 + 2;
                dArr2[0] = (cos2 * sin * dArr[i9]) + (d12 * dArr[i8]) + (d11 * dArr[i2]);
                dArr2[1] = (((-((cos2 * sin3) + (d10 * cos3))) * dArr[i2]) - (((d10 * sin3) - (cos2 * cos3)) * dArr[i8])) - ((sin2 * sin) * dArr[i9]);
                dArr2[2] = (cos * dArr[i9]) + ((((-sin) * cos3) * dArr[i2]) - ((sin * sin3) * dArr[i8]));
            }
            for (int i10 = 0; i10 < 3; i10++) {
                dArr[i10 + i2] = dArr2[i10];
            }
        }
    }

    public static double e(double[] dArr) {
        double d2 = dArr[0];
        double d3 = dArr[1];
        double d4 = (d3 * d3) + (d2 * d2);
        double d5 = dArr[2];
        return (d5 * d5) + d4;
    }

    public static void f(double[] dArr, double d2, double[] dArr2) {
        double[] dArr3 = new double[6];
        double d3 = d2 * 0.0174532925199433d;
        for (int i2 = 0; i2 <= 1; i2++) {
            dArr3[i2] = dArr[i2];
        }
        dArr3[0] = dArr3[0] * 0.0174532925199433d;
        dArr3[1] = dArr3[1] * 0.0174532925199433d;
        dArr3[2] = 1.0d;
        for (int i3 = 3; i3 <= 5; i3++) {
            dArr3[i3] = 0.0d;
        }
        A(dArr3, 0, dArr3, 0);
        o(dArr3, d3, dArr3);
        m(dArr3, 0, dArr3, 0);
        dArr2[0] = dArr3[0] * 57.2957795130823d;
        dArr2[1] = dArr3[1] * 57.2957795130823d;
        dArr2[2] = dArr[2];
    }

    public static double g(double d2) {
        double d3 = d2 % 360.0d;
        if (Math.abs(d3) < 1.0E-13d) {
            d3 = 0.0d;
        }
        if (d3 < 0.0d) {
            return d3 + 360.0d;
        }
        return d3;
    }

    public static double h(double d2, double d3) {
        double g2 = g(d2 - d3);
        if (g2 >= 180.0d) {
            return g2 - 360.0d;
        }
        return g2;
    }

    public static double i(double d2, double d3) {
        double j2 = j(d2 - d3);
        if (j2 >= 3.141592653589793d) {
            return j2 - 6.283185307179586d;
        }
        return j2;
    }

    public static double j(double d2) {
        double d3 = d2 % 6.283185307179586d;
        if (Math.abs(d3) < 1.0E-13d) {
            d3 = 0.0d;
        }
        if (d3 < 0.0d) {
            return d3 + 6.283185307179586d;
        }
        return d3;
    }

    public static void m(double[] dArr, int i2, double[] dArr2, int i3) {
        double[] dArr3 = new double[3];
        double d2 = dArr[i2];
        if (d2 == 0.0d && dArr[i2 + 1] == 0.0d && dArr[i2 + 2] == 0.0d) {
            dArr2[i3 + 2] = 0.0d;
            dArr2[i3 + 1] = 0.0d;
            dArr2[i3] = 0.0d;
            return;
        }
        int i4 = i2 + 1;
        double d3 = dArr[i4];
        double d4 = (d3 * d3) + (d2 * d2);
        int i5 = i2 + 2;
        double d5 = dArr[i5];
        dArr3[2] = Math.sqrt((d5 * d5) + d4);
        double sqrt = Math.sqrt(d4);
        double atan2 = Math.atan2(dArr[i4], dArr[i2]);
        dArr3[0] = atan2;
        if (atan2 < 0.0d) {
            dArr3[0] = atan2 + 6.283185307179586d;
        }
        dArr3[1] = Math.atan(dArr[i5] / sqrt);
        dArr2[i3] = dArr3[0];
        dArr2[i3 + 1] = dArr3[1];
        dArr2[i3 + 2] = dArr3[2];
    }

    public static void n(double[] dArr, int i2, double[] dArr2, int i3) {
        double[] dArr3 = dArr;
        double[] dArr4 = dArr2;
        int i4 = i3;
        double[] dArr5 = new double[6];
        double[] dArr6 = new double[6];
        double d2 = dArr3[i2];
        if (d2 == 0.0d && dArr3[i2 + 1] == 0.0d && dArr3[i2 + 2] == 0.0d) {
            dArr4[i4 + 4] = 0.0d;
            dArr4[i4 + 3] = 0.0d;
            dArr4[i4 + 1] = 0.0d;
            dArr4[i4] = 0.0d;
            int i5 = i2 + 3;
            double d3 = dArr3[i5];
            double d4 = dArr3[i2 + 4];
            double d5 = (d4 * d4) + (d3 * d3);
            double d6 = dArr3[i2 + 5];
            dArr4[i4 + 5] = Math.sqrt((d6 * d6) + d5);
            m(dArr3, i5, dArr4, i4);
            dArr4[i4 + 2] = 0.0d;
            return;
        }
        int i6 = i2 + 3;
        if (dArr3[i6] == 0.0d && dArr3[i2 + 4] == 0.0d && dArr3[i2 + 5] == 0.0d) {
            dArr4[i4 + 5] = 0.0d;
            dArr4[i4 + 4] = 0.0d;
            dArr4[i4 + 3] = 0.0d;
            m(dArr, i2, dArr2, i3);
            return;
        }
        int i7 = i2 + 1;
        double d7 = dArr3[i7];
        double d8 = (d7 * d7) + (d2 * d2);
        int i8 = i2 + 2;
        double d9 = dArr3[i8];
        dArr6[2] = Math.sqrt((d9 * d9) + d8);
        double sqrt = Math.sqrt(d8);
        double atan2 = Math.atan2(dArr3[i7], dArr3[i2]);
        dArr6[0] = atan2;
        if (atan2 < 0.0d) {
            dArr6[0] = atan2 + 6.283185307179586d;
        }
        dArr6[1] = Math.atan(dArr3[i8] / sqrt);
        double d10 = dArr3[i2] / sqrt;
        double d11 = dArr3[i7] / sqrt;
        double d12 = dArr6[2];
        double d13 = sqrt / d12;
        double d14 = dArr3[i8] / d12;
        int i9 = i2 + 4;
        dArr5[3] = (dArr3[i9] * d11) + (dArr3[i6] * d10);
        double d15 = (dArr3[i9] * d10) + ((-dArr3[i6]) * d11);
        dArr5[4] = d15;
        dArr4[i4 + 3] = d15 / sqrt;
        double d16 = dArr5[3];
        int i10 = i2 + 5;
        double d17 = (dArr3[i10] * d13) + ((-d14) * d16);
        dArr5[4] = d17;
        dArr5[5] = (d14 * dArr3[i10]) + (d13 * d16);
        dArr4[i4 + 4] = d17 / dArr6[2];
        dArr4[i4 + 5] = dArr5[5];
        dArr4[i4] = dArr6[0];
        dArr4[i4 + 1] = dArr6[1];
        dArr4[i4 + 2] = dArr6[2];
    }

    public static void o(double[] dArr, double d2, double[] dArr2) {
        p(dArr, 0, dArr2, 0, d2);
    }

    public static void p(double[] dArr, int i2, double[] dArr2, int i3, double d2) {
        double sin = Math.sin(d2);
        double cos = Math.cos(d2);
        double d3 = dArr[i2];
        double d4 = dArr[i2 + 1];
        double d5 = dArr[i2 + 2];
        double[] dArr3 = {d3, (d5 * sin) + (d4 * cos), (d5 * cos) + ((-d4) * sin)};
        dArr2[i3] = dArr3[0];
        dArr2[i3 + 1] = dArr3[1];
        dArr2[i3 + 2] = dArr3[2];
    }

    public static void q(double[] dArr, int i2, double[] dArr2, int i3, double d2, double d3) {
        double d4 = dArr[i2];
        double d5 = dArr[i2 + 1];
        double d6 = dArr[i2 + 2];
        double d7 = d6 * d2;
        double[] dArr3 = {d4, d7 + (d5 * d3), (d6 * d3) + ((-d5) * d2)};
        dArr2[i3] = dArr3[0];
        dArr2[i3 + 1] = dArr3[1];
        dArr2[i3 + 2] = dArr3[2];
    }

    public static void r(int i2, double[] dArr, double[] dArr2, double[] dArr3) {
        int i3 = i2 + 2;
        double d2 = dArr[2];
        int i4 = i2 + 1;
        dArr3[0] = (dArr[1] * dArr2[i3]) - (dArr2[i4] * d2);
        double d3 = d2 * dArr2[i2];
        double d4 = dArr[0];
        dArr3[1] = d3 - (dArr2[i3] * d4);
        dArr3[2] = (d4 * dArr2[i4]) - (dArr[1] * dArr2[i2]);
    }

    public static int s(String str, String str2, String[] strArr) {
        if (str.indexOf(10) >= 0) {
            str = str.substring(0, str.indexOf(10));
        }
        if (str.indexOf(13) >= 0) {
            str = str.substring(0, str.indexOf(13));
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str, str2, true);
        int i2 = 0;
        while (stringTokenizer.hasMoreTokens() && i2 < 20) {
            String nextToken = stringTokenizer.nextToken();
            while (nextToken.endsWith("\\") && stringTokenizer.hasMoreTokens()) {
                nextToken = nextToken.substring(0, nextToken.length() - 1) + stringTokenizer.nextToken();
                if (stringTokenizer.hasMoreTokens()) {
                    StringBuilder b3 = f.b(nextToken);
                    b3.append(stringTokenizer.nextToken());
                    nextToken = b3.toString();
                }
            }
            strArr[i2] = nextToken;
            i2++;
            if (stringTokenizer.hasMoreTokens()) {
                stringTokenizer.nextToken();
            }
        }
        strArr[19] = "";
        while (stringTokenizer.hasMoreTokens()) {
            strArr[19] = strArr[19] + stringTokenizer.nextToken();
        }
        if (i2 < 20) {
            strArr[i2] = null;
        }
        return i2;
    }

    public static double t(double[] dArr, double[] dArr2) {
        double d2 = dArr[0];
        double d3 = dArr[1];
        double d4 = dArr2[1] * d3;
        double d5 = dArr[2];
        double d6 = dArr2[2] * d5;
        double sqrt = Math.sqrt((d5 * d5) + (d3 * d3) + (d2 * d2));
        double d7 = dArr2[0];
        double d8 = dArr2[1];
        double d9 = dArr2[2];
        double d10 = (d6 + (d4 + (dArr2[0] * d2))) / sqrt;
        double sqrt2 = d10 / Math.sqrt((d9 * d9) + ((d8 * d8) + (d7 * d7)));
        if (sqrt2 > 1.0d) {
            sqrt2 = 1.0d;
        }
        if (sqrt2 < -1.0d) {
            return -1.0d;
        }
        return sqrt2;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0086  */
    public static java.lang.String v(int r7) {
        /*
            java.lang.String r0 = ".se1"
            r1 = 1
            switch(r7) {
                case 0: goto L_0x0053;
                case 1: goto L_0x0050;
                case 2: goto L_0x0053;
                case 3: goto L_0x0053;
                case 4: goto L_0x0053;
                case 5: goto L_0x0053;
                case 6: goto L_0x0053;
                case 7: goto L_0x0053;
                case 8: goto L_0x0053;
                case 9: goto L_0x0053;
                case 10: goto L_0x0053;
                case 11: goto L_0x0006;
                case 12: goto L_0x004d;
                case 13: goto L_0x004d;
                case 14: goto L_0x004d;
                case 15: goto L_0x004d;
                case 16: goto L_0x004d;
                case 17: goto L_0x004d;
                default: goto L_0x0006;
            }
        L_0x0006:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "00000"
            r2.<init>(r3)
            int r7 = r7 + -10000
            r2.append(r7)
            java.lang.String r2 = r2.toString()
            int r3 = r2.length()
            int r3 = r3 + -6
            java.lang.String r2 = r2.substring(r3)
            r3 = 99999(0x1869f, float:1.40128E-40)
            if (r7 > r3) goto L_0x002c
            java.lang.String r2 = r2.substring(r1)
            java.lang.String r1 = "se"
            goto L_0x002e
        L_0x002c:
            java.lang.String r1 = "s"
        L_0x002e:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "ast"
            r3.<init>(r4)
            int r7 = r7 / 1000
            r3.append(r7)
            java.lang.String r7 = I0.q.f1432r
            r3.append(r7)
            r3.append(r1)
            r3.append(r2)
            r3.append(r0)
            java.lang.String r7 = r3.toString()
            return r7
        L_0x004d:
            java.lang.String r7 = "seas"
            goto L_0x0055
        L_0x0050:
            java.lang.String r7 = "semo"
            goto L_0x0055
        L_0x0053:
            java.lang.String r7 = "sepl"
        L_0x0055:
            I0.l r2 = new I0.l
            r3 = 4702531346679988224(0x4142bf5840000000, double:2457264.5)
            r2.<init>(r3)
            double r3 = r2.f1310a
            r5 = 4702205322154999808(0x414196d3c0000000, double:2305447.5)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 < 0) goto L_0x006e
            r2.g(r1)
            goto L_0x0072
        L_0x006e:
            r3 = 0
            r2.g(r3)
        L_0x0072:
            int r2 = r2.f1312c
            if (r2 >= 0) goto L_0x0077
            r1 = -1
        L_0x0077:
            int r3 = r2 / 100
            if (r1 >= 0) goto L_0x0081
            int r2 = r2 % 100
            if (r2 == 0) goto L_0x0081
        L_0x007f:
            int r3 = r3 + -1
        L_0x0081:
            int r1 = r3 % 6
            if (r1 == 0) goto L_0x0086
            goto L_0x007f
        L_0x0086:
            if (r3 >= 0) goto L_0x008f
            java.lang.String r1 = "m"
        L_0x008a:
            java.lang.String r7 = r7.concat(r1)
            goto L_0x0092
        L_0x008f:
            java.lang.String r1 = "_"
            goto L_0x008a
        L_0x0092:
            int r1 = java.lang.Math.abs(r3)
            java.lang.StringBuilder r7 = s.f.b(r7)
            r2 = 10
            if (r1 >= r2) goto L_0x00a1
            java.lang.String r2 = "0"
            goto L_0x00a3
        L_0x00a1:
            java.lang.String r2 = ""
        L_0x00a3:
            r7.append(r2)
            r7.append(r1)
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.s.v(int):java.lang.String");
    }

    public static void w(double[] dArr, double d2, double[] dArr2) {
        double[] dArr3 = dArr;
        double[] dArr4 = dArr2;
        double d3 = (d2 - 2451545.0d) / 36525.0d;
        double d4 = 0.0d;
        double d5 = 0.0d;
        for (int i2 = 0; i2 < 10; i2++) {
            double[][] dArr5 = n;
            double d6 = (6.283185307179586d * d3) / dArr5[0][i2];
            double sin = Math.sin(d6);
            double cos = Math.cos(d6);
            d4 = a.d(sin, dArr5[3][i2], cos * dArr5[1][i2], d4);
            d5 = a.d(sin, dArr5[4][i2], cos * dArr5[2][i2], d5);
        }
        double d7 = 1.0d;
        for (int i3 = 0; i3 < 4; i3++) {
            double[] dArr6 = f1459m[i3];
            d4 += dArr6[0] * d7;
            d5 = (dArr6[1] * d7) + d5;
            d7 *= d3;
        }
        double d8 = d4 * 4.848136811095361E-6d;
        double d9 = d5 * 4.848136811095361E-6d;
        if (dArr3 != null && dArr3.length > 0) {
            dArr3[0] = d8;
        }
        if (dArr4 != null && dArr4.length > 0) {
            dArr4[0] = d9;
        }
    }

    public static double x(double d2) {
        double d3 = d2 % 6.283185307179586d;
        if (d3 < 0.0d) {
            return d3 + 6.283185307179586d;
        }
        return d3;
    }

    public final void C(double[] dArr, int i2, double d2, int i3, int i4) {
        double d3 = (d2 - 2451545.0d) / 36525.0d;
        int[] iArr = this.f1466a.f1448q;
        int i5 = iArr[0];
        int i6 = iArr[1];
        int i7 = iArr[5];
        if (i5 == 0) {
            i5 = 8;
        }
        if (i6 == 0) {
            i6 = 8;
        }
        if ((i3 & MediaHttpUploader.MINIMUM_CHUNK_SIZE) != 0) {
            c(dArr, i2, d2, i4, 1);
        } else if (i6 == 1 && Math.abs(d3) <= 2.0d) {
            c(dArr, i2, d2, i4, 1);
        } else if (i5 == 1) {
            c(dArr, i2, d2, i4, 1);
        } else if (i6 == 2 && Math.abs(d3) <= 2.0d) {
            c(dArr, i2, d2, i4, 2);
        } else if (i5 == 2) {
            c(dArr, i2, d2, i4, 2);
        } else if (i6 == 3 && Math.abs(d3) <= 75.0d) {
            c(dArr, i2, d2, i4, 3);
        } else if (i5 == 3) {
            c(dArr, i2, d2, i4, 3);
        } else if (i5 == 4) {
            c(dArr, i2, d2, i4, 4);
        } else if (i5 == 5) {
            d(dArr, i2, d2, i3, i4, 5);
        } else if (i5 == 6) {
            d(dArr, i2, d2, i3, i4, 6);
        } else {
            double[] dArr2 = new double[3];
            if (d2 != 2451545.0d) {
                double[] dArr3 = new double[3];
                double[] dArr4 = new double[3];
                double d4 = 0.0d;
                double d5 = 0.0d;
                double d6 = 0.0d;
                for (int i8 = 0; i8 < 14; i8++) {
                    double[][] dArr5 = f1463r;
                    double d7 = (6.283185307179586d * d3) / dArr5[0][i8];
                    double sin = Math.sin(d7);
                    double cos = Math.cos(d7);
                    d5 = a.d(sin, dArr5[3][i8], cos * dArr5[1][i8], d5);
                    d6 = a.d(sin, dArr5[4][i8], cos * dArr5[2][i8], d6);
                }
                double d8 = 1.0d;
                for (int i9 = 0; i9 < 4; i9++) {
                    double[] dArr6 = f1462q[i9];
                    d5 = (dArr6[0] * d8) + d5;
                    d6 = (dArr6[1] * d8) + d6;
                    d8 *= d3;
                }
                double d9 = d5 * 4.848136811095361E-6d;
                double d10 = d6 * 4.848136811095361E-6d;
                dArr3[0] = d9;
                dArr3[1] = d10;
                double d11 = (d10 * d10) + (d9 * d9);
                if (d11 < 1.0d) {
                    dArr3[2] = Math.sqrt(1.0d - d11);
                } else {
                    dArr3[2] = 0.0d;
                }
                double d12 = 0.0d;
                double d13 = 0.0d;
                for (int i10 = 0; i10 < 8; i10++) {
                    double[][] dArr7 = f1461p;
                    double d14 = (d3 * 6.283185307179586d) / dArr7[0][i10];
                    double sin2 = Math.sin(d14);
                    double cos2 = Math.cos(d14);
                    d12 = a.d(sin2, dArr7[3][i10], cos2 * dArr7[1][i10], d12);
                    d13 = a.d(sin2, dArr7[4][i10], cos2 * dArr7[2][i10], d13);
                }
                double d15 = 1.0d;
                for (int i11 = 0; i11 < 4; i11++) {
                    double[] dArr8 = f1460o[i11];
                    d12 = (dArr8[0] * d15) + d12;
                    d13 = (dArr8[1] * d15) + d13;
                    d15 *= d3;
                }
                double d16 = d12 * 4.848136811095361E-6d;
                double d17 = d13 * 4.848136811095361E-6d;
                double d18 = (1.0d - (d16 * d16)) - (d17 * d17);
                if (d18 >= 0.0d) {
                    d4 = Math.sqrt(d18);
                }
                double sin3 = Math.sin(0.40909260060058295d);
                double cos3 = Math.cos(0.40909260060058295d);
                double d19 = -d17;
                r(0, dArr3, new double[]{d16, (d19 * cos3) - (d4 * sin3), (d4 * cos3) + (d19 * sin3)}, dArr4);
                double d20 = dArr4[0];
                double d21 = dArr4[1];
                double d22 = (d21 * d21) + (d20 * d20);
                double d23 = dArr4[2];
                double sqrt = Math.sqrt((d23 * d23) + d22);
                double[] dArr9 = {dArr4[0] / sqrt, dArr4[1] / sqrt, dArr4[2] / sqrt};
                r(0, dArr3, dArr9, dArr4);
                double[] dArr10 = {dArr9[0], dArr9[1], dArr9[2], dArr4[0], dArr4[1], dArr4[2], dArr3[0], dArr3[1], dArr3[2]};
                if (i4 == -1) {
                    int i12 = 0;
                    int i13 = 0;
                    while (i12 <= 2) {
                        dArr2[i12] = (dArr[i2 + 2] * dArr10[i13 + 2]) + (dArr[i2 + 1] * dArr10[i13 + 1]) + (dArr[i2] * dArr10[i13]);
                        i12++;
                        i13 = i12 * 3;
                    }
                } else {
                    for (int i14 = 0; i14 <= 2; i14++) {
                        dArr2[i14] = (dArr[i2 + 2] * dArr10[i14 + 6]) + (dArr[i2 + 1] * dArr10[i14 + 3]) + (dArr[i2] * dArr10[i14]);
                    }
                }
                for (int i15 = 0; i15 < 3; i15++) {
                    dArr[i15 + i2] = dArr2[i15];
                }
            }
        }
    }

    public final void d(double[] dArr, int i2, double d2, int i3, int i4, int i5) {
        double d3;
        double d4;
        double d5;
        double d6 = d2;
        int i6 = i3;
        int i7 = i4;
        int i8 = i5;
        double[] dArr2 = new double[3];
        if (d6 != 2451545.0d) {
            double[] dArr3 = this.f1475k;
            double[] dArr4 = this.f1474j;
            double[] dArr5 = this.f1473i;
            if (i8 != 5) {
                if (i8 == 6) {
                    dArr5 = this.f1471f;
                    dArr4 = this.g;
                    dArr3 = this.f1472h;
                } else if (i8 == 7) {
                    dArr5 = this.f1468c;
                    dArr4 = this.f1469d;
                    dArr3 = this.f1470e;
                }
            }
            double d7 = (d6 - 2451545.0d) / 36525.0d;
            if (i7 == 1) {
                d3 = u(d6, i6);
            } else {
                d3 = u(2451545.0d, i6);
            }
            double sin = Math.sin(d3);
            double cos = Math.cos(d3);
            dArr2[0] = dArr[i2];
            double d8 = dArr[i2 + 1];
            double d9 = dArr[i2 + 2];
            dArr2[2] = (cos * d9) + ((-sin) * d8);
            dArr2[1] = (sin * d9) + (cos * d8);
            double d10 = d7 / 10.0d;
            double d11 = dArr5[0];
            int i9 = 1;
            for (int i10 = 0; i10 < 9; i10++) {
                d11 = (d11 * d10) + dArr5[i9];
                i9++;
            }
            double d12 = 4.848136811095361E-6d * d10 * d11;
            int i11 = 1;
            double d13 = dArr4[0];
            for (int i12 = 0; i12 < 10; i12++) {
                d13 = (d13 * d10) + dArr4[i11];
                i11++;
            }
            if (i7 == 1) {
                d4 = d13 + d12;
            } else {
                d4 = d13;
            }
            double cos2 = Math.cos(d4);
            double sin2 = Math.sin(d4);
            double d14 = dArr2[0];
            double d15 = dArr2[1];
            dArr2[1] = (cos2 * d15) + ((-sin2) * d14);
            dArr2[0] = (sin2 * d15) + (cos2 * d14);
            double d16 = dArr3[0];
            int i13 = 1;
            for (int i14 = 0; i14 < 10; i14++) {
                d16 = (d16 * d10) + dArr3[i13];
                i13++;
            }
            if (i7 == 1) {
                d16 = -d16;
            }
            double cos3 = Math.cos(d16);
            double sin3 = Math.sin(d16);
            double d17 = dArr2[1];
            double d18 = dArr2[2];
            dArr2[2] = (cos3 * d18) + ((-sin3) * d17);
            dArr2[1] = (sin3 * d18) + (cos3 * d17);
            double d19 = -d13;
            if (i7 != 1) {
                d19 -= d12;
            }
            double cos4 = Math.cos(d19);
            double sin4 = Math.sin(d19);
            double d20 = dArr2[0];
            double d21 = dArr2[1];
            dArr2[1] = (cos4 * d21) + ((-sin4) * d20);
            dArr2[0] = (sin4 * d21) + (cos4 * d20);
            if (i7 == 1) {
                d5 = u(2451545.0d, i6);
            } else {
                d5 = u(d6, i6);
            }
            double sin5 = Math.sin(d5);
            double cos5 = Math.cos(d5);
            double d22 = dArr2[1];
            double d23 = dArr2[2];
            dArr2[2] = (cos5 * d23) + (sin5 * d22);
            dArr2[1] = (cos5 * d22) - (sin5 * d23);
            for (int i15 = 0; i15 < 3; i15++) {
                dArr[i15 + i2] = dArr2[i15];
            }
        }
    }

    public final double k(double d2) {
        double[] dArr = new double[2];
        double b3 = l.b(d2) + d2;
        double u2 = u(b3, 0) * 57.2957795130823d;
        y(b3, 0, dArr);
        for (int i2 = 0; i2 < 2; i2++) {
            dArr[i2] = dArr[i2] * 57.2957795130823d;
        }
        return l(d2, u2 + dArr[1], dArr[0]);
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0143  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0148  */
    /* JADX WARNING: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final double l(double r55, double r57, double r59) {
        /*
            r54 = this;
            r7 = r54
            r0 = 4
            r1 = 6
            r8 = 0
            r2 = 8
            r3 = 14
            r9 = 2
            I0.q r4 = r7.f1466a
            int[] r4 = r4.f1448q
            r10 = 1
            r5 = r4[r10]
            r6 = 3
            r4 = r4[r6]
            if (r5 != 0) goto L_0x0017
            r5 = r2
        L_0x0017:
            if (r4 != 0) goto L_0x001a
            r4 = r10
        L_0x001a:
            r15 = 4580687790476533050(0x3f91df46a2529d3a, double:0.0174532925199433)
            r17 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r19 = 0
            r21 = 4660134898793709568(0x40ac200000000000, double:3600.0)
            r23 = 4702519064147263488(0x4142b42c80000000, double:2451545.0)
            r25 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            if (r4 != r10) goto L_0x014a
            r27 = 4702401411034382336(0x4142492b40000000, double:2396758.5)
            int r27 = (r55 > r27 ? 1 : (r55 == r27 ? 0 : -1))
            r28 = 4702558282567385088(0x4142d7d7c0000000, double:2469807.5)
            if (r27 <= 0) goto L_0x0043
            int r30 = (r55 > r28 ? 1 : (r55 == r28 ? 0 : -1))
            if (r30 < 0) goto L_0x014a
        L_0x0043:
            double[] r6 = new double[r1]
            double[] r5 = new double[r1]
            double[] r3 = new double[r9]
            r30 = 4633260481411531253(0x404ca5dc1a63c1f5, double:57.2957795130823)
            double r32 = r57 * r30
            double r34 = r59 * r30
            double r0 = I0.l.b(r55)
            double r1 = r0 + r55
            double r36 = r1 - r23
            r38 = 4690018559684771840(0x41164b0800000000, double:365250.0)
            double r36 = r36 / r38
            double r38 = r36 * r36
            double r40 = r36 * r38
            r42 = 4743222531282265346(0x41d34fc2f3b56502, double:1.29597742283429E9)
            double r36 = r36 * r42
            r42 = 4611785345317169560(0x40005a5657fb6998, double:2.04411)
            double r38 = r38 * r42
            double r36 = r36 - r38
            r38 = 4572679801622776754(0x3f756c0d6f544bb2, double:0.00523)
            double r40 = r40 * r38
            double r36 = r36 - r40
            double r36 = r36 / r21
            r21 = 4636770115335976482(0x40591dda6dbf7622, double:100.46645683)
            double r36 = r36 + r21
            r21 = 4573213165660528673(0x3f775124ed55e021, double:0.005692619558765017)
            double r36 = r36 - r21
            double r21 = g(r36)
            double r21 = r21 * r15
            r6[r8] = r21
            r6[r10] = r19
            r6[r9] = r17
            r21 = 4627293805885993779(0x4037733333333333, double:23.45)
            r5[r8] = r21
            r5[r10] = r21
            double r21 = I0.l.b(r23)
            double r11 = r21 + r23
            double r11 = r7.u(r11, r8)
            double r11 = r11 * r30
            r5[r10] = r11
            A(r6, r8, r6, r8)
            r11 = r5[r10]
            double r11 = -r11
            double r11 = r11 * r15
            o(r6, r11, r6)
            r4 = 0
            r11 = 0
            r12 = -1
            r0 = r54
            r57 = r1
            r1 = r6
            r2 = r4
            r13 = r3
            r3 = r57
            r14 = r5
            r5 = r11
            r11 = r6
            r6 = r12
            r0.C(r1, r2, r3, r5, r6)
            r0 = r57
            double r2 = r7.u(r0, r8)
            double r2 = r2 * r30
            r14[r10] = r2
            r7.y(r0, r8, r13)
            r0 = r14[r10]
            r2 = r13[r10]
            double r2 = r2 * r30
            double r2 = r2 + r0
            r14[r8] = r2
            r2 = r13[r8]
            double r2 = r2 * r30
            r14[r9] = r2
            double r0 = r0 * r15
            o(r11, r0, r11)
            m(r11, r8, r11, r8)
            r0 = r11[r8]
            double r0 = r0 * r30
            r11[r8] = r0
            double r2 = r55 - r25
            double r2 = r2 % r17
            r4 = 4645040803167600640(0x4076800000000000, double:360.0)
            double r2 = r2 * r4
            int r4 = (r32 > r19 ? 1 : (r32 == r19 ? 0 : -1))
            if (r4 != 0) goto L_0x0113
            r4 = r14[r9]
            r9 = r14[r8]
            double r9 = r9 * r15
            double r9 = java.lang.Math.cos(r9)
            double r9 = r9 * r4
            double r9 = r9 + r0
            r11[r8] = r9
            goto L_0x011e
        L_0x0113:
            double r32 = r32 * r15
            double r4 = java.lang.Math.cos(r32)
            double r4 = r4 * r34
            double r4 = r4 + r0
            r11[r8] = r4
        L_0x011e:
            r0 = r11[r8]
            double r0 = r0 + r2
            double r0 = g(r0)
            r11[r8] = r0
            r2 = 4624633867356078080(0x402e000000000000, double:15.0)
            double r0 = r0 / r2
            if (r27 > 0) goto L_0x0133
            r2 = 4567192934427430981(0x3f61edc69d389045, double:0.0021885756666666666)
        L_0x0131:
            double r0 = r0 - r2
            goto L_0x013d
        L_0x0133:
            int r2 = (r55 > r28 ? 1 : (r55 == r28 ? 0 : -1))
            if (r2 < 0) goto L_0x013d
            r2 = -4651695791989473836(0xbf71db52ab49bdd4, double:-0.0043595532666666666)
            goto L_0x0131
        L_0x013d:
            r2 = 4627448617123184640(0x4038000000000000, double:24.0)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 < 0) goto L_0x0144
            double r0 = r0 - r2
        L_0x0144:
            int r4 = (r0 > r19 ? 1 : (r0 == r19 ? 0 : -1))
            if (r4 >= 0) goto L_0x0149
            double r0 = r0 + r2
        L_0x0149:
            return r0
        L_0x014a:
            double r11 = java.lang.Math.floor(r55)
            double r13 = r55 - r11
            int r27 = (r13 > r25 ? 1 : (r13 == r25 ? 0 : -1))
            if (r27 >= 0) goto L_0x0159
            double r11 = r11 - r25
            double r13 = r13 + r25
            goto L_0x015d
        L_0x0159:
            double r11 = r11 + r25
            double r13 = r13 - r25
        L_0x015d:
            r25 = 4680673776000565248(0x40f5180000000000, double:86400.0)
            double r13 = r13 * r25
            double r27 = r11 - r23
            r29 = 4675252771358769152(0x40e1d5a000000000, double:36525.0)
            double r27 = r27 / r29
            if (r4 != r9) goto L_0x0336
            double r4 = r55 - r23
            double r11 = I0.l.b(r55)
            double r11 = r11 + r55
            double r11 = r11 - r23
            double r11 = r11 / r29
            r13 = 4607194748808721195(0x3ff00b36cdc9f32b, double:1.0027378119113546)
            double r4 = r4 * r13
            r13 = 4605192343636420466(0x3fe8ee0984cc2772, double:0.779057273264)
            double r4 = r4 + r13
            r13 = 4645040803167600640(0x4076800000000000, double:360.0)
            double r4 = r4 * r13
            double r4 = g(r4)
            r13 = -4727722149596164002(0xbe63c1c0e493105e, double:-3.68E-8)
            double r13 = r13 * r11
            r17 = -4683909361072504139(0xbeff6940a52582b5, double:-2.9956E-5)
            double r13 = r13 + r17
            double r13 = r13 * r11
            r17 = -4711461044474429232(0xbe9d87247702c0d0, double:-4.4E-7)
            double r13 = r13 + r17
            double r13 = r13 * r11
            r17 = 4608945945998222513(0x3ff643eb2c3364b1, double:1.3915817)
            double r13 = r13 + r17
            double r13 = r13 * r11
            r17 = 4661793134439348918(0x40b20428129cbab6, double:4612.156534)
            double r13 = r13 + r17
            double r13 = r13 * r11
            r17 = 4579515761453966901(0x3f8db5525cc42635, double:0.014506)
            double r13 = r13 + r17
            double r13 = r13 / r21
            double r13 = r13 + r4
            r4 = 4665804360862511234(0x40c0445880adb082, double:8328.6914269554)
            double r4 = r4 * r11
            r17 = 4612486659316906580(0x4002d82dbbcffa54, double:2.35555598)
            double r4 = r4 + r17
            double r4 = j(r4)
            r17 = 4648737818261196521(0x4083a26a67620ee9, double:628.301955)
            double r17 = r17 * r11
            r23 = 4618711701546447276(0x4018f5d2529db1ac, double:6.24006013)
            double r17 = r17 + r23
            double r17 = j(r17)
            r23 = 4665861961380123572(0x40c078bbab11d3b4, double:8433.466158131)
            double r23 = r23 * r11
            r27 = 4610010252577883792(0x3ffa0be65bd04690, double:1.627905234)
            double r23 = r23 + r27
            double r23 = j(r23)
            r27 = 4665266734237845443(0x40be5b608cb187c3, double:7771.3771468121)
            double r27 = r27 * r11
            r29 = 4617538971646804283(0x4014cb3add87c13b, double:5.198466741)
            double r27 = r27 + r29
            double r27 = j(r27)
            r29 = 4629947699037097175(0x4040e0e6d9be4cd7, double:33.757045)
            double r29 = r29 * r11
            r31 = 4612096834983956790(0x400175a2aeec1136, double:2.1824392)
            double r31 = r31 - r29
            double r29 = j(r31)
            r31 = 4657955205643413299(0x40a46194a40ea733, double:2608.7903141574)
            double r31 = r31 * r11
            r33 = 4616642915312460217(0x40119c457e05e1b9, double:4.402608842)
            double r31 = r31 + r33
            double r31 = j(r31)
            r33 = 4652194916791665816(0x408feaa0e13ec498, double:1021.3285546211)
            double r33 = r33 * r11
            r38 = 4614334465340559024(0x400968bf99774eb0, double:3.176146697)
            double r33 = r33 + r38
            double r33 = j(r33)
            r38 = 4648737867783192319(0x4083a275ef1fbeff, double:628.3075849991)
            double r38 = r38 * r11
            r40 = 4610575747425382539(0x3ffc0e36e352308b, double:1.753470314)
            double r38 = r38 + r40
            double r38 = j(r38)
            r40 = 4644584483722890321(0x4074e0fad9980c51, double:334.06124267)
            double r40 = r40 * r11
            r42 = 4618670517009434600(0x4018d05d4ceac7e8, double:6.203480913)
            double r40 = r40 + r42
            double r40 = j(r40)
            r42 = 4632651554878160414(0x404a7c0b58ac7e1e, double:52.9690962641)
            double r42 = r42 * r11
            r44 = 4603575454306237388(0x3fe32f7c22a17bcc, double:0.599546497)
            double r42 = r42 + r44
            double r42 = j(r42)
            r44 = 4626697053742230873(0x4035547503a6ed59, double:21.329910496)
            double r44 = r44 * r11
            r46 = 4606047662627557955(0x3febf7f1fd6f1243, double:0.874016757)
            double r44 = r44 + r46
            double r44 = j(r44)
            r46 = 4620105677913400684(0x401de9a2bccb256c, double:7.4781598567)
            double r46 = r46 * r11
            r48 = 4617857406686123850(0x4015ecd84ceed74a, double:5.481293871)
            double r46 = r46 + r48
            double r46 = j(r46)
            r48 = 4615768030238960732(0x400e80916fff6c5c, double:3.8127774)
            double r48 = r48 * r11
            r50 = 4617677110849782694(0x401548dde7a743a6, double:5.321159)
            double r48 = r48 + r50
            double r48 = j(r48)
            r50 = 4527973766687536814(0x3ed698268bb2b6ae, double:5.38691E-6)
            double r50 = r50 * r11
            r52 = 4582684782382160934(0x3f98f7878b7a1c26, double:0.02438175)
            double r50 = r50 + r52
            double r50 = r50 * r11
            double[] r15 = new double[r3]
            r15[r8] = r4
            r15[r10] = r17
            r15[r9] = r23
            r15[r6] = r27
            r15[r0] = r29
            r4 = 5
            r15[r4] = r31
            r15[r1] = r33
            r1 = 7
            r15[r1] = r38
            r15[r2] = r40
            r1 = 9
            r15[r1] = r42
            r1 = 10
            r15[r1] = r44
            r1 = 11
            r15[r1] = r46
            r1 = 12
            r15[r1] = r48
            r1 = 13
            r15[r1] = r50
            r0 = r15[r0]
            double r0 = java.lang.Math.sin(r0)
            r4 = -4617360553957874729(0xbfebd70a3d70a3d7, double:-0.87)
            double r0 = r0 * r4
            double r0 = r0 * r11
            r2 = r8
        L_0x02f2:
            r4 = 33
            if (r2 >= r4) goto L_0x0324
            r4 = r8
            r5 = r19
        L_0x02f9:
            if (r4 >= r3) goto L_0x030a
            int[] r11 = f1465t
            int r12 = r2 * 14
            int r12 = r12 + r4
            r11 = r11[r12]
            double r11 = (double) r11
            r16 = r15[r4]
            double r11 = r11 * r16
            double r5 = r5 + r11
            int r4 = r4 + r10
            goto L_0x02f9
        L_0x030a:
            int r4 = r2 * 2
            double[] r11 = r7.f1476l
            r16 = r11[r4]
            double r23 = java.lang.Math.sin(r5)
            double r23 = r23 * r16
            int r4 = r4 + r10
            r16 = r11[r4]
            double r4 = java.lang.Math.cos(r5)
            double r4 = r4 * r16
            double r4 = r4 + r23
            double r0 = r0 + r4
            int r2 = r2 + r10
            goto L_0x02f2
        L_0x0324:
            r2 = 4749840154821132288(0x41ead27480000000, double:3.6E9)
            double r0 = r0 / r2
            double r0 = r0 + r13
            double r0 = g(r0)
            r2 = 4624633867356078080(0x402e000000000000, double:15.0)
            double r0 = r0 / r2
            double r0 = r0 * r21
            goto L_0x03d8
        L_0x0336:
            r0 = 4748908516016652288(0x41e7832270000000, double:3.15576E9)
            if (r5 < r6) goto L_0x03a5
            double r2 = I0.l.b(r11)
            double r2 = r2 + r11
            double r2 = r2 - r23
            double r2 = r2 / r29
            r4 = -4745364198953204680(0xbe2514672f89c438, double:-2.454E-9)
            double r4 = r4 * r2
            r8 = 4521825898080412144(0x3ec0c0b2573ea1f0, double:1.99708E-6)
            double r4 = r4 - r8
            double r4 = r4 * r2
            r8 = 4509126685102046633(0x3e93a2d468bdfda9, double:2.926E-7)
            double r4 = r4 - r8
            double r4 = r4 * r2
            r8 = 4591349355703586923(0x3fb7bfe9ba6e506b, double:0.09277211)
            double r4 = r4 + r8
            double r4 = r4 * r2
            double r46 = r4 * r2
            r44 = 4644116810562078225(0x407337a234f90611, double:307.4771013)
            r40 = r2
            r42 = r27
            double r44 = A.a.e(r40, r42, r44, r46)
            r4 = 4710900274492628391(0x41607ad7196c5da7, double:8640184.79447825)
            r46 = 4672356671303881067(0x40d78ba328fe916b, double:24110.5493771)
            r40 = r27
            r42 = r4
            double r8 = com.google.common.math.a.d(r40, r42, r44, r46)
            r10 = -4734873647717796538(0xbe4a5980fb6c3546, double:-1.227E-8)
            double r10 = r10 * r2
            r15 = 4530833097335153136(0x3ee0c0b2573ea1f0, double:7.98832E-6)
            double r10 = r10 - r15
            double r10 = r10 * r2
            r15 = 4516393813595192445(0x3ead743e9d1cfc7d, double:8.778E-7)
            double r10 = r10 - r15
            double r10 = r10 * r2
            r15 = 4595852955330957419(0x3fc7bfe9ba6e506b, double:0.18554422)
            double r10 = r10 + r15
            double r10 = r10 * r2
            double r10 = r10 + r4
            double r10 = r10 / r0
            double r10 = r10 + r17
            double r10 = r10 * r13
            double r0 = r10 + r8
            goto L_0x03d8
        L_0x03a5:
            r2 = -4694438342926349874(0xbeda013305e6c9ce, double:-6.2E-6)
            double r2 = r2 * r27
            r4 = 4591373270898472171(0x3fb7d5a9eb2074eb, double:0.093104)
            double r2 = r2 + r4
            double r2 = r2 * r27
            r4 = 4710900274502500239(0x41607ad71a02ff8f, double:8640184.812866)
            double r2 = r2 + r4
            double r2 = r2 * r27
            r8 = 4672356671038046643(0x40d78ba3192641b3, double:24110.54841)
            double r2 = r2 + r8
            r8 = -4687261060683720869(0xbef380e6446d175b, double:-1.86E-5)
            double r8 = r8 * r27
            r10 = 4595876870525842667(0x3fc7d5a9eb2074eb, double:0.186208)
            double r8 = r8 + r10
            double r8 = r8 * r27
            double r8 = r8 + r4
            double r8 = r8 / r0
            double r8 = r8 + r17
            double r8 = r8 * r13
            double r0 = r8 + r2
        L_0x03d8:
            r2 = 4642648265865560064(0x406e000000000000, double:240.0)
            double r2 = r2 * r59
            r4 = 4580687790476533050(0x3f91df46a2529d3a, double:0.0174532925199433)
            double r4 = r4 * r57
            double r4 = java.lang.Math.cos(r4)
            double r4 = r4 * r2
            double r4 = r4 + r0
            double r0 = r4 / r25
            double r0 = java.lang.Math.floor(r0)
            double r0 = r0 * r25
            double r4 = r4 - r0
            double r4 = r4 / r21
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.s.l(double, double, double):double");
    }

    public final double u(double d2, int i2) {
        int i3;
        double d3;
        double d4;
        double d5;
        double d6;
        double d7 = d2;
        int[] iArr = this.f1466a.f1448q;
        int i4 = iArr[0];
        int i5 = iArr[1];
        int i6 = iArr[5];
        int i7 = iArr[6];
        if (i4 == 0) {
            i4 = 8;
        }
        if (i5 == 0) {
            i5 = 8;
        }
        if (i7 == 0) {
            i7 = 1;
        }
        double d8 = (d7 - 2451545.0d) / 36525.0d;
        if ((i2 & MediaHttpUploader.MINIMUM_CHUNK_SIZE) != 0 || (((i3 = i2 & 524288) != 0 && i7 != 1) || ((i5 == 1 && Math.abs(d8) <= 2.0d) || i4 == 1))) {
            d6 = (((((0.001813d * d8) - 5.9E-4d) * d8) - 46.815d) * d8) + 84381.448d;
        } else if ((i5 == 2 && Math.abs(d8) <= 2.0d) || i4 == 2) {
            d6 = (((((0.001813d * d8) - 5.9E-4d) * d8) - 46.84024d) * d8) + 84381.406d;
        } else if ((i5 == 3 && Math.abs(d8) <= 75.0d) || i4 == 3) {
            return (((((((((((-4.34E-8d * d8) - 5.76E-7d) * d8) + 0.0020034d) * d8) - 1.831E-4d) * d8) - 46.836769d) * d8) + 84381.406d) * 0.0174532925199433d) / 3600.0d;
        } else {
            if (i4 == 4) {
                d4 = ((((((((((-3.0E-11d * d8) - 2.48E-8d) * d8) - 5.23E-7d) * d8) + 0.00199911d) * d8) - 1.667E-4d) * d8) - 46.836051d) * d8;
                d5 = 84381.4088d;
            } else if (i4 == 6) {
                d4 = ((((((((2.5E-8d * d8) - 5.1E-7d) * d8) + 0.0019989d) * d8) - 1.52E-4d) * d8) - 46.80927d) * d8;
                d5 = 84381.412d;
            } else if (i4 == 7) {
                d4 = ((((((-1.0E-6d * d8) + 0.002d) * d8) - 1.74E-4d) * d8) - 46.83396d) * d8;
                d5 = 84381.409d;
            } else if (i4 == 5) {
                double d9 = d8 / 10.0d;
                return ((((((((((((((((((((2.45E-10d * d9) + 5.79E-9d) * d9) + 2.787E-7d) * d9) + 7.12E-7d) * d9) - 3.905E-5d) * d9) - 0.0024967d) * d9) - 0.005138d) * d9) + 1.99925d) * d9) - 0.0155d) * d9) - 468.093d) * d9) + 84381.448d) * 4.848136811095361E-6d;
            } else {
                double[] dArr = new double[1];
                w((double[]) null, d7, dArr);
                double d10 = dArr[0];
                if (i3 == 0 || i7 != 1) {
                    return d10;
                }
                double d11 = (d7 - 2437846.5d) / 365.25d;
                int i8 = (d11 > 0.0d ? 1 : (d11 == 0.0d ? 0 : -1));
                double[] dArr2 = this.f1467b;
                if (i8 < 0) {
                    d3 = dArr2[0];
                } else if (d11 >= 50.0d) {
                    d3 = dArr2[50];
                } else {
                    double d12 = (double) ((int) d11);
                    double d13 = dArr2[(int) d12];
                    d3 = A.a.e(d13, dArr2[(int) (1.0d + d12)], d11 - d12, d13);
                }
                return ((d3 / 3600000.0d) * 0.0174532925199433d) + d10;
            }
            return ((d4 + d5) * 0.0174532925199433d) / 3600.0d;
        }
        return (d6 * 0.0174532925199433d) / 3600.0d;
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x0454  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0469 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void y(double r66, int r68, double[] r69) {
        /*
            r65 = this;
            r0 = r65
            r1 = r66
            r3 = r69
            I0.q r4 = r0.f1466a
            int[] r4 = r4.f1448q
            r5 = 2
            r6 = r4[r5]
            r7 = 5
            r8 = r4[r7]
            r8 = 6
            r4 = r4[r8]
            r8 = 4
            if (r6 != 0) goto L_0x0018
            r9 = r8
            goto L_0x0019
        L_0x0018:
            r9 = r6
        L_0x0019:
            r10 = 1
            if (r4 != 0) goto L_0x001d
            r4 = r10
        L_0x001d:
            r11 = 262144(0x40000, float:3.67342E-40)
            r11 = r68 & r11
            if (r11 == 0) goto L_0x002a
            r0.z(r1, r3)
        L_0x0026:
            r44 = r11
            goto L_0x0452
        L_0x002a:
            if (r9 == r10) goto L_0x0449
            if (r9 != r5) goto L_0x0032
            r44 = r11
            goto L_0x044f
        L_0x0032:
            r5 = 3
            if (r9 == r5) goto L_0x0037
            if (r9 != r8) goto L_0x0026
        L_0x0037:
            r14 = 4702519064147263488(0x4142b42c80000000, double:2451545.0)
            double r14 = r1 - r14
            r16 = 4675252771358769152(0x40e1d5a000000000, double:36525.0)
            double r14 = r14 / r16
            if (r6 != 0) goto L_0x0048
            r6 = r8
        L_0x0048:
            r16 = -4670222494935738121(0xbf3009627f5118f7, double:-2.447E-4)
            double r16 = r16 * r14
            r18 = 4587602208772091250(0x3faa6fe718a86d72, double:0.051635)
            double r16 = r16 + r18
            double r16 = r16 * r14
            r18 = 4629666414759683241(0x403fe113404ea4a9, double:31.8792)
            double r16 = r16 + r18
            double r16 = r16 * r14
            r18 = 4744992269622177903(0x41d9995444cdf06f, double:1.7179159232178E9)
            double r16 = r16 + r18
            double r16 = r16 * r14
            r18 = 4692090765424413454(0x411da7b0ff034b0e, double:485868.249036)
            double r16 = r16 + r18
            r18 = 4660134898793709568(0x40ac200000000000, double:3600.0)
            double r16 = r16 / r18
            double r16 = g(r16)
            r20 = 4580687790476533050(0x3f91df46a2529d3a, double:0.0174532925199433)
            double r16 = r16 * r20
            r22 = -4690471912486405800(0xbee818a5934cf958, double:-1.149E-5)
            double r22 = r22 * r14
            r24 = 4549149538404879462(0x3f21d3671ac14c66, double:1.36E-4)
            double r22 = r22 + r24
            double r22 = r22 * r14
            r24 = -4620214034681776675(0xbfe1b3d07c84b5dd, double:-0.5532)
            double r22 = r22 + r24
            double r22 = r22 * r14
            r24 = 4728469488816701728(0x419ee5f294314120, double:1.295965810481E8)
            double r22 = r22 + r24
            double r22 = r22 * r14
            r24 = 4698278884712731430(0x4133a3c0cb055326, double:1287104.79305)
            double r22 = r22 + r24
            double r22 = r22 / r18
            double r22 = g(r22)
            double r22 = r22 * r20
            r24 = 4526537092938369589(0x3ed17d80df388a35, double:4.17E-6)
            double r24 = r24 * r14
            r26 = -4660946895554724655(0xbf50fd7e45803cd1, double:-0.001037)
            double r24 = r24 + r26
            double r24 = r24 * r14
            r26 = -4600004131353951574(0xc029809d495182aa, double:-12.7512)
            double r24 = r24 + r26
            double r24 = r24 * r14
            r26 = 4745082914150433371(0x41d9ebc517b6425b, double:1.7395272628478E9)
            double r24 = r24 + r26
            double r24 = r24 * r14
            r26 = 4689512260800647096(0x41147e8e1adc8fb8, double:335779.526232)
            double r24 = r24 + r26
            double r24 = r24 / r18
            double r24 = g(r24)
            double r24 = r24 * r20
            r26 = -4683570593535119490(0xbf009d5c1bdfaf7e, double:-3.169E-5)
            double r26 = r26 * r14
            r28 = 4574251233633555886(0x3f7b0142f61ed5ae, double:0.006593)
            double r26 = r26 + r28
            double r26 = r26 * r14
            r28 = -4604513360480856284(0xc0197b7e90ff9724, double:-6.3706)
            double r26 = r26 + r28
            double r26 = r26 * r14
            r28 = 4744510116249559106(0x41d7e2d0304d6042, double:1.602961601209E9)
            double r26 = r26 + r28
            double r26 = r26 * r14
            r28 = 4697356136375191329(0x41305c84b4250721, double:1072260.70369)
            double r26 = r26 + r28
            double r26 = r26 / r18
            double r26 = g(r26)
            double r26 = r26 * r20
            r28 = -4679482795048385454(0xbf0f2330dc96c452, double:-5.939E-5)
            double r28 = r28 * r14
            r30 = 4575529823582164879(0x3f7f8c21e1d2178f, double:0.007702)
            double r28 = r28 + r30
            double r28 = r28 * r14
            r30 = 4620098967711297359(0x401de3886594af4f, double:7.4722)
            double r28 = r28 + r30
            double r28 = r28 * r14
            r30 = -4514137679087917439(0xc15a8fb2a2c22681, double:-6962890.5431)
            double r28 = r28 + r30
            double r28 = r28 * r14
            r30 = 4691477309215391691(0x411b79c19796bfcb, double:450160.398036)
            double r28 = r28 + r30
            double r28 = r28 / r18
            double r18 = g(r28)
            double r18 = r18 * r20
            if (r6 != r8) goto L_0x014c
            r9 = 77
            goto L_0x014e
        L_0x014c:
            r9 = 678(0x2a6, float:9.5E-43)
        L_0x014e:
            int r9 = r9 - r10
            r34 = 0
            r42 = 0
        L_0x0153:
            if (r9 < 0) goto L_0x01cf
            int r28 = r9 * 5
            int[] r29 = I0.o.f1393k
            r12 = r29[r28]
            double r12 = (double) r12
            double r12 = r12 * r16
            int r30 = r28 + 1
            r5 = r29[r30]
            r44 = r11
            double r10 = (double) r5
            double r10 = r10 * r22
            double r10 = r10 + r12
            int r5 = r28 + 2
            r5 = r29[r5]
            double r12 = (double) r5
            double r12 = r12 * r24
            double r12 = r12 + r10
            int r5 = r28 + 3
            r5 = r29[r5]
            double r10 = (double) r5
            double r10 = r10 * r26
            double r10 = r10 + r12
            int r28 = r28 + 4
            r5 = r29[r28]
            double r12 = (double) r5
            double r12 = r12 * r18
            double r12 = r12 + r10
            double r10 = j(r12)
            double r38 = java.lang.Math.sin(r10)
            double r10 = java.lang.Math.cos(r10)
            int r5 = r9 * 6
            int[] r12 = I0.o.f1395l
            r13 = r12[r5]
            r46 = r9
            double r8 = (double) r13
            int r13 = r5 + 1
            r13 = r12[r13]
            double r0 = (double) r13
            double r0 = r0 * r14
            double r0 = r0 + r8
            double r32 = r0 * r38
            int r0 = r5 + 2
            r0 = r12[r0]
            double r0 = (double) r0
            r28 = r0
            r30 = r10
            double r34 = com.google.common.math.a.d(r28, r30, r32, r34)
            int r0 = r5 + 3
            r0 = r12[r0]
            double r0 = (double) r0
            int r2 = r5 + 4
            r2 = r12[r2]
            double r8 = (double) r2
            double r8 = r8 * r14
            double r8 = r8 + r0
            double r40 = r8 * r10
            int r5 = r5 + r7
            r0 = r12[r5]
            double r0 = (double) r0
            r36 = r0
            double r42 = com.google.common.math.a.d(r36, r38, r40, r42)
            int r9 = r46 + -1
            r0 = r65
            r1 = r66
            r11 = r44
            r5 = 3
            r8 = 4
            r10 = 1
            goto L_0x0153
        L_0x01cf:
            r44 = r11
            r0 = 4449146038415679752(0x3dbe8abfd59a6108, double:2.7777777777777777E-11)
            double r34 = r34 * r0
            r2 = 0
            r3[r2] = r34
            double r42 = r42 * r0
            r5 = 1
            r3[r5] = r42
            r5 = 3
            if (r6 != r5) goto L_0x041f
            r5 = 4665804360862511234(0x40c0445880adb082, double:8328.6914269554)
            double r5 = r5 * r14
            r7 = 4612486659316906580(0x4002d82dbbcffa54, double:2.35555598)
            double r5 = r5 + r7
            double r5 = j(r5)
            r7 = 4648737818261196521(0x4083a26a67620ee9, double:628.301955)
            double r7 = r7 * r14
            r9 = 4618711701546447276(0x4018f5d2529db1ac, double:6.24006013)
            double r7 = r7 + r9
            double r7 = j(r7)
            r9 = 4665861961380123572(0x40c078bbab11d3b4, double:8433.466158131)
            double r9 = r9 * r14
            r11 = 4610010252577883792(0x3ffa0be65bd04690, double:1.627905234)
            double r9 = r9 + r11
            double r9 = j(r9)
            r11 = 4665266734237845443(0x40be5b608cb187c3, double:7771.3771468121)
            double r11 = r11 * r14
            r16 = 4617538971646804283(0x4014cb3add87c13b, double:5.198466741)
            double r11 = r11 + r16
            double r11 = j(r11)
            r16 = 4629947699037097175(0x4040e0e6d9be4cd7, double:33.757045)
            double r16 = r16 * r14
            r22 = 4612096834983956790(0x400175a2aeec1136, double:2.1824392)
            double r22 = r22 - r16
            double r16 = j(r22)
            r22 = 4657955205643413299(0x40a46194a40ea733, double:2608.7903141574)
            double r22 = r22 * r14
            r28 = 4616642915312460217(0x40119c457e05e1b9, double:4.402608842)
            double r22 = r22 + r28
            double r22 = j(r22)
            r28 = 4652194916791665816(0x408feaa0e13ec498, double:1021.3285546211)
            double r28 = r28 * r14
            r30 = 4614334465340559024(0x400968bf99774eb0, double:3.176146697)
            double r28 = r28 + r30
            double r28 = j(r28)
            r30 = 4648737867783192319(0x4083a275ef1fbeff, double:628.3075849991)
            double r30 = r30 * r14
            r32 = 4610575747425382539(0x3ffc0e36e352308b, double:1.753470314)
            double r30 = r30 + r32
            double r30 = j(r30)
            r32 = 4644584483722890321(0x4074e0fad9980c51, double:334.06124267)
            double r32 = r32 * r14
            r34 = 4618670517009434600(0x4018d05d4ceac7e8, double:6.203480913)
            double r32 = r32 + r34
            double r32 = j(r32)
            r34 = 4632651554878160414(0x404a7c0b58ac7e1e, double:52.9690962641)
            double r34 = r34 * r14
            r36 = 4603575454306237388(0x3fe32f7c22a17bcc, double:0.599546497)
            double r34 = r34 + r36
            double r34 = j(r34)
            r36 = 4626697053742230873(0x4035547503a6ed59, double:21.329910496)
            double r36 = r36 * r14
            r38 = 4606047662627557955(0x3febf7f1fd6f1243, double:0.874016757)
            double r36 = r36 + r38
            double r36 = j(r36)
            r38 = 4620105677913400684(0x401de9a2bccb256c, double:7.4781598567)
            double r38 = r38 * r14
            r40 = 4617857406686123850(0x4015ecd84ceed74a, double:5.481293871)
            double r38 = r38 + r40
            double r38 = j(r38)
            r40 = 4615768030238960732(0x400e80916fff6c5c, double:3.8127774)
            double r40 = r40 * r14
            r42 = 4617677110849782694(0x401548dde7a743a6, double:5.321159)
            double r40 = r40 + r42
            double r40 = j(r40)
            r42 = 4527973766687536814(0x3ed698268bb2b6ae, double:5.38691E-6)
            double r42 = r42 * r14
            r45 = 4582684782382160934(0x3f98f7878b7a1c26, double:0.02438175)
            double r42 = r42 + r45
            double r42 = r42 * r14
            r13 = 686(0x2ae, float:9.61E-43)
            r51 = 0
            r59 = 0
        L_0x02dc:
            if (r13 < 0) goto L_0x0391
            int r45 = r13 * 14
            short[] r46 = I0.o.f1397m
            short r0 = r46[r45]
            double r0 = (double) r0
            double r0 = r0 * r5
            int r47 = r45 + 1
            short r2 = r46[r47]
            r61 = r5
            double r5 = (double) r2
            double r5 = r5 * r7
            double r5 = r5 + r0
            int r0 = r45 + 2
            short r0 = r46[r0]
            double r0 = (double) r0
            double r0 = r0 * r9
            double r0 = r0 + r5
            int r2 = r45 + 3
            short r2 = r46[r2]
            double r5 = (double) r2
            double r5 = r5 * r11
            double r5 = r5 + r0
            int r0 = r45 + 4
            short r0 = r46[r0]
            double r0 = (double) r0
            double r0 = r0 * r16
            double r0 = r0 + r5
            int r2 = r45 + 5
            short r2 = r46[r2]
            double r5 = (double) r2
            double r5 = r5 * r22
            double r5 = r5 + r0
            int r0 = r45 + 6
            short r0 = r46[r0]
            double r0 = (double) r0
            double r0 = r0 * r28
            double r0 = r0 + r5
            int r2 = r45 + 7
            short r2 = r46[r2]
            double r5 = (double) r2
            double r5 = r5 * r30
            double r5 = r5 + r0
            int r0 = r45 + 8
            short r0 = r46[r0]
            double r0 = (double) r0
            double r0 = r0 * r32
            double r0 = r0 + r5
            int r2 = r45 + 9
            short r2 = r46[r2]
            double r5 = (double) r2
            double r5 = r5 * r34
            double r5 = r5 + r0
            int r0 = r45 + 10
            short r0 = r46[r0]
            double r0 = (double) r0
            double r0 = r0 * r36
            double r0 = r0 + r5
            int r2 = r45 + 11
            short r2 = r46[r2]
            double r5 = (double) r2
            double r5 = r5 * r38
            double r5 = r5 + r0
            int r0 = r45 + 12
            short r0 = r46[r0]
            double r0 = (double) r0
            double r0 = r0 * r40
            double r0 = r0 + r5
            int r45 = r45 + 13
            short r2 = r46[r45]
            double r5 = (double) r2
            double r5 = r5 * r42
            double r5 = r5 + r0
            double r0 = j(r5)
            int r2 = r13 * 4
            double r5 = java.lang.Math.sin(r0)
            double r55 = java.lang.Math.cos(r0)
            int[] r0 = I0.o.f1391j
            r1 = r0[r2]
            r63 = r7
            double r7 = (double) r1
            double r49 = r7 * r5
            int r1 = r2 + 1
            r1 = r0[r1]
            double r7 = (double) r1
            r45 = r7
            r47 = r55
            double r51 = com.google.common.math.a.d(r45, r47, r49, r51)
            int r1 = r2 + 2
            r1 = r0[r1]
            double r7 = (double) r1
            double r57 = r7 * r5
            r1 = 3
            int r2 = r2 + r1
            r0 = r0[r2]
            double r5 = (double) r0
            r53 = r5
            double r59 = com.google.common.math.a.d(r53, r55, r57, r59)
            int r13 = r13 + -1
            r5 = r61
            r7 = r63
            r0 = 4449146038415679752(0x3dbe8abfd59a6108, double:2.7777777777777777E-11)
            r2 = 0
            goto L_0x02dc
        L_0x0391:
            r0 = r2
            r1 = r3[r0]
            r5 = 4449146038415679752(0x3dbe8abfd59a6108, double:2.7777777777777777E-11)
            double r51 = r51 * r5
            double r51 = r51 + r1
            r3[r0] = r51
            r0 = 1
            r1 = r3[r0]
            double r59 = r59 * r5
            double r59 = r59 + r1
            r3[r0] = r59
            double r0 = java.lang.Math.sin(r18)
            r5 = -4602622524177304781(0xc020333333333333, double:-8.1)
            double r0 = r0 * r5
            r5 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r24 = r24 * r5
            double r26 = r26 * r5
            double r7 = r24 - r26
            double r5 = r5 * r18
            double r7 = r7 + r5
            double r9 = java.lang.Math.sin(r7)
            r11 = 4603579539098121011(0x3fe3333333333333, double:0.6)
            double r9 = r9 * r11
            double r0 = r0 - r9
            double r9 = java.lang.Math.sin(r18)
            r16 = 4631924069252884070(0x4047e66666666666, double:47.8)
            double r30 = r9 * r16
            r28 = 4615514078110652826(0x400d99999999999a, double:3.7)
            r26 = r7
            double r9 = com.google.common.math.a.c(r26, r28, r30)
            double r24 = r24 + r5
            double r16 = java.lang.Math.sin(r24)
            double r16 = r16 * r11
            double r16 = r16 + r9
            double r5 = java.lang.Math.sin(r5)
            double r5 = r5 * r11
            double r16 = r16 - r5
            double r16 = r16 * r14
            double r16 = r16 + r0
            double r0 = java.lang.Math.cos(r18)
            r5 = -4595473059768854118(0xc03999999999999a, double:-25.6)
            double r0 = r0 * r5
            double r5 = java.lang.Math.cos(r7)
            r7 = 4609884578576439706(0x3ff999999999999a, double:1.6)
            double r5 = r5 * r7
            double r0 = r0 - r5
            double r0 = r0 * r14
            r2 = 0
            r5 = r3[r2]
            r7 = 4749840154821132288(0x41ead27480000000, double:3.6E9)
            double r16 = r16 / r7
            double r16 = r16 + r5
            r3[r2] = r16
            r5 = 1
            r9 = r3[r5]
            double r0 = r0 / r7
            double r0 = r0 + r9
            r3[r5] = r0
            goto L_0x0420
        L_0x041f:
            r5 = 1
        L_0x0420:
            r0 = r3[r2]
            double r0 = r0 * r20
            r3[r2] = r0
            r6 = r3[r5]
            double r6 = r6 * r20
            r3[r5] = r6
            r8 = 524288(0x80000, float:7.34684E-40)
            r8 = r68 & r8
            if (r8 == 0) goto L_0x0444
            if (r4 == r5) goto L_0x0444
            r8 = -4716624607463012281(0xbe8b2ee8c54d0847, double:-2.0253091528350866E-7)
            double r0 = r0 + r8
            r3[r2] = r0
            r0 = -4728287259772984482(0xbe61bfc9ed39e35e, double:-3.306041454222148E-8)
            double r6 = r6 + r0
            r3[r5] = r6
        L_0x0444:
            r0 = r65
            r1 = r66
            goto L_0x0452
        L_0x0449:
            r44 = r11
            r0 = r65
            r1 = r66
        L_0x044f:
            r0.z(r1, r3)
        L_0x0452:
            if (r44 == 0) goto L_0x0469
            r3 = 4517329193108106637(0x3eb0c6f7a0b5ed8d, double:1.0E-6)
            int r3 = (int) r3
            r4 = 0
            int r6 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r6 >= 0) goto L_0x0461
            r1 = r4
        L_0x0461:
            r6 = 1
            int r3 = r3 + r6
            double r1 = r1 - r4
            b(r1, r3)
            r1 = 0
            throw r1
        L_0x0469:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.s.y(double, int, double[]):void");
    }

    public final void z(double d2, double[] dArr) {
        double[][] dArr2;
        double d3;
        double d4;
        short[] sArr;
        int i2;
        int i3 = 2;
        int[] iArr = new int[2];
        int i4 = 1;
        iArr[1] = 8;
        int i5 = 5;
        iArr[0] = 5;
        Class cls = Double.TYPE;
        double[][] dArr3 = (double[][]) Array.newInstance(cls, iArr);
        int[] iArr2 = new int[2];
        iArr2[1] = 8;
        iArr2[0] = 5;
        double[][] dArr4 = (double[][]) Array.newInstance(cls, iArr2);
        int i6 = this.f1466a.f1448q[2];
        if (i6 == 0) {
            i6 = 4;
        }
        double d5 = (d2 - 2451545.0d) / 36525.0d;
        double d6 = d5 * d5;
        double[] dArr5 = {g(((((0.064d * d5) + 31.31d) * d6) + ((1.717915922633E9d * d5) + 485866.733d)) / 3600.0d) * 0.0174532925199433d, g((((1.29596581224E8d * d5) + 1287099.804d) - (((0.012d * d5) + 0.577d) * d6)) / 3600.0d) * 0.0174532925199433d, g(((((0.011d * d5) - 13.257d) * d6) + ((1.739527263137E9d * d5) + 335778.877d)) / 3600.0d) * 0.0174532925199433d, g(((((0.019d * d5) - 6.891d) * d6) + ((1.602961601328E9d * d5) + 1072261.307d)) / 3600.0d) * 0.0174532925199433d, g(((((0.008d * d5) + 7.455d) * d6) + ((-6962890.539d * d5) + 450160.28d)) / 3600.0d) * 0.0174532925199433d};
        int[] iArr3 = {3, 2, 4, 4, 2};
        for (int i7 = 0; i7 <= 4; i7++) {
            double d7 = dArr5[i7];
            int i8 = iArr3[i7];
            double sin = Math.sin(d7);
            double cos = Math.cos(d7);
            double[] dArr6 = dArr3[i7];
            dArr6[0] = sin;
            double[] dArr7 = dArr4[i7];
            dArr7[0] = cos;
            double d8 = 2.0d * sin * cos;
            double d9 = (cos * cos) - (sin * sin);
            dArr6[1] = d8;
            dArr7[1] = d9;
            int i9 = 2;
            while (i9 < i8) {
                double d10 = (cos * d8) + (sin * d9);
                d9 = (d9 * cos) - (d8 * sin);
                dArr3[i7][i9] = d10;
                dArr4[i7][i9] = d9;
                i9++;
                d8 = d10;
            }
        }
        double d11 = ((-0.01742d * d5) - 17.1996d) * dArr3[4][0];
        double d12 = ((8.9E-4d * d5) + 9.2025d) * dArr4[4][0];
        int i10 = 0;
        while (true) {
            short[] sArr2 = f1464s;
            short s2 = sArr2[i10];
            if (s2 != -99) {
                if (i6 == i3 || !(s2 == 101 || s2 == 102)) {
                    double d13 = 0.0d;
                    double d14 = 0.0d;
                    int i11 = 0;
                    boolean z2 = false;
                    while (i11 < i5) {
                        short s3 = sArr2[i10 + i11];
                        if (s3 > 100) {
                            s3 = 0;
                        }
                        if (s3 != 0) {
                            if (s3 < 0) {
                                i2 = -s3;
                            } else {
                                i2 = s3;
                            }
                            int i12 = i2 - i4;
                            sArr = sArr2;
                            double d15 = dArr3[i11][i12];
                            if (s3 < 0) {
                                d15 = -d15;
                            }
                            double d16 = dArr4[i11][i12];
                            if (!z2) {
                                d14 = d15;
                                d13 = d16;
                                i4 = 1;
                                z2 = true;
                            } else {
                                d13 = (d16 * d13) - (d15 * d14);
                                d14 = (d16 * d14) + (d15 * d13);
                                i4 = 1;
                            }
                        } else {
                            sArr = sArr2;
                        }
                        i11 += i4;
                        sArr2 = sArr;
                        i5 = 5;
                    }
                    short[] sArr3 = sArr2;
                    int i13 = i5;
                    double d17 = ((double) sArr3[i10 + 5]) * 1.0E-4d;
                    short s4 = sArr3[i10 + 6];
                    if (s4 != 0) {
                        dArr2 = dArr3;
                        d17 = (d5 * 1.0E-5d * ((double) s4)) + d17;
                    } else {
                        dArr2 = dArr3;
                    }
                    double d18 = ((double) sArr3[i10 + 7]) * 1.0E-4d;
                    short s5 = sArr3[i10 + 8];
                    if (s5 != 0) {
                        d18 = (1.0E-5d * d5 * ((double) s5)) + d18;
                    }
                    short s6 = sArr3[i10];
                    if (s6 >= 100) {
                        d17 *= 0.1d;
                        d18 *= 0.1d;
                    }
                    if (s6 != 102) {
                        d3 = (d17 * d14) + d11;
                        d4 = d18 * d13;
                    } else {
                        d3 = (d17 * d13) + d11;
                        d4 = d18 * d14;
                    }
                    d12 = d4 + d12;
                    d11 = d3;
                } else {
                    dArr2 = dArr3;
                }
                i10 += 9;
                dArr3 = dArr2;
                i3 = 2;
                i4 = 1;
                i5 = 5;
            } else {
                dArr[0] = (d11 * 0.0174532925199433d) / 3600.0d;
                dArr[1] = (d12 * 0.0174532925199433d) / 3600.0d;
                return;
            }
        }
    }
}
