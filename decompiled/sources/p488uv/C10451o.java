package p488uv;

import kotlin.jvm.functions.Function1;
import p489uw.C10473f;
import p622zv.EnumC13187c;

/* JADX INFO: renamed from: uv.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C10451o implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41781a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C10453p f41782b;

    public /* synthetic */ C10451o(C10453p c10453p, int i11) {
        this.f41781a = i11;
        this.f41782b = c10453p;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f41781a) {
            case 0:
                C10473f c10473f = (C10473f) obj;
                if (c10473f != null) {
                    C10453p c10453p = this.f41782b;
                    return c10453p.m19730j(c10473f, c10453p.m19729i().mo11799f(c10473f, EnumC13187c.FOR_NON_TRACKED_SCOPE));
                }
                C10453p.m19728h(8);
                throw null;
            default:
                C10473f c10473f2 = (C10473f) obj;
                if (c10473f2 != null) {
                    C10453p c10453p2 = this.f41782b;
                    return c10453p2.m19730j(c10473f2, c10453p2.m19729i().mo11796c(c10473f2, EnumC13187c.FOR_NON_TRACKED_SCOPE));
                }
                C10453p.m19728h(4);
                throw null;
        }
    }
}
