package p356ot;

import java.nio.ByteBuffer;
import p106dy.C4056e;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ot.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C8029z extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f33992H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C8004a0 f33993L;

    /* JADX INFO: renamed from: M */
    public int f33994M;

    /* JADX INFO: renamed from: e */
    public C8004a0 f33995e;

    /* JADX INFO: renamed from: f */
    public ByteBuffer f33996f;

    /* JADX INFO: renamed from: s */
    public C4056e f33997s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8029z(C8004a0 c8004a0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f33993L = c8004a0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f33992H = obj;
        this.f33994M |= Integer.MIN_VALUE;
        return C8004a0.m17054a(this.f33993L, null, this);
    }
}
