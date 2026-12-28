package lv;

import kotlin.jvm.functions.Function0;
import p488uv.C10440i0;
import p522w9.AbstractC11341ue;
import p565xw.AbstractC12149p;
import sv.C9541g;

/* JADX INFO: renamed from: lv.m1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6927m1 implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29949a;

    /* JADX INFO: renamed from: b */
    public final AbstractC6930n1 f29950b;

    public /* synthetic */ C6927m1(AbstractC6930n1 abstractC6930n1, int i11) {
        this.f29949a = i11;
        this.f29950b = abstractC6930n1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f29949a) {
            case 0:
                AbstractC6930n1 abstractC6930n1 = this.f29950b;
                C10440i0 c10440i0Mo16233b = abstractC6930n1.mo15058v().mo15100q().mo16233b();
                return c10440i0Mo16233b == null ? AbstractC12149p.m21619f(abstractC6930n1.mo15058v().mo15100q(), C9541g.f39176a) : c10440i0Mo16233b;
            default:
                return AbstractC11341ue.m20587a(this.f29950b, true);
        }
    }
}
