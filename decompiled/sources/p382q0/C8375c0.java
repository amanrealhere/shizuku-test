package p382q0;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p024b1.C0972b;
import p135f1.InterfaceC4519l;
import p299m1.InterfaceC7052h0;
import p450t0.C9629d;
import p450t0.C9663o;

/* JADX INFO: renamed from: q0.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C8375c0 extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4519l f35471b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC7052h0 f35472c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C8365a0 f35473d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C8370b0 f35474e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C0972b f35475f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8375c0(InterfaceC4519l interfaceC4519l, InterfaceC7052h0 interfaceC7052h0, C8365a0 c8365a0, C8370b0 c8370b0, C0972b c0972b, int i11) {
        super(2);
        this.f35471b = interfaceC4519l;
        this.f35472c = interfaceC7052h0;
        this.f35473d = c8365a0;
        this.f35474e = c8370b0;
        this.f35475f = c0972b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        int iM18758P = C9629d.m18758P(196615);
        AbstractC8468z0.m17532c(this.f35471b, this.f35472c, this.f35473d, this.f35474e, this.f35475f, (C9663o) obj, iM18758P);
        return Unit.f28134a;
    }
}
