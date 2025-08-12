package com.google.android.material.color.utilities;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;

public final class QuantizerWsmeans {
    private static final int MAX_ITERATIONS = 10;
    private static final double MIN_MOVEMENT_DISTANCE = 3.0d;

    public static final class Distance implements Comparable<Distance> {
        double distance = -1.0d;
        int index = -1;

        public int compareTo(Distance distance2) {
            return Double.valueOf(this.distance).compareTo(Double.valueOf(distance2.distance));
        }
    }

    private QuantizerWsmeans() {
    }

    public static Map<Integer, Integer> quantize(int[] iArr, int[] iArr2, int i2) {
        int[] iArr3;
        int i3;
        int i4;
        int i5;
        Integer valueOf;
        int valueOf2;
        int[] iArr4 = iArr;
        int[] iArr5 = iArr2;
        int i6 = 1;
        Random random = new Random(272008);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        double[][] dArr = new double[iArr4.length][];
        int[] iArr6 = new int[iArr4.length];
        PointProviderLab pointProviderLab = new PointProviderLab();
        int i7 = 0;
        for (int i8 : iArr4) {
            Integer num = (Integer) linkedHashMap.get(Integer.valueOf(i8));
            if (num == null) {
                dArr[i7] = pointProviderLab.fromInt(i8);
                iArr6[i7] = i8;
                i7++;
                valueOf = Integer.valueOf(i8);
                valueOf2 = 1;
            } else {
                valueOf = Integer.valueOf(i8);
                valueOf2 = Integer.valueOf(num.intValue() + 1);
            }
            linkedHashMap.put(valueOf, valueOf2);
        }
        int[] iArr7 = new int[i7];
        for (int i9 = 0; i9 < i7; i9++) {
            iArr7[i9] = ((Integer) linkedHashMap.get(Integer.valueOf(iArr6[i9]))).intValue();
        }
        int min = Math.min(i2, i7);
        if (iArr5.length != 0) {
            min = Math.min(min, iArr5.length);
        }
        double[][] dArr2 = new double[min][];
        int i10 = 0;
        for (int i11 = 0; i11 < iArr5.length; i11++) {
            dArr2[i11] = pointProviderLab.fromInt(iArr5[i11]);
            i10++;
        }
        int i12 = min - i10;
        if (i12 > 0) {
            for (int i13 = 0; i13 < i12; i13++) {
            }
        }
        int[] iArr8 = new int[i7];
        for (int i14 = 0; i14 < i7; i14++) {
            iArr8[i14] = random.nextInt(min);
        }
        int[][] iArr9 = new int[min][];
        for (int i15 = 0; i15 < min; i15++) {
            iArr9[i15] = new int[min];
        }
        Distance[][] distanceArr = new Distance[min][];
        for (int i16 = 0; i16 < min; i16++) {
            distanceArr[i16] = new Distance[min];
            for (int i17 = 0; i17 < min; i17++) {
                distanceArr[i16][i17] = new Distance();
            }
        }
        int[] iArr10 = new int[min];
        int i18 = 0;
        while (true) {
            if (i18 >= 10) {
                iArr3 = iArr10;
                i3 = 0;
                break;
            }
            int i19 = 0;
            while (i19 < min) {
                int i20 = i19 + 1;
                int i21 = i20;
                while (i21 < min) {
                    int[] iArr11 = iArr10;
                    double distance = pointProviderLab.distance(dArr2[i19], dArr2[i21]);
                    Distance distance2 = distanceArr[i21][i19];
                    distance2.distance = distance;
                    distance2.index = i19;
                    Distance distance3 = distanceArr[i19][i21];
                    distance3.distance = distance;
                    distance3.index = i21;
                    i6 = 1;
                    i21++;
                    iArr10 = iArr11;
                    i18 = i18;
                }
                int[] iArr12 = iArr10;
                int i22 = i18;
                Arrays.sort(distanceArr[i19]);
                for (int i23 = 0; i23 < min; i23 += i6) {
                    iArr9[i19][i23] = distanceArr[i19][i23].index;
                }
                iArr10 = iArr12;
                i18 = i22;
                i19 = i20;
            }
            int[] iArr13 = iArr10;
            int i24 = i18;
            int i25 = 0;
            int i26 = 0;
            while (i25 < i7) {
                double[] dArr3 = dArr[i25];
                int i27 = iArr8[i25];
                double distance4 = pointProviderLab.distance(dArr3, dArr2[i27]);
                int[][] iArr14 = iArr9;
                double d2 = distance4;
                int i28 = -1;
                int i29 = 0;
                while (i29 < min) {
                    Distance[][] distanceArr2 = distanceArr;
                    int i30 = i7;
                    if (distanceArr[i27][i29].distance < 4.0d * distance4) {
                        double distance5 = pointProviderLab.distance(dArr3, dArr2[i29]);
                        if (distance5 < d2) {
                            d2 = distance5;
                            i28 = i29;
                        }
                    }
                    i29++;
                    i7 = i30;
                    distanceArr = distanceArr2;
                }
                Distance[][] distanceArr3 = distanceArr;
                int i31 = i7;
                if (i28 != -1 && Math.abs(Math.sqrt(d2) - Math.sqrt(distance4)) > 3.0d) {
                    i26++;
                    iArr8[i25] = i28;
                }
                i25++;
                iArr9 = iArr14;
                i7 = i31;
                distanceArr = distanceArr3;
            }
            int[][] iArr15 = iArr9;
            Distance[][] distanceArr4 = distanceArr;
            int i32 = i7;
            if (i26 == 0 && i24 != 0) {
                i3 = 0;
                iArr3 = iArr13;
                break;
            }
            double[] dArr4 = new double[min];
            double[] dArr5 = new double[min];
            double[] dArr6 = new double[min];
            int[] iArr16 = iArr13;
            char c3 = 0;
            Arrays.fill(iArr16, 0);
            int i33 = 0;
            while (true) {
                i4 = i32;
                if (i33 >= i4) {
                    break;
                }
                int i34 = iArr8[i33];
                double[] dArr7 = dArr[i33];
                int i35 = iArr7[i33];
                iArr16[i34] = iArr16[i34] + i35;
                double d3 = dArr4[i34];
                double d4 = dArr7[c3];
                int[] iArr17 = iArr7;
                double d5 = (double) i35;
                dArr4[i34] = (d4 * d5) + d3;
                dArr5[i34] = (dArr7[1] * d5) + dArr5[i34];
                dArr6[i34] = (dArr7[2] * d5) + dArr6[i34];
                i33++;
                iArr7 = iArr17;
                iArr8 = iArr8;
                c3 = 0;
                i32 = i4;
            }
            int[] iArr18 = iArr7;
            int[] iArr19 = iArr8;
            int i36 = 0;
            while (i36 < min) {
                int i37 = iArr16[i36];
                if (i37 == 0) {
                    dArr2[i36] = new double[]{0.0d, 0.0d, 0.0d};
                    i5 = 1;
                } else {
                    double d6 = (double) i37;
                    double[] dArr8 = dArr2[i36];
                    dArr8[0] = dArr4[i36] / d6;
                    i5 = 1;
                    dArr8[1] = dArr5[i36] / d6;
                    dArr8[2] = dArr6[i36] / d6;
                }
                i36 += i5;
            }
            i18 = i24 + 1;
            iArr7 = iArr18;
            i6 = 1;
            iArr9 = iArr15;
            iArr8 = iArr19;
            distanceArr = distanceArr4;
            iArr10 = iArr16;
            i7 = i4;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (int i38 = i3; i38 < min; i38++) {
            int i39 = iArr3[i38];
            if (i39 != 0) {
                int i40 = pointProviderLab.toInt(dArr2[i38]);
                if (!linkedHashMap2.containsKey(Integer.valueOf(i40))) {
                    linkedHashMap2.put(Integer.valueOf(i40), Integer.valueOf(i39));
                }
            }
        }
        return linkedHashMap2;
    }
}
