package np;

import p035bp.C1189f;
import su.AbstractC9529c;

/* JADX INFO: renamed from: np.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7589f0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public long f31759H;

    /* JADX INFO: renamed from: L */
    public long f31760L;

    /* JADX INFO: renamed from: M */
    public int f31761M;

    /* JADX INFO: renamed from: Q */
    public int f31762Q;

    /* JADX INFO: renamed from: V1 */
    public int f31763V1;

    /* JADX INFO: renamed from: X */
    public int f31764X;

    /* JADX INFO: renamed from: Y */
    public /* synthetic */ Object f31765Y;

    /* JADX INFO: renamed from: Z */
    public final /* synthetic */ C7612n0 f31766Z;

    /* JADX INFO: renamed from: e */
    public C7612n0 f31767e;

    /* JADX INFO: renamed from: f */
    public C1189f f31768f;

    /* JADX INFO: renamed from: s */
    public boolean f31769s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7589f0(C7612n0 c7612n0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31766Z = c7612n0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31765Y = obj;
        this.f31763V1 |= Integer.MIN_VALUE;
        return this.f31766Z.m16143h(null, this);
    }
}
