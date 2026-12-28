package p154fs;

import su.AbstractC9529c;

/* JADX INFO: renamed from: fs.e0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4850e0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f23218H;

    /* JADX INFO: renamed from: e */
    public C4852f0 f23219e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f23220f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C4852f0 f23221s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4850e0(C4852f0 c4852f0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f23221s = c4852f0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f23220f = obj;
        this.f23218H |= Integer.MIN_VALUE;
        return this.f23221s.mo12332a(null, this);
    }
}
