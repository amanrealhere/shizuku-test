package androidx.room;

import androidx.room.concurrent.CloseBarrier;
import su.AbstractC9529c;

/* JADX INFO: renamed from: androidx.room.l1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0658l1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f3225H;

    /* JADX INFO: renamed from: e */
    public CloseBarrier f3226e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f3227f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C0667o1 f3228s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0658l1(C0667o1 c0667o1, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f3228s = c0667o1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f3227f = obj;
        this.f3225H |= Integer.MIN_VALUE;
        return this.f3228s.m2084f(this);
    }
}
