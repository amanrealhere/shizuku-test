package p382q0;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p024b1.C0972b;
import p134f0.C4462i;
import p135f1.InterfaceC4519l;
import p450t0.C9629d;
import p450t0.C9663o;

/* JADX INFO: renamed from: q0.h2 */
/* JADX INFO: loaded from: classes.dex */
public final class C8398h2 extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ int f35603H;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4519l f35604b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C8418m2 f35605c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f35606d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C4462i f35607e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C0972b f35608f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C0972b f35609s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8398h2(InterfaceC4519l interfaceC4519l, C8418m2 c8418m2, boolean z9, C4462i c4462i, C0972b c0972b, C0972b c0972b2, int i11) {
        super(2);
        this.f35604b = interfaceC4519l;
        this.f35605c = c8418m2;
        this.f35606d = z9;
        this.f35607e = c4462i;
        this.f35608f = c0972b;
        this.f35609s = c0972b2;
        this.f35603H = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        AbstractC8410k2.m17509d(this.f35604b, this.f35605c, this.f35606d, this.f35607e, this.f35608f, this.f35609s, (C9663o) obj, C9629d.m18758P(this.f35603H | 1));
        return Unit.f28134a;
    }
}
