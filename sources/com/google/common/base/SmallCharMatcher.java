package com.google.common.base;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.CharMatcher;
import java.util.BitSet;

@GwtIncompatible
final class SmallCharMatcher extends CharMatcher.NamedFastMatcher {

    /* renamed from: C1  reason: collision with root package name */
    private static final int f4300C1 = -862048943;
    private static final int C2 = 461845907;
    private static final double DESIRED_LOAD_FACTOR = 0.5d;
    static final int MAX_SIZE = 1023;
    private final boolean containsZero;
    private final long filter;
    private final char[] table;

    private SmallCharMatcher(char[] cArr, long j2, boolean z2, String str) {
        super(str);
        this.table = cArr;
        this.filter = j2;
        this.containsZero = z2;
    }

    private boolean checkFilter(int i2) {
        return 1 == ((this.filter >> i2) & 1);
    }

    @VisibleForTesting
    public static int chooseTableSize(int i2) {
        if (i2 == 1) {
            return 2;
        }
        int highestOneBit = Integer.highestOneBit(i2 - 1) << 1;
        while (((double) highestOneBit) * 0.5d < ((double) i2)) {
            highestOneBit <<= 1;
        }
        return highestOneBit;
    }

    public static CharMatcher from(BitSet bitSet, String str) {
        int i2;
        int cardinality = bitSet.cardinality();
        boolean z2 = bitSet.get(0);
        int chooseTableSize = chooseTableSize(cardinality);
        char[] cArr = new char[chooseTableSize];
        int i3 = chooseTableSize - 1;
        int nextSetBit = bitSet.nextSetBit(0);
        long j2 = 0;
        while (nextSetBit != -1) {
            long j3 = (1 << nextSetBit) | j2;
            int smear = smear(nextSetBit);
            while (true) {
                i2 = smear & i3;
                if (cArr[i2] == 0) {
                    break;
                }
                smear = i2 + 1;
            }
            cArr[i2] = (char) nextSetBit;
            nextSetBit = bitSet.nextSetBit(nextSetBit + 1);
            j2 = j3;
        }
        return new SmallCharMatcher(cArr, j2, z2, str);
    }

    public static int smear(int i2) {
        return Integer.rotateLeft(i2 * f4300C1, 15) * C2;
    }

    public boolean matches(char c3) {
        if (c3 == 0) {
            return this.containsZero;
        }
        if (!checkFilter(c3)) {
            return false;
        }
        int length = this.table.length - 1;
        int smear = smear(c3) & length;
        int i2 = smear;
        do {
            char c4 = this.table[i2];
            if (c4 == 0) {
                return false;
            }
            if (c4 == c3) {
                return true;
            }
            i2 = (i2 + 1) & length;
        } while (i2 != smear);
        return false;
    }

    public void setBits(BitSet bitSet) {
        if (this.containsZero) {
            bitSet.set(0);
        }
        for (char c3 : this.table) {
            if (c3 != 0) {
                bitSet.set(c3);
            }
        }
    }
}
