package com.google.android.material.color.utilities;

import H.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class TemperatureCache {
    private final Hct input;
    private Hct precomputedComplement;
    private List<Hct> precomputedHctsByHue;
    private List<Hct> precomputedHctsByTemp;
    private Map<Hct, Double> precomputedTempsByHct;

    private TemperatureCache() {
        throw new UnsupportedOperationException();
    }

    private Hct getColdest() {
        return getHctsByTemp().get(0);
    }

    private List<Hct> getHctsByHue() {
        List<Hct> list = this.precomputedHctsByHue;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (double d2 = 0.0d; d2 <= 360.0d; d2 += 1.0d) {
            arrayList.add(Hct.from(d2, this.input.getChroma(), this.input.getTone()));
        }
        List<Hct> unmodifiableList = Collections.unmodifiableList(arrayList);
        this.precomputedHctsByHue = unmodifiableList;
        return unmodifiableList;
    }

    private List<Hct> getHctsByTemp() {
        List<Hct> list = this.precomputedHctsByTemp;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList(getHctsByHue());
        arrayList.add(this.input);
        Collections.sort(arrayList, Comparator.comparing(new a(this, 2), new b(1)));
        this.precomputedHctsByTemp = arrayList;
        return arrayList;
    }

    private Map<Hct, Double> getTempsByHct() {
        Map<Hct, Double> map = this.precomputedTempsByHct;
        if (map != null) {
            return map;
        }
        ArrayList arrayList = new ArrayList(getHctsByHue());
        arrayList.add(this.input);
        HashMap hashMap = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Hct hct = (Hct) it.next();
            hashMap.put(hct, Double.valueOf(rawTemperature(hct)));
        }
        this.precomputedTempsByHct = hashMap;
        return hashMap;
    }

    private Hct getWarmest() {
        return getHctsByTemp().get(getHctsByTemp().size() - 1);
    }

    private static boolean isBetween(double d2, double d3, double d4) {
        int i2 = (d3 > d4 ? 1 : (d3 == d4 ? 0 : -1));
        int i3 = (d3 > d2 ? 1 : (d3 == d2 ? 0 : -1));
        return i2 < 0 ? i3 <= 0 && d2 <= d4 : i3 <= 0 || d2 <= d4;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Double lambda$getHctsByTemp$0(Hct hct) {
        return getTempsByHct().get(hct);
    }

    public static double rawTemperature(Hct hct) {
        double[] labFromArgb = ColorUtils.labFromArgb(hct.toInt());
        return (Math.cos(Math.toRadians(MathUtils.sanitizeDegreesDouble(MathUtils.sanitizeDegreesDouble(Math.toDegrees(Math.atan2(labFromArgb[2], labFromArgb[1]))) - 50.0d))) * (Math.pow(Math.hypot(labFromArgb[1], labFromArgb[2]), 1.07d) * 0.02d)) - 8.0d;
    }

    public List<Hct> getAnalogousColors() {
        return getAnalogousColors(5, 12);
    }

    public Hct getComplement() {
        Hct hct = this.precomputedComplement;
        if (hct != null) {
            return hct;
        }
        double hue = getColdest().getHue();
        double doubleValue = getTempsByHct().get(getColdest()).doubleValue();
        double hue2 = getWarmest().getHue();
        double doubleValue2 = getTempsByHct().get(getWarmest()).doubleValue() - doubleValue;
        boolean isBetween = isBetween(this.input.getHue(), hue, hue2);
        double d2 = isBetween ? hue2 : hue;
        if (!isBetween) {
            hue = hue2;
        }
        Hct hct2 = getHctsByHue().get((int) Math.round(this.input.getHue()));
        double relativeTemperature = 1.0d - getRelativeTemperature(this.input);
        double d3 = 1000.0d;
        for (double d4 = 0.0d; d4 <= 360.0d; d4 += 1.0d) {
            double sanitizeDegreesDouble = MathUtils.sanitizeDegreesDouble((1.0d * d4) + d2);
            if (isBetween(sanitizeDegreesDouble, d2, hue)) {
                Hct hct3 = getHctsByHue().get((int) Math.round(sanitizeDegreesDouble));
                double abs = Math.abs(relativeTemperature - ((getTempsByHct().get(hct3).doubleValue() - doubleValue) / doubleValue2));
                if (abs < d3) {
                    hct2 = hct3;
                    d3 = abs;
                }
            }
        }
        this.precomputedComplement = hct2;
        return hct2;
    }

    public double getRelativeTemperature(Hct hct) {
        double doubleValue = getTempsByHct().get(getWarmest()).doubleValue() - getTempsByHct().get(getColdest()).doubleValue();
        double doubleValue2 = getTempsByHct().get(hct).doubleValue() - getTempsByHct().get(getColdest()).doubleValue();
        if (doubleValue == 0.0d) {
            return 0.5d;
        }
        return doubleValue2 / doubleValue;
    }

    public TemperatureCache(Hct hct) {
        this.input = hct;
    }

    public List<Hct> getAnalogousColors(int i2, int i3) {
        int size;
        int size2;
        int i4 = i2;
        int i5 = i3;
        int round = (int) Math.round(this.input.getHue());
        Hct hct = getHctsByHue().get(round);
        double relativeTemperature = getRelativeTemperature(hct);
        ArrayList arrayList = new ArrayList();
        arrayList.add(hct);
        double d2 = 0.0d;
        double d3 = 0.0d;
        int i6 = 0;
        while (i6 < 360) {
            double relativeTemperature2 = getRelativeTemperature(getHctsByHue().get(MathUtils.sanitizeDegreesInt(round + i6)));
            d3 += Math.abs(relativeTemperature2 - relativeTemperature);
            i6++;
            relativeTemperature = relativeTemperature2;
        }
        double d4 = d3 / ((double) i5);
        double relativeTemperature3 = getRelativeTemperature(hct);
        int i7 = 1;
        while (true) {
            if (arrayList.size() >= i5) {
                break;
            }
            Hct hct2 = getHctsByHue().get(MathUtils.sanitizeDegreesInt(round + i7));
            double relativeTemperature4 = getRelativeTemperature(hct2);
            d2 += Math.abs(relativeTemperature4 - relativeTemperature3);
            boolean z2 = d2 >= ((double) arrayList.size()) * d4;
            int i8 = 1;
            while (z2 && arrayList.size() < i5) {
                arrayList.add(hct2);
                z2 = d2 >= ((double) (arrayList.size() + i8)) * d4;
                i8++;
            }
            i7++;
            if (i7 > 360) {
                while (arrayList.size() < i5) {
                    arrayList.add(hct2);
                }
            } else {
                relativeTemperature3 = relativeTemperature4;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(this.input);
        int floor = (int) Math.floor((((double) i4) - 1.0d) / 2.0d);
        for (int i9 = 1; i9 < floor + 1; i9++) {
            int i10 = 0 - i9;
            while (true) {
                size2 = arrayList.size();
                if (i10 >= 0) {
                    break;
                }
                i10 += size2;
            }
            if (i10 >= size2) {
                i10 %= arrayList.size();
            }
            arrayList2.add(0, (Hct) arrayList.get(i10));
        }
        int i11 = i4 - floor;
        for (int i12 = 1; i12 < i11; i12++) {
            int i13 = i12;
            while (true) {
                size = arrayList.size();
                if (i13 >= 0) {
                    break;
                }
                i13 += size;
            }
            if (i13 >= size) {
                i13 %= arrayList.size();
            }
            arrayList2.add((Hct) arrayList.get(i13));
        }
        return arrayList2;
    }
}
