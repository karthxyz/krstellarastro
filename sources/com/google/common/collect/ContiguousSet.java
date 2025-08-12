package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSortedSet;
import java.lang.Comparable;
import java.util.NoSuchElementException;

@GwtCompatible(emulated = true)
public abstract class ContiguousSet<C extends Comparable> extends ImmutableSortedSet<C> {
    final DiscreteDomain<C> domain;

    public ContiguousSet(DiscreteDomain<C> discreteDomain) {
        super(Ordering.natural());
        this.domain = discreteDomain;
    }

    @Deprecated
    public static <E> ImmutableSortedSet.Builder<E> builder() {
        throw new UnsupportedOperationException();
    }

    @Beta
    public static ContiguousSet<Integer> closed(int i2, int i3) {
        return create(Range.closed(Integer.valueOf(i2), Integer.valueOf(i3)), DiscreteDomain.integers());
    }

    @Beta
    public static ContiguousSet<Integer> closedOpen(int i2, int i3) {
        return create(Range.closedOpen(Integer.valueOf(i2), Integer.valueOf(i3)), DiscreteDomain.integers());
    }

    public static <C extends Comparable> ContiguousSet<C> create(Range<C> range, DiscreteDomain<C> discreteDomain) {
        Preconditions.checkNotNull(range);
        Preconditions.checkNotNull(discreteDomain);
        try {
            Range<C> intersection = !range.hasLowerBound() ? range.intersection(Range.atLeast(discreteDomain.minValue())) : range;
            if (!range.hasUpperBound()) {
                intersection = intersection.intersection(Range.atMost(discreteDomain.maxValue()));
            }
            return (intersection.isEmpty() || Range.compareOrThrow(range.lowerBound.leastValueAbove(discreteDomain), range.upperBound.greatestValueBelow(discreteDomain)) > 0) ? new EmptyContiguousSet(discreteDomain) : new RegularContiguousSet(intersection, discreteDomain);
        } catch (NoSuchElementException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    @GwtIncompatible
    public ImmutableSortedSet<C> createDescendingSet() {
        return new DescendingImmutableSortedSet(this);
    }

    public ContiguousSet<C> headSet(C c3) {
        return headSetImpl((Comparable) Preconditions.checkNotNull(c3), false);
    }

    public abstract ContiguousSet<C> headSetImpl(C c3, boolean z2);

    public abstract ContiguousSet<C> intersection(ContiguousSet<C> contiguousSet);

    public abstract Range<C> range();

    public abstract Range<C> range(BoundType boundType, BoundType boundType2);

    public ContiguousSet<C> subSet(C c3, C c4) {
        Preconditions.checkNotNull(c3);
        Preconditions.checkNotNull(c4);
        Preconditions.checkArgument(comparator().compare(c3, c4) <= 0);
        return subSetImpl(c3, true, c4, false);
    }

    public abstract ContiguousSet<C> subSetImpl(C c3, boolean z2, C c4, boolean z3);

    public ContiguousSet<C> tailSet(C c3) {
        return tailSetImpl((Comparable) Preconditions.checkNotNull(c3), true);
    }

    public abstract ContiguousSet<C> tailSetImpl(C c3, boolean z2);

    public String toString() {
        return range().toString();
    }

    @Beta
    public static ContiguousSet<Long> closed(long j2, long j3) {
        return create(Range.closed(Long.valueOf(j2), Long.valueOf(j3)), DiscreteDomain.longs());
    }

    @Beta
    public static ContiguousSet<Long> closedOpen(long j2, long j3) {
        return create(Range.closedOpen(Long.valueOf(j2), Long.valueOf(j3)), DiscreteDomain.longs());
    }

    @GwtIncompatible
    public ContiguousSet<C> headSet(C c3, boolean z2) {
        return headSetImpl((Comparable) Preconditions.checkNotNull(c3), z2);
    }

    @GwtIncompatible
    public ContiguousSet<C> subSet(C c3, boolean z2, C c4, boolean z3) {
        Preconditions.checkNotNull(c3);
        Preconditions.checkNotNull(c4);
        Preconditions.checkArgument(comparator().compare(c3, c4) <= 0);
        return subSetImpl(c3, z2, c4, z3);
    }

    @GwtIncompatible
    public ContiguousSet<C> tailSet(C c3, boolean z2) {
        return tailSetImpl((Comparable) Preconditions.checkNotNull(c3), z2);
    }
}
