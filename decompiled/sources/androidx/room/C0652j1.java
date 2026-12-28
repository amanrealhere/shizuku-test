package androidx.room;

import su.AbstractC9529c;

/* JADX INFO: renamed from: androidx.room.j1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0652j1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f3194H;

    /* JADX INFO: renamed from: L */
    public int f3195L;

    /* JADX INFO: renamed from: M */
    public int f3196M;

    /* JADX INFO: renamed from: Q */
    public /* synthetic */ Object f3197Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ C0667o1 f3198X;

    /* JADX INFO: renamed from: Y */
    public int f3199Y;

    /* JADX INFO: renamed from: e */
    public InterfaceC0688z f3200e;

    /* JADX INFO: renamed from: f */
    public String f3201f;

    /* JADX INFO: renamed from: s */
    public String[] f3202s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0652j1(C0667o1 c0667o1, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f3198X = c0667o1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f3197Q = obj;
        this.f3199Y |= Integer.MIN_VALUE;
        return C0667o1.m2081c(this.f3198X, null, 0, this);
    }
}
