package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;

@GwtIncompatible
final class DescendingImmutableSortedSet<E> extends ImmutableSortedSet<E> {
    private final ImmutableSortedSet<E> forward;

    public DescendingImmutableSortedSet(ImmutableSortedSet<E> immutableSortedSet) {
        super(Ordering.from(immutableSortedSet.comparator()).reverse());
        this.forward = immutableSortedSet;
    }

    public E ceiling(E e2) {
        return this.forward.floor(e2);
    }

    public boolean contains(Object obj) {
        return this.forward.contains(obj);
    }

    @GwtIncompatible("NavigableSet")
    public ImmutableSortedSet<E> createDescendingSet() {
        throw new AssertionError("should never be called");
    }

    @GwtIncompatible("NavigableSet")
    public UnmodifiableIterator<E> descendingIterator() {
        return this.forward.iterator();
    }

    @GwtIncompatible("NavigableSet")
    public ImmutableSortedSet<E> descendingSet() {
        return this.forward;
    }

    public E floor(E e2) {
        return this.forward.ceiling(e2);
    }

    public ImmutableSortedSet<E> headSetImpl(E e2, boolean z2) {
        return this.forward.tailSet(e2, z2).descendingSet();
    }

    public E higher(E e2) {
        return this.forward.lower(e2);
    }

    public int indexOf(Object obj) {
        int indexOf = this.forward.indexOf(obj);
        return indexOf == -1 ? indexOf : (size() - 1) - indexOf;
    }

    public boolean isPartialView() {
        return this.forward.isPartialView();
    }

    public UnmodifiableIterator<E> iterator() {
        return this.forward.descendingIterator();
    }

    public E lower(E e2) {
        return this.forward.higher(e2);
    }

    public int size() {
        return this.forward.size();
    }

    public ImmutableSortedSet<E> subSetImpl(E e2, boolean z2, E e3, boolean z3) {
        return this.forward.subSet(e3, z3, e2, z2).descendingSet();
    }

    public ImmutableSortedSet<E> tailSetImpl(E e2, boolean z2) {
        return this.forward.headSet(e2, z2).descendingSet();
    }
}
