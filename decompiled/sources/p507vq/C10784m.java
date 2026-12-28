package p507vq;

import com.sec.spac.core.domain.model.tuf.TufTargetInfo;
import su.AbstractC9529c;

/* JADX INFO: renamed from: vq.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C10784m extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public Object f43037H;

    /* JADX INFO: renamed from: L */
    public Object f43038L;

    /* JADX INFO: renamed from: M */
    public Object f43039M;

    /* JADX INFO: renamed from: Q */
    public Object f43040Q;

    /* JADX INFO: renamed from: V1 */
    public final /* synthetic */ C10785n f43041V1;

    /* JADX INFO: renamed from: X */
    public String f43042X;

    /* JADX INFO: renamed from: Y */
    public TufTargetInfo f43043Y;

    /* JADX INFO: renamed from: Z */
    public /* synthetic */ Object f43044Z;

    /* JADX INFO: renamed from: e */
    public Object f43045e;

    /* JADX INFO: renamed from: f */
    public Object f43046f;

    /* JADX INFO: renamed from: h2 */
    public int f43047h2;

    /* JADX INFO: renamed from: s */
    public Object f43048s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10784m(C10785n c10785n, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f43041V1 = c10785n;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f43044Z = obj;
        this.f43047h2 |= Integer.MIN_VALUE;
        return this.f43041V1.m20133b(null, null, null, this);
    }
}
