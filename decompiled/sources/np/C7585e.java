package np;

import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: np.e */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C7585e implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7629w f31741a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f31742b;

    public /* synthetic */ C7585e(C7629w c7629w, long j11) {
        this.f31741a = c7629w;
        this.f31742b = j11;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        C7629w c7629w = this.f31741a;
        return Boolean.valueOf(c7629w.f31998o.get() == this.f31742b && !c7629w.f31997n.get());
    }
}
