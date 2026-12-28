package p130ex;

import kotlin.jvm.functions.Function0;
import mu.AbstractC7333p;
import mu.C7339v;
import p251jx.C6216i;
import p565xw.AbstractC12149p;

/* JADX INFO: renamed from: ex.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C4357r implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21722a;

    /* JADX INFO: renamed from: b */
    public final C4358s f21723b;

    public /* synthetic */ C4357r(C4358s c4358s, int i11) {
        this.f21722a = i11;
        this.f21723b = c4358s;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f21722a) {
            case 0:
                C6216i c6216i = this.f21723b.f21725b;
                return AbstractC7333p.m15780j(AbstractC12149p.m21622i(c6216i), AbstractC12149p.m21623j(c6216i));
            default:
                C4358s c4358s = this.f21723b;
                return c4358s.f21726c ? AbstractC7333p.m15781k(AbstractC12149p.m21621h(c4358s.f21725b)) : C7339v.f30921a;
        }
    }
}
