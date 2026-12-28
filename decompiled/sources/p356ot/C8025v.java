package p356ot;

import java.nio.ByteBuffer;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ot.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C8025v extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C8027x f33968H;

    /* JADX INFO: renamed from: L */
    public int f33969L;

    /* JADX INFO: renamed from: e */
    public C8027x f33970e;

    /* JADX INFO: renamed from: f */
    public ByteBuffer f33971f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f33972s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8025v(C8027x c8027x, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f33968H = c8027x;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f33972s = obj;
        this.f33969L |= Integer.MIN_VALUE;
        return this.f33968H.m17065c(null, this);
    }
}
