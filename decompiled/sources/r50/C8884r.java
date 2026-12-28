package r50;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: r50.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C8884r implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37033a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC8856d f37034b;

    public /* synthetic */ C8884r(InterfaceC8856d interfaceC8856d, int i11) {
        this.f37033a = i11;
        this.f37034b = interfaceC8856d;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f37033a) {
            case 0:
                this.f37034b.cancel();
                break;
            case 1:
                this.f37034b.cancel();
                break;
            default:
                this.f37034b.cancel();
                break;
        }
        return Unit.f28134a;
    }
}
