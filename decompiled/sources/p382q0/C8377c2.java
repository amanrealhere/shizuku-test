package p382q0;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p134f0.C4462i;
import p135f1.InterfaceC4519l;
import p200hv.C5475d;
import p450t0.C9629d;
import p450t0.C9663o;

/* JADX INFO: renamed from: q0.c2 */
/* JADX INFO: loaded from: classes.dex */
public final class C8377c2 extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C4462i f35484H;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ float f35485b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Function1 f35486c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC4519l f35487d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f35488e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C5475d f35489f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C8453v1 f35490s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8377c2(float f11, Function1 function1, InterfaceC4519l interfaceC4519l, boolean z9, C5475d c5475d, C8453v1 c8453v1, C4462i c4462i, int i11) {
        super(2);
        this.f35485b = f11;
        this.f35486c = function1;
        this.f35487d = interfaceC4519l;
        this.f35488e = z9;
        this.f35489f = c5475d;
        this.f35490s = c8453v1;
        this.f35484H = c4462i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        int iM18758P = C9629d.m18758P(1);
        AbstractC8410k2.m17506a(this.f35485b, this.f35486c, this.f35487d, this.f35488e, this.f35489f, this.f35490s, this.f35484H, (C9663o) obj, iM18758P);
        return Unit.f28134a;
    }
}
