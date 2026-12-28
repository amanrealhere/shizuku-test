package p295lx;

import androidx.fragment.app.C0436e0;
import kotlin.jvm.internal.AbstractC6405j;
import mx.C7398f;
import p432rv.InterfaceC9224s0;
import p533ww.C11539k;
import p545x9.AbstractC11732g6;

/* JADX INFO: renamed from: lx.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C7012s extends AbstractC7010r implements InterfaceC6996k {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7012s(AbstractC6977b0 lowerBound, AbstractC6977b0 upperBound) {
        super(lowerBound, upperBound);
        AbstractC6405j.m14278f(lowerBound, "lowerBound");
        AbstractC6405j.m14278f(upperBound, "upperBound");
    }

    @Override // p295lx.AbstractC6978b1
    /* JADX INFO: renamed from: A0 */
    public final AbstractC6978b1 mo14016A0(C6993i0 newAttributes) {
        AbstractC6405j.m14278f(newAttributes, "newAttributes");
        return AbstractC6979c.m15144f(this.f30101b.mo14016A0(newAttributes), this.f30102c.mo14016A0(newAttributes));
    }

    @Override // p295lx.AbstractC7010r
    /* JADX INFO: renamed from: C0 */
    public final AbstractC6977b0 mo14017C0() {
        return this.f30101b;
    }

    @Override // p295lx.AbstractC7010r
    /* JADX INFO: renamed from: E0 */
    public final String mo14018E0(C11539k c11539k, C11539k c11539k2) {
        boolean zM20800n = c11539k2.f44598a.m20800n();
        AbstractC6977b0 abstractC6977b0 = this.f30102c;
        AbstractC6977b0 abstractC6977b1 = this.f30101b;
        if (!zM20800n) {
            return c11539k.m20749F(c11539k.m20766X(abstractC6977b1), c11539k.m20766X(abstractC6977b0), AbstractC11732g6.m21027e(this));
        }
        return "(" + c11539k.m20766X(abstractC6977b1) + ".." + c11539k.m20766X(abstractC6977b0) + ')';
    }

    @Override // p295lx.InterfaceC6996k
    /* JADX INFO: renamed from: I */
    public final boolean mo15202I() {
        AbstractC6977b0 abstractC6977b0 = this.f30101b;
        return (abstractC6977b0.mo15168i0().mo13435f() instanceof InterfaceC9224s0) && AbstractC6405j.m14274b(abstractC6977b0.mo15168i0(), this.f30102c.mo15168i0());
    }

    @Override // p295lx.InterfaceC6996k
    /* JADX INFO: renamed from: m */
    public final AbstractC6978b1 mo15203m(AbstractC7022x replacement) {
        AbstractC6978b1 abstractC6978b1M15144f;
        AbstractC6405j.m14278f(replacement, "replacement");
        AbstractC6978b1 abstractC6978b1Mo15131s0 = replacement.mo15131s0();
        if (abstractC6978b1Mo15131s0 instanceof AbstractC7010r) {
            abstractC6978b1M15144f = abstractC6978b1Mo15131s0;
        } else {
            if (!(abstractC6978b1Mo15131s0 instanceof AbstractC6977b0)) {
                throw new C0436e0(7);
            }
            AbstractC6977b0 abstractC6977b0 = (AbstractC6977b0) abstractC6978b1Mo15131s0;
            abstractC6978b1M15144f = AbstractC6979c.m15144f(abstractC6977b0, abstractC6977b0.mo14021u0(true));
        }
        return AbstractC6979c.m15147i(abstractC6978b1M15144f, abstractC6978b1Mo15131s0);
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: n0 */
    public final AbstractC7022x mo14022z0(C7398f kotlinTypeRefiner) {
        AbstractC6405j.m14278f(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC6977b0 type = this.f30101b;
        AbstractC6405j.m14278f(type, "type");
        AbstractC6977b0 type2 = this.f30102c;
        AbstractC6405j.m14278f(type2, "type");
        return new C7012s(type, type2);
    }

    @Override // p295lx.AbstractC7010r
    public final String toString() {
        return "(" + this.f30101b + ".." + this.f30102c + ')';
    }

    @Override // p295lx.AbstractC6978b1
    /* JADX INFO: renamed from: u0 */
    public final AbstractC6978b1 mo14021u0(boolean z9) {
        return AbstractC6979c.m15144f(this.f30101b.mo14021u0(z9), this.f30102c.mo14021u0(z9));
    }

    @Override // p295lx.AbstractC6978b1
    /* JADX INFO: renamed from: z0 */
    public final AbstractC6978b1 mo14022z0(C7398f kotlinTypeRefiner) {
        AbstractC6405j.m14278f(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC6977b0 type = this.f30101b;
        AbstractC6405j.m14278f(type, "type");
        AbstractC6977b0 type2 = this.f30102c;
        AbstractC6405j.m14278f(type2, "type");
        return new C7012s(type, type2);
    }
}
