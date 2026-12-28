package p100dr;

import com.sec.spac.internal.worker.BaseCoroutineWorker;
import su.AbstractC9529c;

/* JADX INFO: renamed from: dr.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4013a extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f20796H;

    /* JADX INFO: renamed from: e */
    public BaseCoroutineWorker f20797e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f20798f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ BaseCoroutineWorker f20799s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4013a(BaseCoroutineWorker baseCoroutineWorker, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f20799s = baseCoroutineWorker;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f20798f = obj;
        this.f20796H |= Integer.MIN_VALUE;
        return BaseCoroutineWorker.m10427f(this.f20799s, this);
    }
}
