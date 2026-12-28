package p434ry;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p474u9.AbstractC10177l0;
import p545x9.AbstractC11768j6;
import p566xx.AbstractC12172v;
import py.C8358k;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.l0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9312l0 implements InterfaceC8354g {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8354g f38304a;

    public AbstractC9312l0(InterfaceC8354g interfaceC8354g) {
        this.f38304a = interfaceC8354g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC9312l0)) {
            return false;
        }
        AbstractC9312l0 abstractC9312l0 = (AbstractC9312l0) obj;
        return AbstractC6405j.m14274b(this.f38304a, abstractC9312l0.f38304a) && AbstractC6405j.m14274b(mo17473g(), abstractC9312l0.mo17473g());
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: f */
    public final AbstractC11768j6 mo17472f() {
        return C8358k.f35408c;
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
        return mo17473g().hashCode() + (this.f38304a.hashCode() * 31);
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: i */
    public final int mo17475i(String name) {
        AbstractC6405j.m14278f(name, "name");
        Integer numM21695p = AbstractC12172v.m21695p(name);
        if (numM21695p != null) {
            return numM21695p.intValue();
        }
        throw new IllegalArgumentException(name.concat(" is not a valid list index"));
    }

    @Override // py.InterfaceC8354g
    public final boolean isInline() {
        return false;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: j */
    public final int mo17476j() {
        return 1;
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
        StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "Illegal index ", ArcCommonLog.TAG_COMMA);
        sbM19444j.append(mo17473g());
        sbM19444j.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbM19444j.toString().toString());
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: m */
    public final InterfaceC8354g mo17479m(int i11) {
        if (i11 >= 0) {
            return this.f38304a;
        }
        StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "Illegal index ", ArcCommonLog.TAG_COMMA);
        sbM19444j.append(mo17473g());
        sbM19444j.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbM19444j.toString().toString());
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: n */
    public final boolean mo17480n(int i11) {
        if (i11 >= 0) {
            return false;
        }
        StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "Illegal index ", ArcCommonLog.TAG_COMMA);
        sbM19444j.append(mo17473g());
        sbM19444j.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbM19444j.toString().toString());
    }

    public final String toString() {
        return mo17473g() + '(' + this.f38304a + ')';
    }
}
