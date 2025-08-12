package androidx.fragment.app;

import androidx.activity.result.b;
import androidx.activity.result.g;
import d.C0304a;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: androidx.fragment.app.w  reason: case insensitive filesystem */
public final class C0203w extends C0205y {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0202v f3369a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AtomicReference f3370b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0304a f3371c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ b f3372d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Fragment f3373e;

    public C0203w(Fragment fragment, C0202v vVar, AtomicReference atomicReference, C0304a aVar, b bVar) {
        this.f3373e = fragment;
        this.f3369a = vVar;
        this.f3370b = atomicReference;
        this.f3371c = aVar;
        this.f3372d = bVar;
    }

    public final void a() {
        Fragment fragment = this.f3373e;
        this.f3370b.set(((g) this.f3369a.c()).c(fragment.generateActivityResultKey(), fragment, this.f3371c, this.f3372d));
    }
}
