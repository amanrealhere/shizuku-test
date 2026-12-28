package androidx.room;

import androidx.room.concurrent.CloseBarrier;
import su.AbstractC9529c;

/* JADX INFO: renamed from: androidx.room.h1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0646h1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f3182H;

    /* JADX INFO: renamed from: e */
    public CloseBarrier f3183e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f3184f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C0667o1 f3185s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0646h1(C0667o1 c0667o1, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f3185s = c0667o1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f3184f = obj;
        this.f3182H |= Integer.MIN_VALUE;
        return C0667o1.m2080b(this.f3185s, this);
    }
}
