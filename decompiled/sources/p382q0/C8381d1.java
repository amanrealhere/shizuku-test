package p382q0;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6406k;
import p135f1.InterfaceC4519l;
import p163g0.InterfaceC4996z0;
import p450t0.C9629d;
import p450t0.C9663o;

/* JADX INFO: renamed from: q0.d1 */
/* JADX INFO: loaded from: classes.dex */
public final class C8381d1 extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ long f35504H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ long f35505L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ InterfaceC4996z0 f35506M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ Function3 f35507Q;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4519l f35508b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Function2 f35509c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Function2 f35510d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Function2 f35511e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Function2 f35512f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ int f35513s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8381d1(InterfaceC4519l interfaceC4519l, Function2 function2, Function2 function3, Function2 function4, Function2 function5, int i11, long j11, long j12, InterfaceC4996z0 interfaceC4996z0, Function3 function6, int i12) {
        super(2);
        this.f35508b = interfaceC4519l;
        this.f35509c = function2;
        this.f35510d = function3;
        this.f35511e = function4;
        this.f35512f = function5;
        this.f35513s = i11;
        this.f35504H = j11;
        this.f35505L = j12;
        this.f35506M = interfaceC4996z0;
        this.f35507Q = function6;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iM18758P = C9629d.m18758P(805306423);
        AbstractC8393g1.m17499a(this.f35508b, this.f35509c, this.f35510d, this.f35511e, this.f35512f, this.f35513s, this.f35504H, this.f35505L, this.f35506M, this.f35507Q, (C9663o) obj, iM18758P);
        return Unit.f28134a;
    }
}
