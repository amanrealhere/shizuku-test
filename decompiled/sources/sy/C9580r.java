package sy;

import kotlin.jvm.internal.AbstractC6405j;
import p463ty.AbstractC9927z;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: sy.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C9580r extends AbstractC9563b0 {

    /* JADX INFO: renamed from: a */
    public final boolean f39302a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8354g f39303b;

    /* JADX INFO: renamed from: c */
    public final String f39304c;

    public C9580r(Object body, boolean z9, InterfaceC8354g interfaceC8354g) {
        AbstractC6405j.m14278f(body, "body");
        this.f39302a = z9;
        this.f39303b = interfaceC8354g;
        this.f39304c = body.toString();
        if (interfaceC8354g != null && !interfaceC8354g.isInline()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    @Override // sy.AbstractC9563b0
    /* JADX INFO: renamed from: e */
    public final String mo18710e() {
        return this.f39304c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C9580r.class != obj.getClass()) {
            return false;
        }
        C9580r c9580r = (C9580r) obj;
        return this.f39302a == c9580r.f39302a && AbstractC6405j.m14274b(this.f39304c, c9580r.f39304c);
    }

    @Override // sy.AbstractC9563b0
    /* JADX INFO: renamed from: f */
    public final boolean mo18711f() {
        return this.f39302a;
    }

    public final int hashCode() {
        return this.f39304c.hashCode() + (Boolean.hashCode(this.f39302a) * 31);
    }

    @Override // sy.AbstractC9563b0
    public final String toString() {
        boolean z9 = this.f39302a;
        String str = this.f39304c;
        if (!z9) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        AbstractC9927z.m19180a(sb2, str);
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return string;
    }
}
