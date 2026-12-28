package cz;

import kotlin.jvm.internal.AbstractC6405j;
import md.C7247b;
import p227iz.C5909j;

/* JADX INFO: renamed from: cz.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C3591d {

    /* JADX INFO: renamed from: d */
    public static final C5909j f19440d;

    /* JADX INFO: renamed from: e */
    public static final C5909j f19441e;

    /* JADX INFO: renamed from: f */
    public static final C5909j f19442f;

    /* JADX INFO: renamed from: g */
    public static final C5909j f19443g;

    /* JADX INFO: renamed from: h */
    public static final C5909j f19444h;

    /* JADX INFO: renamed from: i */
    public static final C5909j f19445i;

    /* JADX INFO: renamed from: a */
    public final C5909j f19446a;

    /* JADX INFO: renamed from: b */
    public final C5909j f19447b;

    /* JADX INFO: renamed from: c */
    public final int f19448c;

    static {
        C5909j c5909j = C5909j.f26513d;
        f19440d = C7247b.m15586B(":");
        f19441e = C7247b.m15586B(":status");
        f19442f = C7247b.m15586B(":method");
        f19443g = C7247b.m15586B(":path");
        f19444h = C7247b.m15586B(":scheme");
        f19445i = C7247b.m15586B(":authority");
    }

    public C3591d(C5909j name, C5909j value) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(value, "value");
        this.f19446a = name;
        this.f19447b = value;
        this.f19448c = value.mo13546c() + name.mo13546c() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3591d)) {
            return false;
        }
        C3591d c3591d = (C3591d) obj;
        return AbstractC6405j.m14274b(this.f19446a, c3591d.f19446a) && AbstractC6405j.m14274b(this.f19447b, c3591d.f19447b);
    }

    public final int hashCode() {
        return this.f19447b.hashCode() + (this.f19446a.hashCode() * 31);
    }

    public final String toString() {
        return this.f19446a.m13554l() + ": " + this.f19447b.m13554l();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3591d(String name, String value) {
        this(C7247b.m15586B(name), C7247b.m15586B(value));
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(value, "value");
        C5909j c5909j = C5909j.f26513d;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3591d(C5909j name, String value) {
        this(name, C7247b.m15586B(value));
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(value, "value");
        C5909j c5909j = C5909j.f26513d;
    }
}
