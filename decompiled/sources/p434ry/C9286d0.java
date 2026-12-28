package p434ry;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p474u9.AbstractC10177l0;
import p545x9.AbstractC11768j6;
import p566xx.AbstractC12172v;
import py.C8358k;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.d0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9286d0 implements InterfaceC8354g {

    /* JADX INFO: renamed from: a */
    public final String f38264a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8354g f38265b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC8354g f38266c;

    public C9286d0(String str, InterfaceC8354g interfaceC8354g, InterfaceC8354g interfaceC8354g2) {
        this.f38264a = str;
        this.f38265b = interfaceC8354g;
        this.f38266c = interfaceC8354g2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9286d0)) {
            return false;
        }
        C9286d0 c9286d0 = (C9286d0) obj;
        return AbstractC6405j.m14274b(this.f38264a, c9286d0.f38264a) && AbstractC6405j.m14274b(this.f38265b, c9286d0.f38265b) && AbstractC6405j.m14274b(this.f38266c, c9286d0.f38266c);
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: f */
    public final AbstractC11768j6 mo17472f() {
        return C8358k.f35409d;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: g */
    public final String mo17473g() {
        return this.f38264a;
    }

    @Override // py.InterfaceC8354g
    public final List getAnnotations() {
        return C7339v.f30921a;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: h */
    public final boolean mo17474h() {
        return false;
    }

    public final int hashCode() {
        return this.f38266c.hashCode() + ((this.f38265b.hashCode() + (this.f38264a.hashCode() * 31)) * 31);
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: i */
    public final int mo17475i(String name) {
        AbstractC6405j.m14278f(name, "name");
        Integer numM21695p = AbstractC12172v.m21695p(name);
        if (numM21695p != null) {
            return numM21695p.intValue();
        }
        throw new IllegalArgumentException(name.concat(" is not a valid map index"));
    }

    @Override // py.InterfaceC8354g
    public final boolean isInline() {
        return false;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: j */
    public final int mo17476j() {
        return 2;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: k */
    public final String mo17477k(int i11) {
        return String.valueOf(i11);
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: l */
    public final List mo17478l(int i11) {
        if (i11 >= 0) {
            return C7339v.f30921a;
        }
        throw new IllegalArgumentException(AbstractC0073a.m167s(AbstractC10177l0.m19444j(i11, "Illegal index ", ArcCommonLog.TAG_COMMA), this.f38264a, " expects only non-negative indices").toString());
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: m */
    public final InterfaceC8354g mo17479m(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException(AbstractC0073a.m167s(AbstractC10177l0.m19444j(i11, "Illegal index ", ArcCommonLog.TAG_COMMA), this.f38264a, " expects only non-negative indices").toString());
        }
        int i12 = i11 % 2;
        if (i12 == 0) {
            return this.f38265b;
        }
        if (i12 == 1) {
            return this.f38266c;
        }
        throw new IllegalStateException("Unreached");
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: n */
    public final boolean mo17480n(int i11) {
        if (i11 >= 0) {
            return false;
        }
        throw new IllegalArgumentException(AbstractC0073a.m167s(AbstractC10177l0.m19444j(i11, "Illegal index ", ArcCommonLog.TAG_COMMA), this.f38264a, " expects only non-negative indices").toString());
    }

    public final String toString() {
        return this.f38264a + '(' + this.f38265b + ArcCommonLog.TAG_COMMA + this.f38266c + ')';
    }
}
