package p079d0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: d0.e1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3639e1 extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f19616b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3642f1 f19617c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3639e1(C3642f1 c3642f1, int i11) {
        super(0);
        this.f19616b = i11;
        this.f19617c = c3642f1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f19616b) {
            case 0:
                return Boolean.valueOf(this.f19617c.f19629a.m18965d() > 0);
            default:
                C3642f1 c3642f1 = this.f19617c;
                return Boolean.valueOf(c3642f1.f19629a.m18965d() < c3642f1.f19632d.m18965d());
        }
    }
}
