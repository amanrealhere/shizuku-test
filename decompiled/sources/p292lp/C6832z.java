package p292lp;

import p008a7.C0138j0;
import su.AbstractC9529c;

/* JADX INFO: renamed from: lp.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C6832z extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C6815m0 f29758H;

    /* JADX INFO: renamed from: L */
    public int f29759L;

    /* JADX INFO: renamed from: e */
    public byte[] f29760e;

    /* JADX INFO: renamed from: f */
    public C0138j0 f29761f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f29762s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6832z(C6815m0 c6815m0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f29758H = c6815m0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f29762s = obj;
        this.f29759L |= Integer.MIN_VALUE;
        return this.f29758H.m14997b(null, null, null, this);
    }
}
