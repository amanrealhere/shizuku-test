package androidx.room;

import su.AbstractC9529c;

/* JADX INFO: renamed from: androidx.room.k1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0655k1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f3211H;

    /* JADX INFO: renamed from: L */
    public int f3212L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f3213M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ C0667o1 f3214Q;

    /* JADX INFO: renamed from: X */
    public int f3215X;

    /* JADX INFO: renamed from: e */
    public InterfaceC0688z f3216e;

    /* JADX INFO: renamed from: f */
    public String f3217f;

    /* JADX INFO: renamed from: s */
    public String[] f3218s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0655k1(C0667o1 c0667o1, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f3214Q = c0667o1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f3213M = obj;
        this.f3215X |= Integer.MIN_VALUE;
        return C0667o1.m2082d(this.f3214Q, null, 0, this);
    }
}
