package p382q0;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import p274l1.C6521f;
import p333o1.InterfaceC7765d;
import p522w9.AbstractC11247pd;

/* JADX INFO: renamed from: q0.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C8432q0 extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ float f35775b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f35776c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8432q0(long j11, float f11) {
        super(1);
        this.f35775b = f11;
        this.f35776c = j11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC7765d interfaceC7765d = (InterfaceC7765d) obj;
        float f11 = this.f35775b;
        float f12 = 2;
        interfaceC7765d.mo3209u(this.f35776c, AbstractC11247pd.m20526a(0.0f, interfaceC7765d.mo118N(f11) / f12), AbstractC11247pd.m20526a(C6521f.m14539d(interfaceC7765d.mo3204c()), interfaceC7765d.mo118N(f11) / f12), interfaceC7765d.mo118N(f11));
        return Unit.f28134a;
    }
}
