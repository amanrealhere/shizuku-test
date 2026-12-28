package com.sec.spac.core.data.local;

import p403qr.C8642l;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.o0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3387o0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f19027H;

    /* JADX INFO: renamed from: e */
    public String f19028e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f19029f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C8642l f19030s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3387o0(C8642l c8642l, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f19030s = c8642l;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f19029f = obj;
        this.f19027H |= Integer.MIN_VALUE;
        return this.f19030s.m17785E(null, null, this);
    }
}
