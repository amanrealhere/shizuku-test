package tw;

import kotlin.jvm.internal.AbstractC6405j;
import p545x9.AbstractC11676ba;

/* JADX INFO: renamed from: tw.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C9897e extends AbstractC11676ba {

    /* JADX INFO: renamed from: b */
    public final String f40561b;

    /* JADX INFO: renamed from: c */
    public final String f40562c;

    public C9897e(String name, String desc) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(desc, "desc");
        this.f40561b = name;
        this.f40562c = desc;
    }

    @Override // p545x9.AbstractC11676ba
    /* JADX INFO: renamed from: a */
    public final String mo19129a() {
        return this.f40561b + this.f40562c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9897e)) {
            return false;
        }
        C9897e c9897e = (C9897e) obj;
        return AbstractC6405j.m14274b(this.f40561b, c9897e.f40561b) && AbstractC6405j.m14274b(this.f40562c, c9897e.f40562c);
    }

    public final int hashCode() {
        return this.f40562c.hashCode() + (this.f40561b.hashCode() * 31);
    }
}
