package p079d0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: d0.b1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3630b1 extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f19593b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3633c1 f19594c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3630b1(C3633c1 c3633c1, int i11) {
        super(0);
        this.f19593b = i11;
        this.f19594c = c3633c1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f19593b) {
            case 0:
                return Float.valueOf(this.f19594c.f19602Z.f19629a.m18965d());
            default:
                return Float.valueOf(this.f19594c.f19602Z.f19632d.m18965d());
        }
    }
}
