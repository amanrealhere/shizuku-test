package p356ot;

import java.nio.ByteBuffer;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ot.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C8026w extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C8027x f33973H;

    /* JADX INFO: renamed from: L */
    public int f33974L;

    /* JADX INFO: renamed from: e */
    public C8027x f33975e;

    /* JADX INFO: renamed from: f */
    public ByteBuffer f33976f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f33977s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8026w(C8027x c8027x, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f33973H = c8027x;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f33977s = obj;
        this.f33974L |= Integer.MIN_VALUE;
        return C8027x.m17063a(this.f33973H, null, this);
    }
}
