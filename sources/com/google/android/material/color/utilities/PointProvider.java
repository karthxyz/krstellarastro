package com.google.android.material.color.utilities;

public interface PointProvider {
    double distance(double[] dArr, double[] dArr2);

    double[] fromInt(int i2);

    int toInt(double[] dArr);
}
