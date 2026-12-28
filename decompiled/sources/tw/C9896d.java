package tw;

import kotlin.jvm.internal.AbstractC6405j;
import p545x9.AbstractC11676ba;

/* JADX INFO: renamed from: tw.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C9896d extends AbstractC11676ba {

    /* JADX INFO: renamed from: b */
    public final String f40559b;

    /* JADX INFO: renamed from: c */
    public final String f40560c;

    public C9896d(String name, String desc) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(desc, "desc");
        this.f40559b = name;
        this.f40560c = desc;
    }

    @Override // p545x9.AbstractC11676ba
    /* JADX INFO: renamed from: a */
    public final String mo19129a() {
        return this.f40559b + ':' + this.f40560c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9896d)) {
            return false;
        }
        C9896d c9896d = (C9896d) obj;
        return AbstractC6405j.m14274b(this.f40559b, c9896d.f40559b) && AbstractC6405j.m14274b(this.f40560c, c9896d.f40560c);
    }

    public final int hashCode() {
        return this.f40560c.hashCode() + (this.f40559b.hashCode() * 31);
    }
}
