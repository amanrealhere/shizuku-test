package p507vq;

import com.sec.spac.core.domain.model.tuf.TufSignedMetadata;
import su.AbstractC9529c;

/* JADX INFO: renamed from: vq.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C10781j extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public Object f43026H;

    /* JADX INFO: renamed from: L */
    public int f43027L;

    /* JADX INFO: renamed from: M */
    public int f43028M;

    /* JADX INFO: renamed from: Q */
    public /* synthetic */ Object f43029Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ C10782k f43030X;

    /* JADX INFO: renamed from: Y */
    public int f43031Y;

    /* JADX INFO: renamed from: e */
    public Object f43032e;

    /* JADX INFO: renamed from: f */
    public TufSignedMetadata f43033f;

    /* JADX INFO: renamed from: s */
    public Object f43034s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10781j(C10782k c10782k, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f43030X = c10782k;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f43029Q = obj;
        this.f43031Y |= Integer.MIN_VALUE;
        return this.f43030X.m20114e(null, null, null, null, this);
    }
}
