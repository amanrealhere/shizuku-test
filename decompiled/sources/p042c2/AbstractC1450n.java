package p042c2;

import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0138j0;
import p135f1.AbstractC4518k;
import p578y9.AbstractC12687ve;
import p600z.C12954u;

/* JADX INFO: renamed from: c2.n */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1450n extends AbstractC4518k {

    /* JADX INFO: renamed from: V1 */
    public AbstractC4518k f5839V1;

    /* JADX INFO: renamed from: Z */
    public final int f5840Z = AbstractC1443k1.m3254f(this);

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: l0 */
    public final void mo3257l0() {
        super.mo3257l0();
        for (AbstractC4518k abstractC4518k = this.f5839V1; abstractC4518k != null; abstractC4518k = abstractC4518k.f22179f) {
            abstractC4518k.mo3263u0(this.f22168H);
            if (!abstractC4518k.f22173Y) {
                abstractC4518k.mo3257l0();
            }
        }
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: m0 */
    public final void mo3258m0() {
        for (AbstractC4518k abstractC4518k = this.f5839V1; abstractC4518k != null; abstractC4518k = abstractC4518k.f22179f) {
            abstractC4518k.mo3258m0();
        }
        super.mo3258m0();
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: q0 */
    public final void mo3259q0() {
        super.mo3259q0();
        for (AbstractC4518k abstractC4518k = this.f5839V1; abstractC4518k != null; abstractC4518k = abstractC4518k.f22179f) {
            abstractC4518k.mo3259q0();
        }
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: r0 */
    public final void mo3260r0() {
        for (AbstractC4518k abstractC4518k = this.f5839V1; abstractC4518k != null; abstractC4518k = abstractC4518k.f22179f) {
            abstractC4518k.mo3260r0();
        }
        super.mo3260r0();
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: s0 */
    public final void mo3261s0() {
        super.mo3261s0();
        for (AbstractC4518k abstractC4518k = this.f5839V1; abstractC4518k != null; abstractC4518k = abstractC4518k.f22179f) {
            abstractC4518k.mo3261s0();
        }
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: t0 */
    public final void mo3262t0(AbstractC4518k abstractC4518k) {
        this.f22174a = abstractC4518k;
        for (AbstractC4518k abstractC4518k2 = this.f5839V1; abstractC4518k2 != null; abstractC4518k2 = abstractC4518k2.f22179f) {
            abstractC4518k2.mo3262t0(abstractC4518k);
        }
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: u0 */
    public final void mo3263u0(AbstractC1440j1 abstractC1440j1) {
        this.f22168H = abstractC1440j1;
        for (AbstractC4518k abstractC4518k = this.f5839V1; abstractC4518k != null; abstractC4518k = abstractC4518k.f22179f) {
            abstractC4518k.mo3263u0(abstractC1440j1);
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final void m3264v0(InterfaceC1447m interfaceC1447m) {
        AbstractC4518k abstractC4518k = ((AbstractC4518k) interfaceC1447m).f22174a;
        if (abstractC4518k != interfaceC1447m) {
            AbstractC4518k abstractC4518k2 = interfaceC1447m instanceof AbstractC4518k ? (AbstractC4518k) interfaceC1447m : null;
            AbstractC4518k abstractC4518k3 = abstractC4518k2 != null ? abstractC4518k2.f22178e : null;
            if (abstractC4518k != this.f22174a || !AbstractC6405j.m14274b(abstractC4518k3, this)) {
                throw new IllegalStateException("Cannot delegate to an already delegated node");
            }
            return;
        }
        if (abstractC4518k.f22173Y) {
            AbstractC12687ve.m22203b("Cannot delegate to an already attached node");
            throw null;
        }
        abstractC4518k.mo3262t0(this.f22174a);
        int i11 = this.f22176c;
        int iM3255g = AbstractC1443k1.m3255g(abstractC4518k);
        abstractC4518k.f22176c = iM3255g;
        int i12 = this.f22176c;
        int i13 = iM3255g & 2;
        if (i13 != 0 && (i12 & 2) != 0 && !(this instanceof InterfaceC1483y)) {
            AbstractC12687ve.m22203b("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + abstractC4518k);
            throw null;
        }
        abstractC4518k.f22179f = this.f5839V1;
        this.f5839V1 = abstractC4518k;
        abstractC4518k.f22178e = this;
        m3266x0(iM3255g | i12, false);
        if (this.f22173Y) {
            if (i13 == 0 || (i11 & 2) != 0) {
                mo3263u0(this.f22168H);
            } else {
                C0138j0 c0138j0 = AbstractC1426f.m3137v(this).f5763p2;
                this.f22174a.mo3263u0(null);
                c0138j0.m370l();
            }
            abstractC4518k.mo3257l0();
            abstractC4518k.mo3260r0();
            AbstractC1443k1.m3249a(abstractC4518k);
        }
    }

    /* JADX INFO: renamed from: w0 */
    public final void m3265w0(InterfaceC1447m interfaceC1447m) {
        AbstractC4518k abstractC4518k = null;
        for (AbstractC4518k abstractC4518k2 = this.f5839V1; abstractC4518k2 != null; abstractC4518k2 = abstractC4518k2.f22179f) {
            if (abstractC4518k2 == interfaceC1447m) {
                boolean z9 = abstractC4518k2.f22173Y;
                if (z9) {
                    C12954u c12954u = AbstractC1443k1.f5832a;
                    if (!z9) {
                        AbstractC12687ve.m22203b("autoInvalidateRemovedNode called on unattached node");
                        throw null;
                    }
                    AbstractC1443k1.m3250b(abstractC4518k2, -1, 2);
                    abstractC4518k2.mo3261s0();
                    abstractC4518k2.mo3258m0();
                }
                abstractC4518k2.mo3262t0(abstractC4518k2);
                abstractC4518k2.f22177d = 0;
                if (abstractC4518k == null) {
                    this.f5839V1 = abstractC4518k2.f22179f;
                } else {
                    abstractC4518k.f22179f = abstractC4518k2.f22179f;
                }
                abstractC4518k2.f22179f = null;
                abstractC4518k2.f22178e = null;
                int i11 = this.f22176c;
                int iM3255g = AbstractC1443k1.m3255g(this);
                m3266x0(iM3255g, true);
                if (this.f22173Y && (i11 & 2) != 0 && (iM3255g & 2) == 0) {
                    C0138j0 c0138j0 = AbstractC1426f.m3137v(this).f5763p2;
                    this.f22174a.mo3263u0(null);
                    c0138j0.m370l();
                    return;
                }
                return;
            }
            abstractC4518k = abstractC4518k2;
        }
        throw new IllegalStateException(("Could not find delegate: " + interfaceC1447m).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r2v2, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX INFO: renamed from: x0 */
    public final void m3266x0(int i11, boolean z9) {
        AbstractC4518k abstractC4518k;
        int i12 = this.f22176c;
        this.f22176c = i11;
        if (i12 != i11) {
            AbstractC4518k abstractC4518k2 = this.f22174a;
            if (abstractC4518k2 == this) {
                this.f22177d = i11;
            }
            boolean z11 = this.f22173Y;
            ?? r5 = this;
            if (z11) {
                while (r5 != 0) {
                    i11 |= r5.f22176c;
                    r5.f22176c = i11;
                    if (r5 == abstractC4518k2) {
                        break;
                    } else {
                        r5 = r5.f22178e;
                    }
                }
                if (z9 && r5 == abstractC4518k2) {
                    i11 = AbstractC1443k1.m3255g(abstractC4518k2);
                    abstractC4518k2.f22176c = i11;
                }
                int i13 = i11 | ((r5 == 0 || (abstractC4518k = r5.f22179f) == null) ? 0 : abstractC4518k.f22177d);
                for (?? r11 = r5; r11 != 0; r11 = r11.f22178e) {
                    i13 |= r11.f22176c;
                    r11.f22177d = i13;
                }
            }
        }
    }
}
