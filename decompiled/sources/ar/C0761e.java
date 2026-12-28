package ar;

import kotlinx.coroutines.sync.Mutex;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ar.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C0761e extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C0768l f3686H;

    /* JADX INFO: renamed from: L */
    public int f3687L;

    /* JADX INFO: renamed from: e */
    public C0768l f3688e;

    /* JADX INFO: renamed from: f */
    public Mutex f3689f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f3690s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0761e(C0768l c0768l, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f3686H = c0768l;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f3690s = obj;
        this.f3687L |= Integer.MIN_VALUE;
        return this.f3686H.m2289b(this);
    }
}
