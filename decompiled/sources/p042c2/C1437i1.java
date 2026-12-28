package p042c2;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;
import p522w9.AbstractC11266qd;
import p578y9.AbstractC12396fa;

/* JADX INFO: renamed from: c2.i1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1437i1 extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f5796b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC1440j1 f5797c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1437i1(AbstractC1440j1 abstractC1440j1, int i11) {
        super(0);
        this.f5796b = i11;
        this.f5797c = abstractC1440j1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f5796b) {
            case 0:
                AbstractC1440j1 abstractC1440j1 = this.f5797c.f5814Z;
                if (abstractC1440j1 != null) {
                    abstractC1440j1.m3216H0();
                }
                return Unit.f28134a;
            default:
                AbstractC1440j1 abstractC1440j2 = this.f5797c;
                if (!abstractC1440j2.mo3073B0().f22173Y) {
                    abstractC1440j2 = null;
                }
                if (abstractC1440j2 != null) {
                    return AbstractC11266qd.m20540a(0L, AbstractC12396fa.m21910b(abstractC1440j2.f106c));
                }
                return null;
        }
    }
}
