package p251jx;

import kotlin.jvm.functions.Function0;
import mu.AbstractC7325h0;

/* JADX INFO: renamed from: jx.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C6221n implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f27598a;

    /* JADX INFO: renamed from: b */
    public final C6223p f27599b;

    /* JADX INFO: renamed from: c */
    public final AbstractC6224q f27600c;

    public /* synthetic */ C6221n(C6223p c6223p, AbstractC6224q abstractC6224q, int i11) {
        this.f27598a = i11;
        this.f27599b = c6223p;
        this.f27600c = abstractC6224q;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f27598a) {
            case 0:
                return AbstractC7325h0.m15657e(this.f27599b.f27606a.keySet(), this.f27600c.mo14035o());
            default:
                return AbstractC7325h0.m15657e(this.f27599b.f27607b.keySet(), this.f27600c.mo14036p());
        }
    }
}
