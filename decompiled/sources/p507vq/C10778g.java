package p507vq;

import com.sec.spac.core.domain.model.tuf.TufSignedMetadata;
import kotlin.jvm.internal.C6413r;
import su.AbstractC9529c;

/* JADX INFO: renamed from: vq.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C10778g extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public Object f42997H;

    /* JADX INFO: renamed from: L */
    public C6413r f42998L;

    /* JADX INFO: renamed from: M */
    public String f42999M;

    /* JADX INFO: renamed from: Q */
    public /* synthetic */ Object f43000Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ C10782k f43001X;

    /* JADX INFO: renamed from: Y */
    public int f43002Y;

    /* JADX INFO: renamed from: e */
    public TufSignedMetadata f43003e;

    /* JADX INFO: renamed from: f */
    public Object f43004f;

    /* JADX INFO: renamed from: s */
    public Object f43005s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10778g(C10782k c10782k, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f43001X = c10782k;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f43000Q = obj;
        this.f43002Y |= Integer.MIN_VALUE;
        return this.f43001X.m20110a(null, null, this);
    }
}
