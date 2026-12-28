package com.sec.spac.core.infra.storage;

import kotlinx.coroutines.sync.Mutex;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.infra.storage.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C3414k extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C3417n f19101H;

    /* JADX INFO: renamed from: L */
    public int f19102L;

    /* JADX INFO: renamed from: e */
    public C3417n f19103e;

    /* JADX INFO: renamed from: f */
    public Mutex f19104f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f19105s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3414k(C3417n c3417n, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f19101H = c3417n;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f19105s = obj;
        this.f19102L |= Integer.MIN_VALUE;
        return this.f19101H.m10395d(this);
    }
}
