package p596yw;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import mu.C7339v;
import mx.C7401i;
import p295lx.AbstractC7007p0;
import p295lx.AbstractC7022x;
import p295lx.EnumC6981c1;
import p358ov.AbstractC8039i;
import p432rv.InterfaceC9203i;

/* JADX INFO: renamed from: yw.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C12895c implements InterfaceC12894b {

    /* JADX INFO: renamed from: a */
    public final AbstractC7007p0 f47658a;

    /* JADX INFO: renamed from: b */
    public C7401i f47659b;

    public C12895c(AbstractC7007p0 projection) {
        AbstractC6405j.m14278f(projection, "projection");
        this.f47658a = projection;
        projection.mo15189a();
        EnumC6981c1 enumC6981c1 = EnumC6981c1.INVARIANT;
    }

    @Override // p596yw.InterfaceC12894b
    /* JADX INFO: renamed from: a */
    public final AbstractC7007p0 mo15936a() {
        return this.f47658a;
    }

    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: e */
    public final AbstractC8039i mo15129e() {
        AbstractC8039i abstractC8039iMo15129e = this.f47658a.mo15190b().mo15168i0().mo15129e();
        AbstractC6405j.m14277e(abstractC8039iMo15129e, "getBuiltIns(...)");
        return abstractC8039iMo15129e;
    }

    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: f */
    public final /* bridge */ /* synthetic */ InterfaceC9203i mo13435f() {
        return null;
    }

    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: g */
    public final Collection mo15193g() {
        AbstractC7007p0 abstractC7007p0 = this.f47658a;
        AbstractC7022x abstractC7022xMo15190b = abstractC7007p0.mo15189a() == EnumC6981c1.OUT_VARIANCE ? abstractC7007p0.mo15190b() : mo15129e().m17094o();
        AbstractC6405j.m14275c(abstractC7022xMo15190b);
        return AbstractC7333p.m15779i(abstractC7022xMo15190b);
    }

    @Override // p295lx.InterfaceC7001m0
    public final List getParameters() {
        return C7339v.f30921a;
    }

    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: h */
    public final boolean mo13436h() {
        return false;
    }

    public final String toString() {
        return "CapturedTypeConstructor(" + this.f47658a + ')';
    }
}
