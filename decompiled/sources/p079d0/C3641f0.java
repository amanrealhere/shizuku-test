package p079d0;

import p134f0.C4459f;
import su.AbstractC9529c;

/* JADX INFO: renamed from: d0.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3641f0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C3650i0 f19622H;

    /* JADX INFO: renamed from: L */
    public int f19623L;

    /* JADX INFO: renamed from: e */
    public C3650i0 f19624e;

    /* JADX INFO: renamed from: f */
    public C4459f f19625f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f19626s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3641f0(C3650i0 c3650i0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f19622H = c3650i0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f19626s = obj;
        this.f19623L |= Integer.MIN_VALUE;
        return C3650i0.m10884v0(this.f19622H, this);
    }
}
