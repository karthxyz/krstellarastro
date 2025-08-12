package t0;

import C0.o;
import f1.g;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;

/* renamed from: t0.H  reason: case insensitive filesystem */
public abstract class C0403H {

    /* renamed from: a  reason: collision with root package name */
    public final UUID f5440a;

    /* renamed from: b  reason: collision with root package name */
    public final o f5441b;

    /* renamed from: c  reason: collision with root package name */
    public final Set f5442c;

    public C0403H(UUID uuid, o oVar, LinkedHashSet linkedHashSet) {
        g.e(uuid, "id");
        g.e(oVar, "workSpec");
        g.e(linkedHashSet, "tags");
        this.f5440a = uuid;
        this.f5441b = oVar;
        this.f5442c = linkedHashSet;
    }
}
