package p382q0;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import p003a2.AbstractC0053r0;
import p003a2.AbstractC0055s0;
import p003a2.InterfaceC0039k0;
import p163g0.AbstractC4961i;
import p163g0.C4946c;
import p163g0.InterfaceC4952e;
import p163g0.InterfaceC4957g;
import p494v2.C10640a;

/* JADX INFO: renamed from: q0.m */
/* JADX INFO: loaded from: classes.dex */
public final class C8415m extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ InterfaceC0039k0 f35685H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ InterfaceC4957g f35686L;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC0055s0 f35687b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f35688c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC0055s0 f35689d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC4952e f35690e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ long f35691f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ AbstractC0055s0 f35692s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8415m(AbstractC0055s0 abstractC0055s0, int i11, AbstractC0055s0 abstractC0055s1, InterfaceC4952e interfaceC4952e, long j11, AbstractC0055s0 abstractC0055s2, InterfaceC0039k0 interfaceC0039k0, InterfaceC4957g interfaceC4957g, int i12) {
        super(1);
        this.f35687b = abstractC0055s0;
        this.f35688c = i11;
        this.f35689d = abstractC0055s1;
        this.f35690e = interfaceC4952e;
        this.f35691f = j11;
        this.f35692s = abstractC0055s2;
        this.f35685H = interfaceC0039k0;
        this.f35686L = interfaceC4957g;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iM19965h;
        int iM19965h2;
        AbstractC0053r0 abstractC0053r0 = (AbstractC0053r0) obj;
        AbstractC0055s0 abstractC0055s0 = this.f35687b;
        int i11 = abstractC0055s0.f105b;
        int i12 = this.f35688c;
        int i13 = 0;
        AbstractC0053r0.m129f(abstractC0053r0, abstractC0055s0, 0, (i12 - i11) / 2);
        C4946c c4946c = AbstractC4961i.f23490e;
        InterfaceC4952e interfaceC4952e = this.f35690e;
        boolean zM14274b = AbstractC6405j.m14274b(interfaceC4952e, c4946c);
        AbstractC0055s0 abstractC0055s1 = this.f35692s;
        AbstractC0055s0 abstractC0055s2 = this.f35689d;
        long j11 = this.f35691f;
        if (zM14274b) {
            int iM19965h3 = C10640a.m19965h(j11);
            int i14 = abstractC0055s2.f104a;
            iM19965h = (iM19965h3 - i14) / 2;
            int i15 = abstractC0055s0.f104a;
            if (iM19965h < i15) {
                iM19965h2 = i15 - iM19965h;
            } else if (i14 + iM19965h > C10640a.m19965h(j11) - abstractC0055s1.f104a) {
                iM19965h2 = (C10640a.m19965h(j11) - abstractC0055s1.f104a) - (abstractC0055s2.f104a + iM19965h);
            }
            iM19965h += iM19965h2;
        } else {
            iM19965h = AbstractC6405j.m14274b(interfaceC4952e, AbstractC4961i.f23487b) ? (C10640a.m19965h(j11) - abstractC0055s2.f104a) - abstractC0055s1.f104a : Math.max(this.f35685H.mo119T(AbstractC8427p.f35757b), abstractC0055s0.f104a);
        }
        InterfaceC4957g interfaceC4957g = this.f35686L;
        if (AbstractC6405j.m14274b(interfaceC4957g, c4946c)) {
            i13 = (i12 - abstractC0055s2.f105b) / 2;
        } else if (AbstractC6405j.m14274b(interfaceC4957g, AbstractC4961i.f23489d)) {
            i13 = i12 - abstractC0055s2.f105b;
        }
        AbstractC0053r0.m129f(abstractC0053r0, abstractC0055s2, iM19965h, i13);
        AbstractC0053r0.m129f(abstractC0053r0, abstractC0055s1, C10640a.m19965h(j11) - abstractC0055s1.f104a, (i12 - abstractC0055s1.f105b) / 2);
        return Unit.f28134a;
    }
}
