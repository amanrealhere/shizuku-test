package lv;

import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: lv.h1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6908h1 implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29918a;

    /* JADX INFO: renamed from: b */
    public final C6916j1 f29919b;

    public /* synthetic */ C6908h1(C6916j1 c6916j1, int i11) {
        this.f29918a = i11;
        this.f29919b = c6916j1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f29918a) {
            case 0:
                return new C6912i1(this.f29919b);
            default:
                return this.f29919b.m15107u();
        }
    }
}
