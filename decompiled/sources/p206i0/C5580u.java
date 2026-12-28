package p206i0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p135f1.InterfaceC4519l;
import p450t0.C9629d;
import p450t0.C9663o;
import p522w9.AbstractC11028e2;

/* JADX INFO: renamed from: i0.u */
/* JADX INFO: loaded from: classes.dex */
public final class C5580u extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Function0 f25517b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4519l f25518c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C5547b0 f25519d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Function2 f25520e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5580u(Function0 function0, InterfaceC4519l interfaceC4519l, C5547b0 c5547b0, Function2 function2, int i11) {
        super(2);
        this.f25517b = function0;
        this.f25518c = interfaceC4519l;
        this.f25519d = c5547b0;
        this.f25520e = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iM18758P = C9629d.m18758P(1);
        AbstractC11028e2.m20367a(this.f25517b, this.f25518c, this.f25519d, this.f25520e, (C9663o) obj, iM18758P);
        return Unit.f28134a;
    }
}
