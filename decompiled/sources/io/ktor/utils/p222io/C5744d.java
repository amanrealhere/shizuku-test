package io.ktor.utils.p222io;

import kotlin.jvm.internal.C6414s;
import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.utils.io.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5744d extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f26062H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C5743c0 f26063L;

    /* JADX INFO: renamed from: M */
    public int f26064M;

    /* JADX INFO: renamed from: e */
    public C5743c0 f26065e;

    /* JADX INFO: renamed from: f */
    public C6414s f26066f;

    /* JADX INFO: renamed from: s */
    public long f26067s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5744d(C5743c0 c5743c0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f26063L = c5743c0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f26062H = obj;
        this.f26064M |= Integer.MIN_VALUE;
        return this.f26063L.m13330q(0L, 0L, this);
    }
}
