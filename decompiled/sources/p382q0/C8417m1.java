package p382q0;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p024b1.C0972b;
import p135f1.InterfaceC4519l;
import p450t0.C9629d;
import p450t0.C9663o;

/* JADX INFO: renamed from: q0.m1 */
/* JADX INFO: loaded from: classes.dex */
public final class C8417m1 extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4519l f35694b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f35695c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0972b f35696d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8417m1(InterfaceC4519l interfaceC4519l, float f11, C0972b c0972b, int i11) {
        super(2);
        this.f35694b = interfaceC4519l;
        this.f35695c = f11;
        this.f35696d = c0972b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        int iM18758P = C9629d.m18758P(391);
        AbstractC8429p1.m17518b(this.f35694b, this.f35695c, this.f35696d, (C9663o) obj, iM18758P);
        return Unit.f28134a;
    }
}
