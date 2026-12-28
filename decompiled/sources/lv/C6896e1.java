package lv;

import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: lv.e1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6896e1 implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29906a;

    /* JADX INFO: renamed from: b */
    public final C6904g1 f29907b;

    public /* synthetic */ C6896e1(C6904g1 c6904g1, int i11) {
        this.f29906a = i11;
        this.f29907b = c6904g1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f29906a) {
            case 0:
                return new C6900f1(this.f29907b);
            default:
                return this.f29907b.m15107u();
        }
    }
}
