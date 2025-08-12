package com.google.common.math;

import A.a;
import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Doubles;
import java.util.Iterator;

@GwtIncompatible
@Beta
public final class StatsAccumulator {
    private long count = 0;
    private double max = Double.NaN;
    private double mean = 0.0d;
    private double min = Double.NaN;
    private double sumOfSquaresOfDeltas = 0.0d;

    public static double calculateNewMeanNonFinite(double d2, double d3) {
        if (Doubles.isFinite(d2)) {
            return d3;
        }
        if (Doubles.isFinite(d3) || d2 == d3) {
            return d2;
        }
        return Double.NaN;
    }

    public void add(double d2) {
        long j2 = this.count;
        if (j2 == 0) {
            this.count = 1;
            this.mean = d2;
            this.min = d2;
            this.max = d2;
            if (!Doubles.isFinite(d2)) {
                this.sumOfSquaresOfDeltas = Double.NaN;
                return;
            }
            return;
        }
        this.count = j2 + 1;
        if (!Doubles.isFinite(d2) || !Doubles.isFinite(this.mean)) {
            this.mean = calculateNewMeanNonFinite(this.mean, d2);
            this.sumOfSquaresOfDeltas = Double.NaN;
        } else {
            double d3 = this.mean;
            double d4 = d2 - d3;
            double d5 = (d4 / ((double) this.count)) + d3;
            this.mean = d5;
            this.sumOfSquaresOfDeltas = a.e(d2, d5, d4, this.sumOfSquaresOfDeltas);
        }
        this.min = Math.min(this.min, d2);
        this.max = Math.max(this.max, d2);
    }

    public void addAll(Stats stats) {
        double d2;
        double max2;
        if (stats.count() != 0) {
            long j2 = this.count;
            if (j2 == 0) {
                this.count = stats.count();
                this.mean = stats.mean();
                this.sumOfSquaresOfDeltas = stats.sumOfSquaresOfDeltas();
                this.min = stats.min();
                max2 = stats.max();
            } else {
                this.count = stats.count() + j2;
                if (!Doubles.isFinite(this.mean) || !Doubles.isFinite(stats.mean())) {
                    this.mean = calculateNewMeanNonFinite(this.mean, stats.mean());
                    d2 = Double.NaN;
                } else {
                    double mean2 = stats.mean();
                    double d3 = this.mean;
                    double d4 = mean2 - d3;
                    this.mean = ((((double) stats.count()) * d4) / ((double) this.count)) + d3;
                    double d5 = this.sumOfSquaresOfDeltas;
                    d2 = a.d((stats.mean() - this.mean) * d4, (double) stats.count(), stats.sumOfSquaresOfDeltas(), d5);
                }
                this.sumOfSquaresOfDeltas = d2;
                this.min = Math.min(this.min, stats.min());
                max2 = Math.max(this.max, stats.max());
            }
            this.max = max2;
        }
    }

    public long count() {
        return this.count;
    }

    public double max() {
        Preconditions.checkState(this.count != 0);
        return this.max;
    }

    public double mean() {
        Preconditions.checkState(this.count != 0);
        return this.mean;
    }

    public double min() {
        Preconditions.checkState(this.count != 0);
        return this.min;
    }

    public final double populationStandardDeviation() {
        return Math.sqrt(populationVariance());
    }

    public final double populationVariance() {
        Preconditions.checkState(this.count != 0);
        if (Double.isNaN(this.sumOfSquaresOfDeltas)) {
            return Double.NaN;
        }
        if (this.count == 1) {
            return 0.0d;
        }
        return DoubleUtils.ensureNonNegative(this.sumOfSquaresOfDeltas) / ((double) this.count);
    }

    public final double sampleStandardDeviation() {
        return Math.sqrt(sampleVariance());
    }

    public final double sampleVariance() {
        Preconditions.checkState(this.count > 1);
        if (Double.isNaN(this.sumOfSquaresOfDeltas)) {
            return Double.NaN;
        }
        return DoubleUtils.ensureNonNegative(this.sumOfSquaresOfDeltas) / ((double) (this.count - 1));
    }

    public Stats snapshot() {
        return new Stats(this.count, this.mean, this.sumOfSquaresOfDeltas, this.min, this.max);
    }

    public final double sum() {
        return this.mean * ((double) this.count);
    }

    public double sumOfSquaresOfDeltas() {
        return this.sumOfSquaresOfDeltas;
    }

    public void addAll(Iterable<? extends Number> iterable) {
        for (Number doubleValue : iterable) {
            add(doubleValue.doubleValue());
        }
    }

    public void addAll(Iterator<? extends Number> it) {
        while (it.hasNext()) {
            add(((Number) it.next()).doubleValue());
        }
    }

    public void addAll(double... dArr) {
        for (double add : dArr) {
            add(add);
        }
    }

    public void addAll(int... iArr) {
        for (int i2 : iArr) {
            add((double) i2);
        }
    }

    public void addAll(long... jArr) {
        for (long j2 : jArr) {
            add((double) j2);
        }
    }
}
