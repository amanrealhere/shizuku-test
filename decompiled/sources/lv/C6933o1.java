package lv;

import kotlin.jvm.functions.Function0;
import p488uv.C10442j0;
import p522w9.AbstractC11341ue;
import p565xw.AbstractC12149p;
import sv.C9541g;

/* JADX INFO: renamed from: lv.o1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6933o1 implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29959a;

    /* JADX INFO: renamed from: b */
    public final AbstractC6936p1 f29960b;

    public /* synthetic */ C6933o1(AbstractC6936p1 abstractC6936p1, int i11) {
        this.f29959a = i11;
        this.f29960b = abstractC6936p1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f29959a) {
            case 0:
                AbstractC6936p1 abstractC6936p1 = this.f29960b;
                C10442j0 c10442j0Mo16235c = abstractC6936p1.mo15058v().mo15100q().mo16235c();
                return c10442j0Mo16235c == null ? AbstractC12149p.m21620g(abstractC6936p1.mo15058v().mo15100q(), C9541g.f39176a) : c10442j0Mo16235c;
            default:
                return AbstractC11341ue.m20587a(this.f29960b, false);
        }
    }
}
