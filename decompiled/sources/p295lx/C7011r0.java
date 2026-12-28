package p295lx;

import kotlin.jvm.internal.AbstractC6405j;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9224s0;
import p578y9.AbstractC12525me;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: lx.r0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7011r0 extends AbstractC7013s0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f30103b;

    /* JADX INFO: renamed from: c */
    public final AbstractC7013s0 f30104c;

    public /* synthetic */ C7011r0(AbstractC7013s0 abstractC7013s0, int i11) {
        this.f30103b = i11;
        this.f30104c = abstractC7013s0;
    }

    @Override // p295lx.AbstractC7013s0
    /* JADX INFO: renamed from: a */
    public boolean mo15197a() {
        switch (this.f30103b) {
            case 1:
                return this.f30104c.mo15197a();
            default:
                return super.mo15197a();
        }
    }

    @Override // p295lx.AbstractC7013s0
    /* JADX INFO: renamed from: b */
    public boolean mo15209b() {
        switch (this.f30103b) {
            case 1:
                return true;
            default:
                return super.mo15209b();
        }
    }

    @Override // p295lx.AbstractC7013s0
    /* JADX INFO: renamed from: c */
    public final InterfaceC9542h mo15210c(InterfaceC9542h annotations) {
        switch (this.f30103b) {
            case 0:
                AbstractC6405j.m14278f(annotations, "annotations");
                break;
            default:
                AbstractC6405j.m14278f(annotations, "annotations");
                break;
        }
        return this.f30104c.mo15210c(annotations);
    }

    @Override // p295lx.AbstractC7013s0
    /* JADX INFO: renamed from: d */
    public final AbstractC7007p0 mo14011d(AbstractC7022x abstractC7022x) {
        switch (this.f30103b) {
            case 0:
                return this.f30104c.mo14011d(abstractC7022x);
            default:
                AbstractC7007p0 abstractC7007p0Mo14011d = this.f30104c.mo14011d(abstractC7022x);
                if (abstractC7007p0Mo14011d == null) {
                    return null;
                }
                InterfaceC9203i interfaceC9203iMo13435f = abstractC7022x.mo15168i0().mo13435f();
                return AbstractC12525me.m22043a(abstractC7007p0Mo14011d, interfaceC9203iMo13435f instanceof InterfaceC9224s0 ? (InterfaceC9224s0) interfaceC9203iMo13435f : null);
        }
    }

    @Override // p295lx.AbstractC7013s0
    /* JADX INFO: renamed from: e */
    public final boolean mo15198e() {
        switch (this.f30103b) {
            case 0:
                break;
        }
        return this.f30104c.mo15198e();
    }

    @Override // p295lx.AbstractC7013s0
    /* JADX INFO: renamed from: f */
    public final AbstractC7022x mo15211f(AbstractC7022x topLevelType, EnumC6981c1 position) {
        switch (this.f30103b) {
            case 0:
                AbstractC6405j.m14278f(topLevelType, "topLevelType");
                AbstractC6405j.m14278f(position, "position");
                break;
            default:
                AbstractC6405j.m14278f(topLevelType, "topLevelType");
                AbstractC6405j.m14278f(position, "position");
                break;
        }
        return this.f30104c.mo15211f(topLevelType, position);
    }
}
