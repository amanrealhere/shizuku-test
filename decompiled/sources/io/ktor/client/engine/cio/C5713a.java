package io.ktor.client.engine.cio;

import kotlin.coroutines.CoroutineContext;
import p267ks.C6432e;
import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.client.engine.cio.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5713a extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public C5726n f25891H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f25892L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C5715c f25893M;

    /* JADX INFO: renamed from: Q */
    public int f25894Q;

    /* JADX INFO: renamed from: e */
    public C5715c f25895e;

    /* JADX INFO: renamed from: f */
    public C6432e f25896f;

    /* JADX INFO: renamed from: s */
    public CoroutineContext f25897s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5713a(C5715c c5715c, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f25893M = c5715c;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f25892L = obj;
        this.f25894Q |= Integer.MIN_VALUE;
        return this.f25893M.mo10769o(null, this);
    }
}
