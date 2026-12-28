package p507vq;

import com.sec.spac.core.domain.model.tuf.TufFileMeta;
import com.sec.spac.core.domain.model.tuf.TufSignedMetadata;
import su.AbstractC9529c;

/* JADX INFO: renamed from: vq.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C10776e extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public String f42974H;

    /* JADX INFO: renamed from: L */
    public TufFileMeta f42975L;

    /* JADX INFO: renamed from: M */
    public Object f42976M;

    /* JADX INFO: renamed from: Q */
    public Object f42977Q;

    /* JADX INFO: renamed from: V1 */
    public int f42978V1;

    /* JADX INFO: renamed from: X */
    public TufSignedMetadata f42979X;

    /* JADX INFO: renamed from: Y */
    public /* synthetic */ Object f42980Y;

    /* JADX INFO: renamed from: Z */
    public final /* synthetic */ C10782k f42981Z;

    /* JADX INFO: renamed from: e */
    public C10782k f42982e;

    /* JADX INFO: renamed from: f */
    public TufSignedMetadata f42983f;

    /* JADX INFO: renamed from: s */
    public TufSignedMetadata f42984s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10776e(C10782k c10782k, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f42981Z = c10782k;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f42980Y = obj;
        this.f42978V1 |= Integer.MIN_VALUE;
        return this.f42981Z.m20116g(null, null, null, null, null, null, null, this);
    }
}
