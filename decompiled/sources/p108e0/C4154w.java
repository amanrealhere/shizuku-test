package p108e0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;
import p106dy.C4061j;

/* JADX INFO: renamed from: e0.w */
/* JADX INFO: loaded from: classes.dex */
public final class C4154w extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f21210b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC4097b0 f21211c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4154w(AbstractC4097b0 abstractC4097b0, int i11) {
        super(0);
        this.f21210b = i11;
        this.f21211c = abstractC4097b0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f21210b) {
            case 0:
                C4061j c4061j = this.f21211c.f21009l2;
                if (c4061j != null) {
                    c4061j.mo11473c(C4135o.f21142a);
                }
                return Unit.f28134a;
            default:
                return Boolean.valueOf(!this.f21211c.mo11540F0());
        }
    }
}
