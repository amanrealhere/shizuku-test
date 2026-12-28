package p507vq;

import com.sec.spac.core.domain.model.tuf.TufSignedMetadata;
import java.io.Serializable;
import su.AbstractC9529c;

/* JADX INFO: renamed from: vq.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C10777f extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public Object f42985H;

    /* JADX INFO: renamed from: L */
    public Object f42986L;

    /* JADX INFO: renamed from: M */
    public Object f42987M;

    /* JADX INFO: renamed from: Q */
    public Object f42988Q;

    /* JADX INFO: renamed from: V1 */
    public final /* synthetic */ C10782k f42989V1;

    /* JADX INFO: renamed from: X */
    public Serializable f42990X;

    /* JADX INFO: renamed from: Y */
    public Object f42991Y;

    /* JADX INFO: renamed from: Z */
    public /* synthetic */ Object f42992Z;

    /* JADX INFO: renamed from: e */
    public C10782k f42993e;

    /* JADX INFO: renamed from: f */
    public TufSignedMetadata f42994f;

    /* JADX INFO: renamed from: h2 */
    public int f42995h2;

    /* JADX INFO: renamed from: s */
    public TufSignedMetadata f42996s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10777f(C10782k c10782k, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f42989V1 = c10782k;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f42992Z = obj;
        this.f42995h2 |= Integer.MIN_VALUE;
        return this.f42989V1.m20113d(null, null, null, null, null, null, null, this);
    }
}
