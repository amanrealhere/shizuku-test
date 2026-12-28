package p382q0;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p135f1.InterfaceC4519l;
import p450t0.C9629d;
import p450t0.C9663o;

/* JADX INFO: renamed from: q0.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class C8436r0 extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4519l f35787b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f35788c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f35789d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f35790e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f35791f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8436r0(InterfaceC4519l interfaceC4519l, float f11, long j11, int i11, int i12) {
        super(2);
        this.f35787b = interfaceC4519l;
        this.f35788c = f11;
        this.f35789d = j11;
        this.f35790e = i11;
        this.f35791f = i12;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        AbstractC8468z0.m17534e(this.f35787b, this.f35788c, this.f35789d, (C9663o) obj, C9629d.m18758P(this.f35790e | 1), this.f35791f);
        return Unit.f28134a;
    }
}
