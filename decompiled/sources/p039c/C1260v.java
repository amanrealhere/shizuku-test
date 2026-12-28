package p039c;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: c.v */
/* JADX INFO: loaded from: classes.dex */
public final class C1260v extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f5235b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1264z f5236c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1260v(C1264z c1264z, int i11) {
        super(0);
        this.f5235b = i11;
        this.f5236c = c1264z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f5235b) {
            case 0:
                this.f5236c.m2990c();
                break;
            default:
                this.f5236c.m2989b();
                break;
        }
        return Unit.f28134a;
    }
}
