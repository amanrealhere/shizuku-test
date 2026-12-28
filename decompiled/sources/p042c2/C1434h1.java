package p042c2;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;
import p135f1.AbstractC4518k;

/* JADX INFO: renamed from: c2.h1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1434h1 extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ boolean f5773H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ boolean f5774L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ float f5775M;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f5776b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC1440j1 f5777c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC4518k f5778d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C1420d f5779e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ long f5780f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C1465s f5781s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1434h1(AbstractC1440j1 abstractC1440j1, AbstractC4518k abstractC4518k, C1420d c1420d, long j11, C1465s c1465s, boolean z9, boolean z11, float f11, int i11) {
        super(0);
        this.f5776b = i11;
        this.f5777c = abstractC1440j1;
        this.f5778d = abstractC4518k;
        this.f5779e = c1420d;
        this.f5780f = j11;
        this.f5781s = c1465s;
        this.f5773H = z9;
        this.f5774L = z11;
        this.f5775M = f11;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f5776b) {
            case 0:
                AbstractC4518k abstractC4518kM3120e = AbstractC1426f.m3120e(this.f5778d, this.f5779e.m3106a());
                AbstractC1440j1 abstractC1440j1 = this.f5777c;
                C1420d c1420d = this.f5779e;
                long j11 = this.f5780f;
                C1465s c1465s = this.f5781s;
                boolean z9 = this.f5773H;
                boolean z11 = this.f5774L;
                if (abstractC4518kM3120e == null) {
                    abstractC1440j1.mo3215G0(c1420d, j11, c1465s, z9, z11);
                } else {
                    float f11 = this.f5775M;
                    c1465s.m3293f(abstractC4518kM3120e, f11, z11, new C1434h1(abstractC1440j1, abstractC4518kM3120e, c1420d, j11, c1465s, z9, z11, f11, 0));
                }
                break;
            default:
                this.f5777c.m3226S0(AbstractC1426f.m3120e(this.f5778d, this.f5779e.m3106a()), this.f5779e, this.f5780f, this.f5781s, this.f5773H, this.f5774L, this.f5775M);
                break;
        }
        return Unit.f28134a;
    }
}
