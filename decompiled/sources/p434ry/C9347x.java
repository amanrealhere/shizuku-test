package p434ry;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import mu.AbstractC7332o;
import mu.C7331n;
import p083d4.C3905q0;
import p144fa.C4700g;
import p522w9.AbstractC11248pe;
import p545x9.AbstractC11768j6;
import py.C8357j;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C9347x extends C9283c1 {

    /* JADX INFO: renamed from: l */
    public final C8357j f38365l;

    /* JADX INFO: renamed from: m */
    public final C6866o f38366m;

    public C9347x(String str, int i11) {
        super(str, null, i11);
        this.f38365l = C8357j.f35406b;
        this.f38366m = AbstractC11248pe.m20529b(new C4700g(i11, str, this));
    }

    @Override // p434ry.C9283c1
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof InterfaceC8354g)) {
            return false;
        }
        InterfaceC8354g interfaceC8354g = (InterfaceC8354g) obj;
        return interfaceC8354g.mo17472f() == C8357j.f35406b && this.f38249a.equals(interfaceC8354g.mo17473g()) && AbstractC6405j.m14274b(AbstractC9354z0.m18515b(this), AbstractC9354z0.m18515b(interfaceC8354g));
    }

    @Override // p434ry.C9283c1, py.InterfaceC8354g
    /* JADX INFO: renamed from: f */
    public final AbstractC11768j6 mo17472f() {
        return this.f38365l;
    }

    @Override // p434ry.C9283c1
    public final int hashCode() {
        int iHashCode = this.f38249a.hashCode();
        C3905q0 c3905q0 = new C3905q0(this);
        int iHashCode2 = 1;
        while (c3905q0.hasNext()) {
            int i11 = iHashCode2 * 31;
            String str = (String) c3905q0.next();
            iHashCode2 = i11 + (str != null ? str.hashCode() : 0);
        }
        return (iHashCode * 31) + iHashCode2;
    }

    @Override // p434ry.C9283c1, py.InterfaceC8354g
    /* JADX INFO: renamed from: m */
    public final InterfaceC8354g mo17479m(int i11) {
        return ((InterfaceC8354g[]) this.f38366m.getValue())[i11];
    }

    @Override // p434ry.C9283c1
    public final String toString() {
        return AbstractC7332o.m15727O(new C7331n(2, this), ArcCommonLog.TAG_COMMA, this.f38249a.concat("("), ")", null, 56);
    }
}
