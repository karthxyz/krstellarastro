package com.google.common.graph;

import com.google.common.base.Preconditions;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

abstract class AbstractUndirectedNetworkConnections<N, E> implements NetworkConnections<N, E> {
    protected final Map<E, N> incidentEdgeMap;

    public AbstractUndirectedNetworkConnections(Map<E, N> map) {
        this.incidentEdgeMap = (Map) Preconditions.checkNotNull(map);
    }

    public void addInEdge(E e2, N n, boolean z2) {
        if (!z2) {
            addOutEdge(e2, n);
        }
    }

    public void addOutEdge(E e2, N n) {
        Preconditions.checkState(this.incidentEdgeMap.put(e2, n) == null);
    }

    public N adjacentNode(E e2) {
        return Preconditions.checkNotNull(this.incidentEdgeMap.get(e2));
    }

    public Set<E> inEdges() {
        return incidentEdges();
    }

    public Set<E> incidentEdges() {
        return Collections.unmodifiableSet(this.incidentEdgeMap.keySet());
    }

    public Set<E> outEdges() {
        return incidentEdges();
    }

    public Set<N> predecessors() {
        return adjacentNodes();
    }

    public N removeInEdge(E e2, boolean z2) {
        if (!z2) {
            return removeOutEdge(e2);
        }
        return null;
    }

    public N removeOutEdge(E e2) {
        return Preconditions.checkNotNull(this.incidentEdgeMap.remove(e2));
    }

    public Set<N> successors() {
        return adjacentNodes();
    }
}
