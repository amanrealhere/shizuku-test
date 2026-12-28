package p356ot;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.C6415t;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ot.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C8028y extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f33985H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f33986L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C8004a0 f33987M;

    /* JADX INFO: renamed from: Q */
    public int f33988Q;

    /* JADX INFO: renamed from: e */
    public C8004a0 f33989e;

    /* JADX INFO: renamed from: f */
    public ByteBuffer f33990f;

    /* JADX INFO: renamed from: s */
    public C6415t f33991s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8028y(C8004a0 c8004a0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f33987M = c8004a0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f33986L = obj;
        this.f33988Q |= Integer.MIN_VALUE;
        return this.f33987M.m17055b(null, null, this);
    }
}
