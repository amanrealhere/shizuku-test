package androidx.room;

import su.AbstractC9529c;

/* JADX INFO: renamed from: androidx.room.d1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0634d1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f3141H;

    /* JADX INFO: renamed from: e */
    public Object f3142e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f3143f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C0667o1 f3144s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0634d1(C0667o1 c0667o1, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f3144s = c0667o1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f3143f = obj;
        this.f3141H |= Integer.MIN_VALUE;
        return C0667o1.m2079a(this.f3144s, null, this);
    }
}
