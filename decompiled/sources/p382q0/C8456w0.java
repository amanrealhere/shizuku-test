package p382q0;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p135f1.InterfaceC4519l;
import p450t0.C9629d;
import p450t0.C9663o;

/* JADX INFO: renamed from: q0.w0 */
/* JADX INFO: loaded from: classes.dex */
public final class C8456w0 extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f35877b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4519l f35878c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f35879d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C8452v0 f35880e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8456w0(boolean z9, InterfaceC4519l interfaceC4519l, boolean z11, C8452v0 c8452v0, int i11) {
        super(2);
        this.f35877b = z9;
        this.f35878c = interfaceC4519l;
        this.f35879d = z11;
        this.f35880e = c8452v0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        int iM18758P = C9629d.m18758P(49);
        AbstractC8460x0.m17529a(this.f35877b, this.f35878c, this.f35879d, this.f35880e, (C9663o) obj, iM18758P);
        return Unit.f28134a;
    }
}
