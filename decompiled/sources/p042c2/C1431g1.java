package p042c2;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;
import p135f1.AbstractC4518k;

/* JADX INFO: renamed from: c2.g1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1431g1 extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ boolean f5726H;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC1440j1 f5727b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC4518k f5728c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1420d f5729d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long f5730e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C1465s f5731f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ boolean f5732s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1431g1(AbstractC1440j1 abstractC1440j1, AbstractC4518k abstractC4518k, C1420d c1420d, long j11, C1465s c1465s, boolean z9, boolean z11) {
        super(0);
        this.f5727b = abstractC1440j1;
        this.f5728c = abstractC4518k;
        this.f5729d = c1420d;
        this.f5730e = j11;
        this.f5731f = c1465s;
        this.f5732s = z9;
        this.f5726H = z11;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f5727b.m3213E0(AbstractC1426f.m3120e(this.f5728c, this.f5729d.m3106a()), this.f5729d, this.f5730e, this.f5731f, this.f5732s, this.f5726H);
        return Unit.f28134a;
    }
}
