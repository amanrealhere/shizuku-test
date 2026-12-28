package p382q0;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p024b1.C0972b;
import p135f1.InterfaceC4519l;
import p299m1.InterfaceC7052h0;
import p450t0.C9629d;
import p450t0.C9663o;

/* JADX INFO: renamed from: q0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C8379d extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ float f35492H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ long f35493L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ long f35494M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ long f35495Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ long f35496X;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0972b f35497b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4519l f35498c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Function2 f35499d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Function2 f35500e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC7052h0 f35501f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f35502s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8379d(C0972b c0972b, InterfaceC4519l interfaceC4519l, Function2 function2, Function2 function3, InterfaceC7052h0 interfaceC7052h0, long j11, float f11, long j12, long j13, long j14, long j15, int i11) {
        super(2);
        this.f35497b = c0972b;
        this.f35498c = interfaceC4519l;
        this.f35499d = function2;
        this.f35500e = function3;
        this.f35501f = interfaceC7052h0;
        this.f35502s = j11;
        this.f35492H = f11;
        this.f35493L = j12;
        this.f35494M = j13;
        this.f35495Q = j14;
        this.f35496X = j15;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        int iM18758P = C9629d.m18758P(7);
        AbstractC8399i.m17501a(this.f35497b, this.f35498c, this.f35499d, this.f35500e, this.f35501f, this.f35502s, this.f35492H, this.f35493L, this.f35494M, this.f35495Q, this.f35496X, (C9663o) obj, iM18758P);
        return Unit.f28134a;
    }
}
