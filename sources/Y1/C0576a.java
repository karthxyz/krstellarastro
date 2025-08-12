package y1;

import java.net.InetAddress;
import java.util.Collection;
import v1.g;

/* renamed from: y1.a  reason: case insensitive filesystem */
public final class C0576a implements Cloneable {

    /* renamed from: z  reason: collision with root package name */
    public static final C0576a f6739z = new C0576a(false, (g) null, (InetAddress) null, false, (String) null, true, true, false, 50, true, (Collection) null, (Collection) null, -1, -1, -1, true, true);

    /* renamed from: c  reason: collision with root package name */
    public final boolean f6740c;

    /* renamed from: d  reason: collision with root package name */
    public final g f6741d;

    /* renamed from: f  reason: collision with root package name */
    public final InetAddress f6742f;
    public final boolean g;

    /* renamed from: i  reason: collision with root package name */
    public final String f6743i;

    /* renamed from: j  reason: collision with root package name */
    public final boolean f6744j;

    /* renamed from: o  reason: collision with root package name */
    public final boolean f6745o;

    /* renamed from: p  reason: collision with root package name */
    public final boolean f6746p;

    /* renamed from: q  reason: collision with root package name */
    public final int f6747q;

    /* renamed from: r  reason: collision with root package name */
    public final boolean f6748r;

    /* renamed from: s  reason: collision with root package name */
    public final Collection f6749s;

    /* renamed from: t  reason: collision with root package name */
    public final Collection f6750t;

    /* renamed from: u  reason: collision with root package name */
    public final int f6751u;

    /* renamed from: v  reason: collision with root package name */
    public final int f6752v;

    /* renamed from: w  reason: collision with root package name */
    public final int f6753w;

    /* renamed from: x  reason: collision with root package name */
    public final boolean f6754x;

    /* renamed from: y  reason: collision with root package name */
    public final boolean f6755y;

    public C0576a(boolean z2, g gVar, InetAddress inetAddress, boolean z3, String str, boolean z4, boolean z5, boolean z6, int i2, boolean z7, Collection collection, Collection collection2, int i3, int i4, int i5, boolean z8, boolean z9) {
        this.f6740c = z2;
        this.f6741d = gVar;
        this.f6742f = inetAddress;
        this.g = z3;
        this.f6743i = str;
        this.f6744j = z4;
        this.f6745o = z5;
        this.f6746p = z6;
        this.f6747q = i2;
        this.f6748r = z7;
        this.f6749s = collection;
        this.f6750t = collection2;
        this.f6751u = i3;
        this.f6752v = i4;
        this.f6753w = i5;
        this.f6754x = z8;
        this.f6755y = z9;
    }

    public final Object clone() {
        return (C0576a) super.clone();
    }

    public final String toString() {
        return "[expectContinueEnabled=" + this.f6740c + ", proxy=" + this.f6741d + ", localAddress=" + this.f6742f + ", cookieSpec=" + this.f6743i + ", redirectsEnabled=" + this.f6744j + ", relativeRedirectsAllowed=" + this.f6745o + ", maxRedirects=" + this.f6747q + ", circularRedirectsAllowed=" + this.f6746p + ", authenticationEnabled=" + this.f6748r + ", targetPreferredAuthSchemes=" + this.f6749s + ", proxyPreferredAuthSchemes=" + this.f6750t + ", connectionRequestTimeout=" + this.f6751u + ", connectTimeout=" + this.f6752v + ", socketTimeout=" + this.f6753w + ", contentCompressionEnabled=" + this.f6754x + ", normalizeUri=" + this.f6755y + "]";
    }
}
