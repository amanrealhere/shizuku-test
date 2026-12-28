package p382q0;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p134f0.C4462i;
import p135f1.InterfaceC4519l;
import p450t0.C9629d;
import p450t0.C9663o;

/* JADX INFO: renamed from: q0.x1 */
/* JADX INFO: loaded from: classes.dex */
public final class C8461x1 extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C8372b2 f35891b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4462i f35892c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC4519l f35893d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C8453v1 f35894e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f35895f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f35896s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8461x1(C8372b2 c8372b2, C4462i c4462i, InterfaceC4519l interfaceC4519l, C8453v1 c8453v1, boolean z9, long j11, int i11) {
        super(2);
        this.f35891b = c8372b2;
        this.f35892c = c4462i;
        this.f35893d = interfaceC4519l;
        this.f35894e = c8453v1;
        this.f35895f = z9;
        this.f35896s = j11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        int iM18758P = C9629d.m18758P(196609);
        this.f35891b.m17489a(this.f35892c, this.f35893d, this.f35894e, this.f35895f, this.f35896s, (C9663o) obj, iM18758P);
        return Unit.f28134a;
    }
}
