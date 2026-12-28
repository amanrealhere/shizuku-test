package p412r0;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p024b1.C0972b;
import p256k2.C6286c0;
import p450t0.C9629d;
import p450t0.C9663o;

/* JADX INFO: renamed from: r0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C8817g extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f36764b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6286c0 f36765c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0972b f36766d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f36767e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8817g(long j11, C6286c0 c6286c0, C0972b c0972b, int i11) {
        super(2);
        this.f36764b = j11;
        this.f36765c = c6286c0;
        this.f36766d = c0972b;
        this.f36767e = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        AbstractC8814d.m18061a(this.f36764b, this.f36765c, this.f36766d, (C9663o) obj, C9629d.m18758P(this.f36767e | 1));
        return Unit.f28134a;
    }
}
