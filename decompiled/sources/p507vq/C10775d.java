package p507vq;

import com.sec.spac.core.domain.model.tuf.TufFileMeta;
import com.sec.spac.core.domain.model.tuf.TufSignedMetadata;
import su.AbstractC9529c;

/* JADX INFO: renamed from: vq.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C10775d extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public String f42963H;

    /* JADX INFO: renamed from: L */
    public TufFileMeta f42964L;

    /* JADX INFO: renamed from: M */
    public Object f42965M;

    /* JADX INFO: renamed from: Q */
    public Object f42966Q;

    /* JADX INFO: renamed from: V1 */
    public int f42967V1;

    /* JADX INFO: renamed from: X */
    public TufSignedMetadata f42968X;

    /* JADX INFO: renamed from: Y */
    public /* synthetic */ Object f42969Y;

    /* JADX INFO: renamed from: Z */
    public final /* synthetic */ C10782k f42970Z;

    /* JADX INFO: renamed from: e */
    public C10782k f42971e;

    /* JADX INFO: renamed from: f */
    public TufSignedMetadata f42972f;

    /* JADX INFO: renamed from: s */
    public TufSignedMetadata f42973s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10775d(C10782k c10782k, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f42970Z = c10782k;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f42969Y = obj;
        this.f42967V1 |= Integer.MIN_VALUE;
        return this.f42970Z.m20112c(null, null, null, null, null, null, null, this);
    }
}
