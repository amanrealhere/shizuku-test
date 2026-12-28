package ws;

import kotlin.jvm.internal.C6415t;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ws.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C11507w extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public C11465b f44519H;

    /* JADX INFO: renamed from: L */
    public C11473f f44520L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f44521M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ C11478h0 f44522Q;

    /* JADX INFO: renamed from: X */
    public int f44523X;

    /* JADX INFO: renamed from: e */
    public C11478h0 f44524e;

    /* JADX INFO: renamed from: f */
    public EnumC11489n f44525f;

    /* JADX INFO: renamed from: s */
    public C6415t f44526s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11507w(C11478h0 c11478h0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f44522Q = c11478h0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f44521M = obj;
        this.f44523X |= Integer.MIN_VALUE;
        return this.f44522Q.m20707c(this);
    }
}
