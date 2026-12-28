package p295lx;

import kotlin.jvm.internal.AbstractC6405j;
import mx.C7398f;
import p358ov.AbstractC8039i;

/* JADX INFO: renamed from: lx.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6987f0 extends AbstractC7007p0 {

    /* JADX INFO: renamed from: a */
    public final AbstractC6977b0 f30063a;

    public C6987f0(AbstractC8039i kotlinBuiltIns) {
        AbstractC6405j.m14278f(kotlinBuiltIns, "kotlinBuiltIns");
        this.f30063a = kotlinBuiltIns.m17094o();
    }

    @Override // p295lx.AbstractC7007p0
    /* JADX INFO: renamed from: a */
    public final EnumC6981c1 mo15189a() {
        return EnumC6981c1.OUT_VARIANCE;
    }

    @Override // p295lx.AbstractC7007p0
    /* JADX INFO: renamed from: b */
    public final AbstractC7022x mo15190b() {
        return this.f30063a;
    }

    @Override // p295lx.AbstractC7007p0
    /* JADX INFO: renamed from: c */
    public final boolean mo15191c() {
        return true;
    }

    @Override // p295lx.AbstractC7007p0
    /* JADX INFO: renamed from: d */
    public final AbstractC7007p0 mo15192d(C7398f kotlinTypeRefiner) {
        AbstractC6405j.m14278f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }
}
