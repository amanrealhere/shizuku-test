package p412r0;

import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6406k;
import mu.C7340w;
import p003a2.AbstractC0055s0;
import p003a2.InterfaceC0032h0;
import p003a2.InterfaceC0039k0;
import p080d1.C3712r;
import p494v2.C10640a;
import p578y9.AbstractC12324ba;

/* JADX INFO: renamed from: r0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C8811a extends AbstractC6406k implements Function3 {

    /* JADX INFO: renamed from: b */
    public static final C8811a f36755b = new C8811a(3);

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC0039k0 interfaceC0039k0 = (InterfaceC0039k0) obj;
        long j11 = ((C10640a) obj3).f42514a;
        int iMo119T = interfaceC0039k0.mo119T(AbstractC8813c.f36757a);
        int i11 = iMo119T * 2;
        AbstractC0055s0 abstractC0055s0Mo94z = ((InterfaceC0032h0) obj2).mo94z(AbstractC12324ba.m21855j(i11, j11, 0));
        int i12 = abstractC0055s0Mo94z.f105b;
        return interfaceC0039k0.mo109U(abstractC0055s0Mo94z.f104a - i11, i12, C7340w.f30922a, new C3712r(abstractC0055s0Mo94z, iMo119T));
    }
}
