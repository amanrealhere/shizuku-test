package p295lx;

import kotlin.jvm.internal.AbstractC6405j;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: lx.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C7006p extends AbstractC7013s0 {

    /* JADX INFO: renamed from: b */
    public final AbstractC7013s0 f30098b;

    /* JADX INFO: renamed from: c */
    public final AbstractC7013s0 f30099c;

    public C7006p(AbstractC7013s0 abstractC7013s0, AbstractC7013s0 abstractC7013s1) {
        this.f30098b = abstractC7013s0;
        this.f30099c = abstractC7013s1;
    }

    @Override // p295lx.AbstractC7013s0
    /* JADX INFO: renamed from: a */
    public final boolean mo15197a() {
        return this.f30098b.mo15197a() || this.f30099c.mo15197a();
    }

    @Override // p295lx.AbstractC7013s0
    /* JADX INFO: renamed from: b */
    public final boolean mo15209b() {
        return this.f30098b.mo15209b() || this.f30099c.mo15209b();
    }

    @Override // p295lx.AbstractC7013s0
    /* JADX INFO: renamed from: c */
    public final InterfaceC9542h mo15210c(InterfaceC9542h annotations) {
        AbstractC6405j.m14278f(annotations, "annotations");
        return this.f30099c.mo15210c(this.f30098b.mo15210c(annotations));
    }

    @Override // p295lx.AbstractC7013s0
    /* JADX INFO: renamed from: d */
    public final AbstractC7007p0 mo14011d(AbstractC7022x abstractC7022x) {
        AbstractC7007p0 abstractC7007p0Mo14011d = this.f30098b.mo14011d(abstractC7022x);
        return abstractC7007p0Mo14011d == null ? this.f30099c.mo14011d(abstractC7022x) : abstractC7007p0Mo14011d;
    }

    @Override // p295lx.AbstractC7013s0
    /* JADX INFO: renamed from: f */
    public final AbstractC7022x mo15211f(AbstractC7022x topLevelType, EnumC6981c1 position) {
        AbstractC6405j.m14278f(topLevelType, "topLevelType");
        AbstractC6405j.m14278f(position, "position");
        return this.f30099c.mo15211f(this.f30098b.mo15211f(topLevelType, position), position);
    }
}
