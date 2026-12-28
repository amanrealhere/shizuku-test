package ky;

import su.AbstractC9529c;

/* JADX INFO: renamed from: ky.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C6460d extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f28255H;

    /* JADX INFO: renamed from: e */
    public C6461e f28256e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f28257f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C6461e f28258s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6460d(C6461e c6461e, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f28258s = c6461e;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f28257f = obj;
        this.f28255H |= Integer.MIN_VALUE;
        return this.f28258s.m14369d(this);
    }
}
